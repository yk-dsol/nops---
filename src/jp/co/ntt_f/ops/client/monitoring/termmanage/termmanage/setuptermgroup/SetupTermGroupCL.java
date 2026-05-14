package jp.co.ntt_f.ops.client.monitoring.termmanage.termmanage.setuptermgroup;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
//IV-V1-2-1 追加開始
import java.awt.Point;
import java.awt.Color;
//IV-V1-2-1 追加終了
//CWK2-0277SI4 追加開始
import java.lang.reflect.InvocationTargetException;
//CWK2-0277SI4 追加終了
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

import jp.co.ntt_f.ops.client.base.gui.adapter.CloseButtonActionAdapter;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseButton;
//IV-V1-2-1 変更行
//import jp.co.ntt_f.ops.client.base.gui.widgets.BaseCellStyle;
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.BaseCellStyle;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseDialog;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseFocusTraversalPolicy;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseLabel;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseMenuItem;
import jp.co.ntt_f.ops.client.base.gui.widgets.BasePanel;
import jp.co.ntt_f.ops.client.base.gui.widgets.BasePopupMenu;
//IV-V1-2-1 追加行
import jp.co.ntt_f.ops.client.base.util.GraphicsUtil;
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
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.MyBevelBorder;
//IV-V1-2-1 変更終了
import jp.co.ntt_f.ops.client.base.util.ClientUtil;
import jp.co.ntt_f.ops.client.common.constants.BaseColorConstants;
import jp.co.ntt_f.ops.client.common.constants.DialogConstants;
import jp.co.ntt_f.ops.client.monitoring.base.AbstractMonitoringFrame;
import jp.co.ntt_f.ops.client.monitoring.common.termmanage.cp.TermManageCP;
import jp.co.ntt_f.ops.client.monitoring.termmanage.alarmpublishing.publishingconnect.PublishingConnect;
import jp.co.ntt_f.ops.client.monitoring.termmanage.termmanage.dispmonitorsttnmonitorterm.DispMonitorSttnMonitorTermCL;
import jp.co.ntt_f.ops.client.monitoring.termmanage.termmanage.setupmonitorpattern.SetupMonitorPatternCL;
import jp.co.ntt_f.ops.client.monitoring.termmanage.termmanage.setuptermcompose.SetupTermComposeCL;
import jp.co.ntt_f.ops.message.cs.termmanage.termmanage.setuptermgroup.SetupTermGroupBO;
//IV-V1-2-1 削除開始
//import com.klg.jclass.table.JCCellBorder;
//import com.klg.jclass.table.JCCellPosition;
//import com.klg.jclass.table.JCTableEnum;
//IV-V1-2-1 削除終了
/**
 * <p>[概 要] 端末グループ設定機能の端末管理画面クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] JDK 21.0.8, Raspberry 1.4.1</p>
 * <p>[履 歴] 2006/03/23 CWK2-0032SP 対応。
 *            2006/04/25 CWK2-0129FC 対応。
 *            2006/05/16 CWK2-0277SI4 対応。
 *            2006/08/23 CWK2-0127MA 対応。
 *            2012/03/29 II-V1-4 変更。
 *            2026/03/09 IV-V1-2-1 変更。</p>
 * <p>Copyright(c) 2005,2027 NTT Anode Energy Corporation. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 木下 章子
 * @author 2006/03/23 瀧宮 善正 CWK2-0032SP バグ修正
 * @author 2006/04/25 上間 祐芳 CWK2-0129FC 初期情報取得失敗時画面を強制クローズ
 * @author 2006/05/16 瀧宮 善正 CWK2-0277SI4 ダブルバッファ対応
 * @author 2006/08/23 西村 正英 CWK2-0127MA 二重押下防止対応
 * @author 2012/03/29 尹 喜眞 II-V1-4 変更
 * @author 2026/03/09 彭 淮靖 IV-V1-2-1 変更
 */
public final class SetupTermGroupCL extends AbstractMonitoringFrame {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SetupTermGroupCL.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * 機能IDです。
     */
    public static final String FUNCTION_ID = "B020700";

    /**
     * 電文IDです。
     */
    public static final String MESSAGE_ID = "AB0007";

    /**
     * 画面名称です。
     */
    public static final String FUNCTION_NAME = "端末グループ設定";

    //CWK2-0277SI4 削除開始
//    /**
//     * テーブル詳細行の表示行数です。
//     */
//    private static final int DISPLAY_ROW_SIZE = 6;
    //CWK2-0277SI4 削除終了

    /**
     * テーブルカラムヘッダのデータです。
     */
    private static final String[][] TABLE_COLUMN_HEDAER = {{"No.", "端末グループ", "", ""}};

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

    //CWK2-0277SI4 削除開始
//    /**
//     * 接続の取得に失敗した場合に出力する異常ログのメッセージ ID です。
//     */
//    private static final String CONNECTION_ERROR = "LZ00112";
//
//    /**
//     * 接続の取得に失敗した場合に出力する異常ログのメッセージ ID です。
//     */
//    private static final String CONNECTION_TIMEOUT_ERROR = "LZ00103";
    //CWK2-0277SI4 削除終了

    /**
     * メインパネルです。
     */
    private BasePanel mainPanel = null;

    /**
     * パターンテキストフィールドです。
     */
    private BaseTextField patternTextField = null;

    /**
     * パターンラベルです。
     */
    private BaseLabel patternLabel = null;

    /**
     * 新規作成ボタンです。
     */
    private BaseButton newMakeButton = null;

    /**
     * 閉じるボタンです。
     */
    private BaseButton closeButton = null;

    /**
     * 端末グループ一覧テーブルです。
     */
    private BaseTable termTable = null;

    /**
     * バッファテーブルです。
     */
    private BaseTable bufferTable = null;
    
    // IV-V1-2-1 追加開始
    /**
     * テーブルのヘッダーテーブルです。        
     */
    private BaseTable groupHeaderTable = null;
    // IV-V1-2-1 追加終了
    
    /**
     * ポップアップメニューです。
     */
    private BasePopupMenu popupMenu = null;

    /**
     * 列データ格納配列です。
     */
    private List col;

    //CWK2-0277SI4 削除開始
//    /**
//     * 行データ格納配列です。
//     */
//    private List row;
    //CWK2-0277SI4 削除終了

    /**
     * ダイアログボックスです。
     */
    private BaseDialog dialog = null;

    /**
     * 画面間パラメータ取得です。
     */
    private TermManageCP param = null;

    //CWK2-0277SI4 削除開始
//    /**
//     * 画面間パラメータ(受け渡し)です。
//     */
//    private TermManageCP reqParam = null;
    //CWK2-0277SI4 削除終了

    /**
     * 選択中レコードの端末グループIDです。
     */
    private long keyTermGroupId = 0;

    /**
     * 選択中レコードの端末グループ名称です。
     */
    private String keyTermGroupName = null;

    //CWK2-0277SI4 削除開始
//    /**
//     * 削除対象の行グループオブジェクトです。
//     */
//    private IBaseTableRowGroup deleteTableRowGroup = null;
    //CWK2-0277SI4 削除終了

    /**
     * リクエスト用ビジネスオブジェクトです。
     */
    private SetupTermGroupBO reqMessage = null;

    /**
     * 子画面受け渡し用自画面フレームです。
     */
    private AbstractMonitoringFrame frame = null;

    /**
     * 自画面の親フレームです。
     */
    private AbstractMonitoringFrame parentFrame = null;

    // CWK2-0127MA 追加開始
    /**
     * 端末構成設定画面のインスタンスです。
     */
    private SetupTermComposeCL sttcCL;
    // CWK2-0127MA 追加終了

    //CWK2-0129FC 修正開始
    /**
     * 初回表示時判定フラグ（executeInfoDispが最初によばれる時にfalseにする）
     */
    private boolean nowFirstOpen = true;

    /**
     * ウィンドウクローズ判定フラグ
     */
    private boolean isWindowClose = false;
    //CWK2-0129FC 修正終了
    
    // IV-V1-2-1 追加開始
    /**
     * テーブルのスクロールペインです。
     */
    private JScrollPane sPane = null;
    
    /**
     * テーブルカラムヘッダーのサイズです。
     */
    private static final int[] TABLE_COLUMN_WIDTH = {25, 200};
    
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
    public SetupTermGroupCL() {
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
        this.setTitle("端末グループ設定");
        // IV-V1-2-1 変更行
        //this.setBounds(ClientUtil.getKeepRectangle(FUNCTION_ID, 330, 489));
        this.setBounds(ClientUtil.getKeepRectangle(FUNCTION_ID, 330 + GraphicsUtil.WINDOW_MARGIN_RIGHT + GraphicsUtil.WINDOW_MARGIN_LEFT, 489 + GraphicsUtil.WINDOW_MARGIN_TOP + GraphicsUtil.WINDOW_MARGIN_BOTTOM));
        this.setContentPane(getMainPanel());
        this.setFocusTraversalPolicy(addFocus());
        //子画面受け渡し用フレームをセットする。
        frame = this;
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
        // 「新規作成ボタン」をフォーカスオーダー次に設定
        order.addOrderComponent(newMakeButton);
        // 「終了ボタン」をフォーカスオーダー次に設定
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
            mainPanel.setSize(358, 258);
            mainPanel.add(getPatternLabel(), null);
            mainPanel.add(getPatternTextField(), null);
            mainPanel.add(getNewMakeButton(), null);
            mainPanel.add(getCloseButton(), null);
            // IV-V1-2-1 削除開始
            // mainPanel.add(getTable(), null);
            // mainPanel.add(getBufferTable(), null);
            // IV-V1-2-1 削除終了
            
            // IV-V1-2-1 追加開始
            // テーブルのヘッダーテーブルさくせい
            groupHeaderTable = createTable();
            
            // テーブルのヘッダーテーブル用のスクロールペインを作成
            JScrollPane sPaneHeader = new JScrollPane(JScrollPane.VERTICAL_SCROLLBAR_NEVER, JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);
            sPaneHeader.setLocation(40, 65);
            sPaneHeader.setSize(225, 21);
            sPaneHeader.setVisible(true);
            sPaneHeader.setViewportView(groupHeaderTable);
            sPaneHeader.setBorder(new LineBorder(Color.BLACK, 0));
            // スクロールペインのスクロールバー表示領域の背景色を設定
            sPaneHeader.getViewport().setBackground(BaseColorConstants.BACK_WIDGETS);
            mainPanel.add(sPaneHeader,null);
            // IV-V1-2-1 追加終了
            this.getPopupMenu();
        }
        return mainPanel;
    }

    /**
     * <p>[概 要] パターンテキストフィールドを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return パターンテキストフィールド
     */
    private BaseTextField getPatternTextField() {
        if (patternTextField == null) {
            patternTextField = new BaseTextField();
            patternTextField.setBounds(65, 5, 250, 25);
            patternTextField.setLimitLen(40, false);
            patternTextField.setEditable(false);
        }
        return patternTextField;
    }

    /**
     * <p>[概 要] パターンラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return パターンラベル
     */
    private BaseLabel getPatternLabel() {
        if (patternLabel == null) {
            patternLabel = new BaseLabel("パターン:");
            patternLabel.setBounds(10, 8, 63, 17);
        }
        return patternLabel;
    }

    /**
     * <p>[概 要] 新規作成ボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 新規作成ボタン
     */
    private BaseButton getNewMakeButton() {
        if (newMakeButton == null) {
            newMakeButton = new BaseButton("新規作成");
            newMakeButton.setLocation(10, 35);
            newMakeButton.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {
                    // CWK2-0127MA 追加開始
                    // 端末構成設定画面が表示不可能な場合
                    if (!isShowChildFrame()) {
                        return;
                    }
                    // CWK2-0127MA 追加終了
                    //監視パターンコードをセット
                    param.setMonitorPtnCd(param.getMonitorPtnCd());
                    //端末グループIDを初期化
                    param.setTermGroupId(0);
                    //自画面をパラメータにセット
                    param.setFrame(frame);
                    //自画面を非活性化
                    setEnabled(false);
                    // CWK2-0127MA 修正開始
//                    //端末構成設定画面
//                    SetupTermComposeCL cl = new SetupTermComposeCL();
//                    cl.setParameter(param);
//                    cl.setVisible(true);
//                    cl.getInitInfomation();
                    sttcCL = new SetupTermComposeCL();
                    sttcCL.setParameter(param);
                    sttcCL.setVisible(true);
                    sttcCL.getInitInfomation();
                    // CWK2-0127MA 修正終了
                }
            });
        }
        return newMakeButton;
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
            closeButton.setLocation(205, 427);
            closeButton.addActionListener(new CloseButtonActionAdapter(this));
        }
        return closeButton;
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
          TermGroupTableMouseListener mouseListener = new TermGroupTableMouseListener();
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
            //termTable = createTable();
            BaseTableDataModel model = new BaseTableDataModel();
            termTable = new BaseTable(model, TABLE_COLUMN_WIDTH);
            //マウスリスナーを登録する
            TermGroupTableMouseListener mouseListener = new TermGroupTableMouseListener();
            termTable.addMouseListener(mouseListener);
            // IV-V1-2-1 変更終了
            termTable.setVisible(false);
        }
        return termTable;
    }

    /**
     * <p>[概 要] 端末グループ一覧テーブルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 端末グループ一覧テーブル
     */
    private BaseTable createTable() {
      
        // IV-V1-2-1 変更開始
        ////テーブルの生成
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
        
        //垂直スクロールバーを必要なときに設定
        // IV-V1-2-1 削除行
        //table.setVertSBDisplay(JCTableEnum.SCROLLBAR_AS_NEEDED);
        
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
                // IV-V1-2-1 変更行
                //cellStyle.setCellBorder(new JCCellBorder(JCTableEnum.BORDER_OUT));
                cellStyle.setBorder(new MyBevelBorder(BevelBorder.RAISED, true, true, true, true));
                // IV-V1-2-1 追加開始
                cellStyle.setBackground(BaseColorConstants.BACK_TABLE_CELL);
                // セルスタイルに背景色を設定
                cellStyle.setBackground(new Color(205, 205, 205));
                // セルスタイルに水平表示位置を設定
                cellStyle.setHorizontalAlignment(SwingConstants.CENTER);
                // セルスタイルに垂直表示位置を設定
                cellStyle.setVerticalAlignment(SwingConstants.CENTER);
                // IV-V1-2-1 追加終了
                
                // IV-V1-2-1 削除開始
                //cellStyle.setHorizontalAlignment(JLabel.CENTER);
                //cellStyle.setVerticalAlignment(JLabel.CENTER);
                // IV-V1-2-1 削除終了
                colRow.setCellStyleAt(cellStyle, rowLoop);
            }
            //カラムヘッダ行グループに追加する
            columnHeader.addTableRow(colRow);
        }
        //IV-V1-2-1 削除開始
        //列幅
        //int[] columnWidth = {25, 200, 0, 0};
        ////テーブルへヘッダ行の設定
        //table.setColumnHeader(columnHeader, columnWidth);
        ////テーブルの設定
        //table.setEnabled(true);
        //table.setLocation(40, 65);
        //table.setSize(250, 357);
        //table.setPixelHeight(JCTableEnum.ALL, 21);
        //IV-V1-2-1 削除終了
        
        // IV-V1-2-1 追加行
        table.setColumnHeader(columnHeader);
        
        // IV-V1-2-1 削除開始
        //マウスリスナの登録
        //TermGroupTableMouseListener mouseListener = new TermGroupTableMouseListener();
        //table.addMouseListener(mouseListener);
        // IV-V1-2-1 削除終了
        return table;
    }

    /**
     * <p>[概 要] 行グループを作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param rowValue テーブルに入れる値
     * @param detailloop 行数
     * @return 行グループオブジェクト
     */
    private BaseTableRowGroup makeGroup(SetupTermGroupBO rowValue, int detailloop) {

        PopupTableRowGroup detailRowGroup = new PopupTableRowGroup(TABLE_COLUMN_SIZE);
        // IV-V1-2-1 追加行
        // ボーダー情報変数を生成
        MyBevelBorder cellBorder = null;
        
        //グループ行内ループ
        BaseTableRow detailRow = new BaseTableRow(TABLE_COLUMN_SIZE);
        //列ループ
        for (int rowLoop = 0; rowLoop < TABLE_COLUMN_SIZE; rowLoop++) {

            //セルに値を設定する
            switch (rowLoop) {
                case 0:        //No.を設定
                    detailRow.setValueAt(Integer.toString(detailloop + 1), rowLoop);
                    break;
                case 1:        //端末グループを設定
                  detailRow.setValueAt(rowValue.getTermGnm(), rowLoop);
                    break;
                case 2:        //更新年月日を設定
                    detailRow.setValueAt(rowValue.getRecTimestamp(), rowLoop);
                    break;
                default:       //端末グループID(隠し項目)を設定
                    detailRow.setValueAt(Long.toString(rowValue.getTermGid()), rowLoop);
                    break;
            }

            //セルスタイルの設定
            BaseCellStyle cellStyle = new BaseCellStyle();                       //セルスタイルの生成()
            cellStyle.setEditable(false);                                        //セル編集可否設定()
            // IV-V1-2-1 変更行
            //cellStyle.setCellBorderSides(JCTableEnum.BORDERSIDE_ALL);            //セルボーダー設定
            cellBorder = new MyBevelBorder(BevelBorder.LOWERED, true, true, true, true);
            if (rowLoop == 0) {
                //No.のカラムを右詰に設定する
                cellStyle.setHorizontalAlignment(JLabel.RIGHT);                  //水平位置設定(左詰)
            }
            cellStyle.setVerticalAlignment(JLabel.CENTER);                       //垂直位置設定(中央)
            cellStyle.setForeground(BaseColorConstants.FORE_WIDGETS);                                //セル文字色設定(黒)
            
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
     * <p>[概 要] 終了時に呼ばれるメソッドです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public void closeActionPerformed() {
        //親画面の初期情報取得処理
        if (parentFrame instanceof DispMonitorSttnMonitorTermCL) {
            ((DispMonitorSttnMonitorTermCL)parentFrame).getInitInfomation();
        } else if (parentFrame instanceof SetupMonitorPatternCL) {
            ((SetupMonitorPatternCL)parentFrame).getInitInfomation();
        }

        //親画面を活性化する。
        parentFrame.setEnabled(true);
        PublishingConnect.getInstance().removeDispMonitorSttnMonitorTermChildCL();

        //CWK2-0032SP 修正開始
        param.setFrame(null);
        //CWK2-0032SP 修正終了

        dispose();
    }

    /**
     * <p>[概 要] 現在端末グループ設定機能の画面に表示されているテーブルを返します。</p>
     * <p>[詳 細] ダブルバッファリングされたテーブルのうち、このメソッドが呼び出された
     *            時点で端末グループ設定機能の画面に表示されているテーブルを返します。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0277SI4 対応により追加。</p>
     * @return 端末グループ設定機能の画面に表示されているテーブル
     */
    private BaseTable getVisibleTable() {

        // 端末グループ設定テーブルが表示されている場合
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
        // 端末構成設定画面が表示中又は表示処理中／終了処理中の場合
        if (sttcCL != null && sttcCL.isDisplayable()) {
            return false;
        }

        // 全ての子画面が非表示又は表示処理／終了処理が完了している場合
        return true;
    }

    /**
     * <p>[概 要] 初期情報取得処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public void getInitInfomation() {

        // メッセージを生成
        reqMessage = new SetupTermGroupBO();
        //処理Idの設定
        reqMessage.setProcessId("init");

        // 初期情報取得のイベント処理を非同期で行うスレッド
        SetupTermGroupEventThread thread = new SetupTermGroupEventThread(this, reqMessage);
        thread.start();
    }

    /**
     * <p>[概 要] 端末グループ情報削除処理を行う。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void deleteActionPerformed() {
        //処理IDを設定する。
        reqMessage.setProcessId("del");
        //端末グループIDをセット
        reqMessage.setTermGid(keyTermGroupId);
        //端末グループ名称をセット
        reqMessage.setTermGnm(keyTermGroupName);

        // 端末グループ削除のイベント処理を非同期で行うスレッド
        SetupTermGroupEventThread thread = new SetupTermGroupEventThread(this, reqMessage);
        thread.start();
    }

    /**
     * <p>[概 要] 結果電文の反映処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param resMessage 結果電文
     */
    protected void executeInfoDisp(SetupTermGroupBO resMessage) {
        // IV-V1-2-1 追加開始
        if(sPane == null) {
            // スクロールバーの表示設定を垂直は必要になったら表示、水平は表示しないを設定します。
            sPane = new JScrollPane(JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED, JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);
            sPane.setLocation(40, 86);
            sPane.setSize(242, 337);
            sPane.setViewport(new JViewport());
            sPane.getViewport().setBackground(BaseColorConstants.BACK_WIDGETS);
            sPane.setBorder(new LineBorder(Color.BLACK, 0));
            sPane.setVisible(true);
            mainPanel.add(sPane,null); 
            sPane.setViewportView(getBufferTable());
        }
        // IV-V1-2-1 追加終了
        //CWK2-0129FC 修正開始
        //ウィンドウが初期表示の場合のみフラグにfalseを設定する。
        if (nowFirstOpen) {
            nowFirstOpen = false;
        }
        //CWK2-0129FC 修正終了

        //初期情報反映
        if (resMessage.getProcessId().equals("init")) {
            //テーブル展開用配列に詳細データを格納
            col = resMessage.getDetail();
            //CWK2-0277SI4 修正開始
            reDispTermGroup(true);
//            //テーブル詳細行全削除
//            termTable.removeAllData();
//
//            SwingUtilities.invokeLater(new Runnable() {
//
//                public void run() {
//                    //詳細行を設定する
//                    getBufferTable().setVisible(true);
//                    getTable().setVisible(false);
//                }
//            });
//
//            BaseTableRowGroup[] tableRow = new BaseTableRowGroup[col.size()];
//            for (int i = 0; i < col.size(); i++) {
//                tableRow[i] = makeGroup((SetupTermGroupBO)(col.get(i)), i);
//            }
//            // テーブルに追加。
//            getTable().addTableRowGroups(tableRow);
//            SwingUtilities.invokeLater(new Runnable() {
//
//                public void run() {
//                    getTable().setVisible(true);
//                    getBufferTable().setVisible(false);
//
//                    patternTextField.setText(param.getMonitorPtnName());
//                }
//            });
            //CWK2-0277SI4 修正終了

        //グループ削除処理
        } else if (resMessage.getProcessId().equals("del")) {

            //テーブル展開用配列に詳細データを格納
            col = resMessage.getDetail();
            //端末グループ再表示
            //CWK2-0277SI4 修正開始
//            reDispTermGroup();
            reDispTermGroup(false);
            //CWK2-0277SI4 修正終了
        }
    }

    /**
     * <p>[概 要] 画面を非活性制御します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    protected void setErrorEnabled() {
        //CWK2-0129FC 修正開始
        isWindowClose = true;  //ウィンドウクローズ判定フラグに閉じる設定する。
        //CWK2-0129FC 修正終了

        newMakeButton.setEnabled(false);    //新規作成ボタンを非活性にセット
        patternTextField.setEnabled(false); // テキスト
        //CWK2-0277SI4 修正開始
        BaseTable visibleTable = getVisibleTable();
//        termTable.setEnabled(false);        // テーブル情報
        visibleTable.setEnabled(false);    //テーブル情報

//        termTable.setSelectionPolicy(JCTableEnum.SELECT_NONE);
        // IV-V1-2-1 削除行
        // visibleTable.setSelectionPolicy(JCTableEnum.SELECT_NONE);

        // テーブルに登録されているMouseListenerを破棄する。
//        MouseListener[] lisner = termTable.getMouseListeners();
        MouseListener[] lisner = visibleTable.getMouseListeners();
        //CWK2-0277SI4 修正終了
        int len = lisner.length;
        for (int i = 0; i < len; i++) {
            //CWK2-0277SI4 修正開始
//            termTable.removeMouseListener(lisner[i]);
            visibleTable.removeMouseListener(lisner[i]);
            //CWK2-0277SI4 修正終了
        }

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
            BaseMenuItem changeMenu = new BaseMenuItem("変更");
            changeMenu.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {
                    //監視パターンCDをセット
                    param.setMonitorPtnCd(param.getMonitorPtnCd());
                    //現在選択行の行グループを取得
                    //CWK2-0277SI4 修正開始
//                    IBaseTableRowGroup paramTableRowGroup =
//                        (IBaseTableRowGroup)termTable.getSelectedTableRowGroup().get(0);
                    // IV-V1-2-1 削除開始
                    //IBaseTableRowGroup paramTableRowGroup =
                    //    (IBaseTableRowGroup)getVisibleTable().getSelectedTableRowGroup().get(0);
                    // IV-V1-2-1 削除終了
                    // IV-V1-2-1 追加開始
                    BaseTableRowGroup paramTableRowGroup = (BaseTableRowGroup)getVisibleTable().getSelectedTableRowGroup(selectedRow);
                    // テーブルからデータソースを取得
                    BaseTableDataModel tableDataModel = getVisibleTable().getBaseTableDataModel();
                    IBaseTableRow cntRow = tableDataModel.getTableRow(selectedRow);
                    IBaseTableRowGroup delTableRowGroup = cntRow.getTableRowGroup();
                    // IV-V1-2-1 追加終了
                    //CWK2-0277SI4 修正終了
                    //端末グループ名称をセット
                    param.setTermGroupName((String)paramTableRowGroup.getTableRow(0).getValueAt(1));
                    //端末グループIDをセット
                    param.setTermGroupId
                        (Long.parseLong((String)paramTableRowGroup.getTableRow(0).getValueAt(3)));
                    //自画面をパラメータにセット
                    param.setFrame(frame);
                    //自画面を非活性化
                    setEnabled(false);
                    //端末構成設定画面
                    SetupTermComposeCL cl = new SetupTermComposeCL();
                    cl.setParameter(param);
                    cl.setVisible(true);
                    cl.getInitInfomation();

                }
            });
            BaseMenuItem deleteMenu = new BaseMenuItem("削除");
            deleteMenu.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {
                    //削除確認ダイアログを表示
                    dialog = getDialog("CB04003",
                            DialogConstants.MESSAGE_KIND_QUESTION,
                            DialogConstants.BUTTON_KIND_YESNO,
                            null);
                    dialog.showDialog();
                    }
            });
            popupMenu = new BasePopupMenu();
            popupMenu.add(changeMenu);
            popupMenu.add(deleteMenu);
        }
        return popupMenu;
    }


    /**
     * <p>[概 要] 端末グループ再表示を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     *@param flag パターンテキストフィールドにパターンを設定する時trueを設定する。
     */
//CWK2-0277SI4 修正開始
//    private void reDispTermGroup() {
    private void reDispTermGroup(final boolean flag) {

//        //テーブルのレコードをクリア
//        termTable.removeAllData();
//        //詳細行を設定する
//        getBufferTable().setVisible(true);
//        getTable().setVisible(false);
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
//CWK2-0277SI4 修正終了

        BaseTableRowGroup[] tableRow = new BaseTableRowGroup[col.size()];
        for (int i = 0; i < col.size(); i++) {
            tableRow[i] = makeGroup((SetupTermGroupBO)(col.get(i)), i);
        }
        //CWK2-0277SI4 修正開始
        // テーブルに追加。
//        getTable().addTableRowGroups(tableRow);
//        getTable().setVisible(true);
//        getBufferTable().setVisible(false);
        notVisibleTable.addTableRowGroups(tableRow);
        try {
            SwingUtilities.invokeAndWait(new Runnable() {
                public void run() {
                    visibleTable.setVisible(false);
                    notVisibleTable.setVisible(true);
                    // IV-V1-2-1 追加開始
                    sPane.setViewportView(notVisibleTable);
                    // IV-V1-2-1 追加終了
                    if (flag) {
                        patternTextField.setText(param.getMonitorPtnName());
                    }
                }
            });
        } catch (InterruptedException e) {
            // 対応する必要はありません
        } catch (InvocationTargetException e) {
            // 対応する必要はありません
        }
        visibleTable.removeAllData();
        //CWK2-0277SI4 修正終了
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
    }

    /**
     * <p>[概 要] ダイアログのボタン押下結果を返すメソッドです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param answer 押下ボタン情報
     */
    public void receiveDialogAnswer(int answer) {
        //CWK2-0129FC 修正開始
        //ウィンドウが初期表示かつウィンドウクローズ判定フラグがtrueの場合、ウィンドウを強制クローズする。
        if (nowFirstOpen && isWindowClose) {
            closeActionPerformed();
        }
        //CWK2-0129FC 修正終了
        //削除処理実行(「はい」ボタン押下時)
        if (answer == DialogConstants.YES_OPTION) {
            //削除処理実行
            deleteActionPerformed();
        } else if (answer == DialogConstants.OK_OPTION) {
            return;
        } else if (answer == DialogConstants.NO_OPTION) {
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

            // II-V1-4 変更開始
            // 右クリックされたとき
            // if (event.getButton() == MouseEvent.BUTTON3) {
            if (event.getModifiers() == MouseEvent.BUTTON3_MASK) {
                // II-V1-4 変更終了
                // ポップアップメニューをテーブル上に表示
                // CWK2-0277SI4 修正開始
//                popupMenu.show(termTable, event.getX(), event.getY());
                popupMenu.show(getVisibleTable(), event.getX(), event.getY());
                // CWK2-0277SI4 修正終了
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
     * <p>Copyright(c) 2005,2027 NTT Anode Energy Corporation. All rights reserved.</p>
     * <p>$Revision: 1.1.1.1 $</p>
     * @author 木下 章子
     * @author 2026/03/09 彭 淮靖 IV-V1-2-1 変更
     */
    protected final class TermGroupTableMouseListener extends MouseAdapter {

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
            // CWK2-0277SI4 修正開始
//            JCCellPosition cp = termTable.XYToCell(event.getX(), event.getY());
            // IV-V1-2-1 削除行
            //JCCellPosition cp = getVisibleTable().XYToCell(event.getX(), event.getY());
            // CWK2-0277SI4 修正終了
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
            // CWK2-0277SI4 修正開始
//            BaseTableDataModel tableDataModel = (BaseTableDataModel) termTable.getDataSource();
            // IV-V1-2-1 変更行
            // BaseTableDataModel tableDataModel = (BaseTableDataModel) getVisibleTable().getDataSource();
            BaseTableDataModel tableDataModel = getVisibleTable().getBaseTableDataModel();
            // CWK2-0277SI4 修正終了

            // マウスで選択された行を取得
            IBaseTableRow tableRow = tableDataModel.getTableRow(cpRow);

            // 行が所属する行グループを取得
            IBaseTableRowGroup group = tableRow.getTableRowGroup();
            // IV-V1-2-1 追加行
            getVisibleTable().setSelection(group);

            if (group != null && group instanceof PopupTableRowGroup) {
                if (group.getTableRow(0).getValueAt(1) != null) {
                    //カーソルのあたっているレコードを取得する
                    keyTermGroupName = (String)group.getTableRow(0).getValueAt(1);
                    keyTermGroupId = Long.parseLong((String)group.getTableRow(0).getValueAt(3));
                    //選択されているグループを取得する
                    //CWK2-0277SI4 削除開始
//                    deleteTableRowGroup = group;
                    //CWK2-0277SI4 削除終了

                    PopupTableRowGroup group2 = (PopupTableRowGroup) group;
                    // 行グループにマウスでクリックされたことを通知
                    group2.mouseClicked(event);
                }
            }
        }
    }

}

/*
 * $Log: SetupTermGroupCL.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */

