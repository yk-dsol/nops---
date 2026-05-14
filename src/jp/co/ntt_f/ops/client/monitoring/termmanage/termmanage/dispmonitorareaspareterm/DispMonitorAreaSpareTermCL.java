package jp.co.ntt_f.ops.client.monitoring.termmanage.termmanage.dispmonitorareaspareterm;

// IV-V1-2-1 追加行
import java.awt.Color;
import java.awt.Component;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
//CWK2-0282SI4 追加開始
import java.lang.reflect.InvocationTargetException;
//CWk2-0282SI4 追加終了
import java.util.ArrayList;
import java.util.List;

import javax.swing.ImageIcon;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTree;
import javax.swing.SwingUtilities;
// IV-V1-2-1 追加開始
import javax.swing.border.BevelBorder;
import javax.swing.border.LineBorder;
// IV-V1-2-1 追加終了
import javax.swing.tree.DefaultMutableTreeNode;
import javax.swing.tree.DefaultTreeModel;
import javax.swing.tree.TreeCellRenderer;
import javax.swing.tree.TreePath;
import javax.swing.tree.TreeSelectionModel;

// IV-V1-2-1 削除開始
// import com.klg.jclass.table.JCCellBorder;
// import com.klg.jclass.table.JCTableEnum;
// IV-V1-2-1 削除終了
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.client.base.gui.adapter.CloseButtonActionAdapter;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseButton;
//IV-V1-2-1 変更行
// import jp.co.ntt_f.ops.client.base.gui.widgets.BaseCellStyle;
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.BaseCellStyle;

//CWK2-0282SI4 削除開始
//import jp.co.ntt_f.ops.client.base.gui.widgets.BaseDialog;
//CWK2-0282SI4 削除修了
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseLabel;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseMenuItem;
import jp.co.ntt_f.ops.client.base.gui.widgets.BasePanel;
import jp.co.ntt_f.ops.client.base.gui.widgets.BasePopupMenu;
// IV-V1-2-1 変更開始
// import jp.co.ntt_f.ops.client.base.gui.widgets.BaseTableRow;
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.BaseTableRow;
// import jp.co.ntt_f.ops.client.base.gui.widgets.BaseTableRowGroup;
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.BaseTableRowGroup;
// IV-V1-2-1 変更開始
// IV-V1-2-1 追加行
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.MyBevelBorder;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseTree;
import jp.co.ntt_f.ops.client.base.util.ClientUtil;
import jp.co.ntt_f.ops.client.common.constants.BaseColorConstants;
import jp.co.ntt_f.ops.client.common.constants.ClientCommonPathConstants;
import jp.co.ntt_f.ops.client.common.constants.ScreenColorConstants;
import jp.co.ntt_f.ops.client.monitoring.base.AbstractMonitoringFrame;
import jp.co.ntt_f.ops.client.monitoring.common.termmanage.cp.TermManageCP;
import jp.co.ntt_f.ops.client.monitoring.termmanage.alarmpublishing.publishingconnect.PublishingConnect;
import jp.co.ntt_f.ops.client.monitoring.termmanage.termmanage.dispmonitorequip.DispMonitorEquipCL;
import jp.co.ntt_f.ops.client.monitoring.termmanage.termmanage.dispmonitorsttnmonitorterm.DispMonitorSttnMonitorTermCL;
import jp.co.ntt_f.ops.common.constants.GyoukakuFlgConstants;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
//CWK2-0116SI4 修正開始
import jp.co.ntt_f.ops.common.constants.UserDivCdConstants;
//CWK2-0116SI4 修正終了
import jp.co.ntt_f.ops.message.cs.termmanage.termmanage.dispmonitorareaspareterm.DispMonitorAreaSpareTermBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
// IV-V1-2-1 変更行
// import jp.co.ntt_f.ops.client.base.gui.widgets.BaseTable;
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.BaseTable;
// IV-V1-2-1 追加行
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.BaseTableDataModel;

//IV-V1-2-1 追加行
import jp.co.ntt_f.ops.client.base.util.GraphicsUtil;

/**
 * <p>[概 要] 監視区域表示(予備端末)機能の端末管理画面クラスです。</p>
 * <p>[詳 細] 常駐パスの同期処理を行っています。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] JDK 21.0.8, Raspberry 1.4.1</p>
 * <p>[履 歴] 2006/03/23 CWK2-0030SP 対応。
 *            2006/03/27 CWK2-0043SP 対応。
 *            2006/04/12 CWK2-0116SI4 対応。
 *            2006/04/25 CWK2-0126FC 対応。
 *            2006/05/16 CWK2-0282SI4 対応。</p>
 *            2026/03/23 IV-V1-2-1 変更。</p>
 * <p>Copyright(c) 2005,2027 NTT Anode Energy Corporation. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 八木橋 学
 * @author 2006/03/23 瀧宮 善正 CWK2-0030SP バグ修正
 * @author 2006/03/27 上間 祐芳 CWK2-0043SP 非統制端末の基本監視区域表示廃止
 * @author 2006/04/12 瀧宮 善正 CWK2-0116SI4 バグ修正
 * @author 2006/04/25 上間 祐芳 CWK2-0126FC 初期情報取得失敗時画面を強制クローズ
 * @author 2006/05/16 瀧宮 善正 CWK2-0282SI4 ダブルバッファ対応
 * @author 2026/03/23 閔 太盈 IV-V1-2-1 変更
 * @see AbstractMonitoringFrame
 */
public final class DispMonitorAreaSpareTermCL extends AbstractMonitoringFrame {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: DispMonitorAreaSpareTermCL.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * 電文IDです。
     */
    public static final String MESSAGE_ID = "AB0004";

    /**
     * 機能IDです。
     */
    public static final String FUNCTION_ID = "B020400";

    /**
     * 画面名称です。
     */
    public static final String FUNCTION_NAME = "監視区域表示（予備端末）";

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

    // IV-V1-2-1 変更開始
    // /**
    //  * テーブルカラムヘッダのデータです。
    //  */
    // private static final String[][] TABLE_COLUMN_HEDAER = {{"端末名", "端末グループ", "故障", "停電", "通信\n異常", "端末管理ID"}};
    private static final String[][] TABLE_COLUMN_HEDAER = {
            {"端末名", "端末グループ", "故障", "停電", "通信", "端末管理ID"},
            {"", "", "", "", "異常", ""}
            };

    // IV-V1-2-1 変更開始
    
    /**
     * テーブルカラムヘッダグループの列数です。
     */
    private static final int TABLE_COLUMN_SIZE = TABLE_COLUMN_HEDAER[0].length;
    
    //CWK2-0043SP 追加開始
    /**
     * 非統制端末の区域未登録時の表示文字列です。
     */
    private static final String[] NOTHING_MESSAGE = {
            "■■■監視端末管理機能において、監視対象とするエリア、ビルが設定されていない為、■■■",
            "■■■警報表示されません。　　　　　　　　　　　　　　　　　　　　　　　　　　　■■■"};    
    //CWK2-0043SP 追加終了
    
    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(DispMonitorAreaSpareTermCL.class);

    /**
     * 親フレームのオブジェクトです。
     */
    private AbstractMonitoringFrame parentFrame = null;

    /**
     * メインパネルです。
     */
    private JPanel mainPanel = null;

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
     * 右クリックで選択されたビルID
     */
    private String selectedBillId = null;

    /**
     * 右クリックで選択されたブロック支店CDです。
     */
    private int selectedBlockCd = NullValueConstants.INT_NULL;

    //CWK2-0282SI4 削除開始
//    /**
//     * ダイアログボックスです。
//     */
//    private BaseDialog dialog = null;
    //CWK2-0282SI4 削除終了

    /**
     * 画面間パラメータです。
     */
    private TermManageCP cp = null;

    /**
     * リクエスト用のビジネスオブジェクトです。
     */
    private DispMonitorAreaSpareTermBO reqMessage = null;

    /**
     * レスポンス用のビジネスオブジェクトです。
     */
    private DispMonitorAreaSpareTermBO resMessage = null;

    /**
     * 監視状況表示テーブルです。
     */
    private BaseTable termTable = null;

    /**
     * バッファテーブルです。
     */
    private BaseTable bufferTable = null;
    
    // IV-V1-2-1 追加開始
    /**
     * テーブル行のサイズです。
     */
    private static final int TABLE_ROW_HEIGHT = 21;
    
    /**
     * 対象設備一覧画面データテーブルクロールペインです。
     */
    private JScrollPane tableSrcListDataSPane;
    
    /**
     * ヘッダテーブルの背景色です。
     */
    private Color headerColor = new Color(205, 205, 205);
    
    /**
     * 監視状況表示テーブルです。
     */
    private BaseTable termTableData = null;

    /**
     * バッファテーブルです。
     */
    private BaseTable bufferTableData = null;
    
    /**
     * 異常端末一覧テーブルの列幅です。
     */
    private int[] termTableColumnWidth = {130, 190, 34, 34, 34};
    // IV-V1-2-1 追加終了
    
    /**
     * 行データ取得用のオブジェクトです。
     */
    private DispMonitorAreaSpareTermBO rowValue = null;

    /**
     * 行グループのオブジェクトです。
     */
    private BaseTableRowGroup detailRowGroup = null;

    /**
     * 行のオブジェクトです。
     */
    private BaseTableRow detailRow = null;

    /**
     * 列データ格納配列です。
     */
    private List col = null;

    //CWK2-0282SI4 削除開始
//    /**
//     * 行データ格納配列です。
//     */
//    private List row = null;
    //CWk2-0282SI4 削除修了

    /**
     * 異常端末一覧ラベルです。
     */
    private BaseLabel baseLabel = null;

    /**
     *
     * 監視区域ツリーオブジェクトです。
     */
    private DefaultMutableTreeNode areaNodeRoot = new DefaultMutableTreeNode("ROOT");

    /**
     * 監視区域ツリーデータ配列オブジェクトです。
     */
    private List areaArray = new ArrayList();

    //CWK2-0126FC 修正開始
    /**
     * 初回表示時判定フラグ（executeInfoDispが最初によばれる時にfalseにする）
     */
    private boolean nowFirstOpen = true;

    /**
     * ウィンドウクローズ判定フラグ
     */
    private boolean isWindowClose = false;
    //CWK2-0126FC 修正終了

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public DispMonitorAreaSpareTermCL() {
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
        //画面サイズを設定
        // IV-V1-2-1 変更行
        // this.setBounds(ClientUtil.getKeepRectangle(FUNCTION_ID, 546, 567));
        this.setBounds(ClientUtil.getKeepRectangle(FUNCTION_ID, 546 + GraphicsUtil.WINDOW_MARGIN_LEFT + GraphicsUtil.WINDOW_MARGIN_RIGHT, 567 + GraphicsUtil.WINDOW_MARGIN_TOP + GraphicsUtil.WINDOW_MARGIN_BOTTOM));
        
        //パネルを設定
        this.setContentPane(getMainPanel());
        //端末ごとのタイトルを取得
        this.setTitle(FUNCTION_NAME);
        this.setContentPane(getMainPanel());
        //ポップアップメニューの生成
        this.getPopupMenu();
        this.setVisible(true);
    }

    /**
     * <p>[概 要] メインパネルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return メインパネル
     */
    private JPanel getMainPanel() {
        if (mainPanel == null) {

            mainPanel = new BasePanel();
            mainPanel.setLayout(null);
            mainPanel.add(getLabel(), null);
            mainPanel.add(getAreaTree(), null);
            mainPanel.add(getCloseButton(), null);
            mainPanel.add(getGyokakuOnLabel(), null);
            mainPanel.add(getRedSquareLabel(), null);
            mainPanel.add(getBlueSquareLabel(), null);
            mainPanel.add(getGyokakuOffLabel(), null);
            mainPanel.add(baseLabel, null);
            mainPanel.add(getTable(), null);
            mainPanel.add(getBufferTable(), null);

        }
        return mainPanel;
    }

    /**
     * <p>[概 要] 異常端末一覧ラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 異常端末一覧ラベル
     */
    private BaseLabel getLabel() {
        baseLabel = new BaseLabel();
        baseLabel.setBounds(25, 336, 74, 23);
        baseLabel.setText("異常端末一覧");
        return baseLabel;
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
            //背景色を設定
            areaTree.expandRow(0);
            AreaTreeCellRenderer renderer = new AreaTreeCellRenderer();
            areaTree.setCellRenderer(renderer);

            //ビルノードを複数選択できないようにする
            areaTree.getSelectionModel().setSelectionMode(TreeSelectionModel.SINGLE_TREE_SELECTION);

            areaTreeSp = new JScrollPane(areaTree);
            areaTreeSp.setBounds(10, 5, 520, 326);
            //葉ノードにマウスリスナーを追加する
            areaTree.addMouseListener(new MouseAdapter() {
                public void mouseClicked(MouseEvent e) {
                    //右クリックが押された場合のみ処理を行う
                    if (e.getModifiers() == MouseEvent.BUTTON3_MASK && areaArray.size() > 0) {
                        int rowNum = areaTree.getRowForLocation(e.getX(), e.getY());
                        if (rowNum != -1) {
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
                                selectedBillId = leafList.get(BUILDING_ID_POSITION).toString();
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

        return nodeArea;
    }

    /**
     * <p>[概 要] バッファテーブルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return バッファテーブル
     */
    private BaseTable getBufferTable() {

        if (bufferTable == null) {
            bufferTable = createTable();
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
            termTable = createTable();
            termTable.setVisible(false);
        }
        return termTable;
    }

    /**
     * <p>[概 要] 予備端末一覧テーブルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 予備端末一覧テーブル
     */
    private BaseTable createTable() {
        // IV-V1-2-1 削除開始
        //テーブルの生成
        // BaseTable table = new BaseTable();
        //スクロールバーの設定
        // table.setVertSBDisplay(JCTableEnum.SCROLLBAR_AS_NEEDED);
        // IV-V1-2-1 削除終了
      
        // IV-V1-2-1 追加開始
        BaseTable table;
        BaseTableDataModel model = new BaseTableDataModel();
        table = new BaseTable(model, termTableColumnWidth);
        // IV-V1-2-1 追加終了
      
        //カラムヘッダ行グループの生成
        BaseTableRowGroup columnHeader = new BaseTableRowGroup(TABLE_COLUMN_SIZE);

        for (int grouploop = 0; grouploop < TABLE_COLUMN_HEDAER.length; grouploop++) {
            //カラムヘッダ行の生成
            BaseTableRow colRow = new BaseTableRow(TABLE_COLUMN_SIZE);
            for (int rowLoop = 0; rowLoop < TABLE_COLUMN_SIZE; rowLoop++) {
                //カラムヘッダセルの値を設定
                colRow.setValueAt(TABLE_COLUMN_HEDAER[grouploop][rowLoop], rowLoop);

                //カラムヘッダ行のセルスタイルの設定
                BaseCellStyle cellStyle = new BaseCellStyle();
                cellStyle.setEditable(false);
                
                // IV-V1-2-1 追加開始
                cellStyle.setBackground(headerColor);
                // 行の高さを設定
                colRow.setHeight(TABLE_ROW_HEIGHT);
                if (grouploop == 0) {
                    cellStyle.setBorder(new MyBevelBorder(BevelBorder.RAISED, true, true,
                          false, true));
                } else {
                    cellStyle.setBorder(new MyBevelBorder(BevelBorder.RAISED, false, true,
                          true, true));
                }
                // IV-V1-2-1 追加終了

                // IV-V1-2-1 削除行
                // cellStyle.setCellBorder(new JCCellBorder(JCTableEnum.BORDER_OUT));
                cellStyle.setHorizontalAlignment(JLabel.CENTER);
                cellStyle.setVerticalAlignment(JLabel.CENTER);
                colRow.setCellStyleAt(cellStyle, rowLoop);
            }
            //カラムヘッダ行グループに追加する
            columnHeader.addTableRow(colRow);
        }
        
        // IV-V1-2-1 削除行
        //列幅
        // int[] columnWidth = {130, 190, 34, 34, 34, 0 };

        // IV-V1-2-1 変更行
        //テーブルへヘッダ行の設定
        // table.setColumnHeader(columnHeader, termTableColumnWidth);
        table.setColumnHeader(columnHeader);

        //テーブルの設定
        table.setEnabled(true);
        table.setLocation(25, 355);
        // IV-V1-2-1 変更行
        // table.setSize(454, 143);
        table.setSize(422, TABLE_ROW_HEIGHT * 2);
        
        return table;
    }

    /**
     * <p>[概 要] 行グループを作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param rowData 行データ
     * @param detailloop 列
     * @return 行グループオブジェクト
     */
    private BaseTableRowGroup makeGroup(DispMonitorAreaSpareTermBO rowData, int detailloop) {

        rowValue = rowData;

        detailRowGroup = new BaseTableRowGroup(TABLE_COLUMN_SIZE);

        detailRow = new BaseTableRow(TABLE_COLUMN_SIZE);
        
        // IV-V1-2-1 追加行
        detailRow.setHeight(TABLE_ROW_HEIGHT);
        
        //列ループ
        for (int rowLoop = 0; rowLoop < TABLE_COLUMN_SIZE; rowLoop++) {

            BaseCellStyle cellStyle = new BaseCellStyle();                       //セルスタイルの生成
            cellStyle.setEditable(false);                                        //セル編集可否設定
            // IV-V1-2-1 削除行
            // cellStyle.setCellBorderSides(JCTableEnum.BORDERSIDE_ALL);            //セルボーダー設定
            cellStyle.setVerticalAlignment(JLabel.CENTER);                       //垂直位置設定(中央)

            //セルに値を設定する
            switch (rowLoop) {
                case 0: //端末名称を設定
                    detailRow.setValueAt(rowValue.getTermName(),    rowLoop);
                    cellStyle.setHorizontalAlignment(JLabel.LEFT);                   //水平位置設定(左詰)
                    break;
                case 1: //端末グループ名称を取得
                    detailRow.setValueAt(rowValue.getTermGroupNm(), rowLoop);
                    cellStyle.setHorizontalAlignment(JLabel.LEFT);                   //水平位置設定(左詰)
                    break;
                case 2: //故障を取得
                    detailRow.setValueAt(rowValue.getTrouble(),     rowLoop);
                    cellStyle.setHorizontalAlignment(JLabel.CENTER);                 //水平位置設定(中央)
                    break;
                case 3: //停電を取得
                    detailRow.setValueAt(rowValue.getPowerFailure(), rowLoop);
                    cellStyle.setHorizontalAlignment(JLabel.CENTER);                 //水平位置設定(中央)
                    break;
                case 4: //通信異常を取得を取得
                    detailRow.setValueAt(rowValue.getComTrouble(),  rowLoop);
                    cellStyle.setHorizontalAlignment(JLabel.CENTER);                 //水平位置設定(中央)
                    break;
                default: //端末管理IDを取得(隠し項目)
                    detailRow.setValueAt(rowValue.getTermId(),      rowLoop);
                    cellStyle.setHorizontalAlignment(JLabel.CENTER);                 //水平位置設定(中央)
            }
            // IV-V1-2-1 追加行
            cellStyle.setBorder(new MyBevelBorder(BevelBorder.LOWERED, true, true, true, true));
            
            //行にスタイルを設定
            detailRow.setCellStyleAt(cellStyle, rowLoop);
        }

        //行グループに行を設定
        detailRowGroup.addTableRow(detailRow);
        return detailRowGroup;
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
            redSquareLabel.setBounds(25, 500, 17, 15);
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
            blueSquareLabel.setBounds(25, 517, 17, 15);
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
            gyokakuOnLabel.setBounds(38, 500, 69, 15);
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
            gyokakuOffLabel.setBounds(38, 517, 69, 15);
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
            closeButton.setLocation(420, 505);
            closeButton.setText("閉じる");
            closeButton.addActionListener(new CloseButtonActionAdapter(this));
        }
        return closeButton;
    }

    /**
     * <p>[概 要] 設備一覧表示コンテキストメニュー押下処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param e 右クリックイベント
     */
    private void dispAreaActionPerformed(ActionEvent e) {
            TermManageCP param = new TermManageCP();
            param.setBuildId(selectedBillId);
            param.setBlockCd(selectedBlockCd); // ブロック支店ＣＤをセット
            //CWK2-0116SI4 修正開始
            param.setUserKbnCd(UserDivCdConstants.MONITORING_TERMINAL_USER); // ユーザ区分ＣＤを設定
            //CWK2-0116SI4 修正終了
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
     * <p>[概 要] 終了時に呼ばれるメソッドです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public void closeActionPerformed() {
        //親画面を活性化
        parentFrame.setEnabled(true);
        ((DispMonitorSttnMonitorTermCL)parentFrame).getInitInfomation();

        PublishingConnect.getInstance().removeDispMonitorSttnMonitorTermChildCL();

        //CWK2-0030SP 修正開始
        cp.setFrame(null);
        //CWK2-0030SP 修正終了

        //自画面を破棄
        this.dispose();
    }

    /**
     * <p>[概 要] 現在監視区域表示(予備端末)機能の画面に表示されているテーブルを返します。</p>
     * <p>[詳 細] ダブルバッファリングされたテーブルのうち、このメソッドが呼び出された
     *            時点で監視区域表示(予備端末)機能の画面に表示されているテーブルを返します。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0282SI4 対応により追加。</p>
     * @return 監視区域表示(予備端末)機能の画面に表示されているテーブル
     */
    // IV-V1-2-1 削除開始
//    private BaseTable getVisibleTable() {
//
//        // 監視区域表示(予備端末)テーブルが表示されている場合
//        if (getTable().isVisible()) {
//            // テーブルを返す。
//            return getTable();
//        } else {
//            // バッファテーブルを返す。
//            return getBufferTable();
//        }
//    }
    // IV-V1-2-1 削除終了

    /**
     * <p>[概 要] 初期情報取得処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public void getInitInfomation() {

        //メッセージを生成
        reqMessage = new DispMonitorAreaSpareTermBO();
        //処理Idの設定
        reqMessage.setProcessId("init");
        //CS間パラメータを設定
        //監視状況表示で選択された端末管理IDを設定
        reqMessage.setSelectedTermId(cp.getTermManageId());
        reqMessage.setMessageId(MESSAGE_ID);

        if (MHH.isDebug()) {
            MHH.debug("監視設定状況表示画面からの取得項目");
            MHH.debug("端末管理ID：" + cp.getTermManageId());
        }

        if (MHH.isDebug()) {
            MHH.debug("監視区域表示(予備端末)画面 初期情報取得処理 要求電文" + reqMessage.toString());
        }

        // 初期情報取得処理を非同期で行うスレッド
        DispMonitorAreaSpareTermEventThread thread = new DispMonitorAreaSpareTermEventThread(this, reqMessage);
        thread.start();

    }

    /**
     * <p>[概 要] 結果電文の反映処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newResMessage 結果電文
     */
    public void executeInfoDisp(DispMonitorAreaSpareTermBO newResMessage) {
        //CWK2-0126FC 修正開始
        //ウィンドウが初期表示の場合のみフラグにfalseを設定する。
        if (nowFirstOpen) {
            nowFirstOpen = false;
        }
        //CWK2-0126FC 修正終了

        //結果電文取得
        resMessage = newResMessage;

        //初期情報反映
        if (resMessage.getProcessId().equals("init")) {
            //CWK2-0282SI4 修正開始
            //テーブル内の情報をクリア
//            termTable.removeAllData();
            //CWK2-0282SI4 修正終了
            col = resMessage.getDetailTable();

            if (col != null) {
                //テーブルの詳細行を作成する
                createTableDetail();         
                //CWK2-0282SI4 修正開始
                //テーブルを選択できないようにする
//                termTable.setSelectionPolicy(JCTableEnum.SELECT_NONE);
                // IV-V1-2-1 削除行
                // getVisibleTable().setSelectionPolicy(JCTableEnum.SELECT_NONE);
                //CWK2-0282SI4 修正終了
            }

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
        //CWK2-0126FC 修正開始
        isWindowClose = true;  //ウィンドウクローズ判定フラグに閉じる設定する。
        //CWK2-0126FC 修正終了

        areaTree.setEnabled(false);    //ツリーを非活性
        closeButton.requestFocus();    // 閉じるボタンにフォーカスを移す。

    }

    /**
     * <p>[概 要] テーブル行詳細をテーブルに追加します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void createTableDetail() {

        //CWK2-0282SI4 修正開始
//        SwingUtilities.invokeLater(new Runnable() {
//            public void run() {
//                //詳細行を設定する
//                getBufferTable().setVisible(true);
//                getTable().setVisible(false);
//            }
//        });
        // IV-V1-2-1 追加開始
        BaseTableDataModel model = new BaseTableDataModel();
        BaseTableDataModel modelBuffer = new BaseTableDataModel();
        termTableData = new BaseTable(model, termTableColumnWidth);
        bufferTableData = new BaseTable(modelBuffer, termTableColumnWidth);
        // IV-V1-2-1 追加終了
      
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
        //CWK2-0282SI4 修正終了

        BaseTableRowGroup[] tableRow = new BaseTableRowGroup[col.size()];

        if (col != null) {
            for (int i = 0; i < col.size(); i++) {
                tableRow[i] = makeGroup((DispMonitorAreaSpareTermBO)(col.get(i)), i);
            }
        }
        // テーブルに追加。
        //CWK2-0282SI4 修正開始
        // getTable().addTableRowGroups(tableRow
        
        // IV-V1-2-1 追加開始
        termTableData.addTableRowGroups(tableRow);
        termTableData.setSize(422, tableRow.length * TABLE_ROW_HEIGHT);
        termTableData.setLocation(25, 355 + (TABLE_ROW_HEIGHT * 2));
        // IV-V1-2-1 追加終了
        
//        SwingUtilities.invokeLater(new Runnable() {
//            public void run() {
//                //詳細行を設定する
//                getTable().setVisible(true);
//                getBufferTable().setVisible(false);
//            }
//        });

        // IV-V1-2-1 変更行
        // notVisibleTable.addTableRowGroups(tableRow);
        bufferTableData.addTableRowGroups(tableRow);
        
        // IV-V1-2-1 追加開始
        bufferTableData.setSize(422, tableRow.length * TABLE_ROW_HEIGHT);
        tableSrcListDataSPane = new JScrollPane(tableRow.length * TABLE_ROW_HEIGHT > 100 ? JScrollPane.VERTICAL_SCROLLBAR_ALWAYS : JScrollPane.VERTICAL_SCROLLBAR_NEVER, JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);
        tableSrcListDataSPane.setSize(422 + 18, tableRow.length * TABLE_ROW_HEIGHT > 100 ? 100 : tableRow.length * TABLE_ROW_HEIGHT);
        tableSrcListDataSPane.setLocation(25, 355 + (TABLE_ROW_HEIGHT * 2));
        tableSrcListDataSPane.getViewport().setBackground(BaseColorConstants.BACK_WIDGETS);
        tableSrcListDataSPane.setBorder(new LineBorder(Color.BLACK, 0));
        tableSrcListDataSPane.setVisible(true);
        // IV-V1-2-1 追加終了
        
        try {
            SwingUtilities.invokeAndWait(new Runnable() {
                public void run() {
                    // IV-V1-2-1 変更開始
                    // visibleTable.setVisible(false);
                    termTableData.setVisible(false);
                    // notVisibleTable.setVisible(true);
                    bufferTableData.setVisible(true);
                    // IV-V1-2-1 変更終了
                    // IV-V1-2-1 追加行
                    tableSrcListDataSPane.setViewportView(bufferTableData);
                }
            });
            // IV-V1-2-1 追加行
            mainPanel.add(tableSrcListDataSPane);
        } catch (InterruptedException e) {
            // 対応する必要はありません
        } catch (InvocationTargetException e) {
            // 対応する必要はありません
        }
        // IV-V1-2-1 変更行
        // visibleTable.removeAllData();
        termTableData.removeAllData();
        //CWK2-0282SI4 修正終了

    }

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
     * @return ツリー構築用可変配列
     */
    private List boToArrayList(List detail) {

        //データ格納配列
        List dataList = new ArrayList();
        //行データ格納ビジネスオブジェクト
        DispMonitorAreaSpareTermBO rowBO = new DispMonitorAreaSpareTermBO();

        for (int cntLoop = 0; cntLoop < detail.size(); cntLoop++) {
            //行格納用配列
            List rowList = new ArrayList();
            //行データオブジェクト取得
            rowBO = (DispMonitorAreaSpareTermBO)detail.get(cntLoop);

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
            rowList.add(new Integer(rowBO.getGyokakuFlg()));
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
        //CWK2-0043SP 修正開始
        //areaNodeRoot.add(makeTree(areaArray));
        if (areaArray.size() == 0) {
            //非統制端末の区域未登録時
            areaNodeRoot.add(new DefaultMutableTreeNode(NOTHING_MESSAGE[0]));
            areaNodeRoot.add(new DefaultMutableTreeNode(NOTHING_MESSAGE[1]));
            //ツリーはメッセージ出力のみになるのでツリーを非活性化する
            setErrorEnabled();
        } else {
            areaNodeRoot.add(makeTree(areaArray));
        }
        //CWK2-0043SP 追加終了

        //監視区域ツリーをリロードする
        ((DefaultTreeModel)areaTree.getModel()).reload();

        //「■監視区域■」ノードを展開する
        areaTree.expandRow(0);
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
     * <p>[概 要] ダイアログボタン押下結果を返すメソッドです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param answer ボタン押下結果
     */
    public void receiveDialogAnswer(int answer) {
        //CWK2-0126FC 修正開始
        //ウィンドウが初期表示かつウィンドウクローズ判定フラグがtrueの場合、ウィンドウを強制クローズする。
        if (nowFirstOpen && isWindowClose) {
            closeActionPerformed();
        }
        //CWK2-0126FC 修正終了
        closeButton.requestFocus();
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
     * @author 八木橋 学
     */
    protected final class AreaTreeCellRenderer extends JLabel implements TreeCellRenderer {

        /**
         * 履歴情報格納変数です。
         */
        private static final String rcsid = "$Id: DispMonitorAreaSpareTermCL.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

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
         * @param  rowNum          行番号
         * @param  hasFocus     フォーカスを持っているかどうかのブール値
         * @return Component    ツリーセルレンダラ
         */
        public Component getTreeCellRendererComponent(JTree tree,
                                                       Object value,
                                                       boolean selected,
                                                       boolean expanded,
                                                       boolean leaf,
                                                       int rowNum,
                                                       boolean hasFocus) {

            //アイコンのURLを設定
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
 * $Log: DispMonitorAreaSpareTermCL.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */