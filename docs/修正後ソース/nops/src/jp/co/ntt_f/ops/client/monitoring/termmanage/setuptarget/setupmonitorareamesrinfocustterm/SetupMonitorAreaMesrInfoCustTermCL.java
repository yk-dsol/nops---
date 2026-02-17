package jp.co.ntt_f.ops.client.monitoring.termmanage.setuptarget.setupmonitorareamesrinfocustterm;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.Point;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
//CWK2-0287SI4 追加開始
import java.lang.reflect.InvocationTargetException;
//CWK2-0287SI4 追加終了
import java.util.ArrayList;
import java.util.Comparator;
import java.util.EventObject;
import java.util.Iterator;
import java.util.List;

import javax.swing.ButtonGroup;
import javax.swing.DefaultCellEditor;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JLabel;
import javax.swing.JScrollPane;
import javax.swing.JViewport;
import javax.swing.ScrollPaneConstants;
import javax.swing.SwingUtilities;
import javax.swing.border.BevelBorder;
import javax.swing.border.LineBorder;

import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.client.base.control.ClientCommonInfo;
import jp.co.ntt_f.ops.client.base.gui.adapter.CloseButtonActionAdapter;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseButton;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseCellStyle;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseCheckBox;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseComboBox;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseComboBoxItem;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseDialog;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseFocusTraversalPolicy;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseJTable;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseJTableCellStyle;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseJTableCheckBoxRenderer;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseJTableDataModel;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseLabel;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseMenuItem;
import jp.co.ntt_f.ops.client.base.gui.widgets.BasePanel;
import jp.co.ntt_f.ops.client.base.gui.widgets.BasePopupMenu;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseRadioButton;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseTable;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseTableCellInfo;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseTableDataModel;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseTableRow;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseTableRowGroup;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseTitledBorder;
import jp.co.ntt_f.ops.client.base.gui.widgets.IBaseTableRow;
import jp.co.ntt_f.ops.client.base.gui.widgets.IBaseTableRowGroup;
import jp.co.ntt_f.ops.client.base.gui.widgets.MyBevelBorder;
import jp.co.ntt_f.ops.client.base.util.ClientUtil;
import jp.co.ntt_f.ops.client.common.constants.BaseColorConstants;
import jp.co.ntt_f.ops.client.common.constants.DialogConstants;
import jp.co.ntt_f.ops.client.common.constants.ScreenColorConstants;
import jp.co.ntt_f.ops.client.monitoring.base.AbstractMonitoringFrame;
import jp.co.ntt_f.ops.client.monitoring.common.termmanage.cp.TermManageCP;
import jp.co.ntt_f.ops.client.monitoring.common.termmanage.util.TermManageUtil;
import jp.co.ntt_f.ops.client.monitoring.termmanage.setuptarget.dispmonitorareamesrinfocustterm.DispMonitorAreaMesrInfoCustTermCL;
import jp.co.ntt_f.ops.client.support.general.bilsrch.bilsrch.BilDataCP;
import jp.co.ntt_f.ops.client.support.general.bilsrch.bilsrch.BilSrchCL;
import jp.co.ntt_f.ops.client.support.general.bilsrch.bilsrch.BilSrchCP;
import jp.co.ntt_f.ops.client.support.general.bilsrch.bilsrch.IBilSrchCallBack;
import jp.co.ntt_f.ops.common.constants.GekijinFlgConstants;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.common.constants.SetteiCdConstants;
import jp.co.ntt_f.ops.common.constants.SisnkaiSbtConstants;
import jp.co.ntt_f.ops.message.cs.termmanage.setuptarget.setupmonitorareamesrinfocustterm.SetupMonitorAreaMesrInfoCustTermBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

// TODO JTable対応
//import com.klg.jclass.table.JCCellBorder;
//import com.klg.jclass.table.JCCellPosition;
//import com.klg.jclass.table.JCTableEnum;

/**
 * <p>[概 要] 監視区域設定（災対・情報表示・お客様監視）機能の端末管理画面クラスです。</p>
 * <p>[詳 細] 常駐パスの同期処理を行っています。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] JavaSE6, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/05/17 CWK2-0140FC 対応。
 *            2006/05/22 CWK2-0287SI4 対応。
 *            2006/08/23 CWK2-0127MA 対応。
 *            2006/10/13 CWK2-0153FC2
 *            2012/03/29 II-V1-4 変更。</p>
 * <p>Copyright(c) 2005,2012 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision$</p>
 * @author 木下 章子
 * @author 2006/05/17 上間 祐芳 CWK2-0140FC 初期情報取得失敗時画面を強制クローズ
 * @author 2006/05/22 上間 祐芳 CWK2-0287SI4 ダブルバッファ修正
 * @author 2006/08/23 西村 正英 CWK2-0127MA 二重押下防止対応
 * @author 2006/10/13 鈴木 加奈 CWK2-0153FC2 メッセージ変更
 * @author 2012/03/29 尹 喜眞 II-V1-4 変更
 */
public final class SetupMonitorAreaMesrInfoCustTermCL extends AbstractMonitoringFrame
    implements IBilSrchCallBack {
    
    /**
     * ヘッダーテーブルです。
     */
    //TODO JTable対応
    private BaseJTable headerTable = null;
    
    //TODO JTable対応
    private static int selectedRow = -1;
    
    //TODO JTable対応
    /**
     * スクロールバーの幅です。
     */
    private static final int WIDTH_SCROLL_BAR = 19;

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id$";

    /**
     * 機能IDです。
     */
    public static final String FUNCTION_ID = "B030300";

    /**
     * 電文IDです。
     */
    public static final String MESSAGE_ID = "AB0021";

    /**
     * 画面名称です。
     */
    // CWK2-0127MA 修正開始
//    public static final String FUNCTION_NAME = "監視区域設定(災対・情報表示・お客様監視)";
    public static final String FUNCTION_NAME = "監視区域設定（災対・情報表示・お客様監視）";
    // CWK2-0127MA 修正終了

    /**
     * エリア～ビル(資産管理会社指定)設定テーブルカラムヘッダです。
     */
    private static final String[] AREA_TABLE_COLUMN_HEDAER = {"エリア", "県域", "サービスセンタ", "", "", ""};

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
    private static final String[] BIL_KO_TABLE_COLUMN_HEDAER
        = {"エリア", "県域", "サービスセンタ", "ビル", "資産管理会社", "", "", "", ""};

    /**
     * ビル(個別指定)設定テーブルカラムヘッダグループの列数です。
     */
    public static final int BIL_KO_TABLE_COLUMN_SIZE = BIL_KO_TABLE_COLUMN_HEDAER.length;

    /**
     * 設備設定テーブルカラムヘッダグループの列数です。
     */
    public static final int EQUIP_TABLE_COLUMN_SIZE = EQUIP_TABLE_COLUMN_HEDAER.length;

    //CWK2-0287SI4 削除開始
//    /**
//     * エリアコンボボックスを示す定数です。
//     */
//    public static final int AREA = 0;
    //CWK2-0287SI4 削除終了

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
    = MessageHandlerUtil.getMessageHandlingHelper(SetupMonitorAreaMesrInfoCustTermCL.class);
    
    //TODO JTable対応
    /**
     * エリア設定パネルです。
     */
    private JScrollPane areaSetupSPane;
    
    //TODO JTable対応
    /**
     * ビル設定パネルです。
     */
    private JScrollPane bilSetupSPane;
    
    //TODO JTable対応
    /**
     * ビル(個別指定)設定パネルです。
     */
    private JScrollPane bilKoSPane;
    
    //TODO JTable対応
    /**
     * 設備設定パネルです。
     */
    private JScrollPane equipSetupSPane = null;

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

    //CWK2-0287SI4 削除開始
//    /**
//     * ビルラベルです。
//     */
//    private BaseLabel bilLabel = null;
//
//    /**
//     * 警報種別設定グループです。
//     */
//    private ButtonGroup alarmKindGroup = null;
    //CWK2-0287SI4 削除終了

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
    // TODO JTable対応
//    private BaseTable areaSetupTable = null;
    private BaseJTable areaSetupTable = null;

    /**
     * エリア設定バッファテーブルです。
     */
    // TODO JTable対応
//    private BaseTable areaBufferTable = null;
    private BaseJTable areaBufferTable = null;

    /**
     * ビルテーブルです。
     */
    // TODO JTable対応
//    private BaseTable bilSetupTable = null;
    private BaseJTable bilSetupTable = null;

    /**
     * ビルバッファテーブルです。
     */
    // TODO JTable対応
//    private BaseTable bilBufferTable = null;
    private BaseJTable bilBufferTable = null;

    /**
     * 設備設定テーブルです。
     */
    // TODO JTable対応
//    private BaseTable equipSetupTable = null;
    private BaseJTable equipSetupTable = null;

    /**
     * 設備設定バッファテーブルです。
     */
    // TODO JTable対応
//    private BaseTable equipBufferTable = null;
    private BaseJTable equipBufferTable = null;

    /**
     * ビル(個別指定)設定テーブルです。
     */
    // TODO JTable対応
//    private BaseTable bilKoTable = null;
    private BaseJTable bilKoTable = null;

    /**
     * ビル（個別指定）設定バッファテーブルです。
     */
    // TODO JTable対応
//    private BaseTable bilKoBufferTable = null;
    private BaseJTable bilKoBufferTable = null;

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
    private SetupMonitorAreaMesrInfoCustTermBO reqMessage = null;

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
     * 対象設定用監視区域設定登録用リストです。
     */
    private List entryTsKanAreaList = null;

    /**
     * ビル(個別指定)設定登録用リストです。
     */
    private List bilKoList = null;

    /**
     * ダイアログボックスです。
     */
    private BaseDialog dialog = null;

    /**
     * ダイアログのOK押下時の処理種別です。
     */
    private String dialogProcessKind = null;

    /**
     * ビルテーブル、設備テーブル選択がチェックされているかどうかをチェックするフラグです。
     */
    private boolean selectedCheckBoxdFlag = true;

    /**
     * 登録時に使用する初期ロードフラグです。
     */
    private boolean initLoadFlg = false;

    /**
     * 登録時に使用する新設中設定登録有無フラグです。
     */
    private int sinSetKanFlg = NullValueConstants.INT_NULL;

    /**
     * 登録時に使用する対象設定用確認区域設定登録有無フラグです。
     */
    private boolean tsKakuAreaEntryFlg = false;

    /**
     * 運用状態フラグです。
     */
    private boolean operationFlg;

    //CWK2-0140FC 修正開始
    /**
     * 初回表示時判定フラグ（executeInfoDispが最初によばれる時にfalseにする）
     */
    private boolean nowFirstOpen = true;

    /**
     * ウィンドウクローズ判定フラグ
     */
    private boolean isWindowClose = false;
    //CWK2-0140FC 修正終了
    
    //TODO JTable対応
    private Color bgColor = BaseColorConstants.BACK_TABLE_CELL;

    /**
     * コンストラクタです。
     */
    public SetupMonitorAreaMesrInfoCustTermCL() {
        super(true);
        initialize();
    }

    /**
     * <p>[概 要] 初期化処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void initialize() {
        //機能IDを設定する
        this.setFunctionId(FUNCTION_ID);
        this.setTitle(FUNCTION_NAME);
        this.setContentPane(getMainPanel());
        this.setBounds(ClientUtil.getKeepRectangle(FUNCTION_ID, 782, 635));
        //フォーカスを設定する。
        this.setFocusTraversalPolicy(addFocus());
        //ポップアップメニューを設定する。
        this.getPopupMenuArea();
        this.getPopupMenuBil();
    }

    /**
     * <p>[概 要] フォーカスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return   フォーカストラヴァーサルポリシー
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
     * @return   パネル
     */
    private BasePanel getMainPanel() {
        if (mainPanel == null) {
            mainPanel = new BasePanel();
            mainPanel.setLayout(null);
            mainPanel.add(getAreaSetupPanel(), null);          // エリア設定パネルを設定します
            mainPanel.add(getEquipSetupPanel(), null);         // 設備パネルを設定します
            mainPanel.add(getBilKoPanel(), null);              // ビル(個別指定)設定パネルを設定します
            mainPanel.add(getEntryButton(), null);
            mainPanel.add(getCloseButton(), null);
            
        }
        return mainPanel;
    }

    /**
     * <p>[概 要] エリア設定パネルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return   エリア設定パネル
     */
    private BasePanel getAreaSetupPanel() {
        if (areaSetupPanel == null) {
            areaSetupPanel = new BasePanel();
            areaSetupPanel.setLayout(null);
            areaSetupPanel.setLocation(8, 5);
            areaSetupPanel.setSize(760, 263);
            // タイトルボーダー設定
            areaSetupPanel.setBorder(getAreaSetupTitleBorder());
            areaSetupPanel.add(getAreaComboBox(), null);
            areaSetupPanel.add(getAreaLabel(), null);
            areaSetupPanel.add(getPrefectureLabel(), null);
            areaSetupPanel.add(getScLabel(), null);
            areaSetupPanel.add(getAddButton(), null);
            areaSetupPanel.add(getPrefectureComboBox(), null);
            areaSetupPanel.add(getScComboBox(), null);
            // TODO JTable対応
            // areaSetupPanel.add(getAreaBufferTable(), null);
            // CWK2-0287SI4 修正開始
            // areaSetupPanel.add(getAreaTable(), null);
            // TODO JTable対応
            // areaSetupPanel.add(getAreaSetupTable(), null);
            // CWK2-0287SI4 修正終了
            areaSetupPanel.add(getBilSetupPanel(), null); // ビル設定パネルの取得

            // ヘッダのサイズ
            int[] columnWidth = {70, 70, 130};
            
            int tableWidth = 0;
            for(int i = 0; i < columnWidth.length; i++) {
                tableWidth += columnWidth[i];
            }

            // ヘッダーテーブル作成
            headerTable = createAreaSetupTable();

            BaseTableRowGroup columnHeader =
                    createColumnHeader(AREA_TABLE_COLUMN_SIZE, AREA_TABLE_COLUMN_HEDAER, 1);

            headerTable.setColumnHeader(columnHeader);
            headerTable.setLocation(403, 20);
            headerTable.setSize(tableWidth + WIDTH_SCROLL_BAR, 20);

            // ヘッダーテーブル用のスクロールペインを生成
            JScrollPane sPaneHeader =
                    new JScrollPane(JScrollPane.VERTICAL_SCROLLBAR_NEVER,
                            JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);
            sPaneHeader.setLocation(403, 20);
            sPaneHeader.setSize(tableWidth + WIDTH_SCROLL_BAR, 22);
            sPaneHeader.setVisible(true);
            sPaneHeader.setViewportView(headerTable);
            sPaneHeader.setBorder(new LineBorder(Color.BLACK, 0));
            // スクロールペインのスクロールバー表示領域の背景色を設定
            sPaneHeader.getViewport().setBackground(BaseColorConstants.BACK_WIDGETS);
            areaSetupPanel.add(sPaneHeader, null);

            areaSetupSPane = new JScrollPane(JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED,
                    JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);
            areaSetupSPane.setLocation(403, 40);
            // sPane.setSize(303, 105);
            areaSetupSPane.setSize(tableWidth + WIDTH_SCROLL_BAR, 84);
            areaSetupSPane.setBorder(new LineBorder(Color.BLACK, 0));
            areaSetupSPane.setViewport(new JViewport());
            areaSetupSPane.getViewport().setBackground(BaseColorConstants.BACK_WIDGETS);
            areaSetupSPane.setVisible(true);

            // テーブル作成
            getAreaSetupTable();

            // バッファテーブル作成
            getAreaBufferTable();
            
            areaSetupPanel.add(areaSetupSPane, null);

        }
        return areaSetupPanel;
    }


    /**
     * <p>[概 要] ビル設定パネルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return   ビル設定パネル
     */
    private BasePanel getBilSetupPanel() {
        if (bilSetupPanel == null) {
            bilSetupPanel = new BasePanel();
            bilSetupPanel.setLayout(null);
            bilSetupPanel.setBorder(getBilSetupTitleBorder());
            bilSetupPanel.setLocation(12, 124);
            bilSetupPanel.setSize(498, 134);
            //TODO JTable対応
//            bilSetupPanel.add(getBilBufferTable(), null);
            //CWK2-0287SI4 修正開始
//            bilSetupPanel.add(getBilTable(), null);
            //TODO JTable対応
//            bilSetupPanel.add(getBilSetupTable(), null);
            //CWK2-0287SI4 修正終了
            bilGroup = new ButtonGroup();
            bilSetupPanel.add(getAllBillRadioButton(), null);
            bilSetupPanel.add(getBillsisanRadioButton(), null);
            bilSetupPanel.add(getGyokakuRadioButton(), null);
            bilSetupPanel.add(getGyokakuLabel(), null);
            bilSetupPanel.add(getEquipBilRadioButton(), null);
            
            // ヘッダのサイズ
            int[] columnWidth = {30, 248, 30};
            
            int tableWidth = 0;
            for(int i = 0; i < columnWidth.length; i++) {
                tableWidth += columnWidth[i];
            }

            // ヘッダーテーブル作成
            headerTable = createBilSetupTable();

            BaseTableRowGroup columnHeader =
                    createColumnHeader(BIL_TABLE_COLUMN_SIZE, BIL_TABLE_COLUMN_HEDAER, 2);

            headerTable.setColumnHeader(columnHeader);
            headerTable.setLocation(159, 20);
            headerTable.setSize(tableWidth + WIDTH_SCROLL_BAR, 20);

            // ヘッダーテーブル用のスクロールペインを生成
            JScrollPane sPaneHeader =
                    new JScrollPane(JScrollPane.VERTICAL_SCROLLBAR_NEVER,
                            JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);
            sPaneHeader.setLocation(159, 20);
            sPaneHeader.setSize(tableWidth + WIDTH_SCROLL_BAR, 20);
            sPaneHeader.setVisible(true);
            sPaneHeader.setViewportView(headerTable);
            sPaneHeader.setBorder(new LineBorder(Color.BLACK, 0));
            // スクロールペインのスクロールバー表示領域の背景色を設定
            sPaneHeader.getViewport().setBackground(BaseColorConstants.BACK_WIDGETS);
            bilSetupPanel.add(sPaneHeader, null);

            bilSetupSPane = new JScrollPane(JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED,
                    JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);
            bilSetupSPane.setLocation(159, 40);
            bilSetupSPane.setSize(tableWidth + WIDTH_SCROLL_BAR, 80);
            bilSetupSPane.setBorder(new LineBorder(Color.BLACK, 0));
            bilSetupSPane.setViewport(new JViewport());
            bilSetupSPane.getViewport().setBackground(BaseColorConstants.BACK_WIDGETS);
            bilSetupSPane.setVisible(true);

            // テーブル作成
            getBilSetupTable();

            // バッファテーブル作成
            getBilBufferTable();
            
            bilSetupPanel.add(bilSetupSPane, null);
        }
        return bilSetupPanel;
    }


    /**
     * <p>[概 要] ビル(個別指定)設定パネルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return   ビル（個別）設定パネル
     */
    private BasePanel getBilKoPanel() {
        if (bilKoPanel == null) {
            bilKoPanel = new BasePanel();
            bilKoPanel.setLayout(null);
            bilKoPanel.setBorder(getBilKoTitleBorder());
            bilKoPanel.setLocation(8, 270);
            bilKoPanel.setSize(760, 164);
            bilKoPanel.add(getBilSeachButton(), null);
            bilKoPanel.add(getBilKoBufferTable(), null);
            bilKoPanel.add(getBilKoTable(), null);
            
            // ヘッダのサイズ
            int[] columnWidth = {70, 70, 130, 165, 250};
            
            int tableWidth = 0;
            for(int i = 0; i < columnWidth.length; i++) {
                tableWidth += columnWidth[i];
            }

            // ヘッダーテーブル作成
            headerTable = createBilKoTable();

            BaseTableRowGroup columnHeader =
                    createColumnHeader(BIL_KO_TABLE_COLUMN_SIZE, BIL_KO_TABLE_COLUMN_HEDAER, 3);

            headerTable.setColumnHeader(columnHeader);
            headerTable.setLocation(9, 50);
            headerTable.setSize(tableWidth + WIDTH_SCROLL_BAR, 20);

            // ヘッダーテーブル用のスクロールペインを生成
            JScrollPane sPaneHeader =
                    new JScrollPane(JScrollPane.VERTICAL_SCROLLBAR_NEVER,
                            JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);
            sPaneHeader.setLocation(9, 50);
            sPaneHeader.setSize(tableWidth + WIDTH_SCROLL_BAR, 20);
            sPaneHeader.setVisible(true);
            sPaneHeader.setViewportView(headerTable);
            sPaneHeader.setBorder(new LineBorder(Color.BLACK, 0));
            // スクロールペインのスクロールバー表示領域の背景色を設定
            sPaneHeader.getViewport().setBackground(BaseColorConstants.BACK_WIDGETS);
            bilKoPanel.add(sPaneHeader, null);

            bilKoSPane = new JScrollPane(JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED,
                    JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);
            bilKoSPane.setLocation(9, 70);
            bilKoSPane.setSize(tableWidth + WIDTH_SCROLL_BAR, 84);
            bilKoSPane.setBorder(new LineBorder(Color.BLACK, 0));
            bilKoSPane.setViewport(new JViewport());
            bilKoSPane.getViewport().setBackground(BaseColorConstants.BACK_WIDGETS);
            bilKoSPane.setVisible(true);

            // テーブル作成
            getBilSetupTable();

            // バッファテーブル作成
            getBilBufferTable();
            
            bilKoPanel.add(bilKoSPane, null);
        }
        return bilKoPanel;
    }


    /**
     * <p>[概 要] 設備設定パネルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return   設備設定パネル
     */
    private BasePanel getEquipSetupPanel() {
        if (equipSetupPanel == null) {
            equipSetupPanel = new BasePanel();
            equipSetupPanel.setLayout(null);
            equipSetupPanel.setBorder(getEquipSetupTitleBorder());
            equipSetupPanel.setLocation(8, 436);
            equipSetupPanel.setSize(427 + 333, 134);
            equipGroup = new ButtonGroup();
            equipSetupPanel.add(getAllequipRadioButton(), null);
            equipSetupPanel.add(getSetubisisanRadioButton(), null);
            //TODO JTable対応
            equipSetupPanel.add(getEquipBufferTable(), null);
            //CWK2-0287SI4 修正開始
//            equipSetupPanel.add(getEquipTable(), null);
            //TODO JTable対応
            equipSetupPanel.add(getEquipSetupTable(), null);
            //CWK2-0287SI4 修正終了
            
         // ヘッダのサイズ
            int[] columnWidth = {30, 248, 30};
            
            int tableWidth = 0;
            for(int i = 0; i < columnWidth.length; i++) {
                tableWidth += columnWidth[i];
            }

            // ヘッダーテーブル作成
            headerTable = createEquipSetupTable();

            BaseTableRowGroup columnHeader =
                    createColumnHeader(EQUIP_TABLE_COLUMN_SIZE, EQUIP_TABLE_COLUMN_HEDAER, 4);

            headerTable.setColumnHeader(columnHeader);
            headerTable.setLocation(88, 20);
            headerTable.setSize(tableWidth + WIDTH_SCROLL_BAR, 17);

            // ヘッダーテーブル用のスクロールペインを生成
            JScrollPane sPaneHeader =
                    new JScrollPane(JScrollPane.VERTICAL_SCROLLBAR_NEVER,
                            JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);
            sPaneHeader.setLocation(88, 20);
            sPaneHeader.setSize(tableWidth + WIDTH_SCROLL_BAR, 20);
            sPaneHeader.setVisible(true);
            sPaneHeader.setViewportView(headerTable);
            sPaneHeader.setBorder(new LineBorder(Color.BLACK, 0));
            // スクロールペインのスクロールバー表示領域の背景色を設定
            sPaneHeader.getViewport().setBackground(BaseColorConstants.BACK_WIDGETS);
            equipSetupPanel.add(sPaneHeader, null);

            equipSetupSPane = new JScrollPane(JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED,
                    JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);
            equipSetupSPane.setLocation(88, 40);
            equipSetupSPane.setSize(tableWidth + WIDTH_SCROLL_BAR, 80);
            equipSetupSPane.setBorder(new LineBorder(Color.BLACK, 0));
            equipSetupSPane.setViewport(new JViewport());
            equipSetupSPane.getViewport().setBackground(BaseColorConstants.BACK_WIDGETS);
            equipSetupSPane.setVisible(true);

            // テーブル作成
            getEquipSetupTable();

            // バッファテーブル作成
            getEquipBufferTable();
            
            equipSetupPanel.add(equipSetupSPane, null);
        }
        return equipSetupPanel;
    }


    /**
     * <p>[概 要] エリア設定タイトルボーダーを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return   エリア設定タイトルボーダー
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
     * @return   ビル設定タイトルボーダー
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
     * @return   ビル(個別指定)設定タイトルボーダー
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
     * @return   設備設定タイトルボーダー
     */
    private BaseTitledBorder getEquipSetupTitleBorder() {
        if (equipSetupTitleBorder == null) {
            equipSetupTitleBorder = new BaseTitledBorder("設備(資産管理会社指定)設定");
        }
        return equipSetupTitleBorder;
    }


    /**
     * <p>[概 要] エリアラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return   エリアラベル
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
     * @return   県域ラベル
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
     * @return   サービスセンターラベル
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
     * @return   エリアコンボボックス
     */
    private BaseComboBox getAreaComboBox() {
        if (areaComboBox == null) {
            areaComboBox = new BaseComboBox();
            areaComboBox.setLocation(123, 20);
            areaComboBox.setSize(90, 25);
            //CWK2-0287SI4 追加開始
            //エリアコンボボックスにアクションリスナを設定する
            areaComboBox.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {
                    // 県域コンボボックスに表示する値を取得する。
                    if (areaComboBox.getSelectedCode() != null) {
                        //追加ボタンを活性にする。
                        addButton.setEnabled(true);
                        getComboboxInfomation(SetteiCdConstants.REGION);
                    } else {
                        //追加ボタンを非活性にする。
                        addButton.setEnabled(false);
                        //県域,サービスセンタ,ビルを非活性にする
                        prefectureComboBox.setEnabled(false);
                        scComboBox.setEnabled(false);
                        //サービスセンタ,ビルの選択を０番目に設定
                        prefectureComboBox.setSelectedIndex(0);
                        scComboBox.setSelectedIndex(0);
                    }
                }
            });
            //CWK2-0287SI4 追加終了
        }
        return areaComboBox;
    }

    /**
     * <p>[概 要] 県域コンボボックスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return   県域コンボボックス
     */
    private BaseComboBox getPrefectureComboBox() {
        if (prefectureComboBox == null) {
            prefectureComboBox = new BaseComboBox();
            prefectureComboBox.setLocation(123, 50);
            prefectureComboBox.setSize(90, 25);
            //1行目に表示する空行を設定
            BaseComboBoxItem comboItem1 = new BaseComboBoxItem(null, null);
            prefectureComboBox.addBaseComboBoxItem(comboItem1);
            //CWK2-0287SI4 追加開始
            prefectureComboBox.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {
                    // サービスセンターコンボボックスに表示する値を取得する。
                    if (prefectureComboBox.getSelectedCode() != null) {
                        getComboboxInfomation(SetteiCdConstants.SC);
                    } else {
                        //サービスセンタ,ビルを非活性にする
                        scComboBox.setEnabled(false);
                        //サービスセンタ,ビルの選択を０番目に設定
                        scComboBox.setSelectedIndex(0);
                    }
                }
            });
            //CWK2-0287SI4 追加終了
        }
        return prefectureComboBox;
    }

    /**
     * <p>[概 要] サービスセンターコンボボックスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return   サービスセンターコンボボックス
     */
    private BaseComboBox getScComboBox() {
        if (scComboBox == null) {
            scComboBox = new BaseComboBox();
            scComboBox.setLocation(123, 80);
            scComboBox.setSize(150, 25);
            //1行目に表示する空行を設定
            BaseComboBoxItem comboItem1 = new BaseComboBoxItem(null, null);
            scComboBox.addBaseComboBoxItem(comboItem1);
        }
        return scComboBox;
    }

    /**
     * <p>[概 要] 全ビルラジオボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return   全ビルラジオボタン
     */
    private BaseRadioButton getAllBillRadioButton() {
        if (allBillRadioButton == null) {
            allBillRadioButton = new BaseRadioButton("全ビル");
            allBillRadioButton.setBounds(10, 20, 74, 21);
            allBillRadioButton.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {
                    //CWK2-0287SI4 修正開始
//                    if (allBillRadioButton.isSelected()) {
//                        //ビル情報取得処理を行う
//                        //ビルテーブルを非活性にする
//                        bilSetupTable.setEnabled(false);
//                        setCheckBoxEnabled(SetteiCdConstants.BUILDING, false);
//                    }
                    //ビルテーブル、ビルテーブル内のチェックボックスを非活性状態にする
                    setCheckBoxEnabled(getVisibleBilSetupTable(), false);
                    getVisibleBilSetupTable().repaint();
                    //CWK2-0287SI4 修正終了
                }
            });
            bilGroup.add(allBillRadioButton);
        }
        return allBillRadioButton;
    }

    /**
     * <p>[概 要] ビル資産ラジオボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return   ビル資産ラジオボタン
     */
    private BaseRadioButton getBillsisanRadioButton() {
        if (billsisanRadioButton == null) {
            billsisanRadioButton = new BaseRadioButton("ビル資産");
            billsisanRadioButton.setBounds(10, 40, 97, 21);
            billsisanRadioButton.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {
                    //CWK2-0287SI4 修正開始
//                    if (billsisanRadioButton.isSelected()) {
//                        //ビルテーブルを非活性にする
//                        setCheckBoxEnabled(SetteiCdConstants.BUILDING, true);
//                    }
                    //ビルテーブル、ビルテーブル内のチェックボックスを活性状態にする
                    setCheckBoxEnabled(getVisibleBilSetupTable(), true);
                    getVisibleBilSetupTable().repaint();
                    //CWK2-0287SI4 修正終了
                }
            });
            bilGroup.add(billsisanRadioButton);
        }
        return billsisanRadioButton;
    }

    /**
     * <p>[概 要] 設備資産ラジオボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return   設備資産ラジオボタン
     */
    private BaseRadioButton getEquipBilRadioButton() {
        if (equipBilRadioButton == null) {
            equipBilRadioButton = new BaseRadioButton("設備資産");
            equipBilRadioButton.setBounds(10, 60, 83, 21);
            equipBilRadioButton.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {
                    //CWK2-0287SI4 修正開始
//                    if (equipBilRadioButton.isSelected()) {
//                        //ビルテーブルを非活性にする
//                        setCheckBoxEnabled(SetteiCdConstants.BUILDING, true);
//                    }
                    //ビルテーブル、ビルテーブル内のチェックボックスを活性状態にする
                    setCheckBoxEnabled(getVisibleBilSetupTable(), true);
                    getVisibleBilSetupTable().repaint();
                    //CWK2-0287SI4 修正終了
                }
            });
            bilGroup.add(equipBilRadioButton);
        }
        return equipBilRadioButton;
    }
    /**
     * <p>[概 要] 業拡設備有りビルラジオボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return   業拡設備有りビルラジオボタン
     */
    private BaseRadioButton getGyokakuRadioButton() {
        if (gyokakuRadioButton == null) {
            gyokakuRadioButton = new BaseRadioButton("業拡設備有りビル");
            gyokakuRadioButton.setBounds(10, 80, 127, 20);
            gyokakuRadioButton.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {
                    //CWK2-0287SI4 修正開始
//                    if (gyokakuRadioButton.isSelected()) {
//                        //ビルテーブルを非活性にする
//                        bilSetupTable.setEnabled(false);
//                        setCheckBoxEnabled(SetteiCdConstants.BUILDING, false);
//                    }
                    //ビルテーブル、ビルテーブル内のチェックボックスを非活性状態にする
                    setCheckBoxEnabled(getVisibleBilSetupTable(), false);
                    getVisibleBilSetupTable().repaint();
                    //CWK2-0287SI4 修正終了
                }
            });

            bilGroup.add(gyokakuRadioButton);
        }
        return gyokakuRadioButton;
    }

    /**
     * <p>[概 要] 全設備ラジオボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return   全設備ラジオボタン
     */
    private BaseRadioButton getAllequipRadioButton() {
        if (allequipRadioButton == null) {
            allequipRadioButton = new BaseRadioButton("全設備");
            allequipRadioButton.setBounds(10, 20, 76, 25);
            allequipRadioButton.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {
                    //CWK2-0287SI4 修正開始
//                    if (allequipRadioButton.isSelected()) {
//                        //設備テーブルを非活性にする
//                        bilSetupTable.setEnabled(false);
//                        setCheckBoxEnabled(SetteiCdConstants.EQUIPMENT, false);
//                    }
                    //設備テーブル、設備テーブル内のチェックボックスを非活性状態にする
                    setCheckBoxEnabled(getVisibleEquipSetupTable(), false);
                    getVisibleEquipSetupTable().repaint();
                    //CWK2-0287SI4 修正終了
                }
            });
            equipGroup.add(allequipRadioButton);
        }
        return allequipRadioButton;
    }

    /**
     * <p>[概 要] 設備資産ラジオボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return   設備資産ラジオボタン
     */
    private BaseRadioButton getSetubisisanRadioButton() {
        if (setubisisanRadioButton == null) {
            setubisisanRadioButton = new BaseRadioButton("設備資産");
            setubisisanRadioButton.setBounds(10, 40, 76, 25);
            setubisisanRadioButton.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {
                    //CWK2-0287SI4 修正開始
//                    if (setubisisanRadioButton.isSelected()) {
//                        //設備テーブルを非活性にする
//                        bilSetupTable.setEnabled(false);
//                        setCheckBoxEnabled(SetteiCdConstants.EQUIPMENT, true);
//                    }
                    //設備テーブル、設備テーブル内のチェックボックスを活性状態にする
                    setCheckBoxEnabled(getVisibleEquipSetupTable(), true);
                    getVisibleEquipSetupTable().repaint();
                    //CWK2-0287SI4 修正終了
                }
            });
            equipGroup.add(setubisisanRadioButton);
        }
        return setubisisanRadioButton;
    }

    /**
     * <p>[概 要] 監視対象外設備含むラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return   監視対象外設備含むラベル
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
     * <p>[概 要] 追加ボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return   追加ボタン
     */
    private BaseButton getAddButton() {
        if (addButton == null) {
            addButton = new BaseButton("追加");
            addButton.setLocation(283, 55);
            //追加ボタンを非活性にする。
            addButton.setEnabled(false);
            addButton.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {
                    // 重複チェック処理で重複が存在しなかった場合テーブルに追加処理を実行
                    if (checkRepeatAreaSetupTable(editComboForRepeatAreaSetupTable())) {
                        addAreaSetupTable();
                    }
                }
            });
        }
        return addButton;
    }

    /**
     * <p>[概 要] ビル検索ボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return   ビル検索ボタン
     */
    private BaseButton getBilSeachButton() {
        if (bilSeachButton == null) {
            bilSeachButton = new BaseButton("ビル検索");
            bilSeachButton.setLocation(10, 20);
            bilSeachButton.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {
                    // ビル検索情報取得処理を呼び出す。
                    openBillSearchScreen();
                }
            });
        }
        return bilSeachButton;
    }
    /**
     * <p>[概 要] 登録ボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return   登録ボタン
     */
    private BaseButton getEntryButton() {
        if (entryButton == null) {
            entryButton = new BaseButton("登録");
            entryButton.setLocation(10, 573);
            entryButton.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {
                    //重複チェックを行い、登録用配列にセット
                    checkAreaRepeat();
                    //その他のチェックを行い、チェックOKの場合登録処理を行う
                    if (checkEntrySetupMonitorArea()) {
                        //警報確認設定チェックを行う
                        checkEntryTsKakuArea();
                    }
                }
            });
        }
        return entryButton;
    }

    /**
     * <p>[概 要] 閉じるボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return   閉じるボタン
     */
    private BaseButton getCloseButton() {
        if (closeButton == null) {
            closeButton = new BaseButton("閉じる");
            closeButton.setLocation(656, 573);
            closeButton.addActionListener(new CloseButtonActionAdapter(this));
        }
        return closeButton;
    }

    /**
     * <p>[概 要] エリアテーブルのコンテキストポップアップメニューを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return   エリアビルポップアップメニュー
     */
    private BasePopupMenu getPopupMenuArea() {
        if (popupMenuArea  == null) {
            removeMenuItm = new BaseMenuItem("削除");
            removeMenuItm.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {
                    removeAreaSetupInfo(1);
                }
            });
            popupMenuArea = new BasePopupMenu();
            popupMenuArea.add(removeMenuItm);
        }
        return popupMenuArea;
    }

    /**
     * <p>[概 要] ビルテーブルコンテキストポップアップメニューを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return   ビルポップアップメニュー
     */
    private BasePopupMenu getPopupMenuBil() {
        if (popupMenuBil  == null) {
            removeMenuItm = new BaseMenuItem("削除");
            removeMenuItm.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {
                    removeAreaSetupInfo(2);
                }
            });
            popupMenuBil = new BasePopupMenu();
            popupMenuBil.add(removeMenuItm);
        }
        return popupMenuBil;
    }

    /**
     * <p>[概 要] ダイアログを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param    dialogMessageId   メッセージID
     * @param    dialogMessageType メッセージタイプ
     * @param    dialogMessage     ダイアログ表示メッセージ
     * @param    buttonKind        ボタン種別
     * @return   ダイアログ
     */
    private BaseDialog getDialog(String    dialogMessageId,
                                  int       dialogMessageType,
                                  int       buttonKind,
                                  String[]  dialogMessage) {


        //ダイアログの取得
        BaseDialog commonDialog = BaseDialog.createDialog(this,
                                                          this.getTitle(),
                                                          null,
                                                          buttonKind,
                                                          dialogMessageType,
                                                          dialogMessageId,
                                                          dialogMessage
                                                          );
        return commonDialog;
    }

    /**
     * <p>[概 要] エリア設定テーブルにエリアを追加する処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void addAreaSetupTable() {

        SetupMonitorAreaMesrInfoCustTermBO bo = new SetupMonitorAreaMesrInfoCustTermBO();

        //ブロック支店
        bo.setSitenNm(areaComboBox.getSelectedItem().toString());
        bo.setSitenCd(Integer.parseInt(areaComboBox.getSelectedCode().toString()));

        //県域支店
        if (prefectureComboBox.getSelectedCode() != null) {
            bo.setEigyoNm(prefectureComboBox.getSelectedItem().toString());
            bo.setEigyoCd(Integer.parseInt(prefectureComboBox.getSelectedCode().toString()));
        } else {
            bo.setEigyoNm("");
            bo.setEigyoCd(0);
        }
        //サービスセンタ
        if (scComboBox.getSelectedCode() != null) {
            bo.setScNm(scComboBox.getSelectedItem().toString());
            bo.setScCd(Integer.parseInt(scComboBox.getSelectedCode().toString()));
        } else {
            bo.setScNm("");
            bo.setScCd(0);
        }

        //エリアテーブルに行を追加する
        //CWK2-0287SI4修正開始
//        areaSetupTable.compareAdditionTableRowGroup(makeGroup(bo, 2, 0));
        getVisibleAreaSetupTable().compareAdditionTableRowGroup(makeGroup(bo, 2, 0));
        //CWK2-0287SI4 修正終了

    }


    /**
     * <p>[概 要] エリア、県域、サービスセンタ、ビルコンボボックスの情報を追加チェック用に編集します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return   編集した追加データ
     */
    private SetupMonitorAreaMesrInfoCustTermBO editComboForRepeatAreaSetupTable() {

        SetupMonitorAreaMesrInfoCustTermBO editBo = new SetupMonitorAreaMesrInfoCustTermBO();

        //エリアコンボボックスに値をセット
        editBo.setSitenCd(Integer.parseInt(areaComboBox.getSelectedCode().toString()));

        //県域コンボボックスが選択されていない場合、nullが入っているので、"0"をセットする(nullポインタエラー避け)
        if (prefectureComboBox.getSelectedCode() == null) {
            editBo.setEigyoCd(0);
        } else {
            editBo.setEigyoCd(Integer.parseInt(prefectureComboBox.getSelectedCode()));
        }

        //サービスセンタコンボボックスが選択されていない場合、nullが入っているので、"0"をセットする(nullポインタエラー避け)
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
     * @param    addData  追加データ
     * @return   追加有無フラグ
     */
    private boolean checkRepeatAreaSetupTable(SetupMonitorAreaMesrInfoCustTermBO addData) {

        boolean retCode    = true;   //リターンコード

        //エリアテーブルからデータソースを取得
        //CWK2-0287SI4 修正開始
//        BaseTableDataModel tableDataModel = (BaseTableDataModel) areaSetupTable.getDataSource();
        //TODO JTable対応
//        BaseTableDataModel tableDataModel = (BaseTableDataModel)getVisibleAreaSetupTable().getDataSource();
        BaseJTableDataModel tableDataModel = (BaseJTableDataModel)getVisibleAreaSetupTable().getModel();
        //CWK2-0287SI4 修正終了

        //編集処理
        int numRows = tableDataModel.getNumRows();
        //TODO JTable対応
//        for (int i = 1; i < numRows; i++) {
        for (int i = 0; i < numRows; i++) {
            //テーブルの詳細テーブル行を1件取得する。
            IBaseTableRow tableRow = tableDataModel.getTableRow(i);
            IBaseTableRowGroup group = tableRow.getTableRowGroup();


            //同一のレコードが存在する場合、追加を行わない
            if (group.getTableRow(0).getValueAt(3).equals(Integer.toString(addData.getSitenCd()))
                 && group.getTableRow(0).getValueAt(4).equals(Integer.toString(addData.getEigyoCd()))
                 && group.getTableRow(0).getValueAt(5).equals(Integer.toString(addData.getScCd()))) {
                retCode =  false;
            }
        }
        return retCode;

    }

    /**
     * <p>[概 要] 追加する行がビル(個別指定)設定テーブルに存在するかどうかチェック処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param    addData  追加データ
     * @return   追加有無フラグ
     */
    private boolean checkRepeatbilKoTable(SetupMonitorAreaMesrInfoCustTermBO addData) {

        boolean retCode    = true;   //リターンコード

        //エリアテーブルからデータソースを取得
        //CWK2-0287SI4 修正開始
//        BaseTableDataModel tableDataModel = (BaseTableDataModel) bilKoTable.getDataSource();
        //TODO JTable対応
//        BaseTableDataModel tableDataModel = (BaseTableDataModel) getVisibleBilKoTable().getDataSource();
        BaseJTableDataModel tableDataModel = (BaseJTableDataModel) getVisibleBilKoTable().getModel();
        //CWK2-0287SI4 修正終了

        //編集処理
        int numRows = tableDataModel.getNumRows();

        if (addData.getBillId() != null) {
            //TODO JTable対応
//            for (int i = 1; i < numRows; i++) {
            for (int i = 0; i < numRows; i++) {
                //テーブルの詳細テーブル行を1件取得する。
                IBaseTableRow tableRow = tableDataModel.getTableRow(i);
                IBaseTableRowGroup group = tableRow.getTableRowGroup();


                //同一のレコードが存在する場合、追加を行わない
                if (group.getTableRow(0).getValueAt(5).equals(Integer.toString(addData.getSitenCd()))
                     && group.getTableRow(0).getValueAt(6).equals(Integer.toString(addData.getEigyoCd()))
                     && group.getTableRow(0).getValueAt(7).equals(Integer.toString(addData.getScCd()))
                     && group.getTableRow(0).getValueAt(8).toString().trim().equals(addData.getBillId().toString())) {

                    retCode =  false;
                }
            }
        } else {
            //ビルが取得できなかった場合、追加を行わない
            retCode =  false;
        }
        return retCode;

    }

    /**
     * <p>[概 要] エリア設定コンボボックスの値を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param    areaComboDetail  エリアコンボボックス詳細行
     */
    private void setAreaComboBoxItem(List areaComboDetail) {
        //エリアコンボボックスをクリアする
        areaComboBox.removeAllItems();

        //エリアコンボボックスを活性化する
        areaComboBox.setEnabled(true);
        //県域,サービスセンタ,ビルを非活性にする
        prefectureComboBox.setEnabled(false);
        scComboBox.setEnabled(false);

        //1行目に表示する空行を設定
        BaseComboBoxItem comboItem1 = new BaseComboBoxItem(null, null);
        areaComboBox.addBaseComboBoxItem(comboItem1);
      for (int i = 0; i < areaComboDetail.size(); i++) {
          //コンボボックスにセットするエリアを1件取得
          SetupMonitorAreaMesrInfoCustTermBO detail = (SetupMonitorAreaMesrInfoCustTermBO)areaComboDetail.get(i);
          //コンボボックスにエリアをセットする
          BaseComboBoxItem comboItem = new BaseComboBoxItem(detail.getSitenNm(), Integer.toString(detail.getSitenCd()));

          areaComboBox.addBaseComboBoxItem(comboItem);
      }
    }

    /**
     * <p>[概 要] 県域コンボボックスにアイテムを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param    eigyoComboDetail  エリアコンボボックス詳細行
     */
    private void setPrefectureComboBoxItem(List eigyoComboDetail) {
        //県域コンボボックスをクリアする
        prefectureComboBox.removeAllItems();
        //県域コンボボックスを活性化する
        prefectureComboBox.setEnabled(true);

        //1行目に表示する空行を設定
        BaseComboBoxItem comboItem1 = new BaseComboBoxItem(null, null);
        prefectureComboBox.addBaseComboBoxItem(comboItem1);
        for (int i = 0; i < eigyoComboDetail.size(); i++) {
            //コンボボックスにセットするエリアを1件取得
            SetupMonitorAreaMesrInfoCustTermBO detail = (SetupMonitorAreaMesrInfoCustTermBO)eigyoComboDetail.get(i);
            //コンボボックスにエリアをセットする
            BaseComboBoxItem comboItem
                = new BaseComboBoxItem(detail.getEigyoNm(), Integer.toString(detail.getEigyoCd()));

            prefectureComboBox.addBaseComboBoxItem(comboItem);
        }
    }

    /**
     * <p>[概 要] サービスセンターコンボボックスにアイテムを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param    scComboDetail サービスセンタコンボボックス詳細行
     */
    private void setScComboboxItem(List scComboDetail) {
        //サービスセンタコンボボックスをクリアする
        scComboBox.removeAllItems();
        //サービスセンタコンボボックスを活性化にする
        scComboBox.setEnabled(true);

        //1行目に表示する空行を設定
        BaseComboBoxItem comboItem1 = new BaseComboBoxItem(null, null);
        scComboBox.addBaseComboBoxItem(comboItem1);
        for (int i = 0; i < scComboDetail.size(); i++) {
            //コンボボックスにセットするエリアを1件取得
            SetupMonitorAreaMesrInfoCustTermBO detail = (SetupMonitorAreaMesrInfoCustTermBO)scComboDetail.get(i);
            //コンボボックスにエリアをセットする
            BaseComboBoxItem comboItem
                = new BaseComboBoxItem(detail.getScNm(), Integer.toString(detail.getScCd()));

            scComboBox.addBaseComboBoxItem(comboItem);

        }
    }

    /**
     * <p>[概 要] エリアバッファテーブルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return   バッファテーブル
     */
    // TODO JTable対応
//    private BaseTable getAreaBufferTable() {
    private BaseJTable getAreaBufferTable() {

        if (areaBufferTable == null) {
            //CWK2-0287SI4 修正開始
//            areaBufferTable = getAreaSetupTable();
            areaBufferTable = createAreaSetupTable();
//            areaBufferTable.setLocation(403, 39);
//            areaSetupTable.setSize(303, 80);
            //TODO
            areaSetupTable.setLocation(0, 0);
            //CWK2-0287SI4 修正終了
        }
        return areaBufferTable;
    }


    /**
     * <p>[概 要] エリア設定テーブルを返します。</p>
     * <p>[詳 細] 必ずカラムヘッダーを設定して下さい。</p>
     * <p>[備 考] 特にありません。</p>
     * @return   テーブル
     */
    //CWK2-0287SI4 修正開始
//    private BaseTable getAreaTable() {
    // TODO JTable対応
//    private BaseTable getAreaSetupTable() {
    private BaseJTable getAreaSetupTable() {
    //CWK2-0287SI4 修正終了
        if (areaSetupTable == null) {
            //CWK2-0287SI4 修正開始
//            areaSetupTable = getAreaSetupTable();
            areaSetupTable = createAreaSetupTable();
            //TODO
            areaSetupTable.setLocation(0, 0);
            //CWK2-0287SI4 修正終了
            areaSetupTable.setVisible(false);
            
        }
        return areaSetupTable;
    }

    /**
     * <p>[概 要] ビルバッファテーブルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return   バッファテーブル
     */
    //TODO JTable対応
//    private BaseTable getBilBufferTable() {
    private BaseJTable getBilBufferTable() {

        if (bilBufferTable == null) {
            //CWK2-0287SI4 修正開始
//            bilBufferTable = getBilSetupTable();
            bilBufferTable = createBilSetupTable();
            //TODO JTable対応
            bilBufferTable.setLocation(0, 0);
            //CWK2-0287SI4 修正終了
        }
        return bilBufferTable;
    }

    /**
     * <p>[概 要] ビルテーブルを返します。</p>
     * <p>[詳 細] 必ずカラムヘッダーを設定して下さい。</p>
     * <p>[備 考] 特にありません。</p>
     * @return   テーブル
     */
    //CWK2-0287SI4 修正開始
//    private BaseTable getBilTable() {
    //TODO JTable対応
//    private BaseTable getBilSetupTable() {
    private BaseJTable getBilSetupTable() {
    //CWK2-0287SI4 修正終了
        if (bilSetupTable == null) {
            //CWK2-0287SI4 修正開始
//            bilSetupTable = getBilSetupTable();
            bilSetupTable = createBilSetupTable();
            //TODO JTable対応
            bilSetupTable.setLocation(0, 0);
            //CWK2-0287SI4 修正終了
            bilSetupTable.setVisible(false);
        }
        return bilSetupTable;
    }

    /**
     * <p>[概 要] ビル(個別指定)設定バッファテーブルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return   バッファテーブル
     */
    //TODO JTable対応
//    private BaseTable getBilKoBufferTable() {
    private BaseJTable getBilKoBufferTable() {

        if (bilKoBufferTable == null) {
            //CWK2-0287SI4 修正開始
//            bilKoBufferTable = getBilKoSetupTable();
            bilKoBufferTable = createBilKoTable();
            //CWK2-0287SI4 修正終了
        }
        return bilKoBufferTable;
    }


    /**
     * <p>[概 要] ビル(個別指定)設定テーブルを返します。</p>
     * <p>[詳 細] 必ずカラムヘッダーを設定して下さい。</p>
     * <p>[備 考] 特にありません。</p>
     * @return   ビル(個別指定)設定テーブル
     */
    //TODO JTable対応
//    private BaseTable getBilKoTable() {
    private BaseJTable getBilKoTable() {

        if (bilKoTable == null) {
            //CWK2-0287SI4 修正開始
//            bilKoTable = getBilKoSetupTable();
            bilKoTable = createBilKoTable();
            //CWK2-0287SI4 修正終了
            bilKoTable.setVisible(false);
        }
        return bilKoTable;
    }

    /**
     * <p>[概 要] 設備設定バッファテーブルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return   バッファテーブル
     */
    //TODO JTable対応
//    private BaseTable getEquipBufferTable() {
    private BaseJTable getEquipBufferTable() {

        if (equipBufferTable == null) {
            //CWK2-0287SI4 修正開始
//            equipBufferTable = getEquipSetupTable();
            equipBufferTable = createEquipSetupTable();
            //CWK2-0287SI4 修正終了
        }
        return equipBufferTable;
    }

    /**
     * <p>[概 要] 設備設定テーブルを返します。</p>
     * <p>[詳 細] 必ずカラムヘッダーを設定して下さい。</p>
     * <p>[備 考] 特にありません。</p>
     * @return   ビル(個別指定)設定テーブル
     */
    //CWK2-0287SI4 修正開始
//    private BaseTable getEquipTable() {
    //TODO JTable対応
//    private BaseTable getEquipSetupTable() {
    private BaseJTable getEquipSetupTable() {
    //CWK2-0287SI4 修正終了

        if (equipSetupTable == null) {
            //CWK2-0287SI4 修正開始
//            equipSetupTable = getEquipSetupTable();
            equipSetupTable = createEquipSetupTable();
            //CWK2-0287SI4 修正終了
            equipSetupTable.setVisible(false);
        }
        return equipSetupTable;
    }

    /**
     * <p>[概 要] エリア設定テーブルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return   エリア設定テーブル
     */
    //CWK2-0287SI4 修正開始
//    private BaseTable getAreaSetupTable() {
    // TODO JTable対応
//    private BaseTable createAreaSetupTable() {
    private BaseJTable createAreaSetupTable() {
    //CWK2-0287SI4 修正終了
        
        // TODO JTable対応
        // テーブルの生成
//        BaseTable table = new BaseTable();
        BaseJTableDataModel model = new BaseJTableDataModel();
        // 列幅
        int[] columnWidth = {70, 70, 130};
        BaseJTable table = new BaseJTable(model, columnWidth);

        // TODO JTable対応開始
        // 選択状態を暗くする
//        table.getCellAreaHandler().setTableCellInfo(new BaseTableCellInfo());

//        // カラムヘッダ行グループの生成
//        BaseTableRowGroup columnHeader = new BaseTableRowGroup(AREA_TABLE_COLUMN_SIZE);
//        
//        //垂直スクロールバーを必要なときに設定
//        table.setVertSBDisplay(JCTableEnum.SCROLLBAR_AS_NEEDED);
//
//        // カラムヘッダ行の生成
//        BaseTableRow colRow = new BaseTableRow(AREA_TABLE_COLUMN_SIZE);
//        
//        BaseJTableCellStyle cellStyle = new BaseJTableCellStyle();
//        
//        for (int rowloop = 0; rowloop < AREA_TABLE_COLUMN_SIZE; rowloop++) {
//            // カラムヘッダセルの値を設定
//            colRow.setValueAt(AREA_TABLE_COLUMN_HEDAER[rowloop], rowloop);
////            colRow.setCellStyleAt(getCellStyle(JLabel.CENTER, 0, 1), rowloop);    //セルスタイルの設定
//            
//            cellStyle = getCellStyle(JLabel.CENTER, 0, 1);
//            //JTable 対応
//            cellStyle.setBackground(new Color(205, 205,205));
//            
//            colRow.setJTableCellStyleAt(cellStyle, rowloop);    //セルスタイルの設定
//        }
//        // カラムヘッダ行グループに追加する
//        columnHeader.addTableRow(colRow);
////        // 列幅
////        int[] columnWidth = {70, 70, 130, 0 };
//        
//        // テーブルへヘッダ行の設定
////        table.setColumnHeader(columnHeader, columnWidth);
//        table.setColumnHeader(columnHeader);
        
        // テーブルの設定
        table.setEnabled(true);
//        table.setLocation(403, 20);
//        table.setSize(303, 105);
        // コンパレータを設定
        table.setComparator(new DataCompare());
        // 行の高さ設定
        table.setRowHeight(21);
        
        //マウスリスナーを登録する
        AreaSetupTableMouseListener mouseListener = new AreaSetupTableMouseListener();
        table.addMouseListener(mouseListener);

        table.repaint();
        
        return table;
    }



    /**
     * <p>[概 要] ビル(個別指定)設定テーブルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return   ビル(個別指定)設定テーブル
     */
    //CWK2-0287SI4 修正開始
//    private BaseTable getBilKoSetupTable() {
    // TODO JTable対応
//    private BaseTable createBilKoTable() {
    private BaseJTable createBilKoTable() {
    //CWK2-0287SI4 修正終了
        
        // TODO JTable対応 開始
        // テーブルの生成
//        BaseTable table = new BaseTable();
        BaseJTableDataModel model = new BaseJTableDataModel();
        // 列幅
        int[] columnWidth = {70, 70, 130, 165, 250};
        BaseJTable table = new BaseJTable(model, columnWidth);
        
//        // 選択状態を暗くする
//        table.getCellAreaHandler().setTableCellInfo(new BaseTableCellInfo());
        

//        // カラムヘッダ行グループの生成
//        BaseTableRowGroup columnHeader = new BaseTableRowGroup(BIL_KO_TABLE_COLUMN_SIZE);
//        
////        //垂直スクロールバーを必要なときに設定
////        table.setVertSBDisplay(JCTableEnum.SCROLLBAR_AS_NEEDED);
//
//        // カラムヘッダ行の生成
//        BaseTableRow colRow = new BaseTableRow(BIL_KO_TABLE_COLUMN_SIZE);
//        BaseJTableCellStyle cellStyle = new BaseJTableCellStyle();
//        for (int rowloop = 0; rowloop < BIL_KO_TABLE_COLUMN_SIZE; rowloop++) {
//            // カラムヘッダセルの値を設定
//            colRow.setValueAt(BIL_KO_TABLE_COLUMN_HEDAER[rowloop], rowloop);
//            cellStyle = getCellStyle(JLabel.CENTER, 0, 1);
//            cellStyle.setBackground(new Color(205, 205,205));
//            colRow.setJTableCellStyleAt(cellStyle, rowloop);
////            colRow.setJTableCellStyleAt(getCellStyle(JLabel.CENTER, 0, 1), rowloop);    //セルスタイルの設定
//        }
//        // カラムヘッダ行グループに追加する
//        columnHeader.addTableRow(colRow);
////        // 列幅
////        int[] columnWidth = {70, 70, 130, 165, 250, 0 };
//        // テーブルへヘッダ行の設定
////        table.setColumnHeader(columnHeader, columnWidth);
//        table.setColumnHeader(columnHeader);

        // テーブルの設定
        table.setEnabled(true);
//        table.setBounds(10, 50, 790, 105);
        table.setBounds(10, 50, 750, 105);
        // 行の高さ設定
        table.setRowHeight(20);
        
     // TODO JTable対応 終了

        //マウスリスナーを登録する
        BilKoTableMouseListener mouseListener = new BilKoTableMouseListener();
        table.addMouseListener(mouseListener);

        table.repaint();
        return table;
    }


    /**
     * <p>[概 要] ビル設定テーブルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return   ビル設定テーブル
     */
    //CWK2-0287SI4 修正開始
//    private BaseTable getBilSetupTable() {
    //TODO JTable対応
//    private BaseTable createBilSetupTable() {
    //CWK2-0287SI4 修正終了
    private BaseJTable createBilSetupTable() {
        // テーブルの生成
//        BaseTable table = new BaseTable();
        
        BaseJTableDataModel model = new BaseJTableDataModel();
        int[] columnWidth = {30, 248, 30};
//        BaseJTable table = new BaseJTable(model, columnWidth);
        
        //TODO JTable対応
        BaseJTable table = new BaseJTable(model, columnWidth) {
            @Override
            public Class<?> getColumnClass(int columnIndex){
                if(columnIndex == 0) return Boolean.class;
                return super.getColumnClass(columnIndex);
            }
        };
        
        //TODO JTable対応 開始
//        // カラムヘッダ行グループの生成
//        BaseTableRowGroup columnHeader = new BaseTableRowGroup(BIL_TABLE_COLUMN_SIZE);
//        
//        //垂直スクロールバーを必要なときに設定
//        table.setVertSBDisplay(JCTableEnum.SCROLLBAR_AS_NEEDED);
//        //選択できない状態にする
//        table.setSelectionPolicy(JCTableEnum.SELECT_NONE);
//
//        // カラムヘッダ行の生成
//        BaseTableRow colRow = new BaseTableRow(BIL_TABLE_COLUMN_SIZE);
//        BaseJTableCellStyle cellStyle = new BaseJTableCellStyle();
//        for (int rowloop = 0; rowloop < BIL_TABLE_COLUMN_SIZE; rowloop++) {
//            // カラムヘッダセルの値を設定
//            colRow.setValueAt(BIL_TABLE_COLUMN_HEDAER[rowloop], rowloop);
//            cellStyle = getCellStyle(JLabel.CENTER, 0, 1);
//            cellStyle.setBackground(new Color(205, 205,205));
//            colRow.setJTableCellStyleAt(cellStyle, rowloop);
////            colRow.setJTableCellStyleAt(getCellStyle(JLabel.CENTER, 0, 1), rowloop);    //セルスタイルの設定
//        }
//        // カラムヘッダ行グループに追加する
//        columnHeader.addTableRow(colRow);
////        // 列幅
////        int[] columnWidth = {30, 248, 30, 0 };
//        // テーブルへヘッダ行の設定
////        table.setColumnHeader(columnHeader, columnWidth);
//        table.setColumnHeader(columnHeader);
////        //テーブルヘッダの高さを設定
////        table.setPixelHeight(JCTableEnum.ALL, 21);

        // テーブルの設定
        table.setEnabled(true);
//        table.setLocation(159, 20);
//        table.setSize(331, 105);
        // 行の高さ設定
        table.setRowHeight(20);
        
        //マウスリスナーを登録する
        BilSetupTableMouseListener mouseListener = new BilSetupTableMouseListener();
        table.addMouseListener(mouseListener);

        table.repaint();
        return table;
    }

    /**
     * <p>[概 要] 設備設定テーブルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return   設備設定テーブル
     */
    //CWK2-0287SI4 修正開始
//    private BaseTable getEquipSetupTable() {
    //TODO JTable対応 開始
//    private BaseTable createEquipSetupTable() {
    private BaseJTable createEquipSetupTable() {
    //CWK2-0287SI4 修正終了
        // テーブルの生成
//        BaseTable table = new BaseTable();
        BaseJTableDataModel model = new BaseJTableDataModel();
        int[] columnWidth = {30, 248, 30};
        BaseJTable table = new BaseJTable(model, columnWidth);
        //JTable対応
//        // カラムヘッダ行グループの生成
//        BaseTableRowGroup columnHeader = new BaseTableRowGroup(EQUIP_TABLE_COLUMN_SIZE);
//        
////        //垂直スクロールバーを必要なときに設定
////        table.setVertSBDisplay(JCTableEnum.SCROLLBAR_AS_NEEDED);
////        //選択できない状態にする
////        table.setSelectionPolicy(JCTableEnum.SELECT_NONE);
//
//        // カラムヘッダ行の生成
//        BaseTableRow colRow = new BaseTableRow(EQUIP_TABLE_COLUMN_SIZE);
//        //JTable対応
//        BaseJTableCellStyle cellStyle = new BaseJTableCellStyle();
//        for (int rowloop = 0; rowloop < EQUIP_TABLE_COLUMN_SIZE; rowloop++) {
//            // カラムヘッダセルの値を設定
//            colRow.setValueAt(EQUIP_TABLE_COLUMN_HEDAER[rowloop], rowloop);
//            cellStyle = getCellStyle(JLabel.CENTER, 0, 1);
//            cellStyle.setBackground(new Color(205, 205,205));
//            colRow.setJTableCellStyleAt(cellStyle, rowloop);
////            colRow.setJTableCellStyleAt(getCellStyle(JLabel.CENTER, 0, 1), rowloop);    //セルスタイルの設定
//        }
//        // カラムヘッダ行グループに追加する
//        columnHeader.addTableRow(colRow);
////        // 列幅
////        int[] columnWidth = {30, 248, 30, 0 };
//        //  テーブルへヘッダ行の設定
////        table.setColumnHeader(columnHeader, columnWidth);
//        table.setColumnHeader(columnHeader);
//        //テーブルヘッダの高さを設定
//        table.setPixelHeight(JCTableEnum.ALL, 21);

        // テーブルの設定
        table.setEnabled(true);
//        table.setLocation(88, 20);
//        table.setSize(327, 105);
        // 行の高さ設定
        table.setRowHeight(20);
      //TODO JTable対応 終了
        
        EquipSetupTableMouseListener mouseListener = new EquipSetupTableMouseListener();
        table.addMouseListener(mouseListener);

        table.repaint();
        return table;
    }

    /**
     * <p>[概 要] エリア設定テーブルの行グループを作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param    row        行データ
     * @param    colorStyle カラー設定
     * @param    bilType    ビルタイプ(0:エリア～ビル設定  1:ビル(個別指定)設定)
     * @return   行グループオブジェクト
     */
    private BaseTableRowGroup makeGroup(SetupMonitorAreaMesrInfoCustTermBO row, int colorStyle, int bilType) {

        PopupTableRowGroup detailRowGroup = null;
        if (bilType == 1) {
            detailRowGroup = new PopupTableRowGroup(BIL_KO_TABLE_COLUMN_SIZE);
        } else {
            detailRowGroup = new PopupTableRowGroup(AREA_TABLE_COLUMN_SIZE);
        }

        //グループ行内ループ
        BaseTableRow detailRow = null;
        if (bilType == 1) {
            detailRow = new BaseTableRow(BIL_KO_TABLE_COLUMN_SIZE);
        } else {
            detailRow = new BaseTableRow(AREA_TABLE_COLUMN_SIZE);
        }
        int columnCount = 0;
        detailRow.setValueAt(row.getSitenNm(), columnCount++);                         //エリア名称を設定
        detailRow.setValueAt(row.getEigyoNm(), columnCount++);                         //県域名称を設定
        detailRow.setValueAt(row.getScNm(), columnCount++);                            //サービスセンタ名称を設定
        if (bilType == 1) {
            if (row.getBillNm() == null) {
                detailRow.setValueAt(null, columnCount++);                             //ビル名称を設定
            } else {
                detailRow.setValueAt(row.getBlRank() + row.getBillNm(), columnCount++); //ビル名称を設定
            }
            detailRow.setValueAt(row.getSisnkaiNm(), columnCount++);                    //資産管理会社名称を設定
        }
        detailRow.setValueAt(Integer.toString(row.getSitenCd()), columnCount++);        //エリアCDを設定(隠し項目)
        detailRow.setValueAt(Integer.toString(row.getEigyoCd()), columnCount++);        //県域CDを設定(隠し項目)
        detailRow.setValueAt(Integer.toString(row.getScCd()), columnCount++);           //サービスセンタCDを設定(隠し項目)
        if (bilType == 1) {
            detailRow.setValueAt(row.getBillId(), columnCount++);                       //ビルIDを設定
        }

        //列ループ
        for (int rowloop = 0; rowloop < AREA_TABLE_COLUMN_SIZE; rowloop++) {
            
            //TODO JTable対応
            //行にスタイルを設定
//            detailRow.setCellStyleAt(getCellStyle(JLabel.LEFT, 1, colorStyle), rowloop);
            detailRow.setJTableCellStyleAt(getCellStyle(JLabel.LEFT, 1, colorStyle), rowloop);
        }
        //行グループに行を設定
        detailRowGroup.addTableRow(detailRow);

        return detailRowGroup;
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
    //TODO JTable対応
//    private BaseCellStyle getCellStyle(int horiznAlignment, int groundSetFlg, int colorStyle) {
    private BaseJTableCellStyle getCellStyle(int horiznAlignment, int groundSetFlg, int colorStyle) {
        //セルスタイルの設定
//        BaseCellStyle cellStyle = new BaseCellStyle(); 
        BaseJTableCellStyle cellStyle = new BaseJTableCellStyle(); 
        //TODO JTable対応
        cellStyle.setBackground(bgColor);
        
        MyBevelBorder cellBorder = null;
        
        //セルスタイルの生成
        cellStyle.setEditable(false);                                        //セル編集可否設定
        if (horiznAlignment == JLabel.LEFT) {
            cellStyle.setHorizontalAlignment(JLabel.LEFT);                    //水平位置設定(左詰)
        } else if (horiznAlignment == JLabel.RIGHT) {
            cellStyle.setHorizontalAlignment(JLabel.RIGHT);                   //水平位置設定(右詰)
        } else if (horiznAlignment == JLabel.CENTER) {
            cellStyle.setHorizontalAlignment(JLabel.CENTER);                  //水平位置設定(中央)
        }
        cellStyle.setVerticalAlignment(JLabel.CENTER);                        //垂直位置設定(中央)
        if (groundSetFlg == 1) {
            if (colorStyle == 1) {
                cellStyle.setForeground(BaseColorConstants.FORE_WIDGETS);     //セル文字色設定
            } else {
                cellStyle.setForeground(ScreenColorConstants.FORE_TEMPORARY_UPD);                           //セル文字色設定
            }
         // TODO JTable 削除
//            cellStyle.setCellBorderSides(JCTableEnum.BORDERSIDE_ALL);
            cellBorder = new MyBevelBorder(BevelBorder.LOWERED, true, true, true, true);
            cellStyle.setBorder(cellBorder);
        } else {
//            cellStyle.setCellBorder(new JCCellBorder(JCTableEnum.BORDER_OUT));
            cellBorder = new MyBevelBorder(BevelBorder.LOWERED, true, true, true, true);
            cellStyle.setBorder(cellBorder);
        }
        return cellStyle;
    }

    /**
     * <p>[概 要] ビルテーブルの行グループを作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param    row 行データ
     * @return   行グループオブジェクト
     */
    private BaseTableRowGroup makeBilGroup(SetupMonitorAreaMesrInfoCustTermBO row) {

        BaseTableRowGroup detailRowGroup = new BaseTableRowGroup(BIL_TABLE_COLUMN_SIZE);
        //グループ行内ループ
        BaseTableRow detailRow = new BaseTableRow(BIL_TABLE_COLUMN_SIZE);
        //詳細行設定
        int columnCount = 0;
        //選択チェックボックスを設定
        BaseCheckBox bilChkBox = new BaseCheckBox();
        if (row.getSetteiCd() == SetteiCdConstants.INDIVIDUAL) {
            bilChkBox.setSelected(true);
            //選択チェックボックスに1つでもチェックがついていた場合、trueにセット
            selectedCheckBoxdFlag = true;
        }

        //背景を透明にする
        bilChkBox.setOpaque(false);
        //ラジオボタンをセンタリングする
        bilChkBox.setHorizontalAlignment(JLabel.CENTER);
        
        detailRow.setValueAt(bilChkBox, columnCount++);            //選択チェックボックス
        detailRow.setValueAt(row.getSisnkaiNm(), columnCount++);   //資産管理会社名称

        if (row.getGykFlg() == 1) {
            detailRow.setValueAt("○", columnCount++);             //業拡
        } else {
            detailRow.setValueAt(null, columnCount++);            //業拡
        }

        detailRow.setValueAt(Integer.toString(row.getSisnkaiCd()), columnCount++);   //資産管理会社CD

        //列ループ
        for (int rowloop = 0; rowloop < BIL_TABLE_COLUMN_SIZE; rowloop++) {
            //行にスタイルを設定
            if (rowloop == 1) {
                
                //TODO JTable対応
//                detailRow.setCellStyleAt(getCellStyle(JLabel.LEFT, 1, 1), rowloop);
                detailRow.setJTableCellStyleAt(getCellStyle(JLabel.LEFT, 1, 1), rowloop);
            } else {
              //TODO JTable対応
//                detailRow.setCellStyleAt(getCellStyle(JLabel.CENTER, 1, 1), rowloop);
                detailRow.setJTableCellStyleAt(getCellStyle(JLabel.CENTER, 1, 1), rowloop);
            }
        }

        //行グループに行を設定
        detailRowGroup.addTableRow(detailRow);

        return detailRowGroup;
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
//        BilSrchCL frame = new BilSrchCL(this);
        blSrchCL = new BilSrchCL(this);
        // CWK2-0127MA 修正終了
        BilSrchCP parameters = new BilSrchCP();

        //選択数判別フラグを設定
        parameters.setChoiceSelectedFlg(BilSrchCP.SELECTION_MODE_MULTI);
        //業拡判断フラグを設定
        parameters.setGyokakuFlg(BilSrchCP.GYOKAKU_MODE_OFF);
        //東西OPC判別フラグ
        parameters.setWeOpcFlg(4);
        // CWK2-0127MA 修正開始
//        frame.setVisible(true);
//        frame.receiveParentParameter(parameters);
//        frame.displayBilSrch();
        blSrchCL.setVisible(true);
        blSrchCL.receiveParentParameter(parameters);
        blSrchCL.displayBilSrch();
        // CWK2-0127MA 修正終了
    }

    /**
     * <p>[概 要] ビル検索画面を呼び出します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param    newDelivList ビル検索画面からの戻り値
     */
    public void bilSrchCallBack(List newDelivList) {

        if (MHH.isDebug()) {
            MHH.debug("ビル検索画面終了");
        }

        if (newDelivList.size() != 0) {

            //行グループ作成用のビジネスオブジェクトを作成
            SetupMonitorAreaMesrInfoCustTermBO resMessage = new SetupMonitorAreaMesrInfoCustTermBO();

            Iterator delivItr = newDelivList.iterator();
            while (delivItr.hasNext()) {
                BilDataCP bilDataCp = (BilDataCP)delivItr.next();
                resMessage.setSitenCd(bilDataCp.getSitenCd());
                resMessage.setEigyoCd(bilDataCp.getEigyoCd());
                resMessage.setScCd(bilDataCp.getScCd());
                resMessage.setBillId(bilDataCp.getBillId());

                if (bilDataCp.getSitenNm() == null) {               //ブロック支店名称
                    resMessage.setSitenNm("？？？？？");
                } else {
                    resMessage.setSitenNm(bilDataCp.getSitenNm());
                }

                if (bilDataCp.getEigyoNm() == null) {               //県域支店名称
                    resMessage.setEigyoNm("？？？？？");
                } else {
                    resMessage.setEigyoNm(bilDataCp.getEigyoNm());
                }

                if (bilDataCp.getScNm() == null) {                  //サービスセンタ名称
                    resMessage.setScNm("？？？？？？？？？？");
                } else {
                    resMessage.setScNm(bilDataCp.getScNm());
                }

                if (bilDataCp.getBillNm() == null) {               //ビル名称
                    resMessage.setBillNm("？？？？？？？？？？？？");
                } else {
                    resMessage.setBillNm(bilDataCp.getBillNm());
                }

                if (bilDataCp.getSisnkaiNm() == null) {            //資産管理会社名称
                    resMessage.setSisnkaiNm("？？？？？？？？？？？？？？？？？？？？");
                } else {
                    resMessage.setSisnkaiNm(bilDataCp.getSisnkaiNm());
                }

                if (bilDataCp.getBillRankName() == null) {
                    //ビルランクがnullの場合、（全角スペース）をセットする
                    resMessage.setBlRank("　");
                } else {
                    //ビルランクを設定
                    resMessage.setBlRank(bilDataCp.getBillRankName());
                }

                //エリアビルの重複をチェック
                if (checkRepeatbilKoTable(resMessage)) {
                    // コンパレータを設定
                    //CWK2-0287SI4 修正開始
//                    bilKoTable.setComparator(new DataCompareBilKo());
                    getVisibleBilKoTable().setComparator(new DataCompareBilKo());
                    //CWK2-0287SI4 修正終了

                    //個別テーブルに行をソートしながら追加する
                    //CWK2-0287SI4 修正開始
//                    bilKoTable.compareAdditionTableRowGroup(makeGroup(resMessage, 2, 1));
                    getVisibleBilKoTable().compareAdditionTableRowGroup(makeGroup(resMessage, 2, 1));
                    //CWK2-0287SI4 修正終了

                }
            }
        }

    }

    /**
     * <p>[概 要] エリア設定情報の削除処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param    tableFlg  テーブル種類
     */
    private void removeAreaSetupInfo(int tableFlg) {
        
        if (tableFlg == 1) {
            //エリア～ビルの現在選択行のレコードを削除する
            //CWK2-0287SI4 修正開始
//            areaSetupTable.removeTableRowGroup
//                 ((IBaseTableRowGroup)areaSetupTable.getSelectedTableRowGroup().get(0));
            //TODO JTable対応
//            getVisibleAreaSetupTable().removeTableRowGroup(
//                    (IBaseTableRowGroup)getVisibleAreaSetupTable().getSelectedTableRowGroup().get(0));
            
            getVisibleAreaSetupTable().removeTableRowGroup(
                    (IBaseTableRowGroup)getVisibleAreaSetupTable().getSelectedTableRowGroup(selectedRow).getTableRowGroup());
            //CWK2-0287SI4 修正終了
        } else if (tableFlg == 2) {
            //ビル(個別指定)設定の現在選択行のレコードを削除する
            //CWK2-0287SI4 修正開始
//            bilKoTable.removeTableRowGroup
//                 ((IBaseTableRowGroup)bilKoTable.getSelectedTableRowGroup().get(0));
//            getVisibleBilKoTable().removeTableRowGroup(
//                    (IBaseTableRowGroup)getVisibleBilKoTable().getSelectedTableRowGroup().get(0));
            getVisibleBilKoTable().removeTableRowGroup(
                    (IBaseTableRowGroup)getVisibleBilKoTable().getSelectedTableRowGroup(selectedRow).getTableRowGroup());
            //CWK2-0287SI4 修正終了
        }
    }


    /**
     * <p>[概 要] 初期情報取得処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public void getInitInfomation() {

        // メッセージを生成
        reqMessage = new SetupMonitorAreaMesrInfoCustTermBO();
        //処理Idの設定
        reqMessage.setProcessId("init");

        //東西識別CDと激甚フラグをセット
        ClientCommonInfo clientInfo = ClientCommonInfo.getInstance();

        //全国端末かどうか
        reqMessage.setAllAreasClientFlg(clientInfo.isAllAreasClient());

        // 初期情報取得のイベント処理を非同期で行うスレッド
        SetupMonitorAreaMesrInfoCustTermEventThread thread
            = new SetupMonitorAreaMesrInfoCustTermEventThread(this, reqMessage);
        thread.start();
    }

    /**
     * <p>[概 要] 監視区域設定登録処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void entrySetupMonitorArea() {

        // メッセージを生成
        reqMessage = new SetupMonitorAreaMesrInfoCustTermBO();
        //処理Idの設定
        reqMessage.setProcessId("ent");

        //資産管理会社識別をセット
        if (billsisanRadioButton.isSelected()) {
            //ビル資産が選択されていた場合、資産管理会社識別にビルをセット
            reqMessage.setSisnkaiSbt(SisnkaiSbtConstants.SISNKAI_BILL);
        } else if (equipBilRadioButton.isSelected()) {
            //設備資産が選択されていた場合、資産管理会社識別に設備をセット
            reqMessage.setSisnkaiSbt(SisnkaiSbtConstants.SISNKAI_SOTI);
        }

        //対象設定用確認区域設定登録有無フラグをセット
        reqMessage.setTsKakuAreaEntryFlg(tsKakuAreaEntryFlg);
        //新設中設定登録有無フラグをセット
        reqMessage.setSinSetKanFlg(sinSetKanFlg);
        //初期ロード区分フラグをセット
        reqMessage.setInitLoadFlg(initLoadFlg);

        //登録情報をセット
        reqMessage.setDetail(entryTsKanAreaList);
        reqMessage.setBilKodetail(bilKoList);
        reqMessage.setBildetail(bilColList);
        reqMessage.setEquipdetail(equipColList);

        //東西識別CDと全国判別フラグをセット
        ClientCommonInfo clientInfo = ClientCommonInfo.getInstance();

        //OPC区分
        int opcKbn = Integer.parseInt(clientInfo.getConnOpcKbn());

        reqMessage.setOpcKbn(opcKbn);
        reqMessage.setAllAreasClientFlg(clientInfo.isAllAreasClient());

        // 運用状態フラグの設定
        reqMessage.setOperationFlg(operationFlg);

        // 監視区域設定登録のイベント処理を非同期で行うスレッド
        SetupMonitorAreaMesrInfoCustTermEventThread thread
            = new SetupMonitorAreaMesrInfoCustTermEventThread(this, reqMessage);
        thread.start();
    }

    /**
     * <p>[概 要] 警報確認設定登録チェック処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void checkEntryTsKakuArea() {

        // メッセージを生成
        reqMessage = new SetupMonitorAreaMesrInfoCustTermBO();
        //処理Idの設定
        reqMessage.setProcessId("chkEnt");

        //資産管理会社識別をセット
        if (billsisanRadioButton.isSelected()) {
            //ビル資産が選択されていた場合、資産管理会社識別にビルをセット
            reqMessage.setSisnkaiSbt(SisnkaiSbtConstants.SISNKAI_BILL);
        } else if (equipBilRadioButton.isSelected()) {
            //設備資産が選択されていた場合、資産管理会社識別に設備をセット
            reqMessage.setSisnkaiSbt(SisnkaiSbtConstants.SISNKAI_SOTI);
        }

        //登録情報編集処理
        editEntryInfomation();
        //登録情報をセット
        reqMessage.setDetail(entryTsKanAreaList);
        reqMessage.setBilKodetail(bilKoList);
        reqMessage.setBildetail(bilColList);
        reqMessage.setEquipdetail(equipColList);

        // 警報確認設定登録チェックのイベント処理を非同期で行うスレッド
        SetupMonitorAreaMesrInfoCustTermEventThread thread
            = new SetupMonitorAreaMesrInfoCustTermEventThread(this, reqMessage);
        thread.start();
    }

    /**
     * <p>[概 要] コンボボックス情報取得処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param cmbFlg コンボボックス種別フラグ
     */
    private void getComboboxInfomation(int cmbFlg) {

        // メッセージを生成
        reqMessage = new SetupMonitorAreaMesrInfoCustTermBO();
        //処理Idの設定
        reqMessage.setProcessId("tkeCmb");
        //コンボボックスフラグの設定
        reqMessage.setCmbFlg(cmbFlg);
        //
        if (cmbFlg == SetteiCdConstants.REGION) {
            //エリアコンボボックスのブロック支店CDをセットする
            reqMessage.setSitenCd(Integer.parseInt(areaComboBox.getSelectedCode()));
        } else if (cmbFlg == SetteiCdConstants.SC) {
            //県域コンボボックスの県域支店CDをセットする
            reqMessage.setSitenCd(Integer.parseInt(areaComboBox.getSelectedCode()));
            reqMessage.setEigyoCd(Integer.parseInt(prefectureComboBox.getSelectedCode()));
        }


        //東西識別CDと激甚フラグをセット
        ClientCommonInfo clientInfo = ClientCommonInfo.getInstance();

        //全国端末かどうか
        reqMessage.setAllAreasClientFlg(clientInfo.isAllAreasClient());

        // コンボボックス情報取得のイベント処理を非同期で行うスレッド
        SetupMonitorAreaMesrInfoCustTermEventThread thread
            = new SetupMonitorAreaMesrInfoCustTermEventThread(this, reqMessage);
        thread.start();
    }

    /**
     * <p>[概 要] 結果電文の反映処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param    resMessage 結果電文
     */
    protected void executeInfoDisp(SetupMonitorAreaMesrInfoCustTermBO resMessage) {
        //CWK2-0140FC 修正開始
        //ウィンドウが初期表示の場合のみフラグにfalseを設定する。
        if (nowFirstOpen) {
            nowFirstOpen = false;
        }
        //CWK2-0140FC 修正終了

        //初期情報反映
        if (resMessage.getProcessId().equals("init")) {
            //CWK2-0287SI4 修正開始
//            //テーブルのクリア
//            areaSetupTable.removeAllData();
//            bilSetupTable.removeAllData();
//            equipSetupTable.removeAllData();
//            bilKoTable.removeAllData();
//
//            SwingUtilities.invokeLater(new Runnable() {
//                public void run() {
//                    //各テーブルの非表示
//                    getAreaBufferTable().setVisible(true);
//                    getAreaTable().setVisible(false);
//                    getBilBufferTable().setVisible(true);
//                    getBilTable().setVisible(false);
//                    getBilKoBufferTable().setVisible(true);
//                    getBilKoTable().setVisible(false);
//                    getEquipBufferTable().setVisible(true);
//                    getEquipTable().setVisible(false);
//                }
//            });
//
//            areaColList = resMessage.getDetail();
//            //エリア～ビル設定のテーブル詳細を作成
//            BaseTableRowGroup[] areaTableRow = new BaseTableRowGroup[areaColList.size()];
//            for (int detailloop = 0; detailloop < areaColList.size(); detailloop++) {
//                areaTableRow[detailloop] =
//                    makeGroup((SetupMonitorAreaMesrInfoCustTermBO)areaColList.get(detailloop), 1, 0);
//            }
//            getAreaTable().addTableRowGroups(areaTableRow);
//
//            bilColList = resMessage.getBildetail();
//            //選択チェックボックスフラグ初期化
//            selectedCheckBoxdFlag = false;
//
//            //ビルテーブルのテーブル詳細を作成
//            if (bilColList != null) {
//                //ラジオボタン.ビル資産、設備資産が選択されている場合、詳細行を作成
//                BaseTableRowGroup[] bilColTableRow = new BaseTableRowGroup[bilColList.size()];
//                for (int detailloop = 0; detailloop < bilColList.size(); detailloop++) {
//                    bilColTableRow[detailloop] =
//                        makeBilGroup((SetupMonitorAreaMesrInfoCustTermBO)bilColList.get(detailloop));
//                }
//                getBilTable().addTableRowGroups(bilColTableRow);
//            }
//            //業拡設備ありの場合
//            if (resMessage.getSetteiCd() == SetteiCdConstants.EXBIZ_EQUIP_ON) {
//                gyokakuRadioButton.setSelected(true);
//                bilSetupTable.setEnabled(false);
//                setCheckBoxEnabled(SetteiCdConstants.BUILDING, false);
//            //全ビルの場合
//            } else if (resMessage.getSetteiCd() == SetteiCdConstants.ALL) {
//                allBillRadioButton.setSelected(true);
//                bilSetupTable.setEnabled(false);
//                setCheckBoxEnabled(SetteiCdConstants.BUILDING, false);
//            //ビル設定テーブルにひとつもチェックされていないとき(初期状態)
//            } else if (!selectedCheckBoxdFlag) {
//                    allBillRadioButton.setSelected(true);
//                //ビルテーブルを非活性にする
//                bilSetupTable.setEnabled(false);
//                setCheckBoxEnabled(SetteiCdConstants.BUILDING, false);
//            } else if (resMessage.getSisnkaiSbt() == SisnkaiSbtConstants.SISNKAI_BILL)  {
//                //資産管理会社識別がビルの場合
//                billsisanRadioButton.setSelected(true);
//            } else if (resMessage.getSisnkaiSbt() == SisnkaiSbtConstants.SISNKAI_SOTI) {
//                //資産管理会社識別が設備の場合
//                equipBilRadioButton.setSelected(true);
//            }
//
//            bilKoColList = resMessage.getBilKodetail();
//            //ビル(個別指定)設定の詳細行を作成
//            BaseTableRowGroup[] bilKoTableRow = new BaseTableRowGroup[bilKoColList.size()];
//            for (int detailloop = 0; detailloop < bilKoColList.size(); detailloop++) {
//                bilKoTableRow[detailloop] =
//                    makeGroup((SetupMonitorAreaMesrInfoCustTermBO)bilKoColList.get(detailloop), 1, 1);
//            }
//            getBilKoTable().addTableRowGroups(bilKoTableRow);
//            equipColList = resMessage.getEquipdetail();
//            //選択チェックボックスフラグ初期化
//            selectedCheckBoxdFlag = false;
//
//            BaseTableRowGroup[] equipTableRow = new BaseTableRowGroup[equipColList.size()];
//            for (int i = 0; i < equipColList.size(); i++) {
//                equipTableRow[i] = makeBilGroup((SetupMonitorAreaMesrInfoCustTermBO)equipColList.get(i));
//            }
//            getEquipTable().addTableRowGroups(equipTableRow);
//            //選択チェックボックスにひとつもチェックがついていない場合
//            if (!selectedCheckBoxdFlag) {
//                allequipRadioButton.setSelected(true);
//                //設備テーブルを非活性にする
//                equipSetupTable.setEnabled(false);
//                setCheckBoxEnabled(SetteiCdConstants.EQUIPMENT, false);
//            } else {
//                setubisisanRadioButton.setSelected(true);
//            }
//
//            // エリアコンボボックスに表示する値を取得する。
//            setAreaComboBoxItem(resMessage.getAreaComboboxDetail());
//
//            //県域、サービスセンタ、ビルのコンボボックスを非活性にする
//            setDisableCombobox();
//
//            //エリアコンボボックスにアクションリスナを設定する
//            areaComboBox.addActionListener(new ActionListener() {
//                public void actionPerformed(ActionEvent e) {
//                    // 県域コンボボックスに表示する値を取得する。
//                    if (areaComboBox.getSelectedCode() != null) {
//                        //追加ボタンを活性にする。
//                        addButton.setEnabled(true);
//                        getComboboxInfomation(SetteiCdConstants.REGION);
//                    } else {
//                        //追加ボタンを非活性にする。
//                        addButton.setEnabled(false);
//                        //県域,サービスセンタ,ビルを非活性にする
//                        prefectureComboBox.setEnabled(false);
//                        scComboBox.setEnabled(false);
//                        //サービスセンタ,ビルの選択を０番目に設定
//                        prefectureComboBox.setSelectedIndex(0);
//                        scComboBox.setSelectedIndex(0);
//
//                    }
//                }
//            });
//            //県域コンボボックスにアクションリスナを設定する
//            prefectureComboBox.addActionListener(new ActionListener() {
//                public void actionPerformed(ActionEvent e) {
//                    // サービスセンターコンボボックスに表示する値を取得する。
//                    if (prefectureComboBox.getSelectedCode() != null) {
//                        getComboboxInfomation(SetteiCdConstants.SC);
//                    } else {
//                        //サービスセンタ,ビルを非活性にする
//                        scComboBox.setEnabled(false);
//                        //サービスセンタ,ビルの選択を０番目に設定
//                        scComboBox.setSelectedIndex(0);
//                    }
//                }
//            });
//
//            SwingUtilities.invokeLater(new Runnable() {
//                public void run() {
//                    //各テーブルの表示
//                    getAreaTable().setVisible(true);
//                    getAreaBufferTable().setVisible(false);
//                    getBilTable().setVisible(true);
//                    getBilBufferTable().setVisible(false);
//                    getBilKoTable().setVisible(true);
//                    getBilKoBufferTable().setVisible(false);
//                    getEquipBufferTable().setVisible(false);
//                    getEquipTable().setVisible(true);
//                }
//            });
            //初期情報編集処理
            executeInfoDispInit(resMessage);
            //CWK2-0287SI4 修正終了

        //コンボボックス情報取得処理
        } else if (resMessage.getProcessId().equals("tkeCmb")) {

            //県域コンボボックスの取得処理の場合
            if (resMessage.getCmbFlg() == SetteiCdConstants.REGION) {
                // 県域コンボボックスに表示する値を取得する。
                setPrefectureComboBoxItem(resMessage.getEigyoComboboxDetail());

            //サービスセンタコンボボックスの取得処理の場合
            } else if (resMessage.getCmbFlg() == SetteiCdConstants.SC) {
                // コンボボックスに表示する値を取得する。
                setScComboboxItem(resMessage.getScComboboxDetail());

            }
        } else if (resMessage.getProcessId().equals("ent")) {

            //初期情報編集処理
            executeInfoDispInit(resMessage);


        //警報確認設定登録チェック処理反映
        } else if (resMessage.getProcessId().equals("chkEnt")) {
            //サーバより取得した初期ロードフラグを保持する
            initLoadFlg = resMessage.isInitLoadFlg();
            //サーバより取得した新設設備監視設定有無フラグを保持する
            sinSetKanFlg = resMessage.getSinSetKanFlg();
            //サーバより取得した対象設定用確認区域設定登録有無フラグを保持する
            tsKakuAreaEntryFlg = resMessage.isTsKakuAreaEntryFlg();
        }
    }

    /**
     * <p>[概 要] 初期情報取得の結果電文の反映処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param    resMessage 結果電文
     */
    private void executeInfoDispInit(SetupMonitorAreaMesrInfoCustTermBO resMessage) {
        //CWK2-0287SI4 修正開始
//        //テーブルのクリア
//        areaSetupTable.removeAllData();
//        bilSetupTable.removeAllData();
//        equipSetupTable.removeAllData();
//        bilKoTable.removeAllData();
//
//        SwingUtilities.invokeLater(new Runnable() {
//            public void run() {
//                //各テーブルの非表示
//                getAreaBufferTable().setVisible(true);
//                getAreaTable().setVisible(false);
//                getBilBufferTable().setVisible(true);
//                getBilTable().setVisible(false);
//                getBilKoBufferTable().setVisible(true);
//                getBilKoTable().setVisible(false);
//                getEquipBufferTable().setVisible(true);
//                getEquipTable().setVisible(false);
//            }
//        });
        
        //TODO JTable対応
        //表示されているエリアテーブル
//        final BaseTable visibleAreaTable;
//        //表示されていないエリアテーブル
//        final BaseTable notVisibleAreaTable;
//        //表示されているビルテーブル
//        final BaseTable visibleBilTable;
//        //表示されていないビルテーブル
//        final BaseTable notVisibleBilTable;
//        //表示されているビル(個別指定)テーブル
//        final BaseTable visibleBilKoTable;
//        //表示されていないビル(個別指定)テーブル
//        final BaseTable notVisibleBilKoTable;
//        //表示されている設備テーブル
//        final BaseTable visibleEquipTable;
//        //表示されていない設備テーブル
//        final BaseTable notVisibleEquipTable;
        
        //表示されているエリアテーブル
        final BaseJTable visibleAreaTable;
        //表示されていないエリアテーブル
        final BaseJTable notVisibleAreaTable;
        //表示されているビルテーブル
        final BaseJTable visibleBilTable;
        //表示されていないビルテーブル
        final BaseJTable notVisibleBilTable;
        //表示されているビル(個別指定)テーブル
        final BaseJTable visibleBilKoTable;
        //表示されていないビル(個別指定)テーブル
        final BaseJTable notVisibleBilKoTable;
        //表示されている設備テーブル
        final BaseJTable visibleEquipTable;
        //表示されていない設備テーブル
        final BaseJTable notVisibleEquipTable;

        //表示されているエリアテーブルを判定
        if (getAreaSetupTable().isVisible()) {
            visibleAreaTable = getAreaSetupTable();
            notVisibleAreaTable = getAreaBufferTable();
        } else {
            visibleAreaTable = getAreaBufferTable();
            notVisibleAreaTable = getAreaSetupTable();
        }

        //表示されているビルテーブルを判定
        if (getBilSetupTable().isVisible()) {
            visibleBilTable = getBilSetupTable();
            notVisibleBilTable = getBilBufferTable();
        } else {
            visibleBilTable = getBilBufferTable();
            notVisibleBilTable = getBilSetupTable();
        }

        //表示されているビル(個別指定)テーブルを判定
        if (getBilKoTable().isVisible()) {
            visibleBilKoTable = getBilKoTable();
            notVisibleBilKoTable = getBilKoBufferTable();
        } else {
            visibleBilKoTable = getBilKoBufferTable();
            notVisibleBilKoTable = getBilKoTable();
        }

        //表示されている設備テーブルを判定
        if (getEquipSetupTable().isVisible()) {
            visibleEquipTable = getEquipSetupTable();
            notVisibleEquipTable = getEquipBufferTable();
        } else {
            visibleEquipTable = getEquipBufferTable();
            notVisibleEquipTable = getEquipSetupTable();
        }
        //CWK2-0287SI4 修正終了

        areaColList = resMessage.getDetail();
        //エリア～ビル設定のテーブル詳細を作成
        BaseTableRowGroup[] areaTableRow = new BaseTableRowGroup[areaColList.size()];
        for (int detailloop = 0; detailloop < areaColList.size(); detailloop++) {
            areaTableRow[detailloop] = makeGroup((SetupMonitorAreaMesrInfoCustTermBO)areaColList.get(detailloop), 1, 0);
        }
        //CWK2-0287SI4 修正開始
//        getAreaTable().addTableRowGroups(areaTableRow);
        notVisibleAreaTable.addTableRowGroups(areaTableRow);
        //CWK2-0287SI4 修正終了

        bilColList = resMessage.getBildetail();
        //選択チェックボックスフラグ初期化
        selectedCheckBoxdFlag = false;

        //ビルテーブルのテーブル詳細を作成
        if (bilColList != null) {
            //ラジオボタン.ビル資産、設備資産が選択されている場合、詳細行を作成
            BaseTableRowGroup[] bilTableRow = new BaseTableRowGroup[bilColList.size()];
            for (int i = 0; i < bilColList.size(); i++) {
                bilTableRow[i] = makeBilGroup((SetupMonitorAreaMesrInfoCustTermBO)bilColList.get(i));
            }
            //CWK2-0287SI4 修正開始
//            getBilTable().addTableRowGroups(bilTableRow);
            notVisibleBilTable.addTableRowGroups(bilTableRow);
            
            //TODO JTable対応
            notVisibleBilTable.getColumnModel().getColumn(0).setCellRenderer(new BaseJTableCheckBoxRenderer());
            notVisibleBilTable.getColumnModel().getColumn(0).setCellEditor(new DefaultCellEditor(new JCheckBox())); 
            
            //CWK2-0287SI4 修正終了
        }

        //業拡設備ありの場合
        if (resMessage.getSetteiCd() == SetteiCdConstants.EXBIZ_EQUIP_ON) {
            gyokakuRadioButton.setSelected(true);
            //CWK2-0287SI4 修正開始
//            bilSetupTable.setEnabled(false);
//            setCheckBoxEnabled(SetteiCdConstants.BUILDING, false);
            setCheckBoxEnabled(notVisibleBilTable, false);
            //CWK2-0287SI4 修正終了
        //全ビルの場合
        } else if (resMessage.getSetteiCd() == SetteiCdConstants.ALL) {
            allBillRadioButton.setSelected(true);
            //CWK2-0287SI4 修正開始
//            bilSetupTable.setEnabled(false);
//            setCheckBoxEnabled(SetteiCdConstants.BUILDING, false);
            setCheckBoxEnabled(notVisibleBilTable, false);
            //CWK2-0287SI4 修正終了
        //ビル設定テーブルにひとつもチェックされていないとき(初期状態)
        } else if (!selectedCheckBoxdFlag) {
            allBillRadioButton.setSelected(true);
            //ビルテーブルを非活性にする
            //CWK2-0287SI4 修正開始
//            bilSetupTable.setEnabled(false);
//          setCheckBoxEnabled(SetteiCdConstants.BUILDING, false);
            setCheckBoxEnabled(notVisibleBilTable, false);
            //CWK2-0287SI4 修正終了
        } else if (resMessage.getSisnkaiSbt() == SisnkaiSbtConstants.SISNKAI_BILL)  {
            //資産管理会社識別がビルの場合
            billsisanRadioButton.setSelected(true);
        } else if (resMessage.getSisnkaiSbt() == SisnkaiSbtConstants.SISNKAI_SOTI) {
            //資産管理会社識別が設備の場合
            equipBilRadioButton.setSelected(true);
        }

        bilKoColList = resMessage.getBilKodetail();
        BaseTableRowGroup[] bilKoTableRow = new BaseTableRowGroup[bilKoColList.size()];
        //ビル(個別指定)設定の詳細行を作成
        for (int detailloop = 0; detailloop < bilKoColList.size(); detailloop++) {
            bilKoTableRow[detailloop] =
                makeGroup((SetupMonitorAreaMesrInfoCustTermBO)bilKoColList.get(detailloop), 1, 1);
        }
        //CWK2-0287SI4 修正開始
//        getBilKoTable().addTableRowGroups(bilKoTableRow);
        notVisibleBilKoTable.addTableRowGroups(bilKoTableRow);
        //CWK2-0287SI4 修正終了


        //選択チェックボックスフラグ初期化
        selectedCheckBoxdFlag = false;

        equipColList = resMessage.getEquipdetail();
        BaseTableRowGroup[] equipTableRow = new BaseTableRowGroup[equipColList.size()];

        for (int detailloop = 0; detailloop < equipColList.size(); detailloop++) {
            equipTableRow[detailloop] = makeBilGroup((SetupMonitorAreaMesrInfoCustTermBO)equipColList.get(detailloop));
        }
        //CWK2-0287SI4 修正開始
//        getEquipTable().addTableRowGroups(equipTableRow);
        notVisibleEquipTable.addTableRowGroups(equipTableRow);
        
        //TODO JTable対応
        notVisibleEquipTable.getColumnModel().getColumn(0).setCellRenderer(new BaseJTableCheckBoxRenderer());
        notVisibleEquipTable.getColumnModel().getColumn(0).setCellEditor(new DefaultCellEditor(new JCheckBox()));
        
        //CWK2-0287SI4 修正終了

        //CWK2-0287SI4 削除開始
//        SwingUtilities.invokeLater(new Runnable() {
//            public void run() {
//                //各テーブルの表示
//                getAreaTable().setVisible(true);
//                getAreaBufferTable().setVisible(false);
//                getBilTable().setVisible(true);
//                getBilBufferTable().setVisible(false);
//                getBilKoTable().setVisible(true);
//                getBilKoBufferTable().setVisible(false);
//                getEquipTable().setVisible(true);
//                getEquipBufferTable().setVisible(false);
//            }
//        });
        //CWK2-0287SI4 削除終了
        //選択チェックボックスにひとつもチェックがついていない場合
        if (!selectedCheckBoxdFlag) {
            allequipRadioButton.setSelected(true);
            //設備テーブルを非活性にする
            //CWK2-0287SI4 修正開始
//            equipSetupTable.setEnabled(false);
//            setCheckBoxEnabled(SetteiCdConstants.EQUIPMENT, false);
            setCheckBoxEnabled(notVisibleEquipTable, false);
            //CWK2-0287SI4 修正終了
        } else {
            setubisisanRadioButton.setSelected(true);
        }

        // エリアコンボボックスに表示する値を取得する。
        setAreaComboBoxItem(resMessage.getAreaComboboxDetail());

        //県域、サービスセンタ、ビルのコンボボックスを非活性にする
        setDisableCombobox();

        //CWK2-0287SI4 修正開始
//        //エリアコンボボックスにアクションリスナを設定する
//        areaComboBox.addActionListener(new ActionListener() {
//            public void actionPerformed(ActionEvent e) {
//                // 県域コンボボックスに表示する値を取得する。
//                if (areaComboBox.getSelectedCode() != null) {
//                    //追加ボタンを活性にする。
//                    addButton.setEnabled(true);
//                    getComboboxInfomation(SetteiCdConstants.REGION);
//                } else {
//                    //追加ボタンを非活性にする。
//                    addButton.setEnabled(false);
//                    //県域,サービスセンタ,ビルを非活性にする
//                    prefectureComboBox.setEnabled(false);
//                    scComboBox.setEnabled(false);
//                    //サービスセンタ,ビルの選択を０番目に設定
//                    prefectureComboBox.setSelectedIndex(0);
//                    scComboBox.setSelectedIndex(0);
//
//                }
//            }
//        });
//        //県域コンボボックスにアクションリスナを設定する
//        prefectureComboBox.addActionListener(new ActionListener() {
//            public void actionPerformed(ActionEvent e) {
//                // サービスセンターコンボボックスに表示する値を取得する。
//                if (prefectureComboBox.getSelectedCode() != null) {
//                    getComboboxInfomation(SetteiCdConstants.SC);
//                } else {
//                    //サービスセンタ,ビルを非活性にする
//                    scComboBox.setEnabled(false);
//                    //サービスセンタ,ビルの選択を０番目に設定
//                    scComboBox.setSelectedIndex(0);
//                }
//            }
//        });
        try {
            //AWTイベントディスパッチで非同期に実行
            SwingUtilities.invokeAndWait(new Runnable() {
                public void run() {
                    notVisibleAreaTable.setVisible(true);
                    visibleAreaTable .setVisible(false);
                    notVisibleBilTable.setVisible(true);
                    visibleBilTable.setVisible(false);
                    notVisibleBilKoTable.setVisible(true);
                    visibleBilKoTable.setVisible(false);
                    notVisibleEquipTable.setVisible(true);
                    visibleEquipTable.setVisible(false);
                    
                    //TODO JTable対応
                    areaSetupSPane.setViewportView(notVisibleAreaTable);
                    bilSetupSPane.setViewportView(notVisibleBilTable);
                    bilKoSPane.setViewportView(notVisibleBilKoTable);
                    equipSetupSPane.setViewportView(notVisibleEquipTable);
                    
                }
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
        //CWK2-0287SI4 修正終了
    }

    /**
     * <p>[概 要] 画面を非活性制御します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    protected void setErrorEnabled() {
        //CWK2-0140FC 修正開始
        isWindowClose = true;  //ウィンドウクローズ判定フラグに閉じる設定する。
        //CWK2-0140FC 修正終了

        areaComboBox.setEnabled(false);             //エリアコンボボックスを非活性
        prefectureComboBox.setEnabled(false);       //県域コンボボックスを非活性
        scComboBox.setEnabled(false);               //サービスセンタコンボボックスを非活性
        addButton.setEnabled(false);                //追加ボタンを非活性
        bilSeachButton.setEnabled(false);           //ビル検索ボタンを非活性
        entryButton.setEnabled(false);              //登録ボタンを非活性
        allBillRadioButton.setEnabled(false);       //全ビルラジオボタンを非活性
        billsisanRadioButton.setEnabled(false);     //ビル資産ラジオボタンを非活性
        gyokakuRadioButton.setEnabled(false);       //業拡有りビルラジオボタンを非活性
        equipBilRadioButton.setEnabled(false);      //設備資産（ビルテーブル）ラジオボタンを非活性
        setubisisanRadioButton.setEnabled(false);   //設備資産（設備テーブル）ラジオボタンを非活性
        allequipRadioButton.setEnabled(false);      //全設備ラジオボタンを非活性
        gyokakuLabel.setEnabled(false);             //監視対象外設備ラベルを非活性
        //CWK2-0287SI4 修正開始
//        setCheckBoxEnabled(SetteiCdConstants.BUILDING, false);               //ビルテーブルのチェックボックスを非活性
//        setCheckBoxEnabled(SetteiCdConstants.EQUIPMENT, false);               //設備テーブルのチェックボックスを非活性
//        bilSetupTable.setEnabled(false);            //ビルテーブルを非活性
//        equipSetupTable.setEnabled(false);          //設備テーブルを非活性
        setCheckBoxEnabled(getVisibleBilSetupTable(), false);               //ビルテーブルのチェックボックスを非活性
        setCheckBoxEnabled(getVisibleEquipSetupTable(), false);               //設備テーブルのチェックボックスを非活性
        getVisibleBilSetupTable().setEnabled(false);            //ビルテーブルを非活性
        getVisibleEquipSetupTable().setEnabled(false);          //設備テーブルを非活性
        //CWK2-0287SI4 修正終了
        // 閉じるボタンにフォーカスを移す。
        closeButton.requestFocus();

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
        //CWK2-0287SI4 修正開始
//        areaSetupTable.removeAllData();
//        bilSetupTable.removeAllData();
//        equipSetupTable.removeAllData();
//        bilKoTable.removeAllData();
        getVisibleAreaSetupTable().removeAllData();
        getVisibleBilSetupTable().removeAllData();
        getVisibleEquipSetupTable().removeAllData();
        getVisibleBilKoTable().removeAllData();
        //CWK2-0287SI4 修正終了

    }

    /**
     * <p>[概 要] チェックボックスを活性または非活性に設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0287SI4 引数を変更</p>
     * @param    targetTable  変更対象テーブル
     * @param    enableFlag チェックボックス活性フラグ
     */
    //CWK2-0287SI4修正開始
//    private void setCheckBoxEnabled(int tableType, boolean enableFlag) {
    //TODO JTable対応
//    private void setCheckBoxEnabled(BaseTable targetTable, boolean enableFlag) {
    private void setCheckBoxEnabled(BaseJTable targetJTable, boolean enableFlag) {
    //CWK2-0287SI4修正開始
        //CWK2-0287SI4修正開始
//        BaseTableDataModel tableDataModel = null;
//        // データソースを取得
//        if (tableType == SetteiCdConstants.BUILDING) {
//            // ビルテーブルからデータソースを取得
//            tableDataModel = (BaseTableDataModel) bilSetupTable.getDataSource();
//        } else {
//            // 設備テーブルからデータソースを取得
//            tableDataModel = (BaseTableDataModel) equipSetupTable.getDataSource();
//        }
        
        //TODO
//        BaseTableDataModel tableDataModel = (BaseTableDataModel)targetJTable.getDataSource();
        BaseJTableDataModel tableDataModel = (BaseJTableDataModel)targetJTable.getModel();
        //CWK2-0287SI4 修正終了

        //選択チェックボックスを非活性にする
        int numRows = tableDataModel.getNumRows();
//        for (int i = 1; i < numRows; i++) {
        //TODO JTable対応
        for (int i = 0; i < numRows; i++) {
            //テーブルの詳細テーブル行を1件取得する。
            IBaseTableRow tableRow = tableDataModel.getTableRow(i);
            IBaseTableRowGroup group = tableRow.getTableRowGroup();
            //CWK2-0287SI4 修正開始
//            BaseCheckBox cBox = new BaseCheckBox();
//            cBox = (BaseCheckBox)group.getTableRow(0).getValueAt(0);
//            cBox.setEnabled(enableFlag);
//            cBox.setVisible(true);
//            group.getTableRow(0).setValueAt(cBox, 0);
            BaseCheckBox cBox = (BaseCheckBox)group.getTableRow(0).getValueAt(0);
            cBox.setEnabled(enableFlag);
            //CWK2-0287SI4 修正終了
        }
        //CWK2-0287SI4 削除開始
//        if (tableType == SetteiCdConstants.BUILDING) {
//            // ビルテーブルからデータソースを取得
//            bilSetupTable.setVisible(true);
//            bilSetupTable.repaint();
//        } else {
//            // 設備テーブルからデータソースを取得
//            equipSetupTable.setVisible(true);
//            equipSetupTable.repaint();
//        }
        //CWK2-0287SI4 削除終了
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
     * @return   チェック結果
     */
    private boolean checkEntrySetupMonitorArea() {

        //チェック結果
        boolean result = true;
        //激甚判定
        int operation = TermManageUtil.getUpdOperation(ClientCommonInfo.getInstance().getUserKbnCd());
        if (operation == NullValueConstants.INT_NULL) {
           // CWK2-0153FC2 修正行
           //dialog = getDialog("CB12008",
           dialog = getDialog("CB17005",
                   DialogConstants.MESSAGE_KIND_WARNING,
                   DialogConstants.BUTTON_KIND_OK,
                   null);
           dialog.showDialog();
           return false;
        }
        // 運用状態フラグの設定
        operationFlg = (operation == GekijinFlgConstants.SEVERE_OPERATION ? true : false);

       //ビル設定、設備設定で全ビル、全設備以外が設定されている場合
       //1つ以上チェックがされているかどうかチェック

       //ビルテーブルの選択をチェック
       if (!checkSelectedAsstManageCo(0)) {
           if (billsisanRadioButton.isSelected()) {
               String[] putMessage = {"ビル資産"};
               dialog = getDialog("CB17002",
                       DialogConstants.MESSAGE_KIND_WARNING,
                       DialogConstants.BUTTON_KIND_OK,
                       putMessage);
               dialog.showDialog();
           } else if (equipBilRadioButton.isSelected()) {
               String[] putMessage = {"設備資産"};
               dialog = getDialog("CB17002",
                       DialogConstants.MESSAGE_KIND_WARNING,
                       DialogConstants.BUTTON_KIND_OK,
                       putMessage);
               dialog.showDialog();
           }
           return false;
       }
       //設備テーブルの選択をチェック
       if (!checkSelectedAsstManageCo(1)) {
           String[] putMessage = {"設備資産"};
           //設備の「選択」に１つもチェックが入っていない場合
           dialog = getDialog("CB17002",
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
     * @param    tableType テーブルタイプ
     * @return   選択チェック結果
     */
    private boolean checkSelectedAsstManageCo(int tableType) {

        boolean result = false;

        //全ビル、全設備、業拡の場合、チェックしない
        if ((tableType == 0 && allBillRadioButton.isSelected())
                || (tableType == 0 && gyokakuRadioButton.isSelected())) {
            return true;
        } else if (tableType == 1 && allequipRadioButton.isSelected()) {
            return true;
        }

//        BaseTableDataModel tableDataModel = null;
        BaseJTableDataModel tableDataModel = null;
        
        if (tableType == 0) {
            // ビルテーブルからデータソースを取得
            //CWK2-0287SI4 修正開始
//            tableDataModel = (BaseTableDataModel) bilSetupTable.getDataSource();
            //TODO JTable対応
            tableDataModel = (BaseJTableDataModel)getVisibleBilSetupTable().getModel();
            //CWK2-0287SI4 修正終了
        } else {
            // 設備テーブルからデータソースを取得
            //CWK2-0287SI4 修正開始
//            tableDataModel = (BaseTableDataModel) equipSetupTable.getDataSource();
            //TODO JTable対応
            tableDataModel = (BaseJTableDataModel)getVisibleEquipSetupTable().getModel();
            //CWK2-0287SI4 修正終了
        }

        //選択チェックを行う
        int numRows = tableDataModel.getNumRows();
        //TODO JTable対応
//        for (int i = 1; i < numRows; i++) {
        for (int i = 0; i < numRows; i++) {
            //テーブルの詳細テーブル行を1件取得する。
            IBaseTableRow tableRow = tableDataModel.getTableRow(i);
            IBaseTableRowGroup group = tableRow.getTableRowGroup();
            BaseCheckBox cBox = new BaseCheckBox();
            cBox = (BaseCheckBox)group.getTableRow(0).getValueAt(0);

            //チェックボックスがONだったら、リターン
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

        //対象設定用監視区域設定登録用リストを初期化する
        entryTsKanAreaList = new ArrayList();

        //エリアテーブルからデータソースを取得
        //CWK2-0287SI4 修正開始
//        BaseTableDataModel tableDataModel = (BaseTableDataModel) areaSetupTable.getDataSource();
        //TODO JTable対応
//        BaseTableDataModel tableDataModel = (BaseTableDataModel)getVisibleAreaSetupTable().getDataSource();
        BaseJTableDataModel tableDataModel = (BaseJTableDataModel)getVisibleAreaSetupTable().getModel();
        //CWK2-0287SI4 修正終了

        //テーブルの行数を取得
        int numRows = tableDataModel.getNumRows();

        //エリアテーブルにレコードがない場合、チェック終了
        //TODO JTable対応
//        if (tableDataModel.getNumRows() < 2) {
        if (tableDataModel.getNumRows() < 1) {
            return;
        }
        //1行目を無条件に登録用リストに追加
        //TODO JTable対応
//        IBaseTableRow tableRow = tableDataModel.getTableRow(1);
        IBaseTableRow tableRow = tableDataModel.getTableRow(0);
        IBaseTableRowGroup group = tableRow.getTableRowGroup();
        entryTsKanAreaList.add(setBoForEntryCustMonitorArea(group));

        IBaseTableRow tableRow2 = null;
        IBaseTableRowGroup group2 = null;
        //登録したレコードを前レコードとして保存
        IBaseTableRowGroup group1 = group;

        //TODO JTable対応
//        for (int j = 1; j < numRows; j++) {
        for (int j = 0; j < numRows; j++) {
            //テーブルの詳細テーブル行を1件取得する。
            tableRow2 = tableDataModel.getTableRow(j);
            group2 = tableRow2.getTableRowGroup();

            //ブロック支店が重複していない場合、登録用リストに追加
            if (!group1.getTableRow(0).getValueAt(3).equals(group2.getTableRow(0).getValueAt(3))) {
                //登録用リストに追加
                entryTsKanAreaList.add(setBoForEntryCustMonitorArea(group2));
                //登録したレコードを前レコードとして保存
                group1 = group2;
            } else if (group1.getTableRow(0).getValueAt(4) != "0") {
                //前レコードの県域支店CDが0でない場合
                if (!group1.getTableRow(0).getValueAt(4).equals(group2.getTableRow(0).getValueAt(4))) {
                    //登録用リストに追加
                    entryTsKanAreaList.add(setBoForEntryCustMonitorArea(group2));
                    //登録したレコードを前レコードとして保存
                    group1 = group2;

                } else if (group1.getTableRow(0).getValueAt(5) != "0") {
                    //前レコードのサービスセンタCDが0でない場合
                    if (!group1.getTableRow(0).getValueAt(5).equals(group2.getTableRow(0).getValueAt(5))) {
                        //登録用リストに追加
                        entryTsKanAreaList.add(setBoForEntryCustMonitorArea(group2));
                        //登録したレコードを前レコードとして保存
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
     * @param    group  行グループ
     * @return   ビジネスオブジェクト
     */
    private SetupMonitorAreaMesrInfoCustTermBO setBoForEntryCustMonitorArea(IBaseTableRowGroup group) {
        SetupMonitorAreaMesrInfoCustTermBO bo = new SetupMonitorAreaMesrInfoCustTermBO();
        //ブロック支店CDをセット
        bo.setSitenCd(Integer.parseInt(group.getTableRow(0).getValueAt(3).toString()));
        //県域支店CDをセット
        bo.setEigyoCd(Integer.parseInt(group.getTableRow(0).getValueAt(4).toString()));
        //サービスセンタCDをセット
        bo.setScCd(Integer.parseInt(group.getTableRow(0).getValueAt(5).toString()));
        //設定状況CDをセット

        //県域支店CDが0の場合、ブロック支店までをセット
        if (group.getTableRow(0).getValueAt(4).toString().equals("0")) {
            bo.setSetteiCd(SetteiCdConstants.BLOC);
        } else if (group.getTableRow(0).getValueAt(5).toString().equals("0")) {
            //サービスセンタCDが0の場合、県域支店までをセット
            bo.setSetteiCd(SetteiCdConstants.REGION);
        } else {
            //サービスセンタCD支店までをセット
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
        //ビルテーブル編集処理
        bilColList = editSelectedAsstManageCo(SetteiCdConstants.BUILDING);

        //設備テーブル編集処理
        equipColList = editSelectedAsstManageCo(SetteiCdConstants.EQUIPMENT);

        //ビル(個別指定)設定編集処理
        bilKoList = editBilKoTableInfo();

    }

    /**
     * <p>[概 要] ビル(個別指定)設定を登録用に編集します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return   ビル(個別指定)設定詳細行リスト
     */
    private List editBilKoTableInfo() {
        List li = new ArrayList();

        //エリアテーブルからデータソースを取得
        //CWK2-0287SI4 修正開始
//        BaseTableDataModel tableDataModel = (BaseTableDataModel) bilKoTable.getDataSource();
        //TODO JTable対応
//        BaseTableDataModel tableDataModel = (BaseTableDataModel)getVisibleBilKoTable().getDataSource();
        BaseJTableDataModel tableDataModel = (BaseJTableDataModel)getVisibleBilKoTable().getModel();
        //CWK2-0287SI4 修正終了

        //テーブルの行数を取得
        int numRows = tableDataModel.getNumRows();

        //TODO JTable対応
//        for (int i = 1; i < numRows; i++) {
        for (int i = 0; i < numRows; i++) {
            SetupMonitorAreaMesrInfoCustTermBO bo = new SetupMonitorAreaMesrInfoCustTermBO();

            //ビル(個別指定)設定より行を1件取得
            IBaseTableRow tableRow = tableDataModel.getTableRow(i);
            IBaseTableRowGroup group = tableRow.getTableRowGroup();

            //ブロック支店CDをセット
            bo.setSitenCd(Integer.parseInt(group.getTableRow(0).getValueAt(5).toString()));
            //県域支店CDをセット
            bo.setEigyoCd(Integer.parseInt(group.getTableRow(0).getValueAt(6).toString()));
            //サービスセンタCDをセット
            bo.setScCd(Integer.parseInt(group.getTableRow(0).getValueAt(7).toString()));
            //ビルIDをセット
            bo.setBillId(group.getTableRow(0).getValueAt(8).toString());

            //設定状況CDをセット
            //県域支店CDが0の場合、ブロック支店までをセット
            if (group.getTableRow(0).getValueAt(5).toString().equals("0")) {
                bo.setSetteiCd(SetteiCdConstants.BLOC);
            } else if (group.getTableRow(0).getValueAt(6).toString().equals("0")) {
                //サービスセンタCDが0の場合、県域支店までをセット
                bo.setSetteiCd(SetteiCdConstants.REGION);
            } else if (group.getTableRow(0).getValueAt(7).toString().equals("0")) {
                //ビルIDが0の場合、サービスセンタCD支店までをセット
                bo.setSetteiCd(SetteiCdConstants.SC);
            } else {
                //ビルをセット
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
     * @param    tableType テーブルタイプ
     * @return   ビル設定詳細行リスト、または設備設定詳細行リスト
     */
    private List editSelectedAsstManageCo(int tableType) {

        SetupMonitorAreaMesrInfoCustTermBO bo = null;
        List list = new ArrayList();

        //全ビル、全資産の場合、全ビル(全資産)を登録
        if ((tableType == SetteiCdConstants.BUILDING && allBillRadioButton.isSelected()
               || tableType == SetteiCdConstants.EQUIPMENT && allequipRadioButton.isSelected())
               ) {
           bo = new SetupMonitorAreaMesrInfoCustTermBO();
           //全ビル(全資産)を登録
           bo.setSisnkaiCd(0);
           bo.setSetteiCd(SetteiCdConstants.ALL);
           list.add(bo);

       } else if ((tableType == SetteiCdConstants.BUILDING && gyokakuRadioButton.isSelected())) {

           bo = new SetupMonitorAreaMesrInfoCustTermBO();
           //業拡有りビルを登録
           bo.setSisnkaiCd(0);
           bo.setSetteiCd(SetteiCdConstants.EXBIZ_EQUIP_ON);
           list.add(bo);

       } else {
//           BaseTableDataModel tableDataModel = null;
           BaseJTableDataModel tableDataModel = null;
           if (tableType == SetteiCdConstants.BUILDING) {
               // ビルテーブルからデータソースを取得
               //CWK2-0287SI4 修正開始
//               tableDataModel = (BaseTableDataModel) bilSetupTable.getDataSource();
               //TODO JTable対応
//               tableDataModel = (BaseTableDataModel)getVisibleBilSetupTable().getDataSource();
               tableDataModel = (BaseJTableDataModel)getVisibleBilSetupTable().getModel();
               //CWK2-0287SI4 修正終了
           } else {
               // 設備テーブルからデータソースを取得
               //CWK2-0287SI4 修正開始
//               tableDataModel = (BaseTableDataModel) equipSetupTable.getDataSource();
               //TODO JTable対応
//               tableDataModel = (BaseTableDataModel)getVisibleEquipSetupTable().getDataSource();
               tableDataModel = (BaseJTableDataModel)getVisibleEquipSetupTable().getModel();
               //CWK2-0287SI4 修正終了
           }

           //編集処理
           int numRows = tableDataModel.getNumRows();
           //TODO JTable対応
//           for (int i = 1; i < numRows; i++) {
           for (int i = 1; i < numRows; i++) {
               //テーブルの詳細テーブル行を1件取得する。
               IBaseTableRow tableRow = tableDataModel.getTableRow(i);
               IBaseTableRowGroup group = tableRow.getTableRowGroup();
               BaseCheckBox cBox = new BaseCheckBox();
               cBox = (BaseCheckBox)group.getTableRow(0).getValueAt(0);
               //選択がONの場合のみ登録用リストに登録する
               if (cBox.isSelected()) {
                   bo = new SetupMonitorAreaMesrInfoCustTermBO();
                   bo.setSisnkaiCd(Integer.parseInt(group.getTableRow(0).getValueAt(3).toString()));
                   bo.setSetteiCd(SetteiCdConstants.INDIVIDUAL);
                   list.add(bo);
               }
           }
       }
       return list;
    }

    /**
     * <p>[概 要] 画面間パラメータを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param    newParam パラメータ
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
     * @param    answer 押下ボタン情報
     */
    public void receiveDialogAnswer(int answer) {
        //CWK2-0140FC 修正開始
        //ウィンドウが初期表示かつウィンドウクローズ判定フラグがtrueの場合、ウィンドウを強制クローズする。
        if (nowFirstOpen && isWindowClose) {
            closeActionPerformed();
        }
        //CWK2-0140FC 修正終了
        if (answer == DialogConstants.YES_OPTION && dialogProcessKind == "entKeiho") {
            //監視区域設定登録処理を実行
            entrySetupMonitorArea();

            dialogProcessKind = null;         //OKボタン押下時判定FLGを初期化
        } else if (answer == DialogConstants.YES_OPTION && dialogProcessKind == "entKeihoSinSet") {
            //監視区域設定登録処理を実行
            entrySetupMonitorArea();

        } else if (answer == DialogConstants.YES_OPTION && dialogProcessKind == "entNml") {
            //監視区域設定登録処理を実行
            entrySetupMonitorArea();

        //OKボタン押下処理
        } else if (answer == DialogConstants.BUTTON_KIND_OK) {
            return;
        } else {
            return;
        }
    }

    /**
     * <p>[概 要] 終了時に呼ばれるメソッドです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public void closeActionPerformed() {
        DispMonitorAreaMesrInfoCustTermCL cl = (DispMonitorAreaMesrInfoCustTermCL)param.getFrame();
        cl.getInitInfomation();
        parentFrame.setEnabled(true);
        dispose();
    }

    /**
     * <p>[概 要] 監視区域設定(災対・情報表示・お客様監視)画面に表示されているエリアテーブルを返します。</p>
     * <p>[詳 細] ダブルバッファリングされたエリアテーブルのうち、このメソッドが呼び出された
     *            時点で監視区域設定(災対・情報表示・お客様監視)画面に表示されているエリアテーブルを返します。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0287SI4 対応により追加。</p>
     * @return 監視区域設定(災対・情報表示・お客様監視)画面に表示されているエリアテーブル
     */
    //TODO JTable対応
//    private BaseTable getVisibleAreaSetupTable() {
    private BaseJTable getVisibleAreaSetupTable() {

        // エリアテーブルが表示されているか判定
        if (getAreaSetupTable().isVisible()) {
            // エリアテーブルを返す。
            return getAreaSetupTable();
        } else {
            // エリアバッファテーブルを返す。
            return getAreaBufferTable();
        }
    }

    /**
     * <p>[概 要] 監視区域設定(災対・情報表示・お客様監視)画面に表示されているビルテーブルを返します。</p>
     * <p>[詳 細] ダブルバッファリングされたビルテーブルのうち、このメソッドが呼び出された
     *            時点で監視区域設定(災対・情報表示・お客様監視)画面に表示されているビルテーブルを返します。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0287SI4 対応により追加。</p>
     * @return 監視区域設定(災対・情報表示・お客様監視)画面に表示されているビルテーブル
     */
    //TODO JTable対応
//    private BaseTable getVisibleBilSetupTable() {
    private BaseJTable getVisibleBilSetupTable() {

        // ビルテーブルが表示されているか判定
        if (getBilSetupTable().isVisible()) {
            // ビルテーブルを返す。
            return getBilSetupTable();
        } else {
            // ビルバッファテーブルを返す。
            return getBilBufferTable();
        }
    }

    /**
     * <p>[概 要] 監視区域設定(災対・情報表示・お客様監視)画面に表示されているビル(個別指定)テーブルを返します。</p>
     * <p>[詳 細] ダブルバッファリングされたビル(個別指定)テーブルのうち、このメソッドが呼び出された
     *            時点で監視区域設定(災対・情報表示・お客様監視)画面に表示されているビル(個別指定)テーブルを返します。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0287SI4 対応により追加。</p>
     * @return 監視区域設定(災対・情報表示・お客様監視)画面に表示されているビル(個別指定)テーブル
     */
    //TODO JTable対応
//    private BaseTable getVisibleBilKoTable() {
    private BaseJTable getVisibleBilKoTable() {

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
     * <p>[概 要] 監視区域設定(災対・情報表示・お客様監視)画面に表示されている設備設定テーブルを返します。</p>
     * <p>[詳 細] ダブルバッファリングされた設備設定テーブルのうち、このメソッドが呼び出された
     *            時点で監視区域設定(災対・情報表示・お客様監視)画面に表示されている設備設定テーブルを返します。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0287SI4 対応により追加。</p>
     * @return 監視区域設定(災対・情報表示・お客様監視)画面に表示されている設備設定テーブル
     */
    //TODO JTable対応
//    private BaseTable getVisibleEquipSetupTable() {
    private BaseJTable getVisibleEquipSetupTable() {

        // ビル(個別指定)テーブルが表示されているか判定
        if (getEquipSetupTable().isVisible()) {
            // ビル(個別指定)テーブルを返す。
            return getEquipSetupTable();
        } else {
            // ビル(個別指定)バッファテーブルを返す。
            return getEquipBufferTable();
        }
    }

    /**
     * <p>[概 要] 子画面を表示できるかどうかを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0127MA 対応により追加。</p>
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
     * <p>[概 要] ダイアログ種別を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKind ダイアログ種別
     */
    protected void setDialogKind(String newKind) {
        dialogProcessKind = newKind;
    }

    /**
     * <p>[概 要] ポップアップを生成するクラスです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
     *            使用するためには外部での同期が必要になります。</p>
     * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
     * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
     * <p>$Revision$</p>
     * @author 木下 章子
     */
    public final class PopupTableRowGroup extends BaseTableRowGroup {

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
         * @param tableType テーブルタイプ
         */
        public void mouseClicked(MouseEvent event, int tableType) {
            // II-V1-4 変更行
            // if (event.getButton() == MouseEvent.BUTTON3) {
            if (event.getModifiers() == MouseEvent.BUTTON3_MASK) {
                // 右クリックされたとき
                
                if (tableType == 1) {
                    // ポップアップメニューをテーブル上に表示
                    //CWK2-0287SI4 修正開始
//                    popupMenuArea.show(areaSetupTable, event.getX(), event.getY());
                    
                    //TODO JTable対応
                    selectedRow = getVisibleAreaSetupTable().rowAtPoint(event.getPoint());
                    getVisibleAreaSetupTable().setRowSelectionInterval(selectedRow, selectedRow);
                    getVisibleAreaSetupTable().requestFocus();
                    
                    popupMenuArea.show(getVisibleAreaSetupTable(), event.getX(), event.getY());
                    
                    //CWK2-0287SI4 修正修了
                } else if (tableType == 2) {
                    // ポップアップメニューをテーブル上に表示
                    //CWK2-0287SI4 修正開始
//                    popupMenuBil.show(bilKoTable, event.getX(), event.getY());
                    
                    //TODO JTable対応
                    selectedRow = getVisibleBilKoTable().rowAtPoint(event.getPoint());
                    getVisibleBilKoTable().setRowSelectionInterval(selectedRow, selectedRow);
                    getVisibleBilKoTable().requestFocus();
                    
                    popupMenuBil.show(getVisibleBilKoTable(), event.getX(), event.getY());
                    //CWK2-0287SI4 修正修了
                }
            }
        }
    }


    /**
     * <p>[概 要] エリアテーブルのマウスリスナークラスです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
     *            使用するためには外部での同期が必要になります。</p>
     * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
     * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
     * <p>$Revision$</p>
     * @author 木下 章子
     */
    protected final class AreaSetupTableMouseListener extends MouseAdapter {

        /**
         * <p>[概 要] コンポーネント上でマウスがクリックされると呼び出されます。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @param event
         * @see java.awt.event.MouseListener#mouseClicked(java.awt.event.MouseEvent)
         */
        public void mouseClicked(MouseEvent event) {
            // マウスのクリックされたX,Y座標からテーブルのセルの行インデックス、

                    // 列インデックスを取得
            //CWK2-0287SI4 修正開始
//            JCCellPosition cp = areaSetupTable.XYToCell(event.getX(), event.getY());
            // TODO JTable対応
//            JCCellPosition cp = getVisibleAreaSetupTable().XYToCell(event.getX(), event.getY());
//            //CWK2-0287SI4 修正修了
//            int cpRow = cp.row;
//            int cpColumn = cp.column;
            
            //TODO JTable対応
            BaseJTable table = (BaseJTable) event.getComponent();
            Point pt = event.getPoint();
            int cpRow = table.rowAtPoint(pt);
            int cpColumn = table.columnAtPoint(pt);
            
            if (-999 == cpRow || cpColumn == -999) {
                // 全行、及び全列のときは何もしない
                return;
            }
            // テーブルからデータソースを取得
            //CWK2-0287SI4 修正開始
//            BaseTableDataModel tableDataModel = (BaseTableDataModel) areaSetupTable.getDataSource();
            //TODO JTable対応
//            BaseTableDataModel tableDataModel = (BaseTableDataModel)getVisibleAreaSetupTable().getDataSource();
//            BaseJTableDataModel tableDataModel = (BaseJTableDataModel)getVisibleAreaSetupTable().getModel();
            BaseJTableDataModel tableDataModel = (BaseJTableDataModel)table.getModel();
            //CWK2-0287SI4 修正修了

            // マウスで選択された行を取得
            IBaseTableRow tableRow = tableDataModel.getTableRow(cpRow);

            // 行が所属する行グループを取得
            IBaseTableRowGroup group = tableRow.getTableRowGroup();
            
            if (group != null && group instanceof PopupTableRowGroup) {
                if (group.getTableRow(0).getValueAt(0) != null) {
                    //TODO JTable 対応
                    table.setSelection(group);
                    PopupTableRowGroup group2 = (PopupTableRowGroup) group;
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
     *            使用するためには外部での同期が必要になります。</p>
     * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
     * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
     * <p>$Revision$</p>
     * @author 木下 章子
     */
    protected final class BilKoTableMouseListener extends MouseAdapter {

        /**
         * <p>[概 要] コンポーネント上でマウスがクリックされると呼び出されます。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @param event
         * @see java.awt.event.MouseListener#mouseClicked(java.awt.event.MouseEvent)
         */
        public void mouseClicked(MouseEvent event) {
            // マウスのクリックされたX,Y座標からテーブルのセルの行インデックス、
            // 列インデックスを取得
            //CWK2-0287SI4 修正開始
//            JCCellPosition cp = bilKoTable.XYToCell(event.getX(), event.getY());
            // TODO JTable対応
//            JCCellPosition cp = getVisibleBilKoTable().XYToCell(event.getX(), event.getY());
//            //CWK2-0287SI4 修正修了
//            int cpRow = cp.row;
//            int cpColumn = cp.column;
            
            BaseJTable table = (BaseJTable) event.getComponent();
            Point pt = event.getPoint();
            int cpRow = table.rowAtPoint(pt);
            int cpColumn = table.columnAtPoint(pt);
            
            if (-999 == cpRow || cpColumn == -999) {
                // 全行、及び全列のときは何もしない
                return;
            }
            // テーブルからデータソースを取得
            //CWK2-0287SI4 修正開始
//            BaseTableDataModel tableDataModel = (BaseTableDataModel) bilKoTable.getDataSource();
            // TODO JTable対応
//            BaseTableDataModel tableDataModel = (BaseTableDataModel)getVisibleBilKoTable().getDataSource();
            BaseJTableDataModel tableDataModel = (BaseJTableDataModel)getVisibleBilKoTable().getModel();
            //CWK2-0287SI4 修正修了

            // マウスで選択された行を取得
            IBaseTableRow tableRow = tableDataModel.getTableRow(cpRow);

            // 行が所属する行グループを取得
            IBaseTableRowGroup group = tableRow.getTableRowGroup();

            if (group != null && group instanceof PopupTableRowGroup) {
                if (group.getTableRow(0).getValueAt(0) != null) {
                    //JTable 対応
                    table.setSelection(group);
                    PopupTableRowGroup group2 = (PopupTableRowGroup) group;
                    // 行グループにマウスでクリックされたことを通知
                    group2.mouseClicked(event, 2);
                }
            }
        }
    }
    
    /**
     * <p>[概 要] ビルテーブルのマウスリスナークラスです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
     *            使用するためには外部での同期が必要になります。</p>
     * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
     * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
     * <p>$Revision$</p>
     * @author 金
     */
    //TODO JTable対応
    protected final class BilSetupTableMouseListener extends MouseAdapter {
        /**
         * <p>[概 要] コンポーネント上でマウスがクリックされると呼び出されます。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * 
         * @param event
         * @see java.awt.event.MouseListener#mouseClicked(java.awt.event.MouseEvent)
         */
        public void mouseClicked(MouseEvent event) {

            Point cp = new Point(event.getX(), event.getY());

            int cpRow = getVisibleBilSetupTable().rowAtPoint(cp);
            int cpColumn = getVisibleBilSetupTable().columnAtPoint(cp);

            try {
                if (cpRow >= 0 && cpRow < getVisibleBilSetupTable().getRowCount() && cpColumn >= 0
                        && cpColumn < getVisibleBilSetupTable().getColumnCount()) {
                    if (cpColumn == 0) {
                        Object value = getVisibleBilSetupTable().getValueAt(cpRow, cpColumn);
                        if (value instanceof JCheckBox) {
                            JCheckBox checkBox = (JCheckBox) value;
                            
                            //チェックボックスが活性化された場合だけチェック処理を行う
                            if(checkBox.isEnabled()) {
                                checkBox.setSelected(!checkBox.isSelected());
                            }
                            
                            BaseJTableDataModel tableDataModel =
                                    (BaseJTableDataModel) getVisibleBilSetupTable().getModel();
                            Object value2 = tableDataModel.getValueAt(cpRow, cpColumn);
                            if (cpRow < tableDataModel.getRowCount()) {
                                ((BaseJTableDataModel) getVisibleBilSetupTable().getModel())
                                        .fireTableCellUpdated(cpRow, cpColumn);
                                getVisibleBilSetupTable().setValueAt(checkBox, cpRow, cpColumn);
                            }
                        }
                    }
                }
            } catch (ArrayIndexOutOfBoundsException e) {
             // 対応する必要はありません
            }
        }
    }
    /**
     * <p>[概 要] 設備テーブルのマウスリスナークラスです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
     *            使用するためには外部での同期が必要になります。</p>
     * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
     * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
     * <p>$Revision$</p>
     * @author 金
     */
    //TODO JTable対応
    protected final class EquipSetupTableMouseListener extends MouseAdapter {
        /**
         * <p>[概 要] コンポーネント上でマウスがクリックされると呼び出されます。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * 
         * @param event
         * @see java.awt.event.MouseListener#mouseClicked(java.awt.event.MouseEvent)
         */
        public void mouseClicked(MouseEvent event) {

            Point cp = new Point(event.getX(), event.getY());

            int cpRow = getVisibleEquipSetupTable().rowAtPoint(cp);
            int cpColumn = getVisibleEquipSetupTable().columnAtPoint(cp);

            try {
                if (cpRow >= 0 && cpRow < getVisibleEquipSetupTable().getRowCount() && cpColumn >= 0
                        && cpColumn < getVisibleEquipSetupTable().getColumnCount()) {
                    if (cpColumn == 0) {
                        Object value = getVisibleEquipSetupTable().getValueAt(cpRow, cpColumn);
                        if (value instanceof JCheckBox) {
                            JCheckBox checkBox = (JCheckBox) value;
                            
                            //チェックボックスが活性化された場合だけチェック処理を行う
                            if(checkBox.isEnabled()) {
                                checkBox.setSelected(!checkBox.isSelected());
                            }

                            BaseJTableDataModel tableDataModel =
                                    (BaseJTableDataModel) getVisibleEquipSetupTable().getModel();
                            Object value2 = tableDataModel.getValueAt(cpRow, cpColumn);
                            if (cpRow < tableDataModel.getRowCount()) {
                                ((BaseJTableDataModel) getVisibleEquipSetupTable().getModel())
                                        .fireTableCellUpdated(cpRow, cpColumn);
                                getVisibleEquipSetupTable().setValueAt(checkBox, cpRow, cpColumn);
                            }
                        }
                    }
                }
            } catch (ArrayIndexOutOfBoundsException e) {
             // 対応する必要はありません
            }
        }
    }
    
    
    /**
     * <p>[概 要] コンパレータインナクラスです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
     * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
     * <p>$Revision$</p>
     * @author 木下 章子
     */
    public final class DataCompare implements Comparator {

        /**
         * <p>[概 要] 比較対象行の減算結果を数値で返します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @param     o1  比較対象の行
         * @param     o2  追加行
         * @return    int 減算結果
         */
        public int compare(Object o1, Object o2) {
            //ブロック支店CDを比較
            int comp1 = Integer.parseInt(((BaseTableRowGroup)o1).getTableRow(0).getValueAt(3).toString());
            int comp2 = Integer.parseInt(((BaseTableRowGroup)o2).getTableRow(0).getValueAt(3).toString());
            int result = comp1 - comp2;
            if (result != 0) {
                // 比較結果を返す
                return result;
            }

            //ブロック支店CDが同じときは県域支店CDで比較
            comp1 = Integer.parseInt(((BaseTableRowGroup)o1).getTableRow(0).getValueAt(4).toString());
            comp2 = Integer.parseInt(((BaseTableRowGroup)o2).getTableRow(0).getValueAt(4).toString());
            result = comp1 - comp2;
            if (result != 0) {
                // 比較結果を返す
                return result;
            }

            //県域支店CDが同じときはサービスセンタCDで比較
            comp1 = Integer.parseInt(((BaseTableRowGroup)o1).getTableRow(0).getValueAt(5).toString());
            comp2 = Integer.parseInt(((BaseTableRowGroup)o2).getTableRow(0).getValueAt(5).toString());
            result = comp1 - comp2;
            if (result != 0) {
                // 比較結果を返す
                return result;
            }

            return result;
        }
    }


    /**
     * <p>[概 要] エリアビル設定スプレッドのコンパレータインナクラスです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
     * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
     * <p>$Revision$</p>
     * @author 木下 章子
     */
    public final class DataCompareBilKo implements Comparator {

        /**
         * <p>[概 要] 比較対象行の減算結果を数値で返します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @param     o1  比較対象の行
         * @param     o2  追加行
         * @return    int 減算結果
         */
        public int compare(Object o1, Object o2) {
            //ブロック支店CDを比較
            int comp1 = Integer.parseInt(((BaseTableRowGroup)o1).getTableRow(0).getValueAt(5).toString());
            int comp2 = Integer.parseInt(((BaseTableRowGroup)o2).getTableRow(0).getValueAt(5).toString());
            int result = comp1 - comp2;
            if (result != 0) {
                // 比較結果を返す
                return result;
            }

            //ブロック支店CDが同じときは県域支店CDで比較
            comp1 = Integer.parseInt(((BaseTableRowGroup)o1).getTableRow(0).getValueAt(6).toString());
            comp2 = Integer.parseInt(((BaseTableRowGroup)o2).getTableRow(0).getValueAt(6).toString());
            result = comp1 - comp2;
            if (result != 0) {
                // 比較結果を返す
                return result;
            }

            //県域支店CDが同じときはサービスセンタCDで比較
            comp1 = Integer.parseInt(((BaseTableRowGroup)o1).getTableRow(0).getValueAt(7).toString());
            comp2 = Integer.parseInt(((BaseTableRowGroup)o2).getTableRow(0).getValueAt(7).toString());
            result = comp1 - comp2;
            if (result != 0) {
                // 比較結果を返す
                return result;
            }

            //サービスセンタCDが同じときはビルIDで比較
            String compBill1 = ((BaseTableRowGroup)o1).getTableRow(0).getValueAt(8).toString();
            String compBill2 = ((BaseTableRowGroup)o2).getTableRow(0).getValueAt(8).toString();
            result = compBill1.compareTo(compBill2);

            return result;
        }
    }
    
    //TODO JTable対応
    /**
     * <p>[概 要] カラムヘッダーを生成して返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 生成されたカラムヘッダー
     */
    private BaseTableRowGroup createColumnHeader(int colSize, String[] colHeader, int tableFlg) {
        
        // カラムヘッダ行グループの生成
        BaseTableRowGroup columnHeader = new BaseTableRowGroup(colSize);
        
        // カラムヘッダ行の生成
        BaseTableRow colRow = new BaseTableRow(colSize);
        
        BaseJTableCellStyle cellStyle = new BaseJTableCellStyle();
        
        for (int rowloop = 0; rowloop < colSize; rowloop++) {
            // カラムヘッダセルの値を設定
            colRow.setValueAt(colHeader[rowloop], rowloop);
            cellStyle = getCellStyle(JLabel.CENTER, 0, 1);
            cellStyle.setBackground(new Color(205, 205,205));
            cellStyle.setBorder(new MyBevelBorder(BevelBorder.RAISED, true, true, true, true));
            
            if(tableFlg == 1 || tableFlg == 3) {
                cellStyle.setBorder(new MyBevelBorder(BevelBorder.RAISED, true, true, true, true));
            }else {
                cellStyle.setBorder(new MyBevelBorder(BevelBorder.RAISED, true, true, false, true));
            }
            
            colRow.setJTableCellStyleAt(cellStyle, rowloop);    //セルスタイルの設定
        }
        // カラムヘッダ行グループに追加する
        columnHeader.addTableRow(colRow);
        
        return columnHeader;
        
    }
 }

/*
 * $Log$
 */
