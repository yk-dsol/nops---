package jp.co.ntt_f.ops.client.monitoring.termmanage.setuptarget.dispmonitorareamesrinfocustterm;

import java.awt.Component;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.ArrayList;
import java.util.List;

import javax.swing.ImageIcon;
import javax.swing.JLabel;
import javax.swing.JScrollPane;
import javax.swing.JTree;
import javax.swing.SwingUtilities;
import javax.swing.tree.DefaultMutableTreeNode;
import javax.swing.tree.DefaultTreeModel;
import javax.swing.tree.TreeCellRenderer;
import javax.swing.tree.TreePath;
import javax.swing.tree.TreeSelectionModel;

import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
//CWK2-0044SP 追加開始
import jp.co.ntt_f.ops.client.base.control.ClientCommonInfo;
//CWK2-0044SP 追加終了
import jp.co.ntt_f.ops.client.base.gui.adapter.CloseButtonActionAdapter;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseButton;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseLabel;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseMenuItem;
import jp.co.ntt_f.ops.client.base.gui.widgets.BasePanel;
import jp.co.ntt_f.ops.client.base.gui.widgets.BasePopupMenu;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseTree;
import jp.co.ntt_f.ops.client.base.util.ClientUtil;
import jp.co.ntt_f.ops.client.common.constants.BaseColorConstants;
import jp.co.ntt_f.ops.client.common.constants.ClientCommonPathConstants;
import jp.co.ntt_f.ops.client.common.constants.ScreenColorConstants;
import jp.co.ntt_f.ops.client.monitoring.base.AbstractMonitoringFrame;
import jp.co.ntt_f.ops.client.monitoring.common.termmanage.cp.TermManageCP;
import jp.co.ntt_f.ops.client.monitoring.termmanage.setuptarget.setupalarmconfirmmesrinfocustterm.SetupAlarmConfirmMesrInfoCustTermCL;
import jp.co.ntt_f.ops.client.monitoring.termmanage.setuptarget.setupmonitorareamesrinfocustterm.SetupMonitorAreaMesrInfoCustTermCL;
import jp.co.ntt_f.ops.client.monitoring.termmanage.termmanage.dispmonitorequip.DispMonitorEquipCL;
import jp.co.ntt_f.ops.client.monitoring.termmanage.termmanage.setupnewequipmonitor.SetupNewEquipMonitorCL;
import jp.co.ntt_f.ops.client.support.general.menuindicator.menuindicator.MenuIndicatorCL;
import jp.co.ntt_f.ops.common.constants.GyoukakuFlgConstants;
//CWK2-0044SP 追加開始
import jp.co.ntt_f.ops.common.constants.KansiFlagConstants;
//CWK2-0044SP 追加終了
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.message.cs.termmanage.setuptarget.dispmonitorareamesrinfocustterm.DispMonitorAreaMesrInfoCustTermBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 監視区域表示(災対・情報表示・お客様監視)機能の端末管理画面クラスです。</p>
 * <p>[詳 細] 常駐パスの同期処理を行っています。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/03/27 CWK2-0044SP 対応。
 *            2006/04/27 CWK2-0139FC 対応。
 *            2006/08/23 CWK2-0127MA 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 八木橋 学
 * @author 2006/03/27 上間 祐芳 CWK2-0044SP 非統制端末の基本監視区域表示廃止
 * @author 2006/04/27 上間 祐芳 CWK2-0139FC 初期情報取得失敗時画面を強制クローズ
 * @author 2006/08/23 西村 正英 CWK2-0127MA 二重押下防止対応
 * @see AbstractMonitoringFrame
 */
public final class DispMonitorAreaMesrInfoCustTermCL extends AbstractMonitoringFrame {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: DispMonitorAreaMesrInfoCustTermCL.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * 電文IDです。
     */
    public static final String MESSAGE_ID = "AB0020";

    /**
     * 機能IDです。
     */
    public static final String FUNCTION_ID = "B030200";

    /**
     * 画面名称です。
     */
    public static final String FUNCTION_NAME = "監視区域表示（災対・情報表示・お客様監視）";

    //CWK2-0044SP 追加開始
    /**
     * 基本監視が全国区の端末で区域未登録時の表示文字列です。
     */
    private static final String[] ZERO_BASIC_TERMINAL_NOTHING_MESSAGE = {
            "■■■監視対象設定機能において、監視対象とするエリア、ビルが設定されていない為、■■■",
            "■■■警報表示されません。　　　　　　　　　　　　　　　　　　　　　　　　　　　■■■"};
    //CWK2-0044SP 追加終了

    /**
     * 区域未登録時の表示文字列です。
     */
    private static final String NOTHING_MESSAGE = "■■■■■■■■■■■■■ 現在監視区域は設定されていません ■■■■■■■■■■■■■";

    /**
     * ツリーのルートの文字列を格納する変数です。
     */
    private String strRoot = "";

    /**
     * 処理IDです。
     */
    private static final String INIT_PROCESS_ID = "init";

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
     * ビルＩＤ添字定数です。
     */
    private static final int BUILDING_ID_POSITION = 6;

    /**
     * ビル名称添字定数です。
     */
    private static final int BUILDING_NAME_POSITION = 7;

    /**
     * 業拡名称添字定数です。
     */
    private static final int EXBIZ_NAME_POSITION = 8;

    /**
     * 業拡名称添字定数です。
     */
    private static final int GYOKAKU_FLG_POSITION = 9;

    /**
     * 親フレームのオブジェクトです。
     */
    private AbstractMonitoringFrame parentFrame = null;

    // CWK2-0127MA 追加開始
    /**
     * 監視区域設定（災対・情報表示・お客様監視）画面のインスタンスです。
     */
    private SetupMonitorAreaMesrInfoCustTermCL smaCL;

    /**
     * 警報確認設定（災対・情報表示・お客様監視）画面のインスタンスです。
     */
    private SetupAlarmConfirmMesrInfoCustTermCL sacctCL;

    /**
     * 新設中設備監視設定画面のインスタンスです。
     */
    private SetupNewEquipMonitorCL snemtCL;
    // CWK2-0127MA 追加終了

    /**
     * メインパネルです。
     */
    private BasePanel mainPanel = null;

    /**
     * 監視区域ツリーです。
     */
    private BaseTree areaTree = null;

    /**
     * 監視区域フレームスクロールペインです。
     */
    private JScrollPane areaTreeSp = null;

    /**
     * ■(赤)ラベルです。
     */
    private BaseLabel redSquareLabel = null;

    /**
     * ■(青)ラベルです。
     */
    private BaseLabel blueSquareLabel = null;

    /**
     * 業拡有りラベルです。
     */
    private BaseLabel gyokakuOnLabel = null;

    /**
     * 業拡無しラベルです。
     */
    private BaseLabel gyokakuOffLabel = null;

    /**
     * 閉じるボタンです。
     */
    private BaseButton closeButton = null;

    /**
     * ポップアップメニューです。
     */
    private BasePopupMenu popupMenu = null;

    /**
     * 右クリックで選択されたビルIDです。
     */
    private String selectedBillId = null;

    /**
     * 右クリックで選択されたブロック支店CDです。
     */
    private int selectedBlockCd = NullValueConstants.INT_NULL;

    /**
     * 画面間パラメータです。
     */
    private TermManageCP cp = null;

    /**
     * リクエスト用のビジネスオブジェクトです。
     */
    private DispMonitorAreaMesrInfoCustTermBO reqMessage = null;

    /**
     * レスポンス用のビジネスオブジェクトです。
     */
    private DispMonitorAreaMesrInfoCustTermBO resMessage = null;

    /**
     * 区域設定ボタンです。
     */
    private BaseButton btnSetupArea = null;

    /**
     * 警報確認設定ボタンです。
     */
    private BaseButton btnSetupAlarmConf = null;

    /**
     * 新設中設定ボタンです。
     */
    private BaseButton btnSetupNewEquip = null;

    /**
     *
     * 監視区域ツリーオブジェクトです。
     */
    private DefaultMutableTreeNode areaNodeRoot = new DefaultMutableTreeNode("ROOT");

    /**
     * 監視区域ツリーデータ配列オブジェクトです。
     */
    private List areaArray = new ArrayList();

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(DispMonitorAreaMesrInfoCustTermCL.class);

    //CWK2-0139FC 修正開始
    /**
     * 初回表示時判定フラグ（executeInfoDispが最初によばれる時にfalseにする）
     */
    private boolean nowFirstOpen = true;

    /**
     * ウィンドウクローズ判定フラグ
     */
    private boolean isWindowClose = false;
    //CWK2-0139FC 修正終了

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public DispMonitorAreaMesrInfoCustTermCL() {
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
        //画面サイズを設定
        this.setBounds(ClientUtil.getKeepRectangle(FUNCTION_ID, 546, 429));
        //パネルを設定
        this.setContentPane(getMainPanel());
        //端末ごとのタイトルを取得
        this.setTitle(FUNCTION_NAME);
        this.setContentPane(getMainPanel());
        this.setVisible(true);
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
            mainPanel.add(getAreaTree(), null);
            mainPanel.add(getCloseButton(), null);
            mainPanel.add(getGyokakuOnLabel(), null);
            mainPanel.add(getRedSquareLabel(), null);
            mainPanel.add(getBlueSquareLabel(), null);
            mainPanel.add(getGyokakuOffLabel(), null);
            mainPanel.add(getBaseButton(), null);
            mainPanel.add(getBaseButton1(), null);
            mainPanel.add(getBaseButton2(), null);
        }
        return mainPanel;
    }

    /**
     * <p>[概 要] 監視区域ツリーを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return   監視エリアツリー
     */
    private JScrollPane getAreaTree() {
        if (areaTreeSp == null) {
            areaTree = new BaseTree(areaNodeRoot);
            areaTree.expandRow(0);
            AreaTreeCellRenderer renderer = new AreaTreeCellRenderer();
            areaTree.setCellRenderer(renderer);
            areaTree.getSelectionModel().setSelectionMode(TreeSelectionModel.SINGLE_TREE_SELECTION);
            areaTreeSp = new JScrollPane(areaTree);
            areaTreeSp.setBounds(10, 35, 520, 326);
            //葉ノードにマウスリスナーを追加する
            areaTree.addMouseListener(new MouseAdapter() {
                public void mouseClicked(MouseEvent e) {
                    boolean clickFlg = false;

                    //右クリックが押された場合
                    if (e.getModifiers() == MouseEvent.BUTTON3_MASK) {
                        clickFlg = true;
                    //Shift + 右クリック、Ctrl + 右クリック、Alt + 右クリックが押下された場合
                    } else if ((e.getModifiers() & MouseEvent.BUTTON3_MASK) != 0) {
                        if (e.isShiftDown() || e.isControlDown() || e.isAltDown()) {
                            clickFlg = true;
                        }
                    }

                    //上記の判定処理でtrueの場合
                    if (clickFlg) {
                        int rowNum = areaTree.getRowForLocation(e.getX(), e.getY());
                        //選択されていない場合(-1)、もしくはルートノードを選択(右クリック)した場合(0)は何も処理を行わない
                        if (rowNum > 0) {
                            TreePath selectPath = areaTree.getPathForLocation(e.getX(), e.getY());
                            areaTree.setSelectionPath(selectPath);
                            DefaultMutableTreeNode selectNode =
                                (DefaultMutableTreeNode)selectPath.getLastPathComponent();
                            if (selectNode.isLeaf()) {
                                //葉からレコードを取り出す
                                ArrayList leafList = (ArrayList)selectNode.getUserObject();
                                //選択されたビルIDを設定
                                selectedBillId = leafList.get(BUILDING_ID_POSITION).toString();
                                //選択されたブロック支店CDを設定
                                selectedBlockCd = ((Integer)leafList.get(BLK_CD_POSITION)).intValue();
                                //ポップアップメニューコンポーネントを生成する
                                getPopupMenu();
                                //ポップアップメニューを表示する
                                popupMenu.show(
                                                areaTree,
                                                e.getX(),
                                                e.getY()
                                              );
                            }
                        }
                    }
                }
            });
        }
        return areaTreeSp;
    }

    /**
     * <p>[概 要] 区域設定ボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return   区域設定ボタン
     */
    private BaseButton getBaseButton() {
        if (btnSetupArea == null) {
            btnSetupArea = new BaseButton();
            btnSetupArea.setLocation(10, 5);
            btnSetupArea.setText("区域設定");
            btnSetupArea.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {
                    btnSetupAreaActionPerformed();
                }
            });
        }
        return btnSetupArea;
    }

    /**
     * <p>[概 要] 警報確認設定ボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return   警報確認設定ボタン
     */
    private BaseButton getBaseButton1() {
        if (btnSetupAlarmConf == null) {
            btnSetupAlarmConf = new BaseButton();
            btnSetupAlarmConf.setLocation(130, 5);
            btnSetupAlarmConf.setText("警報確認設定");
            btnSetupAlarmConf.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {
                    btnSetupAlarmConfActionPerformed();
                }
            });
        }
        return btnSetupAlarmConf;
    }

    /**
     * <p>[概 要] 新設中設定ボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return   新設中設定ボタン
     */
    private BaseButton getBaseButton2() {
        if (btnSetupNewEquip == null) {
            btnSetupNewEquip = new BaseButton();
            btnSetupNewEquip.setLocation(250, 5);
            btnSetupNewEquip.setText("新設中設定");
            btnSetupNewEquip.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {
                    btnSetupNewEquipActionPerformed();
                }
            });
        }
        return btnSetupNewEquip;
    }

    /**
     * <p>[概 要] 配列データからツリーノードを作成して返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param    data 監視区域情報
     * @return   監視区域構成ルートノード
     */
    private DefaultMutableTreeNode makeTree(List data) {

        List record;                                          //監視エリア情報のString配列
        int beforeBlockCd   = NullValueConstants.INT_NULL;   //前レコードのブロック支店コード
        int beforePrefCd    = NullValueConstants.INT_NULL;   //前レコードの県域支店コード
        int beforeSCCd      = NullValueConstants.INT_NULL;   //前レコードのサービスセンタコード

        DefaultMutableTreeNode nodeLeaf;    //ビルリーフ
        DefaultMutableTreeNode nodeSC;      //SCノード
        DefaultMutableTreeNode nodePref;    //県域ノード
        DefaultMutableTreeNode nodeBlock;   //ブロックノード
        DefaultMutableTreeNode nodeArea;    //エリアノード

        nodeSC    = new DefaultMutableTreeNode();
        nodePref  = new DefaultMutableTreeNode();
        nodeBlock = new DefaultMutableTreeNode();
        nodeArea  = new DefaultMutableTreeNode();

        if (MHH.isDebug()) {
            MHH.debug("データ取得件数" + data.size() + "件");
        }
        //CWK2-0044SP 修正開始
        //if (data.size() == 0) {
        //    //該当データ無しのメッセージを出力
        //    nodeArea = new DefaultMutableTreeNode(NOTHING_MESSAGE);
        //} else {
            for (int cntLoop = 0; cntLoop < data.size(); cntLoop++) {
                //監視区域レコードを取得
                record = (ArrayList)data.get(cntLoop);
                //葉ノードを生成
                nodeLeaf = new DefaultMutableTreeNode(record);
                //先頭レコードの時は全てのノード生成
                if (cntLoop == 0) {
                    nodeSC      = new DefaultMutableTreeNode(record.get(SC_NAME_POSITION));
                    nodePref    = new DefaultMutableTreeNode(record.get(PREF_NAME_POSITION));
                    nodeBlock   = new DefaultMutableTreeNode(record.get(BLK_NAME_POSITION));
                    nodeArea    = new DefaultMutableTreeNode("■監視区域■");
                    nodeSC.add(nodeLeaf);
                // 前レコードとサービスセンタ名称(コード)が異なるとき
                } else if (beforeSCCd != ((Integer)record.get(SC_CD_POSITION)).intValue()) {
                    nodePref.add(nodeSC);
                    nodeSC = new DefaultMutableTreeNode(record.get(SC_NAME_POSITION));
                    nodeSC.add(nodeLeaf);
                    //前レコードと県域名称(コード)が異なる時
                    if (beforePrefCd != ((Integer)record.get(PREF_CD_POSITION)).intValue()) {
                        nodeBlock.add(nodePref);
                        nodePref = new DefaultMutableTreeNode(record.get(PREF_NAME_POSITION));
                        nodePref.add(nodeSC);
                        //前レコードとブロック名称(コード)が異なる時
                        if (beforeBlockCd != ((Integer)record.get(BLK_CD_POSITION)).intValue()) {
                            nodeArea.add(nodeBlock);
                            nodeBlock = new DefaultMutableTreeNode(record.get(BLK_NAME_POSITION));
                            nodeBlock.add(nodePref);
                        //前レコードとブロック名称(コード)が同じ時
                        } else {
                            nodeBlock.add(nodePref);
                        }
                    //前レコードと県域名称が同じ時
                    } else {
                        nodePref.add(nodeSC);
                    }
                //前レコードとサービスセンタ名称が同じ時
                } else {
                    nodeSC.add(nodeLeaf);
                }
                //ブロック支店CDと県域支店CDを保持
                beforeBlockCd = ((Integer)record.get(BLK_CD_POSITION)).intValue();
                beforePrefCd  = ((Integer)record.get(PREF_CD_POSITION)).intValue();
                beforeSCCd    = ((Integer)record.get(SC_CD_POSITION)).intValue();
            }
            //最後のノードを生成
            nodePref.add(nodeSC);
            nodeBlock.add(nodePref);
            nodeArea.add(nodeBlock);
        //}
        //CWK2-0044SP 修正終了
        return nodeArea;
    }

    /**
     * <p>[概 要] ■(赤)ラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return  ■(赤)ラベル
     */
    private BaseLabel getRedSquareLabel() {
        if (redSquareLabel == null) {
            redSquareLabel = new BaseLabel("■");
            redSquareLabel.setForeground(ScreenColorConstants.FORE_GYOKAKU_ON);
            redSquareLabel.setBounds(10, 363, 17, 15);
        }
        return redSquareLabel;
    }

    /**
     * <p>[概 要] ■(青)ラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return  ■(青)ラベル
     */
    private BaseLabel getBlueSquareLabel() {
        if (blueSquareLabel == null) {
            blueSquareLabel = new BaseLabel("■");
            blueSquareLabel.setForeground(ScreenColorConstants.FORE_GYOKAKU_OFF);
            blueSquareLabel.setBounds(10, 380, 17, 15);
        }
        return blueSquareLabel;
    }

    /**
     * <p>[概 要] 業拡有りラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return   業拡有りラベル
     */
    private BaseLabel getGyokakuOnLabel() {
        if (gyokakuOnLabel == null) {
            gyokakuOnLabel = new BaseLabel("：業拡有り");
            gyokakuOnLabel.setBounds(22, 363, 69, 15);
        }
        return gyokakuOnLabel;
    }

    /**
     * <p>[概 要] 業拡無しラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return   業拡無しラベル
     */
    private BaseLabel getGyokakuOffLabel() {
        if (gyokakuOffLabel == null) {
            gyokakuOffLabel = new BaseLabel("：業拡無し");
            gyokakuOffLabel.setBounds(22, 380, 69, 15);
        }
        return gyokakuOffLabel;
    }

    /**
     * <p>[概 要] 閉じるボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return   閉じるボタン
     */
    private BaseButton getCloseButton() {
        if (closeButton == null) {
            closeButton = new BaseButton();
            closeButton.setLocation(420, 367);
            closeButton.setText("閉じる");
            closeButton.addActionListener(new CloseButtonActionAdapter(this));
        }
        return closeButton;
    }

    /**
     * <p>[概 要] ポップアップメニューを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return   右クリックした場合に表示されるメニュー
     */
    private BasePopupMenu getPopupMenu() {
        if (popupMenu == null) {
            BaseMenuItem dispAreaMenu = new BaseMenuItem();
            dispAreaMenu.setText("設備一覧表示");
            dispAreaMenu.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {
                    dispAreaActionPerformed(e);
                }
            });
            popupMenu = new BasePopupMenu();
            popupMenu.add(dispAreaMenu);
        }
        return popupMenu;
    }

    /**
     * <p>[概 要] 監視区域設定画面へ遷移します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void btnSetupAreaActionPerformed() {
        // CWK2-0127MA 追加開始
        // 監視区域設定（災対・情報表示・お客様監視）画面が表示不可能な場合
        if (!isShowChildFrame()) {
            return;
        }
        // CWK2-0127MA 追加終了
        cp = new TermManageCP();
        this.setEnabled(false);
        cp.setFrame(this);
        // CWK2-0127MA 修正開始
//        SetupMonitorAreaMesrInfoCustTermCL smaCL = new SetupMonitorAreaMesrInfoCustTermCL();
        smaCL = new SetupMonitorAreaMesrInfoCustTermCL();
        // CWK2-0127MA 修正終了
        smaCL.setParameter(cp);
        smaCL.setVisible(true);
        smaCL.getInitInfomation();
    }

    /**
     * <p>[概 要] 警報確認設定画面へ遷移します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void btnSetupAlarmConfActionPerformed() {
        // CWK2-0127MA 追加開始
        // 警報確認設定（災対・情報表示・お客様監視）画面が表示不可能な場合
        if (!isShowChildFrame()) {
            return;
        }
        // CWK2-0127MA 追加終了
        cp = new TermManageCP();
        this.setEnabled(false);
        cp.setFrame(this);
        // CWK2-0127MA 修正開始
//        SetupAlarmConfirmMesrInfoCustTermCL sacctCL = new SetupAlarmConfirmMesrInfoCustTermCL();
        sacctCL = new SetupAlarmConfirmMesrInfoCustTermCL();
        // CWK2-0127MA 修正終了
        sacctCL.setParameter(cp);
        sacctCL.setVisible(true);
        sacctCL.getInitInfomation();
    }

    /**
     * <p>[概 要] 新設中設定画面へ遷移します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void btnSetupNewEquipActionPerformed() {
        // CWK2-0127MA 追加開始
        // 新設中設備監視設定画面が表示不可能な場合
        if (!isShowChildFrame()) {
            return;
        }
        // CWK2-0127MA 追加終了
        cp = new TermManageCP();
        this.setEnabled(false);
        cp.setFrame(this);
        // CWK2-0127MA 修正開始
//        SetupNewEquipMonitorCL snemtCL = new SetupNewEquipMonitorCL();
        snemtCL = new SetupNewEquipMonitorCL();
        // CWK2-0127MA 修正終了
        snemtCL.setParameter(cp);
        snemtCL.setVisible(true);
        snemtCL.getInitInfomation();
    }

    /**
     * <p>[概 要] 設備一覧表示コンテキストメニュー押下処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param  e　右クリックイベント
     */
    private void dispAreaActionPerformed(ActionEvent e) {
        TermManageCP param = new TermManageCP();
        param.setBuildId(selectedBillId);  // ビルIDをセット
        param.setBlockCd(selectedBlockCd); // ブロック支店ＣＤをセット
        param.setFrame(this);
        setEnabled(false);
        DispMonitorEquipCL dmec = new DispMonitorEquipCL();
        if (MHH.isDebug()) {
            MHH.debug("監視設備表示画面への受け渡し項目");
            MHH.debug("ビルID：" + selectedBillId);
        }
        dmec.setVisible(true);
        dmec.setParameter(param);
        dmec.getInitInfomation();
    }

    /**
     * <p>[概 要] 子画面を表示できるかどうかを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0127MA 対応により追加。</p>
     * @return 子画面を表示できる場合は true、そうでなければ false
     */
    private boolean isShowChildFrame() {
        // 監視区域設定（災対・情報表示・お客様監視）画面が表示中又は表示処理中／終了処理中の場合
        if (smaCL != null && smaCL.isDisplayable()) {
            return false;
        }

        // 警報確認設定（災対・情報表示・お客様監視）画面が表示中又は表示処理中／終了処理中の場合
        if (sacctCL != null && sacctCL.isDisplayable()) {
            return false;
        }

        // 新設中設備監視設定画面が表示中又は表示処理中／終了処理中の場合
        if (snemtCL != null && snemtCL.isDisplayable()) {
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
        //メニューインジケータの単一起動制御開放
        MenuIndicatorCL.getInstance().menuReturn(FUNCTION_ID);
        //メニューインジケータをアクティブにする
        MenuIndicatorCL.getInstance().toFront();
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
        reqMessage = new DispMonitorAreaMesrInfoCustTermBO();
        //電文IDの設定
        reqMessage.setMessageId(MESSAGE_ID);
        //処理Idの設定
        reqMessage.setProcessId(INIT_PROCESS_ID);
        // 初期情報取得処理を非同期で行うスレッド
        DispMonitorAreaMesrInfoCustTermEventThread thread =
            new DispMonitorAreaMesrInfoCustTermEventThread(this, reqMessage);
        thread.start();
    }

    /**
     * <p>[概 要] 結果電文の反映処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param    newResMessage 結果電文
     */
    protected void executeInfoDisp(DispMonitorAreaMesrInfoCustTermBO newResMessage) {
        //CWK2-0139FC 修正開始
        //ウィンドウが初期表示の場合のみフラグにfalseを設定する。
        if (nowFirstOpen) {
            nowFirstOpen = false;
        }
        //CWK2-0139FC 修正終了

        //結果電文取得
        resMessage = newResMessage;
        //初期情報反映
        if (resMessage.getProcessId().equals(INIT_PROCESS_ID)) {
            //ツリーに詳細データを格納
            areaArray = boToArrayList(resMessage.getDetailTree());

            // 基本監視時のボタン制御
            if (areaArray.size() <= 0 || resMessage.getKansiFlg() == 2) {
                btnSetupNewEquip.setEnabled(false);
                btnSetupAlarmConf.setEnabled(false);
            // 個別監視時のボタン制御
            } else {
                btnSetupAlarmConf.setEnabled(true);
                btnSetupNewEquip.setEnabled(true);
            }

            SwingUtilities.invokeLater(new Runnable() {
                public void run() {
                    //ツリーに反映
                    dispTree();
                }
            });
        }
    }

    /**
     * <p>[概 要] ビジネスオブジェクトをリストに変換します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param    detail ビジネスオブジェクト
     * @return   ツリー構築用可変配列
     */
    private List boToArrayList(List detail) {
        //データ格納配列
        List dataList = new ArrayList();
        //行データ格納ビジネスオブジェクト
        DispMonitorAreaMesrInfoCustTermBO rowBO = new DispMonitorAreaMesrInfoCustTermBO();

        for (int cntLoop = 0; cntLoop < detail.size(); cntLoop++) {
            //行格納用配列
            List rowList = new ArrayList();
            //行データオブジェクト取得
            rowBO = (DispMonitorAreaMesrInfoCustTermBO)detail.get(cntLoop);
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
            //ビルID
            rowList.add(rowBO.getBillId());
            //ビル名称
            rowList.add(rowBO.getBillName());
            //ビル資産管理会社
            rowList.add(rowBO.getSisnkaiName());
            //業拡用監視フラグ
            rowList.add(new Integer(rowBO.getGykknsFlg()));
            //行配列を格納
            dataList.add(rowList);
        }
        return dataList;
    }

    /**
     * <p>[概 要] ツリー反映処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void dispTree() {

        //ツリーを全て消去する
        areaNodeRoot.removeAllChildren();
        //CWK2-0044SP 修正開始
        //areaNodeRoot.add(makeTree(areaArray));
        if (areaArray.size() == 0) {
            ClientCommonInfo clientInfo = ClientCommonInfo.getInstance();
            if (clientInfo.isAllAreasClient() && resMessage.getKansiFlg() == KansiFlagConstants.BASIC) {
                //全国区の端末で監視区域が未登録時
                areaNodeRoot.add(new DefaultMutableTreeNode(ZERO_BASIC_TERMINAL_NOTHING_MESSAGE[0]));
                areaNodeRoot.add(new DefaultMutableTreeNode(ZERO_BASIC_TERMINAL_NOTHING_MESSAGE[1]));
            } else {
                //該当データ無しのメッセージを出力
                areaNodeRoot.add(new DefaultMutableTreeNode(NOTHING_MESSAGE));
            }
            //ツリーはメッセージ出力のみになるのでツリーを非活性化する
            areaTree.setEnabled(false);          //ツリーを非活性
        } else {
            if (!areaTree.isEditable()) {
                areaTree.setEnabled(true);          //ツリーを活性
            }
            //ツリーを作成する
            areaNodeRoot.add(makeTree(areaArray));
        }
        //CWK2-0044SP 修正終了

        //監視区域ツリーをリロードする
        ((DefaultTreeModel)areaTree.getModel()).reload();
        //「■監視区域■」ノードを展開する
        areaTree.expandRow(0);
    }

    /**
     * <p>[概 要] 画面を非活性制御します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    protected void setErrorEnabled() {
        //CWK2-0139FC 修正開始
        isWindowClose = true;  //ウィンドウクローズ判定フラグに閉じる設定する。
        //CWK2-0139FC 修正終了

        if (areaTree != null) {
            areaTree.setEnabled(false);          //ツリーを非活性
            btnSetupArea.setEnabled(false);
            btnSetupAlarmConf.setEnabled(false);
            btnSetupNewEquip.setEnabled(false);
        }
    }

    /**
     * <p>[概 要] 画面情報をクリアします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    protected void frameClear() {

        areaArray = new ArrayList();
        strRoot = "";
        //CWK2-0044SP 修正開始
        //dispTree();
        //ツリーを全て消去する
        areaNodeRoot.removeAllChildren();

        //該当データ無しのメッセージを出力
        areaNodeRoot.add(new DefaultMutableTreeNode(""));

        //監視区域ツリーをリロードする
        ((DefaultTreeModel)areaTree.getModel()).reload();
        //CWK2-0044SP 修正終了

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
        }
        cp = param;
    }

    /**
     * <p>[概 要] ダイアログボタン押下結果を返すメソッドです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param    answer ボタン押下結果
     */
    public void receiveDialogAnswer(int answer) {
        //CWK2-0139FC 修正開始
        //ウィンドウが初期表示かつウィンドウクローズ判定フラグがtrueの場合、ウィンドウを強制クローズする。
        if (nowFirstOpen && isWindowClose) {
            closeActionPerformed();
        }
        //CWK2-0139FC 修正終了
        closeButton.requestFocus();
    }

    /**
     * <p>[概 要] ツリーレンダラインナーインナークラスです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
     *            使用するためには外部での同期が必要になります。</p>
     * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
     */
    private final class AreaTreeCellRenderer extends JLabel implements TreeCellRenderer {

        /**
         * 履歴情報格納変数です。
         */
        private static final String rcsid = "$Id: DispMonitorAreaMesrInfoCustTermCL.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

        /**
         * <p>[概 要] コンストラクタです。</p>
         * <p>[詳 細] 透過を許可します。</p>
         * <p>[備 考] 特にありません。</p>
         */
        public AreaTreeCellRenderer() {
            setOpaque(true);
        }

        /**
         * <p>[概 要] レンダリングされたツリーコンポーネントを返します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @param    tree         レンダリングするツリー
         * @param    value        ノードの持つ値
         * @param    selected     選択されているかどうかのブール値
         * @param    expanded     展開されているかどうかのブール値
         * @param    leaf         葉かどうかのブール値
         * @param    rowNum       行番号
         * @param    hasFocus     フォーカスを持っているかどうかのブール値
         * @return   ツリーセルレンダラ
         */
        public Component getTreeCellRendererComponent(JTree tree,
                                                       Object value,
                                                       boolean selected,
                                                       boolean expanded,
                                                       boolean leaf,
                                                       int rowNum,
                                                       boolean hasFocus) {

            /**
             * アイコンのURL。
             */
            final String onIconPath  = ClientCommonPathConstants.IMAGE_PATH
                                        + ClientUtil.FILE_SEPARATOR
                                        + "GyokakuOnIcon.gif";

            final String offIconPath = ClientCommonPathConstants.IMAGE_PATH
                                        + ClientUtil.FILE_SEPARATOR
                                        + "GyokakuOffIcon.gif";

            //葉の設定
            if (leaf) {
                //ツリーデータが存在しないときの設定
                if (((DefaultMutableTreeNode)value).getLevel() == 1) {
                    setText(value.toString());
                    setForeground(BaseColorConstants.FORE_WIDGETS);

                //ツリーデータが存在するときの設定
                } else {
                    //葉からレコードを取り出す
                    ArrayList leafList = (ArrayList)((DefaultMutableTreeNode)value).getUserObject();

                    //ユーザーオブジェクトから"ビル名称／ビル資産管理会社"を取得する
                    String buildName  = leafList.get(BUILDING_NAME_POSITION).toString();
                    String exbizName  = leafList.get(EXBIZ_NAME_POSITION).toString();
                    int   gyokakuFlg  = ((Integer)leafList.get(GYOKAKU_FLG_POSITION)).intValue();

                    if (!exbizName.equals("")) {
                        setText(buildName + "／" + exbizName);
                    } else {
                        setText(buildName);
                    }

                    //アイコンの設定
                    if (gyokakuFlg == GyoukakuFlgConstants.FLAG_ON) {
                        //業拡ならばアイコンを設定する
                        setIcon(new ImageIcon(onIconPath));
                    } else {
                        //業拡でなければアイコンはなし
                        setIcon(new ImageIcon(offIconPath));
                    }
                }
            //葉以外の設定
            } else {
                //各ノードの名称を設定する
                setText(value.toString());
                //アイコンはなし
                setIcon(null);
            }

            //選択されている場合の設定
            if (selected) {
                //背景色を青に設定
                setBackground(ScreenColorConstants.BACK_DEFAULT_SELECTED);
                //文字色を白に設定
                setForeground(ScreenColorConstants.FORE_DEFAULT_SELECTED);

            //選択されていない場合
            } else {
                //背景色を小麦色に設定
                setBackground(BaseColorConstants.BACK_TABLE_CELL);
                //文字色を黒に設定
                setForeground(BaseColorConstants.FORE_WIDGETS);
            }
            return this;
        }
    }
}

/*
 * $Log: DispMonitorAreaMesrInfoCustTermCL.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */