package jp.co.ntt_f.ops.client.operation.test.systemalarmtest.systemalarmtest;

import java.awt.Dimension;
import java.awt.Insets;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.ComponentAdapter;
import java.awt.event.ComponentEvent;
// v3_1-56 追加開始
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
// v3_1-56 追加終了
import java.lang.reflect.InvocationTargetException;
// v3_1-56 追加開始
import java.text.ParseException;
import java.text.SimpleDateFormat;
// v3_1-56 追加終了
import java.util.ArrayList;
// v3_1-56 削除行
//import java.util.Arrays;
// v3_1-56 追加行
import java.util.Calendar;
import java.util.Collections;
import java.util.Comparator;
// v3_1-56 追加開始
import java.util.Date;
import java.util.HashSet;
// v3_1-56 追加終了
import java.util.List;
import javax.swing.BorderFactory;
import javax.swing.SwingUtilities;
import javax.swing.WindowConstants;
import javax.swing.border.BevelBorder;
// v3_1-56 追加行
import javax.swing.border.EtchedBorder;
import javax.swing.JTextField;
//IV-V1-2-1 削除開始
// import com.klg.jclass.table.JCCellRange;
// import com.klg.jclass.table.JCTableEnum;
//IV-V1-2-1 削除終了

// v3_1-56 削除行
//import jp.co.ntt_f.ops.base.util.log.FatalErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.client.base.gui.adapter.ContentPaneComponentAdapter;
// v3_1-56 追加行
import jp.co.ntt_f.ops.client.common.constants.ClientCommonPathConstants;
import jp.co.ntt_f.ops.client.common.constants.DialogConstants;
// v3_1-56 削除行
//import jp.co.ntt_f.ops.client.common.util.misc.FileNameMaker;
import jp.co.ntt_f.ops.client.operation.base.AbstractOperationFrame;
// v3_1-56 削除行
//import jp.co.ntt_f.ops.client.base.control.ClientCommonInfo;
import jp.co.ntt_f.ops.client.base.gui.adapter.CloseButtonActionAdapter;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseButton;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseCheckBox;
// v3_1-56 追加行
// IV-V1-2-1 修正行
//import jp.co.ntt_f.ops.client.base.gui.widgets.BaseCalendarPanel;
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.BaseCalendarPanel;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseDialog;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseFocusTraversalPolicy;
import jp.co.ntt_f.ops.client.base.gui.widgets.BasePanel;
//IV-V1-2-1 修正開始
//import jp.co.ntt_f.ops.client.base.gui.widgets.BaseTable;
//import jp.co.ntt_f.ops.client.base.gui.widgets.BaseTableCellInfo;
//import jp.co.ntt_f.ops.client.base.gui.widgets.BaseTableRow;
//import jp.co.ntt_f.ops.client.base.gui.widgets.BaseTableRowGroup;
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.BaseTable;
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.BaseTableCellInfo;
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.BaseTableRow;
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.BaseTableRowGroup;
//IV-V1-2-1 修正終了
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseTextField;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseTitledBorder;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseLabel;
//IV-V1-2-1 修正行
//import jp.co.ntt_f.ops.client.base.gui.widgets.IBaseTableRow;
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.IBaseTableRow;
import jp.co.ntt_f.ops.client.base.util.ClientUtil;
// v3_1-56 削除開始
//import jp.co.ntt_f.ops.client.base.util.CsvHelper;
//import jp.co.ntt_f.ops.client.base.util.CsvHelperException;
// v3_1-56 削除終了
// v3_2-365 追加行
import jp.co.ntt_f.ops.client.common.util.misc.SpecialtyInfoDispUtil;
import jp.co.ntt_f.ops.client.support.general.bilsrch.bilsrch.BilDataCP;
import jp.co.ntt_f.ops.client.support.general.bilsrch.bilsrch.BilSrchCL;
import jp.co.ntt_f.ops.client.support.general.bilsrch.bilsrch.BilSrchCP;
import jp.co.ntt_f.ops.client.support.general.bilsrch.bilsrch.IBilSrchCallBack;
import jp.co.ntt_f.ops.client.support.general.sort.sort.ISortCondInputCallBack;
import jp.co.ntt_f.ops.client.support.general.sort.sort.SortCondInputCL;
import jp.co.ntt_f.ops.client.support.general.sort.sort.SortCondInputCP;
// v3_1-56 追加開始
import jp.co.ntt_f.ops.common.constants.HeHuFlgConstants;
import jp.co.ntt_f.ops.common.constants.KeihoDtSbtFlgConstants;
// v3_1-56 追加終了
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
// v3_1-56 追加行
import jp.co.ntt_f.ops.message.cs.test.systemalarmtest.systemalarmtest.BilInfoBO;
import jp.co.ntt_f.ops.message.cs.test.systemalarmtest.systemalarmtest.InfoTransEquipInfoGetReplyMsgBO;
// v3_1-56 追加行
import jp.co.ntt_f.ops.message.cs.test.systemalarmtest.systemalarmtest.KeihorInfoBO;
import jp.co.ntt_f.ops.message.cs.test.systemalarmtest.systemalarmtest.SystemAlarmTestInitInfoGetReplyMsgBO;
import jp.co.ntt_f.ops.message.cs.test.systemalarmtest.systemalarmtest.InfoTransEquipInfoBO;
import jp.co.ntt_f.ops.message.cs.test.systemalarmtest.systemalarmtest.ServcntInfoBO;
// v3_1-56 追加開始
import jp.co.nttcom.parts.io.ComwareConfigAccessException;
import jp.co.nttcom.parts.io.ConfigInformation;
import jp.co.nttcom.parts.io.ConfigManager;
// v3_1-56 追加終了
import jp.co.nttcom.parts.io.MessageHandlingHelper;


/**
 * <p>[概 要] システム警報試験画面です。</p>
 * <p>[詳 細] このクラスにコールバック機能はありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] JDK 21.0.8, Raspberry 1.4.1, JClass 6.3</p>
 * <p>[履 歴] 2006/07/27 CWK2-0054MA 対応。</p>
 * <p>[履 歴] 2007/01/12 v2_2-49 変更</p>
 * <p>[履 歴] 2007/11/08 v3_1-56 変更</p>
 * <p>[履 歴] 2008/02/15 CW31-0173 SI 修正</p>
 * <p>[履 歴] 2026/02/26 IV-V1-2-1 削除</p>
 * <p>Copyright(c) 2005,2027 NTT Anode Energy Corporation. All rights reserved.</p>
 * <p>$Revision$</p>
 * @author 鎌田 佳代子
 * @author 2006/07/27 伊藤 正顕 CWK2-0054MA 故障修正
 * @author 2007/01/12 服部 俊平 v2_2-49 変更
 * @author 2007/11/08 原口 雅則 v3_1-56 変更
 * @author 2008/02/15 原口 雅則 CW31-0173 SI 修正
 * @author 2026/02/26 竹村 昇丸 IV-V1-2-1 削除
 */
public final class SystemAlarmTestCL extends AbstractOperationFrame implements
// v3_1-56 変更開始
//        ISortCondInputCallBack, IBilSrchCallBack {
        ISortCondInputCallBack,
        IBilSrchCallBack,
        ISystemAlarmTestFileChooserCallBack {
// v3_1-56 変更終了

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id$";

    /**
     * デバッグログを出力するための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
                    .getMessageHandlingHelper(SystemAlarmTestCL.class);

    /**
     * 機能ＩＤです。
     */
    static final String FUNCTION_ID = "E010100";

    /**
     * 機能名です。
     */
    static final String FUNCTION_NAME = "システム警報試験";

    /**
     * 機能ＩＤです。
     */
    static final String PROCESS_ID = "E0101";

    /**
     * 試験中止のメッセージＩＤです。
     */
    private static final String MESSAGE_ID_TEST_CANCEL = "CE01007";

    // v3_1-56 削除開始
    ///**
    // * ファイル出力失敗の場合のメッセージＩＤです。
    // */
    //private static final String MESSAGE_ID_OUTPUT_EXCEPTION = "CZ00112";
    // v3_1-56 削除終了

    // v3_1-56 削除開始
    ///**
    // * CSVファイルのヘッダ行サイズです。
    // */
    //private static final int CSV_HEADER_ROW_SIZE = 4;
    // v3_1-56 削除終了

    // v3_1-56 削除開始
    ///**
    // * CSVファイルのヘッダデータです。
    // */
    //private static final String[] CSV_HEDAER = {"エリア", "県域", "サービスセンタ", "ビルランク", "ビル", "ビル読み仮名", "ビル資産管理会社"};
    // v3_1-56 削除終了

    // v3_1-56 削除開始
    ///**
    // * CSVファイルの明細行ヘッダデータです。
    // */
    //private static final String[] CSV_DETAIL_HEDAER = {"ビルランク", "ビル", "ビル読み仮名", "ビル資産管理会社", "フロア",
    //        "設備名（共有）", "設備名（個別）", "号器", "Ｍ系ＭＪ試験結果", "Ｍ系ＭＮ試験結果",
    //        "Ｂ系ＭＪ試験結果", "Ｂ系ＭＮ試験結果", "Ｍ系ＳＭＪ", "Ｍ系ＭＪ", "Ｍ系停電", "Ｍ系ＭＮ",
    //        "Ｂ系ＭＪ", "Ｂ系ＭＮ", "試験状態", "試験実施日時"};
    // v3_1-56 削除終了

    /**
     * 検索ボタン（ビル検索）です。
     */
    private BaseButton buttonBilSrch = null;

    /**
     * 全選択ボタンです。
     */
    private BaseButton buttonAllSelect = null;

    /**
     * 全解除ボタンです。
     */
    private BaseButton buttonAllCancel = null;

    /**
     * 並べ替えボタンです。
     */
    private BaseButton buttonSort = null;

    /**
     * EXCEL出力ボタンです。
     */
    private BaseButton buttonFileOutput = null;

    /**
     * 実行ボタンです。
     */
    private BaseButton buttonExecute = null;

    /**
     * 中止ボタンです。
     */
    private BaseButton buttonCancel = null;

    /**
     * 一時停止／再開ボタンです。
     */
    private BaseButton buttonStopResume = null;

    /**
     * 閉じるボタンです。
     */
    private BaseButton buttonClose = null;

    /**
     * コンテントペインです。
     */
    private BasePanel jContentPane = null;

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
     * 実施／表示ＲＥ数ラベルです。
     */
    private BaseLabel labelJissiHyoujiReNum = null;

    /**
     * メッセージ表示欄です。
     */
    private BaseLabel labelMessage = null;

    /**
     * ビル情報パネルです。
     */
    private BasePanel panelBillInfo = null;

    /**
     * テーブルパネルです。
     */
    private BasePanel tablePanel = null;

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
     * 実施／表示ＲＥ数テキストフィールドです。
     */
    private BaseTextField textFieldJissiHyoujiReNum = null;

    /**
     * システム警報試験ヘッダテーブルです。
     */
    private BaseTable columnHeaderTable = null;

    /**
     * システム警報試験テーブル 1 です。
     */
    private BaseTable systemAlarmTestTable1 = null;

    /**
     * システム警報試験テーブル 2 です。
     */
    private BaseTable systemAlarmTestTable2 = null;

    /**
     * 並べ替え画面遷移パラメータです。
     */
    private SortCondInputCP sortCondInputCP = null;

    /**
     * テーブル行並べ替え比較関数です。
     */
    // v3_1-56 変更行
    //private Comparator tableComparator;
    private Comparator tableComparator = null;

    /**
     * チェックボックス選択数です。
     */
    private int selectedNum = 0;

    /**
     * 初期情報です。
     */
    // v3_1-56 変更行
    //private SystemAlarmTestInitInfoGetReplyMsgBO initInfo;
    private SystemAlarmTestInitInfoGetReplyMsgBO initInfo = null;

    /**
     * ビル検索結果です。
     */
    // v3_1-56 変更行
    //private BilDataCP bilDataCP;
    private BilDataCP bilDataCP = null;

    /**
     * ビル情報です。
     */
    // v3_1-56 変更行
    //private BilInfoBO bilInfoBO;
    private BilInfoBO bilInfoBO = null;

    /**
     * 情報転送装置情報件数です。
     */
    private int infoTransEquipInfoNum = 0;

    /**
     * 初期フラグです。
     */
    private boolean initFlg = true;

    /**
     * 中止フラグです。
     */
    private boolean cancelFlg = false;

    /**
     * 一時停止／再開フラグです。
     */
    private boolean stopResumeFlg = false;

    //CWK2-0054MA 追加開始
    /**
     * ビル検索画面です。
     */
    private BilSrchCL bilSrchCL = null;
    //CWK2-0054MA 追加終了

    // v3_1-56 追加開始
    /**
     * 警報読込パネルです。
     */
    private BasePanel panelReadInfo = null;

    /**
     * 試験対象外は表示しないチェックボックスです。
     */
    private BaseCheckBox checkboxNonDisp = null;

    /**
     * M/Bの警報通知があったREは試験をスキップするチェックボックスです。
     */
    private BaseCheckBox checkboxSkip = null;

    /**
     * カレンダーパネルです。
     */
    private BaseCalendarPanel calendar = null;

    /**
     * "～本日までの" ラベルです。
     */
    private BaseLabel labelUntilToday = null;

    /**
     * TBSE-B情報読込ボタンです。
     */
    private BaseButton buttonReadTBSEB = null;

    /**
     * クリアボタンです。
     */
    private BaseButton buttonClear = null;

    /**
     * クリアボタン押下フラグです。
     */
    private boolean clearFlg = false;

    /**
     * 実施ＲＥ数です。
     */
    private int execReNum = NullValueConstants.INT_NULL;

    /**
     * オペレータ入力フラグです。
     */
    private boolean operInFlg = false;

    /**
     * 設定日付です。
     */
    private String setDate = null;

    /**
     * TBSE-B情報読込ボタン押下時の入力日付です。
     */
    private String readInDate = null;
    // v3_1-56 追加終了

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] この機能はコンテキストメニューからのみ遷移するので
     *            可視性をデフォルトにしています。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public SystemAlarmTestCL() {

        // v3_2-365 修正行
        //super(true, true, 1015);
        super(true, true, 1100);

        initialize();
    }

    /**
     * <p>[概 要] 初期処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void initialize() {

        //IV-V1-2-1 削除開始
//        this.setFunctionId(FUNCTION_ID);
//        this.setTitle(FUNCTION_NAME);
//
//        super.setDefaultCloseOperation(WindowConstants.DO_NOTHING_ON_CLOSE);
//        // v3_2-365 修正行
//        //this.setBounds(ClientUtil.getKeepRectangle(FUNCTION_ID, 1015, 640));
//        this.setBounds(ClientUtil.getKeepRectangle(FUNCTION_ID, 1100, 700));
//
//        this.setContentPane(getJContentPane());
//
//        BaseFocusTraversalPolicy policy = new BaseFocusTraversalPolicy();
//        policy.addOrderComponent(getButtonBilSrch());
//        // v3_1-56 追加開始
//        policy.addOrderComponent(getCalendar().getDateTxtFld());
//        policy.addOrderComponent(getCalendar().getCalendarBtn());
//        policy.addOrderComponent(getButtonReadTBSEB());
//        policy.addOrderComponent(getButtonClear());
//        policy.addOrderComponent(getCheckBoxSkip());
//        // v3_1-56 追加終了
//        policy.addOrderComponent(getButtonAllSelect());
//        policy.addOrderComponent(getButtonAllCancel());
//        policy.addOrderComponent(getButtonSort());
//        policy.addOrderComponent(getButtonFileOutput());
//        // v3_1-56 追加行
//        policy.addOrderComponent(getCheckBoxNonDisp());
//        policy.addOrderComponent(getButtonExecute());
//        policy.addOrderComponent(getButtonCancel());
//        policy.addOrderComponent(getButtonStopResume());
//        policy.addOrderComponent(getButtonClose());
//        this.setFocusTraversalPolicy(policy);
        //IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] 画面終了時に呼ばれます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public void closeActionPerformed() {

        //IV-V1-2-1 削除開始
//        if (MHH.isDebug()) {
//            MHH.debug("画面終了されます");
//        }
//
//        if (this.getButtonClose().isEnabled()) {
//            // 画面終了
//            this.dispose();
//            // 中止フラグをON
//            this.cancelFlg = true;
//        }
        //IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] ダイアログのボタンが押下されたときのアクションを行います。</p>
     * <p>[詳 細] 何も行いません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param answer ボタン押下結果
     */
    public void receiveDialogAnswer(int answer) {

        //IV-V1-2-1 削除開始
//        if (initFlg) {
//            // 初期表示時のみ画面終了
//            this.dispose();
//            return;
//        }
//
//        // v3_1-56 追加開始
//        if (clearFlg) {
//            // クリアボタン押下時
//
//            if (MHH.isDebug()) {
//                MHH.debug("クリアボタン押下：" + answer);
//            }
//
//            if (answer == DialogConstants.YES_OPTION) {
//                // 「はい」押下時
//
//                // システム警報試験画面からスナップを取得
//                List tableRowList = getVisibleTable().getSnapShotGroupRowList();
//                int size = tableRowList.size();
//                for (int i = 0; i < size; i++) {
//                    SystemAlarmTestTableRow row = (SystemAlarmTestTableRow) tableRowList.get(i);
//                    // 警報通知情報のクリア
//                    row.clearAlarmNotice();
//                    // TBSE-B情報読込日のクリア
//                    readInDate = null;
//                }
//                // テーブル再描画
//                getVisibleTable().repaint();
//            }
//            // 「いいえ」押下時は何もしないため、そのまま処理終了
//            clearFlg = false;
//            return;
//        }
//        // ↓ たぶん下は使われていないと思うが、念のため残しておく
//        // v3_1-56 追加終了
//
//        // システム警報試験続行確認ダイアログの場合
//        if (answer == DialogConstants.YES_OPTION) {
//            // 「はい」押下の場合
//            List list = getVisibleTable().getSnapShotGroupRowList();
//            // 試験実施制御処理を実行
//            SystemAlarmTestActCtrlEventThread eventThread
//                    = new SystemAlarmTestActCtrlEventThread(this, list, false);
//            eventThread.start();
//
//        } else if (answer == DialogConstants.NO_OPTION) {
//            // 「いいえ」押下の場合
//            // 選択チェックボックスを活性に設定
//            setEnabledSelChkBox(true);
//            // メッセージを表示
//            setMessage(MessageHandlerUtil.getMessage(MESSAGE_ID_TEST_CANCEL, null));
//            // ボタンの活性状態を設定
//            setEnabledButton(2);
//            // 実行ボタンにフォーカス移動
//            getButtonExecute().requestFocus();
//            // テーブル再描画
//            getVisibleTable().repaint();
//        }
        //IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] 画面の初期要求処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public void displaySystemAlarmTest() {

        //IV-V1-2-1 削除開始
//        InitInfoGetCtrlEventThread eventThread = new InitInfoGetCtrlEventThread(this);
//        eventThread.start();
        //IV-V1-2-1 削除終了
    }


    /**
     * <p>[概 要] メッセージパネル（ステータスパネル）へ表示する文字列を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newText メッセージパネル（ステータスパネル）へ表示する文字列
     */
    void setMessage(String newText) {

        //IV-V1-2-1 削除開始
//        if (newText != null) {
//            labelMessage.setText(newText);
//        }
        //IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] ビル検索画面から遷移パラメータを受けます。</p>
     * <p>[詳 細] java.lang.List のエレメントのインスタンスは BilDataCP です。</p>
     * <p>[備 考] 特にありません。</p>
     * @param parameters ビル検索画面から受け取った遷移パラメータ
     */
    public void bilSrchCallBack(List parameters) {

        //IV-V1-2-1 削除開始
//        if (parameters != null && parameters.size() == 1) {
//
//            bilDataCP = (BilDataCP) parameters.get(0);
//            if (MHH.isDebug()) {
//                MHH.debug("ビル検索から結果を受け取りました 結果[" + bilDataCP.toString() + "]");
//            }
//
//            // v3_1-56 追加開始
//            // 日付変更チェックを行う
//            if (bilDataCP.getBillId() == null) {
//                // ＳＣが選択されている場合
//
//                if ("".equals(calendar.getDate())) {
//                    // 日付テキストフィールドが未設定の場合
//
//                    // オペレータ入力フラグをＯＦＦに設定する
//                    operInFlg = false;
//                    // 設定日付を未設定にする
//                    setDate = null;
//
//                } else {
//                    // 日付テキストフィールドが設定されている場合
//
//                    if (operInFlg) {
//                        // オペレータ入力フラグがＯＮの場合
//
//                        // 設定日付を更新する
//                        setDate = calendar.getDate();
//
//                    } else {
//                        // オペレータ入力フラグがＯＦＦの場合
//
//                        if ((setDate == null && !calendar.getDate().equals(""))
//                                || !setDate.equals(calendar.getDate())) {
//                            // 設定日付 ≠ 日付テキストフィールドの場合
//
//                            // オペレータ入力フラグをＯＮに設定する
//                            operInFlg = true;
//                            // 設定日付に日付テキストフィールドの内容を設定する
//                            setDate = calendar.getDate();
//                        }
//                    }
//                }
//
//            } else {
//                // ビルが選択されている場合
//
//                // オペレータ入力フラグをＯＦＦに設定する
//                operInFlg = false;
//                // 設定日付を未設定にする
//                setDate = null;
//            }
//            if (MHH.isDebug()) {
//                MHH.debug("オペレータ入力フラグ = " + operInFlg);
//                MHH.debug("設定日付 = " + setDate);
//            }
//
//            // 表示されているビル・サービスセンタとビル検索画面から返却された情報を比較し
//            // 変更がなければ以降の処理は不要
//            if (!checkParameter(bilInfoBO, bilDataCP)) {
//                if (MHH.isDebug()) {
//                    MHH.debug("変更無しのため処理終了");
//                }
//                this.show();
//                return;
//            }
//            // v3_1-56 追加終了
//
//            bilInfoBO = new BilInfoBO();
//            bilInfoBO.setSitenCd(bilDataCP.getSitenCd());
//            bilInfoBO.setSitenNm(bilDataCP.getSitenNm());
//            bilInfoBO.setEigyoCd(bilDataCP.getEigyoCd());
//            bilInfoBO.setEigyoNm(bilDataCP.getEigyoNm());
//            bilInfoBO.setScCd(bilDataCP.getScCd());
//            bilInfoBO.setScNm(bilDataCP.getScNm());
//            bilInfoBO.setBillId(bilDataCP.getBillId());
//            bilInfoBO.setBlrankCd(bilDataCP.getBillRank());
//            bilInfoBO.setBlrankNm(bilDataCP.getBillRankName());
//            bilInfoBO.setBillNm(bilDataCP.getBillNm());
//            bilInfoBO.setBillKnm(bilDataCP.getBillKnm());
//            bilInfoBO.setSisnkaiBiCd(bilDataCP.getSisnkaiCd());
//            bilInfoBO.setSisnkaiNm(bilDataCP.getSisnkaiNm());
//
//            // ビルパネルを更新
//            this.updateBillPanel(bilInfoBO);
//            this.getTextFieldJissiHyoujiReNum().setText("");
//
//            // v3_1-56 追加開始
//            // 日付テキストフィールドをクリア
//            getCalendar().getDateTxtFld().setText("");
//            // チェックボックスの選択を解除
//            getCheckBoxNonDisp().setSelected(false);
//            getCheckBoxSkip().setSelected(false);
//            // v3_1-56 追加終了
//
//            // ボタンの活性状態を設定
//            setEnabledButton(4);
//            // 情報転送装置情報件数を０件に設定
//            setInfoTransEquipInfoNum(0);
//            labelMessage.setText("");
//            getVisibleTable().removeAllData();
//
//            // 検索ボタンのイベント処理を非同期で行うスレッド
//            SrchButtonPushCtrlEventThread thrd = new SrchButtonPushCtrlEventThread(
//                this, bilDataCP);
//            thrd.start();
//        }
//
//        this.show();
        //IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] ビル情報とビル検索結果の比較を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2007/11/08 v3_1-56 追加</p>
     * @param bo ビル情報
     * @param cp ビル検索結果
     * @return 情報取得する場合 true、情報取得しない場合 false
     */
    private boolean checkParameter(BilInfoBO bo, BilDataCP cp) {

        //IV-V1-2-1 削除開始
//        // デフォルトは「情報取得する」
//        boolean checkFlg = true;
//
//        // CW31-0173 SI 追加開始
//        // 再読込判定
//        if (judgeReload()) {
//            return checkFlg;
//        }
//        // CW31-0173 SI 追加終了
//
//        if (bo != null) {
//
//            if (bo.getBillId() == null) {
//                // 表示されている試験単位：ＳＣ
//
//                if (cp.getBillId() == null) {
//                    // ＳＣを選択
//
//                    if (bo.getScCd() == cp.getScCd()) {
//                        // 同一ＳＣを選択
//                        checkFlg = false;
//                    }
//                }
//            } else {
//                // 表示されている試験単位：ビル
//
//                if (cp.getBillId() != null) {
//                    // ビルを選択
//
//                    if (bo.getBillId().equals(cp.getBillId())) {
//                        // 同一ビルを選択
//                        checkFlg = false;
//                    }
//                }
//            }
//        }
        //IV-V1-2-1 削除終了
        //IV-V1-2-1 修正行
        //return checkFlg;
        return false;
    }

    /**
     * <p>[概 要] ビル検索ボタン押下のアクションイベントの処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param event アクションイベント
     */
    private void buttonBilSrchActionPerformed(ActionEvent event) {

        //IV-V1-2-1 削除開始
//        //CWK2-0054MA 追加開始
//        // ビル検索画面が表示可能かを判定します。
//        if (bilSrchCL != null && bilSrchCL.isDisplayable()) {
//            return;
//        }
//        //CWK2-0054MA 追加終了
//
//        // ビル検索画面へのパラメータインスタンスを生成
//        BilSrchCP bilSrchCP = new BilSrchCP();
//
//        // 東西ＯＰＣ判別フラグ（４：基本エリア）を設定
//        bilSrchCP.setWeOpcFlg(4);
//
//        // 選択数判別フラグ（０：単一行）を設定
//        bilSrchCP.setChoiceSelectedFlg(BilSrchCP.SELECTION_MODE_SINGLE);
//
//        // 業拡判断フラグ（０：業拡対応なし）を設定
//        bilSrchCP.setGyokakuFlg(BilSrchCP.GYOKAKU_MODE_OFF);
//
//        // 必須選択項目（１：ＳＣ）を設定
//        bilSrchCP.setSelectItemDivision(BilSrchCP.SELECTITEMDIVISION_SC);
//
//        if (bilInfoBO != null) {
//            // ブロック支店ＣＤを設定
//            bilSrchCP.setSitenCd(bilInfoBO.getSitenCd());
//            // ブロック支店名称を設定
//            bilSrchCP.setSitenNm(bilInfoBO.getSitenNm());
//            // 県域支店ＣＤを設定
//            bilSrchCP.setEigyoCd(bilInfoBO.getEigyoCd());
//            // 県域支店名称を設定
//            bilSrchCP.setEigyoNm(bilInfoBO.getEigyoNm());
//            // サービスセンタＣＤを設定
//            bilSrchCP.setScCd(bilInfoBO.getScCd());
//            // サービスセンタ名称を設定
//            bilSrchCP.setScNm(bilInfoBO.getScNm());
//            //v2_2-49 削除開始
//            //// 資産管理会社ＣＤを設定
//            //bilSrchCP.setSisnkaiCd(bilInfoBO.getSisnkaiBiCd());
//            //// 資産管理会社名称を設定
//            //bilSrchCP.setSisnkaiNm(bilInfoBO.getSisnkaiNm());
//            //// ビルＩＤを設定
//            //bilSrchCP.setBillId(bilInfoBO.getBillId());
//            //// ビル名称を設定
//            //bilSrchCP.setBillNm(bilInfoBO.getBillNm());
//            //v2_2-49 削除終了
//        }
//
//        if (MHH.isDebug()) {
//            MHH.debug("ビル検索画面へのパラメータ [" + bilSrchCP + "]");
//        }
//
//        // ビル検索画面を生成
//        //CWK2-0054MA 修正開始
//        //BilSrchCL bilSrchCL = new BilSrchCL(this);
//        bilSrchCL = new BilSrchCL(this);
//        //CWK2-0054MA 修正終了
//        // ビル検索画面を表示
//        bilSrchCL.setVisible(true);
//        // ビル検索画面に遷移パラメータ情報を譲渡
//        bilSrchCL.receiveParentParameter(bilSrchCP);
//        // ビル検索画面の初期情報表示処理を実行
//        bilSrchCL.displayBilSrch();
        //IV-V1-2-1 削除終了

    }

    /**
     * <p>[概 要] 全選択ボタンのアクションを行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param event アクションイベント
     */
    private void buttonAllSelectActionPerformed(ActionEvent event) {

        //IV-V1-2-1 削除開始
//        if (infoTransEquipInfoNum == 0) {
//            return;
//        }
//
//        // v3_1-56 追加開始
//        int dispRe = calcDispRe();
//        if (dispRe == 0) {
//            return;
//        }
//        selectedNum = dispRe;
//        // v3_1-56 追加終了
//
//        // 選択チェックボックスを全選択
//        setSelectedSelChkBox(true);
//
//        // テーブル再描画
//        getVisibleTable().repaint();
//
//        // v3_1-56 削除行
//        //selectedNum = infoTransEquipInfoNum;
//
//        if (getButtonStopResume().getText().equals("一時停止")) {
//            // 一時停止／再開ボタンのラベルが"一時停止"の場合
//            // 実行ボタン活性
//            getButtonExecute().setEnabled(true);
//        } else {
//            // 一時停止／再開ボタンのラベルが"再開"の場合
//            // 再開ボタン活性
//            getButtonStopResume().setEnabled(true);
//        }
        //IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] 全解除ボタンのアクションを行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param event アクションイベント
     */
    private void buttonAllCancelActionPerformed(ActionEvent event) {

        //IV-V1-2-1 削除開始
//        if (infoTransEquipInfoNum == 0) {
//            return;
//        }
//
//        // 選択チェックボックスを全解除
//        setSelectedSelChkBox(false);
//
//        // v3_1-56 追加開始
//        if (checkboxNonDisp.isSelected()) {
//            // 「試験対象外は表示しない」選択状態の場合
//
//            // 試験対象外は表示しない場合の行の非表示は
//            // SystemAlarmTestTableRow.setSelectedSelChkBox で行っているため、ここでは処理しない
//
//            // 実施／表示ＲＥ数を更新
//            getTextFieldJissiHyoujiReNum().setText(createJissiHyoujiReNum());
//        }
//        // v3_1-56 追加終了
//
//        // テーブル再描画
//        getVisibleTable().repaint();
//
//        selectedNum = 0;
//
//        if (getButtonStopResume().getText().equals("一時停止")) {
//            // 一時停止／再開ボタンのラベルが"一時停止"の場合
//            // 実行ボタン非活性
//            getButtonExecute().setEnabled(false);
//        } else {
//            // 一時停止／再開ボタンのラベルが"再開"の場合
//            // 再開ボタン非活性
//            getButtonStopResume().setEnabled(false);
//        }
        //IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] 並べ替え条件入力画面へ譲渡する遷移パラメータ情報を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 並べ替え条件入力画面へ譲渡する遷移パラメータ情報
     */
    public SortCondInputCP getSortCondInputCP() {

        //IV-V1-2-1 削除開始
//        // 遷移パラメータ情報がない場合
//        if (sortCondInputCP == null) {
//            // 遷移パラメータ情報を生成
//            sortCondInputCP = new SortCondInputCP();
//        }
        //IV-V1-2-1 削除終了
        //IV-V1-2-1 修正行
        //return sortCondInputCP;
        return null;
    }

    /**
     * <p>[概 要] 並べ替え条件入力画面から遷移パラメータ情報を受けます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSortCondInputCP 並べ替え条件入力画面から受け取った遷移パラメータ情報
     */
    public void sortCondInputCallBack(SortCondInputCP newSortCondInputCP) {

        //IV-V1-2-1 削除開始
//        // 前回の遷移パラメータ情報と同じ場合
//        if (!newSortCondInputCP.hasChanged()) {
//            return;
//        }
//        // 並べ替え条件入力画面から受け取った遷移パラメータ情報を設定
//        this.sortCondInputCP = newSortCondInputCP;
//        tableComparator = TableRowComparator.createComparator(sortCondInputCP);
//        if (MHH.isDebug()) {
//            MHH.debug("テーブルの並べ替えを行います1");
//        }
//
//        new SortEventThread(this).start();
        //IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] 並べ替えボタンのアクションを行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param event アクションイベント
     */
    private void buttonSortActionPerformed(ActionEvent event) {

        //IV-V1-2-1 削除開始
//        if (infoTransEquipInfoNum == 0) {
//            return;
//        }
//
//        SortCondInputCL sortCondInputCL = new SortCondInputCL(this,
//                TableRowComparator.SORT_ITEM);
//        sortCondInputCL.displaySortCondInput();
        //IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] EXCEL出力ボタンのアクションを行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param event アクションイベント
     */
    private void buttonFileOutputActionPerformed(ActionEvent event) {

        //IV-V1-2-1 削除開始
//        // v3_1-56 変更開始
//        //try {
//        //    String fileName = FileNameMaker.makeCsvFileName(FUNCTION_NAME);
//        //    CsvHelper.saveFile(createCsvList(), this, fileName);
//        //
//        //} catch (CsvHelperException e) {
//        //
//        //    // システム異常ログを出力
//        //    FatalErrorLogHelper logHelper = new FatalErrorLogHelper();
//        //    logHelper.setExecutorName(FUNCTION_NAME);
//        //    logHelper.setUserId((ClientCommonInfo.getInstance()).getUserId());
//        //    logHelper.setMessageId(MESSAGE_ID_OUTPUT_EXCEPTION);
//        //    logHelper.setException(e);
//        //    logHelper.writeLog();
//        //
//        //    BaseDialog dialog = BaseDialog.createDialog(this, FUNCTION_NAME,
//        //        (String) null, DialogConstants.BUTTON_KIND_OK,
//        //        DialogConstants.MESSAGE_KIND_ERROR, MESSAGE_ID_OUTPUT_EXCEPTION);
//        //
//        //    dialog.showDialog();
//        //}
//
//        // 日付の入力・有効範囲チェックを行う
//        // チェックエラーの場合、処理を中断する
//        if (!checkInputDate()) {
//            return;
//        }
//
//        // Excel出力のためのイベントスレッド起動
//        SystemAlarmTestExcelOutputEventThread thread = new SystemAlarmTestExcelOutputEventThread(this,
//                getVisibleTable().getSnapShotGroupRowList());
//        thread.start();
//        // v3_1-56 変更終了
        //IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] Excel出力用のリストを作成し返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2007/11/08 v3_1-56 追加</p>
     * @param tableRowList テーブル行のリスト
     * @return Excel出力用リスト
     */
    List createDataList(List tableRowList) {

        //IV-V1-2-1 削除開始
//        int size = tableRowList.size();
//        // 帳票全体のデータを格納するリスト
//        List dataList = new ArrayList(size);
//        // １行分のデータを格納するリスト
//        List record = null;
//
//        // 明細部
//        for (int i = 0; i < size; i++) {
//
//            record = new ArrayList();
//
//            SystemAlarmTestTableRow tableRow = (SystemAlarmTestTableRow) tableRowList.get(i);
//            IBaseTableRow row1 = tableRow.getTableRow(0);
//
//            InfoTransEquipInfoBO equipInfo = tableRow.getInfoTransEquipInfoBO();
//            KeihorInfoBO keihorInfoMkei = tableRow.getKeihorInfoMKei();
//            KeihorInfoBO keihorInfoBkei = tableRow.getKeihorInfoBKei();
//            SystemAlarmTestTbseBInfo info = tableRow.getTbseBInfo();
//            SystemAlarmTestRsltInfo rsltInfo = tableRow.getRsltInfo();
//
//            // ビル
//            record.add(equipInfo.getBlrankNm() + equipInfo.getBillNm());
//            // フロア
//            record.add(equipInfo.getFloorNm());
//            // 設備
//            record.add(equipInfo.getXferCnm().trim() + "　" + equipInfo.getXferKnm().trim());
//            // 号器
//            String goki = "????";
//            if (equipInfo.getXferRid() != NullValueConstants.LONG_NULL) {
//                goki = String.valueOf(equipInfo.getGoki());
//            }
//            record.add(goki);
//            // Ｂ系種別
//            record.add(equipInfo.getBkeiSbt());
//
//            // 警報履歴情報・Ｍ系・発生復旧日時
//            record.add(createKhafuDt(keihorInfoMkei));
//            // 警報履歴情報・Ｍ系・日時識別
//            record.add(createKeihodtSbt(keihorInfoMkei));
//            // 警報履歴情報・Ｍ系・警報種別
//            record.add(getKeihousbtNm(keihorInfoMkei));
//
//            // 警報履歴情報・SIRU・発生復旧日時
//            record.add(createKhafuDt(keihorInfoBkei));
//            // 警報履歴情報・SIRU・警報種別
//            record.add(getKeihousbtNm(keihorInfoBkei));
//
//            if (info != null) {
//                // 警報履歴情報・TBSE-B・ＭＮ受信日時
//                record.add(listToString(info.getReceiveDateMn()));
//                // 警報履歴情報・TBSE-B・ＭＪ受信日時
//                record.add(listToString(info.getReceiveDateMj()));
//            } else {
//                record.add("");
//                record.add("");
//            }
//
//            String sikenkMjm = getCsvSikenkm(rsltInfo.getSknKekkaMjm());
//            String sikenkMnm = getCsvSikenkm(rsltInfo.getSknKekkaMnm());
//
//            if (sikenkMjm.equals("")) {
//                // Ｍ系ＭＪ試験結果が未設定の場合、Ｍ系ＭＮ試験結果を設定
//                sikenkMjm = sikenkMnm;
//            }
//
//            // 試験結果・Ｍ系・ＭＮ
//            record.add(sikenkMnm);
//            // 試験結果・Ｍ系・ＭＪ
//            record.add(sikenkMjm);
//
//            String sikenkMjb = getCsvSikenkb(rsltInfo.getSknKekkaMjb());
//            String sikenkMnb = getCsvSikenkb(rsltInfo.getSknKekkaMnb());
//
//            if (sikenkMjb.equals("")) {
//                // Ｂ系ＭＪ試験結果が未設定の場合、Ｂ系ＭＮ試験結果を設定
//                sikenkMjb = sikenkMnb;
//            }
//
//            // 試験結果・Ｂ系・ＭＮ
//            record.add(sikenkMnb);
//            // 試験結果・Ｂ系・ＭＪ
//            record.add(sikenkMjb);
//
//            // 発生中警報・Ｍ系・ＳＭＪ
//            record.add(getCsvKeiho((String) row1.getValueAt(SystemAlarmTestConstants.INDEX_KEIHOSMJM)));
//            // 発生中警報・Ｍ系・ＭＪ
//            record.add(getCsvKeiho((String) row1.getValueAt(SystemAlarmTestConstants.INDEX_KEIHOMJM)));
//            // 発生中警報・Ｍ系・停電
//            record.add(getCsvKeiho((String) row1.getValueAt(SystemAlarmTestConstants.INDEX_KEIHOTEIM)));
//            // 発生中警報・Ｍ系・ＭＮ
//            record.add(getCsvKeiho((String) row1.getValueAt(SystemAlarmTestConstants.INDEX_KEIHOMNM)));
//            // 発生中警報・Ｂ系・ＭＪ
//            record.add(getCsvKeiho((String) row1.getValueAt(SystemAlarmTestConstants.INDEX_KEIHOMJB)));
//            // 発生中警報・Ｂ系・ＭＮ
//            record.add(getCsvKeiho((String) row1.getValueAt(SystemAlarmTestConstants.INDEX_KEIHOMNB)));
//            // 試験状態
//            record.add(row1.getValueAt(SystemAlarmTestConstants.INDEX_SKNJIS));
//            // 試験実施日時
//            record.add(editMdt((String)(row1.getValueAt(SystemAlarmTestConstants.INDEX_SIKENMDT))));
//
//            dataList.add(record);
//        }
        //IV-V1-2-1 削除終了
        //IV-V1-2-1 修正行
        //return dataList;
        return null;
    }

    /**
     * <p>[概 要] CSVファイル出力用のリストを作成し返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2007/11/08 v3_1-56 削除</p>
     * @return CSVファイル出力用リスト
     */
    //private List createCsvList() {
    //
    //    List tableRowList = getVisibleTable().getSnapShotGroupRowList();
    //    ArrayList csvList = new ArrayList(tableRowList.size() + CSV_HEADER_ROW_SIZE);
    //
    //    // ヘッダ部のヘッダ
    //    csvList.add(Arrays.asList(CSV_HEDAER));
    //    // ヘッダ部
    //    ArrayList rowList = new ArrayList(CSV_HEDAER.length);
    //    rowList.add(getTextFieldSiten().getText());
    //    rowList.add(getTextFieldEigyo().getText());
    //    rowList.add(getTextFieldSc().getText());
    //    rowList.add(bilInfoBO.getBlrankNm());
    //    rowList.add(bilInfoBO.getBillNm());
    //    rowList.add(createToolTipTextBillKnm(bilInfoBO.getBillId(), bilInfoBO.getBillKnm()));
    //    rowList.add(createToolTipTextSisnkaiNm(bilInfoBO.getBillId(), bilInfoBO.getSisnkaiNm()));
    //    csvList.add(rowList);
    //    // 空行
    //    rowList = new ArrayList(1);
    //    rowList.add("");
    //    csvList.add(rowList);
    //    // 明細部ヘッダ
    //    csvList.add(Arrays.asList(CSV_DETAIL_HEDAER));
    //    // 明細部
    //    for (int i = 0; i < tableRowList.size(); i++) {
    //        SystemAlarmTestTableRow row = (SystemAlarmTestTableRow) tableRowList.get(i);
    //        IBaseTableRow row1 = row.getTableRow(0);
    //        IBaseTableRow row2 = row.getTableRow(1);
    //
    //        ArrayList columnList = new ArrayList(CSV_DETAIL_HEDAER.length);
    //
    //        InfoTransEquipInfoBO infoTransEquipInfoBO = row.getInfoTransEquipInfoBO();
    //
    //        // ビルランク
    //        columnList.add(infoTransEquipInfoBO.getBlrankNm());
    //        // ビル
    //        columnList.add(infoTransEquipInfoBO.getBillNm());
    //        // ビル読み仮名
    //        columnList.add(createToolTipTextBillKnm(
    //                infoTransEquipInfoBO.getBillId(), infoTransEquipInfoBO.getBillKnm()));
    //        // ビル資産管理会社
    //        columnList.add(createToolTipTextSisnkaiNm(
    //                infoTransEquipInfoBO.getBillId(), infoTransEquipInfoBO.getSisnkaiNm()));
    //        // フロア
    //        columnList.add(row1.getValueAt(SystemAlarmTestConstants.INDEX_FLOOR));
    //        // 情報転送装置名（共有）
    //        String xferCnm = "";
    //        if (infoTransEquipInfoBO.getXferCnm() != null) {
    //            xferCnm = infoTransEquipInfoBO.getXferCnm().trim();
    //        }
    //        columnList.add(xferCnm);
    //        // 情報転送装置名（個別）
    //        String xferKnm = "－";
    //        if (infoTransEquipInfoBO.getXferKnm() != null) {
    //            xferKnm = infoTransEquipInfoBO.getXferKnm().trim();
    //        }
    //        columnList.add(xferKnm);
    //        // 号器
    //        String setGoki = "????";
    //        if (infoTransEquipInfoBO.getXferRid() != NullValueConstants.LONG_NULL) {
    //            setGoki = String.valueOf(infoTransEquipInfoBO.getGoki());
    //        }
    //        columnList.add(setGoki);
    //
    //        String sikenkMjm = getCsvSikenkm((String) row2.getValueAt(SystemAlarmTestConstants.INDEX_SIKENKM));
    //        String sikenkMnm = getCsvSikenkm((String) row1.getValueAt(SystemAlarmTestConstants.INDEX_SIKENKM));
    //
    //        if (sikenkMjm.equals("")) {
    //            // Ｍ系ＭＪ試験結果が未設定の場合、Ｍ系ＭＮ試験結果を設定
    //            sikenkMjm = sikenkMnm;
    //        }
    //
    //        // Ｍ系ＭＪ試験結果
    //        columnList.add(sikenkMjm);
    //        // Ｍ系ＭＮ試験結果
    //        columnList.add(sikenkMnm);
    //
    //        String sikenkMjb = getCsvSikenkb((String) row2.getValueAt(SystemAlarmTestConstants.INDEX_SIKENKB));
    //        String sikenkMnb = getCsvSikenkb((String) row1.getValueAt(SystemAlarmTestConstants.INDEX_SIKENKB));
    //
    //        if (sikenkMjb.equals("")) {
    //            // Ｂ系ＭＪ試験結果が未設定の場合、Ｂ系ＭＮ試験結果を設定
    //            sikenkMjb = sikenkMnb;
    //        }
    //
    //        // Ｂ系ＭＪ試験結果
    //        columnList.add(sikenkMjb);
    //        // Ｂ系ＭＮ試験結果
    //        columnList.add(sikenkMnb);
    //
    //        // Ｍ系ＳＭＪ警報
    //        columnList.add(
    //                getCsvKeiho((String) row1.getValueAt(SystemAlarmTestConstants.INDEX_KEIHOSMJM)));
    //        // Ｍ系ＭＪ警報
    //        columnList.add(
    //                getCsvKeiho((String) row1.getValueAt(SystemAlarmTestConstants.INDEX_KEIHOMJM)));
    //        // Ｍ系停電警報
    //        columnList.add(
    //                getCsvKeiho((String) row1.getValueAt(SystemAlarmTestConstants.INDEX_KEIHOTEIM)));
    //        // Ｍ系ＭＮ警報
    //        columnList.add(
    //                getCsvKeiho((String) row1.getValueAt(SystemAlarmTestConstants.INDEX_KEIHOMNM)));
    //        // Ｂ系ＭＪ警報
    //        columnList.add(
    //                getCsvKeiho((String) row1.getValueAt(SystemAlarmTestConstants.INDEX_KEIHOMJB)));
    //        // Ｂ系ＭＮ警報
    //        columnList.add(
    //                getCsvKeiho((String) row1.getValueAt(SystemAlarmTestConstants.INDEX_KEIHOMNB)));
    //        // 試験状態
    //        columnList.add(row1.getValueAt(SystemAlarmTestConstants.INDEX_SKNJIS));
    //        // 試験実施日時
    //        columnList.add(row1.getValueAt(SystemAlarmTestConstants.INDEX_SIKENMDT));
    //
    //        csvList.add(columnList);
    //    }
    //
    //    return csvList;
    //}

    /**
     * <p>[概 要] Ｍ系試験結果をCSV用に変換して返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param sikenkm Ｍ系試験結果
     * @return CSV用Ｍ系試験結果
     */
    private String getCsvSikenkm(String sikenkm) {

        //IV-V1-2-1 削除開始
//        if (sikenkm == null) {
//            return "";
//        }
//        if (sikenkm.equals(SystemAlarmTestTableRow.TEXT_BLACK_CIRCLE)) {
//            return "ＯＫ";
//        } else if (sikenkm.equals(SystemAlarmTestTableRow.TEXT_TRBL)) {
//            return "ＮＧ";
//        }
        //IV-V1-2-1 削除終了
        //IV-V1-2-1 修正行
        //return sikenkm;
        return null;

    }

    /**
     * <p>[概 要] Ｂ系試験結果をCSV用に変換して返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param sikenkb Ｂ系試験結果
     * @return CSV用Ｂ系試験結果
     */
    private String getCsvSikenkb(String sikenkb) {
      
        //IV-V1-2-1 削除開始
//        if (sikenkb == null) {
//            return "";
//        }
//        if (sikenkb.equals(SystemAlarmTestTableRow.TEXT_BLACK_CIRCLE)) {
//            return "ＯＫ";
//        } else if (sikenkb.equals(SystemAlarmTestTableRow.TEXT_WHITE_CIRCLE)) {
//            return "ＯＫ（警報発生中）";
//        } else if (sikenkb.equals(SystemAlarmTestTableRow.TEXT_TRBL)) {
//            return "ＮＧ";
//        // v3_1-56 追加開始
//        } else if (sikenkb.equals(SystemAlarmTestTableRow.TEXT_TBSE_B)) {
//            return "";
//        // v3_1-56 追加終了
//        }
        //IV-V1-2-1 削除終了
        //IV-V1-2-1 修正行
        //return sikenkb;
        return null;

    }

    /**
     * <p>[概 要] 発生中警報をCSV用に変換して返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param keiho 発生中警報
     * @return CSV用発生中警報
     */
    private String getCsvKeiho(String keiho) {

        //IV-V1-2-1 削除開始
//        if (keiho == null) {
//            return "";
//        }
//        if (keiho.equals(SystemAlarmTestTableRow.TEXT_BLACK_CIRCLE)) {
//            return "発生中";
//        }
        //IV-V1-2-1 削除終了
        //IV-V1-2-1 修正行
        //return keiho;
        return null;

    }

    /**
     * <p>[概 要] Excel出力用の発生・復旧日時を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2007/11/08 v3_1-56 追加</p>
     * @param bo 警報履歴情報
     * @return Excel出力用発生・復旧日時
     */
    private String createKhafuDt(KeihorInfoBO bo) {

        //IV-V1-2-1 削除開始
//        if (bo == null) {
//            return "";
//        }
//
//        // CW31-0173 SI 修正行
//        //SimpleDateFormat df = new SimpleDateFormat("MM/dd HH:mm");
//        SimpleDateFormat df = new SimpleDateFormat("MM/dd HH:mm:ss");
        //IV-V1-2-1 削除終了
        //IV-V1-2-1 修正行
        //return formatDate(df.format(bo.getKhafuDt()));
        return null;
    }

    /**
     * <p>[概 要] Excel出力用の日時識別を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2007/11/08 v3_1-56 追加</p>
     * @param bo 警報履歴情報
     * @return Excel出力用日時識別
     */
    private String createKeihodtSbt(KeihorInfoBO bo) {

        //IV-V1-2-1 削除開始
//        if (bo == null) {
//            return "";
//        }
//        if (bo.getKeihodtSbt() == KeihoDtSbtFlgConstants.INIT_INFO) {
//            return "不明";
//        }
        //IV-V1-2-1 削除終了
        //IV-V1-2-1 修正行
        //return "";
        return null;
    }

    /**
     * <p>[概 要] Excel出力用の警報種別を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2007/11/08 v3_1-56 追加</p>
     * @param bo 警報履歴情報
     * @return Excel出力用警報種別
     */
    private String getKeihousbtNm(KeihorInfoBO bo) {

        //IV-V1-2-1 削除開始
//        if (bo == null) {
//            return "";
//        }
//
//        StringBuffer sb = new StringBuffer(bo.getKeihousbtNm());
//        if (bo.getHeHuFlg() == HeHuFlgConstants.GENERATING) {
//            sb.append("発生");
//        } else {
//            sb.append("復旧");
//        }
        //IV-V1-2-1 削除終了
        //IV-V1-2-1 修正行
        //return sb.toString();
        return null;
    }

    /**
     * <p>[概 要] yyyy/MM/dd HH:mm 形式の試験実施日時を MM/dd HH:mm へ編集します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param strMdt yyyy/MM/dd hh:mm 形式の日付文字列
     * @return MM/dd hh:mm 形式の日付文字列
     */
    private String editMdt(String strMdt) {

        //IV-V1-2-1 削除開始
//        if (strMdt == null) {
//            return "";
//        }
//
//        int length = strMdt.length();
//
//        if (length < 16) {
//            return "";
//        }
        //IV-V1-2-1 削除終了
        //IV-V1-2-1 修正行
        //return formatDate(strMdt.substring(5, length));
        return null;
    }

    /**
     * <p>[概 要] 日付テキストフィールドの入力チェックを行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2007/11/08 v3_1-56 追加</p>
     * @return チェック結果
     */
    private boolean checkInputDate() {
        //IV-V1-2-1 削除開始
//        // チェック結果
//        boolean result = false;
//        // メッセージ種別
//        int messageKind = NullValueConstants.INT_NULL;
//        // 出力メッセージＩＤ
//        String messageId = null;
//        // メッセージ内容
//        String[] messageValue = null;
//
//        do {
//
//            // 日付テキストフィールドが未入力の場合
//            if ("".equals(calendar.getDate())) {
//                messageKind = DialogConstants.MESSAGE_KIND_INFORMATION;
//                messageId = SystemAlarmTestConstants.MESSAGE_ID_NO_INPUT;
//                messageValue = new String[] {"日付"};
//                break;
//            }
//
//            // 日付テキストフィールドよりチェック用日付を算出
//            SimpleDateFormat df = new SimpleDateFormat("yyyy/MM/dd");
//            df.setLenient(true);
//            Date inputDate = null;
//            try {
//                inputDate = df.parse(calendar.getDate());
//            } catch (ParseException e) {
//                // 日付テキストフィールドにはフォーマットに不適合なデータは
//                // 入力できないはずなので例外は考慮しない
//            }
//
//            // 日付が有効範囲外の場合
//            if (!dateRangeCheck(inputDate)) {
//
//                // システム日付を取得
//                Calendar cal = Calendar.getInstance();
//                // システム日付と日付有効範囲よりチェック範囲の日付を算出
//                cal.set(cal.get(Calendar.YEAR), cal.get(Calendar.MONTH), cal.get(Calendar.DATE), 0, 0, 0);
//                cal.add(Calendar.MONTH, initInfo.getDateEffectiveRangeSetupVal() * (-1));
//                Date bottomDate = cal.getTime();
//
//                messageKind = DialogConstants.MESSAGE_KIND_INFORMATION;
//                messageId = SystemAlarmTestConstants.MESSAGE_ID_OUT_OF_RANGE;
//                messageValue = new String[] {df.format(bottomDate)};
//                break;
//            }
//
//            result = true;
//
//        } while (false);
//
//        // チェックＮＧの場合
//        if (!result) {
//
//            BaseDialog dialog = BaseDialog.createDialog(this, FUNCTION_NAME, (String) null,
//                    DialogConstants.BUTTON_KIND_OK, messageKind, messageId, messageValue);
//            dialog.show();
//        }
        //IV-V1-2-1 削除終了
        //IV-V1-2-1 修正行
        //return result;
        return false;
    }

    /**
     * <p>[概 要] 実行ボタンのアクションを行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param event アクションイベント
     */
    private void buttonExecuteActionPerformed(ActionEvent event) {

        //IV-V1-2-1 削除開始
//        // v3_1-56 追加開始
//        // 日付の有効範囲チェックを行う
//        // 有効範囲エラーの場合、処理を中断する
//        if (!checkInputDate()) {
//            return;
//        }
//        // v3_1-56 追加終了
//
//        cancelFlg = false;
//        stopResumeFlg = false;
//
//        // 中止ボタンにフォーカス移動
//        getButtonCancel().requestFocus();
//
//        List list = getVisibleTable().getSnapShotGroupRowList();
//        // 試験実施制御処理の実行
//        SystemAlarmTestActCtrlExeEventThread eventThread
//                    = new SystemAlarmTestActCtrlExeEventThread(this, list, true);
//        eventThread.start();
      //IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] 中止ボタンのアクションを行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param event アクションイベント
     */
    private void buttonCancelActionPerformed(ActionEvent event) {

        //IV-V1-2-1 削除開始
//        if (getButtonStopResume().getText().equals("一時停止")) {
//
//            // ボタンの活性状態を設定
//            setEnabledButton(3);
//            cancelFlg = true;
//        } else {
//            // 一時停止／再開ボタンのラベルを"一時停止"に設定
//            getButtonStopResume().setText("一時停止");
//            // ボタンの活性状態を設定
//            setEnabledButton(2);
//            // メッセージを表示
//            setMessage(MessageHandlerUtil.getMessage(
//                                    MESSAGE_ID_TEST_CANCEL, null));
//        }
//
//        if (selectedNum > 0) {
//            // 実行ボタンにフォーカス移動
//            getButtonExecute().requestFocus();
//        } else {
//            // 閉じるボタンにフォーカス移動
//            getButtonClose().requestFocus();
//        }
        //IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] 一時停止／再開ボタンのアクションを行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param event アクションイベント
     */
    private void buttonStopResumeActionPerformed(ActionEvent event) {

        //IV-V1-2-1 削除開始
//        if (getButtonStopResume().getText().equals("一時停止")) {
//            setEnabledButton(3);
//            stopResumeFlg = true;
//        } else {
//            stopResumeFlg = false;
//            getButtonStopResume().setText("一時停止");
//            // ボタンの活性状態を設定
//            setEnabledButton(1);
//            // 選択チェックボックスを非活性に設定
//            setEnabledSelChkBox(false);
//            // 実施／表示ＲＥ数を設定
//            // v3_1-56 変更開始
//            //getTextFieldJissiHyoujiReNum().setText(
//            //        getSelectedNum() + "／" + infoTransEquipInfoNum);
//            getTextFieldJissiHyoujiReNum().setText(createJissiHyoujiReNum());
//            // v3_1-56 変更終了
//            // メッセージを表示（空欄）
//            setMessage("");
//            // テーブル再描画
//            getVisibleTable().repaint();
//
//            // 試験実施制御処理を実行
//            List list = getVisibleTable().getSnapShotGroupRowList();
//            SystemAlarmTestActCtrlEventThread eventThread
//                    = new SystemAlarmTestActCtrlEventThread(this, list, false);
//            eventThread.start();
//        }
        //IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] 実施／表示ＲＥ数を生成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2007/11/08 v3_1-56 追加</p>
     * @return 実施／表示ＲＥ数
     */
    String createJissiHyoujiReNum() {

        //IV-V1-2-1 削除開始
//        StringBuffer sb = new StringBuffer();
//        sb.append(execReNum);
//        sb.append("／");
//        sb.append(calcDispRe());
        //IV-V1-2-1 削除終了
        //IV-V1-2-1 修正行
        //return sb.toString();
        return null;
    }

    /**
     * <p>[概 要] 選択チェックボックスのアクションを行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param event アクションイベント
     * @param chkBox 選択チェックボックス
     * @param tableRow 選択チェックボックスのあるテーブル行
     */
    // v3_1-56 変更開始
    //void chkBoxActionPerformed(ActionEvent event, BaseCheckBox chkBox) {
    void chkBoxActionPerformed(ActionEvent event, BaseCheckBox chkBox, SystemAlarmTestTableRow tableRow) {
    // v3_1-56 変更終了

        //IV-V1-2-1 削除開始
//        if (MHH.isDebug()) {
//            MHH.debug("選択チェックボックスがチェックされました");
//        }
//
//        if (chkBox.isSelected()) {
//            selectedNum++;
//
//            if (getButtonStopResume().getText().equals("一時停止")) {
//                // 一時停止／再開ボタンのラベルが"一時停止"の場合
//                // 実行ボタン活性
//                getButtonExecute().setEnabled(true);
//                // 実行ボタンにフォーカス移動
//                getButtonExecute().requestFocus();
//            } else {
//                // 一時停止／再開ボタンのラベルが"再開"の場合
//                // 再開ボタン活性
//                getButtonStopResume().setEnabled(true);
//                // 再開ボタンにフォーカス移動
//                getButtonStopResume().requestFocus();
//            }
//
//        } else {
//            selectedNum--;
//
//            // v3_1-56 追加開始
//            // 試験対象外は表示しないが選択されている場合
//            if (checkboxNonDisp.isSelected()) {
//
//                // 行を非表示にする
//                tableRow.setHidden(true);
//
//                // 実施／表示ＲＥ数を更新
//                textFieldJissiHyoujiReNum.setText(createJissiHyoujiReNum());
//            }
//            // v3_1-56 追加終了
//
//            if (selectedNum == 0) {
//                // 全ての選択チェックボックスが非選択の場合
//
//                if (getButtonStopResume().getText().equals("一時停止")) {
//                    // 一時停止／再開ボタンのラベルが"一時停止"の場合
//                    // 実行ボタン非活性
//                    getButtonExecute().setEnabled(false);
//                    // 閉じるボタンにフォーカス移動
//                    getButtonClose().requestFocus();
//                } else {
//                    // 一時停止／再開ボタンのラベルが"再開"の場合
//                    // 再開ボタン非活性
//                    getButtonStopResume().setEnabled(false);
//                    // 中止ボタンにフォーカス移動
//                    getButtonCancel().requestFocus();
//                }
//            } else {
//                if (getButtonStopResume().getText().equals("一時停止")) {
//                    // 一時停止／再開ボタンのラベルが"一時停止"の場合
//                    // 実行ボタンにフォーカス移動
//                    getButtonExecute().requestFocus();
//                } else {
//                    // 一時停止／再開ボタンのラベルが"再開"の場合
//                    // 再開ボタンにフォーカス移動
//                    getButtonStopResume().requestFocus();
//                }
//            }
//        }
//
//        // 再描画の実行
//        getVisibleTable().repaint();
//
//        if (MHH.isDebug()) {
//            MHH.debug("チェック数 [" + selectedNum + "]");
//        }
        //IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] ファイル選択ダイアログからのコールバック関数です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2007/11/08 v3_1-56 追加</p>
     * @param file 選択されたファイル
     */
    public void fileChooserCallBack(File file) {
        //IV-V1-2-1 削除開始
//        BufferedReader br = null;
//
//        if (MHH.isDebug()) {
//            MHH.debug("返却パラメータ：" + file.toString());
//        }
//
//        try {
//
//            // ファイル読込
//            br = new BufferedReader(new FileReader(file));
//            String str = br.readLine();
//
//            // １行目のフォーマットチェック
//            if (!SystemAlarmTestConstants.TBSE_B_FILE_HEADER.equals(str)) {
//
//                br.close();
//
//                // ダイアログ表示
//                BaseDialog dialog = BaseDialog.createDialog(this,
//                        FUNCTION_NAME,
//                        (String) null,
//                        DialogConstants.BUTTON_KIND_OK,
//                        DialogConstants.MESSAGE_KIND_INFORMATION,
//                        SystemAlarmTestConstants.MESSAGE_ID_FILE_FORMAT_ERROR,
//                        new String[] {"TBSE-B情報"});
//                dialog.showDialog();
//
//                // 処理中断
//                return;
//            }
//
//            // 入力日付を設定
//            if ((readInDate == null)
//                    || (readInDate.compareTo(calendar.getDate()) > 0)) {
//                readInDate = calendar.getDate();
//            }
//
//            if (MHH.isDebug()) {
//                MHH.debug("TBSE-B情報読込日付：" + readInDate);
//            }
//
//            // ファイル読込・突合
//            SystemAlarmTestFileReadEventThread thread =
//                new SystemAlarmTestFileReadEventThread(this, br);
//            thread.start();
//
//        } catch (IOException e) {
//            // 選択したファイルが存在しない、またはファイル読込に失敗
//
//            if (br != null) {
//                try {
//                    br.close();
//                } catch (IOException ioe) {
//                    // closeに失敗した場合は何もできないので処理しない
//                }
//            }
//
//            // ダイアログ表示
//            BaseDialog dialog = BaseDialog.createDialog(this,
//                    FUNCTION_NAME,
//                    (String) null,
//                    DialogConstants.BUTTON_KIND_OK,
//                    DialogConstants.MESSAGE_KIND_WARNING,
//                    SystemAlarmTestConstants.MESSAGE_ID_FILE_NOT_FOUND,
//                    new String[] {"TBSE-B情報"});
//            dialog.showDialog();
//        }
          //IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] TBSE-B情報読込ボタンのアクションを行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2007/11/08 v3_1-56 追加</p>
     */
    private void buttonReadTBSEBActionPerformed() {
        //IV-V1-2-1 削除開始
//        // 日付の有効範囲チェックを行う
//        // 有効範囲エラーの場合、処理を中断する
//        if (!checkInputDate()) {
//            return;
//        }
//
//        // 設定ファイル取得
//        String iniFile = ClientCommonPathConstants.AP_CONFIG_PATH
//                    + ClientUtil.FILE_SEPARATOR
//                    + "SystemAlarmTest.xml";
//        String dir = null;
//
//        try {
//
//            // 指定された設定ファイルからファイルパスを取得する
//            ConfigInformation config = ConfigManager.loadConfig(iniFile);
//
//            // TBSE-B情報格納フォルダを取得
//            dir = config.getParameter(SystemAlarmTestConstants.TBSE_B_FILE_DIRECTORY);
//
//        } catch (ComwareConfigAccessException e) {
//
//            BaseDialog dialog = BaseDialog.createDialog(this, FUNCTION_NAME, (String) null,
//                    DialogConstants.BUTTON_KIND_OK,
//                    DialogConstants.MESSAGE_KIND_WARNING,
//                    SystemAlarmTestConstants.MESSAGE_ID_FILE_NOT_FOUND,
//                    new String[] {"端末設定"});
//            dialog.showDialog();
//
//            return;
//        }
//
//        // 設定ファイル上のフォルダが存在しなければエラー
//        File f = new File(dir);
//        if (!f.isDirectory()) {
//
//            BaseDialog dialog = BaseDialog.createDialog(this, FUNCTION_NAME, (String) null,
//                    DialogConstants.BUTTON_KIND_OK,
//                    DialogConstants.MESSAGE_KIND_INFORMATION,
//                    SystemAlarmTestConstants.MESSAGE_ID_DIRECTORY_NOT_EXISTS,
//                    new String[] {f.getAbsolutePath()});
//            dialog.showDialog();
//
//            return;
//        }
//
//        // ファイル選択ダイアログを起動する
//        SystemAlarmTestFileChooser fileChooser = new SystemAlarmTestFileChooser(this, dir);
//        fileChooser.showDialog();
        //IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] クリアボタンのアクションを行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2007/11/08 v3_1-56 追加</p>
     */
    private void buttonClearActionPerformed() {

        //IV-V1-2-1 削除開始
//        // クリアボタン押下時処理フラグを設定する
//        clearFlg = true;
//
//        // ＯＫ／キャンセルダイアログ生成
//        BaseDialog dialog = BaseDialog.createDialog(this,
//                FUNCTION_NAME,
//                null,
//                DialogConstants.BUTTON_KIND_YESNO,
//                DialogConstants.MESSAGE_KIND_QUESTION,
//                SystemAlarmTestConstants.MESSAGE_ID_CLEAR);
//
//        dialog.showDialog();
        //IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] 試験対象外は表示しないチェックボックスのアクションを行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2007/11/08 v3_1-56 追加</p>
     */
    private void checkboxNonDispActionPerformed() {

        //IV-V1-2-1 削除開始
//        List tableRowList = getVisibleTable().getSnapShotGroupRowList();
//        int size = tableRowList.size();
//
//        if (checkboxNonDisp.isSelected()) {
//            // 試験対象外は表示しないが選択された場合
//
//            for (int i = 0; i < size; i++) {
//
//                // 選択されている行以外は非表示にする
//                SystemAlarmTestTableRow row =
//                    (SystemAlarmTestTableRow) tableRowList.get(i);
//                if (!row.isSelectedSelChkBox()) {
//                    row.setHidden(true);
//                }
//            }
//
//        } else {
//            // 試験対象外は表示しないが選択解除された場合
//
//            for (int i = 0; i < size; i++) {
//
//                // システム警報試験対象外ＲＥを除き、すべて表示する
//                SystemAlarmTestTableRow row =
//                    (SystemAlarmTestTableRow) tableRowList.get(i);
//                row.setHidden(false);
//            }
//        }
//
//        // 実施／表示ＲＥ数を更新する
//        textFieldJissiHyoujiReNum.setText(createJissiHyoujiReNum());
        //IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] ビル検索ボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビル検索ボタン
     */
    private BaseButton getButtonBilSrch() {

        //IV-V1-2-1 削除開始
//        if (buttonBilSrch == null) {
//            buttonBilSrch = new BaseButton();
//            buttonBilSrch.setText("検索");
//            buttonBilSrch.setLocation(835, 15);
//            buttonBilSrch.setEnabled(true);
//            buttonBilSrch.addActionListener(new ActionListener() {
//
//                public void actionPerformed(ActionEvent event) {
//
//                    buttonBilSrchActionPerformed(event);
//
//                }
//            });
//        }
        //IV-V1-2-1 削除終了
        //IV-V1-2-1 修正行
        //return buttonBilSrch;
        return null;
    }

    /**
     * <p>[概 要] 全選択ボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 全選択ボタン
     */
    private BaseButton getButtonAllSelect() {

        //IV-V1-2-1 削除開始
//        if (buttonAllSelect == null) {
//            buttonAllSelect = new BaseButton();
//            // v3_1-56 修正行
//            //buttonAllSelect.setLocation(15, 65);
//            buttonAllSelect.setLocation(15, 110);
//            buttonAllSelect.setText("全選択");
//            buttonAllSelect.setEnabled(false);
//            buttonAllSelect.addActionListener(new ActionListener() {
//
//                public void actionPerformed(ActionEvent event) {
//
//                    buttonAllSelectActionPerformed(event);
//                }
//            });
//        }
        //IV-V1-2-1 削除終了
        //IV-V1-2-1 修正行
        //return buttonAllSelect;
        return null;
    }

    /**
     * <p>[概 要] 全解除ボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 全解除ボタン
     */
    private BaseButton getButtonAllCancel() {

        //IV-V1-2-1 削除開始
//        if (buttonAllCancel == null) {
//            buttonAllCancel = new BaseButton();
//            // v3_1-56 修正行
//            //buttonAllCancel.setLocation(130, 65);
//            buttonAllCancel.setLocation(130, 110);
//            buttonAllCancel.setText("全解除");
//            buttonAllCancel.setEnabled(false);
//            buttonAllCancel.addActionListener(new ActionListener() {
//
//                public void actionPerformed(ActionEvent event) {
//
//                    buttonAllCancelActionPerformed(event);
//                }
//            });
//        }
        //IV-V1-2-1 削除終了
        //IV-V1-2-1 修正行
        //return buttonAllCancel;
        return null;
    }

    /**
     * <p>[概 要] 並べ替えボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 並べ替えボタン
     */
    private BaseButton getButtonSort() {

        //IV-V1-2-1 削除開始
//        if (buttonSort == null) {
//            buttonSort = new BaseButton();
//            // v3_1-56 修正行
//            //buttonSort.setLocation(245, 65);
//            buttonSort.setLocation(245, 110);
//            buttonSort.setText("並べ替え");
//            buttonSort.setEnabled(false);
//            buttonSort.addActionListener(new ActionListener() {
//
//                public void actionPerformed(ActionEvent event) {
//
//                    buttonSortActionPerformed(event);
//                }
//            });
//        }
        //IV-V1-2-1 削除終了
        //IV-V1-2-1 修正行
        //return buttonSort;
        return null;
    }

    /**
     * <p>[概 要] EXCEL出力ボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return EXCEL出力ボタン
     */
    private BaseButton getButtonFileOutput() {

        //IV-V1-2-1 削除開始
//        if (buttonFileOutput == null) {
//            buttonFileOutput = new BaseButton();
//            // v3_2-365 修正行
//            //buttonFileOutput.setLocation(360, 65);
//            buttonFileOutput.setLocation(360, 110);
//            // v3_1-56 修正行
//            //buttonFileOutput.setText("ファイル出力");
//            buttonFileOutput.setText("EXCEL出力");
//            buttonFileOutput.setEnabled(false);
//            buttonFileOutput.addActionListener(new ActionListener() {
//
//                public void actionPerformed(ActionEvent event) {
//
//                    buttonFileOutputActionPerformed(event);
//                }
//            });
//        }
        //IV-V1-2-1 削除終了
        //IV-V1-2-1 修正行
        //return buttonFileOutput;
      return null;
    }

    /**
     * <p>[概 要] 実行ボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 実行ボタン
     */
    BaseButton getButtonExecute() {

        //IV-V1-2-1 削除開始
        if (buttonExecute == null) {
            buttonExecute = new BaseButton();
            // v3_2-365 修正行
            //buttonExecute.setLocation(525, 570);
            buttonExecute.setLocation(595, 600);
            buttonExecute.setText("実行");
            buttonExecute.setEnabled(false);
            buttonExecute.addActionListener(new ActionListener() {

                public void actionPerformed(ActionEvent event) {

                    buttonExecuteActionPerformed(event);
                }
            });
        }
        //IV-V1-2-1 削除終了
        //IV-V1-2-1 修正行
        //return buttonExecute;
        return null;
    }

    /**
     * <p>[概 要] 中止ボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 中止ボタン
     */
    private BaseButton getButtonCancel() {

        //IV-V1-2-1 削除開始
        if (buttonCancel == null) {
            buttonCancel = new BaseButton();
            // v3_2-365 修正行
            //buttonCancel.setLocation(640, 570);
            buttonCancel.setLocation(710, 600);
            buttonCancel.setText("中止");
            buttonCancel.setEnabled(false);
            buttonCancel.addActionListener(new ActionListener() {

                public void actionPerformed(ActionEvent event) {

                    buttonCancelActionPerformed(event);
                }
            });
        }
        //IV-V1-2-1 削除終了
        //IV-V1-2-1 修正行
        //return buttonCancel;
        return null;
    }

    /**
     * <p>[概 要] 一時停止／再開ボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 一時停止／再開ボタン
     */
    BaseButton getButtonStopResume() {

        //IV-V1-2-1 削除開始
        if (buttonStopResume == null) {
            buttonStopResume = new BaseButton();
            // v3_2-365 修正行
            //buttonStopResume.setLocation(755, 570);
            buttonStopResume.setLocation(825, 600);
            buttonStopResume.setText("一時停止");
            buttonStopResume.setEnabled(false);
            buttonStopResume.addActionListener(new ActionListener() {

                public void actionPerformed(ActionEvent event) {

                    buttonStopResumeActionPerformed(event);
                }
            });
        }
        //IV-V1-2-1 削除終了
        //IV-V1-2-1 修正行
        //return buttonStopResume;
        return null;
    }

    /**
     * <p>[概 要] 閉じるボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 閉じるボタン
     */
    // v3_1-56 変更行
    //BaseButton getButtonClose() {
    private BaseButton getButtonClose() {

        //IV-V1-2-1 削除開始
//        if (buttonClose == null) {
//            buttonClose = new BaseButton();
//            // v3_2-365 修正行
//            //buttonClose.setLocation(870, 570);
//            buttonClose.setLocation(940, 600);
//            buttonClose.setText("閉じる");
//            buttonClose.setEnabled(true);
//            buttonClose.addActionListener(new CloseButtonActionAdapter(this));
//        }
        //IV-V1-2-1 削除終了
        //IV-V1-2-1 修正行
        //return buttonClose;
        return null;
    }

    /**
     * <p>[概 要] 警報読込パネルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2007/11/08 v3_1-56 追加</p>
     * @return 警報読込パネル
     */
    private BasePanel getPanelReadInfo() {

        //IV-V1-2-1 削除開始
//        if (panelReadInfo == null) {
//            panelReadInfo = new BasePanel();
//            panelReadInfo.setLayout(null);
//            panelReadInfo.setBounds(17, 65, 770, 40);
//            panelReadInfo.setBorder(BorderFactory.createEtchedBorder(EtchedBorder.LOWERED));
//
//            panelReadInfo.add(getCalendar(), null);
//            panelReadInfo.add(getLabelUntilToday(), null);
//            panelReadInfo.add(getButtonReadTBSEB(), null);
//            panelReadInfo.add(getButtonClear(), null);
//            panelReadInfo.add(getCheckBoxSkip(), null);
//        }
        //IV-V1-2-1 削除終了
        //IV-V1-2-1 修正行
        //return panelReadInfo;
        return null;
    }

    /**
     * <p>[概 要] カレンダーパネルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2007/11/08 v3_1-56 追加</p>
     * @return カレンダーパネル
     */
    BaseCalendarPanel getCalendar() {

        //IV-V1-2-1 削除開始
//        if (calendar == null) {
//            calendar = new BaseCalendarPanel();
//            calendar.setLocation(5, 5);
//            calendar.setSize(160, 30);
//            calendar.getDateTxtFld().setEnabled(false);
//            calendar.getCalendarBtn().setEnabled(false);
//        }
        //IV-V1-2-1 削除終了
        //IV-V1-2-1 修正行
        //return calendar;
        return null;
    }

    /**
     * <p>[概 要] "～本日までの" ラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2007/11/08 v3_1-56 追加</p>
     * @return "～本日までの" ラベル
     */
    private BaseLabel getLabelUntilToday() {

        //IV-V1-2-1 削除開始
//        if (labelUntilToday == null) {
//            labelUntilToday = new BaseLabel();
//            labelUntilToday.setBounds(165, 7, 75, 25);
//            labelUntilToday.setText("～本日までの");
//        }
        //IV-V1-2-1 削除終了
        //IV-V1-2-1 修正行
        //return labelUntilToday;
      return null;
    }

    /**
     * <p>[概 要] TBSE-B情報読込ボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] ボタンのサイズを変更しています。</p>
     * <p>[履 歴] 2007/11/08 v3_1-56 追加</p>
     * @return TBSE-B情報読込
     */
    private BaseButton getButtonReadTBSEB() {

        //IV-V1-2-1 削除開始
//        if (buttonReadTBSEB == null) {
//            buttonReadTBSEB = new BaseButton("TBSE-B情報読込");
//            buttonReadTBSEB.setLocation(245, 8);
//            buttonReadTBSEB.setSize(120, 25);
//            buttonReadTBSEB.setEnabled(false);
//            buttonReadTBSEB.addActionListener(new ActionListener() {
//                public void actionPerformed(ActionEvent e) {
//                    buttonReadTBSEBActionPerformed();
//                }
//            });
//            repaint();
//        }
        //IV-V1-2-1 削除終了
        //IV-V1-2-1 修正行
        //return buttonReadTBSEB;
        return null;
    }

    /**
     * <p>[概 要] クリアボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2007/11/08 v3_1-56 追加</p>
     * @return クリアボタン
     */
    private BaseButton getButtonClear() {

        //IV-V1-2-1 削除開始
//        if (buttonClear == null) {
//            buttonClear = new BaseButton("クリア");
//            buttonClear.setLocation(370, 8);
//            buttonClear.setEnabled(false);
//            buttonClear.addActionListener(new ActionListener() {
//                public void actionPerformed(ActionEvent e) {
//                    buttonClearActionPerformed();
//                }
//            });
//        }
        //IV-V1-2-1 削除終了
        //IV-V1-2-1 修正行
        //return buttonClear;
        return null;
    }

    /**
     * <p>[概 要] 試験対象外は表示しないチェックボックスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2007/11/08 v3_1-56 追加</p>
     * @return 試験対象外は表示しないチェックボックス
     */
    BaseCheckBox getCheckBoxNonDisp() {

        //IV-V1-2-1 削除開始
//        if (checkboxNonDisp == null) {
//            checkboxNonDisp = new BaseCheckBox("試験対象外は表示しない");
//            checkboxNonDisp.setLocation(480, 110);
//            checkboxNonDisp.setSize(160, 25);
//            checkboxNonDisp.setEnabled(false);
//            checkboxNonDisp.setSelected(false);
//            checkboxNonDisp.addActionListener(new ActionListener() {
//                public void actionPerformed(ActionEvent e) {
//                    // チェックボックスの選択/非選択によるイベント制御を記述
//                    checkboxNonDispActionPerformed();
//                }
//            });
//        }
        //IV-V1-2-1 削除終了
        //IV-V1-2-1 修正行
        //return checkboxNonDisp;
        return null;
    }

    /**
     * <p>[概 要] M/Bの警報通知があったREは試験をスキップするチェックボックスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2007/11/08 v3_1-56 追加</p>
     * @return M/Bの警報通知があったREは試験をスキップするチェックボックス
     */
    BaseCheckBox getCheckBoxSkip() {

        //IV-V1-2-1 削除開始
//        if (checkboxSkip == null) {
//            checkboxSkip = new BaseCheckBox("M/Bの警報通知があったREは試験をスキップする");
//            checkboxSkip.setLocation(485, 8);
//            checkboxSkip.setSize(283, 25);
//            checkboxSkip.setEnabled(false);
//            checkboxSkip.setSelected(false);
//        }
        //IV-V1-2-1 削除終了
        //IV-V1-2-1 修正行
        //return checkboxSkip;
        return null;
    }

    /**
     * <p>[概 要] コンテントペインを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return コンテントペイン
     */
    private BasePanel getJContentPane() {

        //IV-V1-2-1 削除開始
//        if (jContentPane == null) {
//            jContentPane = new BasePanel();
//            jContentPane.setLayout(null);
//
//            labelJissiHyoujiReNum = new BaseLabel();
//            // v3_2-365 修正行
//            //labelJissiHyoujiReNum.setBounds(785, 65, 100, 25);
//            labelJissiHyoujiReNum.setBounds(875, 110, 100, 25);
//            labelJissiHyoujiReNum.setPreferredSize(new Dimension(100, 25));
//            labelJissiHyoujiReNum.setText("実施／表示ＲＥ数");
//
//            labelMessage = new BaseLabel();
//            // v3_1-56 修正行
//            //labelMessage.setBounds(15, 605, 965, 25);
//            labelMessage.setBounds(15, 633, 1035, 25);
//            labelMessage.setPreferredSize(new Dimension(965, 25));
//            labelMessage.setText("");
//            labelMessage.setBorder(BorderFactory.createBevelBorder(BevelBorder.LOWERED));
//
//            jContentPane.add(getButtonAllSelect());
//            jContentPane.add(getButtonAllCancel());
//            jContentPane.add(getButtonSort());
//            jContentPane.add(getButtonFileOutput());
//            jContentPane.add(getButtonExecute());
//            jContentPane.add(getButtonCancel());
//            jContentPane.add(getButtonStopResume());
//            jContentPane.add(getButtonClose());
//            jContentPane.add(getPanelBillInfo(), null);
//            jContentPane.add(labelJissiHyoujiReNum, null);
//            jContentPane.add(getTextFieldJissiHyoujiReNum(), null);
//            jContentPane.add(getTablePanel(), null);
//            jContentPane.add(labelMessage, null);
//
//            // v3_1-56 追加開始
//            jContentPane.add(getPanelReadInfo(), null);
//            jContentPane.add(getCheckBoxNonDisp(), null);
//            // v3_1-56 追加終了
//
//            // コンテントペインコンポーネントリスナーを生成
//            ContentPaneComponentAdapter cpca = new ContentPaneComponentAdapter();
//            // 描画する領域の高さを設定
//            // v3_1-56 修正行
//            //cpca.setViewHeight(640);
//            cpca.setViewHeight(664);
//            // ヘッダ区画の高さを設定
//            // v3_1-56 修正行
//            //cpca.setHeaderHeight(95);
//            cpca.setHeaderHeight(140);
//            // リサイズコンポネント区画の最低描画の高さを設定
//            // v3_1-56 修正行
//            //cpca.setMinimumResizeHeight(150);
//            cpca.setMinimumResizeHeight(166);
//            // フッタ区画の高さを設定
//            // v3_1-56 修正行
//            //cpca.setFooterHeight(70);
//            cpca.setFooterHeight(64);
//            // リサイズと再配置するコンポーネントを登録
//            cpca.addResizeComponent(getTablePanel());
//            // 再配置するコンポーネントを登録(リサイズしない)
//            cpca.addRelocationComponent(getButtonExecute());
//            cpca.addRelocationComponent(getButtonCancel());
//            cpca.addRelocationComponent(getButtonStopResume());
//            cpca.addRelocationComponent(getButtonClose());
//            cpca.addRelocationComponent(labelMessage);
//
//            // コンテントペインコンポーネントリスナーを登録
//            jContentPane.addComponentListener(cpca);
//
//        }
        //IV-V1-2-1 削除終了
        //IV-V1-2-1 修正行
        //return jContentPane;
        return null;
    }

    /**
     * <p>[概 要] ビル情報パネルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビル情報パネル
     */
    private BasePanel getPanelBillInfo() {

        //IV-V1-2-1 削除開始
//        if (panelBillInfo == null) {
//
//            panelBillInfo = new BasePanel();
//            panelBillInfo.setLayout(null);
//
//            panelBillInfo.setBounds(15, 10, 965, 50);
//            panelBillInfo.setBorder(new BaseTitledBorder("ビル"));
//
//            labelSiten = new BaseLabel();
//            labelSiten.setText("エリア：");
//            labelSiten.setBounds(10, 15, 50, 25);
//
//            labelEigyo = new BaseLabel();
//            labelEigyo.setText("県域：");
//            labelEigyo.setBounds(165, 15, 40, 25);
//
//            labelSc = new BaseLabel();
//            labelSc.setBounds(310, 15, 100, 25);
//            labelSc.setText("サービスセンタ：");
//
//            labelBill = new BaseLabel();
//            labelBill.setBounds(580, 15, 40, 25);
//            labelBill.setText("ビル：");
//
//            panelBillInfo.add(labelSiten);
//            panelBillInfo.add(labelEigyo);
//            panelBillInfo.add(labelSc, null);
//            panelBillInfo.add(labelBill, null);
//            panelBillInfo.add(getTextFieldSiten(), null);
//            panelBillInfo.add(getTextFieldEigyo(), null);
//            panelBillInfo.add(getTextFieldSc(), null);
//            panelBillInfo.add(getTextFieldBill(), null);
//            panelBillInfo.add(getButtonBilSrch(), null);
//        }
        //IV-V1-2-1 削除終了
        //IV-V1-2-1 修正行
        //return panelBillInfo;
        return null;
    }

    /**
     * <p>[概 要] エリアテキストフィールドを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return エリアテキストフィールド
     */
    private BaseTextField getTextFieldSiten() {

        //IV-V1-2-1 削除開始
//        if (textFieldSiten == null) {
//            textFieldSiten = new BaseTextField();
//            textFieldSiten.setBounds(60, 15, 75, 25);
//            textFieldSiten.setLimitLen(10, false);
//            textFieldSiten.setEditable(false);
//        }
        //IV-V1-2-1 削除終了
        //IV-V1-2-1 修正行
        //return textFieldSiten;
        return null;
    }

    /**
     * <p>[概 要] 県域テキストフィールドを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 県域テキストフィールド
     */
    private BaseTextField getTextFieldEigyo() {

        //IV-V1-2-1 削除開始
//        if (textFieldEigyo == null) {
//            textFieldEigyo = new BaseTextField();
//            textFieldEigyo.setBounds(205, 15, 75, 25);
//            textFieldEigyo.setLimitLen(10, false);
//            textFieldEigyo.setEditable(false);
//        }
        //IV-V1-2-1 削除終了
        //IV-V1-2-1 修正行
        //return textFieldEigyo;
        return null;
    }

    /**
     * <p>[概 要] サービスセンタテキストフィールドを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 県域テキストフィールド
     */
    private BaseTextField getTextFieldSc() {

        //IV-V1-2-1 削除開始
//        if (textFieldSc == null) {
//            textFieldSc = new BaseTextField();
//            textFieldSc.setBounds(410, 15, 140, 25);
//            textFieldSc.setLimitLen(40, false);
//            textFieldSc.setEditable(false);
//        }
        //IV-V1-2-1 削除終了
        //IV-V1-2-1 修正行
        //return textFieldSc;
        return null;
    }

    /**
     * <p>[概 要] ビルテキストフィールドを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビルテキストフィールド
     */
    private BaseTextField getTextFieldBill() {

        //IV-V1-2-1 削除開始
//        if (textFieldBill == null) {
//            textFieldBill = new BaseTextField();
//            textFieldBill.setBounds(620, 15, 170, 25);
//            textFieldBill.setLimitLen(26, false);
//            textFieldBill.setEditable(false);
//        }
        //IV-V1-2-1 削除終了
        //IV-V1-2-1 修正行
        //return textFieldBill;
        return null;
    }

    /**
     * <p>[概 要] 実施／表示ＲＥ数テキストフィールドを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 実施／表示ＲＥ数テキストフィールド
     */
    BaseTextField getTextFieldJissiHyoujiReNum() {

        //IV-V1-2-1 削除開始
//        if (textFieldJissiHyoujiReNum == null) {
//            textFieldJissiHyoujiReNum = new BaseTextField();
//            // v3_2-365 修正行
//            //textFieldJissiHyoujiReNum.setBounds(890, 65, 85, 25);
//            textFieldJissiHyoujiReNum.setBounds(980, 110, 85, 25);
//            textFieldJissiHyoujiReNum.setLimitLen(12, false);
//            textFieldJissiHyoujiReNum.setEditable(false);
//            textFieldJissiHyoujiReNum.setHorizontalAlignment(JTextField.CENTER);
//        }
        //IV-V1-2-1 削除終了
        //IV-V1-2-1 修正行
        //return textFieldJissiHyoujiReNum;
        return null;
    }

    /**
     * <p>[概 要] システム警報試験ヘッダテーブルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return システム警報試験ヘッダテーブル
     */
    private BaseTable getSystemAlarmTestHeaderTable() {

        //IV-V1-2-1 削除開始
//        if (columnHeaderTable == null) {
//            columnHeaderTable = new BaseTable();
//
//            BaseTableRowGroup columnHeader = new BaseTableRowGroup(
//                    SystemAlarmTestTableRow.COLUMN_HEADER_SIZE);
//            columnHeaderTable.setSelectionPolicy(JCTableEnum.SELECT_NONE);
//
//            BaseTableRow row;
//            for (int i = 0; i < SystemAlarmTestTableRow.TABLE_COLUMN_HEDAER.length; i++) {
//                row = new BaseTableRow(SystemAlarmTestTableRow.COLUMN_HEADER_SIZE);
//                for (int j = 0; j < SystemAlarmTestTableRow.COLUMN_HEADER_SIZE; j++) {
//                    row.setValueAt(SystemAlarmTestTableRow.TABLE_COLUMN_HEDAER[i][j], j);
//                    row.setCellStyleAt(SystemAlarmTestTableRow.createHeaderCellStyle(i, j), j);
//                }
//                // テーブルの行の高さを設定
//                if (i == 2) {
//                    // v3_2-365 修正行
//                    //row.setHeight(55);
//                    row.setHeight(72);
//                } else {
//                    row.setHeight(21);
//                }
//                columnHeader.addTableRow(row);
//            }
//
//            columnHeaderTable.setColumnHeader(columnHeader, SystemAlarmTestTableRow.COLUMN_WIDTH);
//
//            columnHeaderTable.addSpannedRange(new JCCellRange(0, 0, 2, 0));
//            columnHeaderTable.addSpannedRange(new JCCellRange(0, 1, 2, 1));
//            columnHeaderTable.addSpannedRange(new JCCellRange(0, 2, 2, 2));
//            columnHeaderTable.addSpannedRange(new JCCellRange(0, 3, 2, 3));
//            // v3_2-365 修正開始
//            //columnHeaderTable.addSpannedRange(new JCCellRange(0, 12, 2, 12));
//            //columnHeaderTable.addSpannedRange(new JCCellRange(0, 13, 2, 13));
//            //columnHeaderTable.addSpannedRange(new JCCellRange(0, 4, 0, 5));
//            //columnHeaderTable.addSpannedRange(new JCCellRange(0, 6, 0, 11));
//            //columnHeaderTable.addSpannedRange(new JCCellRange(1, 6, 1, 9));
//            //columnHeaderTable.addSpannedRange(new JCCellRange(1, 10, 1, 11));
//            columnHeaderTable.addSpannedRange(new JCCellRange(0, 4, 2, 4));
//            columnHeaderTable.addSpannedRange(new JCCellRange(0, 15, 2, 15));
//            columnHeaderTable.addSpannedRange(new JCCellRange(0, 16, 2, 16));
//            columnHeaderTable.addSpannedRange(new JCCellRange(0, 5, 0, 8));
//            columnHeaderTable.addSpannedRange(new JCCellRange(0, 9, 0, 14));
//            columnHeaderTable.addSpannedRange(new JCCellRange(1, 5, 1, 6));
//            columnHeaderTable.addSpannedRange(new JCCellRange(1, 7, 1, 8));
//            columnHeaderTable.addSpannedRange(new JCCellRange(1, 9, 1, 12));
//            columnHeaderTable.addSpannedRange(new JCCellRange(1, 13, 1, 14));
//            // v3_2-365 修正終了
//
//            // v3_2-365 修正行
//            //columnHeaderTable.setBounds(0, 0, 985, 102);
//            columnHeaderTable.setBounds(0, 0, 1036, 116);
//        }
        //IV-V1-2-1 削除終了
        //IV-V1-2-1 修正行
        //return columnHeaderTable;
        return null;
    }

    /**
     * <p>[概 要] システム警報試験テーブル 1 を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return システム警報試験テーブル 1
     */
    // v3_1-56 変更行
    //BaseTable getSystemAlarmTestTable1() {
    private BaseTable getSystemAlarmTestTable1() {

        //IV-V1-2-1 削除開始
//        if (systemAlarmTestTable1 == null) {
//            systemAlarmTestTable1 = createTable(this);
//            systemAlarmTestTable1.setVisible(true);
//        }
        //IV-V1-2-1 削除終了
        //IV-V1-2-1 修正行
        //return systemAlarmTestTable1;
        return null;
    }

    /**
     * <p>[概 要] システム警報試験テーブル 2 を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return システム警報試験テーブル 2
     */
    // v3_1-56 変更行
    //BaseTable getSystemAlarmTestTable2() {
    private BaseTable getSystemAlarmTestTable2() {

        //IV-V1-2-1 削除開始
//        if (systemAlarmTestTable2 == null) {
//            systemAlarmTestTable2 = createTable(this);
//            systemAlarmTestTable2.setVisible(false);
//        }
        //IV-V1-2-1 削除終了
        //IV-V1-2-1 修正行
        //return systemAlarmTestTable2;
        return null;
    }

    /**
     * <p>[概 要] 表示中のシステム警報試験テーブルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return システム警報試験テーブル
     */
    BaseTable getVisibleTable() {
        //IV-V1-2-1 削除開始
//        if (systemAlarmTestTable1.isVisible()) {
//            return systemAlarmTestTable1;
//        } else {
//            return systemAlarmTestTable2;
//        }
        //IV-V1-2-1 削除終了
        //IV-V1-2-1 追加行
        return null;
    }

    /**
     * <p>[概 要] 非表示中のシステム警報試験テーブルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return システム警報試験テーブル
     */
    BaseTable getHiddenTable() {
        //IV-V1-2-1 削除開始
//        if (systemAlarmTestTable1.isVisible()) {
//            return systemAlarmTestTable2;
//        } else {
//            return systemAlarmTestTable1;
//        }
        //IV-V1-2-1 削除終了
        //IV-V1-2-1 追加行
        return null;
    }

    /**
     * <p>[概 要] システム警報試験テーブルを作成しそれを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param systemAlarmTestCL システム警報試験画面
     * @return システム警報試験テーブル
     */
    private static BaseTable createTable(SystemAlarmTestCL systemAlarmTestCL) {

        //IV-V1-2-1 削除開始
//        BaseTable systemAlarmTestTable = new BaseTable();
//        // v3_2-365 修正行
//        //systemAlarmTestTable.setBounds(0, 98, 992, 383);
//        systemAlarmTestTable.setBounds(0, 114, 1115, 336);
//        // セルタイプを設定
//        systemAlarmTestTable.getCellAreaHandler().setTableCellInfo(
//            new BaseTableCellInfo());
//        // テーブルの行の高さを設定
//        systemAlarmTestTable.setPixelHeight(JCTableEnum.ALL, 21);
//
//        SystemAlarmTestMouseAdapter mouseAdapter = new SystemAlarmTestMouseAdapter(
//            systemAlarmTestCL);
//        systemAlarmTestTable.setColumnHeader(null,
//            SystemAlarmTestTableRow.COLUMN_WIDTH);
//        systemAlarmTestTable.addMouseListener(mouseAdapter);
//        systemAlarmTestTable.getDataSource().addTableDataListener(
//            mouseAdapter.createTableDataListener());
//
//        // v3_2-365 追加開始
//        // マウスモーションアダプタを登録
//        SystemAlarmTestMouseMotionAdapter mouseMotionAdapter = new SystemAlarmTestMouseMotionAdapter();
//        systemAlarmTestTable.addMouseMotionListener(mouseMotionAdapter);
//        // v3_2-365 追加終了
        //IV-V1-2-1 削除終了
        //IV-V1-2-1 修正行
        //return systemAlarmTestTable;
        return null;
    }

    /**
     * <p>[概 要] テーブルパネルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return テーブルパネル
     */
    private BasePanel getTablePanel() {

        //IV-V1-2-1 削除開始
//        if (tablePanel == null) {
//
//            tablePanel = new BasePanel();
//            tablePanel.setLayout(null);
//            // v3_2-365 修正行
//            //tablePanel.setBounds(15, 95, 992, 475);
//            tablePanel.setBounds(15, 140, 1069, 460);
//            tablePanel.add(getSystemAlarmTestHeaderTable());
//            tablePanel.add(getSystemAlarmTestTable1());
//            tablePanel.add(getSystemAlarmTestTable2());
//            tablePanel.addComponentListener(new ComponentAdapter() {
//
//                public void componentResized(ComponentEvent e) {
//
//                    BasePanel panel = (BasePanel) e.getSource();
//                    Dimension dimension = panel.getSize();
//                    Insets insets = panel.getInsets();
//                    int width = (int) dimension.getWidth() - insets.left
//                        - insets.right;
//                    int height = (int) dimension.getHeight() - insets.top
//                        - insets.bottom;
//                    // v3_2-365 削除行
//                    //width = width - 10;
//                    // v3_2-365 修正行
//                    //getSystemAlarmTestHeaderTable().setSize(width, 102);
//                    getSystemAlarmTestHeaderTable().setSize(width, 118);
//                    // v3_2-365 修正行
//                    //height = height - 102;
//                    height = height - (114 + 2 + 10);
//                    getSystemAlarmTestTable1().setSize(width, height);
//                    getSystemAlarmTestTable1().revalidate();
//                    getSystemAlarmTestTable2().setSize(width, height);
//                    getSystemAlarmTestTable2().revalidate();
//                }
//            });
//        }
        //IV-V1-2-1 削除終了
        //IV-V1-2-1 修正行
        //return tablePanel;
        return null;
    }

    /**
     * <p>[概 要] ダブルバッファリングでスプレッドシートに並び替えの条件でソートします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    void sortByDoubleBuffering() {

        //IV-V1-2-1 削除開始
//        final BaseTable visibleTable = this.getVisibleTable();
//        final BaseTable hiddenTable = this.getHiddenTable();
//
//        List tableRowsList = visibleTable.getSnapShotGroupRowList();
//
//        // java.util.List のソート
//        Collections.sort(tableRowsList, tableComparator);
//        // テーブルのデータ追加
//        hiddenTable.addTableRowGroups(tableRowsList);
//        for (int i = 0; i < tableRowsList.size(); i++) {
//            int x = i * 2;
//            // v3_2-365 修正開始
//            //hiddenTable.addSpannedRange(new JCCellRange(x, 0, x + 1, 0));
//            //hiddenTable.addSpannedRange(new JCCellRange(x, 6, x + 1, 6));
//            //hiddenTable.addSpannedRange(new JCCellRange(x, 7, x + 1, 7));
//            //hiddenTable.addSpannedRange(new JCCellRange(x, 8, x + 1, 8));
//            //hiddenTable.addSpannedRange(new JCCellRange(x, 9, x + 1, 9));
//            //hiddenTable.addSpannedRange(new JCCellRange(x, 10, x + 1, 10));
//            //hiddenTable.addSpannedRange(new JCCellRange(x, 11, x + 1, 11));
//            hiddenTable.addSpannedRange(new JCCellRange(x, 0, x + 1, 0));
//            hiddenTable.addSpannedRange(new JCCellRange(x, 2, x + 1, 2));
//            hiddenTable.addSpannedRange(new JCCellRange(x, 6, x + 1, 6));
//            hiddenTable.addSpannedRange(new JCCellRange(x, 8, x + 1, 8));
//            hiddenTable.addSpannedRange(new JCCellRange(x, 9, x + 1, 9));
//            hiddenTable.addSpannedRange(new JCCellRange(x, 10, x + 1, 10));
//            hiddenTable.addSpannedRange(new JCCellRange(x, 11, x + 1, 11));
//            hiddenTable.addSpannedRange(new JCCellRange(x, 12, x + 1, 12));
//            hiddenTable.addSpannedRange(new JCCellRange(x, 13, x + 1, 13));
//            hiddenTable.addSpannedRange(new JCCellRange(x, 14, x + 1, 14));
//            // v3_2-365 修正終了
//        }
//        try {
//            SwingUtilities.invokeAndWait(new Runnable() {
//                public void run() {
//
//                    // スクロールバーを一番上に設定
//                    hiddenTable.getVertSB().setValue(0);
//                    hiddenTable.setVisible(true);
//                    visibleTable.setVisible(false);
//                    // テーブルのデータ削除
//                    visibleTable.removeAllData();
//                    visibleTable.clearSpannedRanges();
//                }
//            });
//        } catch (InterruptedException e) {
//        } catch (InvocationTargetException e) {
//        }
        //IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] システム警報試験画面をダブルバッファリングで画面の更新を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param infoTransEquipInfo 情報転送装置情報
     */
    void updateByDoubleBuffering(
            final InfoTransEquipInfoGetReplyMsgBO infoTransEquipInfo) {

        //IV-V1-2-1 削除開始
//        final ServcntInfoBO servcntInfoBO = infoTransEquipInfo.getServcntInfoBO();
//        final int tempInfoTransEquipInfoNum = infoTransEquipInfo.getInfoTransEquipInfoNum();
//        final InfoTransEquipInfoBO[] infoTransEquipInfoBO = infoTransEquipInfo.getInfoTransEquipInfoBO();
//
//        // v3_1-56 追加開始
//        boolean target = false;
//        // v3_1-56 追加終了
//
//        // テーブルを更新
//        final ArrayList tableRowList = new ArrayList(tempInfoTransEquipInfoNum);
//        for (int i = 0; i < tempInfoTransEquipInfoNum; i++) {
//            SystemAlarmTestTableRow row = SystemAlarmTestTableRow
//                .createTableRow(this, servcntInfoBO, infoTransEquipInfoBO[i]);
//            tableRowList.add(row);
//            // v3_1-56 追加開始
//            if (infoTransEquipInfoBO[i].isSystemAlarmTestTargetFlg()) {
//                target = true;
//            }
//            // v3_1-56 追加終了
//        }
//
//        if (MHH.isDebug()) {
//            MHH.debug("テーブルデータ件数 [" + tableRowList.size() + "]");
//        }
//        final BaseTable visibleTable = getVisibleTable();
//        final BaseTable hiddenTable = getHiddenTable();
//        if (tableComparator != null) {
//            Collections.sort(tableRowList, tableComparator);
//        }
//        hiddenTable.addTableRowGroups(tableRowList);
//        for (int i = 0; i < tableRowList.size(); i++) {
//            int x = i * 2;
//            // v3_2-365 修正開始
//            //hiddenTable.addSpannedRange(new JCCellRange(x, 0, x + 1, 0));
//            //hiddenTable.addSpannedRange(new JCCellRange(x, 6, x + 1, 6));
//            //hiddenTable.addSpannedRange(new JCCellRange(x, 7, x + 1, 7));
//            //hiddenTable.addSpannedRange(new JCCellRange(x, 8, x + 1, 8));
//            //hiddenTable.addSpannedRange(new JCCellRange(x, 9, x + 1, 9));
//            //hiddenTable.addSpannedRange(new JCCellRange(x, 10, x + 1, 10));
//            //hiddenTable.addSpannedRange(new JCCellRange(x, 11, x + 1, 11));
//            hiddenTable.addSpannedRange(new JCCellRange(x, 0, x + 1, 0));
//            hiddenTable.addSpannedRange(new JCCellRange(x, 2, x + 1, 2));
//            hiddenTable.addSpannedRange(new JCCellRange(x, 6, x + 1, 6));
//            hiddenTable.addSpannedRange(new JCCellRange(x, 8, x + 1, 8));
//            hiddenTable.addSpannedRange(new JCCellRange(x, 9, x + 1, 9));
//            hiddenTable.addSpannedRange(new JCCellRange(x, 10, x + 1, 10));
//            hiddenTable.addSpannedRange(new JCCellRange(x, 11, x + 1, 11));
//            hiddenTable.addSpannedRange(new JCCellRange(x, 12, x + 1, 12));
//            hiddenTable.addSpannedRange(new JCCellRange(x, 13, x + 1, 13));
//            hiddenTable.addSpannedRange(new JCCellRange(x, 14, x + 1, 14));
//            // v3_2-365 修正終了
//        }
//
//        // v3_1-56 追加行
//        final boolean messageDisp = target;
//
//        try {
//            SwingUtilities.invokeAndWait(new Runnable() {
//
//                public void run() {
//
//                    // v3_1-56 追加開始
//                    // システム警報試験対象データが０件の場合
//                    if (!messageDisp) {
//                        setMessage(MessageHandlerUtil.getMessage(SystemAlarmTestConstants.MESSAGE_ID_NO_DATA));
//                    }
//                    // v3_1-56 追加終了
//
//                    infoTransEquipInfoNum = tempInfoTransEquipInfoNum;
//
//                    bilInfoBO = new BilInfoBO();
//                    bilInfoBO.setSitenCd(servcntInfoBO.getSitenCd());
//                    bilInfoBO.setSitenNm(servcntInfoBO.getSitenNm());
//                    bilInfoBO.setEigyoCd(servcntInfoBO.getEigyoCd());
//                    bilInfoBO.setEigyoNm(servcntInfoBO.getEigyoNm());
//                    bilInfoBO.setScCd(servcntInfoBO.getScCd());
//                    bilInfoBO.setScNm(servcntInfoBO.getScNm());
//                    if (bilDataCP.getBillId() != null && infoTransEquipInfoNum > 0) {
//                        bilInfoBO.setBillId(infoTransEquipInfoBO[0].getBillId());
//                        bilInfoBO.setBlrankCd(infoTransEquipInfoBO[0].getBlrankCd());
//                        bilInfoBO.setBlrankNm(infoTransEquipInfoBO[0].getBlrankNm());
//                        bilInfoBO.setBillNm(infoTransEquipInfoBO[0].getBillNm());
//                        bilInfoBO.setBillKnm(infoTransEquipInfoBO[0].getBillKnm());
//                        bilInfoBO.setSisnkaiBiCd(infoTransEquipInfoBO[0].getSisnkaiBiCd());
//                        bilInfoBO.setSisnkaiNm(infoTransEquipInfoBO[0].getSisnkaiNm());
//                    }
//
//                    // ビルパネルを更新
//                    updateBillPanel(bilInfoBO);
//
//                    // v3_1-56 追加行
//                    setExecReNum(0);
//
//                    // v3_1-56 削除開始
//                    //// 実施／表示ＲＥ数を更新
//                    //getTextFieldJissiHyoujiReNum().setText("0／" + infoTransEquipInfoNum);
//                    // v3_1-56 削除終了
//
//                    // ボタンの活性状態を設定
//                    // v3_1-56 変更開始
//                    //setEnabledButton(0);
//                    if (messageDisp) {
//                        // 試験実施可能なＲＥがある場合
//                        setEnabledButton(0);
//                    } else {
//                        // 試験実施可能なＲＥがない場合
//                        setEnabledButton(5);
//                    }
//
//                    // チェックボックスの選択状態変更
//                    if (bilDataCP.getBillId() == null) {
//                        getCheckBoxSkip().setSelected(true);
//                    } else {
//                        getCheckBoxSkip().setSelected(false);
//                    }
//                    getCheckBoxNonDisp().setSelected(false);
//
//                    // 日付テキストフィールド設定
//                    getCalendar().setDate(getCalendarDate());
//                    // v3_1-56 変更終了
//
//                    selectedNum = 0;
//
//                    hiddenTable.setVisible(true);
//                    visibleTable.setVisible(false);
//                    visibleTable.removeAllData();
//                    visibleTable.clearSpannedRanges();
//
//                    // v3_1-56 追加開始
//                    // 実施／表示ＲＥ数を更新
//                    getTextFieldJissiHyoujiReNum().setText(createJissiHyoujiReNum());
//                    // v3_1-56 追加終了
//                }
//            });
//        } catch (InterruptedException e) {
//        } catch (InvocationTargetException e) {
//        }
        //IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] ビル情報を更新します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param servcntInfoBO サービスセンタ情報
     * @param infoTransEquipInfoBO 情報転送装置情報
     */
    void updateBillInfo(ServcntInfoBO servcntInfoBO, InfoTransEquipInfoBO infoTransEquipInfoBO) {

        //IV-V1-2-1 削除開始
//        if (MHH.isDebug()) {
//            MHH.debug("ビル情報を更新します");
//        }
//
//        bilInfoBO = new BilInfoBO();
//        bilInfoBO.setSitenCd(servcntInfoBO.getSitenCd());
//        bilInfoBO.setSitenNm(servcntInfoBO.getSitenNm());
//        bilInfoBO.setEigyoCd(servcntInfoBO.getEigyoCd());
//        bilInfoBO.setEigyoNm(servcntInfoBO.getEigyoNm());
//        bilInfoBO.setScCd(servcntInfoBO.getScCd());
//        bilInfoBO.setScNm(servcntInfoBO.getScNm());
//        if (bilDataCP.getBillId() != null) {
//            bilInfoBO.setBillId(infoTransEquipInfoBO.getBillId());
//            bilInfoBO.setBlrankCd(infoTransEquipInfoBO.getBlrankCd());
//            bilInfoBO.setBlrankNm(infoTransEquipInfoBO.getBlrankNm());
//            bilInfoBO.setBillNm(infoTransEquipInfoBO.getBillNm());
//            bilInfoBO.setBillKnm(infoTransEquipInfoBO.getBillKnm());
//            bilInfoBO.setSisnkaiBiCd(infoTransEquipInfoBO.getSisnkaiBiCd());
//            bilInfoBO.setSisnkaiNm(infoTransEquipInfoBO.getSisnkaiNm());
//        }
//
//        // ビルパネルを更新
//        updateBillPanel(bilInfoBO);
        //IV-V1-2-1 削除終了

    }

    /**
     * <p>[概 要] ビルパネルを更新します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBilInfoBO ビル情報
     */
    private void updateBillPanel(BilInfoBO newBilInfoBO) {

        //IV-V1-2-1 削除開始
//        // エリアを設定
//        if (newBilInfoBO.getSitenNm() == null) {
//            getTextFieldSiten().setText("？？？？？");
//        } else {
//            getTextFieldSiten().setText(newBilInfoBO.getSitenNm());
//        }
//
//        // 県域を設定
//        if (newBilInfoBO.getEigyoNm() == null) {
//            getTextFieldEigyo().setText("？？？？？");
//        } else {
//            getTextFieldEigyo().setText(newBilInfoBO.getEigyoNm());
//        }
//
//        // サービスセンタを設定
//        if (newBilInfoBO.getScNm() == null) {
//            getTextFieldSc().setText("？？？？？？？？？？");
//        } else {
//            getTextFieldSc().setText(newBilInfoBO.getScNm());
//        }
//
//        // ビルを設定
//        getTextFieldBill().setText(createBillText(newBilInfoBO.getBillId(),
//                newBilInfoBO.getBlrankCd(), newBilInfoBO.getBlrankNm(),
//                newBilInfoBO.getBillNm()));
//
//        // ビルツールチップを設定
//        String toolTipText = createToolTipText(
//                    newBilInfoBO.getBillId(), newBilInfoBO.getBillKnm(),
//                    newBilInfoBO.getSisnkaiNm());
//
//        getTextFieldBill().setToolTipText(toolTipText.equals("") ? null : toolTipText);
        //IV-V1-2-1 削除終了

    }

    /**
     * <p>[概 要] ビルテキストフィールドに表示させるテキストを作成し
     *            その文字列を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param billId ビルＩＤ
     * @param blrankCd ビルランクＣＤ
     * @param blrankNm ビルランク名称
     * @param billNm ビル名称
     * @return ビルテキストフィールドに表示させるテキスト
     */
    private String createBillText(String billId, int blrankCd, String blrankNm, String billNm) {

        //IV-V1-2-1 削除開始
//        String blrankText = blrankNm != null && blrankNm.equals("　") ? ""
//            : (blrankNm != null ? blrankNm : "");
//        String billText = billNm != null ? billNm : "";
        //IV-V1-2-1 削除終了
        //IV-V1-2-1 修正行
        //return blrankText + billText;
        return null;
    }

    /**
     * <p>[概 要] ビルテキストフィールドに表示させるツールチップテキストを作成し
     *            その文字列を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param billId ビルＩＤ
     * @param billKnm ビル読み仮名名称
     * @param sisnkaiNm 資産管理会社名称
     * @return ビルテキストフィールドに表示させるツールチップテキスト
     */
    static String createToolTipText(String billId, String billKnm, String sisnkaiNm) {

        //IV-V1-2-1 削除開始
//        if (billId == null) {
//            return "";
//        }
//
//        StringBuffer tooltipText = new StringBuffer();
//
//        tooltipText.append(ClientUtil.TOOL_TIP_HEAD_TEXT);
//
//        tooltipText.append("ビル読み仮名　　：");
//
//        tooltipText.append(createToolTipTextBillKnm(billId, billKnm));
//
//        tooltipText.append("<br>");
//        tooltipText.append("ビル資産管理会社：");
//
//        tooltipText.append(createToolTipTextSisnkaiNm(billId, sisnkaiNm));
//
//        tooltipText.append(ClientUtil.TOOL_TIP_FOOT_TEXT);
        //IV-V1-2-1 削除終了
        //IV-V1-2-1 修正行
        //return tooltipText.toString();
        return null;
    }

    /**
     * <p>[概 要] ツールチップテキストに表示させるビル読み仮名を作成し
     *            その文字列を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param billId ビルＩＤ
     * @param billKnm ビル読み仮名名称
     * @return ツールチップテキストに表示させるビル読み仮名
     */
    // v3_1-56 変更行
    //static String createToolTipTextBillKnm(String billId, String billKnm) {
    private static String createToolTipTextBillKnm(String billId, String billKnm) {

        //IV-V1-2-1 削除開始
//        if (billId == null) {
//            return "";
//        }
//
//        if (billKnm == null) {
//            return "－";
//        }
        //IV-V1-2-1 削除終了
        //IV-V1-2-1 修正行
        //return billKnm;
        return null;
    }

    /**
     * <p>[概 要] ツールチップテキストに表示させる資産管理会社名称を作成し
     *            その文字列を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param billId ビルＩＤ
     * @param sisnkaiNm 資産管理会社名称
     * @return ツールチップテキストに表示させる資産管理会社名称
     */
    // v3_1-56 変更行
    //static String createToolTipTextSisnkaiNm(String billId, String sisnkaiNm) {
    private static String createToolTipTextSisnkaiNm(String billId, String sisnkaiNm) {

        //IV-V1-2-1 削除開始
//        if (billId == null) {
//            return "";
//        }
//
//        if (sisnkaiNm != null) {
//            return sisnkaiNm;
//        }
        //IV-V1-2-1 削除終了
        //IV-V1-2-1 修正行
        //return "";
        return null;
    }

   /**
     * <p>[概 要] 初期情報を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 初期情報
     */
    SystemAlarmTestInitInfoGetReplyMsgBO getInitInfo() {

        //IV-V1-2-1 修正行
        //return initInfo;
        return null;
    }

    /**
     * <p>[概 要] 初期情報を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newInitInfo 初期情報
     */
    void setInitInfo(SystemAlarmTestInitInfoGetReplyMsgBO newInitInfo) {

        //IV-V1-2-1 削除開始
//        initInfo = newInitInfo;
//        initFlg = false;
        //IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] ボタンの活性状態を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param pattern 活性状態パターン
     */
    void setEnabledButton(int pattern) {

        //IV-V1-2-1 削除開始
//        // 0:初期状態（試験可能なＲＥがある場合）
//        // 1:実行ボタン押下
//        // 2:中止ボタン押下（中断中）/実行終了/TimeOut等の異常/要求結果異常/応答結果異常
//        // 3:一時停止ボタン押下（実行中）/中止ボタン押下（実行中）
//        // 4:ビル検索後（ＳＣ／ビル確定）
//        // 5:試験対象の設備なし
//        // 6:一時停止ボタン押下（一時停止中）
//
//        switch(pattern) {
//        case 0:
//            buttonBilSrch.setEnabled(true);
//            buttonAllSelect.setEnabled(true);
//            buttonAllCancel.setEnabled(true);
//            buttonSort.setEnabled(true);
//            buttonFileOutput.setEnabled(true);
//            buttonExecute.setEnabled(false);
//            buttonCancel.setEnabled(false);
//            buttonStopResume.setEnabled(false);
//            buttonClose.setEnabled(true);
//            // v3_1-56 追加開始
//            calendar.getCalendarBtn().setEnabled(true);
//            calendar.getDateTxtFld().setEnabled(true);
//            buttonReadTBSEB.setEnabled(true);
//            buttonClear.setEnabled(true);
//            checkboxSkip.setEnabled(true);
//            checkboxNonDisp.setEnabled(true);
//            // v3_1-56 追加終了
//            break;
//        case 1:
//            buttonBilSrch.setEnabled(false);
//            buttonAllSelect.setEnabled(false);
//            buttonAllCancel.setEnabled(false);
//            buttonSort.setEnabled(false);
//            buttonFileOutput.setEnabled(false);
//            buttonExecute.setEnabled(false);
//            buttonCancel.setEnabled(true);
//            buttonStopResume.setEnabled(true);
//            buttonClose.setEnabled(false);
//            // v3_1-56 追加開始
//            calendar.getCalendarBtn().setEnabled(false);
//            calendar.getDateTxtFld().setEnabled(false);
//            buttonReadTBSEB.setEnabled(false);
//            buttonClear.setEnabled(false);
//            checkboxSkip.setEnabled(false);
//            checkboxNonDisp.setEnabled(false);
//            // v3_1-56 追加終了
//            break;
//        case 2:
//            buttonBilSrch.setEnabled(true);
//            buttonAllSelect.setEnabled(true);
//            buttonAllCancel.setEnabled(true);
//            buttonSort.setEnabled(true);
//            buttonFileOutput.setEnabled(true);
//            buttonExecute.setEnabled(selectedNum > 0 ? true : false);
//            buttonCancel.setEnabled(false);
//            buttonStopResume.setEnabled(false);
//            buttonClose.setEnabled(true);
//            // v3_1-56 追加開始
//            calendar.getCalendarBtn().setEnabled(true);
//            calendar.getDateTxtFld().setEnabled(true);
//            buttonReadTBSEB.setEnabled(true);
//            buttonClear.setEnabled(true);
//            checkboxSkip.setEnabled(true);
//            checkboxNonDisp.setEnabled(true);
//            // v3_1-56 追加終了
//            break;
//        case 3:
//            buttonBilSrch.setEnabled(false);
//            buttonAllSelect.setEnabled(false);
//            buttonAllCancel.setEnabled(false);
//            buttonSort.setEnabled(false);
//            buttonFileOutput.setEnabled(false);
//            buttonExecute.setEnabled(false);
//            buttonCancel.setEnabled(false);
//            buttonStopResume.setEnabled(false);
//            buttonClose.setEnabled(false);
//            // v3_1-56 追加開始
//            calendar.getCalendarBtn().setEnabled(false);
//            calendar.getDateTxtFld().setEnabled(false);
//            buttonReadTBSEB.setEnabled(false);
//            buttonClear.setEnabled(false);
//            checkboxSkip.setEnabled(false);
//            checkboxNonDisp.setEnabled(false);
//            // v3_1-56 追加終了
//            break;
//        case 4:
//            buttonBilSrch.setEnabled(true);
//            buttonAllSelect.setEnabled(false);
//            buttonAllCancel.setEnabled(false);
//            buttonSort.setEnabled(false);
//            buttonFileOutput.setEnabled(false);
//            buttonExecute.setEnabled(false);
//            buttonCancel.setEnabled(false);
//            buttonStopResume.setEnabled(false);
//            buttonClose.setEnabled(true);
//            // v3_1-56 追加開始
//            calendar.getCalendarBtn().setEnabled(false);
//            calendar.getDateTxtFld().setEnabled(false);
//            buttonReadTBSEB.setEnabled(false);
//            buttonClear.setEnabled(false);
//            checkboxSkip.setEnabled(false);
//            checkboxNonDisp.setEnabled(false);
//            // v3_1-56 追加終了
//            break;
//        // v3_1-56 追加開始
//        case 5:
//            buttonBilSrch.setEnabled(true);
//            buttonAllSelect.setEnabled(false);
//            buttonAllCancel.setEnabled(false);
//            buttonSort.setEnabled(false);
//            buttonFileOutput.setEnabled(true);
//            buttonExecute.setEnabled(false);
//            buttonCancel.setEnabled(false);
//            buttonStopResume.setEnabled(false);
//            buttonClose.setEnabled(true);
//            calendar.getCalendarBtn().setEnabled(true);
//            calendar.getDateTxtFld().setEnabled(true);
//            buttonReadTBSEB.setEnabled(true);
//            buttonClear.setEnabled(true);
//            checkboxSkip.setEnabled(true);
//            checkboxNonDisp.setEnabled(true);
//            break;
//        case 6:
//            buttonBilSrch.setEnabled(false);
//            buttonAllSelect.setEnabled(false);
//            buttonAllCancel.setEnabled(false);
//            buttonSort.setEnabled(false);
//            buttonFileOutput.setEnabled(false);
//            buttonExecute.setEnabled(false);
//            buttonCancel.setEnabled(true);
//            buttonStopResume.setEnabled(true);
//            buttonClose.setEnabled(false);
//            calendar.getCalendarBtn().setEnabled(false);
//            calendar.getDateTxtFld().setEnabled(false);
//            buttonReadTBSEB.setEnabled(false);
//            buttonClear.setEnabled(false);
//            checkboxSkip.setEnabled(false);
//            checkboxNonDisp.setEnabled(true);
//            break;
//        // v3_1-56 追加終了
//        default:
//            break;
//        }
        //IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] 選択チェックボックスの活性状態を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param enabled 活性状態
     */
    void setEnabledSelChkBox(boolean enabled) {

        //IV-V1-2-1 削除開始
//        List list = getVisibleTable().getSnapShotGroupRowList();
//        for (int i = 0; i < list.size(); i++) {
//            SystemAlarmTestTableRow row = (SystemAlarmTestTableRow) list.get(i);
//            // 選択チェックボックスの活性状態を設定
//            row.setEnabledSelChkBox(enabled);
//        }
        //IV-V1-2-1 削除終了

    }

    /**
     * <p>[概 要] 選択チェックボックスの選択状態を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param selected 選択状態
     */
    private void setSelectedSelChkBox(boolean selected) {

        //IV-V1-2-1 削除開始
//        List list = getVisibleTable().getSnapShotGroupRowList();
//        for (int i = 0; i < list.size(); i++) {
//            SystemAlarmTestTableRow row = (SystemAlarmTestTableRow) list.get(i);
//            // 選択チェックボックスの選択状態を設定
//            row.setSelectedSelChkBox(selected);
//        }
        //IV-V1-2-1 削除終了

    }

    /**
     * <p>[概 要] 選択チェックボックスの選択数を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return チェックボックス選択数
     */
    int getSelectedNum() {
        //IV-V1-2-1 修正行
        //return selectedNum;
        return 0;
    }

    /**
     * <p>[概 要] 選択チェックボックスの選択数を加算します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2007/11/08 v3_1-56 追加</p>
     */
    void incSelectedNum() {
        //IV-V1-2-1 削除行
        //selectedNum++;
    }

    /**
     * <p>[概 要] 選択チェックボックスの選択数を減算します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2007/11/08 v3_1-56 追加</p>
     */
    void decSelectedNum() {
        //IV-V1-2-1 削除開始
//        selectedNum--;
//
//        if (selectedNum == 0) {
//            if (getButtonStopResume().getText().equals("一時停止")) {
//                // 一時停止／再開ボタンのラベルが"一時停止"の場合
//                // 実行ボタン非活性
//                getButtonExecute().setEnabled(false);
//                // 閉じるボタンにフォーカス移動
//                getButtonClose().requestFocus();
//            } else {
//                // 一時停止／再開ボタンのラベルが"再開"の場合
//                // 再開ボタン非活性
//                getButtonStopResume().setEnabled(false);
//                // 中止ボタンにフォーカス移動
//                getButtonCancel().requestFocus();
//            }
//        }
        //IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] 実施ＲＥ数を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2007/11/08 v3_1-56 追加</p>
     * @param newExecReNum 実施ＲＥ数
     */
    void setExecReNum(int newExecReNum) {
        //IV-V1-2-1 削除行
        //execReNum = newExecReNum;
    }

    /**
     * <p>[概 要] 実施ＲＥ数を加算します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2007/11/08 v3_1-56 追加</p>
     */
    void incExecReNum() {
        //IV-V1-2-1 削除行
        //execReNum++;
    }

    /**
     * <p>[概 要] 実施ＲＥ数を減算します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2007/11/08 v3_1-56 追加</p>
     */
    void decExecReNum() {
        //IV-V1-2-1 削除行
        //execReNum--;
    }

    /**
     * <p>[概 要] 情報転送装置情報件数を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newInfoTransEquipInfoNum 情報転送装置情報件数
     */
    void setInfoTransEquipInfoNum(int newInfoTransEquipInfoNum) {
        //IV-V1-2-1 削除行
        //infoTransEquipInfoNum = newInfoTransEquipInfoNum;
    }

    /**
     * <p>[概 要] 試験の中止状態を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 試験の中止状態
     */
    boolean isCancel() {
        //IV-V1-2-1 修正行
        //return cancelFlg;
        return false;
    }

    /**
     * <p>[概 要] 試験の一時停止／再開状態を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 試験の一時停止／再開状態
     */
    boolean isStopResume() {
        //IV-V1-2-1 修正行
        //return stopResumeFlg;
        return false;
    }

    /**
     * <p>[概 要] ビル検索結果を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビル検索結果
     */
    BilDataCP getBilDataCP() {
        //IV-V1-2-1 修正行
        //return bilDataCP;
        return null;
    }

    /**
     * <p>[概 要] ビル情報を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2007/11/08 v3_1-56 追加</p>
     * @return ビル情報
     */
    BilInfoBO getBilInfoBO() {
        //IV-V1-2-1 修正行
        //return bilInfoBO;
        return null;
    }

    /**
     * <p>[概 要] 実行ボタン押下時の入力日付を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2007/11/08 v3_1-56 追加</p>
     * @return 実行ボタン押下時の入力日付
     */
    String getReadInDate() {
        //IV-V1-2-1 削除行
        //return readInDate;
        return null;
    }

    /**
     * <p>[概 要] 日付テキストフィールドに設定する日付を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2007/11/08 v3_1-56 追加</p>
     * @return 日付テキストフィールドに設定する日付の文字列
     */
    private String getCalendarDate() {
        //IV-V1-2-1 削除開始
//        Date lastDate = null;
//        String inputDate = "";
//
//        SimpleDateFormat df = new SimpleDateFormat();
//
//        if (bilDataCP.getBillId() == null) {
//            // サービスセンタ指定の場合
//
//            if (operInFlg) {
//
//                inputDate = setDate;
//
//            } else {
//
//                // 前回試験実施日管理ファイルから前回試験実施日を取得
//                String tmpDate = SystemAlarmTestLastTestExecIOHelper.inputFile(this, bilDataCP.getScCd());
//
//                // ファイルに前回試験実施日が存在しない場合
//                if (tmpDate == null) {
//                    if (MHH.isDebug()) {
//                        MHH.debug("前回試験実施日が存在しない：sc_cd[" + bilDataCP.getScCd() + "]");
//                    }
//                    setDate = null;
//                    return "";
//                }
//
//                // 文字列を日付に変換
//                try {
//
//                    df.applyPattern("yyyyMMdd");
//                    lastDate = df.parse(tmpDate);
//                } catch (ParseException e) {
//
//                    if (MHH.isDebug()) {
//                        MHH.debug("日付の変換に失敗：前回試験実施日[" + tmpDate + "]");
//                    }
//
//                    setDate = null;
//                    // 変換に失敗した場合は、カレンダーに空白を設定する
//                    return "";
//                }
//
//                // 前回試験実施日＋１日を算出
//                Calendar cal = Calendar.getInstance();
//                cal.setTime(lastDate);
//                cal.add(Calendar.DATE, 1);
//
//                // 日付の有効範囲外の場合
//                if (!dateRangeCheck(cal.getTime())) {
//
//                    if (MHH.isDebug()) {
//                        MHH.debug("日付が有効範囲外：前回試験実施日＋１日[" + cal.getTime() + "]");
//                    }
//
//                    // 設定日付に "未設定" を設定する
//                    setDate = null;
//
//                    return "";
//                }
//
//                df.applyPattern("yyyy/MM/dd");
//                inputDate = df.format(cal.getTime());
//
//                // 設定日付に、取得した日付を設定する
//                setDate = inputDate;
//            }
//
//        } else {
//            // ビル指定の場合
//
//            df.applyPattern("yyyy/MM/dd");
//            inputDate = df.format(new Date());
//
//            // 設定日付に、取得した日付を設定する
//            setDate = inputDate;
//        }
//
//        if (MHH.isDebug()) {
//            MHH.debug("カレンダー設定日付[" + inputDate + "]");
//        }
        //IV-V1-2-1 削除終了
        //IV-V1-2-1 修正行
        //return inputDate;
        return null;
    }

    /**
     * <p>[概 要] 日付の有効範囲チェックを行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2007/11/08 v3_1-56 追加</p>
     * @param inputDate チェックする日付
     * @return 有効範囲内なら true 有効範囲外なら false
     */
    private boolean dateRangeCheck(Date inputDate) {
        //IV-V1-2-1 削除開始
//        // システム日付を取得
//        Calendar cal = Calendar.getInstance();
//        Date sysdate = cal.getTime();
//
//        // システム日付と日付有効範囲よりチェック範囲の日付を算出
//        cal.set(cal.get(Calendar.YEAR), cal.get(Calendar.MONTH), cal.get(Calendar.DATE), 0, 0, 0);
//        cal.set(Calendar.MILLISECOND, 0);
//        cal.add(Calendar.MONTH, initInfo.getDateEffectiveRangeSetupVal() * (-1));
//        Date bottomDate = cal.getTime();
//
//        if (MHH.isDebug()) {
//            MHH.debug("日付有効範囲 = " + initInfo.getDateEffectiveRangeSetupVal());
//            MHH.debug("入力日付：" + inputDate);
//            MHH.debug("範囲：" + bottomDate + "～" + sysdate);
//        }
//
//        // 日付が有効範囲外の場合
//        if (bottomDate.compareTo(inputDate) > 0
//                || sysdate.compareTo(inputDate) < 0) {
//
//            return false;
//        }
        //IV-V1-2-1 削除終了
        //IV-V1-2-1 修正行
        //return true;
        return false;
    }

    /**
     * <p>[概 要] 表示ＲＥ数を算出します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2007/11/08 v3_1-56 追加</p>
     * @return 表示ＲＥ数
     */
    private int calcDispRe() {
        //IV-V1-2-1 削除開始
//        List tableRowList = getVisibleTable().getSnapShotGroupRowList();
//        int size = tableRowList.size();
//
//        HashSet dispRe = new HashSet();
//
//        for (int i = 0; i < size; i++) {
//
//            SystemAlarmTestTableRow row =
//                (SystemAlarmTestTableRow) tableRowList.get(i);
//
//            if (!row.isHidden()) {
//                dispRe.add(row.getInfoTransEquipInfoBO().getXferId());
//            }
//        }
        //IV-V1-2-1 削除終了
        //IV-V1-2-1 修正行
        //return dispRe.size();
        return 0;
    }

    /**
     * <p>[概 要] MM/dd HH:mm(:ss) 形式の日付のMM,DD,HH をゼロサプレスします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2007/11/08 v3_1-56 追加</p>
     * @param dateString 日付
     * @return ゼロサプレスした日付
     */
    private String formatDate(String dateString) {
        //IV-V1-2-1 削除開始
//        if (dateString == null) {
//            return "";
//        }
//        if ("".equals(dateString)) {
//            return "";
//        }
//
//        char[] ch = dateString.toCharArray();
//
//        if (ch[0] == '0') {
//            ch[0] = ' ';
//        }
//        if (ch[3] == '0') {
//            ch[3] = ' ';
//        }
//        if (ch[6] == '0') {
//            ch[6] = ' ';
//        }
        //IV-V1-2-1 削除終了
        //IV-V1-2-1 修正行
        //return new String(ch);
        return null;
    }

    /**
     * <p>[概 要] リストを ',' 付き文字列に変換します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2007/11/08 v3_1-56 追加</p>
     * @param lst リスト
     * @return ',' 付き文字列
     */
    private String listToString(List lst) {
        //IV-V1-2-1 削除開始
//        if (lst == null) {
//            return "";
//        }
//
//        StringBuffer sb = new StringBuffer();
//        int size = lst.size();
//        for (int i = 0; i < size; i++) {
//            String s = (String) lst.get(i);
//            if (i != 0) {
//                sb.append(",");
//            }
//            sb.append(editMdt(s));
//        }
        //IV-V1-2-1 削除終了
        //IV-V1-2-1 修正行
        //return sb.toString();
        return null;
    }

    /**
     * <p>[概 要] 特異情報有りマークのクリック処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2007/11/08 v3_2-365 追加</p>
     * @param tableRow テーブル行
     * @param colIndex クリックしたカラムのインデックス
     */
    void clickTokuiMark(SystemAlarmTestTableRow tableRow, int colIndex) {
        //IV-V1-2-1 削除開始
//        InfoTransEquipInfoBO bo = tableRow.getInfoTransEquipInfoBO();
//
//        // パラメータ生成
//        // 要求種別
//        String reqKind = null;
//        // 東西ＯＰＣ識別
//        String opcCd = String.valueOf(bilDataCP.getOpssbtCd());
//        // 表示対象キー１
//        String dispTargetKey = null;
//
//        // パラメータ編集
//        if (colIndex == SystemAlarmTestConstants.INDEX_TOKUI_BILL) {
//
//            reqKind = "1";
//            dispTargetKey = bo.getBillId();
//
//        } else if (colIndex == SystemAlarmTestConstants.INDEX_TOKUI_M_KEI) {
//
//            reqKind = "2";
//            dispTargetKey = bo.getXferId();
//
//        } else if (colIndex == SystemAlarmTestConstants.INDEX_TOKUI_B_KEI) {
//
//            reqKind = "2";
//            dispTargetKey = bo.getKanniReId();
//
//        } else {
//            // この場合はありえないはず
//            if (MHH.isDebug()) {
//                MHH.debug("想定しない列がクリックされた - colIndex = " + colIndex);
//            }
//            return;
//        }
//
//        if (MHH.isDebug()) {
//            MHH.debug("colIndex = " + colIndex);
//            MHH.debug("要求種別 = " + reqKind);
//            MHH.debug("東西OPC識別 = " + opcCd);
//            MHH.debug("表示対象キー１ = " + dispTargetKey);
//        }
//
//        // 特異情報管理画面呼び出し
//        SpecialtyInfoDispUtil.specialtyInfoDisp(reqKind, opcCd, dispTargetKey);
        //IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] 再読込するかどうかの判定を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2008/02/15 CW31-0173 SI 対応により追加。</p>
     * @return 再読込する場合 true 再読込しない場合 false
     */
    private boolean judgeReload() {
        //IV-V1-2-1 削除開始
//        boolean reloadFlg = true;
//
//        List tableRowList = getVisibleTable().getSnapShotGroupRowList();
//        int size = tableRowList.size();
//
//        // システム警報試験対象のレコードが存在するかを判定
//        for (int i = 0; i < size; i++) {
//
//            SystemAlarmTestTableRow row =
//                (SystemAlarmTestTableRow) tableRowList.get(i);
//
//            InfoTransEquipInfoBO info =
//                row.getInfoTransEquipInfoBO();
//
//            if (info.isSystemAlarmTestTargetFlg()) {
//                // 試験対象の行があれば以降の検索は不要
//                reloadFlg = false;
//                break;
//            }
//        }
        //IV-V1-2-1 削除終了
        //IV-V1-2-1 修正行
        //return reloadFlg;
        return false;
    }
}

/*
 * $Log$
 */
