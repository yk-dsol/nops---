package jp.co.ntt_f.ops.client.monitoring.termmanage.termmanage.setupppntterm;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
//IV-V1-2-1 追加開始
import java.awt.Point;
import java.awt.Color;
//IV-V1-2-1 追加終了
//CWK2-0279SI4 削除開始
//import java.awt.event.MouseListener;
//CWK2-0279SI4 削除終了
//CWK2-0279SI4 追加開始
import java.lang.reflect.InvocationTargetException;
//CWK2-0279SI4 追加終了
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;

import javax.swing.JLabel;
import javax.swing.SwingUtilities;
//IV-V1-2-1 追加開始
import javax.swing.JScrollPane;
import javax.swing.JViewport;
import javax.swing.SwingConstants;
import javax.swing.border.BevelBorder;
import javax.swing.border.LineBorder;
//IV-V1-2-1 追加終了

import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.client.base.control.ClientCommonInfo;
import jp.co.ntt_f.ops.client.base.gui.adapter.CloseButtonActionAdapter;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseButton;
//IV-V1-2-1 追加行
import jp.co.ntt_f.ops.client.base.util.GraphicsUtil;
//IV-V1-2-1 変更行
//import jp.co.ntt_f.ops.client.base.gui.widgets.BaseCellStyle;
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.BaseCellStyle;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseComboBox;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseComboBoxItem;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseDialog;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseFocusTraversalPolicy;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseLabel;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseMenuItem;
import jp.co.ntt_f.ops.client.base.gui.widgets.BasePanel;
import jp.co.ntt_f.ops.client.base.gui.widgets.BasePopupMenu;
//IV-V1-2-1 変更行
//import jp.co.ntt_f.ops.client.base.gui.widgets.BaseTable;
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.BaseTable;
//IV-V1-2-1 削除行
//import jp.co.ntt_f.ops.client.base.gui.widgets.BaseTableCellInfo;
//IV-V1-2-1 変更開始
//import jp.co.ntt_f.ops.client.base.gui.widgets.BaseTableDataModel;
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.BaseTableDataModel;
//import jp.co.ntt_f.ops.client.base.gui.widgets.BaseTableRow;
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.BaseTableRow;
//import jp.co.ntt_f.ops.client.base.gui.widgets.BaseTableRowGroup;
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.BaseTableRowGroup;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseTextField;
//import jp.co.ntt_f.ops.client.base.gui.widgets.IBaseTableRow;
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.IBaseTableRow;
//import jp.co.ntt_f.ops.client.base.gui.widgets.IBaseTableRowGroup;
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.IBaseTableRowGroup;
//IV-V1-2-1 変更終了
//IV-V1-2-1 追加行
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.MyBevelBorder;
import jp.co.ntt_f.ops.client.base.util.ClientUtil;
import jp.co.ntt_f.ops.client.common.constants.BaseColorConstants;
import jp.co.ntt_f.ops.client.common.constants.DialogConstants;
import jp.co.ntt_f.ops.client.common.constants.ScreenColorConstants;
import jp.co.ntt_f.ops.client.monitoring.base.AbstractMonitoringFrame;
import jp.co.ntt_f.ops.client.monitoring.common.termmanage.cp.TermManageCP;
import jp.co.ntt_f.ops.client.monitoring.termmanage.alarmpublishing.publishingconnect.PublishingConnect;
import jp.co.ntt_f.ops.client.monitoring.termmanage.termmanage.dispmonitorsttnmonitorterm.DispMonitorSttnMonitorTermCL;
import jp.co.ntt_f.ops.client.support.general.bilsrch.bilsrch.BilDataCP;
import jp.co.ntt_f.ops.client.support.general.bilsrch.bilsrch.BilSrchCL;
import jp.co.ntt_f.ops.client.support.general.bilsrch.bilsrch.BilSrchCP;
import jp.co.ntt_f.ops.client.support.general.bilsrch.bilsrch.IBilSrchCallBack;
import jp.co.ntt_f.ops.common.constants.GekijinFlgConstants;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.common.constants.OpsSbtCdConstants;
import jp.co.ntt_f.ops.common.constants.TermPosCdConstants;
import jp.co.ntt_f.ops.message.cs.termmanage.termmanage.setupppntterm.SetupPpntTermBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
//IV-V1-2-1 削除開始
//import com.klg.jclass.table.JCCellPosition;
//import com.klg.jclass.table.JCTableEnum;
//IV-V1-2-1 削除終了

/**
 * <p>[概 要] ピンポイント端末設定機能の端末管理画面クラスです。</p>
 * <p>[詳 細] 常駐パスの同期処理を行っています。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] JDK 21.0.8, Raspberry 1.4.1</p>
 * <p>[履 歴] 2006/03/29 CWK2-0045SI4 対応。
 *            2006/04/25 CWK2-0030FC 対応。
 *            2006/05/16 CWK2-0279SI4 対応。
 *            2006/08/23 CWK2-0127MA 対応。
 *            2012/03/29 II-V1-4 変更。
 *            2026/02/24 IV-V1-2-1 変更。</p>
 * <p>Copyright(c) 2005,2027 NTT Anode Energy Corporation. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 後藤 正樹
 * @author 2006/03/29 瀧宮 善正 CWK2-0045SI4 バグ修正
 * @author 2006/04/25 上間 祐芳 CWK2-0030FC 初期情報取得失敗時画面を強制クローズ
 * @author 2006/05/16 瀧宮 善正 CWK2-0279SI4 ダブルバッファ対応
 * @author 2006/08/23 西村 正英 CWK2-0127MA 二重押下防止対応
 * @author 2012/03/29 尹 喜眞 II-V1-4 変更
 * @author 2026/02/24 彭 淮靖 IV-V1-2-1 変更
 */
public final class SetupPpntTermCL extends AbstractMonitoringFrame
implements IBilSrchCallBack {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SetupPpntTermCL.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * 画面名称です。
     */
    public static final String FUNCTION_NAME = "ピンポイント端末設定";

    /**
     * 機能IDです。
     */
    public static final String FUNCTION_ID = "B021000";

    /**
     * 電文IDです。
     */
    public static final String MESSAGE_ID = "AB0010";

    /**
     * ビル情報表示テーブルカラムヘッダです。
     */
    private static final String[] BILL_INFO_TABLE_COLUMN_HEDAER =
           {"端末グループ", "エリア", "県域", "サービスセンタ", "ビル", "", "", "", "", "", ""};

    /**
     * ビル情報表示テーブルカラムヘッダグループの列数です。
     */
    public static final int BILL_INFO_TABLE_COLUMN_SIZE = BILL_INFO_TABLE_COLUMN_HEDAER.length;

    /**
     * 端末グループＩＤ添字定数です。
     */
    private static final int TERM_GROUP_ID_POSITION = 5;

    /**
     * ブロック支店ＣＤ添字定数です。
     */
    private static final int BLK_CD_POSITION = 6;

    /**
     * 県域支店ＣＤ添字定数です。
     */
    private static final int PREF_CD_POSITION = 7;

    /**
     * サービスセンタＣＤ添字定数です。
     */
    private static final int SC_CD_POSITION = 8;

    /**
     * ビルIDの添字定数です。
     */
    private static final int BILL_ID_POSITION = 9;

    /**
     * ビル名称の添字定数です。(重複チェック用に使用します。)
     */
    private static final int BILL_NAME_HIDDEN_POSITION = 10;
    
    // IV-V1-2-1 追加開始
    /**
     * 行グループにマウスでクリックされた行グループの位置です。
     */
    private static int selectedRow = -1;
    // IV-V1-2-1 追加終了

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(SetupPpntTermCL.class);
    

    /**
     * メインパネルです。
     */
    private BasePanel mainPanel = null;

    /**
     * 端末名ラベルです。
     */
    private BaseLabel termNameLabel = null;

    /**
     * 端末状態ラベルです。
     */
    private BaseLabel termPosLabel = null;

    /**
     * 端末名テキストフィールドです。
     */
    private BaseTextField termNameTextField = null;

    /**
     * ピンポイント端末コンボボックスです。
     */
    private BaseComboBox termComboBox = null;

    /**
     * ビル検索ボタンです。
     */
    private BaseButton bilSeachButton = null;

    /**
     * 登録ボタンです。
     */
    private BaseButton entryButton = null;

    /**
     * 閉じるボタンです。
     */
    private BaseButton closeButton = null;

    /**
     * ポップアップメニューです。
     */
    private BasePopupMenu popupMenu = null;

    /**
     * ビル設定テーブルです。
     */
    private BaseTable termTable = null;

    /**
     * バッファテーブルです。
     */
    private BaseTable bufferTable = null;
    
    // IV-V1-2-1 追加開始
    /**
     * ビル設定テーブルのヘッダーテーブルです。
     */
    private BaseTable bilHeaderTable = null;
    // IV-V1-2-1 追加終了
    
    /**
     * リクエスト用ビジネスオブジェクトです。
     */
    private SetupPpntTermBO reqMessage = null;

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

    //CWK2-0279SI4 削除開始
//    /**
//     * 画面間パラメータ取得です。
//     */
//    private TermManageCP param = null;
    //CWK2-0279SI4 削除終了

    /**
     * ビルテーブルの詳細行です。
     */
    private List billList = null;

    /**
     * ダイアログボックスです。
     */
    private BaseDialog dialog = null;

    /**
     * ビル検索で取得したリストです。(重複チェック後のデータ)
     */
    private List billSearchList = new ArrayList();

    /**
     * コンボボックスに選択されている端末の端末状態名称です。
     */
    private String selectedTermPosNm = null;

    /**
     * コンボボックスに選択されている端末の端末状態コードです。
     */
    private int selectedTermPosCd = NullValueConstants.INT_NULL;

    /**
     * 端末コンボボックス詳細です。
     */
    private List termComboDetail = null;

    //CWK2-0045SI4 修正開始
    /**
     * ビル検索画面生成有無フラグ
     */
    private boolean isExistsFlg = false;
    //CWK2-0045SI4 修正終了

    //CWK2-0030FC 修正開始
    /**
     * 初回表示時判定フラグ（executeInfoDispが最初によばれる時にfalseにする）
     */
    private boolean nowFirstOpen = true;

    /**
     * ウィンドウクローズ判定フラグ
     */
    private boolean isWindowClose = false;
    //CWK2-0030FC 修正終了

    /**
     * コンストラクタです。
     */
    public SetupPpntTermCL() {
        super(true);
        initialize();
    }
    
    // IV-V1-2-1 追加開始
    /**
     * ビル設定テーブルのスクロールペインです。
     */
    private JScrollPane sPane = null;
    
    /**
     * ビル設定テーブルカラムヘッダーのサイズです。
     */
    private static final int[] TABLE_COLUMN_WIDTH = {190, 70, 70, 130, 180};
    
    /**
     * テーブルの行のサイズです。
     */
    private static final int TABLE_HEADER_ROW_HEIGHT = 21;
    // IV-V1-2-1 追加終了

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
        // IV-V1-2-1 変更行
        //this.setBounds(ClientUtil.getKeepRectangle(FUNCTION_ID, 683, 363));
        this.setBounds(ClientUtil.getKeepRectangle(FUNCTION_ID, 683 + GraphicsUtil.WINDOW_MARGIN_RIGHT + GraphicsUtil.WINDOW_MARGIN_LEFT, 363 + GraphicsUtil.WINDOW_MARGIN_TOP + GraphicsUtil.WINDOW_MARGIN_BOTTOM));
        //フォーカス(Tab順序)を設定する。
        this.setFocusTraversalPolicy(addFocus());
        //ポップアップメニューを生成
        this.getPopupMenu();
    }

    /**
     * <p>[概 要] フォーカストラヴァーサルポリシーを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return フォーカストラヴァーサルポリシー
     */
    private BaseFocusTraversalPolicy addFocus() {
        // フォーカストラヴァーサルポリシーを生成
        BaseFocusTraversalPolicy order = new BaseFocusTraversalPolicy();
        // 「ピンポイント端末コンボボックス」をフォーカスオーダー次に設定
        order.addOrderComponent(termComboBox);
        // 「ビル検索ボタン」をフォーカスオーダー次に設定
        order.addOrderComponent(bilSeachButton);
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
     * @return パネル
     */
    private BasePanel getMainPanel() {
        if (mainPanel == null) {
            mainPanel = new BasePanel();
            mainPanel.setLayout(null);
            mainPanel.add(getTermNameLabel(), null);
            mainPanel.add(getTermNameTextField(), null);
            mainPanel.add(getCloseButton(), null);
            mainPanel.add(getTermComboBox(), null);
            mainPanel.add(getBilSeachButton(), null);
            mainPanel.add(getScLabel(), null);
            // IV-V1-2-1 削除開始
            //mainPanel.add(getTable(), null);
            //mainPanel.add(getBufferTable(), null);
            // IV-V1-2-1 削除終了
            mainPanel.add(getEntryButton(), null);
            mainPanel.add(termPosLabel, null);
            
            // IV-V1-2-1 追加開始
            // パターン一覧テーブルのヘッダーテーブル作成
            bilHeaderTable = createTable();
             
            // パターン一覧テーブルのヘッダーテーブル用のスクロールペインを生成
            // これをしないと警報情報表示用のテーブルとサイズがずれてしまうため
            JScrollPane sPaneHeader = new JScrollPane(JScrollPane.VERTICAL_SCROLLBAR_NEVER, JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);
            sPaneHeader.setLocation(10, 65);
            sPaneHeader.setSize(640, 18);
            sPaneHeader.setVisible(true);
            sPaneHeader.setViewportView(bilHeaderTable);
            sPaneHeader.setBorder(new LineBorder(Color.BLACK, 0));
            // スクロールペインのスクロールバー表示領域の背景色を設定
            sPaneHeader.getViewport().setBackground(BaseColorConstants.BACK_WIDGETS);
            mainPanel.add(sPaneHeader,null);
            // IV-V1-2-1　追加終了
            
        }
        return mainPanel;
    }

    /**
     * <p>[概 要] 端末状態名ラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 端末状態名ラベル
     */
    private BaseLabel getScLabel() {
        if (termPosLabel == null) {
            termPosLabel = new BaseLabel("端末状態：");
            termPosLabel.setText("端末状態：");
            termPosLabel.setLocation(215, 5);
            termPosLabel.setSize(60, 25);
        }
        return termNameLabel;
    }

    /**
     * <p>[概 要] 端末名ラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 端末名ラベル
     */
    private BaseLabel getTermNameLabel() {
        if (termNameLabel == null) {
            termNameLabel = new BaseLabel("端末名：");
            termNameLabel.setText("端末：");
            termNameLabel.setLocation(10, 5);
            termNameLabel.setSize(40, 25);
        }
        return termNameLabel;
    }

    /**
     * <p>[概 要] 端末名テキストフィールドを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 端末名テキストフィールド
     */
    private BaseTextField getTermNameTextField() {
        if (termNameTextField == null) {
            termNameTextField = new BaseTextField();
            termNameTextField.setLimitLen(8, false);
            termNameTextField.setEditable(false);
            termNameTextField.setLocation(274, 5);
            termNameTextField.setSize(60, 25);
        }
        return termNameTextField;
    }

    /**
     * <p>[概 要] ビル検索ボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビル検索ボタン
     */
    private BaseButton getBilSeachButton() {
        if (bilSeachButton == null) {
            bilSeachButton = new BaseButton("ビル検索");
            bilSeachButton.setLocation(10, 35);
            //ビル検索ボタンにアクションリスナーをセット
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
     * <p>[概 要] 端末名コンボボックスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 端末名コンボボックス
     */
    private BaseComboBox getTermComboBox() {
        if (termComboBox == null) {
            termComboBox = new BaseComboBox();
            termComboBox.setLocation(45, 5);
            termComboBox.setSize(160, 25);
        }
        return termComboBox;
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
            entryButton.setLocation(10, 301);
            entryButton.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {
                    // ダイアログ表示(ピンポイント監視設定を登録します。よろしいですか？)
                    dialog = getDialog("CB07001",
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
     * <p>[概 要] バッファテーブルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return バッファテーブル
     */
    private BaseTable getBufferTable() {

        if (bufferTable == null) {
            // IV-V1-2-1 変更開始
            // bufferTable = createTable();
            BaseTableDataModel model = new BaseTableDataModel();
            bufferTable = new BaseTable(model, TABLE_COLUMN_WIDTH);
            //マウスリスナーを登録する
            BillSetUpTableMouseListener mouseListener = new BillSetUpTableMouseListener();
            bufferTable.addMouseListener(mouseListener);
            // IV-V1-2-1 変更終了
            
        }
        return bufferTable;
    }

    /**
     * <p>[概 要] テーブルを返します。</p>
     * <p>[詳 細] 必ずカラムヘッダーを設定して下さい。</p>
     * <p>[備 考] 特にありません。</p>
     * @return テーブル
     */
    private BaseTable getTable() {

        if (termTable == null) {
            // IV-V1-2-1 変更開始
            // termTable = createTable();
            BaseTableDataModel model = new BaseTableDataModel();
            termTable = new BaseTable(model, TABLE_COLUMN_WIDTH);
            //マウスリスナーを登録する
            BillSetUpTableMouseListener mouseListener = new BillSetUpTableMouseListener();
            termTable.addMouseListener(mouseListener);
            // IV-V1-2-1 変更終了
            termTable.setVisible(false);
        }
        return termTable;
    }

    /**
     * <p>[概 要] ビル設定テーブルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビル設定テーブル
     */
    private BaseTable createTable() {
        
        // IV-V1-2-1 変更開始
        //// テーブルの生成
        //BaseTable table = new BaseTable();
        // テーブルのデータモデルを生成
        BaseTableDataModel model = new BaseTableDataModel();
        BaseTable table = new BaseTable(model, TABLE_COLUMN_WIDTH);
        // IV-V1-2-1 変更終了
      
        // IV-V1-2-1 削除開始
        //// 選択状態を暗くする
        //table.getCellAreaHandler().setTableCellInfo(new BaseTableCellInfo());
        // IV-V1-2-1 削除終了
        // カラムヘッダ行グループの生成
        BaseTableRowGroup columnHeader = new BaseTableRowGroup(BILL_INFO_TABLE_COLUMN_SIZE);
        
        // カラムヘッダ行の生成
        BaseTableRow colRow = new BaseTableRow(BILL_INFO_TABLE_COLUMN_SIZE);
        for (int rowloop = 0; rowloop < BILL_INFO_TABLE_COLUMN_SIZE; rowloop++) {
            // カラムヘッダセルの値を設定
            colRow.setValueAt(BILL_INFO_TABLE_COLUMN_HEDAER[rowloop], rowloop);
            // IV-V1-2-1 追加行
            // 行の高さを設定
            colRow.setHeight(TABLE_HEADER_ROW_HEIGHT);
            // IV-V1-2-1 削除行
            //colRow.setCellStyleAt(getCellStyle(JLabel.CENTER, 0, 1), rowloop);    //セルスタイルの設定
            
            // IV-V1-2-1 追加開始
            //カラムヘッダ行のセルスタイルの設定
            BaseCellStyle cellStyle = new BaseCellStyle();
            cellStyle.setEditable(false);                               
            cellStyle.setBorder(new MyBevelBorder(BevelBorder.RAISED, true, true, true, true));
            
            // セルスタイルに背景色を設定
            cellStyle.setBackground(new Color(205, 205, 205));
            // セルスタイルに水平表示位置を設定
            cellStyle.setHorizontalAlignment(SwingConstants.CENTER);
            // セルスタイルに垂直表示位置を設定
            cellStyle.setVerticalAlignment(SwingConstants.CENTER);
            
            colRow.setCellStyleAt(cellStyle, rowloop);
            // IV-V1-2-1 追加終了
        }
        // カラムヘッダ行グループに追加する
        columnHeader.addTableRow(colRow);
        
        // IV-V1-2-1 削除開始
        //// 列幅
        //int[] columnWidth = {190, 70, 70, 130, 180, 0, 0, 0, 0, 0, 0};
        //// テーブルへヘッダ行の設定
        //table.setColumnHeader(columnHeader, columnWidth);
        //
        //// テーブルの設定
        //table.setEnabled(true);
        //table.setLocation(10, 65);
        //table.setSize(670, 231);
        // IV-V1-2-1 削除終了

        // コンパレータを設定
        table.setComparator(new DataCompare());
        
        // IV-V1-2-1 削除開始
        //// 画面上に表示可能な行および列数を超えた場合に限り、スクロールバーを表示するようにします。
        //table.setVertSBDisplay(JCTableEnum.SBDISPLAY_AS_NEEDED);
        // IV-V1-2-1 削除終了
        
        // IV-V1-2-1 追加行
        table.setColumnHeader(columnHeader);
        
        // IV-V1-2-1 削除開始
        //マウスリスナーを登録する
        //BillSetUpTableMouseListener mouseListener = new BillSetUpTableMouseListener();
        //table.addMouseListener(mouseListener);
        // IV-V1-2-1 削除終了

        return table;
    }

    /**
     * <p>[概 要] ビルテーブルの行グループを作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param    row 行データ
     * @param    colorStyle カラー設定
     * @return 行グループオブジェクト
     */
    private BaseTableRowGroup makeBillData(SetupPpntTermBO row, int colorStyle) {

        PopupTableRowGroup detailRowGroup = new PopupTableRowGroup(BILL_INFO_TABLE_COLUMN_SIZE);
        //グループ行内ループ

        BaseTableRow detailRow = new BaseTableRow(BILL_INFO_TABLE_COLUMN_SIZE);
        int columnCount = 0;
        detailRow.setValueAt(row.getTermGNm(), columnCount++);                          //端末グループ名称を設定
        detailRow.setValueAt(row.getBlockName(), columnCount++);                        //エリア名称を設定
        detailRow.setValueAt(row.getPrefName(), columnCount++);                         //県域名称を設定
        detailRow.setValueAt(row.getScName(), columnCount++);                           //サービスセンタ名称を設定
        detailRow.setValueAt(row.getBillRankName() + row.getBillName(), columnCount++); //ランク+ビル名称を設定
        detailRow.setValueAt(new Long(row.getTermGId()), columnCount++);             //端末グループIDを設定
        detailRow.setValueAt(new Integer(row.getBlockCd()), columnCount++);             //エリアCDを設定(隠し項目)
        detailRow.setValueAt(new Integer(row.getPrefCd()), columnCount++);              //県域CDを設定(隠し項目)
        detailRow.setValueAt(new Integer(row.getScCd()), columnCount++);                //サービスセンタCDを設定(隠し項目)
        detailRow.setValueAt(row.getBillId(), columnCount++);                           //ビルIDを設定(隠し項目)
        detailRow.setValueAt(row.getBillName(), columnCount++);                         //ビル名称を設定(重複チェック用に隠し項目)

        //列ループ
        for (int rowloop = 0; rowloop < BILL_INFO_TABLE_COLUMN_SIZE; rowloop++) {
            //行にスタイルを設定
            detailRow.setCellStyleAt(getCellStyle(JLabel.LEFT, 1, colorStyle), rowloop);
        }
        //行グループに行を設定
        detailRowGroup.addTableRow(detailRow);
        // IV-V1-2-1 追加開始
        // 行の高さを設定
        detailRow.setHeight(TABLE_HEADER_ROW_HEIGHT);
        // ボーダー情報変数を生成
        MyBevelBorder cellBorder = null;
        //セルスタイルの設定
        BaseCellStyle cellStyle = new BaseCellStyle();                       //セルスタイルの生成()
        cellStyle.setEditable(false);                                        //セル編集可否設定()
        
        cellStyle.setBorder(cellBorder);
        // IV-V1-2-1 追加終了

        return detailRowGroup;
    }

    /**
     * <p>[概 要] セルスタイルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param    horiznAlignment 水平位置設定
     * @param    groundSetFlg    セル文字設定フラグ
     * @param    colorStyle      文字色スタイル
     * @return セルスタイル
     */
    private BaseCellStyle getCellStyle(int horiznAlignment, int groundSetFlg, int colorStyle) {
        //セルスタイルの設定
        BaseCellStyle cellStyle = new BaseCellStyle();                       //セルスタイルの生成
        cellStyle.setEditable(false);                                        //セル編集可否設定
        // IV-V1-2-1 追加開始
        // ボーダー情報変数を生成
        MyBevelBorder cellBorder = null;
        cellBorder = new MyBevelBorder(BevelBorder.LOWERED, true, true, true, true);
        // IV-V1-2-1 追加終了
        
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
        }
        // IV-V1-2-1 追加開始
        cellStyle.setBorder(cellBorder);
        cellStyle.setBackground(BaseColorConstants.BACK_TABLE_CELL);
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
            closeButton.setLocation(557, 301);
            closeButton.addActionListener(new CloseButtonActionAdapter(this));
        }
        return closeButton;
    }

    /**
     * <p>[概 要] 現在ピンポイント端末設定機能の画面に表示されているテーブルを返します。</p>
     * <p>[詳 細] ダブルバッファリングされたテーブルのうち、このメソッドが呼び出された
     *            時点でピンポイント端末設定機能の画面に表示されているテーブルを返します。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0279SI4 対応により追加。</p>
     * @return ピンポイント端末設定機能の画面に表示されているテーブル
     */
    private BaseTable getVisibleTable() {

        // ピンポイント端末設定テーブルが表示されている場合
        if (getTable().isVisible()) {
            // テーブルを返す。
            return getTable();
        } else {
            // バッファテーブルを返す。
            return getBufferTable();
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
     * <p>[概 要] 終了時に呼ばれるメソッドです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public void closeActionPerformed() {
        //親画面を活性化
        parentFrame.setEnabled(true);
        //親画面の初期表示処理を呼び出す
        ((DispMonitorSttnMonitorTermCL)parentFrame).getInitInfomation();
        PublishingConnect.getInstance().removeDispMonitorSttnMonitorTermChildCL();
        //自画面を破棄
        this.dispose();
    }

    /**
     * <p>[概 要] 初期情報取得処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public void getInitInfomation() {

        // メッセージを生成
        reqMessage = new SetupPpntTermBO();
        //処理Idの設定(初期処理)
        reqMessage.setProcessId("init");
        // 初期情報取得処理を非同期で行うスレッド
        SetupPpntTermEventThread thread = new SetupPpntTermEventThread(this, reqMessage);
        thread.start();

        if (MHH.isDebug()) {
            MHH.debug("ピンポイント端末設定表示画面初期情報取得処理要求電文" + reqMessage.toString());
        }
    }

    /**
     * <p>[概 要] コンボボックス情報取得処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void getComboboxInfomation() {

        // メッセージを生成
        reqMessage = new SetupPpntTermBO();
        //処理Idの設定
        reqMessage.setProcessId("tke");
        //選択されたピンポイント端末の端末管理IDの設定
        reqMessage.setSelectedTermId(termComboBox.getSelectedCode());
        // コンボ情報取得処理を非同期で行うスレッド
        SetupPpntTermEventThread thread = new SetupPpntTermEventThread(this, reqMessage);
        thread.start();

        if (MHH.isDebug()) {
            MHH.debug("ピンポイント端末設定表示画面コンボボックス情報取得処理処理要求電文" + reqMessage.toString());
        }
    }

    /**
     * <p>[概 要] ピンポイント端末設定登録処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void entrySetupPpntData() {

        //メッセージを生成
        reqMessage = new SetupPpntTermBO();
        //選択されたピンポイント端末の端末管理IDの設定
        reqMessage.setSelectedTermId(termComboBox.getSelectedCode());
        //処理Idの設定(登録処理)
        reqMessage.setProcessId("ent");
        //登録情報編集処理
        editEntryInfomation(reqMessage);
        //チェック用ビル検索情報の設定
        reqMessage.setRepeatBillSearchInfo(billSearchList);
        // 監視区域設定登録のイベント処理を非同期で行うスレッド
        SetupPpntTermEventThread thread = new SetupPpntTermEventThread(this, reqMessage);
        thread.start();

        if (MHH.isDebug()) {
            MHH.debug("ピンポイント端末設定表示画面登録処理要求電文" + reqMessage.toString());
        }

    }

    /**
     * <p>[概 要] 結果電文の反映処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param resMessage 結果電文
     */
    protected void executeInfoDisp(SetupPpntTermBO resMessage) {
      // IV-V1-2-1 追加開始
      if(sPane == null) {
          // スクロールバーの表示設定を垂直は必要になったら表示、水平も必要になったら表示に設定して生成
          sPane = new JScrollPane(JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED, JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);
          sPane.setLocation(10, 83);
          sPane.setSize(657, 212);
          sPane.setViewport(new JViewport());
          sPane.getViewport().setBackground(BaseColorConstants.BACK_WIDGETS);
          sPane.setBorder(new LineBorder(Color.BLUE, 0));
          sPane.setVisible(true);
          mainPanel.add(sPane,null); 
      }      
      // IV-V1-2-1 追加終了
        
      
        //CWK2-0030FC 修正開始
        //ウィンドウが初期表示の場合のみフラグにfalseを設定する。
        if (nowFirstOpen) {
            nowFirstOpen = false;
        }
        //CWK2-0030FC 修正終了

        //初期情報取得処理の場合
        if (resMessage.getProcessId().equals("init")) {
// CWK2-0279SI4 修正開始
//            // ピンポイント設定情報を取得
//            billList = resMessage.getDetail();
//
//            SwingUtilities.invokeLater(new Runnable() {
//                public void run() {
//                    getBufferTable().setVisible(true);
//                    getTable().setVisible(false);
//                }
//            });
//
//            //ビルテーブルのテーブル詳細を作成
//            BaseTableRowGroup[] tableRow = new BaseTableRowGroup[billList.size()];
//            for (int i = 0; i < billList.size(); i++) {
//                tableRow[i] = makeBillData((SetupPpntTermBO)(billList.get(i)), 1);
//            }
//            // テーブルに追加
//            getTable().addTableRowGroups(tableRow);
//            SwingUtilities.invokeLater(new Runnable() {
//                public void run() {
//                    getTable().setVisible(true);
//                    getBufferTable().setVisible(false);
//                }
//            });
//
//            //端末状態テキストフィールドに名称をセット
//            setTermNameTextField(resMessage);
            displayTermTable(resMessage);
// CWK2-0279SI4 修正終了

            //ピンポイント端末コンボボックスに表示する値を取得する。
            setTermComboBoxItem(resMessage);

            //コンボボックスにアクションリスナーをセット
            termComboBox.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {
                    //ビル検索結果格納エリアをクリア
                    billSearchList = new ArrayList();
                    getComboboxInfomation();
                }
            });


        } else if (resMessage.getProcessId().equals("tke")) {
// CWK2-0279SI4 修正開始
//            // テーブル情報のクリア
//            termTable.removeAllData();
//            // ピンポイント設定情報を取得
//            billList = resMessage.getDetail();
//
//            //ビルテーブルのテーブル詳細を作成
//            getBufferTable().setVisible(true);
//            getTable().setVisible(false);
//            BaseTableRowGroup[] tableRow = new BaseTableRowGroup[billList.size()];
//            for (int i = 0; i < billList.size(); i++) {
//                if (MHH.isDebug()) {
//                    MHH.debug(((SetupPpntTermBO)billList.get(i)).getBillName());
//                }
//                tableRow[i] = makeBillData((SetupPpntTermBO)(billList.get(i)), 1);
//            }
//            // テーブルに追加。
//            getTable().addTableRowGroups(tableRow);
//            getTable().setVisible(true);
//            getBufferTable().setVisible(false);
//
//            //端末状態テキストフィールドに名称をセット
//            setTermNameTextField(resMessage);
            displayTermTable(resMessage);
// CWK2-0279SI4 修正終了

        } else if (resMessage.getProcessId().equals("ent")) {
            // ビル検索結果格納エリアをクリア
            billSearchList = new ArrayList();
// CWK2-0279SI4 修正開始
//            termTable.removeAllData();
//            // ピンポイント設定情報を取得
//            billList = resMessage.getDetail();
//
//            //ビルテーブルのテーブル詳細を作成
//            getBufferTable().setVisible(true);
//            getTable().setVisible(false);
//            BaseTableRowGroup[] tableRow = new BaseTableRowGroup[billList.size()];
//            for (int i = 0; i < billList.size(); i++) {
//                if (MHH.isDebug()) {
//                    MHH.debug(((SetupPpntTermBO)billList.get(i)).getBillName());
//                }
//                tableRow[i] = makeBillData((SetupPpntTermBO)(billList.get(i)), 1);
//            }
//            // テーブルに追加。
//            getTable().addTableRowGroups(tableRow);
//            getTable().setVisible(true);
//            getBufferTable().setVisible(false);
//
//            //端末状態テキストフィールドに名称をセット
//            setTermNameTextField(resMessage);
            displayTermTable(resMessage);
// CWK2-0279SI4 修正終了

        } else if (resMessage.getProcessId().equals("tkeGrp")) {
            // ビル検索で取得した情報＋端末グループ名称をテーブルにセット
            getBillSearchInfomation(resMessage.getFromBillSrchScrnInfo());
        }
    }


    /**
     * <p>[概 要] ビルテーブルの表示を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0279SI4 対応により追加。</p>
     * @param resMessage 結果電文
     */
    private void displayTermTable(SetupPpntTermBO resMessage) {

        // ピンポイント設定情報を取得
        billList = resMessage.getDetail();

        //ビルテーブルのテーブル詳細を作成
        //表示されているテーブル
        final BaseTable visibleTable;
        //表示されていないテーブル
        final BaseTable notVisibleTable;

        //テーブルが表示されている場合
        if (getTable().isVisible()) {
            visibleTable = getTable();
            notVisibleTable = getBufferTable();
        } else {
            visibleTable = getBufferTable();
            notVisibleTable = getTable();
        }

        BaseTableRowGroup[] tableRow = new BaseTableRowGroup[billList.size()];
        for (int i = 0; i < billList.size(); i++) {
            tableRow[i] = makeBillData((SetupPpntTermBO)(billList.get(i)), 1);
        }
        // テーブルに追加
        notVisibleTable.addTableRowGroups(tableRow);
        try {
            // AWTイベントディスパッチで非同期に実行
            SwingUtilities.invokeAndWait(new Runnable() {
                public void run() {
                    visibleTable.setVisible(false);
                    notVisibleTable.setVisible(true);
                    // IV-V1-2-1 追加開始
                    sPane.setViewportView(notVisibleTable);
                    // スクロールバーのスクロール位置を初期位置に設定
                    sPane.getVerticalScrollBar().setValue(0);
                    // IV-V1-2-1 追加終了
                }
            });
        } catch (InterruptedException e) {
            // 対応する必要はありません
        } catch (InvocationTargetException e) {
            // 対応する必要はありません
        }
        visibleTable.removeAllData();

        //端末状態テキストフィールドに名称をセット
        setTermNameTextField(resMessage);
    }

    /**
     * <p>[概 要] 画面を非活性制御します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    protected void setErrorEnabled() {
        //CWK2-0030FC 修正開始
        isWindowClose = true;  //ウィンドウクローズ判定フラグに閉じる設定する。
        //CWK2-0030FC 修正終了

        //CWK2-0279SI4 修正開始
//        termTable.setEnabled(false);
        getVisibleTable().setEnabled(false);
        //CWK2-0279SI4 修正終了
        termComboBox.setEnabled(false);
        bilSeachButton.setEnabled(false);
        entryButton.setEnabled(false);

        //CWK2-0030FC 修正開始
        // コンボに登録されているActionListenerを破棄する。
        ActionListener[] lisner = termComboBox.getActionListeners();
        int len = lisner.length;
        for (int i = 0; i < len; i++) {
            termComboBox.removeActionListener(lisner[i]);
        }
        //CWK2-0030FC 修正終了

        // 閉じるボタンにフォーカスを移す。
        closeButton.requestFocus();
    }

    /**
     * <p>[概 要] 画面情報をクリアします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    protected void frameClear() {
        //CWK2-0279SI4 修正開始
//        termTable.removeAllData();
        getVisibleTable().removeAllData();  //テーブルを削除
        //CWK2-0279SI4 修正修了
        termComboBox.removeAllItems();
        termNameTextField.removeAll();
    }

    /**
     * <p>[概 要] コンテキストポップアップメニューを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return コンテキストポップアップメニュー
     */
    private BasePopupMenu getPopupMenu() {
        if (popupMenu  == null) {
            // コンテキストポップアップメニューを生成
            popupMenu = new BasePopupMenu();
            // 項目を生成
            BaseMenuItem removeBillMenuItm = new BaseMenuItem("設定解除（ビル単位）");
            BaseMenuItem removeScMenuItm   = new BaseMenuItem("設定解除（サービスセンタ単位）");
            BaseMenuItem removeTermMenuItm = new BaseMenuItem("設定解除（端末グループ単位）");
            // メニューに項目を追加
            popupMenu.add(removeBillMenuItm);
            popupMenu.add(removeScMenuItm);
            popupMenu.add(removeTermMenuItm);

            // 「設定解除（ビル単位）」項目に対してアクションリスナーを設定
            removeBillMenuItm.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {
                    removeUnitInfo(BILL_ID_POSITION);
                }
            });
            // 「設定解除（サービスセンタ単位）」項目に対してアクションリスナーを設定
            removeScMenuItm.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {
                    removeUnitInfo(SC_CD_POSITION);
                }
            });
            // 「設定解除（端末グループ単位）」項目に対してアクションリスナーを設定
            removeTermMenuItm.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {
                    removeUnitInfo(TERM_GROUP_ID_POSITION);
                }
            });
        }
        return popupMenu;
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
     * <p>[概 要] ピンポイント端末コンボボックスの値を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param bo ビジネスオブジェクト
     */
    private void setTermComboBoxItem(SetupPpntTermBO bo) {

        //コンボボックスの情報を取得
        termComboDetail = bo.getTermComboBoxDetail();

        //CWK2-0279SI4 修正開始
//        SwingUtilities.invokeLater(new Runnable() {
//            public void run() {
//                //ピンポイント端末コンボボックスをクリアする
//                termComboBox.removeAllItems();
//                //ピンポイント端末コンボボックスを活性化する
//                termComboBox.setEnabled(true);
//                for (int i = 0; i < termComboDetail.size(); i++) {
//                    //コンボボックスにセットするピンポイント端末情報を1件取得
//                    SetupPpntTermBO detail = (SetupPpntTermBO)termComboDetail.get(i);
//                    //コンボボックスにピンポイント端末名称をセットする
//                    BaseComboBoxItem comboItem = new BaseComboBoxItem
//                            (detail.getComboTermNm(), detail.getComboTermId());
//                    //コンボボックスに情報をセット
//                    termComboBox.addBaseComboBoxItem(comboItem);
//                }
//            }
//        });
        try {
            SwingUtilities.invokeAndWait(new Runnable() {
                public void run() {
                    //ピンポイント端末コンボボックスをクリアする
                    termComboBox.removeAllItems();
                    //ピンポイント端末コンボボックスを活性化する
                    termComboBox.setEnabled(true);
                    for (int i = 0; i < termComboDetail.size(); i++) {
                        //コンボボックスにセットするピンポイント端末情報を1件取得
                        SetupPpntTermBO detail = (SetupPpntTermBO)termComboDetail.get(i);
                        //コンボボックスにピンポイント端末名称をセットする
                        BaseComboBoxItem comboItem = new BaseComboBoxItem
                                (detail.getComboTermNm(), detail.getComboTermId());
                        //コンボボックスに情報をセット
                        termComboBox.addBaseComboBoxItem(comboItem);
                    }
                }
            });
        } catch (InterruptedException e) {
            // 対応する必要はありません
        } catch (InvocationTargetException e) {
            // 対応する必要はありません
        }
        //CWK2-0279SI4 修正終了
    }

    /**
     * <p>[概 要] テーブル情報の削除処理を行います。</p>
     * <p>[詳 細] 入力されたキーにしたがって、ビル名単位、サービスセンタ単位、業務グループ単位に削除します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param key どの単位で削除するかを判別するためのキー
     */
    private void removeUnitInfo(int key) {

        // CWK2-0279SI4 修正開始
        // 端末グループ単位で削除する場合
        if (TERM_GROUP_ID_POSITION == key) {

            //現在選択行のレコードを取得する
            //CWK2-0279SI4 修正開始
//            BaseTableRowGroup detailRowGroup = (BaseTableRowGroup)termTable.getSelectedTableRowGroup().get(0);
            // IV-V1-2-1 変更行
            // BaseTableRowGroup detailRowGroup = (BaseTableRowGroup)getVisibleTable().getSelectedTableRowGroup().get(0);
            BaseTableRowGroup detailRowGroup = (BaseTableRowGroup)getVisibleTable().getSelectedTableRowGroup(selectedRow);
            //CWK2-0279SI4 修正終了
            //対象となるコードを取得
            IBaseTableRow detailRow = detailRowGroup.getTableRow(0);

            long targetCd = ((Long)detailRow.getValueAt(key)).longValue();

            // テーブルからデータソースを取得
            //CWK2-0279SI4 修正開始
//            BaseTableDataModel tableDataModel = (BaseTableDataModel) termTable.getDataSource();
            // IV-V1-2-1 変更行
            //BaseTableDataModel tableDataModel = (BaseTableDataModel) getVisibleTable().getDataSource();
            BaseTableDataModel tableDataModel = getVisibleTable().getBaseTableDataModel();
            //CWK2-0279SI4 修正終了
            
            // IV-V1-2-1 変更行
            //for (int datacnt = 1; datacnt < tableDataModel.getNumRows(); datacnt++) {
            for (int datacnt = 0; datacnt < tableDataModel.getNumRows(); datacnt++) {
                IBaseTableRow cntRow = tableDataModel.getTableRow(datacnt);
                IBaseTableRowGroup group = cntRow.getTableRowGroup();
                // 該当する行が存在すれば削除する
                if (targetCd == ((Long)cntRow.getValueAt(key)).longValue()) {
                    // 対象行を削除する
                    //CWK2-0279SI4 修正開始
//                    termTable.removeTableRowGroup(group);
                    getVisibleTable().removeTableRowGroup(group);
                    //CWK2-0279SI4 修正終了
                    // ビル検索画面から選択したレコードを検索する
                    if (billSearchList.size() != 0) {
                        for (int billDataCnt = 0; billDataCnt < billSearchList.size(); billDataCnt++) {
                            SetupPpntTermBO bo = (SetupPpntTermBO)billSearchList.get(billDataCnt);
                            // 削除した行がビル検索画面から選択したレコードだった場合に
                            // サーバに送るリクエスト情報からも削除する
                            if (bo.getBillId().equals(cntRow.getValueAt(BILL_ID_POSITION))) {

                                billSearchList.remove(billDataCnt);
                                // 削除した行数分、カウント変数を減らす
                                billDataCnt--;
                            }
                        }
                    }

                    // 削除した行数分、カウント変数を減らす
                    datacnt--;
                }
            }
        // サービスセンタ単位、業務グループ単位で削除する場合
        } else if (BILL_ID_POSITION != key) {
            //現在選択行のレコードを取得する
            //CWK2-0279SI4 修正開始
//            BaseTableRowGroup detailRowGroup = (BaseTableRowGroup)termTable.getSelectedTableRowGroup().get(0);
          // IV-V1-2-1 変更行
          // BaseTableRowGroup detailRowGroup = (BaseTableRowGroup)getVisibleTable().getSelectedTableRowGroup().get(0);
          BaseTableRowGroup detailRowGroup = (BaseTableRowGroup)getVisibleTable().getSelectedTableRowGroup(selectedRow);
            //CWK2-0279SI4 修正終了
            //対象となるコードを取得
            IBaseTableRow detailRow = detailRowGroup.getTableRow(0);

            int targetCd = ((Integer)detailRow.getValueAt(key)).intValue();

            // テーブルからデータソースを取得
            //CWK2-0279SI4 修正開始
//            BaseTableDataModel tableDataModel = (BaseTableDataModel) termTable.getDataSource();
            // IV-V1-2-1 変更行
            //BaseTableDataModel tableDataModel = (BaseTableDataModel)getVisibleTable().getDataSource();
            BaseTableDataModel tableDataModel = getVisibleTable().getBaseTableDataModel();
            //CWK2-0279SI4 修正終了
            
            // IV-V1-2-1 変更行
            //for (int datacnt = 1; datacnt < tableDataModel.getNumRows(); datacnt++) {
            for (int datacnt = 0; datacnt < tableDataModel.getNumRows(); datacnt++) {
                IBaseTableRow cntRow = tableDataModel.getTableRow(datacnt);
                IBaseTableRowGroup group = cntRow.getTableRowGroup();
                // 該当する行が存在すれば削除する
                if (targetCd == ((Integer)cntRow.getValueAt(key)).intValue()) {
                    // 対象行を削除する
                    //CWK2-0279SI4 修正開始
//                    termTable.removeTableRowGroup(group);
                    getVisibleTable().removeTableRowGroup(group);
                    //CWK2-0279SI4 修正終了
                    // ビル検索画面から選択したレコードを検索する
                    if (billSearchList.size() != 0) {
                        for (int billDataCnt = 0; billDataCnt < billSearchList.size(); billDataCnt++) {
                            SetupPpntTermBO bo = (SetupPpntTermBO)billSearchList.get(billDataCnt);
                            // 削除した行がビル検索画面から選択したレコードだった場合に
                            // サーバに送るリクエスト情報からも削除する
                            if (bo.getBillId().equals(cntRow.getValueAt(BILL_ID_POSITION))) {

                                billSearchList.remove(billDataCnt);
                                // 削除した行数分、カウント変数を減らす
                                billDataCnt--;
                            }
                        }
                    }

                    // 削除した行数分、カウント変数を減らす
                    datacnt--;
                }
            }
        // ビル単位の場合
        } else {
            // 現在選択行のレコードを取得する
            //CWK2-0279SI4 修正開始
//            BaseTableRowGroup detailRowGroup = (BaseTableRowGroup)termTable.getSelectedTableRowGroup().get(0);
            // IV-V1-2-1 削除行
            // BaseTableRowGroup detailRowGroup = (BaseTableRowGroup)getVisibleTable().getSelectedTableRowGroup().get(0);
            //CWK2-0279SI4 修正終了
            
            // IV-V1-2-1 追加開始
            // テーブルからデータソースを取得
            BaseTableDataModel tableDataModel = getVisibleTable().getBaseTableDataModel();
            IBaseTableRow cntRow = tableDataModel.getTableRow(selectedRow);
            IBaseTableRowGroup group = cntRow.getTableRowGroup();
            // IV-V1-2-1 追加終了

            //CWK2-0279SI4 修正開始
            // 現在選択行のレコードのみを削除する
//            termTable.removeTableRowGroup(detailRowGroup);
            // IV-V1-2-1 変更行
            //getVisibleTable().removeTableRowGroup(detailRowGroup);
            getVisibleTable().removeTableRowGroup(group);
            //CWK2-0279SI4 修正終了
            // IV-V1-2-1 削除開始
            ////対象となるコードを取得
            //IBaseTableRow detailRow = detailRowGroup.getTableRow(0);
            // IV-V1-2-1 削除終了

            for (int billDataCnt = 0; billDataCnt < billSearchList.size(); billDataCnt++) {
                SetupPpntTermBO bo = (SetupPpntTermBO)billSearchList.get(billDataCnt);
                // 削除した行がビル検索画面から選択したレコードだった場合に
                // サーバに送るリクエスト情報からも削除する
                // IV-V1-2-1 変更行
                // if (bo.getBillId().equals(detailRow.getValueAt(BILL_ID_POSITION))) {
                if (bo.getBillId().equals(cntRow.getValueAt(BILL_ID_POSITION))) {

                    billSearchList.remove(billDataCnt);
                    // 削除した行数分、カウント変数を減らす
                    billDataCnt--;
                }
            }

        }
    }

    /**
     *
     * <p>[概 要] 登録情報の編集処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param bo ビジネスオブジェクト
     */
    private void editEntryInfomation(SetupPpntTermBO bo) {

        // コンボボックスで選択された端末管理IDをセット
        bo.setSelectedTermId(termComboBox.getSelectedCode());
        bo.setSelectedTermNm(termComboBox.getBaseComboBoxItemAt(termComboBox.getSelectedIndex()).toString());
        // テーブル情報格納List
        List tableList = new ArrayList();
        // テーブルからデータソースを取得
        // CWK2-0279SI4 修正開始
//        BaseTableDataModel tableDataModel = (BaseTableDataModel) termTable.getDataSource();
        // IV-V1-2-1 変更行
        //BaseTableDataModel tableDataModel = (BaseTableDataModel) getVisibleTable().getDataSource();
        BaseTableDataModel tableDataModel = getVisibleTable().getBaseTableDataModel();
        // CWK2-0279SI4 修正修了
        
        
        // テーブルに存在する行数分、以下の処理を繰り返す
        // IV-V1-2-1 変更行
        //for (int datacnt = 1; datacnt < tableDataModel.getNumRows(); datacnt++) {
        for (int datacnt = 0; datacnt < tableDataModel.getNumRows(); datacnt++) {

            IBaseTableRow detailRow = tableDataModel.getTableRow(datacnt);
            SetupPpntTermBO listbo = new SetupPpntTermBO();
            listbo.setTermGId(((Long)detailRow.getValueAt(TERM_GROUP_ID_POSITION)).longValue()); //端末グループIDを設定
            listbo.setBlockCd(((Integer)detailRow.getValueAt(BLK_CD_POSITION)).intValue());        //エリアCDを設定(隠し項目)
            listbo.setPrefCd(((Integer)detailRow.getValueAt(PREF_CD_POSITION)).intValue());        //県域CDを設定(隠し項目)
            listbo.setScCd(((Integer)detailRow.getValueAt(SC_CD_POSITION)).intValue());            //サービスセンタCDを設定(隠し項目)
            listbo.setBillId((String)detailRow.getValueAt(BILL_ID_POSITION));                      //ビルIDを設定(隠し項目)
            listbo.setBillName((String)detailRow.getValueAt(BILL_NAME_HIDDEN_POSITION));           //ビル名称を設定(隠し項目)

            tableList.add(listbo);

            // ビル選択画面より選択されたデータの場合
            if (detailRow.getCellStyleAt(0).getForeground() == ScreenColorConstants.FORE_TEMPORARY_UPD) {
                listbo.setBillName((String)detailRow.getValueAt(BILL_NAME_HIDDEN_POSITION));      //ビル名称を設定
                //サーバ側で、ビル検索情報のデータがピンポイント設定されているかチェックするために設定
                billSearchList.add(listbo);
            }
        }
        // リクエスト情報に追加
        bo.setDetail(tableList);
    }

    /**
     * <p>[概 要] ビル検索画面を呼び出します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newDelivList ビル検索画面からの戻り値
     */
    public void bilSrchCallBack(List newDelivList) {

        if (MHH.isDebug()) {
            MHH.debug("ビル検索画面終了");
        }

        if (newDelivList.size() != 0) {
            // メッセージを生成
            reqMessage = new SetupPpntTermBO();
            //処理Idの設定
            reqMessage.setProcessId("tkeGrp");

            List convertList = new ArrayList();
            Iterator delivItr = newDelivList.iterator();
            while (delivItr.hasNext()) {
                List boList = new ArrayList();
                BilDataCP bilDataCp = (BilDataCP)delivItr.next();
                boList.add(new Integer(bilDataCp.getSitenCd()));
                boList.add(bilDataCp.getSitenNm());
                boList.add(new Integer(bilDataCp.getEigyoCd()));
                boList.add(bilDataCp.getEigyoNm());
                boList.add(new Integer(bilDataCp.getScCd()));
                boList.add(bilDataCp.getScNm());
                boList.add(bilDataCp.getBillId());
                boList.add(bilDataCp.getBillNm());
                boList.add(bilDataCp.getBillRankName());
                convertList.add(boList);
            }

            //ビル検索画面から取得したListをセット
            reqMessage.setFromBillSrchScrnInfo(convertList);
            // コンボ情報取得処理を非同期で行うスレッド
            SetupPpntTermEventThread thread = new SetupPpntTermEventThread(this, reqMessage);
            thread.start();

            if (MHH.isDebug()) {
                MHH.debug("ピンポイント端末設定表示画面端末グループ名称取得処理要求電文" + reqMessage.toString());
            }
        }
    }

    /**
     * <p>[概 要] ビル検索画面からビル情報を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param retListData ビル検索で取得したデータ
     */
    private void getBillSearchInfomation(List retListData) {
        // テーブルからデータソースを取得
        // CWK2-0279SI4 修正開始
//        BaseTableDataModel tableDataModel = (BaseTableDataModel) termTable.getDataSource();
        // IV-V1-2-1 変更行
        //BaseTableDataModel tableDataModel = (BaseTableDataModel) getVisibleTable().getDataSource();
        BaseTableDataModel tableDataModel = getVisibleTable().getBaseTableDataModel();
        // CWk2-0279SI4 修正開始

        // 取得したビル検索情報分以下の処理を繰り返す
        for (int datacnt = 0; datacnt < retListData.size(); datacnt++) {
            // ビル検索で取得した情報と、テーブルの情報の重複を判断するフラグ
            boolean repeatFlg = false;
            SetupPpntTermBO bo = new SetupPpntTermBO();
            // データを１件取得
            List retDetailData = (List)retListData.get(datacnt);

            //現在表示されているテーブルデータ分、処理を繰り返す
            // IV-V1-2-1 変更行
            //for (int tblDatacnt = 1; tblDatacnt < tableDataModel.getNumRows(); tblDatacnt++) {
            for (int tblDatacnt = 0; tblDatacnt < tableDataModel.getNumRows(); tblDatacnt++) {
                // データを１件取得
                IBaseTableRow cntRow = tableDataModel.getTableRow(tblDatacnt);

                //ビル検索した情報が、現在表示されているテーブルデータに存在しない場合、テーブルに追加する
                if (((String)retDetailData.get(SetupPpntTermBO.B_BILL_ID_POSITION)).
                        equals(cntRow.getValueAt(BILL_ID_POSITION))) {
                    repeatFlg = true;
                }
            }

            // ビル検索で取得した情報と、テーブルの情報に重複がない場合
            if (!repeatFlg) {
                bo.setTermGId(((Long)retDetailData.get(SetupPpntTermBO.B_TERM_GROUP_ID_POSITION)).longValue());
                bo.setTermGNm((String)retDetailData.get(SetupPpntTermBO.B_TERM_GROUP_NAME_POSITION));
                bo.setBlockCd(((Integer)retDetailData.get(SetupPpntTermBO.B_BLK_CD_POSITION)).intValue());
                bo.setBlockName((String)retDetailData.get(SetupPpntTermBO.B_BLK_NAME_POSITION));
                bo.setPrefCd(((Integer)retDetailData.get(SetupPpntTermBO.B_PREF_CD_POSITION)).intValue());
                bo.setPrefName((String)retDetailData.get(SetupPpntTermBO.B_PREF_NAME_POSITION));
                bo.setScCd(((Integer)retDetailData.get(SetupPpntTermBO.B_SC_CD_POSITION)).intValue());
                bo.setScName((String)retDetailData.get(SetupPpntTermBO.B_SC_NAME_POSITION));
                bo.setBillId((String)retDetailData.get(SetupPpntTermBO.B_BILL_ID_POSITION));
                bo.setBillName((String)retDetailData.get(SetupPpntTermBO.B_BILL_NAME_POSITION));
                bo.setBillRankName((String)retDetailData.get(SetupPpntTermBO.B_BILL_RANK_NAME_PISITION));

                //エリアテーブルに行を追加する(赤色表示)
                //CWK2-0279SI4 修正開始
//                termTable.compareAdditionTableRowGroup(makeBillData(bo, 2));
                getVisibleTable().compareAdditionTableRowGroup(makeBillData(bo, 2));
                //CWK2-0279SI4 修正修了
            }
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
//        BilSrchCL frame = new BilSrchCL(this);
        blSrchCL = new BilSrchCL(this);
        // CWK2-0127MA 修正終了
        BilSrchCP parameters = new BilSrchCP();

        //選択数判別フラグを設定
        parameters.setChoiceSelectedFlg(BilSrchCP.SELECTION_MODE_MULTI);
        //業拡判断フラグを設定
        parameters.setGyokakuFlg(BilSrchCP.GYOKAKU_MODE_ON);
        //東西OPC判別フラグ
        ClientCommonInfo cInfo = ClientCommonInfo.getInstance();
        if (cInfo.getEastOpcSvreFlag() == GekijinFlgConstants.SEVERE_OPERATION
            || cInfo.getWestOpcSvreFlag() == GekijinFlgConstants.SEVERE_OPERATION) {
            //通常運用以外のステータスの場合
            parameters.setWeOpcFlg(0);
        } else if (Integer.parseInt(cInfo.getConnOpcKbn()) == OpsSbtCdConstants.EAST) {
            //接続先種別が東OPCの場合
            parameters.setWeOpcFlg(1);
        } else if (Integer.parseInt(cInfo.getConnOpcKbn()) == OpsSbtCdConstants.WEST) {
            //接続先種別が西OPCの場合
            parameters.setWeOpcFlg(2);
        } else {
            //不正データ
            if (MHH.isDebug()) {
                MHH.debug("東西OPC判別フラグ取得ができません");
            }
            return;
        }
        // CWK2-0127MA 修正開始
//        frame.setVisible(true);
//        frame.receiveParentParameter(parameters);
//        frame.displayBilSrch();
        blSrchCL.setVisible(true);
        blSrchCL.receiveParentParameter(parameters);
        blSrchCL.displayBilSrch();
        // CWK2-0127MA 修正終了

        //CWK2-0045SI4 修正開始
        //配信接続要求機能にビル検索画面オブジェクトを登録
        // CWK2-0127MA 修正開始
//        PublishingConnect.getInstance().addDispMonitorSttnMonitorTermChildCL(frame);
        PublishingConnect.getInstance().addDispMonitorSttnMonitorTermChildCL(blSrchCL);
        // CWK2-0127MA 修正終了
        //ビル検索画面生成有無フラグを立てる。
        isExistsFlg = true;
        //CWK2-0045SI4 修正終了
    }

    /**
     *
     * <p>[概 要] 端末状態テキストフィールドに値を設定します。</p>
     * <p>[詳 細] 端末状態が異常、停止中時にはビル検索ボタンを非活性にします。</p>
     * <p>[備 考] 特にありません。</p>
     * @param bo ビジネスオブジェクト
     */
    private void setTermNameTextField(SetupPpntTermBO bo) {

        selectedTermPosNm = bo.getSelectedTermPosNm();
        selectedTermPosCd = bo.getSelectedTermPosCd();
        //CWK2-0279SI4 修正開始
//        SwingUtilities.invokeLater(new Runnable() {
//            public void run() {
//                //端末状態テキストフィールドに名称をセット
//                termNameTextField.setText(selectedTermPosNm);
//                //端末状態が異常、停止中の場合
//                if (TermPosCdConstants.TROUBLE == selectedTermPosCd
//                        || TermPosCdConstants.SUSPENSION == selectedTermPosCd) {
//                    // ビル検索ボタンを非活性に設定
//                    bilSeachButton.setEnabled(false);
//                } else {
//                    // ビル検索ボタンを活性に設定
//                    bilSeachButton.setEnabled(true);
//                }
//            }
//        });
        try {
            SwingUtilities.invokeAndWait(new Runnable() {
                public void run() {
                    //端末状態テキストフィールドに名称をセット
                    termNameTextField.setText(selectedTermPosNm);
                    //端末状態が異常、停止中の場合
                    if (TermPosCdConstants.TROUBLE == selectedTermPosCd
                            || TermPosCdConstants.SUSPENSION == selectedTermPosCd) {
                        // ビル検索ボタンを非活性に設定
                        bilSeachButton.setEnabled(false);
                    } else {
                        // ビル検索ボタンを活性に設定
                        bilSeachButton.setEnabled(true);
                    }
                }
            });
        } catch (InterruptedException e) {

        } catch (InvocationTargetException e) {

        }
        //CWK2-0279SI4 修正修了
    }

    /**
     * <p>[概 要] 画面間パラメータを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newParam パラメータ
     */
    public void setParameter(TermManageCP newParam) {
        if (parentFrame == null) {
            parentFrame = newParam.getFrame();

            // 配信接続要求機能に画面オブジェクトを登録
            PublishingConnect.getInstance().addDispMonitorSttnMonitorTermChildCL(this);
        }
        // CWK2-0279SI4 修正開始
//        param = newParam;
        // CWK2-0279SI4 修正修了
    }

    /**
     * <p>[概 要] ダイアログのボタン押下結果を返すメソッドです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param    answer 押下ボタン情報
     */
    public void receiveDialogAnswer(int answer) {
        //CWK2-0030FC 修正開始
        //ウィンドウが初期表示かつウィンドウクローズ判定フラグがtrueの場合、ウィンドウを強制クローズする。
        if (nowFirstOpen && isWindowClose) {
            closeActionPerformed();
        }
        //CWK2-0030FC 修正終了

        //「はい」ボタン押下時
        if (answer == DialogConstants.YES_OPTION) {
            //ピンポイント設定登録処理を実行
            entrySetupPpntData();
        //「OK」ボタン押下処理
        } else if (answer == DialogConstants.BUTTON_KIND_OK) {
            return;
        // 上記以外の場合は何も行わない
        } else {
            return;
        }
    }

    /**
     * <p>[概 要] 自画面を最前面に移動します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0045SI4対応により追加。</p>
     */
    public void toFront() {
        super.toFront();

        if (isExistsFlg) {
            //一度ビル検索画面を生成していた場合、配信接続要求機能から削除する。
            PublishingConnect.getInstance().removeDispMonitorSttnMonitorTermChildCL();
            //ビル検索画面生成有無フラグを倒す。
            isExistsFlg = false;
        }
    }

    /**
     * <p>[概 要] ポップアップを生成するクラスです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
     *            使用するためには外部での同期が必要になります。</p>
     * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
     * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
     * <p>$Revision: 1.1.1.1 $  </p>
     * @author 後藤 正樹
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

            // II-V1-4 変更行
            // if (event.getButton() == MouseEvent.BUTTON3) {
            if (event.getModifiers() == MouseEvent.BUTTON3_MASK) {
                // 右クリックされたとき

                // ポップアップメニューをテーブル上に表示
                // CWK2-0279SI4 修正開始
//                popupMenu.show(termTable, event.getX(), event.getY());
                // IV-V1-2-1 追加開始
                selectedRow = getVisibleTable().rowAtPoint(event.getPoint());
                getVisibleTable().setRowSelectionInterval(selectedRow, selectedRow);
                getVisibleTable().requestFocus();
                // IV-V1-2-1 追加終了
                
              
                popupMenu.show(getVisibleTable(), event.getX(), event.getY());
                // CWK2-0279SI4 修正修了
            }
        }
    }

    /**
     * <p>[概 要] テーブルのマウスリスナークラスです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] IV-V1-2-1 変更</p>
     * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
     *            使用するためには外部での同期が必要になります。</p>
     * <p>[環 境] JDK 21.0.8, Raspberry 1.4.1</p>
     * <p>Copyright(c) 2005,2027 NTT Anode Energy Corporation. All rights reserved.</p>
     * <p>$Revision: 1.1.1.1 $  </p>
     * @author 後藤 正樹
     * @author 2026/02/24 彭 淮靖 IV-V1-2-1 変更
     */
    private final class BillSetUpTableMouseListener extends MouseAdapter {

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
            // CWK2-0279SI4 修正開始
//            JCCellPosition cp = termTable.XYToCell(event.getX(), event.getY());
            // IV-V1-2-1 削除行
            //JCCellPosition cp = getVisibleTable().XYToCell(event.getX(), event.getY());
            // CWK2-0279SI4 修正終了
            // IV-V1-2-1 変更開始
            //int cpRow = cp.row;
            //int cpColumn = cp.column;
            Point pt = event.getPoint();
            int cpRow = getVisibleTable().rowAtPoint(pt);
            int cpColumn = getVisibleTable().columnAtPoint(pt);
            // IV-V1-2-1 変更終了
            if (-999 == cpRow || cpColumn == -999) {
                // 全行、及び全列のときは何もしない
                return;
            }
            // テーブルからデータソースを取得
            // CWK2-0279SI4 修正開始
//            BaseTableDataModel tableDataModel = (BaseTableDataModel) termTable.getDataSource();
            // IV-V1-2-1 変更行
            //BaseTableDataModel tableDataModel = (BaseTableDataModel) getVisibleTable().getDataSource();
            BaseTableDataModel tableDataModel = getVisibleTable().getBaseTableDataModel();
            // CWK2-0279SI4 修正修了

            // マウスで選択された行を取得
            IBaseTableRow tableRow = tableDataModel.getTableRow(cpRow);

            // 行が所属する行グループを取得
            IBaseTableRowGroup group = tableRow.getTableRowGroup();
            // IV-V1-2-1 追加行
            getVisibleTable().setSelection(group);

            if (group != null && group instanceof PopupTableRowGroup) {

                if (group.getTableRow(0).getValueAt(0) != null) {
                    PopupTableRowGroup group2 = (PopupTableRowGroup) group;
                    // 行グループにマウスでクリックされたことを通知
                    group2.mouseClicked(event);
                }
            }
        }
    }

    /**
     * <p>[概 要] コンパレータインナクラスです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
     *            使用するためには外部での同期が必要になります。</p>
     * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
     * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
     * <p>$Revision: 1.1.1.1 $  </p>
     * @author 後藤 正樹
     */
    private final class DataCompare implements Comparator {

        /**
         * <p>[概 要] 比較対象行の減算結果を数値で返します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @param     o1  比較対象の行
         * @param     o2  追加行
         * @return 減算結果
         */
        public int compare(Object o1, Object o2) {
            //端末グループIDを比較
            long comp1l = ((Long)((BaseTableRowGroup)o1).getTableRow(0).getValueAt(TERM_GROUP_ID_POSITION)).longValue();
            long comp2l = ((Long)((BaseTableRowGroup)o2).getTableRow(0).getValueAt(TERM_GROUP_ID_POSITION)).longValue();

            // 比較結果を返す
            if (comp1l > comp2l) {
                return 1;
            } else if (comp1l < comp2l) {
                return -1;
            }

            //端末グループIDが同じときはブロック支店CDで比較
            int comp1 = ((Integer)((BaseTableRowGroup)o1).getTableRow(0).getValueAt(BLK_CD_POSITION)).intValue();
            int comp2 = ((Integer)((BaseTableRowGroup)o2).getTableRow(0).getValueAt(BLK_CD_POSITION)).intValue();
            int result = comp1 - comp2;
            if (result != 0) {
                // 比較結果を返す
                return result;
            }

            //ブロック支店が同じときは県域支店のコードで比較
            comp1 = ((Integer)((BaseTableRowGroup)o1).getTableRow(0).getValueAt(PREF_CD_POSITION)).intValue();
            comp2 = ((Integer)((BaseTableRowGroup)o2).getTableRow(0).getValueAt(PREF_CD_POSITION)).intValue();
            result = comp1 - comp2;
            if (result != 0) {
                // 比較結果を返す
                return result;
            }

            //県域支店が同じときはサービスエリアのコードで比較
            comp1 = ((Integer)((BaseTableRowGroup)o1).getTableRow(0).getValueAt(SC_CD_POSITION)).intValue();
            comp2 = ((Integer)((BaseTableRowGroup)o2).getTableRow(0).getValueAt(SC_CD_POSITION)).intValue();
            result = comp1 - comp2;
            if (result != 0) {
                // 比較結果を返す
                return result;
            }

            //サービスエリアが同じときはビルIDで比較
            String strComp1 = ((BaseTableRowGroup)o1).getTableRow(0).getValueAt(BILL_ID_POSITION).toString();
            String strComp2 = ((BaseTableRowGroup)o2).getTableRow(0).getValueAt(BILL_ID_POSITION).toString();
            result = strComp1.compareTo(strComp2);

            return result;
        }
    }
}

/*
 * $Log: SetupPpntTermCL.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */

