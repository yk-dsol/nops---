package jp.co.ntt_f.ops.client.monitoring.termmanage.termmanage.dispmonitorsetupsttncustterm;

import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
//CWK2-0275SI4 追加開始
import java.lang.reflect.InvocationTargetException;
//CWK2-0275SI4 追加終了
import java.util.List;

import javax.swing.JLabel;
import javax.swing.SwingUtilities;

import com.klg.jclass.table.JCCellBorder;
import com.klg.jclass.table.JCCellPosition;
import com.klg.jclass.table.JCCellRange;
import com.klg.jclass.table.JCTableEnum;

import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.client.monitoring.base.AbstractMonitoringFrame;
import jp.co.ntt_f.ops.client.monitoring.common.termmanage.cp.TermManageCP;
import jp.co.ntt_f.ops.client.monitoring.termmanage.alarmpublishing.publishingconnect.PublishingConnect;
import jp.co.ntt_f.ops.client.monitoring.termmanage.termmanage.dispmonitorarea.DispMonitorAreaCL;
import jp.co.ntt_f.ops.client.monitoring.termmanage.termmanage.entrycustterm.EntryCustTermCL;
import jp.co.ntt_f.ops.client.monitoring.termmanage.termmanage.setupmonitorareacustterm.SetupMonitorAreaCustTermCL;
import jp.co.ntt_f.ops.client.monitoring.termmanage.termmanage.setupothercoasstinfo.SetupOtherCoAsstInfoCL;
import jp.co.ntt_f.ops.client.support.general.menuindicator.menuindicator.MenuIndicatorCL;
import jp.co.ntt_f.ops.client.base.gui.adapter.CloseButtonActionAdapter;

import jp.co.ntt_f.ops.client.base.gui.widgets.BaseButton;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseCellStyle;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseFocusTraversalPolicy;
import jp.co.ntt_f.ops.client.base.gui.widgets.BasePanel;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseTable;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseTableCellInfo;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseTableDataModel;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseTableRow;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseTableRowGroup;
import jp.co.ntt_f.ops.client.base.gui.widgets.BasePopupMenu;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseMenuItem;
//CWK2-0134FC 削除開始
//import jp.co.ntt_f.ops.client.base.gui.widgets.BaseMenu;
//CWK2-0134FC 削除終了
import jp.co.ntt_f.ops.client.base.gui.widgets.IBaseTableRow;
import jp.co.ntt_f.ops.client.base.gui.widgets.IBaseTableRowGroup;
import jp.co.ntt_f.ops.client.base.util.ClientUtil;
import jp.co.ntt_f.ops.client.common.constants.BaseColorConstants;
import jp.co.ntt_f.ops.client.common.constants.ScreenColorConstants;
import jp.co.ntt_f.ops.message.cs.termmanage.termmanage.dispmonitorsetupsttncustterm.DispMonitorSetupSttnCustTermBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 監視設定状況表示機能の端末管理画面クラスです。</p>
 * <p>[詳 細] 常駐パスの同期処理を行っています。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] JavaSE6, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/04/20 CWK2-0031FC 対応。
 *            2006/05/15 CWK2-0134FC 対応。
 *            2006/05/22 CWK2-0275SI4 対応。
 *            2006/08/23 CWK2-0127MA 対応。
 *            2012/03/29 II-V1-4 変更。</p>
 * <p>Copyright(c) 2005,2012 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 八木橋 学
 * @author 2006/04/20 上間 祐芳 CWK2-0031FC 監視区域が未設定の場合、コンテキストメニューの区域表示を非活性にする。
 * @author 2006/05/15 瀧宮 善正 CWK2-0134FC 再表示ボタンを活性化にする
 * @author 2006/05/22 瀧宮 善正 CWK2-0275SI4 ダブルバッファリング対応
 * @author 2006/08/23 西村 正英 CWK2-0127MA 二重押下防止対応
 * @author 2012/03/29 尹 喜眞 II-V1-4 変更
 * @see AbstractMonitoringFrame
 */
public final class DispMonitorSetupSttnCustTermCL extends AbstractMonitoringFrame {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: DispMonitorSetupSttnCustTermCL.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * 初期情報取得の処理IDです。
     */
    public static final String INIT_PROCESS_ID = "init";

    /**
     * 終了時（統制排他機能開放処理）の処理IDです。
     */
    public static final String UPD_FLG = "updFlg";

    /**
     * テーブルカラムヘッダのデータです。
     */
    public static final String[][] TABLE_COLUMN_HEDAER = {{"No.", "端末名", "監視区域\n設定", "他社資産設定", "", "端末状態", ""},
                                                            {"", "", "", "停電", "エンジン", "", ""}};

    /**
     * DispMonitorSetupSttnCustTermの機能IDです。
     */
    static final String FUNCTION_ID = "B021400";

    /**
     * 画面名称です。
     */
    protected static final String FUNCTION_NAME = "監視設定状況表示（お客様端末）";

    /**
     * メッセージＩＤです。
     */
    static final String MESSAGE_ID = "AB0014";

    /**
     * テーブルカラムヘッダグループの列数です。
     */
    private static final int TABLE_COLUMN_SIZE = TABLE_COLUMN_HEDAER[0].length;

    /**
     * 統制排他制御フラグです。
     */
    private boolean exFlg = false;

    /**
     * 監視端末一覧テーブルです。
     */
    private BaseTable termTable = null;

    /**
     * パターン一覧バッファテーブルです。
     */
    private BaseTable bufferTable = null;

    /**
     * メインパネルです。
     */
    private BasePanel mainPanel = null;

    /**
     * 端末登録ボタンです。
     */
    private BaseButton entTermBtn = null;

    /**
     * 再表示ボタンです。
     */
    private BaseButton againDisplayButton = null;

    /**
     * 終了ボタンです。
     */
    private BaseButton closeButton = null;

    /**
     * ポップアップメニューです。
     */
    private BasePopupMenu contextPmenu = null;

    //CWK2-0134FC 削除開始
//    /**
//     * ベースメニューです。
//     */
//    private BaseMenu contextMenu = null;
    //CWK2-0134FC 削除終了

    /**
     * ベースメニューアイテム1(監視区域表示)です。
     */
    private BaseMenuItem menuItm1 = null;

    /**
     * ベースメニューアイテム2(監視区域設定)です。
     */
    private BaseMenuItem menuItm2 = null;

    /**
     * ベースメニューアイテム3(他社資産情報設定)です。
     */
    private BaseMenuItem menuItm3 = null;

    /**
     * 画面遷移時にキーとなる端末管理IDです。
     */
    private String keyTermID = null;

    /**
     * 画面遷移時にキーとなる端末名称です。
     */
    private String keyTermNm = null;

    //CWK2-0134FC 削除開始
//    /**
//     * コンテキストメニュー選択による監視区域表示グループです。
//     */
//    private IBaseTableRowGroup displayTableRowGroup = null;
    //CWK2-0134FC 削除終了

    /**
     * 親画面オブジェクトです。
     */
    private AbstractMonitoringFrame parentFrame = null;

    // CWK2-0127MA 追加開始
    /**
     * お客様端末登録画面のインスタンスです。
     */
    private EntryCustTermCL ectCL;
    // CWK2-0127MA 追加終了

    //CWK2-0134FC 削除開始
//    /**
//     * 画面間パラメータオブジェクトです。
//     */
//    private TermManageCP cp = null;
    //CWK2-0134FC 削除終了

    /**
     * 画面間パラメータ取得です。
     */
    private TermManageCP parameter = null;

    /**
     * 行グループのオブジェクトです。
     */
    private PopupTableRowGroup detailRowGroup = null;

    /**
     * リクエスト用のビジネスオブジェクトです。
     */
    private DispMonitorSetupSttnCustTermBO reqMessage = null;

    /**
     * レスポンス用のビジネスオブジェクトです。
     */
    private DispMonitorSetupSttnCustTermBO resMessage = null;

    /**
     * DB情報保持です。
     */
    private List col = null;

    /**
     * スレッドのオブジェクトです。
     */
    DispMonitorSetupSttnCustTermEventThread thread = null;

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(DispMonitorSetupSttnCustTermCL.class);

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public DispMonitorSetupSttnCustTermCL() {
        super(true);
        initialize();
    }

    /**
     * <p>[概 要] 初期化処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void initialize() {
        this.setFunctionId(FUNCTION_ID);
        this.setTitle(FUNCTION_NAME);
        this.setBounds(ClientUtil.getKeepRectangle(FUNCTION_ID, 440, 354));
        this.setContentPane(getJContentPane());
        this.setFocusTraversalPolicy(getFocus());
        this.setVisible(true);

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
        // 「新設中ボタン」をフォーカスオーダー設定
        order.addOrderComponent(entTermBtn);
        // 「再表示ボタン」をフォーカスオーダー設定
        order.addOrderComponent(againDisplayButton);
        // 「閉じるボタン」をフォーカスオーダー次に設定
        order.addOrderComponent(closeButton);
        return order;
    }

    /**
     * <p>[概 要] メインパネルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return  メインパネル
     */
    private BasePanel getJContentPane() {
        if (mainPanel == null) {
            mainPanel = new BasePanel();
            mainPanel.setLayout(null);
            mainPanel.add(getEntTermButton(), null);
            mainPanel.add(getAgainDisplayButton(), null);
            mainPanel.add(getTable(), null);
            mainPanel.add(getBufferTable(), null);
            mainPanel.add(getCloseButton(), null);
            this.getContextPopupMenu();
        }
        return mainPanel;
    }

    /**
     * <p>[概 要] 端末登録ボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return  端末登録ボタン
     */
    private BaseButton getEntTermButton() {
        if (entTermBtn == null) {
            entTermBtn = new BaseButton();
            entTermBtn.setLocation(10, 5);
            entTermBtn.setText("端末登録");
            entTermBtn.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {
                    //端末登録画面遷移処理
                    entTermBtnActionPerformed();
                }
            });
        }
        return entTermBtn;
    }

    /**
     * <p>[概 要] 再表示ボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return  再表示ボタン
     */
    private BaseButton getAgainDisplayButton() {
        if (againDisplayButton == null) {
            againDisplayButton = new BaseButton();
            againDisplayButton.setLocation(314, 5);
            againDisplayButton.setText("再表示");
            againDisplayButton.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {
                    //再表示処理
                    againDisplayBtnActionPerformed();
                }
            });
        }
        return againDisplayButton;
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
     * <p>[概 要] 設備監視テーブルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return   設備監視テーブル
     */
    private BaseTable createTable() {
        //テーブルの生成
        BaseTable table = new BaseTable();
        table.setCharHeight(5, 5);
        table.getCellAreaHandler().setTableCellInfo(new BaseTableCellInfo());
        //サイズ変更不可カラム数
        table.setFrozenColumns(6);
        //カラムヘッダ行グループの生成
        BaseTableRowGroup columnHeader = new BaseTableRowGroup(TABLE_COLUMN_SIZE);
        //スクロールバーの設定
        table.setVertSBDisplay(JCTableEnum.SCROLLBAR_AS_NEEDED);
        for (int grouploop = 0; grouploop < TABLE_COLUMN_HEDAER.length; grouploop++) {
            //カラムヘッダ行の生成
            BaseTableRow colRow = new BaseTableRow(TABLE_COLUMN_SIZE);
            for (int rowloop = 0; rowloop < TABLE_COLUMN_SIZE; rowloop++) {
                //カラムヘッダセルの値を設定
                colRow.setValueAt(TABLE_COLUMN_HEDAER[grouploop][rowloop], rowloop);

                //カラムヘッダ行のセルスタイルの設定
                BaseCellStyle cellStyle = new BaseCellStyle();
                cellStyle.setEditable(false);
                cellStyle.setCellBorder(new JCCellBorder(JCTableEnum.BORDER_OUT));
                cellStyle.setHorizontalAlignment(JLabel.CENTER);
                cellStyle.setVerticalAlignment(JLabel.CENTER);
                colRow.setCellStyleAt(cellStyle, rowloop);
            }
            //カラムヘッダ行グループに追加する
            columnHeader.addTableRow(colRow);
        }
        //列幅
        int[] columnWidth = {25, 130, 60, 60, 60, 60, 0};
        //テーブルへヘッダ行の設定
        table.setColumnHeader(columnHeader, columnWidth);

        //テーブルの設定
        table.setEnabled(true);
        table.setLocation(10, 35);
        table.setSize(411, 252);

        //テーブルヘッダの高さを設定
        table.setPixelHeight(JCTableEnum.ALL, 21);

        //カラムヘッダのスパン(マージ)を設定。
        //No.行をマージ
        table.addSpannedRange(new JCCellRange(0, 0, 1, 0));
        //端末名行をマージ
        table.addSpannedRange(new JCCellRange(0, 1, 1, 1));
        //監視区域設定行をマージ
        table.addSpannedRange(new JCCellRange(0, 2, 1, 2));
        //他社資産設定列をマージ
        table.addSpannedRange(new JCCellRange(0, 3, 0, 4));
        //端末状態行をマージ
        table.addSpannedRange(new JCCellRange(0, 5, 1, 5));

        //マウスリスナの登録
        TermTableMouseListener mouseListener = new TermTableMouseListener();
        table.addMouseListener(mouseListener);
        return table;
    }

    /**
     * <p>[概 要] 行グループを作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param   rowData 行データ
     * @param   detailloop 行
     * @return  行グループオブジェクト
     */
    protected BaseTableRowGroup makeGroup(DispMonitorSetupSttnCustTermBO rowData, int detailloop) {
        detailRowGroup = new PopupTableRowGroup(TABLE_COLUMN_SIZE);
        //グループ行内ループ
        BaseTableRow detailRow = new BaseTableRow(TABLE_COLUMN_SIZE);
        //列ループ(この画面では行)
        for (int rowloop = 0; rowloop < TABLE_COLUMN_SIZE; rowloop++) {

            //セルに値を設定する
            switch (rowloop) {
                case 0:     //No.を設定
                    detailRow.setValueAt(Integer.toString(detailloop + 1), rowloop);
                    break;
                case 1:     //端末名を設定
                    detailRow.setValueAt(rowData.getTermName(), rowloop);
                    break;
                case 2:     //監視区域設定を設定
                    detailRow.setValueAt(rowData.getAreaFlg(), rowloop);
                    break;
                case 3:     //他社資産停電設定フラグを設定
                    detailRow.setValueAt(rowData.getOcPowerFailureFlg(), rowloop);
                    break;
                case 4:     //他社資産エンジン設定フラグを設定
                    detailRow.setValueAt(rowData.getOcEngineFlg(), rowloop);
                    break;
                case 5:     //他社資産設定を設定
                    detailRow.setValueAt(rowData.getTermStatus(), rowloop);
                    break;
                default:    //隠し項目
                    detailRow.setValueAt(rowData.getTermId(), rowloop);
                break;
            }

            //セルスタイルの設定
            BaseCellStyle cellStyle = new BaseCellStyle();                     //セルスタイルの生成
            cellStyle.setEditable(false);                                      //セル編集可否設定
            cellStyle.setCellBorderSides(JCTableEnum.BORDERSIDE_ALL);           //セルボーダー設定

            if (rowloop == 0) {
                cellStyle.setHorizontalAlignment(JLabel.RIGHT);                 //水平位置設定(右詰)
            } else if (rowloop == 1 || rowloop == 5) {
                cellStyle.setHorizontalAlignment(JLabel.LEFT);                  //水平位置設定(左詰)
            } else {
                cellStyle.setHorizontalAlignment(JLabel.CENTER);                //水平位置設定(中央)
            }
            cellStyle.setVerticalAlignment(JLabel.CENTER);                      //垂直位置設定(中央)
            cellStyle.setForeground(BaseColorConstants.FORE_WIDGETS);                               //セル文字色設定
            //行にスタイルを設定
            detailRow.setCellStyleAt(cellStyle, rowloop);
        }

        //端末状態が「異常」かつ予備端末切替状況が「切替異常」だった場合は、その行全て文字色を赤にする。
        if ((detailRow.getValueAt(5).toString()).equals("異常")) {
            for (int i = 0; i < 6; i++) {
                detailRow.getCellStyleAt(i).setForeground(ScreenColorConstants.FORE_TROUBLE);
            }
        } else {
            for (int i = 0; i < 6; i++) {
                detailRow.getCellStyleAt(i).setForeground(BaseColorConstants.FORE_WIDGETS);
            }
        }

        //行グループに行を設定
        detailRowGroup.addTableRow(detailRow);
        return detailRowGroup;
    }

    /**
     * <p>[概 要] 閉じるボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return  閉じるボタン
     */
    private BaseButton getCloseButton() {
        if (closeButton == null) {
            closeButton = new BaseButton();
            closeButton.setLocation(314, 292);
            closeButton.setText("閉じる");
            closeButton.addActionListener(new CloseButtonActionAdapter(this));

        }
        return closeButton;
    }

    /**
     * <p>[概 要] 端末登録画面へ遷移します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void entTermBtnActionPerformed() {
        // CWK2-0127MA 追加開始
        // お客様端末登録画面が表示不可能な場合
        if (!isShowChildFrame()) {
            return;
        }
        // CWK2-0127MA 追加終了
        parameter = new TermManageCP();
        this.setEnabled(false);
        parameter.setFrame(this);
        // CWK2-0127MA 修正開始
//        EntryCustTermCL ectCL = new EntryCustTermCL();
        ectCL = new EntryCustTermCL();
        // CWK2-0127MA 修正終了
        ectCL.setParameter(parameter);
        ectCL.setVisible(true);
        ectCL.getInitInfomation();
    }

    /**
     * <p>[概 要] 監視区域表示画面へ遷移します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void popup1ActionPerformed() {
        parameter = new TermManageCP();
        this.setEnabled(false);
        parameter.setFrame(this);
        DispMonitorAreaCL dmaCL = new DispMonitorAreaCL();
        parameter.setTermManageId(keyTermID);
        dmaCL.setParameter(parameter);
        dmaCL.setVisible(true);
        dmaCL.getInitInfomation();
    }

    /**
     * <p>[概 要] 監視区域設定画面へ遷移します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void popup2ActionPerformed() {
        parameter = new TermManageCP();
        this.setEnabled(false);
        parameter.setFrame(this);
        SetupMonitorAreaCustTermCL smactCL = new SetupMonitorAreaCustTermCL();
        parameter.setTermManageId(keyTermID);
        parameter.setTermManageName(keyTermNm);

        if (MHH.isDebug()) {
            MHH.debug("端末管理ID：" + parameter.getTermManageId());
            MHH.debug("端末名称：" + parameter.getTermManageName());
        }

        smactCL.setParameter(parameter);
        smactCL.setVisible(true);
        smactCL.getInitInfomation();
    }

    /**
     * <p>[概 要] 他社資産情報設定画面へ遷移します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void popup3ActionPerformed() {
        parameter = new TermManageCP();
        this.setEnabled(false);
        parameter.setFrame(this);
        SetupOtherCoAsstInfoCL socaiCL = new SetupOtherCoAsstInfoCL();
        parameter.setTermManageId(keyTermID);
        parameter.setTermManageName(keyTermNm);

        if (MHH.isDebug()) {
            MHH.debug("端末管理ID：" + parameter.getTermManageId());
            MHH.debug("端末名称：" + parameter.getTermManageName());
        }

        socaiCL.setParameter(parameter);
        socaiCL.setVisible(true);
        socaiCL.getInitInfomation();
    }

    /**
     * <p>[概 要] 現在監視設定状況表示機能の画面に表示されているテーブルを返します。</p>
     * <p>[詳 細] ダブルバッファリングされたテーブルのうち、このメソッドが呼び出された
     *            時点で監視設定状況表示機能の画面に表示されているテーブルを返します。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0275SI4 対応により追加。</p>
     * @return 監視設定状況表示機能の画面に表示されているテーブル
     */
    private BaseTable getVisibleTable() {

        // 監視設定状況表示テーブルが表示されている場合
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
        // お客様端末登録画面が表示中又は表示処理中／終了処理中の場合
        if (ectCL != null && ectCL.isDisplayable()) {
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
        if (!exFlg) {
            //配信接続要求処理よりインスタンスを破棄する。
            PublishingConnect.getInstance().setDispMonitorSetupSttnCustTermCL(null);

            //メッセージを生成
            reqMessage = new DispMonitorSetupSttnCustTermBO();
            reqMessage.setProcessId(UPD_FLG); //処理IDをセット
            thread = new DispMonitorSetupSttnCustTermEventThread(this, reqMessage);
            thread.start();
        } else {
            frameDispose();
        }
    }

    /**
     * <p>[概 要] 初期情報取得処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public void getInitInfomation() {
        //CWK2-0275SI4 削除開始
        // テーブル情報を削除
//        termTable.removeAllData();
        //CWK2-0275SI4 削除終了
        //メッセージを生成
        reqMessage = new DispMonitorSetupSttnCustTermBO();
        //処理Idの設定
        reqMessage.setProcessId(INIT_PROCESS_ID);

        //現在の統制権限を設定する（統制排他開放エラーダイアログ表示のための対応）
        if (resMessage == null) {
            //初回のリクエストは統制排他権限は持っていないのでフラグをtrue（権限無し）にする
            exFlg = true;
            reqMessage.setExclusiveFlg(exFlg);
        } else {
            reqMessage.setExclusiveFlg(exFlg);
        }

        thread = new DispMonitorSetupSttnCustTermEventThread(this, reqMessage);
        thread.start();
    }

    /**
     * <p>[概 要] 結果電文の反映処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param res 結果電文
     */
    protected void executeInfoDisp(DispMonitorSetupSttnCustTermBO res) {

        resMessage = res;
        exFlg = resMessage.isExclusiveFlg();
        //統制端末排他制御によりボタンを活性、非活性にする。
        if (exFlg) {
                setBtnDisable();
        } else {
            setBtnEnable();
            //配信接続要求処理にインスタンスを登録する。
            PublishingConnect.getInstance().setDispMonitorSetupSttnCustTermCL(this);
        }

        //初期情報反映
        if (resMessage.getProcessId().equals(INIT_PROCESS_ID)) {
            col = resMessage.getDetail();

            //CWK2-0275SI4 修正開始
//            SwingUtilities.invokeLater(new Runnable() {
//                public void run() {
//                    // 詳細行を設定する
//                    getBufferTable().setVisible(true);
//                    getTable().setVisible(false);
//                }
//            });
            //表示されているテーブル
            final BaseTable visibleTable;
            //表示されていないテーブル
            final BaseTable notVisibleTable;

            //監視設定状況表示テーブルが表示されている場合
            if (getTable().isVisible()) {
                visibleTable = getTable();
                notVisibleTable = getBufferTable();
            } else {
                visibleTable = getBufferTable();
                notVisibleTable = getTable();
            }
            //CWK2-0275SI4 修正終了

            BaseTableRowGroup[] tableRow = new BaseTableRowGroup[col.size()];
            for (int i = 0; i < col.size(); i++) {
                tableRow[i] = makeGroup((DispMonitorSetupSttnCustTermBO)(col.get(i)), i);
            }
//            // テーブルに追加。
//            getTable().addTableRowGroups(tableRow);
//
//            SwingUtilities.invokeLater(new Runnable() {
//                public void run() {
//                    // 詳細行を設定する
//                    getTable().setVisible(true);
//                    getBufferTable().setVisible(false);
//                }
//            });
            //CWK2-0275SI4 修正開始
            //表示されていないテーブルに行グループを全て追加
            notVisibleTable.addTableRowGroups(tableRow);

            try {
                SwingUtilities.invokeAndWait(new Runnable() {
                    public void run() {
                        //詳細行を設定する
                        visibleTable.setVisible(false);
                        notVisibleTable.setVisible(true);
                    }
                });
            } catch (InterruptedException e) {
                //対応する必要はありません
            } catch (InvocationTargetException e) {
                //対応する必要はありません
            }
            visibleTable.removeAllData();
            //CWK2-0275SI4 修正終了
        }
    }

    /**
     * <p>[概 要] 画面を非活性制御します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public void setErrorEnabled() {
        //CWK2-0134FC 修正開始
//        againDisplayButton.setEnabled(false);   //再表示ボタンを非活性
        againDisplayButton.setEnabled(true);    //再表示ボタンを活性
        //CWK2-0134FC 修正終了
        entTermBtn.setEnabled(false);           //端末登録ボタンを非活性
        closeButton.requestFocus();              //閉じるボタンにフォーカスを移す
    }

    /**
     * <p>[概 要] 画面情報をクリアします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public void frameClear() {
        //CWK2-0275SI4 修正開始
//        termTable.removeAllData();          //テーブル情報を削除
        getVisibleTable().removeAllData();  //テーブル情報を削除
        //CWK2-0275SI4 修正終了
    }

    /**
     * <p>[概 要] 統制排他がtrueの場合ボタンを非活性制御します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public void setBtnDisable() {
        entTermBtn.setEnabled(false);
        menuItm2.setEnabled(false);
        menuItm3.setEnabled(false);
    }

    /**
     * <p>[概 要] 統制排他がfalseの場合ボタンを活性制御します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    protected void setBtnEnable() {
        entTermBtn.setEnabled(true);
        menuItm2.setEnabled(true);
        menuItm3.setEnabled(true);
    }

    /**
     * <p>[概 要] 再表示処理します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void againDisplayBtnActionPerformed() {
        // 初期情報取得
        getInitInfomation();
    }

    /**
     * <p>[概 要] コンテキストポップアップメニューを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return  コンテキストポップアップメニュー
     */
    private BasePopupMenu getContextPopupMenu() {

        if (contextPmenu  == null) {
            //監視区域表示メニューのリスナーを登録
            menuItm1 = new BaseMenuItem("監視区域表示");
            menuItm1.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {
                //監視区域表示選択時の処理を記述
                    popup1ActionPerformed();
                }
            });
            //監視区域設定メニューのリスナーを登録
            menuItm2 = new BaseMenuItem("監視区域設定");
            menuItm2.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {
                //エリア設定選択時の処理を記述
                    popup2ActionPerformed();
                }
            });
            //他社資産情報設定メニューのリスナーを登録
            menuItm3 = new BaseMenuItem("他社資産情報設定");
            menuItm3.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {
                //他社資産停電設定選択時の処理を記述
                    popup3ActionPerformed();
                }
            });

            //ポップアップメニューを作成
            contextPmenu = new BasePopupMenu();
            //ポップアップメニューにメニューを追加
            contextPmenu.add(menuItm1);
            contextPmenu.add(menuItm2);
            contextPmenu.add(menuItm3);
        }
        return contextPmenu;

    }

    /**
     * <p>[概 要] ダイアログのボタン押下結果を返すメソッドです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param   answer 押下ボタン情報
     */
    public void receiveDialogAnswer(int answer) {
        closeButton.requestFocus();
        if (!exFlg && reqMessage.getProcessId().equals(DispMonitorSetupSttnCustTermCL.UPD_FLG)) {
            thread.receiveDialogExAns();
        } else if (exFlg && reqMessage.getProcessId().equals(DispMonitorSetupSttnCustTermCL.UPD_FLG)) {
            frameDispose();
        }
    }

    /**
     * <p>[概 要] 自画面を破棄するメソッドです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public void frameDispose() {
        //メニューインジケータの単一起動制御開放
        MenuIndicatorCL.getInstance().menuReturn(FUNCTION_ID);
        //メニューインジケータをアクティブにする
        MenuIndicatorCL.getInstance().toFront();
        //自画面を破棄
        dispose();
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
        //CWK2-0134FC 削除開始
//        cp = param;
        //CWK2-0134FC 削除終了
    }

    /**
     * <p>[概 要] テーブルのマウスリスナークラスです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
     *            使用するためには外部での同期が必要になります。</p>
     * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
     * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
     * <p>$Revision: 1.1.1.1 $</p>
     * @author 八木橋 学
     */
    protected final class TermTableMouseListener extends MouseAdapter {

        /**
         * 履歴情報格納変数です。
         */
        private static final String rcsid = "$Id: DispMonitorSetupSttnCustTermCL.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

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
            //CWK2-0275SI4 修正開始
//            JCCellPosition cellPos = termTable.XYToCell(event.getX(), event.getY());
            JCCellPosition cellPos = getVisibleTable().XYToCell(event.getX(), event.getY());
            //CWK2-0275SI4 修正終了

            int cpRow = cellPos.row;
            int cpColumn = cellPos.column;
            if (-999 == cpRow || cpColumn == -999) {
                // 全行、及び全列のときは何もしない
                return;
            }
            // テーブルからデータソースを取得
            //CWK2-0275SI4 修正開始
//            BaseTableDataModel tableDataModel = (BaseTableDataModel) termTable.getDataSource();
            BaseTableDataModel tableDataModel = (BaseTableDataModel) getVisibleTable().getDataSource();
            //CWK2-0275SI4 修正終了

            // マウスで選択された行を取得
            IBaseTableRow tableRow = tableDataModel.getTableRow(cpRow);

            // 行が所属する行グループを取得
            IBaseTableRowGroup group = tableRow.getTableRowGroup();

            if (group != null && group instanceof PopupTableRowGroup) {
                if (group.getTableRow(0).getValueAt(1) != null) {
                    //カーソルのあたっているレコードの端末グループIDを取得する
                    keyTermID = (String)group.getTableRow(0).getValueAt(6); // 端末管理ＩＤを取得
                    keyTermNm = (String)group.getTableRow(0).getValueAt(1); // 端末名称を取得

                    if (MHH.isDebug()) {
                        MHH.debug("選択した端末管理ID：" + keyTermID);
                        MHH.debug("選択した端末名称：" + keyTermNm);
                    }

                    //監視区域設定がなされていない場合は他社資産情報設定メニューを非活性にする
                    if (((String)group.getTableRow(0).getValueAt(2)).equals("〇") && !exFlg) {
                        // CWK2-0031FC 修正開始
                        menuItm1.setEnabled(true);
                        // CWK2-0031FC 修正終了
                        menuItm3.setEnabled(true);
                    } else {
                        // CWK2-0031FC 修正開始
                        menuItm1.setEnabled(false);
                        // CWK2-0031FC 修正終了
                        menuItm3.setEnabled(false);
                    }

                    //選択されているグループを取得する
                    //CWK2-0134FC 削除開始
//                    displayTableRowGroup = group;
                    //CWk2-0134FC 削除終了
                    PopupTableRowGroup group2 = (PopupTableRowGroup) group;
                    // 行グループにマウスでクリックされたことを通知
                    group2.mouseClicked(event);
                }
            }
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
     * @author 八木橋 学
     */
    protected final class PopupTableRowGroup extends BaseTableRowGroup {

        /**
         * 履歴情報格納変数です。
         */
        private static final String rcsid = "$Id: DispMonitorSetupSttnCustTermCL.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

        /**
         * <p>[概 要] コンストラクタです。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @param param テーブルの列数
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
            // 右クリックが押された場合
            // if (event.getButton() == MouseEvent.BUTTON3) {
            if (event.getModifiers() == MouseEvent.BUTTON3_MASK) {
            // II-V1-4 変更終了
                //CWK2-0275SI4 修正開始
//                contextPmenu.show(termTable, event.getX(), event.getY());
                contextPmenu.show(getVisibleTable(), event.getX(), event.getY());
                //CWK2-0275SI4 修正終了
            }
        }
    }

}

/*
 * $Log: DispMonitorSetupSttnCustTermCL.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */