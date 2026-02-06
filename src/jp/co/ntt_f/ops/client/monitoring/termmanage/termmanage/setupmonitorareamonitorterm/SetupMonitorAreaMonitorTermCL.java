package jp.co.ntt_f.ops.client.monitoring.termmanage.termmanage.setupmonitorareamonitorterm;

import java.awt.Component;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.Enumeration;
import java.util.List;

import javax.swing.JLabel;
import javax.swing.JScrollPane;
import javax.swing.JTree;
import javax.swing.SwingUtilities;
import javax.swing.event.TreeExpansionEvent;
import javax.swing.event.TreeExpansionListener;
import javax.swing.event.TreeSelectionEvent;
import javax.swing.event.TreeSelectionListener;
import javax.swing.tree.DefaultMutableTreeNode;
import javax.swing.tree.DefaultTreeModel;
import javax.swing.tree.TreeCellRenderer;
import javax.swing.tree.TreePath;

import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.client.monitoring.base.AbstractMonitoringFrame;
import jp.co.ntt_f.ops.client.monitoring.common.termmanage.cp.TermManageCP;
import jp.co.ntt_f.ops.client.monitoring.termmanage.alarmpublishing.publishingconnect.PublishingConnect;
import jp.co.ntt_f.ops.client.monitoring.termmanage.termmanage.dispmonitorsttnmonitorterm.DispMonitorSttnMonitorTermCL;
import jp.co.ntt_f.ops.client.monitoring.termmanage.termmanage.setupmonitorpattern.SetupMonitorPatternCL;

import jp.co.ntt_f.ops.client.base.gui.adapter.CloseButtonActionAdapter;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseComboBox;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseComboBoxItem;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseDialog;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseFocusTraversalPolicy;
import jp.co.ntt_f.ops.client.base.gui.widgets.BasePanel;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseTree;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseLabel;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseButton;
import jp.co.ntt_f.ops.client.base.util.ClientUtil;
import jp.co.ntt_f.ops.client.common.constants.BaseColorConstants;
import jp.co.ntt_f.ops.client.common.constants.DialogConstants;
import jp.co.ntt_f.ops.client.common.constants.ScreenColorConstants;
import jp.co.ntt_f.ops.message.cs.termmanage.termmanage.setupmonitorareamonitorterm.SetupMonitorAreaMonitorTermBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 監視区域設定機能の端末管理画面クラスです。</p>
 * <p>[詳 細] 常駐パスの同期処理を行っています。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] JavaSE6 1.6.0, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/03/23 CWK2-0034SP 対応。
 *            2006/04/25 CWK2-0131FC 対応。
 *            2012/08/09 CWII-1512SI バグ修正。</p>
 * <p>Copyright(c) 2005,2012 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 上田 直樹
 * @author 2006/03/23 瀧宮 善正 CWK2-0034SP バグ修正
 * @author 2006/04/25 上間 祐芳 CWK2-0131FC 初期情報取得失敗時画面を強制クローズ
 * @author 2012/08/09 水野 陽一 CWII-1512SI バグ改修
 */

public final class SetupMonitorAreaMonitorTermCL extends AbstractMonitoringFrame {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SetupMonitorAreaMonitorTermCL.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * 電文IDです。
     */
    public static final String MESSAGE_ID = "AB0009";

    /**
     * 機能IDです。
     */
    public static final String FUNCTION_ID = "B020900";

    /**
     * 画面名称です。
     */
    public static final String FUNCTION_NAME = "監視区域設定（監視端末）";

    /**
     * デバッガです。
     */
    private static final MessageHandlingHelper MHH
      = MessageHandlerUtil.getMessageHandlingHelper(SetupMonitorAreaMonitorTermCL.class);

    /**
     * ブロック支店ＣＤ添字定数です。
     */
    private static final int BLK_CD_POSITION = 0;

    /**
     * ブロック支店名称添字定数です。
     */
    private static final int BLK_NAME_POSITION = 1;

    /**
     * 県域支店ＣＤ添字定数です。
     */
    private static final int PREF_CD_POSITION = 2;

    /**
     * 県域支店名称添字定数です。
     */
    private static final int PREF_NAME_POSITION = 3;

    /**
     * サービスセンタＣＤ添字定数です。
     */
    private static final int SC_CD_POSITION = 4;

    /**
     * サービスセンタ名称添字定数です。
     */
    private static final int SC_NAME_POSITION = 5;

    /**
     * 端末グループＩＤ添字定数です。
     */
    private static final int TERM_GROUP_ID_POSITION = 6;

    /**
     * 端末グループ名称添字定数です。
     */
    private static final int TERM_GROUP_NAME_POSITION = 7;

    /**
     * 更新フラグ添字定数です。
     */
    private static final int UPDATE_FLG_POSITION = 8;

    /**
     * 区域未登録時の表示文字列です。
     */
    private static final String NOTHING_MESSAGE = "■■■■■■■■ 現在監視区域は設定されていません ■■■■■■■■";

    /**
     * 親フレームのオブジェクトです。
     */
    private AbstractMonitoringFrame parentFrame = null;

    /**
     * メインパネルです。
     */
    private BasePanel mainPanel = null;

    /**
     * 左グループ選択ラベルです。
     */
    private BaseLabel leftGroupLabel = null;

    /**
     * 右グループ選択ラベルです。
     */
    private BaseLabel rightGroupLabel = null;

    /**
     * 左グループ選択コンボボックスです。
     */
    private SortComboBox leftComboBox = null;

    /**
     * 右グループ選択コンボボックスです。
     */
    private SortComboBox rightComboBox = null;

    /**
     * 左監視区域ツリーです。
     */
    private BaseTree leftTree = null;

    /**
     * 左監視区域フレームスクロールペインです。
     */
    private JScrollPane leftTreeSp = null;

    /**
     * 右監視区域ツリーです。
     */
    private BaseTree rightTree = null;

    /**
     * 右監視区域フレームスクロールペインです。
     */
    private JScrollPane rightTreeSp = null;

    /**
     * 右移動ボタンです。
     */
    private BaseButton rightButton = null;

    /**
     * 左移動ボタンです。
     */
    private BaseButton leftButton = null;

    /**
     * 登録ボタンです。
     */
    private BaseButton entryButton = null;

    /**
     * 閉じるボタンです。
     */
    private BaseButton closeButton = null;

    /**
     * ダイアログボックスです。
     */
    private BaseDialog dialog = null;

    /**
     * ダイアログのOK押下時の処理種別です。
     */
    private String dialogProcessKind = null;

    /**
     * 画面間パラメータオブジェクトです。
     */
    private TermManageCP cp = null;

    /**
     * リクエスト用のビジネスオブジェクトです。
     */
    private SetupMonitorAreaMonitorTermBO reqMessage = null;

    /**
     * レスポンス用のビジネスオブジェクトです。
     */
    private SetupMonitorAreaMonitorTermBO resMessage = null;

    /**
     * 選択中の左コンボボックスのアイテムです。
     */
    private SortComboBoxItem leftSelectedComboItem = null;

    /**
     * 選択中の右コンボボックスのアイテムです。
     */
    private SortComboBoxItem rightSelectedComboItem = null;

    /**
     * 左監視区域ツリーオブジェクトです。
     */
    private DefaultMutableTreeNode leftNodeRoot    = new DefaultMutableTreeNode("ROOT");

    /**
     * 右監視区域ツリーオブジェクトです。
     */
    private DefaultMutableTreeNode rightNodeRoot    = new DefaultMutableTreeNode("ROOT");

    /**
     * 左コンボデータ配列オブジェクトです。
     */
    private List leftComboArray = new ArrayList();

    /**
     * 右コンボデータ配列オブジェクトです。
     */
    private List rightComboArray = new ArrayList();

    /**
     * 左ツリーデータ配列オブジェクトです。
     */
    private List leftTreeArray = new ArrayList();

    /**
     * 右ツリーデータ配列オブジェクトです。
     */
    private List rightTreeArray = new ArrayList();

    /**
     * 更新用配列オブジェクトです。
     */
    private static List updateData = new ArrayList();

    /**
     * 区域選択用配列オブジェクトです。
     */
    private List reserveData = new ArrayList();

    //CWK2-0131FC 修正開始
    /**
     * 初回表示時判定フラグ（executeInfoDispが最初によばれる時にfalseにする）
     */
    private boolean nowFirstOpen = true;

    /**
     * ウィンドウクローズ判定フラグ
     */
    private boolean isWindowClose = false;
    //CWK2-0131FC 修正終了

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public SetupMonitorAreaMonitorTermCL() {
        super(true);
        initialize();
    }

    /**
     * <p>[概 要] 初期処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void initialize() {
        //処理IDを設定する
        this.setFunctionId(FUNCTION_ID);
        //画面タイトルを設定する
        this.setTitle(FUNCTION_NAME);
        //画面サイズを設定
        this.setBounds(ClientUtil.getKeepRectangle(FUNCTION_ID, 956, 418));
        //パネルを設定
        this.setContentPane(getMainPanel());
        //フォーカスを設定する。
        this.setFocusTraversalPolicy(getFocus());
    }

    /**
     * <p>[概 要] フォーカストラヴァーサルポリシーを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return フォーカストラヴァーサルポリシー
     */
    private BaseFocusTraversalPolicy getFocus() {
        // フォーカストラヴァーサルポリシーを生成
        BaseFocusTraversalPolicy order = new BaseFocusTraversalPolicy();
        // 「左端末グループコンボボックス」をフォーカスオーダー設定
        order.addOrderComponent(leftComboBox);
        // 「右端末グループコンボボックス」をフォーカスオーダー次に設定
        order.addOrderComponent(rightComboBox);
        // 「右移動ボタン」をフォーカスオーダー次に設定
        order.addOrderComponent(rightButton);
        // 「左移動ボタン」をフォーカスオーダー次に設定
        order.addOrderComponent(leftButton);
        // 「左移動ボタン」をフォーカスオーダー次に設定
        order.addOrderComponent(entryButton);
        // 「閉じるボタン」をフォーカスオーダー次に設定
        order.addOrderComponent(closeButton);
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
            mainPanel = new BasePanel();                      //メインパネルの生成
            mainPanel.setLayout(null);                        //レイアウトの設定
            mainPanel.add(getLeftGroupLabel(), null);         //左グループラベルの配置
            mainPanel.add(getRightGroupLabel(), null);        //右グループラベルの配置
            mainPanel.add(getLeftTree(), null);               //左監視区域ツリーの配置
            mainPanel.add(getRightTree(), null);              //右監視区域ツリーの配置
            mainPanel.add(getLeftComboBox(), null);           //左グループ名称コンボボックスの配置
            mainPanel.add(getRightComboBox(), null);          //右グループ名称コンボボックスの配置
            mainPanel.add(getRightButton(), null);            //右移動ボタンの配置
            mainPanel.add(getLeftButton(), null);             //左移動ボタンの配置
            mainPanel.add(getEntryButton(), null);            //登録ボタンの配置
            mainPanel.add(getCloseButton(), null);            //閉じるボタンの配置
        }
        return mainPanel;
    }

    /**
     * <p>[概 要] 左端末グループ選択ラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 左端末グループ選択ラベル
     */
    private BaseLabel getLeftGroupLabel() {
        if (leftGroupLabel == null) {
            leftGroupLabel = new BaseLabel("端末グループ選択：");
            leftGroupLabel.setLocation(10, 5);
            leftGroupLabel.setSize(108, 25);
        }
        return leftGroupLabel;
    }

    /**
     * <p>[概 要] 左端末グループ選択コンボボックスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[履 歴] 2012/08/09 CWII-1512SIバグ修正。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 左端末グループ選択コンボボックス
     */
    private SortComboBox getLeftComboBox() {
        if (leftComboBox == null) {
            leftComboBox = new SortComboBox();
            leftComboBox.setLocation(120, 5);
            // CWII-1512 SI 修正行
            // leftComboBox.setSize(207, 25);
            leftComboBox.setSize(210, 25);
            leftComboBox.setSort(true);
        }
        return leftComboBox;
    }

    /**
     * <p>[概 要] 右端末グループ選択ラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 右端末グループ選択ラベル
     */
    private BaseLabel getRightGroupLabel() {
        if (rightGroupLabel == null) {
            rightGroupLabel = new BaseLabel("端末グループ選択：");
            rightGroupLabel.setLocation(540, 5);
            rightGroupLabel.setSize(108, 25);
        }
        return rightGroupLabel;
    }

    /**
     * <p>[概 要] 右端末グループ選択コンボボックスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[履 歴] 2012/08/09 CWII-1512SIバグ修正。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 右端末グループ選択コンボボックス
     */
    private SortComboBox getRightComboBox() {
        if (rightComboBox == null) {
            rightComboBox = new SortComboBox();
            rightComboBox.setLocation(650, 5);
            // CWII-1512 SI 修正行
            // rightComboBox.setSize(207, 25);
            rightComboBox.setSize(210, 25);
            rightComboBox.setSort(true);
        }
        return rightComboBox;
    }

    /**
     * <p>[概 要] 左監視エリアツリーを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 左監視エリアツリー
     */
    private JScrollPane getLeftTree() {
        if (leftTreeSp == null) {
            leftTree = new BaseTree(leftNodeRoot);
            leftTree.expandRow(0);
            AreaTreeCellRenderer renderer = new AreaTreeCellRenderer();
            leftTree.setCellRenderer(renderer);
            leftTreeSp = new JScrollPane(leftTree);
            leftTreeSp.setBounds(10, 35, 400, 316);

            //選択リスナー
            leftTree.addTreeSelectionListener(new TreeSelectionListener() {
                public void valueChanged(TreeSelectionEvent e) {
                    rightTree.clearSelection();
                    leftButton.setEnabled(false);
                    leftValueChanged(leftTree);
                    expandUpdateArea(leftTree);
                }
            });

            //展開リスナー
            leftTree.addTreeExpansionListener(new TreeExpansionListener() {
                public void treeExpanded(TreeExpansionEvent e) {
                    expandUpdateArea(leftTree);
                }
                public void treeCollapsed(TreeExpansionEvent e) {
                    expandUpdateArea(leftTree);
                }
            });
        }
        return leftTreeSp;
    }

    /**
     * <p>[概 要] 右監視エリアツリーを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 右監視エリアツリー
     */
    private JScrollPane getRightTree() {
        if (rightTreeSp == null) {
            rightTree = new BaseTree(rightNodeRoot);
            rightTree.expandRow(0);
            AreaTreeCellRenderer renderer = new AreaTreeCellRenderer();
            rightTree.setCellRenderer(renderer);
            rightTreeSp = new JScrollPane(rightTree);
            rightTreeSp.setBounds(540, 35, 400, 316);

            //選択リスナー
            rightTree.addTreeSelectionListener(new TreeSelectionListener() {
                public void valueChanged(TreeSelectionEvent e) {
                    leftTree.clearSelection();
                    rightButton.setEnabled(false);
                    rightValueChanged(rightTree);
                    expandUpdateArea(rightTree);
                }
            });

            //展開リスナー
            rightTree.addTreeExpansionListener(new TreeExpansionListener() {
                public void treeExpanded(TreeExpansionEvent e) {
                    expandUpdateArea(rightTree);
                }
                public void treeCollapsed(TreeExpansionEvent e) {
                    expandUpdateArea(rightTree);
                }
            });
        }
        return rightTreeSp;
    }

    /**
     * <p>[概 要] 右移動ボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 右移動ボタン
     */
    private BaseButton getRightButton() {
        if (rightButton == null) {
            rightButton = new BaseButton();
            rightButton.setLocation(420, 105);
            rightButton.setText("－＞");
            rightButton.setEnabled(false);
            rightButton.addActionListener(new ActionListener() {
               public void actionPerformed(ActionEvent e) {
                   rightActionPerformed(e);
               }
            });
        }
        return rightButton;
    }

    /**
     * <p>[概 要] 左移動ボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 左移動ボタン
     */
    private BaseButton getLeftButton() {
        if (leftButton == null) {
            leftButton = new BaseButton();
            leftButton.setLocation(420, 153);
            leftButton.setEnabled(false);
            leftButton.setText("＜－");
            leftButton.addActionListener(new ActionListener() {
               public void actionPerformed(ActionEvent e) {
                   leftActionPerformed(e);
               }
            });
        }
        return leftButton;
    }

    /**
     * <p>[概 要] 登録ボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 登録ボタン
     */
    private BaseButton getEntryButton() {
        if (entryButton == null) {
            entryButton = new BaseButton();
            entryButton.setLocation(420, 295);
            entryButton.setText("登　録");
            entryButton.addActionListener(new ActionListener() {
               public void actionPerformed(ActionEvent e) {
                   //ダイアログ処理種別の設定
                   dialogProcessKind = "ent";
                   //登録確認ダイアログ表示
                   String[] message = null;
                   dialog = getDialog(
                                        "CB06002",
                                        message,
                                        DialogConstants.BUTTON_KIND_YESNO,
                                        DialogConstants.MESSAGE_KIND_QUESTION
                                      );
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
     * @return 閉じるボタン
     */
    private BaseButton getCloseButton() {
        if (closeButton == null) {
            closeButton = new BaseButton();
            closeButton.setLocation(830, 356);
            closeButton.setText("閉じる");
            closeButton.addActionListener(new CloseButtonActionAdapter(this));
        }
        return closeButton;
    }

    /**
     * <p>[概 要] 左コンボボックス変更時の処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param e アクションイベント
     */
    private void leftComboActionPerformed(ActionEvent e) {

        //ツリー区域情報を取得
        getAreaInfomation(
                            Long.parseLong(leftComboBox.getSelectedCode()),
                            Long.parseLong(rightComboBox.getSelectedCode())
                         );

        //前の選択値が全監視区域以外の場合
        if (!leftSelectedComboItem.getCode().equals("0")) {
            //右コンボボックスに左コンボボックスの前選択アイテムを追加
            //rightComboBox.addBaseComboBoxItem(leftSelectedComboItem);
            addComboItem(rightComboBox, leftSelectedComboItem);
        }

        //選択中のコンボボックスアイテムを保持
        leftSelectedComboItem = leftComboBox.getSortComboBoxItemAt(leftComboBox.getSelectedIndex());

        //選択値が全監視区域以外の場合
        if (!leftComboBox.getSelectedCode().equals("0")) {
            deleteComboItem(rightComboBox, leftSelectedComboItem.getCode());
        }
        //ツリー反映
        dispTree();
    }

    /**
     * <p>[概 要] 右コンボボックス変更時の処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param e アクションイベント
     */
    private void rightComboActionPerformed(ActionEvent e) {

        //ツリー区域情報を取得
        getAreaInfomation(
                            Long.parseLong(leftComboBox.getSelectedCode()),
                            Long.parseLong(rightComboBox.getSelectedCode())
                         );

        //左コンボボックスに右コンボボックスの前選択アイテムを追加
        addComboItem(leftComboBox, rightSelectedComboItem);
        //選択中のコンボボックスアイテムを保持
        rightSelectedComboItem = rightComboBox.getSortComboBoxItemAt(rightComboBox.getSelectedIndex());
        //右コンボボックスで選択されたグループを左コンボボックスから削除
        deleteComboItem(leftComboBox, rightSelectedComboItem.getCode());
        //ツリー反映
        dispTree();

    }

    /**
     * <p>[概 要] 右移動ボタン押下処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param e アクションイベント
     */
    private void rightActionPerformed(ActionEvent e) {

        margeData(0);                                      //更新データをマージ
        buildTree(leftTreeArray, rightTreeArray, 0);       //ツリーを再構築
        expandUpdateArea(rightTree);                       //右ツリーの移動済みデータを展開
        expandUpdateArea(leftTree);                        //左ツリーの移動済みデータを展開

    }

    /**
     * <p>[概 要] 左移動ボタン押下処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param e アクションイベント
     */
    private void leftActionPerformed(ActionEvent e) {

        margeData(1);                                      //更新データをマージ
        buildTree(rightTreeArray, leftTreeArray, 1);       //ツリーを再構築
        expandUpdateArea(rightTree);                       //右ツリーの移動済みデータを展開
        expandUpdateArea(leftTree);                        //左ツリーの移動済みデータを展開
    }

    /**
     * <p>[概 要] 終了時に呼ばれるメソッドです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public void closeActionPerformed() {
        //親画面を活性化
        parentFrame.setEnabled(true);

        //親画面の初期情報取得処理
        if (parentFrame instanceof DispMonitorSttnMonitorTermCL) {
            ((DispMonitorSttnMonitorTermCL)parentFrame).getInitInfomation();
        } else if (parentFrame instanceof SetupMonitorPatternCL) {
            ((SetupMonitorPatternCL)parentFrame).getInitInfomation();
        }

        PublishingConnect.getInstance().removeDispMonitorSttnMonitorTermChildCL();

        //CWK2-0034SP 修正開始
        cp.setFrame(null);
        //CWK2-0034SP 修正終了

        //自画面を破棄
        this.dispose();
    }

    /**
     * <p>[概 要] 初期情報取得処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public void getInitInfomation() {

        //メッセージを生成
        reqMessage = new SetupMonitorAreaMonitorTermBO();
        //処理Idの設定
        reqMessage.setProcessId("init");
        //CS間パラメータを設定
        reqMessage.setMonitorPtnCd(cp.getMonitorPtnCd());
        reqMessage.setTermGroupId(0);

        // 登録ボタンのイベント処理を非同期で行うスレッド
        SetupMonitorAreaMonitorTermEventThread thread = new SetupMonitorAreaMonitorTermEventThread(this, reqMessage);
        thread.start();
    }

    /**
     * <p>[概 要] 区域設定情報取得処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param leftTermGroupId  左コンボの端末グループID
     * @param rightTermGroupId 右コンボの端末グループID
     */
    public void getAreaInfomation(long leftTermGroupId, long rightTermGroupId) {

        //メッセージを生成
        reqMessage = new SetupMonitorAreaMonitorTermBO();
        resMessage = new SetupMonitorAreaMonitorTermBO();
        //処理Idの設定
        reqMessage.setProcessId("tke");
        //CS間パラメータを設定
        reqMessage.setMonitorPtnCd(cp.getMonitorPtnCd());
        reqMessage.setTermGroupId(leftTermGroupId);
        reqMessage.setTermGroupIdSub(rightTermGroupId);

        // 登録ボタンのイベント処理を非同期で行うスレッド
        SetupMonitorAreaMonitorTermEventThread thread = new SetupMonitorAreaMonitorTermEventThread(this, reqMessage);
        thread.start();
    }

    /**
     * <p>[概 要] 区域情報登録処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void entryArea() {

        //メッセージを生成
        reqMessage = new SetupMonitorAreaMonitorTermBO();
        resMessage = new SetupMonitorAreaMonitorTermBO();
        //処理IDの設定
        reqMessage.setProcessId("ent");
        //CS間パラメータを設定
        reqMessage.setMonitorPtnCd(cp.getMonitorPtnCd());
        reqMessage.setMonitorPtnName(cp.getMonitorPtnName());
        reqMessage.setDetailTree(arrayListToBO(updateData));

        // 登録ボタンのイベント処理を非同期で行うスレッド
        SetupMonitorAreaMonitorTermEventThread thread = new SetupMonitorAreaMonitorTermEventThread(this, reqMessage);
        thread.start();
    }

    /**
     * <p>[概 要] 結果電文の反映処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newResMessage 結果電文
     */
    protected void executeInfoDisp(SetupMonitorAreaMonitorTermBO newResMessage) {
        //CWK2-0131FC 修正開始
        //ウィンドウが初期表示の場合のみフラグにfalseを設定する。
        if (nowFirstOpen) {
            nowFirstOpen = false;
        }
        //CWK2-0131FC 修正終了

        //結果電文取得
        resMessage = newResMessage;
        //ダイアログにnullを設定
        dialog = null;

        //初期情報反映
        if (resMessage.getProcessId().equals("init")) {

            //コンボボックスに詳細データを格納
            leftComboArray = resMessage.getDetailCombo();
            rightComboArray = resMessage.getDetailCombo();
            //ツリーに詳細データを格納
            leftTreeArray = boToArrayList(resMessage.getDetailTree());
            rightTreeArray = boToArrayList(resMessage.getDetailTreeSub());
            //コンボに反映
            leftComboBox = setComboItems(leftComboBox, leftComboArray, 0);
            rightComboBox = setComboItems(rightComboBox, rightComboArray, 1);
            SwingUtilities.invokeLater(new Runnable() {
                public void run() {
                    //ツリーに反映
                    dispTree();
                }
            });
            //初期選択状態の設定
            leftComboBox.setSelectedIndex(0);
            rightComboBox.setSelectedIndex(0);
            //左コンボボックスのリスナーを追加
            leftComboBox.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {
                    leftComboActionPerformed(e);
                }
            });
            //右コンボボックスのリスナーを追加
            rightComboBox.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {
                    rightComboActionPerformed(e);
                }
            });
            //コンボボックスの制御処理
            leftSelectedComboItem = leftComboBox.getSortComboBoxItemAt(leftComboBox.getSelectedIndex());
            rightSelectedComboItem = rightComboBox.getSortComboBoxItemAt(rightComboBox.getSelectedIndex());
            leftComboBox.removeBaseComboBoxItemAt(1);
            //更新データクリア
            updateData.clear();

        //区域情報反映
        } else if (resMessage.getProcessId().equals("tke")) {

            //ツリーに詳細データを格納
            leftTreeArray = boToArrayList(resMessage.getDetailTree());
            rightTreeArray = boToArrayList(resMessage.getDetailTreeSub());
            SwingUtilities.invokeLater(new Runnable() {
                public void run() {
                    //ツリー反映
                    dispTree();
                }
            });
            //更新データクリア
            updateData.clear();

        //登録情報反映
        } else if (resMessage.getProcessId().equals("ent")) {

            //登録後処理
            afterEntry();

        }
    }

    /**
     * <p>[概 要] 画面を非活性制御します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    protected void setErrorEnabled() {
        //CWK2-0131FC 修正開始
        isWindowClose = true;  //ウィンドウクローズ判定フラグに閉じる設定する。
        //CWK2-0131FC 修正終了

        leftComboBox.setEnabled(false);    //左コンボボックスを非活性
        rightComboBox.setEnabled(false);   //右コンボボックスを非活性
        leftTree.setEnabled(false);        //左ツリーを非活性
        rightTree.setEnabled(false);       //右ツリーを非活性
        leftButton.setEnabled(false);      //左移動ボタンを非活性
        rightButton.setEnabled(false);     //右移動ボタンを非活性
        entryButton.setEnabled(false);     //登録ボタンを非活性
        closeButton.requestFocus();         //閉じるボタンにフォーカスを移す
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
     * @param dialogMessage     ダイアログ表示メッセージ
     * @param dialogMessageId   メッセージID
     * @param btnType           ボタンタイプ
     * @param msgKind           メッセージ種別
     * @return ダイアログ
     */
    private BaseDialog getDialog(
                                     String dialogMessageId,
                                     String[] dialogMessage,
                                     int btnType,
                                     int msgKind
                                 ) {

        dialog = BaseDialog.createDialog(
                                           this,
                                           FUNCTION_NAME,
                                           null,
                                           btnType,
                                           msgKind,
                                           dialogMessageId,
                                           dialogMessage
                                        );
        return dialog;
    }

    /**
     * <p>[概 要] コンボボックスのアイテムを削除します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param combo    コンボボックス
     * @param compCode コンボボックスアイテムコード
     */
    private void deleteComboItem(SortComboBox combo, String compCode) {
        int i = 0;
        while (combo.getSortComboBoxItemAt(i) != null) {
            String delCode = combo.getSortComboBoxItemAt(i).getCode();
            if (compCode.equals(delCode)) {
                combo.removeBaseComboBoxItem(combo.getSortComboBoxItemAt(i));
                break;
            }
            i++;
        }
    }

    /**
     * <p>[概 要] コンボボックスのアイテムを追加します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param  combo   コンボボックス
     * @param  addItem 追加コンボボックスアイテム
     */
    private void addComboItem(SortComboBox combo, SortComboBoxItem addItem) {
          combo.addBaseComboBoxItem(addItem);
    }

    /**
     * <p>[概 要] コンボボックスのアイテムを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param  comboBox     コンボボックスコンポーネント
     * @param  comboArray   コンボボックスの値
     * @param  mode         左:0 右:1
     * @return コンボボックスコンポーネント
     */
    private SortComboBox setComboItems(SortComboBox comboBox, List comboArray, int mode) {

        String termGroupId;
        String termGroupName;
        SortComboBoxItem comboItem;

        if (mode == 0) {
            comboItem = new SortComboBoxItem("全監視区域", "0");
            comboBox.addBaseComboBoxItem(comboItem);
        }

        for (int arrayLoop = 0; arrayLoop < leftComboArray.size(); arrayLoop++) {
            termGroupId   = Long.toString(
                    ((SetupMonitorAreaMonitorTermBO)(comboArray.get(arrayLoop))).getTermGroupId());
            termGroupName = ((SetupMonitorAreaMonitorTermBO)(comboArray.get(arrayLoop))).getTermGroupName();
            comboItem = new SortComboBoxItem(termGroupName, termGroupId);
            comboBox.addBaseComboBoxItem(comboItem);
        }
        return comboBox;
    }

    /**
     * <p>[概 要] ツリー反映処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void dispTree() {

        //左右の監視区域ツリーを全て消去する
        leftNodeRoot.removeAllChildren();
        rightNodeRoot.removeAllChildren();

        leftNodeRoot.add(makeTree(leftTreeArray));
        rightNodeRoot.add(makeTree(rightTreeArray));

        //左右の監視区域ツリーをリロードする
        ((DefaultTreeModel)leftTree.getModel()).reload();
        ((DefaultTreeModel)rightTree.getModel()).reload();

        //左右の「■監視区域」ノードを展開する
        leftTree.expandRow(0);
        rightTree.expandRow(0);

        if (leftTree != null) {
            if (leftTreeArray.size() == 0) {
                //左ツリーはメッセージ出力のみになるのでツリーを非活性化する
                leftTree.setEnabled(false);
            } else {
                leftTree.setEnabled(true);
            }
        }
        if (rightTree != null) {
            if (rightTreeArray.size() == 0) {
                //右ツリーはメッセージ出力のみになるのでツリーを非活性化する
                rightTree.setEnabled(false);
            } else {
                rightTree.setEnabled(true);
            }
        }
    }

    /**
     * <p>[概 要] 登録後処理です。</p>
     * <p>[詳 細] DBに登録し、登録後の状態をツリーに反映させます。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void afterEntry() {

        DefaultMutableTreeNode root;
        DefaultMutableTreeNode node;
        List reserveCol;

        //更新データを初期化する
        updateData.clear();

        //左監視区域ツリー再構築処理
        if (!leftComboBox.getSelectedCode().equals("0")) {
            //左ツリーデータ配列を全て削除
            leftTreeArray.clear();
            //ツリーからルートノードを取得
            root = (DefaultMutableTreeNode)(leftTree.getModel().getRoot());
            //ルートから見た最初の葉ノードを取得
            node = root.getFirstLeaf();
            //葉ノードが存在した場合
            if (node != null && !node.getUserObject().equals(NOTHING_MESSAGE)) {
                //最初のノードの移動したデータの削除と更新フラグの更新
                reserveCol = (ArrayList)(node.getUserObject());
                if (!reserveCol.get(UPDATE_FLG_POSITION).toString().equals("2")) {
                    if (reserveCol.get(UPDATE_FLG_POSITION).toString().equals("1")) {
                        reserveCol.set(UPDATE_FLG_POSITION, "0");
                        leftTreeArray.add(reserveCol);
                    } else {
                        leftTreeArray.add(reserveCol);
                    }
                }
                //２つめ以降のノードの移動したデータの削除と更新フラグの更新
                for (int cntLoop = 1; cntLoop < root.getLeafCount(); cntLoop++) {
                    node = node.getNextLeaf();
                    if (node == null) {
                        break;
                    }
                    reserveCol = (ArrayList)(node.getUserObject());
                    if (!reserveCol.get(UPDATE_FLG_POSITION).toString().equals("2")) {
                        if (reserveCol.get(UPDATE_FLG_POSITION).toString().equals("1")) {
                            reserveCol.set(UPDATE_FLG_POSITION, "0");
                            leftTreeArray.add(reserveCol);
                        } else {
                            leftTreeArray.add(reserveCol);
                        }
                    }
                }
            }
        } else {
            for (int cntLoop = 0; cntLoop < leftTreeArray.size(); cntLoop++) {
                reserveCol = (ArrayList)(leftTreeArray.get(cntLoop));
                if (reserveCol.get(UPDATE_FLG_POSITION).toString().equals("2")) {
                    reserveCol.set(TERM_GROUP_ID_POSITION, Long.valueOf(rightSelectedComboItem.getCode()));
                    reserveCol.set(TERM_GROUP_NAME_POSITION, rightSelectedComboItem.toString());
                    reserveCol.set(UPDATE_FLG_POSITION, "0");
                    leftTreeArray.set(cntLoop, reserveCol);
                }
            }
        }

        //右監視区域ツリー再構築処理
        rightTreeArray.clear();
        root = (DefaultMutableTreeNode)(rightTree.getModel().getRoot());
        node = root.getFirstLeaf();
        if (node != null && !node.getUserObject().equals(NOTHING_MESSAGE)) {
            reserveCol = (ArrayList)(node.getUserObject());
            if (!reserveCol.get(UPDATE_FLG_POSITION).toString().equals("2")) {
                if (reserveCol.get(UPDATE_FLG_POSITION).toString().equals("1")) {
                    reserveCol.set(UPDATE_FLG_POSITION, "0");
                    rightTreeArray.add(reserveCol);
                } else {
                    rightTreeArray.add(reserveCol);
                }
            }
            for (int cntLoop = 1; cntLoop < root.getLeafCount(); cntLoop++) {
                node = node.getNextLeaf();
                if (node == null) {
                    break;
                }

                reserveCol = (ArrayList)(node.getUserObject());

                if (!reserveCol.get(UPDATE_FLG_POSITION).toString().equals("2")) {
                    if (reserveCol.get(UPDATE_FLG_POSITION).toString().equals("1")) {
                        reserveCol.set(UPDATE_FLG_POSITION, "0");
                        rightTreeArray.add(reserveCol);
                    } else {
                        rightTreeArray.add(reserveCol);
                    }
                }
            }
        }
        SwingUtilities.invokeLater(new Runnable() {
            public void run() {
                //ツリー反映
                dispTree();
            }
        });
    }

    /**
     * <p>[概 要] 左監視区域選択時の処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param tree 監視区域ツリー
     */
    private void leftValueChanged(BaseTree tree) {

        //選択されている全てのツリーパスを取得
        TreePath[] tp = tree.getSelectionPaths();

        //ツリーパスがnullの場合
        if (tp == null) {
            rightButton.setEnabled(false);
            return;
        }

        rightButton.setEnabled(true);

        //ノードが選択されている場合ツリーを収納する
        for (int cntLoop = 0; cntLoop < tp.length; cntLoop++) {
            DefaultMutableTreeNode node = (DefaultMutableTreeNode)tp[cntLoop].getLastPathComponent();
            if (node != null) {
                if (!node.isLeaf()) {
                    tree.collapsePath(tp[cntLoop]);
                }
            }
        }

        //選択されている葉情報を取得する
        getSelectValue(tree);
    }

    /**
     * <p>[概 要] 右監視区域選択時の処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param tree 監視区域ツリー
     */
    private void rightValueChanged(BaseTree tree) {

        //選択されている全てのツリーパスを取得
        TreePath[] tp = tree.getSelectionPaths();

        //ツリーパスがnullの場合
        if (tp == null) {
            getLeftButton().setEnabled(false);
            return;
        }

        leftButton.setEnabled(true);

        for (int cntLoop = 0; cntLoop < tp.length; cntLoop++) {
            DefaultMutableTreeNode node = (DefaultMutableTreeNode)tp[cntLoop].getLastPathComponent();
            if (node != null) {
                if (!node.isLeaf()) {
                    //ノードが選択されている場合ツリーを収納する
                    tree.collapsePath(tp[cntLoop]);

                    //全監視区域が選択されている場合制御をする
                    if (leftComboBox.getSelectedCode().equals("0")) {

                        //現在のノード配下の最初の葉を取得する
                        DefaultMutableTreeNode leaf = node.getFirstLeaf();

                        //現在のノードの葉の数だけループする
                        for (int cntLoopInner = 0; cntLoopInner < node.getLeafCount(); cntLoopInner++) {
                            //２回目以降のループの場合次の葉を取得する
                            if (cntLoopInner > 0) {
                                leaf = leaf.getNextLeaf();
                            }
                            //次の葉がなかった場合終了
                            if (leaf == null) {
                                break;
                            }
                            //葉がルートノードの場合終了
                            if (leaf.toString().equals(NOTHING_MESSAGE)) {
                                break;
                            }
                            //現在の葉の更新フラグを取得する
                            String flg = ((ArrayList)leaf.getUserObject()).get(UPDATE_FLG_POSITION).toString();

                            //配下の葉の中に移動していないのデータが存在した場合
                            if (flg.equals("0")) {
                                //選択されたノードを非選択にする
                                tree.removeSelectionPath(tp[cntLoop]);
                                break;
                            }
                        }
                    }
                } else {
                    if (!((ArrayList)node.getUserObject()).get(UPDATE_FLG_POSITION).equals("1")) {
                        //全監視区域が選択されている場合制御をする
                        if (leftComboBox.getSelectedCode().equals("0")) {
                            tree.removeSelectionPath(tp[cntLoop]);
                        }
                    }
                }
            }
        }

        //選択されている葉情報を取得する
        getSelectValue(tree);
    }

    /**
     * <p>[概 要] 配列データからツリーノードを作成して返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param data 監視区域情報
     * @return 監視区域構成ルートノード
     */
    private DefaultMutableTreeNode makeTree(List data) {

        List record;                        //監視エリア情報のString配列
        String beforeBlock = "";            //前レコードのブロック名称
        String beforePref  = "";            //前レコードの県域名称

        DefaultMutableTreeNode nodeLeaf;    //SCリーフ
        DefaultMutableTreeNode nodePref;    //県域ノード
        DefaultMutableTreeNode nodeBlock;   //ブロックノード
        DefaultMutableTreeNode nodeArea;    //エリアノード

        nodePref    = new DefaultMutableTreeNode();
        nodeBlock   = new DefaultMutableTreeNode();
        nodeArea    = new DefaultMutableTreeNode();

        if (data.size() == 0) {
            nodeArea = new DefaultMutableTreeNode(NOTHING_MESSAGE);
        } else {
            for (int cntLoop = 0; cntLoop < data.size(); cntLoop++) {
                //監視区域レコードを取得
                record = (ArrayList)data.get(cntLoop);
                //葉ノードを生成
                nodeLeaf = new DefaultMutableTreeNode(record);

                //先頭レコードの時は全てのノード生成
                if (cntLoop == 0) {
                    nodePref    = new DefaultMutableTreeNode(record.get(PREF_NAME_POSITION));
                    nodeBlock    = new DefaultMutableTreeNode(record.get(BLK_NAME_POSITION));
                    nodeArea    = new DefaultMutableTreeNode("■監視区域■");
                    nodePref.add(nodeLeaf);
                //前レコードと県域名称が異なる時
                } else if (!beforePref.equals(record.get(PREF_NAME_POSITION))) {
                    nodeBlock.add(nodePref);
                    nodePref = new DefaultMutableTreeNode(record.get(PREF_NAME_POSITION));
                    nodePref.add(nodeLeaf);
                    //前レコードとブロック名称が異なる時
                    if (!beforeBlock.equals(record.get(BLK_NAME_POSITION))) {
                        nodeArea.add(nodeBlock);
                        nodeBlock = new DefaultMutableTreeNode(record.get(BLK_NAME_POSITION));
                        nodeBlock.add(nodePref);
                    //前レコードとブロック名称が同じ時
                    } else {
                        nodeBlock.add(nodePref);
                    }
                //前レコードと県域名称が同じ時
                } else {
                    nodePref.add(nodeLeaf);
                }
                //ブロック名称と県域名称を保持
                beforeBlock    = (String)record.get(BLK_NAME_POSITION);
                beforePref    = (String)record.get(PREF_NAME_POSITION);
            }
            //最後のノードを生成
            nodeBlock.add(nodePref);
            nodeArea.add(nodeBlock);
        }

        return nodeArea;
    }

    /**
     * <p>[概 要] ツリーで選択されているレコードを抽出します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param tree 監視区域ツリー
     */
    private void getSelectValue(BaseTree tree) {

        reserveData = new ArrayList();            //選択データ格納配列

        //選択されている全てのツリーパスを取得する
        TreePath[] tp = tree.getSelectionPaths();

        if (tp == null) {
            return;
        }

        //選択されているノードに該当する葉ノードのデータを抽出する
        for (int cntLoop = 0; cntLoop < tp.length; cntLoop++) {
            DefaultMutableTreeNode value = (DefaultMutableTreeNode)tp[cntLoop].getLastPathComponent();

            //選択されている箇所の葉の深さを取得する
            int level = value.getLevel();

            //サービスセンタレベルでの選択
            if (level == 4) {
                reserveData.add(new ArrayList((ArrayList)value.getUserObject()));
            } else {
                Enumeration level1 = value.children();
                while (level1.hasMoreElements()) {
                    //県域レベルでの選択
                    if (level == 3) {
                        reserveData.add(new ArrayList((ArrayList)((DefaultMutableTreeNode)(level1.nextElement()))
                                .getUserObject()));
                    } else {
                        Enumeration level2 = ((DefaultMutableTreeNode)(level1.nextElement())).children();
                        while (level2.hasMoreElements()) {
                            //ブロック支店レベルでの選択
                            if (level == 2) {
                                reserveData.add(new ArrayList
                                        ((ArrayList)((DefaultMutableTreeNode)(level2.nextElement())).getUserObject()));
                            } else {
                                Enumeration level3 = ((DefaultMutableTreeNode)(level2.nextElement())).children();
                                while (level3.hasMoreElements()) {
                                    //監視エリアレベルでの選択
                                    reserveData.add(new ArrayList((ArrayList)((DefaultMutableTreeNode)
                                            (level3.nextElement())).getUserObject()));
                                }
                            }
                        }
                    }
                }
            }
        }

        if (MHH.isDebug()) {
            for (int resLoop = 0; resLoop < reserveData.size(); resLoop++) {
                MHH.debug(
                             " AREA >>> " + ((ArrayList)reserveData.get(resLoop)).get(BLK_NAME_POSITION).toString()
                           + " : "       + ((ArrayList)reserveData.get(resLoop)).get(BLK_CD_POSITION).toString()
                           + " PREF >>> " + ((ArrayList)reserveData.get(resLoop)).get(PREF_NAME_POSITION).toString()
                           + " : "       + ((ArrayList)reserveData.get(resLoop)).get(PREF_CD_POSITION).toString()
                           + "  SC  >>> " + ((ArrayList)reserveData.get(resLoop)).get(SC_NAME_POSITION).toString()
                           + " : "       + ((ArrayList)reserveData.get(resLoop)).get(SC_CD_POSITION).toString()
                         );
            }
        }
    }

    /**
     * <p>[概 要] ツリーを再構築します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param fromTree 移動元ツリー情報配列
     * @param toTree   移動先ツリー情報配列
     * @param mode     0:左→右へ移動 1:右→左へ移動
     */
    private void buildTree(List fromTree, List toTree, int mode) {

        //選択データ格納配列
        List reserveCol;
        //移動元データ格納配列
        List fromCol;
        //移動先データ格納配列
        List toCol;
        //更新データフラグ
        String updateFlg;
        //選択データブロック支店CD
        int reserveBlockCd;
        //選択データ県域支店CD
        int reservePrefCd;
        //選択データサービスセンタCD
        int reserveScCd;
        //移動元データサービスセンタCD
        int fromScCd;
        //移動先ブロック支店CD
        int toBlockCd;
        //移動先県域支店CD
        int toPrefCd;
        //移動先データサービスセンタCD
        int toScCd;
        //移動元端末グループID
        String fromTermGroupId;

        //移動元ツリーの再構築処理
        for (int cntLoop = 0; cntLoop < reserveData.size(); cntLoop++) {

            //選択データの取得
            reserveCol = (ArrayList)reserveData.get(cntLoop);
            //選択データのサービスセンタCDの取得
            reserveScCd = ((Integer)reserveCol.get(SC_CD_POSITION)).intValue();
            //更新データフラグの取得
            updateFlg = (String)reserveCol.get(UPDATE_FLG_POSITION);

            //ツリー再構築
            for (int cntLoopInner = 0; cntLoopInner < fromTree.size(); cntLoopInner++) {

                //移動元データの取得
                fromCol = (ArrayList)fromTree.get(cntLoopInner);
                //移動元データのサービスセンタCDの取得
                fromScCd = ((Integer)fromCol.get(SC_CD_POSITION)).intValue();

                //移動元に選択データが存在する場合
                if (reserveScCd == fromScCd) {
                    //移動先が全監視区域の場合
                    if (leftComboBox.getSelectedCode().equals("0") && mode == 1) {
                        if (updateFlg.equals("1")) {
                            fromTree.remove(cntLoopInner);
                            break;
                        }
                    //移動元が全監視区域の場合
                    } else if (leftComboBox.getSelectedCode().equals("0") && mode == 0) {
                        fromTermGroupId = ((Long)fromCol.get(TERM_GROUP_ID_POSITION)).toString();
                        if (fromTermGroupId.equals(rightSelectedComboItem.getCode())) {
                            fromCol.set(UPDATE_FLG_POSITION, "0");
                        } else {
                            fromCol.set(UPDATE_FLG_POSITION, "2");
                        }
                        fromTree.set(cntLoopInner, fromCol);
                        break;
                    //移動済みデータだった場合
                    } else if (updateFlg.equals("0")) {
                        fromTree.remove(cntLoopInner);
                        break;
                    //移動前のデータだった場合
                    } else {
                        fromCol.set(UPDATE_FLG_POSITION, "2");
                        fromTree.set(cntLoopInner, fromCol);
                        break;
                    }
                }
            }
        }

        //移動先ツリーの再構築処理
        for (int cntLoop = 0; cntLoop < reserveData.size(); cntLoop++) {

            //選択データの取得
            reserveCol = (ArrayList)reserveData.get(cntLoop);
            //選択データのブロック支店CDの取得
            reserveBlockCd = ((Integer)reserveCol.get(BLK_CD_POSITION)).intValue();
            //選択データの県域支店CDの取得
            reservePrefCd = ((Integer)reserveCol.get(PREF_CD_POSITION)).intValue();
            //選択データのサービスセンタCDの取得
            reserveScCd = ((Integer)reserveCol.get(SC_CD_POSITION)).intValue();
            //更新データフラグの取得
            updateFlg = (String)reserveCol.get(UPDATE_FLG_POSITION);

            //移動先のデータが存在しない場合
            if (toTree.size() == 0) {
                toTree.add(reserveCol);
            //移動先のデータが存在する場合
            } else {
                for (int cntLoopInner = 0; cntLoopInner < toTree.size(); cntLoopInner++) {

                    //移動先データの取得
                    toCol     = (ArrayList)toTree.get(cntLoopInner);
                    //移動先データのブロック支店CDの取得
                    toBlockCd = ((Integer)toCol.get(BLK_CD_POSITION)).intValue();
                    //移動先データの県域支店CDの取得
                    toPrefCd  = ((Integer)toCol.get(PREF_CD_POSITION)).intValue();
                    //移動先データのサービスセンタCDの取得
                    toScCd    = ((Integer)toCol.get(SC_CD_POSITION)).intValue();

                    //移動済みデータだった場合
                    if (reserveScCd == toScCd) {
                        toCol.set(UPDATE_FLG_POSITION, "0");
                        toTree.set(cntLoopInner, toCol);
                        break;
                    //挿入位置があった場合
                    } else if (
                           reserveScCd < toScCd
                           && reserveBlockCd == toBlockCd
                           && reservePrefCd == toPrefCd
                           || reserveBlockCd < toBlockCd
                           || reservePrefCd < toPrefCd
                       ) {
                        toTree.add(cntLoopInner, reserveCol);
                        break;
                    //挿入位置最後だった場合
                    } else if (cntLoopInner == toTree.size() - 1) {
                        toTree.add(reserveCol);
                        break;
                    }
                }
            }
        }

        //左→右の移動の場合
        if (mode == 0) {
            rightTreeArray = toTree;
            leftTreeArray = fromTree;
        //右→左の移動の場合
        } else {
            leftTreeArray = toTree;
            rightTreeArray = fromTree;
        }
        //ツリー反映
        dispTree();
    }

    /**
     * <p>[概 要] 移動済みのノードを展開します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param tree 展開するツリー
     */
    private void expandUpdateArea(BaseTree tree) {

        //ツリーモデルの取得
        DefaultTreeModel model = (DefaultTreeModel)tree.getModel();
        //ルートノードの取得
        DefaultMutableTreeNode node = (DefaultMutableTreeNode)model.getRoot();
        //ルートノード配下の最後の葉を取得
        DefaultMutableTreeNode last = node.getLastLeaf();

        do {
            //次のノードを取得する
            node = node.getNextNode();
            //現在のノード配下の最初の葉を取得する
            DefaultMutableTreeNode leaf = node.getFirstLeaf();

            //現在のノードの葉の数だけループする
            for (int cntLoop = 0; cntLoop < node.getLeafCount(); cntLoop++) {
                //２回目以降のループの場合次の葉を取得する
                if (cntLoop > 0) {
                    leaf = leaf.getNextLeaf();
                }
                //次の葉がなかった場合終了
                if (leaf == null) {
                    break;
                }
                if (leaf.toString().equals(NOTHING_MESSAGE)) {
                    break;
                }
                //現在の葉の更新フラグを取得する
                String flg = ((ArrayList)leaf.getUserObject()).get(UPDATE_FLG_POSITION).toString();

                //配下の葉の中に移動済みのデータが存在した場合
                if (flg.equals("1") || flg.equals("2")) {
                    //現在のノードを展開する
                    tree.expandPath(new TreePath(node.getPath()));
                    break;
                }
            }
        //後判定で現在のノードが最後の葉だった場合終了
        } while (!last.equals(node));
    }

    /**
     * <p>[概 要] 更新データのマージ処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param mode 0:左→右へ移動 1:右→左へ移動
     */
    private void margeData(int mode) {

        List selectCol;                   //選択データ格納配列
        List updateCol;                   //更新データ格納配列
        String selectScCd;                //選択データのサービスセンタCD
        String updateScCd;                //更新データのサービスセンタCD

        String selectTermGroupCd;         //選択中の端末グループＩＤ
        String selectTermGroupName;       //選択中の端末グループ名称

        //選択データの端末グループIDと名称を移動先のグループに更新
        if (mode == 1) {
            selectTermGroupCd = leftComboBox.getSelectedCode();
            selectTermGroupName = leftComboBox.getSelectedItem().toString();
        } else {
            selectTermGroupCd = rightComboBox.getSelectedCode();
            selectTermGroupName = rightComboBox.getSelectedItem().toString();
        }
        for (int cntLoop = 0; cntLoop < reserveData.size(); cntLoop++) {
            selectCol = (ArrayList)reserveData.get(cntLoop);
            selectCol.set(TERM_GROUP_ID_POSITION, new Long(Long.parseLong(selectTermGroupCd)));
            selectCol.set(TERM_GROUP_NAME_POSITION, selectTermGroupName);
            reserveData.set(cntLoop, selectCol);
        }

        //移動先が全監視区域が選択されていた場合
        if (mode == 1 && leftComboBox.getSelectedCode().equals("0")) {
            for (int cntLoop = 0; cntLoop < reserveData.size(); cntLoop++) {
                selectCol = (ArrayList)reserveData.get(cntLoop);
                selectScCd = ((Integer)selectCol.get(SC_CD_POSITION)).toString();
                //すでに移動済みの移動元データ（赤）を削除する
                if (selectCol.get(UPDATE_FLG_POSITION).equals("1")) {
                    for (int cntLoopInner = 0; cntLoopInner < updateData.size(); cntLoopInner++) {
                        updateCol = (ArrayList)updateData.get(cntLoopInner);
                        updateScCd = ((Integer)updateCol.get(SC_CD_POSITION)).toString();
                        if (selectScCd.equals(updateScCd)) {
                            updateData.remove(cntLoopInner);
                        }
                    }
                }
            }
        //更新対象データと追加データのマージ処理
        } else {
            //すでに移動済みの移動元データ（赤）を削除する
            for (int cntLoop = 0; cntLoop < reserveData.size(); cntLoop++) {
                selectCol = (ArrayList)reserveData.get(cntLoop);
                if (selectCol.get(UPDATE_FLG_POSITION).equals("2")) {
                    reserveData.remove(cntLoop);
                    cntLoop--;
                }
            }
            //マージ処理
            for (int cntLoop = 0; cntLoop < reserveData.size(); cntLoop++) {
                selectCol = (ArrayList)reserveData.get(cntLoop);
                selectScCd = ((Integer)selectCol.get(SC_CD_POSITION)).toString();
                //マージ中に更新データが0件になったかどうかをチェックする
                if (updateData.size() != 0) {
                    //更新データが存在する場合重複データがないかチェックする
                    for (int cntLoopInner = 0; cntLoopInner < updateData.size(); cntLoopInner++) {
                        updateCol = (ArrayList)updateData.get(cntLoopInner);
                        updateScCd = ((Integer)updateCol.get(SC_CD_POSITION)).toString();
                        if (selectScCd.equals(updateScCd)) {
                            //重複データが存在する場合更新データから削除
                            selectCol.set(UPDATE_FLG_POSITION, "0");
                            reserveData.set(cntLoop, selectCol);
                            updateData.remove(cntLoopInner);
                            break;
                        } else if (cntLoopInner == updateData.size() - 1) {
                            //重複データが存在しない場合更新データに追加
                            selectCol.set(UPDATE_FLG_POSITION, "1");
                            reserveData.set(cntLoop, selectCol);
                            updateData.add(selectCol);
                            break;
                        }
                    }
                //更新データがない場合無条件で追加
                } else {
                    selectCol.set(UPDATE_FLG_POSITION, "1");
                    reserveData.set(cntLoop, selectCol);
                    updateData.add(selectCol);
                }
            }
        }
    }

    /**
     * <p>[概 要] ビジネスオブジェクトをリストに変換します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param  detail ビジネスオブジェクト
     * @return ツリー構築用可変配列
     */
    private List boToArrayList(List detail) {
        //データ格納配列
        List dataList = new ArrayList();
        //行データ格納ビジネスオブジェクト
        SetupMonitorAreaMonitorTermBO rowBO = new SetupMonitorAreaMonitorTermBO();

        for (int cntLoop = 0; cntLoop < detail.size(); cntLoop++) {
            //行格納用配列
            List rowList = new ArrayList();
            //行データオブジェクト取得
            rowBO = (SetupMonitorAreaMonitorTermBO)detail.get(cntLoop);

            //ブロック支店CD
            rowList.add(new Integer(rowBO.getBlockCd()));
            //ブロック支店名称
            rowList.add(rowBO.getBlockName());
            //県域支店ＣＤ
            rowList.add(new Integer(rowBO.getPrefCd()));
            //県域支店名称
            rowList.add(rowBO.getPrefName());
            //サービスセンタＣＤ
            rowList.add(new Integer(rowBO.getScCd()));
            //サービスセンタ名称
            rowList.add(rowBO.getScName());
            //端末グループID
            rowList.add(new Long(rowBO.getTermGroupId()));
            //端末グループ名称
            rowList.add(rowBO.getTermGroupName());
            //更新フラグ(初期値)
            rowList.add("0");

            //行配列を格納
            dataList.add(rowList);
        }
        return dataList;
    }

    /**
     * <p>[概 要] リストをビジネスオブジェクトに変換します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param  areaList ツリー構築用可変配列
     * @return ビジネスオブジェクト
     */
    private List arrayListToBO(List areaList) {

        //行データ格納配列
        List dataList = new ArrayList();
        //作業用行データ格納配列
        List rowList = new ArrayList();

        for (int cntLoop = 0; cntLoop < areaList.size(); cntLoop++) {
            //行データ格納ビジネスオブジェクト
            SetupMonitorAreaMonitorTermBO rowBO = new SetupMonitorAreaMonitorTermBO();
            //行データ配列を取得
            rowList = (ArrayList)areaList.get(cntLoop);
            rowBO.setMonitorPtnCd(cp.getMonitorPtnCd());
            rowBO.setTermGroupId(((Long)rowList.get(TERM_GROUP_ID_POSITION)).longValue());
            rowBO.setBlockCd(((Integer)rowList.get(BLK_CD_POSITION)).intValue());
            rowBO.setPrefCd(((Integer)rowList.get(PREF_CD_POSITION)).intValue());
            rowBO.setScCd(((Integer)rowList.get(SC_CD_POSITION)).intValue());
            dataList.add(rowBO);
        }
        return dataList;
    }

    /**
     * <p>[概 要] 画面間パラメータを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param param 画面間パラメータオブジェクト
     */
    public void setParameter(TermManageCP param) {
        if (parentFrame == null) {
            parentFrame = param.getFrame();

            // 配信接続要求機能に画面オブジェクトを登録
            PublishingConnect.getInstance().addDispMonitorSttnMonitorTermChildCL(this);
        }
        cp = param;
    }

    /**
     * <p>[概 要] ダイアログのボタン押下結果を返すメソッドです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param answer ボタン押下結果
     */
    public void receiveDialogAnswer(int answer) {
        //CWK2-0131FC 修正開始
        //ウィンドウが初期表示かつウィンドウクローズ判定フラグがtrueの場合、ウィンドウを強制クローズする。
        if (nowFirstOpen && isWindowClose) {
            closeActionPerformed();
        }
        //CWK2-0131FC 修正終了

        //OKボタン押下時
        if (answer == DialogConstants.YES_OPTION && dialogProcessKind == null) {
            return;
        //NOボタン押下時
        } else if (answer == DialogConstants.NO_OPTION && dialogProcessKind == null) {
            return;
        //登録OKボタン押下時
        } else if (answer == DialogConstants.YES_OPTION && dialogProcessKind.equals("ent")) {
            entryArea();
        //その他
        } else {
            return;
        }
    }

    /**
     * <p>[概 要] ソート機能をしたコンボボックスのクラスです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
     *            使用するためには外部での同期が必要になります。</p>
     * <p>[環 境] J2SDK 1.4.2, Raspberry 1.3.7</p>
     * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
     * <p>$Revision: 1.1.1.1 $</p>
     * @author 平田 幸士
     */
    private final class SortComboBox extends BaseComboBox {

        /**
         * <p>[概 要] 指定されたインデックスのコンボボックスアイテムを返します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @param index インデックス
         * @return 指定されたインデックスのコンボボックスアイテム
         */
        public SortComboBoxItem getSortComboBoxItemAt(int index) {
            return (SortComboBoxItem) super.getItemAt(index);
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
     * @author 平田 幸士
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
         */
        public SortComboBoxItem(String view, String code) {

            super(view, code);
        }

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

            String comp1 = formatZeroGroupId(super.getCode());
            String comp2 = formatZeroGroupId(((BaseComboBoxItem) o).getCode());

            return comp1.compareTo(comp2);
        }

        /**
         * <p>[概 要] 0埋めされたグループＩＤを返します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @param code コード
         * @return 0埋めされたグループID
         */
        private String formatZeroGroupId(String code) {
            String strGroupId = "";
            if (code != null) {
                strGroupId = code.toString();
                while (strGroupId.length() < 16) {
                    strGroupId = "0" + strGroupId;
                }
            }
            return strGroupId;
        }
    }

    /**
     * <p>[概 要] ツリーレンダラインナークラスです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
     *            使用するためには外部での同期が必要になります。</p>
     * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
     * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
     * <p>$Revision: 1.1.1.1 $</p>
     * @author 上田 直樹
     */
    private final class AreaTreeCellRenderer extends JLabel implements TreeCellRenderer {

        /**
         * 履歴情報格納変数です。
         */
        private static final String rcsid = "$Id: SetupMonitorAreaMonitorTermCL.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

        /**
         * <p>[概 要] コンストラクタです。</p>
         * <p>[詳 細] 透過を許可します。</p>
         * <p>[備 考] 特にありません。</p>
         */
        public AreaTreeCellRenderer() {
            setOpaque(true);
        }

        /**
         * <p>[概 要] レンダリングされたツリーコンポーネントを返す。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @param  tree         レンダリングするツリー
         * @param  value        ノードの持つ値
         * @param  selected     選択されているかどうかのブール値
         * @param  expanded     展開されているかどうかのブール値
         * @param  leaf         葉かどうかのブール値
         * @param  row          行番号
         * @param  hasFocus     フォーカスを持っているかどうかのブール値
         * @return ツリーセルレンダラ
         */
        public Component getTreeCellRendererComponent (JTree tree,
                                                        Object value,
                                                        boolean selected,
                                                        boolean expanded,
                                                        boolean leaf,
                                                        int row,
                                                        boolean hasFocus) {

            //選択されている場合の設定
            if (selected) {
                // 背景色を深青色に設定
                setBackground(ScreenColorConstants.BACK_DEFAULT_SELECTED);
                // 文字色を白に設定
                setForeground(ScreenColorConstants.FORE_DEFAULT_SELECTED);
            } else {
                // 背景色を小麦色に設定
                setBackground(BaseColorConstants.BACK_TABLE_CELL);
                // 文字色を黒に設定
                setForeground(BaseColorConstants.FORE_WIDGETS);
            }

            //葉の設定
            if (leaf) {
                //ツリーデータが存在しないときの設定
                if (((DefaultMutableTreeNode)value).getLevel() == 1) {
                    setText(value.toString());

                //ツリーデータが存在するときの設定
                } else {
                    //ユーザーオブジェクトから"SC名称／端末グループ"を取得する
                    String scName = ((ArrayList)((DefaultMutableTreeNode)value).getUserObject())
                        .get(SC_NAME_POSITION).toString();
                    String tmName = ((ArrayList)((DefaultMutableTreeNode)value).getUserObject())
                        .get(TERM_GROUP_NAME_POSITION).toString();
                    setText(scName + "／" + tmName);

                    if (!selected) {
                        //移動済みの文字色の設定
                        if (((ArrayList)((DefaultMutableTreeNode)value).getUserObject())
                                .get(UPDATE_FLG_POSITION).toString().equals("1")) {
                            //移動先ならば文字色を赤に設定
                            setForeground(ScreenColorConstants.FORE_TEMPORARY_UPD);
                        } else if (((ArrayList)((DefaultMutableTreeNode)value).getUserObject())
                                .get(UPDATE_FLG_POSITION).toString().equals("2")) {
                            //移動元ならば文字色を青に設定
                            setForeground(ScreenColorConstants.FORE_TEMPORARY_DEL);
                        } else {
                            //それ以外は文字色を黒に設定
                            setForeground(BaseColorConstants.FORE_WIDGETS);
                        }
                    } else {
                        setForeground(ScreenColorConstants.FORE_DEFAULT_SELECTED);
                    }
                }
            //葉以外の設定
            } else {
                //各ノードの名称を設定する
                setText(value.toString());
            }
            return this;
        }
    }
}

/*
 * $Log: SetupMonitorAreaMonitorTermCL.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */
