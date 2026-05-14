package jp.co.ntt_f.ops.client.monitoring.termmanage.termmanage.setupnewequipmonitor;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
//IV-V1-2-1 追加開始
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.Point;
import java.awt.Color;
// IV-V1-2-1 追加終了

//CWK2-0280SI4 追加開始
import java.lang.reflect.InvocationTargetException;
//CWK2-0280SI4 追加終了
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

//v2_2-20削除行
//import javax.swing.ButtonGroup;
import javax.swing.JLabel;
import javax.swing.SwingUtilities;
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;
//v2_2-20追加行
import javax.swing.BorderFactory;
//IV-V1-2-1 追加開始
import javax.swing.DefaultCellEditor;
import javax.swing.JCheckBox;
import javax.swing.JScrollPane;
import javax.swing.JViewport;
import javax.swing.SwingConstants;
import javax.swing.border.BevelBorder;
import javax.swing.border.LineBorder;
// IV-V1-2-1 追加終了

import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.client.base.control.ClientCommonInfo;
import jp.co.ntt_f.ops.client.base.gui.adapter.CloseButtonActionAdapter;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseButton;
//IV-V1-2-1 追加行
import jp.co.ntt_f.ops.client.base.util.GraphicsUtil;
// IV-V1-2-1 変更行
//import jp.co.ntt_f.ops.client.base.gui.widgets.BaseCellStyle;
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.BaseCellStyle;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseCheckBox;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseComboBox;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseComboBoxItem;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseDialog;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseFocusTraversalPolicy;
// IV-V1-2-1 変更行
//import jp.co.ntt_f.ops.client.base.gui.widgets.BaseJTableCheckBoxRenderer;
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.BaseTableCheckBoxRenderer;
// IV-V1-2-1 削除行
//import jp.co.ntt_f.ops.client.base.gui.widgets.BaseJTable;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseLabel;
import jp.co.ntt_f.ops.client.base.gui.widgets.BasePanel;


//v2_2-20削除行
//import jp.co.ntt_f.ops.client.base.gui.widgets.BaseRadioButton;
// IV-V1-2-1 変更行
//import jp.co.ntt_f.ops.client.base.gui.widgets.BaseTable;
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.BaseTable;
// IV-V1-2-1　削除行
//import jp.co.ntt_f.ops.client.base.gui.widgets.BaseTableCellInfo;
//IV-V1-2-1 変更開始
//import jp.co.ntt_f.ops.client.base.gui.widgets.BaseTableDataModel;
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.BaseTableDataModel;
//import jp.co.ntt_f.ops.client.base.gui.widgets.BaseTableRow;
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.BaseTableRow;
//import jp.co.ntt_f.ops.client.base.gui.widgets.BaseTableRowGroup;
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.BaseTableRowGroup;
//import jp.co.ntt_f.ops.client.base.gui.widgets.IBaseTableRow;
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.IBaseTableRow;
//import jp.co.ntt_f.ops.client.base.gui.widgets.IBaseTableRowGroup;
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.IBaseTableRowGroup;
// IV-V1-2-1 変更終了
// IV-V1-2-1 追加行
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseTitledBorder;
// IV-V1-2-1 追加行
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.MyBevelBorder;
import jp.co.ntt_f.ops.client.base.util.ClientUtil;
import jp.co.ntt_f.ops.client.common.constants.BaseColorConstants;
import jp.co.ntt_f.ops.client.common.constants.DialogConstants;
import jp.co.ntt_f.ops.client.common.constants.ScreenColorConstants;
import jp.co.ntt_f.ops.client.monitoring.base.AbstractMonitoringFrame;
import jp.co.ntt_f.ops.client.monitoring.common.termmanage.cp.TermManageCP;
import jp.co.ntt_f.ops.client.monitoring.common.termmanage.util.TermManageUtil;
import jp.co.ntt_f.ops.client.monitoring.termmanage.alarmpublishing.publishingconnect.PublishingConnect;
import jp.co.ntt_f.ops.client.monitoring.termmanage.setuptarget.dispmonitorareamesrinfocustterm.DispMonitorAreaMesrInfoCustTermCL;
import jp.co.ntt_f.ops.client.monitoring.termmanage.termmanage.dispmonitorsttnmonitorterm.DispMonitorSttnMonitorTermCL;
// IV-V1-2-1 削除行
// import jp.co.ntt_f.ops.client.monitoring.termmanage.termmanage.setupmonitorpattern.SetupMonitorPatternCL.PetternTableMouseListener;
import jp.co.ntt_f.ops.common.constants.GekijinFlgConstants;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.common.constants.SetteiCdConstants;
import jp.co.ntt_f.ops.common.constants.UserDivCdConstants;
import jp.co.ntt_f.ops.message.cs.termmanage.termmanage.setupnewequipmonitor.SetupNewEquipMonitorBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
// IV-V1-2-1 削除行
// import com.klg.jclass.table.JCTableEnum;

/**
 * <p>[概 要] 新設中設備監視設定機能の端末管理画面クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2_07, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>[履 歴] 2006/04/27 CWK2-0132FC 対応。
 *            2006/05/16 CWK2-0280SI4 対応。</p>
 * <p>[履 歴] 2007/02/02 v2_2-20 変更 </p>
 * <p>[履 歴] 2007/03/06 v2_2-20 変更 </p>
 * <p>[履 歴] 2007/04/04 CW22-0236SI 修正。
 * <p>[履 歴] 2007/04/25 CW22-0189SI 修正。</p>
 * <p>[履 歴] 2026/02/18 IV-V1-2-1 変更。</p>
 * <p>Copyright(c) 2005,2027 NTT Anode Energy Corporation. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 後藤 正樹
 * @author 2006/04/27 上間 祐芳 CWK2-0132FC 初期情報取得失敗時画面を強制クローズ
 * @author 2006/05/16 瀧宮 善正 CWK2-0280SI4 ダブルバッファ対応
 * @author 2007/02/02 小西仁志 v2_2-20変更
 * @author 2007/03/06 小西仁志 v2_2-20変更
 * @author 2007/04/04 寺下 真理子 CW22-0236SI 修正
 * @author 2007/04/25 方頴慧  CW22-0189SI 修正
 * @author 2026/02/18 彭 淮靖 IV-V1-2-1 変更
 */
public final class SetupNewEquipMonitorCL extends AbstractMonitoringFrame {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SetupNewEquipMonitorCL.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * 画面名称です。
     */
    public static final String FUNCTION_NAME = "新設中設備監視設定";

    /**
     * 機能IDです。
     */
    public static final String FUNCTION_ID = "B021100";

    /**
     * 電文IDです。
     */
    public static final String MESSAGE_ID = "AB0011";

    /**
     * テーブルカラムヘッダです。
     */
    private static final String[] EQUIP_TABLE_COLUMN_HEDAER = {"選択", "エリア", "県域", "サービスセンタ", "ビル", "フロア",
           //v2_2-20変更行
           // "設備・号器", "", "資産管理会社", "資産管理事業所", "", "", "", "", "", "", ""};
           "設備・号器", "", "資産管理会社", "資産管理事業所", "", "", "", "", "", "", "", ""};

    /**
     * テーブルカラムヘッダグループの列数です。
     */
    private static final int EQUIP_TABLE_COLUMN_SIZE = EQUIP_TABLE_COLUMN_HEDAER.length;

    /**
     * テーブルの列幅です。
     */
    private static final int[] COLUMN_WIDTH = {30, 70, 70, 130, 163, 70, 380, 40, 188, 188};

    /**
     * 選択チェックボックスを表す添え字定数です。
     */
    private static final int SELECT_POSITION = 0;

    /**
     * エリアCDを表す添え字定数です。
     */
    private static final int AREA_CD_POSITION = 10;

    /**
     * 県域CDを表す添え字定数です。
     */
    private static final int PREF_CD_POSITION = 11;

    /**
     * サービスエリアCDを表す添え字定数です。
     */
    private static final int SC_CD_POSITION = 12;

    /**
     * ビルIDを表す添え字定数です。
     */
    private static final int BILL_ID_POSITION = 13;

    /**
     * フロアCDを表す添え字定数です。
     */
    private static final int FLOOR_CD_POSITION = 14;

    /**
     * 装置IDを表す添え字定数です。
     */
    private static final int SOTI_ID_POSITION = 15;

    /**
     * 機器品名CDを表す添え字定数です。
     */
    private static final int KIKI_CD_POSITION = 16;

    /**
     * 設備を表す添え字定数です。
     */
    private static final int SOTI_NM_POSITION = 6;

    /**
     * 号機を表す添え字定数です。
     */
    private static final int GOKI_POSITION = 7;

    //v2_2-20追加開始
    /**
     * フロア名称を表す添え字定数です。
     */
    private static final int FLOOR_NAME_POSITION = 5;

    /**
     * ビル読み仮名を表す添え字定数です。
     */
    private static final int BILL_KANA_NAME_POSITION = 17;
    //v2_2-20追加終了

    /**
     * 検索テーブルのチェックボックスのオンの状態をカウントする変数です。
     */
    private int searchChkCnt = 0;

    /**
     * 設備テーブルのチェックボックスのオンの状態をカウントする変数です。
     */
    private int equipChkCnt = 0;

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(SetupNewEquipMonitorCL.class);

    /**
     * 画面遷移元判別フラグです。(画面内で保持します)
     */
    private static int calledProcessId = NullValueConstants.INT_NULL;

    /**
     * この画面で持ちまわる設定状況CDです。(初期処理で取得したものです)
     */
    private static int setteiCd =  NullValueConstants.INT_NULL;

    /**
     * メインパネルです。
     */
    private BasePanel mainPanel = null;

    /**
     * 新設中デフォルト設定パネルです。
     */
    //v2_2-20削除行
    //private BasePanel sinsetuDefaultPanel = null;

    /**
     * 設備検索パネルです。
     */
    private BasePanel equipSearchPanel = null;

    /**
     * 設定設備一覧パネルです。
     */
    private BasePanel equipListPanel = null;
    
    // IV-V1-2-1 追加開始
    /**
     * 設定検索テーブル範囲のパネルです。
     */
    private BasePanel getEsTablePanel = null;
    
    /**
     * 設定設備一覧テーブル範囲のパネルです。
     */
    private BasePanel getElTablePanel = null;
    // IV-V1-2-1 追加終了

    /**
     * 新設中デフォルト設定タイトルボーダーです。
     */
    //v2_2-20削除行
    //private BaseTitledBorder sinsetuDefaultTitleBorder = null;

    /**
     * 設備検索タイトルボーダーです。
     */
    private BaseTitledBorder equipSearchTitleBorder = null;

    /**
     * 設定設備一覧タイトルボーダーです。
     */
    private BaseTitledBorder equipListTitleBorder = null;
    
    // IV-V1-2-1 追加開始
    /**
     * 設備検索テーブル範囲のタイトルボーダーです。
     */
    private BaseTitledBorder getEsTableBorder = null;
    
    /**
     * 設定設備一覧テーブル範囲のタイトルボーダーです。
     */
    private BaseTitledBorder getElTableBorder = null;
    // IV-V1-2-1 追加終了
    
    /**
     * エリアコンボボックスです。
     */
    private BaseComboBox areaComboBox = null;

    /**
     * 県域コンボボックスです。
     */
    private BaseComboBox prefectureComboBox = null;

    /**
     * 新設中デフォルト設定ボタングループです。
     */
    //v2_2-20削除行
    //private ButtonGroup sinsetuGroup = null;

    /**
     * 全表示ラジオボタンです。
     */
    //v2_2-20削除行
    //private BaseRadioButton allRadioButton = null;

    /**
     * 個別表示ラジオボタンです。
     */
    //v2_2-20削除行
    //private BaseRadioButton individualRadioButton = null;

    /**
     * エリアラベルです。
     */
    private BaseLabel areaLabel = null;

    /**
     * 県域ラベルです。
     */
    private BaseLabel prefectureLabel = null;

    //v2_2-20追加開始
    /**
     * 設定設備一覧コメントラベルです。
     */
    private BaseLabel equipListCommentLabel = null;
    //v2_2-20追加終了

    /**
     * 検索ボタンです。
     */
    private BaseButton searchButton = null;

    /**
     * 全選択ボタンです。
     */
    private BaseButton allSelectButton = null;

    /**
     * 全解除ボタンです。
     */
    private BaseButton allCancelButton = null;

    /**
     * 設備追加ボタンです。
     */
    private BaseButton addButton = null;

    /**
     * 削除ボタンです。
     */
    private BaseButton deleteButton = null;

    /**
     * 登録ボタンです。
     */
    private BaseButton entryButton = null;

    /**
     * 閉じるボタンです。
     */
    private BaseButton closeButton = null;

    /**
     * 設備検索テーブルです。
     */
    private BaseTable equipSearchTable = null;

    /**
     * 検索バッファテーブルです。
     */
    private BaseTable equipSearchBufferTable = null;

    /**
     * 設定設備一覧テーブルです。
     */
    private BaseTable equipListTable = null;

    /**
     * 設定バッファテーブルです。
     */
    private BaseTable equipListBufferTable = null;
    
    // IV-V1-2-1 追加開始
    /**
     * 設備検索テーブルのヘッダーテーブルです。
     */
    private BaseTable equipSearchHeaderTable = null;
    
    /**
     * 設定設備一覧テーブルのヘッダーテーブルです。
     */
    private BaseTable equipListHeaderTable = null;
    // IV-V1-2-1 追加終了

    /**
     * リクエスト用ビジネスオブジェクトです。
     */
    private SetupNewEquipMonitorBO reqMessage = null;

    /**
     * 自画面の親フレームです。
     */
    private AbstractMonitoringFrame parentFrame = null;

    //CWK2-0280SI4 削除開始
//    /**
//     * 画面間パラメータ取得です。
//     */
//    private TermManageCP param = null;
    //CWK2-0280SI4 削除終了

    /**
     * ダイアログボックスです。
     */
    private BaseDialog dialog = null;

    //CWK2-0280SI4 削除開始
//    /**
//     * ダイアログのOK押下時の処理種別です。
//     */
//    private String dialogProcessKind = null;
    //CWK2-0280SI4 削除終了

    /**
     * 設定設備一覧情報格納領域です。
     */
    private List instlEquipTableList = null;

    /**
     * 設備検索一覧情報格納領域です。(設定設備テーブルへの移し変え用です。)
     */
    private List tmpSearchTableList = null;

    /**
     * エリアコンボボックス格納領域です。
     */
    private List areaComboDetail = null;

    /**
     * 県域コンボボックス格納領域です。
     */
    private List eigyoComboDetail = null;

    //CWK2-0132FC 修正開始
    /**
     * 初回表示時判定フラグ（executeInfoDispが最初によばれる時にfalseにする）
     */
    private boolean nowFirstOpen = true;

    /**
     * ウィンドウクローズ判定フラグ
     */
    private boolean isWindowClose = false;
    //CWK2-0132FC 修正終了
    
    // IV-V1-2-1 追加開始
    /**
     * 設備検索テーブルのスクロールペインです。
     */
    private JScrollPane sPaneEs = null;
    
    /**
     * 設定設備一覧テーブルのスクロールペインです。
     */
    private JScrollPane sPaneEl = null;
    
    /**
     * 設定検索テーブルのヘッダーのスクロールペインです。
     */
    private JScrollPane sPaneEquipSearchHeader = null;
    
    /**
     * 設定設備一覧テーブルのヘッダーのスクロールペインです。
     */
    private JScrollPane sPaneEquipListHeader = null;
    
    /**
     * テーブルヘッダーの高さです。
     */
    private static final int TABLE_HEADER_ROW_HEIGHT = 19;
    // IV-V1-2-1 追加終了

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public SetupNewEquipMonitorCL() {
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
        this.setTitle("新設中設備監視設定");
        this.setContentPane(getMainPanel());
        //v2_2-20変更行
        //this.setBounds(ClientUtil.getKeepRectangle(FUNCTION_ID, 969, 550));
        //IV-V1-2-1 変更行
        //this.setBounds(ClientUtil.getKeepRectangle(FUNCTION_ID, 969, 510));        
        this.setBounds(ClientUtil.getKeepRectangle(FUNCTION_ID, 969 + GraphicsUtil.WINDOW_MARGIN_RIGHT + GraphicsUtil.WINDOW_MARGIN_LEFT, 510 + GraphicsUtil.WINDOW_MARGIN_TOP + GraphicsUtil.WINDOW_MARGIN_BOTTOM));
        //フォーカスを設定する。
        this.setFocusTraversalPolicy(addFocus());
    }

    /**
     * <p>[概 要] フォーカスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return フォーカストラヴァーサルポリシー
     */
    private BaseFocusTraversalPolicy addFocus() {
        // フォーカストラヴァーサルポリシーを生成
        BaseFocusTraversalPolicy order = new BaseFocusTraversalPolicy();
        //「全表示ラジオボタン」をフォーカスオーダー次に設定
        //v2_2-20削除行
        //order.addOrderComponent(allRadioButton);
        //「個別表示ラジオボタン」をフォーカスオーダー次に設定
        //v2_2-20削除行
        //order.addOrderComponent(individualRadioButton);
        //「エリアコンボボックス」をフォーカスオーダー次に設定
        order.addOrderComponent(areaComboBox);
        //「県域コンボボックス」をフォーカスオーダー次に設定
        order.addOrderComponent(prefectureComboBox);
        //「検索ボタン」をフォーカスオーダー次に設定
        order.addOrderComponent(searchButton);
        //「全選択ボタン」をフォーカスオーダー次に設定
        order.addOrderComponent(allSelectButton);
        //「全解除ボタン」をフォーカスオーダー次に設定
        order.addOrderComponent(allCancelButton);
        //「設備追加ボタン」をフォーカスオーダー次に設定
        order.addOrderComponent(addButton);
        //「削除ボタン」をフォーカスオーダー次に設定
        order.addOrderComponent(deleteButton);
        //「登録ボタン」をフォーカスオーダー次に設定
        order.addOrderComponent(entryButton);
        // 「閉じるボタン」をフォーカスオーダー次に設定
        order.addOrderComponent(closeButton);

        return order;
    }

    /**
     * <p>[概 要] メインパネルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return   メインパネル
     */
    private BasePanel getMainPanel() {
        if (mainPanel == null) {
            mainPanel = new BasePanel();
            mainPanel.setLayout(null);
            //v2_2-20削除行
            //mainPanel.add(getSinsetuDefaultPanel(), null); // 新設中設備デフォルト設定
            mainPanel.add(getEquipSearchPanel(), null);    // 設備検索パネルを設定します
            mainPanel.add(getEquipListPanel(), null);      // 設定設備一覧パネルを設定します
            mainPanel.add(getEntryButton(), null);         // 登録ボタンを設定します
            mainPanel.add(getCloseButton(), null);         // 閉じるボタンを設定します
            
                        
        }
        return mainPanel;
    }

    /**
     * <p>[概 要] 新設中デフォルト設定パネルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] v2_2-20 削除</p>
     * @return 新設中デフォルト設定パネル
     */
    //private BasePanel getSinsetuDefaultPanel() {
    //    if (sinsetuDefaultPanel == null) {
    //        sinsetuDefaultPanel = new BasePanel();
    //        sinsetuDefaultPanel.setLayout(null);
    //        sinsetuDefaultPanel.setLocation(10, 5);
    //        sinsetuDefaultPanel.setSize(163, 40);
    //        sinsetuDefaultPanel.setBorder(getSinsetuDefaultTitleBorder()); // 新設中デフォルト設定タイトルボーダ設定
    //        sinsetuGroup = new ButtonGroup();                             // ラジオボタンを設定するグループを設定
    //        sinsetuDefaultPanel.add(getAllRadioButton(), null);           // 全表示ラジオボタン設定
    //        sinsetuDefaultPanel.add(getIndivisualRadioButton(), null);    // 個別表示ラジオボタン設定
    //    }
    //    return sinsetuDefaultPanel;
    //}

    /**
     * <p>[概 要] 設備検索パネルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 設備検索パネル
     */
    private BasePanel getEquipSearchPanel() {
        if (equipSearchPanel == null) {
            equipSearchPanel = new BasePanel();
            equipSearchPanel.setLayout(null);
            //v2_2-20変更行
            //equipSearchPanel.setLocation(10, 48);
            equipSearchPanel.setLocation(10, 5);
            equipSearchPanel.setSize(945, 232);
            equipSearchPanel.setBorder(getEquipSearchTitleBorder());     // タイトルボーダー設定
            equipSearchPanel.add(getAreaComboBox(), null);              // エリアコンボボックス設定
            equipSearchPanel.add(getAreaLabel(), null);                 // エリアコンボボックスラベル設定
            equipSearchPanel.add(getPrefectureLabel(), null);           // 県域ラベル設定
            equipSearchPanel.add(getPrefectureComboBox(), null);        // 県域コンボボックス設定
            equipSearchPanel.add(getSearchButton(), null);              // 検索ボタン設定
            // IV-V1-2-1 削除行
            // equipSearchPanel.add(getEquipSearchTable(), null);          // 検索用スプレッドシート設定
            equipSearchPanel.add(getAllSelectButton(), null);           // 全選択ボタン設定
            equipSearchPanel.add(getAllCancelButton(), null);           // 全解除ボタン設定
            equipSearchPanel.add(getAddButton(), null);                 // 設備追加ボタン設定
            // IV-V1-2-1 削除行
            // equipSearchPanel.add(getEquipSearchBufferTable(), null);    // 検索用バッファスプレッド設定
            // IV-V1-2-1 追加行
            equipSearchPanel.add(getEsTablePanel(),null);
            
        }
        return equipSearchPanel;
    }
    
    // IV-V1-2-1 追加開始
    /**
     * <p>[概 要] 設定検索テーブル範囲のパネルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 設定検索テーブル範囲のパネル
     */
    private BasePanel getEsTablePanel() {
      if (getEsTablePanel == null) {
          getEsTablePanel = new BasePanel();
          getEsTablePanel.setLayout(null);
          getEsTablePanel.setLocation(15, 50);
          getEsTablePanel.setSize(918, 144);
          getEsTablePanel.setBorder(getEsTableBorder());     // タイトルボーダー設定

          // 設備検索テーブルのヘッダーテーブル作成
          equipSearchHeaderTable = createEquipSearchTable();
           
          // 設備検索テーブルのヘッダーテーブル用のスクロールペインを生成
          sPaneEquipSearchHeader = new JScrollPane(JScrollPane.VERTICAL_SCROLLBAR_NEVER, JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);
          sPaneEquipSearchHeader.setLocation(1, 0);
          sPaneEquipSearchHeader.setSize(900, 19);
          sPaneEquipSearchHeader.setVisible(true);
          sPaneEquipSearchHeader.setViewportView(equipSearchHeaderTable);
          sPaneEquipSearchHeader.setBorder(new LineBorder(Color.RED, 0));
          // スクロールペインのスクロールバー表示領域の背景色を設定
          sPaneEquipSearchHeader.getViewport().setBackground(BaseColorConstants.BACK_WIDGETS);
          getEsTablePanel.add(sPaneEquipSearchHeader,null);
          
        }
        return getEsTablePanel;
    }
    // IV-V1-2-1 追加終了

    /**
     * <p>[概 要] 設定設備一覧設定パネルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 設定設備一覧設定パネル
     */
    private BasePanel getEquipListPanel() {
        if (equipListPanel == null) {
            equipListPanel = new BasePanel();
            equipListPanel.setLayout(null);
            //v2_2-20変更行
            //equipListPanel.setLocation(10, 283);
            equipListPanel.setLocation(10, 240);
            equipListPanel.setSize(945, 202);
            equipListPanel.setBorder(getEquipListTitleBorder());   // 設定設備一覧設定タイトルボーダ設定
            // IV-V1-2-1 削除行
            // equipListPanel.add(getEquipListTable(), null);        // 設定用スプレッドシート設定
            equipListPanel.add(getDeleteButton(), null);          // 削除ボタン設定
            //v2_2-20追加行
            equipListPanel.add(getEquipListCommentLabel(), null);  //設定設備一覧コメントラベル設定
            // IV-V1-2-1 削除行
            // equipListPanel.add(getEquipListBufferTable(), null);      // 設定用バッファスプレッド設定

            // IV-V1-2-1 追加行
            equipListPanel.add(getElTablePanel(),null);
            
        }
        return equipListPanel;
    }
    
    // IV-V1-2-1 追加開始
    /**
     * <p>[概 要] 設定設備一覧テーブル範囲のパネルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 設定設備一覧テーブル範囲のパネル
     */
    private BasePanel getElTablePanel() {
      if (getElTablePanel == null) {
          getElTablePanel = new BasePanel();
          getElTablePanel.setLayout(null);
          getElTablePanel.setLocation(15, 20);
          getElTablePanel.setSize(918, 144);
          getElTablePanel.setBorder(getElTableBorder());     // タイトルボーダー設定

          // 設定設備一覧テーブルのヘッダーテーブル作成
          equipListHeaderTable = createEquipListTable();
          
          // 設定設備一覧テーブルのヘッダーテーブル用のスクロールペインを生成
          sPaneEquipListHeader = new JScrollPane(JScrollPane.VERTICAL_SCROLLBAR_NEVER, JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);
          sPaneEquipListHeader.setLocation(1, 0);
          sPaneEquipListHeader.setSize(900, 19);
          sPaneEquipListHeader.setVisible(true);
          sPaneEquipListHeader.setViewportView(equipListHeaderTable);
          sPaneEquipListHeader.setBorder(new LineBorder(Color.GREEN, 0));
          // スクロールペインのスクロールバー表示領域の背景色を設定
          sPaneEquipListHeader.getViewport().setBackground(BaseColorConstants.BACK_WIDGETS);
          getElTablePanel.add(sPaneEquipListHeader,null);
            
        }
        return getElTablePanel;
    }
    // IV-V1-2-1 追加終了


    /**
     * <p>[概 要] 新設中設備デフォルト設定タイトルボーダーを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] v2_2-20 削除</p>
     * @return 新設中設備デフォルト設定タイトルボーダー
     */
    //private BaseTitledBorder getSinsetuDefaultTitleBorder() {
    //    if (sinsetuDefaultTitleBorder == null) {
    //        sinsetuDefaultTitleBorder = new BaseTitledBorder("新設中設備デフォルト設定");
    //    }
    //    return sinsetuDefaultTitleBorder;
    //}

    /**
     * <p>[概 要] 設定設備一覧タイトルボーダーを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 設定設備一覧タイトルボーダー
     */
    private BaseTitledBorder getEquipListTitleBorder() {
        if (equipListTitleBorder == null) {
            equipListTitleBorder = new BaseTitledBorder("設定設備一覧");
        }
        return equipListTitleBorder;
    }

    /**
     * <p>[概 要] 設備検索タイトルボーダーを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 設備検索タイトルボーダー
     */
    private BaseTitledBorder getEquipSearchTitleBorder() {
        if (equipSearchTitleBorder == null) {
            equipSearchTitleBorder = new BaseTitledBorder("設備検索");
        }
        return equipSearchTitleBorder;
    }
    
    // IV-V1-2-1 追加開始
    /**
     * <p>[概 要] 設定検索テーブル範囲のタイトルボーダーを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 設定検索テーブル範囲のタイトルボーダー
     */
    private BaseTitledBorder getEsTableBorder() {
        if (getEsTableBorder == null) {
          getEsTableBorder = new BaseTitledBorder("");
        }
        return getEsTableBorder;
    }
    // IV-V1-2-1 追加終了
    
    // IV-V1-2-1 追加開始
    /**
     * <p>[概 要] 設定設備一覧テーブル範囲のタイトルボーダーを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 設定設備一覧テーブル範囲のタイトルボーダー
     */
    private BaseTitledBorder getElTableBorder() {
        if (getElTableBorder == null) {
          getElTableBorder = new BaseTitledBorder("");
        }
        return getElTableBorder;
    }
    // IV-V1-2-1 追加終了

    /**
     * <p>[概 要] エリアラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return エリアラベル
     */
    private BaseLabel getAreaLabel() {
        if (areaLabel == null) {
            areaLabel = new BaseLabel("エリア：");
            areaLabel.setLocation(15, 22);
            areaLabel.setSize(56, 20);
        }
        return areaLabel;
    }

    /**
     * <p>[概 要] 県域ラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 県域ラベル
     */
    private BaseLabel getPrefectureLabel() {
        if (prefectureLabel == null) {
            prefectureLabel = new BaseLabel("県域：");
            prefectureLabel.setLocation(181, 22);
            prefectureLabel.setSize(42, 20);
        }
        return prefectureLabel;
    }

    /**
     * <p>[概 要] 設定設備一覧コメントラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] v2_2-20 追加</p>
     * @return 設定設備一覧コメントラベル
     */
    private BaseLabel getEquipListCommentLabel() {
        if (equipListCommentLabel == null) {
            equipListCommentLabel = new BaseLabel("設定設備一覧に表示された設備は、監視対象外となります。");
            equipListCommentLabel.setLocation(140, 168);
            equipListCommentLabel.setSize(350, 20);
        }
        return equipListCommentLabel;
    }

    /**
     * <p>[概 要] 全表示ラジオボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] v2_2-20 削除</p>
     * @return 全表示ラジオボタン
     */
    //private BaseRadioButton getAllRadioButton() {
    //    if (allRadioButton == null) {
    //        allRadioButton = new BaseRadioButton("全表示");
    //        allRadioButton.setLocation(8, 15);
    //        allRadioButton.setSize(62, 20);
    //        sinsetuGroup.add(allRadioButton);
    //    }
    //    return allRadioButton;
    //}

    /**
     * <p>[概 要] 個別表示ラジオボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] v2_2-20 削除</p>
     * @return 個別表示ラジオボタン
     */
    //private BaseRadioButton getIndivisualRadioButton() {
    //    if (individualRadioButton == null) {
    //        individualRadioButton = new BaseRadioButton("個別表示");
    //        individualRadioButton.setLocation(75, 15);
    //        individualRadioButton.setSize(76, 20);
    //        sinsetuGroup.add(individualRadioButton);
    //    }
    //    return individualRadioButton;
    //}

    /**
     * <p>[概 要] 検索ボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 検索ボタン
     */
    private BaseButton getSearchButton() {
        if (searchButton == null) {
            searchButton = new BaseButton("検索");
            searchButton.setLocation(341, 20);
        }
        return searchButton;
    }

    /**
     * <p>[概 要] 全選択ボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 全選択ボタン
     */
    private BaseButton getAllSelectButton() {
        if (allSelectButton == null) {
            allSelectButton = new BaseButton("全選択");
            allSelectButton.setLocation(15, 198);
        }
        return allSelectButton;
    }

    /**
     * <p>[概 要] 全解除ボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 全解除ボタン
     */
    private BaseButton getAllCancelButton() {
        if (allCancelButton == null) {
            allCancelButton = new BaseButton("全解除");
            allCancelButton.setLocation(145, 198);
        }
        return allCancelButton;
    }

    /**
     * <p>[概 要] 設備追加ボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 設備追加ボタン
     */
    private BaseButton getAddButton() {
        if (addButton == null) {
            addButton = new BaseButton("設備追加");
            addButton.setLocation(315, 198);
        }
        return addButton;
    }

    /**
     * <p>[概 要] 削除ボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 削除ボタン
     */
    private BaseButton getDeleteButton() {
        if (deleteButton == null) {
            deleteButton = new BaseButton("削除");
            deleteButton.setLocation(15, 168);
        }
        return deleteButton;
    }

    /**
     * <p>[概 要] 登録ボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 登録ボタン
     */
    private BaseButton getEntryButton() {
        if (entryButton == null) {
            entryButton = new BaseButton("登録");
            //v2_2-20変更行
            //entryButton.setLocation(12, 488);
            entryButton.setLocation(12, 445);
            entryButton.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {

                    // メッセージを生成
                    reqMessage = new SetupNewEquipMonitorBO();

                    // 端末共通情報を生成
                    ClientCommonInfo info = ClientCommonInfo.getInstance();

                    if (info.getUserKbnCd() != UserDivCdConstants.REGULATION_TERMINAL_USER) {
                        int operation = TermManageUtil.getUpdOperation(info.getUserKbnCd());
                        if (operation == NullValueConstants.INT_NULL) {
                            // ダイアログ表示
                            dialog = getDialog("CB08004",
                                    DialogConstants.MESSAGE_KIND_WARNING,
                                    DialogConstants.BUTTON_KIND_OK,
                                    null);
                            dialog.showDialog();
                            return;
                        }
                        // 運用状態を設定
                        reqMessage.setOperationFlg(operation == GekijinFlgConstants.SEVERE_OPERATION
                                                   ? true : false);
                    }

                    // ダイアログ表示
                    dialog = getDialog("CB08001",
                            DialogConstants.MESSAGE_KIND_QUESTION,
                            DialogConstants.BUTTON_KIND_YESNO,
                            null);
                    dialog.showDialog();
                }
            });
        }
        return entryButton;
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
            areaComboBox.setLocation(71, 20);
            areaComboBox.setSize(100, 25);
        }
        return areaComboBox;
    }

    /**
     * <p>[概 要] 県域コンボボックスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 県域コンボボックス
     */
    private BaseComboBox getPrefectureComboBox() {
        if (prefectureComboBox == null) {
            prefectureComboBox = new BaseComboBox();
            prefectureComboBox.setLocation(223, 20);
            prefectureComboBox.setSize(100, 25);
            //1行目に表示する空行を設定
            BaseComboBoxItem comboItem1 = new BaseComboBoxItem(null, null);
            prefectureComboBox.addBaseComboBoxItem(comboItem1);
        }
        return prefectureComboBox;
    }

    /**
     * <p>[概 要] 検索用バッファテーブルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 検索用バッファテーブル
     */
    private BaseTable getEquipSearchBufferTable() {

        if (equipSearchBufferTable == null) {
            // IV-V1-2-1 変更開始
            //equipSearchBufferTable = createEquipSearchTable();
            BaseTableDataModel model = new BaseTableDataModel();
            equipSearchBufferTable = new BaseTable(model, COLUMN_WIDTH);
            // コンパレータを設定
            equipSearchBufferTable.setComparator(new DataCompare());
            //マウスリスナの登録
            EquipSearchTableMouseListener mouseListener = new EquipSearchTableMouseListener();
            equipSearchBufferTable.addMouseListener(mouseListener);
            // IV-V1-2-1 変更終了
        }
        return equipSearchBufferTable;
    }

    /**
     * <p>[概 要] 設備検索テーブルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 設備検索テーブル
     */
    private BaseTable getEquipSearchTable() {

        if (equipSearchTable == null) {
            // IV-V1-2-1 変更開始
            // equipSearchTable = createEquipSearchTable();
            BaseTableDataModel model = new BaseTableDataModel();
            equipSearchTable = new BaseTable(model, COLUMN_WIDTH);
            // コンパレータを設定
            equipSearchTable.setComparator(new DataCompare());
            //マウスリスナの登録
            EquipSearchTableMouseListener mouseListener = new EquipSearchTableMouseListener();
            equipSearchTable.addMouseListener(mouseListener);
            // IV-V1-2-1 変更終了
            equipSearchTable.setVisible(false);
        }
        return equipSearchTable;
    }

    /**
     * <p>[概 要] 設備検索テーブルを生成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 設備検索テーブル
     */
    private BaseTable createEquipSearchTable() {
      
        // IV-V1-2-1 変更開始
        // テーブルの生成
        //BaseTable table = new BaseTable();
        // テーブルのデータモデルを生成
        BaseTableDataModel model = new BaseTableDataModel();
        BaseTable table = new BaseTable(model, COLUMN_WIDTH);
        // IV-V1-2-1 変更終了

        //v2_2-20追加開始
        //枠線
        table.setBorder(BorderFactory.createEtchedBorder());
        //v2_2-20追加終了
        
        // IV-V1-2-1 削除開始
        //// 選択状態を暗くする
        //table.getCellAreaHandler().setTableCellInfo(new BaseTableCellInfo());
        ////垂直スクロールバーを必要なときに設定
        //table.setVertSBDisplay(JCTableEnum.SBDISPLAY_AS_NEEDED);
        ////選択できない状態にする
        //table.setSelectionPolicy(JCTableEnum.SELECT_NONE);
        // IV-V1-2-1 削除終了
        
        // カラムヘッダ行グループの生成
        BaseTableRowGroup columnHeader = new BaseTableRowGroup(EQUIP_TABLE_COLUMN_SIZE);
        
        // IV-V1-2-1 追加行
        for (int grouploop = 0; grouploop < EQUIP_TABLE_COLUMN_HEDAER.length; grouploop++) {
        
        // カラムヘッダ行の生成
        BaseTableRow colRow = new BaseTableRow(EQUIP_TABLE_COLUMN_SIZE);
        for (int rowloop = 0; rowloop < EQUIP_TABLE_COLUMN_SIZE; rowloop++) {
            // カラムヘッダセルの値を設定
            colRow.setValueAt(EQUIP_TABLE_COLUMN_HEDAER[rowloop], rowloop);
            // IV-V1-2-1 削除行
            //colRow.setCellStyleAt(getCellStyle(JLabel.CENTER, 0, 1, rowloop), rowloop); //セルスタイルの設定
            
            // IV-V1-2-1 追加開始
            // 行の高さを設定
            colRow.setHeight(TABLE_HEADER_ROW_HEIGHT);
            //カラムヘッダ行のセルスタイルの設定
            BaseCellStyle cellStyle = new BaseCellStyle();
            cellStyle.setEditable(false);                               
            
            // セルスタイルに背景色を設定
            cellStyle.setBackground(new Color(205, 205, 205));
            // セルスタイルに水平表示位置を設定
            cellStyle.setHorizontalAlignment(SwingConstants.CENTER);
            // セルスタイルに垂直表示位置を設定
            cellStyle.setVerticalAlignment(SwingConstants.CENTER);
            
            if(grouploop == 0) {
              if(rowloop == 6) {
                cellStyle.setBorder(new MyBevelBorder(BevelBorder.RAISED, true, true,
                    true, false));
                
              } else if(rowloop == 7) {
                cellStyle.setBorder(new MyBevelBorder(BevelBorder.RAISED, true, false,
                    true, true));
                
              } else if(rowloop == 8) {
                cellStyle.setBorder(new MyBevelBorder(BevelBorder.RAISED, true, true,
                    true, true));
                
              } else {
                cellStyle.setBorder(new MyBevelBorder(BevelBorder.RAISED, true, true,
                    true, true)); 
              }
            } else if(grouploop == 1) {
              cellStyle.setBorder(new MyBevelBorder(BevelBorder.RAISED, false, true,
                  true, true));
            } else {
              cellStyle.setBorder(new MyBevelBorder(BevelBorder.RAISED, false, true,
                  true, true));
            }
            
            colRow.setCellStyleAt(cellStyle, rowloop);
            // IV-V1-2-1 追加終了
        }
        // カラムヘッダ行グループに追加する
        columnHeader.addTableRow(colRow);
        
        // IV-V1-2-1 追加行
        }
        
        // IV-V1-2-1 削除開始
        //// テーブルへヘッダ行の設定
        //table.setColumnHeader(columnHeader, COLUMN_WIDTH);
        //
        //// テーブルの設定
        //table.setEnabled(true);
        //table.setLocation(15, 50);
        //table.setSize(915, 143);
        // IV-V1-2-1 削除終了
        
        // IV-V1-2-1 追加行
        table.setColumnHeader(columnHeader);
        
        // コンパレータを設定
        table.setComparator(new DataCompare());

        table.repaint();
        
        // IV-V1-2-1 追加開始
        //マウスリスナの登録
        EquipSearchTableMouseListener mouseListener = new EquipSearchTableMouseListener();
        table.addMouseListener(mouseListener);
        // IV-V1-2-1 追加終了
               
        return table;
    }

    /**
     * <p>[概 要] 設定用バッファテーブルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 設定用バッファテーブル
     */
    private BaseTable getEquipListBufferTable() {

        if (equipListBufferTable == null) {
            // IV-V1-2-1 変更開始
            // equipListBufferTable = createEquipListTable();
            BaseTableDataModel model = new BaseTableDataModel();
            equipListBufferTable = new BaseTable(model, COLUMN_WIDTH);
            // コンパレータを設定
            equipListBufferTable.setComparator(new DataCompare());
            //マウスリスナの登録
            EquipListTableMouseListener mouseListener = new EquipListTableMouseListener();
            equipListBufferTable.addMouseListener(mouseListener);
            // IV-V1-2-1 変更終了
        }
        return equipListBufferTable;
    }

    /**
     * <p>[概 要] 設備設定テーブルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 設備設定テーブル
     */
    private BaseTable getEquipListTable() {
        
        if (equipListTable == null) {
            // IV-V1-2-1 変更開始
            // equipListTable = createEquipListTable();
            BaseTableDataModel model = new BaseTableDataModel();
            equipListTable = new BaseTable(model, COLUMN_WIDTH);
            // コンパレータを設定
            equipListTable.setComparator(new DataCompare());
            //マウスリスナの登録
            EquipListTableMouseListener mouseListener = new EquipListTableMouseListener();
            equipListTable.addMouseListener(mouseListener);
            // IV-V1-2-1 変更終了
            equipListTable.setVisible(false);
        }
        return equipListTable;
    }

    /**
     * <p>[概 要] 設定設備テーブルを生成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 設定設備テーブル
     */
    private BaseTable createEquipListTable() {

        // IV-V1-2-1 変更開始
        // テーブルの生成
        //BaseTable table = new BaseTable();
        // テーブルのデータモデルを生成
        BaseTableDataModel model = new BaseTableDataModel();
        BaseTable table = new BaseTable(model, COLUMN_WIDTH);
        // IV-V1-2-1 変更終了
        
        // IV-V1-2-1 追加行
        // ボーダー情報変数を生成
        // IV-V1-2-1 削除行
        // MyBevelBorder cellBorder = null;
      
        //v2_2-20追加開始
        //枠線
        table.setBorder(BorderFactory.createEtchedBorder());
        //v2_2-20追加終了
        
        // IV-V1-2-1 削除開始
        //// 選択状態を暗くする
        //table.getCellAreaHandler().setTableCellInfo(new BaseTableCellInfo());
        ////垂直スクロールバーを必要なときに設定
        //table.setVertSBDisplay(JCTableEnum.SBDISPLAY_AS_NEEDED);
        ////選択できない状態にする
        //table.setSelectionPolicy(JCTableEnum.SELECT_NONE);
        // IV-V1-2-1 削除終了

        // カラムヘッダ行グループの生成
        BaseTableRowGroup columnHeader = new BaseTableRowGroup(EQUIP_TABLE_COLUMN_SIZE);
        
        // IV-V1-2-1 追加行
        for (int grouploop = 0; grouploop < EQUIP_TABLE_COLUMN_HEDAER.length; grouploop++) {

            // カラムヘッダ行の生成
            BaseTableRow colRow = new BaseTableRow(EQUIP_TABLE_COLUMN_SIZE);
            for (int rowloop = 0; rowloop < EQUIP_TABLE_COLUMN_SIZE; rowloop++) {
                // カラムヘッダセルの値を設定
                colRow.setValueAt(EQUIP_TABLE_COLUMN_HEDAER[rowloop], rowloop);
                // IV-V1-2-1 削除行
                //colRow.setCellStyleAt(getCellStyle(JLabel.CENTER, 0, 1, rowloop), rowloop); //セルスタイルの設定
           
                // IV-V1-2-1 追加開始
                // 行の高さを設定
                colRow.setHeight(TABLE_HEADER_ROW_HEIGHT);    
                //カラムヘッダ行のセルスタイルの設定
                BaseCellStyle cellStyle = new BaseCellStyle();
                cellStyle.setEditable(false);
                // セルスタイルに背景色を設定
                cellStyle.setBackground(new Color(205, 205, 205));
                // セルスタイルに水平表示位置を設定
                cellStyle.setHorizontalAlignment(SwingConstants.CENTER);
                // セルスタイルに垂直表示位置を設定
                cellStyle.setVerticalAlignment(SwingConstants.CENTER);
            
                if(grouploop == 0) {
                    if(rowloop == 6) {
                        cellStyle.setBorder(new MyBevelBorder(BevelBorder.RAISED, true, true, true, false));
                        
                    } else if(rowloop == 7) {
                        cellStyle.setBorder(new MyBevelBorder(BevelBorder.RAISED, true, false, true, true));
                        
                    } else if(rowloop == 8) {
                        cellStyle.setBorder(new MyBevelBorder(BevelBorder.RAISED, true, true, true, true));
                        
                    } else {
                        cellStyle.setBorder(new MyBevelBorder(BevelBorder.RAISED, true, true, true, true)); 
                    }
                } else if(grouploop == 1) {
                    cellStyle.setBorder(new MyBevelBorder(BevelBorder.RAISED, false, true, true, true));
                } else {
                    cellStyle.setBorder(new MyBevelBorder(BevelBorder.RAISED, false, true, true, true));
                }
                colRow.setCellStyleAt(cellStyle, rowloop);
                // IV-V1-2-1 追加終了
                    }
                // カラムヘッダ行グループに追加する
                columnHeader.addTableRow(colRow);
                
                // IV-V1-2-1 追加行
        }
        
        
        // IV-V1-2-1 削除開始
        //// テーブルへヘッダ行の設定
        //table.setColumnHeader(columnHeader, COLUMN_WIDTH);
        //
        // テーブルの設定
        //table.setEnabled(true);
        //table.setLocation(15, 20);
        //table.setSize(915, 143);
        // IV-V1-2-1 削除終了
        
        // IV-V1-2-1 追加行
        table.setColumnHeader(columnHeader);

        // コンパレータを設定
        table.setComparator(new DataCompare());

        table.repaint();
        return table;
    }

    /**
     * <p>[概 要] 設定設備一覧テーブルの行グループを作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param    row 行データ
     * @param    colorStyle カラー設定
     * @return 行グループオブジェクト
     */
    private BaseTableRowGroup makeGroup(SetupNewEquipMonitorBO row, int colorStyle) {

        BaseTableRowGroup detailRowGroup = new BaseTableRowGroup(EQUIP_TABLE_COLUMN_SIZE);

        BaseTableRow detailRow = new BaseTableRow(EQUIP_TABLE_COLUMN_SIZE);

        detailRow.setHeight(21);
        int columnCount = 0;
        //選択チェックボックスを設定
        BaseCheckBox bilChkBox = new BaseCheckBox();
        bilChkBox.addChangeListener(new ChangeListener() {
            public void stateChanged(ChangeEvent e) {
                // 検索テーブルからデータソースを取得
                // CWK2-0280SI4 修正開始
//                BaseTableDataModel tableDataModel = (BaseTableDataModel)equipSearchTable.getDataSource();
                // IV-V1-2-1 変更開始
                //BaseTableDataModel tableDataModel = (BaseTableDataModel)getVisibleSearchTable().getDataSource();
                BaseTableDataModel tableDataModel = getVisibleSearchTable().getBaseTableDataModel();
                // CWK2-0280SI4 修正終了
                // IV-V1-2-1 変更終了
                // 検索テーブルに存在する行数分、以下の処理を繰り返す
                int cnt = tableDataModel.getNumRows();
                // 「ON」になっているチェックボックスをカウンターを初期化
                searchChkCnt = 0;
                equipChkCnt = 0;
                // IV-V1-2-1 変更行
                // for (int i = 1; i < cnt; i++) {
                for (int i = 0; i < cnt; i++) {
                    IBaseTableRow detailRow = tableDataModel.getTableRow(i);
                    BaseCheckBox checkBox = (BaseCheckBox)detailRow.getValueAt(SELECT_POSITION);
                    if (checkBox.isSelected()) {
                        searchChkCnt++;
                    }
                }
                //v2_2-20削除開始
                //検索テーブルのチェックボックスが全てONの時は全選択ボタンを非活性化する
                //if ((cnt - 1) == searchChkCnt) {
                //    allSelectButton.setEnabled(false);
                //} else if ((cnt - 1) > 0) {
                //    allSelectButton.setEnabled(true);
                //}
                //v2_2-20削除終了

                // CWK2-0280SI4 修正開始
//                BaseTableDataModel equipDataModel = (BaseTableDataModel)equipListTable.getDataSource();
                // IV-V1-2-1 変更開始
                //BaseTableDataModel equipDataModel = (BaseTableDataModel)getVisibleListTable().getDataSource();
                BaseTableDataModel equipDataModel = getVisibleListTable().getBaseTableDataModel();
                // CWK2-0280SI4 修正終了
                // IV-V1-2-1 変更終了
                // 設備テーブルに存在する行数分、以下の処理を繰り返す
                cnt = equipDataModel.getNumRows();
                // IV-V1-2-1 変更行
                // for (int i = 1; i < cnt; i++) {
                for (int i = 0; i < cnt; i++) {
                    IBaseTableRow equipdetailRow = equipDataModel.getTableRow(i);
                    BaseCheckBox equipCheckBox = (BaseCheckBox)equipdetailRow.getValueAt(SELECT_POSITION);
                    if (equipCheckBox.isSelected()) {
                        equipChkCnt++;
                    }
                }
                if (searchChkCnt == 0) {
                    //v2_2-20削除行
                    //allCancelButton.setEnabled(false); //全解除ボタンを非活性化
                    addButton.setEnabled(false);       //設備追加ボタンを非活性化
                } else {
                    //v2_2-20削除行
                    //allCancelButton.setEnabled(true); //全解除ボタンを活性化
                    addButton.setEnabled(true);       //設備追加ボタンを活性化
                }
                if (equipChkCnt == 0) {
                    deleteButton.setEnabled(false);  //削除ボタンを非活性化
                } else {
                    deleteButton.setEnabled(true); //削除ボタンを活性化
                }
            }
        });

        bilChkBox.setSelected(false);

        //背景を透明にする
        bilChkBox.setOpaque(false);
        //ラジオボタンをセンタリングする
        bilChkBox.setHorizontalAlignment(JLabel.CENTER);

        detailRow.setValueAt(bilChkBox, columnCount++);                      //  0 選択を設定
        detailRow.setValueAt(row.getBlockName(), columnCount++);             //  1 エリア名称を設定
        detailRow.setValueAt(row.getPrefName(), columnCount++);              //  2 県域を設定
        detailRow.setValueAt(row.getScName(), columnCount++);                //  3 サービスセンタを設定
        detailRow.setValueAt(editBillName(row), columnCount++);              //  4 ビルを設定
        detailRow.setValueAt(row.getFloorName(), columnCount++);             //  5 フロアを設定
        detailRow.setValueAt(editEquipName(row), columnCount++);             //  6 設備を設定

        //号機を設定
        if (row.getGoki() >= 0) {
            detailRow.setValueAt(Integer.toString(row.getGoki()), columnCount++);
        } else {
            detailRow.setValueAt("", columnCount++);
        }

        detailRow.setValueAt(row.getSisnKanName(), columnCount++);           //  8 資産管理会社を設定
        detailRow.setValueAt(row.getSisnJgshName(), columnCount++);          //  9 資産管理事務所を設定
        detailRow.setValueAt(new Integer(row.getBlockCd()), columnCount++);  // 10 ブロック支店CDを設定
        detailRow.setValueAt(new Integer(row.getPrefCd()), columnCount++);   // 11 県域CDを設定
        detailRow.setValueAt(new Integer(row.getScCd()), columnCount++);     // 12 サービスセンタCDを設定
        detailRow.setValueAt(row.getBillId(), columnCount++);                // 13 ビルIDを設定
        detailRow.setValueAt(new Integer(row.getFloorCd()), columnCount++);  // 14 フロアCDを設定
        detailRow.setValueAt(row.getSotiId(), columnCount++);                // 15 装置IDを設定
        detailRow.setValueAt(new Long(row.getKikiCd()), columnCount++);   // 16 機器品名CDを設定
        //v2_2-20追加行
        detailRow.setValueAt(row.getBillKnm(), columnCount++);  //17 ビル読み仮名を設定

        //列ループ
        for (int rowloop = 0; rowloop < EQUIP_TABLE_COLUMN_SIZE; rowloop++) {
            //行にスタイルを設定
            if (rowloop != 7) {
                detailRow.setCellStyleAt(getCellStyle(JLabel.LEFT, 1, colorStyle, rowloop), rowloop);
            } else {
                //号機の場合は右寄せ
                detailRow.setCellStyleAt(getCellStyle(JLabel.RIGHT, 1, colorStyle, rowloop), rowloop);
            }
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
     * @param    rowCnt          列数を示す値
     * @return   セルスタイル
     */
    private BaseCellStyle getCellStyle(int horiznAlignment, int groundSetFlg,
            int colorStyle, int rowCnt) {
        //セルスタイルの設定
        BaseCellStyle cellStyle = new BaseCellStyle(); //セルスタイルの生成
        cellStyle.setEditable(false); //セル編集可否設定
        
        // IV-V1-2-1 追加行
        // ボーダー情報変数を生成
        MyBevelBorder cellBorder = null;

        // 設備と号機の間は罫線を出さない
        if (rowCnt == GOKI_POSITION) {
        // IV-V1-2-1 変更行
//            cellStyle.setCellBorderSides(JCTableEnum.BORDERSIDE_RIGHT
//                    | JCTableEnum.BORDERSIDE_BOTTOM | JCTableEnum.BORDERSIDE_TOP);
            cellBorder = new MyBevelBorder(BevelBorder.LOWERED, true, false, true, true);
        } else if (rowCnt == SOTI_NM_POSITION) {
        // IV-V1-2-1 変更行
//            cellStyle.setCellBorderSides(JCTableEnum.BORDERSIDE_LEFT
//                    | JCTableEnum.BORDERSIDE_BOTTOM | JCTableEnum.BORDERSIDE_TOP);
            cellBorder = new MyBevelBorder(BevelBorder.LOWERED, true, true, true, false);
        } else {
        // IV-V1-2-1 変更行
//            cellStyle.setCellBorderSides(JCTableEnum.BORDERSIDE_ALL);
            cellBorder = new MyBevelBorder(BevelBorder.LOWERED, true, true, true, true);
        }
        if (horiznAlignment == JLabel.LEFT) {
            cellStyle.setHorizontalAlignment(JLabel.LEFT); //水平位置設定(左詰)
        } else if (horiznAlignment == JLabel.RIGHT) {
            cellStyle.setHorizontalAlignment(JLabel.RIGHT); //水平位置設定(右詰)
        } else if (horiznAlignment == JLabel.CENTER) {
            cellStyle.setHorizontalAlignment(JLabel.CENTER); //水平位置設定(中央)
        }
        cellStyle.setVerticalAlignment(JLabel.CENTER); //垂直位置設定(中央)
        if (groundSetFlg == 1) {

            if (colorStyle == 1) {
                cellStyle.setForeground(BaseColorConstants.FORE_WIDGETS); //セル文字色設定
            } else {
                cellStyle.setForeground(ScreenColorConstants.FORE_TEMPORARY_UPD); //セル文字色設定
            }
        }
        // IV-V1-2-1 追加開始
        cellStyle.setBorder(cellBorder);
        // IV-V1-2-1 追加終了
        return cellStyle;
    }

    /**
     * <p>[概 要] 閉じるボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 閉じるボタン
     */
    private BaseButton getCloseButton() {
        if (closeButton == null) {
            closeButton = new BaseButton("閉じる");
            //v2_2-20変更行
            //closeButton.setLocation(843, 488);
            closeButton.setLocation(843, 445);
            closeButton.addActionListener(new CloseButtonActionAdapter(this));
        }
        return closeButton;
    }

    /**
     * <p>[概 要] 終了時に呼ばれるメソッドです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public void closeActionPerformed() {
        //親画面を活性化
        parentFrame.setEnabled(true);
        // 監視状況表示画面から遷移してきた場合
        if (calledProcessId == SetupNewEquipMonitorBO.STTN_MONITOR_TERM) {
            //親画面の初期表示処理を呼び出す
            ((DispMonitorSttnMonitorTermCL)parentFrame).getInitInfomation();
            PublishingConnect.getInstance().removeDispMonitorSttnMonitorTermChildCL();

        // 監視区域表示（災対・情報表示・お客様監視）画面の場合
        } else {
            //親画面の初期表示処理を呼び出す
            ((DispMonitorAreaMesrInfoCustTermCL)parentFrame).getInitInfomation();
        }
        //自画面を破棄
        this.dispose();
    }

    /**
     * <p>[概 要] 現在新設中設備監視設定機能の画面に表示されている設備検索テーブルを返します。</p>
     * <p>[詳 細] ダブルバッファリングされたテーブルのうち、このメソッドが呼び出された
     *            時点で新設中設備監視設定機能の画面に表示されている設備検索テーブルを返します。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0280SI4 対応により追加。</p>
     * @return 新設中設備監視設定機能の画面に表示されているテーブル
     */
    private BaseTable getVisibleSearchTable() {

        // 設備検索テーブルが表示されている場合
        if (getEquipSearchTable().isVisible()) {
            // テーブルを返す。
            return getEquipSearchTable();
        } else {
            // バッファテーブルを返す。
            return getEquipSearchBufferTable();
        }
    }

    /**
     * <p>[概 要] 現在新設中設備監視設定機能の画面に表示されている設備設定テーブルを返します。</p>
     * <p>[詳 細] ダブルバッファリングされたテーブルのうち、このメソッドが呼び出された
     *            時点で新設中設備監視設定機能の画面に表示されている設備設定テーブルを返します。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0280SI4 対応により追加。</p>
     * @return 新設中設備監視設定機能の画面に表示されているテーブル
     */
    private BaseTable getVisibleListTable() {

        // 設備設定テーブルが表示されている場合
        if (getEquipListTable().isVisible()) {
            // テーブルを返す。
            return getEquipListTable();
        } else {
            // バッファテーブルを返す。
            return getEquipListBufferTable();
        }
    }

    /**
     * <p>[概 要] 初期情報取得処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public void getInitInfomation() {

        // メッセージを生成
        reqMessage = new SetupNewEquipMonitorBO();
        //処理Idの設定
        reqMessage.setProcessId("init");

        //呼び出し元画面が監視区域表示（災対・情報表示・お客様監視）画面の場合
        if (parentFrame instanceof DispMonitorAreaMesrInfoCustTermCL) {

            if (MHH.isDebug()) {
                MHH.debug("監視区域表示（災対・情報表示・お客様監視）画面から遷移");
            }
            // 監視区域表示（災対・情報表示・お客様監視）画面から遷移した状態を表す値をセット
            calledProcessId = SetupNewEquipMonitorBO.AREA_MESR_INFO_CUST_TERM;
            reqMessage.setCalledProcessId(calledProcessId);
        //呼び出し元画面が監視状況表示画面の場合
        } else if (parentFrame instanceof DispMonitorSttnMonitorTermCL) {

            if (MHH.isDebug()) {
                MHH.debug("監視状況表示画面から遷移" + reqMessage.toString());
            }
            // 監視状況表示画面から遷移した状態を表す値をセット
            calledProcessId = SetupNewEquipMonitorBO.STTN_MONITOR_TERM;
            reqMessage.setCalledProcessId(calledProcessId);
        }

        // 初期情報取得のイベント処理を非同期で行うスレッド
        SetupNewEquipMonitorEventThread thread = new SetupNewEquipMonitorEventThread(this, reqMessage);
        thread.start();

        if (MHH.isDebug()) {
            MHH.debug("新設中設備監視設定初期情報取得処理要求電文" + reqMessage.toString());
        }
    }

    /**
     * <p>[概 要] コンボボックス情報取得処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public void getComboboxInfomation() {

        // メッセージを生成
        reqMessage = new SetupNewEquipMonitorBO();
        //処理Idの設定
        reqMessage.setProcessId("tke");
        if (areaComboBox.getSelectedCode() != null) {
            //エリアコンボボックスのブロック支店CDをセットする
            reqMessage.setSelectedBlockCd(Integer.parseInt(areaComboBox.getSelectedCode()));
            //設定状況CDを設定(監視区域表示から遷移した場合のみ使用)
            reqMessage.setSetteiCd(setteiCd);
            //画面元遷移情報の設定
            reqMessage.setCalledProcessId(calledProcessId);

            // コンボボックス情報取得のイベント処理を非同期で行うスレッド
            SetupNewEquipMonitorEventThread thread = new SetupNewEquipMonitorEventThread(this, reqMessage);
            thread.start();

            if (MHH.isDebug()) {
                MHH.debug("新設中設備監視設定コンボ情報取得処理要求電文" + reqMessage.toString());
            }
        }
    }

    /**
     * <p>[概 要] 新設中設備監視設定検索処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public void searchSinsetuData() {

        // メッセージを生成
        reqMessage = new SetupNewEquipMonitorBO();
        //処理Idの設定(登録処理)
        reqMessage.setProcessId("srch");
        //検索条件(エリアコード)の設定
        reqMessage.setSelectedBlockCd(Integer.parseInt(areaComboBox.getSelectedCode()));
        //検索条件(県域コード)の設定
        reqMessage.setSelectedPreCd(Integer.parseInt(prefectureComboBox.getSelectedCode()));
        //画面元遷移情報の設定
        reqMessage.setCalledProcessId(calledProcessId);

        // 新設中設備監視設定登録のイベント処理を非同期で行うスレッド
        SetupNewEquipMonitorEventThread thread = new SetupNewEquipMonitorEventThread(this, reqMessage);
        thread.start();

        if (MHH.isDebug()) {
            MHH.debug("新設中設備監視設定検索処理要求電文" + reqMessage.toString());
        }
    }

    /**
     * <p>[概 要] 新設中設備監視設定登録処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public void entrySetupSinsetuData() {

        // 処理Idの設定(登録処理)
        reqMessage.setProcessId("ent");
        // 設定状況CDを設定(監視区域表示から遷移した場合のみ使用)
        reqMessage.setSetteiCd(setteiCd);
        // 登録情報編集処理
        editEntryInfomation(reqMessage);
        // 画面元遷移情報の設定
        reqMessage.setCalledProcessId(calledProcessId);
        // 新設中設備監視設定登録のイベント処理を非同期で行うスレッド
        SetupNewEquipMonitorEventThread thread = new SetupNewEquipMonitorEventThread(this, reqMessage);
        thread.start();

        if (MHH.isDebug()) {
            MHH.debug("新設中設備監視設定登録処理要求電文" + reqMessage.toString());
        }
    }

    /**
     * <p>[概 要] 結果電文の反映処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param resMessage 結果電文
     * @return dialogMessageId ダイアログ用メッセージID
     */
    //CW22-0236SI 修正開始
    //protected void executeInfoDisp(SetupNewEquipMonitorBO resMessage) {
    protected String executeInfoDisp(SetupNewEquipMonitorBO resMessage) {
          
    //CW22-0236SI 修正終了
        //CWK2-0132FC 修正開始
        //ウィンドウが初期表示の場合のみフラグにfalseを設定する。
        if (nowFirstOpen) {
            nowFirstOpen = false;
        }
        //CWK2-0132FC 修正終了

        //CW22-0236SI 追加行
        String dialogMessageId = null;

        //初期情報反映
        if (resMessage.getProcessId().equals("init")) {
            executeInfoDispInit(resMessage);
        //コンボボックス情報取得処理
        } else if (resMessage.getProcessId().equals("tke")) {
            executeInfoDispCombo(resMessage);
        //検索情報取得処理
        } else if (resMessage.getProcessId().equals("srch")) {
            //CW22-0236SI 修正開始
            //executeInfoDispSrch(resMessage);
            dialogMessageId = executeInfoDispSrch(resMessage);
            //CW22-0236SI 修正終了
        //登録処理
        } else if (resMessage.getProcessId().equals("ent")) {
            executeInfoDispEnt(resMessage);
        }

        //CW22-0236SI 追加行
        return dialogMessageId;

    }

    /**
     * <p>[概 要] 画面を非活性制御します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    protected void setErrorEnabled() {
        //CWK2-0132FC 修正開始
        isWindowClose = true;  //ウィンドウクローズ判定フラグに閉じる設定する。
        //CWK2-0132FC 修正終了

        //CWK2-0280SI4 修正開始
//        equipSearchTable.setEnabled(false);
//        equipListTable.setEnabled(false);
        getVisibleSearchTable().setEnabled(false);      //設備検索テーブルを非活性
        getVisibleListTable().setEnabled(false);        //設備設定テーブルを非活性
        //CWK2-0280SI4 修正終了
        //v2_2-20削除開始
        //allRadioButton.setEnabled(false);
        //individualRadioButton.setEnabled(false);
        //v2_2-20削除終了
        areaComboBox.setEnabled(false);
        prefectureComboBox.setEnabled(false);
        searchButton.setEnabled(false);
        allSelectButton.setEnabled(false);
        allCancelButton.setEnabled(false);
        addButton.setEnabled(false);
        deleteButton.setEnabled(false);
        entryButton.setEnabled(false);
        // 閉じるボタンにフォーカスを移す。
        closeButton.requestFocus();

    }

    /**
     * <p>[概 要] 画面情報をクリアします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    protected void frameClear() {

        //CWK2-0280SI4 修正開始
//        equipSearchTable.removeAllData();
//        equipListTable.removeAllData();
        getVisibleSearchTable().removeAllData();    //設備検索テーブルをクリア
        getVisibleListTable().removeAllData();      //設備設定テーブルをクリア
        //CWK2-0280SI4 修正終了
        //v2_2-20削除開始
        //allRadioButton.setSelected(false);
        //individualRadioButton.setSelected(false);
        //v2\2-20削除終了
        areaComboBox.removeAllItems();
        prefectureComboBox.removeAllItems();
    }

    /**
     * <p>[概 要] 初期情報取得の結果電文の反映処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param resMessage 結果電文
     */
    private void executeInfoDispInit(SetupNewEquipMonitorBO resMessage) {

        // IV-V1-2-1 追加開始
        if(sPaneEs == null) {
        // スクロールバーの表示設定を垂直は必要になったら表示、水平も必要になったら表示に設定して生成
            sPaneEs = new JScrollPane(JScrollPane.VERTICAL_SCROLLBAR_ALWAYS, JScrollPane.HORIZONTAL_SCROLLBAR_ALWAYS);
            sPaneEs.setLocation(1, 19);
            sPaneEs.setSize(915, 125);
            sPaneEs.setViewport(new JViewport());
            sPaneEs.getViewport().setBackground(BaseColorConstants.BACK_WIDGETS);
            sPaneEs.setBorder(new LineBorder(Color.BLUE, 0));
            sPaneEs.setVisible(true);
            getEsTablePanel.add(sPaneEs, null);
            // ヘッダーカラムをデータのスクロールに連動設定
            sPaneEquipSearchHeader.getHorizontalScrollBar().setModel(
                sPaneEs.getHorizontalScrollBar().getModel()
            );
            
            sPaneEs.setViewportView(getEquipSearchBufferTable());
        }
        // IV-V1-2-1 追加終了

        // IV-V1-2-1 追加開始
        if(sPaneEl == null) {
        // スクロールバーの表示設定を垂直は必要になったら表示、水平も必要になったら表示に設定して生成
            sPaneEl = new JScrollPane(JScrollPane.VERTICAL_SCROLLBAR_ALWAYS, JScrollPane.HORIZONTAL_SCROLLBAR_ALWAYS);
            sPaneEl.setLocation(1, 19);
            sPaneEl.setSize(915, 125);
            sPaneEl.setViewport(new JViewport());
            sPaneEl.getViewport().setBackground(BaseColorConstants.BACK_WIDGETS);
            sPaneEl.setBorder(new LineBorder(Color.BLUE, 0));
            sPaneEl.setVisible(true);
            getElTablePanel.add(sPaneEl, null);

            // ヘッダーカラムをデータのスクロールに連動設定
            sPaneEquipListHeader.getHorizontalScrollBar().setModel(
                sPaneEl.getHorizontalScrollBar().getModel()
            );
            
            sPaneEl.setViewportView(getEquipListBufferTable());
        }
        // IV-V1-2-1 追加終了

        //サーバ側で取得した設定状況コードをクラス変数にセット(監視区域表示から遷移した場合のみ使用)
        setteiCd = resMessage.getSetteiCd();

        //エリアコンボボックスの編集
        setAreaComboBoxItem(resMessage);
        //県域コンボボックスの編集
        setPrefectureComboBoxItem(resMessage);

        //初期表示時は０件なので、以下のボタンを非活性化する
        allSelectButton.setEnabled(false); //全選択ボタンを非活性化
        allCancelButton.setEnabled(false); //全解除ボタンを非活性化
        addButton.setEnabled(false);       //設備追加ボタンを非活性化
        deleteButton.setEnabled(false);    //削除ボタンを非活性化

        //全選択ボタンにアクションリスナーを追加
        allSelectButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                // テーブルからデータソースを取得
                //CWK2-0280SI4 修正開始
//                BaseTableDataModel tableDataModel = (BaseTableDataModel) equipSearchTable.getDataSource();
                // IV-V1-2-1 変更開始
                //BaseTableDataModel tableDataModel = (BaseTableDataModel) getVisibleSearchTable().getDataSource();
                BaseTableDataModel tableDataModel =  getVisibleSearchTable().getBaseTableDataModel();
                //CWK2-0280SI4 修正終了
                // IV-V1-2-1 変更終了

                // テーブルに存在する行数分、以下の処理を繰り返す
                // IV-V1-2-1 変更行
                // for (int datacnt = 1; datacnt < tableDataModel.getNumRows(); datacnt++) {
                for (int datacnt = 0; datacnt < tableDataModel.getNumRows(); datacnt++) {
                    IBaseTableRow detailRow = tableDataModel.getTableRow(datacnt);

                    // すべての検索データの「選択」チェックボックスをオンにする
                    BaseCheckBox checkBox = (BaseCheckBox)detailRow.getValueAt(SELECT_POSITION);
                    checkBox.setSelected(true);
                    detailRow.setValueAt(checkBox, SELECT_POSITION); //すべてチェックしてセットする
                }
                //CWK2-0280SI4 修正開始
//                equipSearchTable.repaint();
                getVisibleSearchTable().repaint();
                //CWK2-0280SI4 修正終了
            }
        });

        //全解除ボタンにアクションリスナーを追加
        allCancelButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                // 検索テーブルからデータソースを取得
                //CWK2-0280SI4 修正開始
//                BaseTableDataModel tableDataModel = (BaseTableDataModel) equipSearchTable.getDataSource();
                // IV-V1-2-1 変更開始
                //BaseTableDataModel tableDataModel = (BaseTableDataModel) getVisibleSearchTable().getDataSource();
                BaseTableDataModel tableDataModel =  getVisibleSearchTable().getBaseTableDataModel();
                //CWK2-0280SI4 修正終了
                // IV-V1-2-1 変更終了

                // テーブルに存在する行数分、以下の処理を繰り返す
                // IV-V1-2-1 変更行
                // for (int datacnt = 1; datacnt < tableDataModel.getNumRows(); datacnt++) {
                for (int datacnt = 0; datacnt < tableDataModel.getNumRows(); datacnt++) {
                    IBaseTableRow detailRow = tableDataModel.getTableRow(datacnt);

                    // すべての検索データの「選択」チェックボックスをオフにする
                    BaseCheckBox checkBox = (BaseCheckBox)detailRow.getValueAt(SELECT_POSITION);
                    checkBox.setSelected(false);
                    detailRow.setValueAt(checkBox, SELECT_POSITION); //すべてチェックをOFFにしてセットする
                }
                //CWK2-0280SI4 修正開始
//                equipSearchTable.repaint();
                getVisibleSearchTable().repaint();
                //CWK2-0280SI4 修正終了
            }
        });

        //設備追加ボタンにアクションリスナーを追加
        addButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                // 検索テーブルからデータソースを取得
                //CWK2-0280SI4 修正開始
//                BaseTableDataModel tableDataModel = (BaseTableDataModel) equipSearchTable.getDataSource();
                // IV-V1-2-1 変更開始
                //BaseTableDataModel tableDataModel = (BaseTableDataModel) getVisibleSearchTable().getDataSource();
                BaseTableDataModel tableDataModel =  getVisibleSearchTable().getBaseTableDataModel();
                //CWK2-0280SI4 修正終了
                // IV-V1-2-1 変更終了
                List searchList = tmpSearchTableList;

                // テーブルに存在する行数分、以下の処理を繰り返す
                int cnt = tableDataModel.getNumRows();
                // IV-V1-2-1 変更行
                //  for (int datacnt = 1; datacnt < cnt; datacnt++) {
                for (int datacnt = 0; datacnt < cnt; datacnt++) {
                    IBaseTableRow detailRow = tableDataModel.getTableRow(datacnt);
                    IBaseTableRowGroup group = detailRow.getTableRowGroup();
                    // 「選択」チェックボックスの状態を取得し、オンならば設備検索テーブルに受け渡す
                    BaseCheckBox checkBox = (BaseCheckBox)detailRow.getValueAt(SELECT_POSITION);
                    if (checkBox.isSelected()) {
                        if (MHH.isDebug()) {
                            MHH.debug("設備追加レコード"
                                    + detailRow.getValueAt(1)
                                    + detailRow.getValueAt(2)
                                    + detailRow.getValueAt(3)
                                    + detailRow.getValueAt(4)
                                    + detailRow.getValueAt(5)
                                    + detailRow.getValueAt(6)
                                    + detailRow.getValueAt(7));
                        }

                        //CWK2-0280SI4 修正開始
//                        getEquipListTable().compareAdditionTableRowGroup
//                           (makeGroup((SetupNewEquipMonitorBO)searchList.get(datacnt - 1), 2));
                        // IV-V1-2-1 変更開始
                        //getVisibleListTable().compareAdditionTableRowGroup                        
                        //(makeGroup((SetupNewEquipMonitorBO)searchList.get(datacnt - 1), 2));
                        //CWK2-0280SI4 修正終了
                        getVisibleListTable().compareAdditionTableRowGroup  
                        (makeGroup((SetupNewEquipMonitorBO)searchList.get(datacnt), 2));                        
                        // IV-V1-2-1 変更終了

                        // 設備設定テーブルの格納配列にデータを追加する
                        // IV-V1-2-1 変更行
                        //instlEquipTableList.add(searchList.get(datacnt - 1));
                        instlEquipTableList.add(searchList.get(datacnt));

                        // 該当行を削除
                        //CWK2-0280SI4 修正開始
//                        getEquipSearchTable().removeTableRowGroup(group);
                        getVisibleSearchTable().removeTableRowGroup(group);
                        //CWK2-0280SI4 修正終了
                        // IV-V1-2-1 変更行
                        //searchList.remove(datacnt - 1);
                        searchList.remove(datacnt);                      

                        // 削除した行数分、カウント変数を減らす                       
                        datacnt--;
                        cnt--;
                    }
                }
                

                //設備テーブル内のチェックボックスを全てOFFにする
                //CWK2-0280SI4 修正開始
//                BaseTableDataModel equipTableModel = (BaseTableDataModel)getEquipListTable().getDataSource();
                // IV-V-2-1 変更開始
                //BaseTableDataModel equipTableModel = (BaseTableDataModel)getVisibleListTable().getDataSource();
                BaseTableDataModel equipTableModel =  getVisibleListTable().getBaseTableDataModel();
                //CWK2-0280SI4 修正終了
                // IV-V-2-1 変更終了
                // テーブルに存在する行数分、以下の処理を繰り返す
                // IV-V1-2-1 変更行
                // for (int datacnt = 1; datacnt < equipTableModel.getNumRows(); datacnt++) {
                for (int datacnt = 0; datacnt < equipTableModel.getNumRows(); datacnt++) {
                    IBaseTableRow detailRow = equipTableModel.getTableRow(datacnt);

                    // すべての検索データの「選択」チェックボックスをオフにする
                    BaseCheckBox checkBox = (BaseCheckBox)detailRow.getValueAt(SELECT_POSITION);
                    checkBox.setSelected(false);
                    detailRow.setValueAt(checkBox, SELECT_POSITION); //すべてチェックをOFFにしてセットする
                }

                reqMessage.setSearchTableDetail(searchList);
                //設備一覧テーブルの格納配列データをソートする
                java.util.Collections.sort(instlEquipTableList, new DataListCompare());

                //v2_2-20変更開始
                //検索テーブルに1件以上データがある場合は全選択ボタンを活性化する。
                //if (searchList.size() > 0) {
                //    allSelectButton.setEnabled(true);  //全選択ボタンを活性化
                //}
                //追加処理を行った後は全てのチェックボックスがOFFになるので、全解除、追加ボタンを非活性化する。
                //allCancelButton.setEnabled(false); //全解除ボタンを非活性化
                //検索テーブルに1件以上データがある場合は全選択、全解除ボタンを活性化する。
                if (searchList.size() > 0) {
                    allSelectButton.setEnabled(true);  //全選択ボタンを活性化
                    allCancelButton.setEnabled(true); //全解除ボタンを活性化
                } else {
                    allSelectButton.setEnabled(false);  //全選択ボタンを活性化
                    allCancelButton.setEnabled(false); //全解除ボタンを非活性化
                }
                //v2_2-20変更終了
                //追加処理を行った後は全てのチェックボックスがOFFになるので、追加ボタンを非活性化する。
                addButton.setEnabled(false);       //設備追加ボタンを非活性化
            }
        });

        //削除ボタンにアクションリスナーを追加
        deleteButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                // 設定テーブルからデータソースを取得
                //CWK2-0280SI4 修正開始
//                BaseTableDataModel tableDataModel = (BaseTableDataModel) equipListTable.getDataSource();
                // IV-V1-2-1 変更開始
                //BaseTableDataModel tableDataModel = (BaseTableDataModel) getVisibleListTable().getDataSource();
                BaseTableDataModel tableDataModel =  getVisibleListTable().getBaseTableDataModel();
                //CWK2-0280SI4 修正終了
                // IV-V1-2-1 変更終了
                // テーブルに存在する行数分、以下の処理を繰り返す
                int cnt = tableDataModel.getNumRows();
                //CW22-0189SI 追加開始
                //再検索フラグ(true:再検索 false:再検索しない)
                boolean searchSinsetuFlg = false;               
                //CW22-0189SI 追加終了
                // IV-V1-2-1 変更行
                // for (int datacnt = 1; datacnt < cnt; datacnt++) {
                for (int datacnt = 0; datacnt < cnt; datacnt++) {
                    IBaseTableRow detailRow = tableDataModel.getTableRow(datacnt);
                    IBaseTableRowGroup group = detailRow.getTableRowGroup();

                    // 「選択」チェックボックスの状態を取得し、オンならば削除する
                    BaseCheckBox checkBox = (BaseCheckBox)detailRow.getValueAt(SELECT_POSITION);
                    if (checkBox.isSelected()) {
                        //CW22-0189SI 追加開始
                        //再検索を判定する
                        if (tmpSearchTableList !=null && tmpSearchTableList.size() > 0){
                            //設備検索一覧に表示されているエリア／県域が同じ場合に再検索
                            if(((Integer)detailRow.getValueAt(AREA_CD_POSITION)).intValue() ==
                                ((SetupNewEquipMonitorBO)tmpSearchTableList.get(0)).getBlockCd() && 
                                ((Integer)detailRow.getValueAt(PREF_CD_POSITION)).intValue() ==
                                ((SetupNewEquipMonitorBO)tmpSearchTableList.get(0)).getPrefCd()){
                                //再検索フラグを設定
                                searchSinsetuFlg = true;
                                
                            }
        
                        } else {
                            //エリア、県域コンボボックスのエリア／県域が同じ場合に再検索
                            if(areaComboBox.getSelectedCode() != null && prefectureComboBox.getSelectedCode() != null) {                            
                                if (((Integer)detailRow.getValueAt(AREA_CD_POSITION)).intValue() == 
                                    Integer.parseInt(areaComboBox.getSelectedCode()) && 
                                    ((Integer)detailRow.getValueAt(PREF_CD_POSITION)).intValue() == 
                                     Integer.parseInt(prefectureComboBox.getSelectedCode())){
                                    //再検索フラグを設定
                                    searchSinsetuFlg = true;
                                }
                            }
                        }                                               
                        //CW22-0189SI 追加終了
                        // 該当行を削除
                        //CWK2-0280SI4 修正開始
//                        equipListTable.removeTableRowGroup(group);
                        getVisibleListTable().removeTableRowGroup(group);
                        //CWK2-0280SI4 修正終了

                        if (MHH.isDebug()) {
                            MHH.debug("設定テーブルから削除");
                            // IV-V1-2-1 変更行
                            //MHH.debug(instlEquipTableList.get(datacnt - 1).toString());
                            MHH.debug(instlEquipTableList.get(datacnt).toString());
                        }

                        // 設定テーブルの格納配列から削除
                        // IV-V1-2-1 変更行
                        //instlEquipTableList.remove(datacnt - 1);
                        instlEquipTableList.remove(datacnt);

                        // 削除した行数分、カウント変数を減らす
                        datacnt--;
                        cnt--;
                    }
                }
                //削除処理を行った後はチェックボックスが全てOFFになるので削除ボタンを非活性化する
                deleteButton.setEnabled(false);
                //CW22-0189SI 修正開始
                // 再検索を行う                
                //searchSinsetuData();
                if(searchSinsetuFlg){
                    searchSinsetuData();
                }
                //CW22-0189SI 修正終了
            }
        });

        //v2_2-20削除開始
        //全表示ラジオボタンにアクションリスナを設定する
        //allRadioButton.addActionListener(new ActionListener() {
            //public void actionPerformed(ActionEvent e) {
                //CWK2-0280SI4 修正開始
//                equipSearchTable.setEnabled(false);
//                equipListTable.setEnabled(false);
//                setCheckBoxEnabled((BaseTableDataModel)equipSearchTable.getDataSource(), false);
//                setCheckBoxEnabled((BaseTableDataModel)equipListTable.getDataSource(), false);
                //getVisibleSearchTable().setEnabled(false);
                //getVisibleListTable().setEnabled(false);
                //setCheckBoxEnabled((BaseTableDataModel)getVisibleSearchTable().getDataSource(), false);
                //setCheckBoxEnabled((BaseTableDataModel)getVisibleListTable().getDataSource(), false);
                //CWK2-0280SI4 修正終了
                //areaComboBox.setEnabled(false);
                //prefectureComboBox.setEnabled(false);
                //searchButton.setEnabled(false);
                //allSelectButton.setEnabled(false);
                //allCancelButton.setEnabled(false);
                //addButton.setEnabled(false);
                //deleteButton.setEnabled(false);
            //}
        //});

        //個別表示ラジオボタンにアクションリスナを設定する
        //individualRadioButton.addActionListener(new ActionListener() {
            //public void actionPerformed(ActionEvent e) {
                //CWK2-0280SI4 修正開始
//                equipSearchTable.setEnabled(true);
//                equipListTable.setEnabled(true);
//                setCheckBoxEnabled((BaseTableDataModel)equipSearchTable.getDataSource(), true);
//                setCheckBoxEnabled((BaseTableDataModel)equipListTable.getDataSource(), true);
                //getVisibleSearchTable().setEnabled(true);
                //getVisibleListTable().setEnabled(true);
                //setCheckBoxEnabled((BaseTableDataModel)getVisibleSearchTable().getDataSource(), true);
                //setCheckBoxEnabled((BaseTableDataModel)getVisibleListTable().getDataSource(), true);
                //CWK2-0280SI4 修正終了
                //areaComboBox.setEnabled(true);
                //prefectureComboBox.setEnabled(true);
                //searchButton.setEnabled(true);
                //CWK2-0280SI4 修正開始
//                if (equipSearchTable.getDataSource().getNumRows() - 1 != 0) {
                //if (getVisibleSearchTable().getDataSource().getNumRows() - 1 != 0) {
                //CWK2-0280SI4 修正終了
                    //allSelectButton.setEnabled(true);
                    //allCancelButton.setEnabled(true);
                    //addButton.setEnabled(true);
                //}
                //CWK2-0280SI4 修正開始
//                if (equipListTable.getDataSource().getNumRows() - 1 != 0) {
                //if (getVisibleListTable().getDataSource().getNumRows() - 1 != 0) {
                //CWK2-0280SI4 修正終了
                    //deleteButton.setEnabled(true);
                //}
            //}
        //});
        //v2_2-20削除終了

        //検索ボタンにアクションリスナを設定する
        searchButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                searchSinsetuData();
            }
        });

        //エリアコンボボックスにアクションリスナを設定する
        areaComboBox.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                // 県域コンボ情報取得処理
                getComboboxInfomation();
            }
        });

        //CWK2-0280SI4 修正開始
//        //設定設備一覧テーブル情報の初期化
//        equipListTable.removeAllData();
        //CWK2-0280SI4 修正終了
        //設定設備一覧テーブルのデータ取得
        instlEquipTableList = resMessage.getSetUpTableDetail();

        //CWK2-0280SI4 修正開始
//        SwingUtilities.invokeLater(new Runnable() {
//            public void run() {
//                getEquipListBufferTable().setVisible(true);
//                getEquipListTable().setVisible(false);
//            }
//        });
        //表示されている設備一覧テーブル
        final BaseTable visibleTable;
        //表示されてない設備一覧テーブル
        final BaseTable notVisibleTable;

        //設備一覧テーブルが表示されている場合
        if (getEquipListTable().isVisible()) {
            visibleTable = getEquipListTable();
            notVisibleTable = getEquipListBufferTable();
        } else {
            visibleTable = getEquipListBufferTable();
            notVisibleTable = getEquipListTable();
        }
        //CWK2-0280SI4 修正終了

        BaseTableRowGroup[] tableRow = new BaseTableRowGroup[instlEquipTableList.size()];

        if (instlEquipTableList != null) {
            for (int i = 0; i < instlEquipTableList.size(); i++) {
                tableRow[i] = makeGroup((SetupNewEquipMonitorBO)(instlEquipTableList.get(i)), 1);
            }
        }

        //CWK2-0280SI4 修正開始
        // テーブルに追加
//        getEquipListTable().addTableRowGroups(tableRow);
//
//        SwingUtilities.invokeLater(new Runnable() {
//            public void run() {
//                //設備一覧テーブルの表示
//                getEquipListTable().setVisible(true);
//                .setVisible(false);
//            }
//        });
        notVisibleTable.addTableRowGroups(tableRow);
        // IV-V1-2-1 追加開始
        notVisibleTable.getColumnModel().getColumn(0).setCellRenderer(new BaseTableCheckBoxRenderer());
        notVisibleTable.getColumnModel().getColumn(0).setCellEditor(new DefaultCellEditor(new JCheckBox())); 
        // IV-V1-2-1 追加終了

        try {
            SwingUtilities.invokeAndWait(new Runnable() {
                public void run() {
                    //設備一覧テーブルの表示
                    visibleTable.setVisible(false);
                    notVisibleTable.setVisible(true);
                    // IV-V1-2-1 追加開始                
                    sPaneEl.setViewportView(notVisibleTable);
                    // スクロールバーのスクロール位置を初期位置に設定
                    sPaneEl.getVerticalScrollBar().setValue(0);
                    // IV-V1-2-1 追加終了
                }
            });
        } catch (InterruptedException e) {
            // 対応する必要はありません
        } catch (InvocationTargetException e) {
            // 対応する必要はありません
        }
        visibleTable.removeAllData();
        //CWK2-0280SI4 修正終了

        // 取得件数が０件の場合
        if (instlEquipTableList.size() == 0) {
           deleteButton.setEnabled(false);
        }

        //v2_2-20削除開始
        //if (setteiCd == 6) { // 全設定の場合
            //ラジオボタンの編集(初期表示は個別設定)
            //allRadioButton.setSelected(true);
            //individualRadioButton.setSelected(false);
            //コンボボックスを非活性化
            //areaComboBox.setEnabled(false);
            //prefectureComboBox.setEnabled(false);
            //検索ボタンを非活性化
            //searchButton.setEnabled(false);
        //} else {
            //ラジオボタンの編集(初期表示は個別設定)
            //allRadioButton.setSelected(false);
            //individualRadioButton.setSelected(true);
        //}
        //v2_2-20削除終了
        //v2_2-20追加開始
        if (areaComboDetail.size() == 0) {
            //エリアが選択されていない場合
            //検索ボタンを非活性化
            searchButton.setEnabled(false);
        } else {
            //検索ボタンを活性化
            searchButton.setEnabled(true);
        }
        //v2_2-20追加終了
    }

    /**
     * <p>[概 要] コンボ情報取得の結果電文の反映処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param resMessage 結果電文
     */
    private void executeInfoDispCombo(SetupNewEquipMonitorBO resMessage) {
        //県域コンボボックスの編集
        setPrefectureComboBoxItem(resMessage);
    }

    /**
     * <p>[概 要] 検索情報取得の結果電文の反映処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param resMessage 結果電文
     * @return dialogMessageId ダイアログ用メッセージID
     */
    //CW22-0236SI 修正開始
    //private void executeInfoDispSrch(SetupNewEquipMonitorBO resMessage) {
    private String executeInfoDispSrch(SetupNewEquipMonitorBO resMessage) {
    //CW22-0236SI 修正終了

        //CWK2-0280SI4 修正開始
//        //設備検索一覧テーブル情報の初期化
//        equipSearchTable.removeAllData();
        //CWK2-0280SI4 修正終了
        //ボタン制御用のカウンタ
        int buttoncnt = 0;

        tmpSearchTableList = resMessage.getSearchTableDetail();

        List newSearchTableList = new ArrayList();           //削除後の検索テーブルリスト
        //CWK2-0280SI4 修正開始
//        SwingUtilities.invokeLater(new Runnable() {
//            public void run() {
//                getEquipSearchBufferTable().setVisible(true);
//                getEquipSearchTable().setVisible(false);
//            }
//        });
        //表示されている設備検索テーブル
        final BaseTable visibleTable;
        //表示されていない設備検索テーブル
        final BaseTable notVisibleTable;

        //設備検索テーブルが表示されている場合
        if (getEquipSearchTable().isVisible()) {
            visibleTable = getEquipSearchTable();
            notVisibleTable = getEquipSearchBufferTable();
        } else {
            visibleTable = getEquipSearchBufferTable();
            notVisibleTable = getEquipSearchTable();
        }
        //CWK2-0280SI4 修正終了
        for (int detailloop = 0; detailloop < tmpSearchTableList.size(); detailloop++) {

            // 重複判定フラグ
            boolean repeatFlg = false;
            // 設定テーブルからデータソースを取得
            //CWK2-0280SI4 修正開始
//            BaseTableDataModel compDataModel = (BaseTableDataModel) equipListTable.getDataSource();
            // IV-V1-2-1 変更開始
            //BaseTableDataModel compDataModel = (BaseTableDataModel) getVisibleListTable().getDataSource();
            BaseTableDataModel compDataModel =  getVisibleListTable().getBaseTableDataModel();
            //CWK2-0280SI4 修正終了
            // IV-V1-2-1 変更終了

            int numRows = compDataModel.getNumRows();
            // IV-V1-2-1 修正行
            //for (int compcnt = 1; compcnt < numRows; compcnt++) {
            for (int compcnt = 0; compcnt < numRows; compcnt++) {
                IBaseTableRow compRow = compDataModel.getTableRow(compcnt);
                // 既に設備設定テーブルに存在していなければ追加
                if (((SetupNewEquipMonitorBO)tmpSearchTableList.get(detailloop)).getSotiId()
                        .equalsIgnoreCase(compRow.getValueAt(SOTI_ID_POSITION).toString())) {
                    repeatFlg = true;
                }
            }

            if (MHH.isDebug()) {
                MHH.debug("重複判定フラグ：" + repeatFlg);
            }

            // データが重複していなければ
            if (!repeatFlg) {
                // 検索テーブルに該当データを追加
                //CWK2-0280SI4 修正開始
//                equipSearchTable.compareAdditionTableRowGroup
//                    (makeGroup((SetupNewEquipMonitorBO)tmpSearchTableList.get(detailloop), 1));
                notVisibleTable.compareAdditionTableRowGroup
                    (makeGroup((SetupNewEquipMonitorBO)tmpSearchTableList.get(detailloop), 1));
                //CWK2-0280SI4 修正終了

                // 検索テーブルの格納配列に該当データを追加
                newSearchTableList.add(tmpSearchTableList.get(detailloop));

                buttoncnt++;
                if (MHH.isDebug()) {
                    MHH.debug("検索テーブルにデータを追加");
                    MHH.debug(tmpSearchTableList.get(detailloop).toString());
                }
            }
        }

        //格納データをソートする
        java.util.Collections.sort(newSearchTableList, new DataListCompare());
        //格納データをセットする
        tmpSearchTableList = newSearchTableList;

        //CWK2-0280SI4 修正開始
//        SwingUtilities.invokeLater(new Runnable() {
//            public void run() {
//                getEquipSearchTable().setVisible(true);
//                getEquipSearchBufferTable().setVisible(false);
//            }
//        });
        try {
            SwingUtilities.invokeAndWait(new Runnable() {
                public void run() {
                    visibleTable.setVisible(false);
                    notVisibleTable.setVisible(true);
                    // IV-V1-2-1 追加開始
                    notVisibleTable.getColumnModel().getColumn(0).setCellRenderer(new BaseTableCheckBoxRenderer());
                    notVisibleTable.getColumnModel().getColumn(0).setCellEditor(new DefaultCellEditor(new JCheckBox())); 
                    // IV-V1-2-1 追加終了
                    
                    // IV-V1-2-1 追加開始
                    sPaneEs.setViewportView(notVisibleTable);
                    // スクロールバーのスクロール位置を初期位置に設定
                    sPaneEs.getVerticalScrollBar().setValue(0);
                    // IV-V1-2-1 追加終了
                }
            });
        } catch (InterruptedException e) {
            // 対応する必要はありません
        } catch (InvocationTargetException e) {
            // 対応する必要はありません
        }
        visibleTable.removeAllData();
        //CWK2-0280SI4 修正終了

        //v2_2-20変更開始
        //if (newSearchTableList.size() > 0) {
        //    allSelectButton.setEnabled(true);  //全選択ボタンを活性化
        //} else {
        //    allSelectButton.setEnabled(false);  //全選択ボタンを非活性化
        //}
        //allCancelButton.setEnabled(false); //全解除ボタンを非活性化
        if (newSearchTableList.size() > 0) {
            allSelectButton.setEnabled(true);  //全選択ボタンを活性化
            allCancelButton.setEnabled(true); //全解除ボタンを活性化
        } else {
            allSelectButton.setEnabled(false);  //全選択ボタンを非活性化
            allCancelButton.setEnabled(false); //全解除ボタンを非活性化
        }
        //v2_2-20変更終了
        addButton.setEnabled(false);       //設備追加ボタンを非活性化

        //CW22-0236SI 修正開始
        //v2_2-20追加開始
        //if (tmpSearchTableList.size() == 0) {
        //    // ダイアログ表示 検索結果0件の場合
        //    dialog = getDialog("CB08005",
        //            DialogConstants.MESSAGE_KIND_WARNING,
        //            DialogConstants.BUTTON_KIND_OK,
        //            null);
        //    dialog.showDialog();
        //}
        //v2_2-20追加終了

        String dialogMessageId = null;
        //ダイアログ表示 検索結果0件の場合
        if (tmpSearchTableList.size() == 0) {
            dialogMessageId = "CB08005";
        }

        return dialogMessageId;
        //CW22-0236SI 修正終了
    }

    /**
     * <p>[概 要] 登録処理の結果電文の反映処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param resMessage 結果電文
     */
    private void executeInfoDispEnt(SetupNewEquipMonitorBO resMessage) {
      
        //初期情報取得
        //CWK2-0280SI4 修正開始
//        //設定設備一覧テーブル情報の初期化
//        equipListTable.removeAllData();
        //CWK2-0280SI4 修正終了

        //設定設備一覧テーブルの編集
        instlEquipTableList = resMessage.getSetUpTableDetail();

        //CWK2-0280SI4 修正開始
//        getEquipListBufferTable().setVisible(true);
//        getEquipListTable().setVisible(false);
        //表示されている設備一覧テーブル
        final BaseTable visibleTable;
        //表示されていない設備一覧テーブル
        final BaseTable notVisibleTable;

        //設備一覧テーブルが表示されている場合
        if (getEquipListTable().isVisible()) {
            visibleTable = getEquipListTable();
            notVisibleTable = getEquipListBufferTable();
        } else {
            visibleTable = getEquipListBufferTable();
            notVisibleTable = getEquipListTable();
        }
        //CWK2-0280SI4 修正終了

        BaseTableRowGroup[] tableRow = new BaseTableRowGroup[instlEquipTableList.size()];

        if (instlEquipTableList != null) {
            for (int i = 0; i < instlEquipTableList.size(); i++) {
                tableRow[i] = makeGroup((SetupNewEquipMonitorBO)(instlEquipTableList.get(i)), 1);
            }
        }
        //CWK2-0280SI4 修正開始
        // テーブルに追加
//        getEquipListTable().addTableRowGroups(tableRow);
//
//        getEquipListTable().setVisible(true);
//        getEquipListBufferTable().setVisible(false);

        notVisibleTable.addTableRowGroups(tableRow);
        // IV-V1-2-1 追加開始
        notVisibleTable.getColumnModel().getColumn(0).setCellRenderer(new BaseTableCheckBoxRenderer());
        notVisibleTable.getColumnModel().getColumn(0).setCellEditor(new DefaultCellEditor(new JCheckBox())); 
        // IV-V1-2-1 追加終了
        
        
        try {
            SwingUtilities.invokeAndWait(new Runnable() {
                public void run() {
                    visibleTable.setVisible(false);
                    notVisibleTable.setVisible(true);
                    // IV-V1-2-1 追加開始
                    sPaneEl.setViewportView(notVisibleTable);
                    // スクロールバーのスクロール位置を初期位置に設定
                    sPaneEl.getVerticalScrollBar().setValue(0);
                    // IV-V1-2-1 追加終了
                }
            });
        } catch (InterruptedException e) {
            // 対応する必要はありません
        } catch (InvocationTargetException e) {
            // 対応する必要はありません
        }
        visibleTable.removeAllData();
        //CWK2-0280SI4 修正終了

        // 取得件数が０件の場合
        if (instlEquipTableList.size() == 0) {
           deleteButton.setEnabled(false);
        }
    }

    /**
     * <p>[概 要] ダイアログを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param dialogMessageId   </p>
     * @param dialogMessageType メッセージタイプ
     * @param dialogMessage     ダイアログ表示メッセージ
     * @param buttonKind        ボタン種別
     * @return ダイアログ
     */
    private BaseDialog getDialog(String    dialogMessageId,
                                  int       dialogMessageType,
                                  int       buttonKind,
                                  String[]  dialogMessage) {


        //ダイアログの取得
        BaseDialog commonDialog = BaseDialog.createDialog(this,
                                                          FUNCTION_NAME,
                                                          null,
                                                          buttonKind,
                                                          dialogMessageType,
                                                          dialogMessageId,
                                                          dialogMessage
                                                          );
        return commonDialog;
    }

    /**
     * <p>[概 要] エリア設定コンボボックスの値を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param bo ビジネスオブジェクト
     */
    private void setAreaComboBoxItem(SetupNewEquipMonitorBO bo) {

        //エリアコンボボックス情報を取得
        areaComboDetail = bo.getBlockComboList();
        //エリアコンボボックスをクリアする
        areaComboBox.removeAllItems();
        //エリアコンボボックスを活性化する
        areaComboBox.setEnabled(true);

        SwingUtilities.invokeLater(new Runnable() {
            public void run() {
                for (int i = 0; i < areaComboDetail.size(); i++) {
                    //コンボボックスにセットするエリアを1件取得
                    SetupNewEquipMonitorBO detail = (SetupNewEquipMonitorBO) areaComboDetail.get(i);
                    //コンボボックスにエリアをセットする
                    BaseComboBoxItem comboItem =
                        new BaseComboBoxItem(detail.getBlockNameCombo(), Integer.toString(detail.getBlockCdCombo()));

                    areaComboBox.addBaseComboBoxItem(comboItem);
                }
            }
        });

    }

    /**
     * <p>[概 要] 県域コンボボックスにアイテムを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param bo ビジネスオブジェクト
     */
    private void setPrefectureComboBoxItem(SetupNewEquipMonitorBO bo) {

        //県域コンボボックス情報を取得
        eigyoComboDetail = bo.getPreComboList();
        //県域コンボボックスをクリアする
        prefectureComboBox.removeAllItems();
        //県域コンボボックスを活性化する
        prefectureComboBox.setEnabled(true);

        SwingUtilities.invokeLater(new Runnable() {
            public void run() {
                for (int i = 0; i < eigyoComboDetail.size(); i++) {
                    //コンボボックスにセットするエリアを1件取得
                    SetupNewEquipMonitorBO detail = (SetupNewEquipMonitorBO) eigyoComboDetail.get(i);
                    //コンボボックスにエリアをセットする
                    BaseComboBoxItem comboItem =
                        new BaseComboBoxItem(detail.getPrefNameCombo(), Integer.toString(detail.getPrefCdCombo()));

                    prefectureComboBox.addBaseComboBoxItem(comboItem);
                }
            }
        });

        //v2_2-20追加開始
        if (areaComboDetail.size() == 0) {
            //エリアが選択されていない場合、非活性化する
            prefectureComboBox.setEnabled(false);
        }
        //v2_2-20追加終了
    }

    /**
     * <p>[概 要] 監視装置名称１と監視装置名称２を連結します。</p>
     * <p>[詳 細] 監視装置名称１と監視装置名称２の間に半角スペースを入れます。</p>
     * <p>[備 考] 監視装置名称１がnullもしくは空の場合は監視装置名称２のみを返します。</p>
     * @param row ビジネスオブジェクト
     * @return 監視装置名称を連結した文字列
     */
    private String editEquipName(SetupNewEquipMonitorBO row) {

        String sotiName1 = row.getSotiName1();  //監視装置名称(共有)
        String sotiName2 = row.getSotiName2();  //監視装置名称(個別)

        if ("".equals(sotiName1) || sotiName1 == null) {
            return sotiName2;
        } else {
            return sotiName1 + " " + sotiName2;
        }
    }

    /**
     * <p>[概 要] ビルランク名称とビル名称を連結します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param row ビジネスオブジェクト
     * @return ビルランク名称とビル名称を連結した文字列
     */
    private String editBillName(SetupNewEquipMonitorBO row) {

        String billName     = row.getBillRankName();  //ビルランク名称
        String billRankName = row.getBillName();     //ビル名称

        return billName + billRankName;
    }

   /**
    *
    * <p>[概 要] 登録情報の編集処理を行います。</p>
    * <p>[詳 細] 特にありません。</p>
    * <p>[備 考] 特にありません。</p>
    * @param bo ビジネスオブジェクト
    */
   private void editEntryInfomation(SetupNewEquipMonitorBO bo) {

       // テーブル情報格納List
       List tableList = new ArrayList();
       // テーブルからデータソースを取得
       // CWK2-0280SI4 修正開始
//       BaseTableDataModel tableDataModel = (BaseTableDataModel) equipListTable.getDataSource();
       // IV-V1-2-1 変更開始
       //BaseTableDataModel tableDataModel = (BaseTableDataModel) getVisibleListTable().getDataSource();
       BaseTableDataModel tableDataModel =  getVisibleListTable().getBaseTableDataModel();
       // CWK2-0280SI4 修正終了
       // IV-V1-2-1 変更終了

       // テーブルに存在する行数分、以下の処理を繰り返す
       // IV-V1-2-1 修正行
       //for (int datacnt = 1; datacnt < tableDataModel.getNumRows(); datacnt++) {
       for (int datacnt = 0; datacnt < tableDataModel.getNumRows(); datacnt++) {
           IBaseTableRow detailRow = tableDataModel.getTableRow(datacnt);
           SetupNewEquipMonitorBO listbo = new SetupNewEquipMonitorBO();

           listbo.setBlockCd(((Integer)detailRow.getValueAt(AREA_CD_POSITION)).intValue()); //エリアCDを設定(隠し項目)
           listbo.setPrefCd(((Integer)detailRow.getValueAt(PREF_CD_POSITION)).intValue());  //県域CDを設定(隠し項目)
           listbo.setScCd(((Integer)detailRow.getValueAt(SC_CD_POSITION)).intValue());      //サービスセンタCDを設定(隠し項目)
           listbo.setBillId(detailRow.getValueAt(BILL_ID_POSITION).toString());     //ビルIDを設定(隠し項目)
           //v2_2-20追加行
           listbo.setBillKnm(detailRow.getValueAt(BILL_KANA_NAME_POSITION).toString());     //ビル読み仮名を設定(隠し項目)
           listbo.setSotiId(detailRow.getValueAt(SOTI_ID_POSITION).toString());     //装置ID(隠し項目)
           listbo.setKikiCd(((Long)detailRow.getValueAt(KIKI_CD_POSITION)).longValue());  //機器品名CDを設定(隠し項目)
           listbo.setGoki(Integer.parseInt(detailRow.getValueAt(GOKI_POSITION).toString()));       //号器(隠し項目)
           //v2_2-20追加行
           listbo.setFloorName(detailRow.getValueAt(FLOOR_NAME_POSITION).toString()); //フロア名称を設定
           tableList.add(listbo);
       }
       // リクエスト情報に追加
       bo.setSetUpTableDetail(tableList);

       //v2_2-20変更開始
       // ラジオボタンの値をセット
       // 個別設定の場合
       //if (individualRadioButton.isSelected()) {
           //bo.setSetteiCdRadio(SetteiCdConstants.INDIVIDUAL);
       //}
       // 全設定の場合
       //if (allRadioButton.isSelected()) {
           //bo.setSetteiCdRadio(SetteiCdConstants.ALL);
       //}
       //常に個別設定
       bo.setSetteiCdRadio(SetteiCdConstants.INDIVIDUAL);
       //v2_2-20変更終了
   }

    /**
     * <p>[概 要] チェックボックスを非活性にします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] v2_2-20 削除</p>
     * @param    tableDataModel テーブルモデル
     * @param    enableFlag 活性、非活性フラグ
     */
    //private void setCheckBoxEnabled(BaseTableDataModel tableDataModel, boolean enableFlag) {

        //選択チェックボックスを非活性にする
        //if (tableDataModel != null) {
            //int numRows = tableDataModel.getNumRows();
            //for (int i = 1; i < numRows; i++) {
                //テーブルの詳細テーブル行を1件取得する。
                //IBaseTableRow tableRow = tableDataModel.getTableRow(i);
                //IBaseTableRowGroup group = tableRow.getTableRowGroup();
                //BaseCheckBox cBox = new BaseCheckBox();
                //cBox = (BaseCheckBox)group.getTableRow(0).getValueAt(0);
                //cBox.setEnabled(enableFlag);
                //group.getTableRow(0).setValueAt(cBox, 0);
            //}
        //}
    //}

    /**
     * <p>[概 要] 画面間パラメータを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newParam パラメータ
     */
    public void setParameter(TermManageCP newParam) {
        if (parentFrame == null) {
            parentFrame = newParam.getFrame();

           if (parentFrame instanceof DispMonitorSttnMonitorTermCL) {
                // 配信接続要求機能に画面オブジェクトを登録
                PublishingConnect.getInstance().addDispMonitorSttnMonitorTermChildCL(this);
           }
        }
        // CWK2-0280SI4 削除開始
//        param = newParam;
        // CWK2-0280SI4 削除終了
    }

    /**
     * <p>[概 要] ダイアログのボタン押下結果を返すメソッドです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param    answer 押下ボタン情報
     */
    public void receiveDialogAnswer(int answer) {
        //CWK2-0132FC 修正開始
        //ウィンドウが初期表示かつウィンドウクローズ判定フラグがtrueの場合、ウィンドウを強制クローズする。
        if (nowFirstOpen && isWindowClose) {
            closeActionPerformed();
        }
        //CWK2-0132FC 修正終了
        //「はい」ボタン押下時
        if (answer == DialogConstants.YES_OPTION) {
            //新設中設備監視設定登録処理を実行
            entrySetupSinsetuData();
        //「OK」ボタン押下処理
        } else if (answer == DialogConstants.BUTTON_KIND_OK) {
            return;
        // 上記以外の場合は何も行わない
        } else {
            return;
        }
    }

    /**
     * <p>[概 要] コンパレータインナクラスです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
     *            使用するためには外部での同期が必要になります。</p>
     * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
     * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
     * <p>$Revision: 1.1.1.1 $  </p>
     * @author 後藤 正樹
     */
    protected final class DataCompare implements Comparator {

        /**
         * <p>[概 要] 比較対象行の減算結果を数値で返します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @param     o1  比較対象の行
         * @param     o2  追加行
         * @return 減算結果
         */
        public int compare(Object o1, Object o2) {

            String compSt1 = null;
            String compSt2 = null;

            long comp1L;
            long comp2L;

            //ブロック支店CDを比較
            int comp1 = Integer.parseInt(
                    ((BaseTableRowGroup)o1).getTableRow(0).getValueAt(AREA_CD_POSITION).toString());
            int comp2 = Integer.parseInt(
                    ((BaseTableRowGroup)o2).getTableRow(0).getValueAt(AREA_CD_POSITION).toString());
            int result = comp1 - comp2;
            if (result != 0) {
                // 比較結果を返す
                return result;
            }
            //ブロック支店が同じときは県域支店のコードで比較
            comp1 = Integer.parseInt(((BaseTableRowGroup)o1).getTableRow(0).getValueAt(PREF_CD_POSITION).toString());
            comp2 = Integer.parseInt(((BaseTableRowGroup)o2).getTableRow(0).getValueAt(PREF_CD_POSITION).toString());
            result = comp1 - comp2;
            if (result != 0) {
                // 比較結果を返す
                return result;
            }

            //県域支店が同じときはサービスセンタのコードで比較
            comp1 = Integer.parseInt(((BaseTableRowGroup)o1).getTableRow(0).getValueAt(SC_CD_POSITION).toString());
            comp2 = Integer.parseInt(((BaseTableRowGroup)o2).getTableRow(0).getValueAt(SC_CD_POSITION).toString());
            result = comp1 - comp2;
            if (result != 0) {
                // 比較結果を返す
                return result;
            }

            //v2_2-20変更開始
            //サービスセンタが同じときはビルIDで比較
            //compSt1 = ((BaseTableRowGroup)o1).getTableRow(0).getValueAt(BILL_ID_POSITION).toString().trim();
            //compSt2 = ((BaseTableRowGroup)o2).getTableRow(0).getValueAt(BILL_ID_POSITION).toString().trim();
            //サービスセンタが同じときはビル読み仮名で比較
            compSt1 = ((BaseTableRowGroup)o1).getTableRow(0).getValueAt(BILL_KANA_NAME_POSITION).toString().trim();
            compSt2 = ((BaseTableRowGroup)o2).getTableRow(0).getValueAt(BILL_KANA_NAME_POSITION).toString().trim();
            result = compSt1.compareTo(compSt2);
            if (result != 0) {
                // 比較結果を返す
                return result;
            }

            //v2_2-20変更行
            //ビルIDが同じときはフロアCDで比較
            //ビル読み仮名が同じときはフロアCDで比較
            comp1 = Integer.parseInt(((BaseTableRowGroup)o1).getTableRow(0).getValueAt(FLOOR_CD_POSITION).toString());
            comp2 = Integer.parseInt(((BaseTableRowGroup)o2).getTableRow(0).getValueAt(FLOOR_CD_POSITION).toString());
            result = comp1 - comp2;
            if (result != 0) {
                // 比較結果を返す
                return result;
            }

            //フロアCDが同じときは機器品名CDで比較
            comp1L = Long.parseLong(((BaseTableRowGroup)o1).getTableRow(0).getValueAt(KIKI_CD_POSITION).toString());
            comp2L = Long.parseLong(((BaseTableRowGroup)o2).getTableRow(0).getValueAt(KIKI_CD_POSITION).toString());
            result = comp1L >= comp2L ? (comp1L != comp2L ? 1 : 0) : -1;
            if (result != 0) {
                // 比較結果を返す
                return result;
            }

            //機器品名CDが同じときは号器で比較
            comp1 = Integer.parseInt(((BaseTableRowGroup)o1).getTableRow(0).getValueAt(GOKI_POSITION).toString());
            comp2 = Integer.parseInt(((BaseTableRowGroup)o2).getTableRow(0).getValueAt(GOKI_POSITION).toString());
            result = comp1 - comp2;
            if (result != 0) {
                // 比較結果を返す
                return result;
            }

            return result;
        }
    }

    /**
     * <p>[概 要] List型の格納データのコンパレータインナクラスです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
     *            使用するためには外部での同期が必要になります。</p>
     * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
     * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
     * <p>$Revision: 1.1.1.1 $  </p>
     * @author 八木橋 学
     */
    protected final class DataListCompare implements Comparator {

        /**
         * <p>[概 要] 比較対象行の減算結果を数値で返します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @param     o1  比較対象の行
         * @param     o2  追加行
         * @return 減算結果
         */
        public int compare(Object o1, Object o2) {

            String compSt1 = null;
            String compSt2 = null;

            long comp1L;
            long comp2L;

            //ブロック支店CDを比較
            int comp1 = ((SetupNewEquipMonitorBO)o1).getBlockCd();
            int comp2 = ((SetupNewEquipMonitorBO)o2).getBlockCd();
            int result = comp1 - comp2;
            if (result != 0) {
                // 比較結果を返す
                return result;
            }
            //ブロック支店CDが同じときは県域支店CDで比較
            comp1 = ((SetupNewEquipMonitorBO)o1).getPrefCd();
            comp2 = ((SetupNewEquipMonitorBO)o2).getPrefCd();
            result = comp1 - comp2;
            if (result != 0) {
                // 比較結果を返す
                return result;
            }

            //県域支店CDが同じときはサービスセンタCDで比較
            comp1 = ((SetupNewEquipMonitorBO)o1).getScCd();
            comp2 = ((SetupNewEquipMonitorBO)o2).getScCd();
            result = comp1 - comp2;
            if (result != 0) {
                // 比較結果を返す
                return result;
            }

            //v2_2-20変更開始
            //サービスセンタCDが同じときはビルIDで比較
            //compSt1 = ((SetupNewEquipMonitorBO)o1).getBillId();
            //compSt2 = ((SetupNewEquipMonitorBO)o2).getBillId();
            //サービスセンタCDが同じときはビル読み仮名で比較
            compSt1 = ((SetupNewEquipMonitorBO)o1).getBillKnm();
            compSt2 = ((SetupNewEquipMonitorBO)o2).getBillKnm();
            //v2_2-20変更終了
            result = compSt1.compareTo(compSt2);
            if (result != 0) {
                // 比較結果を返す
                return result;
            }

            //v2_2-20変更行
            //ビルIDが同じときはフロアCDで比較
            //ビル読み仮名が同じときはフロアCDで比較
            comp1 = ((SetupNewEquipMonitorBO)o1).getFloorCd();
            comp2 = ((SetupNewEquipMonitorBO)o2).getFloorCd();
            result = comp1 - comp2;
            if (result != 0) {
                // 比較結果を返す
                return result;
            }

             //フロアCDが同じときは機器品名CDで比較
            comp1L = ((SetupNewEquipMonitorBO)o1).getKikiCd();
            comp2L = ((SetupNewEquipMonitorBO)o2).getKikiCd();
            result = comp1L >= comp2L ? (comp1L != comp2L ? 1 : 0) : -1;

            if (result != 0) {
                // 比較結果を返す
                return result;
            }

            //機器品名CDが同じときは号器で比較
            comp1 = ((SetupNewEquipMonitorBO)o1).getGoki();
            comp2 = ((SetupNewEquipMonitorBO)o2).getGoki();
            result = comp1 - comp2;
            if (result != 0) {
                // 比較結果を返す
                return result;
            }

            return result;
        }
    }
    
    // IV-V1-2-1 追加開始
    /**
     * <p>[概 要] 設備検索テーブルのマウスリスナークラスです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
     *            使用するためには外部での同期が必要になります。</p>
     * <p>[環 境] JDK 21.0.8, Raspberry 1.4.1</p>
     * <p>Copyright(c) 2005,2027 NTT Anode Energy Corporation. All rights reserved.</p>
     * <p>$Revision$</p>
     * @author 2026/02/24 彭 淮靖 IV-V1-2-1 初版
     */

    protected final class EquipSearchTableMouseListener extends MouseAdapter {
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

            int cpRow = getVisibleSearchTable().rowAtPoint(cp);
            int cpColumn = getVisibleSearchTable().columnAtPoint(cp);

            try {
                if (cpRow >= 0 && cpRow < getVisibleSearchTable().getRowCount() && cpColumn >= 0
                        && cpColumn < getVisibleSearchTable().getColumnCount()) {
                    if (cpColumn == 0) {
                        Object value = getVisibleSearchTable().getValueAt(cpRow, cpColumn);
                        if (value instanceof JCheckBox) {
                            JCheckBox checkBox = (JCheckBox) value;
                            
                            //チェックボックスが活性化された場合だけチェック処理を行う
                            if(checkBox.isEnabled()) {
                                checkBox.setSelected(!checkBox.isSelected());
                            }
                            
                            BaseTableDataModel tableDataModel =
                                    (BaseTableDataModel) getVisibleSearchTable().getModel();
                            Object value2 = tableDataModel.getValueAt(cpRow, cpColumn);
                            if (cpRow < tableDataModel.getRowCount()) {
                                ((BaseTableDataModel) getVisibleSearchTable().getModel())
                                        .fireTableCellUpdated(cpRow, cpColumn);
                                getVisibleSearchTable().setValueAt(checkBox, cpRow, cpColumn);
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
     * <p>[概 要] 設定設備一覧テーブルのマウスリスナークラスです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
     *            使用するためには外部での同期が必要になります。</p>
     * <p>[環 境] JDK 21.0.8, Raspberry 1.4.1</p>
     * <p>Copyright(c) 2005,2027 NTT Anode Energy Corporation. All rights reserved.</p>
     * <p>$Revision$</p>
     * @author 2026/02/24 彭 淮靖 IV-V1-2-1 初版
     */

    protected final class EquipListTableMouseListener extends MouseAdapter {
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

            int cpRow = getVisibleListTable().rowAtPoint(cp);
            int cpColumn = getVisibleListTable().columnAtPoint(cp);

            try {
                if (cpRow >= 0 && cpRow < getVisibleListTable().getRowCount() && cpColumn >= 0
                        && cpColumn < getVisibleListTable().getColumnCount()) {
                    if (cpColumn == 0) {
                        Object value = getVisibleListTable().getValueAt(cpRow, cpColumn);
                        if (value instanceof JCheckBox) {
                            JCheckBox checkBox = (JCheckBox) value;
                            
                            //チェックボックスが活性化された場合だけチェック処理を行う
                            if(checkBox.isEnabled()) {
                                checkBox.setSelected(!checkBox.isSelected());
                            }
                            
                            BaseTableDataModel tableDataModel =
                                    (BaseTableDataModel) getVisibleListTable().getModel();
                            Object value2 = tableDataModel.getValueAt(cpRow, cpColumn);
                            if (cpRow < tableDataModel.getRowCount()) {
                                ((BaseTableDataModel) getVisibleListTable().getModel())
                                        .fireTableCellUpdated(cpRow, cpColumn);
                                getVisibleListTable().setValueAt(checkBox, cpRow, cpColumn);
                            }
                        }
                    }
                }
            } catch (ArrayIndexOutOfBoundsException e) {
             // 対応する必要はありません
            }
        }
    }
    // IV-V1-2-1 追加終了
}

/*
 * $Log: SetupNewEquipMonitorCL.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */
