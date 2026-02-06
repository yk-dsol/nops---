package jp.co.ntt_f.ops.client.operation.equipinfoget.regintmeasdisp.equipstatsel;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.SwingConstants;
import com.klg.jclass.table.JCCellBorder;
import com.klg.jclass.table.JCTableEnum;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.base.util.misc.StringUtil;
import jp.co.ntt_f.ops.client.base.gui.adapter.CloseButtonActionAdapter;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseCellStyle;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseDialog;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseFocusTraversalPolicy;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseLabel;
import jp.co.ntt_f.ops.client.base.gui.widgets.BasePanel;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseTableCellInfo;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseTableRow;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseTextField;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseTitledBorder;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseButton;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseTable;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseCheckBox;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseToggleButton;
import jp.co.ntt_f.ops.client.base.gui.widgets.IBaseTableRow;
import jp.co.ntt_f.ops.client.base.util.ClientUtil;
import jp.co.ntt_f.ops.client.common.constants.DialogConstants;
import jp.co.ntt_f.ops.client.operation.base.AbstractOperationFrame;
import jp.co.ntt_f.ops.client.operation.equipinfoget.regintmeasdisp.equipstatcompare.EquipStatCompareCL;
import jp.co.ntt_f.ops.client.operation.equipinfoget.regintmeasdisp.equipstatcompare.EquipStatCompareCP;
import jp.co.ntt_f.ops.client.operation.equipinfoget.regintmeasdisp.regintmeasdisp.RegIntMeasDispCL;
import jp.co.ntt_f.ops.common.constants.DelTaishoFlgConstants;
import jp.co.ntt_f.ops.common.constants.SnapSbtConstants;
import jp.co.ntt_f.ops.message.cs.equipinfoget.regintmeasdisp.equipstatsel.InitInfoGetRsltMsgBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;


/**
 * <p>[概 要] 設備状態選択画面です。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] J2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 鎌田 佳代子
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

    /**
     * テーブルの行数です。
     */
    private static final int ROW_COUNT = 9;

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
        this.setBounds(ClientUtil.getKeepRectangle(FUNCTION_ID, 994, 375));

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
            jContentPane.add(getTable(), null);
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



    /**
     * <p>[概 要] 設備状態テーブルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 設備状態テーブル
     */
    private BaseTable getTable() {
        if (table == null) {
            table = new BaseTable();

            // スクロールバーは表示しない
            table.setHorizSBDisplay(JCTableEnum.SBDISPLAY_NEVER);
            table.setVertSBDisplay(JCTableEnum.SBDISPLAY_NEVER);
            // 行選択無し
            table.setSelectionPolicy(JCTableEnum.SELECT_NONE);

            table.setPixelHeight(JCTableEnum.ALL, 20);
            table.setBounds(19, 86, 970, 205);

            // テーブルヘッダー設定
            table.setColumnHeader(createColumnHeader(),
                                new int[] {30, 30, 40, 110, 492, 250});

            // セル情報を設定
            table.getCellAreaHandler()
                            .setTableCellInfo(new BaseTableCellInfo());

            table.setVisible(true);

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
        cellStyle.setHorizontalAlignment(BaseLabel.CENTER);
        cellStyle.setVerticalAlignment(BaseLabel.CENTER);
        cellStyle.setEditable(false);
        cellStyle.setCellBorder(new JCCellBorder(JCTableEnum.BORDER_OUT));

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
            tableRow.setValueAt(getPanelSelection(), column);
            tableRow.setCellStyleAt(createCellStyle(row, column), column);
            column++;

            // 保護セルに保護トグルボタンを設定
            tableRow.setValueAt(getPanelHogo(initInfo.getSetubiStateHogoKbn()[row]), column);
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
            style.setVerticalAlignment(BaseLabel.CENTER);
        } else {
            style.setVerticalAlignment(BaseLabel.LEFT);
        }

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
        BasePanel panelSelection = new BasePanel();
        panelSelection.setLayout(null);
        panelSelection.setOpaque(false);
        EquipStatSelCellLayout layout = new EquipStatSelCellLayout();
        layout.setHorizontalAlignment(SwingConstants.CENTER);
        layout.setVerticalAlignment(SwingConstants.CENTER);
        panelSelection.setLayout(layout);

        // 選択チェックボックスを作成
        BaseCheckBox chkBox = new BaseCheckBox();
        // 選択チェックボックスのアクションを設定
        chkBox.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                chkBoxActnPerformed(e);
            }
        });
        // 選択チェックボックスのサイズを設定
        chkBox.setSize(20, 20);
        // 選択チェックボックスを非選択状態に設定
        chkBox.setSelected(false);
        // 選択チェックボックスを透明化に設定
        chkBox.setOpaque(false);
        // 選択チェックボックスをパネルに設定
        panelSelection.add(chkBox);

        return panelSelection;
    }


    /**
     * <p>[概 要] 保護パネルを返します。</p>
     * <p>[詳 細] 保護セルに設定する保護トグルボタンのパネルを返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param hogoStat 保護状態
     * @return 保護トグルボタン
     */
    private BasePanel getPanelHogo(int hogoStat) {

        // 選択パネルを作成
        BasePanel panelHogo = new BasePanel();
        panelHogo.setLayout(null);
        panelHogo.setOpaque(false);
        EquipStatSelCellLayout layout = new EquipStatSelCellLayout();
        layout.setHorizontalAlignment(SwingConstants.CENTER);
        layout.setVerticalAlignment(SwingConstants.CENTER);
        panelHogo.setLayout(layout);

        // 保護トグルボタンを作成
        BaseToggleButton toggleBtn = new BaseToggleButton();
        // 保護トグルボタンのアクションを設定
        toggleBtn.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                toggleButtonActnPerformed(e);
            }
        });
        // 保護トグルボタンのサイズを設定
        toggleBtn.setSize(10, 10);
        // 保護トグルボタンを透明化に設定
        toggleBtn.setOpaque(false);
        if (hogoStat == DelTaishoFlgConstants.FLAG_OFF) {
            // 削除対象外の場合、保護トグルボタンを選択状態に設定
            toggleBtn.setSelected(true);
        } else {
            // 削除対象の場合、保護トグルボタンを非選択状態に設定
            toggleBtn.setSelected(false);
        }
        // 保護トグルボタンをパネルに設定
        panelHogo.add(toggleBtn);

        return panelHogo;
    }


    /**
     * <p>[概 要] 選択チェックボックスのアクションイベントです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param e アクションイベント
     */
    private void chkBoxActnPerformed(ActionEvent e) {

        BaseCheckBox selected = (BaseCheckBox) e.getSource();   // 選択されたチェックボックス
        int count = 0;

        for (int row = 0; row < setubiStateCount; row++) {

            // 選択チェックボックスのパネルを取得
            BasePanel panel = (BasePanel) table.getTableRowGroup(row).getTableRow(0).getValueAt(0);

            if (panel != null && 1 == panel.getComponentCount()) {

                // パネルからチェックボックスを取得
                BaseCheckBox chkBox = (BaseCheckBox) panel.getComponent(0);

                if (chkBox.isSelected()) {
                    // 選択状態のチェックボックスの数をカウントする
                    count++;
                }
            }
        }

        if (count < 2) {
            // 選択箇所が2箇所未満の場合、実行ボタンを非活性に設定する
            executeBtn.setEnabled(false);
        } else if (count == 2) {
            // 選択箇所が2箇所の場合、実行ボタンを活性に設定する
            executeBtn.setEnabled(true);
        } else {
            // 上記以外の場合、ダイアログ表示
            BaseDialog dialog = BaseDialog.createDialog(this,
                            FUNCTION_NAME, (String) null,
                            DialogConstants.BUTTON_KIND_OK,
                            DialogConstants.MESSAGE_KIND_WARNING,
                            MESSAGE_ID_SELECT);
            // ダイアログを表示
            dialog.showDialog();
            // 選択されたチェックボックスを非選択状態に戻す
            selected.setSelected(false);
        }

        executeBtnFlg = executeBtn.isEnabled();
    }


    /**
     * <p>[概 要] 保護トグルボタンのアクションイベントです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param e アクションイベント
     */
    private void toggleButtonActnPerformed(ActionEvent e) {
        MHH.debug("削除対象フラグ更新処理を実行します");

        BaseToggleButton selected = (BaseToggleButton) e.getSource();   // 押下されたトグルボタン

        for (int row = 0; row < setubiStateCount; row++) {

            // 保護トグルボタンのパネルを取得
            BasePanel panel = (BasePanel) table.getTableRowGroup(row).getTableRow(0).getValueAt(1);

            if (panel != null && 1 == panel.getComponentCount()) {

                // パネルからトグルボタンを取得
                BaseToggleButton toggleBtn = (BaseToggleButton) panel.getComponent(0);

                if (toggleBtn == selected) {
                    // 押下された保護トグルボタンの行インデックスを設定
                    selectedIdxHogo = row;
                    break;
                }
            }
        }

        // 押下された保護トグルボタンの選択状態により保護区分を設定
        if (selected.isSelected()) {
            // 選択状態の場合、削除対象外(0)を設定
            hogoKbn = DelTaishoFlgConstants.FLAG_OFF;
        } else {
            // 非選択状態の場合、削除対象(1)を設定
            hogoKbn = DelTaishoFlgConstants.FLAG_ON;
        }

        // 削除対象フラグ更新処理
        // イベント処理を非同期で行うスレッド
        DelTaishoFlgUpdEventThread updThrd = new DelTaishoFlgUpdEventThread(this);
        updThrd.start();

    }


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

            // 選択チェックボックスのパネルを取得
            BasePanel panel = (BasePanel) table.getTableRowGroup(row).getTableRow(0).getValueAt(0);

            if (panel != null && 1 == panel.getComponentCount()) {

                // パネルからチェックボックスを取得
                BaseCheckBox chkBox = (BaseCheckBox) panel.getComponent(0);

                if (chkBox.isSelected()) {
                    // 選択状態のチェックボックスの行インデックスを取得
                    if (count == 0) {
                        selectedIdx1 = row;
                    } else {
                        selectedIdx2 = row;
                        break;
                    }
                    count++;
                }
            }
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
        BasePanel panel = (BasePanel) table.getTableRowGroup(selectedIdxHogo).getTableRow(0).getValueAt(1);

        if (panel != null && 1 == panel.getComponentCount()) {

            // パネルからトグルボタンを取得
            BaseToggleButton toggleBtn = (BaseToggleButton) panel.getComponent(0);

            // 押下状態を元に戻します
            toggleBtn.setSelected(!(toggleBtn.isSelected()));
        }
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

            IBaseTableRow tableRow = table.getTableRowGroup(row).getTableRow(0);
            // 選択チェックボックスのパネルを取得
           BasePanel panel = (BasePanel) tableRow.getValueAt(0);

            if (panel != null && 1 == panel.getComponentCount()) {

                // パネルからチェックボックスを取得
                BaseCheckBox chkBox = (BaseCheckBox) panel.getComponent(0);
                chkBox.setEnabled(enabled);
            }

            // 保護トグルボタンのパネルを取得
            panel = (BasePanel) tableRow.getValueAt(1);

            if (panel != null && 1 == panel.getComponentCount()) {

                // パネルからトグルボタンを取得
                BaseToggleButton toggleBtn = (BaseToggleButton) panel.getComponent(0);
                toggleBtn.setEnabled(enabled);
            }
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


}


/*
 * $Log: EquipStatSelCL.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */