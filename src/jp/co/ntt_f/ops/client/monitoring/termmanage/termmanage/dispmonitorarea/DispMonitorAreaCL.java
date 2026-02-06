package jp.co.ntt_f.ops.client.monitoring.termmanage.termmanage.dispmonitorarea;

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
import javax.swing.tree.DefaultMutableTreeNode;
import javax.swing.tree.DefaultTreeModel;
import javax.swing.tree.TreeCellRenderer;
import javax.swing.tree.TreePath;
import javax.swing.tree.TreeSelectionModel;

import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.client.base.control.ClientCommonInfo;
import jp.co.ntt_f.ops.client.base.gui.adapter.CloseButtonActionAdapter;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseButton;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseDialog;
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
import jp.co.ntt_f.ops.client.monitoring.termmanage.alarmpublishing.publishingconnect.PublishingConnect;
import jp.co.ntt_f.ops.client.monitoring.termmanage.termmanage.dispmonitorequip.DispMonitorEquipCL;
import jp.co.ntt_f.ops.client.monitoring.termmanage.termmanage.dispmonitorsetupsttncustterm.DispMonitorSetupSttnCustTermCL;
import jp.co.ntt_f.ops.client.monitoring.termmanage.termmanage.dispmonitorsttnmonitorterm.DispMonitorSttnMonitorTermCL;
import jp.co.ntt_f.ops.client.monitoring.termmanage.termmanage.setupmonitorpattern.SetupMonitorPatternCL;
import jp.co.ntt_f.ops.client.support.general.menuindicator.menuindicator.MenuIndicatorCL;
import jp.co.ntt_f.ops.common.constants.GyoukakuFlgConstants;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.common.constants.UserDivCdConstants;
import jp.co.ntt_f.ops.message.cs.termmanage.termmanage.dispmonitorarea.DispMonitorAreaBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 監視区域表示機能の端末管理画面クラスです。</p>
 * <p>[詳 細] 常駐パスの同期処理を行っています。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/03/23 CWK2-0029SP 対応。
 *            2006/03/27 CWK2-0042SP 対応。
 *            2006/04/25 CWK2-0125FC 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 後藤 正樹
 * @author 2006/03/23 瀧宮 善正 CWK2-0029SP バグ修正
 * @author 2006/03/27 上間 祐芳 CWK2-0042SP 非統制端末の基本監視区域表示廃止
 * @author 2006/04/25 上間 祐芳 CWK2-0125FC 初期情報取得失敗時画面を強制クローズ
 */
public final class DispMonitorAreaCL extends AbstractMonitoringFrame {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: DispMonitorAreaCL.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * 電文IDです。
     */
    public static final String MESSAGE_ID = "AB0003";

    /**
     * 画面名称です。
     */
    public static final String FUNCTION_NAME = "監視区域表示";

    /**
     * 機能ID DispMonitorArea です。
     */
    public static final String FUNCTION_ID = "B020300";

    /**
     * 監視端末の画面タイトルです。
     */
    private static final String MONITORING_TERM_TITLE = "(監視端末)";

    /**
     * お客様端末の画面タイトルです。
     */
    private static final String CUSTOMER_TERM_TITLE = "(お客様端末)";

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

    //CWK2-0042SP 追加開始
    /**
     * 非統制端末の区域未登録時の表示文字列です。
     */
    private static final String[] MONITORING_TERMINAL_NOTHING_MESSAGE = {
            "■■■監視端末管理機能において、監視対象とするエリア、ビルが設定されていない為、■■■",
            "■■■警報表示されません。　　　　　　　　　　　　　　　　　　　　　　　　　　　■■■"};
    //CWK2-0042SP 追加終了

    //CWK2-0042SP 修正開始
    ///**
    // * 区域未登録時の表示文字列です。
    // */
    //private static final String NOTHING_MESSAGE = "■■■■■■■■■■■■■ 現在監視区域は設定されていません ■■■■■■■■■■■■■";
    /**
     * お客様端末の区域未登録時の表示文字列です。
     */
    private static final String CUSTOMER_TERM_NOTHING_MESSAGE = "■■■■■■■■■■■■■ 現在監視区域は設定されていません ■■■■■■■■■■■■■";
    //CWK2-0042SP 修正終了

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(DispMonitorAreaCL.class);

    /**
     * 親フレームのオブジェクトです。
     */
    private AbstractMonitoringFrame parentFrame = null;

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
     * 右クリックで選択されたブロック支店CD
     */
    private int selectedBlockCd = NullValueConstants.INT_NULL;

    /**
     * 右クリックで選択されたビルID
     */
    private String selectedBillId = null;

    /**
     * ダイアログボックスです。
     */
    private BaseDialog dialog = null;

    /**
     * 画面間パラメータです。
     */
    private TermManageCP cp = null;

    /**
     * リクエスト用のビジネスオブジェクトです。
     */
    private DispMonitorAreaBO reqMessage = null;

    /**
     * レスポンス用のビジネスオブジェクトです。
     */
    private DispMonitorAreaBO resMessage = null;

    /**
     * 監視区域ツリーオブジェクトです。
     */
    private DefaultMutableTreeNode areaNodeRoot    = new DefaultMutableTreeNode("ROOT");

    /**
     * 監視区域ツリーデータ配列オブジェクトです。
     */
    private List areaArray = new ArrayList();

    //CWK2-0125FC 修正開始
    /**
     * 初回表示時判定フラグ（executeInfoDispが最初によばれる時にfalseにする）
     */
    private boolean nowFirstOpen = true;

    /**
     * ウィンドウクローズ判定フラグ
     */
    private boolean isWindowClose = false;
    //CWK2-0125FC 修正終了

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public DispMonitorAreaCL() {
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
        this.setBounds(ClientUtil.getKeepRectangle(FUNCTION_ID, 546, 398));
        //パネルを設定
        this.setContentPane(getMainPanel());

        //端末ごとのタイトルを取得
        this.setTitle(controlTitle(FUNCTION_NAME));
        this.setContentPane(getMainPanel());
        this.getPopupMenu();
        this.setVisible(true);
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
            mainPanel.add(getAreaTree(), null);
            mainPanel.add(getCloseButton(), null);
            mainPanel.add(getGyokakuOnLabel(), null);
            mainPanel.add(getRedSquareLabel(), null);
            mainPanel.add(getBlueSquareLabel(), null);
            mainPanel.add(getGyokakuOffLabel(), null);
        }
        return mainPanel;
    }

    /**
     * <p>[概 要] ユーザ区分を元に表示するタイトル名を返却します。</p>
     * <p>[詳 細] 監視端末ユーザ,統制措置者端末ユーザの場合：（監視端末）になります。</p>
     * <p>        お客様監視端末ユーザの場合：（お客様端末）になります。</p>
     * <p>        上記以外の場合：（監視端末）になります。</p>
     * <p>[備 考] 特にありません。</p>
     * @param  headTitle 連結対象元の文字列
     * @return 監視区域表示＋ユーザ区分別によるタイトル名
     */
    protected static String controlTitle(String headTitle) {

        // 画面タイトル
        String title = null;
        //端末共通情報を取得
        ClientCommonInfo clientInfo = ClientCommonInfo.getInstance();

        //監視端末ユーザの場合
        if (UserDivCdConstants.MONITORING_TERMINAL_USER == clientInfo.getUserKbnCd()) {
            title = MONITORING_TERM_TITLE;
        //統制措置者端末ユーザの場合
        } else if (UserDivCdConstants.REGULATION_TERMINAL_USER == clientInfo.getUserKbnCd()) {
            title = MONITORING_TERM_TITLE;
        //上記以外の場合は監視端末ユーザとして表示
        } else {
            title = MONITORING_TERM_TITLE;
        }

        return headTitle + title;
    }

    /**
     * <p>[概 要] 監視区域ツリーを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 左監視エリアツリー
     */
    private JScrollPane getAreaTree() {
        if (areaTreeSp == null) {

            areaTree = new BaseTree(areaNodeRoot);
            areaTree.expandRow(0);
            AreaTreeCellRenderer renderer = new AreaTreeCellRenderer();
            areaTree.setCellRenderer(renderer);
            areaTree.getSelectionModel().setSelectionMode(TreeSelectionModel.SINGLE_TREE_SELECTION);

            areaTreeSp = new JScrollPane(areaTree);
            areaTreeSp.setBounds(10, 5, 520, 326);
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
                                //選択されたブロック支店CDを設定
                                selectedBlockCd = ((Integer)leafList.get(BLK_CD_POSITION)).intValue();
                                //選択されたビルIDを設定
                                selectedBillId = (String)leafList.get(BUILDING_ID_POSITION);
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
     * <p>[概 要] 配列データからツリーノードを作成して返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param data 監視区域情報
     * @return 監視区域構成ルートノード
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
        //CWK2-0042SP 修正開始
        //if (data.size() == 0) {
        //    //該当データ無しのメッセージを出力
        //    nodeArea = new DefaultMutableTreeNode(CUSTOMER_TERM_NOTHING_MESSAGE);
        //    //ツリーはメッセージ出力のみになるのでツリーを非活性化する
        //    setErrorEnabled();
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
        //CWK2-0042SP 修正終了
        return nodeArea;
    }

    /**
     * <p>[概 要] ■(赤)ラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ■(赤)ラベル
     */
    private BaseLabel getRedSquareLabel() {
        if (redSquareLabel == null) {
            redSquareLabel = new BaseLabel("■");
            redSquareLabel.setForeground(ScreenColorConstants.FORE_GYOKAKU_ON);
            redSquareLabel.setBounds(10, 333, 17, 15);
        }
        return redSquareLabel;
    }

    /**
     * <p>[概 要] ■(青)ラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ■(青)ラベル
     */
    private BaseLabel getBlueSquareLabel() {
        if (blueSquareLabel == null) {
            blueSquareLabel = new BaseLabel("■");
            blueSquareLabel.setForeground(ScreenColorConstants.FORE_GYOKAKU_OFF);
            blueSquareLabel.setBounds(10, 349, 17, 15);
        }
        return blueSquareLabel;
    }

    /**
     * <p>[概 要] 業拡有りラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 業拡有りラベル
     */
    private BaseLabel getGyokakuOnLabel() {
        if (gyokakuOnLabel == null) {
            gyokakuOnLabel = new BaseLabel("：業拡有り");
            gyokakuOnLabel.setBounds(23, 333, 69, 15);
        }
        return gyokakuOnLabel;
    }

    /**
     * <p>[概 要] 業拡無しラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 業拡無しラベル
     */
    private BaseLabel getGyokakuOffLabel() {
        if (gyokakuOffLabel == null) {
            gyokakuOffLabel = new BaseLabel("：業拡無し");
            gyokakuOffLabel.setBounds(23, 349, 69, 15);
        }
        return gyokakuOffLabel;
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
            closeButton.setLocation(415, 336);
            closeButton.setText("閉じる");
            closeButton.addActionListener(new CloseButtonActionAdapter(this));
        }
        return closeButton;
    }

    /**
     * <p>[概 要] 設備一覧表示コンテキストメニュー押下処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param  e 右クリックイベント
     */
    private void dispAreaActionPerformed(ActionEvent e) {

        TermManageCP param = new TermManageCP();

        // ビルIDを設定
        param.setBuildId(selectedBillId);
        // ブロック支店CDを設定
        param.setBlockCd(selectedBlockCd);
        // 画面オブジェクトを設定
        param.setFrame(this);

        if (parentFrame instanceof DispMonitorSetupSttnCustTermCL) {
            // 親画面が監視設定状況表示の場合
            param.setTermManageId(cp.getTermManageId());          // 端末管理IDを設定
            param.setUserKbnCd(UserDivCdConstants.CUSTOMER_USER); // ユーザ区分CDを設定
        } else {
            // 親画面が監視状況表示の場合
            param.setUserKbnCd(UserDivCdConstants.MONITORING_TERMINAL_USER); // ユーザ区分CDを設定
        }

        // 自身を非活性化
        setEnabled(false);

        DispMonitorEquipCL dmec = new DispMonitorEquipCL();
        if (MHH.isDebug()) {
            MHH.debug("監視設備表示画面への受け渡し項目");
            MHH.debug("ビルID：" + selectedBillId);
            MHH.debug("選択された端末管理ID：" + param.getTermManageId());
            MHH.debug("ユーザ区分CD：" + param.getUserKbnCd());
        }
        dmec.setVisible(true);
        dmec.setParameter(param);
        dmec.getInitInfomation();
    }

    /**
     * <p>[概 要] 終了時に呼ばれるメソッドです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 終了実行処理。</p>
     */
    public void closeActionPerformed() {

        //呼び出し元画面が監視設定状況表示画面の場合、
        if (parentFrame instanceof DispMonitorSetupSttnCustTermCL) {
            //親画面を活性化
            parentFrame.setEnabled(true);
            //初期情報取得処理を呼び出す
            ((DispMonitorSetupSttnCustTermCL)parentFrame).getInitInfomation();
            // 画面オブジェクト配列からこの画面のオブジェクトを削除する
            PublishingConnect.getInstance().removeDispMonitorSetupSttnCustTermChildCL();

        //監視状況表示画面の場合
        } else if (parentFrame instanceof DispMonitorSttnMonitorTermCL) {
            //親画面を活性化
            parentFrame.setEnabled(true);
            //親画面の初期表示処理を呼び出す
            ((DispMonitorSttnMonitorTermCL)parentFrame).getInitInfomation();
            // 画面オブジェクト配列からこの画面のオブジェクトを削除する
            PublishingConnect.getInstance().removeDispMonitorSttnMonitorTermChildCL();

        //監視パターン設定機能画面の場合
        } else if (parentFrame instanceof SetupMonitorPatternCL) {
            //親画面を活性化
            parentFrame.setEnabled(true);
            //親画面の初期表示処理を呼び出す
            ((SetupMonitorPatternCL)parentFrame).getInitInfomation();
            // 画面オブジェクト配列からこの画面のオブジェクトを削除する
            PublishingConnect.getInstance().removeDispMonitorSttnMonitorTermChildCL();

        //メニュー画面から直接呼ばれる場合
        } else {
            //メニューインジケータの単一起動制御開放
            MenuIndicatorCL.getInstance().menuReturn(FUNCTION_ID);
            //メニューインジケータをアクティブにする
            MenuIndicatorCL.getInstance().toFront();
        }

        //CWK2-0029SP 修正開始
        if (cp != null) {
            cp.setFrame(null);
        }
        //CWK2-0029SP 修正終了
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
        reqMessage = new DispMonitorAreaBO();

        //処理Idの設定
        reqMessage.setProcessId("init");

        //呼び出し元画面が監視設定状況表示画面の場合、
        if (parentFrame instanceof DispMonitorSetupSttnCustTermCL) {
            //統制措置者端末ユーザの場合でもお客様個別監視Enから設定区域を取得するためのフラグを設定
            if (UserDivCdConstants.REGULATION_TERMINAL_USER == ClientCommonInfo.getInstance().getUserKbnCd()) {
                //表示タイトルの上書き
                this.setTitle(FUNCTION_NAME + CUSTOMER_TERM_TITLE);
                reqMessage.setCutomerFlg(DispMonitorAreaBO.DISP_MONITOR_SETUP_STTN_CUST_TERM_ON);
            }
            //CS間パラメータを設定（親画面で選択された端末管理ID）
            reqMessage.setSelectedTermId(cp.getTermManageId());

            if (MHH.isDebug()) {
                MHH.debug("監視設定状況表示画面からの取得項目");
                MHH.debug("端末管理ID：" + cp.getTermManageId());
            }

        //監視状況表示画面の場合
        } else if (parentFrame instanceof DispMonitorSttnMonitorTermCL) {

            //CS間パラメータを設定（親画面で選択された端末管理ID）
            reqMessage.setSelectedTermId(cp.getTermManageId());

        //監視パターン設定機能画面の場合
        } else if (parentFrame instanceof SetupMonitorPatternCL) {

            //CS間パラメータを設定（親画面で選択された端末管理ＩＤ）
            reqMessage.setSelectedTermId(cp.getTermManageId());
            //CS間パラメータを設定（親画面で選択された監視パターンＣＤ）
            reqMessage.setKansipCd(cp.getMonitorPtnCd());
            //CS間パラメータを設定（親画面で選択された端末グループＩＤ）
            reqMessage.setTermGid(cp.getTermGroupId());

        //メニューから直接呼ばれる場合
        } else {
            //メニューから直接呼ばれる場合は、画面間パラメータに端末管理IDが渡ってこないため、
            //端末共通情報から端末IDを取得する
            ClientCommonInfo info = ClientCommonInfo.getInstance();
            //CS間パラメータを設定
            reqMessage.setSelectedTermId(info.getTermId());
        }

        if (MHH.isDebug()) {
            MHH.debug("監視区域表示画面初期情報取得処理要求電文" + reqMessage.toString());
        }

        // 初期情報取得処理を非同期で行うスレッド
        DispMonitorAreaEventThread thread = new DispMonitorAreaEventThread(this, reqMessage);
        thread.start();

    }

    /**
     * <p>[概 要] 結果電文の反映処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newResMessage 結果電文
     */
    protected void executeInfoDisp(DispMonitorAreaBO newResMessage) {
        //CWK2-0125FC 修正開始
        //ウィンドウが初期表示の場合のみフラグにfalseを設定する。
        if (nowFirstOpen) {
            nowFirstOpen = false;
        }
        //CWK2-0125FC 修正終了

        //結果電文取得
        resMessage = newResMessage;

        //初期情報反映
        if (resMessage.getProcessId().equals("init")) {
            //ツリーに詳細データを格納
            areaArray = boToArrayList(resMessage.getDetailTree());
            //ツリーに反映
            dispTree();
        }
    }

    /**
     * <p>[概 要] 画面を非活性制御します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    protected void setErrorEnabled() {
        //CWK2-0125FC 修正開始
        isWindowClose = true;  //ウィンドウクローズ判定フラグに閉じる設定する。
        //CWK2-0125FC 修正終了

        areaTree.setEnabled(false);    //ツリーを非活性
        closeButton.requestFocus();    // 閉じるボタンにフォーカスを移す。

    }

    /**
     * <p>[概 要] 画面情報をクリアします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0042SP対応により削除。</p>
     */
    //protected void frameClear() {
    //    dispTree();
    //}

    /**
     * <p>[概 要] ポップアップメニューを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 右クリックした場合に表示されるメニュー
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
     * <p>[概 要] ビジネスオブジェクトをリストに変換します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param detail ビジネスオブジェクト
     * @return List ツリー構築用可変配列
     */
    private List boToArrayList(List detail) {
        //データ格納配列
        List dataList = new ArrayList();
        //行データ格納ビジネスオブジェクト
        DispMonitorAreaBO rowBO = new DispMonitorAreaBO();

        for (int cntLoop = 0; cntLoop < detail.size(); cntLoop++) {
            //行格納用配列
            List rowList = new ArrayList();
            //行データオブジェクト取得
            rowBO = (DispMonitorAreaBO)detail.get(cntLoop);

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

        //CWK2-0042SP 修正開始
        //areaNodeRoot.add(makeTree(areaArray));
        if (areaArray.size() == 0) {
            if (isSttnCust()) {
                //非統制端末の区域未登録時
                areaNodeRoot.add(new DefaultMutableTreeNode(MONITORING_TERMINAL_NOTHING_MESSAGE[0]));
                areaNodeRoot.add(new DefaultMutableTreeNode(MONITORING_TERMINAL_NOTHING_MESSAGE[1]));
                //ツリーはメッセージ出力のみになるのでツリーを非活性化する
                setErrorEnabled();
            } else {
                //お客様端末の区域未登録時
                //該当データ無しのメッセージを出力
                areaNodeRoot.add(new DefaultMutableTreeNode(CUSTOMER_TERM_NOTHING_MESSAGE));
                //ツリーはメッセージ出力のみになるのでツリーを非活性化する
                setErrorEnabled();
            }
        } else {
            areaNodeRoot.add(makeTree(areaArray));
        }
        //CWK2-0042SP 追加終了

        //監視区域ツリーをリロードする
        ((DefaultTreeModel)areaTree.getModel()).reload();

        //「■監視区域■」ノードを展開する
        areaTree.expandRow(0);
    }

    /**
     * <p>[概 要] 親画面が監視設定状況表示（お客様端末）ではないかを判定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 親画面が監視設定状況表示（お客様端末）ではない時にtrueを返します。</p>
     * @return 画面判定結果
     */
    protected boolean isSttnCust() {
        if (parentFrame instanceof DispMonitorSetupSttnCustTermCL) {
            return false;
        }
        return true;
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
            if (parentFrame instanceof DispMonitorSttnMonitorTermCL
                    || parentFrame instanceof SetupMonitorPatternCL) {
                // 監視状況表示系画面
                PublishingConnect.getInstance().addDispMonitorSttnMonitorTermChildCL(this);
            } else if (parentFrame instanceof DispMonitorSetupSttnCustTermCL) {
                // 監視設定状況表示系画面
                PublishingConnect.getInstance().addDispMonitorSetupSttnCustTermChildCL(this);
            }
        }
        cp = param;
    }

    /**
     * <p>[概 要] ダイアログボタン押下結果を返すメソッドです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param answer ボタン押下結果
     */
    public void receiveDialogAnswer(int answer) {
        //CWK2-0125FC 修正開始
        //ウィンドウが初期表示かつウィンドウクローズ判定フラグがtrueの場合、ウィンドウを強制クローズする。
        if (nowFirstOpen && isWindowClose) {
            closeActionPerformed();
        }
        //CWK2-0125FC 修正終了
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
    class AreaTreeCellRenderer extends JLabel implements TreeCellRenderer {

        /**
         * 履歴情報格納変数です。
         */
        private static final String rcsid = "$Id: DispMonitorAreaCL.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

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
         * @param  tree         レンダリングするツリー
         * @param  value        ノードの持つ値
         * @param  selected     選択されているかどうかのブール値
         * @param  expanded     展開されているかどうかのブール値
         * @param  leaf         葉かどうかのブール値
         * @param  row          行番号
         * @param  hasFocus     フォーカスを持っているかどうかのブール値
         * @return Component    ツリーセルレンダラ
         */
        public Component getTreeCellRendererComponent(JTree tree,
                                                       Object value,
                                                       boolean selected,
                                                       boolean expanded,
                                                       boolean leaf,
                                                       int row,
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
                //ツリーデータが存在しないときの設定(「現在監視区域は設定されていません」と表示したい場合)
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

            //フォーカスされている場合の設定
            //selectedだとCtrlボタンを押下しながらクリックした場合に
            //複数選択されるため。
            if (selected) {
                //背景色を青に設定
                setBackground(ScreenColorConstants.BACK_DEFAULT_SELECTED);
                //文字色を白に設定
                setForeground(ScreenColorConstants.FORE_DEFAULT_SELECTED);
            //選択されていない場合
            } else {
                //背景色を薄黄色に設定
                setBackground(BaseColorConstants.BACK_TABLE_CELL);
                //文字色を黒に設定
                setForeground(BaseColorConstants.FORE_WIDGETS);
            }

            return this;
        }
    }
}

/*
 * $Log: DispMonitorAreaCL.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */
