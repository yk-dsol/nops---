package jp.co.ntt_f.ops.client.monitoring.monitoring.gensttn.bkupalarmgensttnlistfilter;

//IV-V1-2-1 追加行
import java.awt.Color;
//IV-V1-2-3 追加行
import java.awt.Cursor;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.ItemEvent;
import java.awt.event.ItemListener;
//IV-V1-2-3 追加行
import java.awt.event.MouseEvent;
//IV-V1-2-3 追加行
import java.awt.event.MouseMotionListener;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
//IV-V1-2-3 追加行
import javax.swing.ImageIcon;
import javax.swing.JLabel;
//IV-V1-2-1 追加行
import javax.swing.JScrollPane;
//IV-V1-2-1 追加行
import javax.swing.JViewport;
import javax.swing.SwingUtilities;
//v3_1-43 追加開始
import javax.swing.border.LineBorder;
//v3_1-43 追加終了
import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
import jp.co.ntt_f.ops.base.util.log.FatalErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.client.base.control.ClientCommonInfo;
import jp.co.ntt_f.ops.client.base.gui.adapter.CloseButtonActionAdapter;
import jp.co.ntt_f.ops.client.base.gui.adapter.ContentPaneComponentAdapter;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseButton;
//IV-V1-2-1 変更行
//import jp.co.ntt_f.ops.client.base.gui.widgets.BaseCellStyle;
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.BaseCellStyle;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseCheckBox;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseComboBox;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseFocusTraversalPolicy;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseLabel;
import jp.co.ntt_f.ops.client.base.gui.widgets.BasePanel;
//IV-V1-2-1 変更行
//import jp.co.ntt_f.ops.client.base.gui.widgets.BaseTable;
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.BaseTable;
//IV-V1-2-1 追加行
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.BaseTableDataModel;
//IV-V1-2-1 削除行
//import jp.co.ntt_f.ops.client.base.gui.widgets.BaseTableCellInfo;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseTitledBorder;
//IV-V1-2-1 変更行
//import jp.co.ntt_f.ops.client.base.gui.widgets.IBaseTableRowGroup;
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.IBaseTableRowGroup;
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
import jp.co.ntt_f.ops.client.monitoring.monitoring.base.IMonitoringEventParameters;
import jp.co.ntt_f.ops.client.monitoring.monitoring.base.ManyAlrmMskUnLockEventParameters;
import jp.co.ntt_f.ops.client.monitoring.monitoring.base.MonitoringDialog;
import jp.co.ntt_f.ops.client.monitoring.monitoring.base.MonitoringEvent;
import jp.co.ntt_f.ops.client.monitoring.monitoring.base.TokuteiFlgEventParameters;
import jp.co.ntt_f.ops.client.monitoring.monitoring.common.DoubleBufferingJuge;
//IV-V1-2-1 追加行
import jp.co.ntt_f.ops.client.monitoring.monitoring.common.TextHelper;
import jp.co.ntt_f.ops.client.monitoring.monitoring.common.constants.GenRestDistingConstants;
import jp.co.ntt_f.ops.client.monitoring.monitoring.common.constants.UdgenScrDispFlgConstants;
import jp.co.ntt_f.ops.client.monitoring.monitoring.commonitormanage.commonitormanage.AlarmCacheException;
import jp.co.ntt_f.ops.client.monitoring.monitoring.commonitormanage.commonitormanage.AlarmCacheManager;
import jp.co.ntt_f.ops.client.monitoring.monitoring.commonitormanage.commonitormanage.MonitoringScreenManager;
import jp.co.ntt_f.ops.client.monitoring.monitoring.gensttn.bkupalarmgensttnlist.BkupAlarmGenSttnListCL;
//v3_1-43 追加開始
import jp.co.ntt_f.ops.client.monitoring.monitoring.gensttn.bkupalarmgensttnlistfilter.BkupAlarmGenSttnListFilterRowGroup.SecondTableRow;
import jp.co.ntt_f.ops.client.monitoring.monitoring.gensttn.bkupalarmgensttnlistfilter.BkupAlarmGenSttnListFilterRowGroup.ThirdTableRow;
//v3_1-43 追加終了
import jp.co.ntt_f.ops.client.monitoring.monitoring.gensttn.bkupalarmgensttnlistfilter.BkupAlarmGenSttnListFilterRowGroup.FirstTableRow;
//IV-V1-2-1 変更開始
import jp.co.ntt_f.ops.client.monitoring.monitoring.gensttn.common.BkupAlarmGenSttnListCsvWriter;
//import jp.co.ntt_f.ops.client.monitoring.monitoring.gensttn.common.jtable.BkupAlarmGenSttnListCsvWriter;
import jp.co.ntt_f.ops.client.monitoring.monitoring.gensttn.common.GenSttnListComparator;
//import jp.co.ntt_f.ops.client.monitoring.monitoring.gensttn.common.jtable.GenSttnListComparator;
//IV-V1-2-1 変更終了
import jp.co.ntt_f.ops.client.monitoring.monitoring.gensttn.common.GenSttnListFilterBillComboBoxItem;
import jp.co.ntt_f.ops.client.monitoring.monitoring.gensttn.common.GenSttnListFilterComboBoxItem;
import jp.co.ntt_f.ops.client.monitoring.monitoring.gensttn.common.GenSttnListFilterEigyoComboBoxItem;
import jp.co.ntt_f.ops.client.monitoring.monitoring.gensttn.common.GenSttnListFilterObject;
import jp.co.ntt_f.ops.client.monitoring.monitoring.gensttn.common.GenSttnListFilterScComboBoxItem;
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
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.common.constants.TokuteiFlgConstants;
import jp.co.ntt_f.ops.message.cs.monitoring.gensttn.gensttnlist.BilAsstManageCoListBO;
import jp.co.ntt_f.ops.message.cs.monitoring.gensttn.gensttnlist.BilListBO;
import jp.co.ntt_f.ops.message.cs.monitoring.gensttn.gensttnlist.EquipAsstManageCoListBO;
import jp.co.ntt_f.ops.message.cs.monitoring.gensttn.gensttnlist.GenSttnListRsltMsgBO;
import jp.co.ntt_f.ops.message.cs.monitoring.gensttn.gensttnlist.PreregiListBO;
import jp.co.ntt_f.ops.message.cs.monitoring.gensttn.gensttnlist.ServcntListBO;
import jp.co.ntt_f.ops.message.cs.monitoring.gensttn.gensttnlist.SitenListBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
//IV-V1-2-1 削除開始
//import com.klg.jclass.table.JCCellRange;
//import com.klg.jclass.table.JCTableEnum;
//IV-V1-2-1 削除終了

/**
 * <p>[概 要] 設備監視システム B系警報発生状況一覧（フィルタ）機能の画面です。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] JDK 21.0.8, Raspberry 1.4.1</p>
 * <p>[履 歴] 2006/02/15 CWK2-0089 SI3 対応。
 *            2006/05/23 CWK2-0305 SI4 対応。
 *            2006/08/23 CWK2-0087 FC2 対応。
 *            2006/09/07 CWK2-0050 PT3 対応。</p>
 * <p>[履 歴] 2007/11/22 v3_1-43 変更
 *            2008/3/8   CW31-0350SI 修正
 *            2026/03/09 IV-V1-2-1 変更。
 *            2026/03/09 IV-V1-2-3 変更。
 * <p>Copyright(c) 2005,2027 NTT Anode Energy Corporation. All rights reserved.</p>
 * <p>$Revision$</p>
 * @author 梶村 健太
 * @author 2006/02/15 橋本 浩一 CWK2-0089 SI3 バグ修正
 * @author 2006/05/23 梶村 健太 CWK2-0305 SI4 バグ修正
 * @author 2006/08/23 鈴木 加奈 CWK2-0087 FC2 メッセージ変更
 * @author 2006/09/07 西村 正英 CWK2-0050 PT3 バグ修正
 * @author 2007/11/22 宮澤 宇寛 v3_1-43 変更
 * @author 2008/3/8  宮澤 宇寛 CW31-0350SI 修正
 * @author 2026/03/09 申 晙燮 IV-V1-2-1 変更
 * @author 2026/03/09 申 晙燮 IV-V1-2-3 変更
 */
public class BkupAlarmGenSttnListFilterCL extends AbstractAsyncFrame
    implements IDoubleBufferedTableOwner, ISortCondInputCallBack {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: BkupAlarmGenSttnListFilterCL.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * デバッグログを出力するための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
        .getMessageHandlingHelper(BkupAlarmGenSttnListFilterCL.class);

    /**
     * 機能 ID にB系警報発生状況一覧（フィルタ）の画面 ID を設定します。
     */
    public static final String FUNCTION_ID = "A020800";

    /**
     * 機能名にB系警報発生状況一覧（フィルタ）の画面名を設定します。
     */
    public static final String FUNCTION_NAME = "B系警報発生状況一覧（フィルタ）";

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
    };

    // CWK2-0050 PT3 追加開始
    /**
     * マウスアダプターです。
     */
    private BkupAlarmGenSttnListFilterMouseAdapter mouseAdapter = new BkupAlarmGenSttnListFilterMouseAdapter(this);
    // CWK2-0050 PT3 追加終了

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
     * フィルタ項目パネルです。
     */
    private BasePanel panelFilter = null;

    /**
     * 警報パネルです。
     */
    private BasePanel panelAlarm = null;

    /**
     * 設備状態パネルです。
     */
    private BasePanel panelEquip = null;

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
     * 閉じるボタンです。
     */
    private BaseButton buttonClose = null;

    /**
     * エリアを表示するラベルです。
     */
    private BaseLabel labelArea = null;

    /**
     * エリアを表示するコンボボックスです。
     */
    private BaseComboBox comboBoxArea = null;

    /**
     * 県域を表示するラベルです。
     */
    private BaseLabel labelPrefArea = null;

    /**
     * 県域を表示するコンボボックスです。
     */
    private BaseComboBox comboBoxPrefArea = null;

    /**
     * サービスセンタを表示するラベルです。
     */
    private BaseLabel labelServCent = null;

    /**
     * サービスセンタを表示するコンボボックスです。
     */
    private BaseComboBox comboBoxServCent = null;

    /**
     * ビルを表示するコンボボックスです。
     */
    private BaseComboBox comboBoxBil = null;

    /**
     * ビルを表示するラベルです。
     */
    private BaseLabel labelBil = null;

    /**
     * 資産管理会社（ビル）を表示するラベルです。
     */
    private BaseLabel labelAsstManageBil = null;

    /**
     * 資産管理会社（ビル）を表示するコンボボックスです。
     */
    private BaseComboBox comboBoxAsstManageBil = null;

    /**
     * 資産管理会社（設備）を表示するラベルです。
     */
    private BaseLabel labelAsstManageEquip = null;

    /**
     * 資産管理会社（設備）を表示するコンボボックスです。
     */
    private BaseComboBox comboBoxAsstManageEquip = null;

    /**
     * ＳＭＪを表示するチェックボックスです。
     */
    private BaseCheckBox checkBoxSMJ = null;

    /**
     * ＭＪを表示するチェックボックスです。
     */
    private BaseCheckBox checkBoxMJ = null;

    /**
     * ＭＮを表示するチェックボックスです。
     */
    private BaseCheckBox checkBoxMN = null;

    /**
     * 通信異常を表示するチェックボックスです。
     */
    private BaseCheckBox checkBoxCommTrbl = null;

    /**
     * 停電を表示するチェックボックスです。
     */
    private BaseCheckBox checkBoxPowerfail = null;

    /**
     * ＥＮＧ故障を表示するチェックボックスです。
     */
    private BaseCheckBox checkBoxEngTrbl = null;

    /**
     * 放電を表示するチェックボックスです。
     */
    private BaseCheckBox checkBoxDischarge = null;

    /**
     * 試験を表示するチェックボックスです。
     */
    private BaseCheckBox checkBoxTest = null;

    /**
     * 新設を表示するチェックボックスです。
     */
    private BaseCheckBox checkBoxNewly = null;

    /**
     * 診断を表示するチェックボックスです。
     */
    private BaseCheckBox checkBoxCheck = null;

    /**
     * 検索ボタンです。
     */
    private BaseButton buttonSrch = null;

    /**
     * B系警報発生状況一覧(フィルタ)テーブルです。
     */
    private BaseTable tableBkupAlarmGenSttnListFilter = null;

    /**
     * B系警報発生状況一覧(フィルタ)バッファテーブルです。
     */
    private BaseTable bufferTableBkupAlarmGenSttnListFilter = null;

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
     * コンボボックスのアクションを行うかどうかのフラグです。
     */
    private boolean comboBoxFlg;

    /**
     * フィルタオブジェクトです。
     */
    private GenSttnListFilterObject filterObject = null;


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
    public BkupAlarmGenSttnListFilterCL() {

        // IV-V1-2-1 変更行
        //super(1024);
        super(1099 + GraphicsUtil.WINDOW_MARGIN_RIGHT + GraphicsUtil.WINDOW_MARGIN_LEFT);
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
        //this.setBounds(ClientUtil.getKeepRectangle(FUNCTION_ID, 1024, 700));
        this.setBounds(ClientUtil.getKeepRectangle(FUNCTION_ID, 1099 + GraphicsUtil.WINDOW_MARGIN_RIGHT + GraphicsUtil.WINDOW_MARGIN_LEFT, 
        700 + GraphicsUtil.WINDOW_MARGIN_TOP + GraphicsUtil.WINDOW_MARGIN_BOTTOM));
        // コンテントペインを設定
        this.setContentPane(getPanelMain());

        // フォーカストラヴァーサルポリシーを生成します。
        BaseFocusTraversalPolicy order = new BaseFocusTraversalPolicy();
        // 「並べ替えボタン」をフォーカスオーダー次に設します。
        order.addOrderComponent(getButtonSort());
        // 「印刷ボタン」をフォーカスオーダー次に設定します。
        order.addOrderComponent(getButtonPrint());
        // 「ファイル出力ボタン」をフォーカスオーダー次に設定します。
        order.addOrderComponent(getButtonOutPut());
        // 「エリアコンボボックス」をフォーカスオーダー次に設定します。
        order.addOrderComponent(getComboBoxArea());
        // 「県域コンボボックス」をフォーカスオーダー次に設定します。
        order.addOrderComponent(getComboBoxPrefArea());
        // 「サービスセンタコンボボックス」をフォーカスオーダー次に設定します。
        order.addOrderComponent(getComboBoxServCent());
        // 「ビルコンボボックス」をフォーカスオーダー次に設定します。
        order.addOrderComponent(getComboBoxBil());
        // 「資産管理会社（ビル）コンボボックス」をフォーカスオーダー次に設定します。
        order.addOrderComponent(getComboBoxAsstManageBil());
        // 「資産管理会社（設備）コンボボックス」をフォーカスオーダー次に設定します。
        order.addOrderComponent(getComboBoxAsstManageEquip());
        // 「ＳＭＪチェックボックス」をフォーカスオーダー次に設定します。
        order.addOrderComponent(getCheckBoxSMJ());
        // 「ＭＪチェックボックス」をフォーカスオーダー次に設定します。
        order.addOrderComponent(getCheckBoxMJ());
        // 「ＭＮチェックボックス」をフォーカスオーダー次に設定します。
        order.addOrderComponent(getCheckBoxMN());
        // 「通信異常チェックボックス」をフォーカスオーダー次に設定します。
        order.addOrderComponent(getCheckBoxCommTrbl());
        // 「停電チェックボックス」をフォーカスオーダー次に設定します。
        order.addOrderComponent(getCheckBoxPowerfail());
        // 「ＥＮＧ故障チェックボックス」をフォーカスオーダー次に設定します。
        order.addOrderComponent(getCheckBoxEngTrbl());
        // 「放電チェックボックス」をフォーカスオーダー次に設定します。
        order.addOrderComponent(getCheckBoxDischarge());
        // 「試験チェックボックス」をフォーカスオーダー次に設定します。
        order.addOrderComponent(getCheckBoxTest());
        // 「新設チェックボックス」をフォーカスオーダー次に設定します。
        order.addOrderComponent(getCheckBoxNewly());
        // 「診断チェックボックス」をフォーカスオーダー次に設定します。
        order.addOrderComponent(getCheckBoxCheck());
        // 「検索ボタン」をフォーカスオーダー次に設定します。
        order.addOrderComponent(getButtonSrch());
        // 「閉じるボタン」をフォーカスオーダー次に設定します。
        order.addOrderComponent(getButtonClose());

        // フォーカストラヴァーサルポリシーをフレームに設定
        this.setFocusTraversalPolicy(order);

        // 初期画面のフィルタ情報を保持
        filterObject = new GenSttnListFilterObject();
        filterObject.setInitFlg(true);
    }

    /**
     * <p>[概 要] メインパネルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return panelMain メインパネル
     */
    private BasePanel getPanelMain() {

        if (panelMain == null) {

            panelMain = new BasePanel();
            panelMain.setLayout(null);
            panelMain.add(getPanelHeader(), null);
            // IV-V1-2-1 削除開始
            //panelMain.add(getTableBkupAlarmGenSttnListFilter(), null);
            //panelMain.add(getBufferTableBkupAlarmGenSttnListFilter(), null);
            // IV-V1-2-1 削除終了
            panelMain.add(getPanelFooter(), null);

            // IV-V1-2-1 追加開始
            // スクロールバーの表示設定を垂直は必要になったら表示、水平も必要になったら表示に設定して生成
            sPane = new JScrollPane(JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED, JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);
            sPane.setLocation(8, 260);
            sPane.setSize(997, 352);
            sPane.setViewport(new JViewport());
            sPane.getViewport().setBackground(BaseColorConstants.BACK_WIDGETS);
            sPane.setBorder(new LineBorder(Color.BLACK, 0));
            sPane.setVisible(true);
            
            // ヘッダーテーブル作成
            headerTable = createTable();
            
            // カラムヘッダーを生成
            IBaseTableRowGroup columnHeader = BkupAlarmGenSttnListFilterRowGroup.createColumnHeader();
            
            // ヘッダーテーブルにカラムヘッダーを設定
            headerTable.setColumnHeader(columnHeader);
            headerTable.setLocation(8, 190);
            headerTable.setSize(992, 70);         
            
            // ヘッダーテーブル用のスクロールペインを生成
            // これをしないと警報情報表示用のテーブルとサイズがずれてしまうため
            JScrollPane sPaneHeader = new JScrollPane(JScrollPane.VERTICAL_SCROLLBAR_NEVER, JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);
            sPaneHeader.setLocation(8, 191);
            sPaneHeader.setSize(992, 70);
            sPaneHeader.setVisible(true);
            sPaneHeader.setViewportView(headerTable);
            sPaneHeader.setBorder(new LineBorder(Color.BLACK, 0));
            // スクロールペインのスクロールバー表示領域の背景色を設定
            sPaneHeader.getViewport().setBackground(BaseColorConstants.BACK_WIDGETS);
            panelMain.add(sPaneHeader,null);
            
            // テーブル作成
            getTableBkupAlarmGenSttnListFilter();
            
            // バッファーテーブル作成
            getBufferTableBkupAlarmGenSttnListFilter();
            
            panelMain.add(sPane,null);
            // IV-V1-2-1 追加終了
            // コンテントペインコンポーネントリスナーを生成
            ContentPaneComponentAdapter cpca = new ContentPaneComponentAdapter();
            // 描画する領域の高さを設定
            cpca.setViewHeight(665);
            // IV-V1-2-1 変更開始
            // ヘッダ区画の高さを設定
            //cpca.setHeaderHeight(190);
            cpca.setHeaderHeight(260);
            // リサイズコンポネント区画の最低描画の高さを設定
            //cpca.setMinimumResizeHeight(161);
            cpca.setMinimumResizeHeight(82);
            // IV-V1-2-1 変更終了
            // フッタ区画の高さを設定
            cpca.setFooterHeight(40);
            // リサイズと再配置するコンポーネントを登録
            // IV-V1-2-1 削除開始
            //cpca.addResizeComponent(getTableBkupAlarmGenSttnListFilter());
            //cpca.addResizeComponent(getBufferTableBkupAlarmGenSttnListFilter());
            // IV-V1-2-1 削除終了
            // IV-V1-2-1 追加行
            cpca.addResizeComponent(sPane);
            // 再配置するコンポーネントを登録(リサイズしない)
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
            panelHeader.setSize(1002, 180);
            panelHeader.add(getButtonSort(), null);
            panelHeader.add(getButtonOutPut(), null);
            panelHeader.add(getButtonPrint(), null);
            panelHeader.add(getPanelFilter(), null);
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
            // IV-V1-2-1 変更行
            //panelFooter.setSize(1002, 30);
            panelFooter.setSize(1040, 30);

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
     * <p>[概 要] フィルタ項目パネルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return panelFilter フィルタ項目パネル
     */
    private BasePanel getPanelFilter() {

        if (panelFilter == null) {

            panelFilter = new BasePanel();
            panelFilter.setLayout(null);
            panelFilter.setBorder(new BaseTitledBorder("フィルタ項目"));
            panelFilter.setLocation(0, 30);
            panelFilter.setSize(995, 150);
            panelFilter.add(getLabelArea(), null);
            panelFilter.add(getLabelPrefArea(), null);
            panelFilter.add(getLabelServCent(), null);
            panelFilter.add(getLabelBil(), null);
            panelFilter.add(getLabelAsstManageBil(), null);
            panelFilter.add(getLabelAsstManageEquip(), null);
            panelFilter.add(getComboBoxArea(), null);
            panelFilter.add(getComboBoxPrefArea(), null);
            panelFilter.add(getComboBoxServCent(), null);
            panelFilter.add(getComboBoxBil(), null);
            panelFilter.add(getComboBoxAsstManageBil(), null);
            panelFilter.add(getComboBoxAsstManageEquip(), null);
            panelFilter.add(getButtonSrch(), null);
            panelFilter.add(getPanelAlarm(), null);
            panelFilter.add(getPanelEquip(), null);
        }
        return panelFilter;
    }

    /**
     * <p>[概 要] エリアラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return エリアラベル
     */
    private BaseLabel getLabelArea() {

        if (labelArea == null) {

            labelArea = new BaseLabel("エリア ：");
            labelArea.setLocation(25, 15);
            labelArea.setSize(60, 20);
        }
        return labelArea;
    }

    /**
     * <p>[概 要] エリアコンボボックスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return エリアコンボボックス
     */
    private BaseComboBox getComboBoxArea() {

        if (comboBoxArea == null) {

            comboBoxArea = new BaseComboBox();
            comboBoxArea.setLocation(85, 15);
            comboBoxArea.setSize(90, 20);
            comboBoxArea.setSelectedIndex(-1);
            comboBoxArea.addItemListener(new ItemListener() {
                public void itemStateChanged(ItemEvent e) {

                    try {

                        if (comboBoxFlg) {
                            return;
                        }
                        comboBoxAreaItemStateChanged(e);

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
        return comboBoxArea;
    }

    /**
     * <p>[概 要] 県域ラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 県域ラベル
     */
    private BaseLabel getLabelPrefArea() {

        if (labelPrefArea == null) {

            labelPrefArea = new BaseLabel("県域 ：");
            labelPrefArea.setLocation(267, 15);
            labelPrefArea.setSize(48, 20);
        }
        return labelPrefArea;
    }

    /**
     * <p>[概 要] 県域コンボボックスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 県域コンボボックス
     */
    private BaseComboBox getComboBoxPrefArea() {

        if (comboBoxPrefArea == null) {

            comboBoxPrefArea = new BaseComboBox();
            comboBoxPrefArea.setLocation(315, 15);
            comboBoxPrefArea.setSize(90, 20);
            comboBoxPrefArea.addItemListener(new ItemListener() {
                public void itemStateChanged(ItemEvent e) {

                    try {

                        if (comboBoxFlg) {
                            return;
                        }
                        comboBoxPrefAreaItemStateChanged(e);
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
        return comboBoxPrefArea;
    }

    /**
     * <p>[概 要] サービスセンタラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return サービスセンタラベル
     */
    private BaseLabel getLabelServCent() {

        if (labelServCent == null) {

            labelServCent = new BaseLabel("サービスセンタ ：");
            labelServCent.setLocation(453, 15);
            labelServCent.setSize(110, 20);
        }
        return labelServCent;
    }

    /**
     * <p>[概 要] サービスセンタコンボボックスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return サービスセンタコンボボックス
     */
    private BaseComboBox getComboBoxServCent() {

        if (comboBoxServCent == null) {

            comboBoxServCent = new BaseComboBox();
            comboBoxServCent.setLocation(563, 15);
            comboBoxServCent.setSize(150, 20);
            comboBoxServCent.addItemListener(new ItemListener() {

                public void itemStateChanged(ItemEvent e) {

                    try {

                        if (comboBoxFlg) {
                            return;
                        }
                        comboBoxServCentItemStateChanged(e);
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
        return comboBoxServCent;
    }

    /**
     * <p>[概 要] ビルラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビルラベル
     */
    private BaseLabel getLabelBil() {

        if (labelBil == null) {

            labelBil = new BaseLabel("ビル   ：");
            labelBil.setLocation(25, 40);
            labelBil.setSize(60, 20);
        }
        return labelBil;
    }

    /**
     * <p>[概 要] ビルコンボボックスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビルコンボボックス
     */
    private BaseComboBox getComboBoxBil() {

        if (comboBoxBil == null) {

            comboBoxBil = new BaseComboBox();
            comboBoxBil.setLocation(85, 40);
            comboBoxBil.setSize(190, 20);
        }
        return comboBoxBil;
    }

    /**
     * <p>[概 要] 資産管理会社（ビル）ラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 資産管理会社（ビル）ラベル
     */
    private BaseLabel getLabelAsstManageBil() {

        if (labelAsstManageBil == null) {

            labelAsstManageBil = new BaseLabel("資産管理会社（ビル） ：");
            labelAsstManageBil.setLocation(288, 40);
            labelAsstManageBil.setSize(145, 20);
        }
        return labelAsstManageBil;
    }

    /**
     * <p>[概 要] 資産管理会社（ビル）コンボボックスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 資産管理会社（ビル）コンボボックス
     */
    private BaseComboBox getComboBoxAsstManageBil() {

        if (comboBoxAsstManageBil == null) {

            comboBoxAsstManageBil = new BaseComboBox();
            comboBoxAsstManageBil.setLocation(433, 40);
            comboBoxAsstManageBil.setSize(280, 20);
        }
        return comboBoxAsstManageBil;
    }

    /**
     * <p>[概 要] 資産管理会社（設備）ラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 資産管理会社（設備）ラベル
     */
    private BaseLabel getLabelAsstManageEquip() {

        if (labelAsstManageEquip == null) {

            labelAsstManageEquip = new BaseLabel("資産管理会社（設備） ：");
            labelAsstManageEquip.setLocation(288, 65);
            labelAsstManageEquip.setSize(145, 20);
        }
        return labelAsstManageEquip;
    }

    /**
     * <p>[概 要] 資産管理会社（設備）コンボボックスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 資産管理会社（設備）コンボボックス
     */
    private BaseComboBox getComboBoxAsstManageEquip() {

        if (comboBoxAsstManageEquip == null) {

            comboBoxAsstManageEquip = new BaseComboBox();
            comboBoxAsstManageEquip.setLocation(433, 65);
            comboBoxAsstManageEquip.setSize(280, 20);
        }
        return comboBoxAsstManageEquip;
    }

    /**
     * <p>[概 要] 警報パネルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return panelAlarm 警報パネル
     */
    private BasePanel getPanelAlarm() {

        if (panelAlarm == null) {

            panelAlarm = new BasePanel();
            panelAlarm.setLayout(null);
            panelAlarm.setLocation(10, 90);
            panelAlarm.setSize(630, 50);
            panelAlarm.setBorder(new BaseTitledBorder("警報"));
            panelAlarm.add(getCheckBoxSMJ(), null);
            panelAlarm.add(getCheckBoxMJ(), null);
            panelAlarm.add(getCheckBoxMN(), null);
            panelAlarm.add(getCheckBoxCommTrbl(), null);
            panelAlarm.add(getCheckBoxPowerfail(), null);
            panelAlarm.add(getCheckBoxEngTrbl(), null);
            panelAlarm.add(getCheckBoxDischarge(), null);
        }
        return panelAlarm;
    }

    /**
     * <p>[概 要] ＳＭＪチェックボックスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ＳＭＪチェックボックス
     */
    private BaseCheckBox getCheckBoxSMJ() {

        if (checkBoxSMJ == null) {

            checkBoxSMJ = new BaseCheckBox("ＳＭＪ");
            checkBoxSMJ.setLocation(5, 20);
            checkBoxSMJ.setSize(85, 20);
            checkBoxSMJ.setEnabled(false);
        }
        return checkBoxSMJ;
    }

    /**
     * <p>[概 要] ＭＪチェックボックスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ＭＪチェックボックス
     */
    private BaseCheckBox getCheckBoxMJ() {

        if (checkBoxMJ == null) {

            checkBoxMJ = new BaseCheckBox("ＭＪ");
            checkBoxMJ.setLocation(90, 20);
            checkBoxMJ.setSize(90, 20);
            checkBoxMJ.setSelected(true);
        }
        return checkBoxMJ;
    }

    /**
     * <p>[概 要] ＭＮチェックボックスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ＭＮチェックボックス
     */
    private BaseCheckBox getCheckBoxMN() {

        if (checkBoxMN == null) {

            checkBoxMN = new BaseCheckBox("ＭＮ");
            checkBoxMN.setLocation(180, 20);
            checkBoxMN.setSize(90, 20);
            checkBoxMN.setSelected(true);
        }
        return checkBoxMN;
    }

    /**
     * <p>[概 要] 通信異常チェックボックスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 通信異常チェックボックス
     */
    private BaseCheckBox getCheckBoxCommTrbl() {

        if (checkBoxCommTrbl == null) {

            checkBoxCommTrbl = new BaseCheckBox("通信異常");
            checkBoxCommTrbl.setLocation(270, 20);
            checkBoxCommTrbl.setSize(90, 20);
            checkBoxCommTrbl.setSelected(true);
        }
        return checkBoxCommTrbl;
    }

    /**
     * <p>[概 要] 停電チェックボックスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 停電チェックボックス
     */
    private BaseCheckBox getCheckBoxPowerfail() {

        if (checkBoxPowerfail == null) {

            checkBoxPowerfail = new BaseCheckBox("停電");
            checkBoxPowerfail.setLocation(360, 20);
            checkBoxPowerfail.setSize(90, 20);
            checkBoxPowerfail.setEnabled(false);
        }
        return checkBoxPowerfail;
    }

    /**
     * <p>[概 要] ＥＮＧ故障チェックボックスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ＥＮＧ故障チェックボックス
     */
    private BaseCheckBox getCheckBoxEngTrbl() {

        if (checkBoxEngTrbl == null) {

            checkBoxEngTrbl = new BaseCheckBox("ＥＮＧ故障");
            checkBoxEngTrbl.setLocation(450, 20);
            checkBoxEngTrbl.setSize(90, 20);
            checkBoxEngTrbl.setEnabled(false);
        }
        return checkBoxEngTrbl;
    }

    /**
     * <p>[概 要] 放電チェックボックスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 放電チェックボックス
     */
    private BaseCheckBox getCheckBoxDischarge() {

        if (checkBoxDischarge == null) {

            checkBoxDischarge = new BaseCheckBox("放電");
            checkBoxDischarge.setLocation(540, 20);
            checkBoxDischarge.setSize(80, 20);
            checkBoxDischarge.setEnabled(false);
        }
        return checkBoxDischarge;
    }

    /**
     * <p>[概 要] 設備状態パネルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return panelAlarm 設備状態パネル
     */
    private BasePanel getPanelEquip() {

        if (panelEquip == null) {

            panelEquip = new BasePanel();
            panelEquip.setLayout(null);
            panelEquip.setLocation(640, 90);
            panelEquip.setSize(187, 50);
            panelEquip.setBorder(new BaseTitledBorder("設備状態"));
            panelEquip.add(getCheckBoxTest(), null);
            panelEquip.add(getCheckBoxNewly(), null);
            panelEquip.add(getCheckBoxCheck(), null);
        }
        return panelEquip;
    }

    /**
     * <p>[概 要] 試験チェックボックスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 試験チェックボックス
     */
    private BaseCheckBox getCheckBoxTest() {

        if (checkBoxTest == null) {

            checkBoxTest = new BaseCheckBox("試験");
            checkBoxTest.setLocation(5, 20);
            checkBoxTest.setSize(60, 20);
            checkBoxTest.setEnabled(false);
        }
        return checkBoxTest;
    }

    /**
     * <p>[概 要] 新設チェックボックスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 新設チェックボックス
     */
    private BaseCheckBox getCheckBoxNewly() {

        if (checkBoxNewly == null) {

            checkBoxNewly = new BaseCheckBox("新設");
            checkBoxNewly.setLocation(60, 20);
            checkBoxNewly.setSize(60, 20);
            checkBoxNewly.setEnabled(false);
        }
        return checkBoxNewly;
    }

    /**
     * <p>[概 要] 診断チェックボックスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 診断チェックボックス
     */
    private BaseCheckBox getCheckBoxCheck() {

        if (checkBoxCheck == null) {

            checkBoxCheck = new BaseCheckBox("診断");
            checkBoxCheck.setLocation(115, 20);
            checkBoxCheck.setSize(60, 20);
            checkBoxCheck.setEnabled(false);
        }
        return checkBoxCheck;
    }

    /**
     * <p>[概 要] 検索ボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 検索ボタン
     */
    private BaseButton getButtonSrch() {

        if (buttonSrch == null) {

            buttonSrch = new BaseButton("検索");
            buttonSrch.setLocation(870, 105);
            buttonSrch.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {

                    try {

                        // 検索実行処理
                        buttonSrchActionPerformed(e);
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
        return buttonSrch;
    }

    /**
     * <p>[概 要] B系警報発生状況一覧（フィルタ）テーブルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return B系警報発生状況一覧（フィルタ）テーブル
     */
    private BaseTable getTableBkupAlarmGenSttnListFilter() {

        if (tableBkupAlarmGenSttnListFilter == null) {

            tableBkupAlarmGenSttnListFilter = createTable();
            // テーブルのサイズと位置を設定
            // IV-V1-2-1 変更行
            //tableBkupAlarmGenSttnListFilter.setLocation(8, 190);
            tableBkupAlarmGenSttnListFilter.setLocation(0, 0);
            // IV-V1-2-1 削除行
            //tableBkupAlarmGenSttnListFilter.setSize(1002, 435);
            // テーブルを表示に設定
            tableBkupAlarmGenSttnListFilter.setVisible(true);
        }
        return tableBkupAlarmGenSttnListFilter;
    }

    /**
     * <p>[概 要] B系警報発生状況一覧（フィルタ）バッファテーブルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return B系警報発生状況一覧（フィルタ）バッファテーブル
     */
    private BaseTable getBufferTableBkupAlarmGenSttnListFilter() {

        if (bufferTableBkupAlarmGenSttnListFilter == null) {

            bufferTableBkupAlarmGenSttnListFilter = createTable();
            // テーブルのサイズと位置を設定
            // IV-V1-2-1 変更行
            //bufferTableBkupAlarmGenSttnListFilter.setLocation(8, 190);
            bufferTableBkupAlarmGenSttnListFilter.setLocation(0, 0);
            // IV-V1-2-1 変更行
            //bufferTableBkupAlarmGenSttnListFilter.setSize(1002, 435);
            // バッファテーブルを非表示に設定
            bufferTableBkupAlarmGenSttnListFilter.setVisible(false);
        }
        return bufferTableBkupAlarmGenSttnListFilter;
    }

    /**
     * <p>[概 要] テーブルを生成して返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 生成されたテーブル
     */
    private BaseTable createTable() {

        // IV-V1-2-1 変更開始
        // テーブルを生成
        //BaseTable table = new BaseTable();

        // IV-V1-2-1 追加開始
        // テーブルのデータモデルを生成
        BaseTableDataModel model = new BaseTableDataModel();
        BaseTable table = new BaseTable(model, BkupAlarmGenSttnListFilterRowGroup.TABLE_COLUMN_WIDTH) {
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
        // IV-V1-2-1 追加終了
        // IV-V1-2-1 削除開始
        // テーブルの行の高さを設定
        //table.setPixelHeight(JCTableEnum.ALL, 23);

        // セルタイプを設定
        //table.getCellAreaHandler().setTableCellInfo(new BaseTableCellInfo());

        // カラムヘッダーを生成
        //IBaseTableRowGroup columnHeader = BkupAlarmGenSttnListFilterRowGroup.createColumnHeader(this);

        // テーブルにカラムヘッダーを設定
        //table.setColumnHeader(columnHeader, BkupAlarmGenSttnListFilterRowGroup.TABLE_COLUMN_WIDTH);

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

        // テーブルにマウスリスナを登録
        // CWK2-0050 PT3 削除行
//        BkupAlarmGenSttnListFilterMouseAdapter mouseAdapter = new BkupAlarmGenSttnListFilterMouseAdapter(this);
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
                if (group instanceof BkupAlarmGenSttnListFilterRowGroup) {

                    // ビル特異情報
                    if (cpColumn == BkupAlarmGenSttnListFilterRowGroup.CELL_BILL_TOKUI) {
                        Object o = table.getBaseTableDataModel().getTableRowView(cpRow)
                                .getValueAt(BkupAlarmGenSttnListFilterRowGroup.CELL_BILL_TOKUI);
                        // 特異情報有りマークが表示されている場合
                        if (o instanceof ImageIcon) {
                          cursorType = Cursor.HAND_CURSOR;
                        }
                     // 監視装置特異情報
                    } else if (cpColumn == BkupAlarmGenSttnListFilterRowGroup.CELL_EQUIP_TOKUI) {
                        Object o = table.getBaseTableDataModel().getTableRowView(cpRow)
                              .getValueAt(BkupAlarmGenSttnListFilterRowGroup.CELL_EQUIP_TOKUI);
                        // 特異情報有りマークが表示されている場合
                        if (o instanceof ImageIcon) {
                            cursorType = Cursor.HAND_CURSOR;
                        }
                    // 警報特異情報
                    } else if (cpColumn == BkupAlarmGenSttnListFilterRowGroup.CELL_ALARM_TOKUI) {
                        Object o = table.getBaseTableDataModel().getTableRowView(cpRow)
                              .getValueAt(BkupAlarmGenSttnListFilterRowGroup.CELL_ALARM_TOKUI);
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
            buttonClose.setLocation(930, 0);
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

        List filterTable = new ArrayList();
        List rowGroupList = visibleTable.getSnapShotGroupRowList();
        int tableCount = rowGroupList.size();
        for (int i = 0; i < tableCount; i++) {

            // 行グループを1件取得
            BkupAlarmGenSttnListFilterRowGroup rowGroup =
                (BkupAlarmGenSttnListFilterRowGroup) rowGroupList.get(i);
            // 行グループが活性状態の場合
            if (!rowGroup.getRowGroupFilterFlg()) {

                filterTable.add(rowGroup);
            }
        }

        // xml 作成処理
        String xml = GenSttnListPrinter.getXml(filterTable, FUNCTION_ID);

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

            List filterTable = new ArrayList();
            List rowGroupList = visibleTable.getSnapShotGroupRowList();
            int tableCount = rowGroupList.size();
            for (int i = 0; i < tableCount; i++) {

                // 行グループを1件取得
                BkupAlarmGenSttnListFilterRowGroup rowGroup =
                    (BkupAlarmGenSttnListFilterRowGroup) rowGroupList.get(i);
                // 行グループが活性状態の場合
                if (!rowGroup.getRowGroupFilterFlg()) {

                    filterTable.add(rowGroup);
                }
            }
            BkupAlarmGenSttnListCsvWriter.outputCsv(filterTable, this);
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
     * <p>[概 要] エリアコンボボックスを選択すると呼び出されます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param e アクションイベント
     */
    private void comboBoxAreaItemStateChanged(ItemEvent e) {

        comboBoxFlg = true;

        // エリアコンボボックスから選択されているアイテムのコードを取得
        GenSttnListFilterComboBoxItem item =
            (GenSttnListFilterComboBoxItem) comboBoxArea.getSelectedItem();
        int code = NullValueConstants.INT_NULL;
        if (item != null) {
            code = item.getIntCode();
        }

        if (code != NullValueConstants.INT_NULL) {
            // 県域コンボボックスをブロック支店で絞り込み
            this.comboBoxPrefArea.filterItem(String.valueOf(code));
            // 県域コンボボックスを活性化
            this.comboBoxPrefArea.setEnabled(true);

            // サービスセンタコンボボックスのリストを削除
            this.comboBoxServCent.removeAllItems();
            // ビルコンボボックスのリストを削除
            this.comboBoxBil.removeAllItems();
            // サービスセンタコンボボックスは非活性
            this.comboBoxServCent.setEnabled(false);
            // ビルコンボボックスは非活性
            comboBoxBil.setEnabled(false);

        } else {
            // 県域コンボボックスのリストを削除
            comboBoxPrefArea.removeAllItems();
            // サービスセンタコンボボックスのリストを削除
            comboBoxServCent.removeAllItems();
            // ビルコンボボックスのリストを削除
            comboBoxBil.removeAllItems();
            // 県域コンボボックスは非活性
            comboBoxPrefArea.setEnabled(false);
            // サービスセンタコンボボックスは非活性
            comboBoxServCent.setEnabled(false);
            // ビルコンボボックスは非活性
            comboBoxBil.setEnabled(false);
        }
        comboBoxFlg = false;
    }

    /**
     * <p>[概 要] 県域コンボボックスを選択すると呼び出されます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param e アクションイベント
     */
    private void comboBoxPrefAreaItemStateChanged(ItemEvent e) {

        comboBoxFlg = true;

        // 県域コンボボックスから選択されているアイテムのコードを取得
        GenSttnListFilterEigyoComboBoxItem item =
            (GenSttnListFilterEigyoComboBoxItem) comboBoxPrefArea.getSelectedItem();

        if (item != null && item.getPreregiListBO() != null) {
            // サービスセンタコンボボックスをブロック支店で絞り込み
            this.comboBoxServCent.filterItem(item.getPreregiListBO());
            // サービスセンタコンボボックスを活性化
            this.comboBoxServCent.setEnabled(true);

            // ビルコンボボックスのリストを削除
            this.comboBoxBil.removeAllItems();
            // ビルコンボボックスは非活性
            comboBoxBil.setEnabled(false);
        } else {
            // サービスセンタコンボボックスのリストを削除
            this.comboBoxServCent.removeAllItems();
            // ビルコンボボックスのリストを削除
            this.comboBoxBil.removeAllItems();
            // サービスセンタコンボボックスは非活性
            comboBoxServCent.setEnabled(false);
            // ビルコンボボックスは非活性
            comboBoxBil.setEnabled(false);
        }
        comboBoxFlg = false;
    }

    /**
     * <p>[概 要] サービスセンタコンボボックスを選択すると呼び出されます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param e アクションイベント
     */
    private void comboBoxServCentItemStateChanged(ItemEvent e) {

        comboBoxFlg = true;

        // 県域コンボボックスから選択されているアイテムのコードを取得
        GenSttnListFilterScComboBoxItem item =
            (GenSttnListFilterScComboBoxItem) comboBoxServCent.getSelectedItem();

        if (item != null && item.getServcntListBO() != null) {
            // ビルコンボボックスをサービスセンタで絞り込み
            this.comboBoxBil.filterItem(item.getServcntListBO());
            // ビルコンボボックスを活性化
            this.comboBoxBil.setEnabled(true);
        } else {
            // ビルコンボボックスのリストを削除
            this.comboBoxBil.removeAllItems();
            // ビルコンボボックスは非活性
            comboBoxBil.setEnabled(false);
        }
        comboBoxFlg = false;
    }

    /**
     * <p>[概 要] 検索ボタンを押下すると呼び出されます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param e アクションイベント
     */
    private void buttonSrchActionPerformed(ActionEvent e) {

        // フィルタオブジェクトの生成
        filterObject = createFilterObject();

        // 表示されているテーブルを取得
        BaseTable visibleTable = getVisibleTable();
        // 行グループリストを取得
        List rowGroupList = visibleTable.getSnapShotGroupRowList();

        // フィルタ項目で入力した条件を元に表示・非表示を判定
        filteringRowGroupList(rowGroupList);
        // セルの表示・非表示処理
        BkupAlarmGenSttnListFilterCellOnOff.setCellOnOff(rowGroupList);
    }

    /**
     * <p>[概 要] フィルタ項目で入力した条件を元に表示・非表示を判定して返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param rowGroupList 行グループリスト
     */
    private void filteringRowGroupList(List rowGroupList) {

        if (MHH.isDebug()) {
            MHH.debug("フィルタ条件：" + filterObject.toString());
        }

        int maxSize = rowGroupList.size();
        for (int i = 0; i < maxSize; i++) {

            // 行グループを1件取得
            BkupAlarmGenSttnListFilterRowGroup rowGroup =
                (BkupAlarmGenSttnListFilterRowGroup) rowGroupList.get(i);
            // 表示・非表示
            filteringRowGroup(rowGroup);
        }
    }

    /**
     * <p>[概 要] フィルタ項目で入力した条件を元に表示・非表示を判定して返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param rowGroup 行グループ
     */
    private void filteringRowGroup(BkupAlarmGenSttnListFilterRowGroup rowGroup) {

        BkupAlarmGenSttnListFilterAlarmInfo alarmInfo =
            (BkupAlarmGenSttnListFilterAlarmInfo) rowGroup.getAlarmInfo();

        if (filterObject.isFilterTableRow(alarmInfo, alarmInfo.getTikitansisbtCd())) {
            rowGroup.changeFilterOn();
        } else {
            rowGroup.changeFilterOff();
        }
    }

    /**
     * <p>[概 要] フィルタ項目オブジェクトを作成し返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return フィルタ項目オブジェクト
     */
    GenSttnListFilterObject createFilterObject() {

        GenSttnListFilterObject newFilterObject = new GenSttnListFilterObject();

        // エリアコンボボックスの選択
        GenSttnListFilterComboBoxItem selection =
            (GenSttnListFilterComboBoxItem) getComboBoxArea().getSelectedItem();
        if (selection != null && selection.getIntCode() != NullValueConstants.INT_NULL) {
            newFilterObject.setSelectedSitenCd(selection.getIntCode());
        }

        // 県域番号コンボボックスの選択
        GenSttnListFilterEigyoComboBoxItem selectionPref =
            (GenSttnListFilterEigyoComboBoxItem) getComboBoxPrefArea().getSelectedItem();
        if (selectionPref != null && selectionPref.getPreregiListBO() != null) {
            newFilterObject.setSelectedEigyoCd(selectionPref.getPreregiListBO().getEigyoCd());
        }

        // サービスセンタコンボボックスの選択
        GenSttnListFilterScComboBoxItem selectionServ =
            (GenSttnListFilterScComboBoxItem) getComboBoxServCent().getSelectedItem();
        if (selectionServ != null && selectionServ.getServcntListBO() != null) {
            newFilterObject.setSelectedScCd(selectionServ.getServcntListBO().getScCd());
        }
        // ビルコンボボックスの選択
        GenSttnListFilterBillComboBoxItem selectionBil =
            (GenSttnListFilterBillComboBoxItem) getComboBoxBil().getSelectedItem();
        if (selectionBil != null && selectionBil.getBilListBO() != null) {
            newFilterObject.setSelectedBillId(selectionBil.getBilListBO().getBillId());
        }
        // 資産管理会社（ビル）コンボボックスの選択
        selection = (GenSttnListFilterComboBoxItem) getComboBoxAsstManageBil().getSelectedItem();
        if (selection != null && selection.getIntCode() != NullValueConstants.INT_NULL) {
            newFilterObject.setSelectedBillSisnkaiCd(selection.getIntCode());
        }
        // 資産管理会社（設備）コンボボックスの選択
        selection = (GenSttnListFilterComboBoxItem) getComboBoxAsstManageEquip().getSelectedItem();
        if (selection != null && selection.getIntCode() != NullValueConstants.INT_NULL) {
            newFilterObject.setSelectedEquipSisnkaiCd(selection.getIntCode());
        }

        // ＳＭＪチェックボックスの選択状態
        newFilterObject.setSmj(getCheckBoxSMJ().isSelected());
        // ＭＪチェックボックスの選択状態
        newFilterObject.setMj(getCheckBoxMJ().isSelected());
        // ＭＮチェックボックスの選択状態
        newFilterObject.setMn(getCheckBoxMN().isSelected());
        // 通信異常チェックボックスの選択状態
        newFilterObject.setCommTrbl(getCheckBoxCommTrbl().isSelected());
        // 停電チェックボックスの選択状態
        newFilterObject.setPowerfail(getCheckBoxPowerfail().isSelected());
        // ENG故障チェックボックスの選択状態
        newFilterObject.setEngTrbl(getCheckBoxEngTrbl().isSelected());
        // 放電チェックボックスの選択状態
        newFilterObject.setDischarge(getCheckBoxDischarge().isSelected());
        // 試験チェックボックスの選択状態
        newFilterObject.setTest(getCheckBoxTest().isSelected());
        // 新設チェックボックスの選択状態
        newFilterObject.setNewT(getCheckBoxNewly().isSelected());
        // 診断チェックボックスの選択状態
        newFilterObject.setCheck(getCheckBoxCheck().isSelected());

        return newFilterObject;
    }

    /**
     * <p>[概 要] B系警報発生状況一覧（フィルタ）機能の初期表示を実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public void displayBkupAlarmGenSttnListFilter() {

        // 画面終了フラグを終了に設定
        setFrameEndFlag(true);

        // 警報キャッシュへ初期読み込みを行うスレッドを生成
        BkupAlarmGenSttnListFilterFrameInitThread thread =
            new BkupAlarmGenSttnListFilterFrameInitThread(this);
        // 警報キャッシュへ初期読み込みを行うスレッドを開始
        thread.start();
    }

    /**
     * <p>[概 要] B系警報発生状況一覧（フィルタ）テーブルを初期表示を実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newRowGroupList B系警報発生状況一覧（フィルタ）機能で使用する行グループリスト
     * @param newResponseMessage 発生状況一覧応答電文
     * @param newPriorityCode 優先されるキーのコード
     * @param newPriorityOrder 優先されるキーの昇順・降順条件
     */
    public void initDispTable(List newRowGroupList,
                               ICsMessage newResponseMessage,
                               String[] newPriorityCode,
                               boolean[] newPriorityOrder) {

        priorityCode = newPriorityCode;
        priorityOrder = newPriorityOrder;
        // ビル情報、設備情報更新
        setTableBillInfo(newRowGroupList, null);
        // テーブルの更新
        updBkupAlarmGenSttnListFilterTable(newRowGroupList, newResponseMessage);
    }

    /**
     * <p>[概 要] B系警報発生状況一覧（フィルタ）テーブルを初期ロードイベントを実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newRowGroupList B系警報発生状況一覧（フィルタ）機能で使用する行グループリスト
     * @param newResponseMessage 発生状況一覧応答電文
     */
    public void initLoadTable(List newRowGroupList, ICsMessage newResponseMessage) {

        // ビル情報、設備情報更新
        setTableBillInfo(newRowGroupList, null);
        // テーブルの更新
        updBkupAlarmGenSttnListFilterTable(newRowGroupList, newResponseMessage);
    }

    /**
     * <p>[概 要] B系警報発生状況一覧（フィルタ）テーブルを更新します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newRowGroupList    B系警報発生状況一覧（フィルタ）機能で使用する行グループリスト
     * @param newResponseMessage 発生状況一覧応答電文
     */
    private void updBkupAlarmGenSttnListFilterTable(List newRowGroupList, ICsMessage newResponseMessage) {

        // 発生状況一覧応答電文を取得
        GenSttnListRsltMsgBO responseMessage = (GenSttnListRsltMsgBO) newResponseMessage;

        // 発生状況一覧応答電文がある場合
        if (responseMessage != null) {

            // コンボボックスの更新
            updateComboBox(responseMessage);

            // フィルタ項目の再設定
            filterItemReset();
        }

        // 表示されているテーブル
        final BaseTable visibleTable;
        // バッファテーブル
        final BaseTable bufferTable;

        // B系警報発生状況一覧（フィルタ）テーブルが表示されている場合
        if (tableBkupAlarmGenSttnListFilter.isVisible()) {

            visibleTable = tableBkupAlarmGenSttnListFilter;
            bufferTable = bufferTableBkupAlarmGenSttnListFilter;
        } else {

            visibleTable = bufferTableBkupAlarmGenSttnListFilter;
            bufferTable = tableBkupAlarmGenSttnListFilter;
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
                    // スナップショットを取得
                    List rowGroupList = bufferTable.getSnapShotGroupRowList();
                    // フィルタ項目で入力した条件を元に表示・非表示を判定
                    filteringRowGroupList(rowGroupList);
                    // セルの表示・非表示処理
                    BkupAlarmGenSttnListFilterCellOnOff.setCellOnOff(rowGroupList);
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
     * <p>[概 要] 通信異常発生状況一覧（フィルタ）コンボボックスを更新します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newResponseMessage 発生状況一覧応答電文
     */
    private void updateComboBox(ICsMessage newResponseMessage) {

        GenSttnListRsltMsgBO response = (GenSttnListRsltMsgBO) newResponseMessage;

        // 県域・サービスセンタ・ビルコンボボックスを非活性に設定
        comboBoxPrefArea.setEnabled(false);
        comboBoxServCent.setEnabled(false);
        comboBoxBil.setEnabled(false);

        // エリア
        updateComboBoxArea(comboBoxArea, response.getArrayBlockList());
        // 県域
        updateComboBoxPrefArea(comboBoxPrefArea, response.getArrayKenikiList());
        // サービスセンタ
        updateComboBoxServCent(comboBoxServCent, response.getArrayScList());
        // ビル
        updateComboBoxBil(comboBoxBil, response.getArrayBilList());
        // 資産管理会社（ビル）
        updateComboBoxAsstBil(comboBoxAsstManageBil, response.getArrayBilAsstList());
        // 資産管理会社（設備）
        updateComboBoxAsstEquip(comboBoxAsstManageEquip, response.getArrayEquipAsstList());
    }

    /**
     * <p>[概 要] エリアコンボボックスを更新します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param comboBox コンボボックス
     * @param newList ブロック支店リスト情報
     */
    private void updateComboBoxArea(BaseComboBox comboBox, List newList) {

        comboBoxFlg = true;

        // アイテムの削除
        comboBox.removeAllBaseComboBoxItem();

        SitenListBO[] listBO = (SitenListBO[]) newList.toArray(new SitenListBO[0]);
        int length = listBO.length;

        // コンボボックスの一番上は表示無しのアイテムを設定
        GenSttnListFilterComboBoxItem item = new GenSttnListFilterComboBoxItem("",
                NullValueConstants.INT_NULL);
        comboBox.addBaseComboBoxItem(item);

        for (int i = 0; i < length; i++) {
            if (listBO[i] != null) {
                item = new GenSttnListFilterComboBoxItem(listBO[i].getSitenNm(), listBO[i].getSitenCd());
                comboBox.addBaseComboBoxItem(item);
            }
        }

        comboBoxFlg = false;
    }

    /**
     * <p>[概 要] 県域コンボボックスを更新します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param comboBox コンボボックス
     * @param newList 県域支店リスト情報
     */
    private void updateComboBoxPrefArea(BaseComboBox comboBox, List newList) {

        comboBoxFlg = true;

        // アイテムの削除
        comboBox.removeAllBaseComboBoxItem();

        PreregiListBO[] listBO = (PreregiListBO[]) newList.toArray(new PreregiListBO[0]);
        int length = listBO.length;

        // コンボボックスの一番上は表示無しのアイテムを設定
        GenSttnListFilterEigyoComboBoxItem item = new GenSttnListFilterEigyoComboBoxItem(null);
        comboBox.addBaseComboBoxItem(item);

        for (int i = 0; i < length; i++) {
            if (listBO[i] != null) {
                item = new GenSttnListFilterEigyoComboBoxItem(listBO[i]);
                comboBox.addBaseComboBoxItem(item);
            }
        }

        comboBoxFlg = false;
    }

    /**
     * <p>[概 要] サービスセンタコンボボックスを更新します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param comboBox コンボボックス
     * @param newList サービスセンタリスト情報
     */
    private void updateComboBoxServCent(BaseComboBox comboBox, List newList) {

        comboBoxFlg = true;

        // アイテムの削除
        comboBox.removeAllBaseComboBoxItem();

        ServcntListBO[] listBO = (ServcntListBO[]) newList.toArray(new ServcntListBO[0]);
        int length = listBO.length;

        // コンボボックスの一番上は表示無しのアイテムを設定
        GenSttnListFilterScComboBoxItem item = new GenSttnListFilterScComboBoxItem(null);
        comboBox.addBaseComboBoxItem(item);

        for (int i = 0; i < length; i++) {
            if (listBO[i] != null) {
                item = new GenSttnListFilterScComboBoxItem(listBO[i]);
                comboBox.addBaseComboBoxItem(item);
            }
        }

        comboBoxFlg = false;
    }

    /**
     * <p>[概 要] ビルコンボボックスを更新します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param comboBox コンボボックス
     * @param newList ビルリスト情報
     */
    private void updateComboBoxBil(BaseComboBox comboBox, List newList) {

        // アイテムの削除
        comboBox.removeAllBaseComboBoxItem();

        BilListBO[] listBO = (BilListBO[]) newList.toArray(new BilListBO[0]);
        int length = listBO.length;

        // コンボボックスの一番上は表示無しのアイテムを設定
        GenSttnListFilterBillComboBoxItem item = new GenSttnListFilterBillComboBoxItem(null);
        comboBox.addBaseComboBoxItem(item);

        for (int i = 0; i < length; i++) {
            if (listBO[i] != null) {
                item = new GenSttnListFilterBillComboBoxItem(listBO[i]);
                comboBox.addBaseComboBoxItem(item);
            }
        }
    }

    /**
     * <p>[概 要] 資産管理会社（ビル）コンボボックスを更新します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param comboBox 資産管理会社（ビル）コンボボックス
     * @param newList ブロック支店情報
     */
    private void updateComboBoxAsstBil(BaseComboBox comboBox, List newList) {

        // アイテムの削除
        comboBox.removeAllBaseComboBoxItem();

        BilAsstManageCoListBO[] listBO = (BilAsstManageCoListBO[]) newList
            .toArray(new BilAsstManageCoListBO[0]);
        int length = listBO.length;

        // コンボボックスの一番上は表示無しのアイテムを設定
        GenSttnListFilterComboBoxItem item = new GenSttnListFilterComboBoxItem("",
                NullValueConstants.INT_NULL);
        comboBox.addBaseComboBoxItem(item);

        for (int i = 0; i < length; i++) {
            if (listBO[i] != null) {
                item = new GenSttnListFilterComboBoxItem(listBO[i].getSisnkaiNm(),
                        listBO[i].getSisnkaiCd());
                comboBox.addBaseComboBoxItem(item);
            }
        }

    }

    /**
     * <p>[概 要] 資産管理会社（設備）コンボボックスを更新します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param comboBox 資産管理会社（ビル）コンボボックス
     * @param newList ブロック支店情報
     */
    private void updateComboBoxAsstEquip(BaseComboBox comboBox, List newList) {

        // アイテムの削除
        comboBox.removeAllBaseComboBoxItem();

        EquipAsstManageCoListBO[] listBO = (EquipAsstManageCoListBO[]) newList
            .toArray(new EquipAsstManageCoListBO[0]);
        int length = listBO.length;

        // コンボボックスの一番上は表示無しのアイテムを設定
        GenSttnListFilterComboBoxItem item = new GenSttnListFilterComboBoxItem("",
                NullValueConstants.INT_NULL);
        comboBox.addBaseComboBoxItem(item);

        for (int i = 0; i < length; i++) {
            if (listBO[i] != null) {
                item = new GenSttnListFilterComboBoxItem(listBO[i].getSisnkaiNm(),
                        listBO[i].getSisnkaiCd());
                comboBox.addBaseComboBoxItem(item);
            }
        }
    }

    /**
     * <p>[概 要] フィルタ項目を検索ボタン押下時の状態へ戻します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void filterItemReset() {

        // エリアの再選択
        int sitenCd = filterObject.getSelectedSitenCd();
        if (sitenCd != NullValueConstants.INT_NULL) {
            // 前回の選択状態を設定
            setComboBoxSelection(comboBoxArea, sitenCd);
        } else {
            // 前回の選択状態がない場合
            comboBoxArea.setSelectedIndex(0);
        }

        // 県域の再選択
        for (int i = 1; i < comboBoxPrefArea.getItemCount(); i++) {
            GenSttnListFilterEigyoComboBoxItem item =
                (GenSttnListFilterEigyoComboBoxItem) comboBoxPrefArea.getItemAt(i);
            if (item.getPreregiListBO().getEigyoCd() == filterObject.getSelectedEigyoCd()) {
                comboBoxPrefArea.setSelectedIndex(i);
                break;
            }
        }

        // サービスセンタの再選択
        for (int i = 1; i < comboBoxServCent.getItemCount(); i++) {
            GenSttnListFilterScComboBoxItem item =
                (GenSttnListFilterScComboBoxItem) comboBoxServCent.getItemAt(i);
            if (item.getServcntListBO().getScCd() == filterObject.getSelectedScCd()) {
                comboBoxServCent.setSelectedIndex(i);
                break;
            }
        }

        // ビルの再選択
        for (int i = 1; i < comboBoxBil.getItemCount(); i++) {
            GenSttnListFilterBillComboBoxItem item =
                (GenSttnListFilterBillComboBoxItem) comboBoxBil.getItemAt(i);
            if (item.getBilListBO().getBillId().equals(filterObject.getSelectedBillId())) {
                comboBoxBil.setSelectedIndex(i);
                break;
            }
        }

        // 資産管理会社（ビル）の再選択
        int bilSisnkaiCd = filterObject.getSelectedBillSisnkaiCd();
        if (bilSisnkaiCd != NullValueConstants.INT_NULL) {
            // 前回の選択状態を設定
            setComboBoxSelection(comboBoxAsstManageBil, bilSisnkaiCd);
        } else {
            // 前回の選択状態がない場合
            comboBoxAsstManageBil.setSelectedIndex(0);
        }

        // 資産管理会社（設備）の再選択
        int equipSisnkaiCd = filterObject.getSelectedEquipSisnkaiCd();
        if (equipSisnkaiCd != NullValueConstants.INT_NULL) {
            // 前回の選択状態を設定
            setComboBoxSelection(comboBoxAsstManageEquip, equipSisnkaiCd);
        } else {
            // 前回の選択状態がない場合
            comboBoxAsstManageEquip.setSelectedIndex(0);
        }

        if (!filterObject.isInitFlg()) {
            // MJ
            checkBoxMJ.setSelected(filterObject.isMj());
            // MN
            checkBoxMN.setSelected(filterObject.isMn());
            // 通信異常
            checkBoxCommTrbl.setSelected(filterObject.isCommTrbl());
        }
    }

    /**
     * <p>[概 要] コンボボックスへ指定されたコードを持つアイテムを選択状態にします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param comboBox コンボボックス
     * @param code 指定されたコード
     * @return 選択状態のアイテムのコード
     */
    private static int setComboBoxSelection(BaseComboBox comboBox, int code) {

        int length = comboBox.getItemCount();
        for (int i = 0; i < length; i++) {

            GenSttnListFilterComboBoxItem item = (GenSttnListFilterComboBoxItem) comboBox
                .getItemAt(i);
            if (item != null) {
                if (item.getIntCode() == code) {
                    comboBox.setSelectedIndex(i);
                    return code;
                }
            }
        }
        if (0 < length) {
            comboBox.setSelectedIndex(0);
        }
        return NullValueConstants.INT_NULL;
    }

    /**
     * <p>[概 要] B系警報発生状況一覧（フィルタ）テーブルを並べ替えます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newRowGroupList B系警報発生状況一覧（フィルタ）機能で使用する行グループリスト
     */
    public void sortBkupAlarmGenSttnListFilterTable(List newRowGroupList) {

        // 表示されているテーブル
        final BaseTable visibleTable;
        // バッファテーブル
        final BaseTable bufferTable;

        // B系警報発生状況一覧（フィルタ）テーブルが表示されている場合
        if (tableBkupAlarmGenSttnListFilter.isVisible()) {

            visibleTable = tableBkupAlarmGenSttnListFilter;
            bufferTable = bufferTableBkupAlarmGenSttnListFilter;
        } else {

            visibleTable = bufferTableBkupAlarmGenSttnListFilter;
            bufferTable = tableBkupAlarmGenSttnListFilter;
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

        // 監視画面管理のインスタンスを取得
        MonitoringScreenManager manager = MonitoringScreenManager.getInstance();

        // 監視画面管理よりB系警報発生状況一覧（フィルタ）画面を削除
        MonitoringScreenManager.getInstance().removeAlarmListener(FUNCTION_ID);
        // 監視画面管理にB系警報発生状況一覧画面が登録されている場合
        if (manager.isValid(BkupAlarmGenSttnListCL.FUNCTION_ID)) {
            // B系警報発生状況一覧画面のフィルタボタンを活性化または非活性化に設定
            manager.setEnabledFilterButton(BkupAlarmGenSttnListCL.FUNCTION_ID);
        }

        // メニューインジケータへB系警報発生状況一覧画面が閉じられたことを通知
        MenuIndicatorCL.getInstance().menuReturn(FUNCTION_ID);
        // フレームを破棄
        dispose();
    }

    /**
     * <p>[概 要] 現在B系警報発生状況一覧（フィルタ）機能の画面に表示されているテーブルを返します。</p>
     * <p>[詳 細] ダブルバッファリングされたテーブルのうち、このメソッドが呼び出された
     *            時点でB系警報発生状況一覧（フィルタ）機能の画面に表示されているテーブルを返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 現在B系警報発生状況一覧（フィルタ）機能の画面に表示されているテーブル
     */
    public BaseTable getVisibleTable() {

        // B系警報発生状況一覧（フィルタ）テーブルが表示されている場合
        if (tableBkupAlarmGenSttnListFilter.isVisible()) {
            return tableBkupAlarmGenSttnListFilter;
        } else {
            return bufferTableBkupAlarmGenSttnListFilter;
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

        // 故障発生状況一覧（フィルタ）テーブルが表示されている場合
        if (tableBkupAlarmGenSttnListFilter.isVisible()) {

            visibleTable = tableBkupAlarmGenSttnListFilter;
            bufferTable = bufferTableBkupAlarmGenSttnListFilter;
        } else {

            visibleTable = bufferTableBkupAlarmGenSttnListFilter;
            bufferTable = tableBkupAlarmGenSttnListFilter;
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

            //v3_1-43 追加開始
            if (MHH.isDebug()) {
                MHH.debug("ダブルバッファリングしない(フィルタ)");
            }
            //v3_1-43 追加終了
            for (int i = 0; i < event.length; i++) {

                monitoringEventDispatched(event[i]);
            }
            // ボタンを活性化または非活性化
            doEnabledButton();
            return;
        }
        //v3_1-43 追加開始
        if (MHH.isDebug()) {
            MHH.debug("ダブルバッファリングする(フィルタ)");
        }
        //v3_1-43 追加終了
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
            //v3_1-43 変更開始
            //snapShot = GenSttnListSystemDefaultSorter.sortSystemdefault(snapShot);
            snapShot = GenSttnListSystemDefaultSorter.sortSystemBkupAlarm(snapShot);
            //v3_1-43 変更終了
        } else {

            // 並べ替え条件がこの画面に適応されている場合
            Collections.sort(snapShot, new GenSttnListComparator(priorityCode, priorityOrder));
        }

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
                    List rowGroupList = bufferTable.getSnapShotGroupRowList();
                    // フィルタリング処理
                    filteringRowGroupList(rowGroupList);
                    // セル表示・非表示設定
                    BkupAlarmGenSttnListFilterCellOnOff.setCellOnOff(rowGroupList);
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

        // B系警報発生状況一覧（フィルタ）テーブルの並べ替えを非同期で行う為のスレッドを生成
        BkupAlarmGenSttnListFilterTableSortThread thread = new BkupAlarmGenSttnListFilterTableSortThread(
                this, priorityCode, priorityOrder);

        // B系警報発生状況一覧（フィルタ）テーブルの並べ替えを非同期で行う為のスレッドを開始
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

        // B系警報発生状況一覧（フィルタ）テーブルの更新処理を非同期で行う為のスレッドを生成
        BkupAlarmGenSttnListFilterTableUpdThread thread = new BkupAlarmGenSttnListFilterTableUpdThread(
                this, priorityCode, priorityOrder);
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
        // B系警報発生状況一覧（フィルタ）機能で使用する警報情報リスト
        List alarmInfoList = null;

        // CWK2-0305 SI4 修正開始
        // 表示されているテーブルを取得
        //BaseTable visibleTable = getVisibleTable();
        final BaseTable visibleTable = getVisibleTable();
        // CWK2-0305 SI4 修正終了

        // B系警報発生状況一覧（フィルタ）機能で使用する警報キャッシュの参照処理のオブジェクトを生成
        BkupAlarmGenSttnListFilterCacheReader reader = new BkupAlarmGenSttnListFilterCacheReader();
        // 警報キャッシュマネージャを取得
        AlarmCacheManager manager = AlarmCacheManager.getInstance();
        // 警報キャッシュの参照処理を実行
        alarmInfoList = (List) manager.readCache(reader, readHelper);

        // CWK2-0305 SI4 修正開始
        // 表示されているテーブルより行グループリストを取得
        //List rowGroupList = visibleTable.getSnapShotGroupRowList();
        final List rowGroupList = visibleTable.getSnapShotGroupRowList();
        // CWK2-0305 SI4 修正終了

        // B系警報発生状況一覧（フィルタ）機能で使用する警報情報
        BkupAlarmGenSttnListFilterAlarmInfo alarmInfo;

        // 並べ替え条件が変更されていない場合
        if (priorityCode[0] == LIST_ITEM_VALUE[0][1]
            && priorityCode[1] == LIST_ITEM_VALUE[0][1]
            && priorityCode[2] == LIST_ITEM_VALUE[0][1]) {

            int alarmInfoListCount = alarmInfoList.size();
            for (int i = 0; i < alarmInfoListCount; i++) {

                // 警報情報リストより警報情報を取得
                alarmInfo = (BkupAlarmGenSttnListFilterAlarmInfo) alarmInfoList.get(i);

                // 発生・復旧識別が「発生」及び発生中画面表示フラグが「表示」の場合
                if (alarmInfo.getGenRestDisting() == GenRestDistingConstants.GENERATING
                    && alarmInfo.getUdgenScrDispFlg() == UdgenScrDispFlgConstants.DISP_YES) {

                    // 警報ID一致フラグ
                    boolean genidChkFlg = false;

                    int rowGroupListCount = rowGroupList.size();
                    for (int j = 0; j < rowGroupListCount; j++) {

                        // 行グループリストより行グループを取得
                        BkupAlarmGenSttnListFilterRowGroup rowGroup =
                            (BkupAlarmGenSttnListFilterRowGroup) rowGroupList.get(j);

                        // 発生警報IDが一致した場合
                        if (alarmInfo.getGenId() == rowGroup.getAlarmInfo().getGenId()) {

                            genidChkFlg = true;
                            break;
                        }
                    }

                    // 警報ID一致フラグが一致しなかった場合
                    if (!genidChkFlg) {

                        // CWK2-0305 SI4 修正開始
                        //// 警報情報より行グループを生成
                        //BkupAlarmGenSttnListFilterRowGroup rowGroup =
                        //    new BkupAlarmGenSttnListFilterRowGroup(this, alarmInfo);
                        //// 追加する行グループの位置を取得
                        //int rowIndex = GenSttnListSystemDefaultSorter.getIndex(rowGroupList, alarmInfo) + 1;

                        // 警報情報より行グループを生成
                        final BkupAlarmGenSttnListFilterRowGroup rowGroup
                            = new BkupAlarmGenSttnListFilterRowGroup(this, alarmInfo);
                        // 追加する行グループの位置を取得
                        //v3_1-43 変更開始
                        //final int rowIndex = GenSttnListSystemDefaultSorter.getIndex(rowGroupList, alarmInfo) + 1;
                        final int rowIndex = GenSttnListSystemDefaultSorter.
                            getIndexBkupSyssortNoDbBuf(rowGroupList, alarmInfo) + 1;
                        //v3_1-43 変更終了
                        // CWK2-0305 SI4 修正終了

                        // 行グループリストの指定位置に行グループを追加
                        rowGroupList.add(rowIndex, rowGroup);

                        // CWK2-0305 SI4 修正開始
                        //// フィルタ条件表示・非表示設定
                        //filteringRowGroup(rowGroup);
                        //// 行グループリストの指定位置に行を追加した場合の表示・非表示を設定
                        //BkupAlarmGenSttnListFilterCellOnOff.setInsertRowGroupCellOnOff(rowGroupList, rowIndex);
                        //// 表示されているテーブルの指定位置に行グループを挿入
                        //visibleTable.insertTableRowGroup(rowGroup, rowIndex);

                        try {
                            // AWTイベントディスパッチスレッドで非同期的に実行
                            SwingUtilities.invokeAndWait(new Runnable() {
                                public void run() {
                                    // 表示されているテーブルの指定位置に行グループを挿入
                                    visibleTable.insertTableRowGroup(rowGroup, rowIndex);
                                    // フィルタ条件表示・非表示設定
                                    filteringRowGroup(rowGroup);
                                    // 行グループリストの指定位置に行を追加した場合の表示・非表示を設定
                                    BkupAlarmGenSttnListFilterCellOnOff
                                        .setInsertRowGroupCellOnOff(rowGroupList, rowIndex);
                                }
                            });
                        } catch (InterruptedException e) {
                            // 対応する必要はありません
                        } catch (InvocationTargetException e) {
                            // 対応する必要はありません
                        }
                        // CWK2-0305 SI4 修正終了
                    }

                // 発生・復旧識別が「発生・復旧」の場合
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
                        BkupAlarmGenSttnListFilterRowGroup rowGroup
                            = (BkupAlarmGenSttnListFilterRowGroup) rowGroupList.get(j);

                        //v3_1-43 変更開始
                        // 発生警報IDが一致した場合
                        //if (alarmInfo.getGenId() == rowGroup.getAlarmInfo().getGenId()) {
                        //
                        //    // 行グループリストより行グループを削除
                        //    IBaseTableRowGroup removeTarget = (IBaseTableRowGroup) rowGroupList.remove(j);
                        //    // 行グループリストの指定位置の行を削除した場合の表示・非表示を設定
                        //    BkupAlarmGenSttnListFilterCellOnOff.setDeleteRowGroupCellOnOff(rowGroupList, j);
                        //    // 表示されているテーブルより行グループを削除
                        //    visibleTable.removeTableRowGroup(removeTarget);
                        //    // 以降の処理は不要
                        //    break;
                        //}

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

                    }

                    //v3_1-43 追加開始
                    try {
                        final int rangeCountF = rangeCount;
                        final int removeStartPositionF = removeStartPosition;
                        final int bkupCountF = bkupCount;
                        final ArrayList sortRowGroupListF = new ArrayList(sortRowGroupList);
                        final BkupAlarmGenSttnListFilterAlarmInfo alarmInfoF = alarmInfo;

                        // AWTイベントディスパッチスレッドで非同期的に実行
                        SwingUtilities.invokeAndWait(new Runnable() {
                            public void run() {

                                // 指定範囲行分削除する
                                removeRangeRowGroup(rowGroupList, visibleTable, rangeCountF, removeStartPositionF);

                                // 挿入位置のインデックスを決定します
                                int insertIndex =  GenSttnListSystemDefaultSorter.getInsertIndex(
                                        rowGroupList, sortRowGroupListF);

                                //警報情報のＭ系異常中フラグが０の場合
                                if (alarmInfoF.getNewestMTroublecFlg() == MainDuringTrblFlagConstants.NORMAL) {
                                    //画面のＢ系警報件数を足します
                                    insertIndex = insertIndex + bkupCountF;
                                }

                                //ビルのグループを挿入する位置を決定し、そこへ行を挿入します
                                insertSortRowGroup(sortRowGroupListF, rowGroupList, visibleTable, insertIndex);

                            }
                        });

                    } catch (InterruptedException ex) {
                        // 対応する必要はありません
                    } catch (InvocationTargetException ex) {
                        // 対応する必要はありません
                    }

                    //v3_1-43 追加終了
                }
            }

        // 並べ替え条件が変更されている場合
        } else {

            // ソート用比較オブジェクトを設定
            visibleTable.setComparator(new GenSttnListComparator(priorityCode, priorityOrder));

            int alarmInfoListCount = alarmInfoList.size();
            for (int i = 0; i < alarmInfoListCount; i++) {

                // 警報情報リストより警報情報を取得
                alarmInfo = (BkupAlarmGenSttnListFilterAlarmInfo) alarmInfoList.get(i);

                // 発生・復旧識別が「発生」及び発生中画面表示フラグが「表示」の場合
                if (alarmInfo.getGenRestDisting() == GenRestDistingConstants.GENERATING
                    && alarmInfo.getUdgenScrDispFlg() == UdgenScrDispFlgConstants.DISP_YES) {

                    // 警報ID一致フラグ
                    boolean genIdChkFlg = false;

                    int rowGroupListCount = rowGroupList.size();
                    for (int j = 0; j < rowGroupListCount; j++) {

                        // 行グループリストより行グループを取得
                        BkupAlarmGenSttnListFilterRowGroup rowGroup
                            = (BkupAlarmGenSttnListFilterRowGroup) rowGroupList.get(j);

                        // 発生警報IDが一致した場合
                        if (alarmInfo.getGenId() == rowGroup.getAlarmInfo().getGenId()) {

                            genIdChkFlg = true;
                            break;
                        }
                    }

                    // 警報ID一致フラグが一致しなかった場合
                    if (!genIdChkFlg) {

                        // CWK2-0305 SI4 修正開始
                        // 警報情報より行グループを生成
                        //BkupAlarmGenSttnListFilterRowGroup rowGroup =
                        //    new BkupAlarmGenSttnListFilterRowGroup(this, alarmInfo);
                        //// 追加する行グループの位置を取得
                        //int rowIndex = visibleTable.getComparedTableRowIndex(rowGroup);

                        final BkupAlarmGenSttnListFilterRowGroup rowGroup =
                            new BkupAlarmGenSttnListFilterRowGroup(this, alarmInfo);
                        // 追加する行グループの位置を取得
                        final int rowIndex = visibleTable.getComparedTableRowIndex(rowGroup);
                        // CWK2-0305 SI4 修正終了

                        // 行グループリストの指定位置に行グループを追加
                        rowGroupList.add(rowIndex, rowGroup);

                        // CWK2-0305 SI4 修正開始
                        //// フィルタ条件表示・非表示設定
                        //filteringRowGroup(rowGroup);
                        //// 行グループリストの指定位置に行を追加した場合の表示・非表示を設定
                        //BkupAlarmGenSttnListFilterCellOnOff.setInsertRowGroupCellOnOff(rowGroupList, rowIndex);
                        //// 表示されているテーブルの指定位置に行グループを挿入
                        //visibleTable.insertTableRowGroup(rowGroup, rowIndex);

                        try {
                            // AWTイベントディスパッチスレッドで非同期的に実行
                            SwingUtilities.invokeAndWait(new Runnable() {
                                public void run() {
                                    // 表示されているテーブルの指定位置に行グループを挿入
                                    visibleTable.insertTableRowGroup(rowGroup, rowIndex);
                                    // フィルタ条件表示・非表示設定
                                    filteringRowGroup(rowGroup);
                                    // 行グループリストの指定位置に行を追加した場合の表示・非表示を設定
                                    BkupAlarmGenSttnListFilterCellOnOff
                                        .setInsertRowGroupCellOnOff(rowGroupList, rowIndex);
                                }
                            });
                        } catch (InterruptedException e) {
                            // 対応する必要はありません
                        } catch (InvocationTargetException e) {
                            // 対応する必要はありません
                        }
                        // CWK2-0305 SI4 修正終了
                    }

                // 発生・復旧識別が「発生・復旧」の場合
                } else if (alarmInfo.getGenRestDisting() == GenRestDistingConstants.GEN_AND_REST) {

                    for (int j = 0; j < rowGroupList.size(); j++) {

                        // 行グループリストより行グループを取得
                        BkupAlarmGenSttnListFilterRowGroup rowGroup =
                            (BkupAlarmGenSttnListFilterRowGroup) rowGroupList.get(j);

                        // 発生警報IDが一致した場合
                        if (alarmInfo.getGenId() == rowGroup.getAlarmInfo().getGenId()) {

                            // 行グループリストより行グループを削除
                            IBaseTableRowGroup removeTarget = (IBaseTableRowGroup) rowGroupList.remove(j);
                            // 行グループリストの指定位置の行を削除した場合の表示・非表示を設定
                            BkupAlarmGenSttnListFilterCellOnOff.setDeleteRowGroupCellOnOff(rowGroupList, j);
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
                    (BkupAlarmGenSttnListFilterRowGroup) rowGroupList.get(i), readHelper)) {

                // 行グループリストより行グループを削除
                IBaseTableRowGroup removeTarget = (IBaseTableRowGroup) rowGroupList.remove(i);
                // 行グループリストの指定位置の行を削除した場合の表示・非表示を設定
                BkupAlarmGenSttnListFilterCellOnOff.setDeleteRowGroupCellOnOff(rowGroupList, i);
                // 表示されているテーブルより行グループを削除
                visibleTable.removeTableRowGroup(removeTarget);
            }
        }

        // CWK2-0305 SI4 修正開始
        //// 表示されているテーブルより行グループリストを取得
        //rowGroupList = visibleTable.getSnapShotGroupRowList();
        //// 同じビルの警報情報をすべて更新
        //setTableBillInfo(rowGroupList, readHelper);

        // 同じビルの警報情報をすべて更新
        setTableBillInfo(visibleTable.getSnapShotGroupRowList(), readHelper);
        // CWK2-0305 SI4 修正終了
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
            MHH.debug("非同期警報受信イベント（ダブルバッファ）処理開始");
        }
        // B系警報発生状況一覧（フィルタ）機能で使用する警報情報リスト
        List alarmInfoList = null;
        // B系警報発生状況一覧（フィルタ）機能で使用する警報キャッシュの参照処理のオブジェクトを生成
        BkupAlarmGenSttnListFilterCacheReader reader = new BkupAlarmGenSttnListFilterCacheReader();
        // 警報キャッシュマネージャを取得
        AlarmCacheManager manager = AlarmCacheManager.getInstance();
        // 警報キャッシュの参照処理を実行
        alarmInfoList = (List) manager.readCache(reader, readHelper);
        // B系警報発生状況一覧（フィルタ）機能で使用する警報情報
        BkupAlarmGenSttnListFilterAlarmInfo alarmInfo;

        int alarmInfoListCount = alarmInfoList.size();
        for (int i = 0; i < alarmInfoListCount; i++) {

            // 警報情報リストより警報情報を取得
            alarmInfo = (BkupAlarmGenSttnListFilterAlarmInfo) alarmInfoList.get(i);

            // 発生・復旧識別が「発生」及び発生中画面表示フラグが「表示」の場合
            if (alarmInfo.getGenRestDisting() == GenRestDistingConstants.GENERATING
                && alarmInfo.getUdgenScrDispFlg() == UdgenScrDispFlgConstants.DISP_YES) {

                // 警報ID一致フラグ
                boolean genidChkFlg = false;

                int rowGroupListCount = rowGroupList.size();
                for (int j = 0; j < rowGroupListCount; j++) {

                    // 行グループリストより行グループを取得
                    BkupAlarmGenSttnListFilterRowGroup rowGroup
                        = (BkupAlarmGenSttnListFilterRowGroup) rowGroupList.get(j);

                    // 発生警報IDが一致した場合
                    if (alarmInfo.getGenId() == rowGroup.getAlarmInfo().getGenId()) {

                        // 行グループリストの指定位置に行グループを更新
                        rowGroupList.set(j, new BkupAlarmGenSttnListFilterRowGroup(this, alarmInfo));
                        genidChkFlg = true;
                        break;
                    }
                }

                // 警報ID一致フラグが一致しなかった場合
                if (!genidChkFlg) {

                    // 行グループリストに行グループを追加
                    rowGroupList.add(new BkupAlarmGenSttnListFilterRowGroup(this, alarmInfo));
                }

            // 発生・復旧識別が「発生・復旧」の場合
            } else if (alarmInfo.getGenRestDisting() == GenRestDistingConstants.GEN_AND_REST) {

                int rowGroupListCount = rowGroupList.size();
                for (int j = 0; j < rowGroupListCount; j++) {

                    // 行グループリストより行グループを取得
                    BkupAlarmGenSttnListFilterRowGroup rowGroup
                        = (BkupAlarmGenSttnListFilterRowGroup) rowGroupList.get(j);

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
                    (BkupAlarmGenSttnListFilterRowGroup) rowGroupList.get(i), readHelper)) {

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
        // B系警報発生状況一覧（フィルタ）機能で使用する警報情報リスト
        List alarmInfoList = null;

        // CWK2-0305 SI4 修正開始
        // 表示されているテーブルを取得
        //BaseTable visibleTable = getVisibleTable();
        final BaseTable visibleTable = getVisibleTable();
        // CWK2-0305 SI4 修正終了

        // B系警報発生状況一覧（フィルタ）機能で使用する警報キャッシュの参照処理のオブジェクトを生成
        BkupAlarmGenSttnListFilterCacheReader reader = new BkupAlarmGenSttnListFilterCacheReader();
        // 警報キャッシュマネージャを取得
        AlarmCacheManager manager = AlarmCacheManager.getInstance();
        // 状態変化受信警報キャッシュの参照処理を実行
        alarmInfoList = (List) manager.readCache(reader, readHelper);

        // CWK2-0305 SI4 修正開始
        // 表示されているテーブルより行グループリストを取得
        //List rowGroupList = visibleTable.getSnapShotGroupRowList();
        final List rowGroupList = visibleTable.getSnapShotGroupRowList();
        // CWK2-0305 SI4 修正終了

        // B系警報発生状況一覧（フィルタ）機能で使用する警報情報
        BkupAlarmGenSttnListFilterAlarmInfo alarmInfo;

        // ソート用比較オブジェクトを設定
        visibleTable.setComparator(new GenSttnListComparator(priorityCode, priorityOrder));

        int alarmInfoListCount = alarmInfoList.size();
        for (int i = 0; i < alarmInfoListCount; i++) {

            // 警報情報リストより警報情報を取得
            alarmInfo = (BkupAlarmGenSttnListFilterAlarmInfo) alarmInfoList.get(i);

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

                        // CWK2-0305 SI4 修正開始
                        // 警報情報より行グループを生成
                        //BkupAlarmGenSttnListFilterRowGroup rowGroup = new BkupAlarmGenSttnListFilterRowGroup(
                        //        this, alarmInfo);
                        final BkupAlarmGenSttnListFilterRowGroup rowGroup
                            = new BkupAlarmGenSttnListFilterRowGroup(this, alarmInfo);
                        // CWK2-0305 SI4 修正終了

                        // 並べ替え条件が変更されていない場合
                        if (priorityCode[0] == BkupAlarmGenSttnListFilterCL.LIST_ITEM_VALUE[0][1]
                            && priorityCode[1] == BkupAlarmGenSttnListFilterCL.LIST_ITEM_VALUE[0][1]
                            && priorityCode[2] == BkupAlarmGenSttnListFilterCL.LIST_ITEM_VALUE[0][1]
                            && priorityCode[3] == BkupAlarmGenSttnListFilterCL.LIST_ITEM_VALUE[0][1]) {

                            // CWK2-0305 SI4 修正開始
                            // 追加する行グループの位置を取得
                            //int rowIndex = GenSttnListSystemDefaultSorter.getIndex(rowGroupList, alarmInfo) + 1;
                            //v3_1-43 変更開始
                            //final int rowIndex = GenSttnListSystemDefaultSorter.getIndex(rowGroupList, alarmInfo) + 1;
                            // CWK2-0305 SI4 修正終了
                            final int rowIndex = GenSttnListSystemDefaultSorter.
                                getIndexBkupSyssortNoDbBuf(rowGroupList, alarmInfo) + 1;
                            //v3_1-43 変更終了
                            // 行グループリストの指定位置に行グループを追加
                            rowGroupList.add(rowIndex, rowGroup);

                            // CWK2-0305 SI4 修正開始
                            //// フィルタ条件表示・非表示設定
                            //filteringRowGroup(rowGroup);
                            //// 行グループリストの指定位置に行を追加した場合の表示・非表示を設定
                            //BkupAlarmGenSttnListFilterCellOnOff.setInsertRowGroupCellOnOff(rowGroupList, rowIndex);
                            //// 表示されているテーブルの指定位置に行グループを挿入
                            //visibleTable.insertTableRowGroup(rowGroup, rowIndex);

                            try {
                                // AWTイベントディスパッチスレッドで非同期的に実行
                                SwingUtilities.invokeAndWait(new Runnable() {
                                    public void run() {
                                        // 表示されているテーブルの指定位置に行グループを挿入
                                        visibleTable.insertTableRowGroup(rowGroup, rowIndex);
                                        // フィルタ条件表示・非表示設定
                                        filteringRowGroup(rowGroup);
                                        // 行グループリストの指定位置に行を追加した場合の表示・非表示を設定
                                        BkupAlarmGenSttnListFilterCellOnOff
                                            .setInsertRowGroupCellOnOff(rowGroupList, rowIndex);
                                    }
                                });
                            } catch (InterruptedException e) {
                                // 対応する必要はありません
                            } catch (InvocationTargetException e) {
                                // 対応する必要はありません
                            }
                            // CWK2-0305 SI4 修正終了
                        } else {

                            // CWK2-0305 SI4 修正開始
                            // 追加する行グループの位置を取得
                            //int rowIndex = visibleTable.getComparedTableRowIndex(rowGroup);
                            final int rowIndex = visibleTable.getComparedTableRowIndex(rowGroup);
                            // CWK2-0305 SI4 修正終了

                            // 行グループリストの指定位置に行グループを追加
                            rowGroupList.add(rowIndex, rowGroup);

                            // CWK2-0305 SI4 修正開始
                            //// フィルタ条件表示・非表示設定
                            //filteringRowGroup(rowGroup);
                            //// 行グループリストの指定位置に行を追加した場合の表示・非表示を設定
                            //BkupAlarmGenSttnListFilterCellOnOff.setInsertRowGroupCellOnOff(rowGroupList, rowIndex);
                            //// 表示されているテーブルの指定位置に行グループを挿入
                            //visibleTable.insertTableRowGroup(rowGroup, rowIndex);

                            try {
                                // AWTイベントディスパッチスレッドで非同期的に実行
                                SwingUtilities.invokeAndWait(new Runnable() {
                                    public void run() {
                                        // 表示されているテーブルの指定位置に行グループを挿入
                                        visibleTable.insertTableRowGroup(rowGroup, rowIndex);
                                        // フィルタ条件表示・非表示設定
                                        filteringRowGroup(rowGroup);
                                        // 行グループリストの指定位置に行を追加した場合の表示・非表示を設定
                                        BkupAlarmGenSttnListFilterCellOnOff
                                            .setInsertRowGroupCellOnOff(rowGroupList, rowIndex);
                                    }
                                });
                            } catch (InterruptedException e) {
                                // 対応する必要はありません
                            } catch (InvocationTargetException e) {
                                // 対応する必要はありません
                            }
                            // CWK2-0305 SI4 修正終了
                        }
                    }
                    break;
                }

                // 行グループリストより行グループを取得
                BkupAlarmGenSttnListFilterRowGroup rowGroup =
                    (BkupAlarmGenSttnListFilterRowGroup) rowGroupList.get(j);

                // 発生警報IDが一致した場合
                if (alarmInfo.getGenId() ==  rowGroup.getAlarmInfo().getGenId()) {

                    // 発生・復旧識別が「発生」及び発生中画面表示フラグが「表示」の場合
                    if (alarmInfo.getGenRestDisting() == GenRestDistingConstants.GENERATING
                        && alarmInfo.getUdgenScrDispFlg() == UdgenScrDispFlgConstants.DISP_YES) {

                        //v3_1-43 追加開始
                        // 並べ替え条件が変更されていない場合
                        if (priorityCode[0].equals(LIST_ITEM_VALUE[0][1])
                            && priorityCode[1].equals(LIST_ITEM_VALUE[0][1])
                            && priorityCode[2].equals(LIST_ITEM_VALUE[0][1])) {
                            //v3_1-43 追加終了

                            //v3_1-43 更新開始
                            // 行グループより1行目の行を取得
                            //FirstTableRow firstRow = (FirstTableRow) rowGroup.getTableRow(
                            //        GenSttnRowGroupConstants.FIRST_TABLE_ROW);

                            // マスク情報(多発)を設定
                            //firstRow.setMaskMany(alarmInfo.getTableNewestManyMaskFlg());

                            // 行グループ内の警報情報の最新多発警報マスク中フラグを設定
                            //rowGroup.getAlarmInfo().setNewestManyMaskFlg(alarmInfo.getNewestManyMaskFlg());

                            // 行グループリストの指定位置の行グループを更新
                            //rowGroupList.set(j, rowGroup);

                            isGenAndPriorityCdNotChg = true;
                            //v3_1-43 更新終了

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

                            //多発マスク中フラグ：１またはＭ系異常中フラグ：２の場合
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
                                //多発マスク中フラグ：１またはＭ系異常中フラグ：２以外の場合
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
                            BkupAlarmGenSttnListFilterCellOnOff.setInsertRowGroupCellOnOff(rowGroupList, i);
                        }
                        //v3_1-43 追加終了


                    } else if (alarmInfo.getGenRestDisting() == GenRestDistingConstants.GEN_AND_REST) {

                        // 行グループリストより行グループを削除
                        IBaseTableRowGroup removeTarget = (IBaseTableRowGroup) rowGroupList.remove(j);
                        // 行グループリストの指定位置の行を削除した場合の表示・非表示を設定
                        BkupAlarmGenSttnListFilterCellOnOff.setDeleteRowGroupCellOnOff(rowGroupList, j);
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
                BkupAlarmGenSttnListFilterRowGroup newRowGroup
                = new BkupAlarmGenSttnListFilterRowGroup(this, alarmInfo);

                //Ｍ系異常中フラグの状態変化が２⇒２、もしくは０⇒０の場合の処理
                for (j = 0; j < rowGroupList.size(); j++) {

                    //画面の行グループを一件取得
                    BkupAlarmGenSttnListFilterRowGroup rowGroup
                        = (BkupAlarmGenSttnListFilterRowGroup) rowGroupList.get(j);

                    //Ｍ系異常中フラグと発生警報IDが一致する場合
                    if (alarmInfo.getNewestMTroublecFlg() == rowGroup.getAlarmInfo().getNewestMTroublecFlg()
                         && alarmInfo.getGenId() == rowGroup.getAlarmInfo().getGenId()) {

                        //画面の行グループを更新
                        rowGroupList.set(j, newRowGroup);

                        //テーブルを1行更新します
                        updateBaseTable(rowGroupList, visibleTable, newRowGroup, j);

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

                    BkupAlarmGenSttnListFilterRowGroup rowGroup
                        = (BkupAlarmGenSttnListFilterRowGroup) rowGroupList.get(j);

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

                    //Ｍ系異常中フラグ、ビルＩＤが一致しない場合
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
                    final BkupAlarmGenSttnListFilterAlarmInfo alarmInfoF = alarmInfo;
                    final List sortRowGroupListF = new ArrayList(sortRowGroupList);
                    final List otherBillRowGroupListF = new ArrayList(otherBillRowGroupList);

                    final BkupAlarmGenSttnListFilterRowGroup newRowGroupF = newRowGroup;

                    // AWTイベントディスパッチスレッドで非同期的に実行
                    SwingUtilities.invokeAndWait(new Runnable() {
                        public void run() {
                            //指定した範囲の行グループを削除
                            removeRangeRowGroup(rowGroupList, visibleTable, rangeCountF, removeStartPositionF);

                            List sortRowGroupListWk = sortRowGroupListF;
                            //警報情報のＭ系異常中フラグ：の場合
                            if (alarmInfoF.getNewestMTroublecFlg() == MainDuringTrblFlagConstants.NORMAL) {

                                //ソートの前に警報情報を追加する
                                sortRowGroupListWk.add(newRowGroupF);
                            }
                            //並べ替え処理へ渡すリストが1件より多い場合
                            if (sortRowGroupListWk.size() > 1) {

                                //システムデフォルトソートで並び替える。
                                sortRowGroupListWk = GenSttnListSystemDefaultSorter.sortSystemdefault(
                                        sortRowGroupListWk);
                            }

                            // 挿入位置のインデックスを決定します。
                            int insertIndex = GenSttnListSystemDefaultSorter.getInsertIndex(
                                    otherBillRowGroupListF, sortRowGroupListWk);
                            //ソートしたビルの挿入位置を決め(さらにＢ系の件数を加算して)、そこへ挿入します
                            insertSortRowGroup(sortRowGroupListWk, rowGroupList,
                                    visibleTable, insertIndex + bkupCountF);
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
                for (j = 0; j < bkupCount; j++) {

                    BkupAlarmGenSttnListFilterRowGroup rowGroup
                        = (BkupAlarmGenSttnListFilterRowGroup) rowGroupList.get(j);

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
                    //final int bkupCountF = bkupCount;
                    final BkupAlarmGenSttnListFilterAlarmInfo alarmInfoF = alarmInfo;
                    final List sortRowGroupListF = new ArrayList(sortRowGroupList);
                    final List otherBillRowGroupListF = new ArrayList(otherBillRowGroupList);
                    final BkupAlarmGenSttnListFilterRowGroup newRowGroupF = newRowGroup;

                    // AWTイベントディスパッチスレッドで非同期的に実行
                    SwingUtilities.invokeAndWait(new Runnable() {
                        public void run() {
                            //指定した範囲の行グループを削除
                            removeRangeRowGroup(rowGroupList, visibleTable, rangeCountF, removeStartPositionF);

                            List sortRowGroupListWk = sortRowGroupListF;
                            //警報情報のＭ系異常中フラグ：０の場合
                            if (alarmInfoF.getNewestMTroublecFlg() == MainDuringTrblFlagConstants.BKUP_MONITORING) {

                                //ソートの前に警報情報を追加する
                                sortRowGroupListWk.add(newRowGroupF);
                            }
                            //並べ替え処理へ渡すリストが1件より多い場合
                            if (sortRowGroupListWk.size() > 1) {

                                //システムデフォルトソートで並び替える。
                                sortRowGroupListWk = GenSttnListSystemDefaultSorter.sortSystemdefault(
                                        sortRowGroupListWk);
                            }

                            // 挿入位置のインデックスを決定します。
                            int insertIndex = GenSttnListSystemDefaultSorter.getInsertIndex(
                                    otherBillRowGroupListF, sortRowGroupListWk);
                            //ソートしたビルの挿入位置を決め、そこへ挿入します
                            insertSortRowGroup(sortRowGroupListWk, rowGroupList, visibleTable, insertIndex);
                        }
                    });
                } catch (InterruptedException e) {
                    // 対応する必要はありません
                } catch (InvocationTargetException e) {
                    // 対応する必要はありません
                }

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
                    (BkupAlarmGenSttnListFilterRowGroup) rowGroupList.get(i), readHelper)) {

                // 行グループリストより行グループを削除
                IBaseTableRowGroup removeTarget = (IBaseTableRowGroup) rowGroupList.remove(i);
                // 行グループリストの指定位置の行を削除した場合の表示・非表示を設定
                BkupAlarmGenSttnListFilterCellOnOff.setDeleteRowGroupCellOnOff(rowGroupList, i);
                // 表示されているテーブルより行グループを削除
                visibleTable.removeTableRowGroup(removeTarget);
            }
        }

        // CWK2-0305 SI4 修正開始
        //// 表示されているテーブルより行グループリストを取得
        //rowGroupList = visibleTable.getSnapShotGroupRowList();
        ////同じビルの警報情報をすべて更新
        //setTableBillInfo(rowGroupList, readHelper);

        // 同じビルの警報情報をすべて更新
        setTableBillInfo(visibleTable.getSnapShotGroupRowList(), readHelper);
        // CWK2-0305 SI4 修正終了
    }

    /**
     * <p>[概 要] 状態変化受信イベントが発生した場合に呼ばれます。</p>
     * <p>[詳 細] テーブルの描画に関する処理をダブルバッファリングで実装します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param readHelper 警報キャッシュを参照する際に使用するヘルパーオブジェクト
     * @param rowGroupList 行グループリスト
     * @throws AlarmCacheException 警報キャッシュの I/O に失敗した場合
     */
    private void evtChangeState(Object readHelper, List rowGroupList) throws AlarmCacheException {

        if (MHH.isDebug()) {
            MHH.debug("状態変化受信イベント（ダブルバッファ）処理開始");
        }
        // B系警報発生状況一覧（フィルタ）機能で使用する警報情報リスト
        List alarmInfoList = null;
        // B系警報発生状況一覧（フィルタ）機能で使用する警報キャッシュの参照処理のオブジェクトを生成
        BkupAlarmGenSttnListFilterCacheReader reader = new BkupAlarmGenSttnListFilterCacheReader();
        // 警報キャッシュマネージャを取得
        AlarmCacheManager manager = AlarmCacheManager.getInstance();
        // 状態変化受信警報キャッシュの参照処理を実行
        alarmInfoList = (List) manager.readCache(reader, readHelper);
        // B系警報発生状況一覧（フィルタ）機能で使用する警報情報
        BkupAlarmGenSttnListFilterAlarmInfo alarmInfo;

        int alarmInfoListCount = alarmInfoList.size();
        for (int i = 0; i < alarmInfoListCount; i++) {

            // 警報情報リストより警報情報を取得
            alarmInfo = (BkupAlarmGenSttnListFilterAlarmInfo) alarmInfoList.get(i);

            int rowGroupListCount = rowGroupList.size();
            int j = 0;
            do {

                if (j ==  rowGroupListCount) {

                    // 発生・復旧識別が「発生」及び発生中画面表示フラグが「表示」の場合
                    if (alarmInfo.getGenRestDisting() == GenRestDistingConstants.GENERATING
                        && alarmInfo.getUdgenScrDispFlg() == UdgenScrDispFlgConstants.DISP_YES) {

                        // 警報情報より行グループを生成
                        BkupAlarmGenSttnListFilterRowGroup rowGroup =
                            new BkupAlarmGenSttnListFilterRowGroup(this, alarmInfo);
                        // 行グループリストに行グループを追加
                        rowGroupList.add(rowGroup);
                    }
                    break;
                }

                // 行グループリストより行グループを取得
                BkupAlarmGenSttnListFilterRowGroup rowGroup =
                    (BkupAlarmGenSttnListFilterRowGroup) rowGroupList.get(j);

                // 発生警報IDが一致した場合
                if (alarmInfo.getGenId() ==  rowGroup.getAlarmInfo().getGenId()) {

                    // 発生・復旧識別が「発生」及び発生中画面表示フラグが「表示」の場合
                    if (alarmInfo.getGenRestDisting() == GenRestDistingConstants.GENERATING
                        && alarmInfo.getUdgenScrDispFlg() == UdgenScrDispFlgConstants.DISP_YES) {

                        // 行グループより1行目の行を取得
                        FirstTableRow firstRow = (FirstTableRow) rowGroup.getTableRow(
                                GenSttnRowGroupConstants.FIRST_TABLE_ROW);

                        // マスク情報(多発)を設定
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
                    (BkupAlarmGenSttnListFilterRowGroup) rowGroupList.get(i), readHelper)) {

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
     * <p>[備 考] ダブルバッファリングしなかった場合の処理です。</p></p>
     * @param readHelper 警報キャッシュを参照する際に使用するヘルパーオブジェクト
     * @throws AlarmCacheException 警報キャッシュの I/O に失敗した場合
     */
    private void evtMaskOn(Object readHelper) throws AlarmCacheException {

        if (MHH.isDebug()) {
            MHH.debug("多発マスク設定イベント処理開始");
        }
        // B系警報発生状況一覧（フィルタ）機能で使用する警報情報リスト
        List alarmInfoList = null;

        // CWK2-0305 SI4 修正開始
        // 表示されているテーブルを取得
        //BaseTable visibleTable = getVisibleTable();
        final BaseTable visibleTable = getVisibleTable();
        // CWK2-0305 SI4 修正終了

        // B系警報発生状況一覧（フィルタ）機能で使用する警報キャッシュの参照処理のオブジェクトを生成
        BkupAlarmGenSttnListFilterCacheReader reader = new BkupAlarmGenSttnListFilterCacheReader();
        // 警報キャッシュマネージャを取得
        AlarmCacheManager manager = AlarmCacheManager.getInstance();
        // 警報キャッシュの参照処理を実行
        alarmInfoList = (List) manager.readCache(reader, readHelper);

        // CWK2-0305 SI4 修正開始
        // 表示されているテーブルより行グループリストを取得
        //List rowGroupList = visibleTable.getSnapShotGroupRowList();
        final List rowGroupList = visibleTable.getSnapShotGroupRowList();
        // CWK2-0305 SI4 修正終了

        // B系警報発生状況一覧（フィルタ）機能で使用する警報情報
        BkupAlarmGenSttnListFilterAlarmInfo alarmInfo;

        // 並べ替え条件が変更されていない場合
        if (priorityCode[0] == LIST_ITEM_VALUE[0][1]
            && priorityCode[1] == LIST_ITEM_VALUE[0][1]
            && priorityCode[2] == LIST_ITEM_VALUE[0][1]) {

            int alarmInfoListCount = alarmInfoList.size();
            for (int i = 0; i < alarmInfoListCount; i++) {

                // 警報情報リストより警報情報を取得
                alarmInfo = (BkupAlarmGenSttnListFilterAlarmInfo) alarmInfoList.get(i);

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
                        BkupAlarmGenSttnListFilterRowGroup rowGroup =
                            (BkupAlarmGenSttnListFilterRowGroup) rowGroupList.get(j);

                        // 発生警報IDが一致した場合
                        if (alarmInfo.getGenId() == rowGroup.getAlarmInfo().getGenId()) {

                            //v3_1-43 削除開始
                            // 警報情報に多発警報マスクフラグを設定
                            //rowGroup.getAlarmInfo().setNewestManyMaskFlg(alarmInfo.getNewestManyMaskFlg());

                            // 行グループリストの指定位置の行グループを更新
                            //rowGroupList.set(i, rowGroup);

                            //警報情報にＭ系異常中フラグを設定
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

                        // CWK2-0305 SI4 修正開始
                        //// 警報情報より行グループを生成
                        //BkupAlarmGenSttnListFilterRowGroup rowGroup =
                        //    new BkupAlarmGenSttnListFilterRowGroup(this, alarmInfo);
                        //// 追加する行グループの位置を取得
                        //int rowIndex = GenSttnListSystemDefaultSorter.getIndex(rowGroupList, alarmInfo) + 1;

                        // 警報情報より行グループを生成
                        final BkupAlarmGenSttnListFilterRowGroup rowGroup
                            = new BkupAlarmGenSttnListFilterRowGroup(this, alarmInfo);
                        // 追加する行グループの位置を取得
                        //v3_1-43 変更開始
                        //final int rowIndex = GenSttnListSystemDefaultSorter.getIndex(rowGroupList, alarmInfo) + 1;
                        // CWK2-0305 SI4 修正終了
                        final int rowIndex
                        = GenSttnListSystemDefaultSorter.getIndexBkupSyssortNoDbBuf(rowGroupList, alarmInfo) + 1;
                        //v3_1-43 変更終了

                        // 行グループリストの指定位置に行グループを追加
                        rowGroupList.add(rowIndex, rowGroup);

                        // CWK2-0305 SI4 修正開始
                        //// フィルタ条件表示・非表示設定
                        //filteringRowGroup(rowGroup);
                        //// 行グループリストの指定位置に行を追加した場合の表示・非表示を設定
                        //BkupAlarmGenSttnListFilterCellOnOff.setInsertRowGroupCellOnOff(rowGroupList, rowIndex);
                        //// 表示されているテーブルの指定位置に行グループを挿入
                        //visibleTable.insertTableRowGroup(rowGroup, rowIndex);

                        try {
                            // AWTイベントディスパッチスレッドで非同期的に実行
                            SwingUtilities.invokeAndWait(new Runnable() {
                                public void run() {
                                    // 表示されているテーブルの指定位置に行グループを挿入
                                    visibleTable.insertTableRowGroup(rowGroup, rowIndex);
                                    // フィルタ条件表示・非表示設定
                                    filteringRowGroup(rowGroup);
                                    // 行グループリストの指定位置に行を追加した場合の表示・非表示を設定
                                    BkupAlarmGenSttnListFilterCellOnOff
                                        .setInsertRowGroupCellOnOff(rowGroupList, rowIndex);
                                }
                            });
                        } catch (InterruptedException e) {
                            // 対応する必要はありません
                        } catch (InvocationTargetException e) {
                            // 対応する必要はありません
                        }
                        // CWK2-0305 SI4 修正終了
                    }
                }

                //v3_1-43 追加開始
                if (isGenAndPriorityCdNotChg) {
                    //更新処理実施フラグ
                    boolean isUpdate = false;

                    //警報情報から行グループを生成
                    BkupAlarmGenSttnListFilterRowGroup newRowGroup
                        = new BkupAlarmGenSttnListFilterRowGroup(this, alarmInfo);

                    int rowGroupListCount = rowGroupList.size();

                    //Ｍ系異常中フラグの状態変化が２⇒２の処理
                    for (int j = 0; j < rowGroupListCount; j++) {

                        //画面の行グループを一件取得
                        BkupAlarmGenSttnListFilterRowGroup rowGroup
                            = (BkupAlarmGenSttnListFilterRowGroup) rowGroupList.get(j);

                        //Ｍ系異常中フラグと発生警報IDが一致する場合
                        if (alarmInfo.getNewestMTroublecFlg() == rowGroup.getAlarmInfo().getNewestMTroublecFlg()
                             && alarmInfo.getGenId() == rowGroup.getAlarmInfo().getGenId()) {

                            //画面の行グループを更新
                            rowGroupList.set(j, newRowGroup);

                            //テーブルを1行更新します
                            updateBaseTable(rowGroupList, visibleTable, newRowGroup, j);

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

                        BkupAlarmGenSttnListFilterRowGroup rowGroup
                            = (BkupAlarmGenSttnListFilterRowGroup) rowGroupList.get(j);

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
                    try {
                        final int rangeCountF = rangeCount;
                        final int removeStartPositionF = removeStartPosition;
                        final int bkupCountF = bkupCount;
                        final BkupAlarmGenSttnListFilterAlarmInfo alarmInfoF = alarmInfo;
                        final BkupAlarmGenSttnListFilterRowGroup newRowGroupF = newRowGroup;
                        final List sortRowGroupListF = new ArrayList(sortRowGroupList);
                        final List otherBillRowGroupListF = new ArrayList(otherBillRowGroupList);

                        // AWTイベントディスパッチスレッドで非同期的に実行
                        SwingUtilities.invokeAndWait(new Runnable() {
                            public void run() {
                                //指定した範囲の行グループを削除
                                removeRangeRowGroup(rowGroupList, visibleTable, rangeCountF, removeStartPositionF);

                                //警報情報のＭ系異常中フラグ：０の場合
                                if (alarmInfoF.getNewestMTroublecFlg() == MainDuringTrblFlagConstants.NORMAL) {

                                    //ソートの前に警報情報を追加する
                                    sortRowGroupListF.add(newRowGroupF);
                                }
                                //並べ替え処理へ渡すリストが1件より多い場合
                                List sortRowGroupListWork;
                                if (sortRowGroupListF.size() > 1) {

                                    //システムデフォルトソートで並び替える。
                                    sortRowGroupListWork = GenSttnListSystemDefaultSorter.sortSystemdefault(
                                            sortRowGroupListF);
                                } else {
                                    sortRowGroupListWork = sortRowGroupListF;
                                }

                                //挿入位置のインデックスを決定します
                                int insertIndex =
                                    GenSttnListSystemDefaultSorter.getInsertIndex(otherBillRowGroupListF,
                                            sortRowGroupListF);

                                //ソートしたビルグループを挿入します
                                insertSortRowGroup(sortRowGroupListWork, rowGroupList, visibleTable,
                                        insertIndex + bkupCountF);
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

                        BkupAlarmGenSttnListFilterRowGroup rowGroup
                            = (BkupAlarmGenSttnListFilterRowGroup) rowGroupList.get(j);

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
                        final BkupAlarmGenSttnListFilterAlarmInfo alarmInfoF = alarmInfo;
                        final BkupAlarmGenSttnListFilterRowGroup newRowGroupF = newRowGroup;
                        final List sortRowGroupListF = new ArrayList(sortRowGroupList);
                        final List otherBillRowGroupListF = new ArrayList(otherBillRowGroupList);

                        // AWTイベントディスパッチスレッドで非同期的に実行
                        SwingUtilities.invokeAndWait(new Runnable() {
                            public void run() {
                                //指定した範囲の行グループを削除
                                removeRangeRowGroup(rowGroupList, visibleTable, rangeCountF, removeStartPositionF);

                                //警報情報のＭ系異常中フラグ：２の場合
                                if (alarmInfoF.getNewestMTroublecFlg() == MainDuringTrblFlagConstants.BKUP_MONITORING) {

                                    //ソートの前に警報情報を追加する
                                    sortRowGroupListF.add(newRowGroupF);
                                }
                                //並べ替え処理へ渡すリストが1件より多い場合
                                List sortRowGroupListWk;
                                if (sortRowGroupListF.size() > 1) {

                                    //システムデフォルトソートで並び替える。
                                    sortRowGroupListWk = GenSttnListSystemDefaultSorter.sortSystemdefault(
                                            sortRowGroupListF);
                                } else {
                                    sortRowGroupListWk = sortRowGroupListF;
                                }

                                //ソートしたビルの挿入位置を決め、そこへ挿入します
                                insertSortRowGroup(sortRowGroupListWk, rowGroupList,
                                        visibleTable, GenSttnListSystemDefaultSorter.
                                        getInsertIndex(otherBillRowGroupListF, sortRowGroupListWk));
                            }
                        });
                    } catch (InterruptedException e) {
                        // 対応する必要はありません
                    } catch (InvocationTargetException e) {
                        // 対応する必要はありません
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
                alarmInfo = (BkupAlarmGenSttnListFilterAlarmInfo) alarmInfoList.get(i);

                // 発生・復旧識別が「発生」及び発生中画面表示フラグが「表示」の場合
                if (alarmInfo.getUdgenScrDispFlg() == UdgenScrDispFlgConstants.DISP_YES) {

                    // 警報ID一致フラグ
                    boolean isFinder = false;

                    int rowGroupListCount = rowGroupList.size();
                    for (int j = 0; j < rowGroupListCount; j++) {

                        // 行グループリストより行グループを取得
                        BkupAlarmGenSttnListFilterRowGroup rowGroup
                            = (BkupAlarmGenSttnListFilterRowGroup) rowGroupList.get(j);

                        // 発生警報IDが一致した場合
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
                            BkupAlarmGenSttnListFilterCellOnOff.setInsertRowGroupCellOnOff(rowGroupList, j);
                            //v3_1-43 追加終了

                            isFinder = true;
                            break;
                        }
                    }

                    // 警報ID一致フラグが一致しなかった場合
                    if (!isFinder) {

                        // CWK2-0305 SI4 修正開始
                        //// 警報情報より行グループを生成
                        //BkupAlarmGenSttnListFilterRowGroup rowGroup =
                        //    new BkupAlarmGenSttnListFilterRowGroup(this, alarmInfo);
                        //// 追加する行グループの位置を取得
                        //int rowIndex = visibleTable.getComparedTableRowIndex(rowGroup);

                        // 警報情報より行グループを生成
                        final BkupAlarmGenSttnListFilterRowGroup rowGroup
                            = new BkupAlarmGenSttnListFilterRowGroup(this, alarmInfo);
                        // 追加する行グループの位置を取得
                        final int rowIndex = visibleTable.getComparedTableRowIndex(rowGroup);
                        // CWK2-0305 SI4 修正終了

                        // 行グループリストの指定位置に行グループを追加
                        rowGroupList.add(rowIndex, rowGroup);

                        // CWK2-0305 SI4 修正開始
                        //// フィルタ条件表示・非表示設定
                        //filteringRowGroup(rowGroup);
                        //// 行グループリストの指定位置に行を追加した場合の表示・非表示を設定
                        //BkupAlarmGenSttnListFilterCellOnOff.setInsertRowGroupCellOnOff(rowGroupList, rowIndex);
                        //// 表示されているテーブルの指定位置に行グループを挿入
                        //visibleTable.insertTableRowGroup(rowGroup, rowIndex);

                        try {
                            // AWTイベントディスパッチスレッドで非同期的に実行
                            SwingUtilities.invokeAndWait(new Runnable() {
                                public void run() {
                                    // 表示されているテーブルの指定位置に行グループを挿入
                                    visibleTable.insertTableRowGroup(rowGroup, rowIndex);
                                    // フィルタ条件表示・非表示設定
                                    filteringRowGroup(rowGroup);
                                    // 行グループリストの指定位置に行を追加した場合の表示・非表示を設定
                                    BkupAlarmGenSttnListFilterCellOnOff
                                        .setInsertRowGroupCellOnOff(rowGroupList, rowIndex);
                                }
                            });
                        } catch (InterruptedException e) {
                            // 対応する必要はありません
                        } catch (InvocationTargetException e) {
                            // 対応する必要はありません
                        }
                        // CWK2-0305 SI4 修正終了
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

        // B系警報発生状況一覧（フィルタ）機能で使用する警報情報リスト
        List alarmInfoList = null;
        // B系警報発生状況一覧（フィルタ）機能で使用する警報キャッシュの参照処理のオブジェクトを生成
        BkupAlarmGenSttnListFilterCacheReader reader = new BkupAlarmGenSttnListFilterCacheReader();
        // 警報キャッシュマネージャを取得
        AlarmCacheManager manager = AlarmCacheManager.getInstance();
        // 警報キャッシュの参照処理を実行
        alarmInfoList = (List) manager.readCache(reader, readHelper);
        // B系警報発生状況一覧（フィルタ）機能で使用する警報情報
        BkupAlarmGenSttnListFilterAlarmInfo alarmInfo;

        int alarmInfoListCount = alarmInfoList.size();
        for (int i = 0; i < alarmInfoListCount; i++) {

            // 警報情報リストより警報情報を取得
            alarmInfo = (BkupAlarmGenSttnListFilterAlarmInfo) alarmInfoList.get(i);

            // 発生中画面表示フラグが「表示」の場合
            if (alarmInfo.getUdgenScrDispFlg() == UdgenScrDispFlgConstants.DISP_YES) {

                // 警報ID一致フラグ
                boolean genidChkFlg = false;

                int rowGroupListCount = rowGroupList.size();
                for (int j = 0; j < rowGroupListCount; j++) {

                    // 行グループリストより行グループを取得
                    BkupAlarmGenSttnListFilterRowGroup rowGroup
                        = (BkupAlarmGenSttnListFilterRowGroup) rowGroupList.get(j);

                    // 発生警報IDが一致した場合
                    if (alarmInfo.getGenId() == rowGroup.getAlarmInfo().getGenId()) {

                        // 行グループリストの指定位置に行グループを更新
                        rowGroupList.set(j, new BkupAlarmGenSttnListFilterRowGroup(this, alarmInfo));
                        genidChkFlg = true;
                        break;
                    }
                }

                // 警報ID一致フラグが一致しなかった場合
                if (!genidChkFlg) {

                    // 行グループリストに行グループを追加
                    rowGroupList.add(new BkupAlarmGenSttnListFilterRowGroup(this, alarmInfo));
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
        // B系警報発生状況一覧（フィルタ）機能で使用する警報情報リスト
        List alarmInfoList = null;
        // 表示されているテーブルを取得
        final BaseTable visibleTable = getVisibleTable();
        // 多発警報マスク解除
        ManyAlrmMskUnLockCacheReader reader = new ManyAlrmMskUnLockCacheReader();
        // 警報キャッシュマネージャを取得
        AlarmCacheManager manager = AlarmCacheManager.getInstance();
        // 警報キャッシュの参照処理を実行
        alarmInfoList = (List) manager.readCache(reader, readHelper);
        // 非同期警報受信通知イベントのパラメータ情報を取得
        ManyAlrmMskUnLockEventParameters parameters = (ManyAlrmMskUnLockEventParameters) readHelper;

        // CWK2-0305 SI4 修正開始
        // 表示されているテーブルより行グループリストを取得
        //List rowGroupList = visibleTable.getSnapShotGroupRowList();
        final List rowGroupList = visibleTable.getSnapShotGroupRowList();
        // CWK2-0305 SI4 修正終了

        // 画面上に多発マスク解除の警報情報が存在するかを判定するフラグ
        boolean isFinder = false;

        // 発生警報ID
        long genId = parameters.getGenIdList()[0];

        //v3_1-43 追加開始
        //並び替え実行フラグ
        boolean isGenAndPriorityCdNotChg = false;
        //v3_1-43 追加終了

        int rowGroupListCount = rowGroupList.size();
        for (int i = 0; i < rowGroupListCount; i++) {

            // 行グループリストより行グループを取得
            BkupAlarmGenSttnListFilterRowGroup rowGroup =
                (BkupAlarmGenSttnListFilterRowGroup) rowGroupList.get(i);

            //発生警報IDが一致した場合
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

                        // 行の表示・非表示処理
                        BkupAlarmGenSttnListFilterCellOnOff.setDeleteRowGroupCellOnOff(rowGroupList, i);

                        // テーブルより行グループを削除
                        visibleTable.removeTableRowGroup(i);

                    } else {

                        // v3_1-43 変更開始
                        //// 警報情報より行グループを生成
                        //final BkupAlarmGenSttnListFilterRowGroup newRowGroup = new BkupAlarmGenSttnListFilterRowGroup(
                        //    this, (BkupAlarmGenSttnListFilterAlarmInfo) alarmInfoList.get(0));

                        //// 行グループリストの行グループを更新
                        ////rowGroupList.set(i, newRowGroup);

                        //final int index = i;

                        //try {

                        //    // AWTイベントディスパッチスレッドで非同期的に実行
                        //    SwingUtilities.invokeAndWait(new Runnable() {
                        //       public void run() {
                        //            // テーブルより行グループを削除
                        //          visibleTable.removeTableRowGroup(index);
                        //          // テーブルより行グループを追加
                        //          visibleTable.insertTableRowGroup(newRowGroup, index);

                        //            // フィルタ条件表示・非表示設定
                        //            filteringRowGroup(newRowGroup);
                        //        }
                        //    });
                        //} catch (InterruptedException e) {

                        //    // 対応する必要はありません
                        //} catch (InvocationTargetException e) {

                        //    // 対応する必要はありません
                        //}

                        //// 行の表示・非表示処理
                        //BkupAlarmGenSttnListFilterCellOnOff.setInsertRowGroupCellOnOff(rowGroupList, i);

                        isGenAndPriorityCdNotChg = true;
                        break;
                        //v3_1-43 変更終了

                    }
                    //v3_1-43 追加開始
                } else {
                    // 警報情報リストよりＢ系警報発生状況一覧機能で使用する警報情報を取得
                    BkupAlarmGenSttnListFilterAlarmInfo alarmInfo
                    = (BkupAlarmGenSttnListFilterAlarmInfo) alarmInfoList.get(0);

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

                        // 行グループリストの指定位置に行を追加した場合の表示・非表示を設定
                        BkupAlarmGenSttnListFilterCellOnOff.setInsertRowGroupCellOnOff(rowGroupList, i);
                    }
                    //v3_1-43 追加終了
                }
                isFinder = true;
                break;
            }
        }

        //v3_1-43 追加開始
        if (isGenAndPriorityCdNotChg) {

            // 警報情報リストよりB系警報発生状況一覧機能で使用する警報情報を取得
            BkupAlarmGenSttnListFilterAlarmInfo alarmInfo = (BkupAlarmGenSttnListFilterAlarmInfo) alarmInfoList.get(0);

            //更新処理実施フラグ
            boolean isUpdate = false;

            //警報情報から行グループを生成
            BkupAlarmGenSttnListFilterRowGroup newRowGroup = new BkupAlarmGenSttnListFilterRowGroup(this, alarmInfo);

            //Ｍ系異常中フラグの状態変化が２⇒２、もしくは０⇒０の場合の処理
            for (int j = 0; j < rowGroupList.size(); j++) {

                //画面の行グループを一件取得
                BkupAlarmGenSttnListFilterRowGroup rowGroup = (BkupAlarmGenSttnListFilterRowGroup) rowGroupList.get(j);

                //Ｍ系異常中フラグと発生警報IDが一致する場合
                if (alarmInfo.getNewestMTroublecFlg() == rowGroup.getAlarmInfo().getNewestMTroublecFlg()
                     && alarmInfo.getGenId() == rowGroup.getAlarmInfo().getGenId()) {

                    //画面の行グループを更新
                    rowGroupList.set(j, newRowGroup);

                    //テーブルを1行更新します
                    updateBaseTable(rowGroupList, visibleTable, newRowGroup, j);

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

                BkupAlarmGenSttnListFilterRowGroup rowGroup = (BkupAlarmGenSttnListFilterRowGroup) rowGroupList.get(j);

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
            try {
                final int rangeCountF = rangeCount;
                final int removeStartPositionF = removeStartPosition;
                final int bkupCountF = bkupCount;
                final ArrayList sortRowGroupListF = new ArrayList(sortRowGroupList);
                final ArrayList otherBillRowGroupListF = new ArrayList(otherBillRowGroupList);
                final int alarminfoNewestMTroublecFlgF
                        = alarmInfo.getNewestMTroublecFlg();
                final BkupAlarmGenSttnListFilterRowGroup newRowGroupF = newRowGroup;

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

                BkupAlarmGenSttnListFilterRowGroup rowGroup = (BkupAlarmGenSttnListFilterRowGroup) rowGroupList.get(j);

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
                //final int bkupCountF = bkupCount;
                final ArrayList sortRowGroupListF = new ArrayList(sortRowGroupList);
                final ArrayList otherBillRowGroupListF = new ArrayList(otherBillRowGroupList);
                final int alarminfoNewestMTroublecFlgF
                        = alarmInfo.getNewestMTroublecFlg();
                final BkupAlarmGenSttnListFilterRowGroup newRowGroupF = newRowGroup;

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

            // 警報情報リストより停電発生状況一覧機能で使用する警報情報を取得
            BkupAlarmGenSttnListFilterAlarmInfo alarmInfo =
                (BkupAlarmGenSttnListFilterAlarmInfo) alarmInfoList.get(0);

            // CWK2-0305 SI4 修正開始
            // 警報情報より行グループを作成
            //BkupAlarmGenSttnListFilterRowGroup rowGroup =
            //    new BkupAlarmGenSttnListFilterRowGroup(this, alarmInfo);
            final BkupAlarmGenSttnListFilterRowGroup rowGroup
                = new BkupAlarmGenSttnListFilterRowGroup(this, alarmInfo);
            // CWK2-0305 SI4 修正終了

            // 並べ替え条件が変更されていない場合
            if (priorityCode[0] == BkupAlarmGenSttnListFilterCL.LIST_ITEM_VALUE[0][1]
                && priorityCode[1] == BkupAlarmGenSttnListFilterCL.LIST_ITEM_VALUE[0][1]
                && priorityCode[2] == BkupAlarmGenSttnListFilterCL.LIST_ITEM_VALUE[0][1]
                && priorityCode[3] == BkupAlarmGenSttnListFilterCL.LIST_ITEM_VALUE[0][1]) {

                // CWK2-0305 SI4 修正開始
                // 追加する行グループの位置を取得
                //v3_1-43 変更開始
                //int rowIndex = GenSttnListSystemDefaultSorter.getIndex(rowGroupList, alarmInfo) + 1;
                //final int rowIndex = GenSttnListSystemDefaultSorter.getIndex(rowGroupList, alarmInfo) + 1;
                // CWK2-0305 SI4 修正開始
                final int rowIndex
                = GenSttnListSystemDefaultSorter.getIndexBkupSyssortNoDbBuf(rowGroupList, alarmInfo) + 1;
                //v3_1-43 変更終了

                // 行グループリストの指定位置に行グループを追加
                rowGroupList.add(rowIndex, rowGroup);

                // CWK2-0305 SI4 修正開始
                //// フィルタ条件表示・非表示設定
                //filteringRowGroup(rowGroup);
                //// 行グループリストの指定位置に行を追加した場合の表示・非表示を設定
                //BkupAlarmGenSttnListFilterCellOnOff.setInsertRowGroupCellOnOff(rowGroupList, rowIndex);
                //// 表示されているテーブルの指定位置に行グループを挿入
                //visibleTable.insertTableRowGroup(rowGroup, rowIndex);

                try {
                    // AWTイベントディスパッチスレッドで非同期的に実行
                    SwingUtilities.invokeAndWait(new Runnable() {
                        public void run() {
                            // 表示されているテーブルの指定位置に行グループを挿入
                            visibleTable.insertTableRowGroup(rowGroup, rowIndex);
                            // フィルタ条件表示・非表示設定
                            filteringRowGroup(rowGroup);
                            // 行グループリストの指定位置に行を追加した場合の表示・非表示を設定
                            BkupAlarmGenSttnListFilterCellOnOff.setInsertRowGroupCellOnOff(rowGroupList, rowIndex);
                        }
                    });
                } catch (InterruptedException e) {
                    // 対応する必要はありません
                } catch (InvocationTargetException e) {
                    // 対応する必要はありません
                }
                // CWK2-0305 SI4 修正終了

            } else {

                // CWK2-0305 SI4 修正開始
                // 追加する行グループの位置を取得
                //int rowIndex = visibleTable.getComparedTableRowIndex(rowGroup);
                final int rowIndex = visibleTable.getComparedTableRowIndex(rowGroup);
                // CWK2-0305 SI4 修正終了

                // 行グループリストの指定位置に行グループを追加
                rowGroupList.add(rowIndex, rowGroup);

                // CWK2-0305 SI4 修正開始
                //// フィルタ条件表示・非表示設定
                //filteringRowGroup(rowGroup);
                //// 行グループリストの指定位置に行を追加した場合の表示・非表示を設定
                //BkupAlarmGenSttnListFilterCellOnOff.setInsertRowGroupCellOnOff(rowGroupList, rowIndex);
                //// 表示されているテーブルの指定位置に行グループを挿入
                //visibleTable.insertTableRowGroup(rowGroup, rowIndex);

                try {
                    // AWTイベントディスパッチスレッドで非同期的に実行
                    SwingUtilities.invokeAndWait(new Runnable() {
                        public void run() {
                            // 表示されているテーブルの指定位置に行グループを挿入
                            visibleTable.insertTableRowGroup(rowGroup, rowIndex);
                            // フィルタ条件表示・非表示設定
                            filteringRowGroup(rowGroup);
                            // 行グループリストの指定位置に行を追加した場合の表示・非表示を設定
                            BkupAlarmGenSttnListFilterCellOnOff.setInsertRowGroupCellOnOff(rowGroupList, rowIndex);
                        }
                    });
                } catch (InterruptedException e) {
                    // 対応する必要はありません
                } catch (InvocationTargetException e) {
                    // 対応する必要はありません
                }
                // CWK2-0305 SI4 修正終了
            }
        }
    }

    /**
     * <p>[概 要] 多発マスク解除イベントが発生した場合に呼ばれます。</p>
     * <p>[詳 細] テーブルの描画に関する処理をダブルバッファリングで実装します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param readHelper 警報キャッシュを参照する際に使用するヘルパーオブジェクト
     * @param rowGroupList 行グループリスト
     * @throws AlarmCacheException 警報キャッシュの I/O に失敗した場合
     */
    private void evtMaskOff(Object readHelper, List rowGroupList) throws AlarmCacheException {

        if (MHH.isDebug()) {
            MHH.debug("多発マスク解除イベント（ダブルバッファ）処理開始");
        }
        // B系警報発生状況一覧（フィルタ）機能で使用する警報情報リスト
        List alarmInfoList = null;
        // 多発警報マスク解除
        ManyAlrmMskUnLockCacheReader reader = new ManyAlrmMskUnLockCacheReader();
        // 警報キャッシュマネージャを取得
        AlarmCacheManager manager = AlarmCacheManager.getInstance();
        // 警報キャッシュの参照処理を実行
        alarmInfoList = (List) manager.readCache(reader, readHelper);
        // 非同期警報受信通知イベントのパラメータ情報を取得
        ManyAlrmMskUnLockEventParameters parameters = (ManyAlrmMskUnLockEventParameters) readHelper;
        // 画面上に多発マスク解除の警報情報が存在するかを判定するフラグ
        boolean isFinder = false;

        // 発生警報ID
        long genId = parameters.getGenIdList()[0];

        int rowGroupListCount = rowGroupList.size();
        for (int i = 0; i < rowGroupListCount; i++) {

            // 行グループリストより行グループを取得
            BkupAlarmGenSttnListFilterRowGroup rowGroup =
                (BkupAlarmGenSttnListFilterRowGroup) rowGroupList.get(i);

            //発生警報IDが一致した場合
            if (genId == rowGroup.getAlarmInfo().getGenId()) {

                // キャッシュから取得した項目が0件の場合
                if (alarmInfoList.isEmpty()) {

                    // 行グループリストより行グループを削除
                    rowGroupList.remove(i);

                } else {

                    // 警報情報より行グループを生成
                    rowGroup = new BkupAlarmGenSttnListFilterRowGroup(
                        this, (BkupAlarmGenSttnListFilterAlarmInfo) alarmInfoList.get(0));

                    // 行グループリストの行グループを更新
                    rowGroupList.set(i, rowGroup);
                }
                isFinder = true;
                break;
            }
        }

        // 画面上にマスク解除の警報情報が存在しない場合
        if (!isFinder && !alarmInfoList.isEmpty()) {

            // 警報情報リストより故障発生状況一覧機能で使用する警報情報を取得
            BkupAlarmGenSttnListFilterAlarmInfo alarmInfo =
                (BkupAlarmGenSttnListFilterAlarmInfo) alarmInfoList.get(0);

            // 警報情報より行グループを作成
            BkupAlarmGenSttnListFilterRowGroup rowGroup =
                new BkupAlarmGenSttnListFilterRowGroup(this, alarmInfo);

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
            MHH.debug("特定作業中更新イベント処理開始");
        }
        // 表示されているテーブルを取得
        BaseTable visibleTable = getVisibleTable();
        // 表示されているテーブルより行グループリストを取得
        List rowGroupList = visibleTable.getSnapShotGroupRowList();
        // B系警報発生状況一覧（フィルタ）機能で使用する警報情報
        BkupAlarmGenSttnListFilterAlarmInfo alarmInfo;

        int billIdListCount = parameters.getBillIdList().length;
        for (int i = 0; i < billIdListCount; i++) {

            int rowGroupListCount = rowGroupList.size();
            for (int j = 0; j < rowGroupListCount; j++) {

                // 行グループリストより行グループを取得
                BkupAlarmGenSttnListFilterRowGroup rowGroup =
                    (BkupAlarmGenSttnListFilterRowGroup) rowGroupList.get(j);
                // この行グループに紐付く警報情報を取得
                alarmInfo = (BkupAlarmGenSttnListFilterAlarmInfo) rowGroup.getAlarmInfo();

                // ビルIDが一致した場合
                if (parameters.getBillIdList()[i].equals(alarmInfo.getBillId())) {

                    // 行グループより1行目の行を取得
                    // IV-V1-2-1 削除開始
//                    FirstTableRow firstRow = (FirstTableRow) rowGroup.getTableRow(
//                            GenSttnRowGroupConstants.FIRST_TABLE_ROW);
                    // IV-V1-2-1 削除終了

                    // 1行目の行よりセルスタイルを取得
                    // IV-V1-2-1 変更行
                    //BaseCellStyle cellStyle = firstRow.getCellStyleAt(
                            //BkupAlarmGenSttnListFilterRowGroup.CELL_BILL);
                    BaseCellStyle cellStyle = new BaseCellStyle();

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
     * @param parameters 特定作業中更新イベントのパラメータ情報
     * @param rowGroupList 行グループリスト
     */
    private void evtUpdTokutei(TokuteiFlgEventParameters parameters, List rowGroupList) {

        if (MHH.isDebug()) {
            MHH.debug("特定作業中更新イベント（ダブルバッファ）処理開始");
        }
        // B系警報発生状況一覧（フィルタ）機能で使用する警報情報
        BkupAlarmGenSttnListFilterAlarmInfo alarmInfo;

        int billIdListCount = parameters.getBillIdList().length;
        for (int i = 0; i < billIdListCount; i++) {

            int rowGroupListCount = rowGroupList.size();
            for (int j = 0; j < rowGroupListCount; j++) {

                // 行グループリストより行グループを取得
                BkupAlarmGenSttnListFilterRowGroup rowGroup =
                    (BkupAlarmGenSttnListFilterRowGroup) rowGroupList.get(j);
                // この行グループに紐付く警報情報を取得
                alarmInfo = (BkupAlarmGenSttnListFilterAlarmInfo) rowGroup.getAlarmInfo();

                // ビルIDが一致した場合
                if (parameters.getBillIdList()[i].equals(alarmInfo.getBillId())) {

                    // 行グループより1行目の行を取得
                    // IV-V1-2-1 削除開始
//                    FirstTableRow firstRow = (FirstTableRow) rowGroup.getTableRow(
//                            GenSttnRowGroupConstants.FIRST_TABLE_ROW);
                    // IV-V1-2-1 削除終了

                    // 1行目の行よりセルスタイルを取得
                    // IV-V1-2-1 変更行
                    //BaseCellStyle cellStyle = firstRow.getCellStyleAt(
                            //BkupAlarmGenSttnListFilterRowGroup.CELL_BILL);
                    BaseCellStyle cellStyle = new BaseCellStyle();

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
            BkupAlarmGenSttnListFilterAlarmInfo alarmInfo =
                (BkupAlarmGenSttnListFilterAlarmInfo) anAlarmInfoList.get(i);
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
            BkupAlarmGenSttnListFilterRowGroup rowGroup,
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
     * @param aRowGroupList 行グループリスト
     * @param readHelper 警報キャッシュを参照する際に使用するヘルパーオブジェクト
     */
    private void setTableBillInfo(List aRowGroupList, Object readHelper) {

        // 最新状態保持・取得クラス生成
        GenSttnListNewestStatCreator newestStatCreator = new GenSttnListNewestStatCreator(readHelper);

        // B系警報発生状況一覧（フィルタ）機能で使用する警報情報
        BkupAlarmGenSttnListFilterAlarmInfo alarmInfo;
        // B系警報発生状況一覧（フィルタ）機能で使用する行グループ
        BkupAlarmGenSttnListFilterRowGroup rowGroup;
        // 1行目
        FirstTableRow firstRow;

        for (Iterator ite = aRowGroupList.iterator(); ite.hasNext();) {

            // 行グループリストより行グループを取得
            rowGroup = (BkupAlarmGenSttnListFilterRowGroup) ite.next();
            // この行グループに紐付く警報情報を取得
            alarmInfo = (BkupAlarmGenSttnListFilterAlarmInfo) rowGroup.getAlarmInfo();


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
                    // IV-V1-2-1 変更行
                    //BaseCellStyle cellStyle = firstRow.getCellStyleAt(BkupAlarmGenSttnListFilterRowGroup.CELL_BILL);
                    BaseCellStyle cellStyle = new BaseCellStyle();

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
                MHH.debug("画面のM系異常中フラグ⇒" + alarmInfo.getNewestMTroublecFlg());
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
     * @param rangeCount 削除範囲カウンタ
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
                BkupAlarmGenSttnListFilterCellOnOff.setDeleteRowGroupCellOnOff(rowGroupList, j);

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
            BkupAlarmGenSttnListFilterRowGroup sortRowGroup =
                (BkupAlarmGenSttnListFilterRowGroup)sortRowGroupList.get(j);

            // 行グループリストの指定位置に行グループを追加
            rowGroupList.add(insIndex + j, sortRowGroup);

            // 表示されているテーブルの指定位置に行グループを挿入
            baseTable.insertTableRowGroup(sortRowGroup, insIndex + j);

            // フィルタ条件表示・非表示設定
            filteringRowGroup(sortRowGroup);

            // 行グループリストの指定位置に行を追加した場合の表示・非表示を設定
            BkupAlarmGenSttnListFilterCellOnOff.setInsertRowGroupCellOnOff(rowGroupList, insIndex + j);

        }
    }
    /**
     * <p>[概 要] テーブルを1行更新します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 手動並び替え、OPCデフォルトソートされたことがない場合かつ、
     *            ダブルバッファリングしない場合に利用します。</p>
     * <p>[履 歴] v3_1-43 追加</p>
     * @param rowGroupList 行グループリスト
     * @param baseTable 表示テーブル
     * @param newRowGroup 警報から生成し行グループ
     * @param rowIndex 更新対象のインデックス
     */
    private void updateBaseTable(final List rowGroupList, final BaseTable baseTable,
                   final BkupAlarmGenSttnListFilterRowGroup newRowGroup, final int rowIndex) {

        try {

            // AWTイベントディスパッチスレッドで非同期的に実行
            SwingUtilities.invokeAndWait(new Runnable() {
                public void run() {

                    // 行グループリストの指定位置に行を追加した場合の表示・非表示を設定
                    BkupAlarmGenSttnListFilterCellOnOff.setInsertRowGroupCellOnOff(
                            rowGroupList, rowIndex);

                    // 表示されているテーブルより行グループを削除
                    baseTable.removeTableRowGroup(rowIndex);

                    // 表示されているテーブルの指定位置に行グループを挿入
                    baseTable.insertTableRowGroup(newRowGroup, rowIndex);

                    // フィルタ条件表示・非表示設定
                    filteringRowGroup(newRowGroup);
                }
            });
        } catch (InterruptedException e) {
            // 対応する必要はありません
        } catch (InvocationTargetException e) {
            // 対応する必要はありません
        }
    }
}

/*
 * $Log: BkupAlarmGenSttnListFilterCL.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */
