package jp.co.ntt_f.ops.client.operation.equipinfoget.regintmeasdisp.equipstatcompare;

//IV-V1-2-1 追加行
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Insets;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.ComponentAdapter;
import java.awt.event.ComponentEvent;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
//IV-V1-2-1 追加開始
import javax.swing.JScrollPane;
import javax.swing.JViewport;
//IV-V1-2-1 追加終了
import javax.swing.SwingUtilities;
//IV-V1-2-1 追加行
import javax.swing.border.LineBorder;

import jp.co.ntt_f.ops.base.util.log.ErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.base.util.misc.StringUtil;
import jp.co.ntt_f.ops.client.base.control.ClientCommonInfo;
import jp.co.ntt_f.ops.client.base.gui.adapter.CloseButtonActionAdapter;
import jp.co.ntt_f.ops.client.base.gui.adapter.ContentPaneComponentAdapter;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseButton;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseComboBox;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseDialog;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseFocusTraversalPolicy;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseLabel;
import jp.co.ntt_f.ops.client.base.gui.widgets.BasePanel;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseScrollPane;
//IV-V1-2-1 削除開始
//import jp.co.ntt_f.ops.client.base.gui.widgets.BaseTable;
//import jp.co.ntt_f.ops.client.base.gui.widgets.BaseTableCellInfo;
//IV-V1-2-1 削除終了
//IV-V1-2-1 追加開始
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.BaseTable;
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.BaseTableDataModel;
// IV-V1-2-1 削除開始
//import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.BaseTableRow;
//import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.BaseTableRowGroup;
// IV-V1-2-1 削除終了
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseTitledBorder;
//IV-V1-2-1 追加終了
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseTextField;
import jp.co.ntt_f.ops.client.base.util.ClientUtil;
import jp.co.ntt_f.ops.client.base.util.CsvHelper;
import jp.co.ntt_f.ops.client.base.util.CsvHelperException;
// IV-V1-2-1 追加開始
import jp.co.ntt_f.ops.client.base.util.GraphicsUtil;
import jp.co.ntt_f.ops.client.common.constants.BaseColorConstants;
// IV-V1-2-1 追加終了
import jp.co.ntt_f.ops.client.common.constants.DialogConstants;
import jp.co.ntt_f.ops.client.common.util.misc.FileNameMaker;
import jp.co.ntt_f.ops.client.operation.base.AbstractOperationFrame;
import jp.co.ntt_f.ops.client.support.general.sort.sort.ISortCondInputCallBack;
import jp.co.ntt_f.ops.client.support.general.sort.sort.SortCondInputCL;
import jp.co.ntt_f.ops.client.support.general.sort.sort.SortCondInputCP;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.message.cs.equipinfoget.regintmeasdisp.equipstatcompare.AlarmSnapInfoGetRsltBO;
import jp.co.ntt_f.ops.message.cs.equipinfoget.regintmeasdisp.equipstatcompare.AsstManageCOListInfoBO;
import jp.co.ntt_f.ops.message.cs.equipinfoget.regintmeasdisp.equipstatcompare.EquipGroupListInfoBO;
import jp.co.ntt_f.ops.message.cs.equipinfoget.regintmeasdisp.equipstatcompare.EquipInfoGetRsltBO;
import jp.co.ntt_f.ops.message.cs.equipinfoget.regintmeasdisp.equipstatcompare.EquipStatCompareInitInfoGetRsltMsgBO;
import jp.co.ntt_f.ops.message.cs.equipinfoget.regintmeasdisp.equipstatcompare.FloorListInfoBO;
import jp.co.ntt_f.ops.message.cs.equipinfoget.regintmeasdisp.equipstatcompare.MeasSnapInfoGetRsltBO;
import jp.co.ntt_f.ops.message.cs.equipinfoget.regintmeasdisp.equipstatcompare.OpeTimeSnapInfoGetRsltBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
//IV-V1-2-1 削除行
//import com.klg.jclass.table.JCTableEnum;


/**
 * <p>[概 要] 設備状態比較画面です。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] JDK 21.0.8, Raspberry 1.4.1, WebLogic 14.1.2</p>
 * <p>[履 歴] 2006/06/06 伊藤正顕 CWK2-0034 PT2対応</p>
 * <p>[履 歴] 2007/01/16 v2_2-6,28 変更</p>
 * <p>[履 歴] 2026/02/28 IV-V1-2-1 変更</p>
 * <p>Copyright(c) 2005,2027 NTT Anode Energy Corporation. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 原口 雅則
 * @author 2006/06/06 伊藤正顕 CWK2-0034 PT2 故障改修
 * @author 2007/01/16 服部 俊平 v2_2-6,28 変更
 * @author 2026/02/28 竹村 昇丸 IV-V1-2-1 変更
 */
public class EquipStatCompareCL extends AbstractOperationFrame implements
    ISortCondInputCallBack {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: EquipStatCompareCL.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * 機能ＩＤ（画面ＩＤ）です。
     */
    static final String FUNCTION_ID = "C080400";

    /**
     * 機能名です。
     */
    static final String FUNCTION_NAME = "設備状態比較";

    /**
     * 機能ＩＤです。
     */
    static final String PROCESS_ID = "C0804";

    /**
     * デバッグログを出力するための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
                    .getMessageHandlingHelper(EquipStatCompareCL.class);

    //CWK2-0034PT2 追加開始
    /**
     * 設備有無（なし）です。
     */
    private static final int NO_EQUIP = 0;
    //CWK2-0034PT2 追加終了
    
    /**
     * 設備状態比較画面引渡パラメータです。
     */
    private EquipStatCompareCP cp;

    /**
     * メインパネルです。
     */
    private BasePanel mainPanel = null;

    /**
     * ヘッダーパネルです。
     */
    private BasePanel headerPanel;

    /**
     * ボディパネルです。
     */
    private BasePanel bodyPanel;

    /**
     * フッターパネルです。
     */
    private BasePanel footerPanel;

    //IV-V1-2-1 追加開始
    /**
     * スクロールペインです。
     */
    private JScrollPane sPane;
    //IV-V1-2-1 追加終了

    /**
     * 閉じるボタンです。
     */
    private BaseButton buttonClose = null;

    /**
     * 並び替えボタンです。
     */
    private BaseButton buttonSort = null;

    /**
     * ファイル出力ボタンです。
     */
    private BaseButton buttonFileOut = null;

    /**
     * ビル情報パネルです。
     */
    private BasePanel panelBillInfoPanel = null;

    /**
     * エリアラベルです。
     */
    private BaseLabel labelSiten = null;

    /**
     * 県域ラベルです。
     */
    private BaseLabel labelEigyo = null;

    /**
     * サービスセンタラベルです。
     */
    private BaseLabel labelSc = null;

    /**
     * ビルラベルです。
     */
    private BaseLabel labelBill = null;

    /**
     * エリアテキストフィールドです。
     */
    private BaseTextField textFieldSiten = null;

    /**
     * 県域テキストフィールドです。
     */
    private BaseTextField textFieldEigyo = null;

    /**
     * サービスセンタテキストフィールドです。
     */
    private BaseTextField textFieldSc = null;

    /**
     * ビルテキストフィールドです。
     */
    private BaseTextField textFieldBill = null;

    /**
     * 設備情報パネルです。
     */
    private BasePanel panelEquipInfoPanel = null;

    /**
     * 装置群ラベルです。
     */
    private BaseLabel labelEquipGun = null;

    /**
     * フロアラベルです。
     */
    private BaseLabel labelFloor = null;

    /**
     * 資産管理会社ラベルです。
     */
    private BaseLabel labelSisnkai = null;

    /**
     * 設備・号器ラベルです。
     */
    private BaseLabel labelEquipGoki = null;

    /**
     * 設備群コンボボックスです。
     */
    private BaseComboBox comboBoxEquipGun = null;

    /**
     * 設置フロアコンボボックスです。
     */
    private BaseComboBox comboBoxFloor = null;

    /**
     * 資産管理会社コンボボックスです。
     */
    private BaseComboBox comboBoxSisnkai = null;

    /**
     * 設備・号器コンボボックスです。
     */
    private BaseComboBox comboBoxEquipGoki = null;

    /**
     * フィルタ項目オブジェクトです。
     */
    private EquipStatCompareCLFilterObject filterObject = null;

    /**
     * 設備状態比較画面です。
     */
    private EquipStatCompareCL frameCL = this;

    /**
     * 画面ＩＤ＋枝番（６桁）です。
     */
    private String gamenId = null;

    /**
     * コンパレータです。
     */
    private Comparator tableComparator;

    /**
     * 設備状態比較テーブル 1 です。
     */
    private BaseTable table1 = null;

    /**
     * 設備状態比較テーブル 2 です。
     */
    private BaseTable table2 = null;

    //IV-V1-2-1 追加開始
    /**
     * ヘッダーテーブルです。
     */
    private BaseTable headerTable = null;
    //IV-V1-2-1 追加終了

    /**
     * 並べ替え画面遷移パラメータです。
     */
    private SortCondInputCP sortCondInputCP = null;

    /**
     * ダイアログです。
     */
    private BaseDialog dialog;

    /**
     * コンボボックスのアクションを行うかどうかのフラグです。
     */
    private boolean comboBoxFlag;

    /**
     * 初期フラグです。
     */
    private boolean initFlg = true;

    /**
     * CSV出力エラーの場合に出力するダイアログのメッセージＩＤです。
     */
    static final String MESSAGE_ID_CSVOUT = "CZ00112";

    /**
     * <p>[概 要] ダイアログのボタンが押下されたときのアクションを行います。</p>
     * <p>[詳 細] 何も行いません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param answer ボタン押下結果
     */
    public void receiveDialogAnswer(int answer) {

        if (this.getInitFlg()) {
            // 初期処理の場合、画面を閉じる
            this.closeActionPerformed();
        }
    }


    /**
     * <p>[概 要] 設備状態比較画面引渡パラメータを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param equipStatCompareCP 設備状態比較画面引渡パラメータ
     */
    public void receiveParentParameter(
                    EquipStatCompareCP equipStatCompareCP) {

        this.cp = equipStatCompareCP;

        if (MHH.isDebug()) {
            MHH.debug("設備状態比較画面引渡パラメータ[" + cp.toString() + "]");
        }

        // ビルの情報を画面に設定する
        setupBillInfo();
        // IV-V1-2-1 削除開始
        //final int[] columnWidth = new int[] {70, 220, 300, 180, 180};
        // IV-V1-2-1 削除終了
        // テーブル 1 のヘッダを設定
        //IV-V1-2-1 修正開始
        //getTable1().setColumnHeader(EquipStatCompareTableRow.createColumnHeader(cp),
        //    columnWidth);
        //getTable1().setColumnHeader(EquipStatCompareTableRow.createColumnHeader(cp));
        // テーブル 2 のヘッダを設定
        //getTable2().setColumnHeader(EquipStatCompareTableRow.createColumnHeader(cp),
        //    columnWidth);
        //getTable2().setColumnHeader(EquipStatCompareTableRow.createColumnHeader(cp));
        getHeaderTable().addTableRowGroup(EquipStatCompareTableRow.createColumnHeader(cp));
        //IV-V1-2-1 修正終了
    }


    /**
     * <p>[概 要] 画面の初期要求処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public void displayEquipStatCompare() {

        InitInfoGetEventThread eventThread = new InitInfoGetEventThread(this);
        eventThread.start();
    }


    /**
     * <p>[概 要] 画面終了時に呼ばれます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public void closeActionPerformed() {

        this.dispose();
    }


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public EquipStatCompareCL() {
        //IV-V1-2-1 修正行
        //super(true, true, 990);
        super(true, true, 990 + GraphicsUtil.WINDOW_MARGIN_LEFT + GraphicsUtil.WINDOW_MARGIN_RIGHT);
        //super(true, true, 1010 + GraphicsUtil.WINDOW_MARGIN_LEFT + GraphicsUtil.WINDOW_MARGIN_RIGHT);
        initialize();
    }


    /**
     * <p>[概 要] 初期処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private  void initialize() {

        // 機能IDを設定
        this.setFunctionId(FUNCTION_ID);

        // タイトルを設定
        this.setTitle(FUNCTION_NAME);

        // 実行時及び商用環境にはコメントアウト(VisualEditor編集用)
//        this.setBounds(0, 0, 1000, 730);

        // 実行時及び商用環境ではコメント解除(実行時及び商用環境用)
        //IV-V1-2-1 修正行
        //this.setBounds(ClientUtil.getKeepRectangle(FUNCTION_ID, 990, 687));
        this.setBounds(ClientUtil.getKeepRectangle(FUNCTION_ID, 990 + GraphicsUtil.WINDOW_MARGIN_LEFT
             + GraphicsUtil.WINDOW_MARGIN_RIGHT, 687 + GraphicsUtil.WINDOW_MARGIN_TOP + GraphicsUtil.WINDOW_MARGIN_BOTTOM));
        //this.setBounds(ClientUtil.getKeepRectangle(FUNCTION_ID, 1010 + GraphicsUtil.WINDOW_MARGIN_LEFT
        //     + GraphicsUtil.WINDOW_MARGIN_RIGHT, 687 + GraphicsUtil.WINDOW_MARGIN_TOP + GraphicsUtil.WINDOW_MARGIN_BOTTOM));


        this.setContentPane(getMainPanel());

        // タブ順の設定
        // フォーカストラヴァーサルポリシーを生成
        BaseFocusTraversalPolicy policy = new BaseFocusTraversalPolicy();
        policy.addOrderComponent(getButtonSort());
        policy.addOrderComponent(getButtonFileOut());
        policy.addOrderComponent(getComboBoxEquipGun());
        policy.addOrderComponent(getComboBoxFloor());
        policy.addOrderComponent(getComboBoxSisnkai());
        policy.addOrderComponent(getComboBoxEquipGoki());
        policy.addOrderComponent(getButtonClose());

        // フォーカストラヴァーサルポリシーをフレームに設定
        this.setFocusTraversalPolicy(policy);

        // 初期画面のフィルタ情報を保持
        filterObject = createFilterObject();

        // 画面ＩＤの発行
        this.gamenId = EquipStatCompareCL.FUNCTION_ID + ClientUtil.getSequence();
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
            mainPanel.add(getHeaderPanel(), null);
            mainPanel.add(getBodyPanel(), null);
            mainPanel.add(getFooterPanel(), null);

            // コンテントペインコンポーネントリスナーを生成
            ContentPaneComponentAdapter cpca = new ContentPaneComponentAdapter();
            // 描画する領域の高さを設定
            cpca.setViewHeight(660);
            // ヘッダ区画の高さを設定
            cpca.setHeaderHeight(150);
            // リサイズコンポネント区画の最低描画の高さを設定
            cpca.setMinimumResizeHeight(71);
            // フッタ区画の高さを設定
            cpca.setFooterHeight(40);
            // リサイズと再配置するコンポーネントを登録
            cpca.addResizeComponent(getBodyPanel());
            // 再配置するコンポーネントを登録(リサイズしない)
            cpca.addRelocationComponent(getFooterPanel());

            // メインパネルにコンテントペインコンポーネントリスナーを登録
            mainPanel.addComponentListener(cpca);
        }
        return mainPanel;
    }


    /**
     * <p>[概 要] ヘッダパネルを生成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ヘッダパネル
     */
    protected BasePanel getHeaderPanel() {
        if (headerPanel == null) {
            headerPanel = new BasePanel();
            headerPanel.setBounds(0, 0, 990, 150);
            headerPanel.setLayout(null);

            headerPanel.add(getButtonFileOut(), null);
            headerPanel.add(getButtonSort(), null);
            headerPanel.add(getPanelBillInfoPanel(), null);
            headerPanel.add(getPanelEquipInfoPanel(), null);
        }
        return headerPanel;
    }


    /**
     * <p>[概 要] ボディパネルを生成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ボディパネル
     */
    protected BasePanel getBodyPanel() {
        if (bodyPanel == null) {
            bodyPanel = new BasePanel();
            //bodyPanel.setBounds(0, 150, 990, 470);
            bodyPanel.setBounds(0, 150, 990, 457);
            // 最適化サイズを必ず設定
            //bodyPanel.setPreferredSize(new Dimension(990, 470));
            bodyPanel.setPreferredSize(new Dimension(990, 457));
            bodyPanel.setLayout(null);
            //IV-V1-2-1 変更開始
            //bodyPanel.add(getTable1(), null);
            //bodyPanel.add(getTable2(), null);
            //bodyPanel.add(getTable1(), null);
            //bodyPanel.add(getHeaderTable(), null);
            //テーブル用のスクロールペインを生成
            sPane = new JScrollPane(JScrollPane.VERTICAL_SCROLLBAR_ALWAYS,JScrollPane.HORIZONTAL_SCROLLBAR_AS_NEEDED);
            sPane.setLocation(10,45);
            sPane.setSize(969,407);
            sPane.setViewport(new JViewport());
            sPane.getViewport().setBackground(BaseColorConstants.BACK_WIDGETS);
            sPane.setBorder(new LineBorder(Color.BLACK,0));
            sPane.setVisible(true);

            //ヘッダーテーブル作成
            headerTable = createHeaderTable();
            //headerTable.setLocation(10,5);
            //headerTable.setSize(968,42);
            
            //ヘッダーテーブル用のスクロールペインを生成
            JScrollPane sPaneHeader = new JScrollPane(JScrollPane.VERTICAL_SCROLLBAR_NEVER,JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);
            sPaneHeader.setLocation(10,5);
            sPaneHeader.setSize(950,40);
            sPaneHeader.setViewportView(headerTable);
            sPaneHeader.getViewport().setBackground(BaseColorConstants.BACK_WIDGETS);
            sPaneHeader.setBorder(new LineBorder(Color.BLACK,0));
            sPaneHeader.setVisible(true);
            bodyPanel.add(sPaneHeader,null);

            //テーブルを作成
            getTable1();
            getTable2();
            bodyPanel.add(sPane,null);
            // コンポーネントアダプタの登録
            bodyPanel.addComponentListener(new ComponentAdapter() {
            //bodyPanel.addComponentListener(new ComponentAdapter() {
            	//public void componentResized(ComponentEvent e) {

                    //BasePanel panel = (BasePanel) e.getSource();
                    //Dimension dimension = panel.getSize();
                    //Insets insets = panel.getInsets();

                    //Dimension dimension = table1SPane.getSize();
                    //Insets insets = table1SPane.getInsets();
                    
                    
                    //int width = (int) dimension.getWidth() - insets.left - insets.right;
                    //int height = (int) dimension.getHeight() - insets.top - insets.bottom;

                    //width = width - 10 - 10;
                    //height = height - 5 - 5;

                    //table1.setSize(width, height);
                    //table1.revalidate();
                    //table2.setSize(width, height);
                    //table2.revalidate();
                //}
            //});
            //TODO IV-1-2-1 変更終了
                public void componentResized(ComponentEvent e) {

                    BasePanel panel = (BasePanel) e.getSource();
                    Dimension dimension = panel.getSize();
                    Insets insets = panel.getInsets();
                    int width = (int) dimension.getWidth() - insets.left - insets.right;
                    int height = (int) dimension.getHeight() - insets.top - insets.bottom;

                    width = width - 10 - 10;
                    height = height - 5 - 5;

                    table1.setSize(width, height);
                    table1.revalidate();
                    table2.setSize(width, height);
                    table2.revalidate();
                }
            });
        }
        return bodyPanel;
    }


    /**
     * <p>[概 要] フッタパネルを生成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return フッタパネル
     */
    protected BasePanel getFooterPanel() {
        if (footerPanel == null) {
            footerPanel = new BasePanel();
            footerPanel.setBounds(0, 620, 990, 40);
            // 最適化サイズを必ず設定
            footerPanel.setPreferredSize(new Dimension(990, 40));
            footerPanel.setLayout(null);
            footerPanel.add(getButtonClose(), null);
        }
        return footerPanel;
    }


    /**
     * <p>[概 要] 閉じるボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 閉じるボタン
     */
    private BaseButton getButtonClose() {

        if (buttonClose == null) {
            buttonClose = new BaseButton();
            buttonClose.setText("閉じる");
            buttonClose.setLocation(860, 5);
            buttonClose.addActionListener(new CloseButtonActionAdapter(this));
        }
        return buttonClose;
    }


    /**
     * <p>[概 要] ファイル出力ボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ファイル出力ボタン
     */
    private BaseButton getButtonFileOut() {
        if (buttonFileOut == null) {
            buttonFileOut = new BaseButton();
            buttonFileOut.setText("ファイル出力");
            buttonFileOut.setLocation(860, 25);
            buttonFileOut.addActionListener(new ActionListener() {

                public void actionPerformed(ActionEvent event) {

                    buttonFileOutActionPerformed(event);
                }
            });
        }
        return buttonFileOut;
    }


    /**
     * <p>[概 要] 並べ替えボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 並べ替えボタン
     */
    private BaseButton getButtonSort() {
        if (buttonSort == null) {
            buttonSort = new BaseButton();
            buttonSort.setText("並べ替え");
            buttonSort.setLocation(745, 25);
            buttonSort.addActionListener(new ActionListener() {

                public void actionPerformed(ActionEvent event) {

                    buttonSortActionPerformed(event);
                }
            });
        }
        return buttonSort;
    }


    /**
     * <p>[概 要] ビル情報パネルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビル情報パネル
     */
    private BasePanel getPanelBillInfoPanel() {

        if (panelBillInfoPanel == null) {

            panelBillInfoPanel = new BasePanel();
            panelBillInfoPanel.setLayout(null);

            panelBillInfoPanel.setLocation(15, 5);
            panelBillInfoPanel.setSize(725, 55);
            panelBillInfoPanel.setBorder(new BaseTitledBorder("ビル"));

            labelSiten = new BaseLabel();
            labelSiten.setText("エリア：");
            labelSiten.setLocation(10, 20);
            labelSiten.setSize(50, 25);

            labelEigyo = new BaseLabel();
            labelEigyo.setText("県域：");
            labelEigyo.setLocation(143, 20);
            labelEigyo.setSize(40, 25);

            labelSc = new BaseLabel();
            labelSc.setLocation(263, 20);
            labelSc.setText("サービスセンタ：");
            labelSc.setSize(100, 25);

            labelBill = new BaseLabel();
            labelBill.setLocation(508, 20);
            labelBill.setText("ビル：");
            labelBill.setSize(40, 25);

            panelBillInfoPanel.add(labelSiten);
            panelBillInfoPanel.add(labelEigyo);
            panelBillInfoPanel.add(labelSc, null);
            panelBillInfoPanel.add(labelBill, null);
            panelBillInfoPanel.add(getTextFieldSiten(), null);
            panelBillInfoPanel.add(getTextFieldEigyo(), null);
            panelBillInfoPanel.add(getTextFieldSc(), null);
            panelBillInfoPanel.add(getTextFieldBill(), null);
        }
        return panelBillInfoPanel;
    }


    /**
     * <p>[概 要] 設備情報パネルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 設備情報パネル
     */
    private BasePanel getPanelEquipInfoPanel() {

        if (panelEquipInfoPanel == null) {

            panelEquipInfoPanel = new BasePanel();

            panelEquipInfoPanel.setLayout(null);
            panelEquipInfoPanel.setLocation(15, 60);
            panelEquipInfoPanel.setSize(800, 85);
            panelEquipInfoPanel.setBorder(new BaseTitledBorder("設備選択"));
            panelEquipInfoPanel.setOpaque(true);

            labelEquipGun = new BaseLabel();
            labelEquipGun.setText("設備群：");
            labelEquipGun.setLocation(10, 20);

            labelFloor = new BaseLabel();
            labelFloor.setText("フロア：");
            labelFloor.setLocation(250, 20);

            labelSisnkai = new BaseLabel();
            labelSisnkai.setText("資産管理会社：");
            labelSisnkai.setLocation(410, 20);

            labelEquipGoki = new BaseLabel();
            labelEquipGoki.setText("設備・号器：");
            labelEquipGoki.setLocation(10, 50);

            panelEquipInfoPanel.add(labelEquipGun, null);
            panelEquipInfoPanel.add(labelFloor, null);
            panelEquipInfoPanel.add(labelSisnkai, null);
            panelEquipInfoPanel.add(labelEquipGoki, null);
            panelEquipInfoPanel.add(getComboBoxEquipGun(), null);
            panelEquipInfoPanel.add(getComboBoxFloor(), null);
            panelEquipInfoPanel.add(getComboBoxSisnkai(), null);
            panelEquipInfoPanel.add(getComboBoxEquipGoki(), null);

        }
        return panelEquipInfoPanel;
    }


    /**
     * <p>[概 要] エリアテキストフィールドを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return エリアテキストフィールド
     */
    private BaseTextField getTextFieldSiten() {

        if (textFieldSiten == null) {
            textFieldSiten = new BaseTextField();
            textFieldSiten.setLocation(60, 20);
            textFieldSiten.setSize(75, 25);
            textFieldSiten.setLimitLen(10, false);
            textFieldSiten.setEditable(false);
        }
        return textFieldSiten;
    }


    /**
     * <p>[概 要] 県域テキストフィールドを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 県域テキストフィールド
     */
    private BaseTextField getTextFieldEigyo() {

        if (textFieldEigyo == null) {
            textFieldEigyo = new BaseTextField();
            textFieldEigyo.setLocation(180, 20);
            textFieldEigyo.setSize(75, 25);
            textFieldEigyo.setLimitLen(10, false);
            textFieldEigyo.setEditable(false);
        }
        return textFieldEigyo;
    }


    /**
     * <p>[概 要] サービスセンタテキストフィールドを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return サービスセンテキストフィールド
     */
    private BaseTextField getTextFieldSc() {

        if (textFieldSc == null) {
            textFieldSc = new BaseTextField();
            textFieldSc.setLocation(360, 20);
            textFieldSc.setSize(140, 25);
            textFieldSc.setLimitLen(20, false);
            textFieldSc.setEditable(false);
        }
        return textFieldSc;
    }


    /**
     * <p>[概 要] ビルテキストフィールドを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビルテキストフィールド
     */
    private BaseTextField getTextFieldBill() {

        if (textFieldBill == null) {
            textFieldBill = new BaseTextField();
            textFieldBill.setLocation(545, 20);
            textFieldBill.setSize(170, 25);
            textFieldBill.setLimitLen(26, false);
            textFieldBill.setEditable(false);
        }
        return textFieldBill;
    }


    /**
     * <p>[概 要] 装置群コンボボックスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 装置群コンボボックス
     */
    private BaseComboBox getComboBoxEquipGun() {

        if (comboBoxEquipGun == null) {
            comboBoxEquipGun = new BaseComboBox();
            comboBoxEquipGun.setLocation(60, 20);
            comboBoxEquipGun.setSize(180, 25);

            // アイテム選択のアクションを設定
            comboBoxEquipGun.addActionListener(new ActionListener() {

                public void actionPerformed(ActionEvent event) {

                    if (comboBoxFlag) {
                        return;
                    }
                    comboBoxActionPerformed(event);
                }
            });
        }
        return comboBoxEquipGun;
    }


    /**
     * <p>[概 要] 設置フロアコンボボックスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 設置フロアコンボボックス
     */
    private BaseComboBox getComboBoxFloor() {

        if (comboBoxFloor == null) {
            comboBoxFloor = new BaseComboBox();
            comboBoxFloor.setLocation(300, 20);
            comboBoxFloor.setSize(100, 25);

            // アイテム選択のアクションを設定
            comboBoxFloor.addActionListener(new ActionListener() {

                public void actionPerformed(ActionEvent event) {

                    if (comboBoxFlag) {
                        return;
                    }
                    comboBoxActionPerformed(event);
                }
            });
        }
        return comboBoxFloor;
    }


    /**
     * <p>[概 要] 資産管理会社コンボボックスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 資産管理会社コンボボックス
     */
    private BaseComboBox getComboBoxSisnkai() {

        if (comboBoxSisnkai == null) {
            comboBoxSisnkai = new BaseComboBox();
            comboBoxSisnkai.setLocation(500, 20);
            comboBoxSisnkai.setSize(280, 25);

            // アイテム選択のアクションを設定
            comboBoxSisnkai.addActionListener(new ActionListener() {

                public void actionPerformed(ActionEvent event) {

                    if (comboBoxFlag) {
                        return;
                    }
                    comboBoxActionPerformed(event);
                }
            });
        }
        return comboBoxSisnkai;
    }


    /**
     * <p>[概 要] 設備・号器コンボボックスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 設備・号器コンボボックス
     */
    private BaseComboBox getComboBoxEquipGoki() {

        if (comboBoxEquipGoki == null) {
            comboBoxEquipGoki = new BaseComboBox();
            comboBoxEquipGoki.setLocation(94, 50);
            comboBoxEquipGoki.setSize(440, 25);
            comboBoxEquipGoki.setEnabled(false);

            // アイテム選択のアクションを設定
            comboBoxEquipGoki.addActionListener(new ActionListener() {

                public void actionPerformed(ActionEvent event) {

                    if (comboBoxFlag) {
                        return;
                    }
                    comboBoxEquipGokiActionPerformed(event);
                }
            });
        }
        return comboBoxEquipGoki;
    }


    /**
     * <p>[概 要] 設備状態比較テーブル 1 を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 設備状態比較テーブル 1
     */
    private BaseTable getTable1() {

        if (table1 == null) {
            table1 = createTable(this);
            table1.setVisible(false);
        }
        return table1;
    }

    /**
     * <p>[概 要] 設備状態比較テーブル 2 を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 設備状態比較テーブル 2
     */
    private BaseTable getTable2() {

        if (table2 == null) {
            table2 = createTable(this);
            table2.setVisible(false);
        }
        return table2;
    }

    //IV-V1-2-1 追加開始
    /**
     * <p>[概 要] ヘッダーテーブルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ヘッダーテーブル
     */
    private BaseTable getHeaderTable() {

        if (headerTable == null) {
            headerTable = createHeaderTable();
        }
        return headerTable;
    }
    //IV-V1-2-1 追加終了
    /**
     * <p>[概 要] 表示中の設備状態比較テーブルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 設備状態比較テーブル
     */
    BaseTable getVisibleTable() {
        if (table1.isVisible()) {
            return table1;
        } else {
            return table2;
        }
    }

    /**
     * <p>[概 要] 非表示中の設備状態比較テーブルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 設備状態比較テーブル
     */
    BaseTable getHiddenTable() {
        if (table1.isVisible()) {
            return table2;
        } else {
            return table1;
        }
    }


    /**
     * <p>[概 要] 設備状態比較テーブルを作成しそれを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param equipStatCompareCL 設備状態比較画面
     * @return 設備状態比較テーブル
     */
    private static BaseTable createTable(EquipStatCompareCL equipStatCompareCL) {

        //IV-V1-2-1 変更開始
        //BaseTable table = new BaseTable();
        BaseTableDataModel model = new BaseTableDataModel();
        // 列幅
        int[] columnWidth = {70, 220, 300, 180, 180};
        BaseTable table = new BaseTable(model, columnWidth);

        //table.setPixelHeight(JCTableEnum.ALL, 21);
        table.setRowHeight(21);
        //IV-V1-2-1 変更終了
        table.setBounds(10, 45, 950, 407);

        // 最適化サイズを必ず設定
        //IV-V1-2-1 削除行
        //bodyPanel.setPreferredSize(new Dimension(970, 460));

        // セルタイプを設定
        //IV-V1-2-1 削除行
        //table.getCellAreaHandler().setTableCellInfo(new BaseTableCellInfo());

        EquipStatCompareMouseAdapter mouseAdapter = new EquipStatCompareMouseAdapter(
            equipStatCompareCL);
        table.addMouseListener(mouseAdapter);
        //IV-V1-2-1 削除開始
        //table.getDataSource().addTableDataListener(
        //  mouseAdapter.createTableDataListener());
        //IV-V1-2-1 削除終了
        return table;
    }

    //IV-V1-2-1 追加開始
    /**
     * <p>[概 要] ヘッダーテーブルを作成しそれを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] JTableにて追加。</p>
     * @return ヘッダーテーブル
     */
    private static BaseTable createHeaderTable() {

        BaseTableDataModel model = new BaseTableDataModel();
        // 列幅
        int[] columnWidth = {70, 220, 300, 180, 180};
        BaseTable table = new BaseTable(model, columnWidth);

        table.setBackground(BaseColorConstants.BACK_TABLE_COLUMN);

        table.setRowHeight(21);

        table.setBounds(10, 3, 950, 42);

        // 最適化サイズを必ず設定
        //bodyPanel.setPreferredSize(new Dimension(970, 460));

        return table;
    }
    //IV-V1-2-1 追加終了


    /**
     * <p>[概 要] 選択状態の設備群コンボボックスアイテムを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 設備群コンボボックスアイテム
     */
    private EquipStatCompareComboBoxItem getSelectedEquipGun() {

        return (EquipStatCompareComboBoxItem) comboBoxEquipGun.getSelectedItem();
    }


    /**
     * <p>[概 要] 選択状態のフロアコンボボックスアイテムを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return フロアコンボボックスアイテム
     */
    private EquipStatCompareComboBoxItem getSelectedFloor() {

        return (EquipStatCompareComboBoxItem) comboBoxFloor.getSelectedItem();
    }


    /**
     * <p>[概 要] 選択状態の資産管理会社コンボボックスアイテムを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 資産管理会社コンボボックスアイテム
     */
    private EquipStatCompareComboBoxItem getSelectedSisnkai() {

        return (EquipStatCompareComboBoxItem) comboBoxSisnkai.getSelectedItem();
    }


    /**
     * <p>[概 要] 選択状態の設備・号器コンボボックスアイテムを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 設備・号器コンボボックスアイテム
     */
    private EquipGokiComboBoxItem getSelectedEquipGoki() {

        return (EquipGokiComboBoxItem) comboBoxEquipGoki.getSelectedItem();
    }


    /**
     * <p>[概 要] 画面引継ぎパラメータを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 画面引継ぎパラメータ
     */
    public EquipStatCompareCP getEquipStatCompareCP() {

        return cp;
    }


    /**
     * <p>[概 要] 並べ替え条件入力画面へ譲渡する遷移パラメータ情報を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 並べ替え条件入力画面へ譲渡する遷移パラメータ情報
     */
    public SortCondInputCP getSortCondInputCP() {
        if (sortCondInputCP == null) {
            sortCondInputCP = new SortCondInputCP();
        }
        return sortCondInputCP;
    }


    /**
     * <p>[概 要] 初期フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 初期フラグ
     */
    public boolean getInitFlg() {

        return initFlg;
    }

    /**
     * <p>[概 要] 初期情報取得結果電文をダブルバッファリングでスプレッドシートに反映します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param equipStatCompareInitInfoGetRsltBO 初期情報取得結果電文
     */
    void updateByDoubleBuffering(final EquipStatCompareInitInfoGetRsltMsgBO equipStatCompareInitInfoGetRsltBO) {

        if (MHH.isDebug()) {
            MHH.debug("初期情報取得結果電文を反映します");
        }

        // 設備情報
        final EquipInfoGetRsltBO[] equipInfo = equipStatCompareInitInfoGetRsltBO.getEquipInfo();

        // 警報スナップ情報
        AlarmSnapInfoGetRsltBO[] alarmInfo = equipStatCompareInitInfoGetRsltBO.getAlarmSnapInfo();
        // 計測スナップ情報
        MeasSnapInfoGetRsltBO[] measInfo = equipStatCompareInitInfoGetRsltBO.getMeasSnapInfo();
        // 運転時間スナップ情報
        OpeTimeSnapInfoGetRsltBO[] opeTimeInfo = equipStatCompareInitInfoGetRsltBO.getOpeTimeSnapInfo();
        // 初期情報取得結果電文からスプレッドシートの内容を編集し設定
        int length = 0;
        if (equipInfo != null) {
            length = equipInfo.length;
        }
        ArrayList tableRows = new ArrayList(length);
        for (int i = 0; i < length; i++) {

            // 現在の装置から対応する警報・計測・運転時間の各スナップ情報を取得する
            AlarmSnapInfoGetRsltBO[] targetAlarm = getTargetAlarm(equipInfo[i], alarmInfo);
            MeasSnapInfoGetRsltBO[] targetMeas = getTargetMeas(equipInfo[i], measInfo);
            OpeTimeSnapInfoGetRsltBO[] targetOpe = getTargetOpeTime(equipInfo[i], opeTimeInfo);

            EquipStatCompareTableRow row = EquipStatCompareTableRow.createTableRow(
                  this, equipInfo[i], targetAlarm, targetMeas, targetOpe);
            tableRows.add(row);
        }
        final BaseTable visibleTable = this.getVisibleTable();
        final BaseTable hiddenTable = this.getHiddenTable();

        // テーブルのデータ追加
        hiddenTable.addTableRowGroups(tableRows);

        try {
            SwingUtilities.invokeAndWait(new Runnable() {
                public void run() {
                    // 設備群リスト情報
                    EquipGroupListInfoBO[] groupList = equipStatCompareInitInfoGetRsltBO
                        .getEquipGroupListInfo();
                    // フロアリスト情報
                    FloorListInfoBO[] floorList = equipStatCompareInitInfoGetRsltBO
                        .getFloorListInfo();
                    // 資産管理会社リスト情報
                    AsstManageCOListInfoBO[] sisnkaiList = equipStatCompareInitInfoGetRsltBO
                        .getAsstManageCOListInfo();

                    // ドロップダウンリストを設定
                    updateComboBox(groupList, floorList, sisnkaiList, equipInfo);

                    // スクロールバーの値を取得
                    //IV-V1-2-1 削除開始
                    //int sbValue = visibleTable.getVertSB().getValue();
                    //hiddenTable.getVertSB().setValue(sbValue);
                    //IV-V1-2-1 削除終了
                    hiddenTable.setVisible(true);
                    visibleTable.setVisible(false);
                    //IV-V1-2-1 追加行
                    sPane.setViewportView(hiddenTable);
                    // テーブルのデータ削除
                    visibleTable.removeAllData();
                }
            });
        } catch (InterruptedException e) {
        } catch (InvocationTargetException e) {
        }

        initFlg = false;
    }

    /**
     * <p>[概 要] ダブルバッファリングでスプレッドシートに並び替えの条件でソートします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    void sortByDoubleBuffering() {

        final BaseTable visibleTable = this.getVisibleTable();
        final BaseTable hiddenTable = this.getHiddenTable();

        List tableRowsList = visibleTable.getSnapShotGroupRowList();

        // java.util.List のソート
        Collections.sort(tableRowsList, tableComparator);
        // テーブルのデータ追加
        hiddenTable.addTableRowGroups(tableRowsList);

        try {
            SwingUtilities.invokeAndWait(new Runnable() {
                public void run() {

                    // スクロールバーを一番上に設定
                    //IV-V1-2-1 削除行
                    //hiddenTable.getVertSB().setValue(0);
                    hiddenTable.setVisible(true);
                    visibleTable.setVisible(false);
                    //IV-V1-2-1 追加行
                    sPane.setViewportView(hiddenTable);
                    // テーブルのデータ削除
                    visibleTable.removeAllData();
                }
            });
        } catch (InterruptedException e) {
        } catch (InvocationTargetException e) {
        }
    }

    /**
     * <p>[概 要] ドロップダウンリスト項目取得応答電文をドロップダウンリストに反映します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param equipGroupList 設備群リスト情報
     * @param floorList フロアリスト情報
     * @param sisnkaiList 資産管理会社リスト情報
     * @param equipInfo 設備・号器情報
     */
    private void updateComboBox(EquipGroupListInfoBO[] equipGroupList,
            FloorListInfoBO[] floorList,
            AsstManageCOListInfoBO[] sisnkaiList,
            EquipInfoGetRsltBO[] equipInfo) {

        if (MHH.isDebug()) {
            MHH.debug("ドロップダウンリスト項目取得応答電文をドロップダウンリストに反映します");
        }

        comboBoxFlag = true;

        int sotignKensu = equipGroupList.length;
        int floorKensu = floorList.length;
        int sisnkaiKensu = sisnkaiList.length;
        int equipInfoKensu = equipInfo.length;

        // コンボボックスの一番上は表示無しのアイテムを設定
        EquipStatCompareComboBoxItem item1 = new EquipStatCompareComboBoxItem(
                "", NullValueConstants.INT_NULL);

        // 設備群
        this.comboBoxEquipGun.removeAllBaseComboBoxItem();
        this.comboBoxEquipGun.addBaseComboBoxItem(item1);

        this.comboBoxEquipGun.setEnabled(true);
        for (int i = 0; i < sotignKensu; i++) {

            EquipStatCompareComboBoxItem item = new EquipStatCompareComboBoxItem(
                    equipGroupList[i].getSotignNm(),
                    equipGroupList[i].getSotignCd());
            this.comboBoxEquipGun.addBaseComboBoxItem(item);
        }

        // 設置フロア
        this.comboBoxFloor.removeAllBaseComboBoxItem();
        this.comboBoxFloor.addBaseComboBoxItem(item1);

        this.comboBoxFloor.setEnabled(true);
        for (int i = 0; i < floorKensu; i++) {

            EquipStatCompareComboBoxItem item = new EquipStatCompareComboBoxItem(
                    floorList[i].getFloorNm(),
                    floorList[i].getFloorCd());
            this.comboBoxFloor.addBaseComboBoxItem(item);
        }

        // 設備資産管理会社
        this.comboBoxSisnkai.removeAllBaseComboBoxItem();
        this.comboBoxSisnkai.addBaseComboBoxItem(item1);

        this.comboBoxSisnkai.setEnabled(true);
        for (int i = 0; i < sisnkaiKensu; i++) {

            EquipStatCompareComboBoxItem item = new EquipStatCompareComboBoxItem(
                    sisnkaiList[i].getSisnkaiNm(),
                    sisnkaiList[i].getSisnkaiCd());
            this.comboBoxSisnkai.addBaseComboBoxItem(item);
        }

        // 設備・号器
        this.comboBoxEquipGoki.removeAllBaseComboBoxItem();

        // コンボボックスの一番上は表示無しのアイテムを設定
        EquipGokiComboBoxItem item2 = new EquipGokiComboBoxItem(null);
        this.comboBoxEquipGoki.addBaseComboBoxItem(item2);

        this.comboBoxEquipGoki.setEnabled(false);
        for (int i = 0; i < equipInfoKensu; i++) {
            EquipGokiComboBoxItem comboBoxItem = new EquipGokiComboBoxItem(equipInfo[i]);
            this.comboBoxEquipGoki.addBaseComboBoxItem(comboBoxItem);
        }

        comboBoxFlag = false;
    }

    /**
     * <p>[概 要] 並べ替えボタンのアクションイベントを行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param e アクションイベント
     */
    void buttonSortActionPerformed(ActionEvent e) {

        SortCondInputCL sortCondInputCL = new SortCondInputCL(this,
            TableRowComparator.SORT_ITEM);
        sortCondInputCL.displaySortCondInput();
    }


    /**
     * <p>[概 要] ファイル出力ボタンのアクションイベントを行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param e アクションイベント
     */
    void buttonFileOutActionPerformed(ActionEvent e) {

        if (MHH.isDebug()) {
            MHH.debug("ファイル出力ボタンが押下されました");
        }

        List outputList = new ArrayList();
        List billStbHdrList = new ArrayList();
        List billStbDataList = new ArrayList();
        List blankList = new ArrayList();
        List tableHeaderUpperList = new ArrayList();
        List tableHeaderLowerList = new ArrayList();

        try {

            // ビル・設備情報追加
            billStbHdrList = new ArrayList();
            // ヘッダ部
            String[] billSetubiHeader = {"エリア", "県域", "サービスセンタ", "ビルランク", "ビル",
                    "ビル読み仮名", "ビル資産管理会社"};
            for (int i = 0; i < billSetubiHeader.length; i++) {
                billStbHdrList.add(billSetubiHeader[i]);
            }
            outputList.add(billStbHdrList);

            // データ部
            billStbDataList.add(this.getEquipStatCompareCP().getSitenNm());
            billStbDataList.add(this.getEquipStatCompareCP().getEigyoNm());
            billStbDataList.add(this.getEquipStatCompareCP().getScNm());
            billStbDataList.add(this.getEquipStatCompareCP().getBlRank());
            billStbDataList.add(this.getEquipStatCompareCP().getBillNm());
            if (this.getEquipStatCompareCP().getBillKnm() == null) {
                billStbDataList.add("－");
            } else {
                billStbDataList.add(this.getEquipStatCompareCP().getBillKnm());
            }
            billStbDataList.add(this.getEquipStatCompareCP().getSisnkaiNm());
            outputList.add(billStbDataList);

            // 空リスト追加
            blankList = new ArrayList();
            blankList.add("");
            outputList.add(blankList);

            // 設備状態比較テーブル情報追加
            // ヘッダ部
            //v2_2-6 変更開始
            //String[] tableHeaderUpper = {"フロア", "設備名（共有）", "設備名（個別）", "号器",
            //        "設備資産管理会社", "設備資産管理事業所", "設備状態", "", "", "", "",
            //        "の設備状態", "", "", "", "", "の設備状態"};
            //String[] tableHeaderLower = {"", "", "", "", "", "",
            //        "警報種別", "警報内容", "対応分類", "共有フラグ", "計測値名称",
            //        "警報発生日時", "検出値/設定値", "計測値", "ENG運転可能時間", "蓄電池放電残時間",
            //        "警報発生日時", "検出値/設定値", "計測値", "ENG運転可能時間", "蓄電池放電残時間"};
            String[] tableHeaderUpper = {"フロア", "設備名（共有）", "設備名（個別）", "号器",
                    "設備資産管理会社", "設備資産管理事業所", "設備状態", "", "", "",
                    "の設備状態", "", "の設備状態", "", "比較結果"};
            String[] tableHeaderLower = {"", "", "", "", "", "",
                    "警報種別", "警報内容／計測内容", "対応分類", "共有フラグ", 
                    "警報発生日時／計測値", "検出値／設定値", 
                    "警報発生日時／計測値", "検出値／設定値", ""};
            //v2_2-6 変更終了

            for (int i = 0; i < tableHeaderUpper.length; i++) {
                StringBuffer sb = new StringBuffer();
                //v2_2-6 変更行
                //if (i == 11) {
                if (i == 10) {
                    sb.append(TextHelper.createKirokuMdtText(
                            getEquipStatCompareCP().getKirokuMdt1()));
                //v2_2-6 変更行
                //} else if (i == 16) {
                } else if (i == 12) {
                    sb.append(TextHelper.createKirokuMdtText(
                            getEquipStatCompareCP().getKirokuMdt2()));
                }
                sb.append(tableHeaderUpper[i]);
                tableHeaderUpperList.add(sb.toString());
            }
            outputList.add(tableHeaderUpperList);
            for (int i = 0; i < tableHeaderLower.length; i++) {
                tableHeaderLowerList.add(tableHeaderLower[i]);
            }
            outputList.add(tableHeaderLowerList);

            // データ部
            List tableRowsList = getVisibleTable().getSnapShotGroupRowList();
            int length = tableRowsList.size();

            for (int i = 0; i < length; i++) {

                EquipStatCompareTableRow row = (EquipStatCompareTableRow) tableRowsList.get(i);

                // 非表示なら出力対象外
                if (row.isHidden()) {
                    continue;
                }

                // 取得した行に対し、出力形式に編集されたリストを返却する
                //v2_2-6 変更行
                //outputList.add(row.createTableRowCVS());
                outputList.addAll(row.createTableRowCVS());
            }

            // ファイル出力
            CsvHelper.saveFile(outputList, this, FileNameMaker.makeCsvFileName(FUNCTION_NAME));

        } catch (CsvHelperException csvHelperException) {

            // エラーログ出力
            ErrorLogHelper logHelper = new ErrorLogHelper();
            logHelper.setExecutorName(EquipStatCompareCL.FUNCTION_NAME);
            logHelper.setUserId((ClientCommonInfo.getInstance()).getUserId());
            logHelper.setMessageId(MESSAGE_ID_CSVOUT);
            logHelper.setException(csvHelperException);
            logHelper.writeLog();

            // ダイアログ出力
            this.dialog = BaseDialog.createDialog(frameCL, EquipStatCompareCL.FUNCTION_NAME,
                            (String) null, DialogConstants.BUTTON_KIND_OK,
                            DialogConstants.MESSAGE_KIND_ERROR, MESSAGE_ID_CSVOUT);

            dialog.show();
        }
    }


    /**
     * <p>[概 要] コンボボックスの選択を変更されたときのアイテムイベント処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param event アクションイベント
     */
    private void comboBoxActionPerformed(ActionEvent event) {

        comboBoxFlag = true;

        EquipStatCompareComboBoxItem sotignItem = getSelectedEquipGun();
        EquipStatCompareComboBoxItem floorItem = getSelectedFloor();
        EquipStatCompareComboBoxItem sisnkaiItem = getSelectedSisnkai();

        // 選択値の判定
        // 全て未選択の場合
        if ((sotignItem == null || sotignItem.getICode() == NullValueConstants.INT_NULL)
                && (floorItem == null || floorItem.getICode() == NullValueConstants.INT_NULL)
                && (sisnkaiItem == null || sisnkaiItem.getICode() == NullValueConstants.INT_NULL)) {

            if (MHH.isDebug()) {
                MHH.debug("コンボボックスの選択変更（フィルタ解除）");
            }

            // 設備・号器コンボボックスのリストを削除
            this.comboBoxEquipGoki.removeAllItems();

            // 設備・号器コンボボックスは非活性
            this.comboBoxEquipGoki.setEnabled(false);

        } else {

            if (MHH.isDebug()) {
                MHH.debug("コンボボックスの選択変更（フィルタ設定）");
            }

            // 設備群・フロア・資産管理会社で絞り込み
            this.comboBoxEquipGoki.filterItem(createFilterObject());

            // 設備・号器コンボボックスを活性化
            this.comboBoxEquipGoki.setEnabled(true);
        }

        // スプレッドシートにフィルタをかける。
        EquipStatCompareCLFilterObject newFilter = createFilterObject();
        if (!newFilter.equals(filterObject)) {
            filter(newFilter);
            filterObject = newFilter;
        }
        comboBoxFlag = false;
    }


    /**
     * <p>[概 要] 設備・号器コンボボックスの選択を変更されたときのアイテムイベント処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param event アクションイベント
     */
    private void comboBoxEquipGokiActionPerformed(ActionEvent event) {

        comboBoxFlag = true;

        if (MHH.isDebug()) {
            MHH.debug("設備・号器コンボボックスの選択変更します");
        }

        EquipGokiComboBoxItem item = getSelectedEquipGoki();

        // 選択の判定
        if (item != null && item.getEquipInfoGetRsltBO() != null) {

            comboBoxFlag = false;

            // 設備・号器ドロップダウンリストで選択した設備の装置群、
            // 設置フロア、資産管理会社が選択されている状態にする

            int sotignCd = item.getEquipInfoGetRsltBO().getSotignCd();
            for (int i = 1; i < comboBoxEquipGun.getItemCount(); i++) {

                if (sotignCd == NullValueConstants.INT_NULL) {
                    comboBoxEquipGun.setSelectedIndex(-1);
                    break;
                }
                EquipStatCompareComboBoxItem item2 =
                        (EquipStatCompareComboBoxItem) comboBoxEquipGun.getBaseComboBoxItemAt(i);
                if (item2.getICode() == sotignCd) {
                    comboBoxEquipGun.setSelectedIndex(i);
                    break;
                }
            }

            int floorCd = item.getEquipInfoGetRsltBO().getFloorCd();
            for (int i = 1; i < comboBoxFloor.getItemCount(); i++) {

                EquipStatCompareComboBoxItem item2 =
                        (EquipStatCompareComboBoxItem) comboBoxFloor.getBaseComboBoxItemAt(i);
                if (item2.getICode() == floorCd) {
                    comboBoxFloor.setSelectedIndex(i);
                    break;
                }
            }

            int sisnkaiCd = item.getEquipInfoGetRsltBO().getSisnkaiCd();
            for (int i = 1; i < comboBoxSisnkai.getItemCount(); i++) {

                EquipStatCompareComboBoxItem item2 =
                        (EquipStatCompareComboBoxItem) comboBoxSisnkai.getBaseComboBoxItemAt(i);
                if (item2.getICode() == sisnkaiCd) {
                    comboBoxSisnkai.setSelectedIndex(i);
                    break;
                }
            }

            for (int i = 1; i < comboBoxEquipGoki.getItemCount(); i++) {
                EquipGokiComboBoxItem item3 =
                    (EquipGokiComboBoxItem) comboBoxEquipGoki.getBaseComboBoxItemAt(i);
                if (item3.getEquipInfoGetRsltBO().getSotiId().equals(
                        item.getEquipInfoGetRsltBO().getSotiId())) {
                    comboBoxEquipGoki.setSelectedIndex(i);
                }
            }
        }
        // 一覧のデータ部の絞り込みを行う
        EquipStatCompareCLFilterObject newFilter = createFilterObject();

        if (!newFilter.equals(filterObject)) {
            filter(newFilter);
            filterObject = newFilter;
        }
        comboBoxFlag = false;
    }


    /**
     * <p>[概 要] 設備状態選択から引き継いだビルの情報を該当項目に設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void setupBillInfo() {

        // エリア
        getTextFieldSiten().setText(cp.getSitenNm());
        // 県域
        getTextFieldEigyo().setText(cp.getEigyoNm());
        // サービスセンタ
        getTextFieldSc().setText(cp.getScNm());
        // ビル
        getTextFieldBill().setText(StringUtil.ltrim(cp.getBlRank() + cp.getBillNm()));

        // ビルのツールチップ
        String billTooltip = TextHelper.createBillToolTipText(cp.getBillKnm(),
                cp.getSisnkaiNm());
        getTextFieldBill().setToolTipText(billTooltip);
    }


    /**
     * <p>[概 要] 並べ替え条件入力画面から遷移パラメータ情報を受けます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSortCondInputCP 並べ替え条件入力画面から受け取った遷移パラメータ情報
     */
    public void sortCondInputCallBack(SortCondInputCP newSortCondInputCP) {

        // 前回の遷移パラメータ情報と同じ場合
        if (!newSortCondInputCP.hasChanged()) {

            return;
        }

        // 並べ替え条件入力画面から受け取った遷移パラメータ情報を設定
        this.sortCondInputCP = newSortCondInputCP;

        if (MHH.isDebug()) {
            MHH.debug("テーブルの並べ替えを行います");
            MHH.debug("１番目優先キーのインデックス = " + sortCondInputCP.getFirstSelectedIndex());
            MHH.debug("２番目優先キーのインデックス = " + sortCondInputCP.getSecondSelectedIndex());
            MHH.debug("３番目優先キーのインデックス = " + sortCondInputCP.getThirdSelectedIndex());
            MHH.debug("１番目優先キーの並べ替え順序 = " + sortCondInputCP.isFirstOrderAscending());
            MHH.debug("２番目優先キーの並べ替え順序 = " + sortCondInputCP.isSecondOrderAscending());
            MHH.debug("３番目優先キーの並べ替え順序 = " + sortCondInputCP.isThirdOrderAscending());
        }

        tableComparator = TableRowComparator.createComparator(sortCondInputCP);

        new SortEventThread(this).start();
    }


    /**
     * <p>[概 要] フィルタ項目オブジェクトを作成し返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return フィルタ項目オブジェクト
     */
    EquipStatCompareCLFilterObject createFilterObject() {

        EquipStatCompareCLFilterObject filter = new EquipStatCompareCLFilterObject();
        EquipStatCompareComboBoxItem selection = null;

        selection = getSelectedEquipGun();
        if (selection != null && selection.getICode() != NullValueConstants.INT_NULL) {
            filter.setSelectedEquipGunCd(getSelectedEquipGun().getICode());
        }
        selection = getSelectedFloor();
        if (selection != null && selection.getICode() != NullValueConstants.INT_NULL) {
            filter.setSelectedFloorCd(getSelectedFloor().getICode());
        }
        selection = getSelectedSisnkai();
        if (selection != null && selection.getICode() != NullValueConstants.INT_NULL) {
            filter.setSelectedSisnkaiCd(getSelectedSisnkai().getICode());
        }
        EquipGokiComboBoxItem goki = getSelectedEquipGoki();
        if (goki != null && goki.getEquipInfoGetRsltBO() != null) {
            filter.setSelectedSotiId(getSelectedEquipGoki().getEquipInfoGetRsltBO().getSotiId());
        }

        return filter;
    }


    /**
     * <p>[概 要] 設備に対応する警報スナップ情報を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param equipInfo 装置・号器情報
     * @param alarmInfo 警報スナップ情報
     * @return 警報スナップ情報
     */
    private AlarmSnapInfoGetRsltBO[] getTargetAlarm(EquipInfoGetRsltBO equipInfo,
            AlarmSnapInfoGetRsltBO[] alarmInfo) {

        ArrayList snapList = new ArrayList();
        int length = alarmInfo.length;
        for (int i = 0; i < length; i++) {
            if (equipInfo.getSotiId().equals(alarmInfo[i].getSotiId())) {
                //CWK2-0034PT2 追加開始
                // 装置が存在しない場合は、警報スナップ情報を未設定にする。
                if (equipInfo.getMotoStbUm() == NO_EQUIP) {
                    alarmInfo[i].setMotKhatuDt(null);
                    alarmInfo[i].setMotKeihouCd(NullValueConstants.INT_NULL);
                    alarmInfo[i].setMotKeihouNm(null);
                    alarmInfo[i].setMotKeihousbtCd(NullValueConstants.INT_NULL);
                    alarmInfo[i].setMotKeihousbtNm(null);
                    alarmInfo[i].setMotKeihodtSbt(NullValueConstants.INT_NULL);
                    alarmInfo[i].setMotKeihoSibtCd(NullValueConstants.INT_NULL);
                    alarmInfo[i].setMotTaioubunruiCd(NullValueConstants.INT_NULL);
                    alarmInfo[i].setMotTaioubunruiNm(null);
                    alarmInfo[i].setMotKyoyuFlgNm(null);
                    alarmInfo[i].setMotKeisokutansisbtCd(NullValueConstants.INT_NULL);
                    alarmInfo[i].setMotSetteisbt1Nm(null);
                    alarmInfo[i].setMotSetteisbt2Nm(null);
                    alarmInfo[i].setMotSettei1(null);
                    alarmInfo[i].setMotSettei2(null);
                    alarmInfo[i].setMotKeisokutaniCd(NullValueConstants.INT_NULL);
                    alarmInfo[i].setMotKeisokutaniNm(null);
                    alarmInfo[i].setMotKyokusei(null);
                    alarmInfo[i].setMotKeisokuErrCd(NullValueConstants.INT_NULL);
                    alarmInfo[i].setMotKeisokuErrNm(null);
                    //v2_2-28 追加開始
                    alarmInfo[i].setMotSetteiJyotaiSbtCd(NullValueConstants.INT_NULL);
                    alarmInfo[i].setMotSetteiJyotaiSbtNm(null);
                    //v2_2-28 追加終了
                }
                if (equipInfo.getSakiStbUm() == NO_EQUIP) {
                    alarmInfo[i].setSakKhatuDt(null);
                    alarmInfo[i].setSakKeihouCd(NullValueConstants.INT_NULL);
                    alarmInfo[i].setSakKeihouNm(null);
                    alarmInfo[i].setSakKeihousbtCd(NullValueConstants.INT_NULL);
                    alarmInfo[i].setSakKeihousbtNm(null);
                    alarmInfo[i].setSakKeihodtSbt(NullValueConstants.INT_NULL);
                    alarmInfo[i].setSakKeihoSibtCd(NullValueConstants.INT_NULL);
                    alarmInfo[i].setSakTaioubunruiCd(NullValueConstants.INT_NULL);
                    alarmInfo[i].setSakTaioubunruiNm(null);
                    alarmInfo[i].setSakKyoyuFlgNm(null);
                    alarmInfo[i].setSakKeisokutansisbtCd(NullValueConstants.INT_NULL);
                    alarmInfo[i].setSakSetteisbt1Nm(null);
                    alarmInfo[i].setSakSetteisbt2Nm(null);
                    alarmInfo[i].setSakSettei1(null);
                    alarmInfo[i].setSakSettei2(null);
                    alarmInfo[i].setSakKeisokutaniCd(NullValueConstants.INT_NULL);
                    alarmInfo[i].setSakKeisokutaniNm(null);
                    alarmInfo[i].setSakKyokusei(null);
                    alarmInfo[i].setSakKeisokuErrCd(NullValueConstants.INT_NULL);
                    alarmInfo[i].setSakKeisokuErrNm(null);
                    //v2_2-28 追加開始
                    alarmInfo[i].setSakSetteiJyotaiSbtCd(NullValueConstants.INT_NULL);
                    alarmInfo[i].setSakSetteiJyotaiSbtNm(null);
                    //v2_2-28 追加終了
                }
                //CWK2-0034PT2 追加終了
                //v2_2-28 修正開始
                //snapList.add(alarmInfo[i]);
                if ((alarmInfo[i].getMotKhatuDt() != null) || (alarmInfo[i].getSakKhatuDt() != null)) {
                    snapList.add(alarmInfo[i]);
                }
                //v2_2-28 修正終了
            }
        }

        return (AlarmSnapInfoGetRsltBO[]) snapList.toArray(new AlarmSnapInfoGetRsltBO[0]);
    }


    /**
     * <p>[概 要] 設備に対応する計測スナップ情報を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param equipInfo 装置・号器情報
     * @param measInfo 計測スナップ情報
     * @return 計測スナップ情報
     */
    private MeasSnapInfoGetRsltBO[] getTargetMeas(EquipInfoGetRsltBO equipInfo,
            MeasSnapInfoGetRsltBO[] measInfo) {

        ArrayList snapList = new ArrayList();
        int length = measInfo.length;
        for (int i = 0; i < length; i++) {
            if (equipInfo.getSotiId().equals(measInfo[i].getSotiId())) {
                //CWK2-0034PT2 追加開始
                // 装置が存在しない場合は、計測スナップ情報を未設定にする。
                if (equipInfo.getMotoStbUm() == NO_EQUIP) {
                    measInfo[i].setMotKeisokuCd(NullValueConstants.INT_NULL);
                    measInfo[i].setMotKeisokuNm(null);
                    measInfo[i].setMotKeisokutansisbtCd(NullValueConstants.INT_NULL);
                    measInfo[i].setMotKeisokutaniCd(NullValueConstants.INT_NULL);
                    measInfo[i].setMotKeisokutaniNm(null);
                    measInfo[i].setMotKyokusei(null);
                    measInfo[i].setMotKeisoku(null);
                    measInfo[i].setMotKeisokuErrCd(NullValueConstants.INT_NULL);
                    measInfo[i].setMotKeisokuErrNm(null);
                }
                if (equipInfo.getSakiStbUm() == NO_EQUIP) {
                    measInfo[i].setSakKeisokuCd(NullValueConstants.INT_NULL);
                    measInfo[i].setSakKeisokuNm(null);
                    measInfo[i].setSakKeisokutansisbtCd(NullValueConstants.INT_NULL);
                    measInfo[i].setSakKeisokutaniCd(NullValueConstants.INT_NULL);
                    measInfo[i].setSakKeisokutaniNm(null);
                    measInfo[i].setSakKyokusei(null);
                    measInfo[i].setSakKeisoku(null);
                    measInfo[i].setSakKeisokuErrCd(NullValueConstants.INT_NULL);
                    measInfo[i].setSakKeisokuErrNm(null);
                }
                //CWK2-0034PT2 追加終了
                //v2_2-28 修正開始
                //snapList.add(measInfo[i]);
                if ((measInfo[i].getMotKeisokuErrCd() != NullValueConstants.INT_NULL) 
                        || (measInfo[i].getSakKeisokuErrCd() != NullValueConstants.INT_NULL)) {
                    snapList.add(measInfo[i]);
                }
                //v2_2-28 修正終了
            }
        }

        return (MeasSnapInfoGetRsltBO[]) snapList.toArray(new MeasSnapInfoGetRsltBO[0]);
    }


    /**
     * <p>[概 要] 設備に対応する運転時間スナップ情報を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param equipInfo 装置・号器情報
     * @param opeTimeInfo 運転時間スナップ情報
     * @return 運転時間スナップ情報
     */
    private OpeTimeSnapInfoGetRsltBO[] getTargetOpeTime(EquipInfoGetRsltBO equipInfo,
            OpeTimeSnapInfoGetRsltBO[] opeTimeInfo) {

        ArrayList snapList = new ArrayList();
        int length = opeTimeInfo.length;
        for (int i = 0; i < length; i++) {
            if (equipInfo.getSotiId().equals(opeTimeInfo[i].getSotiId())) {
                //CWK2-0034PT2 追加開始
                // 装置が存在しない場合は、運転時間スナップ情報を未設定にする。
                if (equipInfo.getMotoStbUm() == NO_EQUIP) {
                    opeTimeInfo[i].setMotEngbatsbtCd(null);
                    opeTimeInfo[i].setMotSouchiCond(NullValueConstants.INT_NULL);
                    opeTimeInfo[i].setMotUntenTm(NullValueConstants.INT_NULL);
                    opeTimeInfo[i].setMotUntenImTm(NullValueConstants.INT_NULL);
                    opeTimeInfo[i].setMotUntenTmNm(null);
                    opeTimeInfo[i].setMotCalcFunoNm(null);
                }
                if (equipInfo.getSakiStbUm() == NO_EQUIP) {
                    opeTimeInfo[i].setSakEngbatsbtCd(null);
                    opeTimeInfo[i].setSakSouchiCond(NullValueConstants.INT_NULL);
                    opeTimeInfo[i].setSakUntenTm(NullValueConstants.INT_NULL);
                    opeTimeInfo[i].setSakUntenImTm(NullValueConstants.INT_NULL);
                    opeTimeInfo[i].setSakUntenTmNm(null);
                    opeTimeInfo[i].setSakCalcFunoNm(null);
                }
                //CWK2-0034PT2 追加終了
                //v2_2-28 修正開始
                //snapList.add(opeTimeInfo[i]);
                if ((opeTimeInfo[i].getMotEngbatsbtCd() != null) || (opeTimeInfo[i].getSakEngbatsbtCd() != null)) {
                    snapList.add(opeTimeInfo[i]);
                }
                //v2_2-28 修正終了
            }
        }

        return (OpeTimeSnapInfoGetRsltBO[]) snapList.toArray(new OpeTimeSnapInfoGetRsltBO[0]);
    }


    /**
     * <p>[概 要] 一覧データ部のフィルタ処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param filter フィルタ項目オブジェクト
     */
    private void filter(EquipStatCompareCLFilterObject filter) {

        if (MHH.isDebug()) {
            MHH.debug("テーブルのフィルタ処理を行います");
        }

        // スナップショットの取得
        List tableRows = getVisibleTable().getSnapShotGroupRowList();

        // 対象外のデータを非表示にする
        int length = tableRows.size();
        for (int i = 0; i < length; i++) {
            EquipStatCompareTableRow row = (EquipStatCompareTableRow) tableRows.get(i);
            row.filter(filter);
        }
//        updateTable(Arrays.asList(tableRows));
    }
    //IV-V1-2-1 追加開始
    /**
     * <p>[概 要] スクロールペインを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return スクロールペイン
     */
    protected JScrollPane getSPane() {
        return this.sPane;
    }
    //IV-V1-2-1 追加終了
}

/*
 * $Log: EquipStatCompareCL.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */
