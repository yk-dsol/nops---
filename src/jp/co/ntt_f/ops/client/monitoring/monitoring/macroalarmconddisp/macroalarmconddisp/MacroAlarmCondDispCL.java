package jp.co.ntt_f.ops.client.monitoring.monitoring.macroalarmconddisp.macroalarmconddisp;

// IV-V1-2-1 追加開始
import java.awt.Color;
import java.awt.Cursor;
import java.awt.Point;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
// IV-V1-2-1 追加終了
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.List;

import javax.swing.BorderFactory;
import javax.swing.JLabel;
// IV-V1-2-1 追加開始
import javax.swing.JButton;
import javax.swing.JScrollPane;
import javax.swing.JViewport;
import javax.swing.border.BevelBorder;
import javax.swing.border.LineBorder;
// IV-V1-2-1 追加終了

import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
import jp.co.ntt_f.ops.base.util.log.FatalErrorLogHelper;
import jp.co.ntt_f.ops.base.util.misc.StringUtil;
// CWK2-0138 PT2 追加行
import jp.co.ntt_f.ops.common.constants.HeHuFlgConstants;
import jp.co.ntt_f.ops.common.constants.KeihoDtSbtFlgConstants;
import jp.co.ntt_f.ops.common.constants.KeihoSibtCdConstants;
import jp.co.ntt_f.ops.common.constants.KeihouSbtCdConstants;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.common.constants.PaddingCharConstants;
import jp.co.ntt_f.ops.common.constants.SetteisbtCdConstants;
import jp.co.ntt_f.ops.client.base.control.ClientCommonInfo;
import jp.co.ntt_f.ops.client.base.gui.adapter.CloseButtonActionAdapter;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseDialog;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseFocusTraversalPolicy;
import jp.co.ntt_f.ops.client.base.gui.widgets.BasePanel;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseButton;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseLabel;
// IV-V1-2-1 変更行
// import jp.co.ntt_f.ops.client.base.gui.widgets.IBaseTableRow;
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.IBaseTableRow;

// IV-V1-2-1 変更開始
// import jp.co.ntt_f.ops.client.base.gui.widgets.BaseCellStyle;
// import jp.co.ntt_f.ops.client.base.gui.widgets.BaseTableDataView;
// import jp.co.ntt_f.ops.client.base.gui.widgets.BaseTable;
// import jp.co.ntt_f.ops.client.base.gui.widgets.BaseTableRow;
// import jp.co.ntt_f.ops.client.base.gui.widgets.BaseTableRowGroup;
// import jp.co.ntt_f.ops.client.base.gui.widgets.BaseTableCellInfo;
// import jp.co.ntt_f.ops.client.base.gui.widgets.IBaseTableRowGroup;
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.BaseCellStyle;
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.BaseTable;
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.BaseTableDataModel;
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.BaseTableRow;
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.BaseTableRowGroup;
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.IBaseTableRowGroup;
// IV-V1-2-1 変更終了


// IV-V1-2-1 追加行
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.MyBevelBorder;

import jp.co.ntt_f.ops.client.base.util.ClientUtil;
import jp.co.ntt_f.ops.client.base.util.FontFactory;
// IV-V1-2-1 追加行
import jp.co.ntt_f.ops.client.common.constants.BaseColorConstants;
import jp.co.ntt_f.ops.client.common.constants.DialogConstants;
import jp.co.ntt_f.ops.client.common.constants.ScreenColorConstants;
import jp.co.ntt_f.ops.client.monitoring.base.AbstractMonitoringFrame;
import jp.co.ntt_f.ops.client.monitoring.monitoring.common.MeasureValueUtil;
import jp.co.ntt_f.ops.message.cs.monitoring.macroalarmconddisp.macroalarmconddisp.MacroAlarmCondDispBO;
import jp.co.ntt_f.ops.message.cs.monitoring.macroalarmconddisp.macroalarmconddisp.MacroAlarmCondDispListBO;
import jp.co.ntt_f.ops.message.cs.monitoring.macroalarmconddisp.macroalarmconddisp.MacroAlarmReqMsgBO;

//IV-V1-2-1 追加行
import jp.co.ntt_f.ops.client.base.util.GraphicsUtil;

import jp.co.ntt_f.ops.message.cs.monitoring.macroalarmconddisp.macroalarmconddisp.MacroAlarmGenCondBO;

// IV-V1-2-1 削除開始
// import com.klg.jclass.table.JCCellBorder;
// import com.klg.jclass.table.JCCellRange;
// import com.klg.jclass.table.JCTableEnum;
// IV-V1-2-1 削除終了


/**
 * <p>[概 要] マクロ警報条件表示です。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] JDK 21.0.8, Raspberry 1.4.1</p>
 * <p>[履 歴] 2005/12/19 CWK2-0330 PT  対応。
 *           2006/06/22 CWK2-0138 PT2 対応。
 *           2006/12/26 v2_2-15 変更。</p>
 *           2007/05/14 CW22-0151SI 変更。
 *           2026/02/20 IV-V1-2-1 変更。</p>
 * <p>Copyright(c) 2005,2027 NTT Anode Energy Corporation. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 久保 崇
 * @author 2006/06/22 原口 雅則 CWK2-0138 PT2 バグ修正
 * @author 2006/12/26 鄭林琳 v2_2-15 変更
 * @author 2007/05/14 方頴慧 CW22-0151SI 変更
 * @author 2026/02/20 閔 太盈 IV-V1-2-1 変更
 */
public class MacroAlarmCondDispCL extends AbstractMonitoringFrame {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: MacroAlarmCondDispCL.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * メインパネルです。
     */
    private BasePanel panelMain = null;

    /**
     * 閉じるボタンです。
     */
    private BaseButton buttonClose = null;

    /**
     * メッセージ表示ダイアログです。
     */
    private BaseDialog dialog = null;

    /**
     * 機能名にマクロ警報条件表示の画面名を設定します。
     */
    private static final String FUNCTION_NAME = "マクロ警報条件表示";

    /**
     * 機能IDにマクロ警報条件表示の画面IDを設定します。
     */
    public static final String FUNCTION_ID = "A070100";

    /**
     * システムエラーの場合に出力するダイアログのメッセージＩＤです。
     */
    private static final String SYSTEM_ERROR_DIALOG = "CZ00102";

    /**
     * システムエラーの場合に出力する異常ログのメッセージＩＤです。
     */
    private static final String SYSTEM_ERROR_LOG = "LZ00104";

    /**
     * 設定値識別ＣＤの値が「0」の時の設定値識別名称です。
     */
    private static final String MEAS_DETECT_VALUE = "検出値";

    /**
     * 設定値識別ＣＤの値が「1」の時の設定値識別名称の定数です。
     */
    private static final String MEAS_SETUP_FIRST_VALUE = "設定値１";

    /**
     * 設定値識別ＣＤの値が「2」の時の設定値識別名称の定数です。
     */
    private static final String MEAS_SETUP_SECOND_VALUE = "設定値２";

    /**
     * 設定値識別ＣＤの値が「3」の時の設定値識別名称の定数です。
     */
    private static final String MEAS_SETUP_MAX_VALUE = "設定値（上限）";

    /**
     * 設定値識別ＣＤの値が「4」の時の設定値識別名称の定数です。
     */
    private static final String MEAS_SETUP_MIN_VALUE = "設定値（下限）";
    
    // IV-V1-2-1 追加開始
    /**
     * 行列の境界値です。
     */
    private static final int ROW_COLUMN_ERROR = -999;

    /**
     * 各カラムの幅です。
     */
    int[] columnWidth = {130, 260, 250, 204, 26, 115};
    // IV-V1-2-1 追加終了
    /**
     * 復旧場合の表示日時です。
     */
    //v2_2-15 変更行
    //private static final String HEHUCD_HU_DT = "--/-- --:--";
    private static final String HEHUCD_HU_DT = "--/-- --:--:--";

    // CWK2-0138 PT2 削除開始
    ///**
    // * 復旧の場合のコード属性１です。
    // */
    //private static final String HEHUCD_FU_CODE = "復旧";
    // CWK2-0138 PT2 削除終了

    /**
     * 設定値識別ＣＤの値が取得出来なかった際の設定値識別名称の定数です。
     */
    private static final int LEN_MEAS_TRBL = 16;

    /**
     * マクロ警報テーブルカラムヘッダのデータです。
     */
    // IV-V1-2-1 変更開始
    // private static final String[][] TABLE_COLUMN_HEDAER = {
    //        {"エリア" + ClientUtil.LINE_SEPARATOR + "県域" + ClientUtil.LINE_SEPARATOR + "サービスセンタ",
    //            "ビル" + ClientUtil.LINE_SEPARATOR + "資産管理会社" + ClientUtil.LINE_SEPARATOR + "フロア",
    //            "設備・号器" + ClientUtil.LINE_SEPARATOR + "資産管理会社",
    //            "警報種別" + ClientUtil.LINE_SEPARATOR + "警報内容" + ClientUtil.LINE_SEPARATOR + "対応分類",
    //            "",
    //            "日時" + ClientUtil.LINE_SEPARATOR + "状況"},
    //        {"", "", "", "", "", ""},
    //        {"", "", "", "", "", ""}};
    private static final String[][] TABLE_COLUMN_HEDAER = {
          {"エリア", "ビル", "設備・号器", "警報種別", "", "日時"},
          {"県域", "資産管理会社", "資産管理会社", "警報内容", "", "状況"},
          {"サービスセンタ", "フロア", "", "対応分類", "", ""}};
    // IV-V1-2-1 変更終了

    /**
     * マクロ警報発生条件テーブルカラムヘッダのデータです。
     */
    // IV-V1-2-1 変更開始
    // private static final String[][] TABLE_GEN_COLUMN_HEDAER = {
    //       {"エリア" + ClientUtil.LINE_SEPARATOR + "県域" + ClientUtil.LINE_SEPARATOR + "サービスセンタ",
    //             "ビル" + ClientUtil.LINE_SEPARATOR + "資産管理会社" + ClientUtil.LINE_SEPARATOR + "フロア",
    //             "設備・号器" + ClientUtil.LINE_SEPARATOR + "資産管理会社",
    //            "警報種別" + ClientUtil.LINE_SEPARATOR + "警報内容" + ClientUtil.LINE_SEPARATOR + "対応分類",
    //            "",
    //            "設定条件" + ClientUtil.LINE_SEPARATOR + "日時" + ClientUtil.LINE_SEPARATOR + "状況"},
    //       {"", "", "", "", "", ""},
    //       {"", "", "", "", "", ""}};
    private static final String[][] TABLE_GEN_COLUMN_HEDAER = {
          {"エリア", "ビル", "設備・号器", "警報種別","", "設定条件"},
          {"県域", "資産管理会社", "資産管理会社", "警報内容","", "日時"},
          {"サービスセンタ", "フロア", "", "対応分類","", "状況"}};
    // IV-V1-2-1 変更終了
    
    // IV-V1-2-1 追加開始
    /**
     *  ヘッダースクロールペインです。
     */
    private JScrollPane macroAlarmDataSPane;
    //IV-V1-2-1 追加終了
    
    /**
     * テーブルカラムヘッダグループの列数です。
     */
    // IV-V1-2-1 変更行
    // private static final int TABLE_COLUMN_SIZE = TABLE_COLUMN_HEDAER[0].length;
    private static final int TABLE_COLUMN_SIZE = 6;

    /**
     * グループのヘッダの行数です。
     */
    private static final int MAIN_DATA_HEADER_ROW = 3;

    /**
     *  詳細行リストのカラムが「警報種別,警報内容,対応分類」である事を示します。
     */
    private static final int DETAIL_COLUMN = 3;

    /**
     * 0件の場合の表示日時です。
     */
    //v2_2-15 変更行
    //private static final String HEHUCD_ZERO_DT = "??/?? ??:??";
    private static final String HEHUCD_ZERO_DT = "??/?? ??:??:??";

    /**
     * マクロ警報条件表示要求電文項目です。
     */
    private List macroAlarmCondDispReqList = null;

    /**
     * マクロ警報条件表示画面受取パラメータです。
     */
    private IMacroAlarmCondDispCP macroAlarmCondDispCP = null;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     *
     */
    public MacroAlarmCondDispCL() {
        // 継承元コンストラクタ呼び出し
        super(true, false, 1028);
        // 初期化
        initialize();
    }

    /**
     * マクロ警報テーブルです。
     */
    private BaseTable tableMacroAlarm = null;
    
    // IV-V1-2-1 追加開始
    /**
     * マクロ警報データテーブルです。
     */
    private BaseTable tableMacroAlarmData = null;
    
    /**
     * マクロ警報データテーブルの表示状態です。
     */
    private boolean tableMacroAlarmDataOpenStatus = true;
    // IV-V1-2-1 追加終了
    
    /**
     * マクロ警報テーブル（マクロ警報発生条件テーブル）の行カウントです。
     */
    private int macroRowSize = 0;

    /**
     * マクロ警報発生条件のメインデータのサイズ
     */
    private int macroGenMainSize = 0;

    /**
     * マクロ警報発生条件テーブルです。
     */
    private BaseTable tableMacroAlarmGen = null;
    
    // IV-V1-2-1 追加開始
    /**
     * マクロ警報発生条件データテーブルです。
     */
    private BaseTable tableMacroAlarmGenData = null;
 
    /**
     * マクロ警報発生条件データテーブルの表示状態です。
     */
    private boolean tableMacroAlarmGenDataOpenStatus = true;
    // IV-V1-2-1 追加終了
    
    /**
     * マクロ警報のラベルです。
     */
    private BaseLabel labelMacroAlarm = null;

    /**
     * マクロ警報発生条件のラベルです。
     */
    private BaseLabel labelMacroAlarmGen = null;
    
    // IV-V1-2-1 追加開始
    /**
     * ヘッダテーブル行の縦のサイズです。
     */
    private static final int TABLE_ROW_HEIGHT = 21;
     
    /**
     * データテーブル行の縦のテーブル行のサイズです。
     */
    private static final int DATA_ROW_HEIGHT =  21;
    // IV-V1-2-1 追加終了
     
    

    /**
     * <p>[概 要] 初期処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void initialize() {

        // 機能IDを設定
        this.setFunctionId(FUNCTION_ID);

        // タイトルを設定
        this.setTitle(FUNCTION_NAME);

        // 位置、サイズ設定
        // IV-V1-2-1 変更行
        // this.setBounds(ClientUtil.getKeepRectangle(FUNCTION_ID, 1028, 542));
        this.setBounds(ClientUtil.getKeepRectangle(FUNCTION_ID, 1028 + GraphicsUtil.WINDOW_MARGIN_LEFT + GraphicsUtil.WINDOW_MARGIN_RIGHT, 542 + GraphicsUtil.WINDOW_MARGIN_TOP + GraphicsUtil.WINDOW_MARGIN_BOTTOM));
        
        
        // コンテントペインを設定
        this.setContentPane(getPanelMain());

        // フォーカストラヴァーサルポリシーを生成
        BaseFocusTraversalPolicy order = new BaseFocusTraversalPolicy();

        // 「閉じるボタン」をフォーカスオーダーの最初に設定
        order.addOrderComponent(buttonClose);

        // フォーカストラヴァーサルポリシーをフレームに設定
        this.setFocusTraversalPolicy(order);
    }

    /**
     * <p>[概 要] 親画面から遷移パラメータ受け取ります。</p>
     * <p>[備 考] 親画面からは配列の要素数分だけ実行されます。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newMacroICondCP 遷移パラメータ情報
     */
    public void receiveParentParameter(IMacroAlarmCondDispCP newMacroICondCP) {

        // マクロ警報条件表示情報要求電文項目
        macroAlarmCondDispReqList = new ArrayList();
        try {
            // 画面間パラメータ受け取り
            this.macroAlarmCondDispCP = newMacroICondCP;
            if (macroAlarmCondDispCP == null) {
                setErrorMsgDlg(new Exception());
                return;
            }

            // 東西ＯＰＣ識別ＣＤを配列に追加
            macroAlarmCondDispReqList.add(new Integer(macroAlarmCondDispCP.getA070100EandwOpcDistingCd()));

            // 警報履歴ＩＤを配列に追加
            macroAlarmCondDispReqList.add(new Long(macroAlarmCondDispCP.getA070100AlarmHistoryID()));

            // ビルＩＤ
            macroAlarmCondDispReqList.add(macroAlarmCondDispCP.getA070100BillID());
        } catch (Exception e) {
            setErrorMsgDlg(e);
        }
    }

    /**
     * <p>[概 要] 画面の初期要求処理を行います。</p>
     * <p>[詳 細] 親画面からは配列の要素数分だけ実行されます。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public void displayMacroAlarmCondDispInfo() {

        // マクロ警報条件表示情報取得処理を非同期で行うスレッド呼出
        MacroAlarmCondDispEventThread thrd = new MacroAlarmCondDispEventThread(this,
                MacroAlarmReqMsgBO.MACRO_ALARM_COND_DISP_MESSAGE_ID,
                    macroAlarmCondDispReqList);
        thrd.start();
    }

    /**
     * <p>[概 要] ダイアログのボタン押下結果を受けます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param answer ボタン押下結果
     */
    public void receiveDialogAnswer(int answer) {
        // 閉じる実行処理
        closeActionPerformed();
    }

    /**
     * <p>[概 要] 閉じるボタン押下結果を受けます。</p>
     * <p>[詳 細] マクロ警報条件表示画面のリソースを開放します。</p>
     * <p>[備 考] disposeメソッドでリソースを開放します。</p>
     */
    public void closeActionPerformed() {
        // マクロ警報条件表示画面のリソースを開放
        this.dispose();
    }

    /**
     * <p>[概 要] メインパネルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return BasePanel メインパネル
     */
    private BasePanel getPanelMain() {
        if (panelMain == null) {
            labelMacroAlarmGen = new BaseLabel();
            labelMacroAlarm = new BaseLabel();
            panelMain = new BasePanel();

            panelMain.setLayout(null);
            labelMacroAlarm.setLocation(10, 5);
            labelMacroAlarm.setSize(120, 20);
            labelMacroAlarm.setText("マクロ警報");
            labelMacroAlarmGen.setLocation(10, 173);
            labelMacroAlarmGen.setSize(120, 20);
            labelMacroAlarmGen.setText("マクロ警報発生条件");
            panelMain.add(getButtonClose(), null);
            panelMain.add(getTableMacroAlarm(), null);
            panelMain.add(getTableMacroAlarmGen(), null);
            panelMain.add(labelMacroAlarm, null);
            panelMain.add(labelMacroAlarmGen, null);
        }
        return panelMain;
    }

    /**
     * <p>[概 要] エラーダイアログを出します。</p>
     * <p>[詳 細] Exceptionを受け取りエラーダイアログを出します。</p>
     * <p>[備 考] タイトルにエラーが起きた時間を出します。</p>
     * @param e Exception（エラー）
     */
    private void setErrorMsgDlg(Exception e) {

        // ダイアログを生成
        dialog = BaseDialog.createDialog(this,
                FUNCTION_NAME,
                null,
                DialogConstants.BUTTON_KIND_OK,
                DialogConstants.MESSAGE_KIND_ERROR,
                SYSTEM_ERROR_DIALOG);

        // ダイアログを表示
        dialog.showDialog();

        // ログ出力
        FatalErrorLogHelper logHelper = new FatalErrorLogHelper();
        logHelper.setExecutorName(FUNCTION_NAME);
        logHelper.setUserId((ClientCommonInfo.getInstance()).getUserId());
        logHelper.setMessageId(SYSTEM_ERROR_LOG);
        logHelper.setException(e);
        logHelper.writeLog();
    }

    /**
     * <p>[概 要] 閉じるボタンを返します。</p>
     * <p>[詳 細] 閉じるボタン専用のアクションリスナーを登録します。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 閉じるボタン
     */
    private BaseButton getButtonClose() {
        if (buttonClose == null) {
            buttonClose = new BaseButton("閉じる");
            buttonClose.setLocation(904, 480);
            // 閉じるボタン専用のアクションリスナーを登録
            buttonClose.addActionListener(new CloseButtonActionAdapter(this));
        }
        return buttonClose;
    }

    /**
     * <p>[概 要] マクロ警報テーブルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return マクロ警報テーブル
     */
    private BaseTable getTableMacroAlarm() {
        if (tableMacroAlarm == null) {
          
            // IV-V1-2-1 削除行
            // tableMacroAlarm = new BaseTable();
          
            // IV-V1-2-1 追加開始
            BaseTableDataModel model = new BaseTableDataModel();
            tableMacroAlarm = new BaseTable(model, columnWidth);
            // IV-V1-2-1 追加終了
            
            // IV-V1-2-1 削除行
            // テーブルの高さを23ピクセルで設定
            // tableMacroAlarm.setPixelHeight(JCTableEnum.ALL, 23);

            // IV-V1-2-1 削除行
            // セルタイプを設定
            // tableMacroAlarm.getCellAreaHandler().setTableCellInfo(new BaseTableCellInfo());
            
            // テーブルのサイズと位置を設定
            tableMacroAlarm.setLocation(10, 30);
            // IV-V1-2-1 変更行
            // tableMacroAlarm.setSize(1002, 138);
            tableMacroAlarm.setSize(985, TABLE_ROW_HEIGHT * 3);
            
            // カラムヘッダーを生成(カラム数)
            BaseTableRowGroup columnHeader = new BaseTableRowGroup(TABLE_COLUMN_SIZE);

            // テーブルヘッダー作成
            for (int grouploop = 0; grouploop < TABLE_COLUMN_HEDAER.length; grouploop++) {
                //カラムヘッダ行の生成
                BaseTableRow colRow = new BaseTableRow(TABLE_COLUMN_SIZE);

                for (int rowloop = 0; rowloop < TABLE_COLUMN_SIZE; rowloop++) {
                  
                    // IV-V1-2-1 追加行
                    // 行の高さを設定
                    colRow.setHeight(TABLE_ROW_HEIGHT);
                  
                    //カラムヘッダセルの値を設定
                    colRow.setValueAt(TABLE_COLUMN_HEDAER[grouploop][rowloop], rowloop);
                    //colRow.
                    //カラムヘッダ行のセルスタイルの設定
                    BaseCellStyle cellStyle = new BaseCellStyle();
                    cellStyle.setEditable(false);
                    
                    // IV-V1-2-1 追加開始
                    if (grouploop == 0) {
                        if(rowloop == 3) {
                            cellStyle.setBorder(new MyBevelBorder(BevelBorder.RAISED, true, true,
                                  false, false));
                        
                        } else if(rowloop == 4) {
                            cellStyle.setBorder(new MyBevelBorder(BevelBorder.RAISED, true, false,
                                  false, true));
                        } else {
                            cellStyle.setBorder(new MyBevelBorder(BevelBorder.RAISED, true, true,
                                  false, true));
                        }
                    } else if(grouploop == 1) {
                        if(rowloop == 3) {
                            cellStyle.setBorder(new MyBevelBorder(BevelBorder.RAISED, false, true,
                                  false, false)); 
                        } else if(rowloop == 4) {
                            cellStyle.setBorder(new MyBevelBorder(BevelBorder.RAISED, false, false,
                                  false, true));
                        } else {
                            cellStyle.setBorder(new MyBevelBorder(BevelBorder.RAISED, false, true,
                                  false, true));
                        }
                    } else {
                        if(rowloop == 3) {
                            cellStyle.setBorder(new MyBevelBorder(BevelBorder.RAISED, false, true,
                                  true, false));
                        } else if(rowloop == 4) {
                            cellStyle.setBorder(new MyBevelBorder(BevelBorder.RAISED, false, false,
                                  true, true));
                        } else {
                            cellStyle.setBorder(new MyBevelBorder(BevelBorder.RAISED, false, true,
                                  true, true));
                        }

                    }
                    // IV-V1-2-1 追加終了
                    
                    // ▼ボタン
                    if (rowloop == 4) {
                            // 2段目
                        if (grouploop == 1) {
                            BaseButton buttonAllHidden = new BaseButton("▲");
                            buttonAllHidden.setSize(20, 19);
                            buttonAllHidden.setContentAreaFilled(false);
                            buttonAllHidden.setBorder(BorderFactory.createEmptyBorder());
                            buttonAllHidden.addActionListener(new ActionListener() {
                                public void actionPerformed(ActionEvent event) {
                                    try {
                                        // マクロ警報テーブル全詳細行非表示実行処理
                                        macroButtonAllHiddenActionPerformed(event);
                                    } catch (Exception e) {
                                        setErrorMsgDlg(e);
                                    }
                                }
                            });
                            colRow.setValueAt(buttonAllHidden, rowloop);

                            // 3段目
                        } else if (grouploop == 2) {
                            BaseButton buttonAllShow = new BaseButton("▼");
                            buttonAllShow.setSize(20, 19);
                            buttonAllShow.setContentAreaFilled(false);
                            buttonAllShow.setBorder(BorderFactory.createEmptyBorder());
                            buttonAllShow.addActionListener(new ActionListener() {

                                public void actionPerformed(ActionEvent event) {
                                    try {
                                        // マクロ警報テーブル全詳細行表示実行処理
                                        macroButtonAllShowActionPerformed(event);
                                    } catch (Exception e) {
                                        setErrorMsgDlg(e);
                                    }
                                }
                            });
                            colRow.setValueAt(buttonAllShow, rowloop);
                        }
                    }
                     
                    
                  // IV-V1-2-1 削除開始
                  // セルボーダーサイド
                  // int cellBorderSide = 0;
                  // 左右のセルボーダーサイドの設定。
                  // if (rowloop == 3) {
                  // 3列目ボタンはセルの左側のセルボーダー有り。
                  //   cellBorderSide = cellBorderSide | JCTableEnum.BORDERSIDE_LEFT;
                  // } else if (rowloop == 4) {
                  //   4列目はセルのセルの右側のセルボーダー有り。
                  //   cellBorderSide = cellBorderSide | JCTableEnum.BORDERSIDE_RIGHT;
                  // } else {
                  //   それ以外は左右のセルボーダー有り。
                  //   cellBorderSide = cellBorderSide | JCTableEnum.BORDERSIDE_LEFT | JCTableEnum.BORDERSIDE_RIGHT;
                  // }

                  // 上下のセルボーダーサイドを設定
                  // if (grouploop == 0) {
                  //     if (rowloop != 4) {

                  //     カラムヘッダの0行目のときは上下側ボーダー有り
                  //     cellBorderSide = cellBorderSide | JCTableEnum.BORDERSIDE_TOP | JCTableEnum.BORDERSIDE_BOTTOM;
                   
                  //  } else {
                  //     cellBorderSide = cellBorderSide | JCTableEnum.BORDERSIDE_TOP;
                  //  }
                  // } else if (grouploop == 2 || rowloop >= 5 && grouploop == 1) {
                  //   cellBorderSide = cellBorderSide | JCTableEnum.BORDERSIDE_BOTTOM;
                  // }

                  // セルボーダーサイドを設定
                
                  // cellStyle.setCellBorderSides(cellBorderSide);
                  // cellStyle.setCellBorder(new JCCellBorder(JCTableEnum.BORDER_ETCHED_OUT));
                  // IV-V1-2-1 削除終了
                    
                  // IV-V1-2-1 追加行
                  cellStyle.setBackground(new Color(205, 205, 205));
                  
                  cellStyle.setHorizontalAlignment(JLabel.CENTER);
                  cellStyle.setVerticalAlignment(JLabel.CENTER);
                  colRow.setCellStyleAt(cellStyle, rowloop);
                }
                //カラムヘッダ行グループに追加する
                columnHeader.addTableRow(colRow);
            }
            
            // IV-V1-2-1 削除開始
            // 列幅
            // int[] columnWidth = {130, 260, 250, 204, 26, 115};

            // テーブルへヘッダ行の設定
            // tableMacroAlarm.setColumnHeader(columnHeader, columnWidth);

            //カラムヘッダのスパン(マージ)を設定。
            // tableMacroAlarm.addSpannedRange(new JCCellRange(0, 0, 2, 0));
            // tableMacroAlarm.addSpannedRange(new JCCellRange(0, 1, 2, 1));
            // tableMacroAlarm.addSpannedRange(new JCCellRange(0, 2, 2, 2));
            // tableMacroAlarm.addSpannedRange(new JCCellRange(0, 3, 2, 3));
            // tableMacroAlarm.addSpannedRange(new JCCellRange(0, 4, 0, 4));
            // tableMacroAlarm.addSpannedRange(new JCCellRange(0, 5, 2, 5));
            // IV-V1-2-1 削除終了
            
            // IV-V1-2-1 追加行
            tableMacroAlarm.setColumnHeader(columnHeader);
        }
        // IV-V1-2-1 追加行
        tableMacroAlarm.repaint();
        
        return tableMacroAlarm;
    }

    /**
     * <p>[概 要] マクロ警報発生条件テーブルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return マクロ警報発生条件テーブル
     */
    private BaseTable getTableMacroAlarmGen() {
        if (tableMacroAlarmGen == null) {
            // IV-V1-2-1 削除行
            // tableMacroAlarmGen = new BaseTable();
          
            // IV-V1-2-1 追加開始
            BaseTableDataModel model = new BaseTableDataModel();
            tableMacroAlarmGen = new BaseTable(model, columnWidth);
            // IV-V1-2-1 追加終了
            
            // テーブルの高さを23ピクセルに設定
            // IV-V1-2-1 削除行
            // tableMacroAlarmGen.setPixelHeight(JCTableEnum.ALL, 23);

            // セルタイプを設定
            // IV-V1-2-1 削除行
            // tableMacroAlarmGen.getCellAreaHandler().setTableCellInfo(new BaseTableCellInfo());

            // テーブルのサイズと位置を設定
            tableMacroAlarmGen.setLocation(10, 198);
            // IV-V1-2-1 変更行
            // tableMacroAlarmGen.setSize(1002, 276);
            tableMacroAlarmGen.setSize(985, TABLE_ROW_HEIGHT * 3);

            //カラムヘッダ行グループの生成
            BaseTableRowGroup columnHeader = new BaseTableRowGroup(TABLE_COLUMN_SIZE);

            // テーブルヘッダー作成
            for (int grouploop = 0; grouploop < TABLE_GEN_COLUMN_HEDAER.length; grouploop++) {
                //カラムヘッダ行の生成
                BaseTableRow colRow = new BaseTableRow(TABLE_COLUMN_SIZE);

                for (int rowloop = 0; rowloop < TABLE_COLUMN_SIZE; rowloop++) {
                    //カラムヘッダセルの値を設定
                    colRow.setValueAt(TABLE_GEN_COLUMN_HEDAER[grouploop][rowloop], rowloop);
                    //colRow.
                    //カラムヘッダ行のセルスタイルの設定
                    BaseCellStyle cellStyle = new BaseCellStyle();
                    cellStyle.setEditable(false);
                    
                    // IV-V1-2-1 追加行
                    // 行の高さを設定
                    colRow.setHeight(TABLE_ROW_HEIGHT);
                    
                    // IV-V1-2-1 追加開始
                    if (grouploop == 0) {
                        if(rowloop == 3) {
                            cellStyle.setBorder(new MyBevelBorder(BevelBorder.RAISED, true, true,
                                  false, false));
                        
                        } else if(rowloop == 4) {
                            cellStyle.setBorder(new MyBevelBorder(BevelBorder.RAISED, true, false,
                                  false, true));
                        } else {
                            cellStyle.setBorder(new MyBevelBorder(BevelBorder.RAISED, true, true,
                                  false, true));
                        }
                    } else if(grouploop == 1) {
                        if(rowloop == 3) {
                            cellStyle.setBorder(new MyBevelBorder(BevelBorder.RAISED, false, true,
                                  false, false)); 
                        } else if(rowloop == 4) {
                            cellStyle.setBorder(new MyBevelBorder(BevelBorder.RAISED, false, false,
                                  false, true));
                        } else {
                            cellStyle.setBorder(new MyBevelBorder(BevelBorder.RAISED, false, true,
                                  false, true));
                        }
                    } else {
                        if(rowloop == 3) {
                            cellStyle.setBorder(new MyBevelBorder(BevelBorder.RAISED, false, true,
                                  true, false));
                        } else if(rowloop == 4) {
                            cellStyle.setBorder(new MyBevelBorder(BevelBorder.RAISED, false, false,
                                  true, true));
                        } else {
                            cellStyle.setBorder(new MyBevelBorder(BevelBorder.RAISED, false, true,
                                  true, true));
                        }
                    }
                    // IV-V1-2-1 追加終了
                    
                    
                    // ▼ボタン
                    if (rowloop == 4) {
                            // 2段目
                        if (grouploop == 1) {
                            BaseButton buttonAllHidden = new BaseButton("▲");
                            buttonAllHidden.setSize(20, 19);
                            buttonAllHidden.setContentAreaFilled(false);
                            buttonAllHidden.setBorder(BorderFactory.createEmptyBorder());
                            buttonAllHidden.addActionListener(new ActionListener() {
                                public void actionPerformed(ActionEvent event) {
                                    try {
                                        // マクロ警報発生条件テーブル全詳細行非表示実行処理
                                        macroGenButtonAllHiddenActionPerformed(event);
                                    } catch (Exception e) {
                                        setErrorMsgDlg(e);
                                    }
                                }
                            });
                            colRow.setValueAt(buttonAllHidden, rowloop);

                            // 3段目
                        } else if (grouploop == 2) {
                            BaseButton buttonAllShow = new BaseButton("▼");
                            buttonAllShow.setSize(20, 19);
                            buttonAllShow.setContentAreaFilled(false);
                            buttonAllShow.setBorder(BorderFactory.createEmptyBorder());
                            buttonAllShow.addActionListener(new ActionListener() {
                                // マクロ警報発生条件テーブル全詳細行表示実行処理
                                public void actionPerformed(ActionEvent event) {
                                    try {
                                        // マクロ警報発生条件テーブル全詳細行表示実行処理
                                        macroGenButtonAllShowActionPerformed(event);
                                    } catch (Exception e) {
                                        setErrorMsgDlg(e);
                                    }
                                }
                            });
                            colRow.setValueAt(buttonAllShow, rowloop);
                        }
                    }

                    // IV-V1-2-1 削除開始
                    // セルボーダーサイド
                    // int cellBorderSide = 0;

                    // 左右のセルボーダーサイドの設定。
                    // if (rowloop == 3) {
                           // 3列目ボタンはセルの左側のセルボーダー有り
                    //     cellBorderSide = cellBorderSide | JCTableEnum.BORDERSIDE_LEFT;
                    // } else if (rowloop == 4) {
                           // 4列目はセルのセルの右側のセルボーダー有り
                    //     cellBorderSide = cellBorderSide | JCTableEnum.BORDERSIDE_RIGHT;
                    // } else {
                           // それ以外は左右のセルボーダー有り
                    //     cellBorderSide = cellBorderSide | JCTableEnum.BORDERSIDE_LEFT | JCTableEnum.BORDERSIDE_RIGHT;
                    // }

                    // 上下のセルボーダーサイドを設定
                    // if (grouploop == 0) {
                    //     if (rowloop != 4) {
                               // カラムヘッダの0行目のときは上下側ボーダー有り
                    //         cellBorderSide = cellBorderSide | JCTableEnum.BORDERSIDE_TOP
                    //         | JCTableEnum.BORDERSIDE_BOTTOM;
                    //     } else {
                    //         cellBorderSide = cellBorderSide | JCTableEnum.BORDERSIDE_TOP;
                    //     }
                    // } else if (grouploop == 2 || rowloop >= 5 && grouploop == 1) {
                    //     cellBorderSide = cellBorderSide | JCTableEnum.BORDERSIDE_BOTTOM;
                    // }

                    // セルボーダーサイドを設定
                    // cellStyle.setCellBorderSides(cellBorderSide);
                    // cellStyle.setCellBorder(new JCCellBorder(JCTableEnum.BORDER_ETCHED_OUT));
                    // IV-V1-2-1 削除終了
                    
                    // IV-V1-2-1 追加行
                    cellStyle.setBackground(new Color(205, 205, 205));
                    
                    cellStyle.setHorizontalAlignment(JLabel.CENTER);
                    cellStyle.setVerticalAlignment(JLabel.CENTER);
                    colRow.setCellStyleAt(cellStyle, rowloop);
                }
                //カラムヘッダ行グループに追加する
                columnHeader.addTableRow(colRow);
            }

            //列幅
            // IV-V1-2-1 削除開始
            // int[] columnWidth = {130, 260, 250, 204, 26, 115};
            // テーブルへヘッダ行の設定
            // tableMacroAlarmGen.setColumnHeader(columnHeader, columnWidth);
  
            //カラムヘッダのスパン(マージ)を設定。
            // tableMacroAlarmGen.addSpannedRange(new JCCellRange(0, 0, 2, 0));
            // tableMacroAlarmGen.addSpannedRange(new JCCellRange(0, 1, 2, 1));
            // tableMacroAlarmGen.addSpannedRange(new JCCellRange(0, 2, 2, 2));
            // tableMacroAlarmGen.addSpannedRange(new JCCellRange(0, 3, 2, 3));
            // tableMacroAlarmGen.addSpannedRange(new JCCellRange(0, 4, 0, 4));
            // tableMacroAlarmGen.addSpannedRange(new JCCellRange(0, 5, 2, 5));
            // IV-V1-2-1 削除終了
            
            // IV-V1-2-1 追加行
            tableMacroAlarmGen.setColumnHeader(columnHeader);
        }
        return tableMacroAlarmGen;
    }

    /**
     * <p>[概 要] マクロ警報情報、マクロ警報発生条件情報の行グループを作成します。</p>
     * <p>[詳 細] マクロ警報情報、マクロ警報発生条件情報両方の行グループを作成します。</p>
     * <p>[備 考] 引数のmacroInfoFlgは表示用データ作成の際、マクロ警報情報のデータ作成を行うのか
     *            マクロ警報発生条件情報のデータ作成を行うのかを判断する為に使用します。</p>
     * @param macroAlaramBO メインデータ
     * @param macroInfoFlg マクロ警報情報、マクロ警報発生条件情報の判断に使用するフラグ
     * @return メインテーブル行グループ
     */
    private BaseTableRowGroup createTableRowGroup(MacroAlarmGenCondBO macroAlaramBO, int macroInfoFlg) {

        // 行グループの単位を設定
        BaseTableRowGroup detailRowGroup = null;

        // 警報計測値履歴情報の取得
        ArrayList macroAlarmCondDispList = (ArrayList) macroAlaramBO.getDetailList();

        // 警報計測値履歴情報の表示用の取得に使用する警報識別ＣＤ、設備Ｉ/Ｆ種別ＣＤを取得
        int sibtCD = macroAlaramBO.getKeihoSibtCD();
        int sotiIFCD = macroAlaramBO.getSotiIFCD();
        //CW22-0151SI 修正開始
        // 警報計測値履歴情報を表示用に整形
        //macroAlarmCondDispList = setListMeasValue(macroAlarmCondDispList, sibtCD, sotiIFCD);
        if (macroAlaramBO.getKeihoSibtCD() == KeihoSibtCdConstants.TIME_THRESHOLD) {
            // 時間しきい値情報を表示用に整形
            macroAlarmCondDispList = setListMeasValue(macroAlaramBO, sibtCD, sotiIFCD);
            
        } else {
            // 警報計測値履歴情報を表示用に整形
            macroAlarmCondDispList = setListMeasValue(macroAlarmCondDispList, sibtCD, sotiIFCD);
        }

        //CW22-0151SI 修正終了

        // テーブル行全体リストの宣言
        ArrayList macroDispRowAll = new ArrayList();

        // メイン行リストを取得
        ArrayList listDispRowMain = setMainData(macroAlaramBO, macroInfoFlg);

        // 警報計測値履歴行リストを取得
        ArrayList listDispRowDetail = setMeasValue(macroAlarmCondDispList);

        // テーブル行全体のサイズ
        macroRowSize = listDispRowDetail.size() + MAIN_DATA_HEADER_ROW;

        // 表示用のメイン行リストを表示用のテーブル行全体リストに格納
        int listDispRowMainSize = listDispRowMain.size();
        for (int i = 0; i < listDispRowMainSize; i++) {
            // 表示用のテーブル行全体リストに追加
            macroDispRowAll.add(listDispRowMain.get(i));
        }
        
        // マクロ警報発生条件のメインデータのサイズを取得（ヘッダーの"▲▼"ボタンに使用）
        if (macroInfoFlg == 1) {
            macroGenMainSize = macroDispRowAll.size();
        }

        // 警報計測値履歴を格納
        int rowDetailCnt = listDispRowDetail.size();
        for (int i = 0; i < rowDetailCnt; i++) {
            ArrayList listTempRow = (ArrayList) listDispRowDetail.get(i);

            //  詳細行リストの指定箇所が空文字以外の場合
            if (!listTempRow.get(DETAIL_COLUMN).toString().trim().equals("")) {

                // 表示用のテーブル行全体リストに追加
                macroDispRowAll.add(listDispRowDetail.get(i));
            }
        }
     
        // 行グループを生成
        detailRowGroup = new BaseTableRowGroup(TABLE_COLUMN_SIZE, macroRowSize);

        // 表示用テーブル行全体リストの数だけループ(行データ)
        int rowAllCnt = macroDispRowAll.size();
        for (int rowloop = 0; rowloop < rowAllCnt; rowloop++) {
            
            // 一覧テーブルの単行を生成
            BaseTableRow detailRow = new BaseTableRow(TABLE_COLUMN_SIZE);

            // 表示用のテーブル単行リストを取得
            ArrayList macroDispRow = (ArrayList) macroDispRowAll.get(rowloop);

            // 表示用のテーブル単行リストの数だけループ(列データ)
            int macroDispRowSize = macroDispRow.size();
            for (int column = 0; column < macroDispRowSize; column++) {

                // 1行5列目の場合(▲ボタンの表示処理)
                if (rowloop == 0 && column == 4) {

                    // マクロ警報テーブルの単行に設定
                    detailRow.setValueAt("", column);

                    // 表示用の警報計測値履歴情報の行リストがない場合
                    if (3 < rowAllCnt) {

                        // 詳細行非表示ボタンを生成
                        BaseButton buttonHidden = new BaseButton("▲");

                        // 透過プロパティを設定
                        buttonHidden.setContentAreaFilled(false);

                        // 空のボーダを設定
                        buttonHidden.setBorder(BorderFactory.createEmptyBorder());

                        // 詳細行非表示ボタンのアクションを登録
                        if (macroInfoFlg == 0) {
                            buttonHidden.addActionListener(
                                    new MacroTableRowButtonActionAdapter(detailRowGroup, buttonHidden));
                        } else {
                            buttonHidden.addActionListener(
                                    new MacroGenTableRowButtonActionAdapter(detailRowGroup, buttonHidden));
                        }

                        // テーブルの単行に設定
                        detailRow.setValueAt(buttonHidden, column);
                    }

                // 表示用のテーブル行全体リストのサイズを判定して4列目の場合
                } else if (rowAllCnt == MAIN_DATA_HEADER_ROW && column == 4) {
                    detailRow.setValueAt("", column);
    
                // 上記以外の場合
                } else {
                    // テーブルの単行に設定
                    detailRow.setValueAt(macroDispRow.get(column), column);
                }
                
                // IV-V1-2-1 追加行
                detailRow.setHeight(DATA_ROW_HEIGHT);
                    
                // セルスタイルを設定
                // CWK2-0138 PT2 修正開始
                //detailRow.setCellStyleAt(setCellStyle(rowloop, column, macroRowSize,
                //        macroAlaramBO.getKeihouSbtCD(), macroAlaramBO.getHeHuNM()), column);
                detailRow.setCellStyleAt(setCellStyle(rowloop, column, macroRowSize,
                      macroAlaramBO.getKeihouSbtCD(), macroAlaramBO.getHeHuFlg()), column);
                // CWK2-0138 PT2 修正終了
            }

            // マクロ警報テーブルの行グループに追加
            detailRowGroup.addTableRow(detailRow);
        }

        //テーブルに行グループを設定
        return detailRowGroup;
    }

    /**
     * <p>[概 要] セルスタイルを返します。</p>
     * <p>[詳 細] 一セル内の制御を行います。</p>
     * <p>[備 考] 特にありません。</p>
     * @param row 行番号
     * @param col 列番号
     * @param groupSize サイズ
     * @param alarmSbtCD 警報種別ＣＤ
     * @param heHuFlg 発生・復旧フラグ
     * @return セルスタイル
     */
    // CWK2-0138 PT2 修正開始
    //private BaseCellStyle setCellStyle(
    //        int row,
    //        int col,
    //        int groupSize,
    //        int alarmSbtCD,
    //        String newDispRest)
    private BaseCellStyle setCellStyle(
            int row,
            int col,
            int groupSize,
            int alarmSbtCD,
            int heHuFlg)
    // CWK2-0138 PT2 修正終了
    {

        // セルスタイルの生成
        BaseCellStyle cellStyle = new BaseCellStyle();
        
        // IV-V1-2-1 削除開始
        // セルボーダーサイド
        // int cellBorderSide = 0;
        // if (row == 0) {
               // 1行目は上側にセルボーダー有り。下側はなし。
        //     cellBorderSide = JCTableEnum.BORDERSIDE_TOP;
        // } else if (row == groupSize - 1) {
               // 最終行のときは下側にセルボーダーを設定。
        //     cellBorderSide = JCTableEnum.BORDERSIDE_BOTTOM;
        // } else {
               // 以外は上下のセルボーダー無し
        //     cellBorderSide = 0;
        // }
        
        // 左右のセルボーダーサイドの設定。
        // if (col == 3) {
               // 3列目ボタンはセルの左側のセルボーダー有り。
        //     cellBorderSide = cellBorderSide | JCTableEnum.BORDERSIDE_LEFT;
        // } else if (col == 4) {
               // 4列目はセルのセルの右側のセルボーダー有り。
        //     cellBorderSide = cellBorderSide | JCTableEnum.BORDERSIDE_RIGHT;
        // } else {
               // それ以外は左右のセルボーダー有り。
        //     cellBorderSide = cellBorderSide | JCTableEnum.BORDERSIDE_LEFT | JCTableEnum.BORDERSIDE_RIGHT;
        // }
        // IV-V1-2-1 削除終了
        
        // IV-V1-2-1 追加開始
        if(row == 0) {
            if(col == 3) {
                cellStyle.setBorder(new MyBevelBorder(BevelBorder.LOWERED, true, true, false, false));
            
            } else if(col == 4) {
                cellStyle.setBorder(new MyBevelBorder(BevelBorder.LOWERED, true, false, false, true));
            
            } else {
                cellStyle.setBorder(new MyBevelBorder(BevelBorder.LOWERED, true, true, false, true));
            
            }
        } else {
            if(col == 3) {
                cellStyle.setBorder(new MyBevelBorder(BevelBorder.LOWERED, false, true, false, false));
            
            } else if(col == 4) {
                cellStyle.setBorder(new MyBevelBorder(BevelBorder.LOWERED, false, false, false, true));    
            
            } else {
                cellStyle.setBorder(new MyBevelBorder(BevelBorder.LOWERED, false, true, false, true));
            
            }
        }

        cellStyle.setBackground(BaseColorConstants.BACK_TABLE_CELL);
        // IV-V1-2-1 追加終了
      
        // セルボーダーサイドを設定
        // IV-V1-2-1 削除行
        // cellStyle.setCellBorderSides(cellBorderSide);

        // セルの編集不可に設定
        cellStyle.setEditable(false);
        switch (col) {
            case 0:
                // 水平位置設定(左)
                cellStyle.setHorizontalAlignment(JLabel.LEFT);
                // 垂直位置設定(下)
                cellStyle.setVerticalAlignment(JLabel.BOTTOM);
                break;
            case 1:
                // 水平位置設定(左)
                cellStyle.setHorizontalAlignment(JLabel.LEFT);
                // 垂直位置設定(下)
                cellStyle.setVerticalAlignment(JLabel.BOTTOM);
                break;
            case 2:
                // 水平位置設定(左)
                cellStyle.setHorizontalAlignment(JLabel.LEFT);
                // 垂直位置設定(下)
                cellStyle.setVerticalAlignment(JLabel.BOTTOM);
                break;
            case 3:
            case 4:
                if (col == 3) {
                    // 水平位置設定(左)
                    cellStyle.setHorizontalAlignment(JLabel.LEFT);
                } else if (col == 4) {
                    // 水平位置設定(中央)
                    cellStyle.setHorizontalAlignment(JLabel.CENTER);
                }

                // 垂直位置設定(下)
                cellStyle.setVerticalAlignment(JLabel.BOTTOM);
                if (row < 3) {

                    // セル文字サイズ
                    cellStyle.setFont(FontFactory.getDefaultBoldFont());

                    // セル背景色とセル文字を設定する
                    // CWK2-0138 PT2 修正開始
                    //setCellColor(cellStyle,
                    //        alarmSbtCD,
                    //        newDispRest);
                    setCellColor(cellStyle,
                    alarmSbtCD,
                    heHuFlg);
                    // IV-V1-2-1 追加開始
                    if(row == 0 && col == 4) {
                      cellStyle.setForeground(new Color(0 ,0 ,0));
                    } 
                    // IV-V1-2-1 追加終了
                    // CWK2-0138 PT2 修正終了
                } else {
                    // セル文字色設定
                    cellStyle.setForeground(ScreenColorConstants.CHAR_BASE);
                }
                break;
            case 5:
                // 水平位置設定(中央)
                cellStyle.setHorizontalAlignment(JLabel.CENTER);
                // 垂直位置設定(下)
                cellStyle.setVerticalAlignment(JLabel.BOTTOM);
                break;
            default :
                break;
        }
        return cellStyle;
    }

    /**
     * <p>[概 要] 警報種別、警報内容、対応分類列のセルの色設定処理を行います。</p>
     * <p>[詳 細] 警報種別CDによって、発生情報のセル色設定処理、復旧情報のセル色設定処理を呼び出します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newCellStyle 設定対象セルのセルスタイルオブジェクト
     * @param newKeihousbtCd 警報種別CD
     * @param heHuFlg 発生・復旧フラグ
     */
    // CWK2-0138 PT2 修正開始
    //private static void setCellColor(BaseCellStyle newCellStyle,
    //                                   int newKeihousbtCd,
    //                                   String newDispRest) {
    private static void setCellColor(BaseCellStyle newCellStyle,
            int newKeihousbtCd,
            int heHuFlg) {
    // CWK2-0138 PT2 修正終了

        // CWK2-0138 PT2 修正開始
        //// 確認画面表示フラグ（復旧）を判定
        //if (HEHUCD_FU_CODE.equals(newDispRest)) {
        //    // 復旧の場合
        //    setRestCellColor(newCellStyle, newKeihousbtCd);
        //} else { // HEHUCD_HA_CODE.equals(newDispRest))
        //    // 発生の場合
        //    setGenCellColor(newCellStyle, newKeihousbtCd);
        //}
        if (heHuFlg == HeHuFlgConstants.GENERATING) {
            // 発生の場合
            setGenCellColor(newCellStyle, newKeihousbtCd);
        } else {
            // 復旧の場合
            setRestCellColor(newCellStyle, newKeihousbtCd);
        }
        // CWK2-0138 PT2 修正終了
    }

    /**
     * <p>[概 要] 発生警報の場合の警報種別、警報内容、対応分類列のセルの色設定処理を行います。</p>
     * <p>[詳 細] 警報種別CDによって、文字色、背景色の設定を行います。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newCellStyle 設定対象のセルのセルスタイルオブジェクト
     * @param newKeihousbtCd 警報種別CD
     */
    private static void setGenCellColor(BaseCellStyle newCellStyle, int newKeihousbtCd) {

        // 警報種別CD判定
        switch (newKeihousbtCd) {
            case KeihouSbtCdConstants.SMJ:
                // SMJの場合
                // 文字色(白色)設定
                newCellStyle.setForeground(ScreenColorConstants.CHAR_SMJ);
                // 背景色(赤色)設定
                newCellStyle.setBackground(ScreenColorConstants.BACK_SMJ);

                break;

            case KeihouSbtCdConstants.MJ:
                // MJの場合
                // 文字色(黒色)設定
                newCellStyle.setForeground(ScreenColorConstants.CHAR_MJ);
                // 背景色(赤色)設定
                newCellStyle.setBackground(ScreenColorConstants.BACK_MJ);

                break;

            case KeihouSbtCdConstants.MN:
                // MNの場合
                // 文字色(黒色)設定
                newCellStyle.setForeground(ScreenColorConstants.CHAR_MN);
                // 背景色(橙色)設定
                newCellStyle.setBackground(ScreenColorConstants.BACK_MN);

                break;

            case KeihouSbtCdConstants.ST:
                // STの場合
                // 文字色(黒色)設定
                newCellStyle.setForeground(ScreenColorConstants.CHAR_ST);
                // 背景色(緑色)設定
                newCellStyle.setBackground(ScreenColorConstants.BACK_ST);

                break;

            case KeihouSbtCdConstants.COMM_TROUBLE:
                // 通信異常の場合
                // 文字色(黒色)設定
                newCellStyle.setForeground(ScreenColorConstants.CHAR_COMM_TRBL);
                // 背景色(赤色)設定
                newCellStyle.setBackground(ScreenColorConstants.BACK_COMM_TRBL);

                break;

            case KeihouSbtCdConstants.POWER_FAILURE:
                // 停電の場合
                // 文字色(黒色)設定
                newCellStyle.setForeground(ScreenColorConstants.CHAR_POWERFAIL);
                // 背景色(緑色)設定
                newCellStyle.setBackground(ScreenColorConstants.BACK_POWERFAIL);

                break;

            case KeihouSbtCdConstants.US:
                // ＵＳの場合
                // 文字色(黒色)設定
                newCellStyle.setForeground(ScreenColorConstants.CHAR_US);
                // 背景色(緑色)設定
                newCellStyle.setBackground(ScreenColorConstants.BACK_US);

                break;

            default:
                // 上記以外は何も設定しない(デフォルト設定)
                break;
        }
    }

    /**
     * <p>[概 要] 復旧警報の場合の警報種別、警報内容、対応分類列セルの色設定処理を行います。</p>
     * <p>[詳 細] 警報種別CDによって、文字色、背景色の設定を行います。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newCellStyle 設定対象のセルのセルスタイルオブジェクト
     * @param newKeihousbtCd 警報種別CD
     */
    private static void setRestCellColor(BaseCellStyle newCellStyle, int newKeihousbtCd) {

        // 警報種別CD判定
        switch (newKeihousbtCd) {
            case KeihouSbtCdConstants.SMJ:
                // SMJの場合
                // 文字色(赤色)設定
                newCellStyle.setForeground(ScreenColorConstants.CHAR_SMJ_REST);

                break;

            case KeihouSbtCdConstants.MJ:
                // MJの場合
                // 文字色(黒色)設定
                newCellStyle.setForeground(ScreenColorConstants.CHAR_MJ);

                break;

            case KeihouSbtCdConstants.MN:
                // MNの場合
                // 文字色(黒色)設定
                newCellStyle.setForeground(ScreenColorConstants.CHAR_MN);

                break;

            case KeihouSbtCdConstants.ST:
                // STの場合
                // 文字色(黒色)設定
                newCellStyle.setForeground(ScreenColorConstants.CHAR_ST);

                break;

            case KeihouSbtCdConstants.COMM_TROUBLE:
                // 通信異常の場合
                // 文字色(黒色)設定
                newCellStyle.setForeground(ScreenColorConstants.CHAR_COMM_TRBL);

                break;

            case KeihouSbtCdConstants.POWER_FAILURE:
                // 停電の場合
                // 文字色(黒色)設定
                newCellStyle.setForeground(ScreenColorConstants.CHAR_POWERFAIL);

                break;

            case KeihouSbtCdConstants.US:
                // ＵＳの場合
                // 文字色(黒色)設定
                newCellStyle.setForeground(ScreenColorConstants.CHAR_US);

                break;

            default:
                // 上記以外は何も設定しない(デフォルト設定)
                break;
        }
    }

    /**
     * <p>[概 要] マクロ警報情報テーブルにおける
     *            カラムヘッダーの全詳細行非表示ボタン"▲"を押下すると呼び出されます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param e アクションイベント
     */
    private void macroButtonAllHiddenActionPerformed(ActionEvent e) {

        // テーブルデータ取得
        // IV-V1-2-1 変更行
        // IBaseTableRowGroup group = tableMacroAlarm.getTableRowGroup(0);
        IBaseTableRowGroup group = tableMacroAlarmData.getTableRowGroup(0);

        // データが存在するときボタン処理を行います。
        //  IV-V1-2-1 削除行
        if (group != null) {
        
            //  一番目の行を取得
            IBaseTableRow tablerow = group.getTableRow(0);
        
            //  ボタン列が空でない場合
            if (!tablerow.getValueAt(4).equals("")) {
                BaseButton button = (BaseButton) tablerow.getValueAt(4);
                if (button != null) {
                    this.macroButtonTableRowButtonActionPerformed(null, group, button, true);
                }
            }
        }
        // IV-V1-2-1 変更行
        // tableMacroAlarm.repaint();
        tableMacroAlarmData.repaint();
    }


    /**
     * <p>[概 要] マクロ警報情報テーブルにおける
     *            カラムヘッダの全詳細行表示ボタン"▼"のアクションを実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param e アクションイベント
     */
    private void macroButtonAllShowActionPerformed(ActionEvent e) {

        // テーブルデータ取得
        // IV-V1-2-1 変更行
        // IBaseTableRowGroup group = tableMacroAlarm.getTableRowGroup(0);
        IBaseTableRowGroup group = tableMacroAlarmData.getTableRowGroup(0);
        // データが存在するときボタン処理を行います。
        if (group != null) {
          
            // 一番目の行を取得
            IBaseTableRow tablerow = group.getTableRow(0);
      
             // ボタン列が空でない場合
            if (!tablerow.getValueAt(4).equals("")) {
                BaseButton button = (BaseButton) tablerow.getValueAt(4);
                if (button != null) {
                    this.macroButtonTableRowButtonActionPerformed(null, group, button, false);
                }
            }
        }
        // IV-V1-2-1 変更行
        // tableMacroAlarm.repaint();
        tableMacroAlarmData.repaint();
    }


    /**
     * <p>[概 要] マクロ警報情報テーブルにおける行表示のアクションを行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param event アクションイベント
     * @param group 対象の行グループ
     * @param button 対象のボタン
     * @param hidden 表示フラグ
     */
    private void macroButtonTableRowButtonActionPerformed(ActionEvent event, IBaseTableRowGroup group,
            BaseButton button, boolean hidden) {

        // 対象の行グループの行数を取得
        int rowCount = group.getGroupRowCount();

        // 対象の行グループの行数を判定
        if (MAIN_DATA_HEADER_ROW < rowCount) {
            // 表示フラグを判定
            if (!hidden) {
                button.setText("▲");
            
                // IV-V1-2-1 追加開始
                if(!tableMacroAlarmDataOpenStatus)
                    rowOpenAction(rowCount, hidden, tableMacroAlarmData);
                tableMacroAlarmDataOpenStatus = true;
                // IV-V1-2-1 追加終了
            } else {
                button.setText("▼");
                
                // IV-V1-2-1 追加開始
                if(tableMacroAlarmDataOpenStatus)
                    rowCloseAction(rowCount, hidden, tableMacroAlarmData);
                tableMacroAlarmDataOpenStatus = false;
                // IV-V1-2-1 追加終了
            } 
            
            // IV-V1-2-1 削除開始
            // BaseTableDataView view = (BaseTableDataView) tableMacroAlarm.getDataView();
            // int viewRowIndex = view.getViewRowIndex(group);
            // if (0 <= viewRowIndex) {
            //     for (int i = MAIN_DATA_HEADER_ROW; i < rowCount; i++) {
            //         int index = viewRowIndex + i;
            //         IBaseTableRow tablerow = group.getTableRow(i);
            //         tablerow.setHidden(hidden);
            //         tableMacroAlarm.setRowHidden(index, tablerow.isHidden());
            //     }
            // }
            // IV-V1-2-1 削除終了
        }
    }

    /**
     * <p>[概 要] マクロ警報発生条件情報テーブルにおける
     *            カラムヘッダーの全詳細行非表示ボタン"▲"を押下すると呼び出されます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param e アクションイベント
     */
    private void macroGenButtonAllHiddenActionPerformed(ActionEvent e) {

        // IV-V1-2-1 削除行
        // 行サイズを取得
        // int size = macroGenMainSize;
        
        // テーブルデータ取得
        // IV-V1-2-1 変更行
        // for (int i = 0; i < size; i++) {
        for (int i = 0; i < 1; i++) {
            // IV-V1-2-1 変更行
            // IBaseTableRowGroup group = tableMacroAlarmGen.getTableRowGroup(i);
            IBaseTableRowGroup group = tableMacroAlarmGenData.getTableRowGroup(i);
            if (group == null) {
                continue;
            }

            // 一番目の行を取得
            IBaseTableRow tablerow = group.getTableRow(0);

            // ボタン列が空でない場合
            if (!tablerow.getValueAt(4).equals("")) {
                BaseButton button = (BaseButton) tablerow.getValueAt(4);
                if (button != null) {
                    this.macroGenButtonTableRowButtonActionPerformed(null, group, button, true);
                }
            }
        }
        tableMacroAlarmGen.repaint();
    }

    /**
     * <p>[概 要] マクロ警報発生条件情報テーブルにおける
     *            カラムヘッダの全詳細行表示ボタン"▼"のアクションを実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param e アクションイベント
     */
    private void macroGenButtonAllShowActionPerformed(ActionEvent e) {

        // IV-V1-2-1 削除行
        // 行サイズを取得
        // int size = macroGenMainSize;

        // テーブルデータ取得
        // IV-V1-2-1 変更行
        // for (int i = 0; i < size; i++) {
        for (int i = 0; i < 1; i++) {
            // IV-V1-2-1 変更行
            // IBaseTableRowGroup group = tableMacroAlarmGen.getTableRowGroup(i);
            IBaseTableRowGroup group = tableMacroAlarmGenData.getTableRowGroup(i);
            if (group == null) {
                continue;
            }

            // 一番目の行を取得
            IBaseTableRow tablerow = group.getTableRow(0);

            // ボタン列が空でない場合
            if (!tablerow.getValueAt(4).equals("")) {
                BaseButton button = (BaseButton) tablerow.getValueAt(4);
                if (button != null) {
                    this.macroGenButtonTableRowButtonActionPerformed(null, group, button, false);
                }
            }
        }
        // IV-V1-2-1 変更行
        // tableMacroAlarmGen.repaint();
        tableMacroAlarmGenData.repaint();
    }


    /**
     * <p>[概 要] マクロ警報発生条件情報テーブルにおける行表示のアクションを行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param event アクションイベント
     * @param group 対象の行グループ
     * @param button 対象のボタン
     * @param hidden 表示フラグ
     */
    private void macroGenButtonTableRowButtonActionPerformed(ActionEvent event, IBaseTableRowGroup group,
            BaseButton button, boolean hidden) {

        // 対象の行グループの行数を取得
        int rowCount = group.getGroupRowCount();
        // 対象の行グループの行数を判定
        if (MAIN_DATA_HEADER_ROW < rowCount) {
            // 表示フラグを判定
            if (!hidden) {
                button.setText("▲");
              
                // IV-V1-2-1 追加開始
                if(!tableMacroAlarmGenDataOpenStatus)
                    rowOpenAction(rowCount, hidden, tableMacroAlarmGenData);
                tableMacroAlarmGenDataOpenStatus = true;
                int macroAlarmGenHeaderSPaneHeight = DATA_ROW_HEIGHT * tableMacroAlarmGenData.getBaseTableDataModel().getNumRows();
                tableMacroAlarmGenData.setSize(985, macroAlarmGenHeaderSPaneHeight);
                // IV-V1-2-1 追加終了
                
            } else {
                button.setText("▼");
              
                // IV-V1-2-1 追加開始
                if(tableMacroAlarmGenDataOpenStatus)
                    rowCloseAction(rowCount, hidden, tableMacroAlarmGenData);
                tableMacroAlarmGenDataOpenStatus = false;
                int macroAlarmGenHeaderSPaneHeight = DATA_ROW_HEIGHT * (tableMacroAlarmGenData.getBaseTableDataModel().getNumRows() - (tableMacroAlarmGenData.getBaseTableDataModel().getNumRows() - 3));
                tableMacroAlarmGenData.setSize(985, macroAlarmGenHeaderSPaneHeight);
                // IV-V1-2-1 追加終了
            }
            // IV-V1-2-1 削除開始
            // BaseTableDataView view = (BaseTableDataView) tableMacroAlarmGen.getDataView();
            // int viewRowIndex = view.getViewRowIndex(group);
            // if (0 <= viewRowIndex) {
            //     for (int i = MAIN_DATA_HEADER_ROW; i < rowCount; i++) {
            //         int index = viewRowIndex + i;
            //         IBaseTableRow tablerow = group.getTableRow(i);
            //         tablerow.setHidden(hidden);
            //         tableMacroAlarmGen.setRowHidden(index, tablerow.isHidden());
            //     }
            // }
            // IV-V1-2-1 削除終了
        }
    }
    
    // IV-V1-2-1 追加開始
    /**
     * <p>[概 要] 行の表示行変更ボタン押下時の行格納処理です。</p>
     * <p>[詳 細] 行の表示行変更ボタンが押下された場合に呼び出されます。
     *            その時々の状態において、表示、非表示処理が切り替わります。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2026/02/20 IV-V1-2-1 追加。</p>
     * @param rowCount 行数
     * @param hidden 表示フラグ
     * @param viewTable 画面に表示されているテーブル
     */
    public void rowCloseAction(int rowCount, boolean hidden, BaseTable viewTable) {
     
        if (hidden) {
            BaseTableDataModel tableDataModel = viewTable.getBaseTableDataModel();
            for (int i = rowCount - 1; i >= MAIN_DATA_HEADER_ROW; i--) {
                IBaseTableRow tableRowGroup = tableDataModel.getTableRowView(i);
                IBaseTableRowGroup group = tableRowGroup.getTableRowGroup();
                IBaseTableRow tableRow = group.getTableRow(i);
                tableRow.setHidden(true);
                viewTable.setRowHidden(i, tableRow.isHidden(), group, tableRow);
            }
            
        }
    }
   
    /**
     * <p>[概 要] 行の表示行変更ボタン押下時の行展開処理です。</p>
     * <p>[詳 細] 行の表示行変更ボタンが押下された場合に呼び出されます。
     *            その時々の状態において、表示、非表示処理が切り替わります。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2026/02/20 IV-V1-2-1 追加。</p>
     * @param e イベントオブジェクト
     */
    public void rowOpenAction(int rowCount, boolean hidden, BaseTable viewTable) {
        if (!hidden) {
            BaseTableDataModel tableDataModel = viewTable.getBaseTableDataModel(); 
            for (int i = MAIN_DATA_HEADER_ROW; i < rowCount; i++) {
                IBaseTableRow tableRowGroup = tableDataModel.getTableRow(i);
                IBaseTableRowGroup group = tableRowGroup.getTableRowGroup();
                IBaseTableRow tableRow = group.getTableRow(i);
                tableRow.setHidden(false);
                viewTable.setRowHidden(i, tableRow.isHidden(), group, tableRow);
                IBaseTableRow row = viewTable.getBaseTableDataModel().getTableRowView(i);
            }

        }
    }
    // IV-V1-2-1 追加終了

    /**
     * <p>[概 要] マクロ警報情報の詳細行非表示及び表示ボタンのアクションイベントを受け取るためのアダプターです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[環 境] JDK 21.0.8, Raspberry 1.4.1</p>
     * <p>[履 歴] 2026/02/20 IV-V1-2-1 変更</p>
     * <p>Copyright(c) 2005, 2027 NTT Anode Energy Corporation. All rights reserved.</p>
     * <p>$Revision: 1.1.1.1 $</p>
     * @author 久保 崇
     * @author 2026/02/09 閔 太盈 IV-V1-2-1 変更
     */
    private final class MacroTableRowButtonActionAdapter implements ActionListener {

        /**
         * 履歴情報格納変数です。
         */
        private static final String rcsid = "$Id: MacroAlarmCondDispCL.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

        /**
         * セルに埋め込むボタンです。
         */
        private BaseButton button;

        /**
         * ボタンを設定した行グループです。
         */
        private IBaseTableRowGroup group;

        /**
         * <p>[概 要] コンストラクタです。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @param group  セルに埋め込むボタン
         * @param button ボタンを設定した行グループ
         */
        public MacroTableRowButtonActionAdapter(IBaseTableRowGroup group, BaseButton button) {
            this.group = group;
            this.button = button;
        }

        /**
         * <p>[概 要] マクロ警報情報テーブルの詳細行非表示及び表示ボタンのアクションが発生すると呼び出されます。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @param e アクションイベント
         */
        public void actionPerformed(ActionEvent e) {
            // 表示状態フラグを反転して取得。
            // IV-V1-2-1 変更行
            // boolean hidden = !group.getTableRow(MAIN_DATA_HEADER_ROW).isHidden();
            boolean hidden = group.getTableRow(MAIN_DATA_HEADER_ROW).isHidden();
            
            int rowCount = group.getGroupRowCount();
            if (MAIN_DATA_HEADER_ROW < rowCount) {
                // 詳細行あり
                // IV-V1-2-1 削除開始
                //if (!hidden) {
                if (hidden) {
                    button.setText("▲");
                    
                    // IV-V1-2-1 追加開始
                    // 行展開処理呼び出し                    
                    if(!tableMacroAlarmDataOpenStatus)
                        rowOpenAction(rowCount, false, tableMacroAlarmData);
                    tableMacroAlarmDataOpenStatus = true;
                    // IV-V1-2-1 追加終了
                } else {
                    button.setText("▼");
                    
                    // 行格納処理呼び出し
                    // IV-V1-2-1 追加開始
                    if(tableMacroAlarmDataOpenStatus)
                        rowCloseAction(rowCount, true, tableMacroAlarmData);
                    tableMacroAlarmDataOpenStatus = false;
                    // IV-V1-2-1 追加開始
                }
                
            // IV-V1-2-1 削除開始
            // BaseTableDataView view = (BaseTableDataView) tableMacroAlarm.getDataView();
            // int viewRowIndex = view.getViewRowIndex(group);
            // if (0 <= viewRowIndex) {
            //     for (int i = MAIN_DATA_HEADER_ROW; i < rowCount; i++) {
            //         int index = viewRowIndex + i;
            //         IBaseTableRow tablerow = group.getTableRow(i);
            //         tablerow.setHidden(hidden);
            //         tableMacroAlarm.setRowHidden(index, tablerow.isHidden());
            //     }
            // }
            // IV-V1-2-1 削除終了
            }
        }
    }

    /**
     * <p>[概 要] マクロ警報発生条件情報の詳細行非表示及び表示ボタンのアクションイベントを受け取るためのアダプターです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
     * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
     * <p>$Revision: 1.1.1.1 $</p>
     * @author 久保 崇
     */
    private final class MacroGenTableRowButtonActionAdapter implements ActionListener {

        /**
         * 履歴情報格納変数です。
         */
        private static final String rcsid = "$Id: MacroAlarmCondDispCL.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

        /**
         * セルに埋め込むボタンです。
         */
        private BaseButton button;

        /**
         * ボタンを設定した行グループです。
         */
        private IBaseTableRowGroup group;

        /**
         * <p>[概 要] コンストラクタです。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @param group  セルに埋め込むボタン
         * @param button ボタンを設定した行グループ
         */
        public MacroGenTableRowButtonActionAdapter(IBaseTableRowGroup group, BaseButton button) {
            this.group = group;
            this.button = button;
        }

        /**
         * <p>[概 要] マクロ警報情報テーブルの詳細行非表示及び表示ボタンのアクションが発生すると呼び出されます。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @param e アクションイベント
         */
        public void actionPerformed(ActionEvent e) {
            // 表示状態フラグを反転して取得。
            // IV-V1-2-1 変更行
            // boolean hidden = !group.getTableRow(MAIN_DATA_HEADER_ROW).isHidden();
            boolean hidden = group.getTableRow(MAIN_DATA_HEADER_ROW).isHidden();
            
            int rowCount = group.getGroupRowCount();
            if (MAIN_DATA_HEADER_ROW < rowCount) {
                // 詳細行あり
                // IV-V1-2-1 変更行
                // if (!hidden) {
                if (hidden) {
                    button.setText("▲");

                    // IV-V1-2-1 追加開始
                    // 行展開処理呼び出し                    
                    if(!tableMacroAlarmGenDataOpenStatus)
                        rowOpenAction(rowCount, false, tableMacroAlarmGenData);
                    tableMacroAlarmGenDataOpenStatus = true;
                    int macroAlarmGenHeaderSPaneHeight = DATA_ROW_HEIGHT * tableMacroAlarmGenData.getBaseTableDataModel().getNumRows();
                    tableMacroAlarmGenData.setSize(985, macroAlarmGenHeaderSPaneHeight);
                    // IV-V1-2-1 追加終了
                    
                } else {
                    button.setText("▼");
                    
                    // IV-V1-2-1 追加開始
                    // 行格納処理呼び出し
                    if(tableMacroAlarmGenDataOpenStatus)
                       rowCloseAction(rowCount, true, tableMacroAlarmGenData);
                    tableMacroAlarmGenDataOpenStatus = false;
                    int macroAlarmGenHeaderSPaneHeight = DATA_ROW_HEIGHT * (tableMacroAlarmGenData.getBaseTableDataModel().getNumRows() - (tableMacroAlarmGenData.getBaseTableDataModel().getNumRows() - 3));
                    tableMacroAlarmGenData.setSize(985, macroAlarmGenHeaderSPaneHeight);
                    // IV-V1-2-1 追加開始
                }
                
                // IV-V1-2-1 追加行
                tableMacroAlarmGenData.repaint();
                
                // IV-V1-2-1 削除開始
                // BaseTableDataView view = (BaseTableDataView) tableMacroAlarmGen.getDataView();
                // int viewRowIndex = view.getViewRowIndex(group);
                // int viewRowIndex = view.getRowIndexView(group);
                // if (0 <= viewRowIndex) {
                //     for (int i = MAIN_DATA_HEADER_ROW; i < rowCount; i++) {
                //         int index = viewRowIndex + i;
                //         IBaseTableRow tablerow = group.getTableRow(i);
                //         tablerow.setHidden(hidden);
                //         tableMacroAlarmGen.setRowHidden(index, tablerow.isHidden());
                //         tableMacroAlarmGenData.setRowHidden(index - 1, hidden, group, tablerow);
                //     }
                // }
                // IV-V1-2-1 削除終了
                
                
            }
        }
    }

    /**
     * <p>[概 要] マクロ警報情報、マクロ警報発生条件情報のメインデータを返します。</p>
     * <p>[詳 細] マクロ警報情報、マクロ警報発生条件情報両方の表示用データ作成の際呼び出されます。</p>
     * <p>[備 考] メソッド内のif文による分岐のある格納処理はマクロ警報情報、マクロ警報発生条件情報の
     *            表示の差異があるためです。
     *            createTableRowGroupからの引数macroInfoFlgの値により、マクロ警報情報の作成、マクロ警報発生条件情報の作成
     *            かを判断します。</p>
     * @param macroAlarmCondDisp メインデータ
     * @param macroInfoFlg マクロ警報情報、マクロ警報発生条件情報の判断に使用するフラグ
     * @return 表示用のメインデータ
     */
    private ArrayList setMainData(MacroAlarmGenCondBO macroAlarmCondDisp, int macroInfoFlg) {

        // 作成した表示用メインデータ格納用リスト
        ArrayList detailGroupData = new ArrayList();

        // 1行目
        ArrayList detailRowGroupData = new ArrayList();
        // ブロック支店名称
        detailRowGroupData.add(macroAlarmCondDisp.getSitenNM());
        // ビルランク名称・ビル名称
        detailRowGroupData.add(macroAlarmCondDisp.getBlRankNM() + macroAlarmCondDisp.getBillNM());

        //号器が取得出来なかった場合、「????」を設定します。
        String goki = null;
        if (macroAlarmCondDisp.getGoki() == NullValueConstants.INT_NULL) {
            goki = StringUtil.rightPadding(PaddingCharConstants.SINGLE_QUEST, PaddingCharConstants.SINGLE_QUEST, 4);
        } else {
            goki = StringUtil.leftPadding(
                    (new Integer(macroAlarmCondDisp.getGoki())).toString(),
                    PaddingCharConstants.PADDING_CHAR, 4);
        }
        // 監視装置名称（共有）・号器
        if (macroAlarmCondDisp.getRowCnt() < 0) {
            if (HEHUCD_ZERO_DT.equals(macroAlarmCondDisp.getKhafuDT())) {
                detailRowGroupData.add(
                        StringUtil.rightPadding(
                                macroAlarmCondDisp.getSotNM1(), PaddingCharConstants.PADDING_CHAR, 36) + goki);
            } else {
                detailRowGroupData.add("");
            }
        } else {
            detailRowGroupData.add(
                    StringUtil.rightPadding(
                            macroAlarmCondDisp.getSotNM1(), PaddingCharConstants.PADDING_CHAR, 36) + goki);
        }
        // 警報種別名称
        detailRowGroupData.add(macroAlarmCondDisp.getKeihouSbtNM());
        detailRowGroupData.add("");
        // マクロ警報情報の表示の際、発生日時を設定。
        if (macroInfoFlg == 0) {
            String strKhafuDT = "";
            if (KeihoDtSbtFlgConstants.INIT_INFO == macroAlarmCondDisp.getKeihoDtSbt()) {
                // 警報日時識別・初期情報の場合はカッコつき
                StringBuffer sbKhafuDT = new StringBuffer("(");
                //v2_2-15 変更行
                //strKhafuDT = sbKhafuDT.append((macroAlarmCondDisp.getKhafuDT()).substring(5, 16))
                strKhafuDT = sbKhafuDT.append((macroAlarmCondDisp.getKhafuDT()).substring(5, 19))
                                       .append(")")
                                       .toString();
            } else {
                //v2_2-15 変更行
                //strKhafuDT = (macroAlarmCondDisp.getKhafuDT()).substring(5, 16);
                strKhafuDT = (macroAlarmCondDisp.getKhafuDT()).substring(5, 19);
            }
            detailRowGroupData.add(strKhafuDT);
        // マクロ警報発生条件情報の表示の際、発生・復旧名称（マクロ警報条件テーブルより取得）を設定。
        } else {
            detailRowGroupData.add(macroAlarmCondDisp.getSrcHeHuNM());
        }

        // メインデータに1行目を格納
        detailGroupData.add(detailRowGroupData);

        // 2行目
        detailRowGroupData = new ArrayList();
        // 県域支店名称
        detailRowGroupData.add(macroAlarmCondDisp.getEigyoNM());
        // 資産管理会社名称（ビル）
        detailRowGroupData.add("　" + macroAlarmCondDisp.getSisnkaiBkNM());
        // 監視装置名称（個別）
        detailRowGroupData.add(macroAlarmCondDisp.getSotNM2());
        // 警報内容
        detailRowGroupData.add(macroAlarmCondDisp.getKeihouNM());
        detailRowGroupData.add("");
        // マクロ警報情報の表示の際、発生・復旧名称（警報履歴テーブルより取得）を設定。
        if (macroInfoFlg == 0) {
            detailRowGroupData.add(macroAlarmCondDisp.getHeHuNM());
        // マクロ警報発生条件情報の表示の際、発生日時を設定。
        } else {
            if (macroAlarmCondDisp.getRowCnt() < 0) {
                detailRowGroupData.add(macroAlarmCondDisp.getKhafuDT());
            } else {
                if (KeihoDtSbtFlgConstants.INIT_INFO == macroAlarmCondDisp.getKeihoDtSbt()) {
                    // 警報日時識別・初期情報の場合はカッコつき
                    StringBuffer sbKhafuDT = new StringBuffer("(");
                    //v2_2-15 変更行
                    //sbKhafuDT.append((macroAlarmCondDisp.getKhafuDT()).substring(5, 16));
                    sbKhafuDT.append((macroAlarmCondDisp.getKhafuDT()).substring(5, 19));
                    sbKhafuDT.append(")");
                    detailRowGroupData.add(sbKhafuDT.toString());
                } else {
                    if (HEHUCD_HU_DT.equals(macroAlarmCondDisp.getKhafuDT())) {
                        detailRowGroupData.add(macroAlarmCondDisp.getKhafuDT());
                    } else {
                        //v2_2-15 変更行
                        //detailRowGroupData.add((macroAlarmCondDisp.getKhafuDT()).substring(5, 16));
                        detailRowGroupData.add((macroAlarmCondDisp.getKhafuDT()).substring(5, 19));
                    }
                }
            }
        }

        // メインデータに2行目を格納
        detailGroupData.add(detailRowGroupData);

        // 3行目
        detailRowGroupData = new ArrayList();
        // サービスセンタ名称
        detailRowGroupData.add(macroAlarmCondDisp.getScNM());
        // フロア名称
        detailRowGroupData.add("　" + macroAlarmCondDisp.getFloorNM());
        // 資産管理会社名称（装置）
        detailRowGroupData.add(macroAlarmCondDisp.getSisnkaiSoNM());
        // 対応分類名称
        detailRowGroupData.add(macroAlarmCondDisp.getTaioubunruiNM());
        detailRowGroupData.add("");
        // マクロ警報情報の表示の際、空白を設定する。
        if (macroInfoFlg == 0) {
            detailRowGroupData.add("");
        // マクロ警報発生条件情報の表示の際、発生・復旧名称（警報履歴テーブルより取得）を設定。
        } else {
            detailRowGroupData.add(macroAlarmCondDisp.getHeHuNM());
        }

        // メインデータに3行目を格納
        detailGroupData.add(detailRowGroupData);

        return detailGroupData;
    }

    /**
     * <p>[概 要] 計測値データの行リストを表示用に編集して返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param rowMeasValue 計測値データの行リスト
     * @return 表示用の詳細行リスト
     */
    private ArrayList setMeasValue(ArrayList rowMeasValue) {
        ArrayList detailGroupData = new ArrayList();
        ArrayList detailRowGroupData = new ArrayList();
        //グループ
        detailGroupData = new ArrayList();
        //行
        for (int k = 0; k < rowMeasValue.size(); k++) {
            detailRowGroupData = new ArrayList();
            //列
            for (int j = 0; j < TABLE_COLUMN_SIZE; j++) {
                if (j == 3 && rowMeasValue.get(0) != "") {
                    detailRowGroupData.add(rowMeasValue.get(k));
                } else {
                    detailRowGroupData.add("");
                }
            }
            detailGroupData.add(detailRowGroupData);
        }
        return detailGroupData;
    }

    /**
     * <p>[概 要] 計測値データを取得します。</p>
     * <p>[詳 細] 引数に設定した警報計測値履歴情報から計測値表示用の形（計測値内容：計測値）に整形します。</p>
     * <p>[備 考] 計測内容取得処理で設定値識別名称を得るため、取得した設定値識別ＣＤからを判定します。</p>
     * @param alarmMeasList 警報計測値履歴情報
     * @param sibtCD 警報識別ＣＤ
     * @param sotiIFCD 設備Ｉ/Ｆ種別ＣＤ
     * @return 計測値データ
     */
    private ArrayList setListMeasValue(ArrayList alarmMeasList, int sibtCD, int sotiIFCD) {
        // 整形した計測値データ返却用リスト
        ArrayList measrow = new ArrayList();

        // 警報計測値履歴情報サイズ取得
        int measListSize = alarmMeasList.size();
        for (int j = 0; j < measListSize; j++) {
            MacroAlarmCondDispListBO measBO = (MacroAlarmCondDispListBO) alarmMeasList.get(j);

            // 設定値識別名称を取得します。
            int sbtCD = measBO.getSetteiSbtCD();
            String sbtNM = new String();

            if (sbtCD == SetteisbtCdConstants.NONE) {
                sbtNM = MEAS_DETECT_VALUE;
            } else if (sbtCD == SetteisbtCdConstants.SET_1) {
                sbtNM = MEAS_SETUP_FIRST_VALUE;
            } else if (sbtCD == SetteisbtCdConstants.SET_2) {
                sbtNM = MEAS_SETUP_SECOND_VALUE;
            } else if (sbtCD == SetteisbtCdConstants.SET_MAX) {
                sbtNM = MEAS_SETUP_MAX_VALUE;
            } else if (sbtCD == SetteisbtCdConstants.SET_MIN) {
                sbtNM = MEAS_SETUP_MIN_VALUE;
            } else {
                sbtNM = StringUtil.rightPadding(
                        PaddingCharConstants.DOUBLE_QUEST, PaddingCharConstants.DOUBLE_QUEST, LEN_MEAS_TRBL);
            }

            // 計測値項目BO
            MeasureValueUtil.MeasureValueParameters params =
                    new MeasureValueUtil.MeasureValueParameters();

            // 計測内容名称設定
            params.setKeisokuNm(measBO.getKeisokuNM());
            // 計測値設定
            params.setMeasValue(measBO.getKeisoku());
            // 極性設定
            params.setPoleMark(measBO.getKyokusei());
            // 計測単位名称設定
            params.setUnit(measBO.getKeisokuTaniNM());
            // しきい値設定値設定
            params.setSikiValue(measBO.getSikiValue());
            // 計測端子種別CD
            params.setKeisokutansisbtCd(measBO.getKeisokuTansiSbtCD());
            // 計測値エラーコード
            params.setMeasValueErrorCd(measBO.getKeisokuErrCD());
            // 設定値識別名称
            params.setSetteisbtNm(sbtNM);
            // 警報識別CD
            params.setKeihoSibtCd(sibtCD);
            // 設備I/F種別
            params.setEquipIFKind(sotiIFCD);
            //CW22-0151SI 修正開始
            // 時間しきい値1設定値
            //params.setTm1Value(measBO.getTm1Value());
            // 時間しきい値2設定値
            //params.setTm2Value(measBO.getTm2Value());
            //CW22-0151SI 修正終了

            // 表示用に整形した計測値情報の取得
            String[] measValue = MeasureValueUtil.getDispMeasValue(params);

            // 画面表示用計測値の設定
            measrow.add(measValue[0]);
            if (measValue[1] != null) {
                measrow.add(measValue[1]);
            }
        }

        //警報計測値情報グループがない場合は空文字を入れます。
        if (measrow.size() == 0) {
            measrow.add("");
        }
        return measrow;
    }

    /**
     * <p>[概 要] 時間しきい値データを取得します。</p>
     * <p>[詳 細] 引数に設定したマクロ警報発生条件情報から時間しきい値表示用の形に整形します。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CW22-0151SI 追加。</p>
     * @param measBO マクロ警報発生条件情報
     * @param sibtCD 警報識別ＣＤ
     * @param sotiIFCD 設備Ｉ/Ｆ種別ＣＤ
     * @return 時間しきい値データ
     */
    private ArrayList setListMeasValue(MacroAlarmGenCondBO measBO, int sibtCD, int sotiIFCD) {
        // 整形した時間しきい値データ返却用リスト
        ArrayList measrow = new ArrayList();
        //時間しきい値１設定値
        int tm1Value = measBO.getTm1Value();
        //時間しきい値２設定値
        int tm2Value = measBO.getTm2Value();
        
        if (tm1Value != NullValueConstants.INT_NULL || tm2Value != NullValueConstants.INT_NULL) {
            // 計測値項目BO
            MeasureValueUtil.MeasureValueParameters params =
                        new MeasureValueUtil.MeasureValueParameters();

            // 警報識別CD
            params.setKeihoSibtCd(sibtCD);
            // 設備I/F種別
            params.setEquipIFKind(sotiIFCD);
            // 時間しきい値1設定値
            params.setTm1Value(tm1Value);
            // 時間しきい値2設定値
            params.setTm2Value(tm2Value);

            // 表示用に整形した時間しきい値情報の取得
            String[] measValue = MeasureValueUtil.getDispMeasValue(params);

            // 画面表示用時間しきい値の設定
            measrow.add(measValue[0]);
            if (measValue[1] != null) {
                measrow.add(measValue[1]);
            }            
        }
 
        //時間しきい値設定値ない場合は空文字を入れます。
        if (measrow.size() == 0) {
            measrow.add("");
        }
        return measrow;
    }

    /**
     * <p>[概 要] マクロ警報条件表示情報の表示処理です。</p>
     * <p>[詳 細] 正常結果の出力が行われます。</p>
     * <p>[備 考] スレッドから呼ばれます。</p>
     * @param rslt 結果電文
     */
    public void executeInfoDisp(ICsMessage rslt) {

        // メッセージデータオブジェクトから値を取り出す。
        MacroAlarmCondDispBO macroAlarmCondDispBO = (MacroAlarmCondDispBO) rslt;

        // IV-V1-2-1 追加開始
        BaseTableDataModel model1 = new BaseTableDataModel();
        BaseTableDataModel model2 = new BaseTableDataModel();
        tableMacroAlarmData = new BaseTable(model1, columnWidth);
        tableMacroAlarmGenData = new BaseTable(model2, columnWidth);
        // IV-V1-2-1 追加終了
        
        // IV-V1-2-1 削除開始
        // マクロ警報情報画面テーブル作成
        // BaseTable newMacroAlaramTable = getTableMacroAlarm();
        // tableMacroAlarm = newMacroAlaramTable;

        // マクロ警報発生条件画面テーブル作成
        // BaseTable newMacroAlaramGenTable = getTableMacroAlarmGen();
        // tableMacroAlarmGen = newMacroAlaramGenTable;
        // IV-V1-2-1 削除終了
        
        // マクロ警報情報の取得
        MacroAlarmGenCondBO macroAlaramBO = macroAlarmCondDispBO.getMacroAlarmBO();

        // 行グループ作成の際、マクロ警報情報の行グループ作成であるか
        // マクロ警報発生条件情報の行グループ作成であるか判断する為に使用するフラグ
        int macroFlg = 0;
        int macorGenFlag = 1;

        // マクロ警報情報が取得できた際、テーブルに行グループを作成して追加
        if (macroAlaramBO != null) {
          // IV-V1-2-1 変更行
          // tableMacroAlarm.addTableRowGroup(createTableRowGroup(macroAlaramBO, macroFlg));
          tableMacroAlarmData.addTableRowGroup(createTableRowGroup(macroAlaramBO, macroFlg));
        }
        
        // IV-V1-2-1 追加開始
        tableMacroAlarmData.addMouseListener(new MacroAlarmCondTableMouseAdapter());
        tableMacroAlarmData.setSize(13, DATA_ROW_HEIGHT * 3);
        macroAlarmDataSPane = new JScrollPane(JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED, JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);
        macroAlarmDataSPane.setLocation(10, 30 + (DATA_ROW_HEIGHT * 3));
        macroAlarmDataSPane.setSize(985 + 18, DATA_ROW_HEIGHT * 3);
        macroAlarmDataSPane.setViewport(new JViewport());
        macroAlarmDataSPane.setViewportView(tableMacroAlarmData);
        macroAlarmDataSPane.getViewport().setBackground(BaseColorConstants.BACK_WIDGETS);
        macroAlarmDataSPane.setBorder(new LineBorder(Color.BLACK, 0));
        macroAlarmDataSPane.setVisible(true);
        panelMain.add(macroAlarmDataSPane, null);
        // IV-V1-2-1 追加終了
        
        // マクロ警報発生条件リストの取得
        List macroGenList = macroAlarmCondDispBO.getMacroAlarmGenCondList();

        // 取得したマクロ警報発生条件情報の件数分画面テーブルに行グループを作成して追加
        int macroGenListSize = macroGenList.size();
        for (int i = 0; i < macroGenListSize; i++) {

            // マクロ警報発生条件リストから１件取得
            MacroAlarmGenCondBO macroAlaramGenBO = (MacroAlarmGenCondBO)macroGenList.get(i);

            // 行グループの作成
            //IV-V1-2-1 変更行
            // tableMacroAlarmGen.addTableRowGroup(createTableRowGroup(macroAlaramGenBO, macorGenFlag));
            tableMacroAlarmGenData.addTableRowGroup(createTableRowGroup(macroAlaramGenBO, macorGenFlag));
        }
        // IV-V1-2-1 追加開始
        tableMacroAlarmGenData.setLocation(10, 198 + (TABLE_ROW_HEIGHT * 3));
        int macroAlarmGenHeaderSPaneHeight = DATA_ROW_HEIGHT * tableMacroAlarmGenData.getRowCount();
        tableMacroAlarmGenData.setSize(985, macroAlarmGenHeaderSPaneHeight);
        tableMacroAlarmGenData.addMouseListener(new MacroAlarmCondTableMouseAdapter());
        panelMain.add(tableMacroAlarmGenData);
        tableMacroAlarmGen.addMouseListener(new MacroAlarmCondTableMouseAdapter());
        tableMacroAlarmGenData.repaint();
        // IV-V1-2-1 追加終了

        //号器が取得出来なかった場合、「????」を設定します。
        String goki = null;
        if (macroAlaramBO.getGoki() == NullValueConstants.INT_NULL) {
            goki = StringUtil.rightPadding("",
                        PaddingCharConstants.SINGLE_QUEST,
                        4);
        } else {
            goki = StringUtil.leftPadding(
                    new Integer(macroAlaramBO.getGoki()).toString(),
                    PaddingCharConstants.PADDING_CHAR, 4);
        }

        // 監視装置名称（個別)の設定
        StringBuffer sbEquipNm2 = new StringBuffer();
        sbEquipNm2.append("");
        if (!macroAlaramBO.getSotNM2().equals(PaddingCharConstants.DOUBLE_HYPHEN)) {
            // 全角マイナスでなければ設定
            sbEquipNm2.append(macroAlaramBO.getSotNM2());
            sbEquipNm2.append(PaddingCharConstants.DOUBLE_PADDING_CHAR);
        }

        // タイトルの再設定
        StringBuffer sbTitle = new StringBuffer();
        sbTitle.append(FUNCTION_NAME)
               .append(PaddingCharConstants.DOUBLE_PADDING_CHAR)
               .append(macroAlaramBO.getBillNM())
               .append(PaddingCharConstants.DOUBLE_PADDING_CHAR)
               .append(macroAlaramBO.getSotNM1())
               .append(PaddingCharConstants.DOUBLE_PADDING_CHAR)
               .append(sbEquipNm2.toString())
               .append(goki);
        this.setTitle(sbTitle.toString());

    }
    
    // IV-V1-2-1 追加開始
    /**
     * <p>[概 要] 多発警報マスク一覧・多発警報解除のマウスアダプタです。</p>
     * <p>[詳 細] 行が右クリックされたときにコンテキストメニューを表示させます。</p>
     * <p>[備 考] 選択行は、MaMaskTableRowGroupクラスでグループ化されます。</p>
     * <p>[環 境] JDK 21.0.8, Raspberry 1.4.1</p>
     * <p>[履 歴] 2026/02/20 IV-V1-2-1 追加</p>
     */
    private class MacroAlarmCondTableMouseAdapter extends MouseAdapter { 

        /**
         * <p>[概 要] コンポーネント上でマウスがクリックされると呼び出されます。</p>
         * <p>[詳 細] マウスのクリックされたX,Y座標から
         *            テーブルのセルの行インデックス、列インデックスを取得し、
         *        選択行を決定します。</p>
         * <p>[備 考] 選択行を決定し、MaMaskTableRowGroupクラスを呼び出します。</p>
         * 
         * @param event マウスイベント
         */
        public void mouseClicked(MouseEvent event) {
            // 右クリックされたとき
            try {
                // II-V1-4 変更行
                if(event.getButton() == MouseEvent.BUTTON1) {
                    // ポップアップメニューが表示されていたら消去する
                    BaseTable table = (BaseTable) event.getComponent();
                    // マウスのクリックされたX,Y座標からテーブルのセルの行インデックス、列インデックスを取得
                    Point pt = event.getPoint();
                    int cpRow = table.rowAtPoint(pt);
                    int cpColumn = table.columnAtPoint(pt);
                    if (ROW_COLUMN_ERROR == cpRow || ROW_COLUMN_ERROR == cpColumn) {
                        return;
                    }
              
                    // マウスクリックを通知する処理
                    if (cpRow < table.getRowCount() && cpRow >= 0 &&
                          cpColumn < table.getColumnCount() && cpColumn >= 0) {
                  
                        Object value = table.getValueAt(cpRow, cpColumn);
                  
                        // クリックされたオブジェクトがボタンか否かを判定
                        if (value instanceof JButton) {
                            if(((JButton)value).isVisible()) {
                                ((JButton)value).doClick();
                            }
                        }
                 
                        // テーブルからデータソースを取得
                        BaseTableDataModel tableDataModel1 = (BaseTableDataModel) table.getBaseTableDataModel();
                        // マウスでクリックされたテーブル行のインスタンスを取得
                        IBaseTableRow tableRowGroup = tableDataModel1.getTableRowView(cpRow);

                        // 行が所属する行グループを取得
                        IBaseTableRowGroup group1 = tableRowGroup.getTableRowGroup();
        
                        if (group1 != null && !group1.isSelected() && table.getY() != 30 && table.getY() != 198) {
                            table.setSelection(group1);
                        }
                    }
                    // カーソルが変更されていなければ処理しない
                    if (table.getCursor().getType() != Cursor.HAND_CURSOR) {
                        return;
                    }
                }
            } catch (Exception e) {
                setErrorMsgDlg(e);
            }
        }
    }
    // IV-V1-2-1 追加終了
}

/*
 * $Log: MacroAlarmCondDispCL.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */