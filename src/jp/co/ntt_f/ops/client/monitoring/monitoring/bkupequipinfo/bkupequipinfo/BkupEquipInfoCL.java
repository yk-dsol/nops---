package jp.co.ntt_f.ops.client.monitoring.monitoring.bkupequipinfo.bkupequipinfo;

import java.util.List;
import java.util.ArrayList;
// IV-V1-2-1 追加開始
import java.awt.Color;
import java.awt.Cursor;
import java.awt.Point;
// IV-V1-2-1 追加終了
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
// IV-V1-2-1 追加開始
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
// IV-V1-2-1 追加終了

// IV-V1-2-1 追加行
import javax.swing.JButton;
import javax.swing.JLabel;
// IV-V1-2-1 追加開始
import javax.swing.JScrollPane;
import javax.swing.border.BevelBorder;
import javax.swing.border.LineBorder;
// IV-V1-2-1 追加終了
import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
import jp.co.ntt_f.ops.base.util.log.FatalErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.base.util.misc.StringUtil;
import jp.co.ntt_f.ops.client.base.control.ClientCommonInfo;
import jp.co.ntt_f.ops.client.base.gui.adapter.CloseButtonActionAdapter;
import jp.co.ntt_f.ops.client.base.gui.widgets.BasePanel;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseButton;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseDialog;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseLabel;
//IV-V1-2-1 削除行
// import jp.co.ntt_f.ops.client.base.gui.widgets.BaseTableCellInfo;
// IV-V1-2-1 変更開始
// import jp.co.ntt_f.ops.client.base.gui.widgets.BaseCellStyle;
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.BaseCellStyle;
// import jp.co.ntt_f.ops.client.base.gui.widgets.BaseTable;
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.BaseTable;
// import jp.co.ntt_f.ops.client.base.gui.widgets.BaseTableRow;
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.BaseTableRow;
// import jp.co.ntt_f.ops.client.base.gui.widgets.BaseTableRowGroup;
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.BaseTableRowGroup;
// IV-V1-2-1 変更終了
// IV-V1-2-1 追加開始
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.IBaseTableRow;
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.IBaseTableRowGroup;
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.MyBevelBorder;
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.BaseTableDataModel;
// IV-V1-2-1 追加終了
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseFocusTraversalPolicy;
import jp.co.ntt_f.ops.client.base.util.ClientUtil;
import jp.co.ntt_f.ops.client.base.util.CsvHelper;
import jp.co.ntt_f.ops.client.base.util.CsvHelperException;
// IV-V1-2-1 追加行
import jp.co.ntt_f.ops.client.common.constants.BaseColorConstants;
import jp.co.ntt_f.ops.client.common.constants.DialogConstants;
import jp.co.ntt_f.ops.client.common.constants.ScreenColorConstants;
import jp.co.ntt_f.ops.client.common.util.misc.FileNameMaker;
import jp.co.ntt_f.ops.client.monitoring.base.AbstractMonitoringFrame;
import jp.co.ntt_f.ops.common.constants.PaddingCharConstants;
import jp.co.ntt_f.ops.message.cs.monitoring.bkupequipinfo.bkupequipinfo.BkupEquipInfoReqMsgBO;
import jp.co.ntt_f.ops.message.cs.monitoring.bkupequipinfo.bkupequipinfo.BkupEquipInfoRsltMsgBO;
import jp.co.ntt_f.ops.message.cs.monitoring.bkupequipinfo.bkupequipinfo.BkupEquipInfoRsltMsgHeaderBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

//IV-V1-2-1 追加行
import jp.co.ntt_f.ops.client.base.util.GraphicsUtil;

// IV-V1-2-1 削除開始
// import com.klg.jclass.table.JCCellBorder;
// import com.klg.jclass.table.JCCellRange;
// import com.klg.jclass.table.JCTableEnum;
// IV-V1-2-1 削除終了

/**
 * <p>[概 要] Ｂ系装置情報クラスです。</p>
 * <p>[詳 細] Ｂ系装置情報の画面表示を実現するためのクラスです。</p>
 * <p>[備 考] このクラスはサーバ側と間接的に通信を行い、表示項目に対応する
 *            値を取得します。</p>
 * <p>[環 境] JDK 21.0.8, Raspberry 1.4.1
 * <p>[履 歴] 2006/3/17 CWK2-0026 SI4 対応。</p>
 *            2026/03/02 IV-V1-2-1 変更。</p>
 * <p>Copyright(c) 2005,2027 NTT Anode Energy Corporation. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 橋本 浩一
 * @author 2006/3/17 橋本 浩一 CWK2-0026 SI4 バグ修正
 * @author 2026/03/02 閔 太盈 IV-V1-2-1 変更
 */
public class BkupEquipInfoCL extends AbstractMonitoringFrame {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: BkupEquipInfoCL.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * 機能IDにＢ系装置情報表示の画面IDを設定します。
     */
    public static final String FUNCTION_ID = "A020900";

    /**
     * 機能名にＢ系装置情報表示の画面名を設定します。
     */
    private static final String FUNCTION_NAME = "Ｂ系装置情報表示";

    /**
     * システムエラーの場合に出力する異常ログのメッセージＩＤです。
     */
    private static final String SYSTEM_ERROR_DIALOG = "CZ00102";

    /**
     * システムエラーの場合に出力する異常ログのメッセージＩＤです。
     */
    private static final String SYSTEM_ERROR_LOG = "LZ00104";

    /**
     * ファイル出力エラーの場合に出力する異常ログのメッセージＩＤです。
     */
    private static final String CSV_ERROR_DIALOG = "CZ00112";

    /**
     * 画面で設定する配色フラグ値です。
     */
    private static final String COLOR_XFER = "XFER";

    /**
     * 検索結果が取得できない場合の代替文字("－")です。
     */
    private static final String RES_NULL = "－";
    
    // IV-V1-2-1 変更開始 
    /**
     * Ｂ系設備テーブルカラムヘッダのデータです。
     */
    // private static final String[][] BKUP_TABLE_COLUMN_HEDAER = {
    //     {"ビル名" + ClientUtil.LINE_SEPARATOR + "資産管理会社",
    //         "フロア",
    //         "設備・号器"  + ClientUtil.LINE_SEPARATOR + "資産管理会社"},
    //     {"", "", ""}
    //     };
    
    private static final String[][] BKUP_TABLE_COLUMN_HEDAER = {
            {"ビル名", "フロア", "設備・号器"}, 
            {"資産管理会社", "", "資産管理会社"}
        };

    /**
     * 対象設備テーブルカラムヘッダのデータです。
     */
    // private static final String[][] TABLE_COLUMN_HEDAER = {
    //      {"ビル" + ClientUtil.LINE_SEPARATOR + "資産管理会社",
    //          "フロア",
    //          "設備・号器" + ClientUtil.LINE_SEPARATOR + "資産管理会社"},
    //      {"", "", ""}
    //      };
    
    private static final String[][] TABLE_COLUMN_HEDAER = {
            {"ビル", "フロア", "設備・号器"},
            {"資産管理会社", "", "資産管理会社"}    
        };
    // IV-V1-2-1 変更終了
    
    /**
     * ヘッダ情報項目数です。
     */
    private static final int CSV_HEDAER_NUM = 8;

    /**
     * Ｂ系設備CSVカラムヘッダ一行目のデータです。
     */
    private static final String[] CSV_HEDAER1 = {"Ｂ系装置情報表示", "", "", "", "", "", "", ""};

    /**
     * Ｂ系設備CSVカラムヘッダ二行目のデータです。
     */
    private static final String[] CSV_HEDAER2 = {"ビルランク", "ビル", "ビル資産管理会社",
            "フロア", "設備名（共有）", "設備名（個別）", "号器", "設備資産管理会社"};

    /**
     * 対象設備CSVカラムヘッダのデータです。
     */
    private static final String[] CSV_HEDAER4 = {"対象設備一覧", "", "", "", "", "", "", ""};

    /**
     * 対象設備CSVカラムヘッダのデータです。
     */
    private static final String[] CSV_HEDAER5 = {"ビルランク", "ビル", "ビル資産管理会社",
            "フロア", "設備名（共有）", "設備名（個別）", "号器", "設備資産管理会社"};

    /**
     * 対象設備テーブルカラムヘッダグループの列数です。
     */
    private static final int TABLE_COLUMN_SIZE = TABLE_COLUMN_HEDAER[0].length;

    /**
     * Ｂ系設備テーブルカラムヘッダグループの列数です。
     */
    private static final int BKUP_TABLE_COLUMN_SIZE = BKUP_TABLE_COLUMN_HEDAER[0].length;

    /**
     * デバッグログを出力するための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
                    .getMessageHandlingHelper(BkupEquipInfoCL.class);

    /**
     * Ｂ系設備情報を表示するラベルです。
     */
    private BaseLabel labelBkupEquip = null;

    /**
     * 対象設備一覧を表示するラベルです。
     */
    private BaseLabel labelTarget = null;

    /**
     * 結果電文取得情報です。
     */
    private ICsMessage bkRslt;

    /**
     * Ｂ系設備情報要求電文項目です。
     */
    private List bkupEquipInfoReqList = null;

    /**
     * Ｂ系設備情報表示画面受取パラメータです。
     */
    private IBkupEquipInfoCP bkupEquipInfoReqCP = null;

    /**
     * メインパネルです。
     */
    private BasePanel panelMain = null;

    /**
     * ファイル出力ボタンです。
     */
    private BaseButton buttonOutPut = null;

    /**
     * 閉じるボタンです。
     */
    private BaseButton buttonClose = null;

    /**
     * 対象設備一覧画面テーブルです。
     */
    private BaseTable tableSrcList = null;

    /**
     * Ｂ系設備情報画面テーブルです。
     */
    private BaseTable tableSrcListBkup = null;

    /**
     * メッセージ表示ダイアログです。
     */
    private BaseDialog dialog = null;
    
    // IV-V1-2-1 追加開始
    /**
     * 対象設備一覧画面テーブルです。
     */
    private BaseTable tableSrcListData = null;
    
    /**
     *  対象設備一覧画面データテーブルクロールペインです。
     */
    private JScrollPane tableSrcListDataSPane;

    /**
     * Ｂ系設備情報画面テーブルです。
     */
    private BaseTable tableSrcListBkupData = null;
    
    /**
     * ヘッダテーブルの背景色です。
     */
    private Color headerColor = new Color(205, 205, 205);
    
    /**
     * B系設備情報カラムテーブルの列幅です。
     */
    private int[] tableSrcListBkupColumnWidth = {258, 66, 258};
    
    /**
     * Ｂ系設備情報データの横幅サイズです。
     */
    private int tableSrcListBkupHorSize = 582;
    
    /**
     * テーブル行のサイズです。
     */
    private static final int TABLE_ROW_HEIGHT = 21;
    
    /**
     * 行列の境界値です。
     */
    private static final int ROW_COLUMN_ERROR = -999;
    // IV-V1-2-1 追加終了
    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 初期化を行います。</p>
     * <p>[備 考] 初期化を行うためにinitializeメソッドを呼び出します。</p>
     */
    public BkupEquipInfoCL () {
        // 継承元コンストラクタ呼び出し
        super(true);
        // 初期化
        initialize();
    }

    /**
     * <p>[概 要] Ｂ系装置情報画面の初期処理です。</p>
     * <p>[詳 細] Ｂ系装置情報画面の設定を行います。</p>
     * <p>[備 考] スレッドにてCS間通信を呼び出します。</p>
     */
    private void initialize() {
        // 機能IDを設定
        this.setFunctionId(FUNCTION_ID);
        // タイトルを設定
        this.setTitle(FUNCTION_NAME);
        // 位置とサイズを設定
        // IV-V1-2-1 変更行
        // this.setBounds(ClientUtil.getKeepRectangle(FUNCTION_ID, 628, 543));
        this.setBounds(ClientUtil.getKeepRectangle(FUNCTION_ID, 628 + GraphicsUtil.WINDOW_MARGIN_LEFT + GraphicsUtil.WINDOW_MARGIN_RIGHT, 543 + GraphicsUtil.WINDOW_MARGIN_TOP + GraphicsUtil.WINDOW_MARGIN_BOTTOM));
        
        
        // コンテントペインを設定
        this.setContentPane(getPanelMain());
        // フォーカスオーダの設定
        this.setFocusOrder();
    }

    /**
     * <p>[概 要] 親画面から遷移パラメータ受け取ります。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBeInfoCP 遷移パラメータ情報
     */
    public void receiveParentParameter(IBkupEquipInfoCP newBeInfoCP) {
        // Ｂ系装置情報要求電文項目
        bkupEquipInfoReqList = new ArrayList();
        try {
            // CSV出力を不可にするためボタンを押せないようにする
            buttonOutPut.setEnabled(false);
            // 画面間パラメータ受け取り
            this.bkupEquipInfoReqCP = newBeInfoCP;
            if (bkupEquipInfoReqCP == null) {
                setErrorMsgDlg(new Exception("画面間パラメータ受け取りエラー"), SYSTEM_ERROR_DIALOG, SYSTEM_ERROR_LOG);
                return;
            }
            // 東西ＯＰＣ識別ＣＤを配列に追加
            bkupEquipInfoReqList.add(new Integer(bkupEquipInfoReqCP.getA020900eandwOpcDistingCd()));
            // 監視装置ＩＤを配列に追加
            bkupEquipInfoReqList.add(bkupEquipInfoReqCP.getA020900SotiId());
            if (MHH.isDebug()) {
                MHH.debug("initialize 初期処理 コンストラクタで受け取った変数の確認：" + bkupEquipInfoReqCP.toString());
            }
        } catch (Exception e) {
            setErrorMsgDlg(e, SYSTEM_ERROR_DIALOG, SYSTEM_ERROR_LOG);
        }
    }

    /**
     * <p>[概 要] 画面の初期要求処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public void displayBkupEquipInfo() {
        // Ｂ系装置情報取得処理を非同期で行うスレッド呼出
        BkupEquipInfoEventThread thrd = new BkupEquipInfoEventThread(this,
                BkupEquipInfoReqMsgBO.BKUP_EQUIP_INFO_MESSAGE_ID,
                bkupEquipInfoReqList);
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
     * <p>[詳 細] Ｂ系装置情報画面のリソースを開放します。</p>
     * <p>[備 考] disposeメソッドでリソースを開放します。</p>
     */
    public void closeActionPerformed() {
        // Ｂ系装置情報画面のリソースを開放
        this.dispose();
    }

    /**
     * <p>[概 要] メインパネルを返します。</p>
     * <p>[詳 細] ラベル、パネルなどを生成します。</p>
     * <p>[備 考] Ｂ系設備情報と対象設備一覧のListに関してはヘッダのみ作成します。</p>
     * @return メインパネル
     */
    private BasePanel getPanelMain() {
        if (panelMain == null) {
            // ラベルクラス Ｂ系設備情報
            labelBkupEquip = new BaseLabel();
            // ラベルクラス 対象設備一覧
            labelTarget = new BaseLabel();

            // パネルクラス メイン
            panelMain = new BasePanel();
            panelMain.setLayout(null);

            // Ｂ系設備情報
            labelBkupEquip.setLocation(10, 38);
            labelBkupEquip.setSize(90, 20);
            labelBkupEquip.setText("Ｂ系設備情報");

            // 対象設備一覧
            labelTarget.setText("対象設備一覧");
            labelTarget.setLocation(10, 172);
            labelTarget.setSize(90, 20);
            // パネルクラス コンポーネント追加
            panelMain.add(getbuttonOutPut(), null);
            panelMain.add(getBkupTableSrcListDefault(), null);
            panelMain.add(getTableSrcListDefault(), null);
            panelMain.add(getButtonClose(), null);
            panelMain.add(labelBkupEquip, null);
            panelMain.add(labelTarget, null);
        }
        return panelMain;
    }

    /**
     * <p>[概 要] ファイル出力ボタンを返します。</p>
     * <p>[詳 細] ファイル出力ボタンが押されたときにCSV出力を行います。</p>
     * <p>[備 考] エラー時にエラーダイアログでエラーを通知します。</p>
     * @return ファイル出力BaseButton
     */
    private BaseButton getbuttonOutPut() {
        if (buttonOutPut == null) {
            // ファイル出力ボタン
            buttonOutPut = new BaseButton();
            buttonOutPut.setLocation(10, 6);
            buttonOutPut.setSize(110, 25);
            buttonOutPut.setText("ファイル出力");
            // ファイル出力ボタンが押された時のアクションを記述
            buttonOutPut.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent evt) {
                    createCSV();
                }
            });
        }
        return buttonOutPut;
    }

    /**
     * <p>[概 要] CSVファイルを作成します。</p>
     * <p>[詳 細] CSVファイル出力ダイアログを出します。</p>
     * <p>[備 考] CSVのヘルパークラスを利用します。</p>
     */
    private void createCSV() {
        try {
            // ＣＳＶ出力ボタン非活性
            buttonOutPut.setEnabled(false);
            // CSVファイル名決定
            String csvFileName = FileNameMaker.makeCsvFileName(FUNCTION_NAME);
            // CSVファイル出力
            CsvHelper.saveFile(setCsvList(), this, csvFileName);
        } catch (CsvHelperException e) {
            setErrorMsgDlg(e, CSV_ERROR_DIALOG, CSV_ERROR_DIALOG);
        } catch (Exception e) {
            setErrorMsgDlg(e, SYSTEM_ERROR_DIALOG, SYSTEM_ERROR_LOG);
        } finally {
            // ＣＳＶ出力ボタン活性
            buttonOutPut.setEnabled(true);
        }
    }

    /**
     * <p>[概 要] エラーダイアログを出します。</p>
     * <p>[詳 細] Exceptionを受け取りエラーダイアログを出します。</p>
     * <p>[備 考] タイトルにエラーが起きた時間を出します。</p>
     * @param e Exception（エラー）
     * @param messageId ダイアログメッセージ ID
     * @param logMessageId ログメッセージ ID
     */
    private void setErrorMsgDlg(Exception e,
            String messageId,
            String logMessageId) {
        if (MHH.isDebug()) {
            MHH.error(e);
        }
        // ファイル出力失敗
        // ダイアログを生成
        dialog = BaseDialog.createDialog(this,
                FUNCTION_NAME,
                null,
                DialogConstants.BUTTON_KIND_OK,
                DialogConstants.MESSAGE_KIND_ERROR,
                messageId);
        // ダイアログを表示
        dialog.showDialog();

        // ログ出力
        FatalErrorLogHelper logHelper = new FatalErrorLogHelper();
        logHelper.setExecutorName(FUNCTION_NAME);
        logHelper.setUserId((ClientCommonInfo.getInstance()).getUserId());
        logHelper.setMessageId(logMessageId);
        logHelper.setException(e);
        logHelper.writeLog();
    }

    /**
     * <p>[概 要] 閉じるボタンを返します。</p>
     * <p>[詳 細] ファイル出力ボタンが押されたときに画面を閉じます。</p>
     * <p>[備 考] 前回表示位置になるように基盤側が制御します。</p>
     * @return 閉じるボタン
     */
    private BaseButton getButtonClose() {
        if (buttonClose == null) {
            // ボタンクラスの生成
            buttonClose = new BaseButton();
            buttonClose.setLocation(500, 480);
            buttonClose.setSize(110, 25);
            buttonClose.setText("閉じる");
            // ボタンクラスのアクション
            buttonClose.addActionListener(new CloseButtonActionAdapter(this));
        }
        return buttonClose;
    }

    /**
     * <p>[概 要] Ｂ系設備情報テーブルを返します。</p>
     * <p>[詳 細] Ｂ系設備情報テーブル情報をBaseTableにて返します。</p>
     * <p>[備 考] データが無い場合、ヘッダのみ返します。</p>
     * @return Ｂ系設備情報テーブル
     */
    private BaseTable getBkupTableSrcList() {
        // IV-V1-2-1 変更行
        // if (tableSrcListBkup == null) {
        if (tableSrcListBkupData == null) {
            //テーブルの生成
            // IV-V1-2-1 削除行  
            // tableSrcListBkup = new BaseTable();
          
            // IV-V1-2-1 追加開始
            BaseTableDataModel model = new BaseTableDataModel();
            tableSrcListBkupData = new BaseTable(model, tableSrcListBkupColumnWidth);
            // IV-V1-2-1 追加終了
          
            // IV-V1-2-1 変更開始
            // tableSrcListBkup.setLocation(10, 60);
            tableSrcListBkupData.setLocation(10, 60 + (BKUP_TABLE_COLUMN_HEDAER.length * TABLE_ROW_HEIGHT));
            // tableSrcListBkup.setSize(598, 120);
            tableSrcListBkupData.setSize(tableSrcListBkupHorSize, TABLE_ROW_HEIGHT * 3);
            // IV-V1-2-1 変更終了
            
            // IV-V1-2-1 削除行
            // tableSrcListBkup.getCellAreaHandler().setTableCellInfo(new BaseTableCellInfo());
            
            // IV-V1-2-1 削除行
            //カラムヘッダ行グループの生成
            // tableSrcListBkup.setVertSBDisplay(2);
            
            BaseTableRowGroup columnHeader = new BaseTableRowGroup(BKUP_TABLE_COLUMN_SIZE);
            
            // IV-V1-2-1 削除行
            // tableSrcListBkup.setPixelHeight(JCTableEnum.ALL, 22);

            // テーブルヘッダー作成
            for (int grouploop = 0; grouploop < BKUP_TABLE_COLUMN_HEDAER.length; grouploop++) {
                //カラムヘッダ行の生成
                BaseTableRow colRow = new BaseTableRow(BKUP_TABLE_COLUMN_SIZE);
                for (int rowloop = 0; rowloop < BKUP_TABLE_COLUMN_SIZE; rowloop++) {

                    //カラムヘッダセルの値を設定
                    colRow.setValueAt(BKUP_TABLE_COLUMN_HEDAER[grouploop][rowloop], rowloop);

                    //カラムヘッダ行のセルスタイルの設定
                    BaseCellStyle cellStyle = new BaseCellStyle();
                    cellStyle.setEditable(false);
                    // IV-V1-2-1 削除行
                    // cellStyle.setCellBorder(new JCCellBorder(JCTableEnum.BORDER_OUT));
                    cellStyle.setHorizontalAlignment(JLabel.CENTER);
                    cellStyle.setVerticalAlignment(JLabel.CENTER);
                    
                    colRow.setCellStyleAt(cellStyle, rowloop);
                }
                //カラムヘッダ行グループに追加
                columnHeader.addTableRow(colRow);
            }
            
            //列幅
            // IV-V1-2-1 削除行
            // int[] columnWidth = {258, 66, 258};
  
            //テーブルへヘッダ行の設定
            // IV-V1-2-1 削除行
            // tableSrcListBkup.setColumnHeader(columnHeader, columnWidth);

            // IV-V1-2-1 削除開始
            //カラムヘッダのスパン(マージ)を設定。
            // tableSrcListBkup.addSpannedRange(new JCCellRange(0, 0, 1, 0));
            // tableSrcListBkup.addSpannedRange(new JCCellRange(0, 1, 1, 1));
            // tableSrcListBkup.addSpannedRange(new JCCellRange(0, 2, 1, 2));
            // IV-V1-2-1 削除終了 
        }
        //詳細行を設定
        ArrayList cellRowData = setDataBkup();
        int iLoop = cellRowData.size();
        for (int detailloop = 0; detailloop < iLoop; detailloop += 4) {
            // IV-V1-2-1 変更開始  
            // tableSrcListBkup.addTableRowGroup(makeGroupBkup(detailloop, cellRowData));
            tableSrcListBkupData.addTableRowGroup(makeGroupBkup(detailloop, cellRowData));
        }
        // IV-V1-2-1 追加行
        tableSrcListBkupData.addMouseListener(new BkupEquipInfoMouseAdapter());
        
        // IV-V1-2-1 変更開始
        // return tableSrcListBkup;
        return tableSrcListBkupData;
    }

    /**
     * <p>[概 要] Ｂ系設備情報テーブルを返します。</p>
     * <p>[概 要] Ｂ系設備情報テーブルを返します。</p>
     * <p>[備 考] ヘッダのみ返します。</p>
     * @return Ｂ系設備情報テーブル
     */
    private BaseTable getBkupTableSrcListDefault() {
        if (tableSrcListBkup == null) {
            
            //テーブルの生成
            // IV-V1-2-1 削除行
            // tableSrcListBkup = new BaseTable();
          
            // IV-V1-2-1 追加開始
            BaseTableDataModel model = new BaseTableDataModel();
            tableSrcListBkup = new BaseTable(model, tableSrcListBkupColumnWidth);
            // IV-V1-2-1 追加終了
          
            tableSrcListBkup.setLocation(10, 60);
            // IV-V1-2-1 変更行
            // tableSrcListBkup.setSize(598, 120);
            tableSrcListBkup.setSize(tableSrcListBkupHorSize, BKUP_TABLE_COLUMN_HEDAER.length * TABLE_ROW_HEIGHT);
            
            // IV-V1-2-1 削除行          
            // tableSrcListBkup.getCellAreaHandler().setTableCellInfo(new BaseTableCellInfo());
            
            //カラムヘッダ行グループの生成
            // IV-V1-2-1 削除行
            // tableSrcListBkup.setVertSBDisplay(2);
            BaseTableRowGroup columnHeader = new BaseTableRowGroup(BKUP_TABLE_COLUMN_SIZE);
            // IV-V1-2-1 削除行          
            // tableSrcListBkup.setPixelHeight(JCTableEnum.ALL, 22);

            // テーブルヘッダー作成
            for (int grouploop = 0; grouploop < BKUP_TABLE_COLUMN_HEDAER.length; grouploop++) {
                //カラムヘッダ行の生成
                BaseTableRow colRow = new BaseTableRow(BKUP_TABLE_COLUMN_SIZE);
                for (int rowloop = 0; rowloop < BKUP_TABLE_COLUMN_SIZE; rowloop++) {

                    //カラムヘッダセルの値を設定
                    colRow.setValueAt(BKUP_TABLE_COLUMN_HEDAER[grouploop][rowloop], rowloop);

                    //カラムヘッダ行のセルスタイルの設定
                    BaseCellStyle cellStyle = new BaseCellStyle();
                    // IV-V1-2-1 追加開始
                    // 行の高さを設定
                    colRow.setHeight(TABLE_ROW_HEIGHT);
                    
                    if (grouploop == 0) {
                        cellStyle.setBorder(new MyBevelBorder(BevelBorder.RAISED, true, true,
                              false, true));
                    } else {
                        cellStyle.setBorder(new MyBevelBorder(BevelBorder.RAISED, false, true,
                              true, true));
                    }
                    cellStyle.setBackground(headerColor);
                    // IV-V1-2-1 追加終了
                    cellStyle.setEditable(false);
                    // IV-V1-2-1 削除行                 
                    // cellStyle.setCellBorder(new JCCellBorder(JCTableEnum.BORDER_OUT));
                    cellStyle.setHorizontalAlignment(JLabel.CENTER);
                    cellStyle.setVerticalAlignment(JLabel.CENTER);
                    colRow.setCellStyleAt(cellStyle, rowloop);
                }
                //カラムヘッダ行グループに追加
                columnHeader.addTableRow(colRow);
            }
                  
            //列幅
            // IV-V1-2-1 削除開始  
            // int[] columnWidth = {258, 66, 258};
            
            //テーブルへヘッダ行の設定       
            // tableSrcListBkup.setColumnHeader(columnHeader, columnWidth);
            //カラムヘッダのスパン(マージ)を設定。
            // tableSrcListBkup.addSpannedRange(new JCCellRange(0, 0, 1, 0));
            // tableSrcListBkup.addSpannedRange(new JCCellRange(0, 1, 1, 1));
            // tableSrcListBkup.addSpannedRange(new JCCellRange(0, 2, 1, 2));
            // IV-V1-2-1 削除終了
            
            // IV-V1-2-1 追加行
            tableSrcListBkup.setColumnHeader(columnHeader);
        }

        return tableSrcListBkup;
    }

    /**
     * <p>[概 要] 対象設備一覧テーブルを返します。</p>
     * <p>[詳 細] 対象設備一覧テーブル情報をBaseTableにて返します。</p>
     * <p>[備 考] データが無い場合、ヘッダのみ返します。</p>
     * @return 対象設備一覧テーブル
     */
    private BaseTable getTableSrcList() {
        // IV-V1-2-1 変更行   
        // if (tableSrcList == null) {
        if (tableSrcListData == null) {
            //テーブルの生成
            // IV-V1-2-1 削除行     
            // tableSrcList = new BaseTable();
          
            // IV-V1-2-1 追加開始
            BaseTableDataModel model = new BaseTableDataModel();
            tableSrcListData = new BaseTable(model, tableSrcListBkupColumnWidth);
            // IV-V1-2-1 追加終了
            
            // IV-V1-2-1 削除開始
            // tableSrcList.setLocation(10, 194);
            // tableSrcList.setSize(598, 280
            
            // tableSrcList.getCellAreaHandler().setTableCellInfo(new BaseTableCellInfo
            
            //サイズ変更不可カラム数
            // tableSrcList.setFrozenColumns(3);
            // IV-V1-2-1 削除終了
            
            //カラムヘッダ行グループの生成
            BaseTableRowGroup columnHeader = new BaseTableRowGroup(TABLE_COLUMN_SIZE);
            
            // IV-V1-2-1 削除行
            // tableSrcList.setPixelHeight(JCTableEnum.ALL, 22);

            // テーブルヘッダー作成
            for (int grouploop = 0; grouploop < TABLE_COLUMN_HEDAER.length; grouploop++) {
                //カラムヘッダ行の生成
                BaseTableRow colRow = new BaseTableRow(TABLE_COLUMN_SIZE);
                for (int rowloop = 0; rowloop < TABLE_COLUMN_SIZE; rowloop++) {

                    //カラムヘッダセルの値を設定
                    colRow.setValueAt(TABLE_COLUMN_HEDAER[grouploop][rowloop], rowloop);

                    //カラムヘッダ行のセルスタイルの設定
                    BaseCellStyle cellStyle = new BaseCellStyle();
                    cellStyle.setEditable(false);
                    // IV-V1-2-1 削除行                  
                    // cellStyle.setCellBorder(new JCCellBorder(JCTableEnum.BORDER_OUT));
                    cellStyle.setHorizontalAlignment(JLabel.CENTER);
                    cellStyle.setVerticalAlignment(JLabel.CENTER);
                    colRow.setCellStyleAt(cellStyle, rowloop);
                }
                //カラムヘッダ行グループに追加する
                columnHeader.addTableRow(colRow);
            }
            // IV-V1-2-1 削除開始
            //列幅
            // int[] columnWidth = {258, 66, 258};
            
            //テーブルへヘッダ行の設定        
            // tableSrcList.setColumnHeader(columnHeader, columnWidth);

            //カラムヘッダのスパン(マージ)を設定。
            // tableSrcList.addSpannedRange(new JCCellRange(0, 0, 1, 0));
            // tableSrcList.addSpannedRange(new JCCellRange(0, 1, 1, 1));
            // tableSrcList.addSpannedRange(new JCCellRange(0, 2, 1, 2));
            // IV-V1-2-1 削除終了
        }
        // データが無いときは何もしない
        if (setData() == null) {
            // IV-V1-2-1 変更開始
            // tableSrcList.repaint();
            // return tableSrcList;
            tableSrcListData.repaint();
            return tableSrcListData;
            // IV-V1-2-1 変更終了
            
        }
        // 詳細行を設定する
        ArrayList cellRowData = setData();
        int iSetCnt = ((Integer)cellRowData.get(0)).intValue();
        // CWK2-0026 SI4 修正行
        // for (int detailloop = 0; detailloop < iSetCnt; detailloop += 5) {
        for (int detailloop = 0; detailloop < iSetCnt; detailloop += 4) {
           // IV-V1-2-1 変更行
           // tableSrcList.addTableRowGroup(makeGroup(detailloop, cellRowData));
           tableSrcListData.addTableRowGroup(makeGroup(detailloop, cellRowData));
        }
        // IV-V1-2-1 追加行
        tableSrcListData.addMouseListener(new BkupEquipInfoMouseAdapter());
        
        // IV-V1-2-1 変更開始
        // return tableSrcList;
        return tableSrcListData;

    }

    /**
     * <p>[概 要] 対象設備一覧テーブルを返します。</p>
     * <p>[詳 細] 対象設備一覧テーブル情報をBaseTableにて返します。</p>
     * <p>[備 考] ヘッダのみ返します。</p>
     * @return 対象設備一覧テーブル
     */
    private BaseTable getTableSrcListDefault() {
        if (tableSrcList == null) {
            // IV-V1-2-1 削除行
            //テーブルの生成
            // tableSrcList = new BaseTable();
          
            // IV-V1-2-1 追加開始
            BaseTableDataModel model = new BaseTableDataModel();
            tableSrcList = new BaseTable(model, tableSrcListBkupColumnWidth);
            // IV-V1-2-1 追加終了
          
            tableSrcList.setLocation(10, 194);
            // IV-V1-2-1 変更行
            // tableSrcList.setSize(598, 280);
            tableSrcList.setSize(tableSrcListBkupHorSize, BKUP_TABLE_COLUMN_HEDAER.length * TABLE_ROW_HEIGHT);
            
            
            // IV-V1-2-1 削除開始
            // tableSrcList.getCellAreaHandler().setTableCellInfo(new BaseTableCellInfo());
            
            //サイズ変更不可カラム数
            // tableSrcList.setFrozenColumns(3);
            // IV-V1-2-1 削除終了
            
            //カラムヘッダ行グループの生成
            BaseTableRowGroup columnHeader = new BaseTableRowGroup(TABLE_COLUMN_SIZE);
            // IV-V1-2-1 削除行
            // tableSrcList.setPixelHeight(JCTableEnum.ALL, 22);

            // テーブルヘッダー作成
            for (int grouploop = 0; grouploop < TABLE_COLUMN_HEDAER.length; grouploop++) {
                //カラムヘッダ行の生成
                BaseTableRow colRow = new BaseTableRow(TABLE_COLUMN_SIZE);
                for (int rowloop = 0; rowloop < TABLE_COLUMN_SIZE; rowloop++) {

                    //カラムヘッダセルの値を設定
                    colRow.setValueAt(TABLE_COLUMN_HEDAER[grouploop][rowloop], rowloop);

                    //カラムヘッダ行のセルスタイルの設定
                    BaseCellStyle cellStyle = new BaseCellStyle();
                    // IV-V1-2-1 追加開始
                    // 行の高さを設定
                    colRow.setHeight(TABLE_ROW_HEIGHT);
                    
                    if (grouploop == 0) {
                        cellStyle.setBorder(new MyBevelBorder(BevelBorder.RAISED, true, true,
                              false, true));
                    } else {
                        cellStyle.setBorder(new MyBevelBorder(BevelBorder.RAISED, false, true,
                              true, true));
                    }
                    cellStyle.setBackground(headerColor);
                    // IV-V1-2-1 追加終了
                    cellStyle.setEditable(false);
                    // IV-V1-2-1 削除行
                    // cellStyle.setCellBorder(new JCCellBorder(JCTableEnum.BORDER_OUT));
                    cellStyle.setHorizontalAlignment(JLabel.CENTER);
                    cellStyle.setVerticalAlignment(JLabel.CENTER);
                    colRow.setCellStyleAt(cellStyle, rowloop);
                }
                //カラムヘッダ行グループに追加する
                columnHeader.addTableRow(colRow);
            }
                     
            //列幅
            // IV-V1-2-1 削除開始
            // int[] columnWidth = {258, 66, 258};
            //テーブルへヘッダ行の設定
            // tableSrcList.setColumnHeader(columnHeader, columnWidth);
            
            //カラムヘッダのスパン(マージ)を設定。
            // tableSrcList.addSpannedRange(new JCCellRange(0, 0, 1, 0));
            // tableSrcList.addSpannedRange(new JCCellRange(0, 1, 1, 1));
            // tableSrcList.addSpannedRange(new JCCellRange(0, 2, 1, 2));
            // IV-V1-2-1 削除終了         
            
            // IV-V1-2-1 追加行
            tableSrcList.setColumnHeader(columnHeader);
         }

         return tableSrcList;
    }

    /**
     * <p>[概 要] Ｂ系設備情報の行グループを作成します。</p>
     * <p>[詳 細] Ｂ系設備情報の行グループをBaseTableRowGroupにて返します。</p>
     * <p>[備 考] カラム行からＢ系設備情報の行グループを作成します。</p>
     * @param grouploop カラム行
     * @param cellRowData カラムデータ
     * @return Ｂ系設備情報の行グループ
     */
    private BaseTableRowGroup makeGroupBkup(int grouploop, ArrayList cellRowData) {

        // 行グループの単位を設定
        BaseTableRowGroup detailRowGroup = new BaseTableRowGroup(TABLE_COLUMN_SIZE, 3, 0);

        BaseTableRow detailRow = new BaseTableRow(TABLE_COLUMN_SIZE);
        BaseTableRow detailRow1 = new BaseTableRow(TABLE_COLUMN_SIZE);
        BaseTableRow detailRow2 = new BaseTableRow(TABLE_COLUMN_SIZE);
        
        // IV-V1-2-1 追加開始
        detailRow.setHeight(TABLE_ROW_HEIGHT);
        detailRow1.setHeight(TABLE_ROW_HEIGHT);
        detailRow2.setHeight(TABLE_ROW_HEIGHT);
        // IV-V1-2-1 追加終了

        // 一段目の行
        ArrayList newRowList = (ArrayList) cellRowData.get(grouploop);
        // 二段目の行
        ArrayList newRowList1 = (ArrayList) cellRowData.get(grouploop + 1);
        // 三段目の行
        ArrayList newRowList2 = (ArrayList) cellRowData.get(grouploop + 2);

       //列ループ
        for (int rowloop = 0; rowloop < newRowList.size(); rowloop++) {
            // 一段目データ格納
            detailRow.setValueAt(newRowList.get(rowloop), rowloop);
            // 二段目データ格納
            detailRow1.setValueAt(newRowList1.get(rowloop), rowloop);
            // 三段目データ格納
            detailRow2.setValueAt(newRowList2.get(rowloop), rowloop);

            // 一段目セルスタイルの生成
            BaseCellStyle cellStyle = new BaseCellStyle();
            // 二段目セルスタイルの生成
            BaseCellStyle cellStyle1 = new BaseCellStyle();
            // 三段目セルスタイルの生成
            BaseCellStyle cellStyle2 = new BaseCellStyle();

            // セルの編集不可に設定
            cellStyle.setEditable(false);
            cellStyle1.setEditable(false);
            cellStyle2.setEditable(false);

            // 一段目データ格納
            detailRow.setCellStyleAt(setBkupCellStyle(1, rowloop), rowloop);
            // 二段目データ格納
            detailRow1.setCellStyleAt(setBkupCellStyle(2, rowloop), rowloop);
            // 三段目データ格納
            detailRow2.setCellStyleAt(setBkupCellStyle(3, rowloop), rowloop);

        }
        //行グループに行を設定
        detailRowGroup.addTableRow(detailRow);
        detailRowGroup.addTableRow(detailRow1);
        detailRowGroup.addTableRow(detailRow2);

       //テーブルに行グループを設定
        return detailRowGroup;
    }

    /**
     * <p>[概 要] 対象設備一覧の行グループを作成します。</p>
     * <p>[詳 細] 対象設備一覧の行グループをBaseTableRowGroupにて返します。</p>
     * <p>[備 考] カラム行からＢ系設備情報の行グループを作成します。</p>
     * @param grouploop カラム行
     * @param setData カラムデータ
     * @return テーブル行グループ
     */
    private BaseTableRowGroup makeGroup(int grouploop, ArrayList setData) {

        // 行グループの単位を設定
        BaseTableRowGroup detailRowGroup = new BaseTableRowGroup(TABLE_COLUMN_SIZE, 4, 0);

        BaseTableRow detailRow = new BaseTableRow(TABLE_COLUMN_SIZE);
        BaseTableRow detailRow1 = new BaseTableRow(TABLE_COLUMN_SIZE);
        BaseTableRow detailRow2 = new BaseTableRow(TABLE_COLUMN_SIZE);
        // CWK2-0026 SI4 削除行
        // BaseTableRow detailRow3 = new BaseTableRow(TABLE_COLUMN_SIZE);
        
        // IV-V1-2-1 追加開始
        detailRow.setHeight(TABLE_ROW_HEIGHT);
        detailRow1.setHeight(TABLE_ROW_HEIGHT);
        detailRow2.setHeight(TABLE_ROW_HEIGHT);
        // IV-V1-2-1 追加終了

        // 一段目の行
        ArrayList setDataWk = (ArrayList)setData.get(1);
        ArrayList newRowList = (ArrayList) setDataWk.get(grouploop);
        // 二段目の行
        ArrayList newRowList1 = (ArrayList) setDataWk.get(grouploop + 1);
        // 三段目の行
        ArrayList newRowList2 = (ArrayList) setDataWk.get(grouploop + 2);
        // CWK2-0026 SI4 修正開始
        // // 四段目の行
        // ArrayList newRowList3 = (ArrayList) setDataWk.get(grouploop + 3);
        // // 五行目には色を決定するための値を設定しておく
        // ArrayList arraySelect =  (ArrayList) setDataWk.get(grouploop + 4);
        // 別途色を決定するための値を設定しておく
        ArrayList arraySelect =  (ArrayList) setDataWk.get(grouploop + 3);
        // CWK2-0026 SI4 修正終了
        String select = (String) arraySelect.get(0);

       //列ループ
        for (int rowloop = 0; rowloop < newRowList.size(); rowloop++) {
            // 一段目データ格納
            detailRow.setValueAt(newRowList.get(rowloop), rowloop);
            // 二段目データ格納
            detailRow1.setValueAt(newRowList1.get(rowloop), rowloop);
            // 三段目データ格納
            detailRow2.setValueAt(newRowList2.get(rowloop), rowloop);
            // CWK2-0026 SI4 削除開始
            // // 四段目データ格納
            // detailRow3.setValueAt(newRowList3.get(rowloop), rowloop);
            // CWK2-0026 SI4 削除終了

            // 一段目セルスタイルの生成
            BaseCellStyle cellStyle = new BaseCellStyle();
            // 二段目セルスタイルの生成
            BaseCellStyle cellStyle1 = new BaseCellStyle();
            // 三段目セルスタイルの生成
            BaseCellStyle cellStyle2 = new BaseCellStyle();
            // CWK2-0026 SI4 削除開始
            // // 四段目セルスタイルの生成
            // BaseCellStyle cellStyle3 = new BaseCellStyle();
            // CWK2-0026 SI4 削除終了

            // セルの編集不可に設定
            cellStyle.setEditable(false);
            cellStyle1.setEditable(false);
            cellStyle2.setEditable(false);
            // CWK2-0026 SI4 削除行
            // cellStyle3.setEditable(false);

            // 一段目データ格納
            detailRow.setCellStyleAt(setEquipCellStyle(1, rowloop, select),
                    rowloop);
            // 二段目データ格納
            detailRow1.setCellStyleAt(setEquipCellStyle(2, rowloop, select), rowloop);
            // 三段目データ格納
            detailRow2.setCellStyleAt(setEquipCellStyle(3, rowloop, select), rowloop);
            // CWK2-0026 SI4 削除開始
            // // 四段目データ格納
            // detailRow3.setCellStyleAt(setEquipCellStyle(4, rowloop, select), rowloop);
            // CWK2-0026 SI4 削除終了

        }
        //行グループに行を設定
        detailRowGroup.addTableRow(detailRow);
        detailRowGroup.addTableRow(detailRow1);
        detailRowGroup.addTableRow(detailRow2);
        // CWK2-0026 SI4 削除行
        // detailRowGroup.addTableRow(detailRow3);

        
        
       //テーブルに行グループを設定
        return detailRowGroup;
    }

    /**
     * <p>[概 要] Ｂ系設備情報のセルスタイルを返します。</p>
     * <p>[詳 細] 一セル内の制御を行います。</p>
     * <p>[備 考] Ｂ系設備情報のセルスタイルを決定します。</p>
     * @param row 行
     * @param col 列
     * @return Ｂ系設備情報のセルスタイル
     */
    private BaseCellStyle setBkupCellStyle(int row, int col) {
        BaseCellStyle cellStyle = new BaseCellStyle(); //セルスタイルの生成

        // セルの編集不可に設定
        cellStyle.setEditable(false);
        
        // IV-V1-2-1 追加行
        cellStyle.setBackground(BaseColorConstants.BACK_TABLE_CELL);
        
        // セルボーダーサイド
        int cellBorderSide = 0;
        switch (col) {
            case 0: //ビル名・資産管理会社
                // 水平位置設定(左)
                cellStyle.setHorizontalAlignment(JLabel.LEFT);
                // 垂直位置設定(中央)
                cellStyle.setVerticalAlignment(JLabel.CENTER);
                // セル文字色設定
                cellStyle.setForeground(ScreenColorConstants.CHAR_BASE);

                // CWK2-0026 SI4 削除開始
// //                if (row == 1) {
// //                    //セル線消し
// //                    cellStyle.setCellBorderSides(JCTableEnum.PLACE_BOTTOM);
// //                } else {
// //                    //セル線消し
// //                    cellStyle.setCellBorderSides(JCTableEnum.PLACE_TOP);
// //                }
                // CWK2-0026 SI4 削除終了
                // IV-V1-2-1 削除開始
                // if (row == 0) {
                    // 1行目は上側にセルボーダー有り。下側はなし。
                    // cellBorderSide = JCTableEnum.PLACE_TOP;
                // } else if (row == 1) {
                    //セル線消し
                    // cellBorderSide = JCTableEnum.PLACE_BOTTOM;
                // } else if (row == 3) {
                    // 最終行のときは下側にセルボーダーを設定。
                    // cellBorderSide = JCTableEnum.BORDERSIDE_BOTTOM;
                // } else {
                    // 以外は上下のセルボーダー無し
                    // cellBorderSide = 0;
                // }
                
                // 左右のセルボーダー有り。
                // cellBorderSide = cellBorderSide | JCTableEnum.BORDERSIDE_LEFT
                //         | JCTableEnum.BORDERSIDE_RIGHT;
                // IV-V1-2-1 削除終了
                break;
            case 1: //フロア
                // 水平位置設定(左)
                cellStyle.setHorizontalAlignment(JLabel.LEFT);
                // 垂直位置設定(中央)
                cellStyle.setVerticalAlignment(JLabel.CENTER);
                // セル文字色設定
                cellStyle.setForeground(ScreenColorConstants.CHAR_BASE);

                // CWK2-0026 SI4 削除開始
// //                if (row == 1) {
// //                    //セル線消し
// //                    cellStyle.setCellBorderSides(JCTableEnum.PLACE_BOTTOM);
// //                } else {
// //                    //セル線消し
// //                    cellStyle.setCellBorderSides(JCTableEnum.PLACE_TOP);
// //                }
                // CWK2-0026 SI4 削除終了
                // IV-V1-2-1 削除開始
                // if (row == 0) {
                    // 1行目は上側にセルボーダー有り。下側はなし。
                    // cellBorderSide = JCTableEnum.PLACE_TOP;
                // } else if (row == 1) {
                    //セル線消し
                    // cellBorderSide = JCTableEnum.PLACE_BOTTOM;
                // } else if (row == 3) {
                    // 最終行のときは下側にセルボーダーを設定。
                    // cellBorderSide = JCTableEnum.BORDERSIDE_BOTTOM;
                // } else {
                    // 以外は上下のセルボーダー無し
                    // cellBorderSide = 0;
                // }
                // 左右のセルボーダー有り。
                // cellBorderSide = cellBorderSide | JCTableEnum.BORDERSIDE_LEFT
                //         | JCTableEnum.BORDERSIDE_RIGHT;
                // IV-V1-2-1 削除終了
                break;
            case 2: //設備・号器 資産管理会社
                // 水平位置設定(中央)
                cellStyle.setHorizontalAlignment(JLabel.LEFT);
                // 垂直位置設定(中央)
                cellStyle.setVerticalAlignment(JLabel.CENTER);
                // セル文字色設定
                cellStyle.setForeground(ScreenColorConstants.CHAR_BASE);

                // CWK2-0026 SI4 削除開始
// //                if (row == 1) {
// //                    //セル線消し
// //                    cellStyle.setCellBorderSides(JCTableEnum.PLACE_BOTTOM);
// //                } else {
// //                    //セル線消し
// //                    cellStyle.setCellBorderSides(JCTableEnum.PLACE_TOP);
// //                }
                // CWK2-0026 SI4 削除終了
                // IV-V1-2-1 削除開始
                // if (row == 0) {
                    // 1行目は上側にセルボーダー有り。下側はなし。
                    // cellBorderSide = JCTableEnum.PLACE_TOP;
                // } else if (row == 1) {
                    //セル線消し
                    // cellBorderSide = JCTableEnum.PLACE_BOTTOM;
                // } else if (row == 3) {
                    // 最終行のときは下側にセルボーダーを設定。
                    // cellBorderSide = JCTableEnum.BORDERSIDE_BOTTOM;
                // } else {
                    // 以外は上下のセルボーダー無し
                    // cellBorderSide = 0;
                // }
                // 左右のセルボーダー有り。
                // cellBorderSide = cellBorderSide | JCTableEnum.BORDERSIDE_LEFT
                //      | JCTableEnum.BORDERSIDE_RIGHT;
                // IV-V1-2-1 削除終了
                
                break;

            default:
               break;
        }
        
        // IV-V1-2-1 追加開始
        switch (row) {
            case 1: 
                cellStyle.setBorder(new MyBevelBorder(BevelBorder.LOWERED, true, true, false, true));
                
                break;
            
            case 2: 
                cellStyle.setBorder(new MyBevelBorder(BevelBorder.LOWERED, false, true, false, true));
                
                break;
            
            case 3: 
                cellStyle.setBorder(new MyBevelBorder(BevelBorder.LOWERED, false, true, true, true));
              
                break;
          
        }
        // IV-V1-2-1 追加終了
        
        // IV-V1-2-1 削除行
        // セルボーダーサイドを設定
        // cellStyle.setCellBorderSides(cellBorderSide);
        return cellStyle;
    }

    /**
     * <p>[概 要] 対象設備一覧のセルスタイルを返します。</p>
     * <p>[詳 細] 一セル内の制御を行います。</p>
     * <p>[備 考] 背景色情報をもとに対象設備一覧のセルスタイルを決定します。</p>
     * @param row 行
     * @param col 列
     * @param select 背景色情報
     * @return 対象設備一覧のセルスタイル
     */
    private BaseCellStyle setEquipCellStyle(int row, int col, String select) {
        BaseCellStyle cellStyle = new BaseCellStyle(); //セルスタイルの生成

        // セルの編集不可に設定
        cellStyle.setEditable(false);

        // セルボーダーサイド
        int cellBorderSide = 0;
        switch (col) {
            case 0: //ビル・資産管理会社
                // 水平位置設定(左)
                cellStyle.setHorizontalAlignment(JLabel.LEFT);
                // 垂直位置設定(中央)
                cellStyle.setVerticalAlignment(JLabel.CENTER);
                if (select.equals(COLOR_XFER)) {
                    // セル背景色設定
                    cellStyle.setBackground(ScreenColorConstants.BACK_ACCOM_INFO_SPRE);
                // IV-V1-2-1追加開始
                } else {
                  cellStyle.setBackground(BaseColorConstants.BACK_TABLE_CELL);
                }
                // IV-V1-2-1追加終了
                
                // セル文字色設定
                cellStyle.setForeground(ScreenColorConstants.CHAR_BASE);
                // IV-V1-2-1削除開始
                // if (row == 0) {
                    // 1行目は上側にセルボーダー有り。下側はなし。
                    // cellBorderSide = JCTableEnum.PLACE_TOP;
                // } else if (row == 1) {
                    //セル線消し
                    // cellBorderSide = JCTableEnum.PLACE_BOTTOM;
                // CWK2-0026 SI4 修正行
                // } else if (row == 4) {
                // } else if (row == 3) {
                    // 最終行のときは下側にセルボーダーを設定。
                    // cellBorderSide = JCTableEnum.BORDERSIDE_BOTTOM;
                // } else {
                    // 以外は上下のセルボーダー無し
                    // cellBorderSide = 0;
                // }
                // 左右のセルボーダー有り。
                // cellBorderSide = cellBorderSide | JCTableEnum.BORDERSIDE_LEFT
                //         | JCTableEnum.BORDERSIDE_RIGHT;
                // IV-V1-2-1削除終了
                break;
            case 1: //フロア
                // 水平位置設定(左)
                cellStyle.setHorizontalAlignment(JLabel.LEFT);
                // 垂直位置設定(中央)
                cellStyle.setVerticalAlignment(JLabel.CENTER);
                if (select.equals(COLOR_XFER)) {
                    // セル背景色設定
                    cellStyle.setBackground(ScreenColorConstants.BACK_ACCOM_INFO_SPRE);
                // IV-V1-2-1追加開始
                } else {
                  cellStyle.setBackground(BaseColorConstants.BACK_TABLE_CELL);
                }
                // IV-V1-2-1追加終了
                
                // セル文字色設定
                cellStyle.setForeground(ScreenColorConstants.CHAR_BASE);
                // IV-V1-2-1削除開始              
                // if (row == 0) {
                    // 1行目は上側にセルボーダー有り。下側はなし。
                    // cellBorderSide = JCTableEnum.PLACE_TOP;
                // } else if (row == 1) {
                    //セル線消し
                    // cellBorderSide = JCTableEnum.PLACE_BOTTOM;
                // CWK2-0026 SI4 修正行
                // } else if (row == 4) {
                // } else if (row == 3) {
                    // 最終行のときは下側にセルボーダーを設定。
                    // cellBorderSide = JCTableEnum.BORDERSIDE_BOTTOM;
                // } else {
                    // 以外は上下のセルボーダー無し
                    // cellBorderSide = 0;
                // }
                // 左右のセルボーダー有り。
                // cellBorderSide = cellBorderSide | JCTableEnum.BORDERSIDE_LEFT
                //         | JCTableEnum.BORDERSIDE_RIGHT;
                // IV-V1-2-1削除終了
                break;
            case 2: //設備・号器 資産管理会社
                // 水平位置設定(中央)
                cellStyle.setHorizontalAlignment(JLabel.LEFT);
                // 垂直位置設定(中央)
                cellStyle.setVerticalAlignment(JLabel.CENTER);
                if (select.equals(COLOR_XFER)) {
                    // セル背景色設定
                    cellStyle.setBackground(ScreenColorConstants.BACK_ACCOM_INFO_SPRE);
                // IV-V1-2-1追加開始
                } else {
                  cellStyle.setBackground(BaseColorConstants.BACK_TABLE_CELL);
                }
                // IV-V1-2-1追加終了
                
                // セル文字色設定
                cellStyle.setForeground(ScreenColorConstants.CHAR_BASE);
                // IV-V1-2-1削除開始
                // if (row == 0) {
                    // 1行目は上側にセルボーダー有り。下側はなし。
                    // cellBorderSide = JCTableEnum.PLACE_TOP;
                // } else if (row == 1) {
                    //セル線消し
                    // cellBorderSide = JCTableEnum.PLACE_BOTTOM;
                // CWK2-0026 SI4 修正行
                // } else if (row == 4) {
                // } else if (row == 3) {
                    // 最終行のときは下側にセルボーダーを設定。
                    // cellBorderSide = JCTableEnum.BORDERSIDE_BOTTOM;
                // } else {
                    // 以外は上下のセルボーダー無し
                    // cellBorderSide = 0;
                // }
               
                // 左右のセルボーダー有り。
                // cellBorderSide = cellBorderSide | JCTableEnum.BORDERSIDE_LEFT
                //         | JCTableEnum.BORDERSIDE_RIGHT;
                // IV-V1-2-1削除終了
                break;

            default:
                break;
        }
        // IV-V1-2-1 追加開始
        switch (row) {
            case 1: 
                cellStyle.setBorder(new MyBevelBorder(BevelBorder.LOWERED, true, true, false, true));
                
                break;
            
            case 2: 
                cellStyle.setBorder(new MyBevelBorder(BevelBorder.LOWERED, false, true, false, true));
                
                break;
            
            case 3: 
                cellStyle.setBorder(new MyBevelBorder(BevelBorder.LOWERED, false, true, true, true));
              
                break;
          
        }
        // IV-V1-2-1 追加終了
        // IV-V1-2-1削除行
        // セルボーダーサイドを設定
        // cellStyle.setCellBorderSides(cellBorderSide);
        return cellStyle;
    }

    /**
     * <p>[概 要] フォーカスオーダを設定します。</p>
     * <p>[詳 細] フォーカストラヴァーサルポリシーにてタブ移動を制御します。</p>
     * <p>[備 考] タブ移動順を決定します。</p>
     */
    private void setFocusOrder() {
        // フォーカストラヴァーサルポリシー生成
        BaseFocusTraversalPolicy order = new BaseFocusTraversalPolicy();
        order.addOrderComponent(buttonOutPut); // ファイル出力ボタン
        order.addOrderComponent(buttonClose);  // 閉じるボタン
        super.setFocusTraversalPolicy(order);
    }

    /**
     * <p>[概 要] ＣＳＶに使うLISTを返します。</p>
     * <p>[詳 細] データベースから取得したＢ系設備情報データリストを設定します。</p>
     * <p>[備 考] ＣＳＶ出力データをArrayListで作成します。</p>
     * @return ＣＳＶリスト
     */
    private ArrayList setCsvList() {
        // CSV出力用の配列
        ArrayList setCsvList = new ArrayList();

        // メッセージデータオブジェクトから値を取り出す。
        BkupEquipInfoRsltMsgBO bkEinfoRslt = (BkupEquipInfoRsltMsgBO) bkRslt;
        BkupEquipInfoRsltMsgHeaderBO bkSetRslt = bkEinfoRslt.getBeInfoRsltHeaderBO();
        // メッセージデータオブジェクトがnullの場合は設定値無し
        if (bkSetRslt == null) {
            return setCsvList;
        }
        // ヘッダ情報作成
        ArrayList arrayHeader1 = new ArrayList();
        for (int i = 0; i < CSV_HEDAER_NUM; i++) {
            String strWk1 = CSV_HEDAER1[i];
            arrayHeader1.add(strWk1);
        }
        setCsvList.add(arrayHeader1);
        ArrayList arrayHeader2 = new ArrayList();
        for (int i = 0; i < CSV_HEDAER_NUM; i++) {
            String strWk1 = CSV_HEDAER2[i];
            arrayHeader2.add(strWk1);
        }
        setCsvList.add(arrayHeader2);

        // CSVデータを作成
        setCsvList.add(setCsvListValue(bkSetRslt));

        // ボディ情報作成
        ArrayList arrayHeader4 = new ArrayList();
        for (int i = 0; i < CSV_HEDAER_NUM; i++) {
            String strWk1 = CSV_HEDAER4[i];
            arrayHeader4.add(strWk1);
        }
        setCsvList.add(arrayHeader4);
        ArrayList arrayHeader5 = new ArrayList();
        for (int i = 0; i < CSV_HEDAER_NUM; i++) {
            String strWk1 = CSV_HEDAER5[i];
            arrayHeader5.add(strWk1);
        }
        setCsvList.add(arrayHeader5);

        // 表示データを作成
        ArrayList bkSetRsltArray = bkEinfoRslt.getArrayBeInfoRsltBody();
        // データオブジェクトがnullの場合は設定値無し
        if (bkSetRsltArray == null) {
            return setCsvList;
        }
        // CSVデータを作成
        int iCnt = bkEinfoRslt.getBeInfoRsltBodyCnt();
        for (int i = 0; i < iCnt; i++) {
            BkupEquipInfoRsltMsgHeaderBO bkSetRsltBody = (BkupEquipInfoRsltMsgHeaderBO) bkSetRsltArray.get(i);
            setCsvList.add(setCsvListValue(bkSetRsltBody));
        }
        return setCsvList;
    }

    /**
     * <p>[概 要] 設備情報データを返します。</p>
     * <p>[詳 細] データベースから取得したデータリストに設定します。</p>
     * <p>[備 考] ＣＳＶ出力データをArrayListで作成します。</p>
     * @param bkSetRslt 設備情報
     * @return 設備情報データ
     */
    private ArrayList setCsvListValue(BkupEquipInfoRsltMsgHeaderBO bkSetRslt) {
        ArrayList arrayRowData = new ArrayList();

        // ビルランク
        arrayRowData.add(bkSetRslt.getSBlRankCd());
        // ビル名称
        arrayRowData.add(bkSetRslt.getBillNm());

        // 資産管理会社名（ビル）
        arrayRowData.add(bkSetRslt.getSisnKaiCdBill());

        // 設置フロア名
        arrayRowData.add(bkSetRslt.getFloorNm());

        // 監視装置名称（個別）
        String setuWk = StringUtil.toEmptyString(bkSetRslt.getKanniReCnm());
        if (setuWk.length() < 1) {
            setuWk = StringUtil.rightPadding(
                    PaddingCharConstants.DOUBLE_QUEST,
                    PaddingCharConstants.DOUBLE_QUEST, 30);
        }
        arrayRowData.add(setuWk);

        // 資産管理会社（共有）
        String kanniReKnmWk = StringUtil.rtrim((StringUtil.ltrim(bkSetRslt.getKanniReKnm())));
        if (kanniReKnmWk.length() < 1) {
            kanniReKnmWk = RES_NULL;
        }
        arrayRowData.add(kanniReKnmWk);

        // 号器
        arrayRowData.add(bkSetRslt.getGoki());

        // 資産管理会社（設備）
        arrayRowData.add(bkSetRslt.getSisnKaiCdSetu());

        return arrayRowData;
    }

    /**
     * <p>[概 要] Ｂ系設備情報データを返します。</p>
     * <p>[詳 細] データベースから取得したデータリストに設定します。</p>
     * <p>[備 考] 画面表示用データを返します。</p>
     * @return Ｂ系設備情報データ
     */
    private ArrayList setDataBkup() {
        ArrayList cellRowData = new ArrayList();

        // メッセージデータオブジェクトから値を取り出す。
        BkupEquipInfoRsltMsgBO bkEinfoRslt = (BkupEquipInfoRsltMsgBO) bkRslt;
        BkupEquipInfoRsltMsgHeaderBO bkSetRslt = bkEinfoRslt.getBeInfoRsltHeaderBO();
        // メッセージデータオブジェクトがnullの場合は設定値無し
        if (bkSetRslt == null) {
            return cellRowData;
        }

        // Ｂ系設備情報データを作成
        ArrayList mainRowData = setDataArray(bkSetRslt);
        ArrayList subRowData = (ArrayList) mainRowData.get(0);
        for (int i = 0; i < 4; i++) {
            cellRowData.add(subRowData.get(i));
        }
        return cellRowData;
    }

    /**
     * <p>[概 要] 対象設備一覧データを返します。</p>
     * <p>[詳 細] データベースから取得したデータリストに設定します。</p>
     * <p>[備 考] 画面表示用データを返します。</p>
     * @return 対象設備一覧データ
     */
    private ArrayList setData() {
        ArrayList cellRowData = new ArrayList();
        ArrayList resRowData = new ArrayList();
        // メッセージデータオブジェクトから値を取り出す。
        BkupEquipInfoRsltMsgBO bkEinfoRslt = (BkupEquipInfoRsltMsgBO) bkRslt;
        if (bkEinfoRslt == null) {
            return null;
        }
        ArrayList bkSetRsltArray = bkEinfoRslt.getArrayBeInfoRsltBody();
        // データオブジェクトがnullの場合は設定値無し
        if (bkSetRsltArray == null) {
            return null;
        }

        // 表示データを作成
        int iSetCnt = 0; // 設定したデータ件数をカウントします。
        int iCnt = bkEinfoRslt.getBeInfoRsltBodyCnt();
        for (int i = 0; i < iCnt; i++) {
            // 対象設備一覧データを作成
            BkupEquipInfoRsltMsgHeaderBO bkSetRslt = (BkupEquipInfoRsltMsgHeaderBO) bkSetRsltArray.get(i);
            ArrayList detailRowData = setDataArray(bkSetRslt);
            ArrayList mainRowData = (ArrayList)detailRowData.get(0);
            // CWK2-0026 SI4 修正行
            // for (int j = 0; j < 5; j++) {
            for (int j = 0; j < 4; j++) {
                cellRowData.add(mainRowData.get(j));
                iSetCnt++;
            }
        }
        resRowData.add(new Integer(iSetCnt));
        resRowData.add(cellRowData);
        return resRowData;
    }

    /**
     * <p>[概 要] 設備情報データを返します。</p>
     * <p>[詳 細] データベースから取得したデータリストに設定します。</p>
     * <p>[備 考] 画面表示用データを返します。</p>
     * @param bkSetRslt Ｂ系設備情報
     * @return 設備情報データ
     */
    private ArrayList setDataArray(BkupEquipInfoRsltMsgHeaderBO bkSetRslt) {
        ArrayList cellRowData = new ArrayList();
        ArrayList mainRowData = new ArrayList();

        ArrayList detailRowData1 = new ArrayList();
        // CWK2-0026 SI4 削除行
        // detailRowData1 = new ArrayList();
        // ビルランク＋ビル名称
        StringBuffer sbBill = new StringBuffer(bkSetRslt.getSBlRankCd());
        sbBill.append(bkSetRslt.getBillNm());
        detailRowData1.add(sbBill.toString());
        // 設置フロア名
        detailRowData1.add(bkSetRslt.getFloorNm());
        // 資産管理会社（共有） 号器
        String setuWk = StringUtil.toEmptyString(bkSetRslt.getKanniReCnm());
        if (setuWk.length() < 1) {
            setuWk = StringUtil.rightPadding(
                    PaddingCharConstants.DOUBLE_QUEST,
                    PaddingCharConstants.DOUBLE_QUEST, 30);
        }
        String setu = StringUtil.rightPadding(setuWk, PaddingCharConstants.PADDING_CHAR, 36);
        StringBuffer sbSetuGoki = new StringBuffer(setu);
        String goki = StringUtil.leftPadding(bkSetRslt.getGoki(), PaddingCharConstants.PADDING_CHAR, 4);
        sbSetuGoki.append(goki);
        detailRowData1.add(sbSetuGoki.toString());
        cellRowData.add(detailRowData1);

        ArrayList detailRowData2 = new ArrayList();
        // 資産管理会社名（ビル）
        StringBuffer sbSisnKaiBill = new StringBuffer(
                StringUtil.rightPadding(
                        PaddingCharConstants.PADDING_CHAR,
                        PaddingCharConstants.PADDING_CHAR, 2));
        sbSisnKaiBill.append(bkSetRslt.getSisnKaiCdBill());
        detailRowData2.add(StringUtil.rightPadding(sbSisnKaiBill.toString(), PaddingCharConstants.PADDING_CHAR, 40));
        // 空の値
        detailRowData2.add("");
        // 監視装置名称（個別）
        String kanniReKnmWk = StringUtil.rtrim((StringUtil.ltrim(bkSetRslt.getKanniReKnm())));
        if (kanniReKnmWk.length() < 1) {
            kanniReKnmWk = RES_NULL;
        }
        detailRowData2.add(StringUtil.rightPadding(kanniReKnmWk, PaddingCharConstants.PADDING_CHAR, 40));
        cellRowData.add(detailRowData2);

        ArrayList detailRowData3 = new ArrayList();
        // 空の値
        detailRowData3.add("");
        // 空の値
        detailRowData3.add("");
        // 資産管理会社（設備）
        detailRowData3.add(StringUtil.rightPadding(
                bkSetRslt.getSisnKaiCdSetu(),
                PaddingCharConstants.PADDING_CHAR, 40));
        // 空の値
        detailRowData3.add("");
        cellRowData.add(detailRowData3);

        // CWK2-0026 SI4 修正開始
        // // ダミーの行
        // ArrayList detailRowData4 = new ArrayList();
        // detailRowData4.add("");
        // detailRowData4.add("");
        // detailRowData4.add("");
        // detailRowData4.add("");
        // cellRowData.add(detailRowData4);
        //
        // // 色のフラグ格納行
        // ArrayList detailRowData5 = new ArrayList();
        // detailRowData5.add(bkSetRslt.getColorFlag());
        // cellRowData.add(detailRowData5);
        // 色のフラグ格納行
        ArrayList detailRowData4 = new ArrayList();
        detailRowData4.add(bkSetRslt.getColorFlag());
        cellRowData.add(detailRowData4);
        // CWK2-0026 SI4 修正終了

        // メインにセット
        mainRowData.add(cellRowData);

        return mainRowData;
    }

    /**
     * <p>[概 要] 結果電文取得情報の表示処理です。</p>
     * <p>[詳 細] 正常結果の出力が行われます。</p>
     * <p>[備 考] スレッドから呼ばれます。</p>
     * @param rslt 結果電文
     * @throws Exception 例外
     */
    public void executeInfoDisp(ICsMessage rslt) throws Exception {
        try {
            if (MHH.isDebug()) {
                MHH.debug("executeInfoDisp 結果電文取得情報の確認:start");
            }
            // メッセージデータオブジェクトから値を取り出す。
            BkupEquipInfoRsltMsgBO bkEinfoRslt = (BkupEquipInfoRsltMsgBO) rslt;
            bkRslt = rslt;

            // IV-V1-2-1 削除開始
            // Ｂ系設備情報画面テーブル作成
            // BaseTable newtableSrcListBkup = getBkupTableSrcList();
            // tableSrcListBkup = newtableSrcListBkup;

            // 対象設備一覧画面テーブル作成
            // BaseTable newtableSrcList = getTableSrcList();
            // tableSrcList = newtableSrcList;
            // Ｂ系設備情報画面テーブルと
            // 対象設備一覧画面テーブルを表示
            // tableSrcListBkup.repaint();
            // tableSrcList.repaint();
            // IV-V1-2-1 削除開始
            
            // IV-V1-2-1 追加開始
            tableSrcListDataSPane = new JScrollPane(JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED , JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);
            // tableSrcListDataSPane.setSize(tableSrcListBkupHorSize + 18, 235);
            tableSrcListDataSPane.setSize(tableSrcListBkupHorSize + 18, TABLE_ROW_HEIGHT * 11);
            tableSrcListDataSPane.setLocation(10, 30 + 59 + ((BKUP_TABLE_COLUMN_HEDAER.length * TABLE_ROW_HEIGHT) * 2) + (TABLE_ROW_HEIGHT * 3));
            
            tableSrcListDataSPane.setViewportView(getTableSrcList());
            tableSrcListDataSPane.getViewport().setBackground(BaseColorConstants.BACK_WIDGETS);
            tableSrcListDataSPane.setBorder(new LineBorder(Color.BLACK, 0));
            tableSrcListDataSPane.setVisible(true);
            
            panelMain.add(getBkupTableSrcList(), null);
            panelMain.add(tableSrcListDataSPane, null);
            
            panelMain.repaint();
            // IV-V1-2-1 追加終了
            
            buttonOutPut.setEnabled(true);

            BkupEquipInfoRsltMsgHeaderBO bkSetRslt = bkEinfoRslt.getBeInfoRsltHeaderBO();

            // 号器の設定
            String goki = StringUtil.leftPadding(bkSetRslt.getGoki(), PaddingCharConstants.PADDING_CHAR, 4);

            // 監視装置名称（個別)の設定
            StringBuffer sbEquipNm2 = new StringBuffer();
            sbEquipNm2.append("");
            if (!bkSetRslt.getKanniReKnm().equals(PaddingCharConstants.DOUBLE_HYPHEN)) {
                // 全角マイナスでなければ設定
                sbEquipNm2.append(bkSetRslt.getKanniReKnm());
                sbEquipNm2.append(PaddingCharConstants.DOUBLE_PADDING_CHAR);
            }

            // タイトルの再設定
            StringBuffer sbTitle = new StringBuffer();
            sbTitle.append(FUNCTION_NAME)
                   .append(PaddingCharConstants.DOUBLE_PADDING_CHAR)
                   .append(bkSetRslt.getBillNm())
                   .append(PaddingCharConstants.DOUBLE_PADDING_CHAR)
                   .append(bkSetRslt.getKanniReCnm())
                   .append(PaddingCharConstants.DOUBLE_PADDING_CHAR)
                   .append(sbEquipNm2.toString())
                   .append(goki);
            this.setTitle(sbTitle.toString());

        } catch (Exception e) {
            // ＣＳＶ出力ボタン非活性
            buttonOutPut.setEnabled(false);

            if (MHH.isDebug()) {
                MHH.debug(e);
            }
            throw e;
        }
    }
    
    // IV-V1-2-1 追加開始
    /**
     * <p>[概 要] 収容情報詳細表示画面のマウスアダプタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[環 境] JDK 21.0.8, Raspberry 1.4.1</p>
     * <p>[履 歴] 2026/03/09 IV-V1-2-1 追加</p>
     */
    private class BkupEquipInfoMouseAdapter extends MouseAdapter { 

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
                        
                        if (group1 != null && !group1.isSelected()) {
                          table.setSelection(group1);
                        }
                    }
                    
                    // カーソルが変更されていなければ処理しない
                    if (table.getCursor().getType() != Cursor.HAND_CURSOR) {
                        return;
                    }
                }
            } catch (Exception e) {
                setErrorMsgDlg(e, CSV_ERROR_DIALOG, CSV_ERROR_DIALOG);
            }
        }
    }
    // IV-V1-2-1 追加終了

}


/*
 * $Log: BkupEquipInfoCL.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */
