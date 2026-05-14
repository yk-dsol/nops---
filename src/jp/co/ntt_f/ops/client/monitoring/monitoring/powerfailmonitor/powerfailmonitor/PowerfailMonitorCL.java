package jp.co.ntt_f.ops.client.monitoring.monitoring.powerfailmonitor.powerfailmonitor;

import java.awt.Color;
// CW22-0230SI 追加開始
import java.awt.Dimension;
import java.awt.Toolkit;
// CW22-0230SI 追加終了
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
// IV-V1-2-3 追加行
import java.awt.event.MouseEvent;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
// IV-V1-2-1 追加行
import java.util.Calendar;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
// IV-V1-2-1 追加開始
import java.util.HashMap;
import java.util.Map;
import java.util.TreeMap;
// IV-V1-2-1 追加終了
import javax.swing.BorderFactory;
import javax.swing.SwingUtilities;
import javax.swing.WindowConstants;
// IV-V1-2-1 追加開始
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JViewport;
import javax.swing.border.LineBorder;
import javax.swing.table.TableColumnModel;
// IV-V1-2-1 追加終了
import jp.co.ntt_f.ops.base.util.log.FatalErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.client.base.control.ClientCommonInfo;
import jp.co.ntt_f.ops.client.base.gui.adapter.CloseButtonActionAdapter;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseButton;
// IV-V1-2-1 変更行
// import jp.co.ntt_f.ops.client.base.gui.widgets.BaseCellStyle;
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.BaseCellStyle;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseFocusTraversalPolicy;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseLabel;
import jp.co.ntt_f.ops.client.base.gui.widgets.BasePanel;
// IV-V1-2-1 変更開始
// import jp.co.ntt_f.ops.client.base.gui.widgets.BaseTable;
// import jp.co.ntt_f.ops.client.base.gui.widgets.BaseTableCellInfo;
// import jp.co.ntt_f.ops.client.base.gui.widgets.IBaseTableRowGroup;
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.BaseTable;
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.IBaseTableRowGroup;
// IV-V1-2-1 変更終了
// IV-V1-2-1 追加開始
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.IBaseTableRow;
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.BaseTableDataModel;
// IV-V1-2-1 追加終了
import jp.co.ntt_f.ops.client.base.util.ClientUtil;
// IV-V1-2-1 削除行
// import jp.co.ntt_f.ops.client.base.util.ComUtilException;
import jp.co.ntt_f.ops.client.base.util.ExcelHelperException;
import jp.co.ntt_f.ops.client.base.util.FontFactory;
// IV-V1-2-1 追加行
import jp.co.ntt_f.ops.client.base.util.GraphicsUtil;
import jp.co.ntt_f.ops.client.common.constants.BaseColorConstants;
import jp.co.ntt_f.ops.client.common.constants.DialogConstants;
import jp.co.ntt_f.ops.client.common.constants.ScreenColorConstants;
import jp.co.ntt_f.ops.client.common.transitioncontrol.AlreadyCreatedException;
import jp.co.ntt_f.ops.client.common.transitioncontrol.FrameFactory;
import jp.co.ntt_f.ops.client.common.transitioncontrol.TransitionException;
import jp.co.ntt_f.ops.client.monitoring.monitoring.base.AbstractAsyncFrame;
import jp.co.ntt_f.ops.client.monitoring.monitoring.base.AsyncPowerfailEventParameters;
// IV-V1-2-1 変更行
// import jp.co.ntt_f.ops.client.monitoring.monitoring.base.IDoubleBufferedTableOwner;
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.IDoubleBufferedTableOwner;
import jp.co.ntt_f.ops.client.monitoring.monitoring.base.IMonitoringEventParameters;
import jp.co.ntt_f.ops.client.monitoring.monitoring.base.MonitoringDialog;
import jp.co.ntt_f.ops.client.monitoring.monitoring.base.MonitoringEvent;
import jp.co.ntt_f.ops.client.monitoring.monitoring.base.PowerfailConfirmedEventParameters;
import jp.co.ntt_f.ops.client.monitoring.monitoring.base.PowerfailConfirmedItem;
import jp.co.ntt_f.ops.client.monitoring.monitoring.base.StateChangePowerfailEventParameters;
import jp.co.ntt_f.ops.client.monitoring.monitoring.base.TokuteiFlgEventParameters;
import jp.co.ntt_f.ops.client.monitoring.monitoring.common.CommonAlarmTermKindInfo;
import jp.co.ntt_f.ops.client.monitoring.monitoring.common.DoubleBufferingJuge;
import jp.co.ntt_f.ops.client.monitoring.monitoring.common.FunctionNumCheck;
import jp.co.ntt_f.ops.client.monitoring.monitoring.common.constants.GenRestDistingConstants;
import jp.co.ntt_f.ops.client.monitoring.monitoring.commonitormanage.commonitormanage.AlarmCacheException;
import jp.co.ntt_f.ops.client.monitoring.monitoring.commonitormanage.commonitormanage.AlarmCacheManager;
import jp.co.ntt_f.ops.client.monitoring.monitoring.commonitormanage.commonitormanage.AlarmInfo;
// IV-V1-2-3 追加開始
import jp.co.ntt_f.ops.client.monitoring.monitoring.commonitormanage.commonitormanage.BillInfo;
import jp.co.ntt_f.ops.client.monitoring.monitoring.commonitormanage.commonitormanage.EquipOpeStatInfo;
import jp.co.ntt_f.ops.client.monitoring.monitoring.commonitormanage.commonitormanage.IAlarmInfoFinder;
import jp.co.ntt_f.ops.client.monitoring.monitoring.commonitormanage.commonitormanage.UdgenAlarmInfo;
// IV-V1-2-3 追加終了
import jp.co.ntt_f.ops.client.monitoring.monitoring.commonitormanage.commonitormanage.MonitoringScreenManager;
import jp.co.ntt_f.ops.client.monitoring.monitoring.powerfailmonitor.powerfailmonitor.PowerfailMonitorRowGroup.FirstTableRow;
import jp.co.ntt_f.ops.client.monitoring.monitoring.powerfailmonitor.powerfailmonitorupdbillist.PowerfailMonitorUpdBilListCL;
import jp.co.ntt_f.ops.client.monitoring.monitoring.powerfailmonitor.powerfailmonitorupdbillist.PowerfailMonitorUpdBilListCP;
import jp.co.ntt_f.ops.client.support.general.sort.framelesssort.FramelessSortCL;
import jp.co.ntt_f.ops.client.support.general.sort.framelesssort.FramelessSortCP;
import jp.co.ntt_f.ops.client.support.general.sort.framelesssort.ICallBackFramelessSort;
import jp.co.ntt_f.ops.common.constants.EngineFlgConstants;
import jp.co.ntt_f.ops.common.constants.MainDuringTrblFlagConstants;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.common.constants.TokuteiFlgConstants;
// IV-V1-2-3 追加開始
import jp.co.ntt_f.ops.common.constants.EngBatSbtCdConstants;
import jp.co.ntt_f.ops.common.constants.TikiTansiSbtCdConstants;
// IV-V1-2-3 追加終了
import jp.co.ntt_f.ops.message.cs.monitoring.powerfailmonitor.powerfailerase.PowerfailEraseDetailBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
// IV-V1-2-1 削除行
// import com.klg.jclass.table.JCCellRange;
// import com.klg.jclass.table.JCTableEnum;
// IV-V1-2-1 削除終了

/**
 * <p>[概 要] 設備監視システム 停電監視機能の画面です。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] JDK 21.0.8, Raspberry 1.4.1</p>
 * <p>[履 歴] 2007/01/16 v2_2-18 新規</p>
 * <p>[履 歴] 2007/03/08 CW22-0095SI 対応。</p>
 * <p>[履 歴] 2007/03/08 CW22-0129SI 修正。</p>
 * <p>[履 歴] 2007/03/08 CW22-0128SI 修正。</p>
 * <p>[履 歴] 2007/03/24 CW22-0230SI 修正。</p>
 * <p>[履 歴] 2007/03/24 CW22-0223SI 修正。
 *            2007/09/18 v3_1-99 変更
 *            2007/11/30 v3_2-365 変更
 *            2008/03/17 CW32-0361SI 変更
 *            2013/02/21 CWII-1831 修正。
 *            2026/02/25 IV-V1-2-1 変更
 *            2026/03/23 IV-V1-2-3 変更</p>
 * <p>Copyright(c) 2007,2027 NTT Anode Energy Corporation. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2007/01/16 原口 雅則 初版
 * @author 2007/03/08 重井 真 CW22-0095SI 故障対応
 * @author 2007/03/08 浅野 智博 CW22-0129SI バグ修正
 * @author 2007/03/08 浅野 智博 CW22-0128SI バグ修正
 * @author 2007/03/24 浅野 智博 CW22-0230SI バグ修正
 * @author 2007/03/24 浅野 智博 CW22-0223SI バグ修正
 * @author 2007/09/18 方 頴慧 v3_1-99 変更
 * @author 2007/11/30 方 頴慧 v3_2-365 変更
 * @author 2008/03/17 方 頴慧 CW32-0361SI 修正
 * @author 2013/02/21 水野 陽一 CWII-1831 修正
 * @author 2026/02/25 石井 大樹 IV-V1-2-1 変更
 * @author 2026/03/23 石井 大樹 IV-V1-2-3 変更
 */
public final class PowerfailMonitorCL extends AbstractAsyncFrame
    implements ICallBackFramelessSort, IDoubleBufferedTableOwner {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: PowerfailMonitorCL.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * 機能 ID に停電監視の画面ID を設定します。
     */
    public static final String FUNCTION_ID = "A280100";

    /**
     * 機能名に停電監視の画面名を設定します。
     */
    public static final String FUNCTION_NAME = "停電監視";

    /**
     * デバッグログを出力するための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
    .getMessageHandlingHelper(PowerfailMonitorCL.class);

    /**
     * 停電発生中テキストです。
     */
    private static final String POWERFAIL_BILL_COUNT = "停電発生中ビル数： ";

    /**
     * テーブルカラムヘッダーのカラムの幅です。
     */
    private static final int[] TABLE_COLUMN_WIDTH = {
        // 更新
        40,
        // 県域
        126,
        // ビル
        180,
        //v3_2-365 追加開始
        // 特異情報
        34,
        //v3_2-365 追加終了
        // 受電形態
        34,
        // 入局
        20,
        // 業拡
        20,
        // 初回発生日時
        70,
        // 回数
        52,
        // 発生日時
        68,
        // 復旧日時
        68,
        // 経過時間
        64,
        // 累積経過時間
        64,
        // 台数
        20,
        // 運転
        20,
        // 故障
        20,
        // 運転可能時間
        60,
        // 蓄電池放電残時間
        60
    };

    // IV-V1-2-1 追加開始
    /**
     * ヘッダーテーブルです
     */
    private BaseTable headerTable = null;

    /**
     * スクロールペインです
     */
    private JScrollPane sPane = null;

    /**
     * ヘッダースクロールペインです
     */
    private JScrollPane sPaneHeader = null;
    // IV-V1-2-1 追加終了

    /**
     * コマンドボタンのＸ座標です。
     */
    private static final int[] BUTTON_POS_X = {10, 125, 240, 355};

    /**
     * スクロールバーの幅です。
     */
    private static final int WIDTH_SCROLL_BAR = 19;

    /**
     * テーブルの幅のマージンです。
     */
    private static final int WIDTH_MARGIN = 19;
    //v3_2-365 変更行
    /**
     * 監視端末での横最大サイズです。
     */
    //private static final int MAX_FRAME_WIDTH_TERMINAL = 1024;
    private static final int MAX_FRAME_WIDTH_TERMINAL = 1058;

    /**
     * お客様端末での横最大サイズです。
     */
    private static final int MAX_FRAME_WIDTH_CUSTOMER = 784;

    /**
     * ファイル出力に失敗した際に使用するメッセージ ID です。
     */
    private static final String ID_OUTPUT_ERROR = "CZ00112";

    /**
     * システムエラーの際に使用するメッセージ ID です。 ( クライアント側 )
     */
    private static final String ID_SYSTEM_ERROR = "CZ00102";

    /**
     * システムエラーの場合に出力する異常ログのメッセージＩＤです。
     */
    private static final String ID_SYSTEM_ERROR_LOG = "LZ00104";

    /**
     * このクラスの唯一のインスタンスです。
     */
    private static final PowerfailMonitorCL thisInstance;
    static {
        int width = MAX_FRAME_WIDTH_TERMINAL;
        if (ClientCommonInfo.getInstance().isCustomerUser()) {
            width = MAX_FRAME_WIDTH_CUSTOMER;
        }
        thisInstance = new PowerfailMonitorCL(width);
    }

    /**
     * テーブルの最大幅です。
     */
    private int tableMaximumWidth = NullValueConstants.INT_NULL;

    /**
     * マウスアダプターです。
     */
    private PowerfailMonitorMouseAdapter mouseAdapter = new PowerfailMonitorMouseAdapter(this);

    /**
     * マウスモーションアダプタです。
     */
    private PowerfailMonitorMouseMotionAdapter mouseMotionAdapter = new PowerfailMonitorMouseMotionAdapter();

    /**
     * メインパネルです。
     */
    private BasePanel panelMain = null;

    /**
     * ヘッダーパネルです。
     */
    private BasePanel panelHeader = null;

    /**
     * フッターパネルです。
     */
    private BasePanel panelFooter = null;

    /**
     * ダイアログです。
     */
    private MonitoringDialog dialog = null;

    /**
     * 画面終了フラグです。
     */
    private boolean frameEndFlag = false;

    /**
     * 更新ビル表示ボタンです。
     */
    private BaseButton buttonUpdateBilList = null;

    /**
     * 並べ替えボタンです。
     */
    private BaseButton buttonSort = null;

    /**
     * 印刷ボタンです。
     */
    private BaseButton buttonPrint = null;

    /**
     * 閉じるボタンです。
     */
    private BaseButton buttonClose = null;

    /**
     * 停電監視画面テーブルです。
     */
    private BaseTable tablePowerfailMonitor = null;

    /**
     * 停電監視画面バッファーテーブルです。
     */
    private BaseTable bufferTablePowerfailMonitor = null;

    /**
     * 凡例ラベルです。
     */
    private BaseLabel labelNotesNoUpdate = null;

    /**
     * 凡例ラベルです。
     */
    private BaseLabel labelNotesBackground = null;

    /**
     * 背景色用ラベルです。
     */
    private BaseLabel labelBackground = null;

    /**
     * ビル数ラベルです。
     */
    private BaseLabel labelBillNum = null;

    /**
     * 並べ替え条件入力画面です。
     */
    private FramelessSortCL framelessSortCL = null;

    /**
     * 所有者／並べ替え条件入力画面間の遷移パラメータ情報です。
     */
    private FramelessSortCP framelessSortCP = null;

    /**
     * 画面の受取パラメータです。
     */
    private PowerfailMonitorCP cp = null;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param width 画面の最大幅
     */
    private PowerfailMonitorCL(int width) {

        // IV-V1-2-1 変更行
        //super(123, 102, width);
        super(123, 102, width + GraphicsUtil.WINDOW_MARGIN_LEFT + GraphicsUtil.WINDOW_MARGIN_RIGHT);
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
        // 位置とサイズを設定
        //CW22-0095SI 削除行
        //this.setBounds(ClientUtil.getKeepRectangle(FUNCTION_ID, 1024, 586));
        // コンテントペインを設定
        this.setContentPane(getPanelMain());
        // デフォルト動作を「何も行わない」に設定
        super.setDefaultCloseOperation(WindowConstants.DO_NOTHING_ON_CLOSE);
        // ボタンの位置を設定
        setButtonLocation();
        // フォーカスオーダ設定
        BaseFocusTraversalPolicy order = getFocusOrder();
        // フォーカストラヴァーサルポリシーをフレームに設定
        this.setFocusTraversalPolicy(order);
    }

    /**
     * <p>[概 要] ボタンの位置を再設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void setButtonLocation() {

        int index = 0;

        // お客様端末以外は再設定の必要がないので処理しない
        if (!ClientCommonInfo.getInstance().isCustomerUser()) {
            return;
        }

        // 「更新ビル表示」ボタン
        if (getButtonUpdateBilList().isVisible()) {
            getButtonUpdateBilList().setLocation(BUTTON_POS_X[index++], 5);
        }
        // 「印刷ボタン」は常に非表示
        // 「並べ替え」ボタンは常に表示
        getButtonSort().setLocation(BUTTON_POS_X[index++], 5);
        // 「閉じる」ボタンは常に表示
        getButtonClose().setLocation(BUTTON_POS_X[index++], 5);
    }

    /**
     * <p>[概 要] フォーカストラヴァーサルポリシーを生成し返却します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return フォーカストラヴァーサルポリシー
     */
    private BaseFocusTraversalPolicy getFocusOrder() {

        // フォーカストラヴァーサルポリシーを生成
        BaseFocusTraversalPolicy order = new BaseFocusTraversalPolicy();
        if (getButtonUpdateBilList().isVisible()) {
            // 「更新ビル表示」ボタンをフォーカスオーダ次に設定
            order.addOrderComponent(getButtonUpdateBilList());
        }
        if (getButtonPrint().isVisible()) {
            // 「印刷ボタン」をフォーカスオーダー次に設定
            order.addOrderComponent(getButtonPrint());
        }
        // 「並べ替えボタン」をフォーカスオーダー次に設定
        order.addOrderComponent(getButtonSort());
        // 「閉じるボタン」をフォーカスオーダー次に設定
        order.addOrderComponent(getButtonClose());

        return order;
    }

    /**
     * <p>[概 要] ダイアログのボタン押下結果を受けます。</p>
     * <p>[詳 細] 何も行いません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param answer ボタン押下結果
     */
    public void receiveDialogAnswer(int answer) {

        // 画面終了フラグが終了の場合
        if (isFrameClosed()) {

            // 閉じる実行処理
            closeActionPerformed();
        }

        // 上記以外は何もしない
        return;
    }

    /**
     * <p>[概 要] 画面を閉じます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public void closeActionPerformed() {

        if (MHH.isDebug()) {
            MHH.debug("画面終了されます");
        }

        if (this.getButtonClose().isEnabled()) {

            // 監視画面管理情報より停電監視画面を削除
            MonitoringScreenManager.getInstance().removeAlarmListener(FUNCTION_ID);

            // フレームを破棄
            dispose();
        }
    }

    /**
     * <p>[概 要] このクラスの唯一のインスタンスを返します。</p>
     * <p>[詳 細] 特に有りません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 唯一のインスタンス
     */
    public static PowerfailMonitorCL getInstance() {

        return thisInstance;
    }

    /**
     * <p>[概 要] 画面を終了するかどうかを返します。</p>
     * <p>[詳 細] ダイアログのボタン押下結果を受けた際に使用します。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 画面を終了するなら true、そうでなければ false
     */
    private boolean isFrameClosed() {

        return frameEndFlag;
    }

    /**
     * <p>[概 要] 画面終了フラグを設定します。</p>
     * <p>[詳 細] OK ボタンのダイアログを生成する際に設定します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newFrameEndFlag 画面終了フラグ
     */
    void setFrameEndFlag(boolean newFrameEndFlag) {

        this.frameEndFlag = newFrameEndFlag;
    }

    /**
     * <p>[概 要] メインパネルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return メインパネル
     */
    private BasePanel getPanelMain() {
        if (panelMain == null) {

            panelMain = new BasePanel();
            panelMain.setLayout(null);
            panelMain.add(getPanelHeader(), null);
            // IV-V1-2-1 削除開始
            // panelMain.add(getTablePowerfailMonitor(), null);
            // panelMain.add(getBufferTablePowerfailMonitor(), null);
            // IV-V1-2-1 削除終了
            panelMain.add(getPanelFooter(), null);

            // IV-V1-2-1 追加開始
            // ヘッダーテーブル用のスクロールペインを生成
            if (sPaneHeader == null) {
                sPaneHeader = new JScrollPane(JScrollPane.VERTICAL_SCROLLBAR_NEVER, JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);
                sPaneHeader.setLocation(5, 35);
                sPaneHeader.setSize(1033, 60);
                sPaneHeader.setViewport(new JViewport());
                sPaneHeader.getViewport().setBackground(BaseColorConstants.BACK_WIDGETS);
                sPaneHeader.setBorder(new LineBorder(Color.BLACK, 0));
                sPaneHeader.setVisible(true);

                headerTable = createTable();
                // ヘッダテーブルにはデータ行は入れない
                IBaseTableRowGroup columnHeader = PowerfailMonitorRowGroup.createColumnHeader();
                headerTable.setColumnHeader(columnHeader);

                sPaneHeader.setViewportView(headerTable);
                panelMain.add(sPaneHeader, null);
            }

            // 本体テーブル用のスクロールペインを生成
            if (sPane == null) {
                sPane = new JScrollPane(JScrollPane.VERTICAL_SCROLLBAR_ALWAYS, JScrollPane.HORIZONTAL_SCROLLBAR_AS_NEEDED);
                sPane.setLocation(5, 94);
                sPane.setSize(1038, 388);
                sPane.setViewport(new JViewport());
                sPane.getViewport().setBackground(BaseColorConstants.BACK_WIDGETS);
                sPane.setBorder(new LineBorder(Color.BLACK, 0));
                sPane.setVisible(true);
                panelMain.add(sPane, null);
            }

            // テーブル作成
            getTablePowerfailMonitor();
            // バッファテーブル作成
            getBufferTablePowerfailMonitor();

            // 初期は表示用テーブルをviewportへ
            sPane.setViewportView(tablePowerfailMonitor);
            // IV-V1-2-1 追加終了

            // コンテントペインコンポーネントリスナーを生成
            PowerfailMonitorComponentAdapter cpca = new PowerfailMonitorComponentAdapter(this);
            // 描画する領域の高さを設定
            cpca.setViewHeight(550);
            // ヘッダ区画の高さを設定
            cpca.setHeaderHeight(35);
            // リサイズコンポネント区画の最低描画の高さを設定
            cpca.setMinimumResizeHeight(102);
            // フッタ区画の高さを設定
            cpca.setFooterHeight(35);
            // IV-V1-2-1 削除開始
            // //停電監視テーブルのリサイズと再配置するコンポーネントを登録
            // cpca.addResizeComponent(tablePowerfailMonitor);
            // //停電監視バッファーテーブルのリサイズと再配置するコンポーネントを登録
            // cpca.addResizeComponent(bufferTablePowerfailMonitor);
            // IV-V1-2-1 削除終了
            // 再配置するコンポーネントを登録(再配置のみでリサイズしない)
            cpca.addRelocationComponent(getPanelFooter());

            // メインパネルにコンテントペインコンポーネントリスナーを登録
            panelMain.addComponentListener(cpca);
        }
        return panelMain;
    }

    /**
     * <p>[概 要] ヘッダパネルを生成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ヘッダパネル
     */
    private BasePanel getPanelHeader() {

        if (panelHeader == null) {

            panelHeader = new BasePanel();
            panelHeader.setLocation(0, 0);
            panelHeader.setSize(1024, 30);
            panelHeader.setLayout(null);
            panelHeader.add(getButtonUpdateBilList(), null);
            panelHeader.add(getButtonPrint(), null);
            panelHeader.add(getButtonSort(), null);
            panelHeader.add(getButtonClose(), null);
        }

        return panelHeader;
    }

    /**
     * <p>[概 要] フッタパネルを生成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return フッタパネル
     */
    private BasePanel getPanelFooter() {

        if (panelFooter == null) {

            panelFooter = new BasePanel();
            panelFooter.setLocation(0, 520);
            panelFooter.setSize(1000, 30);
            panelFooter.setLayout(null);
            panelFooter.add(getLabelBillNum(), null);
            panelFooter.add(getLabelNotesNoUpdate(), null);
            panelFooter.add(getLabelBackground(), null);
            panelFooter.add(getLabelNotesBackground(), null);
        }

        return panelFooter;
    }

    /**
     * <p>[概 要] 停電監視受取パラメータを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param powerfailMonitorCP 停電監視受取パラメータ
     */
    public void receiveParentParameter(
                    PowerfailMonitorCP powerfailMonitorCP) {

        this.cp = powerfailMonitorCP;

        if (MHH.isDebug()) {
            MHH.debug("停電監視受取パラメータ[" + cp.toString() + "]");
        }
    }

    /**
     * <p>[概 要] 画面の初期要求処理を行います。</p>
     * <p>[詳 細] イベントスレッドをスタートさせます。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newCp 画面受取パラメータ
     */
    private void displayPowerfailMonitorCL(PowerfailMonitorCP newCp) {

        // パラメータを設定
        this.cp = newCp;

        // 画面終了フラグを終了に設定
        setFrameEndFlag(true);

        // 警報キャッシュへ初期読み込みを行うスレッドを生成
        PowerfailMonitorFrameInitThread thread =
            new PowerfailMonitorFrameInitThread(this);
        // 警報キャッシュへ初期読み込みを行うスレッドを開始
        thread.start();
    }

    /**
     * <p>[概 要] 停電監視画面表示処理を実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newCp 停電監視画面受取パラメータ
     */
    public void show(PowerfailMonitorCP newCp) {

        // 既に表示されている場合は前面に出す
        if (isVisible()) {

            // CW22-0128SI 追加開始
            // 現在の画面状態を取得する
            int state = getExtendedState();

            // 画面が最小化されている場合は元に戻す
            if ((state & ICONIFIED) != 0) {
                setExtendedState(state ^ ICONIFIED);
            }
            // CW22-0128SI 追加終了

            toFront();
        } else {

            // テーブルのヘッダを再設定
            setColumnHeader();

            //CW22-0095SI 追加開始
            // 画面位置と画面サイズを復元する
            //v3_2-365 変更行
            //setBounds(ClientUtil.getKeepRectangle(FUNCTION_ID, 1024, 586));
            // IV-V1-2-1 変更行
            //setBounds(ClientUtil.getKeepRectangle(FUNCTION_ID, 1058, 586));
            setBounds(ClientUtil.getKeepRectangle(FUNCTION_ID, 1058 + GraphicsUtil.WINDOW_MARGIN_LEFT + GraphicsUtil.WINDOW_MARGIN_RIGHT,
             586 + GraphicsUtil.WINDOW_MARGIN_TOP + GraphicsUtil.WINDOW_MARGIN_BOTTOM));
            //CW22-0095SI 追加終了

            // 画面可視化
            setVisible(true);
            // 停電監視画面初期表示処理実行
            displayPowerfailMonitorCL(newCp);

            // CWII-1831 修正開始
            // 停電監視画面の常時最前面化を行い最前面に表示
            this.setAlwaysOnTop(true);

            // 常時最前面化を解除
            this.setAlwaysOnTop(false);
            // CWII-1831 修正終了
        }
    }

    /**
     * <p>[概 要] 更新ビル表示ボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 並び替えボタン
     */
    private BaseButton getButtonUpdateBilList() {

        if (buttonUpdateBilList == null) {
            buttonUpdateBilList = new BaseButton();
            buttonUpdateBilList.setLocation(10, 5);
            buttonUpdateBilList.setText("更新ビル表示");

            // お客様端末で確認権限無しの場合は非表示
            if ((ClientCommonInfo.getInstance().isCustomerUser())
                    && (!FunctionNumCheck.getInstance().isAlarmConfirmCheck())) {
                buttonUpdateBilList.setVisible(false);
            }

            buttonUpdateBilList.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {
                    buttonUpdateBilListActionPerformed();
                }
            });
        }
        return buttonUpdateBilList;
    }

    /**
     * <p>[概 要] 更新ビル一覧ボタンを押下すると呼び出されます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void buttonUpdateBilListActionPerformed() {

        PowerfailMonitorUpdBilListCL frame = null;

        try {
            PowerfailMonitorUpdBilListCP listCp = new PowerfailMonitorUpdBilListCP();
            frame = (PowerfailMonitorUpdBilListCL) FrameFactory
                .createOrShow(this, PowerfailMonitorUpdBilListCL.class, listCp);
        } catch (AlreadyCreatedException e1) {
            // 他で既に開かれている。
            return;
        } catch (TransitionException e1) {
            // ログ出力、ダイアログ表示は共通部品で実施。
            return;
        }
        frame.displayPowerfailMonitorUpdBilListCL();
        frame.setVisible(true);
    }

    /**
     * <p>[概 要] 並び替えボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 並び替えボタン
     */
    private BaseButton getButtonSort() {

        if (buttonSort == null) {

            buttonSort = new BaseButton();
            buttonSort.setLocation(240, 5);
            buttonSort.setText("並べ替え");
            buttonSort.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {

                    try {

                        // 並べ替え実行処理
                        buttonSortActionPerformed();
                    } catch (Exception exception) {

                        // システム異常ログを出力
                        writeFatalErroLog(ID_SYSTEM_ERROR_LOG, exception);

                        // 画面終了フラグを終了に設定
                        setFrameEndFlag(true);

                        // エラーダイアログを表示
                        showErrorDialog(ID_SYSTEM_ERROR);
                    }
                }
            });
        }
        return buttonSort;
    }

    /**
     * <p>[概 要] 並べ替えボタンを押下すると呼び出されます。</p>
     * <p>[詳 細] 遷移パラメータ情報を生成し、並べ替え画面に渡します。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void buttonSortActionPerformed() {

        // 並べ替え条件の組み立て
        PowerfailMonitorSortCondition sortCondition = PowerfailMonitorSortCondition.getInstance();

        // 並べ替え条件入力画面を生成
        framelessSortCL = new FramelessSortCL(this, (ArrayList) sortCondition.getSortOrder(), true);

        // CW22-0230SI 追加開始
        // 並べ替え条件入力画面の位置を設定
        // スクリーンサイズ取得
        Dimension dim = Toolkit.getDefaultToolkit().getScreenSize();
        // 並べ替え画面のサイズを差し引いた最右の位置を算出
        int maxWidth = dim.width - framelessSortCL.getWidth();
        // 並べ替え画面のサイズを差し引いた最下の位置を算出
        int maxHeight = dim.height - framelessSortCL.getHeight();
        // 並べ替え画面の表示位置を「並べ替え」ボタンの右下に設定
        // ＝ 停電監視画面の左端の画面上での相対座標
        //    ＋ 「並べ替え」ボタンの左端の停電監視画面上での相対座標
        //    ＋ 「並べ替え」ボタンの幅
        //    ＋ 微調整分(ボタンの右端に揃える)
        int x = this.getX() + getButtonSort().getX() + getButtonSort().getWidth() + 2;
        // ＝ 停電監視画面の上端の画面上での相対座標
        //    ＋ 「並べ替え」ボタンの上端の停電監視画面上での相対座標
        //    ＋ 「並べ替え」ボタンの高さ
        //    ＋ タイトルバーの高さ
        //    ＋ 微調整分(テーブルヘッダにかかる位置まで下げる)
        int y = this.getY() + getButtonSort().getY() + getButtonSort().getHeight() + 34 + 8;

        // 並べ替え画面がスクリーンから、はみ出る場合は位置を補正
        if (maxWidth < x) {
            x = maxWidth;
        } else if (x < 0) {
            x = 0;
        }
        if (maxHeight < y) {
            y = maxHeight;
        } else if (y < 0) {
            y = 0;
        }
        framelessSortCL.setLocation(x, y);
        // CW22-0230SI 追加終了

        // 並べ替え条件入力画面を表示
        framelessSortCL.showDialog();
    }

    /**
     * <p>[概 要] 並べ替え条件入力画面から遷移パラメータ情報を受けます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newFramelessSortCP 並べ替え条件入力画面から受け取った遷移パラメータ情報
     * @param flag ボタン押下フラグ
     */
    public void callBackFramelessSort(FramelessSortCP newFramelessSortCP, boolean flag) {

        // キャンセルボタン押下時は何もしない
        if (!flag) {
            return;
        }

        // 前回の遷移パラメータ情報と同じ場合
        if (!newFramelessSortCP.hasChanged()) {

            return;
        }

        // 並べ替え条件入力画面から受け取った遷移パラメータ情報を設定
        this.framelessSortCP = newFramelessSortCP;
        List currentSortOrder = framelessSortCP.getCurrentSortOrder();

        PowerfailMonitorSortCondition.getInstance().setSortOrder(currentSortOrder);

        // 画面終了フラグを未終了に設定
        setFrameEndFlag(false);

        // 停電監視テーブルの更新を非同期で行う為のスレッドを生成
        PowerfailMonitorTableSortThread thread = new PowerfailMonitorTableSortThread(this);
        // 停電監視テーブルの更新を非同期で行う為のスレッドを開始
        thread.start();
    }

    /**
     * <p>[概 要] 停電監視テーブルを並べ替えます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newRowGroupList 停電監視機能で使用する行グループリスト
     */
    void sortPowerfailMonitorTable(List newRowGroupList) {

        // 表示されているテーブル
        final BaseTable visibleTable = getVisibleTable();
        // バッファテーブル
        final BaseTable bufferTable = getHiddenTable();

        // バッファテーブルに行グループを全て追加
        bufferTable.addTableRowGroups(newRowGroupList);

        try {
            // AWTイベントディスパッチスレッドで非同期的に実行
            SwingUtilities.invokeAndWait(new Runnable() {
                public void run() {
                    visibleTable.setVisible(false);
                    bufferTable.setVisible(true);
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
     * <p>[概 要] 印刷ボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 印刷ボタン
     */
    private BaseButton getButtonPrint() {

        if (buttonPrint == null) {

            buttonPrint = new BaseButton();
            buttonPrint.setLocation(125, 5);
            buttonPrint.setText("印刷");

            // お客様端末では非表示
            if (ClientCommonInfo.getInstance().isCustomerUser()) {
                buttonPrint.setVisible(false);
            }

            buttonPrint.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {

                    try {

                        // 印刷実行処理
                        buttonPrintActionPerformed();
                    } catch (Exception exception) {

                        // システム異常ログを出力
                        writeFatalErroLog(ID_SYSTEM_ERROR_LOG, exception);

                        // 画面終了フラグを終了に設定
                        setFrameEndFlag(true);

                        // エラーダイアログを表示
                        showErrorDialog(ID_SYSTEM_ERROR);
                    }
                }
            });
        }
        return buttonPrint;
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
            buttonClose.setLocation(355, 5);
            buttonClose.setText("閉じる");
            // 閉じるボタンのアダプター設定
            buttonClose.addActionListener(new CloseButtonActionAdapter(this));
        }
        return buttonClose;
    }

    /**
     * <p>[概 要] 凡例ラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 凡例ラベル
     */
    private BaseLabel getLabelNotesBackground() {

        if (labelNotesBackground == null) {
            labelNotesBackground = new BaseLabel();
            labelNotesBackground.setSize(37, 15);
            labelNotesBackground.setLocation(255, 5);
            labelNotesBackground.setText("背景色");
        }
        return labelNotesBackground;
    }

    /**
     * <p>[概 要] 凡例ラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 凡例ラベル
     */
    private BaseLabel getLabelNotesNoUpdate() {

        if (labelNotesNoUpdate == null) {
            labelNotesNoUpdate = new BaseLabel();
            labelNotesNoUpdate.setSize(200, 15);
            labelNotesNoUpdate.setLocation(345, 5);
            labelNotesNoUpdate.setText("の停電情報は情報更新できません");
        }
        return labelNotesNoUpdate;
    }

    /**
     * <p>[概 要] 凡例ラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 凡例ラベル
     */
    private BaseLabel getLabelBackground() {

        if (labelBackground == null) {
            labelBackground = new BaseLabel();
            labelBackground.setLocation(293, 5);
            labelBackground.setSize(50, 15);
            labelBackground.setOpaque(true);
            labelBackground.setBackground(ScreenColorConstants.BACK_MAIN_TRBL_LINE);
            labelBackground.setBorder(BorderFactory.createLineBorder(BaseColorConstants.FORE_WIDGETS));
        }
        return labelBackground;
    }

    /**
     * <p>[概 要] ビル数ラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビル数ラベル
     */
    private BaseLabel getLabelBillNum() {

        if (labelBillNum == null) {
            labelBillNum = new BaseLabel();
            labelBillNum.setLocation(5, 5);
            labelBillNum.setSize(160, 15);
            labelBillNum.setText(POWERFAIL_BILL_COUNT);
        }
        return labelBillNum;
    }

    /**
     * <p>[概 要] 停電監視テーブルを返します。</p>
     * <p>[詳 細] カラムヘッダーを生成します。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 停電監視テーブル
     */
    BaseTable getTablePowerfailMonitor() {

        if (tablePowerfailMonitor == null) {

            tablePowerfailMonitor = createTable();
            // テーブルのサイズと位置を設定
			// IV-V1-2-1 変更行
            // tablePowerfailMonitor.setLocation(5, 35);
            tablePowerfailMonitor.setLocation(0, 0);
            // テーブルを表示に設定
            tablePowerfailMonitor.setVisible(true);
        }
        return tablePowerfailMonitor;
    }

    /**
     * <p>[概 要] 停電監視バッファテーブルを返します。</p>
     * <p>[詳 細] カラムヘッダーを生成します。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 停電監視バッファテーブル
     */
    BaseTable getBufferTablePowerfailMonitor() {

        if (bufferTablePowerfailMonitor == null) {

            bufferTablePowerfailMonitor = createTable();
            // バッファテーブルのサイズと位置を設定
            // IV-V1-2-1 変更行
            // bufferTablePowerfailMonitor.setLocation(5, 35);
            bufferTablePowerfailMonitor.setLocation(0, 0);
            // バッファテーブルを非表示に設定
            bufferTablePowerfailMonitor.setVisible(false);
        }
        return bufferTablePowerfailMonitor;
    }

    /**
     * <p>[概 要] 停電監視画面テーブルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 一覧画面テーブル
     */
    private BaseTable createTable() {

        // IV-V1-2-1 削除行
        // BaseTable table = new BaseTable();

		// IV-V1-2-1 追加開始
        // テーブルのデータモデルを生成
        BaseTableDataModel model = new BaseTableDataModel();
        BaseTable table = new BaseTable(model, TABLE_COLUMN_WIDTH) {
        // ビル名称・資産管理会社名称特異情報項目セルにツールチップ設定処理
            @Override
            public String getToolTipText(MouseEvent e) {
                int row = rowAtPoint(e.getPoint());
                int col = columnAtPoint(e.getPoint());
        
                Object value = getValueAt(row,col);
                
                // テーブルからデータソースを取得
                BaseTableDataModel tableDataModel = getBaseTableDataModel();
                // マウスでポイントされたテーブル行のインスタンスを取得
                IBaseTableRow tableRowGroup = tableDataModel.getTableRowView(row);
                // 行が所属する行グループを取得
                IBaseTableRowGroup group = tableRowGroup.getTableRowGroup();
                
                // 蓄電池最短保持時間の詳細情報表示
                if (col == PowerfailMonitorRowGroup.DISCHARTIM_COL) {
                    // ツールチップ表示
                    String detail;
                    
                    // 最短保持時間表示有無判断
                    boolean isRowNotBlank = value != null && !value.toString().trim().isEmpty();
                    
                    try {
                        // 最短保持時間が表示されている場合
                        if(isRowNotBlank) {
                            detail = buildToolTipTable(group);
                            return detail;
                        }
                      
                    } catch (AlarmCacheException event) {
                        // 例外が存在しない場合及びインスタンスが InterruptedException 以外の場合
                        if (!(event.getCause() != null && event.getCause() instanceof InterruptedException)) {

                            // システム異常ログを出力
                            writeFatalErroLog(ID_SYSTEM_ERROR_LOG, event);

                            // 画面終了フラグを終了に設定
                            setFrameEndFlag(true);

                            // エラーダイアログを表示
                            showErrorDialog(ID_SYSTEM_ERROR);
                        }
                    }
                } else {
                    // ツールチップ非表示
                    setToolTipText(null);
                }
                
                // デフォルトのカーソルタイプを設定
                return super.getToolTipText(e);
            }
        };
        // IV-V1-2-1 追加終了


        // IV-V1-2-1 削除開始
        // // 垂直方向のスクロールバーは常に表示
        // table.setVertSBDisplay(JCTableEnum.SCROLLBAR_ALWAYS);
        // // テーブルの行の高さを42ピクセルで設定
        // table.setPixelHeight(JCTableEnum.ALL, 42);
        // // セルタイプを設定
        // table.getCellAreaHandler().setTableCellInfo(new BaseTableCellInfo());
        // // 枠線
        // table.setBorder(BorderFactory.createEtchedBorder());
        // // カラムヘッダーを生成
        // IBaseTableRowGroup columnHeader = PowerfailMonitorRowGroup.createColumnHeader();

        // // カラムヘッダのサイズを取得
        // int[] columnWidth = getTableWidth();

        // // 非表示のカラムがある場合があるので、テーブルサイズをリサイズ
        // int tableWidth = 0;
        // for (int i = 0; i < columnWidth.length; i++) {
        //     tableWidth += columnWidth[i];
        // }
        // table.setSize(tableWidth + WIDTH_SCROLL_BAR, 479);
        // tableMaximumWidth = tableWidth;

        // // テーブルにカラムヘッダーを設定
        // table.setColumnHeader(columnHeader, columnWidth);
        // //v3_2-365 変更開始
        // // テーブルのカラムヘッダーのスパン(マージ)を設定
        // //table.addSpannedRange(new JCCellRange(0, 0, 1, 0));
        // //table.addSpannedRange(new JCCellRange(0, 1, 1, 1));
        // //table.addSpannedRange(new JCCellRange(0, 2, 1, 2));
        // //table.addSpannedRange(new JCCellRange(0, 3, 1, 3));
        // //table.addSpannedRange(new JCCellRange(0, 4, 1, 4));
        // //table.addSpannedRange(new JCCellRange(0, 5, 1, 5));
        // //table.addSpannedRange(new JCCellRange(0, 6, 1, 6));
        // //table.addSpannedRange(new JCCellRange(0, 7, 1, 7));
        // //table.addSpannedRange(new JCCellRange(0, 8, 1, 8));
        // //table.addSpannedRange(new JCCellRange(0, 9, 1, 9));
        // //table.addSpannedRange(new JCCellRange(0, 10, 1, 10));
        // //table.addSpannedRange(new JCCellRange(0, 11, 1, 11));
        // //table.addSpannedRange(new JCCellRange(0, 12, 0, 15));
        // //table.addSpannedRange(new JCCellRange(0, 16, 1, 16));

        // table.addSpannedRange(new JCCellRange(0, 0, 1, 0));
        // table.addSpannedRange(new JCCellRange(0, 1, 1, 1));
        // table.addSpannedRange(new JCCellRange(0, 2, 1, 2));
        // table.addSpannedRange(new JCCellRange(0, 3, 1, 3));
        // table.addSpannedRange(new JCCellRange(0, 4, 1, 4));
        // table.addSpannedRange(new JCCellRange(0, 5, 1, 5));
        // table.addSpannedRange(new JCCellRange(0, 6, 1, 6));
        // table.addSpannedRange(new JCCellRange(0, 7, 1, 7));
        // table.addSpannedRange(new JCCellRange(0, 8, 1, 8));
        // table.addSpannedRange(new JCCellRange(0, 9, 1, 9));
        // table.addSpannedRange(new JCCellRange(0, 10, 1, 10));
        // table.addSpannedRange(new JCCellRange(0, 11, 1, 11));
        // table.addSpannedRange(new JCCellRange(0, 12, 1, 12));
        // table.addSpannedRange(new JCCellRange(0, 13, 0, 16));
        // table.addSpannedRange(new JCCellRange(0, 17, 1, 17));
        //v3_2-365 変更終了
        // IV-V1-2-1 削除終了
        // マウスアダプタを登録
        table.addMouseListener(mouseAdapter);
        // マウスモーションアダプタを登録
        table.addMouseMotionListener(mouseMotionAdapter);

        return table;
    }

    // IV-V1-2-3 追加開始
    /**
     * <p>[概 要] 蓄電池最短保持時間の詳細情報表示用HTMLテーブル文字列を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param group ビル状況一覧フィルタ機能で使用する行グループ
     * @return 詳細情報表示用HTMLテーブル文字列
     * @throws AlarmCacheException 
     */
    private String buildToolTipTable(IBaseTableRowGroup group) throws AlarmCacheException {
      
        // 詳細情報表示用HTMLテーブル文字列
        StringBuilder tooltip = new StringBuilder();
        
        PowerfailMonitorRowGroup rowGroup = (PowerfailMonitorRowGroup) group;
        PowerfailMonitorAlarmInfo alarmInfo = rowGroup.getAlarmInfo();

        // ビルＩＤ取得
        String bilId = alarmInfo.getBillId();

        // ビル情報を格納するリスト
        List billInfoList = new ArrayList();

        // 蓄電池最短保持時間の詳細情報表示処理で使用するビル情報取得処理のオブジェクトを生成
        PowerfailMonitorBillInfoCacheReader reader = new PowerfailMonitorBillInfoCacheReader();
        // ビル情報取得マネージャを取得
        AlarmCacheManager manager = AlarmCacheManager.getInstance();
        // ビル情報の取得処理を実行
        billInfoList = (List) manager.readCache(reader, bilId);
        BillInfo billInfo = (BillInfo) billInfoList.get(0);

        // ビル情報から設備運転状態情報を取得
        List equipOpeStatInfoList = new ArrayList();
        equipOpeStatInfoList = billInfo.getEquipOpeStatInfoList();

        // ビル情報から発生中警報情報を取得
        UdgenAlarmInfo udgenAlarmInfo = billInfo.getUdgenAlarmInfo();

        // 詳細情報表示用ＭＡＰを作成
        Map<Integer, PowerfailMonitorDetailInfo> detailInfomap = new HashMap<Integer, PowerfailMonitorDetailInfo>();

        // 詳細情報表示パラメータを作成
        PowerfailMonitorDetailInfo detailInfo = new PowerfailMonitorDetailInfo();

        int equipOpeStatInfoListCount = equipOpeStatInfoList.size();
      
        // 設備運転状態情報の数分ループを開始
        for (int i = 0; i < equipOpeStatInfoListCount; i++) {

            // 発生中警報情報の蓄電池放電中件数が0件以下の場合、以降の処理をスキップし、次のループ処理に移る
            if (udgenAlarmInfo.getAccumuDischgCnt() < 0) {
                continue;
            }

            // ビル情報から発生・復旧識別が発生かつ、地気端子種別が「蓄電池放電」の警報情報を取得
            List alarmInfoList = billInfo.findAlarmInfoList(new PowerfailMonitorTargetFinder());

            // 取得した警報情報の数分ループ処理を開始
            int alarmInfoListCount = alarmInfoList.size();
        
            for (int j = 0; j < alarmInfoListCount; j++) {

                // 警報情報
                AlarmInfo cacheAlarmInfo = (AlarmInfo) alarmInfoList.get(j);
          
                // 設備運転状態情報
                EquipOpeStatInfo equipOpeStatInfo = (EquipOpeStatInfo) equipOpeStatInfoList.get(i);

                // 警報情報の監視装置ＩＤと/設備運転状態情報の監視装置ＩＤが同じ場合
                if (cacheAlarmInfo.getSotiId().equals(equipOpeStatInfo.getSotiId())) {

                    // 設備運転状態情報のエンジン・蓄電池ＣＤが蓄電池（－４８Ｖ系）だった場合
                    if (equipOpeStatInfo.getEngbatsbtCd().equals(EngBatSbtCdConstants.BAT_48V)) {

                        // 設備運転状態情報の資産管理会社ＣＤが存在する場合
                        if (detailInfomap.containsKey(equipOpeStatInfo.getSSisnkaiCd())) {

                            // 設備運転状態情報の資産管理会社ＣＤをキーとして詳細情報表示パラメータを取得
                            detailInfo = detailInfomap.get(equipOpeStatInfo.getSSisnkaiCd());

                            // 詳細情報表示パラメータの最短保持時間(-48V)と設備運転状態情報の運転可能初期時間を比較し、運転可能初期時間の方が短かった場合
                            if (detailInfo.getMinHoldingTime48() > equipOpeStatInfo.getUntenImTm()) {

                                // 最短保持時間(-48V)を運転可能初期時間に上書きし、設備運転状態情報の資産管理会社ＣＤをキーとして詳細情報表示パラメータを上書きする。
                                detailInfo.setMinHoldingTime48(equipOpeStatInfo.getUntenImTm());
                                detailInfomap.put(equipOpeStatInfo.getSSisnkaiCd(), detailInfo);
                            }
                        } else {
                            // 詳細情報表示パラメータに現ループで処理している設備運転状態情報を設定
                            detailInfo.setSSisnkaiNm(equipOpeStatInfo.getsSisnkaiNm());
                            detailInfo.setMinHoldingTime48(equipOpeStatInfo.getUntenImTm());
                            detailInfomap.put(equipOpeStatInfo.getSSisnkaiCd(), detailInfo);
                        }
                    } else {
                        // 設備運転状態情報の資産管理会社ＣＤが存在する場合
                        if (detailInfomap.containsKey(equipOpeStatInfo.getSSisnkaiCd())) {

                            // 設備運転状態情報の資産管理会社ＣＤをキーとして詳細情報表示パラメータを取得
                            detailInfo = detailInfomap.get(equipOpeStatInfo.getSSisnkaiCd());

                            // 詳細情報表示パラメータの最短保持時間(その他)と設備運転状態情報の運転可能初期時間を比較し、運転可能初期時間の方が短かった場合
                            if (detailInfo.getMinHoldingTimeOth() > equipOpeStatInfo.getUntenImTm()) {

                                // 最短保持時間(その他)を運転可能初期時間に上書きし、設備運転状態情報の資産管理会社ＣＤをキーとして詳細情報表示パラメータを上書きする。
                                detailInfo.setMinHoldingTimeOth(equipOpeStatInfo.getUntenImTm());
                                detailInfomap.put(equipOpeStatInfo.getSSisnkaiCd(),detailInfo);
                            }
                        } else {
                            // 詳細情報表示パラメータに現ループで処理している設備運転状態情報を設定
                            detailInfo.setSSisnkaiNm(equipOpeStatInfo.getsSisnkaiNm());
                            detailInfo.setMinHoldingTimeOth(equipOpeStatInfo.getUntenImTm());
                            detailInfomap.put(equipOpeStatInfo.getSSisnkaiCd(), detailInfo);
                        }
                    }
                }
            }
            
            if(detailInfomap.isEmpty()) {
                continue;
            }

            // 詳細情報表示用ＭＡＰをキー（資産管理会社ＣＤ）の昇順にソート
            Map<Integer, PowerfailMonitorDetailInfo> sortedDetailInfomap = new TreeMap(detailInfomap);

            // 詳細情報表示用の表作成
            tooltip.append("<html>");
            tooltip.append("<table border='1' cellpadding='3' cellspacing='0'>");

            // 詳細情報表示用ＭＡＰの要素数分ループを開始
            for(PowerfailMonitorDetailInfo sortedDetailInfo : sortedDetailInfomap.values()) {
        
                 // 詳細情報表示パラメータの最短保持時間(-48V)の値が初期値以外の場合
                // 詳細情報表示用の表に行を追加し、1列目に詳細情報表示パラメータの資産管理会社名、2列目に「-48V」、3列目に詳細情報表示パラメータの最短保持時間(-48V)を設定する。
                if (sortedDetailInfo.getMinHoldingTime48() != NullValueConstants.INT_NULL) {
                    tooltip.append("<tr>");
                    tooltip.append("<td>").append(sortedDetailInfo.getSSisnkaiNm()).append("</td>");
                    tooltip.append("<td>-48V</td>");
                    // 運転可能初期時間がnullの場合は、"未設定"を表示する
                    tooltip.append("<td>").append(sortedDetailInfo.chgHhMmTime(sortedDetailInfo.getMinHoldingTime48())).append("</td>");
                    tooltip.append("<tr>");
                }
                // 詳細情報表示パラメータの最短保持時間(その他)の値が初期値以外の場合
                // 詳細情報表示用の表に行を追加し、1列目に詳細情報表示パラメータの資産管理会社名、2列目に「その他」、3列目に詳細情報表示パラメータの最短保持時間(その他)を設定する。
                if (sortedDetailInfo.getMinHoldingTimeOth() != NullValueConstants.INT_NULL) {
                    tooltip.append("<tr>");
                    tooltip.append("<td>").append(sortedDetailInfo.getSSisnkaiNm()).append("</td>");
                    tooltip.append("<td>その他</td>");
                    // 運転可能初期時間がnullの場合は、"未設定"を表示する
                    tooltip.append("<td>").append(sortedDetailInfo.chgHhMmTime(sortedDetailInfo.getMinHoldingTimeOth())).append("</td>");
                    tooltip.append("<tr>");
                }
            }
            tooltip.append("</table>");
            tooltip.append("</html>");
        }
        
        // 詳細情報表示用の表をツールチップに設定
        if(!tooltip.isEmpty()) {
            return tooltip.toString();
        } else {
            return null;
        }
    }
    // IV-V1-2-3 追加終了

    /**
     * <p>[概 要] テーブルカラムヘッダのサイズを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return カラム幅
     */
    private int[] getTableWidth() {

        // CW22-0129SI 修正開始
        //int[] width = TABLE_COLUMN_WIDTH;
        int[] width = (int[]) TABLE_COLUMN_WIDTH.clone();
        // CW22-0129SI 修正終了

        // お客様端末以外の場合
        if (!ClientCommonInfo.getInstance().isCustomerUser()) {
            return width;
        }
        //v3_2-365 変更開始
        // 受電形態は常に非表示
        //width[3] = 0;
        // 業拡は常に非表示
        //width[5] = 0;
        // 初回発生日時は常に非表示
        //width[6] = 0;
        // 回数は常に非表示
        //width[7] = 0;
        // 累積経過時間は常に非表示
        //width[11] = 0;

        // 特異情報は常に非表示
        width[3] = 0;
        // 受電形態は常に非表示
        width[4] = 0;
        // 業拡は常に非表示
        width[6] = 0;
        // 初回発生日時は常に非表示
        width[7] = 0;
        // 回数は常に非表示
        width[8] = 0;
        // 累積経過時間は常に非表示
        width[12] = 0;
        //v3_2-365 変更終了

        // 更新権限がない場合
        if (!FunctionNumCheck.getInstance().isAlarmConfirmCheck()) {
            // 更新
            width[0] = 0;
        }

        CommonAlarmTermKindInfo comAlarmKindInfo = CommonAlarmTermKindInfo.getInstance();
        // ＲＥ試験中設定がない場合
        if (!comAlarmKindInfo.isReTestingFlg()) {
            // 入局
            //v3_2-365 変更行
            //width[4] = 0;
            width[5] = 0;
        }
        // ＥＮＧ運転かつＥＮＧ故障の設定がない場合
        if (!comAlarmKindInfo.isEngineOperationFlg()
                && !comAlarmKindInfo.isEngineTroubleFlg()) {
            //v3_2-365 変更開始
            // ＥＮＧ台数
            //width[12] = 0;
            // ＥＮＧ運転
            //width[13] = 0;
            // ＥＮＧ故障
            //width[14] = 0;
            // ＥＮＧ運転可能時間
            //width[15] = 0;

            // ＥＮＧ台数
            width[13] = 0;
            // ＥＮＧ運転
            width[14] = 0;
            // ＥＮＧ故障
            width[15] = 0;
            // ＥＮＧ運転可能時間
            width[16] = 0;
            //v3_2-365 変更終了
        }
        // 蓄電池放電の設定がない場合
        if (!comAlarmKindInfo.isBatteryDischargeFlg()) {
            // 蓄電池放電算時間
            //v3_2-365 変更行
            //width[16] = 0;
            width[17] = 0;
        }

        return width;
    }

    /**
     * <p>[概 要] テーブルにカラムヘッダを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    void setColumnHeader() {

        // お客様端末以外は再設定の必要なし
        if (!ClientCommonInfo.getInstance().isCustomerUser()) {
            return;
        }

        BaseTable visibleTable = getVisibleTable();
        BaseTable hiddenTable = getHiddenTable();

        // カラムヘッダのサイズを取得
        int[] columnWidth = getTableWidth();

        // テーブルの高さを取得
        int height = visibleTable.getHeight();
        // 画面の幅を取得
        int width = this.getWidth();

        // 非表示のカラムがある場合があるので、テーブルサイズをリサイズ
        int tableWidth = 0;
        for (int i = 0; i < columnWidth.length; i++) {
            tableWidth += columnWidth[i];
        }

        // テーブル幅を補正
        if (tableWidth < width) {
            // 「表示するカラムが減った」などで、テーブルの最大幅より広い場合
            width = tableWidth + WIDTH_SCROLL_BAR;
        } else {
            // 表示項目より狭い場合
            width = width - WIDTH_MARGIN;
        }

        // テーブルサイズを再設定
        visibleTable.setSize(width, height);
        hiddenTable.setSize(width, height);

        tableMaximumWidth = tableWidth;

        // カラムヘッダーを生成
        IBaseTableRowGroup columnHeader = PowerfailMonitorRowGroup.createColumnHeader();
		// IV-V1-2-1 変更開始
		// visibleTable.setColumnHeader(columnHeader, columnWidth);
        // hiddenTable.setColumnHeader(columnHeader, columnWidth);
        visibleTable.setColumnHeader(columnHeader);
        hiddenTable.setColumnHeader(columnHeader);

        // IV-V1-2-1 追加開始
        if (headerTable != null) {
            headerTable.setColumnHeader(columnHeader);
        }

        forceFixColumnWidths(visibleTable, columnWidth);
        forceFixColumnWidths(hiddenTable, columnWidth);
        forceFixColumnWidths(headerTable, columnWidth);
        // IV-V1-2-1 追加終了
    }
	
	// IV-V1-2-1 追加開始
    /**
     * <p>[概 要] 列幅を固定化します
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private static void forceFixColumnWidths(BaseTable table, int[] widths) {
        if (table == null || widths == null) return;

        TableColumnModel cm = table.getColumnModel();
        int n = Math.min(cm.getColumnCount(), widths.length);

        // AutoResize による縮みも抑止
        if (table instanceof JTable jTable) {
            jTable.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);
        }

        for (int i = 0; i < n; i++) {
            int w = Math.max(0, widths[i]);
            if (w == 0) {
                // 非表示列想定
                cm.getColumn(i).setPreferredWidth(0);
                continue;
            }
            cm.getColumn(i).setPreferredWidth(w);
            cm.getColumn(i).setMinWidth(w);
            cm.getColumn(i).setMaxWidth(w);
        }
    }
    // IV-V1-2-1 追加終了

    /**
     * <p>[概 要] 印刷ボタンを押下すると呼び出されます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void buttonPrintActionPerformed() {

        // 表示されているテーブルを取得
        BaseTable visibleTable = getVisibleTable();

        try {

            // 指定されたパスに帳票を出力
            PowerfailMonitorReportCreator.outputReport(visibleTable.getSnapShotGroupRowList(), this);

        } catch (ExcelHelperException exception) {

            // システム異常ログを出力
            writeFatalErroLog(ID_OUTPUT_ERROR, exception);

            // 画面終了フラグを未終了に設定
            setFrameEndFlag(false);

            // エラーダイアログを表示
            showErrorDialog(ID_OUTPUT_ERROR);
        }
    }

    /**
     * <p>[概 要] 停電監視テーブルを更新します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newRowGroupList 停電監視機能で使用する行グループリスト
     */
    void updateTable(List newRowGroupList) {

        // 表示されているテーブル
        final BaseTable visibleTable = getVisibleTable();
        // バッファテーブル
        final BaseTable bufferTable = getHiddenTable();

        // バッファテーブルに行グループを全て追加
        bufferTable.addTableRowGroups(newRowGroupList);

        try {
            // AWTイベントディスパッチスレッドで非同期的に実行
            SwingUtilities.invokeAndWait(new Runnable() {
                public void run() {

                    visibleTable.setVisible(false);
                    bufferTable.setVisible(true);
                }
            });
        } catch (InterruptedException e) {
            // 対応する必要はありません
        } catch (InvocationTargetException e) {
            // 対応する必要はありません
        }

        // 表示されているテーブルのカラムヘッダー以外の全行を削除
        visibleTable.removeAllData();
        // 表示データが無しの場合、各ボタン非活性
        doEnabledButton();
    }

    /**
     * <p>[概 要] 現在停電監視機能の画面に表示されているテーブルを返します。</p>
     * <p>[詳 細] ダブルバッファリングされたテーブルのうち、このメソッドが呼び出された
     *            時点で停電監視機能の画面に表示されているテーブルを返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 現在停電監視機能の画面に表示されているテーブル
     */
    public BaseTable getVisibleTable() {

        // 停電監視テーブルが表示されている場合
        if (tablePowerfailMonitor.isVisible()) {

            return tablePowerfailMonitor;
        }

        return bufferTablePowerfailMonitor;
    }

    /**
     * <p>[概 要] 現在停電監視機能の画面に表示されていないテーブルを返します。</p>
     * <p>[詳 細] ダブルバッファリングされたテーブルのうち、このメソッドが呼び出された
     *            時点で停電監視機能の画面に表示されていないテーブルを返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 現在停電監視機能の画面に表示されていないテーブル
     */
    BaseTable getHiddenTable() {

        // 停電監視テーブルが表示されている場合
        if (tablePowerfailMonitor.isVisible()) {

            return bufferTablePowerfailMonitor;
        }

        return tablePowerfailMonitor;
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
                // イベントIDが非同期警報受信通知の場合
                case MonitoringEvent.ASYNC_ALARM:
                    // falls through
                // イベントIDが共有警報受信通知の場合
                case MonitoringEvent.COMMON_ALARM:
                    // falls through
                // イベントIDが非同期停電ビル警報受信通知の場合
                case MonitoringEvent.ASYNC_POWERFAIL:
                    // falls through
                // イベントIDが非同期停電ビル状態変化通知の場合
                case MonitoringEvent.STATE_CHANGE_POWERFAIL:

                    // CW22-0128SI 追加開始
                    // イベントIDが「非同期停電ビル警報受信通知」の場合
                    if (event[i].getId() == MonitoringEvent.ASYNC_POWERFAIL) {
                        // 非同期停電ビル警報受信通知の有無フラグに有り設定
                        PowerfailMonitorPopupJudge.getInstance()
                                .setAsyncPowerfailEventFlg(true);
                    }
                    // CW22-0128SI 追加終了

                    // 非同期警報受信通知
                    evtHidokiAlarm(event[i].getEventParameters(), snapShot);
                    // テーブル更新フラグを更新に設定
                    tableUpdateFlag = true;

                    // CW22-0128SI 追加開始
                    // イベントIDが「非同期停電ビル警報受信通知」以外の場合
                    if (event[i].getId() != MonitoringEvent.ASYNC_POWERFAIL) {
                        // 停電監視画面ポップアップ要否判定フラグにOFFを設定
                        PowerfailMonitorPopupJudge.getInstance()
                                .setPowerfailMonitorPopupFlg(false);
                    }
                    // CW22-0128SI 追加終了

                    break;
                // イベントIDが特定作業中フラグ更新通知の場合
                case MonitoringEvent.TOKUTEI_FLG_UPDATE:

                    // 特定作業中フラグ更新通知
                    evtUpdTokutei((TokuteiFlgEventParameters) event[i].getEventParameters(), snapShot);
                    // テーブル更新フラグを更新に設定
                    tableUpdateFlag = true;
                    break;
                // イベントIDが一定間隔イベント通知の場合
                case MonitoringEvent.REGULAR_INTERVALS:

                    // 一定間隔イベント通知
                    evtRegularIntervals(snapShot);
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

        // 並べ替え処理を実行
        PowerfailMonitorSortCondition sortCondition = PowerfailMonitorSortCondition.getInstance();
        Collections.sort(snapShot, new PowerfailMonitorComparator(
                sortCondition.getPriorityCode(), sortCondition.getPriorityOrder()));

        // バッファテーブルに行グループを全て追加
        hiddenTable.addTableRowGroups(snapShot);

        try {

            // AWTイベントディスパッチスレッドで非同期的に実行
            SwingUtilities.invokeAndWait(new Runnable() {
                public void run() {
                    visibleTable.setVisible(false);
                    hiddenTable.setVisible(true);
                    // IV-V1-2-1 削除開始
                    // hiddenTable.getVertSB().setValue(visibleTable.getVertSB().getValue());
                    // hiddenTable.getHorizSB().setValue(visibleTable.getHorizSB().getValue());
                    // IV-V1-2-1 削除終了
                }
            });
        } catch (InterruptedException e) {

            // 対応する必要はありません
        } catch (InvocationTargetException e) {

            // 対応する必要はありません
        }

        // 表示されているテーブルのカラムヘッダー以外の全行を削除
        visibleTable.removeAllData();
        // ボタンを活性化または非活性化
        doEnabledButton();
        // 画面を最前面に表示
        formDisplay();
    }

    /**
     * <p>[概 要] 監視情報管理よりメッセージ受信通知を受けます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param event 監視情報管理から送られてくる非同期警報
     */
    public void monitoringEventDispatched(MonitoringEvent event) {

        if (MHH.isDebug()) {
            MHH.debug("停電監視画面：監視情報管理よりメッセージ受信通知");
        }

        try {

            // イベントIDを判定
            switch (event.getId()) {

            // イベントIDが初期ロード情報表示通知の場合
            case MonitoringEvent.INITIAL_LOAD_DISP:

                evtInitializeLoad();
                return;

            // イベントIDが非同期警報受信通知の場合
            case MonitoringEvent.ASYNC_ALARM:
                // falls through
            // イベントIDが共有警報受信通知の場合
            case MonitoringEvent.COMMON_ALARM:
                // falls through
            // イベントIDが非同期停電ビル警報受信通知の場合
            case MonitoringEvent.ASYNC_POWERFAIL:
                // falls through
            // イベントIDが非同期停電ビル状態変化通知の場合
            case MonitoringEvent.STATE_CHANGE_POWERFAIL:

                // CW22-0128SI 追加開始
                // イベントIDが「非同期停電ビル警報受信通知」の場合
                if (event.getId() == MonitoringEvent.ASYNC_POWERFAIL) {
                    // 非同期停電ビル警報受信通知の有無フラグに有り設定
                    PowerfailMonitorPopupJudge.getInstance()
                            .setAsyncPowerfailEventFlg(true);
                }
                // CW22-0128SI 追加終了

                evtHidokiAlarm(event.getEventParameters());

                // CW22-0128SI 追加開始
                // イベントIDが「非同期停電ビル警報受信通知」以外の場合
                if (event.getId() != MonitoringEvent.ASYNC_POWERFAIL) {
                    // 停電監視画面ポップアップ要否判定フラグにOFFを設定
                    PowerfailMonitorPopupJudge.getInstance()
                            .setPowerfailMonitorPopupFlg(false);
                }
                // CW22-0128SI 追加終了

                break;

            // イベントIDが特定作業中フラグ更新通知の場合
            case MonitoringEvent.TOKUTEI_FLG_UPDATE:

                // 特定作業中フラグ更新通知
                evtUpdTokutei((TokuteiFlgEventParameters) event.getEventParameters());
                break;

            // イベントIDが一定間隔イベント通知の場合
            case MonitoringEvent.REGULAR_INTERVALS:

                evtRegularIntervals();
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

                // 画面終了フラグを終了に設定
                setFrameEndFlag(true);

                // エラーダイアログを表示
                showErrorDialog(ID_SYSTEM_ERROR);
            }
        }
        // 表示データが無しの場合、各ボタン非活性
        doEnabledButton();
        // 画面を最前面に表示
        formDisplay();

        if (MHH.isDebug()) {

            // 負荷調査
            MHH.debug("end : " + System.currentTimeMillis());
        }
    }

    /**
     * <p>[概 要] 初期ロードイベントが発生した場合に呼ばれます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void evtInitializeLoad() {

        if (MHH.isDebug()) {
            MHH.debug("停電監視画面：初期ロードイベント開始");
        }

        // CW22-0223SI 追加開始
        // 並べ替え条件を再設定
        PowerfailMonitorSortCondition sortCondition = PowerfailMonitorSortCondition.getInstance();
        sortCondition.setSortOrder(sortCondition.getSortOrder());
        // CW22-0223SI 追加終了

        // テーブルのヘッダを再設定
        setColumnHeader();

        // 画面終了フラグを終了に設定
        setFrameEndFlag(true);

        // 初期表示処理を実行し、メモリから再度データを取得
        PowerfailMonitorTableUpdThread thread =
            new PowerfailMonitorTableUpdThread(this);
        thread.start();
    }

    /**
     * <p>[概 要] 非同期警報・共有警報・非同期ビル停電管理・状態変化ビル停電管理
     *            受信イベントが発生した場合に呼ばれます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param readHelper 警報キャッシュを参照する際に使用するヘルパーオブジェクト
     * @throws AlarmCacheException 警報キャッシュの I/O に失敗したことを示す例外
     */
    private void evtHidokiAlarm(Object readHelper) throws AlarmCacheException {

        if (MHH.isDebug()) {
            MHH.debug("非同期警報受信イベント処理開始");
        }
        // 停電監視機能で使用する警報情報リスト
        List alarmInfoList = null;

        // 停電監視機能で使用する警報キャッシュの参照処理のオブジェクトを生成
        PowerfailMonitorCacheReader reader = new PowerfailMonitorCacheReader();
        // 警報キャッシュマネージャを取得
        AlarmCacheManager manager = AlarmCacheManager.getInstance();
        // 警報キャッシュの参照処理を実行
        alarmInfoList = (List) manager.readCache(reader, readHelper);

        // イベントパラメータ情報のビルＩＤ
        String billId = ((IMonitoringEventParameters) readHelper).getBillId();

        if (billId != null) {

            // データが取得できない場合
            if (alarmInfoList.isEmpty()) {

                // 行グループを削除
                deleteTableRowGroup(billId);

            } else {

                // 行グループを追加・更新
                updateTableRowGroup(alarmInfoList, billId);

            }
        }

        if (MHH.isDebug()) {
            MHH.debug("非同期警報受信イベント処理終了");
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
            MHH.debug("非同期警報受信イベント（ダブルバッファ）処理開始");
        }

        // 停電監視機能で使用する警報情報リスト
        List alarmInfoList = null;
        // 停電監視機能で使用する警報情報
        PowerfailMonitorAlarmInfo alarmInfo;
        // 停電監視機能で使用する警報キャッシュの参照処理のオブジェクトを生成
        PowerfailMonitorCacheReader reader = new PowerfailMonitorCacheReader();
        // 警報キャッシュマネージャを取得
        AlarmCacheManager manager = AlarmCacheManager.getInstance();
        // 警報キャッシュの参照処理を実行
        alarmInfoList = (List) manager.readCache(reader, readHelper);

        String billId = ((IMonitoringEventParameters)readHelper).getBillId();
        String sotiId = null;

        if (billId != null) {

            // データが取得できない場合
            if (alarmInfoList.isEmpty()) {

                // 削除行のデータを取得
                int rowGroupListCount = rowGroupList.size();
                for (int i = 0; i < rowGroupListCount; i++) {

                    // 行グループリストより行グループを取得
                    PowerfailMonitorRowGroup rowGroup =
                        (PowerfailMonitorRowGroup) rowGroupList.get(i);

                    // 停電監視機能で使用する警報情報を取得
                    alarmInfo = rowGroup.getAlarmInfo();

                    // ビルＩＤが同じ場合
                    if (billId.equals(alarmInfo.getBillId())) {

                        // 警報情報から監視装置IDを取得
                        sotiId = alarmInfo.getSotiId();

                        // 監視装置IDが一致した場合
                        if (sotiId.equals(rowGroup.getAlarmInfo().getSotiId())) {

                            // 行グループリストより行グループを削除
                            rowGroupList.remove(i);
                            break;
                        }
                    }
                }
            } else {

                int alarmInfoListCount = alarmInfoList.size();
                for (int i = 0; i < alarmInfoListCount; i++) {

                    // 警報情報リストより警報情報を取得
                    alarmInfo = (PowerfailMonitorAlarmInfo) alarmInfoList.get(i);

                    // ビル一致フラグ
                    boolean billExistsFlg = false;
                    int rowGroupListCount = rowGroupList.size();
                    for (int j = 0; j < rowGroupListCount; j++) {

                        // 行グループリストより行グループを取得
                        PowerfailMonitorRowGroup rowGroup =
                            (PowerfailMonitorRowGroup) rowGroupList.get(j);

                        // ビルIDが一致した場合
                        if (billId.equals(rowGroup.getAlarmInfo().getBillId())) {

                            // 警報情報から監視装置IDを取得
                            sotiId = alarmInfo.getSotiId();

                            // 監視装置IDが一致した場合
                            if (sotiId.equals(rowGroup.getAlarmInfo().getSotiId())) {
								// IV-V1-2-1 追加開始
                                Calendar cal = Calendar.getInstance();
                                alarmInfo.setBatOtherAlarmGenDt(cal.getTime());
                                // IV-V1-2-1 追加終了
                                // 行グループリストの指定位置の行グループを更新
                                rowGroupList.set(j, new PowerfailMonitorRowGroup(alarmInfo));
                                billExistsFlg = true;
                                break;
                            }
                        }
                    }
                    // ビル一致フラグが一致しなかった場合
                    if (!billExistsFlg) {

                        // 行グループリストに行グループを追加
                        rowGroupList.add(new PowerfailMonitorRowGroup(alarmInfo));
                    }
                    if (alarmInfo.getUpdateFlg()) {
                        // 停電監視画面ポップアップ要否判定フラグにONを設定
                        PowerfailMonitorPopupJudge.getInstance().setPowerfailMonitorPopupFlg(true);
                    }
                }
            }
        }

        // 監視装置ＩＤ重複チェックを行うためのHashSetを取得
        HashSet sotiIdCheckSet = createSotiIdCheckSet(alarmInfoList);
        // 行グループ数
        int rowGroupSize = rowGroupList.size();
        for (int i = rowGroupSize - 1; i >= 0; i--) {

            // 行グループ削除判定フラグがtrueの場合
            if (judgeDeleteRowGroup(sotiIdCheckSet,
                    (PowerfailMonitorRowGroup) rowGroupList.get(i), billId)) {

                // 行グループリストより行グループを削除
                rowGroupList.remove(i);
            }
        }

        if (MHH.isDebug()) {
            MHH.debug("非同期警報受信イベント（ダブルバッファ）処理終了");
        }
    }

    /**
     * <p>[概 要] 特定作業中更新イベントが発生した場合に呼ばれます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param parameters 特定作業中更新イベントのパラメータ情報
     */
    private void evtUpdTokutei(TokuteiFlgEventParameters parameters) {

        if (MHH.isDebug()) {
            MHH.debug("特定作業中更新イベント処理開始");
        }

        // 表示されているテーブルを取得
        BaseTable visibleTable = getVisibleTable();
        // 表示されているテーブルより行グループリストを取得
        List rowGroupList = visibleTable.getSnapShotGroupRowList();

        evtUpdTokutei(parameters, rowGroupList);

        if (MHH.isDebug()) {
            MHH.debug("特定作業中更新イベント処理終了");
        }
    }

    /**
     * <p>[概 要] 特定作業中更新イベントが発生した場合に呼ばれます。</p>
     * <p>[詳 細] テーブルの描画に関する処理をダブルバッファリングで実装します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param parameters 特定作業中更新イベントのパラメータ情報
     * @param rowGroupList 行グループリスト
     */
    private void evtUpdTokutei(TokuteiFlgEventParameters parameters, List rowGroupList) {

        if (MHH.isDebug()) {
            MHH.debug("特定作業中更新イベント（ダブルバッファ）処理開始");
        }

        // 停電監視機能で使用する警報情報
        PowerfailMonitorAlarmInfo alarmInfo;
        // 停電監視機能で使用する行グループ
        PowerfailMonitorRowGroup rowGroup;

        int bilIdCount = parameters.getBillIdList().length;
        for (int i = 0; i < bilIdCount; i++) {

            int rowGroupListCount = rowGroupList.size();
            for (int j = 0; j < rowGroupListCount; j++) {

                // 行グループリストより行グループを取得
                rowGroup = (PowerfailMonitorRowGroup) rowGroupList.get(j);
                // この行グループに紐付く警報情報を取得
                alarmInfo = rowGroup.getAlarmInfo();
                // ビルIDが一致した場合
                if (parameters.getBillIdList()[i].equals(alarmInfo.getBillId())) {

                    // テーブル行の1行目
                    FirstTableRow firstRow =
                        (FirstTableRow) rowGroup.getTableRow(PowerfailMonitorRowGroup.FIRST_TABLE_ROW);

                    // セルスタイルを取得
                    BaseCellStyle cellStyle = firstRow.getCellStyleAt(PowerfailMonitorRowGroup.BILL_COL);

                    // 特定作業中フラグが特定作業有りだった場合
                    if (alarmInfo.getTokuteiOnFlg() == TokuteiFlgConstants.FLAG_ON) {

                        // 特定作業中フラグを特定作業無しに設定
                        alarmInfo.setTokuteiOnFlg(TokuteiFlgConstants.FLAG_OFF);
                        // 特定作業用黒色に設定
                        cellStyle.setForeground(ScreenColorConstants.CHAR_BASE);
                        // セル文字サイズ
                        cellStyle.setFont(FontFactory.getDefaultPlainFont());
                    // 特定作業中フラグが特定作業無しだった場合
                    } else if (alarmInfo.getTokuteiOnFlg() == TokuteiFlgConstants.FLAG_OFF) {

                        //特定作業中フラグを特定作業有りに設定
                        alarmInfo.setTokuteiOnFlg(TokuteiFlgConstants.FLAG_ON);
                        // 特定作業用赤色に設定
                        cellStyle.setForeground(ScreenColorConstants.CHAR_SPE_WORK_SPRE);
                        // セル文字サイズ
                        cellStyle.setFont(FontFactory.getDefaultBoldFont());
                    }
                }
            }
            // 停電監視画面ポップアップ要否判定フラグにONを設定
            PowerfailMonitorPopupJudge.getInstance().setPowerfailMonitorPopupFlg(true);
        }

        if (MHH.isDebug()) {
            MHH.debug("特定作業中更新イベント（ダブルバッファ）処理終了");
        }
    }

    /**
     * <p>[概 要] 一定間隔イベントが発生した場合に呼ばれます。</p>
     * <p>[詳 細] ENG運転可能時間、蓄電池(-48V)、蓄電池(その他)放電残時間のカウントダウン
     *            経過時間、累積経過時間のカウントアップを行います。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void evtRegularIntervals() {

        if (MHH.isDebug()) {
            MHH.debug("一定間隔イベント処理開始");
        }

        // 表示されているテーブルを取得
        final BaseTable visibleTable = getVisibleTable();
        final BaseTable hiddenTable = getHiddenTable();
        // 表示されているテーブルより行グループリストを取得
        List rowGroupList = visibleTable.getSnapShotGroupRowList();
        // 停電監視機能で使用する警報情報
        PowerfailMonitorAlarmInfo alarmInfo;
        // 停電監視機能で使用する行グループ
        PowerfailMonitorRowGroup rowGroup;
        // テーブル行の1行目
        FirstTableRow firstRow;
        // 現在時刻のlong値
        long nowDateGetTime = System.currentTimeMillis();

        int rowGroupListCount = rowGroupList.size();
        for (int i = 0; i < rowGroupListCount; i++) {

            // 行グループリストより行グループを取得
            rowGroup = (PowerfailMonitorRowGroup) rowGroupList.get(i);
            // この行グループに紐付く警報情報を取得
            alarmInfo = rowGroup.getAlarmInfo();

            // テーブル行の1行目
            firstRow = (FirstTableRow) rowGroup.getTableRow(PowerfailMonitorRowGroup.FIRST_TABLE_ROW);

            // 現在時刻を設定
            alarmInfo.setPresentMilliSecond(nowDateGetTime);

            // 経過時間を更新
            firstRow.setElapsed(alarmInfo.getTableKeikaTime());
            // 累積経過時間を更新
            firstRow.setTotalTime(alarmInfo.getTableTotalSec());
            // ENG運転可能初期時間を更新
            firstRow.setUntenImTm(alarmInfo.getTableEngOpeEnableTm());
            // 蓄電池放電残時間を更新
            firstRow.setDischgRemainder(alarmInfo.getTableDischargeRemainderTmV48()
                    + ClientUtil.LINE_SEPARATOR
                    + alarmInfo.getTableDischargeRemainderTmOther());
        }

        // 一定間隔イベントでは累積経過時間が変化するため
        // 並べ替えが起こる可能性がある
        PowerfailMonitorSortCondition sortCondition = PowerfailMonitorSortCondition.getInstance();
        Collections.sort(rowGroupList, new PowerfailMonitorComparator(
                sortCondition.getPriorityCode(), sortCondition.getPriorityOrder()));

        // バッファテーブルに行グループを全て追加
        hiddenTable.addTableRowGroups(rowGroupList);

        try {

            // AWTイベントディスパッチスレッドで非同期的に実行
            SwingUtilities.invokeAndWait(new Runnable() {
                public void run() {
                    visibleTable.setVisible(false);
                    hiddenTable.setVisible(true);
                    // IV-V1-2-1 削除開始
                    // hiddenTable.getVertSB().setValue(visibleTable.getVertSB().getValue());
                    // hiddenTable.getHorizSB().setValue(visibleTable.getHorizSB().getValue());
                    // IV-V1-2-1 削除終了
                }
            });
        } catch (InterruptedException e) {

            // 対応する必要はありません
        } catch (InvocationTargetException e) {

            // 対応する必要はありません
        }

        // 表示されているテーブルのカラムヘッダー以外の全行を削除
        visibleTable.removeAllData();

        if (MHH.isDebug()) {
            MHH.debug("停電監視画面：一定間隔イベント処理終了");
        }
    }

    /**
     * <p>[概 要] 一定間隔イベントが発生した場合に呼ばれます。</p>
     * <p>[詳 細] ENG運転可能時間、蓄電池(-48V)、蓄電池(その他)放電残時間のカウントダウン
     *            経過時間、累積経過時間のカウントアップを行います。</p>
     * <p>[備 考] 特にありません。</p>
     * @param rowGroupList 行グループリスト
     */
    private void evtRegularIntervals(List rowGroupList) {

        if (MHH.isDebug()) {
            MHH.debug("一定間隔イベント（ダブルバッファ）処理開始");
        }

        // 停電監視機能で使用する警報情報
        PowerfailMonitorAlarmInfo alarmInfo;
        // 停電監視機能で使用する行グループ
        PowerfailMonitorRowGroup rowGroup;
        // テーブル行の1行目
        FirstTableRow firstRow;
        // 現在時刻のlong値
        long nowDateGetTime = System.currentTimeMillis();

        int rowGroupListCount = rowGroupList.size();
        for (int i = 0; i < rowGroupListCount; i++) {

            // 行グループリストより行グループを取得
            rowGroup = (PowerfailMonitorRowGroup) rowGroupList.get(i);
            // この行グループに紐付く警報情報を取得
            alarmInfo = rowGroup.getAlarmInfo();

            // テーブル行の1行目
            firstRow = (FirstTableRow) rowGroup.getTableRow(PowerfailMonitorRowGroup.FIRST_TABLE_ROW);

            // 現在時刻を設定
            alarmInfo.setPresentMilliSecond(nowDateGetTime);

            // 経過時間を更新
            firstRow.setElapsed(alarmInfo.getTableKeikaTime());
            // 累積経過時間を更新
            firstRow.setTotalTime(alarmInfo.getTableTotalSec());
            //v3_1-99 削除開始
            // ENG運転可能初期時間を更新
            //firstRow.setUntenImTm(alarmInfo.getTableEngOpeEnableTm());
            // 蓄電池放電残時間を更新
            //firstRow.setDischgRemainder(alarmInfo.getTableDischargeRemainderTmV48()
            //        + ClientUtil.LINE_SEPARATOR
            //        + alarmInfo.getTableDischargeRemainderTmOther());
            //v3_1-99 削除終了
        }

        if (MHH.isDebug()) {
            MHH.debug("停電監視画面：一定間隔イベント（ダブルバッファ）処理終了");
        }
    }

    /**
     * <p>[概 要] 停電確認通知イベントが発生した場合に呼ばれます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param readHelper 警報キャッシュを参照する際に使用するヘルパーオブジェクト
     * @throws AlarmCacheException 警報キャッシュの I/O に失敗したことを示す例外
     */
    private void evtPowerfailConfirm(Object readHelper) throws AlarmCacheException {

        if (MHH.isDebug()) {
            MHH.debug("停電確認イベント処理開始");
        }

        // 停電監視機能で使用する警報情報リスト
        List alarmInfoList = null;

        // 停電監視機能で使用する警報キャッシュの参照処理のオブジェクトを生成
        PowerfailMonitorPowerfailConfirmCacheReader reader = new PowerfailMonitorPowerfailConfirmCacheReader();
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
     * <p>[概 要] 停電確認受信イベントが発生した場合に呼ばれます。</p>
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

        // 停電監視機能で使用する警報情報リスト
        List alarmInfoList = null;
        // 停電監視機能で使用する警報キャッシュの参照処理のオブジェクトを生成
        PowerfailMonitorPowerfailConfirmCacheReader reader = new PowerfailMonitorPowerfailConfirmCacheReader();
        // 警報キャッシュマネージャを取得
        AlarmCacheManager manager = AlarmCacheManager.getInstance();
        // 警報キャッシュの参照処理を実行
        alarmInfoList = (List) manager.readCache(reader, readHelper);

        PowerfailConfirmedItem[] params = ((PowerfailConfirmedEventParameters)readHelper).getItemList();

        int size = params.length;
        for (int i = 0; i < size; i++) {

            // データが取得できない場合
            if (alarmInfoList.isEmpty()) {

                // 削除行のデータを取得
                int rowGroupListCount = rowGroupList.size();
                for (int j = 0; j < rowGroupListCount; j++) {

                    // 行グループリストより行グループを取得
                    PowerfailMonitorRowGroup rowGroup =
                        (PowerfailMonitorRowGroup) rowGroupList.get(j);

                    // ビルＩＤと監視装置ＩＤが一致した場合
                    if (params[i].getBillId().equals(rowGroup.getAlarmInfo().getBillId())
                        && params[i].getSotiId().equals(rowGroup.getAlarmInfo().getSotiId())) {
                        // 行グループリストより行グループを削除
                        rowGroupList.remove(j);
                        break;
                    }
                }
            } else {

                // イベントパラメータのビルＩＤと監視装置ＩＤから警報情報を取得
                PowerfailMonitorAlarmInfo alarmInfo = findPowerfailMonitorAlarmInfo(
                        params[i].getBillId(),
                        params[i].getSotiId(),
                        alarmInfoList);

                // ビル一致フラグ
                boolean billExistsFlg = false;
                int rowGroupListCount = rowGroupList.size();
                for (int j = 0; j < rowGroupListCount; j++) {

                    // 行グループリストより行グループを取得
                    PowerfailMonitorRowGroup rowGroup =
                        (PowerfailMonitorRowGroup) rowGroupList.get(j);

                    // ビルＩＤと監視装置ＩＤが一致した場合
                    if (params[i].getBillId().equals(rowGroup.getAlarmInfo().getBillId())
                        && params[i].getSotiId().equals(rowGroup.getAlarmInfo().getSotiId())) {

                        if (alarmInfo != null) {
                            // 行グループリストの指定位置の行グループを更新
                            rowGroupList.set(j, new PowerfailMonitorRowGroup(alarmInfo));
                        } else {
                            rowGroupList.remove(j);
                        }
                        billExistsFlg = true;
                        break;
                    }
                }
                // ビル一致フラグが一致しなかった場合
                if (!billExistsFlg) {

                    // 行グループリストに行グループを追加
                    rowGroupList.add(new PowerfailMonitorRowGroup(alarmInfo));
                }
            }
        }

        if (MHH.isDebug()) {
            MHH.debug("停電確認イベント（ダブルバッファ）処理終了");
        }
    }

    /**
     * <p>[概 要] イベント取得データを行グループと比較し更新・追加をします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] データの更新または追加の比較です。</p>
     * @param alarmInfoList 警報情報リスト
     * @param billId イベントパラメータのビルＩＤ
     */
    private void updateTableRowGroup(List alarmInfoList, String billId) {

        // 行グループリスト
        List rowGroupList = null;
        // 可視テーブル
        final BaseTable visibleTable = getVisibleTable();
        // 表示されているテーブルより行グループリストを取得
        rowGroupList = visibleTable.getSnapShotGroupRowList();
        // 警報数
        int alarmInfoCount = alarmInfoList.size();
        // 停電監視機能で使用する警報情報
        PowerfailMonitorAlarmInfo alarmInfo;
        // 監視装置ID
        String sotiId = null;

        // ソート用比較オブジェクトを設定
        PowerfailMonitorSortCondition sortCondition = PowerfailMonitorSortCondition.getInstance();
        visibleTable.setComparator(new PowerfailMonitorComparator(
                sortCondition.getPriorityCode(), sortCondition.getPriorityOrder()));

        // 警報情報を検索
        for (int i = 0; i < alarmInfoCount; i++) {

            alarmInfo = (PowerfailMonitorAlarmInfo)alarmInfoList.get(i);

            // 追加・更新フラグ 「true：更新」「false：追加」
            boolean addUpdFlg = false;
            // 行グループ数
            int rowGroupSize = rowGroupList.size();

            // 行グループリストを検索し更新
            for (int j = 0; j < rowGroupSize; j++) {

                // 行グループを取得
                // CW32-0361SI 修正開始
                //v3_2-365 変更行
                //final PowerfailMonitorRowGroup rowGroup = (PowerfailMonitorRowGroup) rowGroupList.get(j);
                //final PowerfailMonitorRowGroup rowGroup = new PowerfailMonitorRowGroup(alarmInfo);
                final PowerfailMonitorRowGroup rowGroup = (PowerfailMonitorRowGroup) rowGroupList.get(j);
                // CW32-0361SI 修正終了
                // 非同期警報のビルＩＤがテーブル側に存在すれば「更新」なければ「追加」
                if (billId.equals((rowGroup.getAlarmInfo()).getBillId())) {

                    // 監視装置IDを取得
                    sotiId = alarmInfo.getSotiId();
                    // 監視装置IDが一致した場合
                    if (sotiId.equals(rowGroup.getAlarmInfo().getSotiId())) {
                        // テーブルデータの更新
                        // CW32-0361SI 修正開始
                        //v3_2-365 変更開始
                        //updateRowGroup(alarmInfo, rowGroup);
                        // 行グループリストを更新
                        //rowGroupList.set(j, rowGroup);

                        // 行グループリストより行グループを削除
                        //final IBaseTableRowGroup removeTarget = (IBaseTableRowGroup) rowGroupList.remove(j);
                        // 表示されているテーブルより行グループを削除
                        //try {
                        //    // AWTイベントディスパッチスレッドで非同期的に実行
                        //    SwingUtilities.invokeAndWait(new Runnable() {
                        //        public void run() {
                        //
                        //            // テーブルデータの削除
                        //            visibleTable.removeTableRowGroup(removeTarget);
                        //        }
                        //   });
                        //} catch (InterruptedException e) {
                        //    // 対応する必要はありません
                        //} catch (InvocationTargetException e) {
                        //    // 対応する必要はありません
                        //}
                        //
                        // 行グループリストの指定位置に行グループを追加
                        //rowGroupList.add(j, rowGroup);
                        // 表示されているテーブルの指定位置に行グループを挿入
                        //visibleTable.insertTableRowGroup(rowGroup, j);
                        //v3_2-365 変更終了
                        // テーブルデータの更新
                        updateRowGroup(alarmInfo, rowGroup);
                        // 行グループリストを更新
                        rowGroupList.set(j, rowGroup);
                        // CW32-0361SI 修正終了

                        // 並び替え処理比較用行グループリストを取得
                        List sortAfterRowGroupList = visibleTable.getSnapShotGroupRowList();
                        // 並べ替え処理を実行
                        Collections.sort(sortAfterRowGroupList, new PowerfailMonitorComparator(
                                sortCondition.getPriorityCode(), sortCondition.getPriorityOrder()));
                        // 並び順が変わっている場合
                        if (!sortAfterRowGroupList.get(j).equals(rowGroupList.get(j))) {

                            if (MHH.isDebug()) {
                                MHH.debug("start : 停電監視：テーブル並び替え更新開始");
                            }

                            // カウンタ更新のためにテーブルデータを削除
                            // CW32-0361SI 修正開始
                            //v3_2-365 削除行
                            //final IBaseTableRowGroup removeTarget = (IBaseTableRowGroup)rowGroupList.remove(j);
                            final IBaseTableRowGroup removeTarget = (IBaseTableRowGroup)rowGroupList.remove(j);
                            // CW32-0361SI 修正終了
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
            }
            // 追加・更新フラグが追加の場合
            // テーブルのビルIDと非同期イベントで取得したビルDが一致しなかった場合
            if (!addUpdFlg) {

                if (MHH.isDebug()) {

                    MHH.debug("start : 停電監視：テーブル並び替え追加開始");
                }

                // 警報情報より行グループを作成
                PowerfailMonitorRowGroup rowGroup =
                    new PowerfailMonitorRowGroup(alarmInfo);
                // ソートを行いながらテーブルに行グループを追加
                visibleTable.compareAdditionTableRowGroup(rowGroup);

                if (MHH.isDebug()) {

                    MHH.debug("end : 停電監視：テーブル並び替え追加終了");
                }
            }
            if (alarmInfo.getUpdateFlg()) {
                // 停電監視画面ポップアップ要否判定フラグにONを設定
                PowerfailMonitorPopupJudge.getInstance().setPowerfailMonitorPopupFlg(true);
            }
        }

        // 監視装置ＩＤ重複チェックを行うためのHashSetを取得
        HashSet sotiIdCheckSet = createSotiIdCheckSet(alarmInfoList);
        // 行グループ数
        int rowGroupSize = rowGroupList.size();
        for (int i = rowGroupSize - 1; i >= 0; i--) {

            // 行グループ削除判定フラグがtrueの場合
            if (judgeDeleteRowGroup(sotiIdCheckSet,
                    (PowerfailMonitorRowGroup) rowGroupList.get(i), billId)) {

                // 行グループリストより行グループを削除
                IBaseTableRowGroup removeTarget = (IBaseTableRowGroup) rowGroupList.remove(i);
                // 表示されているテーブルより行グループを削除
                visibleTable.removeTableRowGroup(removeTarget);
            }
        }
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
        // 停電監視機能で使用する警報情報
        PowerfailMonitorAlarmInfo alarmInfo = null;

        // ソート用比較オブジェクトを設定
        PowerfailMonitorSortCondition sortCondition = PowerfailMonitorSortCondition.getInstance();
        visibleTable.setComparator(new PowerfailMonitorComparator(
                sortCondition.getPriorityCode(), sortCondition.getPriorityOrder()));

        // 確認イベントの数を取得する
        int itemSize = items.length;
        // 行グループリストのサイズを取得
        int rowGroupSize = rowGroupList.size();
        // ビルID
        String billId = null;
        // 監視装置ID
        String sotiId = null;

        for (int i = 0; i < itemSize; i++) {

            // ビルID
            billId = items[i].getBillId();
            // 監視装置ID
            sotiId = items[i].getSotiId();

            // 一致する警報情報を検索する
            alarmInfo = findPowerfailMonitorAlarmInfo(billId, sotiId, alarmInfoList);

            // 追加・更新フラグ 「true：更新」「false：追加」
            boolean addUpdFlg = false;

            // 行グループリストを検索し更新
            for (int j = 0; j < rowGroupSize; j++) {

                // 行グループを取得
                final PowerfailMonitorRowGroup rowGroup = (PowerfailMonitorRowGroup) rowGroupList.get(j);

                // 非同期警報のビルＩＤがテーブル側に存在すれば「更新」なければ「追加」
                if ((billId.equals((rowGroup.getAlarmInfo()).getBillId()))
                    && (sotiId.equals(rowGroup.getAlarmInfo().getSotiId()))) {

                    // 警報情報が存在すれば「更新」なければ「削除」
                    if (alarmInfo != null) {
                        // テーブルデータの更新
                        updateRowGroup(alarmInfo, rowGroup);
                        // 行グループリストを更新
                        rowGroupList.set(j, rowGroup);

                        // 並び替え処理比較用行グループリストを取得
                        List sortAfterRowGroupList = visibleTable.getSnapShotGroupRowList();
                        // 並べ替え処理を実行
                        Collections.sort(sortAfterRowGroupList, new PowerfailMonitorComparator(
                                sortCondition.getPriorityCode(), sortCondition.getPriorityOrder()));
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

                    // カウンタ更新のためにテーブルデータを削除
                    IBaseTableRowGroup removeTarget = (IBaseTableRowGroup)rowGroupList.remove(j);
                    // テーブルデータの削除
                    visibleTable.removeTableRowGroup(removeTarget);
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
                PowerfailMonitorRowGroup rowGroup =
                    new PowerfailMonitorRowGroup((PowerfailMonitorAlarmInfo)alarmInfoList.get(i));
                // ソートを行いながらテーブルに行グループを追加
                visibleTable.compareAdditionTableRowGroup(rowGroup);

                if (MHH.isDebug()) {

                    MHH.debug("end : 停電監視：テーブル並び替え追加終了");
                }
            }
        }
    }

    /**
     * <p>[概 要] イベントが通知されたときに最新の警報情報を指定行に更新します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param alarmInfo 警報情報
     * @param rowGroup  行グループ
     */
    private void updateRowGroup(PowerfailMonitorAlarmInfo alarmInfo,
                                 PowerfailMonitorRowGroup rowGroup) {

        // 警報情報を設定
        rowGroup.setAlarmInfo(alarmInfo);

        // テーブル行の1行目
        FirstTableRow firstRow =
            (FirstTableRow) rowGroup.getTableRow(PowerfailMonitorRowGroup.FIRST_TABLE_ROW);

        // 更新を設定
        firstRow.setUpdate(alarmInfo.getUpdateFlg());
        // 県域支店名称＋改行＋サービスセンタ名称を設定
        firstRow.setEigyoNm(alarmInfo.getTableEigyoNm()
                + ClientUtil.LINE_SEPARATOR
                + alarmInfo.getTableScNm());
        // ビルランク記号＋ビル名称を設定
        firstRow.setBill(alarmInfo.getTableBillRk() + alarmInfo.getTableBillNm());
        // v3_2-365 追加開始
        // 特異情報
        firstRow.setTokui(alarmInfo.getTokuInfoFlg());
        // v3_2-365 追加終了
        // 受電形態名称を設定
        firstRow.setReceivedTypeNm(alarmInfo.getTableReceivedTypeNm());
        // 入局状態を設定
        firstRow.setEnterStat(alarmInfo.getTableEnterStat());
        // 業拡を設定
        firstRow.setGyokakuFlg(alarmInfo.getTableGyokakuFlg());
        // 初回発生日時(日付)＋改行＋初回発生日時(時刻)を設定
        firstRow.setFirstGenDate(alarmInfo.getTableFirstGenDays()
                + ClientUtil.LINE_SEPARATOR
                + alarmInfo.getTableFirstGenHours());
        // 回数を設定
        firstRow.setTeidenNum(alarmInfo.getTableTeidenNum());
        // 発生日時(日付)＋改行＋発生日時(時刻)を設定
        firstRow.setLatestGetDate(alarmInfo.getTableLatestGenDateDays()
                + ClientUtil.LINE_SEPARATOR
                + alarmInfo.getTableLatestGenDateHours());
        // 復旧日時(日付)＋改行＋復旧日時(時刻)を設定
        firstRow.setLatestRestDate(alarmInfo.getTableLatestRestDateDays()
                + ClientUtil.LINE_SEPARATOR
                + alarmInfo.getTableLatestRestDateHours());
        // 経過時間を設定
        firstRow.setElapsed(alarmInfo.getTableKeikaTime());
        // 累計経過時間を設定
        firstRow.setTotalTime(alarmInfo.getTableTotalSec());
        // ENG状態/台数を設定
        firstRow.setEngCnt(alarmInfo.getTableEngCnt());
        // ENG状態/台数(運転)を設定
        firstRow.setEngOpeCnt(alarmInfo.getTableEngOpeCnt());
        // ENG状態/台数(故障)を設定
        firstRow.setEngTrblCnt(alarmInfo.getTableEngTrblCnt());
        // ENG状態/運転可能時間を設定
        firstRow.setUntenImTm(alarmInfo.getTableEngOpeEnableTm());
        // 蓄電池状態/放電残時間(-48V)＋改行＋蓄電池状態/放電残時間(その他)を設定
        firstRow.setDischgRemainder(alarmInfo.getTableDischargeRemainderTmV48()
                + ClientUtil.LINE_SEPARATOR
                + alarmInfo.getTableDischargeRemainderTmOther());

        // 行グループ1行目のセルスタイルを設定
        setFirstTableRowCellStyle(alarmInfo, firstRow);
    }

    /**
     * <p>[概 要] テーブル更新時に行グループ1行目のセルスタイルを設定をします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param alarmInfo 警報情報
     * @param firstRow  行グループ1行目
     */
    private void setFirstTableRowCellStyle(
            PowerfailMonitorAlarmInfo alarmInfo,
            FirstTableRow firstRow) {

        // セルスタイル
        BaseCellStyle cellStyle;

        // 背景色を決める
        Color bgColor = null;
        if (alarmInfo.getMTroublecFlg() == MainDuringTrblFlagConstants.TROUBLE) {
            // 通信異常中の場合は背景色を変更する
            bgColor = ScreenColorConstants.BACK_MAIN_TRBL_LINE;
        }

        // 更新セルスタイルを取得
        cellStyle = firstRow.getCellStyleAt(PowerfailMonitorRowGroup.UPDATE_COL);
        // 背景色
        cellStyle.setBackground(bgColor);

        // 県域・サービスセンタセルスタイルを取得
        cellStyle = firstRow.getCellStyleAt(PowerfailMonitorRowGroup.KENIKI_COL);
        // 背景色
        cellStyle.setBackground(bgColor);

        // ビルセルスタイルを取得
        cellStyle = firstRow.getCellStyleAt(PowerfailMonitorRowGroup.BILL_COL);
        if (alarmInfo.getHeHuFlg() == GenRestDistingConstants.GENERATING) {
            // 発生の場合
            cellStyle.setBackground(ScreenColorConstants.BACK_POWERFAIL);
        } else {
            // 復旧の場合
            cellStyle.setBackground(bgColor);
        }

        // v3_2-365 追加開始
        // 特異情報セルスタイルを取得
        cellStyle = firstRow.getCellStyleAt(PowerfailMonitorRowGroup.TOKUI_COL);
        // 背景色
        cellStyle.setBackground(bgColor);
        // v3_2-365 追加終了

        // 受電形態セルスタイルを取得
        cellStyle = firstRow.getCellStyleAt(PowerfailMonitorRowGroup.JUD_COL);
        // 背景色
        cellStyle.setBackground(bgColor);

        // 入局セルスタイルを取得
        cellStyle = firstRow.getCellStyleAt(PowerfailMonitorRowGroup.RE_COL);
        // 背景色
        cellStyle.setBackground(bgColor);

        // 業拡セルスタイルを取得
        cellStyle = firstRow.getCellStyleAt(PowerfailMonitorRowGroup.GYOKAKU_COL);
        // 背景色
        cellStyle.setBackground(bgColor);

        // 初回発生日時
        cellStyle = firstRow.getCellStyleAt(PowerfailMonitorRowGroup.POWER_FIRST_COL);
        // 背景色
        cellStyle.setBackground(bgColor);

        // 回数
        cellStyle = firstRow.getCellStyleAt(PowerfailMonitorRowGroup.KAISU_COL);
        // 背景色
        cellStyle.setBackground(bgColor);

        // 発生日時
        cellStyle = firstRow.getCellStyleAt(PowerfailMonitorRowGroup.GENDATE_COL);
        // 背景色
        cellStyle.setBackground(bgColor);

        // 復旧日時
        cellStyle = firstRow.getCellStyleAt(PowerfailMonitorRowGroup.RESTDATE_COL);
        // 背景色
        cellStyle.setBackground(bgColor);

        // 経過時間
        cellStyle = firstRow.getCellStyleAt(PowerfailMonitorRowGroup.ELAPSED_COL);
        // 背景色
        cellStyle.setBackground(bgColor);

        // 累積経過時間
        cellStyle = firstRow.getCellStyleAt(PowerfailMonitorRowGroup.TOTAL_COL);
        // 背景色
        cellStyle.setBackground(bgColor);

        // ENG台数セルスタイルを取得
        cellStyle = firstRow.getCellStyleAt(PowerfailMonitorRowGroup.ENGNUM_COL);
        // 背景色
        if ((alarmInfo.getEngFlag() == EngineFlgConstants.EXIST)
                || (alarmInfo.getEngFlag() == EngineFlgConstants.EXIST_COMMON)
                || (alarmInfo.getEngFlag() == EngineFlgConstants.NONE_COMMON)) {
            // ENG設置状態が有、有(共有)、無(共有)の場合
            cellStyle.setBackground(ScreenColorConstants.BACK_ENG_PIECE);
        } else {
            // 上記以外
            cellStyle.setBackground(bgColor);
        }

        // ENG運転セルスタイルを取得
        cellStyle = firstRow.getCellStyleAt(PowerfailMonitorRowGroup.ENGOPT_COL);
        // 背景色
        if ((alarmInfo.getEngOpeCnt() > 0)
                || (alarmInfo.getEngOpeComCnt() > 0)) {
            // 運転中台数あり、または運転（共有）台数ありの場合
            cellStyle.setBackground(ScreenColorConstants.BACK_ENG_OPE);
        } else {
            // 運転中台数なしの場合
            cellStyle.setBackground(bgColor);
        }

        // ENG故障セルスタイルを取得
        cellStyle = firstRow.getCellStyleAt(PowerfailMonitorRowGroup.ENGTBL_COL);
        // 背景色
        if ((alarmInfo.getEngTrblCnt() > 0)
                || (alarmInfo.getEngTrblComCnt() > 0)) {
            // 故障台数あり、または故障（共有）台数ありの場合
            cellStyle.setBackground(ScreenColorConstants.BACK_ENG_TRBL);
        } else {
            // 故障台数なしの場合
            cellStyle.setBackground(bgColor);
        }

        // 運転可能時間
        cellStyle = firstRow.getCellStyleAt(PowerfailMonitorRowGroup.ENGOPTTIM_COL);
        // 背景色
        cellStyle.setBackground(bgColor);

        // 蓄電池放電残時間
        cellStyle = firstRow.getCellStyleAt(PowerfailMonitorRowGroup.DISCHARTIM_COL);
        // 背景色
        cellStyle.setBackground(bgColor);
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
        // 停電監視機能で使用する警報情報
        PowerfailMonitorAlarmInfo alarmInfo;
        // 表示されているテーブルより行グループリストを取得
        List rowGroupList = visibleTable.getSnapShotGroupRowList();
        // 監視装置ID
        String sotiId = null;
        // 行グループリストのサイズを取得
        int rowGroupListSize = rowGroupList.size();

        for (int i = 0; i < rowGroupListSize; i++) {

            // 行グループリストより行グループを取得
            PowerfailMonitorRowGroup rowGroup =
                (PowerfailMonitorRowGroup) rowGroupList.get(i);

            // 停電監視機能で使用する警報情報を取得
            alarmInfo = rowGroup.getAlarmInfo();

            // ビルＩＤが同じ場合
            if (billId.equals(alarmInfo.getBillId())) {

                // 警報情報から監視装置IDを取得
                sotiId = alarmInfo.getSotiId();

                // 監視装置IDが一致した場合
                if (sotiId.equals(rowGroup.getAlarmInfo().getSotiId())) {
                    // 行グループリストからレコードを削除
                    IBaseTableRowGroup removeTarget = (IBaseTableRowGroup)rowGroupList.remove(i);
                    // テーブルデータの削除
                    visibleTable.removeTableRowGroup(removeTarget);
                    break;
                }
            }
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
        PowerfailMonitorAlarmInfo alarmInfo;
        // 表示されているテーブルより行グループリストを取得
        List rowGroupList = visibleTable.getSnapShotGroupRowList();
        // 確認イベントの数を取得する
        int itemSize = items.length;
        // 行グループリストのサイズを取得
        int rowGroupListSize = rowGroupList.size();
        // ビルID
        String billId = null;
        // 監視装置ID
        String sotiId = null;

        for (int i = 0; i < itemSize; i++) {

            // ビルID
            billId = items[i].getBillId();
            // 監視装置ID
            sotiId = items[i].getSotiId();

            for (int j = 0; j < rowGroupListSize; j++) {

                // 停電監視機能で使用する警報情報を取得
                alarmInfo = ((PowerfailMonitorRowGroup) rowGroupList.get(j)).getAlarmInfo();

                // ビルＩＤが同じ場合
                if (billId.equals(alarmInfo.getBillId())
                    && sotiId.equals(alarmInfo.getSotiId())) {

                    // 行グループリストからレコードを削除
                    IBaseTableRowGroup removeTarget = (IBaseTableRowGroup)rowGroupList.remove(j);
                    // テーブルデータの削除
                    visibleTable.removeTableRowGroup(removeTarget);

                    break;
                }
            }
        }
    }

    /**
     * <p>[概 要] 監視装置ＩＤ重複チェックを行うためのHashSetを生成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param alarmInfoList 警報情報リスト
     * @return 監視装置ＩＤ重複チェック用HashSet
     */
    private HashSet createSotiIdCheckSet(List alarmInfoList) {

        // 監視装置ＩＤ重複チェックを行うための変数
        HashSet genIdCheckSet = new HashSet();

        // 警報キャッシュ参照リスト件数分処理繰返し
        int alarmInfoListCount = alarmInfoList.size();
        for (int i = 0; i < alarmInfoListCount; i++) {

            // 警報情報取得
            PowerfailMonitorAlarmInfo alarmInfo =
                (PowerfailMonitorAlarmInfo) alarmInfoList.get(i);
            // 警報ＩＤ重複チェック用の変数に設定
            genIdCheckSet.add(alarmInfo.getSotiId());
        }
        return genIdCheckSet;
    }

    /**
     * <p>[概 要] 行グループを削除するかどうかの判定フラグを取得します。</p>
     * <p>[詳 細] 警報確認無しのステータスで電文受信した場合、警報キャッシュ側の情報は削除されます。
     *            画面に不要な警報表示が残らないために、削除対象判定用に使用します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param genIdCheckSet 警報ＩＤ重複チェック用HashSet
     * @param rowGroup 行グループ
     * @param billId ビルID
     * @return 行グループ削除フラグ
     */
    private boolean judgeDeleteRowGroup(HashSet genIdCheckSet,
            PowerfailMonitorRowGroup rowGroup,
            String billId) {

        // イベントパラメータのビルＩＤが行グループのビルＩＤと等しい
        // かつ、行グループに紐付く発生警報ＩＤが警報キャッシュに存在しない場合
        if (billId != null
                && billId.equals(rowGroup.getAlarmInfo().getBillId())
                && !genIdCheckSet.contains(rowGroup.getAlarmInfo().getSotiId())) {

            // 対象の行グループ削除
            return true;
        }
        // 条件に一致しない場合、削除処理を行わない
        return false;
    }

    /**
     * <p>[概 要] 警報情報リストからビルＩＤと監視装置ＩＤが一致する警報情報を検索します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param billId ビルＩＤ
     * @param sotiId 監視装置ＩＤ
     * @param alarmInfoList 警報情報リスト
     * @return 一致する警報情報
     */
    private PowerfailMonitorAlarmInfo findPowerfailMonitorAlarmInfo(
            String billId,
            String sotiId,
            List alarmInfoList) {

        PowerfailMonitorAlarmInfo alarmInfo = null;

        int alarmInfoCount = alarmInfoList.size();
        for (int i = 0; i < alarmInfoCount; i++) {

            alarmInfo = (PowerfailMonitorAlarmInfo) alarmInfoList.get(i);
            if (alarmInfo != null
                && billId.equals(alarmInfo.getBillId())
                && sotiId.equals(alarmInfo.getSotiId())) {

                return alarmInfo;
            }
        }
        return null;
    }

    /**
     * <p>[概 要] 停電確認処理を実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param alarmInfo 停電情報
     */
    void powerfailConfirmActionPerformed(PowerfailMonitorAlarmInfo alarmInfo) {

        // 画面終了フラグを未終了に設定
        setFrameEndFlag(false);

        // 停電確認処理を非同期で行うスレッド開始
        PowerfailMonitorAlarmConfirmEventThread thread
            = new PowerfailMonitorAlarmConfirmEventThread(this, alarmInfo);
        thread.start();
    }

    /**
     * <p>[概 要] 停電消去時の画面描画を実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param detailBO 停電消去詳細情報
     */
    void executeEraseDisp(PowerfailEraseDetailBO detailBO) {

        if (MHH.isDebug()) {
            MHH.debug("停電消去時の画面描画開始");
        }

        String billId = detailBO.getBillId();
        String sotiId = detailBO.getSotiId();

        final BaseTable viewTable = getVisibleTable();
        List rowGroupList = viewTable.getSnapShotGroupRowList();

        // 表示されている行グループ数分処理を繰り返す
        int size = rowGroupList.size();
        for (int i = 0; i < size; i++) {

            // 行グループに格納されている警報情報を取得
            PowerfailMonitorAlarmInfo alarmInfo = ((PowerfailMonitorRowGroup) rowGroupList.get(i)).getAlarmInfo();
            // ビルIDと監視装置IDが一致した場合
            if ((billId.equals(alarmInfo.getBillId()))
                && (sotiId.equals(alarmInfo.getSotiId()))) {

                IBaseTableRowGroup removeTarget = (IBaseTableRowGroup)rowGroupList.remove(i);
                viewTable.removeTableRowGroup(removeTarget);

                break;
            }
        }
        // ボタン非活性制御
        doEnabledButton();

        if (MHH.isDebug()) {
            MHH.debug("停電消去時の画面描画終了");
        }
    }

    /**
     * <p>[概 要] 画面の受取パラメータを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 画面の受取パラメータ
     */
    PowerfailMonitorCP getCp() {
        return cp;
    }

    /**
     * <p>[概 要] 画面の受取パラメータを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newCp 画面の受取パラメータ
     */
    void setCp(PowerfailMonitorCP newCp) {
        cp = newCp;
    }

    /**
     * <p>[概 要] テーブルの最大幅を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return テーブルの最大幅
     */
    int getTableMaximumWidth() {
        return tableMaximumWidth;
    }

    /**
     * <p>[概 要] ボタンを活性化または非活性化にします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void doEnabledButton() {

        // 表示されているテーブルを取得
        BaseTable visibleTable = getVisibleTable();

        List rowGroupList = visibleTable.getSnapShotGroupRowList();
        int size = rowGroupList.size();

        // 表示されているテーブルに該当データがある場合
        if (0 < size) {

            // 並べ替えボタンを活性化
            buttonSort.setEnabled(true);
        } else {

            // 並べ替えボタンを非活性化
            buttonSort.setEnabled(false);
        }

        boolean updateBilFlg = false;
        HashSet udgenPowerfailBill = new HashSet();

        for (int i = 0; i < size; i++) {

            PowerfailMonitorAlarmInfo alarmInfo =
                ((PowerfailMonitorRowGroup) rowGroupList.get(i)).getAlarmInfo();

            // 発生中の場合
            if (alarmInfo.getHeHuFlg() == GenRestDistingConstants.GENERATING) {
                udgenPowerfailBill.add(alarmInfo.getBillId());
            }
            // 未確認の場合でかつ未確認ビルが存在しない場合
            if (alarmInfo.getUpdateFlg() & !updateBilFlg) {
                updateBilFlg = true;
            }
        }

        // 発生中ビルのラベル更新
        getLabelBillNum().setText(POWERFAIL_BILL_COUNT + String.valueOf(udgenPowerfailBill.size()));

        // 未確認ビルが存在する場合
        if (updateBilFlg) {

            // 文字色を赤に変更する
            buttonUpdateBilList.setForeground(ScreenColorConstants.CHAR_RENEW_BUIL_ON);
            // 背景色を緑に変更する
            buttonUpdateBilList.setBackground(ScreenColorConstants.BACK_RENEW_BUIL_ON);
            // 閉じるボタンを非活性化
            buttonClose.setEnabled(false);

        } else {

            // 更新ビル一覧ボタンの文字色をデフォルト色に変更する
            buttonUpdateBilList.setForeground(BaseColorConstants.FORE_WIDGETS);
            // 更新ビル一覧ボタンの背景色をデフォルト色に変更する
            buttonUpdateBilList.setBackground(BaseColorConstants.BACK_WIDGETS);
            // 閉じるボタンを活性化
            buttonClose.setEnabled(true);
        }
    }

    /**
     * <p>[概 要] 画面表示処理です。</p>
     * <p>[詳 細] 表示処理実行後、停電監視画面を最前面に表示します。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void formDisplay() {

        if (MHH.isDebug()) {
            MHH.debug("PowerfailMonitorCL.formDisplay: START");
        }

        // 停電監視画面ポップアップ要否判定
        if (!PowerfailMonitorPopupJudge.getInstance().isPowerfailMonitorPopupFlg()) {
            // ポップアップ処理不要の場合
            return;
        }

        // 現在の画面状態を取得する
        int state = getExtendedState();

        // 画面が最小化されている場合は元に戻す
        if ((state & ICONIFIED) != 0) {
            setExtendedState(state ^ ICONIFIED);
        }

        // CWII-1831 修正開始
        // jacob呼出しからJavaAPIによる処理へ修正
        // try {
        //     String programID = new String("SetWinPos.clsSetPos");
        //     String method = new String("clsSetPosMain");
        //     String title = new String("停電監視");
        //     String[] args = {title};
        //     jp.co.ntt_f.ops.client.base.util.ComUtil.call(programID, method, args);
        // } catch (ComUtilException ex) {
        //     if (MHH.isDebug()) {
        //         MHH.error(ex);
        //     }
        // }
        // 停電監視画面の常時最前面化を行い最前面に表示
        this.setAlwaysOnTop(true);

        // 常時最前面化を解除
        this.setAlwaysOnTop(false);
        // CWII-1831 修正終了

        // CW22-0128SI 追加開始
        // 非同期停電ビル警報受信通知の有無フラグに「無し」を設定
        PowerfailMonitorPopupJudge.getInstance().setAsyncPowerfailEventFlg(false);
        // CW22-0128SI 追加終了

        // 停電監視画面ポップアップ要否判定フラグにＯＦＦ設定
        PowerfailMonitorPopupJudge.getInstance().setPowerfailMonitorPopupFlg(false);

        if (MHH.isDebug()) {
            MHH.debug("PowerfailMonitorCL.formDisplay: END");
        }
    }

    /**
     * <p>[概 要] エラーダイアログを表示します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param messageId メッセージ ID
     */
    private void showErrorDialog(String messageId) {

        // エラーダイアログを表示
        dialog = MonitoringDialog.createDialog(
                this,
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

    // IV-V1-2-3 追加開始
    /**
     * <p>[概 要] 停電監視機能で使用する警報情報抽出条件です。</p>
     * <p>[詳 細] 蓄電池最短保持時間の詳細情報表示処理の際に使用されます。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[環 境] JDK 21.0.8, Raspberry 1.4.1</p>
     * <p>Copyright(c) 2027 NTT Anode Energy Corporation. All rights reserved.</p>
     * @author 石井 大樹
     */
    private static final class PowerfailMonitorTargetFinder implements IAlarmInfoFinder {

        /**
         * <p>[概 要] コンストラクタです。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         */
        private PowerfailMonitorTargetFinder() {
        }

        /**
         * <p>[概 要] 指定された警報情報が抽出条件に一致するかどうかを返します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @param alarmInfo 警報情報
         * @return 抽出条件に一致する場合は true、そうでなければ false
         */
        public boolean isTargetAlarmInfo(AlarmInfo alarmInfo) {

            // 発生・復旧識別が発生かつ、地気端子種別が蓄電池放電の場合
            if (alarmInfo != null
                    && alarmInfo.getGenRestDisting() == GenRestDistingConstants.GENERATING
                    && alarmInfo.getTikitansisbtCd() == TikiTansiSbtCdConstants.BATTERY_DISCHARGE) {
                return true;
            }
            return false;
        }
    }
    // IV-V1-2-3 追加終了
}

/*
 * $Log: PowerfailMonitorCL.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */
