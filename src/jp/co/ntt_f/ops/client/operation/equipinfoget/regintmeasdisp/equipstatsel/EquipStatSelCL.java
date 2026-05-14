package jp.co.ntt_f.ops.client.operation.equipinfoget.regintmeasdisp.equipstatsel;

//IV-V1-2-1 追加開始
import java.awt.Color;
import java.awt.Point;
//IV-V1-2-1 追加終了
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
//IV-V1-2-1 追加開始
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import javax.swing.DefaultCellEditor;
import javax.swing.JCheckBox;
import javax.swing.JToggleButton;
//IV-V1-2-1 追加終了
import javax.swing.SwingConstants;
//IV-V1-2-1 追加行
import javax.swing.border.BevelBorder;
//IV-V1-2-1 削除開始
//import com.klg.jclass.table.JCCellBorder;
//import com.klg.jclass.table.JCTableEnum;
//IV-V1-2-1 削除終了
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.base.util.misc.StringUtil;
import jp.co.ntt_f.ops.client.base.gui.adapter.CloseButtonActionAdapter;
//IV-V1-2-1 修正行
// import jp.co.ntt_f.ops.client.base.gui.widgets.BaseCellStyle;
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.BaseCellStyle;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseDialog;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseFocusTraversalPolicy;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseLabel;
import jp.co.ntt_f.ops.client.base.gui.widgets.BasePanel;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseTextField;
//IV-V1-2-1 変更開始
// import jp.co.ntt_f.ops.client.base.gui.widgets.BaseTableCellInfo;
// import jp.co.ntt_f.ops.client.base.gui.widgets.BaseTableRow;
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.BaseTableRow;
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.BaseTableToggleButtonRenderer;
//IV-V1-2-1 変更終了
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseTitledBorder;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseButton;
//IV-V1-2-1 変更開始
// import jp.co.ntt_f.ops.client.base.gui.widgets.BaseTable;
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.BaseTable;
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.BaseTableDataModel;
//IV-V1-2-1 変更終了
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseCheckBox;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseToggleButton;
//IV-V1-2-1 変更開始
// import jp.co.ntt_f.ops.client.base.gui.widgets.IBaseTableRow;
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.IBaseTableRow;
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.IBaseTableRowGroup;
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.MyBevelBorder;
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.BaseTableCheckBoxRenderer;
//IV-V1-2-1 変更終了
import jp.co.ntt_f.ops.client.base.util.ClientUtil;
// IV-V1-2-1 追加開始
import jp.co.ntt_f.ops.client.base.util.GraphicsUtil;
import jp.co.ntt_f.ops.client.common.constants.BaseColorConstants;
// IV-V1-2-1 追加終了
import jp.co.ntt_f.ops.client.common.constants.DialogConstants;
import jp.co.ntt_f.ops.client.operation.base.AbstractOperationFrame;
import jp.co.ntt_f.ops.client.operation.equipinfoget.regintmeasdisp.equipstatcompare.EquipStatCompareCL;
import jp.co.ntt_f.ops.client.operation.equipinfoget.regintmeasdisp.equipstatcompare.EquipStatCompareCP;
import jp.co.ntt_f.ops.client.operation.equipinfoget.regintmeasdisp.regintmeasdisp.RegIntMeasDispCL;
//IV-V1-2-1 追加行
import jp.co.ntt_f.ops.common.constants.DelTaishoFlgConstants;
import jp.co.ntt_f.ops.common.constants.SnapSbtConstants;
import jp.co.ntt_f.ops.message.cs.equipinfoget.regintmeasdisp.equipstatsel.InitInfoGetRsltMsgBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;


/**
 * <p>[概 要] 設備状態選択画面です。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] JDK 21.0.8, Raspberry 1.4.1, JClass 6.4</p>
 * <p>[履 歴] 2026/02/10 IV-V1-2-1 変更。</p>
 * <p>Copyright(c) 2005,2027 NTT Anode Energy Corporation. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 鎌田 佳代子
 * @author 2026/02/10 竹村 昇丸 IV-V1-2-1 変更
 */
public final class EquipStatSelCL extends AbstractOperationFrame {


    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: EquipStatSelCL.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * デバッグログを出力するための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
                    .getMessageHandlingHelper(EquipStatSelCL.class);

    /**
     * 機能IDに画面IDを設定する。
     */
    static final String FUNCTION_ID = "C080300";

    /**
     * 機能名に画面名を設定する。
     */
    static final String FUNCTION_NAME = "設備状態選択";

    /**
     * テーブルの列長です。
     */
    private static final int COLUMN_LENGTH = 6;

    // IV-V1-2-1 削除開始
    ///**
    // * テーブルの行数です。
    // */
    //private static final int ROW_COUNT = 9;
    // IV-V1-2-1 削除終了

    /**
     * 半角スペースです。
     */
    private static final String SPACE_HAN = " ";

    /**
     * 選択チェックボックス入力のメッセージＩＤです。
     */
    private static final String MESSAGE_ID_SELECT = "CC02001";

    /**
     * コンテントペインです。
     */
    private BasePanel jContentPane = null;

    /**
     * ビルパネルです。
     */
    private BasePanel panelBillDisp = null;

    /**
     * エリアラベルです。
     */
    private BaseLabel labelArea = null;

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
    private BaseTextField textFieldArea = null;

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
     * 閉じるボタンです。
     */
    private BaseButton closeBtn = null;

    /**
     * 再表示ボタンです。
     */
    private BaseButton displayBtn = null;

    /**
     * 実行ボタンです。
     */
    private BaseButton executeBtn = null;

    /**
     * 設備状態テーブルです。
     */
    private BaseTable table = null;

    //IV-V1-2-1 追加開始
    /**
     * 設備状態テーブルヘッダです。
     */
    private BaseTable tableHeader = null;
    //IV-V1-2-1 追加終了

    /**
     * 定間隔計測表示画面です。
     */
    private RegIntMeasDispCL regIntMeasDispCL;

    /**
     * 設備状態選択画面画面引渡パラメータです。
     */
    private EquipStatSelCP cp;

    /**
     * 初期情報取得結果です。
     */
    private InitInfoGetRsltMsgBO initInfoGetRsltMsg;

    /**
     * 設備状態記録件数です。
     */
    private int setubiStateCount = 0;

    /**
     * 押下された保護トグルボタンの行インデックスです。
     */
    private int selectedIdxHogo = 0;

    /**
     * 保護区分です。
     */
    private int hogoKbn = 0;

    /**
     * 初期フラグです。
     */
    private boolean initFlg = true;

    /**
     * 実行ボタン状態フラグです。
     */
    private boolean executeBtnFlg = false;


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public EquipStatSelCL() {

        super(true);

        initialize();
    }


    /**
     * <p>[概 要] 設備状態選択画面の初期設定処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     *
     */
    private void initialize() {

        // 機能ＩＤを設定
        this.setFunctionId(FUNCTION_ID);

        // タイトルを設定
        this.setTitle(FUNCTION_NAME);

        // コンテンツの設定
        this.setContentPane(getJContentPane());

        // フォーカスオーダの設定
        BaseFocusTraversalPolicy policy = new BaseFocusTraversalPolicy();
        policy.addOrderComponent(getDisplayBtn());
        policy.addOrderComponent(getExecuteBtn());
        policy.addOrderComponent(getCloseBtn());
        this.setFocusTraversalPolicy(policy);

        // 位置とサイズを設定(実行時及び本番環境ではコメント解除)
        //IV-V1-2-1 修正行
        //this.setBounds(ClientUtil.getKeepRectangle(FUNCTION_ID, 994, 375));
        this.setBounds(ClientUtil.getKeepRectangle(FUNCTION_ID, 994 + GraphicsUtil.WINDOW_MARGIN_LEFT
             + GraphicsUtil.WINDOW_MARGIN_RIGHT, 375 + GraphicsUtil.WINDOW_MARGIN_TOP + GraphicsUtil.WINDOW_MARGIN_BOTTOM));

    }


    /**
     * <p>[概 要] 設備状態選択画面画面受取パラメータを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newRegIntMeasDispCL 定間隔計測表示画面
     * @param newCp 設備状態選択画面画面受取パラメータ
     */
    public void receiveParentParameter(
            RegIntMeasDispCL newRegIntMeasDispCL, EquipStatSelCP newCp) {

        this.cp = newCp;
        this.regIntMeasDispCL = newRegIntMeasDispCL;

        if (MHH.isDebug()) {
            MHH.debug("設備状態選択画面を起動します。画面引継ぎパラメータ[" + cp.toString() + "]");
        }

        // ビル情報設定
        setBillInfo();

    }


    /**
     * <p>[概 要] ビル情報設定処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     *
     */
    private void setBillInfo() {
        MHH.debug("ビル情報をビル情報パネルに反映します");

        // エリアテキストフィールドにブロック支店名称を設定
        this.textFieldArea.setText(cp.getSitenNm());

        // 県域テキストフィールドに県域支店名称を設定
        this.textFieldEigyo.setText(cp.getEigyoNm());

        // サービスセンタテキストフィールドにサービスセンタ名称を設定
        this.textFieldSc.setText(cp.getScNm());

        // ビルテキストフィールドにビルランク + ビル名称を設定
        this.textFieldBill.setText(StringUtil.ltrim(cp.getBlRank() + cp.getBillNm()));

        // ツールチップテキストを作成
        StringBuffer tooltipText = new StringBuffer();
        tooltipText.append(ClientUtil.TOOL_TIP_HEAD_TEXT);
        tooltipText.append("<font>");
        tooltipText.append("ビル読み仮名　　：");

        if (cp.getBillKnm() != null) {
            tooltipText.append(cp.getBillKnm());
        } else {
            tooltipText.append("－");
        }

        tooltipText.append("<br>ビル資産管理会社：");

        if (cp.getSisnkaiNm() != null) {
            tooltipText.append(cp.getSisnkaiNm());
        }

        tooltipText.append("</font>");
        tooltipText.append(ClientUtil.TOOL_TIP_FOOT_TEXT);

        String tooltiptext = tooltipText.toString();

        // ビルテキストフィールドにツールチップを設定
        this.textFieldBill.setToolTipText(tooltiptext);

    }


    /**
     * <p>[概 要] 画面の初期要求処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     *
     */
    public void displayEquipStatSel() {
        MHH.debug("初期情報を取得します");

        // 初期情報取得
        // イベント処理を非同期で行うスレッド
        InitInfoGetEventThread getThrd = new InitInfoGetEventThread(this);
        getThrd.start();

    }


    /**
     * <p>[概 要] コンテントペインを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return コンテントペイン
     */
    private BasePanel getJContentPane() {

        if (jContentPane == null) {
            jContentPane = new BasePanel();
            jContentPane.setLayout(null);
            jContentPane.setOpaque(true);

            jContentPane.add(getPanelBillDisp(), null);
            jContentPane.add(getCloseBtn(), null);
            jContentPane.add(getDisplayBtn(), null);
            //IV-V1-2-1 追加行
            jContentPane.add(getTableHeader(), null);
            jContentPane.add(getTable(this), null);
            jContentPane.add(getExecuteBtn(), null);
        }
        return jContentPane;
    }


    /**
     * <p>[概 要] ビルパネルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビルパネル
     */
    private BasePanel getPanelBillDisp() {

        if (panelBillDisp == null) {
            panelBillDisp = new BasePanel();
            panelBillDisp.setBounds(16, 20, 824, 53);
            panelBillDisp.setBorder(new BaseTitledBorder("ビル"));
            panelBillDisp.setLayout(null);

            labelArea = new BaseLabel();
            labelArea.setLocation(13, 15);
            labelArea.setSize(56, 25);
            panelBillDisp.add(labelArea, null);
            labelArea.setText("エリア：");

            panelBillDisp.add(getTextFieldArea(), null);

            labelEigyo = new BaseLabel();
            labelEigyo.setLocation(170, 15);
            labelEigyo.setSize(46, 25);
            panelBillDisp.add(labelEigyo, null);
            labelEigyo.setText("県域：");

            panelBillDisp.add(getTextFieldEigyo(), null);

            labelSc = new BaseLabel();
            labelSc.setLocation(317, 15);
            labelSc.setSize(109, 25);
            panelBillDisp.add(labelSc, null);
            labelSc.setText("サービスセンタ：");

            panelBillDisp.add(getTextFieldSc(), null);

            labelBill = new BaseLabel();
            labelBill.setLocation(581, 15);
            labelBill.setSize(46, 25);
            panelBillDisp.add(labelBill, null);
            labelBill.setText("ビル：");

            panelBillDisp.add(getTextFieldBill(), null);

            panelBillDisp.setVisible(true);
        }
        return panelBillDisp;
    }


    /**
     * <p>[概 要] エリアテキストフィールドを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return エリアテキストフィールド
     */
    private BaseTextField getTextFieldArea() {
        if (textFieldArea == null) {
            textFieldArea = new BaseTextField();
            textFieldArea.setSize(80, 25);
            textFieldArea.setLocation(70, 16);
            textFieldArea.setLimitLen(10, false);
            textFieldArea.setEditable(false);
        }
        return textFieldArea;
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
            textFieldEigyo.setSize(80, 25);
            textFieldEigyo.setLocation(215, 16);
            textFieldEigyo.setLimitLen(20, false);
            textFieldEigyo.setEditable(false);
        }
        return textFieldEigyo;
    }


    /**
     * <p>[概 要] サービスセンタテキストフィールドを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return サービスセンタテキストフィールド
     */
    private BaseTextField getTextFieldSc() {
        if (textFieldSc == null) {
            textFieldSc = new BaseTextField();
            textFieldSc.setLocation(421, 16);
            textFieldSc.setSize(142, 25);
            textFieldSc.setLimitLen(40, false);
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
            textFieldBill.setSize(180, 25);
            textFieldBill.setLocation(626, 16);
            textFieldBill.setLimitLen(100, false);
            textFieldBill.setEditable(false);
        }
        return textFieldBill;
    }


    /**
     * <p>[概 要] 閉じるボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 閉じるボタン
     */
    private BaseButton getCloseBtn() {
        if (closeBtn == null) {
            closeBtn = new BaseButton("閉じる");
            closeBtn.setLocation(872, 305);
            closeBtn.setSize(100, 25);
            closeBtn.addActionListener(new CloseButtonActionAdapter(this));
        }
        return closeBtn;
    }


    /**
     * <p>[概 要] 再表示ボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 再表示ボタン
     */
    private BaseButton getDisplayBtn() {
        if (displayBtn == null) {
            displayBtn = new BaseButton("再表示");
            displayBtn.setLocation(872, 28);
            displayBtn.setSize(100, 25);
            displayBtn.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {
                    displayBtnActnPerformed(e);
                }
            });
        }
        return displayBtn;
    }


    /**
     * <p>[概 要] 実行ボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 実行ボタン
     */
    private BaseButton getExecuteBtn() {
        if (executeBtn == null) {
            executeBtn = new BaseButton("実行");
            executeBtn.setLocation(19, 305);
            executeBtn.setSize(100, 25);
            executeBtn.setEnabled(false);
            executeBtnFlg = executeBtn.isEnabled();
            executeBtn.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {
                    executeBtnActnPerformed(e);
                }
            });
        }
        return executeBtn;
    }


    /**
     * <p>[概 要] 実行ボタンのアクションイベントです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param e アクションイベント
     */
    private void executeBtnActnPerformed(ActionEvent e) {

        MHH.debug("設備状態比較画面起動");

        // 引継パラメータ作成
        EquipStatCompareCP nextFrameCP = getEquipStatCompareCP();

        // 設備状態比較画面起動
        EquipStatCompareCL frame = new EquipStatCompareCL();
        frame.receiveParentParameter(nextFrameCP);
        frame.setVisible(true);
        frame.displayEquipStatCompare();

    }


    /**
     * <p>[概 要] 再表示ボタンのアクションイベントです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param e アクションイベント
     */
    private void displayBtnActnPerformed(ActionEvent e) {

        // 初期情報取得（再表示）
        displayEquipStatSel();
    }

    //IV-V1-2-1 追加開始
    /**
     * <p>[概 要] 設備状態テーブルヘッダを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 設備状態テーブル
     */
    private BaseTable getTableHeader() {
        if (tableHeader == null) {
            BaseTableDataModel model = new BaseTableDataModel();
            int[] columnWidth = {30, 30, 40, 110, 492, 250};
            tableHeader = new BaseTable(model,columnWidth);
            tableHeader.setRowHeight(25);
            tableHeader.setBounds(19, 86, 952, 25);
            tableHeader.setBackground((Color)BaseColorConstants.BACK_TABLE_COLUMN);
            tableHeader.setColumnHeader(createColumnHeader());

        }
        return tableHeader;
    }
    //IV-V1-2-1 追加終了

    /**
     * <p>[概 要] 設備状態テーブルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 設備状態テーブル
     */
    private BaseTable getTable(EquipStatSelCL equipStatSel) {
        if (table == null) {
        	//IV-V1-2-1 修正開始
        	//table = new BaseTable();
            BaseTableDataModel model = new BaseTableDataModel();
            int[] columnWidth = {30, 30, 40, 110, 492, 250};
            table = new BaseTable(model,columnWidth);
            //IV-V1-2-1 修正終了
            //IV-V1-2-1 削除開始
            // スクロールバーは表示しない
            //table.setHorizSBDisplay(JCTableEnum.SBDISPLAY_NEVER);
            //table.setVertSBDisplay(JCTableEnum.SBDISPLAY_NEVER);
            // 行選択無し
            //table.setSelectionPolicy(JCTableEnum.SELECT_NONE);
            //IV-V1-2-1 削除終了

            //IV-V1-2-1 修正開始
            //table.setPixelHeight(JCTableEnum.ALL, 20);
            table.setRowHeight(20);
            table.setBounds(19, 111, 952, 80);
            
            // テーブルヘッダー設定
            //table.setColumnHeader(createColumnHeader(),
            //                    new int[] {30, 30, 40, 110, 492, 250});
            //table.setColumnHeader(createColumnHeader());
            //IV-V1-2-1 修正終了
            
            // セル情報を設定
            //IV-V1-2-1 削除開始
            //table.getCellAreaHandler()
            //                .setTableCellInfo(new BaseTableCellInfo());
            //IV-V1-2-1 削除終了
                            

            table.setVisible(true);

            //IV-V1-2-1 追加開始
            table.addMouseListener(new MouseAdapter() {
                public void mouseReleased(MouseEvent event) {

                    if(event.getButton() == MouseEvent.BUTTON1) {
                        equipStatSel.mouseLeftClickActnPerformed(event, equipStatSel);
                    }
                }
            });
            //EquipStatSelTableMouseListener mouseListener = new EquipStatSelTableMouseListener();
            //table.addMouseListener(mouseListener);
            //IV-V1-2-1 追加終了
        }
        return table;
    }


    /**
     * <p>[概 要] 列ヘッダを生成し返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 列ヘッダ
     */
    public static BaseTableRow createColumnHeader() {

        BaseTableRow columnHeader = new BaseTableRow(COLUMN_LENGTH);

        columnHeader.setValueAt("選択", 0);
        columnHeader.setValueAt("保護", 1);
        columnHeader.setValueAt("種別", 2);
        columnHeader.setValueAt("記録日時", 3);
        columnHeader.setValueAt("一時記録者所属", 4);
        columnHeader.setValueAt("一時記録者氏名", 5);

        columnHeader.setHeight(25);
        columnHeader.setCellStyleAt(createColumnHeaderCellStyle(), 0);
        columnHeader.setCellStyleAt(createColumnHeaderCellStyle(), 1);
        columnHeader.setCellStyleAt(createColumnHeaderCellStyle(), 2);
        columnHeader.setCellStyleAt(createColumnHeaderCellStyle(), 3);
        columnHeader.setCellStyleAt(createColumnHeaderCellStyle(), 4);
        columnHeader.setCellStyleAt(createColumnHeaderCellStyle(), 5);
        return columnHeader;
    }


    /**
     * <p>[概 要] 列ヘッダのセルのセルスタイルを作成し返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return セルスタイル
     */
    private static BaseCellStyle createColumnHeaderCellStyle() {

        BaseCellStyle cellStyle = new BaseCellStyle();
        //IV-V1-2-1 修正開始
        //cellStyle.setHorizontalAlignment(BaseLabel.CENTER);
        //cellStyle.setVerticalAlignment(BaseLabel.CENTER);
        cellStyle.setHorizontalAlignment(SwingConstants.CENTER);
        cellStyle.setVerticalAlignment(SwingConstants.CENTER);
        //IV-V1-2-1 修正終了
        cellStyle.setEditable(false);
        //IV-V1-2-1 修正開始
        //cellStyle.setCellBorder(new JCCellBorder(JCTableEnum.BORDER_OUT));
        MyBevelBorder cellBorder = null;
        cellBorder = new MyBevelBorder(BevelBorder.RAISED, true, true, true, true);
        cellStyle.setBorder(cellBorder);
        //IV-V1-2-1 修正終了

        return cellStyle;
    }


    /**
     * <p>[概 要] 画面引継ぎパラメータを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 画面引継ぎパラメータ
     */
    public EquipStatSelCP getCp() {

        return cp;
    }


    /**
     * <p>[概 要] 画面の情報をクリアします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    void clearFrameData() {

        // 実行ボタンを非活性に設定
        this.executeBtn.setEnabled(false);
        executeBtnFlg = executeBtn.isEnabled();

        // テーブルの選択状態を削除
        this.table.clearSelection();

        // テーブルのデータをすべて削除
        this.table.removeAllData();

    }


    /**
     * <p>[概 要] 初期情報取得結果電文をスプレッドシートに反映します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param initInfo 初期情報取得結果電文
     */
    void setInitInfo(InitInfoGetRsltMsgBO initInfo) {

        MHH.debug("初期情報取得結果電文をスプレッドシートに反映します");
        initInfoGetRsltMsg = initInfo;
        table.removeAllData();

        executeBtn.setEnabled(false);
        executeBtnFlg = executeBtn.isEnabled();
        setubiStateCount = initInfo.getSetubiStateCount();
        if (MHH.isDebug()) {
            MHH.debug("初期情報取得結果電文件数[" + setubiStateCount + "]");
            MHH.debug("初期情報取得結果[" + initInfo.toString() + "]");
        }

        for (int row = 0; row < setubiStateCount; row++) {

            int column = 0;
            BaseTableRow tableRow = new BaseTableRow(COLUMN_LENGTH);

            // 選択セルに選択チェックボックスを設定
            //IV-V1-2-1 修正開始
            //tableRow.setValueAt(getPanelSelection(), column);
            BaseCheckBox equipChkBox = new BaseCheckBox();
            equipChkBox.setOpaque(false);
            tableRow.setValueAt(equipChkBox, column);
            //IV-V1-2-1 修正終了
            tableRow.setCellStyleAt(createCellStyle(row, column), column);
            column++;

            // 保護セルに保護トグルボタンを設定
            //IV-V1-2-1 修正開始
            //tableRow.setValueAt(getPanelHogo(initInfo.getSetubiStateHogoKbn()[row]), column);
            //BaseCheckBox hoGoChkBox = new BaseCheckBox();
            BaseToggleButton hoGoToggleButton = new BaseToggleButton();
            hoGoToggleButton.setOpaque(false);
            tableRow.setValueAt(hoGoToggleButton, column);
            //IV-V1-2-1 修正終了
            tableRow.setCellStyleAt(createCellStyle(row, column), column);
            column++;

            // 種別セルにスナップ種別名称を設定
            tableRow.setValueAt(initInfo.getSetubiStateSnapSbtNm()[row], column);
            tableRow.setCellStyleAt(createCellStyle(row, column), column);
            column++;

            // 記録日時セルに記録日時を設定
            String kirokuMdt = initInfo.getSetubiStateKirokuMdt()[row];
            tableRow.setValueAt(formatDate(kirokuMdt), column);
            tableRow.setCellStyleAt(createCellStyle(row, column), column);
            column++;

            // 一時記録者所属に組織アカウント名称を設定
            tableRow.setValueAt(initInfo.getSetubiStateStrNm()[row], column);
            tableRow.setCellStyleAt(createCellStyle(row, column), column);
            column++;

            // 一時記録者氏名にユーザ名称を設定
            tableRow.setValueAt(initInfo.getSetubiStateUserNm()[row], column);
            tableRow.setCellStyleAt(createCellStyle(row, column), column);

            // テーブルに行を追加
            table.addTableRowGroup(tableRow);
            //IV-V1-2-1 追加開始
            table.getColumnModel().getColumn(0).setCellRenderer(new BaseTableCheckBoxRenderer());
            table.getColumnModel().getColumn(0).setCellEditor(new DefaultCellEditor(new JCheckBox()));
            //table.getColumnModel().getColumn(1).setCellRenderer(new BaseTableCheckBoxRenderer());
            table.getColumnModel().getColumn(1).setCellRenderer(new BaseTableToggleButtonRenderer());
            //table.getColumnModel().getColumn(1).setCellEditor(new DefaultCellEditor(new JCheckBox()));
            //IV-V1-2-1 追加終了

        }

        initFlg = false;

    }


    /**
     * <p>[概 要] 指定されたセルのセルスタイルを作成し返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param row 行
     * @param column 列
     * @return セルスタイル
     */
    private static BaseCellStyle createCellStyle(int row, int column) {

        BaseCellStyle style = new BaseCellStyle();
        if (column == 0 || column == 1) {
        	//IV-V1-2-1 修正行
        	//style.setVerticalAlignment(BaseLabel.CENTER);
            style.setVerticalAlignment(SwingConstants.CENTER);
        } else {
        	//IV-V1-2-1 削除行
        	//style.setVerticalAlignment(BaseLabel.LEFT);
        }
        //IV-V1-2-1 追加開始
        MyBevelBorder cellBorder = new MyBevelBorder(BevelBorder.LOWERED,true,true,true,true);
        style.setBorder(cellBorder);
        //IV-V1-2-1 追加終了

        style.setEditable(false);
        return style;
    }


    /**
     * <p>[概 要] 選択パネルを返します。</p>
     * <p>[詳 細] 選択セルに設定する選択チェックボックスのパネルを返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 選択パネル
     */
    private BasePanel getPanelSelection() {
        // 選択パネルを作成
        //IV-V1-2-1 削除開始
        //BasePanel panelSelection = new BasePanel();
        //panelSelection.setLayout(null);
        //panelSelection.setOpaque(false);
        //EquipStatSelCellLayout layout = new EquipStatSelCellLayout();
        //layout.setHorizontalAlignment(SwingConstants.CENTER);
        //layout.setVerticalAlignment(SwingConstants.CENTER);
        //panelSelection.setLayout(layout);
        //IV-V1-2-1 削除終了

        // 選択チェックボックスを作成
        // BaseCheckBox chkBox = new BaseCheckBox();
        // 選択チェックボックスのアクションを設定
        //chkBox.addActionListener(new ActionListener() {
        //    public void actionPerformed(ActionEvent e) {
        //        chkBoxActnPerformed(e);
        //    }
        //});
        // 選択チェックボックスのサイズを設定
        //chkBox.setSize(20, 20);
        // 選択チェックボックスを非選択状態に設定
        //chkBox.setSelected(false);
        // 選択チェックボックスを透明化に設定
        //chkBox.setOpaque(false);
        // 選択チェックボックスをパネルに設定
        //IV-V1-2-1 削除行
        //panelSelection.add(chkBox);
        //IV-V1-2-1 修正行
        //return panelSelection;
        return null;
    }

    // IV-V1-2-1 削除開始
    /**
     * <p>[概 要] 保護パネルを返します。</p>
     * <p>[詳 細] 保護セルに設定する保護トグルボタンのパネルを返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param hogoStat 保護状態
     * @return 保護トグルボタン
     */
    private BasePanel getPanelHogo(int hogoStat) {

        // 選択パネルを作成
        //IV-V1-2-1 削除開始
        //BasePanel panelHogo = new BasePanel();
        //panelHogo.setLayout(null);
        //panelHogo.setOpaque(false);
        //EquipStatSelCellLayout layout = new EquipStatSelCellLayout();
        //layout.setHorizontalAlignment(SwingConstants.CENTER);
        //layout.setVerticalAlignment(SwingConstants.CENTER);
        //panelHogo.setLayout(layout);
        //IV-V1-2-1 削除終了

        // 保護トグルボタンを作成
        //BaseToggleButton toggleBtn = new BaseToggleButton();
        // 保護トグルボタンのアクションを設定
        //toggleBtn.addActionListener(new ActionListener() {
        //    public void actionPerformed(ActionEvent e) {
        //        toggleButtonActnPerformed(e);
        //    }
        //});
        // 保護トグルボタンのサイズを設定
        //toggleBtn.setSize(10, 10);
        // 保護トグルボタンを透明化に設定
        //toggleBtn.setOpaque(false);
        //if (hogoStat == DelTaishoFlgConstants.FLAG_OFF) {
            // 削除対象外の場合、保護トグルボタンを選択状態に設定
        //    toggleBtn.setSelected(true);
        //} else {
            // 削除対象の場合、保護トグルボタンを非選択状態に設定
        //    toggleBtn.setSelected(false);
        //}
        // 保護トグルボタンをパネルに設定
        //IV-V1-2-1 削除行
        //panelHogo.add(toggleBtn);

        //IV-V1-2-1 修正開始
        //return panelHogo;
        return null;
        //IV-V1-2-1 修正終了
    }
    // IV-V1-2-1 削除終了


    /**
     * <p>[概 要] 選択チェックボックスのアクションイベントです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param e アクションイベント
     */
    //IV-V1-2-1 削除開始
//    private void chkBoxActnPerformed(ActionEvent e) {
//        //BaseCheckBox selected = (BaseCheckBox) e.getSource();   // 選択されたチェックボックス
//        //int count = 0;
//
//        //for (int row = 0; row < setubiStateCount; row++) {
//
//            // 選択チェックボックスのパネルを取得
//            //BasePanel panel = (BasePanel) table.getTableRowGroup(row).getTableRow(0).getValueAt(0);
//
//            //if (panel != null && 1 == panel.getComponentCount()) {
//
//                // パネルからチェックボックスを取得
//                //BaseCheckBox chkBox = (BaseCheckBox) panel.getComponent(0);
//
//                //if (chkBox.isSelected()) {
//                    // 選択状態のチェックボックスの数をカウントする
//                    //count++;
//                //}
//            //}
//        //}
//
//        //if (count < 2) {
//            // 選択箇所が2箇所未満の場合、実行ボタンを非活性に設定する
//            //executeBtn.setEnabled(false);
//        //} else if (count == 2) {
//            // 選択箇所が2箇所の場合、実行ボタンを活性に設定する
//            //executeBtn.setEnabled(true);
//        //} else {
//            // 上記以外の場合、ダイアログ表示
//            //BaseDialog dialog = BaseDialog.createDialog(this,
//            //                FUNCTION_NAME, (String) null,
//            //                DialogConstants.BUTTON_KIND_OK,
//            //                DialogConstants.MESSAGE_KIND_WARNING,
//            //                MESSAGE_ID_SELECT);
//            // ダイアログを表示
//            //dialog.showDialog();
//            // 選択されたチェックボックスを非選択状態に戻す
//            //selected.setSelected(false);
//        //}
//
//        //executeBtnFlg = executeBtn.isEnabled();
//    }
    //IV-V1-2-1 削除終了
    
    // IV-V1-2-1 削除開始
    /**
     * <p>[概 要] 保護トグルボタンのアクションイベントです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param e アクションイベント
     */
    private void toggleButtonActnPerformed(ActionEvent e) {
        MHH.debug("削除対象フラグ更新処理を実行します");

        //BaseToggleButton selected = (BaseToggleButton) e.getSource();   // 押下されたトグルボタン

        //for (int row = 0; row < setubiStateCount; row++) {

            // 保護トグルボタンのパネルを取得
            //BasePanel panel = (BasePanel) table.getTableRowGroup(row).getTableRow(0).getValueAt(1);

            //if (panel != null && 1 == panel.getComponentCount()) {

                // パネルからトグルボタンを取得
            //    BaseToggleButton toggleBtn = (BaseToggleButton) panel.getComponent(0);

            //    if (toggleBtn == selected) {
                    // 押下された保護トグルボタンの行インデックスを設定
            //        selectedIdxHogo = row;
            //        break;
            //    }
            //}
        //}

        // 押下された保護トグルボタンの選択状態により保護区分を設定
        //if (selected.isSelected()) {
            // 選択状態の場合、削除対象外(0)を設定
        //    hogoKbn = DelTaishoFlgConstants.FLAG_OFF;
        //} else {
            // 非選択状態の場合、削除対象(1)を設定
        //    hogoKbn = DelTaishoFlgConstants.FLAG_ON;
        //}

        // 削除対象フラグ更新処理
        // イベント処理を非同期で行うスレッド
        //DelTaishoFlgUpdEventThread updThrd = new DelTaishoFlgUpdEventThread(this);
        //updThrd.start();

    }
    // IV-V1-2-1 削除終了


    /**
     * <p>[概 要] 押下された保護トグルボタンの行インデックスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 行インデックス
     */
    public int getSelectedIdxHogo() {

        return selectedIdxHogo;
    }


    /**
     * <p>[概 要] 保護区分を返します。</p>
     * <p>[詳 細] 押下された保護トグルボタンの選択状態により設定された
     *            保護区分を返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 行インデックス
     */
    public int getHogoKbn() {

        return hogoKbn;
    }


    /**
     * <p>[概 要] 初期情報取得結果を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 初期情報取得結果
     */
    public InitInfoGetRsltMsgBO getInitInfoGetRsltMsg() {

        return initInfoGetRsltMsg;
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
     * <p>[概 要] 設備状態比較画面引継パラメータを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 設備状態比較画面引継パラメータ
     */
    public EquipStatCompareCP getEquipStatCompareCP() {

        EquipStatCompareCP reqCp = new EquipStatCompareCP();

        // ブロック支店ＣＤを設定
        reqCp.setSitenCd(cp.getSitenCd());

        // ブロック支店名称を設定
        reqCp.setSitenNm(cp.getSitenNm());

        // 東西ＯＰＣ識別ＣＤを設定
        reqCp.setOpcSbtCd(cp.getOpcSbtCd());

        // 県域支店ＣＤを設定
        reqCp.setEigyoCd(cp.getEigyoCd());

        // 県域支店名称を設定
        reqCp.setEigyoNm(cp.getEigyoNm());

        // サービスセンタＣＤを設定
        reqCp.setScCd(cp.getScCd());

        // サービスセンタ名称を設定
        reqCp.setScNm(cp.getScNm());

        // ビルＩＤを設定
        reqCp.setBillId(cp.getBillId());

        // ビルランクを設定
        reqCp.setBlRank(cp.getBlRank());

        // ビル名称を設定
        reqCp.setBillNm(cp.getBillNm());

        // ビル読み仮名を設定
        reqCp.setBillKnm(cp.getBillKnm());

        // 資産管理会社ＣＤを設定
        reqCp.setSisnkaiCd(cp.getSisnkaiCd());

        // 資産管理会社名称を設定
        reqCp.setSisnkaiNm(cp.getSisnkaiNm());


        int selectedIdx1 = 0;
        int selectedIdx2 = 0;
        int count = 0;

        // 選択チェックボックスがチェックされている２行を取得
        for (int row = 0; row < setubiStateCount; row++) {

            //IV-V1-2-1 削除開始
            // 選択チェックボックスのパネルを取得
            //BasePanel panel = (BasePanel) table.getTableRowGroup(row).getTableRow(0).getValueAt(0);

            //if (panel != null && 1 == panel.getComponentCount()) {

                // パネルからチェックボックスを取得
                //BaseCheckBox chkBox = (BaseCheckBox) panel.getComponent(0);
                //IV-V1-2-1 削除終了
                //IV-V1-2-1 修正開始
                //if (chkBox.isSelected()) {
            BaseTableDataModel tableDataModel = null;
            tableDataModel = (BaseTableDataModel)getTable(this).getModel();
            IBaseTableRow tableRow = tableDataModel.getTableRow(row);
            IBaseTableRowGroup tableRowGroup = tableRow.getTableRowGroup();
            BaseCheckBox checkBox = (BaseCheckBox) tableRowGroup.getTableRow(0).getValueAt(0);
            if(checkBox.isSelected()) {
                // 選択状態のチェックボックスの行インデックスを取得
                if (count == 0) {
                    selectedIdx1 = row;
                } else {
                    selectedIdx2 = row;
                    break;
                }
                count++;
                //}
            }
            //IV-V1-2-1 修正終了
        }

        // チェックされた２行の記録日時を取得
        String kirokuMdt1 = initInfoGetRsltMsg.getSetubiStateKirokuMdt()[selectedIdx1];
        String kirokuMdt2 = initInfoGetRsltMsg.getSetubiStateKirokuMdt()[selectedIdx2];
        int tmpIdx = 0;
        // 記録日時を比較
        if (kirokuMdt1.compareTo(kirokuMdt2) == 0) {
            // 記録日時が同じ場合

            // スナップ種別を取得
            String snapSbt1 = initInfoGetRsltMsg.getSetubiStateSnapSbt()[selectedIdx1];
            String snapSbt2 = initInfoGetRsltMsg.getSetubiStateSnapSbt()[selectedIdx2];
            if (!snapSbt1.equals(snapSbt2)) {
                // スナップ種別が異なる場合

                if (snapSbt1.equals(SnapSbtConstants.POWER_FAIL)) {
                    // １行目のスナップ種別が「停電」の場合
                    // インデックスを入替える
                    // （「一時」の情報を設備状態１に設定するため）
                    tmpIdx = selectedIdx1;
                    selectedIdx1 = selectedIdx2;
                    selectedIdx2 = tmpIdx;
                }
            }

        } else if (kirokuMdt1.compareTo(kirokuMdt2) > 0) {
            // １行目の記録日時が２行目の記録日時より大きい場合
            // インデックスを入替える
            // （記録日時が早い方の情報を設備状態１に設定するため）
            tmpIdx = selectedIdx1;
            selectedIdx1 = selectedIdx2;
            selectedIdx2 = tmpIdx;
        }

        // 設備状態１・スナップグループ管理ＩＤ１を設定
        reqCp.setSnapGId1(initInfoGetRsltMsg.getSetubiStateSnapGId()[selectedIdx1]);

        // 設備状態１・スナップ種別１を設定
        reqCp.setSnapSbt1(initInfoGetRsltMsg.getSetubiStateSnapSbt()[selectedIdx1]);

        // 設備状態１・記録日時１を設定
        reqCp.setKirokuMdt1(initInfoGetRsltMsg.getSetubiStateKirokuMdt()[selectedIdx1].substring(0, 12));

        // 設備状態２・スナップグループ管理ＩＤ２を設定
        reqCp.setSnapGId2(initInfoGetRsltMsg.getSetubiStateSnapGId()[selectedIdx2]);

        // 設備状態２・スナップ種別２を設定
        reqCp.setSnapSbt2(initInfoGetRsltMsg.getSetubiStateSnapSbt()[selectedIdx2]);

        // 設備状態２・記録日時２を設定
        reqCp.setKirokuMdt2(initInfoGetRsltMsg.getSetubiStateKirokuMdt()[selectedIdx2].substring(0, 12));

        return reqCp;
    }


    /**
     * <p>[概 要] 保護トグルボタンを押下前の状態に設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public void setSelectedToggleBtn() {

        // 設定対象の保護トグルボタンのパネルを取得
        //BasePanel panel = (BasePanel) table.getTableRowGroup(selectedIdxHogo).getTableRow(0).getValueAt(1);

        //if (panel != null && 1 == panel.getComponentCount()) {

            // パネルからトグルボタンを取得
            //BaseToggleButton toggleBtn = (BaseToggleButton) panel.getComponent(0);

            // 押下状態を元に戻します
            //toggleBtn.setSelected(!(toggleBtn.isSelected()));
        //}
    }


    /**
     * <p>[概 要] 画面の活性化を制御します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param enabled 活性化フラグ
     */
    private void setEnabledFrameComponents(boolean enabled) {

        this.closeBtn.setEnabled(enabled);
        this.displayBtn.setEnabled(enabled);
        if (enabled) {
            this.executeBtn.setEnabled(executeBtnFlg);
        } else {
            this.executeBtn.setEnabled(enabled);
        }
        executeBtnFlg = executeBtn.isEnabled();
        this.table.setEnabled(enabled);

        // 選択チェックボックス、保護トグルボタン
        for (int row = 0; row < setubiStateCount; row++) {
            // IV-V1-2-1 削除行
            //IBaseTableRow tableRow = table.getTableRowGroup(row).getTableRow(0);
            //IV-V1-2-1 削除開始
            // 選択チェックボックスのパネルを取得
            //BasePanel panel = (BasePanel) tableRow.getValueAt(0);

            //if (panel != null && 1 == panel.getComponentCount()) {

                // パネルからチェックボックスを取得
                //BaseCheckBox chkBox = (BaseCheckBox) panel.getComponent(0);
                //chkBox.setEnabled(enabled);
            //}

            // 保護トグルボタンのパネルを取得
            //BasePanel panel = (BasePanel) tableRow.getValueAt(1);

            //if (panel != null && 1 == panel.getComponentCount()) {

                // パネルからトグルボタンを取得
                //BaseToggleButton toggleBtn = (BaseToggleButton) panel.getComponent(0);
                //toggleBtn.setEnabled(enabled);
            //}
            //IV-V1-2-1 削除終了
        }

    }


    /**
     * <p>[概 要] ダイアログのボタン押下結果を受けます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newAnswer ダイアログの結果です
     */
    public void receiveDialogAnswer(int newAnswer) {

        if (this.getInitFlg()) {
            // 初期処理の場合、画面を閉じる
            this.closeActionPerformed();
        }
    }


    /**
     * <p>[概 要] 画面終了時に呼ばれます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public void closeActionPerformed() {

        regIntMeasDispCL.receiveCancel(this);
        this.dispose();
    }


    /**
     * <p>[概 要] 指定された日時を"YYYY/MM/DD HH:MI"の形式で返します。</p>
     * <p>[詳 細] 月、日、時はゼロサプレスして半角空白に置換します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param date 日付書式"YYYYMMDDHHMISS"の文字列
     * @return フォーマットした日時
     */
    private String formatDate(String date) {

        if (date == null || date.length() < 14) {
            return "";
        }

        // 月、日、時はゼロサプレス
        String year = date.substring(0, 4);
        String month = date.substring(4, 5).equals("0")
                        ? SPACE_HAN + date.substring(5, 6) : date.substring(4, 6);
        String day = date.substring(6, 7).equals("0")
                        ? SPACE_HAN + date.substring(7, 8) : date.substring(6, 8);
        String hour = date.substring(8, 9).equals("0")
                        ? SPACE_HAN + date.substring(9, 10) : date.substring(8, 10);
        String minute = date.substring(10, 12);

        return year + "/" + month + "/" + day + SPACE_HAN + hour + ":" + minute;
    }

    //IV-V1-2-1 追加開始
    /**
     * <p>[概 要] 選択チェックボックスのチェック数を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public int checkSelectedCount() {

        int count = 0;
        for (int i = 0; i < table.getRowCount(); i++) {
            BaseTableDataModel tableDataModel = null;
            tableDataModel = (BaseTableDataModel)getTable(this).getModel();
            IBaseTableRow row = tableDataModel.getTableRow(i);
            IBaseTableRowGroup group = row.getTableRowGroup();
            BaseCheckBox checkBox = (BaseCheckBox) group.getTableRow(0).getValueAt(0);
            Boolean checked = checkBox.isSelected();
            if (checked != null && checked) {
                count++;
            }
        }
        return count;
    }
    
    /**
     * <p>[概 要] ダイアログメッセージを表示します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public void createMsg() {
        BaseDialog dialog = BaseDialog.createDialog(this,
          FUNCTION_NAME, (String) null,
          DialogConstants.BUTTON_KIND_OK,
          DialogConstants.MESSAGE_KIND_WARNING,
          MESSAGE_ID_SELECT);
        // ダイアログを表示
        dialog.showDialog();
    }
    

        /**
         * <p>[概 要] コンポーネント上でマウスがクリックされると呼び出されます。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * 
         */
        public void mouseLeftClickActnPerformed(MouseEvent event, EquipStatSelCL equipStatSel) {

            Point cp = event.getPoint();

            BaseTable table = (BaseTable) equipStatSel.getTable(equipStatSel);

            int cpRow = getTable(equipStatSel).rowAtPoint(cp);
            int cpColumn = getTable(equipStatSel).columnAtPoint(cp);

                if (cpRow >= 0 && cpRow < table.getRowCount() && cpColumn >= 0
                        && cpColumn < table.getColumnCount()) {
                    if (cpColumn == 0) {
                        Object value = table.getValueAt(cpRow, cpColumn);
                        if (value instanceof JCheckBox) {
                            JCheckBox checkBox = (JCheckBox) value;
                            
                            
                            //チェックボックスが活性化された場合だけチェック処理を行う
                            if(checkBox.isEnabled()) {
                                int selectedCount = checkSelectedCount();
                                if(checkBox.isSelected() || selectedCount <= 1) {
                                  checkBox.setSelected(!checkBox.isSelected());
                                  if((selectedCount + 1) == 2 && checkBox.isSelected()) {
                                    executeBtnFlg = true;
                                    setEnabledFrameComponents(true);
                                  } else {
                                    executeBtnFlg = false;
                                    setEnabledFrameComponents(true);
                                  }
                                }else {
                                    createMsg();
                                }
                            }
                            
                            BaseTableDataModel tableDataModel =
                                    (BaseTableDataModel) table.getModel();
                            // IV-V1-2-1 削除行
                            //Object value2 = tableDataModel.getValueAt(cpRow, cpColumn);
                            if (cpRow < tableDataModel.getRowCount()) {
                                ((BaseTableDataModel) table.getModel())
                                        .fireTableCellUpdated(cpRow, cpColumn);
                                table.setValueAt(checkBox, cpRow, cpColumn);
                            }
                        }
                    } else if (cpColumn == 1) {
                        Object value = table.getValueAt(cpRow, cpColumn);
                        if (value instanceof JToggleButton) {
                            BaseToggleButton toggleButton = (BaseToggleButton) value;
                            toggleButton.setSelected(!toggleButton.isSelected());
                            equipStatSel.selectedIdxHogo = cpRow;
                            // 押下された保護トグルボタンの選択状態により保護区分を設定
                            if (toggleButton.isSelected()) {
                            // 選択状態の場合、削除対象外(0)を設定
                                equipStatSel.hogoKbn = DelTaishoFlgConstants.FLAG_OFF;
                            } else {
                                // 非選択状態の場合、削除対象(1)を設定
                                equipStatSel.hogoKbn = DelTaishoFlgConstants.FLAG_ON;
                            }
                            // 削除対象フラグ更新処理
                            // イベント処理を非同期で行うスレッド
                            DelTaishoFlgUpdEventThread updThrd = new DelTaishoFlgUpdEventThread(equipStatSel);
                            updThrd.start();
                            //}
                            int selectCount = 0;
                            for (int row = 0; row < setubiStateCount; row++) {
                                BaseToggleButton toggleButtons = (BaseToggleButton) table.getValueAt(row, 1);
                                if(toggleButtons.isSelected()){
                                    selectCount++;
                                }
                            }
                            if (selectCount == 4) {
                                toggleButton.setSelected(!toggleButton.isSelected());
                            }
                          
                            BaseTableDataModel tableDataModel =
                                    (BaseTableDataModel) table.getModel();
                            // IV-V1-2-1 削除行
                            //Object value2 = tableDataModel.getValueAt(cpRow, cpColumn);
                            if (cpRow < tableDataModel.getRowCount()) {
                                ((BaseTableDataModel) table.getModel())
                                        .fireTableCellUpdated(cpRow, cpColumn);
                                table.setValueAt(toggleButton, cpRow, cpColumn);
                            }
                        }
                    }
                }
        }
}


/*
 * $Log: EquipStatSelCL.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */