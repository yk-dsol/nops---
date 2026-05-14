package jp.co.ntt_f.ops.client.monitoring.monitoring.engmanageinfodisp.engmanageinfodisp;

// IV-V1-2-1 追加開始
import java.awt.Color;
import java.awt.Cursor;
import java.awt.Point;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
// IV-V1-2-1 追加終了
import java.util.ArrayList;
import java.util.List;

// IV-V1-2-1 追加行
import javax.swing.JButton;
import javax.swing.JLabel;
// IV-V1-2-1 追加開始
import javax.swing.JScrollPane;
import javax.swing.border.BevelBorder;
import javax.swing.border.LineBorder;
// IV-V1-2-1 追加終了

import jp.co.ntt_f.ops.client.base.control.ClientCommonInfo;
import jp.co.ntt_f.ops.client.base.gui.adapter.CloseButtonActionAdapter;
import jp.co.ntt_f.ops.client.base.gui.widgets.BasePanel;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseButton;
// IV-V1-2-1 変更行
// import jp.co.ntt_f.ops.client.base.gui.widgets.BaseCellStyle;
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.BaseCellStyle;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseLabel;
// IV-V1-2-1 追加行
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.BaseTableDataModel;
// IV-V1-2-1 変更開始
// import jp.co.ntt_f.ops.client.base.gui.widgets.BaseTable;
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.BaseTable;
// import jp.co.ntt_f.ops.client.base.gui.widgets.BaseTableCellInfo;
// import jp.co.ntt_f.ops.client.base.gui.widgets.BaseTableRow;
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.BaseTableRow;
// import jp.co.ntt_f.ops.client.base.gui.widgets.BaseTableRowGroup;
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.BaseTableRowGroup;
// IV-V1-2-1 変更終了
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseTextField;
// IV-V1-2-1 追加開始
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.IBaseTableRow;
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.IBaseTableRowGroup;
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.MyBevelBorder;
// IV-V1-2-1 追加終了
import jp.co.ntt_f.ops.client.base.util.ClientUtil;
import jp.co.ntt_f.ops.client.monitoring.base.AbstractMonitoringFrame;
// IV-V1-2-1 追加行
import jp.co.ntt_f.ops.client.common.constants.BaseColorConstants;
import jp.co.ntt_f.ops.client.common.constants.DialogConstants;
import jp.co.ntt_f.ops.client.common.constants.ScreenColorConstants;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseDialog;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseFocusTraversalPolicy;
import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
import jp.co.ntt_f.ops.base.util.log.FatalErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.base.util.misc.StringUtil;
import jp.co.ntt_f.ops.message.cs.monitoring.engmanageinfodisp.engmanageinfodisp.BillInfoBO;
import jp.co.ntt_f.ops.message.cs.monitoring.engmanageinfodisp.engmanageinfodisp.EngEquipInfoBO;
import jp.co.ntt_f.ops.message.cs.monitoring.engmanageinfodisp.engmanageinfodisp.EngManageInfoDispReqMsgBO;
import jp.co.ntt_f.ops.message.cs.monitoring.engmanageinfodisp.engmanageinfodisp.EngManageInfoDispRsltMsgBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.ntt_f.ops.common.constants.PaddingCharConstants;

//IV-V1-2-1 追加行
import jp.co.ntt_f.ops.client.base.util.GraphicsUtil;

//IV-V1-2-1 削除開始
// import com.klg.jclass.table.JCCellBorder;
// import com.klg.jclass.table.JCCellRange;
// import com.klg.jclass.table.JCTableEnum;
//IV-V1-2-1 削除終了
/**
 * <p>[概 要] 設備監視システム ＥＮＧ管理情報表示画面クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[履 歴] 2007/01/09 v2_2-15 変更
 *            2007/09/18 v3_1-99 変更</p>
 *            2026/03/16 IV-V1-2-1 変更。</p>
 * <p>[環 境] JDK 21.0.8, Raspberry 1.4.1</p>
 * <p>Copyright(c) 2005,2027 NTT Anode Energy Corporation. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 橋本 浩一
 * @author 2007/01/09 李 可 v2_2-15 変更
 * @author 2007/09/18 方 頴慧 v3_1-99 変更
 * @author 2026/03/16 閔 太盈 IV-V1-2-1 変更
 */
public class EngManageInfoDispCL extends AbstractMonitoringFrame {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: EngManageInfoDispCL.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * 機能IDにＥＮＧ管理情報表示の画面IDを設定します。
     */
    public static final String FUNCTION_ID = "A030100";

    /**
     * 機能名にＥＮＧ管理情報表示の画面名を設定します。
     */
    private static final String FUNCTION_NAME = "ＥＮＧ管理情報表示";

    /**
     * 接続時タイムアウトの場合に出力する異常ログのメッセージＩＤです。
     */
    private static final String SYSTEM_ERROR_DIALOG = "CZ00102";

    /**
     * システムエラーの場合に出力する異常ログのメッセージＩＤです。
     */
    private static final String SYSTEM_ERROR_LOG = "LZ00104";

    // IV-V1-2-1 変更開始
    /**
     * エンジン設備情報テーブルカラムヘッダのデータです。
     */
    // private static final String [][] TABLE_COLUMN_HEDAER_ENGINFO = {
    //         {"フロア",
    //             "設備・号器" + ClientUtil.LINE_SEPARATOR + "資産管理会社",
    //             "ＥＮＧ" + ClientUtil.LINE_SEPARATOR + "運転状態",
    //             "ＥＮＧ" + ClientUtil.LINE_SEPARATOR + "運転開始時間",
    //             //v3_1-99 変更行
                //"ＥＮＧ" + ClientUtil.LINE_SEPARATOR + "運転可能残時間"},
    //             "ＥＮＧ" + ClientUtil.LINE_SEPARATOR + "運転可能時間"},
    //         {"", "", "", "", ""}
    //         };
    private static final String [][] TABLE_COLUMN_HEDAER_ENGINFO = {
            {"フロア", "設備・号器", "ＥＮＧ", "ＥＮＧ", "ＥＮＧ"},
            {"", "資産管理会社", "運転状態", "運転開始時間", "運転可能時間"}
            };
    // IV-V1-2-1 変更終了
    
    // IV-V1-2-1 変更行
    /**
     * エンジン設備情報のテーブルカラムヘッダグループの列数です。
     */
    // private static final int TABLE_COLUMN_SIZE_ENGINFO = TABLE_COLUMN_HEDAER_ENGINFO[0].length;
    private static final int TABLE_COLUMN_SIZE_ENGINFO = TABLE_COLUMN_HEDAER_ENGINFO[0].length;

    // IV-V1-2-1 変更開始
    /**
     * 共有ビル情報のテーブルカラムヘッダのデータです。
     */
    // private static final String [][] TABLE_COLUMN_HEDAER_COMBILINFO = {
    //         {"ビル" + ClientUtil.LINE_SEPARATOR + "資産管理会社"},
    //         {""}
    //         };
    private static final String [][] TABLE_COLUMN_HEDAER_COMBILINFO = {
            {"ビル"},
            {"資産管理会社"}
            };
    // IV-V1-2-1 変更終了
    
    // IV-V1-2-1 追加開始
    /**
     * ヘッダテーブルの背景色です。
     */
    private Color headerColor = new Color(205, 205, 205);
    
    /**
     * テーブル行のサイズです。
     */
    private static final int TABLE_ROW_HEIGHT = 21;
    
    /**
     * エンジン設備情報カラムテーブルの列幅です。
     */
    private int[] tableEngInfoColumnWidth = {66, 247, 60, 102, 90};
    
    /**
     * エンジン設備情報テーブルの横幅サイズです。
     */
    private int tableEngInfoHorSize = 565;
    
    /**
     * ENG管理情報テーブルの列幅です。
     */
    private int[] tableComBilInfoHorColumnWidth = {400};

    /**
     * ENG管理情報テーブルの横幅サイズです。
     */
    private int tableComBilInfoHorSize = 400;
    
    /**
     * エンジン情報データテーブルです。
     */
    private BaseTable tableEngInfoData = null;
    
    /**
     *  共有ビル情報データテーブルクロールペインです。
     */
    private JScrollPane tableComBilInfoDataSPane;

    
    /**
     * 共有ビル情報データテーブルです。
     */
    private BaseTable tableComBilInfoData = null;
    
    /**
     * 共有ビル情報データテーブルのデータ数です。
     */
    private int tableComBilInfoDataCnt = 0;
    
    /**
     * 行列の境界値です。
     */
    private static final int ROW_COLUMN_ERROR = -999;
    // IV-V1-2-1 追加終了

    /**
     * 共有ビル情報のテーブルカラムヘッダグループの列数です。
     */
    // IV-V1-2-1 変更行
    // private static final int TABLE_COLUMN_SIZE_COMBILINFO = TABLE_COLUMN_HEDAER_COMBILINFO[0].length;
    private static final int TABLE_COLUMN_SIZE_COMBILINFO = TABLE_COLUMN_HEDAER_COMBILINFO[0].length;

    /**
     * デバッグログを出力するための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
                    .getMessageHandlingHelper(EngManageInfoDispCL.class);

    /**
     * メインパネルです。
     */
    private BasePanel panelMain = null;

    /**
     * ビルラベルです。
     */
    private BaseLabel labelBil = null;

    /**
     * ビルかなテキストボックスです。
     */
    private BaseTextField textFieldBilKana = null;

    /**
     * ビルテキストボックスです。
     */
    private BaseTextField textFieldBil = null;

    /**
     * 資産管理会社ラベルです。
     */
    private BaseLabel labelAsstManageCmpy = null;

    /**
     * ビルテキストボックスです。
     */
    private BaseTextField textFieldAsstManageCmpy = null;

    /**
     * エンジン情報ラベルです。
     */
    private BaseLabel labelEngInfo = null;

    /**
     * エンジン情報テーブルです。
     */
    private BaseTable tableEngInfo = null;

    /**
     * 共有ビル情報ラベルです。
     */
    private BaseLabel labelComBilInfo = null;

    /**
     * 共有ビル情報テーブルです。
     */
    private BaseTable tableComBilInfo = null;

    /**
     * 閉じるボタンです。
     */
    private BaseButton buttonClose = null;

    /**
     * メッセージ表示ダイアログです。
     */
    private BaseDialog dialog = null;

    /**
     * 結果電文取得情報結果です。
     */
    private EngManageInfoDispRsltMsgBO bkEinfoRslt;

    /**
     * ＥＮＧ管理情報要求電文項目です。
     */
    private List emInfoDispReqList = null;

    /**
     * ＥＮＧ管理情報表示画面受取パラメータです。
     */
    private IEngManageInfoDispCP engManageInfoDispReqCP = null;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     *
     */
    public EngManageInfoDispCL() {
        // 継承元コンストラクタ呼び出し
        super(true);
        // 初期化
        initialize();
    }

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
        //v2_2-15 変更行
        // 秒表示のために、サイズを変更する
        //this.setBounds(ClientUtil.getKeepRectangle(FUNCTION_ID, 603, 605));
        // IV-V1-2-1 変更行
        // this.setBounds(ClientUtil.getKeepRectangle(FUNCTION_ID, 619, 605));
        this.setBounds(ClientUtil.getKeepRectangle(FUNCTION_ID, 619 + GraphicsUtil.WINDOW_MARGIN_LEFT + GraphicsUtil.WINDOW_MARGIN_RIGHT, 605 + GraphicsUtil.WINDOW_MARGIN_TOP + GraphicsUtil.WINDOW_MARGIN_BOTTOM));
        // コンテントペインを設定
        this.setContentPane(getPanelMain());
        // フォーカスオーダの設定
        this.setFocusOrder();
    }

    /**
     * <p>[概 要] フォーカスオーダを設定します。</p>
     * <p>[詳 細] フォーカストラヴァーサルポリシーにてタブ移動を制御します。</p>
     * <p>[備 考] タブ移動順を決定します。</p>
     */
    private void setFocusOrder() {
        // フォーカストラヴァーサルポリシー生成
        BaseFocusTraversalPolicy order = new BaseFocusTraversalPolicy();
        order.addOrderComponent(buttonClose);  // 閉じるボタン
        super.setFocusTraversalPolicy(order);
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
     * <p>[詳 細] ＥＮＧ管理情報画面のリソースを開放します。</p>
     * <p>[備 考] disposeメソッドでリソースを開放します。</p>
     */
    public void closeActionPerformed() {
        // ＥＮＧ管理情報画面のリソースを開放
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
            // ラベルクラス
            labelComBilInfo = new BaseLabel();
            labelEngInfo = new BaseLabel();
            labelAsstManageCmpy = new BaseLabel();
            labelBil = new BaseLabel();

            // パネルクラス メイン
            panelMain = new BasePanel();
            panelMain.setLayout(null);

            // ラベルクラスパラメータセット
            labelBil.setLocation(10, 30);
            labelBil.setSize(50, 20);
            labelBil.setText("ビル名：");
            labelAsstManageCmpy.setLocation(240, 30);
            labelAsstManageCmpy.setSize(85, 20);
            labelAsstManageCmpy.setText("資産管理会社：");
            labelEngInfo.setLocation(10, 55);
            labelEngInfo.setSize(120, 20);
            labelEngInfo.setText("エンジン設備情報");
            labelComBilInfo.setLocation(10, 300);
            labelComBilInfo.setSize(100, 20);
            labelComBilInfo.setText("共有ビル情報");

            // パネルクラス メインに追加
            panelMain.add(labelBil, null);
            panelMain.add(getTextFieldBilKana(), null);
            panelMain.add(getTextFieldBil(), null);
            panelMain.add(labelAsstManageCmpy, null);
            panelMain.add(getTextFieldAsstManageCmpy(), null);
            panelMain.add(labelEngInfo, null);
            panelMain.add(getTableEngInfoDefault(), null);
            panelMain.add(labelComBilInfo, null);
            panelMain.add(getTableComBilInfoDefault(), null);
            panelMain.add(getButtonClose(), null);
        }
        return panelMain;
    }

    /**
     * <p>[概 要] ビルかなテキストボックスを返します。</p>
     * <p>[詳 細] データがセットされていないテキストボックスを返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビルかなテキストボックス
     */
    private BaseTextField getTextFieldBilKana() {
        if (textFieldBilKana == null) {
            textFieldBilKana = new BaseTextField();
            textFieldBilKana.setLocation(60, 5);
            textFieldBilKana.setSize(460, 20);
            textFieldBilKana.setLimitLen(60, false);
            textFieldBilKana.setText("");
            textFieldBilKana.setEditable(false);
        }
        return textFieldBilKana;
    }

    /**
     * <p>[概 要] ビルテキストボックスを返します。</p>
     * <p>[詳 細] データがセットされていないテキストボックスを返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビルテキストボックス
     */
    private BaseTextField getTextFieldBil() {
        if (textFieldBil == null) {
            textFieldBil = new BaseTextField();
            textFieldBil.setLocation(60, 30);
            textFieldBil.setSize(170, 20);
            textFieldBil.setLimitLen(26, false);
            textFieldBil.setText("");
            textFieldBil.setEditable(false);
        }
        return textFieldBil;
    }

    /**
     * <p>[概 要] 資産管理会社テキストボックスを返します。</p>
     * <p>[詳 細] データがセットされていないテキストボックスを返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 資産管理会社テキストボックス
     */
    private BaseTextField getTextFieldAsstManageCmpy() {
        if (textFieldAsstManageCmpy == null) {
            textFieldAsstManageCmpy = new BaseTextField();
            textFieldAsstManageCmpy.setLocation(325, 30);
            textFieldAsstManageCmpy.setSize(195, 20);
            textFieldAsstManageCmpy.setLimitLen(40, false);
            textFieldAsstManageCmpy.setText("");
            textFieldAsstManageCmpy.setEditable(false);
        }
        return textFieldAsstManageCmpy;
    }

    /**
     * <p>[概 要] ビルかなテキストボックスを返します。</p>
     * <p>[詳 細] ビルかながセットされたテキストボックスを返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param setData ビルかな
     * @return ビルかなテキストボックス
     */
    private BaseTextField getTextFieldBilKanaDbtoScr(String setData) {
        if (textFieldBilKana == null) {
            textFieldBilKana = new BaseTextField();
            textFieldBilKana.setLocation(60, 5);
            textFieldBilKana.setSize(460, 20);
            textFieldBilKana.setLimitLen(60, false);
            textFieldBilKana.setEditable(false);
        }
        textFieldBilKana.setText(setData);
        return textFieldBilKana;
    }

    /**
     * <p>[概 要] ビルテキストボックスを返します。</p>
     * <p>[詳 細] ビルがセットされたテキストボックスを返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param setData ビル
     * @return ビルテキストボックス
     */
    private BaseTextField getTextFieldBilDbtoScr(String setData) {
        if (textFieldBil == null) {
            textFieldBil = new BaseTextField();
            textFieldBil.setLocation(60, 30);
            textFieldBil.setSize(170, 20);
            textFieldBil.setLimitLen(26, false);
            textFieldBil.setEditable(false);
        }
        textFieldBil.setText(setData);
        return textFieldBil;
    }

    /**
     * <p>[概 要] 資産管理会社テキストボックスを返します。</p>
     * <p>[詳 細] 資産管理会社がセットされたテキストボックスを返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param setData 資産管理会社
     * @return 資産管理会社テキストボックス
     */
    private BaseTextField getTextFieldAsstManageCmpyDbtoScr(String setData) {
        if (textFieldAsstManageCmpy == null) {
            textFieldAsstManageCmpy = new BaseTextField();
            textFieldAsstManageCmpy.setLocation(325, 30);
            textFieldAsstManageCmpy.setSize(195, 20);
            textFieldAsstManageCmpy.setLimitLen(40, false);
            textFieldAsstManageCmpy.setEditable(false);
        }
        textFieldAsstManageCmpy.setText(setData);
        return textFieldAsstManageCmpy;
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
            buttonClose.setLocation(477, 542);
            buttonClose.setSize(110, 25);
            buttonClose.setText("閉じる");
            buttonClose.addActionListener(new CloseButtonActionAdapter(this));
       }
        return buttonClose;
    }

    /**
     * <p>[概 要] エンジン設備情報テーブルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return エンジン設備情報テーブル
     */
    private BaseTable getTableEngInfoDefault() {
        if (tableEngInfo == null) {
            // IV-V1-2-1 削除行
            // tableEngInfo = new BaseTable();
          
            // IV-V1-2-1 追加開始
            BaseTableDataModel model = new BaseTableDataModel();
            tableEngInfo =  new BaseTable(model, tableEngInfoColumnWidth);
            // IV-V1-2-1 追加終了   
            tableEngInfo.setLocation(10, 73);
            
            //v2_2-15 変更行
            //tableEngInfo.setSize(580, 220);
            // IV-V1-2-1 変更行
            // tableEngInfo.setSize(596, 220);
            tableEngInfo.setSize(tableEngInfoHorSize, TABLE_ROW_HEIGHT * 2);
            
            tableEngInfo.setAutoscrolls(false);
            // IV-V1-2-1 削除行
            // テーブルセルエリアに
            // tableEngInfo.getCellAreaHandler().setTableCellInfo(new BaseTableCellInfo());

            //カラムヘッダ行グループの生成
            BaseTableRowGroup columnHeader = new BaseTableRowGroup(TABLE_COLUMN_SIZE_ENGINFO);
            // IV-V1-2-1 削除行
            // テーブルの行の高さを22ピクセルで設定
            // tableEngInfo.setPixelHeight(JCTableEnum.ALL, 22);

            // テーブルヘッダー作成
            for (int grouploop = 0; grouploop < TABLE_COLUMN_HEDAER_ENGINFO.length; grouploop++) {
                //カラムヘッダ行の生成
                BaseTableRow colRow = new BaseTableRow(TABLE_COLUMN_SIZE_ENGINFO);

                for (int rowloop = 0; rowloop < TABLE_COLUMN_SIZE_ENGINFO; rowloop++) {
                    //カラムヘッダセルの値を設定
                    colRow.setValueAt(TABLE_COLUMN_HEDAER_ENGINFO[grouploop][rowloop], rowloop);
                    //カラムヘッダ行のセルスタイルの設定
                    BaseCellStyle cellStyle = new BaseCellStyle();
                    cellStyle.setEditable(false);
                    // IV-V1-2-1 削除行
                    // cellStyle.setCellBorder(new JCCellBorder(JCTableEnum.BORDER_OUT));
                    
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
                    cellStyle.setHorizontalAlignment(JLabel.CENTER);
                    cellStyle.setVerticalAlignment(JLabel.CENTER);
                    colRow.setCellStyleAt(cellStyle, rowloop);
                }
                //カラムヘッダ行グループに追加する
                columnHeader.addTableRow(colRow);
            }
            //列幅
            //v2_2-15 変更行
            // 秒表示のために、幅のサイズを変更する
            //int[] columnWidth = {66, 247, 60, 86, 90};
            // IV-V1-2-1 削除行
            // int[] columnWidth = {66, 247, 60, 102, 90};
            
            // IV-V1-2-1 削除行
            //テーブルへヘッダ行の設定
            // tableEngInfo.setColumnHeader(columnHeader, columnWidth);

            // IV-V1-2-1 削除開始
            //カラムヘッダのスパン(マージ)を設定。
            // tableEngInfo.addSpannedRange(new JCCellRange(0, 0, 1, 0));
            // tableEngInfo.addSpannedRange(new JCCellRange(0, 1, 1, 1));
            // tableEngInfo.addSpannedRange(new JCCellRange(0, 2, 1, 2));
            // tableEngInfo.addSpannedRange(new JCCellRange(0, 3, 1, 3));
            // tableEngInfo.addSpannedRange(new JCCellRange(0, 4, 1, 4));
            // IV-V1-2-1 削除開始
            
            // IV-V1-2-1 追加行
            tableEngInfo.setColumnHeader(columnHeader);
        }
        
        //テーブルリペイント
        // IV-V1-2-1 削除行
        // tableEngInfo.repaint();

        return tableEngInfo;
    }

    /**
     * <p>[概 要] エンジン設備情報テーブルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return エンジン設備情報テーブル
     */
    private BaseTable getTableEngInfo() {
        // IV-V1-2-1 変更行
        // if (tableEngInfo == null) {
        if (tableEngInfoData == null) {
            
            // IV-V1-2-1 削除行
            // tableEngInfo = new BaseTable();
          
            // IV-V1-2-1 追加開始
            BaseTableDataModel model = new BaseTableDataModel();
            tableEngInfoData =  new BaseTable(model, tableEngInfoColumnWidth);
            // IV-V1-2-1 追加終了  
          
            // IV-V1-2-1 変更行
            // tableEngInfo.setLocation(10, 73);
            tableEngInfoData.setLocation(10, 53 + 20 + (TABLE_ROW_HEIGHT * 2));
            // IV-V1-2-1 変更行
            // tableEngInfo.setSize(580, 220);
            tableEngInfoData.setSize(tableEngInfoHorSize, TABLE_ROW_HEIGHT * 3);
            
            // IV-V1-2-1 削除行         
            // テーブルセルエリアに
            // tableEngInfo.getCellAreaHandler().setTableCellInfo(new BaseTableCellInfo());

            //カラムヘッダ行グループの生成
            BaseTableRowGroup columnHeader = new BaseTableRowGroup(TABLE_COLUMN_SIZE_ENGINFO);
            // IV-V1-2-1 削除行         
            // テーブルの行の高さを22ピクセルで設定
            // tableEngInfo.setPixelHeight(JCTableEnum.ALL, 22);

            // テーブルヘッダー作成
            for (int grouploop = 0; grouploop < TABLE_COLUMN_HEDAER_ENGINFO.length; grouploop++) {
                //カラムヘッダ行の生成
                BaseTableRow colRow = new BaseTableRow(TABLE_COLUMN_SIZE_ENGINFO);

                for (int rowloop = 0; rowloop < TABLE_COLUMN_SIZE_ENGINFO; rowloop++) {
                    //カラムヘッダセルの値を設定
                    colRow.setValueAt(TABLE_COLUMN_HEDAER_ENGINFO[grouploop][rowloop], rowloop);
                    
                    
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
            //列幅
            //v2_2-15 変更行
            // 秒表示のために、幅のサイズを変更する
            // IV-V1-2-1 削除開始
            //int[] columnWidth = {66, 247, 60, 86, 90};
            // int[] columnWidth = {66, 247, 60, 102, 90};          
            //テーブルへヘッダ行の設定
            // tableEngInfo.setColumnHeader(columnHeader, columnWidth);

            
            //カラムヘッダのスパン(マージ)を設定。
            // tableEngInfo.addSpannedRange(new JCCellRange(0, 0, 1, 0));
            // tableEngInfo.addSpannedRange(new JCCellRange(0, 1, 1, 1));
            // tableEngInfo.addSpannedRange(new JCCellRange(0, 2, 1, 2));
            // tableEngInfo.addSpannedRange(new JCCellRange(0, 3, 1, 3));
            // tableEngInfo.addSpannedRange(new JCCellRange(0, 4, 1, 4));
            // IV-V1-2-1 削除終了         
        }

        //詳細行を設定する
        // メッセージデータオブジェクトから値を取り出す。
        ArrayList ayyarEngList = setDataEngList();
        int ikSetRsltArray = ayyarEngList.size(); // 件数
        
        for (int detailloop = 0; detailloop < ikSetRsltArray; detailloop += 3) {
            // IV-V1-2-1 変更行
            // tableEngInfo.addTableRowGroup(makeGroupENG(detailloop, ayyarEngList));
            tableEngInfoData.addTableRowGroup(makeGroupENG(detailloop, ayyarEngList));
        }

        //テーブルリペイント
        // IV-V1-2-1 削除行        
        // tableEngInfo.repaint();
        
        // IV-V1-2-1 追加行
        tableEngInfoData.addMouseListener(new EngManageInfoMouseAdapter());
        
        // IV-V1-2-1 変更行
        // return tableEngInfo;
        return tableEngInfoData;
    }

    /**
     * <p>[概 要] エンジン設備情報の行グループを作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param grouploop カラム行
     * @param ayyarEngList カラム行作成データ
     * @return テーブル行グループ
     */
    private BaseTableRowGroup makeGroupENG(int grouploop, ArrayList ayyarEngList) {

        // 行グループの単位を設定
        BaseTableRowGroup detailRowGroup = null;

        // メイン行
        ArrayList newRowList = (ArrayList) ayyarEngList.get(grouploop);
        ArrayList newRowList1 = (ArrayList) ayyarEngList.get(grouploop + 1);
        ArrayList newRowList2 = (ArrayList) ayyarEngList.get(grouploop + 2);

        int rowLength = TABLE_COLUMN_SIZE_ENGINFO;

        // グループ詳細行生成
        detailRowGroup = new BaseTableRowGroup(TABLE_COLUMN_SIZE_ENGINFO, rowLength, 0);
        BaseTableRow detailRow = new BaseTableRow(TABLE_COLUMN_SIZE_ENGINFO);
        BaseTableRow detailRow1 = new BaseTableRow(TABLE_COLUMN_SIZE_ENGINFO);
        BaseTableRow detailRow2 = new BaseTableRow(TABLE_COLUMN_SIZE_ENGINFO);
        
        // IV-V1-2-1 追加開始
        detailRow.setHeight(TABLE_ROW_HEIGHT);
        detailRow1.setHeight(TABLE_ROW_HEIGHT);
        detailRow2.setHeight(TABLE_ROW_HEIGHT);
        // IV-V1-2-1 追加終了

        // 行ループ
        if (newRowList == null) {
            return detailRowGroup;
        }
        for (int rowloop = 0; rowloop < newRowList.size(); rowloop++) {

            // 1段目データ格納
            detailRow.setValueAt(newRowList.get(rowloop), rowloop);

            // セルスタイル格納
            detailRow.setCellStyleAt(setCellStyleENG(0, rowloop),
                    rowloop);

            // 2段目データ格納
            detailRow1.setValueAt(newRowList1.get(rowloop), rowloop);
            // セルスタイル格納
            detailRow1.setCellStyleAt(setCellStyleENG(1, rowloop), rowloop);

            // 3段目データ格納
            detailRow2.setValueAt(newRowList2.get(rowloop), rowloop);
            // セルスタイル格納
            detailRow2.setCellStyleAt(setCellStyleENG(2, rowloop), rowloop);

        }
        //テーブルに行グループを設定
        detailRowGroup.addTableRow(detailRow);
        detailRowGroup.addTableRow(detailRow1);
        detailRowGroup.addTableRow(detailRow2);

        return detailRowGroup;
    }

    /**
     * <p>[概 要] エンジン設備情報テーブルのセルスタイルを返します。</p>
     * <p>[詳 細] 一セル内の制御を行います。</p>
     * <p>[備 考] 特にありません。</p>
     * @param row 行番号
     * @param col  列番号
     * @return セルスタイル
     */
    private BaseCellStyle setCellStyleENG(int row, int col) {
        BaseCellStyle cellStyle = new BaseCellStyle(); //セルスタイルの生成
        // IV-V1-2-1 削除開始
        // セルボーダーサイド
        // int cellBorderSide = 0;
        // if (row == 0) {
            // 1行目は上側にセルボーダー有り。下側はなし。
            // cellBorderSide = JCTableEnum.BORDERSIDE_TOP;

        // } else if (row == 2) {
            // 最終行のときは下側にセルボーダーを設定。
            // cellBorderSide = JCTableEnum.BORDERSIDE_BOTTOM;
        // } else {
            // 以外は上下のセルボーダー無し
            // cellBorderSide = 0;
        // }
        // IV-V1-2-1 削除終了
        
        // IV-V1-2-1 追加開始
        switch (row) {
            case 0: 
                cellStyle.setBorder(new MyBevelBorder(BevelBorder.LOWERED, true, true, false, true));
                
                break;
            
            case 1: 
                cellStyle.setBorder(new MyBevelBorder(BevelBorder.LOWERED, false, true, false, true));
                
                break;
            
            case 2: 
                cellStyle.setBorder(new MyBevelBorder(BevelBorder.LOWERED, false, true, true, true));
              
                break;
          
         }
        cellStyle.setBackground(BaseColorConstants.BACK_TABLE_CELL);
        // IV-V1-2-1 追加終了
        
        // IV-V1-2-1 削除開始
        // 左右のセルボーダー有り。
        // cellBorderSide = cellBorderSide | JCTableEnum.BORDERSIDE_LEFT
        //         | JCTableEnum.BORDERSIDE_RIGHT;
        // セルボーダーサイドを設定
        // cellStyle.setCellBorderSides(cellBorderSide);
        // IV-V1-2-1 削除終了
        // セルの編集不可に設定
        cellStyle.setEditable(false);
        switch (col) {
            case 0: //フロア
                // 水平位置設定(中央)
                cellStyle.setHorizontalAlignment(JLabel.LEFT);
                // 垂直位置設定(中央)
                cellStyle.setVerticalAlignment(JLabel.CENTER);
                // セル文字色設定
                cellStyle.setForeground(ScreenColorConstants.CHAR_BASE);

                break;
            case 1: //設備・号器 資産管理会社
                // 水平位置設定(中央)
                cellStyle.setHorizontalAlignment(JLabel.LEFT);
                // 垂直位置設定(中央)
                cellStyle.setVerticalAlignment(JLabel.CENTER);
                // セル文字色設定
                cellStyle.setForeground(ScreenColorConstants.CHAR_BASE);

                break;
            case 2: //ＥＮＧ運転状態
                // 水平位置設定(中央)
                cellStyle.setHorizontalAlignment(JLabel.CENTER);
                // 垂直位置設定(中央)
                cellStyle.setVerticalAlignment(JLabel.CENTER);
                // セル文字色設定
                cellStyle.setForeground(ScreenColorConstants.CHAR_BASE);

                break;
            case 3: //ＥＮＧ運転可能時間
                // 水平位置設定(中央)
                cellStyle.setHorizontalAlignment(JLabel.RIGHT);
                // 垂直位置設定(中央)
                cellStyle.setVerticalAlignment(JLabel.CENTER);
                // セル文字色設定
                cellStyle.setForeground(ScreenColorConstants.CHAR_BASE);

                break;
            case 4: //ＥＮＧ運転可能残時間
                // 水平位置設定(中央)
                cellStyle.setHorizontalAlignment(JLabel.RIGHT);
                // 垂直位置設定(中央)
                cellStyle.setVerticalAlignment(JLabel.CENTER);
                // セル文字色設定
                cellStyle.setForeground(ScreenColorConstants.CHAR_BASE);

                break;
            default:
                break;
        }
        return cellStyle;
    }

    /**
     * <p>[概 要] 共有ビル情報テーブルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 共有ビル情報テーブル
     */
    private BaseTable getTableComBilInfoDefault() {
        if (tableComBilInfo == null) {
            // IV-V1-2-1 削除行
            // tableComBilInfo = new BaseTable();
          
            // IV-V1-2-1 追加開始
            BaseTableDataModel model = new BaseTableDataModel();
            tableComBilInfo =  new BaseTable(model, tableComBilInfoHorColumnWidth);
            // IV-V1-2-1 追加終了
          
            tableComBilInfo.setLocation(10, 318);
            // IV-V1-2-1 変更行
            // tableComBilInfo.setSize(417, 220);
            tableComBilInfo.setSize(tableComBilInfoHorSize, TABLE_ROW_HEIGHT * 2);
            
            // IV-V1-2-1 削除行
            // テーブルセルエリアに
            // tableComBilInfo.getCellAreaHandler().setTableCellInfo(new BaseTableCellInfo());

            //サイズ変更不可カラム数
            //tableComBilInfo.setFrozenColumns(1);
            //カラムヘッダ行グループの生成
            BaseTableRowGroup columnHeader = new BaseTableRowGroup(TABLE_COLUMN_SIZE_COMBILINFO);
            // IV-V1-2-1 削除行
            // テーブルの行の高さを22ピクセルで設定
            // tableComBilInfo.setPixelHeight(JCTableEnum.ALL, 22);

            // テーブルヘッダー作成
            for (int grouploop = 0; grouploop < TABLE_COLUMN_HEDAER_COMBILINFO.length; grouploop++) {
                //カラムヘッダ行の生成
                BaseTableRow colRow = new BaseTableRow(TABLE_COLUMN_SIZE_COMBILINFO);

                for (int rowloop = 0; rowloop < TABLE_COLUMN_SIZE_COMBILINFO; rowloop++) {
                    //カラムヘッダセルの値を設定
                    colRow.setValueAt(TABLE_COLUMN_HEDAER_COMBILINFO[grouploop][rowloop], rowloop);
                    //カラムヘッダ行のセルスタイルの設定
                    BaseCellStyle cellStyle = new BaseCellStyle();
                    
                    // IV-V1-2-1 追加行
                    // 行の高さを設定
                    colRow.setHeight(TABLE_ROW_HEIGHT);
                    
                    cellStyle.setEditable(false);
                    // IV-V1-2-1 削除行
                    // cellStyle.setCellBorder(new JCCellBorder(JCTableEnum.BORDER_OUT));
                    // IV-V1-2-1 追加開始
                    if (grouploop == 0) {
                        cellStyle.setBorder(new MyBevelBorder(BevelBorder.RAISED, true, true,
                              false, true));
                    } else {
                        cellStyle.setBorder(new MyBevelBorder(BevelBorder.RAISED, false, true,
                              true, true));
                    }
                    cellStyle.setBackground(headerColor);
                    // IV-V1-2-1 追加終了
                    cellStyle.setHorizontalAlignment(JLabel.CENTER);
                    cellStyle.setVerticalAlignment(JLabel.CENTER);
                    colRow.setCellStyleAt(cellStyle, rowloop);
                }
                //カラムヘッダ行グループに追加する
                columnHeader.addTableRow(colRow);
            }
            //列幅
            // IV-V1-2-1 削除開始
            // int[] columnWidth = {400};
            //テーブルへヘッダ行の設定
            // tableComBilInfo.setColumnHeader(columnHeader, columnWidth);

            //カラムヘッダのスパン(マージ)を設定。
            // tableComBilInfo.addSpannedRange(new JCCellRange(0, 0, 1, 0));
            // IV-V1-2-1 削除終了
            
            // IV-V1-2-1 追加行
            tableComBilInfo.setColumnHeader(columnHeader);
        }
        // IV-V1-2-1 削除行
        //テーブルリペイント
        // tableComBilInfo.repaint();

        return tableComBilInfo;
    }

    /**
     * <p>[概 要] 共有ビル情報テーブルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 共有ビル情報テーブル
     */
    private BaseTable getTableComBilInfo() {
       
        // IV-V1-2-1 追加開始
        BaseTable baseTable;
        BaseTableDataModel model = new BaseTableDataModel();
        baseTable = new BaseTable(model, tableComBilInfoHorColumnWidth);
        // IV-V1-2-1 追加終了
        
        // IV-V1-2-1 変更行
        // if (tableComBilInfo == null) {
        if (tableComBilInfoData == null) {
            // IV-V1-2-1 削除行
            // tableComBilInfo = new BaseTable();
            
            // IV-V1-2-1 変更行
            // tableComBilInfo.setLocation(10, 318);
            baseTable.setLocation(10, 318 + (TABLE_ROW_HEIGHT * 2));
            
            // IV-V1-2-1 変更行
            // tableComBilInfo.setSize(417, 220);
            baseTable.setSize(tableComBilInfoHorSize, 170);
            
            // IV-V1-2-1 削除行
            // テーブルセルエリアに
            // tableComBilInfo.getCellAreaHandler().setTableCellInfo(new BaseTableCellInfo());

            //カラムヘッダ行グループの生成
            BaseTableRowGroup columnHeader = new BaseTableRowGroup(TABLE_COLUMN_SIZE_COMBILINFO);
            // IV-V1-2-1 削除行
            // テーブルの行の高さを22ピクセルで設定
            // tableComBilInfo.setPixelHeight(JCTableEnum.ALL, 22);

            // テーブルヘッダー作成
            for (int grouploop = 0; grouploop < TABLE_COLUMN_HEDAER_COMBILINFO.length; grouploop++) {
                //カラムヘッダ行の生成
                BaseTableRow colRow = new BaseTableRow(TABLE_COLUMN_SIZE_COMBILINFO);

                for (int rowloop = 0; rowloop < TABLE_COLUMN_SIZE_COMBILINFO; rowloop++) {
                    //カラムヘッダセルの値を設定
                    colRow.setValueAt(TABLE_COLUMN_HEDAER_COMBILINFO[grouploop][rowloop], rowloop);
                    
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
            //列幅
            // IV-V1-2-1 削除開始
            // int[] columnWidth = {400};
            //テーブルへヘッダ行の設定
            // tableComBilInfo.setColumnHeader(columnHeader, columnWidth);

            //カラムヘッダのスパン(マージ)を設定。
            // tableComBilInfo.addSpannedRange(new JCCellRange(0, 0, 1, 0));
            // IV-V1-2-1 削除終了
        }

        //詳細行を設定する
        // メッセージデータオブジェクトから値を取り出す。
        ArrayList arrayBill = setDataBillList();
        int ikSetRsltArray = arrayBill.size(); // 件数
        
        // IV-V1-2-1 追加行
        tableComBilInfoDataCnt = ikSetRsltArray;
        
        for (int detailloop = 0; detailloop < ikSetRsltArray; detailloop += 3) {
            // IV-V1-2-1 変更行  
            // tableComBilInfo.addTableRowGroup(makeGroupComBil(detailloop, arrayBill));
            baseTable.addTableRowGroup(makeGroupComBil(detailloop, arrayBill));
        }

        //テーブルリペイント
        // IV-V1-2-1 削除行
        // tableComBilInfo.repaint();
         
        // IV-V1-2-1 変更行
        // return tableComBilInfo;
        return baseTable;
    }

    /**
     * <p>[概 要] 共有ビル情報の行グループを作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param grouploop カラム行
     * @param arrayBill カラム行作成データ
     * @return テーブル行グループ
     */
    private BaseTableRowGroup makeGroupComBil(int grouploop, ArrayList arrayBill) {

        // 行グループの単位を設定
        BaseTableRowGroup detailRowGroupComBil = null;

        // メイン行
        String newRowList = (String) arrayBill.get(grouploop);
        String newRowList1 = (String) arrayBill.get(grouploop + 1);
        String newRowList2 = (String) arrayBill.get(grouploop + 2);


        // グループ詳細行生成
        detailRowGroupComBil = new BaseTableRowGroup(TABLE_COLUMN_SIZE_COMBILINFO);
        BaseTableRow detailRow = new BaseTableRow(TABLE_COLUMN_SIZE_COMBILINFO);
        BaseTableRow detailRow1 = new BaseTableRow(TABLE_COLUMN_SIZE_COMBILINFO);
        BaseTableRow detailRow2 = new BaseTableRow(TABLE_COLUMN_SIZE_COMBILINFO);
        
        // IV-V1-2-1 追加開始
        detailRow.setHeight(TABLE_ROW_HEIGHT);
        detailRow1.setHeight(TABLE_ROW_HEIGHT);
        detailRow2.setHeight(TABLE_ROW_HEIGHT);
        // IV-V1-2-1 追加終了

        // 1段目データ格納
        detailRow.setValueAt(newRowList, 0);
        // セルスタイル格納
        detailRow.setCellStyleAt(setCellStyleComBil(0), 0);

        // 2段目データ格納
        detailRow1.setValueAt(newRowList1, 0);
        // セルスタイル格納
        detailRow1.setCellStyleAt(setCellStyleComBil(1), 0);

        // 3段目データ格納
        detailRow2.setValueAt(newRowList2, 0);
        // セルスタイル格納
        detailRow2.setCellStyleAt(setCellStyleComBil(2), 0);
        detailRowGroupComBil.addTableRow(detailRow);
        detailRowGroupComBil.addTableRow(detailRow1);
        detailRowGroupComBil.addTableRow(detailRow2);

        //テーブルに行グループを設定
        return detailRowGroupComBil;
    }

    /**
     * <p>[概 要] 共有ビル情報テーブルのセルスタイルを返します。</p>
     * <p>[詳 細] 一セル内の制御を行います。</p>
     * <p>[備 考] 特にありません。</p>
     * @param row 行番号
     * @return セルスタイル
     */
    private BaseCellStyle setCellStyleComBil(int row) {
        BaseCellStyle cellStyle = new BaseCellStyle(); //セルスタイルの生成
        // IV-V1-2-1 削除開始
        // セルボーダーサイド
        // int cellBorderSide = 0;
        // if (row == 0) {
            // 1行目は上側にセルボーダー有り。下側はなし。
        //     cellBorderSide = JCTableEnum.BORDERSIDE_TOP;
        // } else if (row == 2) {
            // 最終行のときは下側にセルボーダーを設定。
        //     cellBorderSide = JCTableEnum.BORDERSIDE_BOTTOM;
        // } else {
            // 以外は上下のセルボーダー無し
        //     cellBorderSide = 0;
        // }
        // 左右のセルボーダー有り。
        // cellBorderSide = cellBorderSide | JCTableEnum.BORDERSIDE_LEFT
        //         | JCTableEnum.BORDERSIDE_RIGHT;
        // セルボーダーサイドを設定
        // cellStyle.setCellBorderSides(cellBorderSide);
        // IV-V1-2-1 削除終了
        
        // IV-V1-2-1 追加開始
        switch (row) {
            case 0: 
                cellStyle.setBorder(new MyBevelBorder(BevelBorder.LOWERED, true, true, false, true));
                
                break;
            
            case 1: 
                cellStyle.setBorder(new MyBevelBorder(BevelBorder.LOWERED, false, true, false, true));
                
                break;
            
            case 2: 
                cellStyle.setBorder(new MyBevelBorder(BevelBorder.LOWERED, false, true, true, true));
              
                break;
          
         }
        cellStyle.setBackground(BaseColorConstants.BACK_TABLE_CELL);
        // IV-V1-2-1 追加終了
        
        // セルの編集不可に設定
        cellStyle.setEditable(false);
        //設備 資産管理会社
        // 水平位置設定(中央)
        cellStyle.setHorizontalAlignment(JLabel.LEFT);
        // 垂直位置設定(中央)
        cellStyle.setVerticalAlignment(JLabel.CENTER);
        // セル文字色設定
        cellStyle.setForeground(ScreenColorConstants.CHAR_BASE);
        // 上下のセルボーダーサイドの設定。
        return cellStyle;
    }

    /**
     * <p>[概 要] 親画面から遷移パラメータ受け取ります。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBeInfoCP 遷移パラメータ情報
     */
    public void receiveParentParameter(IEngManageInfoDispCP newBeInfoCP) {
        // ＥＮＧ管理情報要求電文項目
        emInfoDispReqList = new ArrayList();
        try {
            // 画面間パラメータ受け取り
            this.engManageInfoDispReqCP = newBeInfoCP;
            if (engManageInfoDispReqCP == null) {
                setErrorMsgDlg(new Exception());
                return;
            }
            // 東西ＯＰＣ識別ＣＤを配列に追加
            emInfoDispReqList.add(new Integer(engManageInfoDispReqCP.getA030100eandwOpcDistingCd()));
            // ビルＩＤを配列に追加
            emInfoDispReqList.add(engManageInfoDispReqCP.getA030100bilId());
            if (MHH.isDebug()) {
                MHH.debug("initialize 初期処理 コンストラクタで受け取った変数の確認：" + engManageInfoDispReqCP.toString());
            }
        } catch (Exception e) {
            setErrorMsgDlg(e);
        }
    }

    /**
     * <p>[概 要] 画面の初期要求処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public void displayEngManageInfoDisp() {
        // ＥＮＧ管理情報表示取得処理を非同期で行うスレッド呼出
        EngManageInfoDispEventThread thrd = new EngManageInfoDispEventThread(this,
                EngManageInfoDispReqMsgBO.ENG_MANAGE_INFODISP_MESSAGE_ID,
                emInfoDispReqList);
        thrd.start();
    }

    /**
     * <p>[概 要] エラーダイアログを出します。</p>
     * <p>[詳 細] Exceptionを受け取りエラーダイアログを出します。</p>
     * <p>[備 考] タイトルにエラーが起きた時間を出します。</p>
     * @param e Exception（エラー）
     */
    private void setErrorMsgDlg(Exception e) {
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
     * <p>[概 要] 結果電文取得情報のテキストフィールド表示処理です。</p>
     * <p>[詳 細] eventIdが1のときのみ正常結果の出力が行われます。</p>
     * <p>[備 考] スレッドから呼ばれます。</p>
     */
    private void createDataInSrc() {
        // ビル情報をテキストフィールドに設定
        BillInfoBO billInfoBO = bkEinfoRslt.getBillInfoBO();
        if (billInfoBO != null) {
            textFieldBilKana = getTextFieldBilKanaDbtoScr(billInfoBO.getBillNmKana());
            String bliiRankCd = StringUtil.ltrim(billInfoBO.getSBlRankCd());
            StringBuffer sbBill = new StringBuffer(bliiRankCd);
            sbBill.append(billInfoBO.getBillNm());
            textFieldBil = getTextFieldBilDbtoScr(sbBill.toString());
            textFieldAsstManageCmpy = getTextFieldAsstManageCmpyDbtoScr(billInfoBO.getSisnKaiCdBill());

            // タイトルの再設定
            StringBuffer sbTitle = new StringBuffer();
            sbTitle.append(FUNCTION_NAME)
                   .append(PaddingCharConstants.DOUBLE_PADDING_CHAR)
                   .append(billInfoBO.getBillNm());
            this.setTitle(sbTitle.toString());

        }
    }

    /**
     * <p>[概 要] 結果電文取得情報の表示処理です。</p>
     * <p>[詳 細] 正常結果の出力が行われます。</p>
     * <p>[備 考] スレッドから呼ばれます。</p>
     * @param rslt 結果電文
     * @exception Exception 例外
     */
    public void executeInfoDisp(ICsMessage rslt) throws Exception {
        try {
            if (MHH.isDebug()) {
                MHH.debug("executeInfoDisp 結果電文取得情報の確認:start");
            }
            // メッセージデータオブジェクトから値を取り出す。
            bkEinfoRslt = (EngManageInfoDispRsltMsgBO) rslt;
            if (bkEinfoRslt != null) {
                // ビル情報をテキストフィールドに設定
                createDataInSrc();
                if (MHH.isDebug()) {
                    MHH.debug("executeInfoDisp 結果電文取得情報の確認：bkEinfoRslt NOT NULL.");
                }
                // データオブジェクトがnullの場合は設定値無し
                if (bkEinfoRslt.getListEmInfoDispBO() != null || bkEinfoRslt.getListEmInfoDispBO().size() > 0) {
                    if (MHH.isDebug()) {
                        MHH.debug("executeInfoDisp 共有ビル情報描写テーブル処理");
                    }
                    // IV-V1-2-1 追加開始
                    tableComBilInfoData = getTableComBilInfo();
                    tableComBilInfoData.addMouseListener(new EngManageInfoMouseAdapter());
                    boolean isScroll = tableComBilInfoDataCnt * TABLE_ROW_HEIGHT > 170;
                    tableComBilInfoDataSPane = new JScrollPane(isScroll ?  JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED :  JScrollPane.VERTICAL_SCROLLBAR_NEVER, JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);
                    tableComBilInfoDataSPane.setSize(tableComBilInfoHorSize + 18, tableComBilInfoDataCnt * TABLE_ROW_HEIGHT > 170 ? 170 : tableComBilInfoDataCnt * TABLE_ROW_HEIGHT);
                    tableComBilInfoDataSPane.setLocation(10, 318 + (TABLE_ROW_HEIGHT * 2));
                    
                    tableComBilInfoDataSPane.setViewportView(tableComBilInfoData);
                    tableComBilInfoDataSPane.getViewport().setBackground(BaseColorConstants.BACK_WIDGETS);
                    tableComBilInfoDataSPane.setBorder(new LineBorder(Color.BLACK, 0));
                    tableComBilInfoDataSPane.setVisible(true);
                    // IV-V1-2-1 追加終了

                    // 共有ビル情報描写処理
                    // IV-V1-2-1 削除行
                    // tableComBilInfo = getTableComBilInfo();
                    
                    // IV-V1-2-1 追加行
                    panelMain.add(tableComBilInfoDataSPane, null);
                }
                if (bkEinfoRslt.getListEngEquipInfoBO() != null || bkEinfoRslt.getListEngEquipInfoBO().size() > 0) {
                    if (MHH.isDebug()) {
                        MHH.debug("executeInfoDisp エンジン設備情報テーブル処理");
                    }
                                        
                    // エンジン設備情報描写処理
                    // IV-V1-2-1 削除行
                    // tableEngInfo = getTableEngInfo();
                    
                    // IV-V1-2-1 追加行
                    panelMain.add(getTableEngInfo());
                }
            }

        } catch (Exception e) {
            if (MHH.isDebug()) {
                MHH.error(e);
            }
            throw e;
        }
    }

    /**
     * <p>[概 要] 共有ビル情報を返します。</p>
     * <p>[詳 細] データベースから取得したデータリストに設定します。</p>
     * <p>[備 考] 画面表示用データを返します。</p>
     * @return 共有ビル情報
     */
    private ArrayList setDataBillList() {
        ArrayList cellRowData = new ArrayList();

        // メッセージデータオブジェクトから値を取り出す。
        ArrayList bkSetRsltArray = bkEinfoRslt.getListEmInfoDispBO(); // Array
        int ikSetRsltArray = bkSetRsltArray.size(); // 件数
        // データオブジェクトがnullないしは件数なしの場合は設定値無し
        if (bkSetRsltArray == null || ikSetRsltArray < 0) {
            return null;
        }
        if (MHH.isDebug()) {
            MHH.debug("setDataBillList:ikSetRsltArray = " + ikSetRsltArray);
        }
        for (int i = 0; i < ikSetRsltArray; i++) {
            // 共有ビル情報作成
            BillInfoBO bkSetRslt = (BillInfoBO) bkSetRsltArray.get(i);
            setDataArray(bkSetRslt, cellRowData);
        }
        return cellRowData;
    }

    /**
     * <p>[概 要] 共有ビル情報データを返します。</p>
     * <p>[詳 細] データベースから取得したデータリストに設定します。</p>
     * <p>[備 考] 画面表示用データを返します。</p>
     * @param bkSetRslt 共有ビル情報
     * @param cellRowData 共有ビル情報蓄積用配列
     */
    private void setDataArray(BillInfoBO bkSetRslt, ArrayList cellRowData) {

        // ビル読み仮名称
        StringBuffer sbBilNm = new StringBuffer("　");
        sbBilNm.append(bkSetRslt.getBillNmKana());
        cellRowData.add(StringUtil.rightPadding(sbBilNm.toString(), PaddingCharConstants.PADDING_CHAR, 50));

        // ビルランク＋ビル名称
        StringBuffer sbBilRank = new StringBuffer(bkSetRslt.getSBlRankCd());
        sbBilRank.append(bkSetRslt.getBillNm());
        cellRowData.add(sbBilRank.toString());

        // 資産管理会社
        StringBuffer sbSisnKai = new StringBuffer("　");
        sbSisnKai.append(bkSetRslt.getSisnKaiCdBill());
        cellRowData.add(sbSisnKai.toString());

    }

    /**
     * <p>[概 要] エンジン設備情報を返します。</p>
     * <p>[詳 細] データベースから取得したデータリストに設定します。</p>
     * <p>[備 考] 画面表示用データを返します。</p>
     * @return エンジン設備情報
     */
    private ArrayList setDataEngList() {
        ArrayList cellRowData = new ArrayList();

        // メッセージデータオブジェクトから値を取り出す。
        ArrayList bkSetRsltArray = bkEinfoRslt.getListEngEquipInfoBO(); // Array
        int ikSetRsltArray = bkSetRsltArray.size(); // 件数
        
        // データオブジェクトがnullないしは件数なしの場合は設定値無し
        if (bkSetRsltArray == null || ikSetRsltArray < 0) {
            return null;
        }
        if (MHH.isDebug()) {
            MHH.debug("setDataEngList:ikSetRsltArray = " + ikSetRsltArray);
        }
        for (int i = 0; i < ikSetRsltArray; i++) {
            // エンジン設備情報作成
            EngEquipInfoBO bkSetRslt = (EngEquipInfoBO) bkSetRsltArray.get(i);
            setDataArrayEng(bkSetRslt, cellRowData);
        }
        return cellRowData;
    }

    /**
     * <p>[概 要] エンジン設備情報データを返します。</p>
     * <p>[詳 細] データベースから取得したデータリストに設定します。</p>
     * <p>[備 考] 画面表示用データを返します。</p>
     * @param bkSetRslt エンジン設備情報
     * @param cellRowData エンジン設備情報蓄積用配列
     */
    private void setDataArrayEng(EngEquipInfoBO bkSetRslt, ArrayList cellRowData) {

        ArrayList cellRowData1 = new ArrayList();
        // フロア
        cellRowData1.add(bkSetRslt.getFloorNm());
        // 監視装置名称(共通)＋号器
        // 監視装置名称(共通)
        StringBuffer sbKanniReCnmGoki = new StringBuffer(
                StringUtil.rightPadding(bkSetRslt.getKanniReCnm(),
                        PaddingCharConstants.PADDING_CHAR,
                        36));
        // 号器
        sbKanniReCnmGoki.append(StringUtil.leftPadding(
                        bkSetRslt.getGoki(),
                        PaddingCharConstants.PADDING_CHAR, 4));
        cellRowData1.add(sbKanniReCnmGoki.toString());
        // 装置状態文字表現
        cellRowData1.add(bkSetRslt.getEquipStat());
        // 運転可能日時文字表現
        cellRowData1.add(bkSetRslt.getOpeEnableDate());
        // 運転可能残時間
        cellRowData1.add(bkSetRslt.getOpeEnableInitTime());
        cellRowData.add(cellRowData1);

        // 監視装置名称(個別)
        ArrayList cellRowData2 = new ArrayList();
        cellRowData2.add(" ");
        cellRowData2.add(bkSetRslt.getKanniReKnm());
        cellRowData2.add(" ");
        cellRowData2.add(" ");
        cellRowData2.add(" ");
        cellRowData.add(cellRowData2);

        // 資産管理会社
        ArrayList cellRowData3 = new ArrayList();
        cellRowData3.add(" ");
        cellRowData3.add(bkSetRslt.getSisnKaiCdBill());
        cellRowData3.add(" ");
        cellRowData3.add(" ");
        cellRowData3.add(" ");
        cellRowData.add(cellRowData3);

    }
    
    // IV-V1-2-1 追加開始
    /**
     * <p>[概 要] ＥＮＧ管理情報表示画面のマウスアダプタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[環 境] JDK 21.0.8, Raspberry 1.4.1</p>
     * <p>[履 歴] 2026/03/16 IV-V1-2-1 追加</p>
     */
    private class EngManageInfoMouseAdapter extends MouseAdapter { 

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
                setErrorMsgDlg(e);
            }
        }
    }
    // IV-V1-2-1 追加終了

}


/*
 * $Log: EngManageInfoDispCL.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */
