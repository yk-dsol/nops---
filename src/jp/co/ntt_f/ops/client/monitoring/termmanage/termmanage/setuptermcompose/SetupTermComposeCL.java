package jp.co.ntt_f.ops.client.monitoring.termmanage.termmanage.setuptermcompose;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
//IV-V1-2-1 追加開始
import java.awt.Point;
import java.awt.Color;
//IV-V1-2-1 追加終了
//CWK2-0278SI4 追加開始
import java.lang.reflect.InvocationTargetException;
//CWK2-0278SI4 追加終了
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

import javax.swing.ButtonGroup;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.SwingUtilities;
//IV-V1-2-1 追加開始
import javax.swing.JScrollPane;
import javax.swing.JViewport;
import javax.swing.SwingConstants;
import javax.swing.border.BevelBorder;
import javax.swing.border.LineBorder;
//IV-V1-2-1 追加終了

import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.client.base.gui.adapter.CloseButtonActionAdapter;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseButton;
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
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseRadioButton;
//IV-V1-2-1 追加行
import jp.co.ntt_f.ops.client.base.util.GraphicsUtil;
//IV-V1-2-1 変更開始
//import jp.co.ntt_f.ops.client.base.gui.widgets.BaseTable;
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.BaseTable;
//import jp.co.ntt_f.ops.client.base.gui.widgets.BaseTableCellInfo;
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
//IV-V1-2-1 追加開始
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.MyBevelBorder;
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.BaseTableRadioButtonRenderer;
//IV-V1-2-1 追加終了
import jp.co.ntt_f.ops.client.base.util.ClientUtil;
import jp.co.ntt_f.ops.client.base.util.FontFactory;
import jp.co.ntt_f.ops.client.common.constants.BaseColorConstants;
import jp.co.ntt_f.ops.client.common.constants.DialogConstants;
import jp.co.ntt_f.ops.client.monitoring.base.AbstractMonitoringFrame;
import jp.co.ntt_f.ops.client.monitoring.common.termmanage.cp.TermManageCP;
import jp.co.ntt_f.ops.client.monitoring.common.termmanage.gui.widgets.TermManageTextField;
import jp.co.ntt_f.ops.client.monitoring.termmanage.alarmpublishing.publishingconnect.PublishingConnect;
import jp.co.ntt_f.ops.client.monitoring.termmanage.termmanage.setuptermgroup.SetupTermGroupCL;
import jp.co.ntt_f.ops.common.constants.ProcessResultConstants;
import jp.co.ntt_f.ops.message.cs.termmanage.termmanage.setuptermcompose.SetupTermComposeBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
//IV-V1-2-1 削除開始
//import com.klg.jclass.table.JCCellBorder;
//import com.klg.jclass.table.JCCellPosition;
//import com.klg.jclass.table.JCCellRange;
//import com.klg.jclass.table.JCTableEnum;
//IV-V1-2-1 削除終了

/**
 * <p>[概 要] 端末構成設定機能の端末管理画面クラスです。</p>
 * <p>[詳 細] 常駐パスの同期処理を行っています。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] JDK 21.0.8, Raspberry 1.4.1</p>
 * <p>[履 歴] 2006/03/23 CWK2-0033SP 対応。
 *            2006/04/25 CWK2-0130FC 対応。
 *            2006/05/16 CWK2-0278SI4 対応。
 *            2006/09/16 CWK2-0155MA 対応。
 *            2012/03/29 II-V1-4 変更。
 *            2026/03/02 IV-V1-2-1 変更。</p>
 * <p>Copyright(c) 2005,2027 NTT Anode Energy Corporation. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 木下 章子
 * @author 2006/03/23 瀧宮 善正 CWK2-0033SP バグ修正
 * @author 2006/04/25 上間 祐芳 CWK2-0130FC 初期情報取得失敗時画面を強制クローズ
 * @author 2006/05/16 瀧宮 善正 CWK2-0278SI4 ダブルバッファ対応
 * @author 2006/09/16 重井 真   CWK2-0155MA 故障対応
 * @author 2012/03/29 尹 喜眞 II-V1-4 変更
 * @author 2026/03/02 彭 淮靖 IV-V1-2-1 変更
 */
public final class SetupTermComposeCL extends AbstractMonitoringFrame {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SetupTermComposeCL.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * 機能ID SetupTermCompose です。
     */
    public static final String FUNCTION_ID = "AB020800";

    /**
     * 電文IDです。
     */
    public static final String MESSAGE_ID = "AB0008";

    /**
     * 画面名称です。
     */
    public static final String FUNCTION_NAME = "端末構成設定";

    //CWK2-0278SI4 削除開始
//    /**
//     * 端末グループ名称重複のメッセージ ID です。
//     */
//    private static final String EMPTY_TERM_GROUP_NAME_ID = "CZ00110";
    //CWK2-0278SI4 削除終了

    /**
     * テーブルカラムヘッダのデータです。
     */
    // IV-V1-2-1 変更開始
    // private static final String[][] TABLE_COLUMN_HEDAER = {{"端末名", "故障", "停電", "通信\n異常", ""}, {"", "", "", "", ""}};
    private static final String[][] TABLE_COLUMN_HEDAER = {{"端末名", "故障", "停電", "通信", ""}, {"", "", "", "異常", ""}};
    // IV-V1-2-1 変更終了
    /**
     * テーブルカラムヘッダグループの列数です。
     */
    private static final int TABLE_COLUMN_SIZE = TABLE_COLUMN_HEDAER[0].length;
    
    // IV-V1-2-1 追加開始
    /**
     * 行グループにマウスでクリックされた行グループの位置です。
     */
    private static int selectedRow = -1;
    // IV-V1-2-1 追加終了

    //CWK2-0278SI4 削除開始
//    /**
//     * 端末管理IDの添字定数です。
//     */
//    private static final int TERM_MANAGE_ID_POSITION = 4;
//
//    /**
//     * 固定ヘッダーカラム数です。
//     */
//    private static final int FIX_HEADER_COLUMN_SIZE = 4;
//
//    /**
//     * テーブル詳細行の表示行数です。
//     */
//    private static final int DISPLAY_ROW_SIZE = 4;
//
//    /**
//     * テーブル詳細行の表示行数です。
//     */
//    private static final int TABLE_ROW_HEIGHT = 20;
//
//    /**
//     * 接続の取得に失敗した場合に出力する異常ログのメッセージ ID です。
//     */
//    private static final String CONNECTION_ERROR = "LZ00112";
//
//    /**
//     * 接続の取得に失敗した場合に出力する異常ログのメッセージ ID です。
//     */
//    private static final String CONNECTION_TIMEOUT_ERROR = "LZ00103";
    //CWK2-0278SI4 削除終了

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(SetupTermComposeCL.class);

    /**
     * メインパネルです。
     */
    private BasePanel mainPanel = null;

    /**
     * 端末グループラベルです。
     */
    private BaseLabel termGroupLabel = null;

    /**
     * 端末グループテキストフィールドです。
     */
    private TermManageTextField termGroupTextField = null;

    /**
     * 端末ラベルです。
     */
    private BaseLabel termLabel = null;

    /**
     * 端末コンボボックスです。
     */
    private BaseComboBox termComboBox = null;

    /**
     * 端末追加ボタンです。
     */
    private BaseButton addTermButton = null;

    /**
     * バッファテーブルです。
     */
    private BaseTable bufferTable = null;

    /**
     * 端末構成一覧テーブルです。
     */
    private BaseTable termTable = null;

    // IV-V1-2-1 追加開始
    /**
     * ヘッダーテーブルです。
     */
    private BaseTable HeaderTable = null;
    // IV-V1-2-1 追加終了
    
    /**
     * 故障ラジオボタングループです。
     */
    private ButtonGroup troubleGroup = null;

    /**
     * 停電ラジオボタングループです。
     */
    private ButtonGroup powerfailGroup = null;

    /**
     * 通信異常ラジオボタングループです。
     */
    private ButtonGroup commErrorGroup = null;   
   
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
     * 列データ格納配列です。
     */
    private List col = null;

    //CWK2-0278SI4 削除開始
//    /**
//     * 行データ格納配列です。
//     */
//    private List row = null;
    //CWK2-0278SI4 削除終了

    /**
     * 端末コンボボックス列データ格納配列です。
     */
    private List termComboboxCol = null;

    //CWK2-0278SI4 削除開始
//    /**
//     * 端末コンボボックス行データ格納配列です。
//     */
//    private List termComboboxRow = null;
    //CWK2-0278SI4 削除終了

    /**
     * 画面間パラメータ取得です。
     */
    private TermManageCP param = null;

    //CWK2-0278SI4 削除開始
//    /**
//     * レスポンス用ビジネスオブジェクトです。
//     */
//    private boolean initInfoGetFlag = true;
    //CWK2-0278SI4 削除終了

    /**
     * ダイアログボックスです。
     */
    private BaseDialog dialog = null;

    /**
     * 削除時にキーとなる端末管理IDです。
     */
    private String keyTermManageId = null;

    /**
     * リクエスト用ビジネスオブジェクトです。
     */
    private SetupTermComposeBO reqMessage = null;

    /**
     * 自画面の親フレームです。
     */
    private AbstractMonitoringFrame parentFrame = null;

    /**
     * 追加端末を保持するリストです。
     */
    private List addTermList = new ArrayList();

    /**
     * 削除端末を保持するリストです。
     */
    private List deleteTermList = new ArrayList();

    //CWK2-0130FC 修正開始
    /**
     * 初回表示時判定フラグ（executeInfoDispが最初によばれる時にfalseにする）
     */
    private boolean nowFirstOpen = true;

    /**
     * ウィンドウクローズ判定フラグ
     */
    private boolean isWindowClose = false;
    //CWK2-0130FC 修正終了
    
    // IV-V1-2-1 追加開始
    /**
     * テーブルのスクロールペインです。
     */
    private JScrollPane sPane = null;
    
    /**
     * テーブルカラムヘッダーのサイズです。
     */
    private static final int[] TABLE_COLUMN_WIDTH = {165, 40, 40, 40};
    
    /**
     * テーブルの行のサイズです。
     */
    private static final int TABLE_HEADER_ROW_HEIGHT = 21;
    // IV-V1-2-1 追加終了

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public SetupTermComposeCL() {
        super(true);
        initialize();
    }

    /**
     * <p>[概 要] 初期処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void initialize() {
        //機能IDを設定する
        this.setFunctionId(FUNCTION_ID);

        this.setTitle("端末構成設定");
        // IV-V1-2-1 変更行
        //this.setBounds(ClientUtil.getKeepRectangle(FUNCTION_ID, 328, 258));
        this.setBounds(ClientUtil.getKeepRectangle(FUNCTION_ID, 328 + GraphicsUtil.WINDOW_MARGIN_RIGHT + GraphicsUtil.WINDOW_MARGIN_LEFT, 258 + GraphicsUtil.WINDOW_MARGIN_TOP + GraphicsUtil.WINDOW_MARGIN_BOTTOM));

        this.setContentPane(getMainPanel());
        //フォーカスを設定する。
        this.setFocusTraversalPolicy(addFocus());
    }

    /**
     * <p>[概 要] フォーカスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return フォーカストラバーサルポリシー
     */
    private BaseFocusTraversalPolicy addFocus() {
        // フォーカストラヴァーサルポリシーを生成
        BaseFocusTraversalPolicy order = new BaseFocusTraversalPolicy();
        // 「端末グループ名称テキストフィールド」をフォーカスオーダー次に設定
        order.addOrderComponent(termGroupTextField);
        // 「端末コンボボックス」をフォーカスオーダー次に設定
        order.addOrderComponent(termComboBox);
        // 「端末追加ボタン」をフォーカスオーダー次に設定
        order.addOrderComponent(addTermButton);
        // 「登録ボタン」をフォーカスオーダー次に設定
        order.addOrderComponent(entryButton);
        // 「閉じるボタン」をフォーカスオーダー次に設定
        order.addOrderComponent(closeButton);
        // フォーカストラヴァーサルポリシーをフレームに設定
        return order;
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
            mainPanel.add(getTermGroupLabel(), null);
            mainPanel.add(getTermGroupTextField(), null);
            mainPanel.add(getTermLabel(), null);
            mainPanel.add(getTermComboBox(), null);
            mainPanel.add(getAddTermButton(), null);
            mainPanel.add(getEntryButton(), null);
            mainPanel.add(getCloseButton(), null);
            
            // IV-V1-2-1 追加開始
            troubleGroup = new ButtonGroup();
            powerfailGroup = new ButtonGroup();
            commErrorGroup = new ButtonGroup();
            // IV-V1-2-1 追加終了
                        
            // IV-V1-2-1 削除開始
            //mainPanel.add(getTable(), null);
            //mainPanel.add(getBufferTable(), null);
            // IV-V1-2-1 削除終了
            this.getPopupMenu();
            
            // IV-V1-2-1 追加開始
            // ヘッダーテーブル作成
            HeaderTable = createTable();
             
            // ヘッダーテーブル用のスクロールペインを生成
            JScrollPane sPaneHeader = new JScrollPane(JScrollPane.VERTICAL_SCROLLBAR_NEVER, JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);
            sPaneHeader.setLocation(10, 65);
            sPaneHeader.setSize(300, 42);
            sPaneHeader.setVisible(true);
            sPaneHeader.setViewportView(HeaderTable);
            sPaneHeader.setBorder(new LineBorder(Color.RED, 0));
            // スクロールペインのスクロールバー表示領域の背景色を設定
            sPaneHeader.getViewport().setBackground(BaseColorConstants.BACK_WIDGETS);
            mainPanel.add(sPaneHeader,null);
            // IV-V1-2-1 追加終了
        }
        return mainPanel;
    }

    /**
     * <p>[概 要] 端末グループラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 端末グループラベル
     */
    private BaseLabel getTermGroupLabel() {
        if (termGroupLabel == null) {
            termGroupLabel = new BaseLabel("端末グループ：");
            termGroupLabel.setLocation(10, 5);
            termGroupLabel.setSize(100, 25);
            termGroupLabel.setFont(FontFactory.getDefaultBoldFont());
        }
        return termGroupLabel;
    }

    /**
     * <p>[概 要] 端末グループ名称テキストフィールドを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 端末グループテキストフィールド
     */
    private BaseTextField getTermGroupTextField() {
        if (termGroupTextField == null) {
            termGroupTextField = new TermManageTextField();
            termGroupTextField.setLocation(110, 5);
            termGroupTextField.setSize(190, 25);
            termGroupTextField.setEditable(true);
            termGroupTextField.setLimitLen(30, false);
            termGroupTextField.setValue("");
        }
        return termGroupTextField;
    }

    /**
     * <p>[概 要] 端末ラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 端末ラベル
     */
    private BaseLabel getTermLabel() {
        if (termLabel == null) {
            termLabel = new BaseLabel("端末：");
            termLabel.setLocation(10, 35);
            termLabel.setSize(40, 25);
        }
        return termLabel;
    }

    /**
     * <p>[概 要] 端末コンボボックスに取得した端末情報を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void setTermCombobox() {
        //端末コンボボックス情報が取得できた場合、コンボボックスにセットする。
        if (termComboboxCol != null) {
            //CWK2-0278SI4 修正開始
//            SwingUtilities.invokeLater(new Runnable() {
//
//                public void run() {
//                    SetupTermComposeBO termComboboxBo = new SetupTermComposeBO();
//                    for (int i = 0; i < termComboboxCol.size(); i++) {
//                        //受信電文の詳細行を取得
//                        termComboboxBo = (SetupTermComposeBO)termComboboxCol.get(i);
//                        //コンボボックスアイテムを追加
//                        termComboBox.addBaseComboBoxItem(
//                                 new SortComboBoxItem(termComboboxBo.getTermName()
//                                                     , termComboboxBo.getTermManageId()
//                                                     , termComboboxBo.getTermManageId()));
//                    }
//                }
//            });
            try {
                SwingUtilities.invokeAndWait(new Runnable() {
                    public void run() {
                        SetupTermComposeBO termComboboxBo = new SetupTermComposeBO();
                        for (int i = 0; i < termComboboxCol.size(); i++) {
                            //受信電文の詳細行を取得
                            termComboboxBo = (SetupTermComposeBO)termComboboxCol.get(i);
                            //コンボボックスアイテムを追加
                            termComboBox.addBaseComboBoxItem(
                                     new SortComboBoxItem(termComboboxBo.getTermName()
                                                         , termComboboxBo.getTermManageId()
                                                         , termComboboxBo.getTermManageId()));
                        }
                    }
                });
            } catch (InterruptedException e) {
                // 対応する必要はありません
            } catch (InvocationTargetException e) {
                // 対応する必要はありません
            }
            //CWK2-0278SI4 修正修了

        }
     }

    /**
     * <p>[概 要] 端末コンボボックスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 端末コンボボックス
     */
    private BaseComboBox getTermComboBox() {
        if (termComboBox == null) {
            termComboBox = new BaseComboBox();
            termComboBox.setLocation(47, 35);
            termComboBox.setSize(150, 25);
            termComboBox.setSort(true);

        }
        return termComboBox;
    }

    /**
     * <p>[概 要] 端末追加ボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 端末追加ボタン
     */
    private BaseButton getAddTermButton() {
        if (addTermButton == null) {
            addTermButton = new BaseButton("端末追加");
            addTermButton.setLocation(202, 35);
            addTermButton.addActionListener(new ActionListener() {
               public void actionPerformed(ActionEvent e) {
                   addTermActionPerformed(e);
               }
            });
        }
        return addTermButton;
    }

    /**
     * <p>[概 要] 登録ボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 登録ボタン
     */
    private BaseButton getEntryButton() {
        if (entryButton == null) {
            entryButton = new BaseButton("登  録");
            entryButton.setLocation(10, 196);
            entryButton.addActionListener(new ActionListener() {
               public void actionPerformed(ActionEvent e) {
                   //登録チェックがOKだった場合
                   if (entryCheck()) {
                       dialog = getDialog("CB05007",
                               DialogConstants.MESSAGE_KIND_QUESTION,
                               DialogConstants.BUTTON_KIND_YESNO,
                               null);
                       dialog.showDialog();
                   }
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
        // コンパレータを設定
        bufferTable.setComparator(new DataCompare());
        //マウスリスナの登録
        TermComposeTableMouseListener mouseListener = new TermComposeTableMouseListener();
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
          // コンパレータを設定
          termTable.setComparator(new DataCompare());
          //マウスリスナの登録
          TermComposeTableMouseListener mouseListener = new TermComposeTableMouseListener();
          termTable.addMouseListener(mouseListener);
          // IV-V1-2-1 変更終了
          termTable.setVisible(false);
        }
        return termTable;
    }

    /**
     * <p>[概 要] 端末構成一覧テーブルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 端末構成一覧テーブル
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
        //カラムヘッダ行グループの生成
        BaseTableRowGroup columnHeader = new BaseTableRowGroup(TABLE_COLUMN_SIZE);

        for (int groupLoop = 0; groupLoop < TABLE_COLUMN_HEDAER.length; groupLoop++) {
            //カラムヘッダ行の生成
            BaseTableRow colRow = new BaseTableRow(TABLE_COLUMN_SIZE);
            for (int rowLoop = 0; rowLoop < TABLE_COLUMN_SIZE; rowLoop++) {
                //カラムヘッダセルの値を設定
                colRow.setValueAt(TABLE_COLUMN_HEDAER[groupLoop][rowLoop], rowLoop);
                // IV-V1-2-1 追加行
                // 行の高さを設定
                colRow.setHeight(TABLE_HEADER_ROW_HEIGHT);

                //カラムヘッダ行のセルスタイルの設定
                BaseCellStyle cellStyle = new BaseCellStyle();
                cellStyle.setEditable(false);
                // IV-V1-2-1 変更開始
                // cellStyle.setCellBorder(new JCCellBorder(JCTableEnum.BORDER_OUT));
                if(groupLoop == 0) {
                    cellStyle.setBorder(new MyBevelBorder(BevelBorder.RAISED, true, true, false, true));
                  
                } else {
                    cellStyle.setBorder(new MyBevelBorder(BevelBorder.RAISED, false, true, true, true));
                  
                }
                cellStyle.setBackground(BaseColorConstants.BACK_TABLE_CELL);
                // IV-V1-2-1 変更終了
                // IV-V1-2-1 削除開始
                // cellStyle.setHorizontalAlignment(JLabel.CENTER);
                // cellStyle.setVerticalAlignment(JLabel.CENTER);
                // IV-V1-2-1 削除終了
                // IV-V1-2-1 追加開始
                // セルスタイルに背景色を設定
                cellStyle.setBackground(new Color(205, 205, 205));
                // セルスタイルに水平表示位置を設定
                cellStyle.setHorizontalAlignment(SwingConstants.CENTER);
                // セルスタイルに垂直表示位置を設定
                cellStyle.setVerticalAlignment(SwingConstants.CENTER);
                // IV-V1-2-1 追加終了
                colRow.setCellStyleAt(cellStyle, rowLoop);
            }
            //カラムヘッダ行グループに追加する
            columnHeader.addTableRow(colRow);
        }
        // IV-V1-2-1 削除開始
        //列幅
        // int[] columnWidth = {165, 40, 40, 40, 0 };
        // //テーブルへヘッダ行の設定
        // table.setColumnHeader(columnHeader, columnWidth);
        //
        // //テーブルの設定
        // table.setEnabled(true);
        // table.setLocation(10, 65);
        // table.setSize(330, 126);

        // //垂直スクロールバーを必要なときに設定
        // table.setVertSBDisplay(JCTableEnum.SCROLLBAR_AS_NEEDED);
        //
        // //テーブルヘッダの高さを設定
        // table.setPixelHeight(JCTableEnum.ALL, 21);
        // //カラムヘッダのスパン(マージ)を設定
        // table.addSpannedRange(new JCCellRange(0, 0, 1, 0));
        // table.addSpannedRange(new JCCellRange(0, 1, 1, 1));
        // table.addSpannedRange(new JCCellRange(0, 2, 1, 2));
        // table.addSpannedRange(new JCCellRange(0, 3, 1, 3));
        // IV-V1-2-1 削除終了

        //ラジオボタングループの生成
        troubleGroup = new ButtonGroup();
        powerfailGroup = new ButtonGroup();
        commErrorGroup = new ButtonGroup();

        //コンパレータを設定
        table.setComparator(new DataCompare());
        
        // IV-V1-2-1 追加行
        table.setColumnHeader(columnHeader);
        
        // IV-V1-2-1　削除開始
        //マウスリスナの登録
        //TermComposeTableMouseListener mouseListener = new TermComposeTableMouseListener();
        //table.addMouseListener(mouseListener);
        // IV-V1-2-1　削除終了
        return table;
    }

    /**
     * <p>[概 要] 行グループを作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param rowBo 行データ
     * @return 行グループオブジェクト
     */
    private BaseTableRowGroup makeGroup(SetupTermComposeBO rowBo) {
        PopupTableRowGroup detailRowGroup = new PopupTableRowGroup(TABLE_COLUMN_SIZE);
        //グループ行内ループ
            BaseTableRow detailRow = new BaseTableRow(TABLE_COLUMN_SIZE);

            // IV-V1-2-1 追加行
            // ボーダー情報変数を生成
            MyBevelBorder cellBorder = null;
            
            //列ループ
            for (int rowLoop = 0; rowLoop < TABLE_COLUMN_SIZE; rowLoop++) {

                //セルに値を設定する
                switch(rowLoop) {
                    case 0:        //端末名称を設定
                        //端末名称をセルに設定する
                        detailRow.setValueAt(rowBo.getTermName(), rowLoop);
                        break;

                    case 1:        //故障ラジオボタンを設定
                        BaseRadioButton troubleRadio = new BaseRadioButton();
                        if (rowBo.getAlarmKindCdTrbl() == 1) {
                            //値が1ならばラジオボタン選択にする
                            troubleRadio.setSelected(true);
                        }
                        //背景を透明にする
                        troubleRadio.setOpaque(false);
                        //ラジオボタンをセンタリングする
                        troubleRadio.setHorizontalAlignment(JLabel.CENTER);
                        //ラジオボタングループに追加する
                        troubleGroup.add(troubleRadio);
                        //セルにラジオボタンを追加する
                        detailRow.setValueAt(troubleRadio, rowLoop);
                        break;
                        
                    case 2:        //停電ラジオボタンを設定
                        BaseRadioButton powerfailRadio = new BaseRadioButton();
                        if (rowBo.getAlarmKindCdPowerfail() == 1) {
                            //値が1ならばラジオボタンを選択する
                            powerfailRadio.setSelected(true);
                        }
                        //背景を透明にする
                        powerfailRadio.setOpaque(false);
                        //ラジオボタングループに追加する
                        powerfailRadio.setHorizontalAlignment(JLabel.CENTER);
                        powerfailGroup.add(powerfailRadio);
                        //セルにラジオボタンを追加する
                        detailRow.setValueAt(powerfailRadio, rowLoop);
                        break;

                    case 3:        //通信異常ラジオボタンを設定
                        BaseRadioButton commErrorRadio = new BaseRadioButton();
                        if (rowBo.getAlarmKindCdCommTrbl() == 1) {
                            //値が1ならばラジオボタンを選択する
                            commErrorRadio.setSelected(true);
                        }
                        //背景を透明にする
                        commErrorRadio.setOpaque(false);
                        //ラジオボタンをセンタリングする
                        commErrorRadio.setHorizontalAlignment(JLabel.CENTER);
                        //ラジオボタングループに追加する
                        commErrorGroup.add(commErrorRadio);
                        //セルにラジオボタンを追加する
                        detailRow.setValueAt(commErrorRadio, rowLoop);
                        break;

                    default:
                        //端末管理IDを設定する
                        detailRow.setValueAt(rowBo.getTermManageId(), rowLoop);
                }

                //セルスタイルの設定
                BaseCellStyle cellStyle = new BaseCellStyle();                       //セルスタイルの生成()
                cellStyle.setEditable(false);                                        //セル編集可否設定()
                // IV-V1-2-1 変更行
                //cellStyle.setCellBorderSides(JCTableEnum.BORDERSIDE_ALL);            //セルボーダー設定
                cellBorder = new MyBevelBorder(BevelBorder.LOWERED, true, true, true, true);
                if (rowLoop == 0) {
                    //端末名称のカラム
                    cellStyle.setHorizontalAlignment(JLabel.LEFT);                    //水平位置設定(左詰)
                }
                cellStyle.setVerticalAlignment(JLabel.CENTER);                        //垂直位置設定(中央)
                cellStyle.setForeground(BaseColorConstants.FORE_WIDGETS);                                 //セル文字色設定(黒)
                
                // IV-V1-2-1 追加開始
                cellStyle.setBorder(cellBorder);                
                cellStyle.setBackground(BaseColorConstants.BACK_TABLE_CELL);
                // IV-V1-2-1 追加終了
                
                //行にスタイルを設定
                detailRow.setCellStyleAt(cellStyle, rowLoop);
            }
            //行グループに行を設定
            detailRowGroup.addTableRow(detailRow);
            // IV-V1-2-1 追加行
            // 行の高さを設定
            detailRow.setHeight(TABLE_HEADER_ROW_HEIGHT);
        return detailRowGroup;
    }

    /**
     * <p>[概 要] テーブル詳細行に取得した端末情報を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void setTermTable() {

        //CWK2-0278SI4 修正開始
//        SwingUtilities.invokeLater(new Runnable() {
//
//            public void run() {
//                //詳細行を設定する
//                getBufferTable().setVisible(true);
//                getTable().setVisible(false);
//            }
//        });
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
        //CWK2-0278SI4 修正終了

        BaseTableRowGroup[] tableRow = new BaseTableRowGroup[col.size()];

        if (col != null) {
            for (int i = 0; i < col.size(); i++) {
                tableRow[i] = makeGroup((SetupTermComposeBO)(col.get(i)));
            }
        }
        // テーブルに追加。
        // CWK2-0278SI4 修正開始
//        getTable().addTableRowGroups(tableRow);

//        SwingUtilities.invokeLater(new Runnable() {
//
//            public void run() {
//                //詳細行を設定する
//                getTable().setVisible(true);
//                getBufferTable().setVisible(false);
//            }
//        });
        notVisibleTable.addTableRowGroups(tableRow);
        // IV-V1-2-1 追加開始
        // テーブルのラジオボタンのカラムレンダラー設定, 故障:getColumn(1); 停電:getColumn(2); 通信異常:getColumn(3)
        notVisibleTable.getColumnModel().getColumn(1).setCellRenderer(new BaseTableRadioButtonRenderer(notVisibleTable));
        notVisibleTable.getColumnModel().getColumn(2).setCellRenderer(new BaseTableRadioButtonRenderer(notVisibleTable));
        notVisibleTable.getColumnModel().getColumn(3).setCellRenderer(new BaseTableRadioButtonRenderer(notVisibleTable));
        // IV-V1-2-1 追加終了
        try {
            //AWTイベントディスパッチで非同期に実行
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
        //CWK2-0278SI4 修正終了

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
            closeButton.setLocation(202, 196);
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
        SetupTermGroupCL cl = (SetupTermGroupCL)param.getFrame();
        cl.getInitInfomation();
        //親画面を活性化します。
        parentFrame.setEnabled(true);
        PublishingConnect.getInstance().removeDispMonitorSttnMonitorTermChildCL();

        //CWK2-0033SP 修正開始
        param.setFrame(null);
        //CWK2-0033SP 修正終了

        dispose();
    }

    /**
     * <p>[概 要] 現在端末構成設定機能の画面に表示されているテーブルを返します。</p>
     * <p>[詳 細] ダブルバッファリングされたテーブルのうち、このメソッドが呼び出された
     *            時点で端末構成設定機能の画面に表示されているテーブルを返します。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0278SI4 対応により追加。</p>
     * @return 端末構成設定機能の画面に表示されているテーブル
     */
    private BaseTable getVisibleTable() {

        // 端末構成設定テーブルが表示されている場合
        if (getTable().isVisible()) {
            // テーブルを返す。
            return getTable();
        } else {
            // バッファテーブルを返す。
            return getBufferTable();
        }
    }

    /**
     * <p>[概 要] 初期情報取得処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public void getInitInfomation() {

        //メッセージを生成
        reqMessage = new SetupTermComposeBO();
        //処理Idの設定
        reqMessage.setProcessId("init");
        //端末グループIDをセットする。
        reqMessage.setTermGroupId(param.getTermGroupId());
        //監視パターンCDをセットする。
        reqMessage.setMonitorPatternCd(param.getMonitorPtnCd());

        // 初期表示のイベント処理を非同期で行うスレッド
        SetupTermComposeEventThread thread = new SetupTermComposeEventThread(this, reqMessage);
        thread.start();
    }

    /**
     * <p>[概 要] 端末削除可否チェックを行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void existMonitorAlarmDiv() {
        //メッセージを生成
        reqMessage = new SetupTermComposeBO();
        //処理IDのセット
        reqMessage.setProcessId("chkDel");
        //端末管理IDのセット
        reqMessage.setTermManageId(keyTermManageId);
        //端末グループ名称をセット
        reqMessage.setTermGroupName(termGroupTextField.getText());

        // 登録ボタンのイベント処理を非同期で行うスレッド
        SetupTermComposeEventThread thread = new SetupTermComposeEventThread(this, reqMessage);
        thread.start();
    }

    /**
     * <p>[概 要] 端末グループ情報登録処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void entryActionPerformed() {
        // メッセージを生成
        reqMessage = new SetupTermComposeBO();
        //処理IDを設定する。
        reqMessage.setProcessId("ent");
        //端末グループIDをセット
        reqMessage.setTermGroupId(param.getTermGroupId());
        //端末グループ名称をセット
        reqMessage.setTermGroupName(termGroupTextField.getText());
        //追加端末詳細リストをセット
        reqMessage.setAddTermList(addTermList);
        //削除端末詳細リストをセット
        reqMessage.setDeleteTermList(deleteTermList);
        //監視警報区分詳細リストをセット
        reqMessage.setTermTableDetail(getEntryMonitorAlarmDivDetail());
        //監視パターンCDをセット
        reqMessage.setMonitorPatternCd(param.getMonitorPtnCd());
        // CWK2-0155MA 追加開始
        //監視パターン名称をセット
        reqMessage.setMonitorPatternName(param.getMonitorPtnName());
        // CWK2-0155MA 追加終了

        // 登録ボタンのイベント処理を非同期で行うスレッド
        SetupTermComposeEventThread thread = new SetupTermComposeEventThread(this, reqMessage);
        thread.start();
    }

    /**
     * <p>[概 要] 結果電文の反映処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param resMessage 結果電文
     */
    protected void executeInfoDisp(SetupTermComposeBO resMessage) {
        // IV-V1-2-1 追加開始
        if(sPane == null) {
            // スクロールバーの表示設定を垂直は必要になったら表示、水平も必要になったら表示に設定して生成
            sPane = new JScrollPane(JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED, JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);
            sPane.setLocation(10, 107);
            sPane.setSize(303, 80);
            sPane.setViewport(new JViewport());
            sPane.getViewport().setBackground(BaseColorConstants.BACK_WIDGETS);
            sPane.setBorder(new LineBorder(Color.BLUE, 0));
            sPane.setVisible(true);
            mainPanel.add(sPane,null); 
            sPane.setViewportView(getBufferTable());
        }      
        // IV-V1-2-1 追加終了
      
        //CWK2-0130FC 修正開始
        //ウィンドウが初期表示の場合のみフラグにfalseを設定する。
        if (nowFirstOpen) {
            nowFirstOpen = false;
        }
        //CWK2-0130FC 修正終了

        //初期情報反映
        if (resMessage.getProcessId().equals("init")) {

            termComboboxCol = new ArrayList();
            //テーブル展開用配列に詳細データを格納
            col = resMessage.getTermTableDetail();
            termComboboxCol = resMessage.getTermComboboxDetail();

            //テーブルの詳細行を設定
            if (param.getTermGroupId() != 0) {  //新規以外の場合
                //初期情報が取得できた場合
                if (resMessage.getProcessResult().equals(ProcessResultConstants.NORMAL)) {
                    setTermTable();
                }
            }

            //コンボボックスの詳細行をセット
            setTermCombobox();

            //CWK2-0278SI4 修正開始
//            SwingUtilities.invokeLater(new Runnable() {
//
//                public void run() {
//                    //CPパラメータ.端末グループIDがセットされている場合、端末グループ名称セット
//                    if (param.getTermGroupId() != 0) {
//                        termGroupTextField.setValue(param.getTermGroupName());
//                    }
//                }
//            });
            try {
                SwingUtilities.invokeAndWait(new Runnable() {
                    public void run() {
                        //CPパラメータ.端末グループがIDがセットされている場合、端末グループ名称セット
                        if (param.getTermGroupId() != 0) {
                            termGroupTextField.setValue(param.getTermGroupName());
                        }
                    }
                });
            } catch (InterruptedException e) {
                // 対応する必要はありません
            } catch (InvocationTargetException e) {
                // 対応する必要はありません
            }
            //CWK2-0278SI4 修正修了

            //端末削除処理
        } else if (resMessage.getProcessId().equals("chkDel")) {
            //削除処理(画面上で端末を削除し、削除用電文フィールドに削除情報を保持)
            deleteActionPerformed();

        //登録情報反映
        } else if (resMessage.getProcessId().equals("ent")) {
            //新規登録された場合、端末グループIDをセットする。
            //(次回登録ボタンが押されたとき、新規登録としないため。)
            if (param.getTermGroupId() == 0) {
                param.setTermGroupId(resMessage.getTermGroupId());
            }
            //追加端末保持リストのクリア
            addTermList.clear();
            //削除端末保持リストのクリア
            deleteTermList.clear();
        }
    }

    /**
     * <p>[概 要] 画面を非活性制御します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    protected void setErrorEnabled() {
        //CWK2-0130FC 修正開始
        isWindowClose = true;  //ウィンドウクローズ判定フラグに閉じる設定する。
        //CWK2-0130FC 修正終了

        entryButton.setEnabled(false);           //登録ボタンを非活性にセット
        addTermButton.setEnabled(false);         //端末追加ボタンを非活性にセット
        termComboBox.setEnabled(false);          //端末コンボボックスを非活性にセット
        termGroupTextField.setEnabled(false);   //端末グループテキストフィールドを非活性にセット

        //選択できない状態にする
        //CWK2-0278SI4 修正開始
//        termTable.setSelectionPolicy(JCTableEnum.SELECT_NONE);
        // IV-V1-2-1 削除行
        // getVisibleTable().setSelectionPolicy(JCTableEnum.SELECT_NONE);
        //CWK2-0278SI4 修正終了
        // テーブルに登録されているMouseListenerを破棄する。
        //CWK2-0278SI4 修正開始
//        MouseListener[] lisner = termTable.getMouseListeners();
        MouseListener[] lisner = getVisibleTable().getMouseListeners();
        //CWK2-0278SI4 修正終了
        int len = lisner.length;
        for (int i = 0; i < len; i++) {
            //CWK2-0278SI4 修正開始
//            termTable.removeMouseListener(lisner[i]);
            getVisibleTable().removeMouseListener(lisner[i]);
            //CWK2-0278SI4 修正終了
        }

        // テーブル内のラジオボタンを非活性にする。
        //CWK2-0278SI4 修正開始
//        BaseTableDataModel tableDataModel = (BaseTableDataModel)termTable.getDataSource();
        // IV-V1-2-1 変更開始
        // BaseTableDataModel tableDataModel = (BaseTableDataModel)getVisibleTable().getDataSource();
        BaseTableDataModel tableDataModel = getVisibleTable().getBaseTableDataModel();
        // IV-V1-2-1 変更終了
        //CWK2-0278SI4 修正終了

        int numRows = tableDataModel.getNumRows();
        // IV-V1-2-1 変更行
        //for (int i = 2; i < numRows; i++) {
        for (int i = 0; i < numRows; i++) {
            IBaseTableRow tableRow = tableDataModel.getTableRow(i);
            IBaseTableRowGroup group = tableRow.getTableRowGroup();
            ((BaseRadioButton)group.getTableRow(0).getValueAt(1)).setEnabled(false);
            ((BaseRadioButton)group.getTableRow(0).getValueAt(2)).setEnabled(false);
            ((BaseRadioButton)group.getTableRow(0).getValueAt(3)).setEnabled(false);

        }

        closeButton.requestFocus();               //閉じるボタンにフォーカスを移す
    }

    /**
     * <p>[概 要] 画面情報をクリアします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    protected void frameClear() {
    }

    /**
     * <p>[概 要] ダイアログを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param dialogMessageId   ダイアログメッセージID
     * @param dialogMessageType ダイアログメッセージタイプ
     * @param dialogMessage     ダイアログメッセージ
     * @param buttonKind        ボタンタイプ
     * @return ダイアログ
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
     * <p>[概 要] ポップアップメニューを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ポップアップメニュー
     */
    private BasePopupMenu getPopupMenu() {
        if (popupMenu == null) {
            BaseMenuItem deleteMenu = new BaseMenuItem();
            deleteMenu.setText("削除");
            deleteMenu.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {
                    //端末削除可否処理を行う。
                    existMonitorAlarmDiv();
                }
            });
            popupMenu = new BasePopupMenu();
            popupMenu.add(deleteMenu);
        }
        return popupMenu;
    }

    /**
     * <p>[概 要] 端末追加ボタン押下処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param e アクションイベント
     */
    private void addTermActionPerformed(ActionEvent e) {

        //コンボボックスで選択されていない場合、処理を終了する
        if (termComboBox.getSelectedCode() == null) {
            return;
        }
        //端末追加用リストに値を保持する
        SetupTermComposeBO addTermListRowBo = new SetupTermComposeBO();
        addTermListRowBo.setTermManageId(termComboBox.getSelectedCode());
        addTermList.add(addTermListRowBo);

        SetupTermComposeBO addRowBo = new SetupTermComposeBO();
        //コンボボックスで選択された端末情報を取得する
        BaseComboBoxItem selectItem = (BaseComboBoxItem)(termComboBox.getSelectedItem());
        //追加端末行配列に端末情報を設定する
        addRowBo.setTermName(selectItem.toString());
        //端末グループIDが新規の場合かつ、追加行が1行目の場合
        if (param.getTermGroupId() == 0 && addTermList.size() == 1) {
            addRowBo.setAlarmKindCdTrbl(1);
            addRowBo.setAlarmKindCdPowerfail(1);
            addRowBo.setAlarmKindCdCommTrbl(1);
        } else {
            addRowBo.setAlarmKindCdTrbl(0);
            addRowBo.setAlarmKindCdPowerfail(0);
            addRowBo.setAlarmKindCdCommTrbl(0);
        }
        addRowBo.setTermManageId(termComboBox.getSelectedCode());
        //行グループを作成してテーブルに追加する
        //CWK2-0278SI4 修正開始
//        getBufferTable().setVisible(true);
//        getTable().setVisible(false);
//        termTable.compareAdditionTableRowGroup(makeGroup(addRowBo));
//        getTable().setVisible(true);
//        getBufferTable().setVisible(false);
        getVisibleTable().compareAdditionTableRowGroup(makeGroup(addRowBo));
        // IV-V1-2-1 追加開始
        // テーブルのラジオボタンのカラムレンダラー設定, 故障:getColumn(1); 停電:getColumn(2); 通信異常:getColumn(3)
        getVisibleTable().getColumnModel().getColumn(1).setCellRenderer(new BaseTableRadioButtonRenderer(getVisibleTable()));
        getVisibleTable().getColumnModel().getColumn(2).setCellRenderer(new BaseTableRadioButtonRenderer(getVisibleTable()));
        getVisibleTable().getColumnModel().getColumn(3).setCellRenderer(new BaseTableRadioButtonRenderer(getVisibleTable()));
        // IV-V1-2-1 追加終了
        //CWK2-0278SI4 修正終了
        //コンボボックスから追加された端末を削除する
        termComboBox.removeBaseComboBoxItem(selectItem);
    }

    /**
     * <p>[概 要] 監視警報区分に登録する詳細リストを作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return   監視警報区分詳細リスト
     */
    private List getEntryMonitorAlarmDivDetail() {
        //変数初期化
        int numRows = 0;
        SetupTermComposeBO bo = null;
        List detailList = new ArrayList();

        // テーブルからデータソースを取得
        // CWK2-0278SI4 修正開始
//        BaseTableDataModel tableDataModel = (BaseTableDataModel) termTable.getDataSource();
        // IV-V1-2-1 変更行
        // BaseTableDataModel tableDataModel = (BaseTableDataModel) getVisibleTable().getDataSource();
        BaseTableDataModel tableDataModel = getVisibleTable().getBaseTableDataModel();
        // CWK2-0278SI4 修正終了
        numRows = tableDataModel.getNumRows();
        // IV-V1-2-1 変更行
        //for (int detailRowNum = 2; detailRowNum <= numRows - 1; detailRowNum++) {
        for (int detailRowNum = 0; detailRowNum <= numRows - 1; detailRowNum++) {
            // 行を取得
            IBaseTableRow tableRow = tableDataModel.getTableRow(detailRowNum);

            // 行が所属する行グループを取得
            IBaseTableRowGroup group = tableRow.getTableRowGroup();

            bo = new SetupTermComposeBO();

            // 行の詳細をBOにセットする
            for (int columnNum = 0; columnNum < TABLE_COLUMN_SIZE; columnNum++) {

                switch(columnNum) {
                case 0:
                    break;
                case 1:        // 故障ラジオボタン選択状態をセット
                    BaseRadioButton troubleRadio = new BaseRadioButton();
                    troubleRadio = (BaseRadioButton)group.getTableRow(0).getValueAt(1);
                    if (troubleRadio.isSelected()) {
                        bo.setAlarmKindCdTrbl(1);
                    } else {
                        bo.setAlarmKindCdTrbl(0);
                    }
                    break;
                case 2:        // 停電ラジオボタン選択状態をセット
                    BaseRadioButton powerfailRadio = new BaseRadioButton();
                    powerfailRadio = (BaseRadioButton)group.getTableRow(0).getValueAt(2);
                    if (powerfailRadio.isSelected()) {
                        bo.setAlarmKindCdPowerfail(1);
                    } else {
                        bo.setAlarmKindCdPowerfail(0);
                    }
                    break;
                case 3:        // 通信異常ラジオボタン選択状態をセット
                    BaseRadioButton commErrorRadio = new BaseRadioButton();
                    commErrorRadio = (BaseRadioButton)group.getTableRow(0).getValueAt(3);
                    if (commErrorRadio.isSelected()) {
                        bo.setAlarmKindCdCommTrbl(1);
                    } else {
                        bo.setAlarmKindCdCommTrbl(0);
                    }
                    break;

                default:      // 端末管理IDをセット
                    bo.setTermManageId((String)group.getTableRow(0).getValueAt(4));
                    break;
                }
            }
            //詳細行を詳細リストにセット
            detailList.add(bo);
        }
        return detailList;
    }

    /**
     * <p>[概 要] ラジオボタン必須チェックを行います。</p>
     * <p>[詳 細] ラジオボタンの故障、停電、通信異常に必ず1つチェックされていることをチェックします。</p>
     * <p>[備 考] 特にありません。</p>
     * @return   チェック結果
     */
    private boolean checkRadioButtonEssential () {
        //変数初期化
        int numRows = 0;                           // テーブルの詳細行数
        boolean trblFlg = false;
        boolean powerfailFlg = false;
        boolean commtrblFlg = false;
        boolean ret = true;
        
        // テーブルからデータソースを取得
        // CWK2-0278SI4 修正開始
//        BaseTableDataModel tableDataModel = (BaseTableDataModel) termTable.getDataSource();
        // IV-V1-2-1 変更行
        // BaseTableDataModel tableDataModel = (BaseTableDataModel) getVisibleTable().getDataSource();
        BaseTableDataModel tableDataModel = getVisibleTable().getBaseTableDataModel();     
        // CWK2-0278SI4 修正終了
        numRows = tableDataModel.getNumRows();
        
        // IV-V1-2-1 変更行
        //for (int detailRowNum = 2; detailRowNum < numRows; detailRowNum++) {
        for (int detailRowNum = 0; detailRowNum < numRows; detailRowNum++) {
            // 行を取得
            IBaseTableRow tableRow = tableDataModel.getTableRow(detailRowNum);

            // 行が所属する行グループを取得
            IBaseTableRowGroup group = tableRow.getTableRowGroup();
            
            // ラジオボタンをチェックする
            for (int columnNum = 1; columnNum < TABLE_COLUMN_SIZE; columnNum++) {
              
                switch(columnNum) {
                case 1:        // 故障ラジオボタン情報をセット
                    BaseRadioButton troubleRadio = new BaseRadioButton();
                    troubleRadio = (BaseRadioButton)group.getTableRow(0).getValueAt(1);
                    if (troubleRadio.isSelected()) {
                        //故障ラジオボタンが選択状態であった場合、true
                        trblFlg = true;
                    }
                    break;
                case 2:        // 停電ラジオボタンをセット
                    BaseRadioButton powerfailRadio = new BaseRadioButton();
                    powerfailRadio = (BaseRadioButton)group.getTableRow(0).getValueAt(2);
                    if (powerfailRadio.isSelected()) {
                        //停電ラジオボタンが選択状態であった場合、true
                        powerfailFlg  = true;
                    }
                    break;
                case 3:        // 通信異常ラジオボタンをセット
                    BaseRadioButton commErrorRadio = new BaseRadioButton();
                    commErrorRadio = (BaseRadioButton)group.getTableRow(0).getValueAt(3);
                    if (commErrorRadio.isSelected()) {
                        //通信異常ラジオボタンが選択状態であった場合、true
                        commtrblFlg = true;
                    }
                    break;
                default:
                    break;
                }
            }
            //全てのラジオボタンで、必ず1つは選択状態となっていること
            if (trblFlg && powerfailFlg && commtrblFlg) {
                ret =  true;
            } else {
                ret = false;
            }
        }
        return ret;
    }

    /**
     * <p>[概 要] 登録チェック処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return   チェック結果
     */
    private boolean entryCheck() {

        //変数初期化
        boolean ret = true;

        // テーブルからデータソースを取得
        // CWK2-0278SI4 修正開始
//        BaseTableDataModel tableDataModel = (BaseTableDataModel) termTable.getDataSource();
        // IV-V1-2-1 変更行  
        // BaseTableDataModel tableDataModel = (BaseTableDataModel) getVisibleTable().getDataSource();
        BaseTableDataModel tableDataModel = getVisibleTable().getBaseTableDataModel();
        // CWk2-0278SI4 修正終了

        //登録チェック処理(ラジオボタンが故障、停電、通信異常すべてに1つチェックが入っているか？)
        if (!checkRadioButtonEssential()) {
            ret = false;
            dialog = getDialog("CB05005",
                               DialogConstants.MESSAGE_KIND_WARNING,
                               DialogConstants.BUTTON_KIND_OK,
                               null);
            dialog.showDialog();
        //グループ名称がセットされていない場合、エラーダイアログメッセージ表示
        } else if (termGroupTextField.getText() == null
                || termGroupTextField.getText().equals("")) {
            ret = false;
            String[] strMessage = {"端末グループ名称"};
            dialog = getDialog("CB05003",
                               DialogConstants.MESSAGE_KIND_WARNING,
                               DialogConstants.BUTTON_KIND_OK,
                               strMessage);
            dialog.showDialog();
        //テーブル詳細行が1行も追加されていない場合  (3はヘッダ行(2) + 最低登録端末数(1))
        // IV-V1-2-1 変更行
        //} else if (tableDataModel.getNumRows() < 3) {
        } else if (tableDataModel.getNumRows() < 1) {
            ret = false;
            dialog = getDialog("CB05006",
                                DialogConstants.MESSAGE_KIND_WARNING,
                                DialogConstants.BUTTON_KIND_OK,
                                null);
            dialog.showDialog();
        }
        return ret;
    }

    /**
     * <p>[概 要] 削除コンテキストメニュー押下処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void deleteActionPerformed() {
        //現在選択行の行グループを取得
        //CWK2-0278SI4 修正開始
//        IBaseTableRowGroup delTableRowGroup =
//            (IBaseTableRowGroup)termTable.getSelectedTableRowGroup().get(0);
        // IV-V1-2-1 削除開始
        //IBaseTableRowGroup delTableRowGroup =
        //  (IBaseTableRowGroup)getVisibleTable().getSelectedTableRowGroup().get(0);
        // IV-V1-2-1 削除終了
        //CWK2-0278SI4 修正終了
        // IV-V1-2-1 追加開始
        // テーブルからデータソースを取得
        BaseTableDataModel tableDataModel = getVisibleTable().getBaseTableDataModel();
        IBaseTableRow cntRow = tableDataModel.getTableRow(selectedRow);
        IBaseTableRowGroup delTableRowGroup = cntRow.getTableRowGroup();
        //現在選択行のレコードを削除する
        getVisibleTable().removeTableRowGroup(delTableRowGroup);
        // IV-V1-2-1 追加終了

        //コンボボックスにテーブルから削除されたアイテムを追加
        termComboBox.addBaseComboBoxItem(
                new SortComboBoxItem((String)delTableRowGroup.getTableRow(0).getValueAt(0)
                , (String)delTableRowGroup.getTableRow(0).getValueAt(4)
                , (String)delTableRowGroup.getTableRow(0).getValueAt(4)));

        //現在選択行のレコードのラジオボタンを、ラジオボタングループより削除する
        //新規の1行目が追加されるとき、全てのラジオボタンをONにするため
        troubleGroup.remove((BaseRadioButton)delTableRowGroup.getTableRow(0).getValueAt(1));
        powerfailGroup.remove((BaseRadioButton)delTableRowGroup.getTableRow(0).getValueAt(2));
        commErrorGroup.remove((BaseRadioButton)delTableRowGroup.getTableRow(0).getValueAt(3));

        //現在選択行のレコードを削除する
        //CWK2-0278SI4 修正開始
//        termTable.removeTableRowGroup
//             ((IBaseTableRowGroup)termTable.getSelectedTableRowGroup().get(0));
        // IV-V1-2-1 削除開始
        // getVisibleTable().removeTableRowGroup
        //    ((IBaseTableRowGroup)getVisibleTable().getSelectedTableRowGroup().get(0));
        // IV-V1-2-1 削除終了
        //CWK2-0278SI4 修正終了
        //追加端末リストワーク
        SetupTermComposeBO addTermWkBo = new SetupTermComposeBO();
        //追加端末保持リストに削除対象レコードが存在するかFLG
        boolean isAddListSet = false;

        //端末追加保持リストに削除対象レコードが存在した場合、
        for (int j = 0; j < addTermList.size(); j++) {
            addTermWkBo = (SetupTermComposeBO)addTermList.get(j);
            if (addTermWkBo.getTermManageId() == keyTermManageId) {
                addTermList.remove(j);
                //端末追加保持リストに削除対象レコードが存在する場合true
                isAddListSet = true;
            }
        }
         if (!isAddListSet) {
            //追加端末保持リストに、削除した端末が入っていない場合
            //テーブルより削除したレコードの端末管理IDを削除端末保持Listにセットする。
            deleteTermList.add(keyTermManageId);

        }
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
        param = newParam;

        if (MHH.isDebug()) {
            MHH.debug("■画面間パラメータ■");
            if (param.getMonitorPtnCd() != null) {
                MHH.debug("監視パターンCD    ： " + param.getMonitorPtnCd());
            } else {
                MHH.debug("監視パターンCD    ： 設定なし");
            }

            MHH.debug("端末グループID    ： " + param.getTermGroupId());

            if (param.getTermGroupName() != null) {
                MHH.debug("端末グループ名称  ： " + param.getTermGroupName());
            } else {
                MHH.debug("端末グループ名称  ： 設定なし");
            }
        }
    }

    /**
     * <p>[概 要] ダイアログのボタン押下結果を返すメソッドです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param answer 押下ボタン情報
     */
    public void receiveDialogAnswer(int answer) {
        //CWK2-0130FC 修正開始
        //ウィンドウが初期表示かつウィンドウクローズ判定フラグがtrueの場合、ウィンドウを強制クローズする。
        if (nowFirstOpen && isWindowClose) {
            closeActionPerformed();
        }
        //CWK2-0130FC 修正終了
        if (answer == DialogConstants.YES_OPTION) {
            //登録処理の場合
            entryActionPerformed();
        } else if (answer == JOptionPane.OK_OPTION) {
            return;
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
     * <p>$Revision: 1.1.1.1 $</p>
     * @author 木下 章子
     */
    private final class PopupTableRowGroup extends BaseTableRowGroup {

        /**
         * <p>[概 要] コンストラクタです。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @param    columnSize テーブル項目数
         */
        public PopupTableRowGroup(int columnSize) {
            super(columnSize);
        }

        /**
         * <p>[概 要] 行グループにマウスでクリックされたことを通知されます。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @param event マウスイベント
         */
        public void mouseClicked(MouseEvent event) {

            // II-V1-4 変更開始
            // 右クリックされたとき
            // if (event.getButton() == MouseEvent.BUTTON3) {
            if (event.getModifiers() == MouseEvent.BUTTON3_MASK) {
            // II-V1-4 変更終了
                // ポップアップメニューをテーブル上に表示
                // CWK2-0278SI4 修正開始
//                popupMenu.show(termTable, event.getX(), event.getY());
                popupMenu.show(getVisibleTable(), event.getX(), event.getY());
                // CWK2-0278SI4 修正修了
                // IV-V1-2-1 追加開始
                selectedRow = getVisibleTable().rowAtPoint(event.getPoint());
                getVisibleTable().setRowSelectionInterval(selectedRow, selectedRow);
                getVisibleTable().requestFocus();                
                // IV-V1-2-1 追加終了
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
     * <p>Copyright(c) 2005,2027 NTT Anode Energy Corporation. All rights reserved..</p>
     * <p>$Revision: 1.1.1.1 $</p>
     * @author 木下 章子
     * @author 2026/03/02 彭 淮靖 IV-V1-2-1 変更
     */
    private final class TermComposeTableMouseListener extends MouseAdapter {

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
            // CWK2-0278SI4 修正開始
//            JCCellPosition cp = termTable.XYToCell(event.getX(), event.getY());
            // IV-V1-2-1 削除行
            //JCCellPosition cp = getVisibleTable().XYToCell(event.getX(), event.getY());
            // CWK2-0278SI4 修正修了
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
            // CWK2-0278SI4 修正開始
//            BaseTableDataModel tableDataModel = (BaseTableDataModel) termTable.getDataSource();
            // IV-V1-2-1 変更行
            // BaseTableDataModel tableDataModel = (BaseTableDataModel) getVisibleTable().getDataSource();
            BaseTableDataModel tableDataModel = getVisibleTable().getBaseTableDataModel();
            // CWK2-0278SI4 修正修了

            // マウスで選択された行を取得
            IBaseTableRow tableRow = tableDataModel.getTableRow(cpRow);

            // 行が所属する行グループを取得
            IBaseTableRowGroup group = tableRow.getTableRowGroup();
            // IV-V1-2-1 追加行
            getVisibleTable().setSelection(group);
            
            // IV-V1-2-1 追加開始
            // ラジオボタンカラムをクリックしたら選択状態を変更
            if (cpColumn == 1 || cpColumn == 2 || cpColumn == 3) {
                BaseRadioButton btn = (BaseRadioButton) group.getTableRow(0).getValueAt(cpColumn);
                btn.setSelected(true);
                getVisibleTable().repaint();
                return;
            }
            // IV-V1-2-1 追加終了

            if (group != null && group instanceof PopupTableRowGroup) {
                if (group.getTableRow(0).getValueAt(1) != null) {
                    //カーソルのあたっているレコードの端末管理IDを取得する。
                    keyTermManageId = (String)group.getTableRow(0).getValueAt(4);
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
     * <p>$Revision: 1.1.1.1 $</p>
     * @author 木下 章子
     */
    private final class DataCompare implements Comparator {

        /**
         * <p>[概 要] 比較対象行の減算結果を数値で返します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @param  o1    比較対象の行
         * @param  o2    追加行
         * @return int   減算結果
         */
        public int compare(Object o1, Object o2) {
            String comp1 = ((BaseTableRowGroup)o1).getTableRow(0).getValueAt(4).toString();
            String comp2 = ((BaseTableRowGroup)o2).getTableRow(0).getValueAt(4).toString();
            int result = comp1.compareTo(comp2);
            return result;
        }
    }


    /**
     * <p>[概 要] ソート機能を実装したコンボボックスアイテムのクラスです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
     *            使用するためには外部での同期が必要になります。</p>
     * <p>[環 境] J2SDK 1.4.2, Raspberry 1.3.7</p>
     * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
     * <p>$Revision: 1.1.1.1 $</p>
     * @author 木下 章子
     */

    private final class SortComboBoxItem extends BaseComboBoxItem {

        /**
         * 関連づくコードです。(フィルタ機能を使用するときに設定)
         */
        protected String related;


        /**
         * <p>[概 要] コンストラクタです。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @param view 表示される文字列
         * @param code コード
         * @param related 関連づくコード
         */
        public SortComboBoxItem(String view, String code, String related) {

            super(view, code);
            this.related = related;
        }


        /**
         * <p>[概 要] ソートを行う際の比較をするメソッドです。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @param o コンボボックスアイテム
         * @return 比較結果
         */
        public int compareTo(Object o) {

            return super.getCode().compareTo(((BaseComboBoxItem) o).getCode());
        }  

    }

}
/*
 * $Log: SetupTermComposeCL.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */
