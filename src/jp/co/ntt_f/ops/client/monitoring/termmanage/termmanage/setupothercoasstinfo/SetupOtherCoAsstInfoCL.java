package jp.co.ntt_f.ops.client.monitoring.termmanage.termmanage.setupothercoasstinfo;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
//CWK2-0285SI4 追加開始
import java.lang.reflect.InvocationTargetException;
//CWK2-0285SI4 追加終了
import java.util.List;
import java.util.ArrayList;
import java.util.Iterator;
import javax.swing.JLabel;
import javax.swing.SwingUtilities;
// IV-V1-2-1 削除開始
//import com.klg.jclass.table.JCCellBorder;
//import com.klg.jclass.table.JCCellRange;
//import com.klg.jclass.table.JCTableEnum;
// IV-V1-2-1 削除終了
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.client.monitoring.base.AbstractMonitoringFrame;
import jp.co.ntt_f.ops.client.monitoring.common.termmanage.cp.TermManageCP;
import jp.co.ntt_f.ops.client.monitoring.common.termmanage.util.TermManageUtil;
import jp.co.ntt_f.ops.client.monitoring.termmanage.alarmpublishing.publishingconnect.PublishingConnect;
import jp.co.ntt_f.ops.client.monitoring.termmanage.termmanage.setupothercoassteng.SetupOtherCoAsstEngCL;
import jp.co.ntt_f.ops.client.monitoring.termmanage.termmanage.dispmonitorsetupsttncustterm.DispMonitorSetupSttnCustTermCL;
import jp.co.ntt_f.ops.client.base.gui.adapter.CloseButtonActionAdapter;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseButton;
//IV-V1-2-1 変更行
//import jp.co.ntt_f.ops.client.base.gui.widgets.BaseCellStyle;
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.BaseCellStyle;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseCheckBox;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseDialog;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseFocusTraversalPolicy;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseLabel;
import jp.co.ntt_f.ops.client.base.gui.widgets.BasePanel;
//IV-V1-2-1 変更開始
//import jp.co.ntt_f.ops.client.base.gui.widgets.BaseTable;
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.BaseTable;
//import jp.co.ntt_f.ops.client.base.gui.widgets.BaseTableCellInfo;
//import jp.co.ntt_f.ops.client.base.gui.widgets.BaseTableRow;
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.BaseTableRow;
//import jp.co.ntt_f.ops.client.base.gui.widgets.BaseTableRowGroup;
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.BaseTableRowGroup;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseTextField;
//import jp.co.ntt_f.ops.client.base.gui.widgets.IBaseTableRow;
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.IBaseTableRow;
//import jp.co.ntt_f.ops.client.base.gui.widgets.IBaseTableRowGroup;
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.IBaseTableRowGroup;
//IV-V1-2-1 変更終了
import jp.co.ntt_f.ops.client.base.util.ClientUtil;
import jp.co.ntt_f.ops.client.base.util.FontFactory;
import jp.co.ntt_f.ops.client.common.constants.BaseColorConstants;
import jp.co.ntt_f.ops.client.common.constants.DialogConstants;
import jp.co.ntt_f.ops.client.common.constants.ScreenColorConstants;
import jp.co.ntt_f.ops.common.constants.GekijinFlgConstants;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.common.constants.UserDivCdConstants;
import jp.co.ntt_f.ops.message.cs.termmanage.termmanage.setupothercoasstinfo.SetupOtherCoAsstInfoBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 他社資産情報設定機能の端末管理画面クラスです。</p>
 * <p>[詳 細] 常駐パスの同期処理を行っています。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] JDK 21.0.8, Raspberry 1.4.1</p>
 * <p>[履 歴] 2006/04/27 CWK2-0137FC 対応。
 *            2006/05/16 CWK2-0285SI4 対応。
 *            2006/08/23 CWK2-0127MA 対応。</p>
 *            2026/03/16 IV-V1-2-1 削除。</p>
 * <p>Copyright(c) 2005,2027 NTT Anode Energy Corporation. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 平田 幸士
 * @author 2006/04/27 上間 祐芳 CWK2-0137FC 初期情報取得失敗時画面を強制クローズ
 * @author 2006/05/16 瀧宮 善正 CWK2-0285SI4 ダブルバッファ対応
 * @author 2006/08/23 西村 正英 CWK2-0127MA 二重押下防止対応
 * @author 2026/03/16 彭 淮靖 IV-V1-2-1 削除
 */
public final class SetupOtherCoAsstInfoCL extends AbstractMonitoringFrame {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SetupOtherCoAsstInfoCL.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * 電文IDです。
     */
    public static final String MESSAGE_ID = "AB0017";

    /**
     * 機能IDです。
     */
    public static final String FUNCTION_ID = "B021700";

    /**
     * 画面名称です。
     */
    public static final String FUNCTION_NAME = "他社資産情報設定";

    /**
     * テーブルカラムヘッダのデータです。
     */
    private static final String[][] TABLE_COLUMN_HEDAER
        = {{"資産管理会社", "停電", "エンジン", "", ""}, {"", "", "設定", "解除状態", "一部解除"}};

    /**
     * テーブルカラムヘッダグループの列数です。
     */
    private static final int TABLE_COLUMN_SIZE = TABLE_COLUMN_HEDAER[0].length;

    /**
     * 停電情報の添字定数です。
     */
    private static final int TIDEN_ID_POSITION = 1;

    /**
     * エンジン（設定）情報の添字定数です。
     */
    private static final int ENG_SETUP_ID_POSITION = 2;

    /**
     * エンジン解除状態の添字定数です。
     */
    private static final int ENG_RELEASE_STS_ID_POSITION = 3;

    /**
     * エンジン一部解除ボタンの添字定数です。
     */
    private static final int ENG_BUTTON_ID_POSITION = 4;

    /**
     * チェックボックスのチェック時定数です。
     */
    private static final int CHECK_ON = 1;

    /**
     * チェックボックスの未チェック時定数です。
     */
    private static final int CHECK_OFF = 0;

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(SetupOtherCoAsstInfoCL.class);

    /**
     * メインパネルです。
     */
    private BasePanel mainPanel = null;

    /**
     * 端末名ラベルです。
     */
    private BaseLabel termNameLabel = null;

    /**
     * 端末名テキストフィールドです。
     */
    private BaseTextField termNameTextField = null;

    /**
     * 設備設定ラベルです。
     */
    private BaseLabel entryEquipLabel = null;

    /**
     * 登録ボタンです。
     */
    private BaseButton entryButton = null;

    /**
     * 閉じるボタンです。
     */
    private BaseButton closeButton = null;

    /**
     * 設備設定テーブルです。
     */
    private BaseTable entryEquipTable = null;

    //CWK2-0285SI4 削除開始
//    /**
//     * テーブルの詳細列データ格納配列です。
//     */
//    private List tableCol;
    //CWK2-0285SI4 削除終了

    /**
     * ダイアログボックスです。
     */
    private BaseDialog dialog = null;

    /**
     * ダイアログのOK押下時の処理種別です。
     */
    private String dialogProcessKind = "";

    /**
     * 画面間パラメータ(監視設定状況表示(お客様端末)から取得用)です。
     */
    private TermManageCP param = null;

    /**
     * 画面間パラメータ(他社資産エンジン解除設定から取得用)です。
     */
    private TermManageCP engParam = null;

    /**
     * パターン一覧列データ格納配列です。
     */
    private List col;

    /**
     * リクエスト用ビジネスオブジェクトです。
     */
    private SetupOtherCoAsstInfoBO reqMessage = null;

    /**
     * 自画面の親フレームです。
     */
    private AbstractMonitoringFrame parentFrame = null;

    // CWK2-0127MA 追加開始
    /**
     * 他社資産エンジン解除設定画面のインスタンスです。
     */
    private SetupOtherCoAsstEngCL engCL;
    // CWK2-0127MA 追加終了

    /**
     * バッファテーブルです。
     */
    private BaseTable bufferTable = null;

    //CWK2-0137FC 修正開始
    /**
     * 初回表示時判定フラグ（executeInfoDispが最初によばれる時にfalseにする）
     */
    private boolean nowFirstOpen = true;

    /**
     * ウィンドウクローズ判定フラグ
     */
    private boolean isWindowClose = false;
    //CWK2-0137FC 修正終了

    /**
     * コンストラクタです。
     */
    public SetupOtherCoAsstInfoCL() {
        super(true);
        initialize();
    }

    /**
     * <p>[概 要] 初期化処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void initialize() {
        //機能IDを設定する
        this.setFunctionId(FUNCTION_ID);
        this.setTitle("他社資産情報設定");
        this.setContentPane(getMainPanel());
        this.setBounds(ClientUtil.getKeepRectangle(FUNCTION_ID, 531, 264));
        this.setVisible(true);
        //フォーカスを設定する。
        this.setFocusTraversalPolicy(addFocus());
    }

    /**
     * <p>[概 要] フォーカスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return フォーカストラヴァーサルポリシー
     */
    private BaseFocusTraversalPolicy addFocus() {
        // IV-V1-2-1 削除開始
        // // フォーカストラヴァーサルポリシーを生成
        // BaseFocusTraversalPolicy order = new BaseFocusTraversalPolicy();
        // // 「登録ボタン」をフォーカスオーダー次に設定
        // order.addOrderComponent(entryButton);
        // // 「閉じるボタン」をフォーカスオーダー次に設定
        // order.addOrderComponent(closeButton);
        // IV-V1-2-1 削除終了
        // IV-V1-2-1 変更行
        // return order;
        return null;
    }

    /**
     * <p>[概 要] メインパネルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return   パネル
     */
    private BasePanel getMainPanel() {
        // IV-V1-2-1 削除開始
        // if (mainPanel == null) {
        //     mainPanel = new BasePanel();
        //     mainPanel.setLayout(null);
        //     mainPanel.add(getTermNameLabel(), null);
        //     mainPanel.add(getTermNameTextField(), null);
        //     mainPanel.add(getEntryEquipLabel(), null);
        //     mainPanel.add(getEntryButton(), null);
        //     mainPanel.add(getCloseButton(), null);
        //     mainPanel.add(getTable(), null);
        //     mainPanel.add(getBufferTable(), null);
        //
        // }
        // IV-V1-2-1 削除終了
        // IV-V1-2-1 変更行
        // return mainPanel;
        return null;
    }

    /**
     * <p>[概 要] 端末名ラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return   端末名ラベル
     */
    private BaseLabel getTermNameLabel() {
        // IV-V1-2-1 削除開始
        // if (termNameLabel == null) {
        //     termNameLabel = new BaseLabel("端末名：");
        //     termNameLabel.setLocation(10, 5);
        //     termNameLabel.setSize(54, 25);
        // }
        // IV-V1-2-1 削除終了
        // IV-V1-2-1 変更行
        // return termNameLabel;
        return null;
    }

    /**
     * <p>[概 要] 端末名テキストフィールドを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return   端末名テキストフィールド
     */
    private BaseTextField getTermNameTextField() {
        // IV-V1-2-1 削除開始
        // if (termNameTextField == null) {
        //     termNameTextField = new BaseTextField();
        //     termNameTextField.setLocation(66, 5);
        //     termNameTextField.setEditable(false);
        //     termNameTextField.setLimitLen(30, false);
        // }
        // IV-V1-2-1 削除終了
        // IV-V1-2-1 変更行
        // return termNameTextField;
        return null;
    }

    /**
     * <p>[概 要] 設備設定ラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return   端末名ラベル
     */
    private BaseLabel getEntryEquipLabel() {
        // IV-V1-2-1 削除開始
        // if (entryEquipLabel == null) {
        //     entryEquipLabel = new BaseLabel("設備（資産管理会社指定）設定");
        //     entryEquipLabel.setLocation(10, 30);
        //     entryEquipLabel.setSize(250, 25);
        //     entryEquipLabel.setFont(FontFactory.getDefaultBoldFont());
        // }
        // IV-V1-2-1 削除終了
        // IV-V1-2-1 変更行
        // return entryEquipLabel;
        return null;
    }

    /**
     * <p>[概 要] 登録ボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return   登録ボタン
     */
    private BaseButton getEntryButton() {
        // IV-V1-2-1 削除開始
        // if (entryButton == null) {
        //     entryButton = new BaseButton("登録");
        //     entryButton.setLocation(10, 202);
        //     entryButton.addActionListener(new ActionListener() {
        //         public void actionPerformed(ActionEvent e) {
        //             //登録確認ダイアログで「はい」ボタン押下
        //             //激甚処理中ダイアログを表示
        //             int operation = TermManageUtil.getUpdOperation(UserDivCdConstants.CUSTOMER_USER);
        //             if (operation == NullValueConstants.INT_NULL) {
        //                 dialog = getDialog("CB13004",
        //                                    DialogConstants.MESSAGE_KIND_WARNING,
        //                                    DialogConstants.BUTTON_KIND_OK,
        //                                    null);
        //                 dialog.showDialog();
        //                 return;
        //             }
        //             // 運用状態フラグを設定
        //             reqMessage.setOperationFlg(operation == GekijinFlgConstants.SEVERE_OPERATION
        //                                        ? true : false);
        //
        //             //登録確認ダイアログを表示
        //             dialog = getDialog("CB13002",
        //                                DialogConstants.MESSAGE_KIND_QUESTION,
        //                                DialogConstants.BUTTON_KIND_YESNO,
        //                                null);
        //             dialog.showDialog();
        //         }
        //     });
        // }
        // IV-V1-2-1 削除終了
        // IV-V1-2-1 変更行
        // return entryButton;
        return null;
    }

    /**
     * <p>[概 要] バッファテーブルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return   バッファテーブル
     */
    private BaseTable getBufferTable() {
        // IV-V1-2-1 削除開始
        // if (bufferTable == null) {
        //     bufferTable = createTable();
        // }
        // IV-V1-2-1 削除終了
        // IV-V1-2-1 変更行
        // return bufferTable;
        return null;
    }


    /**
     * <p>[概 要] テーブルを返します。</p>
     * <p>[詳 細] 必ずカラムヘッダーを設定して下さい。</p>
     * <p>[備 考] 特にありません。</p>
     * @return   テーブル
     */
    private BaseTable getTable() {
        // IV-V1-2-1 削除開始
        // if (entryEquipTable == null) {
        //     entryEquipTable = createTable();
        //     entryEquipTable.setVisible(false);
        // }
        // IV-V1-2-1 削除終了
        // IV-V1-2-1 変更行
        // return entryEquipTable;
        return null;
    }

    /**
     * <p>[概 要] 設備設定テーブルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return   設備設定テーブル
     */
    private BaseTable createTable() {
        // IV-V1-2-1 削除開始
        // //テーブルの生成
        // BaseTable table = new BaseTable();
        // //セルの選択状態を暗くする
        // table.getCellAreaHandler().setTableCellInfo(new BaseTableCellInfo());
        // //選択できない状態にする
        // table.setSelectionPolicy(JCTableEnum.SELECT_NONE);
        // //カラムヘッダ行グループの生成
        // BaseTableRowGroup columnHeader = new BaseTableRowGroup(TABLE_COLUMN_SIZE);
        //
        // for (int groupLoop = 0; groupLoop < TABLE_COLUMN_HEDAER.length; groupLoop++) {
        //     //カラムヘッダ行の生成
        //     BaseTableRow colRow = new BaseTableRow(TABLE_COLUMN_SIZE);
        //     for (int rowLoop = 0; rowLoop < TABLE_COLUMN_SIZE; rowLoop++) {
        //         //カラムヘッダセルの値を設定
        //         colRow.setValueAt(TABLE_COLUMN_HEDAER[groupLoop][rowLoop], rowLoop);
        //
        //         //カラムヘッダ行のセルスタイルの設定
        //         BaseCellStyle cellStyle = new BaseCellStyle();
        //         cellStyle.setEditable(false);
        //         cellStyle.setCellBorder(new JCCellBorder(JCTableEnum.BORDER_OUT));
        //         cellStyle.setHorizontalAlignment(JLabel.CENTER);
        //         cellStyle.setVerticalAlignment(JLabel.CENTER);
        //         colRow.setCellStyleAt(cellStyle, rowLoop);
        //     }
        //     //カラムヘッダ行グループに追加する
        //     columnHeader.addTableRow(colRow);
        // }
        //
        // //列幅
        // int[] columnWidth = {248, 60, 60, 60, 60 };
        // //テーブルへヘッダ行の設定
        // table.setColumnHeader(columnHeader, columnWidth);
        //
        // //テーブルの設定
        // table.setEnabled(true);
        // table.setLocation(10, 50);
        // table.setSize(506, 147);
        //
        // //垂直スクロールバーを必要なときに設定
        // table.setVertSBDisplay(JCTableEnum.SCROLLBAR_AS_NEEDED);
        //
        // //テーブル行の高さを設定
        // table.setPixelHeight(JCTableEnum.ALL, 21);
        //
        // //カラムヘッダのスパン(マージ)を設定
        // table.addSpannedRange(new JCCellRange(0, 0, 1, 0));
        // table.addSpannedRange(new JCCellRange(0, 1, 1, 1));
        // table.addSpannedRange(new JCCellRange(0, 2, 0, 5));
        // table.repaint();
        // IV-V1-2-1 削除終了
        // IV-V1-2-1 変更行
        // return table;
        return null;
    }

    /**
     * <p>[概 要] 行グループを作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param    rowBo      行データ
     * @param    detailloop 行
     * @return   行グループオブジェクト
     */
    private BaseTableRowGroup makeGroup(SetupOtherCoAsstInfoBO rowBo, int detailloop) {
        // IV-V1-2-1 削除開始
        // BaseTableRowGroup detailRowGroup = new BaseTableRowGroup(TABLE_COLUMN_SIZE);
        // BaseTableRow detailRow = new BaseTableRow(TABLE_COLUMN_SIZE);
        //
        // //列ループ
        // for (int rowLoop = 0; rowLoop < TABLE_COLUMN_SIZE; rowLoop++) {
        //
        //     //セルスタイルの生成
        //     BaseCellStyle cellStyle = new BaseCellStyle();
        //
        //     //セルに値を設定する
        //     switch(rowLoop) {
        //         case 0:        //資産管理会社名称を設定
        //             detailRow.setValueAt(rowBo.getSisnkaiNm(), rowLoop);
        //             break;
        //         case 1:        //停電を設定
        //             BaseCheckBox tidenCheck = new BaseCheckBox();
        //             if (rowBo.getTidenSbt() == 1) {
        //                 //値が1ならばチェックボックスを選択する
        //                 tidenCheck.setSelected(true);
        //             }
        //             //背景を透明にする
        //             tidenCheck.setOpaque(false);
        //             //アクションコマンドに資産管理会社CDを設定する（チェックボックスを判別するため）
        //             tidenCheck.setActionCommand(Integer.toString(rowBo.getSisnkaiCd()));
        //             //チェックボックスをセンタリングする
        //             tidenCheck.setHorizontalAlignment(JLabel.CENTER);
        //             //セルにチェックボックスを追加する
        //             detailRow.setValueAt(tidenCheck, rowLoop);
        //             break;
        //         case 2:        //エンジン（設定）を設定
        //             BaseCheckBox engCheck = new BaseCheckBox();
        //             if (rowBo.getEngSbt() == 1) {
        //                 //値が1ならばチェックボックスを選択する
        //                 engCheck.setSelected(true);
        //             }
        //             //背景を透明にする
        //             engCheck.setOpaque(false);
        //             //アクションコマンドに行を設定する
        //             engCheck.setActionCommand(Integer.toString(detailloop));
        //             //チェックボックスをセンタリングする
        //             engCheck.setHorizontalAlignment(JLabel.CENTER);
        //             //セルにチェックボックスを追加する
        //             detailRow.setValueAt(engCheck, rowLoop);
        //             //チェックボックスにアクションリスナーを追加する
        //             engCheck.addActionListener(new ActionListener() {
        //                 public void actionPerformed(ActionEvent e) {
        //                     //アクションコマンドから行数を取得する
        //                     int rowNum = Integer.parseInt(e.getActionCommand());
        //
        //                     //チェックボックス変更時処理
        //                     engCheckModify(rowNum);
        //                 }
        //             });
        //             break;
        //         case 3:        //エンジン（解除状態）を設定
        //             if (rowBo.getEngList().size() > 0) {
        //                 //エンジン解除情報配列が存在すれば"一部解除"を表示
        //                 detailRow.setValueAt("一部解除", rowLoop);
        //                 MHH.debug(new Integer(rowBo.getEngList().size()).toString());
        //             } else {
        //                 detailRow.setValueAt("", rowLoop);
        //                 MHH.debug(new Integer(rowBo.getEngList().size()).toString());
        //             }
        //             if (rowBo.getEngSbt() != 1) {
        //                 //エンジン設定が1以外ならばセル背景色をグレーにする
        //                 cellStyle.setBackground(ScreenColorConstants.BACK_OTHER_ENG);
        //             } else {
        //                 //セル背景色設定(デフォルト)
        //                 cellStyle.setBackground(BaseColorConstants.BACK_TABLE_CELL);
        //             }
        //             break;
        //         case 4:        //エンジン（一部解除）を設定
        //             BaseButton partialReleaseButton = new BaseButton("設定");
        //             //アクションコマンドに行を設定する
        //             partialReleaseButton.setActionCommand(Integer.toString(detailloop));
        //             partialReleaseButton.setHorizontalAlignment(JLabel.CENTER);
        //             if (rowBo.getEngSbt() != 1) {
        //                 //エンジン設定が1以外ならばボタンを非活性化する
        //                 partialReleaseButton.setEnabled(false);
        //             }
        //             //セルにボタンを追加する
        //             detailRow.setValueAt(partialReleaseButton, rowLoop);
        //             //チェックボックスにアクションリスナーを追加する
        //             partialReleaseButton.addActionListener(new ActionListener() {
        //                 public void actionPerformed(ActionEvent e) {
        //                     //アクションコマンドから行数を取得する
        //                     int rowNum = Integer.parseInt(e.getActionCommand());
        //
        //                     //他社資産エンジン解除設画面の表示処理を記述
        //                     popupActionPerformed(rowNum);
        //                 }
        //             });
        //             break;
        //         default:
        //             break;
        //     }
        //     cellStyle.setEditable(false);           //セル編集可否設定
        //     if (rowLoop == 0) {
        //         cellStyle.setHorizontalAlignment(JLabel.LEFT);      //資産管理会社を右詰めに設定
        //     } else {
        //         cellStyle.setHorizontalAlignment(JLabel.CENTER);
        //     }
        //     if (rowLoop != 3) {
        //         //セル背景色設定(デフォルト)
        //         cellStyle.setBackground(BaseColorConstants.BACK_TABLE_CELL);
        //     }
        //     cellStyle.setVerticalAlignment(JLabel.CENTER);                        //垂直位置設定(中央)
        //     //行にスタイルを設定
        //     detailRow.setCellStyleAt(cellStyle, rowLoop);
        // }
        // //行グループに行を設定
        // detailRowGroup.addTableRow(detailRow);
        // IV-V1-2-1 削除終了
        // IV-V1-2-1 変更行
        // return detailRowGroup;
        return null;
    }

    /**
     * <p>[概 要] 閉じるボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return   閉じるボタン
     */
    private BaseButton getCloseButton() {
        // IV-V1-2-1 削除開始
        // if (closeButton == null) {
        //     closeButton = new BaseButton("閉じる");
        //     closeButton.setLocation(405, 202);
        //     closeButton.addActionListener(new CloseButtonActionAdapter(this));
        // }
        // IV-V1-2-1 削除終了
        // IV-V1-2-1 変更行
        // return closeButton;
        return null;
    }

    /**
     * <p>[概 要] 他社資産エンジン解除設定画面へ遷移します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param    rowNum 行データ
     */
    private void popupActionPerformed(int rowNum) {
        // IV-V1-2-1 削除開始
        // // CWK2-0127MA 追加開始
        // // 他社資産エンジン解除設定画面が表示不可能な場合
        // if (!isShowChildFrame()) {
        //     return;
        // }
        // // CWK2-0127MA 追加終了
        // TermManageCP parameter = new TermManageCP();
        // this.setEnabled(false);
        // parameter.setFrame(this);
        // // CWK2-0127MA 修正開始
//      //   SetupOtherCoAsstEngCL engCL = new SetupOtherCoAsstEngCL();
        // engCL = new SetupOtherCoAsstEngCL();
        // // CWK2-0127MA 修正終了
        // parameter.setTermManageId(param.getTermManageId());
        // parameter.setTermManageName(param.getTermManageName());
        //
        // col = reqMessage.getDetail();
        //
        // SetupOtherCoAsstInfoBO bo = (SetupOtherCoAsstInfoBO)(col.get(rowNum));
        //
        // parameter.setSisnkaiCd(bo.getSisnkaiCd());
        //
        // Iterator engIt = bo.getEngList().iterator();
        // List engList = new ArrayList();
        //
        // while (engIt.hasNext()) {
        //     //エンジン解除設定データ
        //     SetupOtherCoAsstInfoBO engData = (SetupOtherCoAsstInfoBO)engIt.next();
        //
        //     List detailList = new ArrayList();
        //
        //     detailList.add(engData.getBillId());    //ビルIDをセット
        //     detailList.add(engData.getSotiId());    //監視装置IDをセット
        //     engList.add(detailList);
        //
        //     if (MHH.isDebug()) {
        //         MHH.debug("");
        //         MHH.debug("画面間パラメータ");
        //         MHH.debug("ビルID：" + engData.getBillId());
        //         MHH.debug("監視装置ID：" + engData.getSotiId());
        //         MHH.debug("資産管理会社CD：" + bo.getSisnkaiCd());
        //     }
        // }
        // //エンジン解除情報リストを画面間パラメータにセット
        // parameter.setInCnclList(engList);
        // engCL.setParameter(parameter);
        // engCL.setVisible(true);
        // engCL.getInitInfomation();
        // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] 終了時に呼ばれるメソッドです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public void closeActionPerformed() {
        // IV-V1-2-1 削除開始
        // DispMonitorSetupSttnCustTermCL cl = (DispMonitorSetupSttnCustTermCL)param.getFrame();
        // cl.getInitInfomation();
        // //親画面を活性化する。
        // parentFrame.setEnabled(true);
        // PublishingConnect.getInstance().removeDispMonitorSetupSttnCustTermChildCL();
        // dispose();
        // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] 現在他社資産情報設定機能の画面に表示されているテーブルを返します。</p>
     * <p>[詳 細] ダブルバッファリングされたテーブルのうち、このメソッドが呼び出された
     *            時点で他社資産情報設定機能の画面に表示されているテーブルを返します。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0285SI4 対応により追加。</p>
     * @return 他社資産情報設定機能の画面に表示されているテーブル
     */
    private BaseTable getVisibleTable() {
        // IV-V1-2-1 削除開始
        // // 他社資産情報設定テーブルが表示されている場合
        // if (getTable().isVisible()) {
        //     // テーブルを返す。
        //     return getTable();
        // } else {
        //     // バッファテーブルを返す。
        //     return getBufferTable();
        // }
        // IV-V1-2-1 削除終了
        // IV-V1-2-1 追加行
        return null;
    }

    /**
     * <p>[概 要] 子画面を表示できるかどうかを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0127MA 対応により追加。</p>
     * @return 子画面を表示できる場合は true、そうでなければ false
     */
    private boolean isShowChildFrame() {
        // IV-V1-2-1 削除開始
        // // 他社資産エンジン解除設定画面が表示中又は表示処理中／終了処理中の場合
        // if (engCL != null && engCL.isDisplayable()) {
        //     return false;
        // }
        //
        // // 全ての子画面が非表示又は表示処理／終了処理が完了している場合
        // IV-V1-2-1 削除終了
        // IV-V1-2-1 変更行
        // return true;
        return false;
    }

    /**
     * <p>[概 要] 初期情報取得処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public void getInitInfomation() {
        // IV-V1-2-1 削除開始
        // //メッセージを生成
        // reqMessage = new SetupOtherCoAsstInfoBO();
        // //処理Idの設定
        // reqMessage.setProcessId("init");
        // //端末管理ID(画面間パラメータ)の設定
        // reqMessage.setSelectedTermId(param.getTermManageId());
        //
        // if (MHH.isDebug()) {
        //     MHH.debug("初期処理要求電文" + reqMessage.toString());
        // }
        //
        // //テーブルのクリア
        // //CWK2-0285SI4 修正開始
//      //   entryEquipTable.removeAllData();
        // //CWK2-0285SI4 修正終了
        //
        // // 初期表示のイベント処理を非同期で行うスレッド
        // SetupOtherCoAsstInfoEventThread thread = new SetupOtherCoAsstInfoEventThread(this, reqMessage);
        // thread.start();
        // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] 他社資産情報設定処理を行う。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] reqMessageには初期表示用の情報と他社資産エンジン解除設定画面での登録情報を反映済みです。</p>
     */
    private void entryActionPerformed() {
        // IV-V1-2-1 削除開始
        // //処理Idの設定
        // reqMessage.setProcessId("ent");
        // //端末管理ID(画面間パラメータ)の設定
        // reqMessage.setSelectedTermId(param.getTermManageId());
        // //端末名称(画面間パラメータ)の設定
        // reqMessage.setSelectedTermName(param.getTermManageName());
        //
        // if (MHH.isDebug()) {
        //     MHH.debug("登録処理要求電文" + reqMessage.toString());
        // }
        //
        // //停電エンジン資産識別（停電・エンジン）を取得
        // getTidenEngSbt();
        //
        // // 他社資産情報登録処理のイベント処理を非同期で行うスレッド
        // SetupOtherCoAsstInfoEventThread thread = new SetupOtherCoAsstInfoEventThread(this, reqMessage);
        // thread.start();
        // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] 結果電文の反映処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param    resMessage 結果電文
     */
    protected void executeInfoDisp(SetupOtherCoAsstInfoBO resMessage) {
        // IV-V1-2-1 削除開始
        // //CWK2-0137FC 修正開始
        // //ウィンドウが初期表示の場合のみフラグにfalseを設定する。
        // if (nowFirstOpen) {
        //     nowFirstOpen = false;
        // }
        // //CWK2-0137FC 修正終了
        //
        // //初期情報反映
        // if (resMessage.getProcessId().equals("init")
        //         || resMessage.getProcessId().equals("ent")) {
        //         //初期表示用に取得したBOを画面保持する
        //         reqMessage = resMessage;
        //         col = resMessage.getDetail();    //他社資産情報設定テーブル一覧をセット
        //         createTableDetail();
        //
        //     if (resMessage.getProcessId().equals("init")) {
        //         SwingUtilities.invokeLater(new Runnable() {
        //             public void run() {
        //                 //端末名を表示
        //                 termNameTextField.setText(param.getTermManageName());
        //             }
        //         });
        //     } else if (resMessage.getProcessId().equals("ent")) {
        //         //ダイアログ処理種別の設定
        //         dialogProcessKind = "entComp";
        //     }
        // }
        // IV-V1-2-1 削除終了
    }


    /**
     * <p>[概 要] 画面を非活性制御します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    protected void setErrorEnabled() {
        // IV-V1-2-1 削除開始
        // //CWK2-0137FC 修正開始
        // isWindowClose = true;  //ウィンドウクローズ判定フラグに閉じる設定する。
        // //CWK2-0137FC 修正終了
        //
        // entryButton.setEnabled(false);    //登録ボタンを非活性にセット
        // closeButton.requestFocus();        //閉じるボタンにフォーカスを移す
        // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] 画面情報をクリアします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    protected void frameClear() {
        // IV-V1-2-1 削除開始
        // termNameTextField.setText("");  //端末名テキストフィールドをクリア
        // //CWK2-0285SI4 修正開始
//      //   entryEquipTable.removeAllData();    //テーブル情報をクリア
        // getVisibleTable().removeAllData();    //テーブル情報をクリア
        // //CWK2-0285SI4 修正終了
        // IV-V1-2-1 削除終了
    }


    /**
     * <p>[概 要] ダイアログを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param    dialogMessageId   ダイアログメッセージID
     * @param    dialogMessageType メッセージタイプ
     * @param    buttonKind        ボタン種別
     * @param    dialogMessage     ダイアログ表示メッセージ
     * @return   ダイアログ
     */
    private BaseDialog getDialog(String    dialogMessageId,
                                  int       dialogMessageType,
                                  int       buttonKind,
                                  String[]  dialogMessage) {
        // IV-V1-2-1 削除開始
        // //ダイアログの取得
        // BaseDialog commonDialog = BaseDialog.createDialog(this,
        //                                                   this.getTitle(),
        //                                                   null,
        //                                                   buttonKind,
        //                                                   dialogMessageType,
        //                                                   dialogMessageId,
        //                                                   dialogMessage
        //                                                   );
        // IV-V1-2-1 削除終了
        // IV-V1-2-1 変更行
        // return commonDialog;
        return null;
    }

    /**
     * <p>[概 要] 画面入力した停電エンジン資産識別（停電・エンジン）を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void getTidenEngSbt() {
        // IV-V1-2-1 削除開始
        // ArrayList newDetail = new ArrayList();     //画面入力項目反映後の他社資産情報リスト
        // List inDetail = reqMessage.getDetail();    //初期表示状態の他社資産情報リスト
        //
        // if (inDetail != null) {
        //
        //     IBaseTableRow tableRow;                //テーブル行オブジェクト
        //     IBaseTableRowGroup tableGroup;         //テーブル行グループオブジェクト
        //
        //     //他社資産情報設定テーブル行を設定する
        //     for (int detailloop = 0; detailloop < inDetail.size(); detailloop++) {
        //         //Bo1件データを取得
        //         SetupOtherCoAsstInfoBO rowBo = (SetupOtherCoAsstInfoBO)(inDetail.get(detailloop));
        //
        //         //詳細行グループを取得
        //         //CWK2-0285SI4 修正開始
//      //           tableGroup = entryEquipTable.getTableRowGroup(detailloop);
        //         tableGroup = getVisibleTable().getTableRowGroup(detailloop);
        //         //CWK2-0285SI4 修正終了
        //         //詳細行グループが1行しかないので、0番目を指定して、詳細行を取得
        //         tableRow = tableGroup.getTableRow(0);
        //
        //         //停電チェックボックスオブジェクトを取得
        //         BaseCheckBox tidenCheck = (BaseCheckBox)tableRow.getValueAt(TIDEN_ID_POSITION);
        //         //チェック有無をBo1件データに設定
        //         if (tidenCheck.isSelected()) {
        //             rowBo.setTidenSbt(CHECK_ON);
        //         } else {
        //             rowBo.setTidenSbt(CHECK_OFF);
        //         }
        //
        //         //エンジン（設定）チェックボックスオブジェクトを取得
        //         BaseCheckBox engCheck = (BaseCheckBox)tableRow.getValueAt(ENG_SETUP_ID_POSITION);
        //         //チェック有無をBo1件データに設定
        //         if (engCheck.isSelected()) {
        //             rowBo.setEngSbt(CHECK_ON);
        //         } else {
        //             rowBo.setEngSbt(CHECK_OFF);
        //         }
        //
        //         if (MHH.isDebug()) {
        //             MHH.debug("行" + detailloop + "停電種別" + rowBo.getTidenSbt() + ", エンジン種別" + rowBo.getEngSbt());
        //         }
        //
        //         newDetail.add(rowBo);
        //     }
        //     reqMessage.setDetail(newDetail);
        // }
        // return;
        // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] エンジン設定チェックボックス変更時処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param    rowNum 選択行
     */
    private void engCheckModify(int rowNum) {
        // IV-V1-2-1 削除開始
        // IBaseTableRow tableRow;               //テーブル行オブジェクト
        // IBaseTableRowGroup tableGroup;        //テーブル行グループオブジェクト
        //
        // if (MHH.isDebug()) {
        //     MHH.debug("チェックボックス変更行" + rowNum);
        // }
        //
        // //詳細行グループを取得
        // //CWK2-0285SI4 修正開始
//      //   tableGroup = entryEquipTable.getTableRowGroup(rowNum);
        // tableGroup = getVisibleTable().getTableRowGroup(rowNum);
        // //CWK2-0285SI4 修正終了
        // //詳細行グループが1行しかないので、0番目を指定して、詳細行を取得
        // tableRow = tableGroup.getTableRow(0);
        //
        // //エンジン（設定）チェックボックスオブジェクトを取得
        // BaseCheckBox engCheck = (BaseCheckBox)tableRow.getValueAt(ENG_SETUP_ID_POSITION);
        //
        // //エンジン解除状態セルの背景色を切替
        // //エンジン設定チェック（有：白、無：グレー）
        // BaseCellStyle cellStyle = tableRow.getCellStyleAt(ENG_RELEASE_STS_ID_POSITION);
        // if (engCheck.isSelected()) {
        //     //セル背景色設定(デフォルト)
        //     cellStyle.setBackground(BaseColorConstants.BACK_TABLE_CELL);
        // } else {
        //     cellStyle.setBackground(ScreenColorConstants.BACK_OTHER_ENG);
        // }
        //
        // //エンジン一部解除ボタンの活性・非活性を切替
        // //エンジン設定チェック（有：活性、無：非活性）
        // BaseButton partialReleaseButton = (BaseButton)tableRow.getValueAt(ENG_BUTTON_ID_POSITION);
        // if (engCheck.isSelected()) {
        //     partialReleaseButton.setEnabled(true);
        // } else {
        //     partialReleaseButton.setEnabled(false);
        // }
        // tableRow.setValueAt(partialReleaseButton, ENG_BUTTON_ID_POSITION);
        //
        // return;
        // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] テーブル行詳細をテーブルに追加します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void createTableDetail() {
        // IV-V1-2-1 削除開始
        // //CWK2-0285SI4 修正開始
//      //   SwingUtilities.invokeLater(new Runnable() {
//      //       public void run() {
//      //           getBufferTable().setVisible(true);
//      //           getTable().setVisible(false);
//      //       }
//      //   });
        // //表示されているテーブル
        // final BaseTable visibleTable;
        // //表示されていないテーブル
        // final BaseTable notVisibleTable;
        //
        // //テーブルが表示されている場合
        // if (getTable().isVisible()) {
        //
        //     visibleTable = getTable();
        //     notVisibleTable = getBufferTable();
        // } else {
        //
        //     visibleTable = getBufferTable();
        //     notVisibleTable = getTable();
        // }
        // //CWK2-0285SI4 修正終了
        //
        // BaseTableRowGroup[] tableRow = new BaseTableRowGroup[col.size()];
        //
        // if (col != null) {
        //     for (int i = 0; i < col.size(); i++) {
        //         tableRow[i] = makeGroup((SetupOtherCoAsstInfoBO)(col.get(i)), i);
        //     }
        // }
        // // テーブルに追加。
        // //CWK2-0285SI4 修正開始
//      //   getTable().removeAllData();
//      //   getTable().addTableRowGroups(tableRow);
        //
//      //   SwingUtilities.invokeLater(new Runnable() {
//      //       public void run() {
//      //           getTable().setVisible(true);
//      //           getBufferTable().setVisible(false);
//      //       }
//      //   });
        // notVisibleTable.addTableRowGroups(tableRow);
        //
        // try {
        //     SwingUtilities.invokeAndWait(new Runnable() {
        //         public void run() {
        //             visibleTable.setVisible(false);
        //             notVisibleTable.setVisible(true);
        //         }
        //     });
        // } catch (InterruptedException e) {
        //     // 対応する必要はありません
        // } catch (InvocationTargetException e) {
        //     // 対応する必要はありません
        // }
        // visibleTable.removeAllData();
        // //CWK2-0285SI4 修正終了
        // IV-V1-2-1 削除終了
    }
    /**
     * <p>[概 要] 他社資産エンジン解除設定画面から戻ったときの初期情報取得処理です。</p>
     * <p>[詳 細] 受け取った画面間パラメータのエンジン解除リスト(2次元配列)を元に、
     *            変更されたエンジン解除リスト(BOの配列)を設定します。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public void getEngInitInfomation() {
        // IV-V1-2-1 削除開始
        // //資産管理会社CDの取得
        // int sisnkaiCd = engParam.getSisnkaiCd();
        // //エンジン解除リストの取得
        // List inEngList = engParam.getInCnclList();
        //
        // Iterator detailIt = reqMessage.getDetail().iterator();
        //
        // //設定反映後のデータリスト
        // List newDetail = new ArrayList();
        //
        // while (detailIt.hasNext()) {
        //
        //     SetupOtherCoAsstInfoBO bo = (SetupOtherCoAsstInfoBO)detailIt.next();
        //
        //     //資産管理会社CDが一致するデータのエンジン解除リストを置き換える
        //     if (sisnkaiCd == bo.getSisnkaiCd()) {
        //
        //         //今回設定したエンジン解除リスト(2次元配列)をリストに変換
        //         Iterator inEngIt = inEngList.iterator();
        //         //設定反映後のエンジン解除情報リスト
        //         List newEngList = new ArrayList();
        //
        //         while (inEngIt.hasNext()) {
        //             SetupOtherCoAsstInfoBO ibo = new SetupOtherCoAsstInfoBO();
        //             List inEng = (List)inEngIt.next();
        //             ibo.setBillId((String)inEng.get(0));  //ビルIDを設定
        //             ibo.setSotiId((String)inEng.get(1));  //監視装置IDを設定
        //             newEngList.add(ibo);
        //         }
        //         //設定反映したエンジン解除情報リストを1件データにセット
        //         bo.setEngList(newEngList);
        //     }
        //
        //     //設定変更後データリストへセット
        //     newDetail.add(bo);
        // }
        //
        // //テーブルのエンジン(解除状態)列を更新
        // rewriteTable(newDetail);
        //
        // //設定反映後のデータリストを画面保持BOへセット
        // reqMessage.setDetail(newDetail);
        // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] エンジン(解除状態)列の更新処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param    inDetail 更新後エンジン解除情報配列
     */
    private void rewriteTable(List inDetail) {
        // IV-V1-2-1 削除開始
        // List detailList = reqMessage.getDetail();   //現在表示中のテーブルリスト
        // IBaseTableRow tableRow;                     //テーブル行オブジェクト
        // IBaseTableRowGroup tableGroup;              //テーブル行グループオブジェクト
        //
        // for (int detailloop = 0; detailloop < detailList.size(); detailloop++) {
        //
        //     //データを1件取得
        //     SetupOtherCoAsstInfoBO bo = (SetupOtherCoAsstInfoBO)inDetail.get(detailloop);
        //
        //     //詳細行グループを取得
        //     //CWK2-0285SI4 修正開始
//      //       tableGroup = entryEquipTable.getTableRowGroup(detailloop);
        //     tableGroup = getVisibleTable().getTableRowGroup(detailloop);
        //     //CWK2-0285SI4 修正終了
        //     //詳細行グループが1行しかないので、0番目を指定して、詳細行を取得
        //     tableRow = tableGroup.getTableRow(0);
        //
        //     //エンジン解除情報配列が存在する場合、エンジン(解除状態)列に"一部解除"をセット
        //     if (bo.getEngList() != null && bo.getEngList().size() > 0) {
        //         tableRow.setValueAt("一部解除", ENG_RELEASE_STS_ID_POSITION);
        //     } else {
        //         tableRow.setValueAt("", ENG_RELEASE_STS_ID_POSITION);
        //     }
        // }
        // //CWK2-0285SI4 修正開始
//      //   entryEquipTable.repaint();
        // getVisibleTable().repaint();
        // //CWK2-0285SI4 修正終了
        // IV-V1-2-1 削除終了
    }


    /**
     * <p>[概 要] 他社資産エンジン解除設定画面からの画面間パラメータを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param    newParam パラメータ
     */
    public void setEngParameter(TermManageCP newParam) {
        // IV-V1-2-1 削除開始
        // //画面間パラメータ(他社資産エンジン解除設定から取得用)を設定
        // engParam = newParam;
        // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] 画面間パラメータを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param    newParam パラメータ
     */
    public void setParameter(TermManageCP newParam) {
        // IV-V1-2-1 削除開始
        // if (parentFrame == null) {
        //   parentFrame = newParam.getFrame();
        //
        //   // 配信接続要求機能に画面オブジェクトを登録
        //   PublishingConnect.getInstance().addDispMonitorSetupSttnCustTermChildCL(this);
        // }
        // param = newParam;
        // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] ダイアログのボタン押下結果を返すメソッドです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param    answer 押下ボタン情報
     */
    public void receiveDialogAnswer(int answer) {
        // IV-V1-2-1 削除開始
        // //CWK2-0137FC 修正開始
        // //ウィンドウが初期表示かつウィンドウクローズ判定フラグがtrueの場合、ウィンドウを強制クローズする。
        // if (nowFirstOpen && isWindowClose) {
        //     closeActionPerformed();
        // }
        // //CWK2-0137FC 修正終了
        // if (answer == DialogConstants.YES_OPTION) {
        //     entryActionPerformed();
        // } else if (answer == DialogConstants.OK_OPTION
        //   && dialogProcessKind != null
        //   && dialogProcessKind.equalsIgnoreCase("entComp")) {
        //     //登録完了通知
        //     return;
        // } else if (answer == DialogConstants.OK_OPTION) {
        //     return;
        // } else if (answer == DialogConstants.NO_OPTION) {
        //     return;
        // }
        // IV-V1-2-1 削除終了
    }
}

/*
 * $Log: SetupOtherCoAsstInfoCL.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */
