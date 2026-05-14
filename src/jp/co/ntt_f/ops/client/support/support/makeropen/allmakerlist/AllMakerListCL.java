package jp.co.ntt_f.ops.client.support.support.makeropen.allmakerlist;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.ItemEvent;
import java.awt.event.ItemListener;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;

import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
// CWK2-0071 SP 追加開始
import jp.co.ntt_f.ops.base.services.control.AdhocConfigMap;
import jp.co.ntt_f.ops.base.services.control.AdhocConfigMapKeys;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
// CWK2-0071 SP 追加終了
import jp.co.ntt_f.ops.client.base.control.ClientCommonInfo;
import jp.co.ntt_f.ops.client.base.gui.AbstractFrame;
import jp.co.ntt_f.ops.client.base.gui.adapter.CloseButtonActionAdapter;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseButton;
// IV-V1-2-1 修正行
// import jp.co.ntt_f.ops.client.base.gui.widgets.BaseCellStyle;
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.BaseCellStyle;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseCheckBox;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseDialog;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseFocusTraversalPolicy;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseLabel;
import jp.co.ntt_f.ops.client.base.gui.widgets.BasePanel;
// IV-V1-2-1 修正開始
// import jp.co.ntt_f.ops.client.base.gui.widgets.BaseTable;
// import jp.co.ntt_f.ops.client.base.gui.widgets.BaseTableCellInfo;
// import jp.co.ntt_f.ops.client.base.gui.widgets.BaseTableRow;
// import jp.co.ntt_f.ops.client.base.gui.widgets.BaseTableRowGroup;
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.BaseTable;
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.BaseTableCellInfo;
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.BaseTableRow;
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.BaseTableRowGroup;
// IV-V1-2-1 修正終了
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseTextField;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseTitledBorder;
import jp.co.ntt_f.ops.client.base.util.ClientUtil;
import jp.co.ntt_f.ops.client.common.constants.DialogConstants;
import jp.co.ntt_f.ops.client.support.base.AbstractSupportFrame;
import jp.co.ntt_f.ops.client.support.common.IMessageReceiver;
import jp.co.ntt_f.ops.client.support.common.IParameterReceiver;
import jp.co.ntt_f.ops.client.support.common.SComEventThread;
import jp.co.ntt_f.ops.client.support.support.alarm.systemalarmsetuplist.SystemAlarmSetupListCL;
import jp.co.ntt_f.ops.common.bizcomponent.supportbasic.SComMakerOpenEntryResBO;
import jp.co.ntt_f.ops.common.constants.GekijinFlgConstants;
import jp.co.ntt_f.ops.common.constants.OpsSbtCdConstants;
import jp.co.ntt_f.ops.common.constants.ProcessResultConstants;
import jp.co.ntt_f.ops.message.cs.support.common.AbstractSupportRequestMsgBO;
import jp.co.ntt_f.ops.message.cs.support.makeropen.allmakerlist.AllMakerListBO;
import jp.co.ntt_f.ops.message.cs.support.makeropen.allmakerlist.AllMakerListReqBO;
import jp.co.ntt_f.ops.message.cs.support.makeropen.allmakerlist.MakerOpenSetBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

// IV-V1-2-1 削除行
// import com.klg.jclass.table.JCTableEnum;

/**
 * <p>[概 要] メーカ検索一覧画面です。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] JJDK 21.0.8, Raspberry 1.4.1, WebLogic 14.1.2</p>
 * <p>[履 歴] 2006/04/17 CWK2-0071 SP  対応。
 *            2006/06/15 CWK2-0154 PT2 対応。
 *            2026/02/13 IV-V1-2-1 削除</p>
 * <p>Copyright(c) 2005,2027 NTT Anode Energy Corporation. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 遠藤 充浩 初版
 * @author 2006/04/17 前田 淳子 CWK2-0071 SP  対応
 * @author 2006/06/15 武正 貴嗣 CWK2-0154 PT2 対応
 * @author 2026/02/13 久保田 萌実 IV-V1-2-1 削除
 */
public class AllMakerListCL extends AbstractSupportFrame
        implements IParameterReceiver, IMessageReceiver {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: AllMakerListCL.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * 機能IDにAllMakerListCLの画面IDを設定します。
     */
    private static final String FUNCTION_ID = "F050200";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
       = MessageHandlerUtil.getMessageHandlingHelper(SystemAlarmSetupListCL.class);

    /**
     * 機能名にAllMakerListCLの画面名を設定します。
     */
    private static final String FUNCTION_NAME = "メーカ検索一覧";

    /**
     * ダイアログです。
     */
    private BaseDialog dialog = null;

    /**
     * コンテントペインです。
     */
    private BasePanel jContentPane = null;

    /**
     * 検索実行ボタンです。
     */
    private BaseButton searchButton = null;

    /**
     * 公開ボタンです。
     */
    private BaseButton openButton = null;

    /**
     * 閉じるボタンです。
     */
    private BaseButton closeButton = null;

    /**
     * 検索メーカ名ラベルです。
     */
    private BaseLabel makerNmLabel = null;

    /**
     * 検索条件入力テキストフィールドです。
     */
    private BaseTextField inputTextField = null;

    /**
     * 検索条件パネルです。
     */
    private BasePanel searchPanel = null;

    /**
     * テーブルです。
     */
    private BaseTable table;

    /**
     * テーブル（バッファ用）です。
     */
    private BaseTable table2;

    /**
     * テーブルカラムヘッダのデータです。
     */
    public static final String[][] TABLE_COLUMN_HEDAER = {
            {"選択", "メーカ名"} };

    /**
     * 検索実行時のレスポンスＢＯです。
     */
    private AllMakerListBO res;

    /**
     * テーブルカラムヘッダの数です。
     */
    private static final int TABLE_COLUMN_SIZE = TABLE_COLUMN_HEDAER[0].length;

    // CWK2-0071 SP 追加開始
    /**
     * 選択数上限値エラーのメッセージＩＤです。
     */
    private static final String SELECT_UPPER_LIMIT_ERROR = "CF00001";

    /**
     * 選択できる上限値のデフォルト値です。
     */
    private static final int DEFAULT_SELECT_UPPER_LIMIT = 500;
    // CWK2-0071 SP 追加終了

    // CWK2-0154 PT2 追加開始
    /**
     * 他端末で対応基本情報が削除された場合のメッセージＩＤです。
     */
    private static final String NO_TAIOUID_ERR_MESSAGE = "CZ00121";

    /**
     * 他端末で対応基本情報が削除された場合のフラグです。
     */
    private boolean noTaiouIdFlg = false;
    // CWK2-0154 PT2 追加終了

    /**
     * 表示可能最大行数です。
     */
    private static final int MAX_TABLE_ROW  = 10;

    /**
     * データ追加時の改行数です。
     */
    private static final int INCREMENT_GAP = 1;

    /**
     * チェックボックス選択個数です。
     */
    private int checkCount = 0;

    /**
     * チェックボックス格納リストです。
     */
    private ArrayList checkBoxList = new ArrayList();

    /**
     * １行の高さです。
     */
    private static final int ROW_HEIGHT = 21;

    /**
     * 前画面からのパラメータです。
     */
    private AllMakerListCP cp = null;

    /**
     * 呼び出し元画面です。
     */
    private IAllMakerListCallBack parentFrame = null;

    /**
     * <p>[概 要] 画面間パラメータを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newParentFrame 親画面
     * @param newParameter 画面間パラメータ
     */
    public void receiveParameter(AbstractFrame newParentFrame,
            Object newParameter) {
        // IV-V1-2-1 削除開始
//        newParentFrame.setEnabled(false);
//        parentFrame = (IAllMakerListCallBack)newParentFrame;
//        cp = (AllMakerListCP)newParameter;
        // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] 画面間パラメータを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newParameter 画面間パラメータ
     */
    public void receiveParameter(Object newParameter) {
        // 空実装
    }

    /**
     * <p>[概 要] ダイアログのボタン押下結果を受けます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param answer ボタン押下結果
     */
    public void receiveDialogAnswer(int answer) {
        // IV-V1-2-1 削除開始
//        // CWK2-0154 PT2 修正開始
//        // 他端末により対応基本情報が削除された場合は、画面を閉じます。
//        if (noTaiouIdFlg) {
//            noTaiouIdFlg = false;
//            closeActionPerformed();
//        }
//        // CWK2-0154 PT2 修正終了
        // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] 画面終了時に呼ばれます。</p>
     * <p>[詳 細] 画面終了処理の前に、画面生成時に登録した CS 間メッセージのリスナーを削除します。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public void closeActionPerformed() {
        // IV-V1-2-1 削除開始
//        // 親画面のロックを解除
//        ((AbstractFrame)parentFrame).setEnabled(true);
//
//        // フレームを破棄
//        dispose();
        // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] サーバからのレスポンスメッセージを受信します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param message レスポンスメッセージ
     */
    public void receiveMessage(ICsMessage message) {
        // IV-V1-2-1 削除開始
//        if (message == null) {
//            return;
//        }
//        // 検索の場合
//        if (message instanceof AllMakerListBO) {
//            // コンポーネントの状態を初期化
//            initializeComponent();
//            // テーブルのデータを生成
//            this.res = (AllMakerListBO)message;
//
//            // 可視テーブル
//            final BaseTable viewTable;
//            // バッファテーブル
//            final BaseTable bufferTable;
//
//            if (table.isVisible()) {
//                viewTable = table;
//                bufferTable = table2;
//            } else {
//                viewTable = table2;
//                bufferTable = table;
//            }
//
//            // テーブルを再度ペイント
//            createTable(bufferTable);
//
//            bufferTable.setVisible(true);
//            viewTable.setVisible(false);
//            viewTable.removeAllData();
//
//        // メーカ公開処理の場合
//        } else if (message instanceof MakerOpenSetBO) {
//            MakerOpenSetBO resBo = (MakerOpenSetBO)message;
//            // メーカ公開が正常終了の場合、呼出元画面の初期表示を行う。
//            // CWK2-0154 PT2 修正開始
////            if (resBo.getProcessResult() == ProcessResultConstants.ERROR) {
//            if (ProcessResultConstants.ERROR.equals(resBo.getProcessResult())) {
////                // 呼び出し元画面の初期処理を実行させるためにコールバック用メソッドを呼び出す。
////                parentFrame.allMakerListCallBack(null);
////                // 画面を閉じる
////                closeActionPerformed();
//                if (NO_TAIOUID_ERR_MESSAGE.equals(resBo.getDialogMessageId())) {
//                    noTaiouIdFlg = true;
//                }
//            // CWK2-0154 PT2 修正終了
//            } else if (cp.getKidoMode() == AllMakerListCP.KIDO_FLG_UPD) {
//                // 発行修正モードで起動された場合は再表示処理を行う。
//                parentFrame.allMakerListCallBack(null);
//
//                // 画面を閉じる
//                closeActionPerformed();
//            }
//        // メーカ公開処理の場合
//        } else if (message instanceof SComMakerOpenEntryResBO) {
//            SComMakerOpenEntryResBO resBo = (SComMakerOpenEntryResBO)message;
//            // メーカ公開が正常終了の場合、呼出元画面の初期表示を行う。
//            // CWK2-0154 PT2 修正開始
////          if (resBo.getProcessResult() == ProcessResultConstants.ERROR) {
//            if (ProcessResultConstants.ERROR.equals(resBo.getProcessResult())) {
////                // 呼び出し元画面の初期処理を実行させるためにコールバック用メソッドを呼び出す。
////                parentFrame.allMakerListCallBack(null);
////                // 画面を閉じる
////                closeActionPerformed();
//                if (NO_TAIOUID_ERR_MESSAGE.equals(resBo.getDialogMessageId())) {
//                    noTaiouIdFlg = true;
//                }
//            // CWK2-0154 PT2 修正終了
//            } else if (cp.getKidoMode() == AllMakerListCP.KIDO_FLG_UPD) {
//                // 発行修正モードで起動された場合は再表示処理を行う。
//                parentFrame.allMakerListCallBack(null);
//
//                // 画面を閉じる
//                closeActionPerformed();
//            }
//        }
        // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public AllMakerListCL() {
        super(true);
        initialize();
    }

    /**
     * <p>[概 要] 初期処理を実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void initialize() {
        // IV-V1-2-1 削除開始
//        // 機能IDを設定
//        setFunctionId(FUNCTION_ID);
//        this.setTitle(FUNCTION_NAME);
//
//        // 実行時及び商用環境ではコメント解除(実行時及び商用環境用)
//        this.setBounds(ClientUtil.getKeepRectangle(FUNCTION_ID, 413, 384));
//
//        this.setContentPane(getJContentPane());
//        // コンポーネントの状態を初期化
//        initializeComponent();
//        // フォーカストラヴァーサルポリシーを生成
//        BaseFocusTraversalPolicy order = new BaseFocusTraversalPolicy();
//        // フォーカスオーダーを設定
//        order.addOrderComponent(getBaseTextField());
//        order.addOrderComponent(getSearchButton());
//        order.addOrderComponent(getOpenButton());
//        order.addOrderComponent(getCloseButton());
//        this.setFocusTraversalPolicy(order);
        // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] コンテントペインを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return コンテントペイン
     */
    private BasePanel getJContentPane() {
        // IV-V1-2-1 削除開始
        // if (jContentPane == null) {
        //     jContentPane = new BasePanel();
        //     jContentPane.setLayout(null);
        //     jContentPane.add(getSearchPanel(), null);
        //     jContentPane.add(getOpenButton(), null);
        //     jContentPane.add(getCloseButton(), null);
        //     jContentPane.add(getTable(), null);
        //     jContentPane.add(getTable2(), null);
        // }
        // IV-V1-2-1 削除終了
        // IV-V1-2-1 変更開始
//        return jContentPane;
        return null;
        // IV-V1-2-1 変更終了
    }

    /**
     * <p>[概 要] 検索実行ボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 検索実行ボタン
     */
    private BaseButton getSearchButton() {
        // IV-V1-2-1 削除開始
        // if (searchButton == null) {
        //     searchButton = new BaseButton();
        //     searchButton.setText("検索実行");
        //     searchButton.setLocation(261, 25);
        //     searchButton.addActionListener(new ActionListener() {

        //         public void actionPerformed(ActionEvent event) {
        //             search();
        //         }
        //     });
        // }
        // IV-V1-2-1 削除終了
        // IV-V1-2-1 変更開始
//        return searchButton;
        return null;
        // IV-V1-2-1 変更終了
    }

    /**
     * <p>[概 要] 公開ボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 公開ボタン
     */
    private BaseButton getOpenButton() {
        // IV-V1-2-1 削除開始
        // if (openButton == null) {
        //     openButton = new BaseButton();
        //     openButton.setText("公　開");
        //     openButton.setLocation(12, 321);
        //     openButton.addActionListener(new ActionListener() {
        //         public void actionPerformed(ActionEvent event) {
        //             // 激甚フラグチェック
        //             if (isGekijin(cp.getOpcSbtCd())) {
        //                 return;
        //             }
        //             // CWK2-0071 SP 追加開始
        //             if (!checkUpperLimitValue()) {
        //                 showLimitErrorDialog();
        //                 return;
        //             }
        //             // CWK2-0071 SP 追加終了
        //             makerOpenButtonActionPerformed();
        //         }
        //     });
        // }
        // IV-V1-2-1 削除終了
        // IV-V1-2-1 変更開始
//        return openButton;
        return null;
        // IV-V1-2-1 変更終了
    }

    /**
     * <p>[概 要] 閉じるボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 閉じるボタン
     */
    private BaseButton getCloseButton() {
        // IV-V1-2-1 削除開始
        // if (closeButton == null) {
        //     closeButton = new BaseButton();
        //     closeButton.setText("閉じる");
        //     closeButton.setLocation(286, 321);
        //     closeButton.addActionListener(new CloseButtonActionAdapter(this));
        // }
        // IV-V1-2-1 削除終了
        // IV-V1-2-1 変更開始
//        return closeButton;
        return null;
        // IV-V1-2-1 変更終了
    }

    /**
     * <p>[概 要] 検索条件入力テキストフィールドを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 検索条件入力テキストフィールド
     */
    private BaseTextField getBaseTextField() {
        // IV-V1-2-1 削除開始
        // if (inputTextField == null) {
        //     inputTextField = new BaseTextField();
        //     inputTextField.setLimitLen(24, false);
        //     inputTextField.setBounds(99, 25, 156, 25);
        //     inputTextField.setEditable(true);
        // }
        // IV-V1-2-1 削除終了
        // IV-V1-2-1 変更開始
//        return inputTextField;
        return null;
        // IV-V1-2-1 変更終了
    }

    /**
     * <p>[概 要] 検索条件パネルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 検索条件パネル
     */
    private BasePanel getSearchPanel() {
        // IV-V1-2-1 削除開始
        // if (searchPanel == null) {
        //     searchPanel = new BasePanel();
        //     searchPanel.setLayout(null);
        //     searchPanel.setBounds(12, 12, 383, 65);
        //     searchPanel.setBorder(new BaseTitledBorder("検索条件"));
        //     searchPanel.add(getBaseTextField(), null);
        //     searchPanel.add(getSearchButton(), null);
        //     makerNmLabel = new BaseLabel();
        //     makerNmLabel.setBounds(25, 27, 120, 40);
        //     makerNmLabel.setText("検索メーカ名：");
        //     jContentPane.add(makerNmLabel, null);
        // }
        // IV-V1-2-1 削除終了
        // IV-V1-2-1 変更開始
//        return searchPanel;
        return null;
        // IV-V1-2-1 変更終了
    }

    /**
     * <p>[概 要] テーブルのインスタンスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return テーブル
     */
    private BaseTable getTable() {
        // IV-V1-2-1 削除開始
        // if (table == null) {
        //     table = new BaseTable();
        //     createTable(table);
        // }
        // IV-V1-2-1 削除終了
        // IV-V1-2-1 変更開始
//        return table;
        return null;
        // IV-V1-2-1 変更終了
    }

    /**
     * <p>[概 要] テーブルのインスタンスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return テーブル
     */
    private BaseTable getTable2() {
        // IV-V1-2-1 削除開始
        // if (table2 == null) {
        //     table2 = new BaseTable();
        //     createTable(table2);
        // }
        // IV-V1-2-1 削除終了
        // IV-V1-2-1 変更開始
//        return table2;
        return null;
        // IV-V1-2-1 変更終了
    }

    /**
     * <p>[概 要] テーブルを作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param target テーブル
     */
    private void createTable(BaseTable target) {
        // IV-V1-2-1 削除開始
//        // 行選択不可
//        target.setSelectionPolicy(JCTableEnum.SELECT_NONE);
//
//        target.setEnabled(true);
//        target.setLocation(102, 80);
//
//        // ヘッダ情報を取得
//        createTableHeader(target);
//
//        // テーブルの高さを設定
//        target.setSize(209, ROW_HEIGHT * (MAX_TABLE_ROW + TABLE_COLUMN_HEDAER.length));
//
//        // 検索結果が存在する場合は、明細行の編集を行う。
//        if (res != null) {
//
//            // 明細行を取得
//            createTableData(target);
//        }
//
//        target.repaint();
//        target.setVisible(true);
        // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] テーブルのヘッダを作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param target テーブル
     */
    private void createTableHeader(BaseTable target) {
        // IV-V1-2-1 削除開始
//        target.getCellAreaHandler().setTableCellInfo(new BaseTableCellInfo());
//
//        // ヘッダ行(複数行のヘッダをグループ化するためにBaseTableRowGroupを用いる)
//        BaseTableRowGroup headerGroup = new BaseTableRowGroup(TABLE_COLUMN_SIZE);
//
//        // ボーダーサイド。
//        int cellBorderSide;
//
//        // セルスタイル
//        BaseCellStyle cellStyle;
//
//        // データ行
//        BaseTableRow tablerow;
//
//        for (int i = 0; i < TABLE_COLUMN_HEDAER.length; i++) {
//
//            // カラム数を指定して、行のインスタンスを作成
//            tablerow = new BaseTableRow(TABLE_COLUMN_SIZE);
//            for (int j = 0; j < TABLE_COLUMN_SIZE; j++) {
//
//                // 高さを決定
//                tablerow.setHeight(ROW_HEIGHT);
//
//                // カラム名称をセット
//                tablerow.setValueAt(TABLE_COLUMN_HEDAER[i][j], j);
//
//                // セルスタイルを作成し以下設定する。
//                cellStyle = new BaseCellStyle();
//
//                // カラムのボーダー設定変数を初期化
//                cellBorderSide = 0;
//
//                // 上下左右のボーダー有り。
//                cellBorderSide = cellBorderSide
//                                | JCTableEnum.BORDERSIDE_LEFT
//                                | JCTableEnum.BORDERSIDE_RIGHT
//                                | JCTableEnum.BORDERSIDE_TOP
//                                | JCTableEnum.BORDERSIDE_BOTTOM;
//
//                // 水平位置を中央に設定
//                cellStyle.setHorizontalAlignment(BaseLabel.CENTER);
//
//                // 垂直位置を中央に設定
//                cellStyle.setVerticalAlignment(BaseLabel.TOP);
//
//                // カラムヘッダセルのボーダーサイド設定
//                cellStyle.setCellBorderSides(cellBorderSide);
//
//                // セルの編集不可に設定。
//                cellStyle.setEditable(false);
//
//                // セルボーダーの参考
//                // くぼんで表示されるボーダーを作成。 JCTableEnum.BORDER_ETCHED_IN
//                // 浮き出して表示されるボーダーを作成。JCTableEnum.BORDER_ETCHED_OUT
//                // 内部のセルおよびラベルがくぼんで表示されるフレームボーダーを作成。 JCTableEnum.BORDER_FRAME_IN
//                // 内部のセルおよびラベルがくぼんで表示されるボーダーを作成。 JCTableEnum.BORDER_IN
//                // 内部のセルおよびラベルが浮き出して表示されるフレームボーダーを作成。 JCTableEnum.BORDER_FRAME_OUT
//                // 内部のセルおよびラベルが浮き出して表示されるボーダーを作成。 JCTableEnum.BORDER_OUT
//                // 凹凸のないフレームボーダーを作成。 JCTableEnum.BORDER_PLAIN
//                // 幅の細いフレームボーダーを作成。 JCTableEnum.BORDER_THIN
//                // フレームボーダーを表示しない（デフォルト）。 JCTableEnum.BORDER_NONE
//
//                // スタイルをセット
//                tablerow.setCellStyleAt(cellStyle, j);
//            }
//
//            // 作成した行をヘッダーに設定
//            headerGroup.addTableRow(tablerow);
//        }
//
//        // カラムの幅を作成。
//        int[] columnWidth = {36, 156};
//        // テーブルにヘッダを追加。
//        target.setColumnHeader(headerGroup, columnWidth);
        // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] テーブルの明細行を作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param target テーブル
     */
    private void createTableData(BaseTable target) {
        // IV-V1-2-1 削除開始
//        // レスポンスＢＯから検索結果レコードを取得
//        ArrayList detailData = res.getResult();
//
//        // ボーダーサイド。
//        int cellBorderSide = 0;
//
//        // セルスタイル
//        BaseCellStyle cellStyle = null;
//
//        // 明細行グループ
//        BaseTableRowGroup rowGroup = null;
//
//        // データ行
//        BaseTableRow tablerow = null;
//
//        // 取得データ
//        HashMap record = null;
//
//        // カラム名称
//        String[] columnName = {null, AllMakerListBO.MAKER_NM_KEY};
//
//        ArrayList tableRows = new ArrayList();
//
//        target.getCellAreaHandler().setTableCellInfo(new BaseTableCellInfo());
//
//        for (int i = 0; i < res.getResultCount(); i++) {
//            // 明細行グループ
//            rowGroup = new BaseTableRowGroup(TABLE_COLUMN_SIZE, MAX_TABLE_ROW, INCREMENT_GAP);
//
//            // カラム数を指定して、行のインスタンスを作成
//            tablerow = new BaseTableRow(TABLE_COLUMN_SIZE);
//            for (int j = 0; j < TABLE_COLUMN_SIZE; j++) {
//
//                // 高さを決定
//                tablerow.setHeight(ROW_HEIGHT);
//
//                // １レコード分のデータを取得
//                record = (HashMap)detailData.get(i);
//
//                // データをセット
//                if (j == 0) {
//                    // １列目だった場合チェックボックスを配置
//                    // チェックボックスを作成。
//                    BaseCheckBox checkBox = new BaseCheckBox();
//                    // チェックボックスを非選択状態に設定
//                    checkBox.setSelected(false);
//                    // チェックボックスを透明化に設定
//                    checkBox.setOpaque(false);
//                    // チェックボックスにアクションを追加
//                    checkBox.addItemListener(new ItemListener() {
//                        public void itemStateChanged(ItemEvent e) {
//                            changeCheckCount(e.getStateChange());
//                        }
//                    });
//                    // サイズを設定
//                    checkBox.setSize(20, 15);
//                    // チェックボックスをリストに格納
//                    checkBoxList.add(checkBox);
//                    // パネルをアイテムに設置
//                    tablerow.setValueAt(checkBox, j);
//
//                } else {
//                    // データをセルにセット
//                    tablerow.setValueAt(record.get(columnName[j]), j);
//                }
//
//                // セルスタイルを作成し以下設定する。
//                cellStyle = new BaseCellStyle();
//
//                // カラムのボーダー設定変数
//                cellBorderSide = 0;
//
//                // 左右のボーダー有り。
//                cellBorderSide = cellBorderSide
//                                | JCTableEnum.BORDERSIDE_LEFT
//                                | JCTableEnum.BORDERSIDE_RIGHT
//                                | JCTableEnum.BORDERSIDE_TOP
//                                | JCTableEnum.BORDERSIDE_BOTTOM;
//
//                // ボーダーサイド設定
//                cellStyle.setCellBorderSides(cellBorderSide);
//
//                // セルの編集可不可設定
//                if (j == 0) {
//                    // チェックボックスの場合はセルの編集を可能にする
//                    cellStyle.setEditable(true);
//
//                } else {
//                    // チェックボックス以外の場合はセルの編集を不可にする
//                    cellStyle.setEditable(false);
//                }
//
//                // セル内のレイアウト
//                if (j == 0) {
//                    // 選択の場合
//                    // 水平位置を中央に設定
//                    cellStyle.setHorizontalAlignment(BaseLabel.CENTER);
//
//                } else {
//
//                    // 水平位置を左に設定
//                    cellStyle.setHorizontalAlignment(BaseLabel.LEFT);
//                }
//                // 垂直位置を中央に設定
//                cellStyle.setVerticalAlignment(BaseLabel.CENTER);
//
//                // セルボーダーの参考
//                // くぼんで表示されるボーダーを作成。 JCTableEnum.BORDER_ETCHED_IN
//                // 浮き出して表示されるボーダーを作成。JCTableEnum.BORDER_ETCHED_OUT
//                // 内部のセルおよびラベルがくぼんで表示されるフレームボーダーを作成。 JCTableEnum.BORDER_FRAME_IN
//                // 内部のセルおよびラベルがくぼんで表示されるボーダーを作成。 JCTableEnum.BORDER_IN
//                // 内部のセルおよびラベルが浮き出して表示されるフレームボーダーを作成。 JCTableEnum.BORDER_FRAME_OUT
//                // 内部のセルおよびラベルが浮き出して表示されるボーダーを作成。 JCTableEnum.BORDER_OUT
//                // 凹凸のないフレームボーダーを作成。 JCTableEnum.BORDER_PLAIN
//                // 幅の細いフレームボーダーを作成。 JCTableEnum.BORDER_THIN
//                // フレームボーダーを表示しない（デフォルト）。 JCTableEnum.BORDER_NONE
//
//                // スタイルをセット
//                tablerow.setCellStyleAt(cellStyle, j);
//            }
//
//            rowGroup.addTableRow(tablerow);
//
//            // テーブルに追加。
//            tableRows.add(rowGroup);
//        }
//        target.addTableRowGroups(tableRows);
        // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] 画面内のコンポーネントを初期状態にします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void initializeComponent() {
        // IV-V1-2-1 削除開始
//        // チェックボックス選択個数を初期化します。
//        checkCount = 0;
//        // チェックボックスリストを初期化します。
//        checkBoxList.clear();
//        // テーブルからすべてのデータを削除します。
//        getTable().removeAllData();
//        // ボタンの状態を初期化します。
//        openButton.setEnabled(false);
        // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] 検索を実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void search() {
        // IV-V1-2-1 削除開始
//        // スレッドの起動
//        // リクエストBOを取得
//        AbstractSupportRequestMsgBO req = getRequest(AbstractSupportRequestMsgBO.DESISION_TYPE_P_1);
//        // 全メーカ検索処理を非同期で行うスレッド
//        SComEventThread thrd = new SComEventThread(this, req);
//        thrd.start();
        // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] メーカ公開設定を実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void makerOpenButtonActionPerformed() {
        // IV-V1-2-1 削除開始
//        // リクエストBOを取得
//        AbstractSupportRequestMsgBO req = getRequest(AbstractSupportRequestMsgBO.DESISION_TYPE_P_2);
//
//        if (cp.getKidoMode() == AllMakerListCP.KIDO_FLG_UPD) {
//            // 発行修正モードで起動された場合はDBアクセスを行なう。
//            SComEventThread thrd = new SComEventThread(this, req);
//            thrd.start();
//        } else {
//            // それ以外（関連付けモード）で起動された場合は公開対象レコードを呼び元に返す。
//            List callBack = ((MakerOpenSetBO)req).getRecordList();
//            // 登録対象リストを呼び元画面に返す。
//            parentFrame.allMakerListCallBack(callBack);
//            // 画面を閉じる
//            closeActionPerformed();
//        }
        // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] リクエストBOに値を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param desisionType メッセージＩＤ
     * @return リクエストメッセージ
     */
    private AbstractSupportRequestMsgBO getRequest(int desisionType) {

        AbstractSupportRequestMsgBO request = null;
        // IV-V1-2-1 削除開始
//        // 実行する機能により作成するBOを切り替える
//        if (desisionType == AbstractSupportRequestMsgBO.DESISION_TYPE_P_1) {
//            // メーカ検索処理の場合
//
//            // リクエストＢＯを作成
//            AllMakerListReqBO req = new AllMakerListReqBO();
//
//            // 処理分岐区分を設定
//            req.setDesisionType(AbstractSupportRequestMsgBO.DESISION_TYPE_P_1);
//
//            // 入力値をＢＯに設定
//            req.setMakerNm(getBaseTextField().getText());
//
//            request = req;
//
//        } else {
//            // メーカ公開処理の場合
//
//            // 登録するレコード
//            HashMap entryRecord = new HashMap();
//            // 登録するレコードのリスト
//            ArrayList entryRecordList = new ArrayList();
//            // 検索結果リスト
//            ArrayList lst = res.getResult();
//
//            // リクエストＢＯを作成
//            MakerOpenSetBO req = new MakerOpenSetBO();
//
//            // 処理分岐区分を設定
//            req.setDesisionType(AbstractSupportRequestMsgBO.DESISION_TYPE_P_2);
//
//            // 対応基本ＩＤを設定
//            req.setTaiouId(cp.getTaiouId());
//            // 登録レコードを作成
//            for (int i = 0; i < checkBoxList.size(); i++) {
//
//                // チェックされたレコードの場合
//                if (((BaseCheckBox)checkBoxList.get(i)).isSelected()) {
//                    // チェックされているレコードと同じインデックスのデータをレスポンスから取り出す
//                    entryRecord = (HashMap)lst.get(i);
//                    // 登録用レコードリストに追加
//                    entryRecordList.add(entryRecord);
//                }
//            }
//            // 登録用リストを設定
//            req.setRecordList(entryRecordList);
//
//            request = req;
//        }
//
//        // 東西ＯＰＣ識別ＣＤをセット
//        request.setOpcSbtCd(cp.getOpcSbtCd());
//        // 送信元機能名をセット
//        request.setSenderFunctionName(FUNCTION_NAME);
//        // 送信元機能IDをセット
//      request.setSenderFunctionName(FUNCTION_ID);
        // IV-V1-2-1 削除終了
        return request;
    }

    /**
     * <p>[概 要] チェックボックス選択個数を更新します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param state チェックボックス選択区分
     */
    private void changeCheckCount(int state) {
         // IV-V1-2-1 削除開始
//        // チェックボックス選択区分の判定
//        if (state == ItemEvent.SELECTED) {
//
//            // 選択の場合
//            checkCount++;
//
//        } else {
//
//            // 非選択の場合
//            checkCount--;
//        }
//
//        // ボタン制御を行う
//        if (checkCount >= 1) {
//            getOpenButton().setEnabled(true);
//        } else {
//            getOpenButton().setEnabled(false);
//        }
        // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] 激甚フラグチェックを行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param opcSbtCd 東西OPC識別コード
     * @return チェック結果
     */
    private boolean isGekijin(int opcSbtCd) {
        // IV-V1-2-1 削除開始
//        if ((opcSbtCd == OpsSbtCdConstants.EAST
//            && ClientCommonInfo.getInstance().getEastOpcSvreFlag() == GekijinFlgConstants.CHANGE_DELIVERY)
//            || (opcSbtCd == OpsSbtCdConstants.WEST
//                && ClientCommonInfo.getInstance().getWestOpcSvreFlag() == GekijinFlgConstants.CHANGE_DELIVERY)) {
//            SimpleDateFormat sdf = new SimpleDateFormat("MM'/'dd' 'HH':'mm");
//            dialog = BaseDialog.createDialog(this,
//                    this.getTitle(),
//                    sdf.format(new Date()),
//                    DialogConstants.BUTTON_KIND_OK,
//                    DialogConstants.MESSAGE_KIND_ERROR,
//                    "CZ00116");
//
//            dialog.showDialog();
//            return true;
//        }
        // IV-V1-2-1 削除終了
        return false;
    }

    // CWK2-0071 SP 追加開始
    /**
     * <p>[概 要] 上限値チェックを行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return チェック結果
     */
    private boolean checkUpperLimitValue() {
        // IV-V1-2-1 削除開始
//        int selection = 0;
//        boolean[] idx = getSelectedIndex();
//        for (int i = 0; i < idx.length; i++) {
//            if (idx[i]) {
//                selection++;
//            }
//        }
//        if (MHH.isDebug()) {
//            MHH.debug("選択数 = " + selection);
//        }
//
//        // 上限値のデフォルト値
//        int limit = DEFAULT_SELECT_UPPER_LIMIT;
//        // 選択数の上限値を取得
//        String str = AdhocConfigMap.get(AdhocConfigMapKeys.SELECT_UPPER_LIMIT_VALUE);
//        if (str != null) {
//            limit = Integer.parseInt(str);
//        }
//
//        if (MHH.isDebug()) {
//            MHH.debug("選択数の上限値 = " + limit);
//        }
//
//        // 選択数が上限値を超えた場合
//        if (selection > limit) {
//            return false;
//        }
        // IV-V1-2-1 削除終了
        return true;
    }

    /**
     * <p>[概 要] 上限値エラーダイアログの表示を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void showLimitErrorDialog() {
        // IV-V1-2-1 削除開始
//        // 選択数の上限値を取得
//        String limit = AdhocConfigMap.get(AdhocConfigMapKeys.SELECT_UPPER_LIMIT_VALUE);
//        if (limit == null) {
//            limit = String.valueOf(DEFAULT_SELECT_UPPER_LIMIT);
//        }
//        SimpleDateFormat sdf = new SimpleDateFormat("MM'/'dd' 'HH':'mm");
//
//        BaseDialog errorDialog = BaseDialog.createDialog(this,
//                this.getTitle(),
//                sdf.format(new Date()),
//                DialogConstants.BUTTON_KIND_OK,
//                DialogConstants.MESSAGE_KIND_WARNING,
//                SELECT_UPPER_LIMIT_ERROR,
//                new String[]{limit});
//
//        errorDialog.showDialog();
        // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] 選択状態リストを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 選択状態
     */
    private boolean[] getSelectedIndex() {
        // IV-V1-2-1 削除開始
        // boolean[] selList = new boolean[checkBoxList.size()];
        // for (int i = 0; i < checkBoxList.size(); i++) {
        //     BaseCheckBox checkBox = (BaseCheckBox) checkBoxList.get(i);
        //     selList[i] = checkBox.isSelected();
        // }
        // IV-V1-2-1 削除終了
        // IV-V1-2-1 変更開始
//        return selList;
        return null;
        // IV-V1-2-1 変更終了
    }
    // CWK2-0071 SP 追加終了
}

/*
 * $Log: AllMakerListCL.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */
