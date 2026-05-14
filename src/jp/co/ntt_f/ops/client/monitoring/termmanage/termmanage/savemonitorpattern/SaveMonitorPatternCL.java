package jp.co.ntt_f.ops.client.monitoring.termmanage.termmanage.savemonitorpattern;

import java.awt.Component;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
// IV-V1-2-1 追加開始
import java.awt.Color;
// IV-V1-2-1 追加終了
//CWK2-0281SI4 追加開始
import java.lang.reflect.InvocationTargetException;
//CWK2-0281SI4 追加終了
import java.util.List;

import javax.swing.JLabel;
import javax.swing.JList;
import javax.swing.JOptionPane;
// IV-V1-2-1 追加開始
import javax.swing.JScrollPane;
import javax.swing.JViewport;
// IV-V1-2-1 追加終了
import javax.swing.ListCellRenderer;
import javax.swing.SwingUtilities;
// IV-V1-2-1 追加開始
import javax.swing.border.BevelBorder;
import javax.swing.border.LineBorder;
// IV-V1-2-1 追加終了
// IV-V1-2-1 削除行
// import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.client.base.gui.adapter.CloseButtonActionAdapter;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseButton;
// IV-V1-2-1 変更行
//import jp.co.ntt_f.ops.client.base.gui.widgets.BaseCellStyle;
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.BaseCellStyle;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseComboBox;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseComboBoxItem;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseDialog;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseFocusTraversalPolicy;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseLabel;
import jp.co.ntt_f.ops.client.base.gui.widgets.BasePanel;
// IV-V1-2-1 変更開始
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
// IV-V1-2-1 変更終了
// IV-V1-2-1 追加行
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.MyBevelBorder;
import jp.co.ntt_f.ops.client.base.util.ClientUtil;
import jp.co.ntt_f.ops.client.base.util.FontFactory;
import jp.co.ntt_f.ops.client.common.constants.BaseColorConstants;
import jp.co.ntt_f.ops.client.common.constants.DialogConstants;
import jp.co.ntt_f.ops.client.common.constants.ScreenColorConstants;
import jp.co.ntt_f.ops.client.monitoring.base.AbstractMonitoringFrame;
import jp.co.ntt_f.ops.client.monitoring.common.termmanage.cp.TermManageCP;
import jp.co.ntt_f.ops.client.monitoring.common.termmanage.gui.widgets.TermManageTextField;
import jp.co.ntt_f.ops.client.monitoring.termmanage.alarmpublishing.publishingconnect.PublishingConnect;
import jp.co.ntt_f.ops.client.monitoring.termmanage.termmanage.dispmonitorsttnmonitorterm.DispMonitorSttnMonitorTermCL;
import jp.co.ntt_f.ops.client.monitoring.termmanage.termmanage.setupmonitorpattern.SetupMonitorPatternCL;
import jp.co.ntt_f.ops.message.cs.termmanage.termmanage.savemonitorpattern.SaveMonitorPatternBO;
// IV-V1-2-1 削除行
// import jp.co.nttcom.parts.io.MessageHandlingHelper;

// IV-V1-2-1 削除行
//import com.klg.jclass.table.JCCellBorder;
//import com.klg.jclass.table.JCTableEnum;
//IV-V1-2-1 追加行
import jp.co.ntt_f.ops.client.base.util.GraphicsUtil;

/**
 * <p>[概 要] 監視パターン保存機能の端末管理画面クラスです。</p>
 * <p>[詳 細] 常駐パスの同期処理を行っています。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] JDK 21.0.8, Raspberry 1.4.1</p>
 * <p>[履 歴] 2006/03/23 CWK2-0028SP 対応。
 *            2006/04/27 CWK2-0124FC 対応。
 *            2006/05/16 CWK2-0281SI4 対応。
 *            2026/04/08 IV-V1-2-1 変更。</p>
 * <p>Copyright(c) 2005,2027 NTT Anode Energy Corporation. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 木下 章子
 * @author 2006/03/23 瀧宮 善正 CWK2-0028SP バグ修正
 * @author 2006/04/27 上間 祐芳 CWK2-0124FC 初期情報取得失敗時画面を強制クローズ
 * @author 2006/05/16 瀧宮 善正 CWK2-0281SI4 ダブルバッファ対応
 * @author 2026/04/08 曹 卓卿 IV-V1-2-1 変更
 */
public final class SaveMonitorPatternCL extends AbstractMonitoringFrame {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SaveMonitorPatternCL.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    // IV-V1-2-1 削除開始
//    private static final MessageHandlingHelper MHH
//        = MessageHandlerUtil.getMessageHandlingHelper(SaveMonitorPatternCL.class);
    // IV-V1-2-1 削除終了
    /**
     * 機能IDです。
     */
    public static final String FUNCTION_ID = "B020200";

    /**
     * 電文IDです。
     */
    public static final String MESSAGE_ID = "AB0002";

    /**
     * 画面名称です。
     */
    public static final String FUNCTION_NAME = "監視パターン保存";

    /**
     * テーブルカラムヘッダのデータです。
     */
    private static final String[] TABLE_COLUMN_HEDAER = {"No.", "パターン名", "運用中", ""};

    /**
     * テーブルカラムヘッダグループの列数です。
     */
    private static final int TABLE_COLUMN_SIZE = TABLE_COLUMN_HEDAER.length;

    // IV-V1-2-1 追加開始
    /**
     * パネルのヘッダーテーブルです。
     */
    private BaseTable headerTable = null;

    /**
     * スクロールペインです。
     */
    private JScrollPane sPane;

    /**
     * スクロールバーの幅です。
     */
    private static final int WIDTH_SCROLL_BAR = 17;

    /**
     * ヘッダテーブルの背景色です。
     */
    private Color headerColor = BaseColorConstants.BACK_TABLE_COLUMN;

    /**
     * エリア設定テーブルです。
     */
    private BaseTable areaSetupTable = null;

    // IV-V1-2-1 追加終了

    //CWK2-0281SI4 削除開始
//    /**
//     * 接続の取得に失敗した場合に出力する異常ログのメッセージ ID です。
//     */
//    private static final String CONNECTION_ERROR = "LZ00112";
//
//    /**
//     * 接続の取得に失敗した場合に出力する異常ログのメッセージ ID です。
//     */
//    private static final String CONNECTION_TIMEOUT_ERROR = "LZ00103";
//
//    /**
//     * 端末、配信サーバー間でエラーが発生した場合の埋め込みメッセージです。
//     */
//    private static final String[] ERR_MSG = {"端末", "配信サーバ"};
    //CWK2-0281SI4 削除終了

    /**
     * 画面間パラメータ取得です。
     */
    private TermManageCP param = null;

    /**
     * メインパネルです。
     */
    private BasePanel mainPanel = null;

    /**
     * パターンNo.ラベルです。
     */
    private BaseLabel patternNoLabel = null;

    /**
     * パターン名称ラベルです。
     */
    private BaseLabel patternNameLabel = null;

    /**
     * パターンNo.コンボボックスです。
     */
    private BaseComboBox patternNoComboBox = null;

    /**
     * パターン名称テキストフィールドです。
     */
    private TermManageTextField patternNameTextField = null;

    /**
     * 登録ボタンです。
     */
    private BaseButton entryButton = null;

    /**
     * 閉じるボタンです。
     */
    private BaseButton closeButton = null;

    /**
     * 全パターン表示テーブルです。
     */
    private BaseTable patternTable = null;

    /**
     * バッファテーブルです。
     */
    private BaseTable bufferTable = null;

    /**
     * テーブルの詳細列データ格納配列です。
     */
    private List tableCol = null;

    /**
     * ダイアログボックスです。
     */
    private BaseDialog dialog = null;

    /**
     * リクエスト用ビジネスオブジェクトです。
     */
    private SaveMonitorPatternBO reqMessage = null;

    /**
     * 自画面の親フレームです。
     */
    AbstractMonitoringFrame parentFrame = null;

    /**
     * 監視パターン名称格納領域です。
     */
    private String kansipNm = null;

    //CWK2-0124FC 修正開始
    /**
     * 初回表示時判定フラグ（executeInfoDispが最初によばれる時にfalseにする）
     */
    private boolean nowFirstOpen = true;

    /**
     * ウィンドウクローズ判定フラグ
     */
    private boolean isWindowClose = false;
    //CWK2-0124FC 修正終了

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public SaveMonitorPatternCL() {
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
        //タイトルを設定する
        this.setTitle("監視パターン保存");
        //IV-V1-2-1 変更行
        //this.setBounds(ClientUtil.getKeepRectangle(FUNCTION_ID, 365, 363));
        this.setBounds(ClientUtil.getKeepRectangle(FUNCTION_ID,
         365 + GraphicsUtil.WINDOW_MARGIN_LEFT + GraphicsUtil.WINDOW_MARGIN_RIGHT,
         363 + GraphicsUtil.WINDOW_MARGIN_TOP + GraphicsUtil.WINDOW_MARGIN_BOTTOM));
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
        // 「パターンNo.コンボボックス」をフォーカスオーダー次に設定
        order.addOrderComponent(patternNoComboBox);
        // 「パターン名称テキストフィールド」をフォーカスオーダー次に設定
        order.addOrderComponent(patternNameTextField);
        // 「登録ボタン」をフォーカスオーダー次に設定
        order.addOrderComponent(entryButton);
        // 「閉じるボタン」をフォーカスオーダー次に設定
        order.addOrderComponent(closeButton);
        return order;
    }

    // IV-V1-2-1 追加開始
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
            int colorStyle, int rowIndexInGroup) {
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
            cellStyle.setBorder(new MyBevelBorder(BevelBorder.LOWERED, true, true, true, true));
            cellStyle.setBackground(BaseColorConstants.BACK_TABLE_CELL);

        } else {
            cellStyle.setBackground(headerColor);
            if (rowIndexInGroup == 0) {
                cellStyle.setBorder(new MyBevelBorder(BevelBorder.RAISED, true, true,
                        false, true));
            } else {
                cellStyle.setBorder(new MyBevelBorder(BevelBorder.RAISED, false, true,
                        true, true));
            }
        }
        return cellStyle;
    }

    /**
     * <p>[概 要] カラムヘッダーを生成して返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     *
     * @return 生成されたカラムヘッダー
     */
    private BaseTableRowGroup createColumnHeader(int colSize, String[] colHeader,
            int tableFlg) {

        // カラムヘッダ行グループの生成
        BaseTableRowGroup columnHeader = new BaseTableRowGroup(colSize);

        // カラムヘッダ行の生成
        BaseTableRow colRow = new BaseTableRow(colSize);

        BaseCellStyle cellStyle = new BaseCellStyle();

        for (int rowloop = 0; rowloop < colSize; rowloop++) {
            // カラムヘッダセルの値を設定
            colRow.setValueAt(colHeader[rowloop], rowloop);
            //cellStyle = getCellStyle(JLabel.CENTER, 0, 1);
            cellStyle = getCellStyle(JLabel.CENTER, 0, 1, 0);
            cellStyle.setBackground(new Color(205, 205, 205));
            cellStyle.setBorder(
                    new MyBevelBorder(BevelBorder.RAISED, true, true, true, true));

            if (tableFlg == 1 || tableFlg == 3) {
                cellStyle.setBorder(
                        new MyBevelBorder(BevelBorder.RAISED, true, true, true, true));
            } else {
                cellStyle.setBorder(
                        new MyBevelBorder(BevelBorder.RAISED, true, true, false, true));
            }

            colRow.setCellStyleAt(cellStyle, rowloop); // セルスタイルの設定
        }
        // カラムヘッダ行グループに追加する
        columnHeader.addTableRow(colRow);
        return columnHeader;
    }
    // IV-V1-2-1 追加終了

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
            mainPanel.add(getPatternNoLabel(), null);
            mainPanel.add(getpatternNameLabel(), null);
            mainPanel.add(getPatternNoComboBox(), null);
            mainPanel.add(getPatternNameTextField(), null);
            mainPanel.add(getEntryButton(), null);
            mainPanel.add(getCloseButton(), null);
            mainPanel.add(getCloseButton(), null);
            mainPanel.add(getTable(), null);
            mainPanel.add(getBufferTable(), null);
            // IV-V1-2-1 追加開始
            // ヘッダのサイズ
            int[] columnWidth = {25, 250, 45};
            int tableWidth = 0;
            for (int i = 0; i < columnWidth.length; i++) {
                tableWidth += columnWidth[i];
            }

            // ヘッダーテーブル作成
            headerTable = createTable();

            BaseTableRowGroup columnHeader =
                    createColumnHeader(TABLE_COLUMN_SIZE, TABLE_COLUMN_HEDAER, 1);

            headerTable.setColumnHeader(columnHeader);
            headerTable.setLocation(10, 80);
            headerTable.setSize(tableWidth + WIDTH_SCROLL_BAR, 20);

            // ヘッダーテーブル用のスクロールペインを生成
            JScrollPane sPaneHeader =
                    new JScrollPane(JScrollPane.VERTICAL_SCROLLBAR_NEVER,
                            JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);
            sPaneHeader.setLocation(10, 65);
            sPaneHeader.setSize(tableWidth + WIDTH_SCROLL_BAR, 22);
            sPaneHeader.setVisible(true);
            sPaneHeader.setViewportView(headerTable);
            sPaneHeader.setBorder(new LineBorder(Color.BLACK, 0));
            // スクロールペインのスクロールバー表示領域の背景色を設定
            sPaneHeader.getViewport().setBackground(BaseColorConstants.BACK_WIDGETS);
            mainPanel.add(sPaneHeader, null);

            // スクロールバーの表示設定を垂直は必要になったら表示、水平も必要になったら表示に設定して生成
            sPane = new JScrollPane(JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED, JScrollPane.HORIZONTAL_SCROLLBAR_AS_NEEDED);
            sPane.setLocation(10, 86);
            sPane.setSize(tableWidth + WIDTH_SCROLL_BAR, 210);
            sPane.setBorder(new LineBorder(Color.BLACK, 0));
            sPane.setViewport(new JViewport());
            sPane.getViewport().setBackground(BaseColorConstants.BACK_WIDGETS);
            sPane.setVisible(true);

            // テーブル作成
            getTable();

            mainPanel.add(sPane, null);
            // IV-V1-2-1 追加終了
        }
        return mainPanel;
    }

    /**
     * <p>[概 要] パターンNo.ラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return パターンNo.ラベル
     */
    private BaseLabel getPatternNoLabel() {
        if (patternNoLabel == null) {
            patternNoLabel = new BaseLabel("パターンNo. :");
            patternNoLabel.setLocation(10, 5);
            patternNoLabel.setSize(80, 25);
        }
        return patternNoLabel;
    }

    /**
     * <p>[概 要] パターン名称ラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return パターン名称ラベル
     */
    private BaseLabel getpatternNameLabel() {
        if (patternNameLabel == null) {
            patternNameLabel = new BaseLabel("パターン名 :");
            patternNameLabel.setLocation(10, 35);
            patternNameLabel.setSize(80, 25);
            patternNameLabel.setFont(FontFactory.getDefaultBoldFont());
        }
        return patternNameLabel;
    }

    /**
     * <p>[概 要] パターンNo.コンボボックスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return パターンNo.コンボボックス
     */
    private BaseComboBox getPatternNoComboBox() {
        if (patternNoComboBox == null) {
            patternNoComboBox = new BaseComboBox();
            patternNoComboBox.setLocation(95, 5);
            patternNoComboBox.setSize(40, 25);
        }
        return patternNoComboBox;
    }

    /**
     * <p>[概 要] パターン名称テキストフィールドを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return パターン名称テキストフィールド
     */
    private BaseTextField getPatternNameTextField() {
        if (patternNameTextField == null) {
            patternNameTextField = new TermManageTextField();
            patternNameTextField.setLocation(95, 35);
            patternNameTextField.setSize(250, 25);
            patternNameTextField.setLimitLen(40, false);
        }
        return patternNameTextField;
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
                    //登録チェックを行います。
                    String retMessageId = entryCheck();
                    if (retMessageId != null) {
                        //登録処理ダイアログを表示します。
                        getEntryDialog(retMessageId);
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
     * @return 閉じるボタン
     */
    private BaseButton getCloseButton() {
        if (closeButton == null) {
            closeButton = new BaseButton("閉じる");
            closeButton.setLocation(237, 301);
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

        if (patternTable == null) {
            patternTable = createTable();
            patternTable.setVisible(false);
        }
        return patternTable;
    }

    /**
     * <p>[概 要] パターン情報テーブルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return パターン情報テーブル
     */
    private BaseTable createTable() {
        
        //テーブルの生成
        // IV-V1-2-1 変更行
        //BaseTable table = new BaseTable();
        BaseTableDataModel model = new BaseTableDataModel();

        // IV-V1-2-1 削除開始
        //セルの選択状態を暗くする
        //table.getCellAreaHandler().setTableCellInfo(new BaseTableCellInfo());
        //選択できない状態にする
        //table.setSelectionPolicy(JCTableEnum.SELECT_NONE);
        //カラムヘッダ行グループの生成
        //BaseTableRowGroup columnHeader = new BaseTableRowGroup(TABLE_COLUMN_SIZE);
        
        //カラムヘッダ行の生成
        //BaseTableRow colRow = new BaseTableRow(TABLE_COLUMN_SIZE);
        //for (int groupLoop = 0; groupLoop < TABLE_COLUMN_HEDAER.length; groupLoop++) {
        //    //カラムヘッダセルの値を設定
        //    colRow.setValueAt(TABLE_COLUMN_HEDAER[groupLoop], groupLoop);
//
        //    //カラムヘッダ行のセルスタイルの設定
        //    BaseCellStyle cellStyle = new BaseCellStyle();
        //    cellStyle.setEditable(false);
        //    //cellStyle.setCellBorder(new JCCellBorder(JCTableEnum.BORDER_OUT));
        //    cellStyle.setBorder(new MyBevelBorder(BevelBorder.LOWERED, true, true, true, true));
        //    cellStyle.setHorizontalAlignment(JLabel.CENTER);
        //    cellStyle.setVerticalAlignment(JLabel.CENTER);
        //    colRow.setCellStyleAt(cellStyle, groupLoop);
        //}
        ////カラムヘッダ行グループに追加する
        //columnHeader.addTableRow(colRow);
        // IV-V1-2-1 削除終了

        //列幅
        // IV-V1-2-1 変更行
        //int[] columnWidth = {25, 250, 45, 0, 0};
        int[] columnWidth = {25, 250, 45};
        BaseTable table = new BaseTable(model, columnWidth);

        // IV-V1-2-1 削除行
        //テーブルへヘッダ行の設定
        //table.setColumnHeader(columnHeader, columnWidth);

        //テーブルの設定
        table.setEnabled(true);

        // IV-V1-2-1 削除開始
        //table.setLocation(10, 65);
        //table.setSize(340, 231);
        //垂直スクロールバーを必要なときに設定
        //table.setVertSBDisplay(JCTableEnum.SCROLLBAR_AS_NEEDED);

        //テーブル行の高さを設定
        //table.setPixelHeight(JCTableEnum.ALL, 21);// 行の高さを設定
        // IV-V1-2-1 削除終了
        // IV-V1-2-1 追加行
        // 行の高さを設定
        table.setRowHeight(21);

        table.repaint();
        return table;
    }

    /**
     * <p>[概 要] 行グループを作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param rowBo 行データ
     * @return 行グループオブジェクト
     */
    private BaseTableRowGroup makeGroup(SaveMonitorPatternBO rowBo) {
        BaseTableRowGroup detailRowGroup = new BaseTableRowGroup(TABLE_COLUMN_SIZE);
        BaseTableRow detailRow = new BaseTableRow(TABLE_COLUMN_SIZE);

        //列ループ
        for (int rowLoop = 0; rowLoop < TABLE_COLUMN_SIZE; rowLoop++) {

            //セルに値を設定する
            switch(rowLoop) {
                case 0:        //No.を設定
                    detailRow.setValueAt(rowBo.getKansipCd(), rowLoop);

                    if (rowBo.getKansipUnyoFlg() == 1) {
                        if (param.getMonitorPtnCd().equals("0")) {
                            //コンボボックスにパターンNo.を設定します
                            patternNoComboBox.addBaseComboBoxItem(new BaseComboBoxItem(rowBo.getKansipCd()));
                        }
                    } else {
                        //コンボボックスにパターンNo.を設定します
                        patternNoComboBox.addBaseComboBoxItem(new BaseComboBoxItem(rowBo.getKansipCd()));
                    }
                    break;
                case 1:        //パターン名を設定
                    detailRow.setValueAt(rowBo.getKansipNm(), rowLoop);
                    break;
                case 2:        //運用中を設定
                    if (rowBo.getKansipUnyoFlg() == 1) {
                        detailRow.setValueAt("○", rowLoop);
                        //画面受取パラメータの監視パターンCDが"0"の場合、コンボボックスの
                        //パターンCDを運用中のパターンCDに変更する。
                        if (param.getMonitorPtnCd().equals("0")) {
                            for (int i = 0; i < patternNoComboBox.getItemCount(); i++) {
                                BaseComboBoxItem item = (BaseComboBoxItem)patternNoComboBox.getItemAt(i);
                                if (item.getCode().equals(rowBo.getKansipCd())) {
                                    patternNoComboBox.setSelectedItem(item);
                                }
                            }
                        }
                    }
                    break;
                case 3:        //更新年月日を設定
                    if (rowBo.getKansipNm() != null) {
                        detailRow.setValueAt(rowBo.getRecTimestamp(), rowLoop);
                    }
                    break;
                default:
                    break;
            }

            //セルスタイルの設定
            BaseCellStyle cellStyle = new BaseCellStyle();                       //セルスタイルの生成()
            cellStyle.setEditable(false);                                        //セル編集可否設定()
            // IV-V1-2-1 削除行
            //cellStyle.setCellBorderSides(JCTableEnum.BORDERSIDE_ALL);            //セルボーダー設定
            // IV-V1-2-1 追加開始
            //セルボーダー設定
            cellStyle.setBorder(new MyBevelBorder(BevelBorder.LOWERED, true, true, true, true));
            cellStyle.setBackground(BaseColorConstants.BACK_TABLE_CELL);
            // IV-V1-2-1 追加終了

            //No.を右詰めに設定
            if (rowLoop == 0) {
                cellStyle.setHorizontalAlignment(JLabel.RIGHT);
            //パターン名を左詰に設定
            } else if (rowLoop == 1 || rowLoop == 3) {
                cellStyle.setHorizontalAlignment(JLabel.LEFT);
            } else {
                cellStyle.setHorizontalAlignment(JLabel.CENTER);
            }
            cellStyle.setVerticalAlignment(JLabel.CENTER);                        //垂直位置設定(中央)

            cellStyle.setForeground(BaseColorConstants.FORE_WIDGETS);                                 //セル文字色設定(黒)

            //行にスタイルを設定
            detailRow.setCellStyleAt(cellStyle, rowLoop);
        }
        //行グループに行を設定
        detailRowGroup.addTableRow(detailRow);
        return detailRowGroup;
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

        //CWK2-0028SP 修正開始
        param.setFrame(null);
        //CWK2-0028SP 修正終了

        //自画面を破棄
        this.dispose();
    }

    /**
     * <p>[概 要] 現在監視パターン保存機能の画面に表示されているテーブルを返します。</p>
     * <p>[詳 細] ダブルバッファリングされたテーブルのうち、このメソッドが呼び出された
     *            時点で監視パターン保存機能の画面に表示されているテーブルを返します。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0281SI4 対応により追加。</p>
     * @return 監視パターン保存機能の画面に表示されているテーブル
     */
    private BaseTable getVisibleTable() {

        // 監視パターン保存テーブルが表示されている場合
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
        reqMessage = new SaveMonitorPatternBO();
        //処理Idの設定
        reqMessage.setProcessId("init");

        // 登録ボタンのイベント処理を非同期で行うスレッド
        SaveMonitorPatternEventThread thread = new SaveMonitorPatternEventThread(this, reqMessage);
        thread.start();

    }

    /**
     * <p>[概 要] 監視パターン情報登録処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void entryPatternInfo() {
        // メッセージを生成
        reqMessage = new SaveMonitorPatternBO();
        //処理IDをセット
        reqMessage.setProcessId("save");
        //監視パターンCD(コンボボックスデータ)をセット
        reqMessage.setKansipCdCmb(patternNoComboBox.getSelectedCode());
        //監視パターンCD(画面間パラメータ)をセット
        reqMessage.setKansipCdCp(param.getMonitorPtnCd());
        //監視パターン名称
        reqMessage.setKansipNm(patternNameTextField.getText());

        // 登録ボタンのイベント処理を非同期で行うスレッド
        SaveMonitorPatternEventThread thread = new SaveMonitorPatternEventThread(this, reqMessage);
        thread.start();
    }

    /**
     * <p>[概 要] 結果電文の反映処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param resMessage 結果電文
     */
    public void executeInfoDisp(SaveMonitorPatternBO resMessage) {
        //CWK2-0124FC 修正開始
        //ウィンドウが初期表示の場合のみフラグにfalseを設定する。
        if (nowFirstOpen) {
            nowFirstOpen = false;
        }
        //CWK2-0124FC 修正終了

        //初期情報反映
        if (resMessage.getProcessId().equals("init")) {

            //CWK2-0281SI4 修正開始
//            patternTable.removeAllData();             //全レコードを削除
            //CWK2-0281SI4 修正修了
            //テーブル展開用配列に詳細データを格納
            tableCol = resMessage.getDetail();
            if (tableCol != null) {
                createTableDetail();
            }
            //パターン保存時(画面間パラメータの監視パターンCD = 0)
            if (param.getMonitorPtnCd() == "0") {
                for (int i = 0; i < tableCol.size(); i++) {
                    SaveMonitorPatternBO bo = new SaveMonitorPatternBO();
                    bo = (SaveMonitorPatternBO)tableCol.get(i);
                    //運用中FLGが1のレコードのパターン名を表示
                    if (bo.getKansipUnyoFlg() == 1) {
                        kansipNm = bo.getKansipNm();
                        SwingUtilities.invokeLater(new Runnable() {
                            public void run() {
                                patternNameTextField.setText(kansipNm);
                            }
                        });
                    }
                }
            }

            //コンボボックスの変更があった場合、パターン名称テキストフィールドに
            //パターンNo.の一致するテーブルのパターン名称を設定する。
            patternNoComboBox.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {
                    //CWK2-0281SI4 修正開始
//                    if (patternTable != null) {
                    if (getVisibleTable() != null) {
                    //CWK2-0281SI4 修正終了
                        // テーブルからデータソースを取得
                        //CWK2-0281SI4 修正開始
//                        BaseTableDataModel tableDataModel = (BaseTableDataModel) patternTable.getDataSource();
                        // IV-V1-2-1 変更行
                        //BaseTableDataModel tableDataModel = (BaseTableDataModel) getVisibleTable().getDataSource();
                        BaseTableDataModel tableDataModel = (BaseTableDataModel) getVisibleTable().getModel();
                        //CWK2-0281SI4 修正終了

                        //名称の取得
                        int numRows = tableDataModel.getNumRows();
                        for (int i = 1; i < numRows; i++) {
                            IBaseTableRow tableRow = tableDataModel.getTableRow(i);
                            IBaseTableRowGroup group = tableRow.getTableRowGroup();
                            if (group.getTableRow(0).getValueAt(0).toString()
                                    .equals(patternNoComboBox.getSelectedCode())) {
                                if (group.getTableRow(0).getValueAt(1) != null) {
                                    //パターン名称をセット
                                    patternNameTextField.setText(group.getTableRow(0).getValueAt(1).toString());
                                    //テーブルを再表示
                                    //CWK2-0281SI4 修正開始
//                                    patternTable.repaint();
                                    getVisibleTable().repaint();
                                    //CWK2-0281SI4 修正終了
                                } else {
                                    //未登録監視パターンを選択した場合、パターン名称に空白をセット
                                    patternNameTextField.setText("");
                                }
                            }
                        }
                    }
                }
             });

        //保存情報反映
        } else if (resMessage.getProcessId().equals("save")) {

            //全レコードを削除
            //CWK2-0281SI4 修正開始
//            patternTable.removeAllData();
            //CWk2-0281SI4 修正修了
            // 保存前に選択されていたコンボボックスのインデックスを取得
            int beforeIndex = patternNoComboBox.getSelectedIndex();
            //パターンコンボボックスクリア
            patternNoComboBox.removeAllItems();
            //テーブル展開用配列に詳細データを格納
            tableCol = resMessage.getDetail();
            if (tableCol != null) {
                createTableDetail();
            }
            //保存前に選択されていたコンボ状態に設定
            patternNoComboBox.setSelectedIndex(beforeIndex);
        }

    }

    /**
     * <p>[概 要] 画面を非活性制御します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    protected void setErrorEnabled() {
        //CWK2-0124FC 修正開始
        isWindowClose = true;  //ウィンドウクローズ判定フラグに閉じる設定する。
        //CWK2-0124FC 修正終了

        entryButton.setEnabled(false);  //登録ボタンを非活性にする
        patternNameTextField.setEnabled(false); // パターン名テキスト
        patternNoComboBox.setEnabled(false); // パターンＮＯコンボ


        closeButton.requestFocus();      //閉じるボタンにフォーカスを移す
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
     * @param dialogMessageId        メッセージID
     * @param dialogMessageType      ダイアログメッセージタイプ
     * @param dialogMessage          ダイアログメッセージ
     * @return ダイアログ
     */
    private BaseDialog getDialog(String    dialogMessageId,
                                  int      dialogMessageType,
                                  String[]  dialogMessage) {

        //ダイアログの取得
        BaseDialog commonDialog = BaseDialog.createDialog(this,
                                                          this.getTitle(),
                                                          null,
                                                          DialogConstants.BUTTON_KIND_OK,
                                                          dialogMessageType,
                                                          dialogMessageId,
                                                          dialogMessage
                                                          );
        return commonDialog;
    }

    /**
     * <p>[概 要] 登録確認ダイアログを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param retMessageId メッセージID
     */
    private void getEntryDialog(String retMessageId) {
        String[] message = {""};

        //登録確認ダイアログを表示
        dialog = BaseDialog.createDialog(this,
                                         this.getTitle(),
                                         null,
                                         DialogConstants.BUTTON_KIND_YESNO,
                                         DialogConstants.MESSAGE_KIND_QUESTION,
                                         retMessageId,
                                         message
                                         );

        dialog.showDialog();
    }

    /**
     * <p>[概 要] 登録チェック処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return メッセージID
     */
    private String entryCheck() {
        //リターンメッセージID
        String retMessageId = null;

        //パターン名が入力されていない場合
        if (patternNameTextField.getText() == null
                || patternNameTextField.getText().equals("")) {
            String[] strMessage = {""};
            //パターン名入力エラーダイアログを表示
            dialog = getDialog("CB02004"
                             , DialogConstants.MESSAGE_KIND_WARNING
                             , strMessage);
            dialog.showDialog();
            return retMessageId;
        }

        // テーブルからデータソースを取得
        // CWK2-0281SI4 修正開始
//        BaseTableDataModel tableDataModel = (BaseTableDataModel) patternTable.getDataSource();
        // IV-V1-2-1 変更行
        //BaseTableDataModel tableDataModel = (BaseTableDataModel) getVisibleTable().getDataSource();
        BaseTableDataModel tableDataModel = (BaseTableDataModel) getVisibleTable().getModel();
        
        // CWK2-0281SI4 修正修了

        //パターンNo.コンボボックスの選択アイテムを取得
        String selectedPtnNo = patternNoComboBox.getSelectedCode();

        //パターン名が重複していないかどうかチェックする。
        int numRows = tableDataModel.getNumRows();
        for (int i = 1; i < numRows; i++) {

            //テーブルの詳細テーブル行を1件取得する。
            IBaseTableRow tableRow2 = tableDataModel.getTableRow(i);
            IBaseTableRowGroup group2 = tableRow2.getTableRowGroup();
            //名称が重複している場合、かつ、重複しているレコードがこれから登録しようとしているレコードでない
            //場合、エラーメッセージを表示
            if (group2.getTableRow(0).getValueAt(1) != null) {
                if (group2.getTableRow(0).getValueAt(1).toString().equals(patternNameTextField.getText().toString())
                        && i != Integer.parseInt(selectedPtnNo)) {
                    //パターン名入力エラーダイアログを表示
                    dialog = getDialog("CB02004"
                                     , DialogConstants.MESSAGE_KIND_WARNING
                                     , null);
                    dialog.showDialog();
                    return retMessageId;
                }
            }
            //画面受取パラメータ.パターンCDが"0"以外で、
            //運用中のレコードに複写しようとしている場合、エラー
            if (param.getMonitorPtnCd() != "0") {
                if (group2.getTableRow(0).getValueAt(2) != null) {
                    if (group2.getTableRow(0).getValueAt(2).toString().equals("○")
                            && group2.getTableRow(0).getValueAt(0).toString()
                            .equals(patternNoComboBox.getSelectedItem().toString())) {
                        //複写エラーダイアログを表示
                        dialog = getDialog("CB02006"
                                         , DialogConstants.MESSAGE_KIND_WARNING
                                         , null);
                        dialog.showDialog();
                        return retMessageId;
                    }
                }
            }
        }

        // コンボボックスで選択されているパターンNo.の行を取得
        // テーブルヘッダの行数分を + 1している。
        for (int i = 1; i < numRows; i++) {
            IBaseTableRow tableRow = tableDataModel.getTableRow(i);
            IBaseTableRowGroup group = tableRow.getTableRowGroup();
            if (patternNoComboBox.getSelectedCode().equals(group.getTableRow(0).getValueAt(0))) {
                //登録しようとしているパターンが登録されていない場合
                if (group.getTableRow(0).getValueAt(1) == null
                        || group.getTableRow(0).getValueAt(1).equals("")) {
                    retMessageId = "CB02003";
                    break;
                //登録しようとしているパターンが既に登録されている場合
                } else {
                    retMessageId = "CB02002";
                    break;
                }
            }
        }
        return retMessageId;
    }

    /**
     * <p>[概 要] テーブル行詳細をテーブルに追加します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void createTableDetail() {

        //CWK2-0281SI4 修正開始
//        SwingUtilities.invokeLater(new Runnable() {
//            public void run() {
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
        //CWK2-0281SI4 修正終了

        BaseTableRowGroup[] tableRow = new BaseTableRowGroup[tableCol.size()];

        if (tableCol != null) {
            for (int i = 0; i < tableCol.size(); i++) {
                tableRow[i] = makeGroup((SaveMonitorPatternBO)(tableCol.get(i)));
            }
        }
        // テーブルに追加
        //CWK2-0281SI4 修正開始
//        getTable().addTableRowGroups(tableRow);
//
//        SwingUtilities.invokeLater(new Runnable() {
//            public void run() {
//                getTable().setVisible(true);
//                getBufferTable().setVisible(false);
//                ComboCellRenderer renderer = new ComboCellRenderer();
//                patternNoComboBox.setRenderer(renderer);
//
//            }
//        });
        notVisibleTable.addTableRowGroups(tableRow);
        try {
            SwingUtilities.invokeAndWait(new Runnable() {
                public void run() {
                    visibleTable.setVisible(false);
                    notVisibleTable.setVisible(true);
                    ComboCellRenderer renderer = new ComboCellRenderer();
                    patternNoComboBox.setRenderer(renderer);        
                    
                    //IV-V1-2-1 追加開始
                    areaSetupTable = notVisibleTable;
                    sPane.setViewportView(areaSetupTable);
                    //IV-V1-2-1 追加終了
                }
            });
        } catch (InterruptedException e) {
            // 対応する必要はありません
        } catch (InvocationTargetException e) {
            // 対応する必要はありません
        }
        visibleTable.removeAllData();
        //CWK2-0281SI4 修正終了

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
     * @param newAnswer 押下ボタン情報
     */
    public void receiveDialogAnswer(int newAnswer) {
        //CWK2-0124FC 修正開始
        //ウィンドウが初期表示かつウィンドウクローズ判定フラグがtrueの場合、ウィンドウを強制クローズする。
        if (nowFirstOpen && isWindowClose) {
            closeActionPerformed();
        }
        //CWK2-0124FC 修正終了
        if (newAnswer == DialogConstants.YES_OPTION) {
            //登録でダイアログ「はい」が押下された場合、登録処理を実行する。
            entryPatternInfo();
        } else if (newAnswer == JOptionPane.OK_OPTION) {
            //OKボタンが押された場合
            return;
        } else if (newAnswer == JOptionPane.NO_OPTION) {
            return;
        }
    }

    /**
     * <p>[概 要] コンボボックスレンダラインナークラスです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
     *            使用するためには外部での同期が必要になります。</p>
     * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
     * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
     * <p>$Revision: 1.1.1.1 $</p>
     * @author 木下 章子
     */
    private final class ComboCellRenderer extends JLabel implements ListCellRenderer  {

        /**
         * 履歴情報格納変数です。
         */
        private static final String rcsid = "$Id: SaveMonitorPatternCL.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

        /**
         * <p>[概 要] コンストラクタです。</p>
         * <p>[詳 細] 透過を許可します。</p>
         * <p>[備 考] 特にありません。</p>
         */
        public ComboCellRenderer() {
            setOpaque(true);
        }

        /**
         * <p>[概 要] レンダリングされたコンボボックスコンポーネントを返す。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @param  list           ペイントしている JList
         * @param  value          list.getModel().getElementAt(index) によって返される値
         * @param  index          セルのインデックス
         * @param  isSelected     指定されたセルが選択された場合は true
         * @param  cellHasFocus   指定されたセルにフォーカスがある場合はtrue
         * @return コンボセルレンダラ
         */
         public Component getListCellRendererComponent(JList list
                                                      , Object value
                                                      , int index
                                                      , boolean isSelected
                                                      , boolean cellHasFocus) {

            /* 各項目で表示されるテキスト */
            setText(value.toString());
            setHorizontalAlignment(JLabel.RIGHT);

            if (isSelected) {
                setBackground(ScreenColorConstants.BACK_DEFAULT_SELECTED);
                setForeground(ScreenColorConstants.FORE_DEFAULT_SELECTED);
            } else {
                setBackground(ScreenColorConstants.BACK_DEFAULT_UNSELECT);
                setForeground(BaseColorConstants.FORE_WIDGETS);
            }
            return this;
        }
    }
}

/*
 * $Log: SaveMonitorPatternCL.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */

