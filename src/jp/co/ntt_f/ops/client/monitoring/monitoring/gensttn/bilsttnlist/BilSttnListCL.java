package jp.co.ntt_f.ops.client.monitoring.monitoring.gensttn.bilsttnlist;

import java.awt.Color;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.ComponentAdapter;
import java.awt.event.ComponentEvent;
// IV-V1-2-3 追加開始
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.event.MouseEvent;
import java.awt.event.MouseMotionListener;
import java.awt.Rectangle;
// IV-V1-2-3 追加終了
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
// IV-V1-2-3 追加開始
import java.util.HashMap;
import java.util.Map;
import java.util.TreeMap;
// IV-V1-2-3 追加終了
import javax.swing.JLabel;
import javax.swing.SwingUtilities;
// IV-V1-2-3 追加行
import javax.swing.ImageIcon;
// IV-V1-2-1 追加開始
import javax.swing.JScrollPane;
import javax.swing.JViewport;
import javax.swing.border.LineBorder;
// IV-V1-2-1 追加終了
import jp.co.ntt_f.ops.base.util.log.FatalErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
// CWK2-0268SI4 追加行
import jp.co.ntt_f.ops.base.util.misc.XMLUtil;
import jp.co.ntt_f.ops.client.base.control.ClientCommonInfo;
import jp.co.ntt_f.ops.client.base.gui.adapter.CloseButtonActionAdapter;
import jp.co.ntt_f.ops.client.base.gui.adapter.ContentPaneComponentAdapter;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseButton;
// IV-V1-2-1 変更行
//import jp.co.ntt_f.ops.client.base.gui.widgets.BaseCellStyle;
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.BaseCellStyle;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseFocusTraversalPolicy;
import jp.co.ntt_f.ops.client.base.gui.widgets.BasePanel;
// IV-V1-2-1 削除行
//import jp.co.ntt_f.ops.client.base.gui.widgets.BaseTableCellInfo;
// IV-V1-2-1 変更開始
//import jp.co.ntt_f.ops.client.base.gui.widgets.BaseTable;
//import jp.co.ntt_f.ops.client.base.gui.widgets.IBaseTableRowGroup;
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.BaseTable;
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.IBaseTableRowGroup;
// IV-V1-2-1 変更終了
// IV-V1-2-1 追加開始
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.BaseTableDataModel;
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.IBaseTableRow;
// IV-V1-2-1 追加終了
import jp.co.ntt_f.ops.client.base.util.ClientUtil;
import jp.co.ntt_f.ops.client.base.util.CsvHelper;
import jp.co.ntt_f.ops.client.base.util.CsvHelperException;
import jp.co.ntt_f.ops.client.base.util.FontFactory;
// IV-V1-2-1 追加行
import jp.co.ntt_f.ops.client.base.util.GraphicsUtil;
import jp.co.ntt_f.ops.client.base.util.XsltHelper;
import jp.co.ntt_f.ops.client.base.util.XsltHelperException;
import jp.co.ntt_f.ops.client.common.constants.BaseColorConstants;
import jp.co.ntt_f.ops.client.common.constants.ClientCommonPathConstants;
import jp.co.ntt_f.ops.client.common.constants.DialogConstants;
import jp.co.ntt_f.ops.client.common.constants.ScreenColorConstants;
import jp.co.ntt_f.ops.client.common.util.misc.FileNameMaker;
import jp.co.ntt_f.ops.client.common.util.misc.HtmlUtil;
import jp.co.ntt_f.ops.client.monitoring.monitoring.base.AbstractAsyncFrame;
import jp.co.ntt_f.ops.client.monitoring.monitoring.base.AsyncEventParameters;
import jp.co.ntt_f.ops.client.monitoring.monitoring.base.CommonAlarmEventParameters;
// IV-V1-2-1 変更行
//import jp.co.ntt_f.ops.client.monitoring.monitoring.base.IDoubleBufferedTableOwner;
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.IDoubleBufferedTableOwner;
import jp.co.ntt_f.ops.client.monitoring.monitoring.base.IFilterParentFrame;
import jp.co.ntt_f.ops.client.monitoring.monitoring.base.KeihoMskChangeEventParameters;
import jp.co.ntt_f.ops.client.monitoring.monitoring.base.ManyAlrmMskSetEventParameters;
import jp.co.ntt_f.ops.client.monitoring.monitoring.base.ManyAlrmMskUnLockEventParameters;
import jp.co.ntt_f.ops.client.monitoring.monitoring.base.MonitoringDialog;
import jp.co.ntt_f.ops.client.monitoring.monitoring.base.MonitoringEvent;
import jp.co.ntt_f.ops.client.monitoring.monitoring.base.StateChangeEventParameters;
import jp.co.ntt_f.ops.client.monitoring.monitoring.base.TokuteiFlgEventParameters;
// IV-V1-2-3 追加行
import jp.co.ntt_f.ops.client.monitoring.monitoring.common.constants.GenRestDistingConstants;
import jp.co.ntt_f.ops.client.monitoring.monitoring.commonitormanage.commonitormanage.AlarmCacheException;
import jp.co.ntt_f.ops.client.monitoring.monitoring.commonitormanage.commonitormanage.AlarmCacheManager;
// IV-V1-2-3 追加開始
import jp.co.ntt_f.ops.client.monitoring.monitoring.common.TextHelper;
import jp.co.ntt_f.ops.client.monitoring.monitoring.commonitormanage.commonitormanage.AlarmInfo;
import jp.co.ntt_f.ops.client.monitoring.monitoring.commonitormanage.commonitormanage.BillInfo;
import jp.co.ntt_f.ops.client.monitoring.monitoring.commonitormanage.commonitormanage.EquipOpeStatInfo;
import jp.co.ntt_f.ops.client.monitoring.monitoring.commonitormanage.commonitormanage.IAlarmInfoFinder;
import jp.co.ntt_f.ops.client.monitoring.monitoring.commonitormanage.commonitormanage.UdgenAlarmInfo;
// IV-V1-2-3 追加終了
import jp.co.ntt_f.ops.client.monitoring.monitoring.commonitormanage.commonitormanage.MonitoringScreenManager;
import jp.co.ntt_f.ops.client.monitoring.monitoring.gensttn.bilsttnlist.BilSttnListRowGroup.FirstTableRow;
import jp.co.ntt_f.ops.client.monitoring.monitoring.gensttn.bilsttnlist.BilSttnListRowGroup.SecondTableRow;
import jp.co.ntt_f.ops.client.monitoring.monitoring.gensttn.bilsttnlistfilter.BilSttnListFilterCL;
// IV-V1-2-3 追加開始
import jp.co.ntt_f.ops.client.monitoring.monitoring.gensttn.bilsttnlistfilter.BilSttnListFilterBillInfoCacheReader;
import jp.co.ntt_f.ops.client.monitoring.monitoring.gensttn.bilsttnlistfilter.BilSttnListFilterDetailInfo;
// IV-V1-2-3 追加終了
import jp.co.ntt_f.ops.client.support.general.menuindicator.menuindicator.MenuIndicatorCL;
import jp.co.ntt_f.ops.client.support.general.sort.sort.ISortCondInputCallBack;
import jp.co.ntt_f.ops.client.support.general.sort.sort.SortCondInputCL;
import jp.co.ntt_f.ops.client.support.general.sort.sort.SortCondInputCP;
import jp.co.ntt_f.ops.common.constants.EngineFlgConstants;
// IV-V1-2-3 追加行
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.common.constants.PaddingCharConstants;
// IV-V1-2-3 追加開始
import jp.co.ntt_f.ops.common.constants.EngBatSbtCdConstants;
import jp.co.ntt_f.ops.common.constants.TikiTansiSbtCdConstants;
// IV-V1-2-3 追加終了
import jp.co.ntt_f.ops.common.constants.TokuteiFlgConstants;
import jp.co.ntt_f.ops.common.constants.XslFileNameConstants;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
//IV-V1-2-1 削除開始
//import com.klg.jclass.table.JCCellRange;
//import com.klg.jclass.table.JCTableEnum;
//IV-V1-2-1 削除終了

/**
 * <p>[概 要] 設備監視システム ビル状況一覧機能の画面です。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] JDK 21.0.8, Raspberry 1.4.1</p>
 * <p>[履 歴] 2006/05/02 CWK2-0148 SP  対応。
 *            2006/05/04 CWK2-0233 SI4 対応。
 *            2006/06/05 CWK2-0268 SI4 対応。
 *            2006/08/23 CWK2-0087 FC2 対応。
 *            2006/09/06 CWK2-0050 PT3 対応。
 *            2006/09/15 CWK2-0035 PT3 対応。
 *            2006/10/13 CWK2-0136 MA  対応。
 *            2006/12/20 v2_2-15 変更。</p>
 *            2007/09/20 v3_1-99 変更。
 *            2008/03/14 CW31-0368SI 修正。
 *            2026/02/09 IV-V1-2-1 変更。
 *            2026/02/09 IV-V1-2-3 変更。</p>
 * <p>Copyright(c) 2005,2027 NTT Anode Energy Corporation. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 服部 真一
 * @author 2006/05/02 橋本 浩一 CWK2-0148 SP  バグ修正
 * @author 2006/05/04 原口 雅則 CWK2-0233 SI4 バグ修正
 * @author 2006/06/05 梶村 健太 CWK2-0268 SI4 バグ修正
 * @author 2006/08/23 鈴木 加奈 CWK2-0087 FC2 メッセージ変更
 * @author 2006/09/06 西村 正英 CWK2-0050 PT3 バグ修正
 * @author 2006/09/13 梶村 健太 CWK2-0035 PT3 バグ修正
 * @author 2006/10/13 原口 雅則 CWK2-0136 MA  バグ修正
 * @author 2006/12/20 鄭林琳 v2_2-15 変更
 * @author 2007/09/20 方頴慧 v3_1-99 変更
 * @author 2008/03/14 方頴慧 CW31-0368SI 修正
 * @author 2026/02/09 石井 大樹 IV-V1-2-1 変更
 * @author 2026/02/09 石井 大樹 IV-V1-2-3 変更
 */
public class BilSttnListCL extends AbstractAsyncFrame
    implements ISortCondInputCallBack, IFilterParentFrame, IDoubleBufferedTableOwner {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: BilSttnListCL.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * 機能 ID にビル状況一覧の画面ID を設定します。
     */
    public static final String FUNCTION_ID = "A021000";

    /**
     * 機能名にビル状況一覧の画面名を設定します。
     */
    private static final String FUNCTION_NAME = "ビル状況一覧";

    /**
     * テーブルカラムヘッダーのカラムの幅です。
     */
    //v2_2-15変更行
    //public static final int[] TABLE_COLUMN_WIDTH = {0, 0, 0, 140,
    //        0, 262, 0, 21, 30, 16, 50, 50, 50, 50, 21, 85, 23, 23, 23, 60, 21, 60, 0, 0, 0, 0, 0, 0, 0, 0};
    // IV-V1-2-1 変更行    
    //public static final int[] TABLE_COLUMN_WIDTH = {0, 0, 0, 140,
    //        0, 254, 0, 21, 21, 16, 50, 50, 50, 50, 21, 102, 23, 23, 23, 60, 21, 60, 0, 0, 0, 0, 0, 0, 0, 0};
    public static final int[] TABLE_COLUMN_WIDTH = {140, 254, 25, 21, 21, 16, 50, 50, 50, 50, 21, 102, 23, 23, 23, 60, 21, 80};

    /**
     * ブラウザの表示に失敗した際に使用するメッセージ ID です。
     */
    private static final String ID_DISP_ERROR = "CZ00115";

    /**
     * ファイル出力に失敗した際に使用するメッセージ ID です。
     */
    private static final String ID_OUTPUT_ERROR = "CZ00112";

    /**
     * システムエラーの際に使用するメッセージ ID です。 ( クライアント側 )
     */
    private static final String ID_SYSTEM_ERROR = "CZ00102";

    // CWK2-0087 FC2 追加開始
    /**
     * システムエラーの場合に出力する異常ログのメッセージＩＤです。
     */
    private static final String ID_SYSTEM_ERROR_LOG = "LZ00104";
    // CWK2-0087 FC2 追加終了

    /**
     * デバッグログを出力するための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
            .getMessageHandlingHelper(BilSttnListCL.class);

    /**
     * 並べ替え条件画面への引渡し情報です。
     */
    private static final String[][] LIST_ITEM_VALUE = {
            {"", "00"},
            {"エリア", "0"},
            {"県域", "2"},
            {"サービスセンタ", "32"},
            {"ビルランク", "27"},
            {"ビル", "6"},
            {"資産管理会社", "34"},
            {"故障警報 ＳＭＪ Ｍ系", "10"},
            {"故障警報 ＳＭＪ Ｂ系", "40"},
            {"故障警報 ＭＪ   Ｍ系", "11"},
            {"故障警報 ＭＪ   Ｂ系", "41"},
            {"故障警報 ＭＮ   Ｍ系", "12"},
            {"故障警報 ＭＮ   Ｂ系", "42"},
            {"通信異常警報    Ｍ系", "13"},
            {"通信異常警報    Ｂ系", "43"},
            {"停電警報        Ｍ系", "14"},
            {"停電警報        Ｂ系", "44"}};

    /**
     * ＣＳＶテーブルヘッダー項目です。
     */
    private static final String[] CSV_HEADER_CSV = {"エリア", "県域", "サービスセンタ", "ビルランク", "ビル", "ビル読み仮名", "ビル資産管理会社",
            "ビル状態（特定作業）", "ビル状態（入局）", "ビル状態（警報マスク）", "Ｍ系ＳＭＪ", "Ｍ系ＭＪ", "Ｍ系ＭＮ", "Ｍ系通信異常", "Ｍ系停電",
            "Ｍ系停電発生日時", "Ｍ系停電経過時間", "Ｂ系ＳＭＪ", "Ｂ系ＭＪ", "Ｂ系ＭＮ", "Ｂ系通信異常", "Ｂ系停電", "ＥＮＧ台数", "ＥＮＧ運転",
            // CW31-0368SI 修正開始
            //v3_1-99 変更行
            //"ＥＮＧ故障", "ＥＮＧ運転可能時間", "蓄電池状態充電", "蓄電池状態放電残時間（４８Ｖ系）", "蓄電池状態放電残時間（その他）"};
            //"ＥＮＧ故障", "ＥＮＧ運転可能時間", "蓄電池状態充電", "蓄電池状態最短保持時間（４８Ｖ系）", "蓄電池状態最短保持時間（その他）"};
            "ＥＮＧ故障", "ＥＮＧ運転可能時間", "蓄電池状態充電", "蓄電池状態最短保持時間（－４８Ｖ系）", "蓄電池状態最短保持時間（その他）"};
            // CW31-0368SI 修正終了

    // CWK2-0050 PT3 追加開始
    /**
     * マウスアダプターです。
     */
    private BilSttnListMouseAdapter mouseAdapter = new BilSttnListMouseAdapter(this);
    // CWK2-0050 PT3 追加終了

    /**
     * メインパネルです。
     */
    private BasePanel panelMain = null;

    /**
     * ヘッダーパネルです。
     */
    private BasePanel headerPanel;

    /**
     * フッターパネルです。
     */
    private BasePanel footerPanel;

    /**
     * ダイアログです。
     */
    private MonitoringDialog dialog;

    /**
     * 画面終了フラグです。
     */
    private boolean frameEndFlag;

    /**
     * 並べ替えボタンです。
     */
    private BaseButton buttonSort = null;

    /**
     * 印刷ボタンです。
     */
    private BaseButton buttonPrint = null;

    /**
     * ファイル出力ボタンです。
     */
    private BaseButton buttonOutPut = null;

    /**
     * フィルタボタンです。
     */
    private BaseButton buttonFilter = null;

    /**
     * 閉じるボタンです。
     */
    private BaseButton buttonClose = null;

    /**
     * ビル状況一覧画面テーブルです。
     */
    private BaseTable tableSrcList = null;

    /**
     * ビル状況一覧画面バッファーテーブルです。
     */
    private BaseTable bufferTableSrcList = null;

    // IV-V1-2-1 追加開始
    /**
     * ヘッダーテーブルです。
     */
    private BaseTable headerTable = null;

    /**
     *  スクロールペインです。
     */
    private JScrollPane sPane;

    /**
     *  画面の横幅（リサイズ不可のため固定）です。
     */
    private static final int FRAME_WIDTH = 1069;

    /**
     *  画面の初期状態の高さです。
     */
    private static final int FRAME_HEIGHT = 505;

    /**
     *  画面幅固定用（縦方向のみリサイズ可能にする）です。
     */
    private int fixedFrameWidth = -1;
    // IV-V1-2-1 追加終了

    /**
     * 並べ替え条件入力画面です。
     */
    private SortCondInputCL sortCondInputCL = null;

    /**
     * 所有者／並べ替え条件入力画面間の遷移パラメータ情報です。
     */
    private SortCondInputCP sortCondInputCP = null;

    /**
     * 優先されるキーのコードです。
     */
    private String[] priorityCode = {"28", "28", "28"};

    /**
     * 優先されるキーの昇順・降順条件です。
     */
    private boolean[] priorityOrder = {true, true, true};

    // CWK2-0136 MA 追加開始
    /**
     * １頁の規定行数です。
     */
    private static final int PAGE_LINE = 36;
    // CWK2-0136 MA 追加終了

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public BilSttnListCL() {

        // IV-V1-2-1 変更行
        // super(true, true, 1024);
        super(true, true, FRAME_WIDTH + GraphicsUtil.WINDOW_MARGIN_LEFT + GraphicsUtil.WINDOW_MARGIN_RIGHT);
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
        // IV-V1-2-1 変更行
        //this.setBounds(ClientUtil.getKeepRectangle(FUNCTION_ID, 1024, 505));
        this.setBounds(ClientUtil.getKeepRectangle(FUNCTION_ID, FRAME_WIDTH + GraphicsUtil.WINDOW_MARGIN_LEFT + GraphicsUtil.WINDOW_MARGIN_RIGHT,
                        FRAME_HEIGHT + GraphicsUtil.WINDOW_MARGIN_TOP + GraphicsUtil.WINDOW_MARGIN_BOTTOM).x,
                       ClientUtil.getKeepRectangle(FUNCTION_ID, FRAME_WIDTH + GraphicsUtil.WINDOW_MARGIN_LEFT + GraphicsUtil.WINDOW_MARGIN_RIGHT, 
                        FRAME_HEIGHT + GraphicsUtil.WINDOW_MARGIN_TOP + GraphicsUtil.WINDOW_MARGIN_BOTTOM).y,
                       FRAME_WIDTH  + GraphicsUtil.WINDOW_MARGIN_LEFT + GraphicsUtil.WINDOW_MARGIN_RIGHT,
                       FRAME_HEIGHT + GraphicsUtil.WINDOW_MARGIN_TOP + GraphicsUtil.WINDOW_MARGIN_BOTTOM);
        // IV-V1-2-1 追加開始
        // 縦方向のみリサイズ可（幅固定）
        fixedFrameWidth = FRAME_WIDTH + GraphicsUtil.WINDOW_MARGIN_LEFT + GraphicsUtil.WINDOW_MARGIN_RIGHT;
        this.addComponentListener(new ComponentAdapter() {
            @Override
            public void componentResized(ComponentEvent e) {
                if (fixedFrameWidth <= 0) {
                    return;
                }
                Rectangle r = getBounds();
                if (r.width != fixedFrameWidth) {
                    // 幅だけ元に戻す（高さはユーザー操作を許容）
                    setBounds(r.x, r.y, fixedFrameWidth, r.height);
                }
            }
        });

        // 過縮小防止の設定
        this.setMinimumSize(new Dimension(fixedFrameWidth, 130));
        this.setMaximumSize(new Dimension(FRAME_WIDTH + GraphicsUtil.WINDOW_MARGIN_LEFT + GraphicsUtil.WINDOW_MARGIN_RIGHT, Integer.MAX_VALUE));
        // IV-V1-2-1 追加終了
        // コンテントペインを設定
        this.setContentPane(getPanelMain());
        // フィルタボタンを活性化または非活性化に設定
        this.doEnabledFilterButton();

        // フォーカストラヴァーサルポリシーを生成
        BaseFocusTraversalPolicy order = new BaseFocusTraversalPolicy();
        // 「並び替えボタン」をフォーカスオーダー次に設定
        order.addOrderComponent(buttonSort);
        // 「印刷ボタン」をフォーカスオーダー次に設定
        order.addOrderComponent(buttonPrint);
        // 「ファイル出力ボタン」をフォーカスオーダー次に設定
        order.addOrderComponent(buttonOutPut);
        // 「フィルタボタン」をフォーカスオーダー次に設定
        order.addOrderComponent(buttonFilter);
        // 「閉じるボタン」をフォーカスオーダー次に設定
        order.addOrderComponent(buttonClose);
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

        // 画面終了フラグが終了の場合
        if (isFrameClosed()) {

            // 閉じる実行処理
            closeActionPerformed();
        }
    }

    /**
     * <p>[概 要] 画面を閉じます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public void closeActionPerformed() {

        // 監視画面管理情報よりビル状況一覧画面を削除
        MonitoringScreenManager.getInstance().removeAlarmListener(FUNCTION_ID);

        // メニューインジケータへビル状況一覧画面が閉じられたことを通知
        MenuIndicatorCL.getInstance().menuReturn(FUNCTION_ID);

        // フレームを破棄
        dispose();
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
            // IV-V1-2-1 追加行0407
            // panelMain 自体の初期サイズを明示
            panelMain.setSize(FRAME_WIDTH, 610);
            panelMain.add(getHeaderPanel(), null);
            // IV-V1-2-1 削除開始
            // panelMain.add(getTableSrcList(), null);
            // panelMain.add(getBufferTableSrcList(), null);
            // IV-V1-2-1 削除終了            
            panelMain.add(getFooterPanel(), null);

            // IV-V1-2-1 追加開始
            // スクロールバーの表示設定（垂直は表示、水平は非表示）
            sPane = new JScrollPane(JScrollPane.VERTICAL_SCROLLBAR_ALWAYS, JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);
            sPane.setLocation(8, 98);
            sPane.setSize(1044, 470);
            sPane.setViewport(new JViewport());
            sPane.getViewport().setBackground(BaseColorConstants.BACK_WIDGETS);
            sPane.setBorder(new LineBorder(Color.BLACK, 0));
            sPane.setVisible(true);
            
            // ヘッダーテーブル作成
            headerTable = createTable();
            
            // カラムヘッダーを生成
            IBaseTableRowGroup columnHeader = BilSttnListRowGroup.createColumnHeader();
            
            // ヘッダーテーブルにカラムヘッダーを設定
            headerTable.setColumnHeader(columnHeader);
            headerTable.setLocation(8,35);
            headerTable.setSize(1052, 63);
            
            // ヘッダーテーブル用のスクロールペインを生成
            JScrollPane sPaneHeader = new JScrollPane(JScrollPane.VERTICAL_SCROLLBAR_NEVER, JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);
            sPaneHeader.setLocation(8, 35);
            sPaneHeader.setSize(1052, 63);
            sPaneHeader.setVisible(true);
            sPaneHeader.setViewportView(headerTable);
            sPaneHeader.setBorder(new LineBorder(Color.BLACK, 0));
            // スクロールペインのスクロールバー表示領域の背景色を設定
            sPaneHeader.getViewport().setBackground(BaseColorConstants.BACK_WIDGETS);
            panelMain.add(sPaneHeader,null);
            
            // テーブル作成
            getTableSrcList();
            
            // バッファーテーブル作成
            getBufferTableSrcList();

            // 初期表示はテーブルを viewport に設定
            sPane.setViewportView(tableSrcList);
            
            panelMain.add(sPane,null);
            // IV-V1-2-1 追加終了

            // コンテントペインコンポーネントリスナーを生成
            ContentPaneComponentAdapter cpca = new ContentPaneComponentAdapter();
            // 描画する領域の高さを設定
            // IV-V1-2-1 変更開始
            // cpca.setViewHeight(470);
            cpca.setViewHeight(panelMain.getHeight());
            // ヘッダ区画の高さを設定
            // cpca.setHeaderHeight(35);
            cpca.setHeaderHeight(98);
            // リサイズコンポネント区画の最低描画の高さを設定
            //cpca.setMinimumResizeHeight(110);
            cpca.setMinimumResizeHeight(50);
            // フッタ区画の高さを設定
            cpca.setFooterHeight(35);
            // ビル状況一覧テーブルのリサイズと再配置するコンポーネントを登録
            // cpca.addResizeComponent(tableSrcList);
            cpca.addResizeComponent(sPane);
            // // ビル状況一覧バッファーテーブルのリサイズと再配置するコンポーネントを登録
            // cpca.addResizeComponent(bufferTableSrcList);
            // IV-V1-2-1 変更終了
            // 再配置するコンポーネントを登録(リサイズしない)
            cpca.addRelocationComponent(footerPanel);
            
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
    private BasePanel getHeaderPanel() {

        if (headerPanel == null) {

            headerPanel = new BasePanel();
            
            headerPanel.setLocation(0, 0);
            // IV-V1-2-1 変更行
            // headerPanel.setSize(1024, 30);
            headerPanel.setSize(FRAME_WIDTH + GraphicsUtil.WINDOW_MARGIN_LEFT + GraphicsUtil.WINDOW_MARGIN_RIGHT, 30);
            headerPanel.setLayout(null);
            headerPanel.add(getButtonSort(), null);
            headerPanel.add(getButtonPrint(), null);
            headerPanel.add(getButtonOutPut(), null);
            headerPanel.add(getButtonFilter(), null);
        }
        return headerPanel;
    }

    /**
     * <p>[概 要] フッタパネルを生成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return フッタパネル
     */
    private BasePanel getFooterPanel() {

        if (footerPanel == null) {

            footerPanel = new BasePanel();
            // IV-V1-2-1 変更開始
            //footerPanel.setLocation(0, 440);
            footerPanel.setLocation(0, 580);
            // footerPanel.setSize(1020, 30);
            footerPanel.setSize(FRAME_WIDTH + GraphicsUtil.WINDOW_MARGIN_LEFT + GraphicsUtil.WINDOW_MARGIN_RIGHT, 30);
            // IV-V1-2-1 変更終了
            footerPanel.setLayout(null);
            footerPanel.add(getButtonClose(), null);
        }
        return footerPanel;
    }

    /**
     * <p>[概 要] 画面の初期要求処理を行います。</p>
     * <p>[詳 細] イベントスレッドをスタートさせます。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public void displayBilSttnListCL() {

        // 画面終了フラグを終了に設定
        setFrameEndFlag(true);

        // 警報キャッシュへ初期読み込みを行うスレッドを生成
        BilSttnListFrameInitThread thread = new BilSttnListFrameInitThread(this);
        // 警報キャッシュへ初期読み込みを行うスレッドを開始
        thread.start();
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
            buttonSort.setLocation(10, 5);
            buttonSort.setText("並べ替え");
            buttonSort.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {

                    try {

                        // 並べ替え実行処理
                        buttonSortActionPerformed();
                    } catch (Exception exception) {

                        // システム異常ログを出力
                        // CWK2-0087 FC2 修正行
                        //writeFatalErroLog(ID_SYSTEM_ERROR, exception);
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
     * <p>[概 要] 子画面表示ボタンを押下すると呼び出されます。</p>
     * <p>[詳 細] 遷移パラメータ情報を生成し、子画面に渡します。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void buttonSortActionPerformed() {

        // 並べ替え条件入力画面を生成
        sortCondInputCL = new SortCondInputCL(this, LIST_ITEM_VALUE);
        // 並べ替え条件入力画面を表示
        sortCondInputCL.displaySortCondInput();
    }

    /**
     * <p>[概 要] 並べ替え条件入力画面から遷移パラメータ情報を受けます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSortCondInputCP 並べ替え条件入力画面から受け取った遷移パラメータ情報
     */
    public void sortCondInputCallBack(SortCondInputCP newSortCondInputCP) {

        // 前回の遷移パラメータ情報と同じ場合
        if (!newSortCondInputCP.hasChanged()) {

            return;
        }

        // 並べ替え条件入力画面から受け取った遷移パラメータ情報を設定
        this.sortCondInputCP = newSortCondInputCP;

        priorityCode[0] = LIST_ITEM_VALUE[newSortCondInputCP.getFirstSelectedIndex()][1];
        priorityCode[1] = LIST_ITEM_VALUE[newSortCondInputCP.getSecondSelectedIndex()][1];
        priorityCode[2] = LIST_ITEM_VALUE[newSortCondInputCP.getThirdSelectedIndex()][1];

        priorityOrder[0] = sortCondInputCP.isFirstOrderAscending();
        priorityOrder[1] = sortCondInputCP.isSecondOrderAscending();
        priorityOrder[2] = sortCondInputCP.isThirdOrderAscending();

        // 画面終了フラグを未終了に設定
        setFrameEndFlag(false);

        // ビル状況一覧テーブルの更新を非同期で行う為のスレッドを生成
        BilSttnListTableUpdThread thread = new BilSttnListTableUpdThread(this,
                                                                         priorityCode,
                                                                         priorityOrder,
                                                                         false);
        // ビル状況一覧テーブルの更新を非同期で行う為のスレッドを開始
        thread.start();
    }

    /**
     * <p>[概 要] 並べ替え条件入力画面へ譲渡する遷移パラメータ情報を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 並べ替え条件入力画面へ譲渡する遷移パラメータ情報
     */
    public SortCondInputCP getSortCondInputCP() {

        // 遷移パラメータ情報がない場合
        if (sortCondInputCP == null) {

            // 遷移パラメータ情報を生成
            sortCondInputCP = new SortCondInputCP();
        }
        return sortCondInputCP;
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
            buttonPrint.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {

                    try {

                        // 印刷実行処理
                        buttonPrintActionPerformed();
                    } catch (Exception exception) {

                        // システム異常ログを出力
                        // CWK2-0087 FC2 修正行
                        //writeFatalErroLog(ID_SYSTEM_ERROR, exception);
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
     * <p>[概 要] ファイル出力ボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ファイル出力ボタン
     */
    private BaseButton getButtonOutPut() {

        if (buttonOutPut == null) {

            buttonOutPut = new BaseButton();
            buttonOutPut.setLocation(240, 5);
            buttonOutPut.setText("ファイル出力");
            buttonOutPut.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {

                    try {

                        // ファイル出力実行処理
                        buttonOutPutActionPerformed();
                    } catch (Exception exception) {

                        // システム異常ログを出力
                        // CWK2-0087 FC2 修正行
                        //writeFatalErroLog(ID_SYSTEM_ERROR, exception);
                        writeFatalErroLog(ID_SYSTEM_ERROR_LOG, exception);

                        // 画面終了フラグを終了に設定
                        setFrameEndFlag(true);

                        // エラーダイアログを表示
                        showErrorDialog(ID_SYSTEM_ERROR);
                    }
                }
            });
        }
        return buttonOutPut;
    }

    /**
     * <p>[概 要] フィルターボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return フィルタボタン
     */
    private BaseButton getButtonFilter() {

        if (buttonFilter == null) {

            buttonFilter = new BaseButton();
            buttonFilter.setLocation(355, 5);
            buttonFilter.setText("フィルタ");
            buttonFilter.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {

                    try {

                        // フィルタ実行処理
                        buttonFilterActionPerformed();
                    } catch (Exception exception) {

                        // システム異常ログを出力
                        // CWK2-0087 FC2
                        //writeFatalErroLog(ID_SYSTEM_ERROR, exception);
                        writeFatalErroLog(ID_SYSTEM_ERROR_LOG, exception);

                        // 画面終了フラグを終了に設定
                        setFrameEndFlag(true);

                        // エラーダイアログを表示
                        showErrorDialog(ID_SYSTEM_ERROR);
                    }
                }
            });
        }
        return buttonFilter;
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
            // IV-V1-2-1 変更行
            //buttonClose.setLocation(894, 0);
            buttonClose.setLocation(930, 0);
            buttonClose.setText("閉じる");
            // 閉じるボタンのアダプター設定
            buttonClose.addActionListener(new CloseButtonActionAdapter(this));
        }
        return buttonClose;
    }

    /**
     * <p>[概 要] フィルタボタンを押下すると呼び出されます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void buttonFilterActionPerformed() {

        // ボタン非活性
        buttonFilter.setEnabled(false);

        // ビル状況一覧（フィルタ）画面を生成
        BilSttnListFilterCL bilSttnFilcl = new BilSttnListFilterCL();
        // 画面を表示
        bilSttnFilcl.setVisible(true);
        // 初期情報取得処理を実行
        bilSttnFilcl.displayBilSttnListFilterCL();
    }

    /**
     * <p>[概 要] ビル状況一覧テーブルを返します。</p>
     * <p>[詳 細] カラムヘッダーを生成します。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビル状況一覧テーブル
     */
    private BaseTable getTableSrcList() {

        if (tableSrcList == null) {

            tableSrcList = createTable();
            // テーブルのサイズと位置を設定
            // IV-V1-2-1 変更行
            //tableSrcList.setLocation(10, 35);
            tableSrcList.setLocation(0, 0);
            // IV-V1-2-1 削除行
            //tableSrcList.setSize(1006, 398);
            // テーブルを表示に設定
            tableSrcList.setVisible(true);
        }
        return tableSrcList;
    }

    /**
     * <p>[概 要] ビル状況一覧バッファテーブルを返します。</p>
     * <p>[詳 細] カラムヘッダーを生成します。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビル状況一覧バッファテーブル
     */
    private BaseTable getBufferTableSrcList() {

        if (bufferTableSrcList == null) {

            bufferTableSrcList = createTable();
            // バッファテーブルのサイズと位置を設定
            //IV-V1-2-1 変更行
            //bufferTableSrcList.setLocation(10, 35);
            bufferTableSrcList.setLocation(0, 0);
            // IV-V1-2-1 削除行
            //bufferTableSrcList.setSize(1006, 398);
            // バッファテーブルを非表示に設定
            bufferTableSrcList.setVisible(false);
        }
        return bufferTableSrcList;
    }

    /**
     * <p>[概 要] ビル状況一覧画面テーブルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 一覧画面テーブル
     */
    private BaseTable createTable() {

        // IV-V1-2-1 変更開始
        // BaseTable table = new BaseTable();

        // テーブルのデータモデルを生成
        BaseTableDataModel model = new BaseTableDataModel();
        BaseTable table = new BaseTable(model, TABLE_COLUMN_WIDTH) {
            // ビル名称・資産管理会社名称特異情報項目セルにツールチップ設定処理
            @Override
            public String getToolTipText(MouseEvent e) {
                int row = rowAtPoint(e.getPoint());
                int col = columnAtPoint(e.getPoint());
        
                Object value = getValueAt(row,col);
                
                // 特異情報有りマークが表示されている場合
                if(value instanceof ImageIcon) {
                    return TextHelper.createTokuiInfoToolTipText();
                }
                
                // テーブルからデータソースを取得
                BaseTableDataModel tableDataModel = getBaseTableDataModel();
                // マウスでポイントされたテーブル行のインスタンスを取得
                IBaseTableRow tableRowGroup = tableDataModel.getTableRowView(row);
                // 行が所属する行グループを取得
                IBaseTableRowGroup group = tableRowGroup.getTableRowGroup();
                
                
                // 蓄電池最短保持時間の詳細情報表示
                if (col == BilSttnListRowGroup.DISCHARTIM_COL) {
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
        // IV-V1-2-1 変更終了

        // IV-V1-2-1 削除開始
        // // 垂直方向のスクロールバーを常に表示するよう設定
        // table.setVertSBDisplay(JCTableEnum.SCROLLBAR_AS_NEEDED);
        // // テーブルの行の高さを21ピクセルで設定
        // table.setPixelHeight(JCTableEnum.ALL, 21);
        // // セルタイプを設定
        // table.getCellAreaHandler().setTableCellInfo(new BaseTableCellInfo());

        // // カラムヘッダーを生成
        // IBaseTableRowGroup columnHeader = BilSttnListRowGroup.createColumnHeader();

        // // テーブルにカラムヘッダーを設定
        // table.setColumnHeader(columnHeader, TABLE_COLUMN_WIDTH);

        // // テーブルのカラムヘッダーのスパン(マージ)を設定
        // table.addSpannedRange(new JCCellRange(0, 0, 2, 0));
        // table.addSpannedRange(new JCCellRange(0, 1, 2, 1));
        // table.addSpannedRange(new JCCellRange(0, 2, 2, 2));
        // table.addSpannedRange(new JCCellRange(0, 3, 2, 3));
        // table.addSpannedRange(new JCCellRange(0, 4, 2, 4));
        // table.addSpannedRange(new JCCellRange(0, 5, 2, 5));

        // table.addSpannedRange(new JCCellRange(0, 6, 2, 6));
        // table.addSpannedRange(new JCCellRange(0, 7, 2, 7));
        // table.addSpannedRange(new JCCellRange(0, 8, 2, 8));
        // table.addSpannedRange(new JCCellRange(0, 9, 1, 9));
        // table.addSpannedRange(new JCCellRange(0, 10, 1, 12));
        // table.addSpannedRange(new JCCellRange(0, 13, 2, 13));
        // table.addSpannedRange(new JCCellRange(0, 14, 0, 14));
        // table.addSpannedRange(new JCCellRange(0, 16, 0, 19));

        // table.addSpannedRange(new JCCellRange(0, 20, 0, 21));
        // table.addSpannedRange(new JCCellRange(1, 20, 2, 20));
        // table.addSpannedRange(new JCCellRange(1, 21, 2, 21));

        // table.addSpannedRange(new JCCellRange(0, 22, 2, 22));
        // table.addSpannedRange(new JCCellRange(0, 23, 2, 23));
        // table.addSpannedRange(new JCCellRange(0, 24, 2, 24));
        // table.addSpannedRange(new JCCellRange(0, 25, 2, 25));
        // table.addSpannedRange(new JCCellRange(0, 26, 2, 26));
        // table.addSpannedRange(new JCCellRange(0, 27, 2, 27));
        // table.addSpannedRange(new JCCellRange(0, 28, 2, 28));
        // table.addSpannedRange(new JCCellRange(0, 29, 2, 29));

        // table.addSpannedRange(new JCCellRange(2, 10, 2, 10));
        // table.addSpannedRange(new JCCellRange(2, 11, 2, 11));
        // table.addSpannedRange(new JCCellRange(2, 12, 2, 12));
        // table.addSpannedRange(new JCCellRange(1, 14, 2, 14));
        // table.addSpannedRange(new JCCellRange(1, 15, 1, 15));
        // table.addSpannedRange(new JCCellRange(2, 15, 2, 15));

        // table.addSpannedRange(new JCCellRange(1, 16, 2, 16));
        // table.addSpannedRange(new JCCellRange(1, 17, 2, 17));
        // table.addSpannedRange(new JCCellRange(1, 18, 2, 18));
        // table.addSpannedRange(new JCCellRange(1, 19, 2, 19));
        // IV-V1-2-1 削除終了

        // マウスアダプタを登録
        // CWK2-0050 PT3 削除行
//        BilSttnListMouseAdapter mouseAdapter = new BilSttnListMouseAdapter(this);
        table.addMouseListener(mouseAdapter);

        // IV-V1-2-3 追加開始
        table.addMouseMotionListener(new MouseMotionListener() {

            public void mouseDragged(MouseEvent event) {
            }

            public void mouseMoved(MouseEvent event) {

                // テーブルからデータソースを取得
                BaseTable table = (BaseTable) event.getComponent();

                // マウスのポイントされたX,Y座標からテーブルのセルの行インデックス、列インデックスを取得
                int cpRow = table.rowAtPoint(event.getPoint());
                int cpColumn = table.columnAtPoint(event.getPoint());

                if (cpRow == -1) {
                    return;
                }

                // テーブルからデータソースを取得
                BaseTableDataModel tableDataModel = table.getBaseTableDataModel();
                // マウスでポイントされたテーブル行のインスタンスを取得
                IBaseTableRow tableRowGroup = tableDataModel.getTableRowView(cpRow);
                // 行が所属する行グループを取得
                IBaseTableRowGroup group = tableRowGroup.getTableRowGroup();

                // デフォルトのカーソルタイプを設定
                int cursorType = Cursor.getDefaultCursor().getType();

                // いったんツールチップは消す（必要な列のときだけ後で設定する）
                table.setToolTipText(null);

                // マウスポイントされた行がビル状況一覧の行グループの場合
                if (group instanceof BilSttnListRowGroup) {

                    // ビル特異情報
                    if (cpColumn == BilSttnListRowGroup.BLINM_COL_TOKUI) {
                        Object o = table.getBaseTableDataModel().getTableRowView(cpRow)
                                .getValueAt(BilSttnListRowGroup.BLINM_COL_TOKUI);
                        // 特異情報有りマークが表示されている場合
                        if (o instanceof ImageIcon) {
                          cursorType = Cursor.HAND_CURSOR;
                        }
                    }    
                }
                // マウスカーソルを設定
                table.setCursor(new Cursor(cursorType));
            }
        });
        // IV-V1-2-3 追加終了
        // CWK2-0050 PT3 削除行
//        table.getDataSource().addTableDataListener(mouseAdapter.createTableDataListener());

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
        
        BilSttnListRowGroup rowGroup = (BilSttnListRowGroup) group;
        BilSttnListAlarmInfo alarmInfo = rowGroup.getAlarmInfo();

        // ビルＩＤ取得
        String bilId = alarmInfo.getBillId();

        // ビル情報を格納するリスト
        List billInfoList = new ArrayList();

        // 蓄電池最短保持時間の詳細情報表示処理で使用するビル情報取得処理のオブジェクトを生成
        BilSttnListFilterBillInfoCacheReader reader = new BilSttnListFilterBillInfoCacheReader();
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
        Map<Integer, BilSttnListFilterDetailInfo> detailInfomap = new HashMap<Integer, BilSttnListFilterDetailInfo>();

        // 詳細情報表示パラメータを作成
        BilSttnListFilterDetailInfo detailInfo = new BilSttnListFilterDetailInfo();

        int equipOpeStatInfoListCount = equipOpeStatInfoList.size();
      
        // 設備運転状態情報の数分ループを開始
        for (int i = 0; i < equipOpeStatInfoListCount; i++) {

            // 発生中警報情報の蓄電池放電中件数が0件以下の場合、以降の処理をスキップし、次のループ処理に移る
            if (udgenAlarmInfo.getAccumuDischgCnt() < 0) {
                continue;
            }

            // ビル情報から発生・復旧識別が発生かつ、地気端子種別が「蓄電池放電」の警報情報を取得
            List alarmInfoList = billInfo.findAlarmInfoList(new BilSttnListTargetFinder());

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
            Map<Integer, BilSttnListFilterDetailInfo> sortedDetailInfomap = new TreeMap(detailInfomap);

            // 詳細情報表示用の表作成
            tooltip.append("<html>");
            tooltip.append("<table border='1' cellpadding='3' cellspacing='0'>");

            // 詳細情報表示用ＭＡＰの要素数分ループを開始
            for(BilSttnListFilterDetailInfo sortedDetailInfo : sortedDetailInfomap.values()) {
        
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
     * <p>[概 要] ファイル出力ボタンを押下すると呼び出されます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public void buttonOutPutActionPerformed() {

        // 可視テーブル
        BaseTable viewTable = getVisibleTable();

        // ビル状況一覧機能で使用する行グループリストを取得
        List rowGroupList = viewTable.getSnapShotGroupRowList();

        ArrayList setCsvList = new ArrayList();
        ArrayList csvList = new ArrayList();

        // 画面名を挿入
        csvList.add(FUNCTION_NAME);
        setCsvList.add(csvList);

        // ヘッダー行を挿入
        csvList = new ArrayList();
        for (int i = 0; i < CSV_HEADER_CSV.length; i++) {

            csvList.add(CSV_HEADER_CSV[i]);
        }

        setCsvList.add(csvList);

        // データ行を挿入
        int rowGroupListCount = rowGroupList.size();
        for (int i = 0; i < rowGroupListCount; i++) {

            csvList = new ArrayList();

            // ビル状況一覧機能で使用する警報情報を取得
            BilSttnListAlarmInfo alarmInfo = ((BilSttnListRowGroup) rowGroupList.get(i)).getAlarmInfo();

            // エリア
            csvList.add(alarmInfo.getTableSitenNm());
            // 県域
            csvList.add(alarmInfo.getTableEigyoNm());
            // サービスセンタ
            csvList.add(alarmInfo.getTableScNm());
            // ビルランク記号
            csvList.add(alarmInfo.getTableBillRk());
            // ビル名
            csvList.add(alarmInfo.getTableBillNm());
            // ビル名読み仮名
            csvList.add(alarmInfo.getTableBillKnm());
            // 資産管理会社
            csvList.add(alarmInfo.getTableKSisnkaiNm());
            // 特定作業中フラグ
            csvList.add(alarmInfo.getCsvTokuteiOnFlg());
            // 入局
            csvList.add(alarmInfo.getCsvEnterStat());
            // 警報マスタ
            csvList.add(alarmInfo.getCsvKeihoMskSetupFlg());
            // SMJ(M系)
            csvList.add(alarmInfo.getTableSmjMnCnt());
            // MJ(M系)
            csvList.add(alarmInfo.getTableMjMnCnt());
            // MN(M系)
            csvList.add(alarmInfo.getTableMnMnCnt());
            // 通信異常(M系)
            if (alarmInfo.getCommTrblMnCnt() <= 0) {

                // 通信異常（共有）の場合
                if (alarmInfo.getCommTrblComCnt() <= 0) {

                    csvList.add("");
                } else {

                    csvList.add("○");
                }
            } else {

                csvList.add(alarmInfo.getTableCommTrblMnCnt());
            }
            // M系停電
            if (alarmInfo.getPowerFailMnCnt() <= 0) {

                // 停電(共有)の場合
                if (alarmInfo.getPowerFailComCnt() <= 0) {

                    csvList.add("");
                } else {

                    csvList.add("○");
                }
            } else {

                csvList.add(alarmInfo.getTablePowerFailMnCnt());
            }
            // M系発生日時
            csvList.add(alarmInfo.getTablePowerFailMnGenDt());
            // M系経過時間
            csvList.add(alarmInfo.getTablePowerFailMnTm());
            // 簡易RE有無が無しの場合
            if (!alarmInfo.isBkupREFlag()) {

                // SMJ(B系)
                csvList.add("×");
                // MJ(B系)
                csvList.add("×");
                // MN(B系)
                csvList.add("×");
                // 通信異常(B系)
                csvList.add("×");
                // 停電(B系)
                csvList.add("×");

            } else {

                // SMJ(B系)
                csvList.add(alarmInfo.getTableSmjBCnt());
                // MJ(B系)
                if (alarmInfo.getMjBCnt() <= 0) {
                    if (alarmInfo.getMjBComCnt() <= 0) {
                        csvList.add("");
                    } else {
                        csvList.add("○");
                    }
                } else {
                    csvList.add(alarmInfo.getTableMjBCnt());
                }
                // MN(B系)
                if (alarmInfo.getMnBCnt() <= 0) {
                    if (alarmInfo.getMnBComCnt() <= 0) {
                        csvList.add("");
                    } else {
                        csvList.add("○");
                    }
                } else {
                    csvList.add(alarmInfo.getTableMnBCnt());
                }
                // 通信異常(B系)
                if (alarmInfo.getCommTrblBCnt() <= 0) {
                    if (alarmInfo.getCommTrblBComCnt() <= 0) {
                        csvList.add("");
                    } else {
                        csvList.add("○");
                    }
                } else {
                    csvList.add(alarmInfo.getTableCommTrblBCnt());
                }
                // 停電(B系)
                csvList.add(alarmInfo.getTablePowerFailBCnt());
            }

            // ENG台数
            if (alarmInfo.getEngCnt() <= 0) {
                if (alarmInfo.getEngOpeComCnt() > 0
                        || alarmInfo.getEngTrblComCnt() > 0
                        || alarmInfo.getEngFlag() == EngineFlgConstants.NONE_COMMON) {
                    csvList.add("○");
                } else {
                    csvList.add("");
                }
            } else {
                csvList.add(alarmInfo.getTableEngCnt());
            }
            // ENG運転
            if (alarmInfo.getEngOpeCnt() <= 0) {
                // ENG運転（共有）の場合
                if (alarmInfo.getEngOpeComCnt() <= 0) {
                    csvList.add("");
                } else {
                    csvList.add("○");
                }
            } else {
                csvList.add(alarmInfo.getTableEngOpeCnt());
            }
            // ENG故障
            if (alarmInfo.getEngTrblCnt() <= 0) {
                // ENG故障（共有）の場合
                if (alarmInfo.getEngTrblComCnt() <= 0) {
                    csvList.add("");
                } else {
                    csvList.add("○");
                }
            } else {
                csvList.add(alarmInfo.getTableEngTrblCnt());
            }
            // ENG運転可能時間
            csvList.add(alarmInfo.getTableEngOpeEnableTm());
            // 蓄電池状態充電
            csvList.add(alarmInfo.getTableAccumuChgCnt());
            // 放電残時間(V48系)
            csvList.add(alarmInfo.getTableDischargeRemainderTmV48());
            // 放電残時間(その他)
            csvList.add(alarmInfo.getTableDischargeRemainderTmOther());

            setCsvList.add(csvList);
        }

        try {

            // CSVファイルを出力
            CsvHelper.saveFile(setCsvList, this, FileNameMaker.makeCsvFileName(FUNCTION_NAME));
        } catch (CsvHelperException exception) {

            // システム異常ログを出力
            writeFatalErroLog(ID_OUTPUT_ERROR, exception);

            // 画面終了フラグを未終了に設定
            setFrameEndFlag(false);

            // エラーダイアログを表示
            showErrorDialog(ID_OUTPUT_ERROR);
        }
    }

    /**
     * <p>[概 要] XMLをString型にして返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param rowGroupList ビル状況一覧機能で使用する行グループリスト
     * @return setxmlstring
     */
    protected String getXml(List rowGroupList) {

        StringBuffer setxmlstring = new StringBuffer();
        // CWK2-0268 SI4 修正開始
        //setxmlstring.append("<?xml version=\"1.0\" encoding=\"UTF-8\"?>");
        //setxmlstring.append("<syousai>");
        //
        //int rowGroupListSize = rowGroupList.size();
        //for (int i = 0; i < rowGroupListSize; i++) {
        //
        //
        //    // ビル状況一覧機能で使用する警報情報を取得
        //    BilSttnListAlarmInfo alarmInfo = ((BilSttnListRowGroup) rowGroupList.get(i)).getAlarmInfo();
        //
        //    setxmlstring.append("<keihou>");
        //    // エリア
        //    setxmlstring.append("<area>");
        //    setxmlstring.append(alarmInfo.getTableSitenNm());
        //    setxmlstring.append("</area>");
        //    // 県域
        //    setxmlstring.append("<keniki>");
        //    setxmlstring.append(alarmInfo.getTableEigyoNm());
        //    setxmlstring.append("</keniki>");
        //    // サービスセンタ
        //    setxmlstring.append("<serviceCenter>");
        //    setxmlstring.append(alarmInfo.getTableScNm());
        //    setxmlstring.append("</serviceCenter>");
        //    // ビル読み仮名
        //    setxmlstring.append("<bildnmkana>");
        //    setxmlstring.append(PaddingCharConstants.DOUBLE_PADDING_CHAR);
        //    setxmlstring.append(alarmInfo.getTableBillKnm());
        //    setxmlstring.append("</bildnmkana>");
        //    // ビルランク記号 + ビル名称
        //    setxmlstring.append("<bild>");
        //    setxmlstring.append(alarmInfo.getTableBillRk());
        //    setxmlstring.append(alarmInfo.getTableBillNm());
        //    setxmlstring.append("</bild>");
        //    // 資産管理会社
        //    setxmlstring.append("<sisan>");
        //    setxmlstring.append(PaddingCharConstants.DOUBLE_PADDING_CHAR);
        //    setxmlstring.append(alarmInfo.getTableKSisnkaiNm());
        //    setxmlstring.append("</sisan>");
        //    // 特定作業中
        //    setxmlstring.append("<tokutei>");
        //    setxmlstring.append(alarmInfo.getTableTokuteiOnFlg());
        //    setxmlstring.append("</tokutei>");
        //    // 入局
        //    setxmlstring.append("<nyuukyoku>");
        //    setxmlstring.append(alarmInfo.getTableEnterStat());
        //    setxmlstring.append("</nyuukyoku>");
        //    // 警報マスク
        //    setxmlstring.append("<alarmmask>");
        //    setxmlstring.append(alarmInfo.getTableKeihoMskSetupFlg());
        //    setxmlstring.append("</alarmmask>");
        //    // 故障M
        //    setxmlstring.append("<trblm>M</trblm>");
        //    // 故障B
        //    setxmlstring.append("<trblb>");
        //    // 簡易RE有無が有の場合
        //    if (alarmInfo.isBkupREFlag()) {
        //
        //        setxmlstring.append("B");
        //    }
        //    setxmlstring.append("</trblb>");
        //    // SMJ(M系)
        //    setxmlstring.append("<smjm>");
        //    setxmlstring.append(alarmInfo.getTableSmjMnCnt());
        //    setxmlstring.append("</smjm>");
        //    // SMJ(B系)
        //    setxmlstring.append("<smjb>");
        //    setxmlstring.append(alarmInfo.getTableSmjBCnt());
        //    setxmlstring.append("</smjb>");
        //    // MJ(M系)
        //    setxmlstring.append("<mjm>");
        //    setxmlstring.append(alarmInfo.getTableMjMnCnt());
        //    setxmlstring.append("</mjm>");
        //    // MJ(B系)
        //    setxmlstring.append("<mjb>");
        //    if (alarmInfo.getMjBCnt() <= 0) {
        //        if (alarmInfo.getMjBComCnt() <= 0) {
        //            setxmlstring.append("");
        //        } else {
        //            setxmlstring.append("■");
        //        }
        //    } else {
        //        setxmlstring.append(alarmInfo.getTableMjBCnt());
        //    }
        //    setxmlstring.append("</mjb>");
        //    // MN(M系)
        //    setxmlstring.append("<mnm>");
        //    setxmlstring.append(alarmInfo.getTableMnMnCnt());
        //    setxmlstring.append("</mnm>");
        //    // MN(B系)
        //    setxmlstring.append("<mnb>");
        //    if (alarmInfo.getMnBCnt() <= 0) {
        //        if (alarmInfo.getMnBComCnt() <= 0) {
        //            setxmlstring.append("");
        //        } else {
        //            setxmlstring.append("■");
        //        }
        //    } else {
        //        setxmlstring.append(alarmInfo.getTableMnBCnt());
        //    }
        //    setxmlstring.append("</mnb>");
        //    // 通信異常(M系)
        //    setxmlstring.append("<commtrblm>");
        //    if (alarmInfo.getCommTrblMnCnt() <= 0) {
        //        if (alarmInfo.getCommTrblComCnt() <= 0) {
        //            setxmlstring.append("");
        //        } else {
        //            setxmlstring.append("■");
        //        }
        //    } else {
        //        setxmlstring.append(alarmInfo.getTableCommTrblMnCnt());
        //    }
        //    setxmlstring.append("</commtrblm>");
        //    // 通信異常(B系)
        //    setxmlstring.append("<commtrblb>");
        //    if (alarmInfo.getCommTrblBCnt() <= 0) {
        //        if (alarmInfo.getCommTrblBComCnt() <= 0) {
        //            setxmlstring.append("");
        //        } else {
        //            setxmlstring.append("■");
        //        }
        //    } else {
        //        setxmlstring.append(alarmInfo.getTableCommTrblBCnt());
        //    }
        //    setxmlstring.append("</commtrblb>");
        //    // 停電(M系)
        //    setxmlstring.append("<powerm>");
        //    if (alarmInfo.getPowerFailMnCnt() <= 0) {
        //        if (alarmInfo.getPowerFailComCnt() <= 0) {
        //            setxmlstring.append("");
        //        } else {
        //            setxmlstring.append("■");
        //        }
        //    } else {
        //        setxmlstring.append(alarmInfo.getTablePowerFailMnCnt());
        //    }
        //    setxmlstring.append("</powerm>");
        //    // 停電(B系)
        //    setxmlstring.append("<powerb>");
        //    setxmlstring.append(alarmInfo.getTablePowerFailBCnt());
        //    setxmlstring.append("</powerb>");
        //    // 停電(M系)発生日時
        //    setxmlstring.append("<maingentim>");
        //    setxmlstring.append(alarmInfo.getTablePowerFailMnGenDt());
        //    setxmlstring.append("</maingentim>");
        //    // 停電(M系)経過時間
        //    setxmlstring.append("<maingentib>");
        //    setxmlstring.append(alarmInfo.getTablePowerFailMnTm());
        //    setxmlstring.append("</maingentib>");
        //    // ENG台数
        //    setxmlstring.append("<engnum>");
        //    if (alarmInfo.getEngCnt() <= 0) {
        //        if (alarmInfo.getEngOpeComCnt() > 0
        //                || alarmInfo.getEngTrblComCnt() > 0
        //                || alarmInfo.getEngFlag() == EngineFlgConstants.NONE_COMMON) {
        //            setxmlstring.append("■");
        //        } else {
        //            setxmlstring.append("");
        //        }
        //    } else {
        //        setxmlstring.append(alarmInfo.getTableEngCnt());
        //    }
        //    setxmlstring.append("</engnum>");
        //    // ENG運転
        //    setxmlstring.append("<engopt>");
        //    if (alarmInfo.getEngOpeCnt() <= 0) {
        //        if (alarmInfo.getEngOpeComCnt() <= 0) {
        //            setxmlstring.append("");
        //        } else {
        //            setxmlstring.append("■");
        //        }
        //    } else {
        //        setxmlstring.append(alarmInfo.getTableEngOpeCnt());
        //    }
        //    setxmlstring.append("</engopt>");
        //    // ENG故障
        //    setxmlstring.append("<engtbl>");
        //    if (alarmInfo.getEngTrblCnt() <= 0) {
        //        if (alarmInfo.getEngTrblComCnt() <= 0) {
        //            setxmlstring.append("");
        //        } else {
        //            setxmlstring.append("■");
        //        }
        //    } else {
        //        setxmlstring.append(alarmInfo.getTableEngTrblCnt());
        //    }
        //    setxmlstring.append("</engtbl>");
        //    // 運転可能時間
        //    setxmlstring.append("<engtbltim>");
        //    setxmlstring.append(alarmInfo.getTableEngOpeEnableTm());
        //    setxmlstring.append("</engtbltim>");
        //    // 充電
        //    setxmlstring.append("<discharge>");
        //    setxmlstring.append(alarmInfo.getTableAccumuChgCnt());
        //    setxmlstring.append("</discharge>");
        //    // 放電残時間V48系
        //    setxmlstring.append("<dischartim>");
        //    setxmlstring.append(alarmInfo.getTableDischargeRemainderTmV48());
        //    setxmlstring.append("</dischartim>");
        //    // 放電残時間その他
        //    setxmlstring.append("<dischartie>");
        //    setxmlstring.append(alarmInfo.getTableDischargeRemainderTmOther());
        //    setxmlstring.append("</dischartie>");
        //
        //    setxmlstring.append("</keihou>");
        //}
        //setxmlstring.append("</syousai>");

        setxmlstring.append("<?xml version=\"1.0\" encoding=\"UTF-8\"?>");
        setxmlstring.append("<syousai>");

        // CWK2-0136 MA 追加開始
        setxmlstring.append("<keihou>");
        setxmlstring.append("<keihou_header/>");
        // CWK2-0136 MA 追加終了

        int rowGroupListSize = rowGroupList.size();

        // CWK2-0136 MA 追加開始
        // 出力行数は１ビルあたり３行
        int outputLine = rowGroupListSize * 3;
        // 改ページが必要なページ数
        int page = outputLine / PAGE_LINE;
        if (outputLine % PAGE_LINE == 0) {
            page -= 1;
        }
        // CWK2-0136 MA 追加終了

        for (int i = 0; i < rowGroupListSize; i++) {

            // ビル状況一覧機能で使用する警報情報を取得
            BilSttnListAlarmInfo alarmInfo = ((BilSttnListRowGroup) rowGroupList.get(i)).getAlarmInfo();

            // CWK2-0136 MA 削除開始
            //setxmlstring.append("<keihou>");
            // CWK2-0136 MA 削除終了

            // CWK2-0136 MA 追加開始
            setxmlstring.append("<keihou_detail>");
            // CWK2-0136 MA 追加終了

            // エリア
            setxmlstring.append("<area>");
            setxmlstring.append(XMLUtil.createCDATASection(alarmInfo.getTableSitenNm()));
            setxmlstring.append("</area>");
            // 県域
            setxmlstring.append("<keniki>");
            setxmlstring.append(XMLUtil.createCDATASection(alarmInfo.getTableEigyoNm()));
            setxmlstring.append("</keniki>");
            // サービスセンタ
            setxmlstring.append("<serviceCenter>");
            setxmlstring.append(XMLUtil.createCDATASection(alarmInfo.getTableScNm()));
            setxmlstring.append("</serviceCenter>");
            // ビル読み仮名
            setxmlstring.append("<bildnmkana>");
            setxmlstring.append(PaddingCharConstants.DOUBLE_PADDING_CHAR);
            setxmlstring.append(XMLUtil.createCDATASection(alarmInfo.getTableBillKnm()));
            setxmlstring.append("</bildnmkana>");
            // ビルランク記号 + ビル名称
            setxmlstring.append("<bild>");
            setxmlstring.append(XMLUtil.createCDATASection(alarmInfo.getTableBillRk()));
            setxmlstring.append(XMLUtil.createCDATASection(alarmInfo.getTableBillNm()));
            setxmlstring.append("</bild>");
            // 資産管理会社
            setxmlstring.append("<sisan>");
            setxmlstring.append(PaddingCharConstants.DOUBLE_PADDING_CHAR);
            setxmlstring.append(XMLUtil.createCDATASection(alarmInfo.getTableKSisnkaiNm()));
            setxmlstring.append("</sisan>");
            // 特定作業中
            setxmlstring.append("<tokutei>");
            setxmlstring.append(XMLUtil.createCDATASection(alarmInfo.getTableTokuteiOnFlg()));
            setxmlstring.append("</tokutei>");
            // 入局
            setxmlstring.append("<nyuukyoku>");
            setxmlstring.append(XMLUtil.createCDATASection(alarmInfo.getTableEnterStat()));
            setxmlstring.append("</nyuukyoku>");
            // 警報マスク
            setxmlstring.append("<alarmmask>");
            setxmlstring.append(XMLUtil.createCDATASection(alarmInfo.getTableKeihoMskSetupFlg()));
            setxmlstring.append("</alarmmask>");
            // 故障M
            setxmlstring.append("<trblm>M</trblm>");
            // 故障B
            setxmlstring.append("<trblb>");
            // 簡易RE有無が有の場合
            if (alarmInfo.isBkupREFlag()) {

                setxmlstring.append("B");
            }
            setxmlstring.append("</trblb>");
            // SMJ(M系)
            setxmlstring.append("<smjm>");
            setxmlstring.append(XMLUtil.createCDATASection(alarmInfo.getTableSmjMnCnt()));
            setxmlstring.append("</smjm>");
            // SMJ(B系)
            setxmlstring.append("<smjb>");
            setxmlstring.append(XMLUtil.createCDATASection(alarmInfo.getTableSmjBCnt()));
            setxmlstring.append("</smjb>");
            // MJ(M系)
            setxmlstring.append("<mjm>");
            setxmlstring.append(XMLUtil.createCDATASection(alarmInfo.getTableMjMnCnt()));
            setxmlstring.append("</mjm>");
            // MJ(B系)
            setxmlstring.append("<mjb>");
            if (alarmInfo.getMjBCnt() <= 0) {
                if (alarmInfo.getMjBComCnt() <= 0) {
                    setxmlstring.append("");
                } else {
                    setxmlstring.append("■");
                }
            } else {
                setxmlstring.append(XMLUtil.createCDATASection(alarmInfo.getTableMjBCnt()));
            }
            setxmlstring.append("</mjb>");
            // MN(M系)
            setxmlstring.append("<mnm>");
            setxmlstring.append(XMLUtil.createCDATASection(alarmInfo.getTableMnMnCnt()));
            setxmlstring.append("</mnm>");
            // MN(B系)
            setxmlstring.append("<mnb>");
            if (alarmInfo.getMnBCnt() <= 0) {
                if (alarmInfo.getMnBComCnt() <= 0) {
                    setxmlstring.append("");
                } else {
                    setxmlstring.append("■");
                }
            } else {
                setxmlstring.append(XMLUtil.createCDATASection(alarmInfo.getTableMnBCnt()));
            }
            setxmlstring.append("</mnb>");
            // 通信異常(M系)
            setxmlstring.append("<commtrblm>");
            if (alarmInfo.getCommTrblMnCnt() <= 0) {
                if (alarmInfo.getCommTrblComCnt() <= 0) {
                    setxmlstring.append("");
                } else {
                    setxmlstring.append("■");
                }
            } else {
                setxmlstring.append(XMLUtil.createCDATASection(alarmInfo.getTableCommTrblMnCnt()));
            }
            setxmlstring.append("</commtrblm>");
            // 通信異常(B系)
            setxmlstring.append("<commtrblb>");
            if (alarmInfo.getCommTrblBCnt() <= 0) {
                if (alarmInfo.getCommTrblBComCnt() <= 0) {
                    setxmlstring.append("");
                } else {
                    setxmlstring.append("■");
                }
            } else {
                setxmlstring.append(XMLUtil.createCDATASection(alarmInfo.getTableCommTrblBCnt()));
            }
            setxmlstring.append("</commtrblb>");
            // 停電(M系)
            setxmlstring.append("<powerm>");
            if (alarmInfo.getPowerFailMnCnt() <= 0) {
                if (alarmInfo.getPowerFailComCnt() <= 0) {
                    setxmlstring.append("");
                } else {
                    setxmlstring.append("■");
                }
            } else {
                setxmlstring.append(XMLUtil.createCDATASection(alarmInfo.getTablePowerFailMnCnt()));
            }
            setxmlstring.append("</powerm>");
            // 停電(B系)
            setxmlstring.append("<powerb>");
            setxmlstring.append(XMLUtil.createCDATASection(alarmInfo.getTablePowerFailBCnt()));
            setxmlstring.append("</powerb>");
            // 停電(M系)発生日時
            setxmlstring.append("<maingentim>");
            setxmlstring.append(XMLUtil.createCDATASection(alarmInfo.getTablePowerFailMnGenDt()));
            setxmlstring.append("</maingentim>");
            // 停電(M系)経過時間
            setxmlstring.append("<maingentib>");
            setxmlstring.append(XMLUtil.createCDATASection(alarmInfo.getTablePowerFailMnTm()));
            setxmlstring.append("</maingentib>");
            // ENG台数
            setxmlstring.append("<engnum>");
            if (alarmInfo.getEngCnt() <= 0) {
                if (alarmInfo.getEngOpeComCnt() > 0
                        || alarmInfo.getEngTrblComCnt() > 0
                        || alarmInfo.getEngFlag() == EngineFlgConstants.NONE_COMMON) {
                    setxmlstring.append("■");
                } else {
                    setxmlstring.append("");
                }
            } else {
                setxmlstring.append(XMLUtil.createCDATASection(alarmInfo.getTableEngCnt()));
            }
            setxmlstring.append("</engnum>");
            // ENG運転
            setxmlstring.append("<engopt>");
            if (alarmInfo.getEngOpeCnt() <= 0) {
                if (alarmInfo.getEngOpeComCnt() <= 0) {
                    setxmlstring.append("");
                } else {
                    setxmlstring.append("■");
                }
            } else {
                setxmlstring.append(XMLUtil.createCDATASection(alarmInfo.getTableEngOpeCnt()));
            }
            setxmlstring.append("</engopt>");
            // ENG故障
            setxmlstring.append("<engtbl>");
            if (alarmInfo.getEngTrblCnt() <= 0) {
                if (alarmInfo.getEngTrblComCnt() <= 0) {
                    setxmlstring.append("");
                } else {
                    setxmlstring.append("■");
                }
            } else {
                setxmlstring.append(XMLUtil.createCDATASection(alarmInfo.getTableEngTrblCnt()));
            }
            setxmlstring.append("</engtbl>");
            // 運転可能時間
            setxmlstring.append("<engtbltim>");
            setxmlstring.append(XMLUtil.createCDATASection(alarmInfo.getTableEngOpeEnableTm()));
            setxmlstring.append("</engtbltim>");
            // 充電
            setxmlstring.append("<discharge>");
            setxmlstring.append(XMLUtil.createCDATASection(alarmInfo.getTableAccumuChgCnt()));
            setxmlstring.append("</discharge>");
            // 放電残時間V48系
            setxmlstring.append("<dischartim>");
            setxmlstring.append(XMLUtil.createCDATASection(alarmInfo.getTableDischargeRemainderTmV48()));
            setxmlstring.append("</dischartim>");
            // 放電残時間その他
            setxmlstring.append("<dischartie>");
            setxmlstring.append(XMLUtil.createCDATASection(alarmInfo.getTableDischargeRemainderTmOther()));
            setxmlstring.append("</dischartie>");

            // CWK2-0136 MA 追加開始
            setxmlstring.append("</keihou_detail>");

            if ((i + 1) * 3 % PAGE_LINE == 0 && page != 0) {
                setxmlstring.append("<pagebreak1/>");
                setxmlstring.append("</keihou>");
                setxmlstring.append("<keihou>");
                setxmlstring.append("<keihou_header/>");
                // 残ページ数デクリメント
                page -= 1;
            }
            // CWK2-0136 MA 追加終了

            // CWK2-0136 MA 削除開始
            //setxmlstring.append("</keihou>");
            // CWK2-0136 MA 削除終了
        }

        // CWK2-0136 MA 追加開始
        setxmlstring.append("</keihou>");
        // CWK2-0136 MA 追加終了

        setxmlstring.append("</syousai>");
        // CWK2-0268 SI4 修正終了

        // CWK2-0136 MA 追加開始
        if (MHH.isDebug()) {
            MHH.debug("ビル状況一覧XML情報 = " + setxmlstring.toString());
        }
        // CWK2-0136 MA 追加終了

        return setxmlstring.toString();
    }

    /**
     * <p>[概 要] 印刷ボタンを押下すると呼び出されます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void buttonPrintActionPerformed() {

        // 可視テーブル
        BaseTable visibleTable = getVisibleTable();

        // ① xml 作成処理
        String setxmlString = null;
        try {

            // XML作成
            setxmlString = getXml(visibleTable.getSnapShotGroupRowList());
        } catch (Exception exception) {

            // システム異常ログを出力
            writeFatalErroLog(ID_OUTPUT_ERROR, exception);

            // 画面終了フラグを未終了に設定
            setFrameEndFlag(false);

            // エラーダイアログを表示
            showErrorDialog(ID_OUTPUT_ERROR);
            return;
        }

        // ② xml → html 変換処理
        String setHtml = null;
        try {

            setHtml = XsltHelper.transform(setxmlString, XslFileNameConstants.PC_XSL_MONITOR_06);
        } catch (XsltHelperException exception) {

            // システム異常ログを出力
            writeFatalErroLog(ID_OUTPUT_ERROR, exception);

            // 画面終了フラグを未終了に設定
            setFrameEndFlag(false);

            // エラーダイアログを表示
            showErrorDialog(ID_OUTPUT_ERROR);
            return;
        }

        // ③ html ファイル出力処理
        FileOutputStream fos = null;
        String path = null;
        try {

            //ファイル名の取得
            String filename = FileNameMaker.makeHtmlFileName(FUNCTION_NAME);

            // ファイルを出力するディレクトリのチェック
            File f = new File(ClientCommonPathConstants.HTML_PATH);
            if (!f.exists()) {

                // ディレクトリが存在しなければ作成
                f.mkdirs();
                if (MHH.isDebug()) {

                    MHH.debug("ディレクトリを作成しました[" + f.getAbsolutePath() + "]");
                }
            }
            // htmlディレクトリパス取得
            path = ClientCommonPathConstants.HTML_PATH + ClientUtil.FILE_SEPARATOR + filename;
            // FileOutputStream
            fos = new FileOutputStream(path);
            fos.write(setHtml.getBytes());
        } catch (FileNotFoundException exception) {

            // システム異常ログを出力
            writeFatalErroLog(ID_OUTPUT_ERROR, exception);

            // 画面終了フラグを未終了に設定
            setFrameEndFlag(false);

            // エラーダイアログを表示
            showErrorDialog(ID_OUTPUT_ERROR);
        } catch (IOException exception) {

            // システム異常ログを出力
            writeFatalErroLog(ID_OUTPUT_ERROR, exception);

            // 画面終了フラグを未終了に設定
            setFrameEndFlag(false);

            // エラーダイアログを表示
            showErrorDialog(ID_OUTPUT_ERROR);
        } finally {

            if (fos != null) {

                try {

                    fos.close();
                } catch (IOException exception) {

                    // システム異常ログを出力
                    writeFatalErroLog(ID_OUTPUT_ERROR, exception);

                    // 画面終了フラグを未終了に設定
                    setFrameEndFlag(false);

                    // エラーダイアログを表示
                    showErrorDialog(ID_OUTPUT_ERROR);
                }
            }
        }
        // ④ ブラウザ表示処理
        if (path != null) {

            if (MHH.isDebug()) {

                MHH.debug(path);
            }

            try {

                HtmlUtil.showie(path);
            } catch (IOException exception) {

                // システム異常ログを出力
                writeFatalErroLog(ID_DISP_ERROR, exception);

                // 画面終了フラグを未終了に設定
                setFrameEndFlag(false);

                // エラーダイアログを表示
                showErrorDialog(ID_DISP_ERROR);
            }
        }
    }

    /**
     * <p>[概 要] ビル状況一覧テーブルを更新します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newRowGroupList ビル状況一覧機能で使用する行グループリスト
     */
    public void updSrcListTable(List newRowGroupList) {

        // 表示されているテーブル
        final BaseTable visibleTable;
        // バッファテーブル
        final BaseTable bufferTable;

        // ビル状況一覧テーブルが表示されている場合
        if (tableSrcList.isVisible()) {

            visibleTable = tableSrcList;
            bufferTable = bufferTableSrcList;
        } else {

            visibleTable = bufferTableSrcList;
            bufferTable = tableSrcList;
        }

        // バッファテーブルに行グループを全て追加
        bufferTable.addTableRowGroups(newRowGroupList);

        try {
            // AWTイベントディスパッチスレッドで非同期的に実行
            SwingUtilities.invokeAndWait(new Runnable() {
                public void run() {

                    visibleTable.setVisible(false);
                    bufferTable.setVisible(true);
                    // IV-V1-2-1 追加行
                    sPane.setViewportView(bufferTable);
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
     * <p>[概 要] 現在ビル状況一覧機能の画面に表示されているテーブルを返します。</p>
     * <p>[詳 細] ダブルバッファリングされたテーブルのうち、このメソッドが呼び出された
     *            時点でビル状況一覧機能の画面に表示されているテーブルを返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 現在ビル状況一覧機能の画面に表示されているテーブル
     */
    public BaseTable getVisibleTable() {

        // ビル状況一覧テーブルが表示されている場合
        if (tableSrcList.isVisible()) {

            return tableSrcList;
        }

        return bufferTableSrcList;
    }

    /**
     * <p>[概 要] フィルタボタンを活性化または非活性化にします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public void doEnabledFilterButton() {

        // 監視画面管理にビル状況一覧（フィルタ）画面が登録されている場合
        if (MonitoringScreenManager.getInstance().isValid(BilSttnListFilterCL.FUNCTION_ID)) {

            // フィルタボタンを非活性化
            buttonFilter.setEnabled(false);
        } else {

            // フィルタボタンを活性化
            buttonFilter.setEnabled(true);
        }
    }

    /**
     * <p>[概 要] 発生した複数の監視イベントの通知を受けます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param event 監視イベント
     */
    protected void monitoringEventDispatched(MonitoringEvent[] event) {

        for (int i = 0; i < event.length; i++) {

            monitoringEventDispatched(event[i]);
        }

    }

    /**
     * <p>[概 要] 監視情報管理よりメッセージ受信通知を受けます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param event 監視情報管理から送られてくる非同期警報
     */
    public void monitoringEventDispatched(MonitoringEvent event) {

        if (MHH.isDebug()) {
            MHH.debug("ビル状況一覧画面：監視情報管理よりメッセージ受信通知");
            // 負荷調査
            MHH.debug("start : " + System.currentTimeMillis());
        }

        try {

            // イベントIDを判定
            switch (event.getId()) {

            // イベントIDが初期ロード情報表示通知の場合
            case MonitoringEvent.INITIAL_LOAD_DISP:

                // CWK2-0148 SP 削除開始
                // if (MHH.isInfo()) {
                //     MHH.info("CA00099", new String[]{"初期ロード", "開始"});
                // }
                // CWK2-0148 SP 削除終了
                evtInitializeLoad();
                // CWK2-0148 SP 削除開始
                // if (MHH.isInfo()) {
                //     MHH.info("CA00099", new String[]{"初期ロード", "終了"});
                // }
                // CWK2-0148 SP 削除終了
                return;
            // イベントIDが非同期警報受信通知の場合
            case MonitoringEvent.ASYNC_ALARM:
            // イベントIDが状態変化受信通知の場合
            case MonitoringEvent.STATE_CHANGE_ALARM:
            // イベントIDがマスク設定通知の場合
            case MonitoringEvent.MASK_ON:
            // イベントIDがマスク解除通知の場合
            case MonitoringEvent.MASK_OFF:
            // イベントIDが共有警報受信通知の場合
            case MonitoringEvent.COMMON_ALARM:
            // イベントIDが警報マスク設定フラグ変更通知の場合
            case MonitoringEvent.KEIHO_MSK_CHANGE:

                // CWK2-0148 SP 削除開始
                // if (MHH.isInfo()) {
                //     MHH.info("CA00099", new String[]{"通常モード非同期イベント", "開始"});
                // }
                // CWK2-0148 SP 削除終了
                evtHidokiAlarm(event.getEventParameters());
                // CWK2-0148 SP 削除開始
                // if (MHH.isInfo()) {
                //     MHH.info("CA00099", new String[]{"通常モード非同期イベント", "終了"});
                // }
                // CWK2-0148 SP 削除終了
                break;
            // イベントIDが特定作業中フラグ更新通知の場合
            case MonitoringEvent.TOKUTEI_FLG_UPDATE:

                evtUpdTokutei((TokuteiFlgEventParameters) event.getEventParameters());
                break;
            // イベントIDが一定間隔イベント通知の場合
            case MonitoringEvent.REGULAR_INTERVALS:

                evtRegularIntervals();
                break;
            default:
                break;
            }

            // コンポーネントの再描画
            repaint();
        } catch (AlarmCacheException e) {

            // 例外が存在しない場合及びインスタンスが InterruptedException 以外の場合
            if (!(e.getCause() != null && e.getCause() instanceof InterruptedException)) {

                // システム異常ログを出力
                // CWK2-0087 FC2 修正行
                //writeFatalErroLog(ID_SYSTEM_ERROR, e);
                writeFatalErroLog(ID_SYSTEM_ERROR_LOG, e);

                // 画面終了フラグを終了に設定
                setFrameEndFlag(true);

                // エラーダイアログを表示
                showErrorDialog(ID_SYSTEM_ERROR);
            }
        }
        // 表示データが無しの場合、各ボタン非活性
        doEnabledButton();

        if (MHH.isDebug()) {

            // 負荷調査
            MHH.debug("end : " + System.currentTimeMillis());
        }
    }

    /**
     * <p>[概 要] 非同期警報・状態変化警報・多発マスク解除・共有警報
     *            受信イベントが発生した場合に呼ばれます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param readHelper 警報キャッシュを参照する際に使用するヘルパーオブジェクト
     * @throws AlarmCacheException 警報キャッシュの I/O に失敗したことを示す例外
     */
    private void evtHidokiAlarm(Object readHelper) throws AlarmCacheException {

        if (MHH.isDebug()) {
            MHH.debug("ビル状況一覧画面：非同期警報・状態変化警報・多発マスク解除・共有警報受信イベント開始");
        }
        // ビル状況一覧機能で使用する警報情報リスト
        List alarmInfoList = null;

        // ビル状況一覧機能で使用する警報キャッシュの参照処理のオブジェクトを生成
        BilSttnListCacheReader reader = new BilSttnListCacheReader();
        // 警報キャッシュマネージャを取得
        AlarmCacheManager manager = AlarmCacheManager.getInstance();
        // 警報キャッシュの参照処理を実行
        alarmInfoList = (List) manager.readCache(reader, readHelper);

        // イベントパラメータ情報のビルＩＤ
        String billId = null;

        // パラメータ情報が非同期警報受信通知イベントの場合
        if (readHelper instanceof AsyncEventParameters) {

            billId = ((AsyncEventParameters)readHelper).getBillId();
        // パラメータ情報が状態変化警報受信通知イベントの場合
        } else if (readHelper instanceof StateChangeEventParameters) {

            billId = ((StateChangeEventParameters)readHelper).getBillId();
        // パラメータ情報が多発マスク設定イベントの場合
        } else if (readHelper instanceof ManyAlrmMskSetEventParameters) {

            billId = ((ManyAlrmMskSetEventParameters)readHelper).getBillId();
        // パラメータ情報が多発マスク解除イベントの場合
        } else if (readHelper instanceof ManyAlrmMskUnLockEventParameters) {

            billId = ((ManyAlrmMskUnLockEventParameters)readHelper).getBillId();
        // パラメータ情報が共有警報イベントの場合
        } else if (readHelper instanceof CommonAlarmEventParameters) {

            billId = ((CommonAlarmEventParameters)readHelper).getBillId();
        // パラメータ情報が警報マスク設定フラグ変更イベントの場合
        } else if (readHelper instanceof KeihoMskChangeEventParameters) {

            billId = ((KeihoMskChangeEventParameters)readHelper).getBillId();
        }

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

        // ソート用比較オブジェクトを設定
        visibleTable.setComparator(new BilSttnListComparator(priorityCode, priorityOrder));

        // 警報情報を検索
        for (int alarmloop = 0; alarmloop < alarmInfoList.size(); alarmloop++) {

            // 追加・更新フラグ 「true：更新」「false：追加」
            boolean addUpdFlg = false;

            // 行グループリストを検索し更新
            for (int rowloop = 0; rowloop < rowGroupList.size(); rowloop++) {

                // 行グループを取得
                final BilSttnListRowGroup rowGroup = (BilSttnListRowGroup) rowGroupList.get(rowloop);

                // 非同期警報のビルＩＤがテーブル側に存在すれば「更新」なければ「追加」
                if (billId.equals((rowGroup.getAlarmInfo()).getBillId())) {

                    // テーブルデータの更新
                    updateRowGroup((BilSttnListAlarmInfo)alarmInfoList.get(alarmloop), rowGroup);
                    // 行グループリストを更新
                    rowGroupList.set(rowloop, rowGroup);

                    // 並び替え処理比較用行グループリストを取得
                    List sortAfterRowGroupList = visibleTable.getSnapShotGroupRowList();
                    // 並べ替え処理を実行
                    Collections.sort(sortAfterRowGroupList,
                            new BilSttnListComparator(priorityCode, priorityOrder));
                    // 並び順が変わっている場合
                    if (!sortAfterRowGroupList.get(rowloop).equals(rowGroupList.get(rowloop))) {

                        if (MHH.isDebug()) {
                            MHH.debug("start : ビル状況一覧：テーブル並び替え更新開始");
                        }

                        // カウンタ更新のためにテーブルデータを削除
                        final IBaseTableRowGroup removeTarget = (IBaseTableRowGroup)rowGroupList.remove(rowloop);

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
                            MHH.debug("start : ビル状況一覧：テーブル並び替え更新終了");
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

                    MHH.debug("start : ビル状況一覧：テーブル並び替え追加開始");
                }

                // 警報情報より行グループを作成
                BilSttnListRowGroup rowGroup =
                    new BilSttnListRowGroup((BilSttnListAlarmInfo)alarmInfoList.get(alarmloop));
                // ソートを行いながらテーブルに行グループを追加
                visibleTable.compareAdditionTableRowGroup(rowGroup);

                if (MHH.isDebug()) {

                    MHH.debug("end : ビル状況一覧：テーブル並び替え追加終了");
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
    private void updateRowGroup(BilSttnListAlarmInfo alarmInfo,
                                 BilSttnListRowGroup rowGroup) {

        // 警報情報を設定
        rowGroup.setAlarmInfo(alarmInfo);

        // テーブル行の1行目
        FirstTableRow firstRow =
            (FirstTableRow) rowGroup.getTableRow(BilSttnListRowGroup.FIRST_TABLE_ROW);
        // 入局状態を設定
        firstRow.setEnterStat(alarmInfo.getTableEnterStat());
        // 警報マスクを設定
        firstRow.setKeihoMsk(alarmInfo.getTableKeihoMskSetupFlg());
        // SMJ(M系)を設定
        firstRow.setSmjMnCnt(alarmInfo.getTableSmjMnCnt());
        // MJ(M系)を設定
        firstRow.setMjMnCnt(alarmInfo.getTableMjMnCnt());
        // MN(M系)を設定
        firstRow.setMnMnCnt(alarmInfo.getTableMnMnCnt());
        // 通信異常(M系)を設定
        firstRow.setCommtrblMnCnt(alarmInfo.getTableCommTrblMnCnt());
        // 停電(M系)を設定
        firstRow.setPowerfailMnCnt(alarmInfo.getTablePowerFailMnCnt());
        // 停電(M系)発生日時を設定
        firstRow.setPowerFailMnGenDt(alarmInfo.getTablePowerFailMnGenDt());
        // ENG状態/運転を設定
        firstRow.setEngOpeCnt(alarmInfo.getTableEngOpeCnt());
        // ENG状態/故障を設定
        firstRow.setEngTrblCnt(alarmInfo.getTableEngTrblCnt());
        // ENG状態/運転可能時間を設定
        firstRow.setUntenTm(alarmInfo.getTableEngOpeEnableTm());
        // 蓄電池状態/充電を設定
        firstRow.setAccumuChgCnt(alarmInfo.getTableAccumuChgCnt());
        // 蓄電池状態/放電残時間(-48V)を設定
        firstRow.setDischgRemainder48VTm(alarmInfo.getTableDischargeRemainderTmV48());

        // テーブル行の2行目
        SecondTableRow secondRow =
            (SecondTableRow) rowGroup.getTableRow(BilSttnListRowGroup.SECOND_TABLE_ROW);
        // 簡易RE有無が有りの場合
        if (alarmInfo.isBkupREFlag() && !ClientCommonInfo.getInstance().isCustomerUser()) {

            // SMJ(B系)を設定
            secondRow.setSmjBCnt(alarmInfo.getTableSmjBCnt());
            // MJ(B系)を設定
            secondRow.setMjBCnt(alarmInfo.getTableMjBCnt());
            // MN(B系)を設定
            secondRow.setMnBCnt(alarmInfo.getTableMnBCnt());
            // 通信異常(B系)を設定
            secondRow.setCommtrblBCnt(alarmInfo.getTableCommTrblBCnt());
            // 停電(B系)を設定
            secondRow.setPowerfailBCnt(alarmInfo.getTablePowerFailBCnt());
        }
        // 停電(M系)経過時間を設定
        secondRow.setPowerFailMnTm(alarmInfo.getTablePowerFailMnTm());
        // 蓄電池放電残時間(その他)を設定
        secondRow.setDischgRemainderOtherTm(alarmInfo.getTableDischargeRemainderTmOther());

        // 行グループ1行目のセルスタイルを設定
        setFirstTableRowCellStyle(alarmInfo, firstRow);
        // 行グループ2行目のセルスタイルを設定
        setSecondTableRowCellStyle(alarmInfo, secondRow);
    }

    /**
     * <p>[概 要] テーブル更新時に行グループ1行目のセルスタイルを設定をします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param alarmInfo 警報情報
     * @param firstRow  行グループ1行目
     */
    private void setFirstTableRowCellStyle(BilSttnListAlarmInfo alarmInfo,
                                            FirstTableRow firstRow) {

        // セルスタイル
        // IV-V1-2-1 削除行
        // BaseCellStyle cellStyle;

        // IV-V1-2-1 削除開始
        // // セルスタイルを取得
        // cellStyle = firstRow.getCellStyleAt(BilSttnListRowGroup.BLINM_COL);
        // // 特定作業中フラグが特定作業有りだった場合
        // if (alarmInfo.getTokuteiOnFlg() == TokuteiFlgConstants.FLAG_ON) {

        //     // 垂直位置設定(下)
        //     cellStyle.setVerticalAlignment(JLabel.BOTTOM);
        //     // 特定作業用赤色に設定
        //     cellStyle.setForeground(ScreenColorConstants.CHAR_SPE_WORK_SPRE);
        //     // セル文字サイズ
        //     cellStyle.setFont(FontFactory.getDefaultBoldFont());
        // // 特定作業中フラグが特定作業無しだった場合
        // } else if (alarmInfo.getTokuteiOnFlg() == TokuteiFlgConstants.FLAG_OFF) {

        //     // 垂直位置設定(下)
        //     cellStyle.setVerticalAlignment(JLabel.BOTTOM);
        //     // 特定作業用黒色に設定
        //     cellStyle.setForeground(ScreenColorConstants.CHAR_BASE);
        //     // セル文字サイズ
        //     cellStyle.setFont(FontFactory.getDefaultPlainFont());
        // }

        // // SMJ(M系)セルスタイルを取得
        // cellStyle = firstRow.getCellStyleAt(BilSttnListRowGroup.SMJ_COL);
        // // セルカラー設定
        // setCellColor(cellStyle,
        //              ScreenColorConstants.BACK_SMJ,
        //              alarmInfo.getSmjMnCnt());

        // // MJ(M系)セルスタイルを取得
        // cellStyle = firstRow.getCellStyleAt(BilSttnListRowGroup.MJ_COL);
        // // セルカラー設定
        // setCellColor(cellStyle,
        //              ScreenColorConstants.BACK_MJ,
        //              alarmInfo.getMjMnCnt());

        // // MN(M系)セルスタイルを取得
        // cellStyle = firstRow.getCellStyleAt(BilSttnListRowGroup.MN_COL);
        // // セルカラー設定
        // setCellColor(cellStyle,
        //              ScreenColorConstants.BACK_MN,
        //              alarmInfo.getMnMnCnt());

        // // 通信異常(M系)セルスタイルを取得
        // cellStyle = firstRow.getCellStyleAt(BilSttnListRowGroup.COMMTBMN_COL);
        // // セルカラー設定
        // setCellColor(cellStyle,
        //              ScreenColorConstants.BACK_COMM_TRBL,
        //              alarmInfo.getCommTrblMnCnt() + alarmInfo.getCommTrblComCnt());

        // // 停電(M系)セルスタイルを取得
        // cellStyle = firstRow.getCellStyleAt(BilSttnListRowGroup.POWER_COL);
        // // セルカラー設定
        // setCellColor(cellStyle,
        //              ScreenColorConstants.BACK_POWERFAIL,
        //              alarmInfo.getPowerFailMnCnt() + alarmInfo.getPowerFailComCnt());

        // // ENG台数セルスタイルを取得
        // cellStyle = firstRow.getCellStyleAt(BilSttnListRowGroup.ENGNUM_COL);
        // // セルカラー設定
        // setEngCellColor(cellStyle,
        //              alarmInfo.getEngFlag(),
        //              ScreenColorConstants.BACK_ENG_PIECE,
        //              alarmInfo.getEngCnt() + alarmInfo.getEngOpeComCnt() + alarmInfo.getEngTrblComCnt());

        // // ENG運転セルスタイルを取得
        // cellStyle = firstRow.getCellStyleAt(BilSttnListRowGroup.ENGOPT_COL);
        // // セルカラー設定
        // setCellColor(cellStyle,
        //              ScreenColorConstants.BACK_ENG_OPE,
        //              alarmInfo.getEngOpeCnt() + alarmInfo.getEngOpeComCnt());

        // // ENG故障セルスタイルを取得
        // cellStyle = firstRow.getCellStyleAt(BilSttnListRowGroup.ENGTBL_COL);
        // // セルカラー設定
        // setCellColor(cellStyle,
        //              ScreenColorConstants.BACK_ENG_TRBL,
        //              alarmInfo.getEngTrblCnt() + alarmInfo.getEngTrblComCnt());
        // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] テーブル更新時に行グループ2行目のセルスタイルを設定をします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param alarmInfo 警報情報
     * @param secondRow  行グループ2行目
     */
    private void setSecondTableRowCellStyle(BilSttnListAlarmInfo alarmInfo,
                                             SecondTableRow secondRow) {

        // セルスタイル
        // IV-V1-2-1 削除行
        // BaseCellStyle cellStyle;

        // IV-V1-2-1 削除開始
        // // MJ(B系)セルスタイルを取得
        // cellStyle = secondRow.getCellStyleAt(BilSttnListRowGroup.MJ_COL);
        // // セルカラー設定
        // // MJ(B系)件数が0件以下且つMJ(B系)(共有)警報が1件以上の場合は背景色設定
        // setCellColor(cellStyle,
        //              ScreenColorConstants.BACK_MJ,
        //              alarmInfo.getMjBCnt() > 0 ? 0 : alarmInfo.getMjBComCnt());

        // // MN(B系)セルスタイルを取得
        // cellStyle = secondRow.getCellStyleAt(BilSttnListRowGroup.MN_COL);
        // // セルカラー設定
        // // MN(B系)件数が0件以下且つMN(B系)(共有)警報が1件以上の場合は背景色設定
        // setCellColor(cellStyle,
        //              ScreenColorConstants.BACK_MN,
        //              alarmInfo.getMnBCnt() > 0 ? 0 : alarmInfo.getMnBComCnt());

        // // 通信異常(B系)セルスタイルを取得
        // cellStyle = secondRow.getCellStyleAt(BilSttnListRowGroup.COMMTBMN_COL);
        // // セルカラー設定
        // // 通信異常(B系)件数が0件以下且つ通信異常(B系)(共有)警報が1件以上の場合は背景色設定
        // setCellColor(cellStyle,
        //              ScreenColorConstants.BACK_COMM_TRBL,
        //              alarmInfo.getCommTrblBCnt() > 0 ? 0 : alarmInfo.getCommTrblBComCnt());

        // // ENG台数セルスタイルを取得
        // cellStyle = secondRow.getCellStyleAt(BilSttnListRowGroup.ENGNUM_COL);
        // // セルカラー設定
        // setEngCellColor(cellStyle,
        //              alarmInfo.getEngFlag(),
        //              ScreenColorConstants.BACK_ENG_PIECE,
        //              alarmInfo.getEngCnt() + alarmInfo.getEngOpeComCnt() + alarmInfo.getEngTrblComCnt());

        // // ENG運転セルスタイルを取得
        // cellStyle = secondRow.getCellStyleAt(BilSttnListRowGroup.ENGOPT_COL);
        // // セルカラー設定
        // setCellColor(cellStyle,
        //              ScreenColorConstants.BACK_ENG_OPE,
        //              alarmInfo.getEngOpeCnt() + alarmInfo.getEngOpeComCnt());

        // // ENG故障セルスタイルを取得
        // cellStyle = secondRow.getCellStyleAt(BilSttnListRowGroup.ENGTBL_COL);
        // // セルカラー設定
        // setCellColor(cellStyle,
        //              ScreenColorConstants.BACK_ENG_TRBL,
        //              alarmInfo.getEngTrblCnt() + alarmInfo.getEngTrblComCnt());
        // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] テーブル更新時にセルの背景色を設定をします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param cellStyle  セルスタイル
     * @param newColor   背景色
     * @param keihoCount 警報件数
     */
    // IV-V1-2-1 削除開始
//    private void setCellColor(BaseCellStyle cellStyle,
//                                Color newColor,
//                                int keihoCount) {
//
//        // グレーアウトでない場合
//        if (cellStyle.getBackground() == null
//                || !cellStyle.getBackground().equals(ScreenColorConstants.BACK_GRAY_OUT)) {
//
//            // 警報件数が0件より上の場合
//            if (keihoCount > 0) {
//
//                //セル背景色設定
//                cellStyle.setBackground(newColor);
//            } else {
//
//                // セルのデフォルト背景色を設定
//                cellStyle.setBackground(BaseColorConstants.BACK_TABLE_CELL);
//            }
//        }
//    }
    // IV-V1-2-1 削除終了

    /**
     * <p>[概 要] テーブル更新時にＥＮＧ台数のセルの背景色を設定をします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param cellStyle  セルスタイル
     * @param engFlag    エンジン有無フラグ
     * @param newColor   背景色
     * @param keihoCount 警報件数
     */
    // IV-V1-2-1 削除開始
//    private void setEngCellColor(BaseCellStyle cellStyle,
//                                int engFlag,
//                                Color newColor,
//                                int keihoCount) {
//
//        // グレーアウトでない場合
//        if (cellStyle.getBackground() == null
//                || !cellStyle.getBackground().equals(ScreenColorConstants.BACK_GRAY_OUT)) {
//
//            // CWK2-0233 SI4 修正開始
//            //// 警報件数が0件より上の場合ないしはエンジン無(共有)の場合
//            //if (keihoCount > 0 || (engFlag == EngineFlgConstants.NONE_COMMON)) {
//            // ＥＮＧ有 または ＥＮＧ有（共有） または ＥＮＧ無（共有）の場合
//            if (engFlag == EngineFlgConstants.EXIST
//                    || engFlag == EngineFlgConstants.EXIST_COMMON
//                    || engFlag == EngineFlgConstants.NONE_COMMON) {
//            // CWK2-0233 SI4 修正終了
//
//                //セル背景色設定
//                cellStyle.setBackground(newColor);
//            } else {
//
//                // セルのデフォルト背景色を設定
//                cellStyle.setBackground(BaseColorConstants.BACK_TABLE_CELL);
//            }
//        }
//    }
    // IV-V1-2-1 削除終了

    /**
     * <p>[概 要] イベント取得データを行グループと比較し削除します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] データの削除または変更なしの比較です。</p>
     * @param billId イベントパラメータのビルＩＤ
     */
    private void deleteTableRowGroup(String billId) {

        // 可視テーブル
        BaseTable visibleTable = getVisibleTable();
        // ビル状況一覧機能で使用する警報情報
        BilSttnListAlarmInfo alarmInfo;
        // 表示されているテーブルより行グループリストを取得
        List rowGroupList = visibleTable.getSnapShotGroupRowList();

        for (int rowloop = 0; rowloop < rowGroupList.size(); rowloop++) {

            // ビル状況一覧機能で使用する警報情報を取得
            alarmInfo = ((BilSttnListRowGroup) rowGroupList.get(rowloop)).getAlarmInfo();

            // ビルＩＤが同じ場合
            if (billId.equals(alarmInfo.getBillId())) {

                // カウンタ更新のためにテーブルデータを削除
                IBaseTableRowGroup removeTarget = (IBaseTableRowGroup)rowGroupList.remove(rowloop);
                // テーブルデータの削除
                visibleTable.removeTableRowGroup(removeTarget);

                break;
            }
        }
    }

    /**
     * <p>[概 要] 特定作業中更新イベントが発生した場合に呼ばれます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param parameters 特定作業中更新イベントのパラメータ情報
     */
    private void evtUpdTokutei(TokuteiFlgEventParameters parameters) {

        // 表示されているテーブルを取得
        BaseTable visibleTable = getVisibleTable();
        // 表示されているテーブルより行グループリストを取得
        List rowGroupList = visibleTable.getSnapShotGroupRowList();
        // ビル状況一覧機能で使用する警報情報
        BilSttnListAlarmInfo alarmInfo;
        // ビル状況一覧機能で使用する行グループ
        BilSttnListRowGroup rowGroup;

        int bilIdCount = parameters.getBillIdList().length;
        for (int i = 0; i < bilIdCount; i++) {

            int rowGroupListCount = rowGroupList.size();
            for (int j = 0; j < rowGroupListCount; j++) {

                // 行グループリストより行グループを取得
                rowGroup = (BilSttnListRowGroup) rowGroupList.get(j);
                // この行グループに紐付く警報情報を取得
                alarmInfo = rowGroup.getAlarmInfo();
                // ビルIDが一致した場合
                if (parameters.getBillIdList()[i].equals(alarmInfo.getBillId())) {

                    // テーブル行の1行目
                    // IV-V1-2-1 削除開始
//                    FirstTableRow firstRow =
//                        (FirstTableRow) rowGroup.getTableRow(BilSttnListRowGroup.FIRST_TABLE_ROW);
                    // IV-V1-2-1 削除終了
                    // セルスタイルを取得
                    // IV-V1-2-1 変更行
                    //BaseCellStyle cellStyle = firstRow.getCellStyleAt(BilSttnListRowGroup.BLINM_COL);
                    BaseCellStyle cellStyle = new BaseCellStyle();

                    // 特定作業中フラグが特定作業有りだった場合
                    if (alarmInfo.getTokuteiOnFlg() == TokuteiFlgConstants.FLAG_ON) {

                        // 特定作業中フラグを特定作業無しに設定
                        alarmInfo.setTokuteiOnFlg(TokuteiFlgConstants.FLAG_OFF);
                        // 垂直位置設定(下)
                        cellStyle.setVerticalAlignment(JLabel.BOTTOM);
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
                        // 垂直位置設定(下)
                        cellStyle.setVerticalAlignment(JLabel.BOTTOM);
                        // セル文字サイズ
                        cellStyle.setFont(FontFactory.getDefaultBoldFont());
                    }
                }
            }
        }
    }

    /**
     * <p>[概 要] 初期ロードイベントが発生した場合に呼ばれます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void evtInitializeLoad() {

        if (MHH.isDebug()) {
            MHH.debug("ビル状況一覧画面：初期ロードイベント開始");
        }

        // 画面終了フラグを終了に設定
        setFrameEndFlag(true);

        // 初期表示処理を実行し、メモリから再度データを取得
        BilSttnListTableUpdThread thread = new BilSttnListTableUpdThread(this,
                                                                         priorityCode,
                                                                         priorityOrder,
                                                                         true);
        thread.start();
    }

    /**
     * <p>[概 要] 一定間隔イベントが発生した場合に呼ばれます。</p>
     * <p>[詳 細] ENG運転可能時間、蓄電池(-48V)、蓄電池(その他)放電残時間のカウントダウン
     *            停電(M系)経過時間のカウントアップを行います。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void evtRegularIntervals() {

        if (MHH.isDebug()) {

            MHH.debug("ビル状況一覧画面：一定間隔イベント");
        }

        // 表示されているテーブルを取得
        BaseTable visibleTable = getVisibleTable();
        // 表示されているテーブルより行グループリストを取得
        List rowGroupList = visibleTable.getSnapShotGroupRowList();
        // ビル状況一覧機能で使用する警報情報
        BilSttnListAlarmInfo alarmInfo;
        // ビル状況一覧機能で使用する行グループ
        BilSttnListRowGroup rowGroup;
        // テーブル行の1行目
        FirstTableRow firstRow;
        // テーブル行の2行目
        SecondTableRow secondRow;
        // 現在時刻のlong値
        long nowDateGetTime = System.currentTimeMillis();

        int rowGroupListCount = rowGroupList.size();
        for (int i = 0; i < rowGroupListCount; i++) {

            // 行グループリストより行グループを取得
            rowGroup = (BilSttnListRowGroup) rowGroupList.get(i);
            // この行グループに紐付く警報情報を取得
            alarmInfo = rowGroup.getAlarmInfo();

            // テーブル行の1行目
            firstRow = (FirstTableRow) rowGroup.getTableRow(BilSttnListRowGroup.FIRST_TABLE_ROW);
            // テーブル行の2行目を取得
            secondRow = (SecondTableRow) rowGroup.getTableRow(BilSttnListRowGroup.SECOND_TABLE_ROW);

            // 現在時刻を設定
            alarmInfo.setPresentMilliSecond(nowDateGetTime);

            // テーブルに停電(M系)経過時間を更新
            secondRow.setPowerFailMnTm(alarmInfo.getTablePowerFailMnTm());
            //v3_1-99 削除開始
            // テーブルにENG運転可能初期時間を更新
            //firstRow.setUntenTm(alarmInfo.getTableEngOpeEnableTm());
            // テーブルに蓄電池(-48V)の運転可能初期時間を更新
            //firstRow.setDischgRemainder48VTm(alarmInfo.getTableDischargeRemainderTmV48());
            // テーブルに蓄電池(その他)の運転可能初期時間を更新
            //secondRow.setDischgRemainderOtherTm(alarmInfo.getTableDischargeRemainderTmOther());
            //v3_1-99 削除終了
        }
    }

    /**
     * <p>[概 要] 連絡先一覧画面用PC画面出力用帳票出力イメージXMLを返します。</p>
     * <p>[詳 細] ビル状況一覧に表示している全ビル分の情報です。</p>
     * <p>[備 考] 特にありません。</p>
     * <P>[履 歴] CWK2-0035 PT3 バグ修正により追加
     * @param aBilSttnListCL ビル状況一覧画面クラス
     * @return PC画面出力用帳票出力イメージXML
     */
    public String getPcImageXml(BilSttnListCL aBilSttnListCL) {

        String setxmlString = null;
        try {
            // ビル状況一覧に表示中のテーブルの行グループリストを元に  String型のXMLを取得
            setxmlString = aBilSttnListCL.getXml(aBilSttnListCL.getVisibleTable().getSnapShotGroupRowList());
        } catch (Exception exception) {

            // システム異常ログを出力
            writeFatalErroLog(ID_OUTPUT_ERROR, exception);

            // エラーダイアログを表示
            showErrorDialog(ID_OUTPUT_ERROR);
        }
        return setxmlString;
    }

    /**
     * <p>[概 要] ボタンを活性化または非活性化にします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void doEnabledButton() {

        // 表示されているテーブルを取得
        BaseTable visibleTable = getVisibleTable();

        // 表示されているテーブルに該当データがある場合
        if (0 < visibleTable.getSnapShotGroupRowList().size()) {

            // 並べ替えボタンを活性化
            buttonSort.setEnabled(true);
            // 印刷ボタンを活性化
            buttonPrint.setEnabled(true);
            // ファイル出力ボタンを活性化
            buttonOutPut.setEnabled(true);
        } else {

            // 並べ替えボタンを非活性化
            buttonSort.setEnabled(false);
            // 印刷ボタンを非活性化
            buttonPrint.setEnabled(false);
            // ファイル出力ボタンを非活性化
            buttonOutPut.setEnabled(false);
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

    // IV-V1-2-3 追加開始
    /**
     * <p>[概 要] ビル状況一覧フィルタ機能で使用する警報情報抽出条件です。</p>
     * <p>[詳 細] 蓄電池最短保持時間の詳細情報表示処理の際に使用されます。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[環 境] JDK 21.0.8, Raspberry 1.4.1</p>
     * <p>Copyright(c) 2027 NTT Anode Energy Corporation. All rights reserved.</p>
     * @author 石井 大樹
     */
    private static final class BilSttnListTargetFinder implements IAlarmInfoFinder {

        /**
         * <p>[概 要] コンストラクタです。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         */
        private BilSttnListTargetFinder() {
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
 * $Log: BilSttnListCL.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */