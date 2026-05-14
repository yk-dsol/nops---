package jp.co.ntt_f.ops.client.monitoring.monitoring.gensttn.powerfailgensttnlist;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.util.HashSet;
import java.util.List;
import javax.swing.JLabel;
import javax.swing.SwingUtilities;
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
import jp.co.ntt_f.ops.client.base.gui.widgets.BasePanel;
//IV-V1-2-1 変更開始
//import jp.co.ntt_f.ops.client.base.gui.widgets.BaseTable;
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.BaseTable;
//import jp.co.ntt_f.ops.client.base.gui.widgets.BaseTableCellInfo;
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.BaseTableCellInfo;
//import jp.co.ntt_f.ops.client.base.gui.widgets.BaseTableDataView;
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.BaseTableDataView;
//import jp.co.ntt_f.ops.client.base.gui.widgets.IBaseTableRow;
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.IBaseTableRow;
//import jp.co.ntt_f.ops.client.base.gui.widgets.IBaseTableRowGroup;
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.IBaseTableRowGroup;
//IV-V1-2-1 変更終了
import jp.co.ntt_f.ops.client.base.util.ClientUtil;
import jp.co.ntt_f.ops.client.base.util.CsvHelperException;
import jp.co.ntt_f.ops.client.base.util.FontFactory;
import jp.co.ntt_f.ops.client.base.util.XsltHelperException;
import jp.co.ntt_f.ops.client.common.constants.ClientCommonPathConstants;
import jp.co.ntt_f.ops.client.common.constants.DialogConstants;
import jp.co.ntt_f.ops.client.common.constants.ScreenColorConstants;
import jp.co.ntt_f.ops.client.common.util.misc.FileNameMaker;
import jp.co.ntt_f.ops.client.common.util.misc.HtmlUtil;
import jp.co.ntt_f.ops.client.monitoring.monitoring.base.AbstractAsyncFrame;
// IV-V1-2-1 変更行
// import jp.co.ntt_f.ops.client.monitoring.monitoring.base.IDoubleBufferedTableOwner;
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.IDoubleBufferedTableOwner;
import jp.co.ntt_f.ops.client.monitoring.monitoring.base.IFilterParentFrame;
import jp.co.ntt_f.ops.client.monitoring.monitoring.base.IMonitoringEventParameters;
import jp.co.ntt_f.ops.client.monitoring.monitoring.base.ManyAlrmMskUnLockEventParameters;
import jp.co.ntt_f.ops.client.monitoring.monitoring.base.MonitoringDialog;
import jp.co.ntt_f.ops.client.monitoring.monitoring.base.MonitoringEvent;
import jp.co.ntt_f.ops.client.monitoring.monitoring.base.TokuteiFlgEventParameters;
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
import jp.co.ntt_f.ops.client.monitoring.monitoring.gensttn.powerfailgensttnlist.PowerfailGenSttnListRowGroup.FirstTableRow;
// CWK2-0091 MA 追加開始
import jp.co.ntt_f.ops.client.monitoring.monitoring.gensttn.powerfailgensttnlist.PowerfailGenSttnListRowGroup.FourthTableRow;
import jp.co.ntt_f.ops.client.monitoring.monitoring.gensttn.powerfailgensttnlist.PowerfailGenSttnListRowGroup.ThirdTableRow;
// CWK2-0091 MA 追加終了
// CWK2-0230PT2 削除行
//import jp.co.ntt_f.ops.client.monitoring.monitoring.gensttn.powerfailgensttnlist.PowerfailGenSttnListRowGroup.FourthTableRow;
// CWK2-0187SI4 削除行
//import jp.co.ntt_f.ops.client.monitoring.monitoring.gensttn.powerfailgensttnlist.PowerfailGenSttnListRowGroup.ThirdTableRow;
import jp.co.ntt_f.ops.client.monitoring.monitoring.gensttn.powerfailgensttnlistfilter.PowerfailGenSttnListFilterCL;
import jp.co.ntt_f.ops.client.support.general.menuindicator.menuindicator.MenuIndicatorCL;
import jp.co.ntt_f.ops.client.support.general.sort.sort.ISortCondInputCallBack;
import jp.co.ntt_f.ops.client.support.general.sort.sort.SortCondInputCL;
import jp.co.ntt_f.ops.client.support.general.sort.sort.SortCondInputCP;
import jp.co.ntt_f.ops.common.constants.TokuteiFlgConstants;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
//IV-V1-2-1 削除開始
//import com.klg.jclass.table.JCCellRange;
//import com.klg.jclass.table.JCTableEnum;
//IV-V1-2-1 削除終了

/**
 * <p>[概 要] 設備監視システム 停電発生状況一覧機能の画面です。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] JDK 21.0.8, Raspberry 1.4.1</p>
 * <p>[履 歴] 2006/04/20 CWK2-0187 SI4 対応。
 *            2006/06/21 CWK2-0230 PT2 対応。
 *            2006/08/24 CWK2-0087 FC2 対応。
 *            2006/09/07 CWK2-0050 PT3 対応。
 *            2006/10/20 CWK2-0091 MA  対応。
 *            2026/03/25 IV-V1-2-1 削除。</p>
 * <p>Copyright(c) 2005,2027 NTT Anode Energy Corporation. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 山下 選也
 * @author 2006/04/20 梶村 健太 CWK2-0187 SI4 バグ修正
 * @author 2006/06/21 梶村 健太 CWK2-0230 PT2 バグ修正
 * @author 2006/08/24 鈴木 加奈 CWK2-0087 FC2 メッセージ変更
 * @author 2006/09/07 西村 正英 CWK2-0050 PT3 バグ修正
 * @author 2006/10/20 原口 雅則 CWK2-0091 MA  バグ修正
 * @author 2026/03/25 彭 淮靖 IV-V1-2-1 削除
 */
public class PowerfailGenSttnListCL extends AbstractAsyncFrame
    implements IDoubleBufferedTableOwner, IFilterParentFrame, ISortCondInputCallBack {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: PowerfailGenSttnListCL.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * デバッグログを出力するための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
        .getMessageHandlingHelper(PowerfailGenSttnListCL.class);

    /**
     * 機能 ID に停電発生状況一覧の画面 ID を設定します。
     */
    public static final String FUNCTION_ID = "A020300";

    /**
     * 機能名に停電発生状況一覧の画面名を設定します。
     */
    static final String FUNCTION_NAME = "停電発生状況一覧";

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
     * ログ用のシステムエラーの際に使用するメッセージ ID です。
     */
    private static final String ID_SYSTEM_ERROR_LOG = "LZ00104";
    // CWK2-0087 FC2 追加終了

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
    private PowerfailGenSttnListMouseAdapter mouseAdapter = new PowerfailGenSttnListMouseAdapter(this);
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
     * 停電発生状況一覧テーブルです。
     */
    private BaseTable tablePowerfailGenSttnList = null;

    /**
     * 停電発生状況一覧バッファテーブルです。
     */
    private BaseTable bufferTablePowerfailGenSttnList = null;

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
    public PowerfailGenSttnListCL() {

        super(1024);
        initialize();
    }

    /**
     * <p>[概 要] 初期処理を実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void initialize() {
        // IV-V1-2-1 削除開始
        // // 機能IDを設定
        // this.setFunctionId(FUNCTION_ID);
        // // タイトルを設定
        // this.setTitle(FUNCTION_NAME);
        // // 位置とサイズを設定
        // this.setBounds(ClientUtil.getKeepRectangle(FUNCTION_ID, 1024, 700));
        // // コンテントペインを設定
        // this.setContentPane(getPanelMain());
        // // フィルタボタンを活性化または非活性化に設定
        // this.doEnabledFilterButton();
        //
        // // フォーカストラヴァーサルポリシーを生成
        // BaseFocusTraversalPolicy order = new BaseFocusTraversalPolicy();
        // // 「並ベ替えボタン」をフォーカスオーダーの最初に設定
        // order.addOrderComponent(getButtonSort());
        // // 「印刷ボタン」をフォーカスオーダー次に設定
        // order.addOrderComponent(getButtonPrint());
        // // 「ファイル出力ボタン」をフォーカスオーダー次に設定
        // order.addOrderComponent(getButtonOutPut());
        // // 「フィルタボタン」をフォーカスオーダー次に設定
        // order.addOrderComponent(getButtonFilter());
        // // 「閉じるボタン」をフォーカスオーダーの最後に設定
        // order.addOrderComponent(getButtonClose());
        // // フォーカストラヴァーサルポリシーをフレームに設定
        // this.setFocusTraversalPolicy(order);
        // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] メインパネルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return BasePanel メインパネル
     */
    private BasePanel getPanelMain() {
        // IV-V1-2-1 削除開始
        // if (panelMain == null) {
        //
        //     panelMain = new BasePanel();
        //     panelMain.setLayout(null);
        //     panelMain.add(getPanelHeader(), null);
        //     panelMain.add(getTablePowerfailGenSttnList(), null);
        //     panelMain.add(getBufferTablePowerfailGenSttnList(), null);
        //     panelMain.add(getPanelFooter(), null);
        //
        //     // コンテントペインコンポーネントリスナーを生成
        //     ContentPaneComponentAdapter cpca = new ContentPaneComponentAdapter();
        //     // 描画する領域の高さを設定
        //     cpca.setViewHeight(665);
        //     // ヘッダ区画の高さを設定
        //     cpca.setHeaderHeight(40);
        //     // リサイズコンポネント区画の最低描画の高さを設定
        //     cpca.setMinimumResizeHeight(161);
        //     // フッタ区画の高さを設定
        //     cpca.setFooterHeight(40);
        //     // リサイズと再配置するコンポーネントを登録
        //     cpca.addResizeComponent(getTablePowerfailGenSttnList());
        //     cpca.addResizeComponent(getBufferTablePowerfailGenSttnList());
        //     // 再配置するコンポーネントを登録(再配置のみでリサイズしない)
        //     cpca.addRelocationComponent(getPanelFooter());
        //
        //     // メインパネルにコンテントペインコンポーネントリスナーを登録
        //     panelMain.addComponentListener(cpca);
        // }
        // IV-V1-2-1 削除終了
        // IV-V1-2-1 変更行
        // return panelMain;
        return null;
    }

    /**
     * <p>[概 要] ヘッダーパネルを生成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ヘッダーパネル
     */
    protected BasePanel getPanelHeader() {
        // IV-V1-2-1 削除開始
        // if (panelHeader == null) {
        //
        //     panelHeader = new BasePanel();
        //     panelHeader.setLayout(null);
        //     panelHeader.setLocation(8, 5);
        //     panelHeader.setSize(1002, 30);
        //     panelHeader.add(getButtonSort(), null);
        //     panelHeader.add(getButtonPrint(), null);
        //     panelHeader.add(getButtonOutPut(), null);
        //     panelHeader.add(getButtonFilter(), null);
        // }
        // IV-V1-2-1 削除終了
        // IV-V1-2-1 変更行
        // return panelHeader;
        return null;
    }

    /**
     * <p>[概 要] フッターパネルを生成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return フッターパネル
     */
    protected BasePanel getPanelFooter() {
        // IV-V1-2-1 削除開始
        // if (panelFooter == null) {
        //
        //     panelFooter = new BasePanel();
        //     panelFooter.setLayout(null);
        //     panelFooter.setLocation(8, 635);
        //     panelFooter.setSize(1002, 30);
        //     panelFooter.add(getButtonClose(), null);
        // }
        // IV-V1-2-1 削除終了
        // IV-V1-2-1 変更行
        // return panelFooter;
        return null;
    }

    /**
     * <p>[概 要] 並べ替えボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 並べ替えボタン
     */
    private BaseButton getButtonSort() {
        // IV-V1-2-1 削除開始
        // if (buttonSort == null) {
        //
        //     buttonSort = new BaseButton("並べ替え");
        //     buttonSort.setLocation(0, 0);
        //     buttonSort.addActionListener(new ActionListener() {
        //         public void actionPerformed(ActionEvent e) {
        //
        //             try {
        //
        //                 // 並べ替え実行処理
        //                 buttonSortActionPerformed(e);
        //             } catch (Exception exception) {
        //
        //                 // システム異常ログを出力
        //                 // CWK2-0087 FC2 修正行
        //                 //writeFatalErroLog(ID_SYSTEM_ERROR, exception);
        //                 writeFatalErroLog(ID_SYSTEM_ERROR_LOG, exception);
        //
        //                 // 画面終了フラグを終了に設定
        //                 setFrameEndFlag(true);
        //
        //                 // エラーダイアログを表示
        //                 showErrorDialog(ID_SYSTEM_ERROR);
        //             }
        //         }
        //     });
        // }
        // IV-V1-2-1 削除終了
        // IV-V1-2-1 変更行
        // return buttonSort;
        return null;
    }

    /**
     * <p>[概 要] 印刷ボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 印刷ボタン
     */
    private BaseButton getButtonPrint() {
        // IV-V1-2-1 削除開始
        // if (buttonPrint == null) {
        //
        //     buttonPrint = new BaseButton("印刷");
        //     buttonPrint.setLocation(115, 0);
        //     buttonPrint.addActionListener(new ActionListener() {
        //         public void actionPerformed(ActionEvent e) {
        //
        //             try {
        //
        //                 // 印刷実行処理
        //                 buttonPrintActionPerformed(e);
        //             } catch (Exception exception) {
        //
        //                 // システム異常ログを出力
        //                 // CWK2-0087 FC2 修正行
        //                 //writeFatalErroLog(ID_SYSTEM_ERROR, exception);
        //                 writeFatalErroLog(ID_SYSTEM_ERROR_LOG, exception);
        //
        //                 // 画面終了フラグを終了に設定
        //                 setFrameEndFlag(true);
        //
        //                 // エラーダイアログを表示
        //                 showErrorDialog(ID_SYSTEM_ERROR);
        //             }
        //         }
        //     });
        // }
        // IV-V1-2-1 削除終了
        // IV-V1-2-1 変更行
        // return buttonPrint;
        return null;
    }

    /**
     * <p>[概 要] ファイル出力ボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ファイル出力ボタン
     */
    private BaseButton getButtonOutPut() {
        // IV-V1-2-1 削除開始
        // if (buttonOutPut == null) {
        //
        //     buttonOutPut = new BaseButton("ファイル出力");
        //     buttonOutPut.setLocation(230, 0);
        //     buttonOutPut.addActionListener(new ActionListener() {
        //         public void actionPerformed(ActionEvent e) {
        //
        //             try {
        //
        //                 // ファイル出力実行処理
        //                 buttonOutPutActionPerformed(e);
        //             } catch (Exception exception) {
        //
        //                 // システム異常ログを出力
        //                 // CWK2-0087 FC2 修正行
        //                 //writeFatalErroLog(ID_SYSTEM_ERROR, exception);
        //                 writeFatalErroLog(ID_SYSTEM_ERROR_LOG, exception);
        //
        //                 // 画面終了フラグを終了に設定
        //                 setFrameEndFlag(true);
        //
        //                 // エラーダイアログを表示
        //                 showErrorDialog(ID_SYSTEM_ERROR);
        //             }
        //         }
        //     });
        // }
        // IV-V1-2-1 削除終了
        // IV-V1-2-1 変更行
        // return buttonOutPut;
        return null;
    }

    /**
     * <p>[概 要] フィルタボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 確認ボタン
     */
    private BaseButton getButtonFilter() {
        // IV-V1-2-1 削除開始
        // if (buttonFilter == null) {
        //
        //     buttonFilter = new BaseButton("フィルタ");
        //     buttonFilter.setLocation(345, 0);
        //     buttonFilter.addActionListener(new ActionListener() {
        //         public void actionPerformed(ActionEvent e) {
        //
        //             try {
        //
        //                 // フィルタ実行処理
        //                 buttonFilterActionPerformed(e);
        //             } catch (Exception exception) {
        // 
        //                 // システム異常ログを出力
        //                 // CWK2-0087 FC2 修正行
        //                 //writeFatalErroLog(ID_SYSTEM_ERROR, exception);
        //                 writeFatalErroLog(ID_SYSTEM_ERROR_LOG, exception);
        //
        //                 // 画面終了フラグを終了に設定
        //                 setFrameEndFlag(true);
        //
        //                 // エラーダイアログを表示
        //                 showErrorDialog(ID_SYSTEM_ERROR);
        //             }
        //         }
        //     });
        // }
        // IV-V1-2-1 削除終了
        // IV-V1-2-1 変更行
        // return buttonFilter;
        return null;
    }

    /**
     * <p>[概 要] 停電発生状況一覧テーブルを返します。</p>
     * <p>[詳 細] カラムヘッダーを生成します。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 停電発生状況一覧テーブル
     */
    private BaseTable getTablePowerfailGenSttnList() {
        // IV-V1-2-1 削除開始
        // if (tablePowerfailGenSttnList == null) {
        //
        //     tablePowerfailGenSttnList = createTable();
        //     // テーブルのサイズと位置を設定
        //     tablePowerfailGenSttnList.setLocation(8, 40);
        //     tablePowerfailGenSttnList.setSize(1002, 585);
        //     // テーブルを表示に設定
        //     tablePowerfailGenSttnList.setVisible(true);
        // }
        // IV-V1-2-1 削除終了
        // IV-V1-2-1 変更行
        // return tablePowerfailGenSttnList;
        return null;
    }

    /**
     * <p>[概 要] 停電発生状況一覧バッファテーブルを返します。</p>
     * <p>[詳 細] カラムヘッダーを生成します。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 停電発生状況一覧バッファテーブル
     */
    private BaseTable getBufferTablePowerfailGenSttnList() {
        // IV-V1-2-1 削除開始
        // if (bufferTablePowerfailGenSttnList == null) {
        //
        //     bufferTablePowerfailGenSttnList = createTable();
        //     // バッファテーブルのサイズと位置を設定
        //     bufferTablePowerfailGenSttnList.setLocation(8, 40);
        //     bufferTablePowerfailGenSttnList.setSize(1002, 585);
        //     // バッファテーブルを非表示に設定
        //     bufferTablePowerfailGenSttnList.setVisible(false);
        // }
        // IV-V1-2-1 削除終了
        // IV-V1-2-1 変更行
        // return bufferTablePowerfailGenSttnList;
        return null;
    }

    /**
     * <p>[概 要] テーブルを生成して返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 生成されたテーブル
     */
    private BaseTable createTable() {
        // IV-V1-2-1 削除開始
        // // テーブルを生成
        // BaseTable table = new BaseTable();
        //
        // // テーブルの行の高さを設定
        // table.setPixelHeight(JCTableEnum.ALL, 23);
        //
        // // セルタイプを設定
        // table.getCellAreaHandler().setTableCellInfo(new BaseTableCellInfo());
        //
        // // カラムヘッダーを生成
        // IBaseTableRowGroup columnHeader = PowerfailGenSttnListRowGroup.createColumnHeader(this);
        //
        // // テーブルにカラムヘッダーを設定
        // table.setColumnHeader(columnHeader, PowerfailGenSttnListRowGroup.TABLE_COLUMN_WIDTH);
        //
        // // テーブルのカラムヘッダーのスパン(マージ)を設定
        // table.addSpannedRange(new JCCellRange(0, 0, 2, 0));
        // table.addSpannedRange(new JCCellRange(0, 1, 2, 1));
        // table.addSpannedRange(new JCCellRange(0, 2, 2, 2));
        // table.addSpannedRange(new JCCellRange(0, 3, 2, 3));
        // table.addSpannedRange(new JCCellRange(0, 4, 0, 4));
        // table.addSpannedRange(new JCCellRange(0, 5, 2, 5));
        // table.addSpannedRange(new JCCellRange(0, 6, 0, 9));
        // table.addSpannedRange(new JCCellRange(1, 6, 2, 6));
        // table.addSpannedRange(new JCCellRange(1, 7, 2, 7));
        // table.addSpannedRange(new JCCellRange(1, 8, 2, 8));
        // table.addSpannedRange(new JCCellRange(1, 9, 2, 9));
        //
        // // テーブルにマウスリスナを登録
        // // CWK2-0050 PT3 削除行
//      //   PowerfailGenSttnListMouseAdapter mouseAdapter = new PowerfailGenSttnListMouseAdapter(this);
        // table.addMouseListener(mouseAdapter);
        // // CWK2-0050 PT3 削除行
//      //   table.getDataSource().addTableDataListener(mouseAdapter.createTableDataListener());
        // IV-V1-2-1 削除終了
        // IV-V1-2-1 変更行
        // return table;
        return null;
    }

    /**
     * <p>[概 要] 閉じるボタンを返します。</p>
     * <p>[詳 細] 閉じるボタン専用のアクションリスナーを登録します。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 閉じるボタン
     */
    private BaseButton getButtonClose() {
        // IV-V1-2-1 削除開始
        // if (buttonClose == null) {
        //
        //     buttonClose = new BaseButton("閉じる");
        //     buttonClose.setLocation(892, 0);
        //     // 閉じるボタン専用のアクションリスナーを登録
        //     buttonClose.addActionListener(new CloseButtonActionAdapter(this));
        // }
        // IV-V1-2-1 削除終了
        // IV-V1-2-1 変更行
        // return buttonClose;
        return null;
    }

    /**
     * <p>[概 要] 並べ替えボタンを押下すると呼び出されます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param e アクションイベント
     */
    private void buttonSortActionPerformed(ActionEvent e) {
        // IV-V1-2-1 削除開始
        // // 並べ替え条件入力画面を生成
        // sortCondInputCL = new SortCondInputCL(this, LIST_ITEM_VALUE);
        // // 並べ替え条件入力画面を表示
        // sortCondInputCL.displaySortCondInput();
        // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] 印刷ボタンを押下すると呼び出されます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param e アクションイベント
     */
    private void buttonPrintActionPerformed(ActionEvent e) {
        // IV-V1-2-1 削除開始
        // // 表示されているテーブルを取得
        // BaseTable visibleTable = getVisibleTable();
        //
        // // xml 作成処理
        // String xml = GenSttnListPrinter.getXml(visibleTable.getSnapShotGroupRowList(), FUNCTION_ID);
        //
        // // xml → html 変換処理
        // String html = null;
        // try {
        //
        //     html = GenSttnListPrinter.getHtml(xml, FUNCTION_ID);
        // } catch (XsltHelperException exception) {
        //
        //     // システム異常ログを出力
        //     writeFatalErroLog(ID_OUTPUT_ERROR, exception);
        //
        //     // 画面終了フラグを未終了に設定
        //     setFrameEndFlag(false);
        //
        //     // エラーダイアログを表示
        //     showErrorDialog(ID_OUTPUT_ERROR);
        //     return;
        // }
        //
        // // html ファイル出力処理
        // FileOutputStream fos = null;
        // String path = null;
        // try {
        //
        //     // ファイル名の取得
        //     String filename = FileNameMaker.makeHtmlFileName(FUNCTION_NAME);
        //
        //     // ファイルを出力するディレクトリのチェック
        //     File f = new File(ClientCommonPathConstants.HTML_PATH);
        //     if (!f.exists()) {
        //
        //         // ディレクトリが存在しなければ作成
        //         f.mkdirs();
        //     }
        //
        //     path = ClientCommonPathConstants.HTML_PATH + ClientUtil.FILE_SEPARATOR + filename;
        //     // FileOutputStream
        //     fos = new FileOutputStream(path);
        //     fos.write(html.getBytes());
        // } catch (FileNotFoundException exception) {
        //
        //     // システム異常ログを出力
        //     writeFatalErroLog(ID_OUTPUT_ERROR, exception);
        //
        //     // 画面終了フラグを未終了に設定
        //     setFrameEndFlag(false);
        //
        //     // エラーダイアログを表示
        //     showErrorDialog(ID_OUTPUT_ERROR);
        // } catch (IOException exception) {
        //
        //     // システム異常ログを出力
        //     writeFatalErroLog(ID_OUTPUT_ERROR, exception);
        //
        //     // 画面終了フラグを未終了に設定
        //     setFrameEndFlag(false);
        //
        //     // エラーダイアログを表示
        //     showErrorDialog(ID_OUTPUT_ERROR);
        // } finally {
        //
        //     if (fos != null) {
        //
        //         try {
        //
        //             fos.close();
        //         } catch (IOException exception) {
        //
        //             // システム異常ログを出力
        //             writeFatalErroLog(ID_OUTPUT_ERROR, exception);
        //
        //             // 画面終了フラグを未終了に設定
        //             setFrameEndFlag(false);
        //
        //             // エラーダイアログを表示
        //             showErrorDialog(ID_OUTPUT_ERROR);
        //         }
        //     }
        // }
        //
        // // ブラウザ表示処理
        // if (path != null) {
        //
        //     try {
        //
        //         HtmlUtil.showie(path);
        //     } catch (IOException exception) {
        //
        //         // システム異常ログを出力
        //         writeFatalErroLog(ID_DISP_ERROR, exception);
        //
        //         // 画面終了フラグを未終了に設定
        //         setFrameEndFlag(false);
        //
        //         // エラーダイアログを表示
        //         showErrorDialog(ID_DISP_ERROR);
        //     }
        // }
        // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] ファイル出力ボタンを押下すると呼び出されます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param e アクションイベント
     */
    private void buttonOutPutActionPerformed(ActionEvent e) {
        // IV-V1-2-1 削除開始
        // // 表示されているテーブルを取得
        // BaseTable visibleTable = getVisibleTable();
        //
        // try {
        //
        //     GenSttnListCsvWriter.outputCsv(visibleTable.getSnapShotGroupRowList(), this);
        // } catch (CsvHelperException exception) {
        //
        //     // システム異常ログを出力
        //     writeFatalErroLog(ID_OUTPUT_ERROR, exception);
        //
        //     // 画面終了フラグを未終了に設定
        //     setFrameEndFlag(false);
        //
        //     // エラーダイアログを表示
        //     showErrorDialog(ID_OUTPUT_ERROR);
        // }
        // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] フィルタボタンを押下すると呼び出されます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param e アクションイベント
     */
    private void buttonFilterActionPerformed(ActionEvent e) {
        // IV-V1-2-1 削除開始
        // // フィルタボタンを非活性化
        // buttonFilter.setEnabled(false);
        // // 停電発生状況一覧（フィルタ）画面を生成
        // PowerfailGenSttnListFilterCL filterCL = new PowerfailGenSttnListFilterCL();
        // // 画面を表示
        // filterCL.setVisible(true);
        // // 初期情報取得処理を実行
        // filterCL.displayPowerfailGenSttnListFilter();
        // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] カラムヘッダーの全詳細行表示ボタン又は全詳細行非表示ボタンを押下すると呼び出されます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param e アクションイベント
     * @param hiddenFlag 非表示の場合は true、そうでなければ false
     */
    void buttonAllHiddenChangedActionPerformed(ActionEvent e, boolean hiddenFlag) {
        // IV-V1-2-1 削除開始
        // // 表示されているテーブルを取得
        // BaseTable visibleTable = getVisibleTable();
        //
        // // スナップショットを取得
        // List snapshot = visibleTable.getSnapShotGroupRowList();
        //
        // int maxSize = snapshot.size();
        // for (int i = 0; i < maxSize; i++) {
        //
        //     // 行グループを取得
        //     IBaseTableRowGroup tableRowGroup = (IBaseTableRowGroup) snapshot.get(i);
        //     // 行グループの行数を取得
        //     int rowCount = tableRowGroup.getGroupRowCount();
        //     // 行グループの行数を判定(3行以上の場合は、詳細行有り)
        //     if (PowerfailGenSttnListRowGroup.DISP_ROW_BOUND < rowCount) {
        //
        //         // 行グループより1番目の行を取得
        //         IBaseTableRow tablerow = tableRowGroup.getTableRow(0);
        //         // 1番目の行に詳細行表示ボタン又は詳細行非表示ボタンがある場合
        //         if (!tablerow.getValueAt(4).equals("")) {
        //
        //             // 1番目の行より詳細行表示ボタン又は詳細行非表示ボタンを取得
        //             BaseButton button = (BaseButton) tablerow.getValueAt(4);
        //
        //             // 詳細行表示の場合
        //             if (!hiddenFlag) {
        //
        //                 button.setText("▲");
        //             } else {
        //
        //                 button.setText("▼");
        //             }
        //         }
        //
        //         // データヴューを取得
        //         BaseTableDataView dataView = (BaseTableDataView) visibleTable.getDataView();
        //         int viewRowIndex = dataView.getViewRowIndex(tableRowGroup);
        //         if (0 <= viewRowIndex) {
        //
        //             for (int j = PowerfailGenSttnListRowGroup.DISP_ROW_BOUND; j < rowCount; j++) {
        //
        //                 int index = viewRowIndex + j;
        //                 // 行グループより行を取得
        //                 tablerow = tableRowGroup.getTableRow(j);
        //                 // 行の表示フラグを設定
        //                 tablerow.setHidden(hiddenFlag);
        //                 // 行グループの表示フラグを設定
        //                 visibleTable.setRowHidden(index, tablerow.isHidden());
        //             }
        //         }
        //     }
        // }
        // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] 停電発生状況一覧機能の初期表示を実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public void displayPowerfailGenSttnList() {
        // IV-V1-2-1 削除開始
        // // 画面終了フラグを終了に設定
        // setFrameEndFlag(true);
        //
        // // 警報キャッシュへ初期読み込みを行うスレッドを生成
        // PowerfailGenSttnListFrameInitThread thread = new PowerfailGenSttnListFrameInitThread(this);
        // // 警報キャッシュへ初期読み込みを行うスレッドを開始
        // thread.start();
        // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] 停電発生状況一覧テーブルを初期表示を実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newRowGroupList  停電発生状況一覧機能で使用する行グループリスト
     * @param newPriorityCode  優先されるキーのコード
     * @param newPriorityOrder 優先されるキーの昇順・降順条件
     */
    public void initDispTable(List newRowGroupList,
                              String[] newPriorityCode,
                              boolean[] newPriorityOrder) {
        // IV-V1-2-1 削除開始
        // priorityCode = newPriorityCode;
        // priorityOrder = newPriorityOrder;
        // // ビル情報、設備情報更新
        // setTableBillInfo(newRowGroupList, null);
        // // テーブルの更新
        // updPowerfailGenSttnListTable(newRowGroupList);
        // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] 停電発生状況一覧テーブルを初期ロードイベントを実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newRowGroupList 停電発生状況一覧機能で使用する行グループリスト
     */
    public void initLoadTable(List newRowGroupList) {
        // IV-V1-2-1 削除開始
        // // ビル情報、設備情報更新
        // setTableBillInfo(newRowGroupList, null);
        // // テーブルの更新
        // updPowerfailGenSttnListTable(newRowGroupList);
        // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] 停電発生状況一覧テーブルを並べ替え処理を実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newRowGroupList 停電発生状況一覧機能で使用する行グループリスト
     */
    public void sortTable(List newRowGroupList) {
        // IV-V1-2-1 削除開始
        // // テーブルの更新
        // updPowerfailGenSttnListTable(newRowGroupList);
        // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] 停電発生状況一覧テーブルを更新します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newRowGroupList 停電発生状況一覧機能で使用する行グループリスト
     */
    private void updPowerfailGenSttnListTable(List newRowGroupList) {
        // IV-V1-2-1 削除開始
        // // 表示されているテーブル
        // final BaseTable visibleTable;
        // // バッファテーブル
        // final BaseTable bufferTable;
        //
        // // 停電発生状況一覧テーブルが表示されている場合
        // if (getTablePowerfailGenSttnList().isVisible()) {
        //
        //     visibleTable = getTablePowerfailGenSttnList();
        //     bufferTable = getBufferTablePowerfailGenSttnList();
        // } else {
        //
        //     visibleTable = getBufferTablePowerfailGenSttnList();
        //     bufferTable = getTablePowerfailGenSttnList();
        // }
        //
        // // バッファテーブルに行グループを全て追加
        // bufferTable.addTableRowGroups(newRowGroupList);
        //
        // try {
        //     // AWTイベントディスパッチスレッドで非同期的に実行
        //     SwingUtilities.invokeAndWait(new Runnable() {
        //         public void run() {
        //             visibleTable.setVisible(false);
        //             bufferTable.setVisible(true);
        //         }
        //     });
        // } catch (InterruptedException e) {
        //
        //     // 対応する必要はありません
        // } catch (InvocationTargetException e) {
        //
        //     // 対応する必要はありません
        // }
        //
        // // 表示されているテーブルのカラムヘッダー以外の全行を削除
        // visibleTable.removeAllData();
        // // ボタンを活性化または非活性化
        // doEnabledButton();
        // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] ダイアログのボタン押下結果を受けます。</p>
     * <p>[詳 細] テーブルの更新処理で表示したエラーダイアログに関しては、
     *            OK ボタン押下または閉じるボタン押下の際に所有者画面を閉じます。</p>
     * <p>[備 考] 特にありません。</p>
     * @param answer ボタン押下結果
     */
    public void receiveDialogAnswer(int answer) {
        // IV-V1-2-1 削除開始
        // // 画面を終了する場合
        // if (isFrameClosed()) {
        //
        //     // 閉じる実行処理
        //     closeActionPerformed();
        // }
        // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] 画面終了時に呼ばれます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public void closeActionPerformed() {
        // IV-V1-2-1 削除開始
        // // 監視画面管理より停電発生状況一覧画面を削除
        // MonitoringScreenManager.getInstance().removeAlarmListener(FUNCTION_ID);
        //
        // // メニューインジケータへ停電発生状況一覧画面が閉じられたことを通知
        // MenuIndicatorCL.getInstance().menuReturn(FUNCTION_ID);
        //
        // // フレームを破棄
        // dispose();
        // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] 現在停電発生状況一覧機能の画面に表示されているテーブルを返します。</p>
     * <p>[詳 細] ダブルバッファリングされたテーブルのうち、このメソッドが呼び出された
     *            時点で停電発生状況一覧機能の画面に表示されているテーブルを返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 現在停電発生状況一覧機能の画面に表示されているテーブル
     */
    public BaseTable getVisibleTable() {
        // IV-V1-2-1 削除開始
        // // 停電発生状況一覧テーブルが表示されている場合
        // if (getTablePowerfailGenSttnList().isVisible()) {
        //
        //     return getTablePowerfailGenSttnList();
        // } else {
        //
        //     return getBufferTablePowerfailGenSttnList();
        // }
        // IV-V1-2-1 削除終了
        // IV-V1-2-1 追加行
        return null;
    }

    /**
     * <p>[概 要] 監視情報管理よりメッセージ受信通知を受けます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param event 監視情報管理から送られてくる非同期警報
     */
    public void monitoringEventDispatched(MonitoringEvent event) {
        // IV-V1-2-1 削除開始
        // try {
        //
        //     // イベントIDを判定
        //     switch (event.getId()) {
        //     // イベントIDが初期ロード情報表示通知の場合
        //     case MonitoringEvent.INITIAL_LOAD_DISP:
        //
        //         // 初期ロード情報表示通知
        //         evtInitializeLoadDisp();
        //         return;
        //     // イベントIDが非同期警報受信通知の場合
        //     case MonitoringEvent.ASYNC_ALARM:
        //
        //         // 非同期警報受信通知
        //         evtHidokiAlarm(event.getEventParameters());
        //         break;
        //
        //     // イベントIDが状態変化受信通知の場合
        //     case MonitoringEvent.STATE_CHANGE_ALARM:
        //
        //         // 状態変化受信通知
        //         evtChangeState(event.getEventParameters());
        //         break;
        //     // イベントIDがマスク設定通知の場合
        //     case MonitoringEvent.MASK_ON:
        //
        //         // マスク設定通知
        //         evtMaskOn(event.getEventParameters());
        //         break;
        //     // イベントIDがマスク解除通知の場合
        //     case MonitoringEvent.MASK_OFF:
        //
        //         // マスク解除通知
        //         evtMaskOff(event.getEventParameters());
        //         break;
        //     // イベントIDが特定作業中フラグ更新通知の場合
        //     case MonitoringEvent.TOKUTEI_FLG_UPDATE:
        //
        //         // 特定作業中フラグ更新通知
        //         evtUpdTokutei((TokuteiFlgEventParameters) event.getEventParameters());
        //         break;
        //     default:
        //         break;
        //     }
        //
        //     // コンポーネントの再描画
        //     repaint();
        // } catch (AlarmCacheException e) {
        //
        //     // 例外が存在しない場合及びインスタンスが InterruptedException 以外の場合
        //     if (!(e.getCause() != null && e.getCause() instanceof InterruptedException)) {
        //
        //         // システム異常ログを出力
        //         // CWK2-0087 FC2 修正行
        //         //writeFatalErroLog(ID_SYSTEM_ERROR, e);
        //         writeFatalErroLog(ID_SYSTEM_ERROR_LOG, e);
        //
        //         // 画面終了フラグを終了に設定
        //         setFrameEndFlag(true);
        //
        //         // エラーダイアログを表示
        //         showErrorDialog(ID_SYSTEM_ERROR);
        //     }
        // }
        // // ボタンを活性化または非活性化
        // doEnabledButton();
        // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] フィルタボタンを活性化または非活性化にします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public void doEnabledFilterButton() {
        // IV-V1-2-1 削除開始
        // // 監視画面管理に停電発生状況一覧（フィルタ）画面が登録されている場合
        // if (MonitoringScreenManager.getInstance().isValid(PowerfailGenSttnListFilterCL.FUNCTION_ID)) {
        //
        //     // フィルタボタンを非活性化
        //     getButtonFilter().setEnabled(false);
        // } else {
        //
        //     // フィルタボタンを活性化
        //     getButtonFilter().setEnabled(true);
        // }
        // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] 並べ替え条件入力画面から遷移パラメータ情報を受けます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSortCondInputCP 並べ替え条件入力画面から受け取った遷移パラメータ情報
     */
    public void sortCondInputCallBack(SortCondInputCP newSortCondInputCP) {
        // IV-V1-2-1 削除開始
        // // 前回の遷移パラメータ情報と同じ場合
        // if (!newSortCondInputCP.hasChanged()) {
        //
        //     return;
        // }
        //
        // // 並べ替え条件入力画面から受け取った遷移パラメータ情報を設定
        // this.sortCondInputCP = newSortCondInputCP;
        //
        // priorityCode[0] = LIST_ITEM_VALUE[newSortCondInputCP.getFirstSelectedIndex()][1];
        // priorityCode[1] = LIST_ITEM_VALUE[newSortCondInputCP.getSecondSelectedIndex()][1];
        // priorityCode[2] = LIST_ITEM_VALUE[newSortCondInputCP.getThirdSelectedIndex()][1];
        // priorityCode[3] = LIST_ITEM_VALUE[0][1];
        //
        // priorityOrder[0] = sortCondInputCP.isFirstOrderAscending();
        // priorityOrder[1] = sortCondInputCP.isSecondOrderAscending();
        // priorityOrder[2] = sortCondInputCP.isThirdOrderAscending();
        // priorityOrder[3] = true;
        //
        // // 画面終了フラグを未終了に設定
        // setFrameEndFlag(false);
        //
        // // 停電発生状況一覧テーブルの更新を非同期で行う為のスレッドを生成
        // PowerfailGenSttnListTableUpdThread thread = new PowerfailGenSttnListTableUpdThread(this,
        //                                                                          priorityCode,
        //                                                                          priorityOrder,
        //                                                                          false);
        // // 停電発生状況一覧テーブルの更新を非同期で行う為のスレッドを開始
        // thread.start();
        // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] 並べ替え条件入力画面へ譲渡する遷移パラメータ情報を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 並べ替え条件入力画面へ譲渡する遷移パラメータ情報
     */
    public SortCondInputCP getSortCondInputCP() {
        // IV-V1-2-1 削除開始
        // // 遷移パラメータ情報がない場合
        // if (sortCondInputCP == null) {
        //
        //     // 遷移パラメータ情報を生成
        //     sortCondInputCP = new SortCondInputCP();
        // }
        // IV-V1-2-1 削除終了
        // IV-V1-2-1 変更行
        // return sortCondInputCP;
        return null;
    }

    /**
     * <p>[概 要] 画面を終了するかどうかを返します。</p>
     * <p>[詳 細] ダイアログのボタン押下結果を受けた際に使用します。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 画面を終了するなら true、そうでなければ false
     */
    private boolean isFrameClosed() {
        // IV-V1-2-1 変更行
        // return frameEndFlag;
        return false;
    }

    /**
     * <p>[概 要] 画面終了フラグを設定します。</p>
     * <p>[詳 細] OK ボタンのダイアログを生成する際に設定します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newFrameEndFlag 画面終了フラグ
     */
    void setFrameEndFlag(boolean newFrameEndFlag) {
        // IV-V1-2-1 削除行
        // this.frameEndFlag = newFrameEndFlag;
    }

    /**
     * <p>[概 要] 初期ロード情報表示イベントが発生した場合に呼ばれます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void evtInitializeLoadDisp() {
        // IV-V1-2-1 削除開始
        // // 画面終了フラグを終了に設定
        // setFrameEndFlag(true);
        //
        // // 停電発生状況一覧テーブルの更新を非同期で行う為のスレッドを生成
        // PowerfailGenSttnListTableUpdThread thread = new PowerfailGenSttnListTableUpdThread(this,
        //                                                                          priorityCode,
        //                                                                          priorityOrder,
        //                                                                          true);
        // thread.start();
        // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] 非同期警報受信イベントが発生した場合に呼ばれます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param readHelper 警報キャッシュを参照する際に使用するヘルパーオブジェクト
     * @throws AlarmCacheException 警報キャッシュの I/O に失敗した場合
     */
    private void evtHidokiAlarm(Object readHelper) throws AlarmCacheException {
        // IV-V1-2-1 削除開始
        // if (MHH.isDebug()) {
        //     MHH.debug("非同期警報受信イベント処理開始");
        // }
        // // 停電発生状況一覧機能で使用する警報情報リスト
        // List alarmInfoList = null;
        // // 表示されているテーブルを取得
        // BaseTable visibleTable = getVisibleTable();
        // // 停電発生状況一覧機能で使用する警報キャッシュの参照処理のオブジェクトを生成
        // PowerfailGenSttnListCacheReader reader = new PowerfailGenSttnListCacheReader();
        // // 警報キャッシュマネージャを取得
        // AlarmCacheManager manager = AlarmCacheManager.getInstance();
        // // 警報キャッシュの参照処理を実行
        // alarmInfoList = (List) manager.readCache(reader, readHelper);
        // // 表示されているテーブルより行グループリストを取得
        // List rowGroupList = visibleTable.getSnapShotGroupRowList();
        // // 停電発生状況一覧機能で使用する警報情報
        // PowerfailGenSttnListAlarmInfo alarmInfo;
        //
        // // 並べ替え条件が変更されていない場合
        // if (priorityCode[0] == LIST_ITEM_VALUE[0][1]
        //     && priorityCode[1] == LIST_ITEM_VALUE[0][1]
        //     && priorityCode[2] == LIST_ITEM_VALUE[0][1]) {
        //
        //     int alarmInfoListCount = alarmInfoList.size();
        //     for (int i = 0; i < alarmInfoListCount; i++) {
        //
        //         // 警報情報リストより警報情報を取得
        //         alarmInfo = (PowerfailGenSttnListAlarmInfo) alarmInfoList.get(i);
        //
        //         // 発生・復旧識別が「発生」及び発生中画面表示フラグが「表示」の場合
        //         if (alarmInfo.getGenRestDisting() == GenRestDistingConstants.GENERATING
        //             && alarmInfo.getUdgenScrDispFlg() == UdgenScrDispFlgConstants.DISP_YES) {
        //
        //             // 警報ID一致フラグ
        //             boolean genIdChkFlg = false;
        //
        //             int rowGroupListCount = rowGroupList.size();
        //             for (int j = 0; j < rowGroupListCount; j++) {
        //
        //                 // 行グループリストより行グループを取得
        //                 PowerfailGenSttnListRowGroup rowGroup = (PowerfailGenSttnListRowGroup) rowGroupList.get(j);
        //
        //                 // 発生警報IDが一致した場合
        //                 if (alarmInfo.getGenId() == rowGroup.getAlarmInfo().getGenId()) {
        //
        //                     genIdChkFlg = true;
        //                     break;
        //                 }
        //             }
        //
        //             // 警報ID一致フラグが一致しなかった場合
        //             if (!genIdChkFlg) {
        //
        //                 // 警報情報より行グループを生成
        //                 PowerfailGenSttnListRowGroup rowGroup = new PowerfailGenSttnListRowGroup(this, alarmInfo);
        //                 // 追加する行グループの位置を取得
        //                 int rowIndex = GenSttnListSystemDefaultSorter.getIndex(rowGroupList, alarmInfo) + 1;
        //                 // 行グループリストの指定位置に行グループを追加
        //                 rowGroupList.add(rowIndex, rowGroup);
        //                 // 行グループリストの指定位置に行を追加した場合の表示・非表示を設定
        //                 PowerfailGenSttnListCellOnOff.setInsertRowGroupCellOnOff(rowGroupList, rowIndex);
        //                 // 表示されているテーブルの指定位置に行グループを挿入
        //                 visibleTable.insertTableRowGroup(rowGroup, rowIndex);
        //             }
        //         // 発生・復旧識別が「発生・復旧」の場合
        //         } else if (alarmInfo.getGenRestDisting() == GenRestDistingConstants.GEN_AND_REST) {
        //
        //             int rowGroupListCount = rowGroupList.size();
        //             for (int j = 0; j < rowGroupListCount; j++) {
        //
        //                 // 行グループリストより行グループを取得
        //                 PowerfailGenSttnListRowGroup rowGroup = (PowerfailGenSttnListRowGroup) rowGroupList.get(j);
        //
        //                 // 発生警報IDが一致した場合
        //                 if (alarmInfo.getGenId() == rowGroup.getAlarmInfo().getGenId()) {
        //
        //                     // 行グループリストより行グループを削除
        //                     IBaseTableRowGroup removeTarget = (IBaseTableRowGroup) rowGroupList.remove(j);
        //                     // 行グループリストの指定位置の行を削除した場合の表示・非表示を設定
        //                     PowerfailGenSttnListCellOnOff.setDeleteRowGroupCellOnOff(rowGroupList, j);
        //                     // 表示されているテーブルより行グループを削除
        //                     visibleTable.removeTableRowGroup(removeTarget);
        //                     // 以降の処理は不要
        //                     break;
        //                 }
        //             }
        //         }
        //     }
        // // 並べ替え条件が変更されている場合
        // } else {
        //
        //     // ソート用比較オブジェクトを設定
        //     visibleTable.setComparator(new GenSttnListComparator(priorityCode, priorityOrder));
        //
        //     int alarmInfoListCount = alarmInfoList.size();
        //     for (int i = 0; i < alarmInfoListCount; i++) {
        //
        //         // 警報情報リストより警報情報を取得
        //         alarmInfo = (PowerfailGenSttnListAlarmInfo) alarmInfoList.get(i);
        //
        //         // 発生・復旧識別が「発生」及び発生中画面表示フラグが「表示」の場合
        //         if (alarmInfo.getGenRestDisting() == GenRestDistingConstants.GENERATING
        //             && alarmInfo.getUdgenScrDispFlg() == UdgenScrDispFlgConstants.DISP_YES) {
        //
        //             // 警報ID一致フラグ
        //             boolean genIdChkFlg = false;
        //
        //             int rowGroupListCount = rowGroupList.size();
        //             for (int j = 0; j < rowGroupListCount; j++) {
        //
        //                 // 行グループリストより行グループを取得
        //                 PowerfailGenSttnListRowGroup rowGroup = (PowerfailGenSttnListRowGroup) rowGroupList.get(j);
        //
        //                 // 発生警報IDが一致する場合
        //                 if (alarmInfo.getGenId() == rowGroup.getAlarmInfo().getGenId()) {
        //
        //                     genIdChkFlg = true;
        //                     break;
        //                 }
        //             }
        //
        //             // 警報ID一致フラグが一致しなかった場合
        //             if (!genIdChkFlg) {
        //
        //                 // 警報情報より行グループを生成
        //                 PowerfailGenSttnListRowGroup rowGroup = new PowerfailGenSttnListRowGroup(this, alarmInfo);
        //                 // 追加する行グループの位置を取得
        //                 int rowIndex = visibleTable.getComparedTableRowIndex(rowGroup);
        //                 // 行グループリストの指定位置に行グループを追加
        //                 rowGroupList.add(rowIndex, rowGroup);
        //                 // 行グループリストの指定位置に行を追加した場合の表示・非表示を設定
        //                 PowerfailGenSttnListCellOnOff.setInsertRowGroupCellOnOff(rowGroupList, rowIndex);
        //                 // 表示されているテーブルの指定位置に行グループを挿入
        //                 visibleTable.insertTableRowGroup(rowGroup, rowIndex);
        //             }
        //         // 発生・復旧識別が「発生・復旧」の場合
        //         } else if (alarmInfo.getGenRestDisting() == GenRestDistingConstants.GEN_AND_REST) {
        //
        //             for (int j = 0; j < rowGroupList.size(); j++) {
        //
        //                 // 行グループリストより行グループを取得
        //                 PowerfailGenSttnListRowGroup rowGroup = (PowerfailGenSttnListRowGroup) rowGroupList.get(j);
        //
        //                 // 発生警報IDが一致した場合
        //                 if (alarmInfo.getGenId() == rowGroup.getAlarmInfo().getGenId()) {
        //
        //                     // 行グループリストより行グループを削除
        //                     IBaseTableRowGroup removeTarget = (IBaseTableRowGroup) rowGroupList.remove(j);
        //                     // 行グループリストの指定位置の行を削除した場合の表示・非表示を設定
        //                     PowerfailGenSttnListCellOnOff.setDeleteRowGroupCellOnOff(rowGroupList, j);
        //                     // 表示されているテーブルより行グループを削除
        //                     visibleTable.removeTableRowGroup(removeTarget);
        //                     // 以降の処理は不要
        //                     break;
        //                 }
        //             }
        //         }
        //     }
        // }
        //
        // // 警報確認無しのステータスで電文受信した場合、警報キャッシュ側の情報は削除される
        // // 同様に、画面上の警報も削除を行う
        // // 警報ＩＤ重複チェックを行うためのHashSetを取得
        // HashSet genIdCheckSet = this.getGenIdCheckSet((List) manager.readCache(reader, null));
        // for (int i = rowGroupList.size() - 1; i >= 0; i--) {
        //
        //     // 行グループ削除判定フラグがtrueの場合
        //     if (this.judgeDeleteRowGroup(genIdCheckSet,
        //             (PowerfailGenSttnListRowGroup) rowGroupList.get(i), readHelper)) {
        //
        //         // 行グループリストより行グループを削除
        //         IBaseTableRowGroup removeTarget = (IBaseTableRowGroup) rowGroupList.remove(i);
        //         // 行グループリストの指定位置の行を削除した場合の表示・非表示を設定
        //         PowerfailGenSttnListCellOnOff.setDeleteRowGroupCellOnOff(rowGroupList, i);
        //         // 表示されているテーブルより行グループを削除
        //         visibleTable.removeTableRowGroup(removeTarget);
        //     }
        // }
        //
        // // 表示されているテーブルより行グループリストを取得
        // rowGroupList = visibleTable.getSnapShotGroupRowList();
        // // 同じビルの警報情報をすべて更新
        // setTableBillInfo(rowGroupList, readHelper);
        // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] 状態変化受信イベントが発生した場合に呼ばれます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param readHelper 警報キャッシュを参照する際に使用するヘルパーオブジェクト
     * @throws AlarmCacheException 警報キャッシュの I/O に失敗した場合
     */
    private void evtChangeState(Object readHelper) throws AlarmCacheException {
        // IV-V1-2-1 削除開始
        // if (MHH.isDebug()) {
        //     MHH.debug("状態変化受信イベント処理開始");
        // }
        // // 停電発生状況一覧機能で使用する警報情報リスト
        // List alarmInfoList = null;
        // // 表示されているテーブルを取得
        // BaseTable visibleTable = getVisibleTable();
        // // 停電発生状況一覧機能で使用する警報キャッシュの参照処理のオブジェクトを生成
        // PowerfailGenSttnListCacheReader reader = new PowerfailGenSttnListCacheReader();
        // // 警報キャッシュマネージャを取得
        // AlarmCacheManager manager = AlarmCacheManager.getInstance();
        // // 状態変化受信警報キャッシュの参照処理を実行
        // alarmInfoList = (List) manager.readCache(reader, readHelper);
        // // 表示されているテーブルより行グループリストを取得
        // List rowGroupList = visibleTable.getSnapShotGroupRowList();
        // // 停電発生状況一覧機能で使用する警報情報
        // PowerfailGenSttnListAlarmInfo alarmInfo;
        //
        // // ソート用比較オブジェクトを設定
        // visibleTable.setComparator(new GenSttnListComparator(priorityCode, priorityOrder));
        //
        // int alarmInfoListCount = alarmInfoList.size();
        // for (int i = 0; i < alarmInfoListCount; i++) {
        //
        //     // 警報情報リストより警報情報を取得
        //     alarmInfo = (PowerfailGenSttnListAlarmInfo) alarmInfoList.get(i);
        //
        //     int rowGroupListCount = rowGroupList.size();
        //     int j = 0;
        //    do {
        //
        //        if (j ==  rowGroupListCount) {
        //
        //             // 発生・復旧識別が「発生」及び発生中画面表示フラグが「表示」の場合
        //             if (alarmInfo.getGenRestDisting() == GenRestDistingConstants.GENERATING
        //                 && alarmInfo.getUdgenScrDispFlg() == UdgenScrDispFlgConstants.DISP_YES) {
        //
        //                 // 警報情報より行グループを生成
        //                 PowerfailGenSttnListRowGroup rowGroup = new PowerfailGenSttnListRowGroup(this, alarmInfo);
        //
        //                 // 並べ替え条件が変更されていない場合
        //                 if (priorityCode[0] == PowerfailGenSttnListCL.LIST_ITEM_VALUE[0][1]
        //                     && priorityCode[1] == PowerfailGenSttnListCL.LIST_ITEM_VALUE[0][1]
        //                     && priorityCode[2] == PowerfailGenSttnListCL.LIST_ITEM_VALUE[0][1]
        //                     && priorityCode[3] == PowerfailGenSttnListCL.LIST_ITEM_VALUE[0][1]) {
        //
        //                     // 追加する行グループの位置を取得
        //                     int rowIndex = GenSttnListSystemDefaultSorter.getIndex(rowGroupList, alarmInfo) + 1;
        //                     // 行グループリストの指定位置に行グループを追加
        //                     rowGroupList.add(rowIndex, rowGroup);
        //                     // 行グループリストの指定位置に行を追加した場合の表示・非表示を設定
        //                     PowerfailGenSttnListCellOnOff.setInsertRowGroupCellOnOff(rowGroupList, rowIndex);
        //                     // 表示されているテーブルの指定位置に行グループを挿入
        //                     visibleTable.insertTableRowGroup(rowGroup, rowIndex);
        //                 } else {
        //
        //                     // 追加する行グループの位置を取得
        //                     int rowIndex = visibleTable.getComparedTableRowIndex(rowGroup);
        //                     // 行グループリストの指定位置に行グループを追加
        //                     rowGroupList.add(rowIndex, rowGroup);
        //                     // 行グループリストの指定位置に行を追加した場合の表示・非表示を設定
        //                     PowerfailGenSttnListCellOnOff.setInsertRowGroupCellOnOff(rowGroupList, rowIndex);
        //                     // 表示されているテーブルの指定位置に行グループを挿入
        //                     visibleTable.insertTableRowGroup(rowGroup, rowIndex);
        //                 }
        //             }
        //
        //             break;
        //         }
        //
        //         // 行グループリストより行グループを取得
        //         PowerfailGenSttnListRowGroup rowGroup = (PowerfailGenSttnListRowGroup) rowGroupList.get(j);
        //
        //         // 発生警報IDが一致した場合
        //         if (alarmInfo.getGenId() == rowGroup.getAlarmInfo().getGenId()) {
        //
        //             // 発生・復旧識別が「発生」及び発生中画面表示フラグが「表示」の場合
        //             if (alarmInfo.getGenRestDisting() == GenRestDistingConstants.GENERATING
        //                 && alarmInfo.getUdgenScrDispFlg() == UdgenScrDispFlgConstants.DISP_YES) {
        //
        //                 // 行グループより1行目の行を取得
        //                 FirstTableRow firstRow =
        //                     (FirstTableRow) rowGroup.getTableRow(GenSttnRowGroupConstants.FIRST_TABLE_ROW);
        //                 // 診断を設定
        //                 firstRow.setCheck(alarmInfo.getTableGenShindanG());
        //                 // マスク設定(警報)を設定
        //                 firstRow.setMaskAlarm(alarmInfo.getTableNewestKeihoMskcFlg());
        //                 // マスク設定(停電)未設定
        //                 // マスク設定(多発)を設定
        //                 firstRow.setMaskMany(alarmInfo.getTableNewestManyMaskFlg());
        //                 // マスク設定(遠試)を設定
        //                 firstRow.setMaskRemote(alarmInfo.getTableNewestEnsikenFlg());
        //
        //                 // 行グループ内の警報情報の最新診断グループ識別(発生)を設定
        //                 rowGroup.getAlarmInfo().setGenShindanG(alarmInfo.getGenShindanG());
        //                 // 行グループ内の警報情報の最新警報マスク中フラグを設定
        //                 rowGroup.getAlarmInfo().setNewestKeihoMskcFlg(alarmInfo.getNewestKeihoMskcFlg());
        //                 // 行グループ内の警報情報の最新停電マスク中フラグを設定
        //                 rowGroup.getAlarmInfo().setNewestTidenmskcFlg(alarmInfo.getNewestTidenmskcFlg());
        //                 // 行グループ内の警報情報の最新多発警報マスク中フラグを設定
        //                 rowGroup.getAlarmInfo().setNewestManyMaskFlg(alarmInfo.getNewestManyMaskFlg());
        //                 // 行グループ内の警報情報の最新遠隔試験中フラグを設定
        //                 rowGroup.getAlarmInfo().setNewestEnsikenFlg(alarmInfo.getNewestEnsikenFlg());
        //
        //                 // CWK2-0187SI4 追加開始
        //                 // 行グループ内の警報情報の最新RE試験中フラグを設定
        //                 rowGroup.getAlarmInfo().setNewestResikenFlg(alarmInfo.getNewestResikenFlg());
        //                 // 行グループ内の警報情報の最新M系異常中フラグを設定
        //                 rowGroup.getAlarmInfo().setNewestMTroublecFlg(alarmInfo.getNewestMTroublecFlg());
        //                 // CWK2-0187SI4 追加終了
        //                 // CWK2-0230PT2 追加開始
        //                 // 最新装置試験中フラグ
        //                 rowGroup.getAlarmInfo().setNewestSikenFlg(alarmInfo.getNewestSikenFlg());
        //                 // 最新新設中試験モードフラグ
        //                 rowGroup.getAlarmInfo().setNewestSinsetuFlg(alarmInfo.getNewestSinsetuFlg());
        //                 // CWK2-0230PT2 追加終了
        //
        //                 // 行グループリストの指定位置の行グループを更新
        //                 rowGroupList.set(j, rowGroup);
        //
        //                 // CWK2-0187SI4 追加開始
        //                 // 行グループリストの指定位置に行を追加した場合の表示・非表示を設定
        //                 PowerfailGenSttnListCellOnOff.setInsertRowGroupCellOnOff(rowGroupList, j);
        //                 // CWK2-0187SI4 追加終了
        //             } else if (alarmInfo.getGenRestDisting() == GenRestDistingConstants.GEN_AND_REST) {
        //
        //                 // 行グループリストより行グループを削除
        //                 IBaseTableRowGroup removeTarget = (IBaseTableRowGroup) rowGroupList.remove(j);
        //                 // 行グループリストの指定位置の行を削除した場合の表示・非表示を設定
        //                 PowerfailGenSttnListCellOnOff.setDeleteRowGroupCellOnOff(rowGroupList, j);
        //                 // テーブルより行グループを削除
        //                 visibleTable.removeTableRowGroup(removeTarget);
        //             }
        //
        //             break;
        //         }
        //
        //         j++;
        //     } while (j < rowGroupListCount + 1);
        // }
        //
        // // 警報確認無しのステータスで電文受信した場合、警報キャッシュ側の情報は削除される
        // // 同様に、画面上の警報も削除を行う
        // // 警報ＩＤ重複チェックを行うためのHashSetを取得
        // HashSet genIdCheckSet = this.getGenIdCheckSet((List) manager.readCache(reader, null));
        // for (int i = rowGroupList.size() - 1; i >= 0; i--) {
        //
        //     // 行グループ削除判定フラグがtrueの場合
        //     if (this.judgeDeleteRowGroup(genIdCheckSet,
        //             (PowerfailGenSttnListRowGroup) rowGroupList.get(i), readHelper)) {
        //
        //         // 行グループリストより行グループを削除
        //         IBaseTableRowGroup removeTarget = (IBaseTableRowGroup) rowGroupList.remove(i);
        //         // 行グループリストの指定位置の行を削除した場合の表示・非表示を設定
        //         PowerfailGenSttnListCellOnOff.setDeleteRowGroupCellOnOff(rowGroupList, i);
        //         // 表示されているテーブルより行グループを削除
        //         visibleTable.removeTableRowGroup(removeTarget);
        //     }
        // }
        //
        // // 表示されているテーブルより行グループリストを取得
        // rowGroupList = visibleTable.getSnapShotGroupRowList();
        // // 同じビルの警報情報をすべて更新
        // setTableBillInfo(rowGroupList, readHelper);
        // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] 多発マスク設定イベントが発生した場合に呼ばれます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param readHelper 警報キャッシュを参照する際に使用するヘルパーオブジェクト
     * @throws AlarmCacheException 警報キャッシュの I/O に失敗した場合
     */
    private void evtMaskOn(Object readHelper) throws AlarmCacheException {
        // IV-V1-2-1 削除開始
        // if (MHH.isDebug()) {
        //     MHH.debug("多発マスク設定イベント処理開始");
        // }
        // // 停電発生状況一覧機能で使用する警報情報リスト
        // List alarmInfoList = null;
        // // 表示されているテーブルを取得
        // BaseTable visibleTable = getVisibleTable();
        // // 停電発生状況一覧機能で使用する警報キャッシュの参照処理のオブジェクトを生成
        // PowerfailGenSttnListCacheReader reader = new PowerfailGenSttnListCacheReader();
        // // 警報キャッシュマネージャを取得
        // AlarmCacheManager manager = AlarmCacheManager.getInstance();
        // // 警報キャッシュの参照処理を実行
        // alarmInfoList = (List) manager.readCache(reader, readHelper);
        // // 表示されているテーブルより行グループリストを取得
        // List rowGroupList = visibleTable.getSnapShotGroupRowList();
        // // 停電発生状況一覧機能で使用する警報情報
        // PowerfailGenSttnListAlarmInfo alarmInfo;
        //
        // // 並べ替え条件が変更されていない場合
        // if (priorityCode[0] == LIST_ITEM_VALUE[0][1]
        //     && priorityCode[1] == LIST_ITEM_VALUE[0][1]
        //     && priorityCode[2] == LIST_ITEM_VALUE[0][1]) {
        //
        //     int alarmInfoListCount = alarmInfoList.size();
        //     for (int i = 0; i < alarmInfoListCount; i++) {
        //
        //         // 警報情報リストより警報情報を取得
        //         alarmInfo = (PowerfailGenSttnListAlarmInfo) alarmInfoList.get(i);
        //
        //         // 発生中画面表示フラグが「表示」の場合
        //         if (alarmInfo.getUdgenScrDispFlg() == UdgenScrDispFlgConstants.DISP_YES) {
        //
        //             // 警報ID一致フラグ
        //             boolean isFinder = false;
        //
        //             int rowGroupListCount = rowGroupList.size();
        //             for (int j = 0; j < rowGroupListCount; j++) {
        //
        //                 // 行グループリストより行グループを取得
        //                 PowerfailGenSttnListRowGroup rowGroup = (PowerfailGenSttnListRowGroup) rowGroupList.get(j);
        //
        //                 // 発生警報IDが一致した場合
        //                 if (alarmInfo.getGenId() == rowGroup.getAlarmInfo().getGenId()) {
        //
        //                     // 警報情報に多発警報マスクフラグを設定
        //                     rowGroup.getAlarmInfo().setNewestManyMaskFlg(alarmInfo.getNewestManyMaskFlg());
        //                     // 行グループリストの指定位置の行グループを更新
        //                     // CWK2-0091 MA 修正開始
        //                     //rowGroupList.set(i, rowGroup);
        //                     rowGroupList.set(j, rowGroup);
        //                     // CWK2-0091 MA 修正終了
        //                     // 行グループより1行目の行を取得
        //                     FirstTableRow firstRow =
        //                         (FirstTableRow) rowGroup.getTableRow(GenSttnRowGroupConstants.FIRST_TABLE_ROW);
        //                     // マスク設定(多発)を設定
        //                     firstRow.setMaskMany(rowGroup.getAlarmInfo().getTableNewestManyMaskFlg());
        //                     // CWK2-0091 MA 追加開始
        //                     // 行グループより３行目の行を取得
        //                     ThirdTableRow thirdRow =
        //                         (ThirdTableRow) rowGroup.getTableRow(GenSttnRowGroupConstants.THIRD_TABLE_ROW);
        //                     // ＲＥ状態を消去する
        //                     thirdRow.setReStateErase();
        //                     // 行グループより４行目の行を取得
        //                     FourthTableRow fourthRow =
        //                         (FourthTableRow) rowGroup.getTableRow(GenSttnRowGroupConstants.FORTH_TABLE_ROW);
        //                     // 設備状態を消去する
        //                     fourthRow.setEquipStateErase();
        //                     // 行グループリストの指定位置に行を追加した場合の表示・非表示を設定
        //                     PowerfailGenSttnListCellOnOff.setInsertRowGroupCellOnOff(rowGroupList, j);
        //                     // CWK2-0091 MA 追加終了
        //                     isFinder = true;
        //                     break;
        //                 }
        //             }
        //
        //             // 警報ID一致フラグが一致しなかった場合
        //             if (!isFinder) {
        //
        //                 // 警報情報より行グループを生成
        //                 PowerfailGenSttnListRowGroup rowGroup = new PowerfailGenSttnListRowGroup(this, alarmInfo);
        //                 // 追加する行グループの位置を取得
        //                 int rowIndex = GenSttnListSystemDefaultSorter.getIndex(rowGroupList, alarmInfo) + 1;
        //                 // 行グループリストの指定位置に行グループを追加
        //                 rowGroupList.add(rowIndex, rowGroup);
        //                 // 行グループリストの指定位置に行を追加した場合の表示・非表示を設定
        //                 PowerfailGenSttnListCellOnOff.setInsertRowGroupCellOnOff(rowGroupList, rowIndex);
        //                 // 表示されているテーブルの指定位置に行グループを挿入
        //                 visibleTable.insertTableRowGroup(rowGroup, rowIndex);
        //             }
        //         }
        //     }
        //
        // // 並べ替え条件が変更されている場合
        // } else {
        //
        //     // ソート用比較オブジェクトを設定
        //     visibleTable.setComparator(new GenSttnListComparator(priorityCode, priorityOrder));
        //
        //     int alarmInfoListCount = alarmInfoList.size();
        //     for (int i = 0; i < alarmInfoListCount; i++) {
        //
        //         // 警報情報リストより警報情報を取得
        //         alarmInfo = (PowerfailGenSttnListAlarmInfo) alarmInfoList.get(i);
        //
        //         // 発生中画面表示フラグが「表示」の場合
        //         if (alarmInfo.getUdgenScrDispFlg() == UdgenScrDispFlgConstants.DISP_YES) {
        //
        //             // 警報ID一致フラグ
        //             boolean isFinder = false;
        //
        //             int rowGroupListCount = rowGroupList.size();
        //             for (int j = 0; j < rowGroupListCount; j++) {
        //
        //                 // 行グループリストより行グループを取得
        //                 PowerfailGenSttnListRowGroup rowGroup = (PowerfailGenSttnListRowGroup) rowGroupList.get(j);
        //
        //                 // 発生警報IDが一致する場合
        //                 if (alarmInfo.getGenId() == rowGroup.getAlarmInfo().getGenId()) {
        //
        //                     // 行グループリストの指定位置の行グループを更新
        //                     // 警報情報に多発警報マスクフラグを設定
        //                     rowGroup.getAlarmInfo().setNewestManyMaskFlg(alarmInfo.getNewestManyMaskFlg());
        //                     // 行グループリストの指定位置の行グループを更新
        //                     // CWK2-0091 MA 修正開始
        //                     //rowGroupList.set(i, rowGroup);
        //                     rowGroupList.set(j, rowGroup);
        //                     // CWK2-0091 MA 修正終了
        //                     // 行グループより1行目の行を取得
        //                     FirstTableRow firstRow =
        //                         (FirstTableRow) rowGroup.getTableRow(GenSttnRowGroupConstants.FIRST_TABLE_ROW);
        //                     // マスク設定(多発)を設定
        //                     firstRow.setMaskMany(rowGroup.getAlarmInfo().getTableNewestManyMaskFlg());
        //                     // CWK2-0091 MA 追加開始
        //                     // 行グループより３行目の行を取得
        //                     ThirdTableRow thirdRow =
        //                         (ThirdTableRow) rowGroup.getTableRow(GenSttnRowGroupConstants.THIRD_TABLE_ROW);
        //                     // ＲＥ状態を消去する
        //                     thirdRow.setReStateErase();
        //                     // 行グループより４行目の行を取得
        //                     FourthTableRow fourthRow =
        //                         (FourthTableRow) rowGroup.getTableRow(GenSttnRowGroupConstants.FORTH_TABLE_ROW);
        //                     // 設備状態を消去する
        //                     fourthRow.setEquipStateErase();
        //                     // 行グループリストの指定位置に行を追加した場合の表示・非表示を設定
        //                     PowerfailGenSttnListCellOnOff.setInsertRowGroupCellOnOff(rowGroupList, j);
        //                     // CWK2-0091 MA 追加終了
        //                     isFinder = true;
        //                     break;
        //                 }
        //             }
        //
        //             // 警報ID一致フラグが一致しなかった場合
        //             if (!isFinder) {
        //
        //                 // 警報情報より行グループを生成
        //                 PowerfailGenSttnListRowGroup rowGroup = new PowerfailGenSttnListRowGroup(this, alarmInfo);
        //                 // 追加する行グループの位置を取得
        //                 int rowIndex = visibleTable.getComparedTableRowIndex(rowGroup);
        //                 // 行グループリストの指定位置に行グループを追加
        //                 rowGroupList.add(rowIndex, rowGroup);
        //                 // 行グループリストの指定位置に行を追加した場合の表示・非表示を設定
        //                 PowerfailGenSttnListCellOnOff.setInsertRowGroupCellOnOff(rowGroupList, rowIndex);
        //                 // 表示されているテーブルの指定位置に行グループを挿入
        //                 visibleTable.insertTableRowGroup(rowGroup, rowIndex);
        //             }
        //         }
        //     }
        // }
        // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] 多発マスク解除イベントが発生した場合に呼ばれます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param readHelper 警報キャッシュを参照する際に使用するヘルパーオブジェクト
     * @throws AlarmCacheException 警報キャッシュの I/O に失敗した場合
     */
    private void evtMaskOff(Object readHelper) throws AlarmCacheException {
        // IV-V1-2-1 削除開始
        // if (MHH.isDebug()) {
        //     MHH.debug("多発マスク解除イベント処理開始");
        // }
        // // 停電発生状況一覧機能で使用する警報情報リスト
        // List alarmInfoList = null;
        // // 表示されているテーブルを取得
        // final BaseTable visibleTable = getVisibleTable();
        // // 停電発生状況一覧機能多発マスク解除イベントで使用する警報キャッシュの参照処理のオブジェクトを生成
        // ManyAlrmMskUnLockCacheReader reader = new ManyAlrmMskUnLockCacheReader();
        // // 警報キャッシュマネージャを取得
        // AlarmCacheManager manager = AlarmCacheManager.getInstance();
        // // 警報キャッシュの参照処理を実行
        // alarmInfoList = (List) manager.readCache(reader, readHelper);
        // // 多発マスク解除通知イベントのパラメータ情報を取得
        // ManyAlrmMskUnLockEventParameters parameters = (ManyAlrmMskUnLockEventParameters) readHelper;
        // // 表示されているテーブルより行グループリストを取得
        // List rowGroupList = visibleTable.getSnapShotGroupRowList();
        // // 画面上に多発マスク解除の警報情報が存在するかを判定するフラグ
        // boolean isFinder = false;
        //
        // // 多発マスク解除イベントのパラメータ情報より発生警報IDを取得
        // long genId = parameters.getGenIdList()[0];
        //
        // int rowGroupListCount = rowGroupList.size();
        // for (int i = 0; i < rowGroupListCount; i++) {
        //
        //     // 行グループリストより行グループを取得
        //     PowerfailGenSttnListRowGroup rowGroup = (PowerfailGenSttnListRowGroup) rowGroupList.get(i);
        //
        //     // 発生警報IDが一致した場合
        //     if (genId == rowGroup.getAlarmInfo().getGenId()) {
        //
        //         // キャッシュから取得した項目が0件の場合
        //         if (alarmInfoList.isEmpty()) {
        //
        //             // 行グループリストより行グループを削除
        //             rowGroupList.remove(i);
        //
        //             // 行グループリストの指定位置の行を削除した場合の表示・非表示を設定
        //             PowerfailGenSttnListCellOnOff.setDeleteRowGroupCellOnOff(rowGroupList, i);
        //
        //             // 表示されているテーブルより行グループを削除
        //             visibleTable.removeTableRowGroup(i);
        //         } else {
        //
        //             // 警報情報リストより停電発生状況一覧機能で使用する警報情報を取得
        //             PowerfailGenSttnListAlarmInfo alarmInfo = (PowerfailGenSttnListAlarmInfo) alarmInfoList.get(0);
        //
        //             // 警報情報より行グループを作成
        //             final PowerfailGenSttnListRowGroup newRowGroup = new PowerfailGenSttnListRowGroup(this, alarmInfo);
        //
        //             // 行グループリストの指定位置の行グループを更新
        //             rowGroupList.set(i, newRowGroup);
        //
        //             // 行グループリストの指定位置に行を追加した場合の表示・非表示を設定
        //             PowerfailGenSttnListCellOnOff.setInsertRowGroupCellOnOff(rowGroupList, i);
        //
        //             final int index = i;
        //
        //             try {
        //
        //                 // AWTイベントディスパッチスレッドで非同期的に実行
        //                 SwingUtilities.invokeAndWait(new Runnable() {
        //                     public void run() {
        //                         // 表示されているテーブルより行グループを削除
        //                         visibleTable.removeTableRowGroup(index);
        //                         // 表示されているテーブルの指定位置に行グループを挿入
        //                         visibleTable.insertTableRowGroup(newRowGroup, index);
        //                     }
        //                 });
        //             } catch (InterruptedException e) {
        //
        //                 // 対応する必要はありません
        //             } catch (InvocationTargetException e) {
        //
        //                 // 対応する必要はありません
        //             }
        //         }
        //         isFinder = true;
        //         break;
        //     }
        // }
        //
        // // 画面上にマスク解除の警報情報が存在しない場合
        // if (!isFinder && !alarmInfoList.isEmpty()) {
        //
        //     // 警報情報リストより停電発生状況一覧機能で使用する警報情報を取得
        //     PowerfailGenSttnListAlarmInfo alarmInfo =
        //         (PowerfailGenSttnListAlarmInfo) alarmInfoList.get(0);
        //
        //     // 警報情報より行グループを作成
        //     PowerfailGenSttnListRowGroup rowGroup =
        //         new PowerfailGenSttnListRowGroup(this, alarmInfo);
        //
        //     // 並べ替え条件が変更されていない場合
        //     if (priorityCode[0] == PowerfailGenSttnListCL.LIST_ITEM_VALUE[0][1]
        //         && priorityCode[1] == PowerfailGenSttnListCL.LIST_ITEM_VALUE[0][1]
        //         && priorityCode[2] == PowerfailGenSttnListCL.LIST_ITEM_VALUE[0][1]
        //         && priorityCode[3] == PowerfailGenSttnListCL.LIST_ITEM_VALUE[0][1]) {
        //
        //         // 追加する行グループの位置を取得
        //         int rowIndex = GenSttnListSystemDefaultSorter.getIndex(rowGroupList, alarmInfo) + 1;
        //         // 行グループリストの指定位置に行グループを追加
        //         rowGroupList.add(rowIndex, rowGroup);
        //         // 行グループリストの指定位置に行を追加した場合の表示・非表示を設定
        //         PowerfailGenSttnListCellOnOff.setInsertRowGroupCellOnOff(rowGroupList, rowIndex);
        //         // 表示されているテーブルの指定位置に行グループを挿入
        //         visibleTable.insertTableRowGroup(rowGroup, rowIndex);
        //
        //     } else {
        //
        //         // 表示されているテーブルにソートを行いながら行グループを追加
        //         visibleTable.compareAdditionTableRowGroup(rowGroup);
        //         // 追加する行グループの位置を取得
        //         int rowIndex = visibleTable.getRowIndex(rowGroup);
        //         // 行グループリストの指定位置に行グループを追加
        //         rowGroupList.add(rowIndex, rowGroup);
        //         // 行グループリストの指定位置に行を追加した場合の表示・非表示を設定
        //         PowerfailGenSttnListCellOnOff.setInsertRowGroupCellOnOff(rowGroupList, rowIndex);
        //     }
        // }
        // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] 特定作業中更新イベントが発生した場合に呼ばれます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param parameters 特定作業中更新イベントのパラメータ情報
     */
    private void evtUpdTokutei(TokuteiFlgEventParameters parameters) {
        // IV-V1-2-1 削除開始
        // if (MHH.isDebug()) {
        //     MHH.debug("特定作業中イベント処理開始");
        // }
        // // 表示されているテーブルを取得
        // BaseTable visibleTable = getVisibleTable();
        // // 表示されているテーブルより行グループリストを取得
        // List rowGroupList = visibleTable.getSnapShotGroupRowList();
        // // 停電発生状況一覧機能で使用する警報情報
        // PowerfailGenSttnListAlarmInfo alarmInfo;
        //
        // int billIdListCount = parameters.getBillIdList().length;
        // for (int i = 0; i < billIdListCount; i++) {
        //
        //     int rowGroupListCount = rowGroupList.size();
        //     for (int j = 0; j < rowGroupListCount; j++) {
        //
        //         // 行グループリストより行グループを取得
        //         PowerfailGenSttnListRowGroup rowGroup = (PowerfailGenSttnListRowGroup) rowGroupList.get(j);
        //         // この行グループに紐付く警報情報を取得
        //         alarmInfo = (PowerfailGenSttnListAlarmInfo) rowGroup.getAlarmInfo();
        //         // ビルIDが一致した場合
        //         if (parameters.getBillIdList()[i].equals(alarmInfo.getBillId())) {
        //
        //             // テーブル行の1行目
        //             FirstTableRow firstRow =
        //                 (FirstTableRow) rowGroup.getTableRow(GenSttnRowGroupConstants.FIRST_TABLE_ROW);
        //
        //             // 1行目の行よりセルスタイルを取得
        //             BaseCellStyle cellStyle = firstRow.getCellStyleAt(PowerfailGenSttnListRowGroup.CELL_BILL);
        //
        //             // 特定作業中フラグが特定作業有りだった場合
        //             if (alarmInfo.getTokuteiOnFlg() == TokuteiFlgConstants.FLAG_ON) {
        //
        //                 // 特定作業中フラグを特定作業無しに設定
        //                 alarmInfo.setTokuteiOnFlg(TokuteiFlgConstants.FLAG_OFF);
        //                 // 垂直位置設定(上)
        //                 cellStyle.setVerticalAlignment(JLabel.TOP);
        //                 // 特定作業用黒色に設定
        //                 cellStyle.setForeground(ScreenColorConstants.CHAR_BASE);
        //                 // セル文字サイズ
        //                 cellStyle.setFont(FontFactory.getDefaultPlainFont());
        //             // 特定作業中フラグが特定作業無しだった場合
        //             } else if (alarmInfo.getTokuteiOnFlg() == TokuteiFlgConstants.FLAG_OFF) {
        //
        //                 //特定作業中フラグを特定作業有りに設定
        //                 alarmInfo.setTokuteiOnFlg(TokuteiFlgConstants.FLAG_ON);
        //                 // 特定作業用赤色に設定
        //                 cellStyle.setForeground(ScreenColorConstants.CHAR_SPE_WORK_SPRE);
        //                 // 垂直位置設定(中央)
        //                 cellStyle.setVerticalAlignment(JLabel.CENTER);
        //                 // セル文字サイズ
        //                 cellStyle.setFont(FontFactory.getDefaultBoldFont());
        //             }
        //         }
        //     }
        // }
        // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] 警報ＩＤ重複チェックを行うためのHashSetを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param alarmInfoList 警報情報リスト
     * @return 警報ＩＤ重複チェック用HashSet
     */
    private HashSet getGenIdCheckSet(List alarmInfoList) {
        // IV-V1-2-1 削除開始
        // // 警報ＩＤ重複チェックを行うための変数
        // HashSet genIdCheckSet = new HashSet();
        //
        // // 警報キャッシュ参照リスト件数分処理繰返し
        // int alarmInfoListCount = alarmInfoList.size();
        // for (int i = 0; i < alarmInfoListCount; i++) {
        //
        //     // 警報情報取得
        //     PowerfailGenSttnListAlarmInfo alarmInfo =
        //         (PowerfailGenSttnListAlarmInfo) alarmInfoList.get(i);
        //     // 警報ＩＤ重複チェック用の変数に設定
        //     genIdCheckSet.add(new Long(alarmInfo.getGenId()));
        // }
        // IV-V1-2-1 削除終了
        // IV-V1-2-1 変更行
        // return genIdCheckSet;
        return null;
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
            PowerfailGenSttnListRowGroup rowGroup,
            Object readHelper) {
        // IV-V1-2-1 削除開始
        // // 監視業務で使用するイベントのパラメータ情報を取得
        // IMonitoringEventParameters eventParameters = (IMonitoringEventParameters) readHelper;
        // // 非同期警報受信通知イベントのパラメータ情報が存在する場合
        // if (eventParameters != null) {
        //
        //     // イベントパラメータのビルＩＤが行グループのビルＩＤと等しい
        //     // かつ、行グループに紐付く発生警報ＩＤが警報キャッシュに存在しない場合
        //     if (eventParameters.getBillId() != null
        //             && eventParameters.getBillId().equals(rowGroup.getAlarmInfo().getBillId())
        //             && !genIdCheckSet.contains(new Long(rowGroup.getAlarmInfo().getGenId()))) {
        //
        //         // 対象の行グループ削除
        //         return true;
        //     }
        // }
        // // 条件に一致しない場合、削除処理を行わない
        // IV-V1-2-1 削除終了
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
        // IV-V1-2-1 削除開始
        // // 最新状態保持・取得クラス生成
        // GenSttnListNewestStatCreator newestStatCreator = new GenSttnListNewestStatCreator(readHelper);
        //
        // // 停電発生状況一覧機能で使用する警報情報
        // PowerfailGenSttnListAlarmInfo alarmInfo;
        // // 停電発生状況一覧機能で使用する行グループ
        // PowerfailGenSttnListRowGroup rowGroup;
        // // 1行目
        // FirstTableRow firstRow;
        //
        // // CWK2-0187SI4 削除開始
        // //// 3行目
        // //ThirdTableRow thirdRow;
        // // CWK2-0187SI4 削除終了
        // // CWK2-0230PT2 削除開始
        // //// 4行目
        // //FourthTableRow fourthRow;
        // // CWK2-0230PT2 削除終了
        //
        // // テーブルの行グループのサイズ
        // int rowGroupListCount = newRowGroupList.size();
        // for (int i = 0; i < rowGroupListCount; i++) {
        //
        //     // 行グループリストより行グループを取得
        //     rowGroup = (PowerfailGenSttnListRowGroup) newRowGroupList.get(i);
        //     // この行グループに紐付く警報情報を取得
        //     alarmInfo = (PowerfailGenSttnListAlarmInfo) rowGroup.getAlarmInfo();
        //
        //     // ビルＩＤに紐付く最新の警報情報取得
        //     GenSttnListNewestAlarmInfo newestBillStatAlarmInfo
        //         = newestStatCreator.getNewestBillStatAlarmInfo(alarmInfo.getBillId());
        //
        //     if (newestBillStatAlarmInfo != null) {
        //         // 警報情報にビル情報更新
        //         // 特定作業中フラグ
        //         alarmInfo.setTokuteiOnFlg(newestBillStatAlarmInfo.getTokuteiOnFlg());
        //         // エンジン有無
        //         alarmInfo.setEngFlag(newestBillStatAlarmInfo.getEngFlag());
        //
        //         // 警報情報にビル情報更新
        //         // 停電(M系)
        //         alarmInfo.setPowerFailM(newestBillStatAlarmInfo.getPowerFailM());
        //         // 停電(B系)
        //         alarmInfo.setPowerFailB(newestBillStatAlarmInfo.getPowerFailB());
        //
        //         // セル状態の更新
        //         if (rowGroup.getCellBillFlag()) {
        //             // ***1行目更新***
        //             firstRow = (FirstTableRow) rowGroup.getTableRow(GenSttnRowGroupConstants.FIRST_TABLE_ROW);
        //
        //             // セルスタイルを取得
        //             BaseCellStyle cellStyle = firstRow.getCellStyleAt(PowerfailGenSttnListRowGroup.CELL_BILL);
        //
        //             // 特定作業中フラグが特定作業有りだった場合
        //             if (alarmInfo.getTokuteiOnFlg() == TokuteiFlgConstants.FLAG_ON) {
        //
        //                 // 垂直位置設定(中央)
        //                 cellStyle.setVerticalAlignment(JLabel.CENTER);
        //                 // 特定作業用赤色に設定
        //                 cellStyle.setForeground(ScreenColorConstants.CHAR_SPE_WORK_SPRE);
        //                 // セル文字サイズ
        //                 cellStyle.setFont(FontFactory.getDefaultBoldFont());
        //             // 特定作業中フラグが特定作業無しだった場合
        //             } else if (alarmInfo.getTokuteiOnFlg() == TokuteiFlgConstants.FLAG_OFF) {
        //
        //                 // 垂直位置設定(上)
        //                 cellStyle.setVerticalAlignment(JLabel.TOP);
        //                 // 特定作業用黒色に設定
        //                 cellStyle.setForeground(ScreenColorConstants.CHAR_BASE);
        //                 // セル文字サイズ
        //                 cellStyle.setFont(FontFactory.getDefaultPlainFont());
        //             }
        //         }
        //     }
        //
        //     // CWK2-0187SI4 削除開始
        //     //// ビルＩＤ・フロアＣＤに紐付く最新の警報情報取得
        //     //GenSttnListNewestAlarmInfo newestBillFloorStatAlarmInfo
        //     //    = newestStatCreator.getNewestBillFloorStatAlarmInfo(alarmInfo.getBillId(), alarmInfo.getFloorCd());
        //     //
        //     //if (newestBillFloorStatAlarmInfo != null) {
        //     //    // 警報情報に警報情報更新
        //     //    // 最新RE試験中フラグ
        //     //    alarmInfo.setNewestResikenFlg(newestBillFloorStatAlarmInfo.getNewestResikenFlg());
        //     //     // 最新M系異常中フラグ
        //     //    alarmInfo.setNewestMTroublecFlg(newestBillFloorStatAlarmInfo.getNewestMTroublecFlg());
        //     //
        //     //    // セル状態の更新
        //     //    if (rowGroup.getCellBillFlag()) {
        //     //        // ***3行目更新***
        //     //        thirdRow = (ThirdTableRow) rowGroup.getTableRow(GenSttnRowGroupConstants.THIRD_TABLE_ROW);
        //     //        // RE試験中フラグ、M系異常設定
        //     //        thirdRow.setReState(alarmInfo.getTableNewestResikenFlg()
        //     //                          + alarmInfo.getTableNewestMTroublecFlg());
        //     //    }
        //     //}
        //     // CWK2-0187SI4 削除終了
        //     // CWK2-0230PT2 削除開始
        //     //// 監視装置ＩＤに紐付く最新の警報情報取得
        //     //GenSttnListNewestAlarmInfo newestSetsubiStatAlarmInfo
        //     //  = newestStatCreator.getNewestSetsubiStatAlarmInfo(alarmInfo.getSotiId());
        //     //
        //     //if (newestSetsubiStatAlarmInfo != null) {
        //     //  // 最新装置試験中フラグ
        //     //  alarmInfo.setNewestSikenFlg(newestSetsubiStatAlarmInfo.getNewestSikenFlg());
        //     //  // 最新新設中試験モードフラグ
        //     //  alarmInfo.setNewestSinsetuFlg(newestSetsubiStatAlarmInfo.getNewestSinsetuFlg());
        //     //
        //     //  // セル状態の更新
        //     //  if (rowGroup.getCellEquipFlag()) {
        //     //      // ***4行目更新***
        //     //      fourthRow = (FourthTableRow) rowGroup.getTableRow(GenSttnRowGroupConstants.FORTH_TABLE_ROW);
        //     //      // 設備状態設定
        //     //      fourthRow.setEquipState(alarmInfo.getTableNewestSikenFlg()
        //     //                            + alarmInfo.getTableNewestSinsetuFlg());
        //     //  }
        //     //}
        //     // CWK2-0230PT2 削除終了
        // }
        // // 最新状態保持・取得クラス初期化処理
        // newestStatCreator.clear();
        // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] ボタンを活性化または非活性化にします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void doEnabledButton() {
        // IV-V1-2-1 削除開始
        // // 表示されているテーブルを取得
        // BaseTable visibleTable = getVisibleTable();
        //
        // // 表示されているテーブルに該当データがない場合
        // if (0 < visibleTable.getSnapShotGroupRowList().size()) {
        //
        //     // 並べ替えボタンを活性化
        //     buttonSort.setEnabled(true);
        //     // 印刷ボタンを活性化
        //     buttonPrint.setEnabled(true);
        //     // ファイル出力ボタンを活性化
        //     buttonOutPut.setEnabled(true);
        //
        // } else {
        //
        //     // 並べ替えボタンを非活性化
        //     buttonSort.setEnabled(false);
        //     // 印刷ボタンを非活性化
        //     buttonPrint.setEnabled(false);
        //     // ファイル出力ボタンを非活性化
        //     buttonOutPut.setEnabled(false);
        // }
        // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] エラーダイアログを表示します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param messageId メッセージ ID
     */
    private void showErrorDialog(String messageId) {
        // IV-V1-2-1 削除開始
        // // エラーダイアログを表示
        // dialog = MonitoringDialog.createDialog(this,
        //                                        FUNCTION_NAME,
        //                                        null,
        //                                        DialogConstants.BUTTON_KIND_OK,
        //                                        DialogConstants.MESSAGE_KIND_ERROR,
        //                                        messageId);
        //
        // // エラーダイアログを表示
        // dialog.showDialog();
        // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] システム異常ログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param messageId メッセージ ID
     * @param exception 例外
     */
    private void writeFatalErroLog(String messageId, Exception exception) {
        // IV-V1-2-1 削除開始
        // // システム異常ログを出力
        // FatalErrorLogHelper logHelper = new FatalErrorLogHelper();
        // logHelper.setExecutorName(FUNCTION_NAME);
        // logHelper.setUserId((ClientCommonInfo.getInstance()).getUserId());
        // logHelper.setMessageId(messageId);
        // logHelper.setException(exception);
        // logHelper.writeLog();
        // IV-V1-2-1 削除終了
    }
}

/*
 * $Log: PowerfailGenSttnListCL.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */
