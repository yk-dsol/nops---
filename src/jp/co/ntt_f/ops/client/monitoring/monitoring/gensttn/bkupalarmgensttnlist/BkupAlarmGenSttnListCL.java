package jp.co.ntt_f.ops.client.monitoring.monitoring.gensttn.bkupalarmgensttnlist;

// IV-V1-2-3 追加開始
import java.awt.Color;
import java.awt.Cursor;
import java.awt.event.MouseEvent;
import java.awt.event.MouseMotionListener;
// IV-V1-2-3 追加終了
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
//v3_1-43 追加開始
import java.util.ArrayList;
//v3_1-43 追加終了
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
//IV-V1-2-3 追加行
import javax.swing.ImageIcon;
//IV-V1-2-1 追加開始
import javax.swing.JScrollPane;
import javax.swing.JViewport;
// IV-V1-2-1 追加終了
import javax.swing.JLabel;
import javax.swing.SwingUtilities;
//v3_1-43 追加開始
import javax.swing.border.LineBorder;
//v3_1-43 追加終了
import jp.co.ntt_f.ops.base.util.log.FatalErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.client.base.control.ClientCommonInfo;
import jp.co.ntt_f.ops.client.base.gui.adapter.CloseButtonActionAdapter;
import jp.co.ntt_f.ops.client.base.gui.adapter.ContentPaneComponentAdapter;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseButton;
//IV-V1-2-1 変更行
//import jp.co.ntt_f.ops.client.base.gui.widgets.BaseCellStyle;
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.BaseCellStyle;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseFocusTraversalPolicy;
//v3_1-43 追加開始
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseLabel;
//v3_1-43 追加終了
import jp.co.ntt_f.ops.client.base.gui.widgets.BasePanel;
//IV-V1-2-1 変更開始
//import jp.co.ntt_f.ops.client.base.gui.widgets.BaseTable;
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.BaseTable;
//import jp.co.ntt_f.ops.client.base.gui.widgets.IBaseTableRowGroup;
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.IBaseTableRowGroup;
//IV-V1-2-1 変更終了
//IV-V1-2-1 削除行
//import jp.co.ntt_f.ops.client.base.gui.widgets.BaseTableCellInfo;
//IV-V1-2-1 追加行
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.BaseTableDataModel;
import jp.co.ntt_f.ops.client.base.util.ClientUtil;
import jp.co.ntt_f.ops.client.base.util.CsvHelperException;
import jp.co.ntt_f.ops.client.base.util.FontFactory;
//IV-V1-2-1 追加行
import jp.co.ntt_f.ops.client.base.util.GraphicsUtil;
import jp.co.ntt_f.ops.client.base.util.XsltHelperException;
//v3_1-43 追加開始
import jp.co.ntt_f.ops.client.common.constants.BaseColorConstants;
//v3_1-43 追加終了
import jp.co.ntt_f.ops.client.common.constants.ClientCommonPathConstants;
import jp.co.ntt_f.ops.client.common.constants.DialogConstants;
import jp.co.ntt_f.ops.client.common.constants.ScreenColorConstants;
import jp.co.ntt_f.ops.client.common.util.misc.FileNameMaker;
import jp.co.ntt_f.ops.client.common.util.misc.HtmlUtil;
import jp.co.ntt_f.ops.client.monitoring.monitoring.base.AbstractAsyncFrame;
//IV-V1-2-1 変更行
//import jp.co.ntt_f.ops.client.monitoring.monitoring.base.IDoubleBufferedTableOwner;
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.IDoubleBufferedTableOwner;
import jp.co.ntt_f.ops.client.monitoring.monitoring.base.IFilterParentFrame;
import jp.co.ntt_f.ops.client.monitoring.monitoring.base.IMonitoringEventParameters;
import jp.co.ntt_f.ops.client.monitoring.monitoring.base.ManyAlrmMskUnLockEventParameters;
import jp.co.ntt_f.ops.client.monitoring.monitoring.base.MonitoringDialog;
import jp.co.ntt_f.ops.client.monitoring.monitoring.base.MonitoringEvent;
import jp.co.ntt_f.ops.client.monitoring.monitoring.base.TokuteiFlgEventParameters;
import jp.co.ntt_f.ops.client.monitoring.monitoring.common.DoubleBufferingJuge;
//IV-V1-2-3 追加行
import jp.co.ntt_f.ops.client.monitoring.monitoring.common.TextHelper;
import jp.co.ntt_f.ops.client.monitoring.monitoring.common.constants.GenRestDistingConstants;
import jp.co.ntt_f.ops.client.monitoring.monitoring.common.constants.UdgenScrDispFlgConstants;
import jp.co.ntt_f.ops.client.monitoring.monitoring.commonitormanage.commonitormanage.AlarmCacheException;
import jp.co.ntt_f.ops.client.monitoring.monitoring.commonitormanage.commonitormanage.AlarmCacheManager;
import jp.co.ntt_f.ops.client.monitoring.monitoring.commonitormanage.commonitormanage.MonitoringScreenManager;
import jp.co.ntt_f.ops.client.monitoring.monitoring.gensttn.bkupalarmgensttnlist.BkupAlarmGenSttnListRowGroup.FirstTableRow;
//v3_1-43 追加開始
import jp.co.ntt_f.ops.client.monitoring.monitoring.gensttn.bkupalarmgensttnlist.BkupAlarmGenSttnListRowGroup.SecondTableRow;
import jp.co.ntt_f.ops.client.monitoring.monitoring.gensttn.bkupalarmgensttnlist.BkupAlarmGenSttnListRowGroup.ThirdTableRow;
//v3_1-43 追加終了
import jp.co.ntt_f.ops.client.monitoring.monitoring.gensttn.bkupalarmgensttnlistfilter.BkupAlarmGenSttnListFilterCL;
//IV-V1-2-1 変更開始
import jp.co.ntt_f.ops.client.monitoring.monitoring.gensttn.common.BkupAlarmGenSttnListCsvWriter;
//import jp.co.ntt_f.ops.client.monitoring.monitoring.gensttn.common.jtable.BkupAlarmGenSttnListCsvWriter;
import jp.co.ntt_f.ops.client.monitoring.monitoring.gensttn.common.GenSttnListComparator;
//import jp.co.ntt_f.ops.client.monitoring.monitoring.gensttn.common.jtable.GenSttnListComparator;
//IV-V1-2-1 変更終了
import jp.co.ntt_f.ops.client.monitoring.monitoring.gensttn.common.GenSttnListNewestAlarmInfo;
import jp.co.ntt_f.ops.client.monitoring.monitoring.gensttn.common.GenSttnListNewestStatCreator;
//IV-V1-2-1 変更開始
import jp.co.ntt_f.ops.client.monitoring.monitoring.gensttn.common.GenSttnListPrinter;
//import jp.co.ntt_f.ops.client.monitoring.monitoring.gensttn.common.jtable.GenSttnListPrinter;
import jp.co.ntt_f.ops.client.monitoring.monitoring.gensttn.common.GenSttnListSystemDefaultSorter;
//import jp.co.ntt_f.ops.client.monitoring.monitoring.gensttn.common.jtable.GenSttnListSystemDefaultSorter;
//IV-V1-2-1 変更終了
//IV-V1-2-1 追加行
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.IBaseTableRow;
import jp.co.ntt_f.ops.client.monitoring.monitoring.gensttn.common.constants.GenSttnRowGroupConstants;
import jp.co.ntt_f.ops.client.support.general.menuindicator.menuindicator.MenuIndicatorCL;
import jp.co.ntt_f.ops.client.support.general.sort.sort.ISortCondInputCallBack;
import jp.co.ntt_f.ops.client.support.general.sort.sort.SortCondInputCL;
import jp.co.ntt_f.ops.client.support.general.sort.sort.SortCondInputCP;
//v3_1-43 追加開始
import jp.co.ntt_f.ops.common.constants.MainDuringTrblFlagConstants;
//v3_1-43 追加終了
import jp.co.ntt_f.ops.common.constants.TokuteiFlgConstants;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
// IV-V1-2-1 削除開始
//import com.klg.jclass.table.JCCellRange;
//import com.klg.jclass.table.JCTableEnum;
//IV-V1-2-1 削除終了
/**
 * <p>[概 要] 設備監視システム B 系警報発生状況一覧機能の画面です。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] JDK21.0.8, Raspberry 1.4.1</p>
 * <p>[履 歴] 2006/2/15  CWK2-0089 SI3 対応。
 *            2006/08/23 CWK2-0087 FC2 対応。
 *            2006/09/07 CWK2-0050 PT3 対応。</p>
 * <p>[履 歴] 2007/11/22 v3_1-43 変更
 *            2008/3/8   CW31-0350SI 修正
 *            2026/02/20 IV-V1-2-1 変更。
 *            2026/02/20 IV-V1-2-3 変更。</p>
 * <p>Copyright(c) 2005,2027 NTT Anode Energy Corporation. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 梶村 健太
 * @author 2006/2/15 橋本 浩一 CWK2-0089 SI3 バグ修正
 * @author 2006/08/23 鈴木 加奈 CWK2-0087 FC2 メッセージ変更
 * @author 2006/09/07 西村 正英 CWK2-0050 PT3 バグ修正
 * @author 2007/11/22 宮澤 宇寛 v3_1-43 変更
 * @author 2008/3/8  宮澤 宇寛 CW31-0350SI 修正
 * @author 2026/02/20 申 晙燮 IV-V1-2-1 変更
 * @author 2026/02/20 申 晙燮 IV-V1-2-3 変更
 */
public class BkupAlarmGenSttnListCL extends AbstractAsyncFrame
    implements IDoubleBufferedTableOwner, IFilterParentFrame, ISortCondInputCallBack {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: BkupAlarmGenSttnListCL.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * デバッグログを出力するための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil.getMessageHandlingHelper(BkupAlarmGenSttnListCL.class);

    /**
     * 機能 ID に B 系警報発生状況一覧の画面 ID を設定します。
     */
    public static final String FUNCTION_ID = "A020700";

    /**
     * 機能名に B 系警報発生状況一覧の画面名を設定します。
     */
    static final String FUNCTION_NAME = "B系警報発生状況一覧";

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

    // CWK2-0087 追加開始
    /**
     * ログ用のシステムエラーの際に使用するメッセージ ID です。
     */
    private static final String ID_SYSTEM_ERROR_LOG = "LZ00104";
    // CWK2-0087 追加終了

    // IV-V1-2-1 追加開始
    /**
     * スクロールペインです。
     */
    private JScrollPane sPane;

    /**
     * ヘッダーテーブルです。
     */
    private BaseTable headerTable = null;
    // IV-V1-2-1 追加終了
    /**
     * 並べ替え条件入力画面に設定する優先されるキーのリスト項目の値です。
     */
    static final String[][] LIST_ITEM_VALUE = {
            {"", "00"},
            {"エリア", "01"},
            {"県域", "02"},
            {"サービスセンタ", "03"},
            {"ビルランク", "04"},
            {"ビル", "05"},
            {"フロア", "06"},
            {"設備", "07"},
            {"警報種別", "08"},
            {"発生日時", "09"},
            {"警報内容", "10"}
    };

    // CWK2-0050 PT3 追加開始
    /**
     * マウスアダプターです。
     */
    private BkupAlarmGenSttnListMouseAdapter mouseAdapter = new BkupAlarmGenSttnListMouseAdapter(this);
    // CWK2-0050 PT3 追加終了

    /**
     * メインパネルです。
     */
    private BasePanel panelMain = null;

    /**
     * ヘッダーパネルです。
     */
    private BasePanel panelHeader;

    /**
     * フッターパネルです。
     */
    private BasePanel panelFooter;

    /**
     * 並ベ替えボタンです。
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
     * B 系警報発生状況一覧テーブルです。
     */
    private BaseTable tableBkupAlarmGenSttnList = null;

    /**
     * B 系警報発生状況一覧バッファテーブルです。
     */
    private BaseTable bufferTableBkupAlarmGenSttnList = null;

    /**
     * 閉じるボタンです。
     */
    private BaseButton buttonClose = null;

    /**
     * ダイアログです。
     */
    private MonitoringDialog dialog;

    /**
     * 画面終了フラグです。
     */
    private boolean frameEndFlag;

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
    private String[] priorityCode;

    /**
     * 優先されるキーの昇順・降順条件です。
     */
    private boolean[] priorityOrder;

    //v3_1-43 追加開始
    /**
     * 警報種別・発生日時、警報内容項目の列番です。
     */
    static final int CELL_ALARM = 3;

    /**
     * 項目の最大数です。
     */
    // IV-V1-2-1 変更行
    //static final int CELL_MAX_COL = 5;
    static final int CELL_MAX_COL = 8;
    //v3_1-43 追加終了

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public BkupAlarmGenSttnListCL() {

        // IV-V1-2-1 変更行
        //super(1024);
        super(1099 + GraphicsUtil.WINDOW_MARGIN_RIGHT + GraphicsUtil.WINDOW_MARGIN_LEFT);
        initialize();
    }

    /**
     * <p>[概 要] 初期処理を実行します。</p>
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
        //this.setBounds(ClientUtil.getKeepRectangle(FUNCTION_ID, 1024, 642));
        this.setBounds(ClientUtil.getKeepRectangle(FUNCTION_ID, 1099 + GraphicsUtil.WINDOW_MARGIN_RIGHT + GraphicsUtil.WINDOW_MARGIN_LEFT 
        , 642 + GraphicsUtil.WINDOW_MARGIN_TOP + GraphicsUtil.WINDOW_MARGIN_BOTTOM));
        // コンテントペインを設定
        this.setContentPane(getPanelMain());
        // フィルタボタンを活性化または非活性化に設定
        this.doEnabledFilterButton();

        // フォーカストラヴァーサルポリシーを生成
        BaseFocusTraversalPolicy order = new BaseFocusTraversalPolicy();
        // 「並ベ替えボタン」をフォーカスオーダーの最初に設定
        order.addOrderComponent(getButtonSort());
        // 「印刷ボタン」をフォーカスオーダー次に設定
        order.addOrderComponent(getButtonPrint());
        // 「ファイル出力ボタン」をフォーカスオーダー次に設定
        order.addOrderComponent(getButtonOutPut());
        // 「フィルタボタン」をフォーカスオーダー次に設定
        order.addOrderComponent(getButtonFilter());
        // 「閉じるボタン」をフォーカスオーダーの最後に設定
        order.addOrderComponent(getButtonClose());
        // フォーカストラヴァーサルポリシーをフレームに設定
        this.setFocusTraversalPolicy(order);
    }

    /**
     * <p>[概 要] メインパネルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return BasePanel メインパネル
     */
    private BasePanel getPanelMain() {

        if (panelMain == null) {

            panelMain = new BasePanel();
            panelMain.setLayout(null);
            panelMain.add(getPanelHeader(), null);
            // IV-V1-2-1 削除開始
            //panelMain.add(getTableBkupAlarmGenSttnList(), null);
            //panelMain.add(getBufferTableBkupAlarmGenSttnList(), null);
            //panelMain.add(getPanelFooter(), null);
            // IV-V1-2-1 削除終了

            // IV-V1-2-1 追加開始
            // スクロールバーの表示設定を垂直は必要になったら表示、水平も必要になったら表示に設定して生成
            sPane = new JScrollPane(JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED, JScrollPane.HORIZONTAL_SCROLLBAR_AS_NEEDED);
            sPane.setLocation(8, 109);
            sPane.setSize(997, 500);
            sPane.setViewport(new JViewport());
            sPane.getViewport().setBackground(BaseColorConstants.BACK_WIDGETS);
            sPane.setBorder(new LineBorder(Color.BLACK, 0));
            sPane.setVisible(true);
            
            // ヘッダーテーブル作成
            headerTable = createTable();
            
            // カラムヘッダーを生成
            IBaseTableRowGroup columnHeader = BkupAlarmGenSttnListRowGroup.createColumnHeader(this);
            
            // ヘッダーテーブルにカラムヘッダーを設定
            headerTable.setColumnHeader(columnHeader);
            headerTable.setLocation(8, 40);
            headerTable.setSize(980, 69);
            
            // これをしないと警報情報表示用のテーブルとサイズがずれてしまうため
            JScrollPane sPaneHeader = new JScrollPane(JScrollPane.VERTICAL_SCROLLBAR_NEVER, JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);
            sPaneHeader.setLocation(8, 40);
            sPaneHeader.setSize(980, 69);
            sPaneHeader.setVisible(true);
            sPaneHeader.setViewportView(headerTable);
            sPaneHeader.setBorder(new LineBorder(Color.BLACK, 0));
            // スクロールペインのスクロールバー表示領域の背景色を設定
            sPaneHeader.getViewport().setBackground(BaseColorConstants.BACK_WIDGETS);
            panelMain.add(sPaneHeader,null);
            
            // テーブル作成
            getTableBkupAlarmGenSttnList();
           
            // バッファーテーブル作成
            getBufferTableBkupAlarmGenSttnList();
           
            panelMain.add(sPane,null);
            
            panelMain.add(getPanelFooter(), null);
            // IV-V1-2-1 追加終了
            
            // コンテントペインコンポーネントリスナーを生成
            ContentPaneComponentAdapter cpca = new ContentPaneComponentAdapter();
            // 描画する領域の高さを設定
            cpca.setViewHeight(665);
            // IV-V1-2-1 変更開始
            // ヘッダ区画の高さを設定
            //cpca.setHeaderHeight(40);
            cpca.setHeaderHeight(109);
            // リサイズコンポネント区画の最低描画の高さを設定
            //cpca.setMinimumResizeHeight(161);
            cpca.setMinimumResizeHeight(80);
            // IV-V1-2-1 変更終了
            // フッタ区画の高さを設定
            cpca.setFooterHeight(40);
            // IV-V1-2-1 削除開始
            // リサイズと再配置するコンポーネントを登録
            //cpca.addResizeComponent(getTableBkupAlarmGenSttnList());
            //cpca.addResizeComponent(getBufferTableBkupAlarmGenSttnList());
            // IV-V1-2-1 削除終了
            // IV-V1-2-1 追加行
            cpca.addResizeComponent(sPane);
            // 再配置するコンポーネントを登録(再配置のみでリサイズしない)
            cpca.addRelocationComponent(getPanelFooter());

            // メインパネルにコンテントペインコンポーネントリスナーを登録
            panelMain.addComponentListener(cpca);
            
        }
        return panelMain;
    }

    /**
     * <p>[概 要] ヘッダーパネルを生成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ヘッダーパネル
     */
    protected BasePanel getPanelHeader() {

        if (panelHeader == null) {

            panelHeader = new BasePanel();
            panelHeader.setLayout(null);
            panelHeader.setLocation(8, 5);
            panelHeader.setSize(1002, 30);
            panelHeader.add(getButtonSort(), null);
            panelHeader.add(getButtonPrint(), null);
            panelHeader.add(getButtonOutPut(), null);
            panelHeader.add(getButtonFilter(), null);
        }
        return panelHeader;
    }

    /**
     * <p>[概 要] フッターパネルを生成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return フッターパネル
     */
    protected BasePanel getPanelFooter() {

        if (panelFooter == null) {

            panelFooter = new BasePanel();
            panelFooter.setLayout(null);
            // IV-V1-2-1 変更開始
            //panelFooter.setLocation(8, 635);
            panelFooter.setLocation(8, 635);
            //panelFooter.setSize(1002, 30);
            panelFooter.setSize(1020, 30);
            // IV-V1-2-1 変更終了

            //v3_1-43 追加開始
            panelFooter.add(getFootLabel1(), null);
            panelFooter.add(getFootLabel2(), null);
            panelFooter.add(getFootLabel3(), null);
            //v3_1-43 追加終了

            panelFooter.add(getButtonClose(), null);
        }
        return panelFooter;
    }
    /**
     * <p>[概 要] フッターラベル１を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 3_1-43 追加</p>
     * @return フッターラベル１
     */
    private BaseLabel getFootLabel1() {
        BaseLabel footlabel1 = new BaseLabel("背景色");
        footlabel1.setBounds(0, 5, 37, 15);
        return footlabel1;
    }

    /**
     * <p>[概 要] フッターラベル２を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 3_1-43 追加</p>
     * @return フッターラベル２
     */
    private BaseLabel getFootLabel2() {
        BaseLabel footlabel2 = new BaseLabel();
        footlabel2.setBackground(ScreenColorConstants.BACK_MAIN_MONITORING_LINE);
        //デフォルト背景色を変更する
        footlabel2.setOpaque(true);
        footlabel2.setBounds(38, 5, 50, 15);
        footlabel2.setBorder(new LineBorder(BaseColorConstants.FORE_WIDGETS, 1, true));
        return footlabel2;
    }

    /**
     * <p>[概 要] フッターラベル３を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 3_1-43 追加</p>
     * @return フッターラベル３
     */
    private BaseLabel getFootLabel3() {
        BaseLabel footlabel3 = new BaseLabel("の警報はＭ系監視中です");
        footlabel3.setBounds(90, 5, 200, 15);
        return footlabel3;
    }

    /**
     * <p>[概 要] 並べ替えボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 並べ替えボタン
     */
    private BaseButton getButtonSort() {

        if (buttonSort == null) {

            buttonSort = new BaseButton("並べ替え");
            buttonSort.setLocation(0, 0);
            buttonSort.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {

                    try {

                        // 並べ替え実行処理
                        buttonSortActionPerformed(e);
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
     * <p>[概 要] 印刷ボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 印刷ボタン
     */
    private BaseButton getButtonPrint() {

        if (buttonPrint == null) {

            buttonPrint = new BaseButton("印刷");
            buttonPrint.setLocation(115, 0);
            buttonPrint.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {

                    try {

                        // 印刷実行処理
                        buttonPrintActionPerformed(e);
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

            buttonOutPut = new BaseButton("ファイル出力");
            buttonOutPut.setLocation(230, 0);
            buttonOutPut.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {

                    try {

                        // ファイル出力実行処理
                        buttonOutPutActionPerformed(e);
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
     * <p>[概 要] フィルタボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 確認ボタン
     */
    private BaseButton getButtonFilter() {

        if (buttonFilter == null) {

            buttonFilter = new BaseButton("フィルタ");
            buttonFilter.setLocation(345, 0);
            buttonFilter.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {

                    try {

                        // フィルタ実行処理
                        buttonFilterActionPerformed(e);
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
        return buttonFilter;
    }

    /**
     * <p>[概 要] B 系警報発生状況一覧テーブルを返します。</p>
     * <p>[詳 細] カラムヘッダーを生成します。</p>
     * <p>[備 考] 特にありません。</p>
     * @return B 系警報発生状況一覧テーブル
     */
    private BaseTable getTableBkupAlarmGenSttnList() {

        if (tableBkupAlarmGenSttnList == null) {

            tableBkupAlarmGenSttnList = createTable();
            // テーブルのサイズと位置を設定
            // IV-V1-2-1 変更行
            //tableBkupAlarmGenSttnList.setLocation(8, 40);
            tableBkupAlarmGenSttnList.setLocation(0, 0);
            // IV-V1-2-1 削除行
            //tableBkupAlarmGenSttnList.setSize(1002, 585);
            // テーブルを表示に設定
            tableBkupAlarmGenSttnList.setVisible(true);
        }
        return tableBkupAlarmGenSttnList;
    }

    /**
     * <p>[概 要] B 系警報発生状況一覧バッファテーブルを返します。</p>
     * <p>[詳 細] カラムヘッダーを生成します。</p>
     * <p>[備 考] 特にありません。</p>
     * @return B 系警報発生状況一覧バッファテーブル
     */
    private BaseTable getBufferTableBkupAlarmGenSttnList() {

        if (bufferTableBkupAlarmGenSttnList == null) {

            bufferTableBkupAlarmGenSttnList = createTable();
            // バッファテーブルのサイズと位置を設定
            // IV-V1-2-1 変更行
            //bufferTableBkupAlarmGenSttnList.setLocation(8, 40);
            bufferTableBkupAlarmGenSttnList.setLocation(0, 0);
            // IV-V1-2-1 削除行
            //bufferTableBkupAlarmGenSttnList.setSize(1002, 585);
            // バッファテーブルを非表示に設定
            bufferTableBkupAlarmGenSttnList.setVisible(false);
        }
        return bufferTableBkupAlarmGenSttnList;
    }

    /**
     * <p>[概 要] テーブルを生成して返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 生成されたテーブル
     */
    private BaseTable createTable() {

        // IV-V1-2-1 削除開始
        // テーブルを生成
        //BaseTable table = new BaseTable();

        // テーブルの行の高さを設定
        //table.setPixelHeight(JCTableEnum.ALL, 23);

        // セルタイプを設定
        //table.getCellAreaHandler().setTableCellInfo(new BaseTableCellInfo());

        // カラムヘッダーを生成
        //IBaseTableRowGroup columnHeader = BkupAlarmGenSttnListRowGroup.createColumnHeader(this);

        // テーブルにカラムヘッダーを設定
        //table.setColumnHeader(columnHeader, BkupAlarmGenSttnListRowGroup.TABLE_COLUMN_WIDTH);

        // テーブルのカラムヘッダーのスパン(マージ)を設定
        //table.addSpannedRange(new JCCellRange(0, 0, 2, 0));
        //table.addSpannedRange(new JCCellRange(0, 1, 2, 1));
        //table.addSpannedRange(new JCCellRange(0, 2, 2, 2));
        //table.addSpannedRange(new JCCellRange(0, 3, 2, 3));
        //table.addSpannedRange(new JCCellRange(0, 4, 0, 4));
        //table.addSpannedRange(new JCCellRange(0, 5, 2, 5));
        //table.addSpannedRange(new JCCellRange(0, 6, 0, 9));
        //table.addSpannedRange(new JCCellRange(1, 6, 2, 6));
        //table.addSpannedRange(new JCCellRange(1, 7, 2, 7));
        //table.addSpannedRange(new JCCellRange(1, 8, 2, 8));
        //table.addSpannedRange(new JCCellRange(1, 9, 2, 9));
        // IV-V1-2-1 削除終了

        // IV-V1-2-3 追加開始
        // テーブルのデータモデルを生成
        BaseTableDataModel model = new BaseTableDataModel();
        BaseTable table = new BaseTable(model, BkupAlarmGenSttnListRowGroup.TABLE_COLUMN_WIDTH) {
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
                // デフォルトのカーソルタイプを設定
                return super.getToolTipText(e);
            }
        };
        // IV-V1-2-3 追加終了

        // テーブルにマウスリスナを登録
        // CWK2-0050 PT3 削除行
//        BkupAlarmGenSttnListMouseAdapter mouseAdapter = new BkupAlarmGenSttnListMouseAdapter(this);
        table.addMouseListener(mouseAdapter);
        // CWK2-0050 PT3 削除行
//        table.getDataSource().addTableDataListener(mouseAdapter.createTableDataListener());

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

                // テーブルのヘッダ行の場合は除外
                if (group instanceof BkupAlarmGenSttnListRowGroup) {

                    // ビル特異情報
                    if (cpColumn == BkupAlarmGenSttnListRowGroup.CELL_BILL_TOKUI) {
                        Object o = table.getBaseTableDataModel().getTableRowView(cpRow)
                              .getValueAt(BkupAlarmGenSttnListRowGroup.CELL_BILL_TOKUI);
                        // 特異情報有りマークが表示されている場合
                        if (o instanceof ImageIcon) {
                            cursorType = Cursor.HAND_CURSOR;
                        }
                    // 監視装置特異情報
                    } else if (cpColumn == BkupAlarmGenSttnListRowGroup.CELL_EQUIP_TOKUI) {
                        Object o = table.getBaseTableDataModel().getTableRowView(cpRow)
                              .getValueAt(BkupAlarmGenSttnListRowGroup.CELL_EQUIP_TOKUI);
                        // 特異情報有りマークが表示されている場合
                        if (o instanceof ImageIcon) {
                            cursorType = Cursor.HAND_CURSOR;
                        }
                    // 警報特異情報
                    } else if (cpColumn == BkupAlarmGenSttnListRowGroup.CELL_ALARM_TOKUI) {
                        Object o = table.getBaseTableDataModel().getTableRowView(cpRow)
                              .getValueAt(BkupAlarmGenSttnListRowGroup.CELL_ALARM_TOKUI);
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
        return table;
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
            // IV-V1-2-1 変更行
            //buttonClose.setLocation(892, 0);
            buttonClose.setLocation(910, 0);
            // 閉じるボタン専用のアクションリスナーを登録
            buttonClose.addActionListener(new CloseButtonActionAdapter(this));
        }
        return buttonClose;
    }

    /**
     * <p>[概 要] 並べ替えボタンを押下すると呼び出されます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param e アクションイベント
     */
    private void buttonSortActionPerformed(ActionEvent e) {

        // 並べ替え条件入力画面を生成
        sortCondInputCL = new SortCondInputCL(this, LIST_ITEM_VALUE);
        // 並べ替え条件入力画面を表示
        sortCondInputCL.displaySortCondInput();
    }

    /**
     * <p>[概 要] 印刷ボタンを押下すると呼び出されます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param e アクションイベント
     */
    private void buttonPrintActionPerformed(ActionEvent e) {

        // 表示されているテーブルを取得
        BaseTable visibleTable = getVisibleTable();

        // xml 作成処理
        String xml = GenSttnListPrinter.getXml(visibleTable.getSnapShotGroupRowList(), FUNCTION_ID);

        // xml → html 変換処理
        String html = null;
        try {

            html = GenSttnListPrinter.getHtml(xml, FUNCTION_ID);
        } catch (XsltHelperException exception) {

            // システム異常ログを出力
            writeFatalErroLog(ID_OUTPUT_ERROR, exception);

            // 画面終了フラグを未終了に設定
            setFrameEndFlag(false);

            // エラーダイアログを表示
            showErrorDialog(ID_OUTPUT_ERROR);
            return;
        }

        // html ファイル出力処理
        FileOutputStream fos = null;
        String path = null;
        try {

            // ファイル名の取得
            String filename = FileNameMaker.makeHtmlFileName(FUNCTION_NAME);

            // ファイルを出力するディレクトリのチェック
            File f = new File(ClientCommonPathConstants.HTML_PATH);
            if (!f.exists()) {

                // ディレクトリが存在しなければ作成
                f.mkdirs();
            }

            path = ClientCommonPathConstants.HTML_PATH + ClientUtil.FILE_SEPARATOR + filename;
            // FileOutputStream
            fos = new FileOutputStream(path);
            fos.write(html.getBytes());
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

        // ブラウザ表示処理
        if (path != null) {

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
     * <p>[概 要] ファイル出力ボタンを押下すると呼び出されます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param e アクションイベント
     */
    private void buttonOutPutActionPerformed(ActionEvent e) {

        // 表示されているテーブルを取得
        BaseTable visibleTable = getVisibleTable();

        try {

            BkupAlarmGenSttnListCsvWriter.outputCsv(visibleTable.getSnapShotGroupRowList(), this);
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
     * <p>[概 要] フィルタボタンを押下すると呼び出されます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param e アクションイベント
     */
    private void buttonFilterActionPerformed(ActionEvent e) {

        // フィルタボタンを非活性化
        buttonFilter.setEnabled(false);
        // B系警報発生状況一覧（フィルタ）画面を生成
        BkupAlarmGenSttnListFilterCL filterCL = new BkupAlarmGenSttnListFilterCL();
        // 画面を表示
        filterCL.setVisible(true);
        // 初期情報取得処理を実行
        filterCL.displayBkupAlarmGenSttnListFilter();
    }

    /**
     * <p>[概 要] B 系警報発生状況一覧機能の初期表示を実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public void displayBkupAlarmGenSttnList() {

        // 画面終了フラグを終了に設定
        setFrameEndFlag(true);

        // 警報キャッシュへ初期読み込みを行うスレッドを生成
        BkupAlarmGenSttnListFrameInitThread thread = new BkupAlarmGenSttnListFrameInitThread(this);
        // 警報キャッシュへ初期読み込みを行うスレッドを開始
        thread.start();
    }

    /**
     * <p>[概 要] B 系警報発生状況一覧テーブルを初期表示を実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newRowGroupList  B 系警報発生状況一覧機能で使用する行グループリスト
     * @param newPriorityCode  優先されるキーのコード
     * @param newPriorityOrder 優先されるキーの昇順・降順条件
     */
    public void initDispTable(List newRowGroupList,
                              String[] newPriorityCode,
                              boolean[] newPriorityOrder) {

        priorityCode = newPriorityCode;
        priorityOrder = newPriorityOrder;
        // ビル情報、設備情報更新
        setTableBillInfo(newRowGroupList, null);
        // テーブルの更新
        updBkupAlarmGenSttnListTable(newRowGroupList);
    }

    /**
     * <p>[概 要] B 系警報発生状況一覧テーブルを初期ロードイベントを実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newRowGroupList B 系警報発生状況一覧機能で使用する行グループリスト
     */
    public void initLoadTable(List newRowGroupList) {

        // ビル情報、設備情報更新
        setTableBillInfo(newRowGroupList, null);
        // テーブルの更新
        updBkupAlarmGenSttnListTable(newRowGroupList);
    }

    /**
     * <p>[概 要] B 系警報発生状況一覧テーブルを並べ替え処理を実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newRowGroupList B 系警報発生状況一覧機能で使用する行グループリスト
     */
    public void sortTable(List newRowGroupList) {

        // テーブルの更新
        updBkupAlarmGenSttnListTable(newRowGroupList);
    }

    /**
     * <p>[概 要] B 系警報発生状況一覧テーブルを更新します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newRowGroupList B 系警報発生状況一覧機能で使用する行グループリスト
     */
    private void updBkupAlarmGenSttnListTable(List newRowGroupList) {

        // 表示されているテーブル
        final BaseTable visibleTable;
        // バッファテーブル
        final BaseTable bufferTable;

        // B系警報発生状況一覧テーブルが表示されている場合
        if (getTableBkupAlarmGenSttnList().isVisible()) {

            visibleTable = getTableBkupAlarmGenSttnList();
            bufferTable = getBufferTableBkupAlarmGenSttnList();
        } else {

            visibleTable = getBufferTableBkupAlarmGenSttnList();
            bufferTable = getTableBkupAlarmGenSttnList();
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
        // ボタンを活性化または非活性化
        doEnabledButton();
    }

    /**
     * <p>[概 要] ダイアログのボタン押下結果を受けます。</p>
     * <p>[詳 細] テーブルの更新処理で表示したエラーダイアログに関しては、
     *            OK ボタン押下または閉じるボタン押下の際に所有者画面を閉じます。</p>
     * <p>[備 考] 特にありません。</p>
     * @param answer ボタン押下結果
     */
    public void receiveDialogAnswer(int answer) {

        // 画面を終了する場合
        if (isFrameClosed()) {

            // 閉じる実行処理
            closeActionPerformed();
        }
    }

    /**
     * <p>[概 要] 画面終了時に呼ばれます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public void closeActionPerformed() {

        // 監視画面管理よりB系警報発生状況一覧画面を削除
        MonitoringScreenManager.getInstance().removeAlarmListener(FUNCTION_ID);

        // メニューインジケータへB系警報発生状況一覧画面が閉じられたことを通知
        MenuIndicatorCL.getInstance().menuReturn(FUNCTION_ID);

        // フレームを破棄
        dispose();
    }

    /**
     * <p>[概 要] 現在 B 系警報発生状況一覧機能の画面に表示されているテーブルを返します。</p>
     * <p>[詳 細] ダブルバッファリングされたテーブルのうち、このメソッドが呼び出された
     *            時点で B 系警報発生状況一覧機能の画面に表示されているテーブルを返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 現在 B 系警報発生状況一覧機能の画面に表示されているテーブル
     */
    public BaseTable getVisibleTable() {

        // B系警報発生状況一覧テーブルが表示されている場合
        if (getTableBkupAlarmGenSttnList().isVisible()) {

            return getTableBkupAlarmGenSttnList();
        } else {

            return getBufferTableBkupAlarmGenSttnList();
        }
    }

    /**
     * <p>[概 要] 発生した複数の監視イベントの通知を受けます。</p>
     * <p>[詳 細] テーブルの描画に関する処理をダブルバッファリングで実装します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param event 監視イベント
     */
    protected void monitoringEventDispatched(MonitoringEvent[] event) {

        // 表示されているテーブル
        final BaseTable visibleTable;
        // バッファテーブル
        final BaseTable bufferTable;

        // B系警報発生状況一覧テーブルが表示されている場合
        if (tableBkupAlarmGenSttnList.isVisible()) {

            visibleTable = tableBkupAlarmGenSttnList;
            bufferTable = bufferTableBkupAlarmGenSttnList;
        } else {

            visibleTable = bufferTableBkupAlarmGenSttnList;
            bufferTable = tableBkupAlarmGenSttnList;
        }

        // 表示されているテーブルの行数
        // IV-V1-2-1 変更行
        //int visibleTableRowCount = visibleTable.getSnapShotGroupRowList().size();
        int visibleTableRowCount = visibleTable.getSnapShotGroupRowViewList().size();
        // 全イベントの警報情報数
        int allEventAlarmInfoCount = 0;
        for (int i = 0; i < event.length; i++) {

            if (event[i].getEventParameters() != null
                && event[i].getEventParameters().getGenIdList() != null) {

                allEventAlarmInfoCount += event[i].getEventParameters().getGenIdList().length;
            }
        }
        //CW31-0350SI 変更開始
        // ダブルバッファリングを行わない場合
        //if (!DoubleBufferingJuge.isDoubleBuffering(visibleTableRowCount, allEventAlarmInfoCount)) {

        // ダブルバッファリングを行わない場合、かつ第１ソートキーにＭ系異常中フラグが
        //設定されていない場合（OPCデフォルトソートでない場合）
        if (!DoubleBufferingJuge.isDoubleBuffering(visibleTableRowCount, allEventAlarmInfoCount)
             && !priorityCode[0].equals(GenSttnListComparator.SORT_ITEM_INDEX_MTROUBLECFLG)) {
        //CW31-0350SI 変更終了

            for (int i = 0; i < event.length; i++) {
                //v3_1-43 追加終了
                if (MHH.isDebug()) {
                    MHH.debug("ダブルバッファリングしない");
                }
                //v3_1-43 追加終了
                monitoringEventDispatched(event[i]);

            }
            // ボタンを活性化または非活性化
            doEnabledButton();
            return;
        }
        //v3_1-43 追加開始
        if (MHH.isDebug()) {
            MHH.debug("ダブルバッファリングする");
        }
        //v3_1-43 追加終了
        // 表示されているテーブルよりスナップショットを取得
        // IV-V1-2-1 変更行
        //List snapShot = visibleTable.getSnapShotGroupRowList();
        List snapShot = visibleTable.getSnapShotGroupRowViewList();

        // テーブル更新フラグ
        boolean tableUpdateFlag = false;

        // CWK2-0089 SI3 修正開始
        // for (int i = 0; i < event.length; i++) {
        //
        //     try {
        //
        //         // イベントIDを判定
        //         switch (event[i].getId()) {
        //         // イベントIDが初期ロード情報表示通知の場合
        //         case MonitoringEvent.INITIAL_LOAD_DISP:
        //
        //             // 初期ロード情報表示通知
        //             evtInitializeLoadDisp();
        //             return;
        //         // イベントIDが非同期警報受信通知の場合
        //         case MonitoringEvent.ASYNC_ALARM:
        //
        //             // 非同期警報受信通知
        //             evtHidokiAlarm(event[i].getEventParameters(), snapShot);
        //             // テーブル更新フラグを更新に設定
        //             tableUpdateFlag = true;
        //             break;
        //         // イベントIDが状態変化受信通知の場合
        //         case MonitoringEvent.STATE_CHANGE_ALARM:
        //
        //             // 状態変化受信通知
        //             evtChangeState(event[i].getEventParameters(), snapShot);
        //             // テーブル更新フラグを更新に設定
        //             tableUpdateFlag = true;
        //             break;
        //         // イベントIDがマスク設定通知の場合
        //         case MonitoringEvent.MASK_ON:
        //
        //             // マスク設定通知
        //             evtMaskOn(event[i].getEventParameters(), snapShot);
        //             // テーブル更新フラグを更新に設定
        //             tableUpdateFlag = true;
        //             break;
        //         // イベントIDがマスク解除通知の場合
        //         case MonitoringEvent.MASK_OFF:
        //
        //             // マスク解除通知
        //             evtMaskOff(event[i].getEventParameters(), snapShot);
        //             // テーブル更新フラグを更新に設定
        //             tableUpdateFlag = true;
        //             break;
        //         // イベントIDが特定作業中フラグ更新通知の場合
        //         case MonitoringEvent.TOKUTEI_FLG_UPDATE:
        //
        //             // 特定作業中フラグ更新通知
        //             evtUpdTokutei((TokuteiFlgEventParameters) event[i].getEventParameters(), snapShot);
        //             // テーブル更新フラグを更新に設定
        //             tableUpdateFlag = true;
        //             break;
        //         default:
        //
        //             break;
        //         }
        //     } catch (AlarmCacheException e) {
        //
        //         // 例外が存在しない場合及びインスタンスが InterruptedException 以外の場合
        //         if (!(e.getCause() != null && e.getCause() instanceof InterruptedException)) {
        //
        //             // システム異常ログを出力
        //             writeFatalErroLog(ID_SYSTEM_ERROR, e);
        //
        //             // 画面終了フラグを終了に設定
        //             setFrameEndFlag(true);
        //
        //             // エラーダイアログを表示
        //             showErrorDialog(ID_SYSTEM_ERROR);
        //         }
        //     }
        // }
        try {

            for (int i = 0; i < event.length; i++) {

                // イベントIDを判定
                switch (event[i].getId()) {
                // イベントIDが初期ロード情報表示通知の場合
                case MonitoringEvent.INITIAL_LOAD_DISP:

                    // 初期ロード情報表示通知
                    evtInitializeLoadDisp();
                    return;
                // イベントIDが非同期警報受信通知の場合
                case MonitoringEvent.ASYNC_ALARM:

                    // 非同期警報受信通知
                    evtHidokiAlarm(event[i].getEventParameters(), snapShot);
                    // テーブル更新フラグを更新に設定
                    tableUpdateFlag = true;
                    break;
                // イベントIDが状態変化受信通知の場合
                case MonitoringEvent.STATE_CHANGE_ALARM:

                    // 状態変化受信通知
                    evtChangeState(event[i].getEventParameters(), snapShot);
                    // テーブル更新フラグを更新に設定
                    tableUpdateFlag = true;
                    break;
                // イベントIDがマスク設定通知の場合
                case MonitoringEvent.MASK_ON:

                    // マスク設定通知
                    evtMaskOn(event[i].getEventParameters(), snapShot);
                    // テーブル更新フラグを更新に設定
                    tableUpdateFlag = true;
                    break;
                // イベントIDがマスク解除通知の場合
                case MonitoringEvent.MASK_OFF:

                    // マスク解除通知
                    evtMaskOff(event[i].getEventParameters(), snapShot);
                    // テーブル更新フラグを更新に設定
                    tableUpdateFlag = true;
                    break;
                // イベントIDが特定作業中フラグ更新通知の場合
                case MonitoringEvent.TOKUTEI_FLG_UPDATE:

                    // 特定作業中フラグ更新通知
                    evtUpdTokutei((TokuteiFlgEventParameters) event[i].getEventParameters(), snapShot);
                    // テーブル更新フラグを更新に設定
                    tableUpdateFlag = true;
                    break;
                default:

                    break;
                }
            }
        } catch (AlarmCacheException e) {

            // 例外が存在しない場合及びインスタンスが InterruptedException 以外の場合
            if (!(e.getCause() instanceof InterruptedException)) {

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
        // CWK2-0089 SI3 修正終了

        // テーブル更新フラグが更新以外の場合
        if (!tableUpdateFlag) {

            return;
        }

        // システムデフォルトソートの条件の場合
        if (priorityCode[0] == LIST_ITEM_VALUE[0][1]
            && priorityCode[1] == LIST_ITEM_VALUE[0][1]
            && priorityCode[2] == LIST_ITEM_VALUE[0][1]) {

            // 並べ替え処理を実行(システムデフォルトソートの並べ替え条件)
            //v3_1-43 変更開始
            //snapShot = GenSttnListSystemDefaultSorter.sortSystemdefault(snapShot);
            snapShot = GenSttnListSystemDefaultSorter.sortSystemBkupAlarm(snapShot);
            if (MHH.isDebug()) {
                MHH.debug("システムデフォルトソートの条件の場合");
            }
            //v3_1-43 変更終了
        } else {

            // 並べ替え条件がこの画面に適応されている場合
            Collections.sort(snapShot, new GenSttnListComparator(priorityCode, priorityOrder));
        }

        // 行グループリストのセルの表示・非表示を設定
        BkupAlarmGenSttnListCellOnOff.setCellOnOff(snapShot);

        // バッファテーブルに行グループを全て追加
        bufferTable.addTableRowGroups(snapShot);

        try {

            // AWTイベントディスパッチスレッドで非同期的に実行
            SwingUtilities.invokeAndWait(new Runnable() {
                public void run() {
                    visibleTable.setVisible(false);
                    bufferTable.setVisible(true);
                    // IV-V1-2-1 削除行
                    //bufferTable.getVertSB().setValue(visibleTable.getVertSB().getValue());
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
        // ボタンを活性化または非活性化
        doEnabledButton();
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

                // 初期ロード情報表示通知
                evtInitializeLoadDisp();
                break;
            // イベントIDが非同期警報受信通知の場合
            case MonitoringEvent.ASYNC_ALARM:

                // 非同期警報受信通知
                evtHidokiAlarm(event.getEventParameters());
                break;
            // イベントIDが状態変化受信通知の場合
            case MonitoringEvent.STATE_CHANGE_ALARM:

                // 状態変化受信通知
                evtChangeState(event.getEventParameters());
                break;
            // イベントIDがマスク設定通知の場合
            case MonitoringEvent.MASK_ON:

                // マスク設定通知
                evtMaskOn(event.getEventParameters());
                break;
            // イベントIDがマスク解除通知の場合
            case MonitoringEvent.MASK_OFF:

                // マスク解除通知
                evtMaskOff(event.getEventParameters());
                break;
            // イベントIDが特定作業中フラグ更新通知の場合
            case MonitoringEvent.TOKUTEI_FLG_UPDATE:

                // 特定作業中フラグ更新通知
                evtUpdTokutei((TokuteiFlgEventParameters) event.getEventParameters());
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
    }
    /**
     * <p>[概 要] フィルタボタンを活性化または非活性化にします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public void doEnabledFilterButton() {

        // 監視画面管理にB系警報発生状況一覧（フィルタ）画面が登録されている場合
        if (MonitoringScreenManager.getInstance().isValid(BkupAlarmGenSttnListFilterCL.FUNCTION_ID)) {

            // フィルタボタンを非活性化
            getButtonFilter().setEnabled(false);
        } else {

            // フィルタボタンを活性化
            getButtonFilter().setEnabled(true);
        }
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
        priorityCode[3] = LIST_ITEM_VALUE[0][1];

        priorityOrder[0] = sortCondInputCP.isFirstOrderAscending();
        priorityOrder[1] = sortCondInputCP.isSecondOrderAscending();
        priorityOrder[2] = sortCondInputCP.isThirdOrderAscending();
        priorityOrder[3] = true;

        // 画面終了フラグを未終了に設定
        setFrameEndFlag(false);

        // B系警報発生状況一覧テーブルの更新を非同期で行う為のスレッドを生成
        BkupAlarmGenSttnListTableUpdThread thread = new BkupAlarmGenSttnListTableUpdThread(this,
                                                                                 priorityCode,
                                                                                 priorityOrder,
                                                                                 false);
        // B系警報発生状況一覧テーブルの更新を非同期で行う為のスレッドを開始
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
     * <p>[概 要] 初期ロード情報表示イベントが発生した場合に呼ばれます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void evtInitializeLoadDisp() {

        // 画面終了フラグを終了に設定
        setFrameEndFlag(true);

        // B系警報発生状況一覧テーブルの更新を非同期で行う為のスレッドを生成
        BkupAlarmGenSttnListTableUpdThread thread = new BkupAlarmGenSttnListTableUpdThread(this,
                                                                                 priorityCode,
                                                                                 priorityOrder,
                                                                                 true);
        thread.start();
    }

    /**
     * <p>[概 要] 非同期警報受信イベントが発生した場合に呼ばれます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] ダブルバッファリングしなかった場合の処理です。</p>
     * @param readHelper 警報キャッシュを参照する際に使用するヘルパーオブジェクト
     * @throws AlarmCacheException 警報キャッシュの I/O に失敗した場合
     */
    private void evtHidokiAlarm(Object readHelper) throws AlarmCacheException {

        if (MHH.isDebug()) {
            MHH.debug("非同期警報受信イベント処理開始");
        }

        // B系警報発生状況一覧機能で使用する警報情報リスト
        List alarmInfoList = null;
        // 表示されているテーブルを取得
        BaseTable visibleTable = getVisibleTable();
        // B系警報発生状況一覧機能で使用する警報キャッシュの参照処理のオブジェクトを生成
        BkupAlarmGenSttnListCacheReader reader = new BkupAlarmGenSttnListCacheReader();
        // 警報キャッシュマネージャを取得
        AlarmCacheManager manager = AlarmCacheManager.getInstance();
        // 警報キャッシュの参照処理を実行
        alarmInfoList = (List) manager.readCache(reader, readHelper);
        // 表示されているテーブルより行グループリストを取得
        List rowGroupList = visibleTable.getSnapShotGroupRowList();
        // B系警報発生状況一覧機能で使用する警報情報
        BkupAlarmGenSttnListAlarmInfo alarmInfo;

        // 並べ替え条件が変更されていない場合
        if (priorityCode[0] == LIST_ITEM_VALUE[0][1]
            && priorityCode[1] == LIST_ITEM_VALUE[0][1]
            && priorityCode[2] == LIST_ITEM_VALUE[0][1]) {

            int alarmInfoListCount = alarmInfoList.size();
            for (int i = 0; i < alarmInfoListCount; i++) {

                // 警報情報リストより警報情報を取得
                alarmInfo = (BkupAlarmGenSttnListAlarmInfo) alarmInfoList.get(i);

                // 発生・復旧識別が「発生」及び発生中画面表示フラグが「表示」の場合
                if (alarmInfo.getGenRestDisting() == GenRestDistingConstants.GENERATING
                    && alarmInfo.getUdgenScrDispFlg() == UdgenScrDispFlgConstants.DISP_YES) {

                    // 警報ID一致フラグ
                    boolean genIdChkFlg = false;

                    int rowGroupListCount = rowGroupList.size();
                    for (int j = 0; j < rowGroupListCount; j++) {

                        // 行グループリストより行グループを取得
                        BkupAlarmGenSttnListRowGroup rowGroup = (BkupAlarmGenSttnListRowGroup) rowGroupList.get(j);

                        // 発生警報IDが一致した場合
                        if (alarmInfo.getGenId() == rowGroup.getAlarmInfo().getGenId()) {

                            genIdChkFlg = true;
                            break;
                        }
                    }

                    // 警報ID一致フラグが一致しなかった場合
                    if (!genIdChkFlg) {

                        // 警報情報より行グループを生成
                        BkupAlarmGenSttnListRowGroup rowGroup = new BkupAlarmGenSttnListRowGroup(this, alarmInfo);
                        // 追加する行グループの位置を取得
                        //v3_1-43 変更開始
                        //int rowIndex = GenSttnListSystemDefaultSorter.getIndex(rowGroupList, alarmInfo) + 1;
                        int rowIndex = GenSttnListSystemDefaultSorter.
                            getIndexBkupSyssortNoDbBuf(rowGroupList, alarmInfo) + 1;
                        //v3_1-43 変更終了

                        // 行グループリストの指定位置に行グループを追加
                        rowGroupList.add(rowIndex, rowGroup);
                        // 行グループリストの指定位置に行を追加した場合の表示・非表示を設定
                        BkupAlarmGenSttnListCellOnOff.setInsertRowGroupCellOnOff(rowGroupList, rowIndex);
                        // 表示されているテーブルの指定位置に行グループを挿入
                        visibleTable.insertTableRowGroup(rowGroup, rowIndex);
                    }
                // 発生・復旧識別が「発生・復旧」の場合
                //v3_1-43 変更行
                } else if (alarmInfo.getGenRestDisting() == GenRestDistingConstants.GEN_AND_REST) {

                    //v3_1-43 追加開始
                    //並べ替え処理へ渡すリスト
                    List sortRowGroupList = new ArrayList();

                    //同一ではないビルグループを格納しておくリスト
                    List otherBillRowGroupList = new ArrayList();

                    //削除範囲のカウンタ
                    int rangeCount = 0;
                    //削除開始位置
                    int removeStartPosition = 0;
                    //画面に表示されているＢ系警報の件数カウンタ
                    int bkupCount = 0;
                    //v3_1-43 追加終了

                    int rowGroupListCount = rowGroupList.size();
                    for (int j = 0; j < rowGroupListCount; j++) {

                        // 行グループリストより行グループを取得
                        BkupAlarmGenSttnListRowGroup rowGroup = (BkupAlarmGenSttnListRowGroup) rowGroupList.get(j);

                        // 発生警報IDが一致した場合
                        //v3_1-43 削除行
                        //if (alarmInfo.getGenId() == rowGroup.getAlarmInfo().getGenId()) {

                            // 行グループリストより行グループを削除
                            //IBaseTableRowGroup removeTarget = (IBaseTableRowGroup) rowGroupList.remove(j);
                            // 行グループリストの指定位置の行を削除した場合の表示・非表示を設定
                            //BkupAlarmGenSttnListCellOnOff.setDeleteRowGroupCellOnOff(rowGroupList, j);
                            // 表示されているテーブルより行グループを削除
                            //visibleTable.removeTableRowGroup(removeTarget);
                        //v3_1-43 削除終了
                        //v3_1-43 変更開始
                        //Ｍ系異常中フラグが一致、ビルＩＤも一致する場合
                        if ((alarmInfo.getNewestMTroublecFlg()
                            == rowGroup.getAlarmInfo().getNewestMTroublecFlg())
                            && alarmInfo.getBillId().equals(rowGroup.getAlarmInfo().getBillId())) {

                            //発生ＩＤが一致するものは除外する
                            if (alarmInfo.getGenId() != rowGroup.getAlarmInfo().getGenId()) {
                                //ソート用のリストへ追加
                                sortRowGroupList.add(rowGroup);
                            }

                            //初めてビルID、ビルIDが一致した場合
                            if (rangeCount == 0) {

                                //カウンタjを削除開始位置とする
                                removeStartPosition = j;
                            }

                            //削除範囲のカウンタをカウントアップする
                            rangeCount++;

                        //Ｍ系異常中フラグ、ビルＩＤが一致しない場合
                        } else if ((alarmInfo.getNewestMTroublecFlg()
                                == rowGroup.getAlarmInfo().getNewestMTroublecFlg())
                                && !alarmInfo.getBillId().equals(rowGroup.getAlarmInfo().getBillId())) {

                            //同一ではないビルグループを格納しておくリストへ行グループを追加
                            otherBillRowGroupList.add(rowGroup);
                        }
                        //画面の行グループがＢ系監視中の場合
                        if (rowGroup.getAlarmInfo().getNewestMTroublecFlg()
                                    == MainDuringTrblFlagConstants.BKUP_MONITORING) {

                            //画面に表示されているＢ系警報の件数カウンタをカウントアップする
                            bkupCount++;

                        }
                        //v3_1-43 変更終了
                        // 以降の処理は不要
                        //v3_1-43 削除開始
                        //break;
                        //}
                        //v3_1-43 削除終了
                    }

                    //v3_1-43 追加開始
                    removeRangeRowGroup(rowGroupList, visibleTable, rangeCount, removeStartPosition);

                    //挿入位置のインデックスを決定します
                    int insertIndex = GenSttnListSystemDefaultSorter.
                        getInsertIndex(otherBillRowGroupList, sortRowGroupList);

                    //警報情報のＭ系異常中フラグが０の場合
                    if (alarmInfo.getNewestMTroublecFlg() == MainDuringTrblFlagConstants.NORMAL) {
                        //画面のＢ系警報件数を足します
                        insertIndex = insertIndex + bkupCount;
                    }
                    //ビルのグループを挿入する位置を決定し、そこへ行を挿入します
                    insertSortRowGroup(sortRowGroupList, rowGroupList, visibleTable, insertIndex);

                }
            }
        // 並べ替え条件が変更されている場合
        } else {

            // ソート用比較オブジェクトを設定
            visibleTable.setComparator(new GenSttnListComparator(priorityCode, priorityOrder));

            int alarmInfoListCount = alarmInfoList.size();
            for (int i = 0; i < alarmInfoListCount; i++) {

                // 警報情報リストより警報情報を取得
                alarmInfo = (BkupAlarmGenSttnListAlarmInfo) alarmInfoList.get(i);

                // 発生・復旧識別が「発生」及び発生中画面表示フラグが「表示」の場合
                if (alarmInfo.getGenRestDisting() == GenRestDistingConstants.GENERATING
                    && alarmInfo.getUdgenScrDispFlg() == UdgenScrDispFlgConstants.DISP_YES) {

                    // 警報ID一致フラグ
                    boolean genIdChkFlg = false;

                    int rowGroupListCount = rowGroupList.size();
                    for (int j = 0; j < rowGroupListCount; j++) {

                        // 行グループリストより行グループを取得
                        BkupAlarmGenSttnListRowGroup rowGroup = (BkupAlarmGenSttnListRowGroup) rowGroupList.get(j);

                        // 発生警報IDが一致する場合
                        if (alarmInfo.getGenId() == rowGroup.getAlarmInfo().getGenId()) {

                            genIdChkFlg = true;
                            break;
                        }
                    }

                    // 警報ID一致フラグが一致しなかった場合
                    if (!genIdChkFlg) {

                        // 警報情報より行グループを生成
                        BkupAlarmGenSttnListRowGroup rowGroup = new BkupAlarmGenSttnListRowGroup(this, alarmInfo);

                        // 追加する行グループの位置を取得
                        int rowIndex = visibleTable.getComparedTableRowIndex(rowGroup);
                        // 行グループリストの指定位置に行グループを追加
                        rowGroupList.add(rowIndex, rowGroup);
                        // 行グループリストの指定位置に行を追加した場合の表示・非表示を設定
                        BkupAlarmGenSttnListCellOnOff.setInsertRowGroupCellOnOff(rowGroupList, rowIndex);
                        // 表示されているテーブルの指定位置に行グループを挿入
                        visibleTable.insertTableRowGroup(rowGroup, rowIndex);
                    }
                // 発生・復旧識別が「発生・復旧」の場合
                } else if (alarmInfo.getGenRestDisting() == GenRestDistingConstants.GEN_AND_REST) {

                    for (int j = 0; j < rowGroupList.size(); j++) {

                        // 行グループリストより行グループを取得
                        BkupAlarmGenSttnListRowGroup rowGroup = (BkupAlarmGenSttnListRowGroup) rowGroupList.get(j);

                        // 発生警報IDが一致した場合
                        if (alarmInfo.getGenId() == rowGroup.getAlarmInfo().getGenId()) {

                            // 行グループリストより行グループを削除
                            IBaseTableRowGroup removeTarget = (IBaseTableRowGroup) rowGroupList.remove(j);
                            // 行グループリストの指定位置の行を削除した場合の表示・非表示を設定
                            BkupAlarmGenSttnListCellOnOff.setDeleteRowGroupCellOnOff(rowGroupList, j);
                            // 表示されているテーブルより行グループを削除
                            visibleTable.removeTableRowGroup(removeTarget);
                            // 以降の処理は不要
                            break;
                        }
                    }
                }
            }
        }

        // 警報確認無しのステータスで電文受信した場合、警報キャッシュ側の情報は削除される
        // 同様に、画面上の警報も削除を行う
        // 警報ＩＤ重複チェックを行うためのHashSetを取得
        HashSet genIdCheckSet = this.getGenIdCheckSet((List) manager.readCache(reader, null));
        for (int i = rowGroupList.size() - 1; i >= 0; i--) {

            // 行グループ削除判定フラグがtrueの場合
            if (this.judgeDeleteRowGroup(genIdCheckSet,
                    (BkupAlarmGenSttnListRowGroup) rowGroupList.get(i), readHelper)) {

                // 行グループリストより行グループを削除
                IBaseTableRowGroup removeTarget = (IBaseTableRowGroup) rowGroupList.remove(i);
                // 行グループリストの指定位置の行を削除した場合の表示・非表示を設定
                BkupAlarmGenSttnListCellOnOff.setDeleteRowGroupCellOnOff(rowGroupList, i);
                // 表示されているテーブルより行グループを削除
                visibleTable.removeTableRowGroup(removeTarget);
            }
        }

        // 表示されているテーブルより行グループリストを取得
        rowGroupList = visibleTable.getSnapShotGroupRowList();
        // 同じビルの警報情報をすべて更新
        setTableBillInfo(rowGroupList, readHelper);
    }

    /**
     * <p>[概 要] 非同期警報受信イベントが発生した場合に呼ばれます。</p>
     * <p>[詳 細] テーブルの描画に関する処理をダブルバッファリングで実装します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param readHelper 警報キャッシュを参照する際に使用するヘルパーオブジェクト
     * @param rowGroupList 行グループリスト
     * @throws AlarmCacheException 警報キャッシュの I/O に失敗した場合
     */
    private void evtHidokiAlarm(Object readHelper, List rowGroupList) throws AlarmCacheException {

        if (MHH.isDebug()) {
            MHH.debug("非同期警報受信イベント処理開始");
        }
        // B系警報発生状況一覧機能で使用する警報情報リスト
        List alarmInfoList = null;
        // B系警報発生状況一覧機能で使用する警報キャッシュの参照処理のオブジェクトを生成
        BkupAlarmGenSttnListCacheReader reader = new BkupAlarmGenSttnListCacheReader();
        // 警報キャッシュマネージャを取得
        AlarmCacheManager manager = AlarmCacheManager.getInstance();
        // 警報キャッシュの参照処理を実行
        alarmInfoList = (List) manager.readCache(reader, readHelper);
        // B系警報発生状況一覧機能で使用する警報情報
        BkupAlarmGenSttnListAlarmInfo alarmInfo;

        int alarmInfoListCount = alarmInfoList.size();
        for (int i = 0; i < alarmInfoListCount; i++) {

            // 警報情報リストより警報情報を取得
            alarmInfo = (BkupAlarmGenSttnListAlarmInfo) alarmInfoList.get(i);

            // 発生・復旧識別が「発生」及び発生中画面表示フラグが「表示」の場合
            if (alarmInfo.getGenRestDisting() == GenRestDistingConstants.GENERATING
                && alarmInfo.getUdgenScrDispFlg() == UdgenScrDispFlgConstants.DISP_YES) {

                // 警報ID一致フラグ
                boolean genIdChkFlg = false;

                int rowGroupListCount = rowGroupList.size();
                for (int j = 0; j < rowGroupListCount; j++) {

                    // 行グループリストより行グループを取得
                    BkupAlarmGenSttnListRowGroup rowGroup = (BkupAlarmGenSttnListRowGroup) rowGroupList.get(j);

                    // 発生警報IDが一致した場合
                    if (alarmInfo.getGenId() == rowGroup.getAlarmInfo().getGenId()) {

                        // 行グループリストの指定位置の行グループを更新
                        rowGroupList.set(j, new BkupAlarmGenSttnListRowGroup(this, alarmInfo));
                        genIdChkFlg = true;
                        break;
                    }
                }

                // 警報ID一致フラグが一致しなかった場合
                if (!genIdChkFlg) {

                    // 行グループリストに行グループを追加
                    rowGroupList.add(new BkupAlarmGenSttnListRowGroup(this, alarmInfo));
                }
            // 発生・復旧識別が「発生・復旧」の場合
            } else if (alarmInfo.getGenRestDisting() == GenRestDistingConstants.GEN_AND_REST) {

                int rowGroupListCount = rowGroupList.size();
                for (int j = 0; j < rowGroupListCount; j++) {

                    // 行グループリストより行グループを取得
                    BkupAlarmGenSttnListRowGroup rowGroup = (BkupAlarmGenSttnListRowGroup) rowGroupList.get(j);

                    // 発生警報IDが一致した場合
                    if (alarmInfo.getGenId() == rowGroup.getAlarmInfo().getGenId()) {

                        // 行グループリストより行グループを削除
                        rowGroupList.remove(j);
                        break;
                    }
                }
            }
        }

        // 警報確認無しのステータスで電文受信した場合、警報キャッシュ側の情報は削除される
        // 同様に、画面上の警報も削除を行う
        // 警報ＩＤ重複チェックを行うためのHashSetを取得
        HashSet genIdCheckSet = this.getGenIdCheckSet((List) manager.readCache(reader, null));
        for (int i = rowGroupList.size() - 1; i >= 0; i--) {

            // 行グループ削除判定フラグがtrueの場合
            if (this.judgeDeleteRowGroup(genIdCheckSet,
                    (BkupAlarmGenSttnListRowGroup) rowGroupList.get(i), readHelper)) {

                // 行グループリストより行グループを削除
                rowGroupList.remove(i);
            }
        }

        // 同じビルの警報情報をすべて更新
        setTableBillInfo(rowGroupList, readHelper);
    }

    /**
     * <p>[概 要] 状態変化受信イベントが発生した場合に呼ばれます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] ダブルバッファリングしなかった場合の処理です。</p>
     * @param readHelper 警報キャッシュを参照する際に使用するヘルパーオブジェクト
     * @throws AlarmCacheException 警報キャッシュの I/O に失敗した場合
     */
    private void evtChangeState(Object readHelper) throws AlarmCacheException {

        if (MHH.isDebug()) {
            MHH.debug("状態変化受信イベント処理開始");
        }
        // B系警報発生状況一覧機能で使用する警報情報リスト
        List alarmInfoList = null;
        // 表示されているテーブルを取得
        BaseTable visibleTable = getVisibleTable();
        // B系警報発生状況一覧機能で使用する警報キャッシュの参照処理のオブジェクトを生成
        BkupAlarmGenSttnListCacheReader reader = new BkupAlarmGenSttnListCacheReader();
        // 警報キャッシュマネージャを取得
        AlarmCacheManager manager = AlarmCacheManager.getInstance();
        // 状態変化受信警報キャッシュの参照処理を実行
        alarmInfoList = (List) manager.readCache(reader, readHelper);
        // 表示されているテーブルより行グループリストを取得
        List rowGroupList = visibleTable.getSnapShotGroupRowList();
        // B系警報発生状況一覧機能で使用する警報情報
        BkupAlarmGenSttnListAlarmInfo alarmInfo;

        // ソート用比較オブジェクトを設定
        visibleTable.setComparator(new GenSttnListComparator(priorityCode, priorityOrder));

        int alarmInfoListCount = alarmInfoList.size();
        for (int i = 0; i < alarmInfoListCount; i++) {

            // 警報情報リストより警報情報を取得
            alarmInfo = (BkupAlarmGenSttnListAlarmInfo) alarmInfoList.get(i);

            int rowGroupListCount = rowGroupList.size();
            int j = 0;
            //v3_1-43 追加開始
            //発生かつ、並び替え条件が変更されていないフラグ
            boolean isGenAndPriorityCdNotChg = false;
            //v3_1-43 追加終了

            do {

                if (j ==  rowGroupListCount) {

                    // 発生・復旧識別が「発生」及び発生中画面表示フラグが「表示」の場合
                    if (alarmInfo.getGenRestDisting() == GenRestDistingConstants.GENERATING
                        && alarmInfo.getUdgenScrDispFlg() == UdgenScrDispFlgConstants.DISP_YES) {

                        // 警報情報より行グループを生成
                        BkupAlarmGenSttnListRowGroup rowGroup = new BkupAlarmGenSttnListRowGroup(this, alarmInfo);

                        // 並べ替え条件が変更されていない場合
                        if (priorityCode[0] == BkupAlarmGenSttnListCL.LIST_ITEM_VALUE[0][1]
                            && priorityCode[1] == BkupAlarmGenSttnListCL.LIST_ITEM_VALUE[0][1]
                            && priorityCode[2] == BkupAlarmGenSttnListCL.LIST_ITEM_VALUE[0][1]
                            && priorityCode[3] == BkupAlarmGenSttnListCL.LIST_ITEM_VALUE[0][1]) {

                            // 追加する行グループの位置を取得

                            //v3_1-43 変更開始
                            //int rowIndex = GenSttnListSystemDefaultSorter.getIndex(rowGroupList, alarmInfo) + 1;
                            int rowIndex = GenSttnListSystemDefaultSorter.
                                 getIndexBkupSyssortNoDbBuf(rowGroupList, alarmInfo) + 1;
                            //v3_1-43 変更終了

                            // 行グループリストの指定位置に行グループを追加
                            rowGroupList.add(rowIndex, rowGroup);
                            // 行グループリストの指定位置に行を追加した場合の表示・非表示を設定
                            BkupAlarmGenSttnListCellOnOff.setInsertRowGroupCellOnOff(rowGroupList, rowIndex);
                            // 表示されているテーブルの指定位置に行グループを挿入
                            visibleTable.insertTableRowGroup(rowGroup, rowIndex);

                        } else {

                            // 追加する行グループの位置を取得
                            int rowIndex = visibleTable.getComparedTableRowIndex(rowGroup);
                            // 行グループリストの指定位置に行グループを追加
                            rowGroupList.add(rowIndex, rowGroup);
                            // 行グループリストの指定位置に行を追加した場合の表示・非表示を設定
                            BkupAlarmGenSttnListCellOnOff.setInsertRowGroupCellOnOff(rowGroupList, rowIndex);
                            // 表示されているテーブルの指定位置に行グループを挿入
                            visibleTable.insertTableRowGroup(rowGroup, rowIndex);
                        }
                    }

                    break;
                }

                // 行グループリストより行グループを取得
                BkupAlarmGenSttnListRowGroup rowGroup = (BkupAlarmGenSttnListRowGroup) rowGroupList.get(j);

                // 発生警報IDが一致した場合
                if (alarmInfo.getGenId() == rowGroup.getAlarmInfo().getGenId()) {

                    // 発生・復旧識別が「発生」及び発生中画面表示フラグが「表示」の場合
                    if (alarmInfo.getGenRestDisting() == GenRestDistingConstants.GENERATING
                        && alarmInfo.getUdgenScrDispFlg() == UdgenScrDispFlgConstants.DISP_YES) {

                        //v3_1-43 追加開始
                        // 並べ替え条件が変更されていない場合
                        if (priorityCode[0].equals(LIST_ITEM_VALUE[0][1])
                            && priorityCode[1].equals(LIST_ITEM_VALUE[0][1])
                            && priorityCode[2].equals(LIST_ITEM_VALUE[0][1])) {
                            //v3_1-43 追加終了

                            //v3_1-43 変更開始
                            // 行グループより1行目の行を取得
                            //FirstTableRow firstRow =
                            //    (FirstTableRow) rowGroup.getTableRow(GenSttnRowGroupConstants.FIRST_TABLE_ROW);

                            // マスク設定(多発)を設定
                            //firstRow.setMaskMany(alarmInfo.getTableNewestManyMaskFlg());

                            // 行グループ内の警報情報の最新多発警報マスク中フラグを設定
                            //rowGroup.getAlarmInfo().setNewestManyMaskFlg(alarmInfo.getNewestManyMaskFlg());

                            // 行グループリストの指定位置の行グループを更新
                            //rowGroupList.set(j, rowGroup);
                            isGenAndPriorityCdNotChg = true;
                            //v3_1-43 変更終了
                        } else {
                            // ソート用比較オブジェクトを設定
                            visibleTable.setComparator(new GenSttnListComparator(priorityCode, priorityOrder));

                            // 行グループより1行目の行を取得
                            FirstTableRow firstRow =
                                (FirstTableRow) rowGroup.getTableRow(GenSttnRowGroupConstants.FIRST_TABLE_ROW);

                            // 行グループより2行目の行を取得
                            SecondTableRow secondRow =
                                (SecondTableRow) rowGroup.getTableRow(GenSttnRowGroupConstants.SECOND_TABLE_ROW);

                            // 行グループより3行目の行を取得
                            ThirdTableRow thirdRow =
                                (ThirdTableRow) rowGroup.getTableRow(GenSttnRowGroupConstants.THIRD_TABLE_ROW);

                            // マスク設定(多発)を設定
                            firstRow.setMaskMany(alarmInfo.getTableNewestManyMaskFlg());

                            // 行グループ内の警報情報の最新多発警報マスク中フラグを設定
                            rowGroup.getAlarmInfo().setNewestManyMaskFlg(alarmInfo.getNewestManyMaskFlg());

                            //警報情報のＭ系異常中フラグを設定
                            rowGroup.getAlarmInfo().setNewestMTroublecFlg(alarmInfo.getNewestMTroublecFlg());

                            //Ｍ系異常中フラグ：２の場合
                            if (rowGroup.getAlarmInfo().getNewestMTroublecFlg()
                                    == MainDuringTrblFlagConstants.BKUP_MONITORING) {

                                //多発設定時の背景色を設定
                                for (int colCnt = 0; colCnt < CELL_MAX_COL; colCnt++) {

                                    //警報種別・発生日時、警報内容項目以外のセルに背景色を設定
                                    if (colCnt != CELL_ALARM) {
                                        setCellColorStyleBkupMonitoring(firstRow.getCellStyleAt(colCnt));
                                        setCellColorStyleBkupMonitoring(secondRow.getCellStyleAt(colCnt));
                                        setCellColorStyleBkupMonitoring(thirdRow.getCellStyleAt(colCnt));
                                    }
                                }
                                //Ｍ系異常中フラグ：２以外の場合
                            } else {
                                //Ｍ系異常中フラグ：０の背景色を設定
                                for (int colCnt = 0; colCnt < CELL_MAX_COL; colCnt++) {

                                    //警報種別・発生日時、警報内容項目以外のセルに背景色を設定
                                    if (colCnt != CELL_ALARM) {
                                        setCellColorbyCellStyleNotM(firstRow.getCellStyleAt(colCnt));
                                        setCellColorbyCellStyleNotM(secondRow.getCellStyleAt(colCnt));
                                        setCellColorbyCellStyleNotM(thirdRow.getCellStyleAt(colCnt));
                                    }
                                }
                            }

                            // 行グループリストの指定位置の行グループを更新
                            rowGroupList.set(j, rowGroup);

                            // 行グループリストの指定位置に行を追加した場合の表示・非表示を設定
                            BkupAlarmGenSttnListCellOnOff.setInsertRowGroupCellOnOff(rowGroupList, i);
                        }
                        //v3_1-43 追加終了

                    } else if (alarmInfo.getGenRestDisting() == GenRestDistingConstants.GEN_AND_REST) {

                        // 行グループリストより行グループを削除
                        IBaseTableRowGroup removeTarget = (IBaseTableRowGroup) rowGroupList.remove(j);
                        // 行グループリストの指定位置の行を削除した場合の表示・非表示を設定
                        BkupAlarmGenSttnListCellOnOff.setDeleteRowGroupCellOnOff(rowGroupList, j);
                        // テーブルより行グループを削除
                        visibleTable.removeTableRowGroup(removeTarget);
                    }
                    break;
                }

                j++;
            } while (j < rowGroupListCount + 1);

            //v3_1-43 追加開始
            if (isGenAndPriorityCdNotChg) {

                //更新処理実施フラグ
                boolean isUpdate = false;

                //警報情報から行グループを生成
                BkupAlarmGenSttnListRowGroup newRowGroup = new BkupAlarmGenSttnListRowGroup(this, alarmInfo);

                //Ｍ系異常中フラグの状態変化が２⇒２、もしくは０⇒０の場合の処理
                for (j = 0; j < rowGroupList.size(); j++) {

                    //画面の行グループを一件取得
                    BkupAlarmGenSttnListRowGroup rowGroup = (BkupAlarmGenSttnListRowGroup) rowGroupList.get(j);

                    //Ｍ系異常中フラグと発生警報IDが一致する場合
                    if (alarmInfo.getNewestMTroublecFlg() == rowGroup.getAlarmInfo().getNewestMTroublecFlg()
                         && alarmInfo.getGenId() == rowGroup.getAlarmInfo().getGenId()) {

                        //画面の行グループを更新
                        rowGroupList.set(j, newRowGroup);

                        // 行グループリストの指定位置に行を追加した場合の表示・非表示を設定
                        BkupAlarmGenSttnListCellOnOff.setInsertRowGroupCellOnOff(rowGroupList, j);

                        // 表示されているテーブルより行グループを削除
                        visibleTable.removeTableRowGroup(j);
                        // 表示されているテーブルの指定位置に行グループを挿入
                        visibleTable.insertTableRowGroup(newRowGroup, j);

                        //更新処理を行ったのでTrueにする
                        isUpdate = true;
                        break;
                    }
                }

                //更新処理を行っていたらコンティニューし、そうでなければ通常の状態変化処理を実施
                if (isUpdate) {
                    continue;
                }
                //並べ替え処理へ渡すリスト
                List sortRowGroupList = new ArrayList();

                //同一ではないビルグループを格納しておくリスト
                List otherBillRowGroupList = new ArrayList();

                //削除範囲のカウンタ
                int rangeCount = 0;

                //削除開始位置
                int removeStartPosition = 0;

                //画面に表示されているＢ系警報の件数カウンタ
                int bkupCount = 0;

                //Ｍ系異常中フラグ：０かつ、同一ビルの行グループをソート用リストへ追加する。
                for (j = 0; j < rowGroupListCount; j++) {

                    BkupAlarmGenSttnListRowGroup rowGroup = (BkupAlarmGenSttnListRowGroup) rowGroupList.get(j);

                    //Ｍ系異常中フラグが０、ビルＩＤも一致する場合
                    if ((rowGroup.getAlarmInfo().getNewestMTroublecFlg()
                        == MainDuringTrblFlagConstants.NORMAL)
                        && alarmInfo.getBillId().equals(rowGroup.getAlarmInfo().getBillId())) {

                        if (alarmInfo.getGenId() != rowGroup.getAlarmInfo().getGenId()) {

                            //ソート用のリストへ追加
                            sortRowGroupList.add(rowGroup);
                        }
                        //初めてビルID、ビルIDが一致した場合
                        if (rangeCount == 0) {

                            //カウンタjを削除開始位置とする
                            removeStartPosition = j;
                        }

                        //削除範囲のカウンタをカウントアップする
                        rangeCount++;

                    //Ｍ系異常中フラグが０、ビルＩＤが一致しない場合
                    } else if ((rowGroup.getAlarmInfo().getNewestMTroublecFlg()
                            == MainDuringTrblFlagConstants.NORMAL)
                            && !alarmInfo.getBillId().equals(rowGroup.getAlarmInfo().getBillId())) {

                        //同一ではないビルグループを格納しておくリストへ追加
                        otherBillRowGroupList.add(rowGroup);

                    }
                    //画面の行グループがＢ系監視中の場合
                    if (rowGroup.getAlarmInfo().getNewestMTroublecFlg()
                                == MainDuringTrblFlagConstants.BKUP_MONITORING) {

                        //画面に表示されているＢ系警報の件数カウンタをカウントアップする
                        bkupCount++;
                    }
                }

                //指定した範囲の行グループを削除
                removeRangeRowGroup(rowGroupList, visibleTable, rangeCount, removeStartPosition);

                //警報情報のＭ系異常中フラグ：０の場合
                if (alarmInfo.getNewestMTroublecFlg() == MainDuringTrblFlagConstants.NORMAL) {

                    //ソートの前に警報情報を追加する
                    sortRowGroupList.add(newRowGroup);
                }
                //並べ替え処理へ渡すリストが1件より多い場合
                if (sortRowGroupList.size() > 1) {

                    //システムデフォルトソートで並び替える。
                    sortRowGroupList = GenSttnListSystemDefaultSorter.sortSystemdefault(sortRowGroupList);
                }

                //挿入位置のインデックスを決定します
                int insertIndex =
                    GenSttnListSystemDefaultSorter.getInsertIndex(otherBillRowGroupList, sortRowGroupList);

                //ソートしたビルグループを挿入します
                insertSortRowGroup(sortRowGroupList, rowGroupList, visibleTable, insertIndex + bkupCount);

                //続けて、Ｍ系異常中フラグ：２の行グループの処理。
                //並べ替え処理へ渡すリスト
                sortRowGroupList = new ArrayList();

                //同一ではないビルグループを格納しておくリスト
                otherBillRowGroupList = new ArrayList();

                //削除範囲のカウンタ
                rangeCount = 0;

                //挿入インデックス
                removeStartPosition = 0;

                //Ｍ系異常中フラグ：０かつ、同一ビルの行グループをソート用リストへ追加する。
                for (j = 0; j < bkupCount; j++) {

                    BkupAlarmGenSttnListRowGroup rowGroup = (BkupAlarmGenSttnListRowGroup) rowGroupList.get(j);

                    //Ｍ系異常中フラグが０、ビルＩＤも一致する場合
                    if ((rowGroup.getAlarmInfo().getNewestMTroublecFlg()
                        == MainDuringTrblFlagConstants.BKUP_MONITORING)
                        && alarmInfo.getBillId().equals(rowGroup.getAlarmInfo().getBillId())) {

                        if (alarmInfo.getGenId() != rowGroup.getAlarmInfo().getGenId()) {

                            //ソート用のリストへ追加
                            sortRowGroupList.add(rowGroup);
                        }

                        //初めてビルID、ビルIDが一致した場合
                        if (rangeCount == 0) {

                            //カウンタjを削除開始位置とする
                            removeStartPosition = j;
                        }

                        //削除範囲のカウンタをカウントアップする
                        rangeCount++;

                    //Ｍ系異常中フラグ、ビルＩＤが一致しない場合
                    } else if ((rowGroup.getAlarmInfo().getNewestMTroublecFlg()
                            == MainDuringTrblFlagConstants.BKUP_MONITORING)
                            && !alarmInfo.getBillId().equals(rowGroup.getAlarmInfo().getBillId())) {

                        //同一ではないビルグループを格納しておくリストへ追加
                        otherBillRowGroupList.add(rowGroup);

                    }
                 }
                //指定した範囲の行グループを削除
                removeRangeRowGroup(rowGroupList, visibleTable, rangeCount, removeStartPosition);

                //警報情報のＭ系異常中フラグ：２の場合
                if (alarmInfo.getNewestMTroublecFlg() == MainDuringTrblFlagConstants.BKUP_MONITORING) {

                    //ソートの前に警報情報を追加する
                    sortRowGroupList.add(newRowGroup);
                }
                //並べ替え処理へ渡すリストが1件より多い場合
                if (sortRowGroupList.size() > 1) {

                    //システムデフォルトソートで並び替える。
                    sortRowGroupList = GenSttnListSystemDefaultSorter.sortSystemdefault(sortRowGroupList);
                }

                //ソートしたビルの挿入位置を決め、そこへ挿入します
                insertSortRowGroup(sortRowGroupList, rowGroupList,
                    visibleTable, GenSttnListSystemDefaultSorter.
                    getInsertIndex(otherBillRowGroupList, sortRowGroupList));
            }
        }
        //v3_1-43 追加終了

        // 警報確認無しのステータスで電文受信した場合、警報キャッシュ側の情報は削除される
        // 同様に、画面上の警報も削除を行う
        // 警報ＩＤ重複チェックを行うためのHashSetを取得
        HashSet genIdCheckSet = this.getGenIdCheckSet((List) manager.readCache(reader, null));
        for (int i = rowGroupList.size() - 1; i >= 0; i--) {

            // 行グループ削除判定フラグがtrueの場合
            if (this.judgeDeleteRowGroup(genIdCheckSet,
                    (BkupAlarmGenSttnListRowGroup) rowGroupList.get(i), readHelper)) {

                // 行グループリストより行グループを削除
                IBaseTableRowGroup removeTarget = (IBaseTableRowGroup) rowGroupList.remove(i);
                // 行グループリストの指定位置の行を削除した場合の表示・非表示を設定
                BkupAlarmGenSttnListCellOnOff.setDeleteRowGroupCellOnOff(rowGroupList, i);
                // 表示されているテーブルより行グループを削除
                visibleTable.removeTableRowGroup(removeTarget);
            }
        }

        // 表示されているテーブルより行グループリストを取得
        rowGroupList = visibleTable.getSnapShotGroupRowList();
        // 同じビルの警報情報をすべて更新
        setTableBillInfo(rowGroupList, readHelper);
    }

    /**
     * <p>[概 要] 状態変化受信イベントが発生した場合に呼ばれます。</p>
     * <p>[詳 細] テーブルの描画に関する処理をダブルバッファリングで実装します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param readHelper   警報キャッシュを参照する際に使用するヘルパーオブジェクト
     * @param rowGroupList 行グループリスト
     * @throws AlarmCacheException 警報キャッシュの I/O に失敗した場合
     */
    private void evtChangeState(Object readHelper, List rowGroupList) throws AlarmCacheException {

        if (MHH.isDebug()) {
            MHH.debug("状態変化受信イベント処理開始");
        }
        // B系警報発生状況一覧機能で使用する警報情報リスト
        List alarmInfoList = null;
        // B系警報発生状況一覧機能で使用する警報キャッシュの参照処理のオブジェクトを生成
        BkupAlarmGenSttnListCacheReader reader = new BkupAlarmGenSttnListCacheReader();
        // 警報キャッシュマネージャを取得
        AlarmCacheManager manager = AlarmCacheManager.getInstance();
        // 状態変化受信警報キャッシュの参照処理を実行
        alarmInfoList = (List) manager.readCache(reader, readHelper);
        // B系警報発生状況一覧機能で使用する警報情報
        BkupAlarmGenSttnListAlarmInfo alarmInfo;

        int alarmInfoListCount = alarmInfoList.size();
        for (int i = 0; i < alarmInfoListCount; i++) {

            // 警報情報リストより警報情報を取得
            alarmInfo = (BkupAlarmGenSttnListAlarmInfo) alarmInfoList.get(i);

            int rowGroupListCount = rowGroupList.size();
            int j = 0;
            do {

                if (j ==  rowGroupListCount) {

                    // 発生・復旧識別が「発生」及び発生中画面表示フラグが「表示」の場合
                    if (alarmInfo.getGenRestDisting() == GenRestDistingConstants.GENERATING
                        && alarmInfo.getUdgenScrDispFlg() == UdgenScrDispFlgConstants.DISP_YES) {

                        // 警報情報より行グループを生成
                        BkupAlarmGenSttnListRowGroup rowGroup = new BkupAlarmGenSttnListRowGroup(this, alarmInfo);
                        // 行グループリストに行グループを追加
                        rowGroupList.add(rowGroup);
                    }

                    break;
                }

                // 行グループリストより行グループを取得
                BkupAlarmGenSttnListRowGroup rowGroup = (BkupAlarmGenSttnListRowGroup) rowGroupList.get(j);

                // 発生警報IDが一致した場合
                if (alarmInfo.getGenId() == rowGroup.getAlarmInfo().getGenId()) {

                    // 発生・復旧識別が「発生」及び発生中画面表示フラグが「表示」の場合
                    if (alarmInfo.getGenRestDisting() == GenRestDistingConstants.GENERATING
                        && alarmInfo.getUdgenScrDispFlg() == UdgenScrDispFlgConstants.DISP_YES) {

                        // 行グループより1行目の行を取得
                        FirstTableRow firstRow =
                            (FirstTableRow) rowGroup.getTableRow(GenSttnRowGroupConstants.FIRST_TABLE_ROW);
                        // マスク設定(多発)を設定
                        firstRow.setMaskMany(alarmInfo.getTableNewestManyMaskFlg());

                        //v3_1-43 追加開始
                        // 行グループより2行目の行を取得
                        SecondTableRow secondRow =
                            (SecondTableRow) rowGroup.getTableRow(GenSttnRowGroupConstants.SECOND_TABLE_ROW);

                        // 行グループより3行目の行を取得
                        ThirdTableRow thirdRow =
                            (ThirdTableRow) rowGroup.getTableRow(GenSttnRowGroupConstants.THIRD_TABLE_ROW);

                        //警報情報のＭ系異常中フラグを設定
                        rowGroup.getAlarmInfo().setNewestMTroublecFlg(alarmInfo.getNewestMTroublecFlg());

                        //Ｍ系異常中フラグ：２の場合
                        if (rowGroup.getAlarmInfo().getNewestMTroublecFlg()
                                == MainDuringTrblFlagConstants.BKUP_MONITORING) {

                            //多発設定時の背景色を設定
                            for (int colCnt = 0; colCnt < CELL_MAX_COL; colCnt++) {

                                //警報種別・発生日時、警報内容項目以外のセルに背景色を設定
                                if (colCnt != CELL_ALARM) {
                                    setCellColorStyleBkupMonitoring(firstRow.getCellStyleAt(colCnt));
                                    setCellColorStyleBkupMonitoring(secondRow.getCellStyleAt(colCnt));
                                    setCellColorStyleBkupMonitoring(thirdRow.getCellStyleAt(colCnt));
                                }
                            }
                            //Ｍ系異常中フラグ：２以外の場合
                        } else {
                            //Ｍ系異常中フラグ：０の背景色を設定
                            for (int colCnt = 0; colCnt < CELL_MAX_COL; colCnt++) {

                                //警報種別・発生日時、警報内容項目以外のセルに背景色を設定
                                if (colCnt != CELL_ALARM) {
                                    setCellColorbyCellStyleNotM(firstRow.getCellStyleAt(colCnt));
                                    setCellColorbyCellStyleNotM(secondRow.getCellStyleAt(colCnt));
                                    setCellColorbyCellStyleNotM(thirdRow.getCellStyleAt(colCnt));
                                }
                            }
                        }
                        //v3_1-43 追加終了

                        // 行グループ内の警報情報の最新多発警報マスク中フラグを設定
                        rowGroup.getAlarmInfo().setNewestManyMaskFlg(alarmInfo.getNewestManyMaskFlg());

                        // 行グループリストの指定位置の行グループを更新
                        rowGroupList.set(j, rowGroup);
                    } else if (alarmInfo.getGenRestDisting() == GenRestDistingConstants.GEN_AND_REST) {

                        // 行グループリストより行グループを削除
                        rowGroupList.remove(j);
                    }

                    break;
                }

                j++;
            } while (j < rowGroupListCount + 1);
        }

        // 警報確認無しのステータスで電文受信した場合、警報キャッシュ側の情報は削除される
        // 同様に、画面上の警報も削除を行う
        // 警報ＩＤ重複チェックを行うためのHashSetを取得
        HashSet genIdCheckSet = this.getGenIdCheckSet((List) manager.readCache(reader, null));
        for (int i = rowGroupList.size() - 1; i >= 0; i--) {

            // 行グループ削除判定フラグがtrueの場合
            if (this.judgeDeleteRowGroup(genIdCheckSet,
                    (BkupAlarmGenSttnListRowGroup) rowGroupList.get(i), readHelper)) {

                // 行グループリストより行グループを削除
                rowGroupList.remove(i);
            }
        }

        // 同じビルの警報情報をすべて更新
        setTableBillInfo(rowGroupList, readHelper);
    }

    /**
     * <p>[概 要] 多発マスク設定イベントが発生した場合に呼ばれます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] ダブルバッファリングしなかった場合の処理です。</p>
     * @param readHelper 警報キャッシュを参照する際に使用するヘルパーオブジェクト
     * @throws AlarmCacheException 警報キャッシュの I/O に失敗した場合
     */
    private void evtMaskOn(Object readHelper) throws AlarmCacheException {

        if (MHH.isDebug()) {
            MHH.debug("多発マスク設定イベント処理開始");
        }
        // B系警報発生状況一覧機能で使用する警報情報リスト
        List alarmInfoList = null;
        // 表示されているテーブルを取得
        BaseTable visibleTable = getVisibleTable();
        // B系警報発生状況一覧機能で使用する警報キャッシュの参照処理のオブジェクトを生成
        BkupAlarmGenSttnListCacheReader reader = new BkupAlarmGenSttnListCacheReader();
        // 警報キャッシュマネージャを取得
        AlarmCacheManager manager = AlarmCacheManager.getInstance();
        // 警報キャッシュの参照処理を実行
        alarmInfoList = (List) manager.readCache(reader, readHelper);
        // 表示されているテーブルより行グループリストを取得
        List rowGroupList = visibleTable.getSnapShotGroupRowList();
        // B系警報発生状況一覧機能で使用する警報情報
        BkupAlarmGenSttnListAlarmInfo alarmInfo;

        // 並べ替え条件が変更されていない場合
        if (priorityCode[0] == LIST_ITEM_VALUE[0][1]
            && priorityCode[1] == LIST_ITEM_VALUE[0][1]
            && priorityCode[2] == LIST_ITEM_VALUE[0][1]) {

            int alarmInfoListCount = alarmInfoList.size();
            for (int i = 0; i < alarmInfoListCount; i++) {

                // 警報情報リストより警報情報を取得
                alarmInfo = (BkupAlarmGenSttnListAlarmInfo) alarmInfoList.get(i);

                //v3_1-43 追加開始
                //並び替え実行フラグ
                boolean isGenAndPriorityCdNotChg = false;
                //v3_1-43 追加終了

                // 発生中画面表示フラグが「表示」の場合
                if (alarmInfo.getUdgenScrDispFlg() == UdgenScrDispFlgConstants.DISP_YES) {

                    // 警報ID一致フラグ
                    boolean isFinder = false;

                    int rowGroupListCount = rowGroupList.size();
                    for (int j = 0; j < rowGroupListCount; j++) {

                        // 行グループリストより行グループを取得
                        BkupAlarmGenSttnListRowGroup rowGroup = (BkupAlarmGenSttnListRowGroup) rowGroupList.get(j);

                        // 発生警報IDが一致した場合
                        if (alarmInfo.getGenId() == rowGroup.getAlarmInfo().getGenId()) {

                            //v3_1-43 削除開始
                            // 警報情報に多発警報マスクフラグを設定
                            //rowGroup.getAlarmInfo().setNewestManyMaskFlg(alarmInfo.getNewestManyMaskFlg());

                            // 行グループリストの指定位置の行グループを更新
                            //rowGroupList.set(i, rowGroup);

                            //警報情報のＭ系異常中フラグを設定
                            //rowGroup.getAlarmInfo().setNewestMTroublecFlg(alarmInfo.getNewestMTroublecFlg());

                            // 行グループより1行目の行を取得
                            //FirstTableRow firstRow =
                            //    (FirstTableRow) rowGroup.getTableRow(GenSttnRowGroupConstants.FIRST_TABLE_ROW);

                            // マスク設定(多発)を設定
                            //firstRow.setMaskMany(rowGroup.getAlarmInfo().getTableNewestManyMaskFlg());
                            //v3_1-43 削除終了
                            //v3_1-43 追加開始
                            isGenAndPriorityCdNotChg = true;
                            //v3_1-43 追加終了
                            isFinder = true;

                            break;
                        }
                    }

                    // 警報ID一致フラグが一致しなかった場合
                    if (!isFinder) {

                        // 警報情報より行グループを生成
                        BkupAlarmGenSttnListRowGroup rowGroup = new BkupAlarmGenSttnListRowGroup(this, alarmInfo);
                        // 追加する行グループの位置を取得

                        //v3_1-43 変更開始
                        //int rowIndex = GenSttnListSystemDefaultSorter.getIndex(rowGroupList, alarmInfo) + 1;
                        int rowIndex = GenSttnListSystemDefaultSorter.
                            getIndexBkupSyssortNoDbBuf(rowGroupList, alarmInfo) + 1;

                        //v3_1-43 変更終了
                        // 行グループリストの指定位置に行グループを追加
                        rowGroupList.add(rowIndex, rowGroup);
                        // 行グループリストの指定位置に行を追加した場合の表示・非表示を設定
                        BkupAlarmGenSttnListCellOnOff.setInsertRowGroupCellOnOff(rowGroupList, rowIndex);
                        // 表示されているテーブルの指定位置に行グループを挿入
                        visibleTable.insertTableRowGroup(rowGroup, rowIndex);
                    }
                }
                //v3_1-43 追加開始
                if (isGenAndPriorityCdNotChg) {

                    // 警報情報リストよりB系警報発生状況一覧機能で使用する警報情報を取得
                    //BkupAlarmGenSttnListAlarmInfo alarmInfo = (BkupAlarmGenSttnListAlarmInfo) alarmInfoList.get(0);

                    //更新処理実施フラグ
                    boolean isUpdate = false;

                    //警報情報から行グループを生成
                    BkupAlarmGenSttnListRowGroup newRowGroup = new BkupAlarmGenSttnListRowGroup(this, alarmInfo);

                    int rowGroupListCount = rowGroupList.size();

                    //Ｍ系異常中フラグの状態変化が２⇒２の処理
                    for (int j = 0; j < rowGroupListCount; j++) {

                        //画面の行グループを一件取得
                        BkupAlarmGenSttnListRowGroup rowGroup = (BkupAlarmGenSttnListRowGroup) rowGroupList.get(j);

                        //Ｍ系異常中フラグと発生警報IDが一致する場合
                        if (alarmInfo.getNewestMTroublecFlg() == rowGroup.getAlarmInfo().getNewestMTroublecFlg()
                             && alarmInfo.getGenId() == rowGroup.getAlarmInfo().getGenId()) {

                            //画面の行グループを更新
                            rowGroupList.set(j, newRowGroup);

                            // 行グループリストの指定位置に行を追加した場合の表示・非表示を設定
                            BkupAlarmGenSttnListCellOnOff.setInsertRowGroupCellOnOff(rowGroupList, j);

                            // 表示されているテーブルより行グループを削除
                            visibleTable.removeTableRowGroup(j);
                            // 表示されているテーブルの指定位置に行グループを挿入
                            visibleTable.insertTableRowGroup(newRowGroup, j);

                            //更新処理を行ったのでTrueにする
                            isUpdate = true;
                            break;
                        }
                    }

                    //更新処理を行っていたら終了し、そうでなければ通常の状態変化処理を実施
                    if (isUpdate) {
                        return;
                    }
                    //並べ替え処理へ渡すリスト
                    List sortRowGroupList = new ArrayList();

                    //同一ではないビルグループを格納しておくリスト
                    List otherBillRowGroupList = new ArrayList();

                    //削除範囲のカウンタ
                    int rangeCount = 0;

                    //削除開始位置
                    int removeStartPosition = 0;

                    //画面に表示されているＢ系警報の件数カウンタ
                    int bkupCount = 0;

                    //Ｍ系異常中フラグ：０かつ、同一ビルの行グループをソート用リストへ追加する。
                    for (int j = 0; j < rowGroupListCount; j++) {

                        BkupAlarmGenSttnListRowGroup rowGroup = (BkupAlarmGenSttnListRowGroup) rowGroupList.get(j);

                        //Ｍ系異常中フラグが０、ビルＩＤも一致する場合
                        if ((rowGroup.getAlarmInfo().getNewestMTroublecFlg()
                            == MainDuringTrblFlagConstants.NORMAL)
                            && alarmInfo.getBillId().equals(rowGroup.getAlarmInfo().getBillId())) {

                            if (alarmInfo.getGenId() != rowGroup.getAlarmInfo().getGenId()) {

                                //ソート用のリストへ追加
                                sortRowGroupList.add(rowGroup);
                            }
                            //初めてビルID、ビルIDが一致した場合
                            if (rangeCount == 0) {

                                //カウンタjを削除開始位置とする
                                removeStartPosition = j;
                            }

                            //削除範囲のカウンタをカウントアップする
                            rangeCount++;

                        //Ｍ系異常中フラグが０、ビルＩＤが一致しない場合
                        } else if ((rowGroup.getAlarmInfo().getNewestMTroublecFlg()
                                == MainDuringTrblFlagConstants.NORMAL)
                                && !alarmInfo.getBillId().equals(rowGroup.getAlarmInfo().getBillId())) {

                            //同一ではないビルグループを格納しておくリストへ追加
                            otherBillRowGroupList.add(rowGroup);

                        }
                        //画面の行グループがＢ系監視中の場合
                        if (rowGroup.getAlarmInfo().getNewestMTroublecFlg()
                                    == MainDuringTrblFlagConstants.BKUP_MONITORING) {

                            //画面に表示されているＢ系警報の件数カウンタをカウントアップする
                            bkupCount++;
                        }
                    }

                    //指定した範囲の行グループを削除
                    removeRangeRowGroup(rowGroupList, visibleTable, rangeCount, removeStartPosition);

                    //警報情報のＭ系異常中フラグ：０の場合
                    if (alarmInfo.getNewestMTroublecFlg() == MainDuringTrblFlagConstants.NORMAL) {

                        //ソートの前に警報情報を追加する
                        sortRowGroupList.add(newRowGroup);
                    }
                    //並べ替え処理へ渡すリストが1件より多い場合
                    if (sortRowGroupList.size() > 1) {

                        //システムデフォルトソートで並び替える。
                        sortRowGroupList = GenSttnListSystemDefaultSorter.sortSystemdefault(sortRowGroupList);
                    }

                    //挿入位置のインデックスを決定します
                    int insertIndex =
                        GenSttnListSystemDefaultSorter.getInsertIndex(otherBillRowGroupList, sortRowGroupList);

                    //ソートしたビルグループを挿入します
                    insertSortRowGroup(sortRowGroupList, rowGroupList, visibleTable, insertIndex + bkupCount);

                    //続けて、Ｍ系異常中フラグ：２の行グループの処理。
                    //並べ替え処理へ渡すリスト
                    sortRowGroupList = new ArrayList();

                    //同一ではないビルグループを格納しておくリスト
                    otherBillRowGroupList = new ArrayList();

                    //削除範囲のカウンタ
                    rangeCount = 0;

                    //挿入インデックス
                    removeStartPosition = 0;

                    //Ｍ系異常中フラグ：０かつ、同一ビルの行グループをソート用リストへ追加する。
                    for (int j = 0; j < bkupCount; j++) {

                        BkupAlarmGenSttnListRowGroup rowGroup = (BkupAlarmGenSttnListRowGroup) rowGroupList.get(j);

                        //Ｍ系異常中フラグが０、ビルＩＤも一致する場合
                        if ((rowGroup.getAlarmInfo().getNewestMTroublecFlg()
                            == MainDuringTrblFlagConstants.BKUP_MONITORING)
                            && alarmInfo.getBillId().equals(rowGroup.getAlarmInfo().getBillId())) {

                            if (alarmInfo.getGenId() != rowGroup.getAlarmInfo().getGenId()) {

                                //ソート用のリストへ追加
                                sortRowGroupList.add(rowGroup);
                            }

                            //初めてビルID、ビルIDが一致した場合
                            if (rangeCount == 0) {

                                //カウンタjを削除開始位置とする
                                removeStartPosition = j;
                            }

                            //削除範囲のカウンタをカウントアップする
                            rangeCount++;

                        //Ｍ系異常中フラグ、ビルＩＤが一致しない場合
                        } else if ((rowGroup.getAlarmInfo().getNewestMTroublecFlg()
                                == MainDuringTrblFlagConstants.BKUP_MONITORING)
                                && !alarmInfo.getBillId().equals(rowGroup.getAlarmInfo().getBillId())) {

                            //同一ではないビルグループを格納しておくリストへ追加
                            otherBillRowGroupList.add(rowGroup);

                        }
                    }
                    //指定した範囲の行グループを削除
                    removeRangeRowGroup(rowGroupList, visibleTable, rangeCount, removeStartPosition);

                    //警報情報のＭ系異常中フラグ：２の場合
                    if (alarmInfo.getNewestMTroublecFlg() == MainDuringTrblFlagConstants.BKUP_MONITORING) {

                        //ソートの前に警報情報を追加する
                        sortRowGroupList.add(newRowGroup);
                    }
                    //並べ替え処理へ渡すリストが1件より多い場合
                    if (sortRowGroupList.size() > 1) {

                        //システムデフォルトソートで並び替える。
                        sortRowGroupList = GenSttnListSystemDefaultSorter.sortSystemdefault(sortRowGroupList);
                    }

                    //ソートしたビルの挿入位置を決め、そこへ挿入します
                    insertSortRowGroup(sortRowGroupList, rowGroupList,
                        visibleTable, GenSttnListSystemDefaultSorter.
                        getInsertIndex(otherBillRowGroupList, sortRowGroupList));
                }
            }
                //v3_1-43 追加終了
        // 並べ替え条件が変更されている場合
        } else {

            // ソート用比較オブジェクトを設定
            visibleTable.setComparator(new GenSttnListComparator(priorityCode, priorityOrder));

            int alarmInfoListCount = alarmInfoList.size();
            for (int i = 0; i < alarmInfoListCount; i++) {

                // 警報情報リストより警報情報を取得
                alarmInfo = (BkupAlarmGenSttnListAlarmInfo) alarmInfoList.get(i);

                // 発生中画面表示フラグが「表示」の場合
                if (alarmInfo.getUdgenScrDispFlg() == UdgenScrDispFlgConstants.DISP_YES) {

                    // 警報ID一致フラグ
                    boolean genIdChkFlg = false;

                    int rowGroupListCount = rowGroupList.size();
                    for (int j = 0; j < rowGroupListCount; j++) {

                        // 行グループリストより行グループを取得
                        BkupAlarmGenSttnListRowGroup rowGroup = (BkupAlarmGenSttnListRowGroup) rowGroupList.get(j);

                        // 発生警報IDが一致する場合
                        if (alarmInfo.getGenId() == rowGroup.getAlarmInfo().getGenId()) {

                            // 警報情報に多発警報マスクフラグを設定
                            rowGroup.getAlarmInfo().setNewestManyMaskFlg(alarmInfo.getNewestManyMaskFlg());
                            // 行グループリストの指定位置の行グループを更新
                            rowGroupList.set(i, rowGroup);

                            // 行グループより1行目の行を取得
                            FirstTableRow firstRow =
                                (FirstTableRow) rowGroup.getTableRow(GenSttnRowGroupConstants.FIRST_TABLE_ROW);
                            // マスク設定(多発)を設定
                            firstRow.setMaskMany(rowGroup.getAlarmInfo().getTableNewestManyMaskFlg());

                            //v3_1-43 追加開始
                            // 行グループより2行目の行を取得
                            SecondTableRow secondRow =
                                (SecondTableRow) rowGroup.getTableRow(GenSttnRowGroupConstants.SECOND_TABLE_ROW);

                            // 行グループより3行目の行を取得
                            ThirdTableRow thirdRow =
                                (ThirdTableRow) rowGroup.getTableRow(GenSttnRowGroupConstants.THIRD_TABLE_ROW);

                            //警報情報のＭ系異常中フラグを設定
                            rowGroup.getAlarmInfo().setNewestMTroublecFlg(alarmInfo.getNewestMTroublecFlg());

                            //Ｍ系異常中フラグ：２の場合
                            if (rowGroup.getAlarmInfo().getNewestMTroublecFlg()
                                    == MainDuringTrblFlagConstants.BKUP_MONITORING) {

                                //多発設定時の背景色を設定
                                for (int colCnt = 0; colCnt < CELL_MAX_COL; colCnt++) {

                                    //警報種別・発生日時、警報内容項目以外のセルに背景色を設定
                                    if (colCnt != CELL_ALARM) {
                                        setCellColorStyleBkupMonitoring(firstRow.getCellStyleAt(colCnt));
                                        setCellColorStyleBkupMonitoring(secondRow.getCellStyleAt(colCnt));
                                        setCellColorStyleBkupMonitoring(thirdRow.getCellStyleAt(colCnt));
                                    }
                                }
                                //Ｍ系異常中フラグ：２以外の場合
                            } else {
                                //Ｍ系異常中フラグ：０の背景色を設定
                                for (int colCnt = 0; colCnt < CELL_MAX_COL; colCnt++) {

                                    //警報種別・発生日時、警報内容項目以外のセルに背景色を設定
                                    if (colCnt != CELL_ALARM) {
                                        setCellColorbyCellStyleNotM(firstRow.getCellStyleAt(colCnt));
                                        setCellColorbyCellStyleNotM(secondRow.getCellStyleAt(colCnt));
                                        setCellColorbyCellStyleNotM(thirdRow.getCellStyleAt(colCnt));
                                    }
                                }
                            }
                            // 行グループリストの指定位置の行グループを更新
                            rowGroupList.set(j, rowGroup);

                            // 行グループリストの指定位置に行を追加した場合の表示・非表示を設定
                            BkupAlarmGenSttnListCellOnOff.setInsertRowGroupCellOnOff(rowGroupList, j);
                            //v3_1-43 追加終了

                            genIdChkFlg = true;
                            break;
                        }
                    }

                    // 警報ID一致フラグが一致しなかった場合
                    if (!genIdChkFlg) {

                        // 警報情報より行グループを生成
                        BkupAlarmGenSttnListRowGroup rowGroup = new BkupAlarmGenSttnListRowGroup(this, alarmInfo);

                        // 追加する行グループの位置を取得
                        int rowIndex = visibleTable.getComparedTableRowIndex(rowGroup);
                        // 行グループリストの指定位置に行グループを追加
                        rowGroupList.add(rowIndex, rowGroup);
                        // 行グループリストの指定位置に行を追加した場合の表示・非表示を設定
                        BkupAlarmGenSttnListCellOnOff.setInsertRowGroupCellOnOff(rowGroupList, rowIndex);
                        // 表示されているテーブルの指定位置に行グループを挿入
                        visibleTable.insertTableRowGroup(rowGroup, rowIndex);
                    }
                }
            }
        }
    }

    /**
     * <p>[概 要] 多発マスク設定イベントが発生した場合に呼ばれます。</p>
     * <p>[詳 細] テーブルの描画に関する処理をダブルバッファリングで実装します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param readHelper 警報キャッシュを参照する際に使用するヘルパーオブジェクト
     * @param rowGroupList 行グループリスト
     * @throws AlarmCacheException 警報キャッシュの I/O に失敗した場合
     */
    private void evtMaskOn(Object readHelper, List rowGroupList) throws AlarmCacheException {

        if (MHH.isDebug()) {
            MHH.debug("多発マスク設定イベント処理開始");
        }
        // B系警報発生状況一覧機能で使用する警報情報リスト
        List alarmInfoList = null;
        // B系警報発生状況一覧機能で使用する警報キャッシュの参照処理のオブジェクトを生成
        BkupAlarmGenSttnListCacheReader reader = new BkupAlarmGenSttnListCacheReader();
        // 警報キャッシュマネージャを取得
        AlarmCacheManager manager = AlarmCacheManager.getInstance();
        // 警報キャッシュの参照処理を実行
        alarmInfoList = (List) manager.readCache(reader, readHelper);
        // B系警報発生状況一覧機能で使用する警報情報
        BkupAlarmGenSttnListAlarmInfo alarmInfo;

        int alarmInfoListCount = alarmInfoList.size();
        for (int i = 0; i < alarmInfoListCount; i++) {

            // 警報情報リストより警報情報を取得
            alarmInfo = (BkupAlarmGenSttnListAlarmInfo) alarmInfoList.get(i);

            // 発生中画面表示フラグが「表示」の場合
            if (alarmInfo.getUdgenScrDispFlg() == UdgenScrDispFlgConstants.DISP_YES) {

                // 警報ID一致フラグ
                boolean isFinder = false;

                int rowGroupListCount = rowGroupList.size();
                for (int j = 0; j < rowGroupListCount; j++) {

                    // 行グループリストより行グループを取得
                    BkupAlarmGenSttnListRowGroup rowGroup = (BkupAlarmGenSttnListRowGroup) rowGroupList.get(j);

                    // 発生警報IDが一致した場合
                    if (alarmInfo.getGenId() == rowGroup.getAlarmInfo().getGenId()) {

                        // 行グループリストの指定位置の行グループを更新
                        rowGroupList.set(j, new BkupAlarmGenSttnListRowGroup(this, alarmInfo));
                        isFinder = true;
                        break;
                    }
                }

                // 警報ID一致フラグが一致しなかった場合
                if (!isFinder) {

                    // 行グループリストに行グループを追加
                    rowGroupList.add(new BkupAlarmGenSttnListRowGroup(this, alarmInfo));
                }
            }
        }
    }

    /**
     * <p>[概 要] 多発マスク解除イベントが発生した場合に呼ばれます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] ダブルバッファリングしなかった場合の処理です。</p>
     * @param readHelper 警報キャッシュを参照する際に使用するヘルパーオブジェクト
     * @throws AlarmCacheException 警報キャッシュの I/O に失敗した場合
     */
    private void evtMaskOff(Object readHelper) throws AlarmCacheException {

        if (MHH.isDebug()) {
            MHH.debug("多発マスク解除イベント処理開始");
        }
        // B系警報発生状況一覧機能で使用する警報情報リスト
        List alarmInfoList = null;
        // 表示されているテーブルを取得
        final BaseTable visibleTable = getVisibleTable();
        // B系警報発生状況一覧機能多発マスク解除イベントで使用する警報キャッシュの参照処理のオブジェクトを生成
        ManyAlrmMskUnLockCacheReader reader = new ManyAlrmMskUnLockCacheReader();
        // 警報キャッシュマネージャを取得
        AlarmCacheManager manager = AlarmCacheManager.getInstance();
        // 警報キャッシュの参照処理を実行
        alarmInfoList = (List) manager.readCache(reader, readHelper);
        // 多発マスク解除通知イベントのパラメータ情報を取得
        ManyAlrmMskUnLockEventParameters parameters = (ManyAlrmMskUnLockEventParameters) readHelper;
        // 表示されているテーブルより行グループリストを取得
        //v3_1-43 変更行
        //List rowGroupList = visibleTable.getSnapShotGroupRowList();
        final List rowGroupList = visibleTable.getSnapShotGroupRowList();

        // 画面上に多発マスク解除の警報情報が存在するかを判定するフラグ
        boolean isFinder = false;

        // 多発マスク解除イベントのパラメータ情報より発生警報IDを取得
        long genId = parameters.getGenIdList()[0];

        int rowGroupListCount = rowGroupList.size();

        //v3_1-43 追加開始
        //並び替え実行フラグ
        boolean isGenAndPriorityCdNotChg = false;
        //v3_1-43 追加終了

        for (int i = 0; i < rowGroupListCount; i++) {

            // 行グループリストより行グループを取得
            BkupAlarmGenSttnListRowGroup rowGroup = (BkupAlarmGenSttnListRowGroup) rowGroupList.get(i);

            // 発生警報IDが一致した場合
            if (genId == rowGroup.getAlarmInfo().getGenId()) {

                //v3_1-43 追加開始
                // 並べ替え条件が変更されていない場合
                if (priorityCode[0].equals(LIST_ITEM_VALUE[0][1])
                    && priorityCode[1].equals(LIST_ITEM_VALUE[0][1])
                    && priorityCode[2].equals(LIST_ITEM_VALUE[0][1])) {
                    //v3_1-43 追加終了

                    // キャッシュから取得した項目が0件の場合
                    if (alarmInfoList.isEmpty()) {

                        // 行グループリストより行グループを削除
                        rowGroupList.remove(i);

                        // 行グループリストの指定位置の行を削除した場合の表示・非表示を設定
                        BkupAlarmGenSttnListCellOnOff.setDeleteRowGroupCellOnOff(rowGroupList, i);

                        // 表示されているテーブルより行グループを削除
                        visibleTable.removeTableRowGroup(i);
                    } else {

                        //v3_1-43 変更開始
                        // 警報情報リストよりB系警報発生状況一覧機能で使用する警報情報を取得
                        //BkupAlarmGenSttnListAlarmInfo alarmInfo = (BkupAlarmGenSttnListAlarmInfo) alarmInfoList.get(0);

                        // 警報情報より行グループを作成
                        //final BkupAlarmGenSttnListRowGroup newRowGroup = new BkupAlarmGenSttnListRowGroup(this, alarmInfo);

                        // 行グループリストの指定位置の行グループを更新
                        //rowGroupList.set(i, newRowGroup);

                        // 行グループリストの指定位置に行を追加した場合の表示・非表示を設定
                        //BkupAlarmGenSttnListCellOnOff.setInsertRowGroupCellOnOff(rowGroupList, i);

                        //final int index = i;

                        //try {

                            // AWTイベントディスパッチスレッドで非同期的に実行
                        //    SwingUtilities.invokeAndWait(new Runnable() {
                        //        public void run() {
                                    // 表示されているテーブルより行グループを削除
                        //            visibleTable.removeTableRowGroup(index);
                                    // 表示されているテーブルの指定位置に行グループを挿入
                        //            visibleTable.insertTableRowGroup(newRowGroup, index);
                        //        }
                        //    });
                        //} catch (InterruptedException e) {

                            // 対応する必要はありません
                        //} catch (InvocationTargetException e) {

                            // 対応する必要はありません
                        //}

                        // 行グループリストの指定位置に行を追加した場合の表示・非表示を設定
                        //BkupAlarmGenSttnListCellOnOff.setInsertRowGroupCellOnOff(rowGroupList, i);

                        isGenAndPriorityCdNotChg = true;
                        break;
                        //v3_1-43 変更終了
                    }
                //v3_1-43 追加開始
                } else {
                    BkupAlarmGenSttnListAlarmInfo alarmInfo = (BkupAlarmGenSttnListAlarmInfo) alarmInfoList.get(0);
                    // 警報情報に多発警報マスクフラグを設定
                    rowGroup.getAlarmInfo().setNewestManyMaskFlg(alarmInfo.getNewestManyMaskFlg());
                    // 行グループリストの指定位置の行グループを更新
                    rowGroupList.set(i, rowGroup);

                    // 行グループより1行目の行を取得
                    FirstTableRow firstRow =
                        (FirstTableRow) rowGroup.getTableRow(GenSttnRowGroupConstants.FIRST_TABLE_ROW);

                    // マスク設定(多発)を設定
                    firstRow.setMaskMany(rowGroup.getAlarmInfo().getTableNewestManyMaskFlg());

                    // 行グループより2行目の行を取得
                    SecondTableRow secondRow =
                        (SecondTableRow) rowGroup.getTableRow(GenSttnRowGroupConstants.SECOND_TABLE_ROW);

                    // 行グループより3行目の行を取得
                    ThirdTableRow thirdRow =
                        (ThirdTableRow) rowGroup.getTableRow(GenSttnRowGroupConstants.THIRD_TABLE_ROW);

                    //警報情報のＭ系異常中フラグを設定
                    rowGroup.getAlarmInfo().setNewestMTroublecFlg(alarmInfo.getNewestMTroublecFlg());

                    //Ｍ系異常中フラグ：２の場合
                    if (rowGroup.getAlarmInfo().getNewestMTroublecFlg()
                            == MainDuringTrblFlagConstants.BKUP_MONITORING) {

                        //多発設定時の背景色を設定
                        for (int colCnt = 0; colCnt < CELL_MAX_COL; colCnt++) {

                            //警報種別・発生日時、警報内容項目以外のセルに背景色を設定
                            if (colCnt != CELL_ALARM) {
                                setCellColorStyleBkupMonitoring(firstRow.getCellStyleAt(colCnt));
                                setCellColorStyleBkupMonitoring(secondRow.getCellStyleAt(colCnt));
                                setCellColorStyleBkupMonitoring(thirdRow.getCellStyleAt(colCnt));
                            }
                        }
                        //Ｍ系異常中フラグ：２以外の場合
                    } else {
                        //Ｍ系異常中フラグ：０の背景色を設定
                        for (int colCnt = 0; colCnt < CELL_MAX_COL; colCnt++) {

                            //警報種別・発生日時、警報内容項目以外のセルに背景色を設定
                            if (colCnt != CELL_ALARM) {
                                setCellColorbyCellStyleNotM(firstRow.getCellStyleAt(colCnt));
                                setCellColorbyCellStyleNotM(secondRow.getCellStyleAt(colCnt));
                                setCellColorbyCellStyleNotM(thirdRow.getCellStyleAt(colCnt));
                            }
                        }
                    }
                    // 行グループリストの指定位置に行を追加した場合の表示・非表示を設定
                    BkupAlarmGenSttnListCellOnOff.setInsertRowGroupCellOnOff(rowGroupList, i);
                }
                //v3_1-43 追加終了

                isFinder = true;
                break;
            }
        }

        //v3_1-43 追加開始
        if (isGenAndPriorityCdNotChg) {

            // 警報情報リストよりB系警報発生状況一覧機能で使用する警報情報を取得
            BkupAlarmGenSttnListAlarmInfo alarmInfo = (BkupAlarmGenSttnListAlarmInfo) alarmInfoList.get(0);

            //更新処理実施フラグ
            boolean isUpdate = false;

            //警報情報から行グループを生成
            BkupAlarmGenSttnListRowGroup newRowGroup = new BkupAlarmGenSttnListRowGroup(this, alarmInfo);

            //Ｍ系異常中フラグの状態変化が２⇒２、もしくは０⇒０の場合の処理
            for (int j = 0; j < rowGroupList.size(); j++) {

                //画面の行グループを一件取得
                BkupAlarmGenSttnListRowGroup rowGroup = (BkupAlarmGenSttnListRowGroup) rowGroupList.get(j);

                //Ｍ系異常中フラグと発生警報IDが一致する場合
                if (alarmInfo.getNewestMTroublecFlg() == rowGroup.getAlarmInfo().getNewestMTroublecFlg()
                     && alarmInfo.getGenId() == rowGroup.getAlarmInfo().getGenId()) {

                    //画面の行グループを更新
                    rowGroupList.set(j, newRowGroup);

                    // 行グループリストの指定位置に行を追加した場合の表示・非表示を設定
                    BkupAlarmGenSttnListCellOnOff.setInsertRowGroupCellOnOff(rowGroupList, j);

                    // 表示されているテーブルより行グループを削除
                    visibleTable.removeTableRowGroup(j);
                    // 表示されているテーブルの指定位置に行グループを挿入
                    visibleTable.insertTableRowGroup(newRowGroup, j);

                    //更新処理を行ったのでTrueにする
                    isUpdate = true;
                    break;
                }
            }

            //更新処理を行っていたら終了し、そうでなければ通常の状態変化処理を実施
            if (isUpdate) {
                return;
            }
            //並べ替え処理へ渡すリスト
            List sortRowGroupList = new ArrayList();

            //同一ではないビルグループを格納しておくリスト
            List otherBillRowGroupList = new ArrayList();

            //削除範囲のカウンタ
            int rangeCount = 0;

            //削除開始位置
            int removeStartPosition = 0;

            //画面に表示されているＢ系警報の件数カウンタ
            int bkupCount = 0;

            //Ｍ系異常中フラグ：０かつ、同一ビルの行グループをソート用リストへ追加する。
            for (int j = 0; j < rowGroupListCount; j++) {

                BkupAlarmGenSttnListRowGroup rowGroup = (BkupAlarmGenSttnListRowGroup) rowGroupList.get(j);

                //Ｍ系異常中フラグが０、ビルＩＤも一致する場合
                if ((rowGroup.getAlarmInfo().getNewestMTroublecFlg()
                    == MainDuringTrblFlagConstants.NORMAL)
                    && alarmInfo.getBillId().equals(rowGroup.getAlarmInfo().getBillId())) {

                    if (alarmInfo.getGenId() != rowGroup.getAlarmInfo().getGenId()) {

                        //ソート用のリストへ追加
                        sortRowGroupList.add(rowGroup);
                    }
                    //初めてビルIDが一致した場合
                    if (rangeCount == 0) {

                        //カウンタjを削除開始位置とする
                        removeStartPosition = j;
                    }

                    //削除範囲のカウンタをカウントアップする
                    rangeCount++;

                //Ｍ系異常中フラグが０、ビルＩＤが一致しない場合
                } else if ((rowGroup.getAlarmInfo().getNewestMTroublecFlg()
                        == MainDuringTrblFlagConstants.NORMAL)
                        && !alarmInfo.getBillId().equals(rowGroup.getAlarmInfo().getBillId())) {

                    //同一ではないビルグループを格納しておくリストへ追加
                    otherBillRowGroupList.add(rowGroup);

                }
                //画面の行グループがＢ系監視中の場合
                if (rowGroup.getAlarmInfo().getNewestMTroublecFlg()
                            == MainDuringTrblFlagConstants.BKUP_MONITORING) {

                    //画面に表示されているＢ系警報の件数カウンタをカウントアップする
                    bkupCount++;
                }
            }
            try {
                final int rangeCountF = rangeCount;
                final int removeStartPositionF = removeStartPosition;
                final int bkupCountF = bkupCount;
                final ArrayList sortRowGroupListF = new ArrayList(sortRowGroupList);
                final ArrayList otherBillRowGroupListF = new ArrayList(otherBillRowGroupList);
                final int alarminfoNewestMTroublecFlgF
                        = alarmInfo.getNewestMTroublecFlg();
                final BkupAlarmGenSttnListRowGroup newRowGroupF = newRowGroup;

                    // AWTイベントディスパッチスレッドで非同期的に実行
                    SwingUtilities.invokeAndWait(new Runnable() {
                        public void run() {

                        //指定した範囲の行グループを削除
                        removeRangeRowGroup(rowGroupList, visibleTable, rangeCountF, removeStartPositionF);

                        List sortRowGroupListWk;

                        //警報情報のＭ系異常中フラグ：０の場合
                       if (alarminfoNewestMTroublecFlgF == MainDuringTrblFlagConstants.NORMAL) {

                           //ソートの前に警報情報を追加する
                           sortRowGroupListF.add(newRowGroupF);
                       }
                    //並べ替え処理へ渡すリストが1件より多い場合
                    if (sortRowGroupListF.size() > 1) {

                        //システムデフォルトソートで並び替える。
                    sortRowGroupListWk = GenSttnListSystemDefaultSorter.sortSystemdefault(sortRowGroupListF);
                    } else {
                        sortRowGroupListWk = sortRowGroupListF;
                    }

                    //挿入位置のインデックスを決定します
                    final int insertIndex =
                        GenSttnListSystemDefaultSorter.getInsertIndex(otherBillRowGroupListF, sortRowGroupListWk);

                        //ソートしたビルグループを挿入します
                        insertSortRowGroup(sortRowGroupListWk, rowGroupList, visibleTable, insertIndex + bkupCountF);

                    }
                });
          } catch (InterruptedException e) {

          // 対応する必要はありません
          } catch (InvocationTargetException e) {

          // 対応する必要はありません
          }
            //続けて、Ｍ系異常中フラグ：２の行グループの処理。
            //並べ替え処理へ渡すリスト
            sortRowGroupList = new ArrayList();

            //同一ではないビルグループを格納しておくリスト
            otherBillRowGroupList = new ArrayList();

            //削除範囲のカウンタ
            rangeCount = 0;

            //挿入インデックス
            removeStartPosition = 0;

            //Ｍ系異常中フラグ：０かつ、同一ビルの行グループをソート用リストへ追加する。
            for (int j = 0; j < bkupCount; j++) {

                BkupAlarmGenSttnListRowGroup rowGroup = (BkupAlarmGenSttnListRowGroup) rowGroupList.get(j);

                //Ｍ系異常中フラグが０、ビルＩＤも一致する場合
                if ((rowGroup.getAlarmInfo().getNewestMTroublecFlg()
                    == MainDuringTrblFlagConstants.BKUP_MONITORING)
                    && alarmInfo.getBillId().equals(rowGroup.getAlarmInfo().getBillId())) {

                    if (alarmInfo.getGenId() != rowGroup.getAlarmInfo().getGenId()) {

                        //ソート用のリストへ追加
                        sortRowGroupList.add(rowGroup);
                    }

                    //初めてビルID、ビルIDが一致した場合
                    if (rangeCount == 0) {

                        //カウンタjを削除開始位置とする
                        removeStartPosition = j;
                    }

                    //削除範囲のカウンタをカウントアップする
                    rangeCount++;

                //Ｍ系異常中フラグ、ビルＩＤが一致しない場合
                } else if ((rowGroup.getAlarmInfo().getNewestMTroublecFlg()
                        == MainDuringTrblFlagConstants.BKUP_MONITORING)
                        && !alarmInfo.getBillId().equals(rowGroup.getAlarmInfo().getBillId())) {

                    //同一ではないビルグループを格納しておくリストへ追加
                    otherBillRowGroupList.add(rowGroup);

                }
             }
              try {
                  final int rangeCountF = rangeCount;
                  final int removeStartPositionF = removeStartPosition;
                  // IV-V1-2-1 削除行
                  // final int bkupCountF = bkupCount;
                  final ArrayList sortRowGroupListF = new ArrayList(sortRowGroupList);
                  final ArrayList otherBillRowGroupListF = new ArrayList(otherBillRowGroupList);
                  final int alarminfoNewestMTroublecFlgF
                          = alarmInfo.getNewestMTroublecFlg();
                  final BkupAlarmGenSttnListRowGroup newRowGroupF = newRowGroup;

                  // AWTイベントディスパッチスレッドで非同期的に実行
                  SwingUtilities.invokeAndWait(new Runnable() {
                      public void run() {

                          //指定した範囲の行グループを削除
                          removeRangeRowGroup(rowGroupList, visibleTable, rangeCountF, removeStartPositionF);

                          List sortRowGroupListWk;

                          //警報情報のＭ系異常中フラグ：２の場合
                          if (alarminfoNewestMTroublecFlgF == MainDuringTrblFlagConstants.BKUP_MONITORING) {

                              //ソートの前に警報情報を追加する
                              sortRowGroupListF.add(newRowGroupF);
                          }
                          //並べ替え処理へ渡すリストが1件より多い場合
                          if (sortRowGroupListF.size() > 1) {

                              //システムデフォルトソートで並び替える。
                              sortRowGroupListWk = GenSttnListSystemDefaultSorter.sortSystemdefault(sortRowGroupListF);
                          } else {
                              sortRowGroupListWk = sortRowGroupListF;
                          }
                          final int insertIndex =
                              GenSttnListSystemDefaultSorter.getInsertIndex(otherBillRowGroupListF, sortRowGroupListWk);

                          //ソートしたビルの挿入位置を決め、そこへ挿入します
                          insertSortRowGroup(sortRowGroupListWk, rowGroupList, visibleTable, insertIndex);

                      }
                  });
              } catch (InterruptedException e) {

              // 対応する必要はありません
              } catch (InvocationTargetException e) {
              // 対応する必要はありません
          }
            isFinder = true;
        }
        //v3_1-43 追加終了

        // 画面上にマスク解除の警報情報が存在しない場合
        if (!isFinder && !alarmInfoList.isEmpty()) {

            // 警報情報リストよりＢ系警報発生状況一覧機能で使用する警報情報を取得
            BkupAlarmGenSttnListAlarmInfo alarmInfo =
                (BkupAlarmGenSttnListAlarmInfo) alarmInfoList.get(0);

            // 警報情報より行グループを作成
            BkupAlarmGenSttnListRowGroup rowGroup =
                new BkupAlarmGenSttnListRowGroup(this, alarmInfo);

            // 並べ替え条件が変更されていない場合
            if (priorityCode[0] == BkupAlarmGenSttnListCL.LIST_ITEM_VALUE[0][1]
                && priorityCode[1] == BkupAlarmGenSttnListCL.LIST_ITEM_VALUE[0][1]
                && priorityCode[2] == BkupAlarmGenSttnListCL.LIST_ITEM_VALUE[0][1]
                && priorityCode[3] == BkupAlarmGenSttnListCL.LIST_ITEM_VALUE[0][1]) {

                // 追加する行グループの位置を取得
                //v3_1-43 変更開始
                //int rowIndex = GenSttnListSystemDefaultSorter.getIndex(rowGroupList, alarmInfo) + 1;
                int rowIndex = GenSttnListSystemDefaultSorter.
                getIndexBkupSyssortNoDbBuf(rowGroupList, alarmInfo) + 1;
                //v3_1-43 変更終了

                // 行グループリストの指定位置に行グループを追加
                rowGroupList.add(rowIndex, rowGroup);
                // 行グループリストの指定位置に行を追加した場合の表示・非表示を設定
                BkupAlarmGenSttnListCellOnOff.setInsertRowGroupCellOnOff(rowGroupList, rowIndex);
                // 表示されているテーブルの指定位置に行グループを挿入
                visibleTable.insertTableRowGroup(rowGroup, rowIndex);

            } else {

                // 追加する行グループの位置を取得
                int rowIndex = visibleTable.getComparedTableRowIndex(rowGroup);
                // 行グループリストの指定位置に行グループを追加
                rowGroupList.add(rowIndex, rowGroup);
                // 行グループリストの指定位置に行を追加した場合の表示・非表示を設定
                BkupAlarmGenSttnListCellOnOff.setInsertRowGroupCellOnOff(rowGroupList, rowIndex);
                // 表示されているテーブルの指定位置に行グループを挿入
                visibleTable.insertTableRowGroup(rowGroup, rowIndex);
            }
        }
    }

    /**
     * <p>[概 要] 多発マスク解除イベントが発生した場合に呼ばれます。</p>
     * <p>[詳 細] テーブルの描画に関する処理をダブルバッファリングで実装します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param readHelper   警報キャッシュを参照する際に使用するヘルパーオブジェクト
     * @param rowGroupList 行グループリスト
     * @throws AlarmCacheException 警報キャッシュの I/O に失敗した場合
     */
    private void evtMaskOff(Object readHelper, List rowGroupList) throws AlarmCacheException {

        if (MHH.isDebug()) {
            MHH.debug("多発マスク解除イベント処理開始");
        }
        // B系警報発生状況一覧機能で使用する警報情報リスト
        List alarmInfoList = null;
        // B系警報発生状況一覧機能多発マスク解除イベントで使用する警報キャッシュの参照処理のオブジェクトを生成
        ManyAlrmMskUnLockCacheReader reader = new ManyAlrmMskUnLockCacheReader();
        // 警報キャッシュマネージャを取得
        AlarmCacheManager manager = AlarmCacheManager.getInstance();
        // 警報キャッシュの参照処理を実行
        alarmInfoList = (List) manager.readCache(reader, readHelper);
        // 多発マスク解除通知イベントのパラメータ情報を取得
        ManyAlrmMskUnLockEventParameters parameters = (ManyAlrmMskUnLockEventParameters) readHelper;
        // 画面上に多発マスク解除の警報情報が存在するかを判定するフラグ
        boolean isFinder = false;

        // 多発マスク解除イベントのパラメータ情報より発生警報IDを取得
        long genId = parameters.getGenIdList()[0];

        int rowGroupListCount = rowGroupList.size();
        for (int i = 0; i < rowGroupListCount; i++) {

            // 行グループリストより行グループを取得
            BkupAlarmGenSttnListRowGroup rowGroup = (BkupAlarmGenSttnListRowGroup) rowGroupList.get(i);

            // 発生警報IDが一致した場合
            if (genId == rowGroup.getAlarmInfo().getGenId()) {

                // キャッシュから取得した項目が0件の場合
                if (alarmInfoList.isEmpty()) {

                    // 行グループリストより行グループを削除
                    rowGroupList.remove(i);
                } else {

                    // 警報情報リストよりB系警報発生状況一覧機能で使用する警報情報を取得
                    BkupAlarmGenSttnListAlarmInfo alarmInfo = (BkupAlarmGenSttnListAlarmInfo) alarmInfoList.get(0);

                    // 警報情報より行グループを作成
                    BkupAlarmGenSttnListRowGroup newRowGroup = new BkupAlarmGenSttnListRowGroup(this, alarmInfo);

                    // 行グループリストの指定位置の行グループを更新
                    rowGroupList.set(i, newRowGroup);
                }
                isFinder = true;
                break;
            }
        }

        // 画面上にマスク解除の警報情報が存在しない場合
        if (!isFinder && !alarmInfoList.isEmpty()) {

            // 警報情報リストよりＢ系警報発生状況一覧機能で使用する警報情報を取得
            BkupAlarmGenSttnListAlarmInfo alarmInfo =
                (BkupAlarmGenSttnListAlarmInfo) alarmInfoList.get(0);

            // 警報情報より行グループを作成
            BkupAlarmGenSttnListRowGroup rowGroup =
                new BkupAlarmGenSttnListRowGroup(this, alarmInfo);

            // 行グループリストの指定位置の行グループを更新
            rowGroupList.add(rowGroup);
        }
    }
    /**
     * <p>[概 要] 特定作業中更新イベントが発生した場合に呼ばれます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] ダブルバッファリングしなかった場合の処理です。</p>
     * @param parameters 特定作業中更新イベントのパラメータ情報
     */
    private void evtUpdTokutei(TokuteiFlgEventParameters parameters) {

        if (MHH.isDebug()) {
            MHH.debug("特定作業中イベント処理開始");
        }
        // 表示されているテーブルを取得
        BaseTable visibleTable = getVisibleTable();
        // 表示されているテーブルより行グループリストを取得
        List rowGroupList = visibleTable.getSnapShotGroupRowList();
        // B系警報発生状況一覧機能で使用する警報情報
        BkupAlarmGenSttnListAlarmInfo alarmInfo;

        int billIdListCount = parameters.getBillIdList().length;
        for (int i = 0; i < billIdListCount; i++) {

            int rowGroupListCount = rowGroupList.size();
            for (int j = 0; j < rowGroupListCount; j++) {

                // 行グループリストより行グループを取得
                BkupAlarmGenSttnListRowGroup rowGroup = (BkupAlarmGenSttnListRowGroup) rowGroupList.get(j);
                // この行グループに紐付く警報情報を取得
                alarmInfo = (BkupAlarmGenSttnListAlarmInfo) rowGroup.getAlarmInfo();
                // ビルIDが一致した場合
                if (parameters.getBillIdList()[i].equals(alarmInfo.getBillId())) {

                    // 行グループより1行目の行を取得
                    FirstTableRow firstRow =
                        (FirstTableRow) rowGroup.getTableRow(GenSttnRowGroupConstants.FIRST_TABLE_ROW);

                    // 1行目の行よりセルスタイルを取得
                    BaseCellStyle cellStyle = firstRow.getCellStyleAt(BkupAlarmGenSttnListRowGroup.CELL_BILL);

                    // 特定作業中フラグが特定作業有りだった場合
                    if (alarmInfo.getTokuteiOnFlg() == TokuteiFlgConstants.FLAG_ON) {

                        // 特定作業中フラグを特定作業無しに設定
                        alarmInfo.setTokuteiOnFlg(TokuteiFlgConstants.FLAG_OFF);
                        // 垂直位置設定(上)
                        cellStyle.setVerticalAlignment(JLabel.TOP);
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
                        // 垂直位置設定(中央)
                        cellStyle.setVerticalAlignment(JLabel.CENTER);
                        // セル文字サイズ
                        cellStyle.setFont(FontFactory.getDefaultBoldFont());
                    }
                }
            }
        }
    }

    /**
     * <p>[概 要] 特定作業中更新イベントが発生した場合に呼ばれます。</p>
     * <p>[詳 細] テーブルの描画に関する処理をダブルバッファリングで実装します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param parameters   特定作業中更新イベントのパラメータ情報
     * @param rowGroupList 行グループリスト
     */
    private void evtUpdTokutei(TokuteiFlgEventParameters parameters, List rowGroupList) {

        if (MHH.isDebug()) {
            MHH.debug("特定作業中イベント処理開始");
        }
        // B系警報発生状況一覧機能で使用する警報情報
        BkupAlarmGenSttnListAlarmInfo alarmInfo;

        int billIdListCount = parameters.getBillIdList().length;
        for (int i = 0; i < billIdListCount; i++) {

            int rowGroupListCount = rowGroupList.size();
            for (int j = 0; j < rowGroupListCount; j++) {

                // 行グループリストより行グループを取得
                BkupAlarmGenSttnListRowGroup rowGroup = (BkupAlarmGenSttnListRowGroup) rowGroupList.get(j);
                // この行グループに紐付く警報情報を取得
                alarmInfo = (BkupAlarmGenSttnListAlarmInfo) rowGroup.getAlarmInfo();
                // ビルIDが一致した場合
                if (parameters.getBillIdList()[i].equals(alarmInfo.getBillId())) {

                    // 行グループより1行目の行を取得
                    FirstTableRow firstRow =
                        (FirstTableRow) rowGroup.getTableRow(GenSttnRowGroupConstants.FIRST_TABLE_ROW);

                    // 1行目の行よりセルスタイルを取得
                    BaseCellStyle cellStyle = firstRow.getCellStyleAt(BkupAlarmGenSttnListRowGroup.CELL_BILL);

                    // 特定作業中フラグが特定作業有りだった場合
                    if (alarmInfo.getTokuteiOnFlg() == TokuteiFlgConstants.FLAG_ON) {

                        // 特定作業中フラグを特定作業無しに設定
                        alarmInfo.setTokuteiOnFlg(TokuteiFlgConstants.FLAG_OFF);
                        // 垂直位置設定(上)
                        cellStyle.setVerticalAlignment(JLabel.TOP);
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
                        // 垂直位置設定(中央)
                        cellStyle.setVerticalAlignment(JLabel.CENTER);
                        // セル文字サイズ
                        cellStyle.setFont(FontFactory.getDefaultBoldFont());
                    }
                }
            }
        }
    }

    /**
     * <p>[概 要] 警報ＩＤ重複チェックを行うためのHashSetを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param anAlarmInfoList 警報情報リスト
     * @return 警報ＩＤ重複チェック用HashSet
     */
    private HashSet getGenIdCheckSet(List anAlarmInfoList) {

        // 警報ＩＤ重複チェックを行うための変数
        HashSet genIdCheckSet = new HashSet();

        // 警報キャッシュ参照リスト件数分処理繰返し
        int alarmInfoListCount = anAlarmInfoList.size();
        for (int i = 0; i < alarmInfoListCount; i++) {

            // 警報情報取得
            BkupAlarmGenSttnListAlarmInfo alarmInfo = (BkupAlarmGenSttnListAlarmInfo) anAlarmInfoList.get(i);
            // 警報ＩＤ重複チェック用の変数に設定
            genIdCheckSet.add(new Long(alarmInfo.getGenId()));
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
     * @param readHelper 警報キャッシュを参照する際に使用するヘルパーオブジェクト
     * @return 行グループ削除フラグ
     */
    private boolean judgeDeleteRowGroup(HashSet genIdCheckSet,
            BkupAlarmGenSttnListRowGroup rowGroup,
            Object readHelper) {

        // 監視業務で使用するイベントのパラメータ情報を取得
        IMonitoringEventParameters eventParameters = (IMonitoringEventParameters) readHelper;
        // 非同期警報受信通知イベントのパラメータ情報が存在する場合
        if (eventParameters != null) {

            // イベントパラメータのビルＩＤが行グループのビルＩＤと等しい
            // かつ、行グループに紐付く発生警報ＩＤが警報キャッシュに存在しない場合
            if (eventParameters.getBillId() != null
                    && eventParameters.getBillId().equals(rowGroup.getAlarmInfo().getBillId())
                    && !genIdCheckSet.contains(new Long(rowGroup.getAlarmInfo().getGenId()))) {

                // 対象の行グループ削除
                return true;
            }
        }
        // 条件に一致しない場合、削除処理を行わない
        return false;
    }

    /**
     * <p>[概 要] イベントが通知されたときに最新のビル情報をすべての行に更新します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newRowGroupList 行グループリスト
     * @param readHelper 警報キャッシュを参照する際に使用するヘルパーオブジェクト
     */
    private void setTableBillInfo(List newRowGroupList, Object readHelper) {

        // 最新状態保持・取得クラス生成
        GenSttnListNewestStatCreator newestStatCreator = new GenSttnListNewestStatCreator(readHelper);

        // B系警報発生状況一覧機能で使用する警報情報
        BkupAlarmGenSttnListAlarmInfo alarmInfo;
        // B系警報発生状況一覧機能で使用する行グループ
        BkupAlarmGenSttnListRowGroup rowGroup;
        // 1行目
        FirstTableRow firstRow;

        // テーブルの行グループのサイズ
        int rowGroupListCount = newRowGroupList.size();
        for (int i = 0; i < rowGroupListCount; i++) {

            // 行グループリストより行グループを取得
            rowGroup = (BkupAlarmGenSttnListRowGroup) newRowGroupList.get(i);
            // この行グループに紐付く警報情報を取得
            alarmInfo = (BkupAlarmGenSttnListAlarmInfo) rowGroup.getAlarmInfo();

            // ビルＩＤに紐付く最新の警報情報取得
            GenSttnListNewestAlarmInfo newestBillStatAlarmInfo
                = newestStatCreator.getNewestBillStatAlarmInfo(alarmInfo.getBillId());

            if (newestBillStatAlarmInfo != null) {
                // 警報情報に最新のビル情報更新
                // 特定作業中フラグ
                alarmInfo.setTokuteiOnFlg(newestBillStatAlarmInfo.getTokuteiOnFlg());
                // エンジン有無
                alarmInfo.setEngFlag(newestBillStatAlarmInfo.getEngFlag());
                // 簡易RE有無フラグ
                alarmInfo.setBkupREFlag(newestBillStatAlarmInfo.getBkupREFlag());

                // 警報情報に最新の発生中警報情報更新
                // 停電(M系)
                alarmInfo.setPowerFailM(newestBillStatAlarmInfo.getPowerFailM());
                // 停電(B系)
                alarmInfo.setPowerFailB(newestBillStatAlarmInfo.getPowerFailB());

                // セル状態の更新
                if (rowGroup.getCellBillFlag()) {
                    // *** 1行目セルスタイル更新 *** //
                    firstRow = (FirstTableRow) rowGroup.getTableRow(GenSttnRowGroupConstants.FIRST_TABLE_ROW);
                    // セルスタイルを取得
                    BaseCellStyle cellStyle = firstRow.getCellStyleAt(BkupAlarmGenSttnListRowGroup.CELL_BILL);

                    // 特定作業中フラグが特定作業有りだった場合
                    if (alarmInfo.getTokuteiOnFlg() == TokuteiFlgConstants.FLAG_ON) {

                        // 垂直位置設定(中央)
                        cellStyle.setVerticalAlignment(JLabel.CENTER);
                        // 特定作業用赤色に設定
                        cellStyle.setForeground(ScreenColorConstants.CHAR_SPE_WORK_SPRE);
                        // セル文字サイズ
                        cellStyle.setFont(FontFactory.getDefaultBoldFont());
                    // 特定作業中フラグが特定作業無しだった場合
                    } else if (alarmInfo.getTokuteiOnFlg() == TokuteiFlgConstants.FLAG_OFF) {

                        // 垂直位置設定(上)
                        cellStyle.setVerticalAlignment(JLabel.TOP);
                        // 特定作業用黒色に設定
                        cellStyle.setForeground(ScreenColorConstants.CHAR_BASE);
                        // セル文字サイズ
                        cellStyle.setFont(FontFactory.getDefaultPlainFont());
                    }
                }
            }

            // ビルＩＤ・フロアＣＤに紐付く最新の警報情報取得
            GenSttnListNewestAlarmInfo newestBillFloorStatAlarmInfo
                = newestStatCreator.getNewestBillFloorStatAlarmInfo(alarmInfo.getBillId(), alarmInfo.getFloorCd());

            if (newestBillFloorStatAlarmInfo != null) {
                // 警報情報に最新の警報情報更新
                // 最新RE試験中フラグ
                alarmInfo.setNewestResikenFlg(newestBillFloorStatAlarmInfo.getNewestResikenFlg());
                // 最新M系異常中フラグ
                //v3_1-43 削除行
                //alarmInfo.setNewestMTroublecFlg(newestBillFloorStatAlarmInfo.getNewestMTroublecFlg());
            }


            // 監視装置ＩＤに紐付く最新の警報情報取得
            GenSttnListNewestAlarmInfo newestSetsubiStatAlarmInfo
                = newestStatCreator.getNewestSetsubiStatAlarmInfo(alarmInfo.getSotiId());

            if (newestSetsubiStatAlarmInfo != null) {
                // 最新装置試験中フラグ
                alarmInfo.setNewestSikenFlg(newestSetsubiStatAlarmInfo.getNewestSikenFlg());
                // 最新新設中試験モードフラグ
                alarmInfo.setNewestSinsetuFlg(newestSetsubiStatAlarmInfo.getNewestSinsetuFlg());
            }
            if (MHH.isDebug()) {
                MHH.debug("画面" + i + "番目のM系異常中フラグ⇒" + alarmInfo.getNewestMTroublecFlg());
            }
        }
        // 最新状態保持・取得クラス初期化処理
        newestStatCreator.clear();
    }

    /**
     * <p>[概 要] ボタンを活性化または非活性化にします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void doEnabledButton() {

        // 表示されているテーブルを取得
        BaseTable visibleTable = getVisibleTable();

        // 表示されているテーブルに該当データがない場合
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

    /**
     * <p>[概 要] セルの背景色設定処理を行います。</p>
     * <p>[詳 細] 背景色の設定を行います。</p>
     * <p>[備 考] 背景色（淡灰色）を設定します。</p>
     * <p>[履 歴] v3_1-43 追加</p>
     * @param cellStyleAt セル
     */
    private static void setCellColorbyCellStyleNotM(BaseCellStyle cellStyleAt) {
        cellStyleAt.setBackground(ScreenColorConstants.BACK_MAIN_MONITORING_LINE);
    }

    /**
     * <p>[概 要] Ｂ系監視中のセルの背景色設定処理を行います。</p>
     * <p>[詳 細] 背景色の設定を行います。</p>
     * <p>[備 考] 多発マスク設定時もセルの背景色（薄黄色）を設定します。</p>
     * <p>[履 歴] v3_1-43追加</p>
     * @param cellStyleAt セル
     */
    private static void setCellColorStyleBkupMonitoring(BaseCellStyle cellStyleAt) {
        cellStyleAt.setBackground(BaseColorConstants.BACK_TABLE_CELL);
    }

    /**
     * <p>[概 要] 行グループを削除します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 手動並び替え、OPCデフォルトソートされたことがない場合かつ、
     *            ダブルバッファリングしない場合に利用します。</p>
     * <p>[履 歴] v3_1-43 追加</p>
     * @param rowGroupList 行グループリスト
     * @param baseTable 表示テーブル
     * @param rangeCount 削除範囲のカウンタ
     * @param rowIndex 削除行インデックス
     */
    private void removeRangeRowGroup(List rowGroupList, BaseTable baseTable, int rangeCount, int rowIndex) {

        int rowGroupListCount = rowGroupList.size();

        for (int j = rowGroupListCount - 1; j >= rowIndex; j--) {

            //指定したインデックスの範囲で行グループを削除する。
            if (rowGroupListCount > 0
                && rangeCount > 0
                && j < rangeCount + rowIndex
                && j >= rowIndex) {

                IBaseTableRowGroup removeTarget = (IBaseTableRowGroup) rowGroupList.remove(j);

                //行グループリストの指定位置の行を削除した場合の表示・非表示を設定
                BkupAlarmGenSttnListCellOnOff.setDeleteRowGroupCellOnOff(rowGroupList, j);

                //表示されているテーブルより行グループを削除
                baseTable.removeTableRowGroup(removeTarget);
            }
        }
    }

    /**
     * <p>[概 要] ソート済みのビルグループを挿入します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 手動並び替え、OPCデフォルトソートされたことがない場合かつ、
     *            ダブルバッファリングしない場合に利用します。</p>
     * <p>[履 歴] v3_1-43 追加</p>
     * @param sortRowGroupList ソート済みの行グループリスト
     * @param rowGroupList 画面に表示させる行グループリスト
     * @param baseTable 表示テーブル
     * @param insIndex 挿入位置
     */
    private void insertSortRowGroup(List sortRowGroupList,
                                      List rowGroupList, BaseTable baseTable, int insIndex) {

        //ソート済みの行グループリスト行数分ループする
        for (int j = 0; j < sortRowGroupList.size(); j++) {
            //警報から行グループを生成する
            BkupAlarmGenSttnListRowGroup sortRowGroup =
                (BkupAlarmGenSttnListRowGroup)sortRowGroupList.get(j);

            // 行グループリストの指定位置に行グループを追加
            rowGroupList.add(insIndex + j, sortRowGroup);

            // 表示されているテーブルの指定位置に行グループを挿入
            baseTable.insertTableRowGroup(sortRowGroup, insIndex + j);

            // 行グループリストの指定位置に行を追加した場合の表示・非表示を設定
            BkupAlarmGenSttnListCellOnOff.setInsertRowGroupCellOnOff(rowGroupList, insIndex + j);
        }
    }
}

/*
 * $Log: BkupAlarmGenSttnListCL.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */
