package jp.co.ntt_f.ops.client.monitoring.monitoring.gensttn.trblgensttnlist;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
// IV-V1-2-3 追加開始
import java.awt.Color;
import java.awt.Cursor;
import java.awt.event.MouseEvent;
import java.awt.event.MouseMotionListener;
// IV-V1-2-3 追加終了
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import javax.swing.JLabel;
import javax.swing.SwingUtilities;
// IV-V1-2-3 追加行
import javax.swing.ImageIcon;
// IV-V1-2-1 追加開始
import javax.swing.JScrollPane;
import javax.swing.JViewport;
// IV-V1-2-1 追加終了
//v2_2-14 追加行
import javax.swing.border.LineBorder;
import jp.co.ntt_f.ops.base.util.log.FatalErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.client.base.control.ClientCommonInfo;
import jp.co.ntt_f.ops.client.base.gui.adapter.CloseButtonActionAdapter;
import jp.co.ntt_f.ops.client.base.gui.adapter.ContentPaneComponentAdapter;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseButton;
// IV-V1-2-1 変更行
//import jp.co.ntt_f.ops.client.base.gui.widgets.BaseCellStyle;
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.BaseCellStyle;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseFocusTraversalPolicy;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseLabel;
import jp.co.ntt_f.ops.client.base.gui.widgets.BasePanel;
// IV-V1-2-1 変更行
//import jp.co.ntt_f.ops.client.base.gui.widgets.BaseTable;
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.BaseTable;
// IV-V1-2-1 追加行
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.BaseTableDataModel;
// IV-V1-2-1 削除開始
//import jp.co.ntt_f.ops.client.base.gui.widgets.BaseTableCellInfo;
//import jp.co.ntt_f.ops.client.base.gui.widgets.BaseTableDataView;
// IV-V1-2-1 削除終了
// IV-V1-2-1 変更開始
//import jp.co.ntt_f.ops.client.base.gui.widgets.IBaseTableRow;
//import jp.co.ntt_f.ops.client.base.gui.widgets.IBaseTableRowGroup;
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.IBaseTableRow;
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.IBaseTableRowGroup;
// IV-V1-2-1 変更終了
import jp.co.ntt_f.ops.client.base.util.ClientUtil;
import jp.co.ntt_f.ops.client.base.util.CsvHelperException;
import jp.co.ntt_f.ops.client.base.util.FontFactory;
import jp.co.ntt_f.ops.client.base.util.XsltHelperException;
//v2_2-14 追加行
import jp.co.ntt_f.ops.client.common.constants.BaseColorConstants;
import jp.co.ntt_f.ops.client.common.constants.ClientCommonPathConstants;
import jp.co.ntt_f.ops.client.common.constants.DialogConstants;
import jp.co.ntt_f.ops.client.common.constants.ScreenColorConstants;
import jp.co.ntt_f.ops.client.common.util.misc.FileNameMaker;
import jp.co.ntt_f.ops.client.common.util.misc.HtmlUtil;
import jp.co.ntt_f.ops.client.monitoring.monitoring.base.AbstractAsyncFrame;
// IV-V1-2-1 変更行
//import jp.co.ntt_f.ops.client.monitoring.monitoring.base.IDoubleBufferedTableOwner;
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.IDoubleBufferedTableOwner;
import jp.co.ntt_f.ops.client.monitoring.monitoring.base.IFilterParentFrame;
import jp.co.ntt_f.ops.client.monitoring.monitoring.base.IMonitoringEventParameters;
import jp.co.ntt_f.ops.client.monitoring.monitoring.base.ManyAlrmMskUnLockEventParameters;
import jp.co.ntt_f.ops.client.monitoring.monitoring.base.MonitoringDialog;
import jp.co.ntt_f.ops.client.monitoring.monitoring.base.MonitoringEvent;
import jp.co.ntt_f.ops.client.monitoring.monitoring.base.TokuteiFlgEventParameters;
// IV-V1-2-1 追加行
import jp.co.ntt_f.ops.client.monitoring.monitoring.common.TextHelper;
import jp.co.ntt_f.ops.client.monitoring.monitoring.common.DoubleBufferingJuge;
import jp.co.ntt_f.ops.client.monitoring.monitoring.common.constants.GenRestDistingConstants;
import jp.co.ntt_f.ops.client.monitoring.monitoring.common.constants.UdgenScrDispFlgConstants;
import jp.co.ntt_f.ops.client.monitoring.monitoring.commonitormanage.commonitormanage.AlarmCacheException;
import jp.co.ntt_f.ops.client.monitoring.monitoring.commonitormanage.commonitormanage.AlarmCacheManager;
import jp.co.ntt_f.ops.client.monitoring.monitoring.commonitormanage.commonitormanage.MonitoringScreenManager;
import jp.co.ntt_f.ops.client.monitoring.monitoring.gensttn.common.GenSttnListComparator;
import jp.co.ntt_f.ops.client.monitoring.monitoring.gensttn.common.GenSttnListCsvWriter;
import jp.co.ntt_f.ops.client.monitoring.monitoring.gensttn.common.GenSttnListNewestAlarmInfo;
import jp.co.ntt_f.ops.client.monitoring.monitoring.gensttn.common.GenSttnListNewestStatCreator;
import jp.co.ntt_f.ops.client.monitoring.monitoring.gensttn.common.GenSttnListPrinter;
import jp.co.ntt_f.ops.client.monitoring.monitoring.gensttn.common.GenSttnListSystemDefaultSorter;
import jp.co.ntt_f.ops.client.monitoring.monitoring.gensttn.common.constants.GenSttnRowGroupConstants;
import jp.co.ntt_f.ops.client.monitoring.monitoring.gensttn.trblgensttnlist.TrblGenSttnListRowGroup.FirstTableRow;
// CWK2-0091 MA 追加開始
import jp.co.ntt_f.ops.client.monitoring.monitoring.gensttn.trblgensttnlist.TrblGenSttnListRowGroup.FourthTableRow;
import jp.co.ntt_f.ops.client.monitoring.monitoring.gensttn.trblgensttnlist.TrblGenSttnListRowGroup.ThirdTableRow;
// CWK2-0091 MA 追加終了
// CWK2-0101PT2 削除行
//import jp.co.ntt_f.ops.client.monitoring.monitoring.gensttn.trblgensttnlist.TrblGenSttnListRowGroup.FourthTableRow;
// CWK2-0185SI4 削除行
//import jp.co.ntt_f.ops.client.monitoring.monitoring.gensttn.trblgensttnlist.TrblGenSttnListRowGroup.ThirdTableRow;
import jp.co.ntt_f.ops.client.monitoring.monitoring.gensttn.trblgensttnlistfilter.TrblGenSttnListFilterCL;
import jp.co.ntt_f.ops.client.support.general.menuindicator.menuindicator.MenuIndicatorCL;
import jp.co.ntt_f.ops.client.support.general.sort.sort.ISortCondInputCallBack;
import jp.co.ntt_f.ops.client.support.general.sort.sort.SortCondInputCL;
import jp.co.ntt_f.ops.client.support.general.sort.sort.SortCondInputCP;
//v2_2-22 追加開始
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.common.constants.ShindanStateFlgConstants;
//v2_2-22 追加終了
import jp.co.ntt_f.ops.common.constants.TokuteiFlgConstants;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
// IV-V1-2-1 削除開始
//import com.klg.jclass.table.JCCellRange;
//import com.klg.jclass.table.JCTableEnum;
// IV-V1-2-1 削除終了
// IV-V1-2-1 追加行
import jp.co.ntt_f.ops.client.base.util.GraphicsUtil;

/**
 * <p>[概 要] 設備監視システム 故障発生状況一覧機能の画面です。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] JDK 21.0.8, Raspberry 1.4.1</p>
 * <p>[履 歴] 2006/02/15 CWK2-0089 SI3 対応。
 *            2006/04/20 CWK2-0185 SI4 対応。
 *            2006/06/21 CWK2-0101 PT2 対応。
 *            2006/08/24 CWK2-0087 FC2 対応。
 *            2006/09/06 CWK2-0050 PT3 対応。
 *            2006/10/20 CWK2-0091 MA  対応。
 *            2007/01/11 v2_2-14,22 変更
 *            2007/09/19 v3_1-20 変更
 *            2008/03/10 CW31-0324SI 修正
 *            2012/02/06 II-V1-5(Mantis620) 変更
 *            2026/04/08 IV-V1-2-1 変更
 * 　　　　　　2026/04/13 IV-V1-2-3 変更</p>
 * <p>Copyright(c) 2005,2027 NTT Anode Energy Corporation. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 西村 正英
 * @author 2006/02/15 橋本 浩一 CWK2-0089 SI3 バグ修正
 * @author 2006/04/20 梶村 健太 CWK2-0185 SI4 バグ修正
 * @author 2006/06/21 梶村 健太 CWK2-0101 PT2 バグ修正
 * @author 2006/08/24 鈴木 加奈 CWK2-0087 FC2 メッセージ変更
 * @author 2006/09/06 西村 正英 CWK2-0050 PT3 バグ修正
 * @author 2006/10/20 原口 雅則 CWK2-0091 MA  バグ修正
 * @author 2007/01/11 李 可 v2_2-14,22 変更
 * @author 2007/09/19 方 頴慧 v3_1-20 変更
 * @author 2008/03/10 方 頴慧 CW31-0324SI 修正
 * @author 2012/02/06 轟 鉄也 II-V1-5(Mantis620) 変更
 * @author 2026/04/08 松山 勝彦 IV-V1-2-1 変更
 * @author 2026/04/13 金 スヒョン IV-V1-2-3 変更
 */
public class TrblGenSttnListCL extends AbstractAsyncFrame
    implements IDoubleBufferedTableOwner, IFilterParentFrame, ISortCondInputCallBack {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: TrblGenSttnListCL.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * デバッグログを出力するための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
        .getMessageHandlingHelper(TrblGenSttnListCL.class);

    /**
     * 機能 ID に故障発生状況一覧の画面 ID を設定します。
     */
    public static final String FUNCTION_ID = "A020100";

    /**
     * 機能名に故障発生状況一覧の画面名を設定します。
     */
    static final String FUNCTION_NAME = "故障発生状況一覧";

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
            {"警報内容", "10"},
            {"対応分類", "11"}
    };

    // CWK2-0050 PT3 追加開始
    /**
     * マウスアダプターです。
     */
    private TrblGenSttnListMouseAdapter mouseAdapter = new TrblGenSttnListMouseAdapter(this);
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
     * 故障発生状況一覧テーブルです。
     */
    private BaseTable tableTrblGenSttnList = null;

    /**
     * 故障発生状況一覧バッファテーブルです。
     */
    private BaseTable bufferTableTrblGenSttnList = null;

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

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public TrblGenSttnListCL() {
        //v3_1-20 変更行
        //super(1024);
        //IV-V1-2-1 変更行
        //super(1088);
        super(1163 + GraphicsUtil.WINDOW_MARGIN_RIGHT + GraphicsUtil.WINDOW_MARGIN_LEFT);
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
        //v3_1-20 変更行
        //this.setBounds(ClientUtil.getKeepRectangle(FUNCTION_ID, 1024, 700));
        //IV-V1-2-1 変更行
        //this.setBounds(ClientUtil.getKeepRectangle(FUNCTION_ID, 1088, 700));
        this.setBounds(ClientUtil.getKeepRectangle(FUNCTION_ID, 
            1163 + GraphicsUtil.WINDOW_MARGIN_RIGHT + GraphicsUtil.WINDOW_MARGIN_LEFT, 
            700 + GraphicsUtil.WINDOW_MARGIN_TOP + GraphicsUtil.WINDOW_MARGIN_BOTTOM));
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
            //panelMain.add(getTableTrblGenSttnList(), null);
            //panelMain.add(getBufferTableTrblGenSttnList(), null);
            //panelMain.add(getPanelFooter(), null);
            // IV-V1-2-1 削除終了

            // IV-V1-2-1 追加開始
            // スクロールバーの表示設定を垂直は必要になったら表示、水平も必要になったら表示に設定して生成
            sPane = new JScrollPane(JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED, JScrollPane.HORIZONTAL_SCROLLBAR_AS_NEEDED);
            sPane.setLocation(8, 109);
            sPane.setSize(1137, 516);
            sPane.setViewport(new JViewport());
            sPane.getViewport().setBackground(BaseColorConstants.BACK_WIDGETS);
            sPane.setBorder(new LineBorder(Color.BLACK, 0));
            sPane.setVisible(true);
            
            // ヘッダーテーブル作成
            headerTable = createTable();
            
            // カラムヘッダーを生成
            IBaseTableRowGroup columnHeader = TrblGenSttnListRowGroup.createColumnHeader(this);
            
            // ヘッダーテーブルにカラムヘッダーを設定
            headerTable.setColumnHeader(columnHeader);
            headerTable.setLocation(8, 40);
            headerTable.setSize(1120, 69);
            
            // これをしないと警報情報表示用のテーブルとサイズがずれてしまうため
            JScrollPane sPaneHeader = new JScrollPane(JScrollPane.VERTICAL_SCROLLBAR_NEVER, JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);
            sPaneHeader.setLocation(8, 40);
            sPaneHeader.setSize(1120, 69);
            sPaneHeader.setVisible(true);
            sPaneHeader.setViewportView(headerTable);
            sPaneHeader.setBorder(new LineBorder(Color.BLACK, 0));
            // スクロールペインのスクロールバー表示領域の背景色を設定
            sPaneHeader.getViewport().setBackground(BaseColorConstants.BACK_WIDGETS);
            panelMain.add(sPaneHeader,null);
            
            // テーブル作成
            getTableTrblGenSttnList();
           
            // バッファーテーブル作成
            getBufferTableTrblGenSttnList();
           
            panelMain.add(sPane,null);
            // IV-V1-2-1 追加終了
            panelMain.add(getPanelFooter(), null);

            // コンテントペインコンポーネントリスナーを生成
            ContentPaneComponentAdapter cpca = new ContentPaneComponentAdapter();
            // 描画する領域の高さを設定
            cpca.setViewHeight(665);
            // ヘッダ区画の高さを設定
            // IV-V1-2-1 変更開始
            //cpca.setHeaderHeight(40);
            cpca.setHeaderHeight(109);
            // リサイズコンポネント区画の最低描画の高さを設定
            //cpca.setMinimumResizeHeight(161);
            cpca.setMinimumResizeHeight(80);
            // IV-V1-2-1 変更終了
            // フッタ区画の高さを設定
            cpca.setFooterHeight(40);
            // リサイズと再配置するコンポーネントを登録
            // IV-V1-2-1 削除開始
            //cpca.addResizeComponent(getTableTrblGenSttnList());
            //cpca.addResizeComponent(getBufferTableTrblGenSttnList());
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
            //v3_1-20 修正行
            //panelHeader.setSize(1002, 30);
            panelHeader.setSize(1062, 30);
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
            panelFooter.setLocation(8, 635);
            //v3_1-20 修正行
            //panelFooter.setSize(1002, 50);
            // IV-V1-2-1変更行
            //panelFooter.setSize(1062, 50);
            panelFooter.setSize(1137, 50);
            //v2_2-14 追加開始
            panelFooter.add(getFootLabel1(), null);
            panelFooter.add(getFootLabel2(), null);
            panelFooter.add(getFootLabel3(), null);
            //v2_2-14 追加終了
            panelFooter.add(getButtonClose(), null);
        }
        return panelFooter;
    }

    /**
     * <p>[概 要] フッターラベル１を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] v2_2-14 追加</p>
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
     * <p>[履 歴] v2_2-14 追加</p>
     * @return フッターラベル２
     */
    private BaseLabel getFootLabel2() {
        BaseLabel footlabel2 = new BaseLabel();
        footlabel2.setBackground(ScreenColorConstants.BACK_MAIN_TRBL_LINE);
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
     * <p>[履 歴] v2_2-14 追加</p>
     * @return フッターラベル３
     */
    private BaseLabel getFootLabel3() {
        BaseLabel footlabel3 = new BaseLabel("の設備は情報更新できません");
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
     * <p>[概 要] 故障発生状況一覧テーブルを返します。</p>
     * <p>[詳 細] カラムヘッダーを生成します。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 故障発生状況一覧テーブル
     */
    private BaseTable getTableTrblGenSttnList() {

        if (tableTrblGenSttnList == null) {

            tableTrblGenSttnList = createTable();
            // テーブルのサイズと位置を設定
            // IV-V1-2-1 変更行
            //tableTrblGenSttnList.setLocation(8, 40);
            tableTrblGenSttnList.setLocation(0, 0);
            //v3_1-20 変更行
            //tableTrblGenSttnList.setSize(1002, 585);
            // IV-V1-2-1 削除行
            //tableTrblGenSttnList.setSize(1062, 585);
            // テーブルを表示に設定
            tableTrblGenSttnList.setVisible(true);
        }
        return tableTrblGenSttnList;
    }

    /**
     * <p>[概 要] 故障発生状況一覧バッファテーブルを返します。</p>
     * <p>[詳 細] カラムヘッダーを生成します。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 故障発生状況一覧バッファテーブル
     */
    private BaseTable getBufferTableTrblGenSttnList() {

        if (bufferTableTrblGenSttnList == null) {

            bufferTableTrblGenSttnList = createTable();
            // バッファテーブルのサイズと位置を設定
            //v3_1-20 変更行
            // IV-V1-2-1 変更行
            //bufferTableTrblGenSttnList.setLocation(8, 40);
            bufferTableTrblGenSttnList.setLocation(0, 0);
            //bufferTableTrblGenSttnList.setSize(1002, 585);
            // IV-V1-2-1 削除行
            //bufferTableTrblGenSttnList.setSize(1062, 585);
            // バッファテーブルを非表示に設定
            bufferTableTrblGenSttnList.setVisible(false);
        }
        return bufferTableTrblGenSttnList;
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
        //IBaseTableRowGroup columnHeader = TrblGenSttnListRowGroup.createColumnHeader(this);

        // テーブルにカラムヘッダーを設定
        //table.setColumnHeader(columnHeader, TrblGenSttnListRowGroup.TABLE_COLUMN_WIDTH);
        //v3_1-20 変更開始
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
        // テーブルのカラムヘッダーのスパン(マージ)を設定
        //table.addSpannedRange(new JCCellRange(0, 0, 2, 0));
        //table.addSpannedRange(new JCCellRange(0, 1, 2, 1));
        //table.addSpannedRange(new JCCellRange(0, 2, 2, 2));
        //table.addSpannedRange(new JCCellRange(0, 3, 2, 3));
        //table.addSpannedRange(new JCCellRange(0, 4, 0, 4));
        //table.addSpannedRange(new JCCellRange(0, 5, 2, 5));
        //table.addSpannedRange(new JCCellRange(0, 6, 2, 6));
        //table.addSpannedRange(new JCCellRange(0, 7, 0, 8));
        //table.addSpannedRange(new JCCellRange(0, 9, 0, 12));
        //table.addSpannedRange(new JCCellRange(1, 7, 2, 7));
        //table.addSpannedRange(new JCCellRange(1, 8, 2, 8));
        //table.addSpannedRange(new JCCellRange(1, 9, 2, 9));
        //table.addSpannedRange(new JCCellRange(1, 10, 2, 10));
        //table.addSpannedRange(new JCCellRange(1, 11, 2, 11));
        //table.addSpannedRange(new JCCellRange(1, 12, 2, 12));
        //v3_1-20 変更終了
        // IV-V1-2-1 削除終了

        // IV-V1-2-3 追加開始
        // テーブルのデータモデルを生成
        BaseTableDataModel model = new BaseTableDataModel();
        BaseTable table = new BaseTable(model, TrblGenSttnListRowGroup.TABLE_COLUMN_WIDTH) {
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
//        TrblGenSttnListMouseAdapter mouseAdapter = new TrblGenSttnListMouseAdapter(this);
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
                if (group instanceof TrblGenSttnListRowGroup) {

                    // ビル特異情報
                    if (cpColumn == TrblGenSttnListRowGroup.CELL_BILL_TOKUI) {
                        Object o = table.getBaseTableDataModel().getTableRowView(cpRow)
                              .getValueAt(TrblGenSttnListRowGroup.CELL_BILL_TOKUI);
                        // 特異情報有りマークが表示されている場合
                        if (o instanceof ImageIcon) {
                            cursorType = Cursor.HAND_CURSOR;
                        }
                    // 監視装置特異情報
                    } else if (cpColumn == TrblGenSttnListRowGroup.CELL_EQUIP_TOKUI) {
                        Object o = table.getBaseTableDataModel().getTableRowView(cpRow)
                              .getValueAt(TrblGenSttnListRowGroup.CELL_EQUIP_TOKUI);
                        // 特異情報有りマークが表示されている場合
                        if (o instanceof ImageIcon) {
                            cursorType = Cursor.HAND_CURSOR;
                        }
                    // 警報特異情報
                    } else if (cpColumn == TrblGenSttnListRowGroup.CELL_ALARM_TOKUI) {
                        Object o = table.getBaseTableDataModel().getTableRowView(cpRow)
                              .getValueAt(TrblGenSttnListRowGroup.CELL_ALARM_TOKUI);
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
            //v3_1-20 修正行
            //buttonClose.setLocation(892, 0);
            // IV-V1-2-1 変更行
            //buttonClose.setLocation(935, 0);
            buttonClose.setLocation(1010, 0);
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

            GenSttnListCsvWriter.outputCsv(visibleTable.getSnapShotGroupRowList(), this);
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
        // 故障発生状況一覧（フィルタ）画面を生成
        TrblGenSttnListFilterCL filterCL = new TrblGenSttnListFilterCL();
        // 画面を表示
        filterCL.setVisible(true);
        // 初期情報取得処理を実行
        filterCL.displayTrblGenSttnListFilter();
    }

    /**
     * <p>[概 要] カラムヘッダーの全詳細行表示ボタン又は全詳細行非表示ボタンを押下すると呼び出されます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param e          アクションイベント
     * @param hiddenFlag 非表示の場合は true、そうでなければ false
     */
    void buttonAllHiddenChangedActionPerformed(ActionEvent e, boolean hiddenFlag) {

        // 表示されているテーブルを取得
        BaseTable visibleTable = getVisibleTable();

        // スナップショットを取得
        // IV-V1-2-1 削除行
        //List snapshot = visibleTable.getSnapShotGroupRowList();

        // IV-V1-2-1 変更行
        //int maxSize = snapshot.size();
        int maxSize = visibleTable.getBaseTableDataModel().getNumRows();
        for (int i = 0; i < maxSize; i++) {

            // 行グループを取得
            // IV-V1-2-1 変更行
            //IBaseTableRowGroup tableRowGroup = (IBaseTableRowGroup) snapshot.get(i);
            IBaseTableRowGroup tableRowGroup = visibleTable.getTableRowGroup(i);
            // 行グループの行数を取得
            int rowCount = tableRowGroup.getGroupRowCount();
            // 行グループの行数を判定(3行以上の場合は、詳細行有り)
            if (TrblGenSttnListRowGroup.DISP_ROW_BOUND < rowCount) {

                // 行グループより1番目の行を取得
                IBaseTableRow tablerow = tableRowGroup.getTableRow(0);
                // 1番目の行に詳細行表示ボタン又は詳細行非表示ボタンがある場合
                // IV-V1-2-1 変更開始
                //if (!tablerow.getValueAt(4).equals("")) {
                if (!tablerow.getValueAt(7).equals("")) {

                    // 1番目の行より詳細行表示ボタン又は詳細行非表示ボタンを取得
                    //BaseButton button = (BaseButton) tablerow.getValueAt(4);
                    BaseButton button = (BaseButton) tablerow.getValueAt(7);
                    // IV-V1-2-1 変更終了

                    // 詳細行表示の場合
                    if (!hiddenFlag) {

                        button.setText("▲");
                        // IV-V1-2-1 追加開始
                        ((TrblGenSttnListRowGroup)tableRowGroup).rowOpenAction(rowCount, hiddenFlag, visibleTable);
                        
                        i += (rowCount - 1);
                        // IV-V1-2-1 追加終了
                    } else {

                        button.setText("▼");
                        // IV-V1-2-1 追加開始
                        // 行展開処理呼び出し
                        ((TrblGenSttnListRowGroup)tableRowGroup).rowCloseAction(rowCount, hiddenFlag, visibleTable);
                        
                        i += (rowCount - 1);
                        // IV-V1-2-1 追加終了
                    }
                }

                // IV-V1-2-1 削除開始
                // データヴューを取得
                //BaseTableDataView dataView = (BaseTableDataView) visibleTable.getDataView();
                //int viewRowIndex = dataView.getViewRowIndex(tableRowGroup);
                //if (0 <= viewRowIndex) {

                    //for (int j = TrblGenSttnListRowGroup.DISP_ROW_BOUND; j < rowCount; j++) {

                        //int index = viewRowIndex + j;
                        // 行グループより行を取得
                        //tablerow = tableRowGroup.getTableRow(j);
                        // 行の表示フラグを設定
                        //tablerow.setHidden(hiddenFlag);
                        // 行グループの表示フラグを設定
                        //visibleTable.setRowHidden(index, tablerow.isHidden());
                    //}
                //}
                // IV-V1-2-1 削除終了
            }
        }
    }

    /**
     * <p>[概 要] 故障発生状況一覧機能の初期表示を実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public void displayTrblGenSttnList() {

        // 画面終了フラグを終了に設定
        setFrameEndFlag(true);

        // 警報キャッシュへ初期読み込みを行うスレッドを生成
        TrblGenSttnListFrameInitThread thread = new TrblGenSttnListFrameInitThread(this);
        // 警報キャッシュへ初期読み込みを行うスレッドを開始
        thread.start();
    }

    /**
     * <p>[概 要] 故障発生状況一覧テーブルを初期表示を実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newRowGroupList  故障発生状況一覧機能で使用する行グループリスト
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
        updTrblGenSttnListTable(newRowGroupList);
    }

    /**
     * <p>[概 要] 故障発生状況一覧テーブルを初期ロードイベントを実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newRowGroupList 故障発生状況一覧機能で使用する行グループリスト
     */
    public void initLoadTable(List newRowGroupList) {

        // ビル情報、設備情報更新
        setTableBillInfo(newRowGroupList, null);
        // テーブルの更新
        updTrblGenSttnListTable(newRowGroupList);
    }

    /**
     * <p>[概 要] 故障発生状況一覧テーブルを並べ替え処理を実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newRowGroupList 故障発生状況一覧機能で使用する行グループリスト
     */
    public void sortTable(List newRowGroupList) {

        // テーブルの更新
        updTrblGenSttnListTable(newRowGroupList);
    }

    /**
     * <p>[概 要] 故障発生状況一覧テーブルを更新します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newRowGroupList 故障発生状況一覧機能で使用する行グループリスト
     */
    private void updTrblGenSttnListTable(List newRowGroupList) {

        // 表示されているテーブル
        final BaseTable visibleTable;
        // バッファテーブル
        final BaseTable bufferTable;

        // 故障発生状況一覧テーブルが表示されている場合
        if (getTableTrblGenSttnList().isVisible()) {

            visibleTable = getTableTrblGenSttnList();
            bufferTable = getBufferTableTrblGenSttnList();
        } else {

            visibleTable = getBufferTableTrblGenSttnList();
            bufferTable = getTableTrblGenSttnList();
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

        // 監視画面管理より故障発生状況一覧画面を削除
        MonitoringScreenManager.getInstance().removeAlarmListener(FUNCTION_ID);

        // メニューインジケータへ故障発生状況一覧画面が閉じられたことを通知
        MenuIndicatorCL.getInstance().menuReturn(FUNCTION_ID);

        // フレームを破棄
        dispose();
    }

    /**
     * <p>[概 要] 現在故障発生状況一覧機能の画面に表示されているテーブルを返します。</p>
     * <p>[詳 細] ダブルバッファリングされたテーブルのうち、このメソッドが呼び出された
     *            時点で故障発生状況一覧機能の画面に表示されているテーブルを返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 現在故障発生状況一覧機能の画面に表示されているテーブル
     */
    public BaseTable getVisibleTable() {

        // 故障発生状況一覧テーブルが表示されている場合
        if (getTableTrblGenSttnList().isVisible()) {

            return getTableTrblGenSttnList();
        } else {

            return getBufferTableTrblGenSttnList();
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

        // 故障発生状況一覧テーブルが表示されている場合
        if (tableTrblGenSttnList.isVisible()) {

            visibleTable = tableTrblGenSttnList;
            bufferTable = bufferTableTrblGenSttnList;
        } else {

            visibleTable = bufferTableTrblGenSttnList;
            bufferTable = tableTrblGenSttnList;
        }

        // 表示されているテーブルの行数
        int visibleTableRowCount = visibleTable.getSnapShotGroupRowList().size();
        // 全イベントの警報情報数
        int allEventAlarmInfoCount = 0;
        for (int i = 0; i < event.length; i++) {

            if (event[i].getEventParameters() != null
                && event[i].getEventParameters().getGenIdList() != null) {

                allEventAlarmInfoCount += event[i].getEventParameters().getGenIdList().length;
            }
        }

        // ダブルバッファリングを行わない場合
        // II-V1-5(Mantis620)変更行
        //if (!DoubleBufferingJuge.isDoubleBuffering(visibleTableRowCount, allEventAlarmInfoCount)) {
        if (!DoubleBufferingJuge.isDoubleBuffering(visibleTableRowCount, allEventAlarmInfoCount, FUNCTION_ID)) {

            for (int i = 0; i < event.length; i++) {

                monitoringEventDispatched(event[i]);
            }
            // ボタンを活性化または非活性化
            doEnabledButton();
            return;
        }

        // 表示されているテーブルよりスナップショットを取得
        List snapShot = visibleTable.getSnapShotGroupRowList();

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
            snapShot = GenSttnListSystemDefaultSorter.sortSystemdefault(snapShot);
        } else {

            // 並べ替え条件がこの画面に適応されている場合
            Collections.sort(snapShot, new GenSttnListComparator(priorityCode, priorityOrder));
        }

        // 行グループリストのセルの表示・非表示を設定
        TrblGenSttnListCellOnOff.setCellOnOff(snapShot);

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

        // 監視画面管理に故障発生状況一覧（フィルタ）画面が登録されている場合
        if (MonitoringScreenManager.getInstance().isValid(TrblGenSttnListFilterCL.FUNCTION_ID)) {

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

        // 故障発生状況一覧テーブルの更新を非同期で行う為のスレッドを生成
        TrblGenSttnListTableUpdThread thread = new TrblGenSttnListTableUpdThread(this,
                                                                                 priorityCode,
                                                                                 priorityOrder,
                                                                                 false);
        // 故障発生状況一覧テーブルの更新を非同期で行う為のスレッドを開始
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

        // 故障発生状況一覧テーブルの更新を非同期で行う為のスレッドを生成
        TrblGenSttnListTableUpdThread thread = new TrblGenSttnListTableUpdThread(this,
                                                                                 priorityCode,
                                                                                 priorityOrder,
                                                                                 true);
        thread.start();
    }

    /**
     * <p>[概 要] 非同期警報受信イベントが発生した場合に呼ばれます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param readHelper 警報キャッシュを参照する際に使用するヘルパーオブジェクト
     * @throws AlarmCacheException 警報キャッシュの I/O に失敗した場合
     */
    private void evtHidokiAlarm(Object readHelper) throws AlarmCacheException {

        if (MHH.isDebug()) {
            MHH.debug("非同期警報受信イベント処理開始");
        }
        // 故障発生状況一覧機能で使用する警報情報リスト
        List alarmInfoList = null;
        // 表示されているテーブルを取得
        BaseTable visibleTable = getVisibleTable();
        // 故障発生状況一覧機能で使用する警報キャッシュの参照処理のオブジェクトを生成
        TrblGenSttnListCacheReader reader = new TrblGenSttnListCacheReader();
        // 警報キャッシュマネージャを取得
        AlarmCacheManager manager = AlarmCacheManager.getInstance();
        // 警報キャッシュの参照処理を実行
        alarmInfoList = (List) manager.readCache(reader, readHelper);
        // 表示されているテーブルより行グループリストを取得
        List rowGroupList = visibleTable.getSnapShotGroupRowList();
        // 故障発生状況一覧機能で使用する警報情報
        TrblGenSttnListAlarmInfo alarmInfo;

        // 並べ替え条件が変更されていない場合
        if (priorityCode[0] == LIST_ITEM_VALUE[0][1]
            && priorityCode[1] == LIST_ITEM_VALUE[0][1]
            && priorityCode[2] == LIST_ITEM_VALUE[0][1]) {

            int alarmInfoListCount = alarmInfoList.size();
            for (int i = 0; i < alarmInfoListCount; i++) {

                // 警報情報リストより警報情報を取得
                alarmInfo = (TrblGenSttnListAlarmInfo) alarmInfoList.get(i);

                // 発生・復旧識別が「発生」及び発生中画面表示フラグが「表示」の場合
                if (alarmInfo.getGenRestDisting() == GenRestDistingConstants.GENERATING
                    && alarmInfo.getUdgenScrDispFlg() == UdgenScrDispFlgConstants.DISP_YES) {

                    // 警報ID一致フラグ
                    boolean genIdChkFlg = false;

                    int rowGroupListCount = rowGroupList.size();
                    for (int j = 0; j < rowGroupListCount; j++) {

                        // 行グループリストより行グループを取得
                        TrblGenSttnListRowGroup rowGroup = (TrblGenSttnListRowGroup) rowGroupList.get(j);

                        // 発生警報IDが一致した場合
                        if (alarmInfo.getGenId() == rowGroup.getAlarmInfo().getGenId()) {

                            genIdChkFlg = true;
                            break;
                        }
                    }

                    // 警報ID一致フラグが一致しなかった場合
                    if (!genIdChkFlg) {

                        // 警報情報より行グループを生成
                        TrblGenSttnListRowGroup rowGroup = new TrblGenSttnListRowGroup(this, alarmInfo);
                        // 追加する行グループの位置を取得
                        int rowIndex = GenSttnListSystemDefaultSorter.getIndex(rowGroupList, alarmInfo) + 1;
                        // 行グループリストの指定位置に行グループを追加
                        rowGroupList.add(rowIndex, rowGroup);
                        // 行グループリストの指定位置に行を追加した場合の表示・非表示を設定
                        TrblGenSttnListCellOnOff.setInsertRowGroupCellOnOff(rowGroupList, rowIndex);
                        // 表示されているテーブルの指定位置に行グループを挿入
                        visibleTable.insertTableRowGroup(rowGroup, rowIndex);
                    }

                // 発生・復旧識別が「発生・復旧」の場合
                } else if (alarmInfo.getGenRestDisting() == GenRestDistingConstants.GEN_AND_REST) {

                    int rowGroupListCount = rowGroupList.size();
                    for (int j = 0; j < rowGroupListCount; j++) {

                        // 行グループリストより行グループを取得
                        TrblGenSttnListRowGroup rowGroup = (TrblGenSttnListRowGroup) rowGroupList.get(j);

                        // 発生警報IDが一致した場合
                        if (alarmInfo.getGenId() == rowGroup.getAlarmInfo().getGenId()) {

                            // 行グループリストより行グループを削除
                            IBaseTableRowGroup removeTarget = (IBaseTableRowGroup) rowGroupList.remove(j);
                            // 行グループリストの指定位置の行を削除した場合の表示・非表示を設定
                            TrblGenSttnListCellOnOff.setDeleteRowGroupCellOnOff(rowGroupList, j);
                            // 表示されているテーブルより行グループを削除
                            visibleTable.removeTableRowGroup(removeTarget);
                            // 以降の処理は不要
                            break;
                        }
                    }
                }
            }

        // 並べ替え条件が変更されている場合
        } else {

            // ソート用比較オブジェクトを設定
            visibleTable.setComparator(new GenSttnListComparator(priorityCode, priorityOrder));

            int alarmInfoListCount = alarmInfoList.size();
            for (int i = 0; i < alarmInfoListCount; i++) {

                // 警報情報リストより警報情報を取得
                alarmInfo = (TrblGenSttnListAlarmInfo) alarmInfoList.get(i);

                // 発生・復旧識別が「発生」及び発生中画面表示フラグが「表示」の場合
                if (alarmInfo.getGenRestDisting() == GenRestDistingConstants.GENERATING
                    && alarmInfo.getUdgenScrDispFlg() == UdgenScrDispFlgConstants.DISP_YES) {

                    // 警報ID一致フラグ
                    boolean genIdChkFlg = false;

                    int rowGroupListCount = rowGroupList.size();
                    for (int j = 0; j < rowGroupListCount; j++) {

                        // 行グループリストより行グループを取得
                        TrblGenSttnListRowGroup rowGroup = (TrblGenSttnListRowGroup) rowGroupList.get(j);

                        // 発生警報IDが一致する場合
                        if (alarmInfo.getGenId() == rowGroup.getAlarmInfo().getGenId()) {

                            genIdChkFlg = true;
                            break;
                        }
                    }

                    // 警報ID一致フラグが一致しなかった場合
                    if (!genIdChkFlg) {

                        // 警報情報より行グループを生成
                        TrblGenSttnListRowGroup rowGroup = new TrblGenSttnListRowGroup(this, alarmInfo);
                        // 追加する行グループの位置を取得
                        int rowIndex = visibleTable.getComparedTableRowIndex(rowGroup);
                        // 行グループリストの指定位置に行グループを追加
                        rowGroupList.add(rowIndex, rowGroup);
                        // 行グループリストの指定位置に行を追加した場合の表示・非表示を設定
                        TrblGenSttnListCellOnOff.setInsertRowGroupCellOnOff(rowGroupList, rowIndex);
                        // 表示されているテーブルの指定位置に行グループを挿入
                        visibleTable.insertTableRowGroup(rowGroup, rowIndex);
                    }
                // 発生・復旧識別が「発生・復旧」の場合
                } else if (alarmInfo.getGenRestDisting() == GenRestDistingConstants.GEN_AND_REST) {

                    for (int j = 0; j < rowGroupList.size(); j++) {

                        // 行グループリストより行グループを取得
                        TrblGenSttnListRowGroup rowGroup = (TrblGenSttnListRowGroup) rowGroupList.get(j);

                        // 発生警報IDが一致した場合
                        if (alarmInfo.getGenId() == rowGroup.getAlarmInfo().getGenId()) {

                            // 行グループリストより行グループを削除
                            IBaseTableRowGroup removeTarget = (IBaseTableRowGroup) rowGroupList.remove(j);
                            // 行グループリストの指定位置の行を削除した場合の表示・非表示を設定
                            TrblGenSttnListCellOnOff.setDeleteRowGroupCellOnOff(rowGroupList, j);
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
                    (TrblGenSttnListRowGroup) rowGroupList.get(i), readHelper)) {

                // 行グループリストより行グループを削除
                IBaseTableRowGroup removeTarget = (IBaseTableRowGroup) rowGroupList.remove(i);
                // 行グループリストの指定位置の行を削除した場合の表示・非表示を設定
                TrblGenSttnListCellOnOff.setDeleteRowGroupCellOnOff(rowGroupList, i);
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
     * @param readHelper   警報キャッシュを参照する際に使用するヘルパーオブジェクト
     * @param rowGroupList 行グループリスト
     * @throws AlarmCacheException 警報キャッシュの I/O に失敗した場合
     */
    private void evtHidokiAlarm(Object readHelper, List rowGroupList) throws AlarmCacheException {

        if (MHH.isDebug()) {
            MHH.debug("非同期警報受信イベント（ダブルバッファ）処理開始");
        }
        // 故障発生状況一覧機能で使用する警報情報リスト
        List alarmInfoList = null;
        // 故障発生状況一覧機能で使用する警報キャッシュの参照処理のオブジェクトを生成
        TrblGenSttnListCacheReader reader = new TrblGenSttnListCacheReader();
        // 警報キャッシュマネージャを取得
        AlarmCacheManager manager = AlarmCacheManager.getInstance();
        // 警報キャッシュの参照処理を実行
        alarmInfoList = (List) manager.readCache(reader, readHelper);
        // 故障発生状況一覧機能で使用する警報情報
        TrblGenSttnListAlarmInfo alarmInfo;

        int alarmInfoListCount = alarmInfoList.size();
        for (int i = 0; i < alarmInfoListCount; i++) {

            // 警報情報リストより警報情報を取得
            alarmInfo = (TrblGenSttnListAlarmInfo) alarmInfoList.get(i);

            // 発生・復旧識別が「発生」及び発生中画面表示フラグが「表示」の場合
            if (alarmInfo.getGenRestDisting() == GenRestDistingConstants.GENERATING
                && alarmInfo.getUdgenScrDispFlg() == UdgenScrDispFlgConstants.DISP_YES) {

                // 警報ID一致フラグ
                boolean genIdChkFlg = false;

                int rowGroupListCount = rowGroupList.size();
                for (int j = 0; j < rowGroupListCount; j++) {

                    // 行グループリストより行グループを取得
                    TrblGenSttnListRowGroup rowGroup = (TrblGenSttnListRowGroup) rowGroupList.get(j);

                    // 発生警報IDが一致した場合
                    if (alarmInfo.getGenId() == rowGroup.getAlarmInfo().getGenId()) {

                        // 行グループリストの指定位置の行グループを更新
                        rowGroupList.set(j, new TrblGenSttnListRowGroup(this, alarmInfo));
                        genIdChkFlg = true;
                        break;
                    }
                }

                // 警報ID一致フラグが一致しなかった場合
                if (!genIdChkFlg) {

                    // 行グループリストに行グループを追加
                    rowGroupList.add(new TrblGenSttnListRowGroup(this, alarmInfo));
                }

            // 発生・復旧識別が「発生・復旧」の場合
            } else if (alarmInfo.getGenRestDisting() == GenRestDistingConstants.GEN_AND_REST) {

                int rowGroupListCount = rowGroupList.size();
                for (int j = 0; j < rowGroupListCount; j++) {

                    // 行グループリストより行グループを取得
                    TrblGenSttnListRowGroup rowGroup = (TrblGenSttnListRowGroup) rowGroupList.get(j);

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
                    (TrblGenSttnListRowGroup) rowGroupList.get(i), readHelper)) {

                // 行グループリストより行グループを削除
                rowGroupList.remove(i);
            }
        }

        // 同じビルの警報情報をすべて更新
        setTableBillInfo(rowGroupList, readHelper);
    }

    /**
     * <p>[概 要] 診断グループ識別の文字色を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] v2_2-22 追加</p>
     * @param cellStyle 設定対象のセルのセルスタイルオブジェクト
     * @param shindanStateFlg 診断情報採取状態フラグ
     * @param shindanG 診断グループ識別
     */
    private void setShindanCharColor(BaseCellStyle cellStyle,
            int shindanStateFlg,
            String shindanG) {
        if (null != shindanG ){
            switch (shindanStateFlg) {
                // 診断情報採取状態フラグ：3
                case ShindanStateFlgConstants.OTHER :
                    cellStyle.setForeground(ScreenColorConstants.CHAR_CHECK_OTHER_SPRE);
                    break;
                // 診断情報採取状態フラグ：null
                case NullValueConstants.INT_NULL :
                // 診断情報採取状態フラグ：1
                case ShindanStateFlgConstants.DURING :
                // 診断情報採取状態フラグ：2
                case ShindanStateFlgConstants.FINISHED :
                    cellStyle.setForeground(ScreenColorConstants.CHAR_CHECK_SPRE);
                    break;
                default :
                    break;

            }
        } else if(shindanStateFlg == ShindanStateFlgConstants.DURING){
            // 診断情報採取状態フラグが「採取中」の場合

            cellStyle.setForeground(ScreenColorConstants.CHAR_CHECK_COLLECT_SPRE);
        }
    }

    /**
     * <p>[概 要] 状態変化受信イベントが発生した場合に呼ばれます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param readHelper 警報キャッシュを参照する際に使用するヘルパーオブジェクト
     * @throws AlarmCacheException 警報キャッシュの I/O に失敗した場合
     */
    private void evtChangeState(Object readHelper) throws AlarmCacheException {

        if (MHH.isDebug()) {
            MHH.debug("状態変化受信イベント処理開始");
        }
        // 故障発生状況一覧機能で使用する警報情報リスト
        List alarmInfoList = null;
        // 表示されているテーブルを取得
        BaseTable visibleTable = getVisibleTable();
        // 故障発生状況一覧機能で使用する警報キャッシュの参照処理のオブジェクトを生成
        TrblGenSttnListCacheReader reader = new TrblGenSttnListCacheReader();
        // 警報キャッシュマネージャを取得
        AlarmCacheManager manager = AlarmCacheManager.getInstance();
        // 状態変化受信警報キャッシュの参照処理を実行
        alarmInfoList = (List) manager.readCache(reader, readHelper);
        // 表示されているテーブルより行グループリストを取得
        List rowGroupList = visibleTable.getSnapShotGroupRowList();
        // 故障発生状況一覧機能で使用する警報情報
        TrblGenSttnListAlarmInfo alarmInfo;

        // ソート用比較オブジェクトを設定
        visibleTable.setComparator(new GenSttnListComparator(priorityCode, priorityOrder));

        int alarmInfoListCount = alarmInfoList.size();
        for (int i = 0; i < alarmInfoListCount; i++) {

            // 警報情報リストより警報情報を取得
            alarmInfo = (TrblGenSttnListAlarmInfo) alarmInfoList.get(i);

            int rowGroupListCount = rowGroupList.size();
            int j = 0;
            do {

                if (j ==  rowGroupListCount) {

                    // 発生・復旧識別が「発生」及び発生中画面表示フラグが「表示」の場合
                    if (alarmInfo.getGenRestDisting() == GenRestDistingConstants.GENERATING
                        && alarmInfo.getUdgenScrDispFlg() == UdgenScrDispFlgConstants.DISP_YES) {

                        // 警報情報より行グループを生成
                        TrblGenSttnListRowGroup rowGroup = new TrblGenSttnListRowGroup(this, alarmInfo);

                        // 並べ替え条件が変更されていない場合
                        if (priorityCode[0] == TrblGenSttnListCL.LIST_ITEM_VALUE[0][1]
                            && priorityCode[1] == TrblGenSttnListCL.LIST_ITEM_VALUE[0][1]
                            && priorityCode[2] == TrblGenSttnListCL.LIST_ITEM_VALUE[0][1]
                            && priorityCode[3] == TrblGenSttnListCL.LIST_ITEM_VALUE[0][1]) {

                            // 追加する行グループの位置を取得
                            int rowIndex = GenSttnListSystemDefaultSorter.getIndex(rowGroupList, alarmInfo) + 1;
                            // 行グループリストの指定位置に行グループを追加
                            rowGroupList.add(rowIndex, rowGroup);
                            // 行グループリストの指定位置に行を追加した場合の表示・非表示を設定
                            TrblGenSttnListCellOnOff.setInsertRowGroupCellOnOff(rowGroupList, rowIndex);
                            // 表示されているテーブルの指定位置に行グループを挿入
                            visibleTable.insertTableRowGroup(rowGroup, rowIndex);
                        } else {

                            // 追加する行グループの位置を取得
                            int rowIndex = visibleTable.getComparedTableRowIndex(rowGroup);
                            // 行グループリストの指定位置に行グループを追加
                            rowGroupList.add(rowIndex, rowGroup);
                            // 行グループリストの指定位置に行を追加した場合の表示・非表示を設定
                            TrblGenSttnListCellOnOff.setInsertRowGroupCellOnOff(rowGroupList, rowIndex);
                            // 表示されているテーブルの指定位置に行グループを挿入
                            visibleTable.insertTableRowGroup(rowGroup, rowIndex);
                        }
                    }

                    break;
                }

                // 行グループリストより行グループを取得
                TrblGenSttnListRowGroup rowGroup = (TrblGenSttnListRowGroup) rowGroupList.get(j);

                // 発生警報IDが一致した場合
                if (alarmInfo.getGenId() == rowGroup.getAlarmInfo().getGenId()) {

                    // 発生・復旧識別が「発生」及び発生中画面表示フラグが「表示」の場合
                    if (alarmInfo.getGenRestDisting() == GenRestDistingConstants.GENERATING
                        && alarmInfo.getUdgenScrDispFlg() == UdgenScrDispFlgConstants.DISP_YES) {

                        // テーブル行の1行目
                        FirstTableRow firstRow =
                            (FirstTableRow) rowGroup.getTableRow(GenSttnRowGroupConstants.FIRST_TABLE_ROW);
                        // 診断を設定
                        firstRow.setCheck(alarmInfo.getTableGenShindanG());
                        //v2_2-22 追加開始
                        setShindanCharColor(firstRow.getCellStyleAt(5),
                                alarmInfo.getShindanStateFlag(),
                                alarmInfo.getGenShindanG());
                        //v2_2-22 追加終了
                        //v3_1-20 追加開始
                        // 入局設定
                        firstRow.setOnStat(alarmInfo.getTableEnterStat());
                        // 試験（ＲＥ）設定
                        firstRow.setRe(alarmInfo.getTableDispNewestResikenFlg());
                        // 試験（装置）設定
                        firstRow.setSoti(alarmInfo.getTableDispNewestSikenFlg());
                        //v3_1-20 追加終了
                        // マスク設定(警報)を設定
                        firstRow.setMaskAlarm(alarmInfo.getTableNewestKeihoMskcFlg());
                        // マスク設定(停電)を設定
                        firstRow.setMaskPowerFail(alarmInfo.getTableNewestTidenmskcFlg());
                        // マスク設定(多発)を設定
                        firstRow.setMaskMany(alarmInfo.getTableNewestManyMaskFlg());
                        // マスク設定(遠試)を設定
                        firstRow.setMaskRemote(alarmInfo.getTableNewestEnsikenFlg());

                        // 行グループ内の警報情報の最新診断グループ識別(発生)を設定
                        rowGroup.getAlarmInfo().setGenShindanG(alarmInfo.getGenShindanG());
                        // 行グループ内の警報情報の最新警報マスク中フラグを設定
                        rowGroup.getAlarmInfo().setNewestKeihoMskcFlg(alarmInfo.getNewestKeihoMskcFlg());
                        // 行グループ内の警報情報の最新停電マスク中フラグを設定
                        rowGroup.getAlarmInfo().setNewestTidenmskcFlg(alarmInfo.getNewestTidenmskcFlg());
                        // 行グループ内の警報情報の最新多発警報マスク中フラグを設定
                        rowGroup.getAlarmInfo().setNewestManyMaskFlg(alarmInfo.getNewestManyMaskFlg());
                        // 行グループ内の警報情報の最新遠隔試験中フラグを設定
                        rowGroup.getAlarmInfo().setNewestEnsikenFlg(alarmInfo.getNewestEnsikenFlg());
                        //v2_2-22 追加開始
                        // 行グループ内の警報情報の最新診断状態識別フラグを設定
                        rowGroup.getAlarmInfo().setShindanStateFlag(alarmInfo.getShindanStateFlag());
                        //v2_2-22 追加終了
                        // CWK2-0185SI4 追加開始
                        // 行グループ内の警報情報の最新RE試験中フラグを設定
                        rowGroup.getAlarmInfo().setNewestResikenFlg(alarmInfo.getNewestResikenFlg());
                        // 行グループ内の警報情報の最新M系異常中フラグを設定
                        rowGroup.getAlarmInfo().setNewestMTroublecFlg(alarmInfo.getNewestMTroublecFlg());
                        // CWK2-0185SI4 追加終了
                        // CWK2-0101PT2 追加開始
                        // 最新装置試験中フラグ
                        rowGroup.getAlarmInfo().setNewestSikenFlg(alarmInfo.getNewestSikenFlg());
                        // 最新新設中試験モードフラグ
                        rowGroup.getAlarmInfo().setNewestSinsetuFlg(alarmInfo.getNewestSinsetuFlg());
                        // CWK2-0101PT2 追加終了
                        // CW31-0324SI 削除開始
                        //v3_1-20 追加開始
                        //行グループ内の警報情報の最新入局状態フラグを設定
                        //rowGroup.getAlarmInfo().setEnterStat(alarmInfo.getEnterStat());
                        //v3_1-20 追加終了
                        // CW31-0324SI 削除終了
                        // 行グループリストの指定位置の行グループを更新
                        rowGroupList.set(j, rowGroup);

                        // CWK2-0185SI4 追加開始
                        // 行グループリストの指定位置に行を追加した場合の表示・非表示を設定
                        TrblGenSttnListCellOnOff.setInsertRowGroupCellOnOff(rowGroupList, j);
                        // CWK2-0185SI4 追加終了
                    } else if (alarmInfo.getGenRestDisting() == GenRestDistingConstants.GEN_AND_REST) {

                        // 行グループリストより行グループを削除
                        IBaseTableRowGroup removeTarget = (IBaseTableRowGroup) rowGroupList.remove(j);
                        // 行グループリストの指定位置の行を削除した場合の表示・非表示を設定
                        TrblGenSttnListCellOnOff.setDeleteRowGroupCellOnOff(rowGroupList, j);
                        // テーブルより行グループを削除
                        visibleTable.removeTableRowGroup(removeTarget);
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
                    (TrblGenSttnListRowGroup) rowGroupList.get(i), readHelper)) {

                // 行グループリストより行グループを削除
                IBaseTableRowGroup removeTarget = (IBaseTableRowGroup) rowGroupList.remove(i);
                // 行グループリストの指定位置の行を削除した場合の表示・非表示を設定
                TrblGenSttnListCellOnOff.setDeleteRowGroupCellOnOff(rowGroupList, i);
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
            MHH.debug("状態変化受信イベント（ダブルバッファ）処理開始");
        }
        // 故障発生状況一覧機能で使用する警報情報リスト
        List alarmInfoList = null;
        // 故障発生状況一覧機能で使用する警報キャッシュの参照処理のオブジェクトを生成
        TrblGenSttnListCacheReader reader = new TrblGenSttnListCacheReader();
        // 警報キャッシュマネージャを取得
        AlarmCacheManager manager = AlarmCacheManager.getInstance();
        // 状態変化受信警報キャッシュの参照処理を実行
        alarmInfoList = (List) manager.readCache(reader, readHelper);
        // 故障発生状況一覧機能で使用する警報情報
        TrblGenSttnListAlarmInfo alarmInfo;

        int alarmInfoListCount = alarmInfoList.size();
        for (int i = 0; i < alarmInfoListCount; i++) {

            // 警報情報リストより警報情報を取得
            alarmInfo = (TrblGenSttnListAlarmInfo) alarmInfoList.get(i);

            int rowGroupListCount = rowGroupList.size();
            int j = 0;
            do {

                if (j ==  rowGroupListCount) {

                    // 発生・復旧識別が「発生」及び発生中画面表示フラグが「表示」の場合
                    if (alarmInfo.getGenRestDisting() == GenRestDistingConstants.GENERATING
                        && alarmInfo.getUdgenScrDispFlg() == UdgenScrDispFlgConstants.DISP_YES) {

                        // 警報情報より行グループを生成
                        TrblGenSttnListRowGroup rowGroup = new TrblGenSttnListRowGroup(this, alarmInfo);
                        // 行グループリストに行グループを追加
                        rowGroupList.add(rowGroup);
                    }

                    break;
                }

                // 行グループリストより行グループを取得
                TrblGenSttnListRowGroup rowGroup = (TrblGenSttnListRowGroup) rowGroupList.get(j);

                // 発生警報IDが一致した場合
                if (alarmInfo.getGenId() ==  rowGroup.getAlarmInfo().getGenId()) {

                    // 発生・復旧識別が「発生」及び発生中画面表示フラグが「表示」の場合
                    if (alarmInfo.getGenRestDisting() == GenRestDistingConstants.GENERATING
                        && alarmInfo.getUdgenScrDispFlg() == UdgenScrDispFlgConstants.DISP_YES) {

                        // 行グループより1行目の行を取得
                        FirstTableRow firstRow =
                            (FirstTableRow) rowGroup.getTableRow(GenSttnRowGroupConstants.FIRST_TABLE_ROW);
                        // 診断を設定
                        firstRow.setCheck(alarmInfo.getTableGenShindanG());
                        //v2_2-22 追加開始
                        setShindanCharColor(firstRow.getCellStyleAt(TrblGenSttnListRowGroup.CELL_CHECK),
                                alarmInfo.getShindanStateFlag(),
                                alarmInfo.getGenShindanG());
                        //v2_2-22 追加終了
                        //v3_1-20 追加開始
                        // 入局設定
                        firstRow.setOnStat(alarmInfo.getTableEnterStat());
                        // 試験（ＲＥ）設定
                        firstRow.setRe(alarmInfo.getTableDispNewestResikenFlg());
                        // 試験（装置）設定
                        firstRow.setSoti(alarmInfo.getTableDispNewestSikenFlg());
                        //v3_1-20 追加終了
                        // マスク設定(警報)を設定
                        firstRow.setMaskAlarm(alarmInfo.getTableNewestKeihoMskcFlg());
                        // マスク設定(停電)を設定
                        firstRow.setMaskPowerFail(alarmInfo.getTableNewestTidenmskcFlg());
                        // マスク設定(多発)を設定
                        firstRow.setMaskMany(alarmInfo.getTableNewestManyMaskFlg());
                        // マスク設定(遠試)を設定
                        firstRow.setMaskRemote(alarmInfo.getTableNewestEnsikenFlg());

                        // 行グループ内の警報情報の最新診断グループ識別(発生)を設定
                        rowGroup.getAlarmInfo().setGenShindanG(alarmInfo.getGenShindanG());
                        // 行グループ内の警報情報の最新警報マスク中フラグを設定
                        rowGroup.getAlarmInfo().setNewestKeihoMskcFlg(alarmInfo.getNewestKeihoMskcFlg());
                        // 行グループ内の警報情報の最新停電マスク中フラグを設定
                        rowGroup.getAlarmInfo().setNewestTidenmskcFlg(alarmInfo.getNewestTidenmskcFlg());
                        // 行グループ内の警報情報の最新多発警報マスク中フラグを設定
                        rowGroup.getAlarmInfo().setNewestManyMaskFlg(alarmInfo.getNewestManyMaskFlg());
                        // 行グループ内の警報情報の最新遠隔試験中フラグを設定
                        rowGroup.getAlarmInfo().setNewestEnsikenFlg(alarmInfo.getNewestEnsikenFlg());
                        //v2_2-22 追加開始
                        // 行グループ内の警報情報の最新診断状態識別フラグを設定
                        rowGroup.getAlarmInfo().setShindanStateFlag(alarmInfo.getShindanStateFlag());
                        //v2_2-22 追加終了
                        // CWK2-0185SI4 追加開始
                        // 行グループ内の警報情報の最新RE試験中フラグを設定
                        rowGroup.getAlarmInfo().setNewestResikenFlg(alarmInfo.getNewestResikenFlg());
                        // 行グループ内の警報情報の最新M系異常中フラグを設定
                        rowGroup.getAlarmInfo().setNewestMTroublecFlg(alarmInfo.getNewestMTroublecFlg());
                        // CWK2-0185SI4 追加終了
                        // CWK2-0101PT2 追加開始
                        // 最新装置試験中フラグ
                        rowGroup.getAlarmInfo().setNewestSikenFlg(alarmInfo.getNewestSikenFlg());
                        // 最新新設中試験モードフラグ
                        rowGroup.getAlarmInfo().setNewestSinsetuFlg(alarmInfo.getNewestSinsetuFlg());
                        // CWK2-0101PT2 追加終了
                        // CW31-0324SI 削除開始
                        //v3_1-20 追加開始
                        //行グループ内の警報情報の最新入局状態フラグを設定
                        //rowGroup.getAlarmInfo().setEnterStat(alarmInfo.getEnterStat());
                        //v3_1-20 追加終了
                        // CW31-0324SI 削除終了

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
                    (TrblGenSttnListRowGroup) rowGroupList.get(i), readHelper)) {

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
     * <p>[備 考] 特にありません。</p>
     * @param readHelper 警報キャッシュを参照する際に使用するヘルパーオブジェクト
     * @throws AlarmCacheException 警報キャッシュの I/O に失敗した場合
     */
    private void evtMaskOn(Object readHelper) throws AlarmCacheException {

        if (MHH.isDebug()) {
            MHH.debug("多発マスク設定イベント処理開始");
        }
        // 故障発生状況一覧機能で使用する警報情報リスト
        List alarmInfoList = null;
        // 表示されているテーブルを取得
        BaseTable visibleTable = getVisibleTable();
        // 故障発生状況一覧機能で使用する警報キャッシュの参照処理のオブジェクトを生成
        TrblGenSttnListCacheReader reader = new TrblGenSttnListCacheReader();
        // 警報キャッシュマネージャを取得
        AlarmCacheManager manager = AlarmCacheManager.getInstance();
        // 警報キャッシュの参照処理を実行
        alarmInfoList = (List) manager.readCache(reader, readHelper);
        // 表示されているテーブルより行グループリストを取得
        List rowGroupList = visibleTable.getSnapShotGroupRowList();
        // 故障発生状況一覧機能で使用する警報情報
        TrblGenSttnListAlarmInfo alarmInfo;

        // 並べ替え条件が変更されていない場合
        if (priorityCode[0] == LIST_ITEM_VALUE[0][1]
            && priorityCode[1] == LIST_ITEM_VALUE[0][1]
            && priorityCode[2] == LIST_ITEM_VALUE[0][1]) {

            int alarmInfoListCount = alarmInfoList.size();
            for (int i = 0; i < alarmInfoListCount; i++) {

                // 警報情報リストより警報情報を取得
                alarmInfo = (TrblGenSttnListAlarmInfo) alarmInfoList.get(i);

                // 発生中画面表示フラグが「表示」の場合
                if (alarmInfo.getUdgenScrDispFlg() == UdgenScrDispFlgConstants.DISP_YES) {

                    // 警報ID一致フラグ
                    boolean isFinder = false;

                    int rowGroupListCount = rowGroupList.size();
                    for (int j = 0; j < rowGroupListCount; j++) {

                        // 行グループリストより行グループを取得
                        TrblGenSttnListRowGroup rowGroup = (TrblGenSttnListRowGroup) rowGroupList.get(j);

                        // 発生警報IDが一致した場合
                        if (alarmInfo.getGenId() == rowGroup.getAlarmInfo().getGenId()) {

                            // 警報情報に多発警報マスクフラグを設定
                            rowGroup.getAlarmInfo().setNewestManyMaskFlg(alarmInfo.getNewestManyMaskFlg());
                            // 行グループリストの指定位置の行グループを更新
                            // CWK2-0091 MA 修正開始
                            //rowGroupList.set(i, rowGroup);
                            rowGroupList.set(j, rowGroup);
                            // CWK2-0091 MA 修正終了
                            // 行グループより1行目の行を取得
                            FirstTableRow firstRow =
                                (FirstTableRow) rowGroup.getTableRow(GenSttnRowGroupConstants.FIRST_TABLE_ROW);
                            // マスク設定(多発)を設定
                            firstRow.setMaskMany(rowGroup.getAlarmInfo().getTableNewestManyMaskFlg());
                            // CWK2-0091 MA 追加開始
                            // 行グループより３行目の行を取得
                            ThirdTableRow thirdRow =
                                (ThirdTableRow) rowGroup.getTableRow(GenSttnRowGroupConstants.THIRD_TABLE_ROW);
                            // ＲＥ状態を消去する
                            thirdRow.setReStateErase();
                            // 行グループより４行目の行を取得
                            FourthTableRow fourthRow =
                                (FourthTableRow) rowGroup.getTableRow(GenSttnRowGroupConstants.FORTH_TABLE_ROW);
                            // 設備状態を消去する
                            fourthRow.setEquipStateErase();
                            // 行グループリストの指定位置に行を追加した場合の表示・非表示を設定
                            TrblGenSttnListCellOnOff.setInsertRowGroupCellOnOff(rowGroupList, j);
                            // CWK2-0091 MA 追加終了
                            isFinder = true;
                            break;
                        }
                    }

                    // 警報ID一致フラグが一致しなかった場合
                    if (!isFinder) {

                        // 警報情報より行グループを生成
                        TrblGenSttnListRowGroup rowGroup = new TrblGenSttnListRowGroup(this, alarmInfo);
                        // 追加する行グループの位置を取得
                        int rowIndex = GenSttnListSystemDefaultSorter.getIndex(rowGroupList, alarmInfo) + 1;
                        // 行グループリストの指定位置に行グループを追加
                        rowGroupList.add(rowIndex, rowGroup);
                        // 行グループリストの指定位置に行を追加した場合の表示・非表示を設定
                        TrblGenSttnListCellOnOff.setInsertRowGroupCellOnOff(rowGroupList, rowIndex);
                        // 表示されているテーブルの指定位置に行グループを挿入
                        visibleTable.insertTableRowGroup(rowGroup, rowIndex);
                    }
                }
            }

        // 並べ替え条件が変更されている場合
        } else {

            // ソート用比較オブジェクトを設定
            visibleTable.setComparator(new GenSttnListComparator(priorityCode, priorityOrder));

            int alarmInfoListCount = alarmInfoList.size();
            for (int i = 0; i < alarmInfoListCount; i++) {

                // 警報情報リストより警報情報を取得
                alarmInfo = (TrblGenSttnListAlarmInfo) alarmInfoList.get(i);

                // 発生中画面表示フラグが「表示」の場合
                if (alarmInfo.getUdgenScrDispFlg() == UdgenScrDispFlgConstants.DISP_YES) {

                    // 警報ID一致フラグ
                    boolean isFinder = false;

                    int rowGroupListCount = rowGroupList.size();
                    for (int j = 0; j < rowGroupListCount; j++) {

                        // 行グループリストより行グループを取得
                        TrblGenSttnListRowGroup rowGroup = (TrblGenSttnListRowGroup) rowGroupList.get(j);

                        // 発生警報IDが一致する場合
                        if (alarmInfo.getGenId() == rowGroup.getAlarmInfo().getGenId()) {

                            // 警報情報に多発警報マスクフラグを設定
                            rowGroup.getAlarmInfo().setNewestManyMaskFlg(alarmInfo.getNewestManyMaskFlg());
                            // 行グループリストの指定位置の行グループを更新
                            // CWK2-0091 MA 修正開始
                            //rowGroupList.set(i, rowGroup);
                            rowGroupList.set(j, rowGroup);
                            // CWK2-0091 MA 修正終了
                            // 行グループより1行目の行を取得
                            FirstTableRow firstRow =
                                (FirstTableRow) rowGroup.getTableRow(GenSttnRowGroupConstants.FIRST_TABLE_ROW);
                            // マスク設定(多発)を設定
                            firstRow.setMaskMany(rowGroup.getAlarmInfo().getTableNewestManyMaskFlg());
                            // CWK2-0091 MA 追加開始
                            // 行グループより３行目の行を取得
                            ThirdTableRow thirdRow =
                                (ThirdTableRow) rowGroup.getTableRow(GenSttnRowGroupConstants.THIRD_TABLE_ROW);
                            // ＲＥ状態を消去する
                            thirdRow.setReStateErase();
                            // 行グループより４行目の行を取得
                            FourthTableRow fourthRow =
                                (FourthTableRow) rowGroup.getTableRow(GenSttnRowGroupConstants.FORTH_TABLE_ROW);
                            // 設備状態を消去する
                            fourthRow.setEquipStateErase();
                            // 行グループリストの指定位置に行を追加した場合の表示・非表示を設定
                            TrblGenSttnListCellOnOff.setInsertRowGroupCellOnOff(rowGroupList, j);
                            // CWK2-0091 MA 追加終了
                            isFinder = true;
                            break;
                        }
                    }

                    // 警報ID一致フラグが一致しなかった場合
                    if (!isFinder) {

                        // 警報情報より行グループを生成
                        TrblGenSttnListRowGroup rowGroup = new TrblGenSttnListRowGroup(this, alarmInfo);
                        // 追加する行グループの位置を取得
                        int rowIndex = visibleTable.getComparedTableRowIndex(rowGroup);
                        // 行グループリストの指定位置に行グループを追加
                        rowGroupList.add(rowIndex, rowGroup);
                        // 行グループリストの指定位置に行を追加した場合の表示・非表示を設定
                        TrblGenSttnListCellOnOff.setInsertRowGroupCellOnOff(rowGroupList, rowIndex);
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
     * @param readHelper   警報キャッシュを参照する際に使用するヘルパーオブジェクト
     * @param rowGroupList 行グループリスト
     * @throws AlarmCacheException 警報キャッシュの I/O に失敗した場合
     */
    private void evtMaskOn(Object readHelper, List rowGroupList) throws AlarmCacheException {

        if (MHH.isDebug()) {
            MHH.debug("多発マスク設定イベント（ダブルバッファ）処理開始");
        }
        // 故障発生状況一覧機能で使用する警報情報リスト
        List alarmInfoList = null;
        // 故障発生状況一覧機能で使用する警報キャッシュの参照処理のオブジェクトを生成
        TrblGenSttnListCacheReader reader = new TrblGenSttnListCacheReader();
        // 警報キャッシュマネージャを取得
        AlarmCacheManager manager = AlarmCacheManager.getInstance();
        // 警報キャッシュの参照処理を実行
        alarmInfoList = (List) manager.readCache(reader, readHelper);
        // 故障発生状況一覧機能で使用する警報情報
        TrblGenSttnListAlarmInfo alarmInfo;

        int alarmInfoListCount = alarmInfoList.size();
        for (int i = 0; i < alarmInfoListCount; i++) {

            // 警報情報リストより警報情報を取得
            alarmInfo = (TrblGenSttnListAlarmInfo) alarmInfoList.get(i);

            // 発生中画面表示フラグが「表示」の場合
            if (alarmInfo.getUdgenScrDispFlg() == UdgenScrDispFlgConstants.DISP_YES) {

                // 警報ID一致フラグ
                boolean isFinder = false;

                int rowGroupListCount = rowGroupList.size();
                for (int j = 0; j < rowGroupListCount; j++) {

                    // 行グループリストより行グループを取得
                    TrblGenSttnListRowGroup rowGroup = (TrblGenSttnListRowGroup) rowGroupList.get(j);

                    // 発生警報IDが一致した場合
                    if (alarmInfo.getGenId() == rowGroup.getAlarmInfo().getGenId()) {

                        // 行グループリストの指定位置の行グループを更新
                        rowGroupList.set(j, new TrblGenSttnListRowGroup(this, alarmInfo));
                        isFinder = true;
                        break;
                    }
                }

                // 警報ID一致フラグが一致しなかった場合
                if (!isFinder) {

                    // 行グループリストに行グループを追加
                    rowGroupList.add(new TrblGenSttnListRowGroup(this, alarmInfo));
                }
            }
        }
    }

    /**
     * <p>[概 要] 多発マスク解除イベントが発生した場合に呼ばれます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param readHelper 警報キャッシュを参照する際に使用するヘルパーオブジェクト
     * @throws AlarmCacheException 警報キャッシュの I/O に失敗した場合
     */
    private void evtMaskOff(Object readHelper) throws AlarmCacheException {

        if (MHH.isDebug()) {
            MHH.debug("多発マスク解除イベント処理開始");
        }
        // 故障発生状況一覧機能で使用する警報情報リスト
        List alarmInfoList = null;
        // 表示されているテーブルを取得
        final BaseTable visibleTable = getVisibleTable();
        // 故障発生状況一覧機能多発マスク解除イベントで使用する警報キャッシュの参照処理のオブジェクトを生成
        ManyAlrmMskUnLockCacheReader reader = new ManyAlrmMskUnLockCacheReader();
        // 警報キャッシュマネージャを取得
        AlarmCacheManager manager = AlarmCacheManager.getInstance();
        // 警報キャッシュの参照処理を実行
        alarmInfoList = (List) manager.readCache(reader, readHelper);
        // 多発マスク解除通知イベントのパラメータ情報を取得
        ManyAlrmMskUnLockEventParameters parameters = (ManyAlrmMskUnLockEventParameters) readHelper;
        // 表示されているテーブルより行グループリストを取得
        List rowGroupList = visibleTable.getSnapShotGroupRowList();
        // 画面上に多発マスク解除の警報情報が存在するかを判定するフラグ
        boolean isFinder = false;

        // 多発マスク解除イベントのパラメータ情報より発生警報IDを取得
        long genId = parameters.getGenIdList()[0];

        int rowGroupListCount = rowGroupList.size();
        for (int i = 0; i < rowGroupListCount; i++) {

            // 行グループリストより行グループを取得
            TrblGenSttnListRowGroup rowGroup = (TrblGenSttnListRowGroup) rowGroupList.get(i);

            // 発生警報IDが一致した場合
            if (genId == rowGroup.getAlarmInfo().getGenId()) {

                // キャッシュから取得した項目が0件の場合
                if (alarmInfoList.isEmpty()) {

                    // 行グループリストより行グループを削除
                    rowGroupList.remove(i);

                    // 行グループリストの指定位置の行を削除した場合の表示・非表示を設定
                    TrblGenSttnListCellOnOff.setDeleteRowGroupCellOnOff(rowGroupList, i);

                    // 表示されているテーブルより行グループを削除
                    visibleTable.removeTableRowGroup(i);
                } else {

                    // 警報情報リストより故障発生状況一覧機能で使用する警報情報を取得
                    TrblGenSttnListAlarmInfo alarmInfo = (TrblGenSttnListAlarmInfo) alarmInfoList.get(0);

                    // 警報情報より行グループを作成
                    final TrblGenSttnListRowGroup newRowGroup = new TrblGenSttnListRowGroup(this, alarmInfo);

                    // 行グループリストの指定位置の行グループを更新
                    rowGroupList.set(i, newRowGroup);

                    // 行グループリストの指定位置に行を追加した場合の表示・非表示を設定
                    TrblGenSttnListCellOnOff.setInsertRowGroupCellOnOff(rowGroupList, i);

                    final int index = i;

                    try {

                        // AWTイベントディスパッチスレッドで非同期的に実行
                        SwingUtilities.invokeAndWait(new Runnable() {
                            public void run() {
                                // 表示されているテーブルより行グループを削除
                                visibleTable.removeTableRowGroup(index);
                                // 表示されているテーブルの指定位置に行グループを挿入
                                visibleTable.insertTableRowGroup(newRowGroup, index);
                            }
                        });
                    } catch (InterruptedException e) {

                        // 対応する必要はありません
                    } catch (InvocationTargetException e) {

                        // 対応する必要はありません
                    }
                }
                isFinder = true;
                break;
            }
        }

        // 画面上にマスク解除の警報情報が存在しない場合
        if (!isFinder && !alarmInfoList.isEmpty()) {

            // 警報情報リストより故障発生状況一覧機能で使用する警報情報を取得
            TrblGenSttnListAlarmInfo alarmInfo =
                (TrblGenSttnListAlarmInfo) alarmInfoList.get(0);

            // 警報情報より行グループを作成
            TrblGenSttnListRowGroup rowGroup =
                new TrblGenSttnListRowGroup(this, alarmInfo);

            // 並べ替え条件が変更されていない場合
            if (priorityCode[0] == TrblGenSttnListCL.LIST_ITEM_VALUE[0][1]
                && priorityCode[1] == TrblGenSttnListCL.LIST_ITEM_VALUE[0][1]
                && priorityCode[2] == TrblGenSttnListCL.LIST_ITEM_VALUE[0][1]
                && priorityCode[3] == TrblGenSttnListCL.LIST_ITEM_VALUE[0][1]) {

                // 追加する行グループの位置を取得
                int rowIndex = GenSttnListSystemDefaultSorter.getIndex(rowGroupList, alarmInfo) + 1;
                // 行グループリストの指定位置に行グループを追加
                rowGroupList.add(rowIndex, rowGroup);
                // 行グループリストの指定位置に行を追加した場合の表示・非表示を設定
                TrblGenSttnListCellOnOff.setInsertRowGroupCellOnOff(rowGroupList, rowIndex);
                // 表示されているテーブルの指定位置に行グループを挿入
                visibleTable.insertTableRowGroup(rowGroup, rowIndex);

            } else {

                // 追加する行グループの位置を取得
                int rowIndex = visibleTable.getComparedTableRowIndex(rowGroup);
                // 行グループリストの指定位置に行グループを追加
                rowGroupList.add(rowIndex, rowGroup);
                // 行グループリストの指定位置に行を追加した場合の表示・非表示を設定
                TrblGenSttnListCellOnOff.setInsertRowGroupCellOnOff(rowGroupList, rowIndex);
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
            MHH.debug("多発マスク解除イベント（ダブルバッファ）処理開始");
        }
        // 故障発生状況一覧機能で使用する警報情報リスト
        List alarmInfoList = null;
        // 故障発生状況一覧機能多発マスク解除イベントで使用する警報キャッシュの参照処理のオブジェクトを生成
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
            TrblGenSttnListRowGroup rowGroup = (TrblGenSttnListRowGroup) rowGroupList.get(i);

            // 発生警報IDが一致した場合
            if (genId == rowGroup.getAlarmInfo().getGenId()) {

                // キャッシュから取得した項目が0件の場合
                if (alarmInfoList.isEmpty()) {

                    // 行グループリストより行グループを削除
                    rowGroupList.remove(i);
                } else {

                    // 警報情報リストより故障発生状況一覧機能で使用する警報情報を取得
                    TrblGenSttnListAlarmInfo alarmInfo = (TrblGenSttnListAlarmInfo) alarmInfoList.get(0);

                    // 警報情報より行グループを作成
                    TrblGenSttnListRowGroup newRowGroup = new TrblGenSttnListRowGroup(this, alarmInfo);

                    // 行グループリストの指定位置の行グループを更新
                    rowGroupList.set(i, newRowGroup);
                }
                isFinder = true;
                break;
            }
        }

        // 画面上にマスク解除の警報情報が存在しない場合
        if (!isFinder && !alarmInfoList.isEmpty()) {

            // 警報情報リストより故障発生状況一覧機能で使用する警報情報を取得
            TrblGenSttnListAlarmInfo alarmInfo =
                (TrblGenSttnListAlarmInfo) alarmInfoList.get(0);

            // 警報情報より行グループを作成
            TrblGenSttnListRowGroup rowGroup =
                new TrblGenSttnListRowGroup(this, alarmInfo);

            // 行グループリストの指定位置の行グループを更新
            rowGroupList.add(rowGroup);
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
            MHH.debug("特定作業中イベント処理開始");
        }
        // 表示されているテーブルを取得
        BaseTable visibleTable = getVisibleTable();
        // 表示されているテーブルより行グループリストを取得
        List rowGroupList = visibleTable.getSnapShotGroupRowList();
        // 故障発生状況一覧機能で使用する警報情報
        TrblGenSttnListAlarmInfo alarmInfo;

        int billIdListCount = parameters.getBillIdList().length;
        for (int i = 0; i < billIdListCount; i++) {

            int rowGroupListCount = rowGroupList.size();
            for (int j = 0; j < rowGroupListCount; j++) {

                // 行グループリストより行グループを取得
                TrblGenSttnListRowGroup rowGroup = (TrblGenSttnListRowGroup) rowGroupList.get(j);
                // この行グループに紐付く警報情報を取得
                alarmInfo = (TrblGenSttnListAlarmInfo) rowGroup.getAlarmInfo();
                // ビルIDが一致した場合
                if (parameters.getBillIdList()[i].equals(alarmInfo.getBillId())) {

                    // 行グループより1行目の行を取得
                    FirstTableRow firstRow =
                        (FirstTableRow) rowGroup.getTableRow(GenSttnRowGroupConstants.FIRST_TABLE_ROW);

                    // 1行目の行よりセルスタイルを取得
                    BaseCellStyle cellStyle = firstRow.getCellStyleAt(TrblGenSttnListRowGroup.CELL_BILL);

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
            MHH.debug("特定作業中イベント（ダブルバッファ）処理開始");
        }
        // 故障発生状況一覧機能で使用する警報情報
        TrblGenSttnListAlarmInfo alarmInfo;

        int billIdListCount = parameters.getBillIdList().length;
        for (int i = 0; i < billIdListCount; i++) {

            int rowGroupListCount = rowGroupList.size();
            for (int j = 0; j < rowGroupListCount; j++) {

                // 行グループリストより行グループを取得
                TrblGenSttnListRowGroup rowGroup = (TrblGenSttnListRowGroup) rowGroupList.get(j);
                // この行グループに紐付く警報情報を取得
                alarmInfo = (TrblGenSttnListAlarmInfo) rowGroup.getAlarmInfo();
                // ビルIDが一致した場合
                if (parameters.getBillIdList()[i].equals(alarmInfo.getBillId())) {

                    // 行グループより1行目の行を取得
                    FirstTableRow firstRow =
                        (FirstTableRow) rowGroup.getTableRow(GenSttnRowGroupConstants.FIRST_TABLE_ROW);

                    // 1行目の行よりセルスタイルを取得
                    BaseCellStyle cellStyle = firstRow.getCellStyleAt(TrblGenSttnListRowGroup.CELL_BILL);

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
     * @param alarmInfoList 警報情報リスト
     * @return 警報ＩＤ重複チェック用HashSet
     */
    private HashSet getGenIdCheckSet(List alarmInfoList) {

        // 警報ＩＤ重複チェックを行うための変数
        HashSet genIdCheckSet = new HashSet();

        // 警報キャッシュ参照リスト件数分処理繰返し
        int alarmInfoListCount = alarmInfoList.size();
        for (int i = 0; i < alarmInfoListCount; i++) {

            // 警報情報取得
            TrblGenSttnListAlarmInfo alarmInfo =
                (TrblGenSttnListAlarmInfo) alarmInfoList.get(i);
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
            TrblGenSttnListRowGroup rowGroup,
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

        // 故障発生状況一覧機能で使用する警報情報
        TrblGenSttnListAlarmInfo alarmInfo;
        // 故障発生状況一覧機能で使用する行グループ
        TrblGenSttnListRowGroup rowGroup;
        // 1行目
        FirstTableRow firstRow;

        // CWK2-0185SI4 削除開始
        //// 3行目
        //ThirdTableRow thirdRow;
        // CWK2-0185SI4 削除終了
        // CWK2-0101PT2 削除開始
        //// 4行目
        //FourthTableRow fourthRow;
        // CWK2-0101PT2 削除終了

        // テーブルの行グループのサイズ
        int rowGroupListCount = newRowGroupList.size();
        for (int i = 0; i < rowGroupListCount; i++) {

            // 行グループリストより行グループを取得
            rowGroup = (TrblGenSttnListRowGroup) newRowGroupList.get(i);
            // この行グループに紐付く警報情報を取得
            alarmInfo = (TrblGenSttnListAlarmInfo) rowGroup.getAlarmInfo();

            // ビルＩＤに紐付く最新の警報情報取得
            GenSttnListNewestAlarmInfo newestBillStatAlarmInfo
                = newestStatCreator.getNewestBillStatAlarmInfo(alarmInfo.getBillId());

            if (newestBillStatAlarmInfo != null) {
                // 警報情報にビル情報更新
                // 特定作業中フラグ
                alarmInfo.setTokuteiOnFlg(newestBillStatAlarmInfo.getTokuteiOnFlg());
                // エンジン有無
                alarmInfo.setEngFlag(newestBillStatAlarmInfo.getEngFlag());

                // 警報情報にビル情報更新
                // 停電(M系)
                alarmInfo.setPowerFailM(newestBillStatAlarmInfo.getPowerFailM());
                // 停電(B系)
                alarmInfo.setPowerFailB(newestBillStatAlarmInfo.getPowerFailB());
                // CW31-0324SI 追加開始
                // 警報情報にビル情報更新
                // 最新ビル入局中状態
                alarmInfo.setEnterStat(newestBillStatAlarmInfo.getEnterStat());
                // １行目入局中状態を更新
                firstRow = (FirstTableRow) rowGroup.getTableRow(GenSttnRowGroupConstants.FIRST_TABLE_ROW);
                firstRow.setOnStat(alarmInfo.getTableEnterStat());
                // CW31-0324SI 追加終了

                // セル状態の更新
                if (rowGroup.getCellBillFlag()) {
                    // ***1行目更新***
                    firstRow = (FirstTableRow) rowGroup.getTableRow(GenSttnRowGroupConstants.FIRST_TABLE_ROW);

                    // セルスタイルを取得
                    BaseCellStyle cellStyle = firstRow.getCellStyleAt(TrblGenSttnListRowGroup.CELL_BILL);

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

            // CWK2-0185SI4 削除開始
            //// ビルＩＤ・フロアＣＤに紐付く最新の警報情報取得
            //GenSttnListNewestAlarmInfo newestBillFloorStatAlarmInfo
            //    = newestStatCreator.getNewestBillFloorStatAlarmInfo(alarmInfo.getBillId(), alarmInfo.getFloorCd());
            //
            //if (newestBillFloorStatAlarmInfo != null) {
            //
            //    // 警報情報に警報情報更新
            //    // 最新RE試験中フラグ
            //    alarmInfo.setNewestResikenFlg(newestBillFloorStatAlarmInfo.getNewestResikenFlg());
            //    // 最新M系異常中フラグ
            //    alarmInfo.setNewestMTroublecFlg(newestBillFloorStatAlarmInfo.getNewestMTroublecFlg());
            //
            //    // セル状態の更新
            //    if (rowGroup.getCellBillFlag()) {
            //        // ***3行目更新***
            //        thirdRow = (ThirdTableRow) rowGroup.getTableRow(GenSttnRowGroupConstants.THIRD_TABLE_ROW);
            //        // RE試験中フラグ、M系異常設定
            //        thirdRow.setReState(alarmInfo.getTableNewestResikenFlg()
            //                          + alarmInfo.getTableNewestMTroublecFlg());
            //    }
            //}
            // CWK2-0185SI4 削除終了
            // CWK2-0101PT2 削除開始
            //// 監視装置ＩＤに紐付く最新の警報情報取得
            //GenSttnListNewestAlarmInfo newestSetsubiStatAlarmInfo
            //  = newestStatCreator.getNewestSetsubiStatAlarmInfo(alarmInfo.getSotiId());
            //
            //if (newestSetsubiStatAlarmInfo != null) {
            //
            //  // 警報情報に警報情報更新
            //  // 最新装置試験中フラグ
            //  alarmInfo.setNewestSikenFlg(newestSetsubiStatAlarmInfo.getNewestSikenFlg());
            //  // 最新新設中試験モードフラグ
            //  alarmInfo.setNewestSinsetuFlg(newestSetsubiStatAlarmInfo.getNewestSinsetuFlg());
            //
            //  // セル状態の更新
            //  if (rowGroup.getCellEquipFlag()) {
            //      // ***4行目更新***
            //      fourthRow = (FourthTableRow) rowGroup.getTableRow(GenSttnRowGroupConstants.FORTH_TABLE_ROW);
            //      // 設備状態設定
            //      fourthRow.setEquipState(alarmInfo.getTableNewestSikenFlg()
            //                            + alarmInfo.getTableNewestSinsetuFlg());
            //  }
            //}
            // CWK2-0101PT2 削除終了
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
}

/*
 * $Log: TrblGenSttnListCL.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */