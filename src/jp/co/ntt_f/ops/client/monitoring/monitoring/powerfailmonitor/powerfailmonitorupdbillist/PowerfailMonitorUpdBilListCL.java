package jp.co.ntt_f.ops.client.monitoring.monitoring.powerfailmonitor.powerfailmonitorupdbillist;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.lang.reflect.InvocationTargetException;
import java.util.Collections;
import java.util.List;
// IV=V1-2-1 削除行
//import javax.swing.BorderFactory;

// IV-V1-2-1 追加開始
import java.awt.Color;
import javax.swing.JScrollPane;
import javax.swing.JViewport;
import javax.swing.SwingUtilities;
import javax.swing.border.LineBorder;
// IV-V1-2-1 追加終了

import jp.co.ntt_f.ops.base.util.log.FatalErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.client.base.control.ClientCommonInfo;
import jp.co.ntt_f.ops.client.base.gui.adapter.CloseButtonActionAdapter;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseButton;
// IV-V1-2-1 変更行
//import jp.co.ntt_f.ops.client.base.gui.widgets.BaseCellStyle;
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.BaseCellStyle;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseFocusTraversalPolicy;
import jp.co.ntt_f.ops.client.base.gui.widgets.BasePanel;
// IV-V1-2-1 変更開始
//import jp.co.ntt_f.ops.client.base.gui.widgets.BaseTable;
//import jp.co.ntt_f.ops.client.base.gui.widgets.BaseTableCellInfo;
//import jp.co.ntt_f.ops.client.base.gui.widgets.IBaseTableRowGroup;
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.BaseTable;
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.IBaseTableRowGroup;
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.BaseTableDataModel;
// IV-V1-2-1 変更終了
// IV-V1-2-1 追加行
import jp.co.ntt_f.ops.client.base.util.GraphicsUtil;
import jp.co.ntt_f.ops.client.common.constants.BaseColorConstants;
import jp.co.ntt_f.ops.client.common.constants.DialogConstants;
import jp.co.ntt_f.ops.client.common.transitioncontrol.FrameFactory;
import jp.co.ntt_f.ops.client.monitoring.monitoring.base.AbstractAsyncFrame;
import jp.co.ntt_f.ops.client.monitoring.monitoring.base.AsyncPowerfailEventParameters;
// IV-V1-2-1 変更行
//import jp.co.ntt_f.ops.client.monitoring.monitoring.base.IDoubleBufferedTableOwner;
import jp.co.ntt_f.ops.client.monitoring.monitoring.base.MonitoringDialog;
import jp.co.ntt_f.ops.client.monitoring.monitoring.base.MonitoringEvent;
import jp.co.ntt_f.ops.client.monitoring.monitoring.base.PowerfailConfirmedEventParameters;
import jp.co.ntt_f.ops.client.monitoring.monitoring.base.PowerfailConfirmedItem;
import jp.co.ntt_f.ops.client.monitoring.monitoring.base.StateChangePowerfailEventParameters;
import jp.co.ntt_f.ops.client.monitoring.monitoring.common.DoubleBufferingJuge;
import jp.co.ntt_f.ops.client.monitoring.monitoring.common.constants.GenRestDistingConstants;
import jp.co.ntt_f.ops.client.monitoring.monitoring.commonitormanage.commonitormanage.AlarmCacheException;
import jp.co.ntt_f.ops.client.monitoring.monitoring.commonitormanage.commonitormanage.AlarmCacheManager;
import jp.co.ntt_f.ops.client.monitoring.monitoring.commonitormanage.commonitormanage.MonitoringScreenManager;
import jp.co.ntt_f.ops.client.monitoring.monitoring.powerfailmonitor.powerfailmonitorupdbillist.PowerfailMonitorUpdBilListRowGroup.FirstTableRow;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

// IV-V1-2-1 削除行
//import com.klg.jclass.table.JCTableEnum;

/**
 * <p>[概 要] 設備監視システム 停電監視更新ビル一覧機能の画面です。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] JDK 21.0.8, Raspberry 1.4.1</p>
 * <p>[履 歴] 2007/01/16 v2_2-18 新規</p>
 * <p>[履 歴] 2007/03/05 CW22-0125 SI 修正</p>
 * <p>[履 歴] 2017/10/12 CWIII-0171 SI 修正。</p>
 * <p>[履 歴] 2026/03/13 IV-V1-2-1 変更。</p>
 * <p>Copyright(c) 2007, 2027 NTT Anode Energy Corporation. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2007/01/16 原口 雅則 初版
 * @author 2007/03/05 浅野 智博 CW22-0125 SI バグ修正
 * @author 2017/10/12 小池 弘幸 CWIII-0171 SI バグ修正
 * @author 2026/03/13 石井 大樹 IV-V1-2-1 変更
 */
public final class PowerfailMonitorUpdBilListCL extends AbstractAsyncFrame
    // IV-V1-2-1 削除行
    //implements IDoubleBufferedTableOwner {
                                        {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: PowerfailMonitorUpdBilListCL.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * 機能 ID に停電監視更新ビル一覧の画面ID を設定します。
     */
    public static final String FUNCTION_ID = "A280101";

    /**
     * 機能名に停電監視更新ビル一覧の画面名を設定します。
     */
    private static final String FUNCTION_NAME = "停電監視更新ビル一覧";

    /**
     * システムエラーの際に使用するメッセージ ID です。 ( クライアント側 )
     */
    private static final String ID_SYSTEM_ERROR = "CZ00102";

    /**
     * システムエラーの場合に出力する異常ログのメッセージＩＤです。
     */
    private static final String ID_SYSTEM_ERROR_LOG = "LZ00104";

    /**
     * デバッグログを出力するための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
    .getMessageHandlingHelper(PowerfailMonitorUpdBilListCL.class);

    //CWIII-0171 SI 追加開始
    /**
     * 停電監視更新ビル一覧画面の横幅です。
     */
    private static final int WINDOW_WIDTH = 300;
    /**
     * 停電監視更新ビル一覧画面の高さです。
     */
    private static final int WINDOW_HEIGHT = 495;
    // IV-V1-2-1 追加行
    /**
     * テーブル表示用スクロールペインです。
     */
    private JScrollPane sPane = null;
    /**
     * テーブルの横幅です。
     */
    private static final int TABLE_WIDTH = WINDOW_WIDTH;
    /**
     * テーブルの高さです。
     */
    private static final int TABLE_HEIGHT = 420;
    /**
     * テーブルの描画開始位置（ｘ座標）です。
     */
    private static final int TABLE_LOC_X = 0;
    /**
     * テーブルの描画開始位置（ｙ座標）です。
     */
    private static final int TABLE_LOC_Y = 0;
    /**
     * フッターの横幅です。
     */
    private static final int FOOTER_WIDTH = WINDOW_WIDTH;
    /**
     * フッターの高さです。
     */
    private static final int FOOTER_HEIGHT = 30;
    /**
     * フッターの描画開始位置（ｘ座標）です。
     */
    private static final int FOOTER_LOC_X = 0;
    /**
     * フッターの描画開始位置（ｙ座標）です。
     */
    private static final int FOOTER_LOC_Y = TABLE_HEIGHT + 10;
    /**
     * ボタンの横幅です。
     */
    private static final int BUTTON_WIDTH = 80;
    /**
     * ボタンの高さです。
     */
    private static final int BUTTON_HEIGHT = 25;
    /**
     * ボタンの間隔です。
     */
    private static final int BUTTON_GAP = 20;
    /**
     * 確認ボタンの描画開始位置（ｘ座標：フッター内の相対座標）です。
     */
    private static final int BUTTON_CONFIRM_LOC_X = (WINDOW_WIDTH - 10 - BUTTON_GAP )/2 - BUTTON_WIDTH;
    /**
     * 確認ボタンの描画開始位置（ｙ座標：フッター内の相対座標）です。
     */
    private static final int BUTTON_CONFIRM_LOC_Y = 0;
    /**
     * 閉じるボタンの描画開始位置（ｘ座標：フッター内の相対座標）です。
     */
    private static final int BUTTON_CLOSE_LOC_X = (WINDOW_WIDTH - 10 + BUTTON_GAP )/2 ;
    /**
     * 閉じるボタンの描画開始位置（ｙ座標：フッター内相対座標）です。
     */
    private static final int BUTTON_CLOSE_LOC_Y = 0;
    /**
     * テーブルの全列合計の横幅です。
     */
    // IV-V1-2-1 変更行
    //private static final int CULUMN_WIDTH = WINDOW_WIDTH - 23;
    private static final int CULUMN_WIDTH = WINDOW_WIDTH;
    //CWIII-0171 SI 追加終了
    /**
     * メインパネルです。
     */
    private BasePanel panelMain = null;

    /**
     * ヘッダーパネルです。
     */
    private BasePanel footerPanel = null;

    /**
     * テーブルパネルです。
     */
    private BasePanel tablePanel = null;

    /**
     * ダイアログです。
     */
    private MonitoringDialog dialog = null;

    /**
     * 更新ビル表示ボタンです。
     */
    private BaseButton buttonConfirm = null;

    /**
     * 閉じるボタンです。
     */
    private BaseButton buttonClose = null;

    /**
     * 停電監視更新ビル一覧画面テーブルです。
     */
    private BaseTable tablePowerfailMonitorUpdBilList = null;

    /**
     * 停電監視更新ビル一覧画面バッファテーブルです。
     */
    private BaseTable bufferTablePowerfailMonitorUpdBilList = null;

    /**
     * 画面終了フラグです。
     */
    private boolean frameEndFlag = false;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[履 歴] 2017/10/12 CWIII-0171SIバグ修正。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public PowerfailMonitorUpdBilListCL() {

        //CWIII-0171 SI 修正開始
        //super(true, false, 250);
        // IV-V1-2-1 変更行
        //super(true, false, WINDOW_WIDTH);
        super(true, false, WINDOW_WIDTH + GraphicsUtil.WINDOW_MARGIN_LEFT + GraphicsUtil.WINDOW_MARGIN_RIGHT);
        //CWIII-0171 SI 修正終了
        initialize();
    }

    /**
     * <p>[概 要] 初期処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[履 歴] 2017/10/12 CWIII-0171SIバグ修正。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void initialize() {

        // 機能IDを設定
        this.setFunctionId(FUNCTION_ID);
        // タイトルを設定
        this.setTitle(FUNCTION_NAME);
        // 位置とサイズを設定
        //CWIII-0171 SI 修正開始
        //this.setBounds(ClientUtil.getKeepRectangle(FUNCTION_ID, 250, 495));
        // IV-V1-2-1 変更行
        //this.setBounds(ClientUtil.getKeepRectangle(FUNCTION_ID, WINDOW_WIDTH, WINDOW_HEIGHT));
        this.setSize(WINDOW_WIDTH + GraphicsUtil.WINDOW_MARGIN_LEFT + GraphicsUtil.WINDOW_MARGIN_RIGHT, 
        WINDOW_HEIGHT + GraphicsUtil.WINDOW_MARGIN_TOP + GraphicsUtil.WINDOW_MARGIN_BOTTOM);
        //CWIII-0171 SI 修正終了
        // コンテントペインを設定
        this.setContentPane(getPanelMain());

        // フォーカストラヴァーサルポリシーを生成
        BaseFocusTraversalPolicy order = new BaseFocusTraversalPolicy();
        // 「確認」ボタンをフォーカスオーダ次に設定
        order.addOrderComponent(getButtonConfirm());
        // 「閉じるボタン」をフォーカスオーダー次に設定
        order.addOrderComponent(getButtonClose());
        // フォーカストラヴァーサルポリシーをフレームに設定
        this.setFocusTraversalPolicy(order);
    }

    /**
     * <p>[概 要] ダイアログのボタン押下結果を受けます。</p>
     * <p>[詳 細] 何も行いません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param answer ボタン押下結果
     */
    public void receiveDialogAnswer(int answer) {

        if (frameEndFlag) {
            // 画面表示フラグが終了設定の場合

            // 画面を閉じる
            closeActionPerformed();
        }
    }

    /**
     * <p>[概 要] 画面を閉じます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public void closeActionPerformed() {

        // 監視画面管理のインスタンスを取得
        MonitoringScreenManager manager = MonitoringScreenManager.getInstance();

        // 監視画面管理情報より停電監視更新ビル一覧画面を削除
        manager.removeAlarmListener(FUNCTION_ID);

        // 画面を閉じたことを通知する
        FrameFactory.close(this);

        // フレームを破棄
        dispose();
    }

    /**
     * <p>[概 要] メインパネルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return メインパネル
     */
    BasePanel getPanelMain() {

        if (panelMain == null) {

            panelMain = new BasePanel();
            panelMain.setLayout(null);
            panelMain.add(getTablePanel(), null);
            panelMain.add(getFooterPanel(), null);
        }
        return panelMain;
    }

    /**
     * <p>[概 要] テーブル用パネルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[履 歴] 2017/10/12 CWIII-0171SIバグ修正。</p>
     * <p>[備 考] 特にありません。</p>
     * @return テーブル用パネル
     */
    private BasePanel getTablePanel() {

        if (tablePanel == null) {

            tablePanel = new BasePanel();

            //CWIII-0171 SI 修正開始
            //tablePanel.setLocation(0, 0);
            //tablePanel.setSize(249, 420);
            tablePanel.setLocation(TABLE_LOC_X, TABLE_LOC_Y);
            // IV-V1-2-1 変更行
            //tablePanel.setSize(TABLE_WIDTH - 1, TABLE_HEIGHT);
            tablePanel.setSize(TABLE_WIDTH, TABLE_HEIGHT);
            //CWIII-0171 SI 修正終了
            tablePanel.setLayout(null);
            tablePanel.setBackground(BaseColorConstants.BACK_TABLE_CELL);
            // IV-V1-2-1 追加行
            tablePanel.setBorder(new LineBorder(Color.WHITE, 1));
            // IV-V1-2-1 削除開始
            // tablePanel.add(getTablePowerfailMonitorUpdBilList(), null);
            // tablePanel.add(getBufferTablePowerfailMonitorUpdBilList(), null);
            // IV-V1-2-1 削除終了

            // IV-V1-2-1 追加開始
            // テーブル生成
            getTablePowerfailMonitorUpdBilList();
            getBufferTablePowerfailMonitorUpdBilList();

            if (sPane == null) {
                sPane = new JScrollPane(
                        JScrollPane.VERTICAL_SCROLLBAR_ALWAYS,
                        JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);

                // tablePanel 内での配置を設定
                sPane.setLocation(0, 0);
                sPane.setSize(TABLE_WIDTH - 5, TABLE_HEIGHT);

                sPane.setViewport(new JViewport());
                sPane.getViewport().setBackground(BaseColorConstants.BACK_TABLE_CELL);
                sPane.setBorder(new LineBorder(Color.BLACK, 0));
                
                sPane.setVisible(true);
            }

            // 初期表示は表示テーブルをviewportへ
            sPane.setViewportView(tablePowerfailMonitorUpdBilList);

            tablePanel.add(sPane, null);
            // IV-V1-2-1 追加開始
        }
        return tablePanel;
    }

    /**
     * <p>[概 要] フッターパネルを生成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[履 歴] 2017/10/12 CWIII-0171SIバグ修正。</p>
     * <p>[備 考] 特にありません。</p>
     * @return フッターパネル
     */
    private BasePanel getFooterPanel() {

        if (footerPanel == null) {

            footerPanel = new BasePanel();
            //CWIII-0171 SI 修正開始
            //footerPanel.setLocation(0, 430);
            //footerPanel.setSize(250, 30);
            footerPanel.setLocation(FOOTER_LOC_X, FOOTER_LOC_Y);
            footerPanel.setSize(FOOTER_WIDTH, FOOTER_HEIGHT);
            //CWIII-0171 SI 修正終了
            footerPanel.setLayout(null);
            footerPanel.add(getButtonConfirm(), null);
            footerPanel.add(getButtonClose(), null);
        }
        return footerPanel;
    }

    /**
     * <p>[概 要] 画面の初期要求処理を行います。</p>
     * <p>[詳 細] イベントスレッドをスタートさせます。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public void displayPowerfailMonitorUpdBilListCL() {

        // 画面終了フラグを終了に設定
        setFrameEndFlag(true);

        // 警報キャッシュへ初期読み込みを行うスレッドを生成
        PowerfailMonitorUpdBilListFrameInitThread thread =
            new PowerfailMonitorUpdBilListFrameInitThread(this);
        // 警報キャッシュへ初期読み込みを行うスレッドを開始
        thread.start();
    }

    /**
     * <p>[概 要] 確認ボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[履 歴] 2017/10/12 CWIII-0171SIバグ修正。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 確認ボタン
     */
    private BaseButton getButtonConfirm() {

        if (buttonConfirm == null) {
            buttonConfirm = new BaseButton();
            //CWIII-0171 SI 修正開始
            //buttonConfirm.setLocation(30, 0);
            //buttonConfirm.setSize(80, 25);
            buttonConfirm.setLocation(BUTTON_CONFIRM_LOC_X, BUTTON_CONFIRM_LOC_Y);
            buttonConfirm.setSize(BUTTON_WIDTH, BUTTON_HEIGHT);
            //CWIII-0171 SI 修正終了
            buttonConfirm.setText("確認");
            buttonConfirm.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {
                    confirmActionPerformed();
                }
            });
        }
        return buttonConfirm;
    }

    /**
     * <p>[概 要] 確認ボタン押下処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public void confirmActionPerformed() {

        if (MHH.isDebug()) {
            MHH.debug("確認ボタン押下処理開始");
        }

        // 画面終了フラグを未終了に設定
        setFrameEndFlag(false);

        // 確認ボタンのイベント処理を非同期で行うスレッド
        PowerfailMonitorUpdBilListAlarmConfirmEventThread thread =
            new PowerfailMonitorUpdBilListAlarmConfirmEventThread(this);
        thread.start();

        if (MHH.isDebug()) {
            MHH.debug("確認ボタン押下処理終了");
        }
    }

    /**
     * <p>[概 要] 閉じるボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[履 歴] 2017/10/12 CWIII-0171SIバグ修正。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 閉じるボタン
     */
    private BaseButton getButtonClose() {

        if (buttonClose == null) {

            buttonClose = new BaseButton();
            //CWIII-0171 SI 修正開始
            //buttonClose.setLocation(130, 0);
            //buttonClose.setSize(80, 25);
            buttonClose.setLocation(BUTTON_CLOSE_LOC_X, BUTTON_CLOSE_LOC_Y);
            buttonClose.setSize(BUTTON_WIDTH, BUTTON_HEIGHT);
            //CWIII-0171 SI 修正終了
            buttonClose.setText("閉じる");
            // 閉じるボタンのアダプター設定
            buttonClose.addActionListener(new CloseButtonActionAdapter(this));
        }
        return buttonClose;
    }

    /**
     * <p>[概 要] 停電監視更新ビル一覧テーブルを返します。</p>
     * <p>[詳 細] カラムヘッダーを生成します。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 停電監視更新ビル一覧テーブル
     */
    private BaseTable getTablePowerfailMonitorUpdBilList() {

        if (tablePowerfailMonitorUpdBilList == null) {

            tablePowerfailMonitorUpdBilList = createTable();
            // テーブルを表示に設定
            tablePowerfailMonitorUpdBilList.setVisible(true);
        }
        return tablePowerfailMonitorUpdBilList;
    }

    /**
     * <p>[概 要] 停電監視更新ビル一覧バッファテーブルを返します。</p>
     * <p>[詳 細] カラムヘッダーを生成します。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 停電監視更新ビル一覧バッファテーブル
     */
    private BaseTable getBufferTablePowerfailMonitorUpdBilList() {

        if (bufferTablePowerfailMonitorUpdBilList == null) {

            bufferTablePowerfailMonitorUpdBilList = createTable();
            // バッファテーブルを非表示に設定
            bufferTablePowerfailMonitorUpdBilList.setVisible(false);
        }
        return bufferTablePowerfailMonitorUpdBilList;
    }

    /**
     * <p>[概 要] 停電監視更新ビル一覧画面テーブルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[履 歴] 2017/10/12 CWIII-0171SIバグ修正。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 一覧画面テーブル
     */
    private BaseTable createTable() {

        // IV-V1-2-1 変更開始
        //BaseTable baseTable = new BaseTable();
        BaseTableDataModel model = new BaseTableDataModel();
        int[] width = {CULUMN_WIDTH};
        BaseTable baseTable = new BaseTable(model, width);
        // IV-V1-2-1 変更終了

        //CWIII-0171 SI 修正開始
        //baseTable.setLocation(0, 0);
        //baseTable.setSize(250, 420);
        // IV-V1-2-1 変更開始
        //baseTable.setLocation(TABLE_LOC_X, TABLE_LOC_Y);
        baseTable.setLocation(0, 0);
        baseTable.setSize(TABLE_WIDTH, TABLE_HEIGHT);
        //CWIII-0171 SI 修正終了
        //baseTable.setOpaque(false);
        baseTable.setOpaque(true);
        // 背景色を設定
        baseTable.setBackground(BaseColorConstants.BACK_TABLE_CELL);
        // 行間を作成し、データ行を見やすくする
        baseTable.setRowMargin(1);
        // IV-V1-2-1 変更終了

        // IV-V1-2-1 削除開始
        // // 垂直方向のスクロールバーは常時表示
        // baseTable.setVertSBDisplay(JCTableEnum.SCROLLBAR_ALWAYS);
        // // 選択範囲の設定
        //baseTable.setSelectionPolicy(JCTableEnum.SELECT_NONE);
        // // セルタイプを設定
        // baseTable.getCellAreaHandler().setTableCellInfo(new BaseTableCellInfo());
        // // 枠線
        // baseTable.setBorder(BorderFactory.createEtchedBorder());

        // //CWIII-0171 SI 修正開始
        // //int[] width = {227};
        // int[] width = {CULUMN_WIDTH};
        // //CWIII-0171 SI 修正終了

        // // テーブルにカラムヘッダーを設定
        // baseTable.setColumnHeader(null, width);
        // IV-V1-2-1 削除終了

        return baseTable;
    }

    /**
     * <p>[概 要] 停電監視更新ビル一覧テーブルを更新します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newRowGroupList 停電監視更新ビル一覧機能で使用する行グループリスト
     */
    public void updateTable(List newRowGroupList) {

        // 表示されているテーブル
        final BaseTable visibleTable;
        // バッファテーブル
        final BaseTable hiddenTable;

        visibleTable = getVisibleTable();
        hiddenTable = getHiddenTable();

        // IV-V1-2-1 追加行
        // バッファ側をクリアしてから詰め替える
        hiddenTable.removeAllData();

        // バッファテーブルに行グループを全て追加
        hiddenTable.addTableRowGroups(newRowGroupList);

        try {
            // AWTイベントディスパッチスレッドで非同期的に実行
            SwingUtilities.invokeAndWait(new Runnable() {
                public void run() {

                    visibleTable.setVisible(false);
                    hiddenTable.setVisible(true);

                    // IV-V1-2-1 追加行
                    // viewportに表示対象を載せ替える
                    if (sPane != null) {
                        sPane.setViewportView(hiddenTable);
                    }
                }
            });
        } catch (InterruptedException e) {
            // 対応する必要はありません
        } catch (InvocationTargetException e) {
            // 対応する必要はありません
        }

        // 表示されているテーブルのカラムヘッダー以外の全行を削除
        visibleTable.removeAllData();
    }

    /**
     * <p>[概 要] 現在停電監視更新ビル一覧機能の画面に表示されているテーブルを返します。</p>
     * <p>[詳 細] ダブルバッファリングされたテーブルのうち、このメソッドが呼び出された
     *            時点で停電監視更新ビル一覧機能の画面に表示されているテーブルを返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 現在停電監視更新ビル一覧機能の画面に表示されているテーブル
     */
    public BaseTable getVisibleTable() {

        // 停電監視更新ビル一覧テーブルが表示されている場合
        if (tablePowerfailMonitorUpdBilList.isVisible()) {

            return tablePowerfailMonitorUpdBilList;
        }

        return bufferTablePowerfailMonitorUpdBilList;
    }

    /**
     * <p>[概 要] 現在停電監視更新ビル一覧機能の画面に表示されているテーブルを返します。</p>
     * <p>[詳 細] ダブルバッファリングされたテーブルのうち、このメソッドが呼び出された
     *            時点で停電監視更新ビル一覧機能の画面に表示されていないテーブルを返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 現在停電監視更新ビル一覧機能の画面に表示されていないテーブル
     */
    public BaseTable getHiddenTable() {

        // 停電監視更新ビル一覧テーブルが表示されている場合
        if (tablePowerfailMonitorUpdBilList.isVisible()) {

            return bufferTablePowerfailMonitorUpdBilList;
        }

        return tablePowerfailMonitorUpdBilList;
    }

    /**
     * <p>[概 要] 発生した複数の監視イベントの通知を受けます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param event 監視イベント
     */
    protected void monitoringEventDispatched(MonitoringEvent[] event) {

        // 表示されているテーブル
        final BaseTable visibleTable = getVisibleTable();
        // バッファテーブル
        final BaseTable hiddenTable = getHiddenTable();

        // 表示されているテーブルの行数
        int visibleTableRowCount = visibleTable.getSnapShotGroupRowList().size();

        // 全イベントの警報情報数
        int allEventAlarmInfoCount = 0;
        for (int i = 0; i < event.length; i++) {

            if (event[i].getEventParameters() != null) {

                if (event[i].getEventParameters().getGenIdList() != null) {

                    allEventAlarmInfoCount += event[i].getEventParameters().getGenIdList().length;

                } else if (event[i].getEventParameters() instanceof AsyncPowerfailEventParameters
                        || event[i].getEventParameters() instanceof StateChangePowerfailEventParameters) {
                    // 非同期停電管理警報受信通知,状態変化停電管理警報受信はビル単位なのでビル数（１）加算

                    allEventAlarmInfoCount += 1;

                } else if (event[i].getEventParameters() instanceof PowerfailConfirmedEventParameters) {
                    // 停電確認通知の場合はビルが複数あるので、パラメータのリスト数加算

                    allEventAlarmInfoCount += ((PowerfailConfirmedEventParameters)
                            event[i].getEventParameters()).getItemList().length;
                }
            }
        }

        // ダブルバッファリングを行わない場合
        if (!DoubleBufferingJuge.isDoubleBuffering(visibleTableRowCount, allEventAlarmInfoCount)) {

            for (int i = 0; i < event.length; i++) {

                monitoringEventDispatched(event[i]);
            }
            return;
        }

        // 表示されているテーブルよりスナップショットを取得
        List snapShot = visibleTable.getSnapShotGroupRowList();

        // テーブル更新フラグ
        boolean tableUpdateFlag = false;

        try {

            for (int i = 0; i < event.length; i++) {

                // イベントIDを判定
                switch (event[i].getId()) {
                // イベントIDが初期ロード情報表示通知の場合
                case MonitoringEvent.INITIAL_LOAD_DISP:
                    // 初期ロード情報表示通知
                    evtInitializeLoad();
                    return;
                // イベントIDが非同期停電ビル警報受信通知の場合
                case MonitoringEvent.ASYNC_POWERFAIL:

                    evtHidokiAlarm(event[i].getEventParameters(), snapShot);
                    // テーブル更新フラグを更新に設定
                    tableUpdateFlag = true;
                    break;
                // イベントIDが停電確認通知の場合
                case MonitoringEvent.POWERFAIL_CONFIRMED:

                    evtPowerfailConfirm(event[i].getEventParameters(), snapShot);
                    // テーブル更新フラグを更新に設定
                    tableUpdateFlag = true;
                    break;
                default:

                    break;
                }
            }
        } catch (AlarmCacheException e) {

            // インスタンスが InterruptedException 以外の場合
            if (!(e.getCause() instanceof InterruptedException)) {

                // システム異常ログを出力
                writeFatalErroLog(ID_SYSTEM_ERROR_LOG, e);

                // 画面終了フラグを終了に設定
                setFrameEndFlag(true);

                // エラーダイアログを表示
                showErrorDialog(ID_SYSTEM_ERROR);
            }
        }

        // テーブル更新フラグが更新以外の場合
        if (!tableUpdateFlag) {

            return;
        }

        // デフォルトの表示順で並べ替え
        Collections.sort(snapShot, new PowerfailMonitorUpdBilListComparator());

        // IV-V1-2-1 追加行
        // バッファ側をクリアしてから詰め替える
        hiddenTable.removeAllData();
        // バッファテーブルに行グループを全て追加
        hiddenTable.addTableRowGroups(snapShot);

        try {

            // AWTイベントディスパッチスレッドで非同期的に実行
            SwingUtilities.invokeAndWait(new Runnable() {
                public void run() {
                    visibleTable.setVisible(false);
                    hiddenTable.setVisible(true);
                    // IV-V1-2-1 削除行
                    //hiddenTable.getVertSB().setValue(visibleTable.getVertSB().getValue());

                    // IV-V1-2-1 追加行
                    // ダブルバッファ切替時はviewportも必ず切替える
                    if (sPane != null) {
                        sPane.setViewportView(hiddenTable);
                    }
                }
            });
        } catch (InterruptedException e) {

            // 対応する必要はありません
        } catch (InvocationTargetException e) {

            // 対応する必要はありません
        }

        // 表示されているテーブルのカラムヘッダー以外の全行を削除
        visibleTable.removeAllData();
    }

    /**
     * <p>[概 要] 監視情報管理よりメッセージ受信通知を受けます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param event 監視情報管理から送られてくる非同期警報
     */
    public void monitoringEventDispatched(MonitoringEvent event) {

        try {

            // イベントIDを判定
            switch (event.getId()) {

            // イベントIDが初期ロード情報表示通知の場合
            case MonitoringEvent.INITIAL_LOAD_DISP:

                evtInitializeLoad();
                return;
            // イベントIDが非同期停電ビル警報受信通知の場合
            case MonitoringEvent.ASYNC_POWERFAIL:

                evtHidokiAlarm(event.getEventParameters());
                break;
            // イベントIDが停電確認通知の場合
            case MonitoringEvent.POWERFAIL_CONFIRMED:

                evtPowerfailConfirm(event.getEventParameters());
                break;
            default:
                break;
            }

            // コンポーネントの再描画
            repaint();
        } catch (AlarmCacheException e) {

            // インスタンスが InterruptedException 以外の場合
            if (!(e.getCause() instanceof InterruptedException)) {

                // システム異常ログを出力
                writeFatalErroLog(ID_SYSTEM_ERROR_LOG, e);

                // エラーダイアログを表示
                showErrorDialog(ID_SYSTEM_ERROR);
            }
        }
    }

    /**
     * <p>[概 要] 初期ロードイベントが発生した場合に呼ばれます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void evtInitializeLoad() {

        // 画面終了フラグを終了に設定
        setFrameEndFlag(true);

        PowerfailMonitorUpdBilListTableUpdThread thread =
            new PowerfailMonitorUpdBilListTableUpdThread(this);
        thread.start();
    }

    /**
     * <p>[概 要] 非同期停電ビル警報受信イベントが発生した場合に呼ばれます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param readHelper 警報キャッシュを参照する際に使用するヘルパーオブジェクト
     * @throws AlarmCacheException 警報キャッシュの I/O に失敗したことを示す例外
     */
    private void evtHidokiAlarm(Object readHelper) throws AlarmCacheException {

        if (MHH.isDebug()) {
            MHH.debug("非同期ビル停電警報受信イベント処理開始");
        }

        // 停電監視更新ビル一覧機能で使用する警報情報リスト
        List alarmInfoList = null;

        // 停電監視更新ビル一覧機能で使用する警報キャッシュの参照処理のオブジェクトを生成
        PowerfailMonitorUpdBilListCacheReader reader = new PowerfailMonitorUpdBilListCacheReader();

        // 警報キャッシュマネージャを取得
        AlarmCacheManager manager = AlarmCacheManager.getInstance();
        // 警報キャッシュの参照処理を実行
        alarmInfoList = (List) manager.readCache(reader, readHelper);

        String billId = ((AsyncPowerfailEventParameters)readHelper).getBillId();

        if (billId != null) {

            // データが取得できない場合
            if (alarmInfoList == null || alarmInfoList.isEmpty()) {

                // 行グループを削除
                deleteTableRowGroup(billId);
            } else {

                // 行グループを追加・更新
                updateTableRowGroup(alarmInfoList, billId);
            }
        }

        if (MHH.isDebug()) {
            MHH.debug("非同期ビル停電警報受信イベント処理終了");
        }
    }

    /**
     * <p>[概 要] 非同期警報受信イベントが発生した場合に呼ばれます。</p>
     * <p>[詳 細] テーブルの描画に関する処理をダブルバッファリングで実装します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param readHelper   警報キャッシュを参照する際に使用するヘルパーオブジェクト
     * @param rowGroupList 行グループリスト
     * @throws AlarmCacheException 警報キャッシュの I/O に失敗した場合
     */
    private void evtHidokiAlarm(Object readHelper, List rowGroupList) throws AlarmCacheException {

        if (MHH.isDebug()) {
            MHH.debug("非同期ビル停電警報受信イベント（ダブルバッファ）処理開始");
        }

        // 停電監視更新ビル一覧機能で使用する警報情報リスト
        List alarmInfoList = null;
        // 停電監視更新ビル一覧機能で使用する警報キャッシュの参照処理のオブジェクトを生成
        PowerfailMonitorUpdBilListCacheReader reader = new PowerfailMonitorUpdBilListCacheReader();
        // 警報キャッシュマネージャを取得
        AlarmCacheManager manager = AlarmCacheManager.getInstance();
        // 警報キャッシュの参照処理を実行
        alarmInfoList = (List) manager.readCache(reader, readHelper);

        String billId = ((AsyncPowerfailEventParameters)readHelper).getBillId();

        if (billId != null) {

            // データが取得できない場合
            if (alarmInfoList == null || alarmInfoList.isEmpty()) {

                // 削除行のデータを取得
                int rowGroupListCount = rowGroupList.size();
                for (int i = 0; i < rowGroupListCount; i++) {

                    // 行グループリストより行グループを取得
                    PowerfailMonitorUpdBilListRowGroup rowGroup =
                        (PowerfailMonitorUpdBilListRowGroup) rowGroupList.get(i);

                    // ビルＩＤと監視装置ＩＤが一致した場合
                    if (billId.equals(rowGroup.getBillInfo().getBillId())) {

                        // 行グループリストより行グループを削除
                        rowGroupList.remove(i);
                        break;
                    }
                }

            } else {
                // データが取得できた場合

                // 表示されている行が１行だけの場合は「更新ビル無し」の行である可能性があるので
                // ビルIDが設定されていなければ削除する
                if (rowGroupList.size() == 1) {

                    PowerfailMonitorUpdBilListRowGroup rowGroup =
                        (PowerfailMonitorUpdBilListRowGroup) rowGroupList.get(0);
                    if (rowGroup.getBillInfo().getBillId() == null) {

                        // 行グループリストより行グループを削除
                        rowGroupList.remove(0);
                    }
                }

                int alarmInfoListCount = alarmInfoList.size();
                for (int i = 0; i < alarmInfoListCount; i++) {

                    // 警報情報リストより警報情報を取得
                    PowerfailMonitorUpdBilListBillInfo billInfo =
                        (PowerfailMonitorUpdBilListBillInfo) alarmInfoList.get(i);

                    // ビル一致フラグ
                    boolean billExistsFlg = false;
                    int rowGroupListCount = rowGroupList.size();
                    for (int j = 0; j < rowGroupListCount; j++) {

                        // 行グループリストより行グループを取得
                        PowerfailMonitorUpdBilListRowGroup rowGroup =
                            (PowerfailMonitorUpdBilListRowGroup) rowGroupList.get(j);

                        // ビルIDが一致した場合
                        if (billId.equals(rowGroup.getBillInfo().getBillId())) {

                            // 行グループリストの指定位置の行グループを更新
                            // CW22-0125SI 修正開始
                            //rowGroupList.set(i, new PowerfailMonitorUpdBilListRowGroup(billInfo));
                            rowGroupList.set(j, new PowerfailMonitorUpdBilListRowGroup(billInfo));
                            // CW22-0125SI 修正終了
                            billExistsFlg = true;
                            break;

                        }
                    }
                    // ビル一致フラグが一致しなかった場合
                    if (!billExistsFlg) {

                        // 行グループリストに行グループを追加
                        rowGroupList.add(new PowerfailMonitorUpdBilListRowGroup(billInfo));
                    }
                }
            }
        }

        if (MHH.isDebug()) {
            MHH.debug("非同期ビル停電警報受信イベント（ダブルバッファ）処理終了");
        }
    }

    /**
     * <p>[概 要] 停電確認イベントが発生した場合に呼ばれます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param readHelper 警報キャッシュを参照する際に使用するヘルパーオブジェクト
     * @throws AlarmCacheException 警報キャッシュの I/O に失敗したことを示す例外
     */
    private void evtPowerfailConfirm(Object readHelper) throws AlarmCacheException {

        if (MHH.isDebug()) {
            MHH.debug("停電確認イベント処理開始");
        }

        // 停電監視更新ビル一覧機能で使用する警報情報リスト
        List alarmInfoList = null;

        // 停電監視更新ビル一覧機能で使用する警報キャッシュの参照処理のオブジェクトを生成
        PowerfailMonitorUpdBilListPowerfailConfirmCacheReader reader =
            new PowerfailMonitorUpdBilListPowerfailConfirmCacheReader();

        // 警報キャッシュマネージャを取得
        AlarmCacheManager manager = AlarmCacheManager.getInstance();
        // 警報キャッシュの参照処理を実行
        alarmInfoList = (List) manager.readCache(reader, readHelper);

        PowerfailConfirmedItem[] paramList = ((PowerfailConfirmedEventParameters)readHelper).getItemList();

        // データが取得できない場合
        if (alarmInfoList.isEmpty()) {

            // 行グループを削除
            deleteTableRowGroup(paramList);
        } else {

            // 行グループを追加・更新
            updateTableRowGroup(alarmInfoList, paramList);
        }

        if (MHH.isDebug()) {
            MHH.debug("停電確認イベント処理終了");
        }
    }

    /**
     * <p>[概 要] 停電確認イベントが発生した場合に呼ばれます。</p>
     * <p>[詳 細] テーブルの描画に関する処理をダブルバッファリングで実装します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param readHelper   警報キャッシュを参照する際に使用するヘルパーオブジェクト
     * @param rowGroupList 行グループリスト
     * @throws AlarmCacheException 警報キャッシュの I/O に失敗した場合
     */
    private void evtPowerfailConfirm(Object readHelper, List rowGroupList) throws AlarmCacheException {

        if (MHH.isDebug()) {
            MHH.debug("停電確認イベント（ダブルバッファ）処理開始");
        }

        // 停電監視更新ビル一覧機能で使用する警報情報リスト
        List alarmInfoList = null;
        // 停電監視更新ビル一覧機能で使用する警報キャッシュの参照処理のオブジェクトを生成
        PowerfailMonitorUpdBilListPowerfailConfirmCacheReader reader =
            new PowerfailMonitorUpdBilListPowerfailConfirmCacheReader();
        // 警報キャッシュマネージャを取得
        AlarmCacheManager manager = AlarmCacheManager.getInstance();
        // 警報キャッシュの参照処理を実行
        alarmInfoList = (List) manager.readCache(reader, readHelper);

        PowerfailConfirmedItem[] params = ((PowerfailConfirmedEventParameters)readHelper).getItemList();

        int size = params.length;

        if (alarmInfoList.isEmpty()) {
            // データが取得できない場合

            for (int i = 0; i < size; i++) {

                // 削除行のデータを取得
                int rowGroupListCount = rowGroupList.size();
                for (int j = rowGroupListCount - 1; j >= 0; j--) {

                    // 行グループリストより行グループを取得
                    PowerfailMonitorUpdBilListRowGroup rowGroup =
                        (PowerfailMonitorUpdBilListRowGroup) rowGroupList.get(j);

                    // ビルＩＤと監視装置ＩＤが一致した場合
                    if (params[i].getBillId().equals(rowGroup.getBillInfo().getBillId())) {

                        // 行グループリストより行グループを削除
                        rowGroupList.remove(j);
                        break;
                    }
                }
            }
        } else {
            // データが取得できた場合

            for (int i = 0; i < size; i++) {
                int alarmInfoListCount = alarmInfoList.size();
                for (int j = 0; j < alarmInfoListCount; j++) {

                    // 警報情報リストより警報情報を取得
                    PowerfailMonitorUpdBilListBillInfo billInfo =
                        (PowerfailMonitorUpdBilListBillInfo) alarmInfoList.get(j);

                    // ビル一致フラグ
                    boolean billExistsFlg = false;
                    int rowGroupListCount = rowGroupList.size();
                    for (int k = 0; k < rowGroupListCount; k++) {

                        // 行グループリストより行グループを取得
                        PowerfailMonitorUpdBilListRowGroup rowGroup =
                            (PowerfailMonitorUpdBilListRowGroup) rowGroupList.get(k);

                        // ビルＩＤと監視装置ＩＤが一致した場合
                        if (params[i].getBillId().equals(rowGroup.getBillInfo().getBillId())) {

                            // 行グループリストの指定位置の行グループを更新
                            rowGroupList.set(k, new PowerfailMonitorUpdBilListRowGroup(billInfo));
                            billExistsFlg = true;
                            break;
                        }
                    }
                    // ビル一致フラグが一致しなかった場合
                    if (!billExistsFlg) {

                        // 行グループリストに行グループを追加
                        rowGroupList.add(new PowerfailMonitorUpdBilListRowGroup(billInfo));
                    }
                }
            }
        }

        // 表示する行がなくなった場合、「更新対象のビルは存在しません」の行を追加する
        if (rowGroupList.size() == 0) {
            rowGroupList.add(PowerfailMonitorUpdBilListRowGroup.createNoDataRowGroup());
        }

        if (MHH.isDebug()) {
            MHH.debug("停電確認イベント（ダブルバッファ）処理終了");
        }
    }

    /**
     * <p>[概 要] イベント取得データを行グループと比較し更新・追加をします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] データの更新または追加の比較です。</p>
     * @param billInfoList 警報情報リスト
     * @param billId イベントパラメータのビルＩＤ
     */
    private void updateTableRowGroup(List billInfoList, String billId) {

        // 行グループリスト
        List rowGroupList = null;
        // 可視テーブル
        final BaseTable visibleTable = getVisibleTable();
        // 表示されているテーブルより行グループリストを取得
        rowGroupList = visibleTable.getSnapShotGroupRowList();

        // 表示されている行が１行だけの場合は「更新ビル無し」の行である可能性があるので
        // ビルIDが設定されていなければ削除する
        if (rowGroupList.size() == 1) {

            PowerfailMonitorUpdBilListRowGroup rowGroup = (PowerfailMonitorUpdBilListRowGroup) rowGroupList.get(0);

            if (rowGroup.getBillInfo().getBillId() == null) {

                // 行グループリストからレコードを削除
                IBaseTableRowGroup removeTarget = (IBaseTableRowGroup)rowGroupList.remove(0);
                // テーブルデータの削除
                visibleTable.removeTableRowGroup(removeTarget);
            }
        }

        // ソート用比較オブジェクトを設定
        visibleTable.setComparator(new PowerfailMonitorUpdBilListComparator());

        // 警報情報を検索
        for (int i = 0; i < billInfoList.size(); i++) {

            // 追加・更新フラグ 「true：更新」「false：追加」
            boolean addUpdFlg = false;

            // 行グループリストを検索し更新
            for (int j = 0; j < rowGroupList.size(); j++) {

                // 行グループを取得
                final PowerfailMonitorUpdBilListRowGroup rowGroup =
                    (PowerfailMonitorUpdBilListRowGroup) rowGroupList.get(j);

                // 非同期警報のビルＩＤがテーブル側に存在すれば「更新」なければ「追加」
                if (billId.equals((rowGroup.getBillInfo()).getBillId())) {

                    // テーブルデータの更新
                    updateRowGroup((PowerfailMonitorUpdBilListBillInfo)billInfoList.get(i), rowGroup);
                    // 行グループリストを更新
                    rowGroupList.set(j, rowGroup);

                    if (MHH.isDebug()) {
                        MHH.debug("start : 停電監視更新ビル一覧：テーブル並び替え更新開始");
                    }

                    // 削除行のデータを取得
                    final IBaseTableRowGroup removeTarget = (IBaseTableRowGroup)rowGroupList.remove(j);

                    try {
                        // AWTイベントディスパッチスレッドで非同期的に実行
                        SwingUtilities.invokeAndWait(new Runnable() {
                            public void run() {

                                // テーブルデータの削除
                                visibleTable.removeTableRowGroup(removeTarget);
                                // ソートを行いながら行グループを追加
                                visibleTable.compareAdditionTableRowGroup(rowGroup);
                            }
                        });
                    } catch (InterruptedException e) {
                        // 対応する必要はありません
                    } catch (InvocationTargetException e) {
                        // 対応する必要はありません
                    }

                    if (MHH.isDebug()) {
                        MHH.debug("start : 停電監視更新ビル一覧：テーブル並び替え更新終了");
                    }

                    // 追加・更新フラグを更新に設定
                    addUpdFlg = true;
                    break;
                }
            }
            // 追加・更新フラグが追加の場合
            // テーブルのビルIDと非同期イベントで取得したビルIDが一致しなかった場合
            if (!addUpdFlg) {

                if (MHH.isDebug()) {

                    MHH.debug("start : 停電監視更新ビル一覧：テーブル並び替え追加開始");
                }

                // 警報情報より行グループを作成
                PowerfailMonitorUpdBilListRowGroup rowGroup =
                    new PowerfailMonitorUpdBilListRowGroup((PowerfailMonitorUpdBilListBillInfo)billInfoList.get(i));
                // ソートを行いながらテーブルに行グループを追加
                visibleTable.compareAdditionTableRowGroup(rowGroup);

                if (MHH.isDebug()) {

                    MHH.debug("end : 停電監視更新ビル一覧：テーブル並び替え追加終了");
                }
            }
        }
    }

    /**
     * <p>[概 要] イベントが通知されたときに最新の警報情報を指定行に更新します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param billInfo ビル情報
     * @param rowGroup 行グループ
     */
    private void updateRowGroup(
            PowerfailMonitorUpdBilListBillInfo billInfo,
            PowerfailMonitorUpdBilListRowGroup rowGroup
    ) {

        // 警報情報を設定
        rowGroup.setBillInfo(billInfo);

        // テーブル行の1行目
        FirstTableRow firstRow =
            (FirstTableRow) rowGroup.getTableRow(PowerfailMonitorUpdBilListRowGroup.FIRST_TABLE_ROW);

        // 行グループ1行目のセルスタイルを設定
        setFirstTableRowCellStyle(billInfo, firstRow);
    }

    /**
     * <p>[概 要] イベント取得データを行グループと比較し更新・追加をします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] データの更新または追加の比較です。</p>
     * @param alarmInfoList 警報情報リスト
     * @param items 停電確認イベントパラメータ
     */
    private void updateTableRowGroup(List alarmInfoList, PowerfailConfirmedItem[] items) {

        // 行グループリスト
        List rowGroupList = null;
        // 可視テーブル
        final BaseTable visibleTable = getVisibleTable();
        // 表示されているテーブルより行グループリストを取得
        rowGroupList = visibleTable.getSnapShotGroupRowList();

        // ソート用比較オブジェクトを設定
        visibleTable.setComparator(new PowerfailMonitorUpdBilListComparator());

        // 確認イベントの数を取得する
        int itemSize = items.length;
        // 行グループリストのサイズを取得
        int rowGroupSize = rowGroupList.size();
        // ビルID
        String billId = null;

        for (int i = 0; i < itemSize; i++) {

            // ビルID
            billId = items[i].getBillId();

            // 追加・更新フラグ 「true：更新」「false：追加」
            boolean addUpdFlg = false;

            // 行グループリストを検索し更新
            for (int j = 0; j < rowGroupSize; j++) {

                // 行グループを取得
                final PowerfailMonitorUpdBilListRowGroup rowGroup =
                    (PowerfailMonitorUpdBilListRowGroup) rowGroupList.get(j);

                // 非同期警報のビルＩＤがテーブル側に存在すれば「更新」なければ「追加」
                if (billId.equals((rowGroup.getBillInfo()).getBillId())) {

                    // テーブルデータの更新
                    updateRowGroup((PowerfailMonitorUpdBilListBillInfo)alarmInfoList.get(i), rowGroup);
                    // 行グループリストを更新
                    rowGroupList.set(j, rowGroup);

                    // 並び替え処理比較用行グループリストを取得
                    List sortAfterRowGroupList = visibleTable.getSnapShotGroupRowList();
                    // 並べ替え処理を実行
                    Collections.sort(sortAfterRowGroupList, new PowerfailMonitorUpdBilListComparator());
                    // 並び順が変わっている場合
                    if (!sortAfterRowGroupList.get(j).equals(rowGroupList.get(j))) {

                        if (MHH.isDebug()) {
                            MHH.debug("start : 停電監視：テーブル並び替え更新開始");
                        }

                        // カウンタ更新のためにテーブルデータを削除
                        final IBaseTableRowGroup removeTarget = (IBaseTableRowGroup)rowGroupList.remove(j);

                        try {
                            // AWTイベントディスパッチスレッドで非同期的に実行
                            SwingUtilities.invokeAndWait(new Runnable() {
                                public void run() {

                                    // テーブルデータの削除
                                    visibleTable.removeTableRowGroup(removeTarget);
                                    // ソートを行いながら行グループを追加
                                    visibleTable.compareAdditionTableRowGroup(rowGroup);
                                }
                            });
                        } catch (InterruptedException e) {
                            // 対応する必要はありません
                        } catch (InvocationTargetException e) {
                            // 対応する必要はありません
                        }

                        if (MHH.isDebug()) {
                            MHH.debug("start : 停電監視：テーブル並び替え更新終了");
                        }
                    }

                    // 追加・更新フラグを更新に設定
                    addUpdFlg = true;
                    break;
                }
            }
            // 追加・更新フラグが追加の場合
            // テーブルのビルIDと非同期イベントで取得したビルDが一致しなかった場合
            if (!addUpdFlg) {

                if (MHH.isDebug()) {

                    MHH.debug("start : 停電監視：テーブル並び替え追加開始");
                }

                // 警報情報より行グループを作成
                PowerfailMonitorUpdBilListRowGroup rowGroup =
                    new PowerfailMonitorUpdBilListRowGroup((PowerfailMonitorUpdBilListBillInfo)alarmInfoList.get(i));
                // ソートを行いながらテーブルに行グループを追加
                visibleTable.compareAdditionTableRowGroup(rowGroup);

                if (MHH.isDebug()) {

                    MHH.debug("end : 停電監視：テーブル並び替え追加終了");
                }
            }
        }
    }

    /**
     * <p>[概 要] テーブル更新時に行グループ1行目のセルスタイルを設定をします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param billInfo ビル情報
     * @param firstRow  行グループ1行目
     */
    private void setFirstTableRowCellStyle(
            PowerfailMonitorUpdBilListBillInfo billInfo,
            FirstTableRow firstRow
    ) {

        // セルスタイルを取得
        BaseCellStyle cellStyle = null;

        if (billInfo.getGenRestDisting() == GenRestDistingConstants.GENERATING) {

            // 発生中のセルスタイル設定
            cellStyle = PowerfailMonitorUpdBilListRowGroup.GEN_CELLSTYLE;
        } else {

            // 復旧のセルスタイル設定
            cellStyle = PowerfailMonitorUpdBilListRowGroup.REST_CELLSTYLE;
        }

        // セルスタイル設定
        firstRow.setCellStyleAt(cellStyle, PowerfailMonitorUpdBilListRowGroup.BILL_COL);
    }

    /**
     * <p>[概 要] イベント取得データを行グループと比較し削除します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] データの削除または変更なしの比較です。</p>
     * @param billId イベントパラメータのビルＩＤ
     */
    private void deleteTableRowGroup(String billId) {

        // 可視テーブル
        BaseTable visibleTable = getVisibleTable();
        // 停電監視更新ビル一覧機能で使用する警報情報
        PowerfailMonitorUpdBilListBillInfo billInfo;
        // 表示されているテーブルより行グループリストを取得
        List rowGroupList = visibleTable.getSnapShotGroupRowList();

        for (int i = 0; i < rowGroupList.size(); i++) {

            // 停電監視更新ビル一覧機能で使用する警報情報を取得
            billInfo = ((PowerfailMonitorUpdBilListRowGroup) rowGroupList.get(i)).getBillInfo();

            // ビルＩＤが同じ場合
            if (billId.equals(billInfo.getBillId())) {

                // 削除位置のデータを取得
                IBaseTableRowGroup removeTarget = (IBaseTableRowGroup)rowGroupList.remove(i);
                // テーブルデータの削除
                visibleTable.removeTableRowGroup(removeTarget);

                break;
            }
        }
        // データが０件の場合は更新ビル無しの行を追加する
        if (visibleTable.getSnapShotGroupRowList().size() == 0) {
            visibleTable.addTableRowGroup(
                    PowerfailMonitorUpdBilListRowGroup.createNoDataRowGroup());
        }
    }

    /**
     * <p>[概 要] イベント取得データを行グループと比較し削除します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] データの削除または変更なしの比較です。</p>
     * @param items 停電確認イベントパラメータ
     */
    private void deleteTableRowGroup(PowerfailConfirmedItem[] items) {

        // 可視テーブル
        BaseTable visibleTable = getVisibleTable();
        // 停電監視機能で使用する警報情報
        PowerfailMonitorUpdBilListBillInfo billInfo;
        // 表示されているテーブルより行グループリストを取得
        List rowGroupList = visibleTable.getSnapShotGroupRowList();
        // 確認イベントの数を取得する
        int itemSize = items.length;
        // ビルID
        String billId = null;

        for (int i = 0; i < itemSize; i++) {

            // ビルID
            billId = items[i].getBillId();

            // 行グループリストのサイズを取得
            int rowGroupListSize = rowGroupList.size();
            for (int j = 0; j < rowGroupListSize; j++) {

                // 停電監視機能で使用する警報情報を取得
                billInfo = ((PowerfailMonitorUpdBilListRowGroup) rowGroupList.get(j)).getBillInfo();

                // ビルＩＤが同じ場合
                if (billId.equals(billInfo.getBillId())) {

                    // 行グループリストからレコードを削除
                    IBaseTableRowGroup removeTarget = (IBaseTableRowGroup)rowGroupList.remove(j);
                    // テーブルデータの削除
                    visibleTable.removeTableRowGroup(removeTarget);

                    break;
                }
            }
        }

        // 表示する行がなくなった場合、「更新対象のビルは存在しません」の行を追加する
        if (rowGroupList.size() == 0) {
            visibleTable.addTableRowGroup(PowerfailMonitorUpdBilListRowGroup.createNoDataRowGroup());
        }
    }

    /**
     * <p>[概 要] 画面終了フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newFrameEndFlg 画面終了フラグ
     */
    void setFrameEndFlag(boolean newFrameEndFlg) {
        frameEndFlag = newFrameEndFlg;
    }

    /**
     * <p>[概 要] エラーダイアログを表示します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param messageId メッセージ ID
     */
    private void showErrorDialog(String messageId) {

        // エラーダイアログを表示
        dialog = MonitoringDialog.createDialog(this,
                FUNCTION_NAME,
                null,
                DialogConstants.BUTTON_KIND_OK,
                DialogConstants.MESSAGE_KIND_ERROR,
                messageId);

        // エラーダイアログを表示
        dialog.showDialog();
    }

    /**
     * <p>[概 要] システム異常ログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param messageId メッセージ ID
     * @param exception 例外
     */
    private void writeFatalErroLog(String messageId, Exception exception) {

        // システム異常ログを出力
        FatalErrorLogHelper logHelper = new FatalErrorLogHelper();
        logHelper.setExecutorName(FUNCTION_NAME);
        logHelper.setUserId((ClientCommonInfo.getInstance()).getUserId());
        logHelper.setMessageId(messageId);
        logHelper.setException(exception);
        logHelper.writeLog();
    }
}

/*
 * $Log: PowerfailMonitorUpdBilListCL.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */
