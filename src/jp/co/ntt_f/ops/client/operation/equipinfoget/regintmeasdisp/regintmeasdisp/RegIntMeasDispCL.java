package jp.co.ntt_f.ops.client.operation.equipinfoget.regintmeasdisp.regintmeasdisp;

//IV-V1-2-1 追加行
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Insets;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.ComponentAdapter;
import java.awt.event.ComponentEvent;
import java.awt.event.ItemEvent;
import java.awt.event.ItemListener;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
// v3_1-99 削除行
//import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Timer;
import java.util.TreeSet;
import javax.swing.BorderFactory;
import javax.swing.ButtonGroup;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
//IV-V1-2-1 追加行
import javax.swing.JViewport;
import javax.swing.SwingConstants;
import javax.swing.SwingUtilities;
import javax.swing.border.BevelBorder;
//v2_2-14 追加行
import javax.swing.border.LineBorder;
//IV-V1-2-1 削除開始
//import com.klg.jclass.table.JCCellRange;
//import com.klg.jclass.table.JCSelectAdapter;
//import com.klg.jclass.table.JCSelectEvent;
//import com.klg.jclass.table.JCTableEnum;
//IV-V1-2-1 削除終了
import jp.co.ntt_f.ops.base.util.log.ErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.FatalErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.client.base.control.ClientCommonInfo;
import jp.co.ntt_f.ops.client.base.gui.AbstractFrame;
import jp.co.ntt_f.ops.client.base.gui.adapter.CloseButtonActionAdapter;
import jp.co.ntt_f.ops.client.base.gui.adapter.ContentPaneComponentAdapter;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseButton;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseComboBoxItem;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseDialog;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseFocusTraversalPolicy;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseLabel;
import jp.co.ntt_f.ops.client.base.gui.widgets.BasePanel;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseRadioButton;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseTabbedPane;
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.BaseCellStyle;
//IV-V1-2-1 削除開始
//import jp.co.ntt_f.ops.client.base.gui.widgets.BaseTable;
//import jp.co.ntt_f.ops.client.base.gui.widgets.BaseTableCellInfo;
//import jp.co.ntt_f.ops.client.base.gui.widgets.BaseTableDataModel;
//import jp.co.ntt_f.ops.client.base.gui.widgets.BaseTableRow;
//import jp.co.ntt_f.ops.client.base.gui.widgets.BaseTableRowGroup;
//IV-V1-2-1 削除終了
//IV-V1-2-1 追加開始
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.BaseTable;
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.BaseTableDataModel;
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.BaseTableRow;
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.BaseTableRowGroup;
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.IBaseTableRow;
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.IBaseTableRowGroup;
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.MyBevelBorder;
//IV-V1-2-1 追加終了
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseTextField;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseTitledBorder;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseCheckBox;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseComboBox;
//IV-V1-2-1 削除開始
//import jp.co.ntt_f.ops.client.base.gui.widgets.IBaseTableRowGroup;
//import jp.co.ntt_f.ops.client.base.gui.widgets.IBaseTableRowGroupFinder;
//IV-V1-2-1 削除終了
import jp.co.ntt_f.ops.client.base.util.ClientUtil;
import jp.co.ntt_f.ops.client.base.util.CsvHelper;
import jp.co.ntt_f.ops.client.base.util.CsvHelperException;
import jp.co.ntt_f.ops.client.base.util.FontFactory;
// IV-V1-2-1 追加行
import jp.co.ntt_f.ops.client.base.util.GraphicsUtil;
import jp.co.ntt_f.ops.client.base.util.XsltHelper;
import jp.co.ntt_f.ops.client.common.constants.BaseColorConstants;
import jp.co.ntt_f.ops.client.common.constants.ClientCommonPathConstants;
import jp.co.ntt_f.ops.client.common.constants.DialogConstants;
import jp.co.ntt_f.ops.client.common.constants.ScreenColorConstants;
// II-V1-5-7 削除開始
//import jp.co.ntt_f.ops.client.common.mapsys.IEmScrDispReqBO;
//import jp.co.ntt_f.ops.client.common.mapsys.IMapSysTarget;
// II-V1-5-7 削除終了
import jp.co.ntt_f.ops.client.common.util.misc.FileNameMaker;
import jp.co.ntt_f.ops.client.common.util.misc.HtmlUtil;
import jp.co.ntt_f.ops.client.monitoring.monitoring.accominfodetail.accominfodetail.AccomInfoDetailCL;
import jp.co.ntt_f.ops.client.monitoring.monitoring.accominfodetail.accominfodetail.AccomInfoDetailCP;
import jp.co.ntt_f.ops.client.operation.base.AbstractOperationFrame;
import jp.co.ntt_f.ops.client.operation.common.util.misc.InputHistoryFileManager;
import jp.co.ntt_f.ops.client.operation.equipinfoget.regintmeasdisp.equipstatsel.EquipStatSelCL;
import jp.co.ntt_f.ops.client.operation.equipinfoget.regintmeasdisp.equipstatsel.EquipStatSelCP;
import jp.co.ntt_f.ops.client.support.general.bilsrch.bilsrch.BilDataCP;
import jp.co.ntt_f.ops.client.support.general.bilsrch.bilsrch.BilSrchCL;
import jp.co.ntt_f.ops.client.support.general.bilsrch.bilsrch.BilSrchCP;
import jp.co.ntt_f.ops.client.support.general.bilsrch.bilsrch.IBilSrchCallBack;
import jp.co.ntt_f.ops.client.support.general.sort.sort.ISortCondInputCallBack;
import jp.co.ntt_f.ops.client.support.general.sort.sort.SortCondInputCL;
import jp.co.ntt_f.ops.client.support.general.sort.sort.SortCondInputCP;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.common.constants.SouchiCondConstants;
import jp.co.ntt_f.ops.common.constants.UserDivCdConstants;
import jp.co.ntt_f.ops.message.cs.equipinfoget.regintmeasdisp.regintmeasdisp.CommTrblAlarmBSeriesBO;
import jp.co.ntt_f.ops.message.cs.equipinfoget.regintmeasdisp.regintmeasdisp.CommTrblAlarmMSeriesBO;
import jp.co.ntt_f.ops.message.cs.equipinfoget.regintmeasdisp.regintmeasdisp.DispEquipInfoBO;
import jp.co.ntt_f.ops.message.cs.equipinfoget.regintmeasdisp.regintmeasdisp.EngStrgbatInfoBO;
//CWK2-0075SP 追加開始
import jp.co.ntt_f.ops.message.cs.equipinfoget.regintmeasdisp.regintmeasdisp.EquipDetailInfoBO;
//CWK2-0075SP 追加終了
import jp.co.ntt_f.ops.message.cs.equipinfoget.regintmeasdisp.regintmeasdisp.EquipInfoBO;
import jp.co.ntt_f.ops.message.cs.equipinfoget.regintmeasdisp.regintmeasdisp.EquipStatInfoBO;
import jp.co.ntt_f.ops.message.cs.equipinfoget.regintmeasdisp.regintmeasdisp.IComAlarmBilStatGetRsltBO;
import jp.co.ntt_f.ops.message.cs.equipinfoget.regintmeasdisp.regintmeasdisp.IEquipInfo;
import jp.co.ntt_f.ops.message.cs.equipinfoget.regintmeasdisp.regintmeasdisp.IOptionDiv;
import jp.co.ntt_f.ops.message.cs.equipinfoget.regintmeasdisp.regintmeasdisp.InstBilInfoBO;
import jp.co.ntt_f.ops.message.cs.equipinfoget.regintmeasdisp.regintmeasdisp.ListInfoBO;
import jp.co.ntt_f.ops.message.cs.equipinfoget.regintmeasdisp.regintmeasdisp.ReTestBO;
import jp.co.ntt_f.ops.message.cs.equipinfoget.regintmeasdisp.regintmeasdisp.ReceptEquipGokiListInfoBO;
import jp.co.ntt_f.ops.message.cs.equipinfoget.regintmeasdisp.regintmeasdisp.ReceptEquipInfoBO;
import jp.co.ntt_f.ops.message.cs.equipinfoget.regintmeasdisp.regintmeasdisp.RegIntMeasRedispReplyMsgBO;
import jp.co.ntt_f.ops.message.cs.equipinfoget.regintmeasdisp.regintmeasdisp.SupplyInfoGetRsltBO;
import jp.co.ntt_f.ops.message.cs.equipinfoget.regintmeasdisp.regintmeasdisp.SystemNumInfoBO;
import jp.co.nttcom.parts.io.ComwareConfigAccessException;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 定間隔計測表示画面です。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] JDK 21.0.8, Raspberry 1.4.1, JClass 6.3</p>
 * <p>[履 歴] 2006/02/24 CWK2-0089 SI3 対応。</p>
 * <p>[履 歴] 2006/03/15 CWK2-0028 SI4 対応。</p>
 * <p>[履 歴] 2006/03/23 CWK2-0126 PT 対応。</p>
 * <p>[履 歴] 2006/04/18 CWK2-0023 SP 対応。</p>
 * <p>[履 歴] 2006/04/25 CWK2-0075 SP 対応。</p>
 * <p>[履 歴] 2006/06/19 CWK2-0136 PT2 対応。</p>
 * <p>[履 歴] 2006/07/06 CWK2-0243 PT2 対応。</p>
 * <p>[履 歴] 2006/07/11 CWK2-0303 PT2 対応。</p>
 * <p>[履 歴] 2006/07/27 CWK2-0256 PT2 対応。</p>
 * <p>[履 歴] 2006/11/17 CWK2-0016 S後 対応。</p>
 * <p>[履 歴] 2007/01/24 v2_2-14,49 変更</p>
 * <p>[履 歴] 2007/04/05 故障管理ID:0000267 対応</p>
 * <p>[履 歴] 2007/11/01 v3_1-99 変更</p>
 * <p>[履 歴] 2009/04/10 故障管理ID:0000587 対応</p>
 * <p>[履 歴] 2011/02/15 CW42-1283 PT 対応</p>
 * <p>[履 歴] 2011/02/22 CW42-1309 PT 対応</p>
 * <p>[履 歴] 2012/06/25 II-V1-5-7 変更</p>
 * <p>[履 歴] 2012/09/18 故障管理ID:0000588 対応</p>
 * <p>[履 歴] 2026/02/24 IV-V1-2-1 変更</p>
 * <p>Copyright(c) 2005,2027 NTT Anode Energy Corporation. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 福井 紀隆
 * @author 2006/02/24 伊藤 正顕 CWK2-0089 SI3 JTEST改善
 * @author 2006/03/15 伊藤 正顕 CWK2-0028 SI4 故障改修
 * @author 2006/03/23 伊藤 正顕 CWK2-0126 PT 故障改修
 * @author 2006/04/18 伊藤 正顕 CWK2-0023 SP 故障改修
 * @author 2006/04/25 伊藤 正顕 CWK2-0075 SP 故障改修
 * @author 2006/06/19 伊藤 正顕 CWK2-0136 PT2 故障改修
 * @author 2006/07/06 伊藤 正顕 CWK2-0243 PT2 故障改修
 * @author 2006/07/11 伊藤 正顕 CWK2-0303 PT2 故障修正
 * @author 2006/07/27 伊藤 正顕 CWK2-0256 PT2 故障修正
 * @author 2006/11/17 野崎 啓史 CWK2-0016 S後 故障対応
 * @author 2007/01/24 重井 真 v2_2-14,49 変更
 * @author 2007/04/05 金井 直子 故障管理ID:0000267 故障対応
 * @author 2007/11/01 原口 雅則 v3_1-99 変更
 * @author 2009/04/10 原口 雅則 故障管理ID:0000587 故障対応
 * @author 2011/02/15 宋 正訓 CW42-1283 PT 対応
 * @author 2011/02/22 宋 正訓 CW42-1309 PT 対応
 * @author 2012/06/25 林 範そく II-V1-5-7 変更
 * @author 2012/09/18 望月 祐希 故障管理ID:0000588 故障対応
 * @author 2012/06/25 竹村 昇丸 IV-V1-2-1 変更
 */
public class RegIntMeasDispCL extends AbstractOperationFrame implements
    // II-V1-5-7 変更行
    //ISortCondInputCallBack, IBilSrchCallBack, IMapSysTarget {
    ISortCondInputCallBack, IBilSrchCallBack {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: RegIntMeasDispCL.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * 機能ＩＤ(画面ＩＤ)です。
     */
    static final String FUNCTION_ID = "C080100";

    /**
     * 機能名（画面タイトル）です。
     */
    static final String FUNCTION_NAME = "定間隔計測表示";

    /**
     * 列幅です。
     */
    //v2_2-14 変更行
    //private static final int[] COLUMN_WIDTH = {126, 48, 256, 450};
    private static final int[] COLUMN_WIDTH = {126, 48, 256, 456};

    /**
     * デバッグログを出力するための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
        .getMessageHandlingHelper(RegIntMeasDispCL.class);

    //CWK2-0243PT2 追加開始
    /**
     * 通信異常の場合のメッセージＩＤです。
     */
    private static final String MESSAGE_ID_COMM_TRBL = "CC01008";

    /**
     * 業務規制中の場合のメッセージＩＤです。
     */
    private static final String MESSAGE_ID_RGLT_DURING = "CC01009";
    //CWK2-0243PT2 追加終了

    /**
     * スレッド排他です。
     */
    private final SingleThreadLock lock = new SingleThreadLock();

    /**
     * フィルタ項目パネルです。
     */
    private BasePanel basePanel = null;

    /**
     * 検索ボタン（バーコード番号検索）です。
     */
    private BaseButton buttonBarcdNumSrch = null;

    /**
     * 検索ボタン（ビル検索）です。
     */
    private BaseButton buttonBilSrch = null;

    /**
     * 閉じるボタンです。
     */
    private BaseButton buttonClose = null;

    /**
     * 設備状態比較ボタンです。
     */
    private BaseButton buttonEquipmentStateComparison = null;

    /**
     * 実行ボタンです。
     */
    private BaseButton buttonExecute = null;

    /**
     * ファイル出力ボタンです。
     */
    private BaseButton buttonFileOutput = null;

    /**
     * フィルタ実行ボタンです。
     */
    private BaseButton buttonFilterAct = null;

    /**
     * 入力履歴ボタンです。
     */
    private BaseButton buttonInputHistory = null;

    /**
     * 一時記録ボタンボタンです。
     */
    private BaseButton buttonMomentaryCache = null;

    /**
     * 印刷ボタンです。
     */
    private BaseButton buttonPrintOut = null;

    /**
     * 並べ替えボタンです。
     */
    private BaseButton buttonRearrangement = null;

    /**
     * 収容状況表示ボタンです。
     */
    private BaseButton buttonReceptSttnDisp = null;

    /**
     * リセットボタンです。
     */
    private BaseButton buttonReset = null;

    /**
     * 警報チェックボックスです。
     */
    private BaseCheckBox checkBoxAlarm = null;

    /**
     * 警報種別チェックボックスです。
     */
    private BaseCheckBox checkBoxAlarmKind = null;

    /**
     * 警報マスク中チェックボックスです。
     */
    private BaseCheckBox checkBoxAlarmMask = null;

    /**
     * 蓄電池供給設備チェックボックスです。
     */
    private BaseCheckBox checkBoxBatSupplyEquip = null;

    /**
     * 通信異常チェックボックスです。
     */
    private BaseCheckBox checkBoxCommTrbl = null;

    /**
     * ＤＩチェックボックスです。
     */
    private BaseCheckBox checkBoxDi = null;

    /**
     * エンジン設備チェックボックスです。
     */
    private BaseCheckBox checkBoxEngEquip = null;

    /**
     * 設備状態指定チェックボックスです。
     */
    private BaseCheckBox checkBoxEquipStat = null;

    /**
     * チェックボックスです。
     */
    private BaseCheckBox checkBoxMeasValue = null;

    /**
     * ＭＪチェックボックスです。
     */
    private BaseCheckBox checkBoxMj = null;

    /**
     * チェックボックスです。
     */
    private BaseCheckBox checkBoxMn = null;

    /**
     * 新設中チェックボックスです。
     */
    private BaseCheckBox checkBoxNew = null;

    /**
     * チェックボックスです。
     */
    private BaseCheckBox checkBoxPowerfail = null;

    /**
     * ＳＭＪチェックボックスです。
     */
    private BaseCheckBox checkBoxSmj = null;

    /**
     * チェックボックスです。
     */
    private BaseCheckBox checkBoxSt = null;

    /**
     * チェックボックスです。
     */
    private BaseCheckBox checkBoxStrgbatNm = null;

    /**
     * 試験中チェックボックスです。
     */
    private BaseCheckBox checkBoxTest = null;

    /**
     * チェックボックスです。
     */
    private BaseCheckBox checkBoxUs = null;

    /**
     * 画面を閉じる処理のファイル出力処理に失敗したことを示すフラグです。
     */
    private boolean closingException = false;

    /**
     * 定間隔計測ヘッダテーブルです。
     */
    private BaseTable columnHeaderTable = null;

    /**
     * 共有警報、ビル状態です。
     */
    private ComAlarmBilStatInfo comAlarmBilStatInfo;

    /**
     * コンボボックスです。
     */
    private BaseComboBox comboBoxEquipGoki = null;

    /**
     * コンボボックスです。
     */
    private BaseComboBox comboBoxFloor = null;

    /**
     * コンボボックスです。
     */
    private BaseComboBox comboBoxReceptEquipGoki = null;

    /**
     * コンボボックスです。
     */
    private BaseComboBox comboBoxSisnkai = null;

    /**
     * コンボボックスです。
     */
    private BaseComboBox comboBoxSotign = null;

    /**
     * コンボボックスです。
     */
    private BaseComboBox comboBoxSupply = null;

    /**
     * コンボボックスです。
     */
    private BaseComboBox comboBoxSystemNum = null;

    /**
     * 現在適応されているフィルタ項目オジェクトです。
     */
    private FilterObject currentFilterObject = null;

    /**
     * 再表示後このフィルタ項目に設定します。
     */
    private FilterObject setSelectionFilterObject = null;

    /**
     * 画面ＩＤ＋枝番（６桁）です。
     */
    private String gamenId = null;

    /**
     * 初期処理正常起動フラグです。
     */
    private boolean initSuccessFlag = false;

    /**
     * 設置ビル情報です。
     */
    private InstBilInfoBO instBilInfoBO;

    /**
     * コンテントペインです。
     */
    private JPanel jContentPane = null;

    /**
     * ラベルです。
     */
    private BaseLabel labelBill = null;

    /**
     * ラベルです。
     */
    private BaseLabel labelBillStat = null;

    /**
     * 共有警報ラベルです。
     */
    private BaseLabel labelComInfo = null;

    /**
     * ラベルです。
     */
    private BaseLabel labelEigyo = null;

    /**
     * ラベルです。
     */
    private BaseLabel labelEngInst = null;

    /**
     * ラベルです。
     */
    private BaseLabel labelEquipGoki = null;

    /**
     * フィルタ表示中ラベルです。
     */
    private BaseLabel labelFilterDisp = null;

    /**
     * ラベルです。
     */
    private BaseLabel labelFloor = null;

    /**
     * ラベルです。
     */
    private BaseLabel labelReceptEquipGoki = null;

    /**
     * ラベルです。
     */
    private BaseLabel labelSc = null;

    /**
     * ラベルです。
     */
    private BaseLabel labelSisnkai = null;

    /**
     * ラベルです。
     */
    private BaseLabel labelSiten = null;

    /**
     * ラベルです。
     */
    private BaseLabel labelSotign = null;

    /**
     * ラベルです。
     */
    private BaseLabel labelStat = null;

    /**
     * ラベルです。
     */
    private BaseLabel labelSupply = null;

    /**
     * ラベルです。
     */
    private BaseLabel labelSystemNum = null;

    /**
     * パネルです。
     */
    private BasePanel panelAlarmKind = null;

    /**
     * パネルです。
     */
    private BasePanel panelAlarmKindDetail = null;

    /**
     * パネルです。
     */
    private BasePanel panelBatEng = null;

    /**
     * ビルパネルです。
     */
    private BasePanel panelBill = null;

    /**
     * パネルです。
     */
    private BasePanel panelDispInfoFilter = null;

    /**
     * 設備フィルタパネルです。
     */
    private BasePanel panelEquipmentFilter = null;

    /**
     * パネルです。
     */
    private BasePanel panelEquipStat = null;

    /**
     * 設備状態詳細指定パネルです。
     */
    private BasePanel panelEquipStatDetail = null;

    /**
     * パネルです。
     */
    private BasePanel panelGroupEquipGoki = null;

    /**
     * パネルです。
     */
    private BasePanel panelReceptEquip = null;

    /**
     * ラジオボタンです。
     */
    private BaseRadioButton radioButtonBarcdNumSrch = null;

    /**
     * ラジオボタンです。
     */
    private BaseRadioButton radioButtonBatEng = null;

    /**
     * ラジオボタンです。
     */
    private BaseRadioButton radioButtonBSeries = null;

    /**
     * ラジオボタンです。
     */
    private BaseRadioButton radioButtonBuildingSearch = null;

    /**
     * ラジオボタンです。
     */
    private BaseRadioButton radioButtonGroupSotignEquipGoki = null;

    /**
     * ラジオボタンです。
     */
    private BaseRadioButton radioButtonMSeries = null;

    /**
     * ラジオボタンです。
     */
    private BaseRadioButton radioButtonReceptEquip = null;

    /**
     * 定間隔計測再表示応答電文です。
     */
    private RegIntMeasRedispReplyMsgBO regIntMeasRedispReplyMsgBO;

    /**
     * 収容装置・号器リスト情報（Ｂ系）です。
     */
    private ReceptEquipGokiListInfoBO[] receptEquipGokiListInfoBSeriesBO = null;

    /**
     * 収容装置・号器リスト情報（Ｍ系）です。
     */
    private ReceptEquipGokiListInfoBO[] receptEquipGokiListInfoMSeriesBO = null;

    /**
     * 定間隔計測表示受取パラメータです。
     */
    private IRegIntMeasDispCP regIntMeasDispCP = null;

    /**
     * 定間隔計測取得間隔（秒単位）です。
     */
    private long regIntMeasInterval;

    /**
     * スクロールペインです。
     */
    private JScrollPane scrollPaneFilterItem = null;

    /**
     * 並べ替え画面遷移パラメータです。
     */
    private SortCondInputCP sortCondInputCP = null;

    /**
     * 定間隔計測表示タブペインです。
     */
    private BaseTabbedPane tabbedPane = null;

    /**
     * 定間隔計測テーブル 1 です。
     */
    private BaseTable table1 = null;

    /**
     * 定間隔計測テーブル 2 です。
     */
    private BaseTable table2 = null;

    /**
     * テーブル行並べ替え比較関数です。
     */
    private Comparator tableComparator;

    /**
     * テーブルパネルです。
     */
    private BasePanel tablePanel = null;

    /**
     * テキストフィールドです。
     */
    private BaseTextField textFieldBarcdNum = null;

    /**
     * テキストフィールドです。
     */
    private BaseTextField textFieldBill = null;

    /**
     * テキストフィールドです。
     */
    private BaseLabel textFieldBSeries = null;

    /**
     * 通信異常ラベルです。
     */
    private BaseLabel textFieldCommTrbl = null;

    /**
     * テキストフィールドです。
     */
    private BaseTextField textFieldEigyo = null;

    /**
     * ＥＮＧラベルです。
     */
    private BaseLabel textFieldEng = null;

    /**
     * テキストフィールドです。
     */
    private BaseTextField textFieldEngInst = null;

    /**
     * 入局中ラベルです。
     */
    private BaseLabel textFieldEntering = null;

    /**
     * 停電ラベルです。
     */
    private BaseLabel textFieldPowerfail = null;

    /**
     * 停電マスク中ラベルです。
     */
    private BaseLabel textFieldPowerfailMask = null;

    /**
     * テキストフィールドです。
     */
    private BaseTextField textFieldSc = null;

    /**
     * テキストフィールドです。
     */
    private BaseTextField textFieldSiten = null;

    /**
     * 特定作業ラベルです。
     */
    private BaseLabel textFieldSpecifyWork = null;

    /**
     * 画面文字編集処理の補助です。
     */
    private TextHelper textHelper = null;

    /**
     * タイマーです。
     */
    private Timer timer = new Timer();

    /**
     * タイマタスクです。
     */
    private RegIntMeasDispTimerTask timerTask = null;

    /**
     * ユーザ入力保持情報です。
     */
    private UserInputMemory userInputMemory;

    /**
     * システム番号情報です。
     */
    private SystemNumInfoBO[] systemNumInfoBO;

    /**
     * 供給先情報です。
     */
    private SupplyInfoGetRsltBO[] supplyInfoGetRsltBO;

    /**
     * 収容設備情報（Ｍ系）です。
     */
    private ReceptEquipInfoBO[] receptEquipInfoM;

    /**
     * 通信異常警報（Ｍ系）情報
     */
    private CommTrblAlarmMSeriesBO[] commTrblAlarmMSeriesBO;

    /**
     * 通信異常警報（Ｂ系）情報
     */
    private CommTrblAlarmBSeriesBO[] commTrblAlarmBSeriesBO;

    /**
     * ＲＥ試験中情報
     */
    private ReTestBO[] reTestBO;

    //CWK2-0075SP 追加開始
    /**
     * 設備詳細情報
     */
    private EquipDetailInfoBO[] equipDetailInfoBO = null;
    //CWK2-0075SP 追加終了

    /**
     * 設備状態情報
     */
    private EquipStatInfoBO[] equipStatInfoBO;

    /**
     * エンジン・蓄電池時間保持リストです。
     */
    private ArrayList engStrgbatTimeCacheList = null;

    //CWK2-0028SI4 追加開始
    /**
     * 入力履歴ファイル出力ビルIDです。
     */
    private String outputBillId = null;

    /**
     * 入力履歴ファイル出力東西OPC識別CDです。
     */
    private int outputOpssbtCd = NullValueConstants.INT_NULL;

    /**
     * 入力履歴ファイル出力フィルター項目です。
     */
    private FilterObject outputFilterObject = null;
    //CWK2-0028SI4 追加終了

    //CWK2-0126PT 追加開始
    /**
     * 検索処理実行時タイムスタンプです。
     */
    private long srchTimestamp = NullValueConstants.LONG_NULL;

    /**
     * 検索処理実行エラーフラグです。
     */
    private boolean srchErrFlg = false;

    /**
     * 入力履歴選択システム番号コンボボックスです。
     */
    private String selectedSystemNum = null;

    /**
     * タイマーキャンセルフラグです。
     */
    private boolean timerCancelFlg = false;
    //CWK2-0126PT 追加終了

    //CWK2-0023SP 追加開始
    /**
     * 計測値取得要否フラグです。
     */
    private boolean keisokuValGetFlg = true;
    //CWK2-0023SP 追加終了

    /**
     * ビル検索画面パラメータです。
     */
    private BilDataCP bilDataCP;

    //CWK2-0243PT2 追加開始
    /**
     * 計測値エラーコード（通信異常）判定フラグです。
     */
    private boolean commTroubleFlg = false;

    /**
     * 計測値エラーコード（業務規制中）判定フラグです。
     */
    private boolean rgltDuringFlg = false;
    //CWK2-0243PT2 追加終了

    //CWK2-0256PT2 追加開始
    /**
     * ビル検索画面です。
     */
    private BilSrchCL bilSrchCL = null;
    //CWK2-0256PT2 追加終了

    //v2_2-14 追加開始
    /**
     * Ｍ系異常設備の凡例パネルです。
     */
    private BasePanel panelMainTroubleNotes = null;

    /**
     * Ｍ系異常設備の凡例ラベル１です。
     */
    private BaseLabel labelMainTroubleNotes1 = null;

    /**
     * Ｍ系異常設備の凡例ラベル２です。
     */
    private BaseLabel labelMainTroubleNotes2 = null;

    /**
     * Ｍ系異常設備の凡例ラベル３です。
     */
    private BaseLabel labelMainTroubleNotes3 = null;
    //v2_2-14 追加終了
    
    //IV-V1-2-1 追加開始
    /**
    * スクロールペインです。
    */
    private JScrollPane sPane;
    //IV-V1-2-1 追加終了

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public RegIntMeasDispCL() {

        //IV-V1-2-1 修正行
        //super(true, true, 950);
        super(true, true, 950 + GraphicsUtil.WINDOW_MARGIN_LEFT + GraphicsUtil.WINDOW_MARGIN_RIGHT);
        initialize();

    }

    /**
     * <p>[概 要] 入力履歴ファイル出力ビルIDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0028SI4対応により追加。</p>
     * @param newOutputBillId 入力履歴ファイル出力ビルID
     */
    void setOutputBillId(String newOutputBillId) {

        this.outputBillId = newOutputBillId;
    }

    /**
     * <p>[概 要] 入力履歴ファイル出力東西OPC識別CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0028SI4対応により追加。</p>
     * @param newOutputOpssbtCd 入力履歴ファイル出力東西OPC識別CD
     */
    void setOutputOpssbtCd(int newOutputOpssbtCd) {

        this.outputOpssbtCd = newOutputOpssbtCd;
    }

    /**
     * <p>[概 要] 入力履歴ファイル出力フィルター項目を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0028SI4対応により追加。</p>
     */
    void setOutputFilterObject() {

        this.outputFilterObject = createFilterObject();
    }

    /**
     * <p>[概 要] 検索処理実行時タイムスタンプを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0126PT対応により追加。</p>
     * @param newSrchTimestamp 検索処理実行時タイムスタンプ
     */
    void setSrchTimestamp(long newSrchTimestamp) {

        this.srchTimestamp = newSrchTimestamp;
    }

    /**
     * <p>[概 要] 検索処理実行時タイムスタンプを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0126PT対応により追加。</p>
     * @return 検索処理実行時タイムスタンプ
     */
    long getSrchTimestamp() {

        return srchTimestamp;
    }

    /**
     * <p>[概 要] 検索処理実行エラーフラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0126PT対応により追加。</p>
     * @param newSrchErrFlg 検索処理実行エラーフラグ
     */
    void setSrchErrFlg(boolean newSrchErrFlg) {

        this.srchErrFlg = newSrchErrFlg;
    }

    /**
     * <p>[概 要] タイマーキャンセルフラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0126PT対応により追加。</p>
     * @return タイマーキャンセルフラグ
     */
    boolean getTimerCancelFlg() {

        return timerCancelFlg;
    }

    /**
     * <p>[概 要] タイマーキャンセルフラグ設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0126PT対応により追加。</p>
     * @param newTimerCancelFlg タイマーキャンセルフラグ
     */
    void setTimerCancelFlg(boolean newTimerCancelFlg) {

        this.timerCancelFlg = newTimerCancelFlg;
    }

    /**
     * <p>[概 要] 計測値取得要否フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0023SP対応により追加。</p>
     * @return 計測値取得要否フラグ
     */
    boolean isKeisokuValGetFlg() {

        return keisokuValGetFlg;
    }

    /**
     * <p>[概 要] 計測値取得要否フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0023SP対応により追加。</p>
     * @param newKeisokuValGetFlg 計測値取得要否フラグ
     */
    void setKeisokuValGetFlg(boolean newKeisokuValGetFlg) {

        this.keisokuValGetFlg = newKeisokuValGetFlg;
    }

    /**
     * <p>[概 要] ビル検索画面パラメータで画面のビルを更新します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    void updateBilData() {

        if (bilDataCP != null) {

        if (bilDataCP.getSitenNm() == null) {
            getTextFieldSiten().setText("？？？？？");
        } else {
            getTextFieldSiten().setText(bilDataCP.getSitenNm());
        }
        if (bilDataCP.getEigyoNm() == null) {
            getTextFieldEigyo().setText("？？？？？");
        } else {
            getTextFieldEigyo().setText(bilDataCP.getEigyoNm());
        }

        if (bilDataCP.getScNm() == null) {
            getTextFieldSc().setText("？？？？？？？？？？");
        } else {
            getTextFieldSc().setText(bilDataCP.getScNm());
        }

        String bill = this.textHelper.createBillText(bilDataCP.getBillRank(),
            bilDataCP.getBillNm());
        getTextFieldBill().setText(bill);

        String billTooltip = TextHelper.createBillToolTipText(bilDataCP
            .getBillKnm(), bilDataCP.getSisnkaiNm());
        getTextFieldBill().setToolTipText(billTooltip);

        getTextFieldEngInst().setText("");
        bilDataCP = null;
        }
    }

    /**
     * <p>[概 要] ビル検索画面から遷移パラメータを受けます。</p>
     * <p>[詳 細] java.lang.List のエレメントのインスタンスは BilDataCP です。</p>
     * <p>[備 考] 特にありません。</p>
     * @param parameters ビル検索画面から受け取った遷移パラメータ
     */
    public void bilSrchCallBack(List parameters) {

        if (parameters != null && parameters.size() == 1) {

            bilDataCP = (BilDataCP) parameters.get(0);
            if (MHH.isDebug()) {
                MHH.debug("ビル検索から結果を受け取りました 結果[" + bilDataCP.toString() + "]");
            }

            // ダイアログ表示ボタンのイベント処理を非同期で行うスレッド
            SrchButtonBilPushEventThread smplThrd = new SrchButtonBilPushEventThread(
                this, bilDataCP.getOpssbtCd(), bilDataCP.getBillId(), null);
            smplThrd.start();
        }

        this.show();
    }

    /**
     * <p>[概 要] 画面終了時に呼ばれます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 遷移元へのコールバックは行いません。</p>
     */
    public void closeActionPerformed() {
        timer.cancel();
        try {
            //CWK2-0028SI4 追加開始
            //if (userInputMemory != null) {
            if (outputBillId != null && outputOpssbtCd != NullValueConstants.INT_NULL) {
                if (userInputMemory == null) {
                    userInputMemory = new UserInputMemory();
                }
                userInputMemory.setBillId(outputBillId);
                userInputMemory.setOpssbtCd(outputOpssbtCd);

                //RegIntMeasDispHistoryIOHelper.outputFile(this, userInputMemory,
                //    currentFilterObject);

                RegIntMeasDispHistoryIOHelper.outputFile(this, userInputMemory,
                        outputFilterObject);
                //CWK2-0028SI4 追加終了
            }
            super.dispose();

            CloseButtonPushEventThread closeButtonPushEventThread = new CloseButtonPushEventThread(
                this);
            closeButtonPushEventThread.start();
        } catch (ComwareConfigAccessException e) {
            ErrorLogHelper logHelper = new ErrorLogHelper();
            logHelper.setExecutorName(FUNCTION_NAME);
            logHelper.setUserId((ClientCommonInfo.getInstance()).getUserId());
            logHelper.setMessageId("CZ00112");
            logHelper.setException(e);
            logHelper.writeLog();
            closingException = true;
        }
    }

    /**
     * <p>[概 要] 初期通信処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public void displayRegIntMeasDisp() {

        if (this.regIntMeasDispCP == null) {
            this.regIntMeasDispCP = new RegIntMeasDispCP();
        }

        //CWK2-0028SI4 追加開始
        // 入力履歴ファイル出力用のフィルタ項目を設定
        this.outputFilterObject = createFilterObject();
        //CWK2-0028SI4 追加終了

        currentFilterObject = createFilterObject();
        switch (regIntMeasDispCP.getType()) {

        case IRegIntMeasDispCP.TYPE_BAT:
            // 蓄電池
            currentFilterObject
                .setEquipFilterOption(FilterObject.OPTION_STRGBAT_ENG);
            currentFilterObject.setStrgbatSupplyEquip(true);
            getRadioButtonBatEng().setSelected(true);
            getCheckBoxBatSupplyEquip().setSelected(true);
            setSelectionFilterObject = currentFilterObject;
            // フィルタ表示中ラベルの点灯状態を設定
            getLabelFilterDisp().setEnabled(true);
            break;
        case IRegIntMeasDispCP.TYPE_ENG:
            // エンジン
            currentFilterObject
                .setEquipFilterOption(FilterObject.OPTION_STRGBAT_ENG);
            currentFilterObject.setEngEquip(true);
            getRadioButtonBatEng().setSelected(true);
            getCheckBoxEngEquip().setSelected(true);
            setSelectionFilterObject = currentFilterObject;
            // フィルタ表示中ラベルの点灯状態を設定
            getLabelFilterDisp().setEnabled(true);
            break;
        case IRegIntMeasDispCP.TYPE_EQUIP:
            // 設備
            currentFilterObject.setSelectedEquipGokiDivId(regIntMeasDispCP
                .getSotiId());
            setSelectionFilterObject = currentFilterObject;
            // フィルタ表示中ラベルの点灯状態を設定
            getLabelFilterDisp().setEnabled(true);
            break;
        case IRegIntMeasDispCP.TYPE_BILL:
            // ビル
            break;
        default:
            // 上記以外
            break;
        }

        switch (regIntMeasDispCP.getType()) {
        case IRegIntMeasDispCP.TYPE_BAT:
            // falls through
        case IRegIntMeasDispCP.TYPE_ENG:
            // falls through
        case IRegIntMeasDispCP.TYPE_EQUIP:
            // falls through
        case IRegIntMeasDispCP.TYPE_BILL:
            this.showTableTab();
            // 他画面起動
            ScrInitOtherEventThread scrInitOtherEventThread = new ScrInitOtherEventThread(
                this, regIntMeasDispCP);
            scrInitOtherEventThread.start();

            break;
        default:
            this.showFilterTab();
            // メニューインジケータ起動
            ScrInitMenuEventThread scrInitMenuEventThread = new ScrInitMenuEventThread(
                this);
            scrInitMenuEventThread.start();
            break;
        }
    }

    /**
     * <p>[概 要] 画面表示内容のクリアを行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param filterItemResetFlag フィルタ項目リセットフラグ
     */
    void clearDisplayInfo(boolean filterItemResetFlag) {

        comboBoxActionFlag = false;
        clearDisplayInfoElseSystemNum();
        // コンボボックスデータをクリア
        comboBoxSystemNum.removeAllBaseComboBoxItem();
        this.systemNumInfoBO = null;
        this.instBilInfoBO = null;
        systemNumInfoBO = null;
        equipStatInfoBO = null;
        engStrgbatTimeCacheList = null;

        if (filterItemResetFlag) {
            resetFilterItems();
            this.currentFilterObject = createFilterObject();
            // フィルタ表示中ラベルの消灯状態
            labelFilterDisp.setEnabled(false);
        }

        // ヘッダボタンの活性化制御
        setEnabledHeaderButtons(false);
        // 設備状態比較ボタンの活性化制御
        setEnabledEquipmentStateComparison(false);
        setEnabledButtonExecute(false);
        setEnabledTabbedPane(false);
        //CWK2-0126PT 行追加
        setEnabledSystemNum(false);

        comboBoxActionFlag = true;
        buttonFilterAct.setEnabled(false);
    }

    /**
     * <p>[概 要] フィルタ表示中ラベルの点灯状態を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param b 点灯状態
     */
    void setEnabledFilterDisp(boolean b) {
        // フィルタ表示中ラベルの消灯状態
        labelFilterDisp.setEnabled(b);
    }
    /**
     * <p>[概 要] 画面表示内容のクリアを行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    void clearDisplayInfoElseHeaderInfo() {

        clearDisplayInfoElseSystemNum();
        // コンボボックスデータをクリア
        getComboBoxSystemNum().removeAllBaseComboBoxItem();
        this.systemNumInfoBO = null;
        this.instBilInfoBO = null;
        systemNumInfoBO = null;
        commTrblAlarmMSeriesBO = null;
        commTrblAlarmBSeriesBO = null;
        reTestBO = null;
        equipStatInfoBO = null;
        engStrgbatTimeCacheList = null;
    }

    /**
     * <p>[概 要] システム番号コンボボックス以外の画面表示内容のクリアを行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    void clearDisplayInfoElseSystemNum() {

        // テキストフィールドのクリア
        getTextFieldSiten().setText("");
        getTextFieldEigyo().setText("");
        getTextFieldSc().setText("");
        getTextFieldBill().setText("");
        getTextFieldEngInst().setText("");

        // ビルツールチップテキストのクリア
        getTextFieldBill().setToolTipText(null);

        // コンボボックスデータをクリア
        getComboBoxFloor().removeAllBaseComboBoxItem();
        getComboBoxSupply().removeAllBaseComboBoxItem();
        this.supplyInfoGetRsltBO = null;
        getComboBoxSisnkai().removeAllBaseComboBoxItem();
        getComboBoxSotign().removeAllBaseComboBoxItem();
        getComboBoxEquipGoki().removeAllBaseComboBoxItem();
        getComboBoxReceptEquipGoki().removeAllBaseComboBoxItem();

        this.receptEquipGokiListInfoBSeriesBO = null;
        this.receptEquipGokiListInfoMSeriesBO = null;
        this.receptEquipInfoM = null;
        // ビル状態、設備状態をすべて消灯に設定
        updateComAlarmBilStatInfo(null);
        // テーブル行情報のクリア
        table1.removeAllData();
        table2.removeAllData();
        this.setEnabledButtonFilterAct(false);
    }

    /**
     * <p>[概 要] 「設備監視画面表示要求」表示対象画面初期化処理を行います。</p>
     * <p>[詳 細] 画面初期化処理の後、画面が表示されます。</p>
     * <p>[備 考] 画面初期化処理のロジックをここで記述します。</p>
     * <p>[履 歴] 2012/06/25 II-V1-5-7 削除</p>
     */
    //public void dispMapSys() {
    //
    //    this.displayRegIntMeasDisp();
    //}

    /**
     * <p>[概 要] 画面ＩＤ＋枝番（６桁）を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 画面ＩＤ＋枝番（６桁）
     */
    public String getGamenId() {

        return gamenId;
    }

    /**
     * <p>[概 要] 定間隔計測表示受取パラメータを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 定間隔計測表示受取パラメータ
     */
    public IRegIntMeasDispCP getRegIntMeasDispCP() {

        return regIntMeasDispCP;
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
     * <p>[概 要] 「設備監視画面表示要求」表示対象画面の表示可能フラグを返します。</p>
     * <p>[詳 細] 表示可能フラグに関しては、trueは表示可能となり、falseは表示不可能となります。</p>
     * <p>[備 考] 「設備監視画面表示要求」表示対象画面の表示可能フラグを</p>
     * <p>[備 考] 決定するためのロジックをここで記述します。</p>
     * <p>[履 歴] 2012/06/25 II-V1-5-7 削除</p>
     * @return 「設備監視画面表示要求」表示対象画面の表示可能フラグ
     */
    //public boolean isCanVisibleMapSys() {
    //
    //    return true;
    //}

    /**
     * <p>[概 要] ダイアログのボタン押下結果を受けます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param answer ボタン押下結果
     */
    public void receiveDialogAnswer(int answer) {

        if (!initSuccessFlag) {
            // 初期表示時で画面が正常に起動できなかったときは画面を閉じる。
            this.cancelTimer();
            this.dispose();
        }
        if (closingException) {
            super.dispose();
            CloseButtonPushEventThread closeButtonPushEventThread = new CloseButtonPushEventThread(
                this);
            closeButtonPushEventThread.start();
        }
    }

    /**
     * <p>[概 要] 「設備監視画面表示要求」表示対象画面表示パラメータを渡すメソッドです。</p>
     * <p>[詳 細] 設備監視画面表示要求接続管理機能のためのリストを引数に渡します。</p>
     * <p>[備 考] reqBOから必要な値取り出すロジックをここで記述します。</p>
     * <p>[履 歴] 2012/06/25 II-V1-5-7 削除</p>
     * @param newReqBO 画面表示パラメータ
     */
    //public void receiveMapSysParameter(IEmScrDispReqBO newReqBO) {
    //
    //    if (MHH.isDebug()) {
    //        MHH.debug("「設備監視画面表示要求」画面表示パラメータ[" + newReqBO + "]");
    //    }
    //    RegIntMeasDispCP cp = new RegIntMeasDispCP();
    //    cp.setBillId(newReqBO.getBilId());
    //    cp.setEigyoCd(newReqBO.getEigyoCd());
    //    cp.setSitenCd(newReqBO.getSitenCd());
    //    cp.setOpssbtCd(newReqBO.getOpcSbtCd());
    //    cp.setScCd(newReqBO.getScCd());
    //    cp.setType(RegIntMeasDispCP.TYPE_BILL);
    //    this.receiveParentParameter(cp);
    //}

    /**
     * <p>[概 要] 定間隔計測表示画面受取パラメータを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newRegIntMeasDispCP 定間隔計測表示画面受取パラメータ
     */
    public void receiveParentParameter(IRegIntMeasDispCP newRegIntMeasDispCP) {

        this.regIntMeasDispCP = newRegIntMeasDispCP;

        if (MHH.isDebug()) {
            MHH.debug("画面引継ぎパラメータ[" + regIntMeasDispCP + "]");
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
        MHH.debug("テーブルの並べ替えを行います");

        // 並べ替え条件入力画面から受け取った遷移パラメータ情報を設定
        this.sortCondInputCP = newSortCondInputCP;

        new SortEventThread(this, TableRowComparator.createComparator(sortCondInputCP)).start();
    }

    /**
     * <p>[概 要] 並べ替えボタンのアクションイベントを行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param e アクションイベント
     */
    private void buttonRearrangementActionPerformed(ActionEvent e) {

        SortCondInputCL sortCondInputCL = new SortCondInputCL(this,
            TableRowComparator.SORT_ITEM);
        sortCondInputCL.displaySortCondInput();
    }

    /**
     * <p>[概 要] タイマが起動していた場合タイマを停止します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    void cancelTimer() {

        if (this.timerTask != null) {
            MHH.debug("タイマを停止します");
            timerTask.cancel();
            this.timerTask = null;
        }
    }

    /**
     * <p>[概 要] タイマが起動しているかどうか判定をおこないます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return タイマが起動している場合 true 停止している場合 false
     */
    boolean isTimerAlived() {

        return this.timerTask != null;
    }

    /**
     * <p>[概 要] フィルタ項目オジェクトを作成し返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return フィルタ項目オジェクト
     */
    FilterObject createFilterObject() {

        FilterObject filterObject = new FilterObject();

        // フロアコンボボックスの選択
        RegIntMeasDispComboBoxItem selection = (RegIntMeasDispComboBoxItem) getComboBoxFloor()
            .getSelectedItem();
        if (selection != null) {
            filterObject.setSelectedFloorCd(selection.getIntCode());
        }

        // システム番号コンボボックスの選択
        BaseComboBoxItem selectionBaseComboBoxItem = (BaseComboBoxItem) getComboBoxSystemNum()
            .getSelectedItem();
        if (selectionBaseComboBoxItem != null) {
            filterObject.setSelectedSystemNum(selectionBaseComboBoxItem
                .getCode());
        }
        // 供給先コンボボックスの選択
        selection = (RegIntMeasDispComboBoxItem) getComboBoxSupply()
            .getSelectedItem();
        if (selection != null) {
            filterObject.setSelectedSupplyCd(selection.getIntCode());
        }
        // 資産管理会社コンボボックスの選択
        selection = (RegIntMeasDispComboBoxItem) getComboBoxSisnkai()
            .getSelectedItem();
        if (selection != null) {
            filterObject.setSelectedSisnkaiCd(selection.getIntCode());
        }

        // オプション指定
        if (getRadioButtonGroupSotignEquipGoki().isSelected()) {
            // 群・設備・号器指定ラジオボタン選択状態
            filterObject
                .setEquipFilterOption(FilterObject.OPTION_GUN_EQUIP_GOKI);
        } else if (getRadioButtonBatEng().isSelected()) {
            // 蓄電池・エンジン指定ラジオボタン選択状態
            filterObject.setEquipFilterOption(FilterObject.OPTION_STRGBAT_ENG);
        } else if (getRadioButtonReceptEquip().isSelected()) {
            // 収容装置指定ラジオボタン選択状態
            filterObject.setEquipFilterOption(FilterObject.OPTION_RECEPT_EQUIP);
        }
        // 装置群コンボボックスの選択
        selection = (RegIntMeasDispComboBoxItem) getComboBoxSotign()
            .getSelectedItem();
        if (selection != null) {
            filterObject.setSelectedSotignCd(selection.getIntCode());
        }
        // 設備、号器コンボボックスの選択
        EquipGokiComboBoxItem selection2 = (EquipGokiComboBoxItem) getComboBoxEquipGoki()
            .getSelectedItem();
        if (selection2 != null && selection2.getDispEquipInfo() != null) {
            filterObject.setSelectedEquipGokiDivId(selection2
                .getDispEquipInfo().getDivId());
        }

        // 蓄電池供給設備チェックボックスの選択状態
        filterObject.setStrgbatSupplyEquip(getCheckBoxBatSupplyEquip()
            .isSelected());
        // エンジン設備チェックボックスの選択状態
        filterObject.setEngEquip(getCheckBoxEngEquip().isSelected());

        if (getRadioButtonMSeries().isSelected()) {
            // Ｍ系ラジオボタン選択状態
            filterObject.setMREFlag(FilterObject.OPTION_M);
        } else {
            // Ｂ系ラジオボタン選択状態
            filterObject.setMREFlag(FilterObject.OPTION_B);
        }

        // 収容装置・号器コンボボックスアイテム
        EquipComboBoxItem selectionEquipComboBoxItem = (EquipComboBoxItem) getComboBoxReceptEquipGoki()
            .getSelectedItem();
        if (selectionEquipComboBoxItem != null
            && selectionEquipComboBoxItem.getEquipGokiListInfoBO() != null) {
            ReceptEquipGokiListInfoBO receptInfo = selectionEquipComboBoxItem
                .getEquipGokiListInfoBO();
            filterObject.setReceptKind(receptInfo.getReceptKind());

            filterObject.setReceptBillId(userInputMemory.getBillId(),
                receptInfo.getBillId());
            filterObject.setReceptDivId(receptInfo.getDivId());
        }

        filterObject.setEquipStat(getCheckBoxEquipStat().isSelected());
        filterObject.setAlarmMask(getCheckBoxAlarmMask().isSelected());
        filterObject.setTest(getCheckBoxTest().isSelected());
        filterObject.setNewT(getCheckBoxNew().isSelected());

        filterObject.setAlarmKind(getCheckBoxAlarmKind().isSelected());
        filterObject.setSmj(getCheckBoxSmj().isSelected());
        filterObject.setMj(getCheckBoxMj().isSelected());
        filterObject.setCommTrbl(getCheckBoxCommTrbl().isSelected());
        filterObject.setPowerfail(getCheckBoxPowerfail().isSelected());
        filterObject.setMn(getCheckBoxMn().isSelected());
        filterObject.setSt(getCheckBoxSt().isSelected());
        filterObject.setUs(getCheckBoxUs().isSelected());
        filterObject.setDi(getCheckBoxDi().isSelected());

        filterObject.setAlarm(getCheckBoxAlarm().isSelected());
        filterObject.setMeasValue(getCheckBoxMeasValue().isSelected());
        filterObject.setStrgbatNm(getCheckBoxStrgbatNm().isSelected());
        return filterObject;
    }

    /**
     * <p>[概 要] 設置ビル情報を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 設置ビル情報
     */
    InstBilInfoBO getInstBilInfoBO() {

        return instBilInfoBO;
    }

    /**
     * <p>[概 要] 定間隔計測表示タブペインを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 定間隔計測表示タブペイン
     */
    BaseTabbedPane getTabbedPane() {

        if (tabbedPane == null) {

            tabbedPane = new BaseTabbedPane();
            tabbedPane.setTabPlacement(BaseTabbedPane.TOP);
            tabbedPane.setLocation(10, 155);
            //tabbedPane.setSize(920, 420);
            tabbedPane.setSize(920, 413);
            tabbedPane.setOpaque(false);
            tabbedPane.addTab("フィルタ項目", getScrollPaneFilterItem());
            tabbedPane.addTab("定間隔計測", getTablePanel());
            tabbedPane.setBackground(BaseColorConstants.BACK_WIDGETS);
        }
        return tabbedPane;
    }

    /**
     * <p>[概 要] ユーザ入力保持情報を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ユーザ入力保持情報
     */
    UserInputMemory getUserInputMemory() {

        return userInputMemory;
    }

    /**
     * <p>[概 要] フィルタ項目を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newCurrentFilterObject フィルタ項目
     */
    void setCurrentFilterObject(FilterObject newCurrentFilterObject) {

        currentFilterObject = newCurrentFilterObject;
        setSelectionFilterObject = newCurrentFilterObject;
        this.setDispFilterObject(setSelectionFilterObject);

    }

    /**
     * <p>[概 要] フィルタ項目を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newFilterObject フィルタ項目
     */
    void setDispFilterObject(final FilterObject newFilterObject) {

        if (!SwingUtilities.isEventDispatchThread()) {
            SwingUtilities.invokeLater(new Runnable() {
                public void run() {
                    setDispFilterObject(newFilterObject);
                }
            });
            return;
        }
        this.comboBoxActionFlag = false;

        // フロアコンボボックスの選択
        setComboBoxSelection(comboBoxFloor, newFilterObject
            .getSelectedFloorCd());

        // システム番号コンボボックスの選択
        //CWK2-0126PT 追加開始
        selectedSystemNum = newFilterObject.getSelectedSystemNum();
        //CWK2-0126PT 追加終了
        setSelectionBaseComboBoxItem(comboBoxSystemNum, newFilterObject
            .getSelectedSystemNum());

        // 供給先コンボボックスの選択
        setComboBoxSelection(comboBoxSupply, newFilterObject
            .getSelectedSupplyCd());

        // 資産管理会社コンボボックスの選択
        setComboBoxSelection(comboBoxSisnkai, newFilterObject
            .getSelectedSisnkaiCd());

        // オプション指定
        switch (newFilterObject.getEquipFilterOption()) {
        case FilterObject.OPTION_GUN_EQUIP_GOKI:
            // 群・設備・号器指定ラジオボタン選択状態
            getRadioButtonGroupSotignEquipGoki().setSelected(true);
            break;
        case FilterObject.OPTION_STRGBAT_ENG:
            // 蓄電池・エンジン指定ラジオボタン選択状態
            getRadioButtonBatEng().setSelected(true);
            break;
        case FilterObject.OPTION_RECEPT_EQUIP:
            // 収容装置指定ラジオボタン選択状態
            getRadioButtonReceptEquip().setSelected(true);
            break;
        default:
            break;
        }

        // 装置群コンボボックスの選択
        setComboBoxSelection(comboBoxSotign, newFilterObject
            .getSelectedSotignCd());
        filterComboBoxEquipGoki();
        // 設備・号器コンボボックスの選択
        if (newFilterObject
            .getSelectedEquipGokiDivId() != null) {
            this.comboBoxActionFlag = false;
            setComboBoxSelection(comboBoxEquipGoki, newFilterObject
                .getSelectedEquipGokiDivId());
        }
        this.comboBoxActionFlag = false;
        EquipGokiComboBoxItem selection = (EquipGokiComboBoxItem) comboBoxEquipGoki
            .getSelectedItem();
        if (regIntMeasDispCP.getType() == IRegIntMeasDispCP.TYPE_EQUIP
            && !this.isInitSuccess() && selection != null
            && selection.getDispEquipInfo() != null) {
            comboBoxActionFlag = false;
            DispEquipInfoBO dispEquipInfo = selection.getDispEquipInfo();
            setComboBoxSelection(getComboBoxFloor(), dispEquipInfo.getFloorCd());
            setComboBoxSelection(getComboBoxSisnkai(), dispEquipInfo
                .getSisnkaiCd());
            setComboBoxSelection(getComboBoxSotign(), dispEquipInfo
                .getSotignCd());
        }
        this.comboBoxActionFlag = false;
        filterComboBoxEquipGoki();
        this.comboBoxActionFlag = false;
        setEnabledComboBoxEquipGoki(true);
        // 蓄電池供給設備チェックボックスの選択状態
        getCheckBoxBatSupplyEquip().setSelected(
            newFilterObject.isStrgbatSupplyEquip());
        // エンジン設備チェックボックスの選択状態
        getCheckBoxEngEquip().setSelected(newFilterObject.isEngEquip());

        switch (newFilterObject.getMREFlag()) {
        case FilterObject.OPTION_M:
            // Ｍ系ラジオボタン選択状態
            radioButtonMSeries.setSelected(true);
            radioButtonMSeries.getActionListeners()[0].actionPerformed(null);

            break;
        case FilterObject.OPTION_B:
            // Ｂ系ラジオボタン選択状態
            radioButtonBSeries.setSelected(true);
            radioButtonBSeries.getActionListeners()[0].actionPerformed(null);
            break;

        default:
            break;
        }

        // 収容装置・号器コンボボックスアイテム
        setComboBoxSelection(getComboBoxReceptEquipGoki(), newFilterObject
            .getReceptKind(), newFilterObject.getReceptBillId(),
            newFilterObject.getReceptDivId());

        checkBoxEquipStat.setSelected(newFilterObject.isEquipStat());
        checkBoxAlarmMask.setSelected(newFilterObject.isAlarmMask());
        checkBoxTest.setSelected(newFilterObject.isTest());
        checkBoxNew.setSelected(newFilterObject.isNewT());
        checkBoxEquipStat.getActionListeners()[0].actionPerformed(null);

        checkBoxAlarmKind.setSelected(newFilterObject.isAlarmKind());
        checkBoxSmj.setSelected(newFilterObject.isSmj());
        checkBoxMj.setSelected(newFilterObject.isMj());
        checkBoxCommTrbl.setSelected(newFilterObject.isCommTrbl());
        checkBoxPowerfail.setSelected(newFilterObject.isPowerfail());
        checkBoxMn.setSelected(newFilterObject.isMn());
        checkBoxSt.setSelected(newFilterObject.isSt());
        checkBoxUs.setSelected(newFilterObject.isUs());
        checkBoxDi.setSelected(newFilterObject.isDi());

        checkBoxAlarmKind.getActionListeners()[0].actionPerformed(null);

        checkBoxAlarm.setSelected(newFilterObject.isAlarm());
        checkBoxMeasValue.setSelected(newFilterObject.isMeasValue());
        checkBoxStrgbatNm.setSelected(newFilterObject.isStrgbatNm());
        this.comboBoxActionFlag = true;
    }

    /**
     * <p>[概 要] ヘッダ部のボタン活性化制御を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param enabled 活性化フラグ true 活性化 false 非活性化
     */
    void setEnabledHeaderButtons(boolean enabled) {

        boolean isNotCustomerUser = !ClientCommonInfo.getInstance()
            .isCustomerUser();
        // 並べ替え
        getButtonRearrangement().setEnabled(enabled);
        // 印刷
        getButtonPrintOut().setEnabled(enabled);
        // ファイル出力
        getButtonFileOutput().setEnabled(enabled);
        // 一時記録
        if (enabled) {
            getButtonMomentaryCache().setEnabled(isNotCustomerUser);
        } else {
            getButtonMomentaryCache().setEnabled(enabled);
        }
        if (!enabled
            && (buttonRearrangement.hasFocus() || buttonPrintOut.hasFocus()
                || buttonFileOutput.hasFocus() || buttonMomentaryCache
                .hasFocus())) {
            buttonBilSrch.requestFocus();
        }
    }

    /**
     * <p>[概 要] 設備状態比較ボタン活性化制御を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param enabled 活性化フラグ true 活性化 false 非活性化
     */
    void setEnabledEquipmentStateComparison(boolean enabled) {

        boolean isNotCustomerUser = !ClientCommonInfo.getInstance()
            .isCustomerUser();
        // 設備状態比較
        if (enabled && equipStatSelCL == null) {
            getButtonEquipmentStateComparison().setEnabled(isNotCustomerUser);
        } else {
            getButtonEquipmentStateComparison().setEnabled(false);
        }
        if (!enabled && buttonEquipmentStateComparison.hasFocus()) {
            buttonBilSrch.requestFocus();
        }
    }

    /**
     * <p>[概 要] すべての行の表示を変更します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param hidden 表示を変更フラグ
     */
    void setHideAll(boolean hidden) {

        List tableRows = this.getVisibleTable().getSnapShotGroupRowList();
        int size = tableRows.size();
        // int selection = this.getVisibleTable().getSelectedRow();
        // boolean select = false;
        // IBaseTableRowGroup  selectionGroup = null;
        for (int i = 0; i < size; i++) {
            RegIntMeasDispTableRow row = (RegIntMeasDispTableRow) tableRows
                .get(i);
                //boolean selected = (i == selection);
            if (!row.getTableRow(0).isHidden()) {
                row.setDetailHidden(!hidden);
            }
            // if (selected && !select) {
            //     BaseTableDataModel model = this.getVisibleTable().getBaseTableDataModel();
            //     selectionGroup = model.getTableRowGroup(i);
            //     select = true;
            // }
        }
        // if (select) {
        //     selectionGroup.getTableRow(0);
        //     int selectRow = this.getVisibleTable().getBaseTableDataModel().getRowIndexView(selectionGroup);
        //     this.getVisibleTable().setSelection(this.getVisibleTable().getTableRowGroup(selectRow));
        //     sPane.setViewportView(this.getVisibleTable());
        // }
    }

    /**
     * <p>[概 要] 初期通信処理が正常に終了したことを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    void setInitSuccess() {

        initSuccessFlag = true;
    }

    /**
     * <p>[概 要] 初期通信処理が正常に終了したかどうかのフラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 初期通信処理が正常に終了した場合 true 終了していない場合 false
     */
    boolean isInitSuccess() {

        return initSuccessFlag;
    }

    /**
     * <p>[概 要] ステータスラベルに text を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param text ステータスラベルに設定する文字列
     */
    void setMessageText(String text) {

        this.getLabelStat().setText(text);
    }

    /**
     * <p>[概 要] ステータスラベルの text を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0126PT対応により追加。</p>
     * @return ステータスラベルに設定されている文字列
     */
    String getMessageText() {

        return this.getLabelStat().getText();
    }

    /**
     * <p>[概 要] 画面に初期情報を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newRegIntMeasInterval 定間隔計測取得間隔（秒単位）
     * @param blrankListInfoBO ビルランクリスト情報
     * @param monitorReceptStatListInfoBO 監視収容状態リスト情報
     * @param equipStatListInfoBO 設備状態リスト情報
     */
    void setScrInitInfo(long newRegIntMeasInterval,
        ListInfoBO[] blrankListInfoBO,
        ListInfoBO[] monitorReceptStatListInfoBO,
        ListInfoBO[] equipStatListInfoBO) {

        // 秒単位
        this.regIntMeasInterval = newRegIntMeasInterval;
        this.textHelper = new TextHelper(blrankListInfoBO,
            monitorReceptStatListInfoBO, equipStatListInfoBO);
    }

    /**
     * <p>[概 要] ユーザ入力保持情報を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUserInputMemory ユーザ入力保持情報
     */
    void setUserInputMemory(UserInputMemory newUserInputMemory) {

        userInputMemory = newUserInputMemory;

    }

    /**
     * <p>[概 要] タイマを開始します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    void startTimer() {

        // タイマの二重起動を防ぐため念のためキャンセル処理
        cancelTimer();

        // 実行ボタン押下不可に設定
        setEnabledButtonExecute(false);

        this.currentFilterObject = createFilterObject();

        // ヘッダボタンの活性化制御
        setEnabledHeaderButtons(true);

        boolean filterChangedFlag = resetFilter.isChanged(currentFilterObject);
        // フィルタ表示中ラベルの点灯状態を設定
        getLabelFilterDisp().setEnabled(filterChangedFlag);
        if (currentFilterObject.getEquipFilterOption() == FilterObject.OPTION_RECEPT_EQUIP) {
            this.tableComparator = TableRowComparator
                .createComparator(currentFilterObject.getMREFlag(), currentFilterObject.getReceptKind());
        } else {
            this.tableComparator = TableRowComparator
                .createComparator(this.sortCondInputCP);
        }
        this.showTableTab();
        tabbedPane.requestFocus();

        //CWK2-0126PT 行追加
        timerCancelFlg = false;
        timerTask = new RegIntMeasDispTimerTask(this);
        // 一回目
        timerTask.run();
        if (timerTask != null) {
            long interval = regIntMeasInterval * 1000;
            // interval 間隔単位時間ごとに処理を行うよう設定。
            this.timer.schedule(timerTask, interval, interval);
        }
        setEnabledButtonFilterAct(false);

    }

    /**
     * <p>[概 要] エンジン・蓄電池時間保持の更新を行い画面「定間隔計測情報」を更新します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 通信異常が発生した場合はこのメソッドがタイマータスクから呼び出されます。</p>
     */
    void updateRegIntMeas() {
        this.updateByDoubleBuffering(this.regIntMeasRedispReplyMsgBO);
    }

    /**
     * <p>[概 要] ダブルバッファリングでスプレッドシートに並び替えの条件でソートします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param comparator テーブル行並べ替え比較関数
     */
    void sortByDoubleBuffering(Comparator comparator) {

        final BaseTable visibleTable = this.getVisibleTable();
        final BaseTable hiddenTable = this.getHiddenTable();
        this.tableComparator = comparator;
        final List tableRowsList = visibleTable.getSnapShotGroupRowList();

        // java.util.List のソート
        Collections.sort(tableRowsList, tableComparator);
        // テーブルのデータ追加
        hiddenTable.addTableRowGroups(tableRowsList);
        try {
            SwingUtilities.invokeAndWait(new Runnable() {
                public void run() {
                    // スクロールバーを一番上に設定
                    //IV-V1-2-1 削除行
                    //hiddenTable.getVertSB().setValue(0);
                    hiddenTable.setVisible(true);
                    visibleTable.setVisible(false);
                    // テーブルのデータ削除
                    visibleTable.removeAllData();
                    filterTableRows(tableRowsList);
                    //IV-V1-2-1 追加行
                    //スクロールペインの更新
                    sPane.setViewportView(hiddenTable);
                }
            });
        } catch (InterruptedException e) {
        } catch (InvocationTargetException e) {
        }
    }

    /**
     * <p>[概 要] スレッド排他を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return スレッド排他
     */
    SingleThreadLock getLock() {

        return lock;
    }

    /**
     * <p>[概 要] 画面「定間隔計測情報」をダブルバッファリングで画面の更新を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newRegIntMeasRedispReplyMsgBO 定間隔計測再表示応答電文
     */
    void updateByDoubleBuffering(
        final RegIntMeasRedispReplyMsgBO newRegIntMeasRedispReplyMsgBO) {

        // CWK2-0016S後 追加行
        setEnabledEquipmentStateComparison(newRegIntMeasRedispReplyMsgBO.getInstBilInfoBO().isEquipComp());

        EngStrgbatInfoBO[] engStrgbatInfoBO = newRegIntMeasRedispReplyMsgBO
            .getEngStrgbatInfoBO();
        int length = 0;
        if (engStrgbatInfoBO != null) {
            length = engStrgbatInfoBO.length;
        }
        int size = 0;
        if (engStrgbatTimeCacheList != null) {
            size = engStrgbatTimeCacheList.size();
        }
        EngStrgbatTimeCache timeCache;

        final ArrayList tempEngStrgbatTimeCacheList = new ArrayList(length);
        for (int j = 0; j < length; j++) {
            boolean found = false;
            for (int i = 0; i < size; i++) {
                timeCache = (EngStrgbatTimeCache) engStrgbatTimeCacheList
                    .get(i);
                if (engStrgbatInfoBO[j].getSotiId().equals(
                    timeCache.getSotiId())
                    && engStrgbatInfoBO[j].getEngbatsbtCd().equals(
                        timeCache.getEngbatsbtCd())) {
                    found = true;
                    timeCache.update(engStrgbatInfoBO[j]);
                    tempEngStrgbatTimeCacheList.add(timeCache);
                    break;
                }
            }
            if (!found) {
                tempEngStrgbatTimeCacheList.add(new EngStrgbatTimeCache(engStrgbatInfoBO[j]));
            }
        }

        // 収容状態を更新します
        // 通信異常警報（Ｍ系）情報
        CommTrblAlarmMSeriesBO[] commTrblAlarmMSeriesBO2 = newRegIntMeasRedispReplyMsgBO
            .getCommTrblAlarmMSeriesBO();
        // 通信異常警報（Ｂ系）情報
        CommTrblAlarmBSeriesBO[] commTrblAlarmBSeriesBO2 = newRegIntMeasRedispReplyMsgBO
            .getCommTrblAlarmBSeriesBO();
        // ＲＥ試験中情報
        ReTestBO[] reTestBO2 = newRegIntMeasRedispReplyMsgBO.getReTestBO();
        final HashMap tempReceptStatHashMap = new HashMap();
        ReceptStat receptStatTemp = null;
        // Ｍ系異常
        if (commTrblAlarmMSeriesBO2 != null) {
            int commTrblAlarmMLength = commTrblAlarmMSeriesBO2.length;
            for (int i = 0; i < commTrblAlarmMLength; i++) {
                receptStatTemp = (ReceptStat) tempReceptStatHashMap
                    .get(commTrblAlarmMSeriesBO2[i].getDivId());
                if (receptStatTemp == null) {
                    receptStatTemp = new ReceptStat(commTrblAlarmMSeriesBO2[i]
                        .getClassType(), commTrblAlarmMSeriesBO2[i].getDivId());
                    tempReceptStatHashMap.put(commTrblAlarmMSeriesBO2[i].getDivId(),
                        receptStatTemp);
                }
                receptStatTemp.setCommTrbl(true);
                if (commTrblAlarmMSeriesBO2[i].getRgltFlg() == 1) {
                    // 業務規制フラグが 1 の場合
                    receptStatTemp.setRglt(true);
                }
            }
        }

        if (reTestBO2 != null) {
            int reTestBOLength = reTestBO2.length;
            for (int i = 0; i < reTestBOLength; i++) {
                receptStatTemp = (ReceptStat) tempReceptStatHashMap.get(reTestBO2[i]
                    .getDivId());
                if (receptStatTemp == null) {
                    receptStatTemp = new ReceptStat(
                        IEquipInfo.CLASS_TYPE_INFO_DIV, reTestBO2[i].getDivId());
                    tempReceptStatHashMap.put(reTestBO2[i].getDivId(),
                        receptStatTemp);
                }
                // "ＲＥ試験中"の場合
                receptStatTemp.setTest(true);
            }
        }

        if (commTrblAlarmBSeriesBO2 != null) {
            int commTrblAlarmBSeriesBOLength = commTrblAlarmBSeriesBO2.length;
            for (int i = 0; i < commTrblAlarmBSeriesBOLength; i++) {
                if (commTrblAlarmBSeriesBO2[i] != null) {
                    receptStatTemp = (ReceptStat) tempReceptStatHashMap
                        .get(commTrblAlarmBSeriesBO2[i].getDivId());
                    if (receptStatTemp == null) {
                        receptStatTemp = new ReceptStat(
                            IEquipInfo.CLASS_TYPE_RE, commTrblAlarmBSeriesBO2[i]
                                .getDivId());
                        tempReceptStatHashMap.put(commTrblAlarmBSeriesBO2[i]
                            .getDivId(), receptStatTemp);
                    }
                    receptStatTemp.setCommTrbl(true);
                }
            }
        }

        final List tableRowList = new ArrayList();
        // 収容設備情報の一覧情報
        ReceptEquipInfoBO[] receptEquipM = newRegIntMeasRedispReplyMsgBO
            .getReceptEquipInfoMSeriesGetRsltBO();
        // 収容設備情報の一覧情報
        ReceptEquipInfoBO[] receptEquipB = newRegIntMeasRedispReplyMsgBO
            .getReceptEquipInfoBSeriesGetRsltBO();
        // 収容設備情報の一覧情報
        ReceptEquipInfoBO[] receptEquipNoB = newRegIntMeasRedispReplyMsgBO
            .getReceptEquipInfoNoBSeriesGetRsltBO();

        //故障管理ID:0000267 追加開始
        // M系収容、B系収容のいずれかがある場合、収容設備情報(M系)の編集を行なう
        if (receptEquipM != null || receptEquipB != null) {
            if (receptEquipM == null) {
                // B系収容情報のみの場合、SIRU情報を設定する
                ArrayList list = new ArrayList();
                int lengthB = receptEquipB.length;
                for (int i = 0; i < lengthB; i++) {
                    if (receptEquipB[i].getClassType() == 0) {
                        list.add(receptEquipB[i]);
                    }
                }
                receptEquipM = (ReceptEquipInfoBO[]) list
                    .toArray(new ReceptEquipInfoBO[list.size()]);
            } else {
            //故障管理ID:0000267 追加終了
                int lengthM = receptEquipM.length;
                if (receptEquipB != null) {
                    // B 系収容が有る場合はM系収容へ追加と更新を行う
                    ArrayList list = new ArrayList(lengthM);
                    for (int i = 0; i < lengthM; i++) {
                        list.add(receptEquipM[i]);
                    }
                    int lengthB = receptEquipB.length;
                    for (int i = 0; i < lengthB; i++) {
                        if (receptEquipB[i].getClassType() == 0) {
                            list.add(receptEquipB[i]);
                        } else {
                            for (int j = 0; j < lengthM; j++) {
                                ReceptEquipInfoBO temp = (ReceptEquipInfoBO) list
                                    .get(j);
                                if (temp.getDispEquipInfoBO().getDivId()
                                    .equals(
                                        receptEquipB[i].getDispEquipInfoBO()
                                            .getDivId())) {
                                    temp.setBkupREInfoBO(receptEquipB[i]
                                        .getBkupREInfoBO());
                                    break;
                                }
                            }
                        }
                    }
                    receptEquipM = (ReceptEquipInfoBO[]) list
                        .toArray(new ReceptEquipInfoBO[list.size()]);
                }
            }

            int lengthM = receptEquipM.length;
            int lengthNoB = 0;
            if (receptEquipNoB != null) {
                lengthNoB = receptEquipNoB.length;
            }

            //CWK2-0243PT2 追加開始
            // 計測値エラーコード（通信異常）判定フラグの初期化
            commTroubleFlg = false;
            // 計測値エラーコード（業務規制中）判定フラグの初期化
            rgltDuringFlg = false;
            //CWK2-0243PT2 追加終了

            for (int i = 0; i < lengthM; i++) {
                RegIntMeasDispTableRow row = RegIntMeasDispTableRow
                    .createTableRow(this, receptEquipM[i],
                        newRegIntMeasRedispReplyMsgBO,
                        tempEngStrgbatTimeCacheList, tempReceptStatHashMap);
                tableRowList.add(row);
                for (int j = 0; j < lengthNoB; j++) {
                    if (receptEquipNoB[j]
                        .getDispEquipInfoBO()
                        .getDivId()
                        .equals(receptEquipM[i].getDispEquipInfoBO().getDivId())) {
                        row.setNoBSeries(true);
                    }
                }
            }
        //故障管理ID:0000267 追加行
        }

        final ReceptEquipInfoBO[] finalReceptEquipM = receptEquipM;
        final BaseTable visibleTable = getVisibleTable();
        final BaseTable hiddenTable = getHiddenTable();
        Collections.sort(tableRowList, tableComparator);
        hiddenTable.addTableRowGroups(tableRowList);

        // 故障管理ID:0000587 追加開始
        // イベントディスパッチスレッド内での処理を減らすため、invokeAndWait内の処理の一部を外に出す
        // 選択行を取得
        //IV-V1-2-1 削除行
        //List selectionOld = visibleTable.getSelectedTableRowGroup();

        //CW42-1309PT 削除開始
        // スクロールバーの値を取得
        //int sbValue = visibleTable.getVertSB().getValue();

        //hiddenTable.getVertSB().setValue(sbValue);
        //CW42-1309PT 削除終了

        //IV-V1-2-1 削除開始
        //if (0 < selectionOld.size()) {
        //    RegIntMeasDispTableRow selectedRow = (RegIntMeasDispTableRow) selectionOld
        //        .get(0);
        //    ReceptEquipInfoBO receptEquipInfo = selectedRow
        //        .getReceptEquipInfoBO();

        //    DispEquipInfoBO dispEquipInfo = receptEquipInfo
        //        .getDispEquipInfoBO();

        //    final String divId = dispEquipInfo.getDivId();
        //    if (divId != null) {
        //        List selectionNew = hiddenTable
        //            .findTableRowGroup(new IBaseTableRowGroupFinder() {

        //                public boolean isTargetRowGroup(
        //                    IBaseTableRowGroup rowGroup) {

        //                    if (rowGroup != null
        //                        && rowGroup instanceof RegIntMeasDispTableRow) {
        //                        RegIntMeasDispTableRow row1 = (RegIntMeasDispTableRow) rowGroup;
        //                        ReceptEquipInfoBO receptEquipInfo1 = row1
        //                            .getReceptEquipInfoBO();
        //                        if (receptEquipInfo1 == null) {
        //                            return false;
        //                        }
        //                        DispEquipInfoBO dispEquipInfo1 = receptEquipInfo1
        //                            .getDispEquipInfoBO();
        //                        if (dispEquipInfo1 == null) {
        //                            return false;
        //                        }
        //                        return divId.equals(dispEquipInfo1.getDivId());
        //                    }
        //                    return false;
        //                }
        //            });
        //        if (0 < selectionNew.size()) {
        //            hiddenTable
        //                .setSelection((IBaseTableRowGroup) selectionNew.get(0));
        //        }
        //    }
        //}
        //IV-V1-2-1 削除終了

        List tableRowListOld = visibleTable.getSnapShotGroupRowList();
        int tableRowListOldSize = tableRowListOld.size();
        RegIntMeasDispTableRow tableRowNew;
        RegIntMeasDispTableRow tableRowOld;

        int tableRowListSize = tableRowList.size();
        for (int i = 0; i < tableRowListSize; i++) {
            tableRowNew = (RegIntMeasDispTableRow) tableRowList
                .get(i);
            for (int j = 0; j < tableRowListOldSize; j++) {
                tableRowOld = (RegIntMeasDispTableRow) tableRowListOld
                    .get(j);
                if (tableRowNew == tableRowOld) {
                    continue;
                }
                String s = tableRowNew.getReceptEquipInfoBO()
                    .getDispEquipInfoBO().getDivId();
                String s2 = tableRowOld.getReceptEquipInfoBO()
                    .getDispEquipInfoBO().getDivId();
                if (s.equals(s2)) {
                    //boolean isHidden = tableRowOld.isDetailHidden();
                    boolean isHidden = !(tableRowOld.isDetailHidden());
                    if (isHidden) {
                        tableRowNew.setDetailHidden(isHidden, hiddenTable);
                        sPane.setViewportView(hiddenTable);
                    }
                    tableRowListOld.remove(tableRowOld);
                    break;
                }
            }
        }
        // 故障管理ID:0000587 追加終了

        try {
            SwingUtilities.invokeAndWait(new Runnable() {
                public void run() {

                    // 故障管理ID:0000587 削除開始
                    //hiddenTable.setVisible(true);
                    //visibleTable.setVisible(false);
                    // 故障管理ID:0000587 削除終了
                    regIntMeasRedispReplyMsgBO = newRegIntMeasRedispReplyMsgBO;
                    InstBilInfoBO instBilInfo = regIntMeasRedispReplyMsgBO.getInstBilInfoBO();
                    // 画面タイトルを ["定間隔計測表示" + "　" + ビル名称] に設定
                    setTitle(RegIntMeasDispCL.FUNCTION_NAME + "　"
                            + instBilInfo.getBillNm());
                    // 画面ビルパネルを更新
                    updateBillInfo(instBilInfo);
                    // 収容設備情報の一覧情報
                    receptEquipInfoM = finalReceptEquipM;
                    // 供給先情報
                    supplyInfoGetRsltBO = regIntMeasRedispReplyMsgBO.getSupplyInfoBO();

                    // フロアリスト情報
                    ListInfoBO[] floorListInfBO = regIntMeasRedispReplyMsgBO
                        .getFloorListInfoBO();
                    // 供給先リスト情報
                    ListInfoBO[] supplyListInfoBO = regIntMeasRedispReplyMsgBO
                        .getSupplyListInfoBO();
                    // 資産管理会社リスト情報
                    ListInfoBO[] asstManageCOListInfoBO = regIntMeasRedispReplyMsgBO
                        .getAsstManageCOListInfoBO();
                    // 設備群リスト情報
                    ListInfoBO[] equipGroupListInfoBO = regIntMeasRedispReplyMsgBO
                        .getEquipGroupListInfoBO();

                    // 共有警報（通信異常）
                    int comAlarmCommTrbl = regIntMeasRedispReplyMsgBO.getComAlarmCommTrbl();
                    // 共有警報（停電・自ビル）
                    int comAlarmPowerfailExistThisBil = regIntMeasRedispReplyMsgBO
                        .getComAlarmPowerfailExistThisBil();
                    // 共有警報（停電・他ビル）
                    int comAlarmPowerfailExistOtherBil = regIntMeasRedispReplyMsgBO
                        .getComAlarmPowerfailExistOtherBil();
                    // 共有警報（ＥＮＧ）
                    int comAlarmEng = regIntMeasRedispReplyMsgBO.getComAlarmEng();
                    // 共有警報（Ｂ系・自ビル）
                    int comAlarmBSeriesInfoThisBil = regIntMeasRedispReplyMsgBO
                        .getComAlarmBSeriesInfoThisBil();
                    // 共有警報（Ｂ系・他ビル）
                    int comAlarmBSeriesInfoOtherBil = regIntMeasRedispReplyMsgBO
                        .getComAlarmBSeriesInfoOtherBil();

                    // ビル状態（入局中）
                    int bilStatEnterExist = regIntMeasRedispReplyMsgBO
                        .getBilStatEnterExist();
                    // ビル状態（特定作業）
                    int bilStatSpecifyWorkExist = regIntMeasRedispReplyMsgBO
                        .getBilStatSpecifyWorkExist();
                    // ビル状態（停電マスク中）
                    int bilStatPowerfailMaskExist = regIntMeasRedispReplyMsgBO
                        .getBilStatPowerfailMaskExist();

                    ComAlarmBilStatInfo comAlarmBilStatInfoTmp = new ComAlarmBilStatInfo();

                    comAlarmBilStatInfoTmp.setComAlarmCommTrbl(comAlarmCommTrbl);
                    comAlarmBilStatInfoTmp
                        .setComAlarmPowerfailExistThisBil(comAlarmPowerfailExistThisBil);
                    comAlarmBilStatInfoTmp
                        .setComAlarmPowerfailExistOtherBil(comAlarmPowerfailExistOtherBil);
                    comAlarmBilStatInfoTmp.setComAlarmEng(comAlarmEng);
                    comAlarmBilStatInfoTmp
                        .setComAlarmBSeriesInfoThisBil(comAlarmBSeriesInfoThisBil);
                    comAlarmBilStatInfoTmp
                        .setComAlarmBSeriesInfoOtherBil(comAlarmBSeriesInfoOtherBil);
                    comAlarmBilStatInfoTmp.setBilStatEnterExist(bilStatEnterExist);
                    comAlarmBilStatInfoTmp
                        .setBilStatSpecifyWorkExist(bilStatSpecifyWorkExist);
                    comAlarmBilStatInfoTmp
                        .setBilStatPowerfailMaskExist(bilStatPowerfailMaskExist);

                    updateComAlarmBilStatInfo(comAlarmBilStatInfoTmp);
                    // 通信異常警報（Ｍ系）情報
                    commTrblAlarmMSeriesBO = regIntMeasRedispReplyMsgBO
                        .getCommTrblAlarmMSeriesBO();
                    // 通信異常警報（Ｂ系）情報
                    commTrblAlarmBSeriesBO = regIntMeasRedispReplyMsgBO
                        .getCommTrblAlarmBSeriesBO();
                    // ＲＥ試験中情報
                    reTestBO = regIntMeasRedispReplyMsgBO.getReTestBO();
                    updateReceptStat();
                    //CWK2-0075SP 追加開始
                    // 設備詳細情報
                    equipDetailInfoBO = regIntMeasRedispReplyMsgBO.getEquipDetailInfoBO();
                    //CWK2-0075SP 追加終了
                    // 設備状態情報
                    equipStatInfoBO = regIntMeasRedispReplyMsgBO.getEquipStatInfoBO();
                    // エンジン・蓄電池情報
                    updateEngStrgbatTimeCache(regIntMeasRedispReplyMsgBO
                        .getEngStrgbatInfoBO());

                    comboBoxActionFlag = false;
                    // 収容装置・号器リスト情報（Ｍ系）
                    receptEquipGokiListInfoMSeriesBO = regIntMeasRedispReplyMsgBO
                        .getReceptEquipGokiListInfoMSeriesBO();
                    // 収容装置・号器リスト情報（Ｂ系）
                    receptEquipGokiListInfoBSeriesBO = regIntMeasRedispReplyMsgBO
                        .getReceptEquipGokiListInfoBSeriesBO();
                    comboBoxActionFlag = false;
                    updateComboBox(floorListInfBO, supplyListInfoBO,
                        asstManageCOListInfoBO, equipGroupListInfoBO,
                        receptEquipGokiListInfoMSeriesBO, receptEquipGokiListInfoBSeriesBO);
                    comboBoxActionFlag = false;
                    updateEquipGokiComboBox(receptEquipInfoM);
                    comboBoxActionFlag = false;
                    filterComboBoxEquipGoki();
                    comboBoxActionFlag = false;
                    setEnabledButtonReceptSttnDisp(true);
                    setEnabledComboBoxEquipGoki(true);

                    comboBoxActionFlag = false;
                    // 前回の選択状態のコンボボックスアイテムを取得
                    SystemNumItem selection = (SystemNumItem) comboBoxSystemNum
                        .getSelectedItem();
                    comboBoxSystemNum.filterItem(receptEquipInfoM);
                    if (selection != null) {
                        setSelectionBaseComboBoxItem(comboBoxSystemNum, selection.getCode());
                    } else {
                        setSelectionBaseComboBoxItem(comboBoxSystemNum, null);
                    }
                    if (setSelectionFilterObject != null) {

                        setDispFilterObject(setSelectionFilterObject);
                        setSelectionFilterObject = null;
                    }
                    comboBoxActionFlag = true;
                    engStrgbatTimeCacheList = tempEngStrgbatTimeCacheList;
                    receptStatHashMap = tempReceptStatHashMap;

                    // 故障管理ID:0000587 削除開始
                    //// 選択行を取得
                    //List selectionOld = visibleTable.getSelectedTableRowGroup();
                    //// スクロールバーの値を取得
                    //int sbValue = visibleTable.getVertSB().getValue();
                    //
                    //if (0 < selectionOld.size()) {
                    //    RegIntMeasDispTableRow selectedRow = (RegIntMeasDispTableRow) selectionOld
                    //        .get(0);
                    //    ReceptEquipInfoBO receptEquipInfo = selectedRow
                    //        .getReceptEquipInfoBO();
                    //
                    //    DispEquipInfoBO dispEquipInfo = receptEquipInfo
                    //        .getDispEquipInfoBO();
                    //
                    //    final String divId = dispEquipInfo.getDivId();
                    //    if (divId != null) {
                    //        List selectionNew = hiddenTable
                    //            .findTableRowGroup(new IBaseTableRowGroupFinder() {
                    //
                    //                public boolean isTargetRowGroup(
                    //                    IBaseTableRowGroup rowGroup) {
                    //
                    //                    if (rowGroup != null
                    //                        && rowGroup instanceof RegIntMeasDispTableRow) {
                    //                        RegIntMeasDispTableRow row1 = (RegIntMeasDispTableRow) rowGroup;
                    //                        ReceptEquipInfoBO receptEquipInfo1 = row1
                    //                            .getReceptEquipInfoBO();
                    //                        if (receptEquipInfo1 == null) {
                    //                            return false;
                    //                        }
                    //                        DispEquipInfoBO dispEquipInfo1 = receptEquipInfo1
                    //                            .getDispEquipInfoBO();
                    //                        if (dispEquipInfo1 == null) {
                    //                            return false;
                    //                        }
                    //                        return divId.equals(dispEquipInfo1.getDivId());
                    //                    }
                    //                    return false;
                    //                }
                    //            });
                    //        if (0 < selectionNew.size()) {
                    //            hiddenTable
                    //                .setSelection((IBaseTableRowGroup) selectionNew.get(0));
                    //        }
                    //    }
                    //}
                    //
                    //List tableRowListOld = visibleTable.getSnapShotGroupRowList();
                    //int tableRowListOldSize = tableRowListOld.size();
                    //RegIntMeasDispTableRow tableRowNew;
                    //RegIntMeasDispTableRow tableRowOld;
                    //
                    //int tableRowListSize = tableRowList.size();
                    //for (int i = 0; i < tableRowListSize; i++) {
                    //    tableRowNew = (RegIntMeasDispTableRow) tableRowList
                    //        .get(i);
                    //    for (int j = 0; j < tableRowListOldSize; j++) {
                    //        tableRowOld = (RegIntMeasDispTableRow) tableRowListOld
                    //            .get(j);
                    //        if (tableRowNew == tableRowOld) {
                    //            continue;
                    //        }
                    //        String s = tableRowNew.getReceptEquipInfoBO()
                    //            .getDispEquipInfoBO().getDivId();
                    //        String s2 = tableRowOld.getReceptEquipInfoBO()
                    //            .getDispEquipInfoBO().getDivId();
                    //        if (s.equals(s2)) {
                    //            tableRowNew.setDetailHidden(tableRowOld
                    //                .isDetailHidden());
                    //            break;
                    //        }
                    //    }
                    //}
                    // 故障管理ID:0000587 削除終了

                    // 故障管理ID:0000587 追加開始
                    hiddenTable.setVisible(true);
                    visibleTable.setVisible(false);
                    // 故障管理ID:0000587 追加終了

                    // 故障管理ID:0000588 追加開始
                    //IV-V1-2-1 削除行
                    //hiddenTable.setRepaintEnabled(false);
                    // 故障管理ID:0000588 追加終了

                    filterTableRows(tableRowList);
                    //IV-V1-2-1 追加行
                    setHideAll(true);
                    //スクロールペインの更新
                    sPane.setViewportView(hiddenTable);

                    // 故障管理ID:0000588 追加開始
                    //IV-V1-2-1 削除行
                    //hiddenTable.setRepaintEnabled(true);
                    // 故障管理ID:0000588 追加終了

                    // 故障管理ID:0000587 削除行
                    //hiddenTable.getVertSB().setValue(sbValue);

                    //CW42-1309PT 追加開始
                    // スクロールバーの値を表テーブルから裏テーブルに設定
                    //IV-V1-2-1 削除開始
                    //int sbValue = visibleTable.getVertSB().getValue();
                    //hiddenTable.getVertSB().setValue(sbValue);
                    //IV-V1-2-1 削除終了
                    //CW42-1309PT 追加終了

                    visibleTable.removeAllData();

                    //CWK2-0243PT2 追加開始
                    if (commTroubleFlg) {
                        // 「通信異常」が存在する場合
                        regIntMeasRedispReplyMsgBO.setDialogMessageId(MESSAGE_ID_COMM_TRBL);
                        regIntMeasRedispReplyMsgBO.setDialogMessage(
                                MessageHandlerUtil.getMessage(MESSAGE_ID_COMM_TRBL));
                    } else if (rgltDuringFlg) {
                        // 「業務規制中」が存在する場合
                        regIntMeasRedispReplyMsgBO.setDialogMessageId(MESSAGE_ID_RGLT_DURING);
                        regIntMeasRedispReplyMsgBO.setDialogMessage(
                                MessageHandlerUtil.getMessage(MESSAGE_ID_RGLT_DURING));
                    }
                    //CWK2-0243PT2 追加終了

                    setMessageText(regIntMeasRedispReplyMsgBO
                        .getDialogMessage());
                 }
            });
        } catch (InterruptedException e) {
        } catch (InvocationTargetException e) {
        }
    }

    /**
     * <p>[概 要] 計測値エラーコード（通信異常）判定フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[歴 史] CWK2-0243PT2 故障対応により追加。</p>
     * @param newCommTroubleFlg 計測値エラーコード（通信異常）判定フラグ
     */
    void setCommTroubleFlg(boolean newCommTroubleFlg) {

        if (!commTroubleFlg) {
            commTroubleFlg = newCommTroubleFlg;
        }
    }

    /**
     * <p>[概 要] 計測値エラーコード（業務規制中）判定フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[歴 史] CWK2-0243PT2 故障対応により追加。</p>
     * @param newRgltDuringFlg 計測値エラーコード（業務規制中）判定フラグ
     */
    void setRgltDuringFlg(boolean newRgltDuringFlg) {

        if (!rgltDuringFlg) {
            rgltDuringFlg = newRgltDuringFlg;
        }
    }

    /**
     * <p>[概 要] 画面「定間隔計測情報」を更新します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newRegIntMeasRedispReplyMsgBO 定間隔計測再表示応答電文
     * @param b 使用しません
     */
    void updateRegIntMeas(
        RegIntMeasRedispReplyMsgBO newRegIntMeasRedispReplyMsgBO, boolean b) {

        regIntMeasRedispReplyMsgBO = newRegIntMeasRedispReplyMsgBO;
        this.comboBoxActionFlag = false;
        // 収容設備情報の一覧情報
        receptEquipInfoM = regIntMeasRedispReplyMsgBO
            .getReceptEquipInfoMSeriesGetRsltBO();
        // 収容設備情報の一覧情報
        ReceptEquipInfoBO[] receptEquipInfoB = regIntMeasRedispReplyMsgBO
            .getReceptEquipInfoBSeriesGetRsltBO();
        if (receptEquipInfoM != null && receptEquipInfoB != null) {
            int lengthM = receptEquipInfoM.length;
            int lengthB = receptEquipInfoB.length;
            ArrayList list = new ArrayList(lengthM + lengthB);
            for (int i = 0; i < lengthM; i++) {
                list.add(receptEquipInfoM[i]);
            }
            for (int i = 0; i < lengthB; i++) {
                if (receptEquipInfoB[i].getClassType() == 0) {
                    list.add(receptEquipInfoB[i]);
                } else {
                    for (int j = 0; j < lengthM; j++) {
                        ReceptEquipInfoBO temp = (ReceptEquipInfoBO) list
                            .get(j);
                        if (temp.getDispEquipInfoBO().getDivId()
                            .equals(
                                receptEquipInfoB[i].getDispEquipInfoBO()
                                    .getDivId())) {
                            temp.setBkupREInfoBO(receptEquipInfoB[i].getBkupREInfoBO());
                            break;
                        }
                    }
                }
            }
            receptEquipInfoM = (ReceptEquipInfoBO[]) list
                .toArray(new ReceptEquipInfoBO[list.size()]);
        }

        // 供給先情報
        this.supplyInfoGetRsltBO = regIntMeasRedispReplyMsgBO.getSupplyInfoBO();

        // フロアリスト情報
        ListInfoBO[] floorListInfBO = regIntMeasRedispReplyMsgBO
            .getFloorListInfoBO();
        // 供給先リスト情報
        ListInfoBO[] supplyListInfoBO = regIntMeasRedispReplyMsgBO
            .getSupplyListInfoBO();
        // 資産管理会社リスト情報
        ListInfoBO[] asstManageCOListInfoBO = regIntMeasRedispReplyMsgBO
            .getAsstManageCOListInfoBO();
        // 設備群リスト情報
        ListInfoBO[] equipGroupListInfoBO = regIntMeasRedispReplyMsgBO
            .getEquipGroupListInfoBO();

        // 共有警報（通信異常）
        int comAlarmCommTrbl = regIntMeasRedispReplyMsgBO.getComAlarmCommTrbl();
        // 共有警報（停電・自ビル）
        int comAlarmPowerfailExistThisBil = regIntMeasRedispReplyMsgBO
            .getComAlarmPowerfailExistThisBil();
        // 共有警報（停電・他ビル）
        int comAlarmPowerfailExistOtherBil = regIntMeasRedispReplyMsgBO
            .getComAlarmPowerfailExistOtherBil();
        // 共有警報（ＥＮＧ）
        int comAlarmEng = regIntMeasRedispReplyMsgBO.getComAlarmEng();
        // 共有警報（Ｂ系・自ビル）
        int comAlarmBSeriesInfoThisBil = regIntMeasRedispReplyMsgBO
            .getComAlarmBSeriesInfoThisBil();
        // 共有警報（Ｂ系・他ビル）
        int comAlarmBSeriesInfoOtherBil = regIntMeasRedispReplyMsgBO
            .getComAlarmBSeriesInfoOtherBil();

        // ビル状態（入局中）
        int bilStatEnterExist = regIntMeasRedispReplyMsgBO
            .getBilStatEnterExist();
        // ビル状態（特定作業）
        int bilStatSpecifyWorkExist = regIntMeasRedispReplyMsgBO
            .getBilStatSpecifyWorkExist();
        // ビル状態（停電マスク中）
        int bilStatPowerfailMaskExist = regIntMeasRedispReplyMsgBO
            .getBilStatPowerfailMaskExist();

        ComAlarmBilStatInfo comAlarmBilStatInfoTmp = new ComAlarmBilStatInfo();

        comAlarmBilStatInfoTmp.setComAlarmCommTrbl(comAlarmCommTrbl);
        comAlarmBilStatInfoTmp
            .setComAlarmPowerfailExistThisBil(comAlarmPowerfailExistThisBil);
        comAlarmBilStatInfoTmp
            .setComAlarmPowerfailExistOtherBil(comAlarmPowerfailExistOtherBil);
        comAlarmBilStatInfoTmp.setComAlarmEng(comAlarmEng);
        comAlarmBilStatInfoTmp
            .setComAlarmBSeriesInfoThisBil(comAlarmBSeriesInfoThisBil);
        comAlarmBilStatInfoTmp
            .setComAlarmBSeriesInfoOtherBil(comAlarmBSeriesInfoOtherBil);
        comAlarmBilStatInfoTmp.setBilStatEnterExist(bilStatEnterExist);
        comAlarmBilStatInfoTmp
            .setBilStatSpecifyWorkExist(bilStatSpecifyWorkExist);
        comAlarmBilStatInfoTmp
            .setBilStatPowerfailMaskExist(bilStatPowerfailMaskExist);

        this.updateComAlarmBilStatInfo(comAlarmBilStatInfoTmp);
        // 通信異常警報（Ｍ系）情報
        commTrblAlarmMSeriesBO = regIntMeasRedispReplyMsgBO
            .getCommTrblAlarmMSeriesBO();
        // 通信異常警報（Ｂ系）情報
        commTrblAlarmBSeriesBO = regIntMeasRedispReplyMsgBO
            .getCommTrblAlarmBSeriesBO();
        // ＲＥ試験中情報
        reTestBO = regIntMeasRedispReplyMsgBO.getReTestBO();
        updateReceptStat();
        //CKW2-0075SP 追加開始
        // 設備詳細情報
        equipDetailInfoBO = regIntMeasRedispReplyMsgBO.getEquipDetailInfoBO();
        //CKW2-0075SP 追加終了
        // 設備状態情報
        equipStatInfoBO = regIntMeasRedispReplyMsgBO.getEquipStatInfoBO();
        // エンジン・蓄電池情報
        updateEngStrgbatTimeCache(regIntMeasRedispReplyMsgBO
            .getEngStrgbatInfoBO());

        this.comboBoxActionFlag = false;
        // 収容装置・号器リスト情報（Ｍ系）
        receptEquipGokiListInfoMSeriesBO = regIntMeasRedispReplyMsgBO
            .getReceptEquipGokiListInfoMSeriesBO();
        // 収容装置・号器リスト情報（Ｂ系）
        receptEquipGokiListInfoBSeriesBO = regIntMeasRedispReplyMsgBO
            .getReceptEquipGokiListInfoBSeriesBO();
        this.comboBoxActionFlag = false;
        updateComboBox(floorListInfBO, supplyListInfoBO,
            asstManageCOListInfoBO, equipGroupListInfoBO,
            receptEquipGokiListInfoMSeriesBO, receptEquipGokiListInfoBSeriesBO);
        this.comboBoxActionFlag = false;
        updateEquipGokiComboBox(receptEquipInfoM);
        this.comboBoxActionFlag = false;
        filterComboBoxEquipGoki();
        this.comboBoxActionFlag = false;
        setEnabledButtonReceptSttnDisp(true);
        setEnabledComboBoxEquipGoki(true);

        this.comboBoxActionFlag = false;
        // 前回の選択状態のコンボボックスアイテムを取得
        SystemNumItem selection = (SystemNumItem) comboBoxSystemNum
            .getSelectedItem();
        comboBoxSystemNum.filterItem(this.receptEquipInfoM);
        if (selection != null) {
            setSelectionBaseComboBoxItem(comboBoxSystemNum, selection.getCode());
        } else {
            setSelectionBaseComboBoxItem(comboBoxSystemNum, null);
        }
        if (setSelectionFilterObject != null) {

            this.setDispFilterObject(setSelectionFilterObject);
            setSelectionFilterObject = null;
        }
        this.comboBoxActionFlag = true;
    }

    /**
     * 収容状態のマップです。
     */
    private HashMap receptStatHashMap;

    /**
     * <p>[概 要] 収容状態を更新します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void updateReceptStat() {

        receptStatHashMap = new HashMap();
        ReceptStat receptStatTemp = null;
        // Ｍ系異常
        if (commTrblAlarmMSeriesBO != null) {
            int length = commTrblAlarmMSeriesBO.length;
            for (int i = 0; i < length; i++) {
                receptStatTemp = (ReceptStat)receptStatHashMap.get(commTrblAlarmMSeriesBO[i].getDivId());
                if (receptStatTemp == null) {
                    receptStatTemp = new ReceptStat(commTrblAlarmMSeriesBO[i]
                        .getClassType(), commTrblAlarmMSeriesBO[i].getDivId());
                    receptStatHashMap.put(commTrblAlarmMSeriesBO[i].getDivId(),
                        receptStatTemp);
                }
                receptStatTemp.setCommTrbl(true);
                if (commTrblAlarmMSeriesBO[i].getRgltFlg() == 1) {
                    // 業務規制フラグが 1 の場合
                    receptStatTemp.setRglt(true);
                }
            }
        }

        if (reTestBO != null) {
            int length = reTestBO.length;
            for (int i = 0; i < length; i++) {
                receptStatTemp = (ReceptStat)receptStatHashMap.get(reTestBO[i].getDivId());
                if (receptStatTemp == null) {
                    receptStatTemp = new ReceptStat(IEquipInfo.CLASS_TYPE_INFO_DIV, reTestBO[i].getDivId());
                    receptStatHashMap.put(reTestBO[i].getDivId(),
                        receptStatTemp);
                }
                // "ＲＥ試験中"の場合
                receptStatTemp.setTest(true);
            }
        }

        if (commTrblAlarmBSeriesBO != null) {
            int length = commTrblAlarmBSeriesBO.length;
            for (int i = 0; i < length; i++) {
                if (commTrblAlarmBSeriesBO[i] != null) {
                    receptStatTemp = (ReceptStat)receptStatHashMap.get(commTrblAlarmBSeriesBO[i].getDivId());
                    if (receptStatTemp == null) {
                        receptStatTemp = new ReceptStat(IEquipInfo.CLASS_TYPE_RE, commTrblAlarmBSeriesBO[i].getDivId());
                        receptStatHashMap.put(commTrblAlarmBSeriesBO[i].getDivId(),
                            receptStatTemp);
                    }
                    receptStatTemp.setCommTrbl(true);
                }
            }
        }
    }
    /**
     * <p>[概 要] 収容状態です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
     * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
     * <p>$Revision: 1.1.1.1 $</p>
     * @author 福井 紀隆
     */
    static class ReceptStat {

        /**
         * 装置IDです。
         */
        private String divId;

        /**
         * 階層区分です。
         * ０：簡易ＲＥ
         * １：センタ接続装置
         * ２：情報転送装置
         * ３：情報転送装置ユニット
         * ４：監視装置
         */
        private int classType = NullValueConstants.INT_NULL;

        /**
         * 収容状態「通信異常」です。
         */
        private boolean commTrbl;

        /**
         * 収容状態「試験中」です。
         */
        private boolean test;

        /**
         * 収容状態「業務規制」です。
         */
        private boolean rglt;

        /**
         * <p>[概 要] コンストラクタです。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @param newClasstype 階層区分
         * @param newDivId 装置ID
         */
        public ReceptStat(int newClasstype, String newDivId) {

            classType = newClasstype;
            divId = newDivId;
        }

        /**
         * <p>[概 要] 装置IDを返します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @return 装置ID
         */
        public String getDivId() {

            return divId;
        }

        /**
         * <p>[概 要] 階層区分を返します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @return 階層区分
         */
        public int getClassType() {

            return classType;
        }
        /**
         * <p>[概 要] 収容状態「通信異常」を返します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @return 収容状態「通信異常」
         */
        public boolean isCommTrbl() {

            return commTrbl;
        }

        /**
         * <p>[概 要] 収容状態「通信異常」を設定します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @param newCommTrbl 収容状態「通信異常」
         */
        public void setCommTrbl(boolean newCommTrbl) {

            commTrbl = newCommTrbl;
        }

        /**
         * <p>[概 要] 収容状態「業務規制」を返します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @return 収容状態「業務規制」
         */
        public boolean isRglt() {

            return rglt;
        }

        /**
         * <p>[概 要] 収容状態「業務規制」を設定します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @param newRglt 収容状態「業務規制」
         */
        public void setRglt(boolean newRglt) {

            rglt = newRglt;
        }

        /**
         * <p>[概 要] 収容状態「試験中」を返します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @return 収容状態「試験中」
         */
        public boolean isTest() {

            return test;
        }

        /**
         * <p>[概 要] 収容状態「試験中」を設定します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @param newTest 収容状態「試験中」
         */
        public void setTest(boolean newTest) {

            test = newTest;
        }
    }

    /**
     * <p>[概 要] 取得したエンジン・蓄電池情報の画面表示時間保持を保持します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param engStrgbatInfoBO エンジン・蓄電池情報
     */
    private void updateEngStrgbatTimeCache(EngStrgbatInfoBO[] engStrgbatInfoBO) {

        int length = 0;
        if (engStrgbatInfoBO != null) {
            length = engStrgbatInfoBO.length;
        }
        int size = 0;
        if (engStrgbatTimeCacheList != null) {
            size = this.engStrgbatTimeCacheList.size();
        }
        EngStrgbatTimeCache timeCache;

        ArrayList temp = new ArrayList(length);
        for (int j = 0; j < length; j++) {
            boolean found = false;
            for (int i = 0; i < size; i++) {
                timeCache = (EngStrgbatTimeCache) engStrgbatTimeCacheList
                    .get(i);
                if (engStrgbatInfoBO[j].getSotiId().equals(
                    timeCache.getSotiId())
                    && engStrgbatInfoBO[j].getEngbatsbtCd().equals(
                        timeCache.getEngbatsbtCd())) {
                    found = true;
                    timeCache.update(engStrgbatInfoBO[j]);
                    temp.add(timeCache);
                    break;
                }
            }
            if (!found) {
                temp.add(new EngStrgbatTimeCache(engStrgbatInfoBO[j]));
            }
        }
        this.engStrgbatTimeCacheList = temp;
    }

    /**
     * <p>[概 要] エンジン・蓄電池情報の画面表示時間保持クラスです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
     * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
     * <p>$Revision: 1.1.1.1 $</p>
     * @author 福井 紀隆
     */
    static class EngStrgbatTimeCache {

        /**
         * 装置IDです。
         */
        private String sotiId;

        /**
         * 装置状態です。
         */
        private String engbatsbtCd;

        /**
         * 前回の装置状態です。
         */
        private int souchiCond = NullValueConstants.INT_NULL;

        
        /**
         * 前回の最新の運転可能時間です。
         */
        private long untenTm = NullValueConstants.LONG_NULL;

        //CWK2-0136PT2 追加開始
        /**
         * 前回の警報IDです。
         */
        private long keihoId = NullValueConstants.LONG_NULL;
        //CWK2-0136PT2 追加終了

        /**
         * 時間です。
         */
        private long startTime;

        /**
         * 初期から計測した差分の時間（ミリ秒）です。
         */
        private long offsetTime;

        /**
         * 取得したエンジン・蓄電池情報です。
         */
        private EngStrgbatInfoBO engStrgbatInfoBO;

        /**
         * <p>[概 要] コンストラクタです。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @param newEngStrgbatInfoBO エンジン・蓄電池情報
         */
        EngStrgbatTimeCache(EngStrgbatInfoBO newEngStrgbatInfoBO) {

            this.engStrgbatInfoBO = newEngStrgbatInfoBO;
            this.sotiId = engStrgbatInfoBO.getSotiId();
            this.engbatsbtCd = engStrgbatInfoBO.getEngbatsbtCd();

            this.souchiCond = engStrgbatInfoBO.getSouchiCond();
            this.untenTm = engStrgbatInfoBO.getUntenTm();
            //CWK2-0136PT2 追加開始
            this.keihoId = engStrgbatInfoBO.getKeihoId();
            //CWK2-0136PT2 追加終了
            startTime = System.currentTimeMillis();
            offsetTime = 0;

        }

        /**
         * <p>[概 要] エンジン・蓄電池情報を返します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @return エンジン・蓄電池情報
         */
        public EngStrgbatInfoBO getEngStrgbatInfoBO() {

            return engStrgbatInfoBO;
        }

        /**
         * <p>[概 要] エンジン･蓄電池CD(上1桁)を返します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @return エンジン･蓄電池CD(上1桁)
         */
        public String getEngbatsbtCd() {

            return engbatsbtCd;
        }

        /**
         * <p>[概 要] 更新します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @param newEngStrgbatInfoBO エンジン・蓄電池情報
         */
        public void update(EngStrgbatInfoBO newEngStrgbatInfoBO) {
            int souchiCondOld = engStrgbatInfoBO.getSouchiCond();
            //CWK2-0136PT2 追加開始
            long keihoIdOld = engStrgbatInfoBO.getKeihoId();
            //CWK2-0136PT2 追加終了
            this.engStrgbatInfoBO = newEngStrgbatInfoBO;
            switch (engStrgbatInfoBO.getSouchiCond()) {
            case SouchiCondConstants.RUNNING:
                if (souchiCondOld != SouchiCondConstants.RUNNING) {
                    this.untenTm = engStrgbatInfoBO.getUntenTm();
                    startTime = System.currentTimeMillis();
                    offsetTime = 0;
                    //CWK2-0136PT2 削除開始
                    //souchiCond = SouchiCondConstants.RUNNING;
                    //CWK2-0136PT2 削除終了
                } else {
                    //CWK2-0136PT2 修正開始
//                    long currentTimeMillis = System.currentTimeMillis();
//                    this.offsetTime = offsetTime + currentTimeMillis
//                        - startTime;
//                    this.startTime = currentTimeMillis;
                    if (MHH.isDebug()) {
                        MHH.debug("エンジン種別CD[" + engStrgbatInfoBO.getEngbatsbtCd() + "]");
                        MHH.debug("警報ID（保持データ）[" + keihoIdOld + "]");
                        MHH.debug("警報ID（取得データ）[" + engStrgbatInfoBO.getKeihoId() + "]");
                    }
                    if (keihoIdOld == NullValueConstants.LONG_NULL
                            || engStrgbatInfoBO.getKeihoId() == NullValueConstants.LONG_NULL) {

                        this.untenTm = engStrgbatInfoBO.getUntenTm();
                        startTime = System.currentTimeMillis();
                        offsetTime = 0;
                    } else {
                        if (keihoIdOld == engStrgbatInfoBO.getKeihoId()) {
                            long currentTimeMillis = System.currentTimeMillis();
                            this.offsetTime = offsetTime + currentTimeMillis
                                - startTime;
                            this.startTime = currentTimeMillis;
                        } else {
                            this.untenTm = engStrgbatInfoBO.getUntenTm();
                            startTime = System.currentTimeMillis();
                            offsetTime = 0;
                        }
                    }
                    //CWK2-0136PT2 修正終了
                }
                //CWK2-0136PT2 追加開始
                souchiCond = SouchiCondConstants.RUNNING;
                //CWK2-0136PT2 追加終了
                break;
            case SouchiCondConstants.STOP:
                break;
            case SouchiCondConstants.RUNNING_UNKNOWN:
                souchiCond = SouchiCondConstants.RUNNING_UNKNOWN;
            default:
                break;
            }
        }

        /**
         * <p>[概 要] 装置状態を返します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @return 装置状態
         */
        public int getSouchiCond() {

            return souchiCond;
        }

        /**
         * <p>[概 要] 装置IDを返します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @return 装置ID
         */
        public String getSotiId() {

            return sotiId;
        }

        /**
         * <p>[概 要] 運転可能時間(端末で計測した時間)を返します。</p>
         * <p>[詳 細] 運転中・放電中の発生時刻が不明の場合にこの値を使って画面に表示します。</p>
         * <p>[備 考] 特にありません。</p>
         * <p>[履 歴] 2007/11/01 v3_1-99 削除</p>
         * @return 運転可能時間
         */
        //String getFormatedRunningTime() {
        //
        //    //CWK2-0136PT2 削除開始
//      //      if (engStrgbatInfoBO.getBeforeSubtractTime() == NullValueConstants.INT_NULL) {
//      //          return "－";
//      //      }
        //    //CWK2-0136PT2 削除終了
        //
        //    switch (engStrgbatInfoBO.getSouchiCond()) {
        //    case SouchiCondConstants.RUNNING:
        //        // エンジン運転可能時間＋△＋“／”△＋減算前時間
        //        // 表示形式：ZZ9時間△99分△／△ZZ9時間99分
        //
        //        long temp1 = this.untenTm - this.offsetTime;
        //        if (MHH.isDebug()) {
        //            MHH.debug("sotiId[" + sotiId + "] 運転可能時間[" + temp1
        //                + "]millsec");
        //        }
        //        BigDecimal minits1 = new BigDecimal(60000);
        //        BigDecimal timeTemp1 = new BigDecimal(temp1);
        //        timeTemp1 = timeTemp1.divide(minits1, 0, BigDecimal.ROUND_UP);
        //        temp1 = timeTemp1.longValue();
        //        return TextHelper.formatTime(temp1);
        //    case SouchiCondConstants.STOP:
        //        // ※装置状態が０（停止中）の場合、減算前時間△／△減算前時間を表示する。
        //        return getFormatedBaseTime();
        //    case SouchiCondConstants.RUNNING_UNKNOWN:
        //        // ※装置状態が２（発生時刻不明）の場合、運転可能時間に“算出不能”を表示する。
        //        return engStrgbatInfoBO.getNotComputableNm();
        //    default:
        //        break;
        //    }
        //    return "－";
        //}

        /**
         * <p>[概 要] 減算前時間を返します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @return 減算前時間
         */
        String getFormatedBaseTime() {

            if (engStrgbatInfoBO.getBeforeSubtractTime() == NullValueConstants.INT_NULL) {
                return "－";
            }
            return TextHelper.formatTime(engStrgbatInfoBO
                .getBeforeSubtractTime());
        }

        /**
         * <p>[概 要] 運転可能時間(端末で計測した時間)を返します。</p>
         * <p>[詳 細] 運転中・放電中の発生時刻が不明の場合にこの値を使って画面に表示します。</p>
         * <p>[備 考] 特にありません。</p>
         * <p>[履 歴] 2007/11/01 v3_1-99 削除</p>
         * @return  I-mode 用 XML の運転可能時間
         */
        //String getFormatedRunningTimeForImode() {
        //
        //    //CWK2-0136PT2 削除開始
//      //      if (engStrgbatInfoBO.getBeforeSubtractTime() == NullValueConstants.INT_NULL) {
//      //          return "－";
//      //      }
        //    //CWK2-0136PT2 削除終了
        //
        //    switch (engStrgbatInfoBO.getSouchiCond()) {
        //    case SouchiCondConstants.RUNNING:
        //        // エンジン運転可能時間＋△＋“／”△＋減算前時間
        //        // 表示形式：ZZ9時間△99分△／△ZZ9時間99分
        //
        //        long temp1 = this.untenTm - this.offsetTime;
        //        if (MHH.isDebug()) {
        //            MHH.debug("sotiId[" + sotiId + "] 運転可能時間[" + temp1
        //                + "]millsec");
        //        }
        //        BigDecimal minits1 = new BigDecimal(60000);
        //        BigDecimal timeTemp1 = new BigDecimal(temp1);
        //        timeTemp1 = timeTemp1.divide(minits1, 0, BigDecimal.ROUND_UP);
        //        temp1 = timeTemp1.longValue();
        //        return TextHelper.formatTimeForImode(temp1);
        //    case SouchiCondConstants.STOP:
        //        // ※装置状態が０（停止中）の場合、減算前時間△／△減算前時間を表示する。
        //        return getFormatedBaseTimeForImode();
        //    case SouchiCondConstants.RUNNING_UNKNOWN:
        //        // ※装置状態が２（発生時刻不明）の場合、運転可能時間に“算出不能”を表示する。
        //        return engStrgbatInfoBO.getNotComputableNm();
        //    default:
        //        break;
        //    }
        //    return "－";
        //}

        /**
         * <p>[概 要] 減算前時間を返します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @return  I-mode 用 XML の減算前時間
         */
        String getFormatedBaseTimeForImode() {

            if (engStrgbatInfoBO.getBeforeSubtractTime() == NullValueConstants.INT_NULL) {
                return "－";
            }
            return TextHelper.formatTimeForImode(engStrgbatInfoBO
                .getBeforeSubtractTime());
        }
    }

    /**
     * <p>[概 要] 設備詳細情報を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0075SP対応により追加。</p>
     * @return 設備詳細情報
     */
    public EquipDetailInfoBO[] getEquipDetailInfoBO() {

        return equipDetailInfoBO;
    }

    /**
     * <p>[概 要] 設備状態情報を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 設備状態情報
     */
    public EquipStatInfoBO[] getEquipStatInfoBO() {

        return equipStatInfoBO;
    }

    /**
     * <p>[概 要] 設備・号器コンボボックスのアイテムです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
     * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
     * <p>$Revision: 1.1.1.1 $</p>
     * @author 福井 紀隆
     */
    private class EquipGokiComboBoxItem extends BaseComboBoxItem {

        /**
         * 履歴情報格納変数です。
         */
        private static final String rcsid = "$Id: RegIntMeasDispCL.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

        /**
         * 表示装置情報です。
         */
        private DispEquipInfoBO dispEquipInfo;

        /**
         * <p>[概 要] コンストラクタです。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @param newDispEquipInfoBO 表示装置情報
         */
        public EquipGokiComboBoxItem(DispEquipInfoBO newDispEquipInfoBO) {

            super("");
            this.dispEquipInfo = newDispEquipInfoBO;
            if (this.dispEquipInfo != null) {
                super.view = TextHelper.createEquipGokiText(dispEquipInfo);
            }
        }

        /**
         * <p>[概 要] 表示装置情報を返します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @return 表示装置情報
         */
        public DispEquipInfoBO getDispEquipInfo() {

            return dispEquipInfo;
        }

        /**
         * <p>[概 要] フィルタリング機能で判定して結果を返します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @param obj フィルタ
         * @return フィルタ判定結果
         */
        protected boolean isAgreement(Object obj) {

            if (obj == null) {
                return false;
            }
            if (dispEquipInfo == null) {
                return true;
            }
            FilterObject selection = (FilterObject) obj;

            if ((selection.getSelectedFloorCd() == NullValueConstants.INT_NULL || selection
                .getSelectedFloorCd() == dispEquipInfo.getFloorCd())
                && (selection.getSelectedSisnkaiCd() == NullValueConstants.INT_NULL || selection
                    .getSelectedSisnkaiCd() == dispEquipInfo.getSisnkaiCd())
                && (selection.getSelectedSotignCd() == NullValueConstants.INT_NULL || selection
                    .getSelectedSotignCd() == dispEquipInfo.getSotignCd())) {
                return true;
            }

            return false;
        }
    }

    /**
     * <p>[概 要] 画面フィルタ項目の設備・号器コンボボックスを更新します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param receptEquipInfoBO 収容設備情報
     */
    void updateEquipGokiComboBox(ReceptEquipInfoBO[] receptEquipInfoBO) {
        if (receptEquipInfoBO != null) {
            Comparator comparator = new TableRowComparator.ReceptEquipInfoComparator();
            Arrays.sort(receptEquipInfoBO, comparator);
        }

        BaseComboBox combobox = getComboBoxEquipGoki();
        // 前回の選択状態のコンボボックスアイテムを取得
        EquipGokiComboBoxItem selection = (EquipGokiComboBoxItem) combobox
            .getSelectedItem();
        // アイテムの削除
        combobox.removeAllBaseComboBoxItem();

        int length = 0;
        if (receptEquipInfoBO != null) {
            length = receptEquipInfoBO.length;
        }

        // コンボボックスの一番上は表示無しのアイテムを設定
        EquipGokiComboBoxItem item = new EquipGokiComboBoxItem(null);

        combobox.addBaseComboBoxItem(item);

        for (int i = 0; i < length; i++) {
            DispEquipInfoBO temp = receptEquipInfoBO[i].getDispEquipInfoBO();
            item = new EquipGokiComboBoxItem(temp);
            combobox.addBaseComboBoxItem(item);
        }

        if (selection != null && selection.getDispEquipInfo() != null) {
            setComboBoxSelection(combobox, selection.getDispEquipInfo()
                .getDivId());
        }
    }

    /**
     * <p>[概 要] 現在適応中のフィルタ条件を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 現在適応中のフィルタ条件
     */
    FilterObject getCurrentFilterObject() {

        return currentFilterObject;
    }

    /**
     * <p>[概 要] フィルタ項目タブへタブを切り替えます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    void showFilterTab() {

        tabbedPane.setSelectedIndex(0);
    }

    /**
     * <p>[概 要] テーブルタブへタブを切り替えます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    void showTableTab() {

        tabbedPane.setSelectedIndex(1);
    }

    /**
     * <p>[概 要] 画面フィルタ項目のシステム番号コンボボックスを更新しシステム番号情報の設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSystemNumInfoBO システム番号情報
     * @param newSrchTimestamp 検索実行時タイムスタンプ
     * @return 更新結果
     */
    //CWK2-0126PT 修正開始
    //void updateComboBox(SystemNumInfoBO[] newSystemNumInfoBO) {
    boolean updateComboBox(SystemNumInfoBO[] newSystemNumInfoBO, long newSrchTimestamp) {

        if ((newSrchTimestamp != NullValueConstants.LONG_NULL && newSrchTimestamp != srchTimestamp) || srchErrFlg) {
            // 該当ビル・設備に適合するシステム番号か否かを判断

            srchErrFlg = false;
            return false;
        }
    //CWK2-0126PT 修正終了
        this.systemNumInfoBO = newSystemNumInfoBO;

        // 前回の選択状態のコンボボックスアイテムを取得
        RegIntMeasDispComboBoxItem selection = (RegIntMeasDispComboBoxItem) comboBoxSystemNum
            .getSelectedItem();
        // アイテムの削除
        comboBoxSystemNum.removeAllBaseComboBoxItem();

        int length = 0;
        if (newSystemNumInfoBO != null) {
            length = newSystemNumInfoBO.length;
        }

        // コンボボックスの一番上は表示無しのアイテムを設定
        SystemNumItem item = new SystemNumItem(null);

        comboBoxSystemNum.addBaseComboBoxItem(item);
        TreeSet systemNumberTreeSet = new TreeSet();
        for (int i = 0; i < length; i++) {
            if (newSystemNumInfoBO[i] != null
                && newSystemNumInfoBO[i].getSystemNo() != null) {
                systemNumberTreeSet.add(newSystemNumInfoBO[i].getSystemNo());
            }
        }
        Iterator systemNumberIterator = systemNumberTreeSet.iterator();
        for (; systemNumberIterator.hasNext();) {
            String systemNumber = (String) systemNumberIterator.next();
            if (systemNumber != null) {
                item = new SystemNumItem(systemNumber);
                for (int j = 0; j < length; j++) {
                    if (systemNumber
                        .equals(newSystemNumInfoBO[j].getSystemNo())) {
                        item.addDivId(newSystemNumInfoBO[j].getDivId());
                    }
                }
                comboBoxSystemNum.addBaseComboBoxItem(item);
            }
        }

        if (selection != null) {
            setSelectionBaseComboBoxItem(comboBoxSystemNum, selection.getCode());
        } else {
            //CWK2-0126PT 修正開始
            //setSelectionBaseComboBoxItem(comboBoxSystemNum, null);
            if (receptEquipInfoM != null) {
                comboBoxSystemNum.filterItem(receptEquipInfoM);
            }
            if (selectedSystemNum != null) {
                setSelectionBaseComboBoxItem(comboBoxSystemNum, selectedSystemNum);
                selectedSystemNum = null;
            } else {
                setSelectionBaseComboBoxItem(comboBoxSystemNum, null);
            }
            //CWK2-0126PT 修正終了
        }
        //CWK2-126PT 行追加
        return true;
    }

    /**
     * <p>[概 要] バーコード検索ボタン押下のアクションイベントの処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param event アクションイベント
     */
    private void buttonBarcdNumSrchActionPerformed(ActionEvent event) {

        MHH.debug("バーコード検索ボタン押下のアクションイベント");

        if (this.getRadioButtonBarcdNumSrch().isSelected()) {
            // バーコード番号検索のラジオボタンが選択されているとき

            // バーコード番号テキストフィールドより入力された文字列を取得
            String barcodeNumber = this.getTextFieldBarcdNum().getText();
            if (barcodeNumber == null || barcodeNumber.equals("")) {

                // 入力されていないのでダイアログ表示
                BaseDialog dialog = BaseDialog.createDialog(this,
                    FUNCTION_NAME, (String) null,
                    DialogConstants.BUTTON_KIND_OK,
                    DialogConstants.MESSAGE_KIND_WARNING, "CZ00001",
                    new String[] {"バーコード番号"});
                // ダイアログを表示
                dialog.showDialog();

                // バーコード検索テキストフィールドへフォーカスを移す
                this.getTextFieldBarcdNum().requestFocus();

            } else if (barcodeNumber.length() != 10) {

                // 入力されたバーコード番号が10桁ではないのでダイアログを表示し処理終了
                BaseDialog dialog = BaseDialog.createDialog(this,
                    FUNCTION_NAME, (String) null,
                    DialogConstants.BUTTON_KIND_OK,
                    DialogConstants.MESSAGE_KIND_WARNING, "CZ00004",
                    new String[] {"バーコード番号", "10"});
                // ダイアログを表示
                dialog.showDialog();

                // バーコード検索テキストフィールドへフォーカスを移す
                this.getTextFieldBarcdNum().requestFocus();
            } else {

                // バーコード検索
                // ダイアログ表示ボタンのイベント処理を非同期で行うスレッド
                BarcdNumSrchEventThread barcdNumSrchEventThread = new BarcdNumSrchEventThread(
                    this, barcodeNumber);
                barcdNumSrchEventThread.start();
            }
        }
    }

    /**
     * <p>[概 要] ビル検索ボタン押下のアクションイベントの処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param event アクションイベント
     */
    private void buttonBilSrchActionPerformed(ActionEvent event) {

        //CWK2-0256PT2 追加開始
        // ビル検索画面が表示可能かを判定します。
        if (bilSrchCL != null && bilSrchCL.isDisplayable()) {
            return;
        }
        //CWK2-0256PT2 追加終了

        // ビル検索画面へのパラメータインスタンスを生成
        BilSrchCP bilSrchCP = new BilSrchCP();

        // 東西ＯＰＣ判別フラグを設定
        ClientCommonInfo cci = ClientCommonInfo.getInstance();
        if (cci.getUserKbnCd() == UserDivCdConstants.CUSTOMER_USER) {
            // お客様端末の場合　　…３：個人別エリア
            bilSrchCP.setWeOpcFlg(3);
        } else {
            // お客様端末以外の場合…４：基本エリア
            bilSrchCP.setWeOpcFlg(4);
        }

        // 選択数判別フラグ を設定「０：単一行」
        bilSrchCP.setChoiceSelectedFlg(BilSrchCP.SELECTION_MODE_SINGLE);

        // 業拡判断フラグを設定「０」
        bilSrchCP.setGyokakuFlg(BilSrchCP.GYOKAKU_MODE_OFF);

        if (this.instBilInfoBO != null) {
            // 現在のビル情報があった場合
            bilSrchCP.setSitenCd(this.instBilInfoBO.getSitenCd());
            bilSrchCP.setSitenNm(this.instBilInfoBO.getSitenNm());
            bilSrchCP.setEigyoCd(this.instBilInfoBO.getEigyoCd());
            bilSrchCP.setEigyoNm(this.instBilInfoBO.getEigyoNm());
            //v2_2-49 削除開始
            //bilSrchCP.setSisnkaiCd(this.instBilInfoBO.getSisnkaiCd());
            //bilSrchCP.setSisnkaiNm(this.instBilInfoBO.getSisnkaiNm());
            //v2_2-49 削除終了
            bilSrchCP.setScCd(this.instBilInfoBO.getScCd());
            bilSrchCP.setScNm(this.instBilInfoBO.getScNm());
            //v2_2-49 削除開始
            //bilSrchCP.setBillId(this.instBilInfoBO.getBillId());
            //bilSrchCP.setBillNm(this.instBilInfoBO.getBillNm());
            //v2_2-49 削除終了
        }
        if (MHH.isDebug()) {
            MHH.debug("ビル検索画面へのパラメータ [" + bilSrchCP + "]");
        }
        // ビル検索画面を生成
        //CWK2-0256PT2 修正開始
        //BilSrchCL bilSrchCL = new BilSrchCL(this);
        bilSrchCL = new BilSrchCL(this);
        //CWK2-0256PT2 修正終了
        // ビル検索画面を表示
        bilSrchCL.setVisible(true);
        // ビル検索画面に遷移パラメータ情報を譲渡
        bilSrchCL.receiveParentParameter(bilSrchCP);
        // ビル検索画面の初期情報表示処理を実行
        bilSrchCL.displayBilSrch();

        // 自画面を非活性化
        this.setEnabled(false);
    }

    /**
     * <p>[概 要] 設備状態選択画面を表示します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param e アクションイベント
     */
    private void buttonEquipmentStateComparisonActionPerformed(ActionEvent e) {

        // 設備状態選択画面
        EquipStatSelCP equipStatSelCP = new EquipStatSelCP();
        equipStatSelCP.setSitenCd(this.instBilInfoBO.getSitenCd());
        equipStatSelCP.setSitenNm(this.instBilInfoBO.getSitenNm());
        equipStatSelCP.setOpcSbtCd(this.instBilInfoBO.getOpssbtCd());
        equipStatSelCP.setEigyoCd(this.instBilInfoBO.getEigyoCd());
        equipStatSelCP.setEigyoNm(this.instBilInfoBO.getEigyoNm());
        equipStatSelCP.setScCd(this.instBilInfoBO.getScCd());
        equipStatSelCP.setScNm(this.instBilInfoBO.getScNm());
        equipStatSelCP.setSisnkaiCd(this.instBilInfoBO.getSisnkaiCd());
        equipStatSelCP.setSisnkaiNm(this.instBilInfoBO.getSisnkaiNm());
        equipStatSelCP.setBillId(this.instBilInfoBO.getBillId());
        equipStatSelCP.setBlRank(this.textHelper.getPlainBlrank(this.instBilInfoBO.getBlrankCd()));
        equipStatSelCP.setBillNm(this.instBilInfoBO.getBillNm());
        equipStatSelCP.setBillKnm(this.instBilInfoBO.getBillKnm());
        equipStatSelCL = new EquipStatSelCL();
        equipStatSelCL.receiveParentParameter(this, equipStatSelCP);
        equipStatSelCL.show();
        equipStatSelCL.displayEquipStatSel();
        getButtonEquipmentStateComparison().setEnabled(false);
    }

    /**
     * 設備状態設定画面です。
     */
    private EquipStatSelCL equipStatSelCL;

    /**
     * <p>[概 要] 遷移先画面でキャンセルされたことを通知されます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param childFrame 定間隔計測表示画面から呼び出された子画面（EquipStatSelCL ）
     */
    public void receiveCancel(AbstractFrame childFrame) {

        if (childFrame == equipStatSelCL) {
            equipStatSelCL = null;
        }

        if (this.instBilInfoBO != null && this.instBilInfoBO.getBillId() != null) {
            // 設備状態比較
            getButtonEquipmentStateComparison().setEnabled(true);
        } else {
            // 設備状態比較
            getButtonEquipmentStateComparison().setEnabled(false);
        }

    }

    /**
     * <p>[概 要] 一時記録ボタン押下処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param event アクションイベント
     */
    private void buttonMomentaryCacheActionPerformed(ActionEvent event) {

        TmpRecButtomPushEventThread thread = new TmpRecButtomPushEventThread(
            this);
        thread.start();
    }

    /**
     * <p>[概 要] 印刷ボタンのアクションを行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param event アクションイベント
     */
    private void buttonPrintOutActionPerformed(ActionEvent event) {

        // ①　xml 作成処理
        String xml = null;
        try {
            xml = RegIntMeasDispXMLCreator.createRegIntMeasDispXML(
                instBilInfoBO, textHelper, comAlarmBilStatInfo, getVisibleTable()
                    .getSnapShotGroupRowList());
        } catch (Exception e) {
            // システム異常ログを出力
            FatalErrorLogHelper logHelper = new FatalErrorLogHelper();
            logHelper.setExecutorName(FUNCTION_NAME);
            logHelper.setUserId((ClientCommonInfo.getInstance()).getUserId());
            logHelper.setMessageId("CZ00102");
            logHelper.setException(e);
            logHelper.writeLog();

            // 上記以外の異常が発生
            BaseDialog dialog = BaseDialog.createDialog(this, FUNCTION_NAME,
                (String) null, DialogConstants.BUTTON_KIND_OK,
                DialogConstants.MESSAGE_KIND_ERROR, "CZ00115");
            dialog.showDialog();
            return;
        }

        MHH.debug(xml);

        // ②　xml → html 変換処理
        String html = null;
        try {
            html = XsltHelper.transform(xml, "RegIntMeasDisp.xsl");
        } catch (Exception e) {
            // システム異常ログを出力
            FatalErrorLogHelper logHelper = new FatalErrorLogHelper();
            logHelper.setExecutorName(FUNCTION_NAME);
            logHelper.setUserId((ClientCommonInfo.getInstance()).getUserId());
            logHelper.setMessageId("CZ00112");
            logHelper.setException(e);
            logHelper.writeLog();

            // 上記以外の異常が発生
            BaseDialog dialog = BaseDialog.createDialog(this, FUNCTION_NAME,
                (String) null, DialogConstants.BUTTON_KIND_OK,
                DialogConstants.MESSAGE_KIND_ERROR, "CZ00115");
            dialog.showDialog();
            return;
        }
        MHH.debug(html);

        // ③ html ファイル出力処理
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
                if (MHH.isDebug()) {
                    MHH.debug("ディレクトリを作成しました[" + f.getAbsolutePath() + "]");
                }
            }

            path = ClientCommonPathConstants.HTML_PATH
                + ClientUtil.FILE_SEPARATOR + filename;
            // FileOutputStream
            fos = new FileOutputStream(path);
            fos.write(html.getBytes());
        } catch (Exception e) {

            // エラーログを出力
            ErrorLogHelper logHelper = new ErrorLogHelper();
            logHelper.setExecutorName(FUNCTION_NAME);
            logHelper.setUserId((ClientCommonInfo.getInstance()).getUserId());
            logHelper.setMessageId("CZ00112");
            logHelper.setException(e);
            logHelper.writeLog();

            // 上記以外の異常が発生
            BaseDialog dialog = BaseDialog.createDialog(this, FUNCTION_NAME,
                (String) null, DialogConstants.BUTTON_KIND_OK,
                DialogConstants.MESSAGE_KIND_ERROR, "CZ00115");
            dialog.showDialog();
        } finally {
            if (fos != null) {
                try {
                    fos.close();
                } catch (IOException e) {
                    //CWK2-0089 SI3 追加開始
                    // エラーログを出力
                    ErrorLogHelper logHelper = new ErrorLogHelper();
                    logHelper.setExecutorName(FUNCTION_NAME);
                    logHelper.setUserId((ClientCommonInfo.getInstance()).getUserId());
                    logHelper.setMessageId("CZ00112");
                    logHelper.setException(e);
                    logHelper.writeLog();

                    // ダイアログ表示
                    BaseDialog dialog = BaseDialog.createDialog(this, FUNCTION_NAME,
                        (String) null, DialogConstants.BUTTON_KIND_OK,
                        DialogConstants.MESSAGE_KIND_ERROR, "CZ00115");
                    dialog.showDialog();
                    //CWK2-0089 SI3 追加終了
                }
            }
        }

        // ④ ブラウザ表示処理
        if (path != null) {
            MHH.debug(path);
            try {
                HtmlUtil.showie(path);
            } catch (IOException e) {

                // エラーログを出力
                ErrorLogHelper logHelper = new ErrorLogHelper();
                logHelper.setExecutorName(FUNCTION_NAME);
                logHelper.setUserId((ClientCommonInfo.getInstance())
                    .getUserId());
                logHelper.setMessageId("CZ00115");
                logHelper.setException(e);
                logHelper.writeLog();

                // 上記以外の異常が発生
                BaseDialog dialog = BaseDialog.createDialog(this, FUNCTION_NAME,
                    (String) null, DialogConstants.BUTTON_KIND_OK,
                    DialogConstants.MESSAGE_KIND_ERROR, "CZ00115");
                dialog.showDialog();
            }
        }
    }

    /**
     * <p>[概 要] フィルタ項目パネルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return フィルタ項目パネル
     */
    private BasePanel getBasePanel() {

        if (basePanel == null) {
            basePanel = new BasePanel();
            basePanel.setLayout(null);
            basePanel.setOpaque(true);
            basePanel.setBackground(BaseColorConstants.BACK_WIDGETS);
            basePanel.setBorder(null);
            basePanel.setPreferredSize(new Dimension(800, 395));
            basePanel.add(getPanelEquipmentFilter());
            basePanel.add(getPanelDispInfoFilter(), null);
            basePanel.add(getButtonReset(), null);
            basePanel.add(getButtonFilterAct(), null);
        }
        return basePanel;
    }

    /**
     * <p>[概 要] 検索ボタン（バーコード）を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 検索ボタン（バーコード）
     */
    private BaseButton getButtonBarcdNumSrch() {

        if (buttonBarcdNumSrch == null) {
            buttonBarcdNumSrch = new BaseButton();
            buttonBarcdNumSrch.setText("検索");
            buttonBarcdNumSrch.setLocation(590, 45);
            buttonBarcdNumSrch.addActionListener(new ActionListener() {

                public void actionPerformed(ActionEvent event) {

                    // バーコード検索ボタン押下処理を行う。
                    buttonBarcdNumSrchActionPerformed(event);

                }
            });
        }
        return buttonBarcdNumSrch;
    }

    /**
     * <p>[概 要] ビル検索ボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビル検索ボタン
     */
    private BaseButton getButtonBilSrch() {

        if (buttonBilSrch == null) {
            buttonBilSrch = new BaseButton();
            buttonBilSrch.setText("検索");
            buttonBilSrch.setLocation(100, 45);
            // ビル検索ボタンのアクションを設定
            buttonBilSrch.addActionListener(new ActionListener() {

                public void actionPerformed(ActionEvent event) {

                    // ビル検索ボタンアクション実行処理を行う
                    buttonBilSrchActionPerformed(event);

                }
            });
        }
        return buttonBilSrch;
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
            //buttonClose.setLocation(810, 585);
            buttonClose.setLocation(810, 577);
            buttonClose.setText("閉じる");
            buttonClose.addActionListener(new CloseButtonActionAdapter(this));
        }
        return buttonClose;
    }

    /**
     * <p>[概 要] 設備状態比較ボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 設備状態比較ボタン
     */
    private BaseButton getButtonEquipmentStateComparison() {

        if (buttonEquipmentStateComparison == null) {
            buttonEquipmentStateComparison = new BaseButton();
            buttonEquipmentStateComparison.setText("設備状態比較");
            buttonEquipmentStateComparison.setLocation(490, 10);
            buttonEquipmentStateComparison
                .addActionListener(new ActionListener() {

                    public void actionPerformed(ActionEvent e) {

                        buttonEquipmentStateComparisonActionPerformed(e);
                    }
                });
        }
        return buttonEquipmentStateComparison;
    }

    /**
     * <p>[概 要] 実行ボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 実行ボタン
     */
    private BaseButton getButtonExecute() {

        if (buttonExecute == null) {
            buttonExecute = new BaseButton();

            buttonExecute.setLocation(810, 125);
            buttonExecute.setText("実行");
            buttonExecute.addActionListener(new ActionListener() {

                public void actionPerformed(ActionEvent e) {

                    buttonExecuteActionPerformed(e);
                }
            });
        }
        return buttonExecute;
    }

    /**
     * <p>[概 要] 実行ボタンアクションを行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param e アクションイベント
     */
    private void buttonExecuteActionPerformed(ActionEvent e) {

        //CWK2-0028SI4 追加開始
        // 入力履歴ファイル出力用のビルID、OPC識別CD、フィルタ項目を設定
        this.outputBillId = userInputMemory.getBillId();
        this.outputOpssbtCd = userInputMemory.getOpssbtCd();
        this.outputFilterObject = createFilterObject();
        //CWK2-0028SI4 追加終了

        ActButtonPushEventThread thread = new ActButtonPushEventThread(this);
        thread.start();
    }

    /**
     * <p>[概 要] ファイル出力ボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ファイル出力ボタン
     */
    private BaseButton getButtonFileOutput() {

        if (buttonFileOutput == null) {
            buttonFileOutput = new BaseButton();
            buttonFileOutput.setText("ファイル出力");
            buttonFileOutput.setLocation(250, 10);
            buttonFileOutput.addActionListener(new ActionListener() {

                public void actionPerformed(ActionEvent e) {

                    buttonFileOutputActionPerformed(e);
                }
            });
        }
        return buttonFileOutput;
    }

    /**
     * <p>[概 要] ファイル出力ボタンのアクションを行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param event アクションイベント
     */
    private void buttonFileOutputActionPerformed(ActionEvent event) {

        try {
            String fileName = FileNameMaker.makeCsvFileName(FUNCTION_NAME);
            ArrayList csvList = new ArrayList();
            // ヘッダのタイトルの List
            ArrayList headerTitles = new ArrayList();
            String[] headerTitleVaues = {"エリア", "県域", "サービスセンタ", "ビルランク", "ビル",
                "ビル読み仮名", "ビル資産管理会社", "ＥＮＧ設置", "通信異常（共有）", "停電（共有）", "ＥＮＧ（共有）",
                "Ｂ系（共有）", "ビル状態（入局）", "ビル状態（特定作業）", "マスク状態（停電）"};
            int length = headerTitleVaues.length;
            for (int i = 0; i < length; i++) {
                headerTitles.add(headerTitleVaues[i]);
            }
            csvList.add(headerTitles);
            // ヘッダの値の List
            ArrayList headerValues = new ArrayList();
            if (instBilInfoBO != null) {
                //  0 エリア
                headerValues.add(instBilInfoBO.getSitenNm());
                //  1 県域
                headerValues.add(instBilInfoBO.getEigyoNm());
                //  2 サービスセンタ
                headerValues.add(instBilInfoBO.getScNm());
                //  3 ビルランク
                headerValues.add(textHelper.getPlainBlrank(instBilInfoBO.getBlrankCd()));
                //  4 ビル
                headerValues.add(instBilInfoBO.getBillNm());
                //  5 ビル読み仮名
                if (instBilInfoBO.getBillKnm() == null) {
                    headerValues.add("－");
                } else {
                    headerValues.add(instBilInfoBO.getBillKnm());
                }
                //  6 ビル資産管理会社
                headerValues.add(instBilInfoBO.getSisnkaiNm());
                //  7 ＥＮＧ設置
                headerValues.add(instBilInfoBO.getEngineNm());
            }
            if (comAlarmBilStatInfo != null) {
                //  8 通信異常（共有）
                if (comAlarmBilStatInfo.getComAlarmCommTrbl() == 1) {
                    headerValues.add("有");
                } else {
                    headerValues.add("");
                }
                //  9 停電（共有）
                if ((comAlarmBilStatInfo.getComAlarmPowerfailExistThisBil() == 1 || comAlarmBilStatInfo
                    .getComAlarmPowerfailExistOtherBil() == 1)) {
                    headerValues.add("有");
                } else {
                    headerValues.add("");
                }
                // 10 ＥＮＧ（共有）
                if (comAlarmBilStatInfo.getComAlarmEng() == 2) {
                    headerValues.add("故障");

                } else if (comAlarmBilStatInfo.getComAlarmEng() == 1) {
                    headerValues.add("運転");
                } else {
                    headerValues.add("");
                }
                // 11 Ｂ系（共有）
                if (!ClientCommonInfo.getInstance().isCustomerUser()
                    && (comAlarmBilStatInfo.getComAlarmBSeriesInfoThisBil() == 1 || comAlarmBilStatInfo
                        .getComAlarmBSeriesInfoOtherBil() == 1)) {
                    headerValues.add("有");
                } else {
                    headerValues.add("");
                }
                // 12 ビル状態（入局）
                if (comAlarmBilStatInfo.getBilStatEnterExist() == 1) {
                    headerValues.add("有");
                } else {
                    headerValues.add("");
                }
                // 13 ビル状態（特定作業）
                if (!ClientCommonInfo.getInstance().isCustomerUser()
                    && comAlarmBilStatInfo.getBilStatSpecifyWorkExist() == 1) {
                    headerValues.add("有");
                } else {
                    headerValues.add("");
                }
                // 14 マスク状態（停電）
                if (comAlarmBilStatInfo.getBilStatPowerfailMaskExist() == 1) {
                    headerValues.add("マスク中");
                } else {
                    headerValues.add("");
                }
            }

            csvList.add(headerValues);

            // ヘッダと詳細を一行空けるための List
            ArrayList blankBorder  = new ArrayList();
            blankBorder.add("");
            csvList.add(blankBorder);

            String[] detailTitleValues = {"フロア", "ＲＥ状態（試験中）", "ＲＥ状態（Ｍ系異常）",
                "設備名（共有）", "設備名（個別）", "号器", "ユニット台数", "設備資産管理会社", "設備資産管理事業所",
                "設備状態（試験中）", "設備状態（新設中）", "警報発生日時", "警報種別", "警報内容", "対応分類",
                // v3_1-99 変更開始
                //"共有フラグ", "計測値名称", "計測値", "検出値／設定値", "蓄電池放電残時間", "ＥＮＧ運転可能時間",
                "共有フラグ", "計測値名称", "計測値", "検出値／設定値", "蓄電池耐用保持時間", "ＥＮＧ運転可能時間",
                // v3_1-99 変更終了
                "マスク情報（警報）", "蓄電池名称", "設備供給先", "システム番号", "監視収容", "業務規制",
                "通信異常箇所"};
            length = detailTitleValues.length;
            // ヘッダの値の List
            ArrayList detailTitles = new ArrayList();
            for (int i = 0; i < length; i++) {
                detailTitles.add(detailTitleValues[i]);
            }
            csvList.add(detailTitles);

            List tableRowList = getVisibleTable().getSnapShotGroupRowList();
            int size = tableRowList.size();
            ArrayList detailRow;
            for (int i = 0; i < size; i++) {
                RegIntMeasDispTableRow tableRow = (RegIntMeasDispTableRow) tableRowList
                    .get(i);
                detailRow = tableRow.toCsvArrayList(textHelper, supplyInfoGetRsltBO,
                    systemNumInfoBO);
                if (detailRow != null) {
                    csvList.add(detailRow);
                }
            }
            CsvHelper.saveFile(csvList, this, fileName);
        } catch (CsvHelperException e) {

            // システム異常ログを出力
            FatalErrorLogHelper logHelper = new FatalErrorLogHelper();
            logHelper.setExecutorName(FUNCTION_NAME);
            logHelper.setUserId((ClientCommonInfo.getInstance()).getUserId());
            logHelper.setMessageId("CZ00112");
            logHelper.setException(e);
            logHelper.writeLog();

            // 上記以外の異常が発生
            BaseDialog dialog = BaseDialog.createDialog(this, FUNCTION_NAME,
                (String) null, DialogConstants.BUTTON_KIND_OK,
                DialogConstants.MESSAGE_KIND_ERROR, "CZ00112");
            dialog.showDialog();
        }
    }

    /**
     * <p>[概 要] フィルタ実行ボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return フィルタ実行ボタン
     */
    private BaseButton getButtonFilterAct() {

        if (buttonFilterAct == null) {
            buttonFilterAct = new BaseButton();
            buttonFilterAct.setLocation(445, 360);
            buttonFilterAct.setText("フィルタ実行");
            buttonFilterAct.setOpaque(true);
            buttonFilterAct.addActionListener(new ActionListener() {

                public void actionPerformed(ActionEvent e) {

                    buttonFilterActActionPerformed(e);
                }
            });
        }
        return buttonFilterAct;
    }

    /**
     * <p>[概 要] フィルタ実行ボタンのアクションを行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param event アクションイベント
     */
    private void buttonFilterActActionPerformed(ActionEvent event) {

        //CWK2-0028SI4 追加開始
        // 入力履歴ファイル出力用のフィルタ項目を設定
        this.outputFilterObject = createFilterObject();
        //CWK2-0028SI4 追加終了

        // 現在適応中のフィルタ項目に設定
        currentFilterObject = createFilterObject();

        final boolean filterChangedFlag = resetFilter.isChanged(currentFilterObject);
        Comparator comparator;
        if (currentFilterObject.getEquipFilterOption() == FilterObject.OPTION_RECEPT_EQUIP) {
            comparator = TableRowComparator
                .createComparator(currentFilterObject.getMREFlag(), currentFilterObject.getReceptKind());
        } else {
            comparator = TableRowComparator
            .createComparator(this.sortCondInputCP);
        }
        SortEventThread sortEvent = new SortEventThread(this, comparator) {

            protected void terminate() {

                SwingUtilities.invokeLater(new Runnable() {

                    public void run() {

                        showTableTab();
                        buttonFilterAct.setEnabled(false);
                        tabbedPane.requestFocus(true);
                        // フィルタ表示中ラベルの点灯状態を設定
                        getLabelFilterDisp().setEnabled(filterChangedFlag);
                    }
                });
            }
        };
        sortEvent.start();
    }

    /**
     * <p>[概 要] 入力履歴ボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 入力履歴ボタン
     */
    private BaseButton getButtonInputHistory() {

        if (buttonInputHistory == null) {
            buttonInputHistory = new BaseButton();
            buttonInputHistory.setText("入力履歴");
            buttonInputHistory.setLocation(220, 45);
            buttonInputHistory.addActionListener(new ActionListener() {

                public void actionPerformed(ActionEvent event) {

                    buttonInputHistoryActionPerformed(event);
                }
            });
        }
        return buttonInputHistory;
    }

    /**
     * <p>[概 要] 入力履歴ボタンのアクションを行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param event アクションイベント
     */
    private void buttonInputHistoryActionPerformed(ActionEvent event) {

        RegIntMeasDispHistoryIOHelper.inputFile(this);
    }

    /**
     * <p>[概 要] 一時記録ボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 一時記録ボタン
     */
    private BaseButton getButtonMomentaryCache() {

        if (buttonMomentaryCache == null) {
            buttonMomentaryCache = new BaseButton();
            buttonMomentaryCache.setText("一時記録");
            buttonMomentaryCache.setLocation(370, 10);
            buttonMomentaryCache.addActionListener(new ActionListener() {

                public void actionPerformed(ActionEvent e) {

                    buttonMomentaryCacheActionPerformed(e);
                }
            });
        }
        return buttonMomentaryCache;
    }

    /**
     * <p>[概 要] 印刷ボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 印刷ボタン
     */
    private BaseButton getButtonPrintOut() {

        if (buttonPrintOut == null) {
            buttonPrintOut = new BaseButton();
            buttonPrintOut.setText("印刷");
            buttonPrintOut.setLocation(130, 10);
            buttonPrintOut.addActionListener(new ActionListener() {

                public void actionPerformed(ActionEvent e) {

                    buttonPrintOutActionPerformed(e);

                }
            });
        }
        return buttonPrintOut;
    }

    /**
     * <p>[概 要] 並べ替えボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 並べ替えボタン
     */
    private BaseButton getButtonRearrangement() {

        if (buttonRearrangement == null) {
            buttonRearrangement = new BaseButton();
            buttonRearrangement.setText("並べ替え");
            buttonRearrangement.setLocation(10, 10);

            buttonRearrangement.addActionListener(new ActionListener() {

                public void actionPerformed(ActionEvent e) {

                    buttonRearrangementActionPerformed(e);
                }
            });
        }
        return buttonRearrangement;
    }

    /**
     * <p>[概 要] 収容状況表示ボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 収容状況表示ボタン
     */
    private BaseButton getButtonReceptSttnDisp() {

        if (buttonReceptSttnDisp == null) {
            buttonReceptSttnDisp = new BaseButton();
            buttonReceptSttnDisp.setLocation(745, 10);
            buttonReceptSttnDisp.setText("収容状況表示");
            buttonReceptSttnDisp.setOpaque(true);
            buttonReceptSttnDisp.addActionListener(new ActionListener() {

                public void actionPerformed(ActionEvent e) {

                    EquipComboBoxItem selection = (EquipComboBoxItem) getComboBoxReceptEquipGoki()
                        .getSelectedItem();
                    ReceptEquipGokiListInfoBO equipInfo = selection
                        .getEquipGokiListInfoBO();
                    AccomInfoDetailCP accomInfoDetailCP = new AccomInfoDetailCP();
                    accomInfoDetailCP.seteandwOpcDistingCd(instBilInfoBO
                        .getOpssbtCd());
                    accomInfoDetailCP.setblockBranchCd(equipInfo.getSitenCd());
                    accomInfoDetailCP.setkenikiBranchCd(equipInfo.getEigyoCd());
                    accomInfoDetailCP.setscCd(equipInfo.getScCd());
                    accomInfoDetailCP.setbilId(equipInfo.getBillId());
                    accomInfoDetailCP.setSotiId(equipInfo.getDivId());
                    accomInfoDetailCP.setAlarmId(NullValueConstants.LONG_NULL);
                    AccomInfoDetailCL accomInfoDetailCL = new AccomInfoDetailCL();
                    accomInfoDetailCL.receiveParentParameter(accomInfoDetailCP);
                    accomInfoDetailCL.show();
                    accomInfoDetailCL.displayAccomInfoDetail();
                }
            });
        }
        return buttonReceptSttnDisp;
    }

    /**
     * <p>[概 要] リセットボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return リセットボタン
     */
    private BaseButton getButtonReset() {

        if (buttonReset == null) {
            buttonReset = new BaseButton();
            buttonReset.setLocation(325, 360);
            buttonReset.setText("リセット");
            buttonReset.setOpaque(true);
            buttonReset.addActionListener(new ActionListener() {

                public void actionPerformed(ActionEvent e) {

                    setEnabledButtonFilterAct(true);
                    resetFilterItems();
                }
            });
        }
        return buttonReset;
    }

    /**
     * <p>[概 要] 警報チェックボックスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報チェックボックス
     */
    private BaseCheckBox getCheckBoxAlarm() {

        if (checkBoxAlarm == null) {
            checkBoxAlarm = new BaseCheckBox();
            checkBoxAlarm.setOpaque(false);
            checkBoxAlarm.setLocation(5, 15);
            checkBoxAlarm.setSize(100, 25);
            checkBoxAlarm.setText("警報");
            checkBoxAlarm.addActionListener(new ActionListener() {

                public void actionPerformed(ActionEvent e) {

                    setEnabledButtonFilterAct(true);

                }
            });
        }
        return checkBoxAlarm;
    }

    /**
     * <p>[概 要] 警報種別チェックボックスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報種別チェックボックス
     */
    private BaseCheckBox getCheckBoxAlarmKind() {

        if (checkBoxAlarmKind == null) {
            checkBoxAlarmKind = new BaseCheckBox();
            checkBoxAlarmKind.setOpaque(false);
            checkBoxAlarmKind.setLocation(5, 10);
            checkBoxAlarmKind.setSize(100, 25);
            checkBoxAlarmKind.setText("警報種別");
            checkBoxAlarmKind.addActionListener(new ActionListener() {

                public void actionPerformed(ActionEvent e) {

                    if (e != null) {
                        setEnabledButtonFilterAct(true);
                    }
                    boolean selected = checkBoxAlarmKind.isSelected();
                    checkBoxSmj.setEnabled(selected);
                    checkBoxMj.setEnabled(selected);
                    checkBoxCommTrbl.setEnabled(selected);
                    checkBoxPowerfail.setEnabled(selected);
                    checkBoxMn.setEnabled(selected);
                    checkBoxSt.setEnabled(selected);
                    checkBoxUs.setEnabled(selected);
                    checkBoxDi.setEnabled(selected);
                }
            });
        }
        return checkBoxAlarmKind;
    }

    /**
     * <p>[概 要] 警報マスク中チェックボックスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報マスク中チェックボックス
     */
    private BaseCheckBox getCheckBoxAlarmMask() {

        if (checkBoxAlarmMask == null) {
            checkBoxAlarmMask = new BaseCheckBox();
            checkBoxAlarmMask.setOpaque(false);
            checkBoxAlarmMask.setLocation(5, 5);
            checkBoxAlarmMask.setSize(100, 25);
            checkBoxAlarmMask.setText("警報マスク中");
            checkBoxAlarmMask.addActionListener(new ActionListener() {

                public void actionPerformed(ActionEvent e) {

                    setEnabledButtonFilterAct(true);
                }
            });
        }
        return checkBoxAlarmMask;
    }

    /**
     * <p>[概 要] 蓄電池供給設備チェックボックスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 蓄電池供給設備チェックボックス
     */
    private BaseCheckBox getCheckBoxBatSupplyEquip() {

        if (checkBoxBatSupplyEquip == null) {
            checkBoxBatSupplyEquip = new BaseCheckBox();
            checkBoxBatSupplyEquip.setOpaque(false);
            checkBoxBatSupplyEquip.setLocation(10, 10);
            checkBoxBatSupplyEquip.setSize(120, 25);
            checkBoxBatSupplyEquip.setText("蓄電池供給設備");
            checkBoxBatSupplyEquip.addActionListener(new ActionListener() {

                public void actionPerformed(ActionEvent e) {

                    setEnabledButtonFilterAct(true);
                }
            });
        }
        return checkBoxBatSupplyEquip;
    }

    /**
     * <p>[概 要] 通信異常チェックボックスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 通信異常チェックボックス
     */
    private BaseCheckBox getCheckBoxCommTrbl() {

        if (checkBoxCommTrbl == null) {
            checkBoxCommTrbl = new BaseCheckBox();
            checkBoxCommTrbl.setOpaque(false);
            checkBoxCommTrbl.setLocation(205, 5);
            checkBoxCommTrbl.setSize(100, 25);
            checkBoxCommTrbl.setText("通信異常");
            checkBoxCommTrbl.addActionListener(new ActionListener() {

                public void actionPerformed(ActionEvent e) {

                    setEnabledButtonFilterAct(true);
                }
            });
        }
        return checkBoxCommTrbl;
    }

    /**
     * <p>[概 要] ＤＩチェックボックスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ＤＩチェックボックス
     */
    private BaseCheckBox getCheckBoxDi() {

        if (checkBoxDi == null) {
            checkBoxDi = new BaseCheckBox();
            checkBoxDi.setOpaque(false);
            checkBoxDi.setLocation(305, 30);
            checkBoxDi.setSize(100, 25);
            checkBoxDi.setText("ＤＩ");
            checkBoxDi.addActionListener(new ActionListener() {

                public void actionPerformed(ActionEvent e) {

                    setEnabledButtonFilterAct(true);
                }
            });
        }
        return checkBoxDi;
    }

    /**
     * <p>[概 要] エンジン設備チェックボックスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return エンジン設備チェックボックス
     */
    private BaseCheckBox getCheckBoxEngEquip() {

        if (checkBoxEngEquip == null) {
            checkBoxEngEquip = new BaseCheckBox();
            checkBoxEngEquip.setOpaque(false);
            checkBoxEngEquip.setLocation(172, 10);
            checkBoxEngEquip.setSize(120, 25);
            checkBoxEngEquip.setText("エンジン設備");
            checkBoxEngEquip.addActionListener(new ActionListener() {

                public void actionPerformed(ActionEvent e) {

                    setEnabledButtonFilterAct(true);
                }
            });
        }
        return checkBoxEngEquip;
    }

    /**
     * <p>[概 要] 設備状態指定チェックボックスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 設備状態指定チェックボックス
     */
    private BaseCheckBox getCheckBoxEquipStat() {

        if (checkBoxEquipStat == null) {
            checkBoxEquipStat = new BaseCheckBox();
            checkBoxEquipStat.setOpaque(false);
            checkBoxEquipStat.setLocation(5, 10);
            checkBoxEquipStat.setSize(100, 25);

            checkBoxEquipStat.setText("設備状態");
            checkBoxEquipStat.addActionListener(new ActionListener() {

                public void actionPerformed(ActionEvent e) {

                    setEnabledButtonFilterAct(true);
                    boolean selected = checkBoxEquipStat.isSelected();
                    checkBoxAlarmMask.setEnabled(selected);
                    checkBoxTest.setEnabled(selected);
                    checkBoxNew.setEnabled(selected);
                }
            });
        }
        return checkBoxEquipStat;
    }

    /**
     * <p>[概 要] 計測値チェックボックスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 計測値チェックボックス
     */
    private BaseCheckBox getCheckBoxMeasValue() {

        if (checkBoxMeasValue == null) {
            checkBoxMeasValue = new BaseCheckBox();
            checkBoxMeasValue.setOpaque(false);
            checkBoxMeasValue.setLocation(105, 15);
            checkBoxMeasValue.setSize(100, 25);
            checkBoxMeasValue.setText("計測値");

            checkBoxMeasValue.addActionListener(new ActionListener() {

                public void actionPerformed(ActionEvent e) {

                    setEnabledButtonFilterAct(true);

                }

            });
        }
        return checkBoxMeasValue;
    }

    /**
     * <p>[概 要] ＭＪチェックボックスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ＭＪチェックボックス
     */
    private BaseCheckBox getCheckBoxMj() {

        if (checkBoxMj == null) {
            checkBoxMj = new BaseCheckBox();
            checkBoxMj.setOpaque(false);
            checkBoxMj.setLocation(105, 5);
            checkBoxMj.setSize(100, 25);
            checkBoxMj.setText("ＭＪ");
            checkBoxMj.addActionListener(new ActionListener() {

                public void actionPerformed(ActionEvent e) {

                    setEnabledButtonFilterAct(true);
                }
            });
        }
        return checkBoxMj;
    }

    /**
     * <p>[概 要] ＭＮチェックボックスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ＭＮチェックボックス
     */
    private BaseCheckBox getCheckBoxMn() {

        if (checkBoxMn == null) {
            checkBoxMn = new BaseCheckBox();
            checkBoxMn.setOpaque(false);
            checkBoxMn.setLocation(5, 30);
            checkBoxMn.setSize(100, 25);
            checkBoxMn.setText("ＭＮ");
            checkBoxMn.addActionListener(new ActionListener() {

                public void actionPerformed(ActionEvent e) {

                    setEnabledButtonFilterAct(true);
                }
            });
        }
        return checkBoxMn;
    }

    /**
     * <p>[概 要] 新設中チェックボックスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 新設中チェックボックス
     */
    private BaseCheckBox getCheckBoxNew() {

        if (checkBoxNew == null) {
            checkBoxNew = new BaseCheckBox();
            checkBoxNew.setOpaque(false);
            checkBoxNew.setLocation(205, 5);
            checkBoxNew.setSize(100, 25);
            checkBoxNew.setText("新設中");

            checkBoxNew.addActionListener(new ActionListener() {

                public void actionPerformed(ActionEvent e) {

                    setEnabledButtonFilterAct(true);
                }
            });
        }
        return checkBoxNew;
    }

    /**
     * <p>[概 要] 停電チェックボックスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 停電チェックボックス
     */
    private BaseCheckBox getCheckBoxPowerfail() {

        if (checkBoxPowerfail == null) {
            checkBoxPowerfail = new BaseCheckBox();
            checkBoxPowerfail.setOpaque(false);
            checkBoxPowerfail.setLocation(305, 5);
            checkBoxPowerfail.setSize(100, 25);
            checkBoxPowerfail.setText("停電");

            checkBoxPowerfail.addActionListener(new ActionListener() {

                public void actionPerformed(ActionEvent e) {

                    setEnabledButtonFilterAct(true);
                }
            });
        }
        return checkBoxPowerfail;
    }

    /**
     * <p>[概 要] ＳＭＪチェックボックスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ＳＭＪチェックボックス
     */
    private BaseCheckBox getCheckBoxSmj() {

        if (checkBoxSmj == null) {
            checkBoxSmj = new BaseCheckBox();
            checkBoxSmj.setOpaque(false);
            checkBoxSmj.setLocation(5, 5);
            checkBoxSmj.setSize(100, 25);
            checkBoxSmj.setText("ＳＭＪ");
            checkBoxSmj.addActionListener(new ActionListener() {

                public void actionPerformed(ActionEvent e) {

                    setEnabledButtonFilterAct(true);
                }
            });
        }
        return checkBoxSmj;
    }

    /**
     * <p>[概 要] ＳＴチェックボックスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ＳＴチェックボックス
     */
    private BaseCheckBox getCheckBoxSt() {

        if (checkBoxSt == null) {
            checkBoxSt = new BaseCheckBox();
            checkBoxSt.setOpaque(false);
            checkBoxSt.setLocation(105, 30);
            checkBoxSt.setSize(100, 25);
            checkBoxSt.setText("ＳＴ");

            checkBoxSt.addActionListener(new ActionListener() {

                public void actionPerformed(ActionEvent e) {

                    setEnabledButtonFilterAct(true);
                }
            });
        }
        return checkBoxSt;
    }

    /**
     * <p>[概 要] 蓄電池名称チェックボックスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 蓄電池名称チェックボックス
     */
    private BaseCheckBox getCheckBoxStrgbatNm() {

        if (checkBoxStrgbatNm == null) {
            checkBoxStrgbatNm = new BaseCheckBox();
            checkBoxStrgbatNm.setOpaque(false);
            checkBoxStrgbatNm.setLocation(205, 15);
            checkBoxStrgbatNm.setSize(100, 25);
            checkBoxStrgbatNm.setText("蓄電池名称");

            checkBoxStrgbatNm.addActionListener(new ActionListener() {

                public void actionPerformed(ActionEvent e) {

                    setEnabledButtonFilterAct(true);

                }
            });
        }
        return checkBoxStrgbatNm;
    }

    /**
     * <p>[概 要] 試験中チェックボックスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 試験中チェックボックス
     */
    private BaseCheckBox getCheckBoxTest() {

        if (checkBoxTest == null) {
            checkBoxTest = new BaseCheckBox();
            checkBoxTest.setOpaque(false);
            checkBoxTest.setLocation(105, 5);
            checkBoxTest.setSize(100, 25);
            checkBoxTest.setText("試験中");

            checkBoxTest.addActionListener(new ActionListener() {

                public void actionPerformed(ActionEvent e) {

                    setEnabledButtonFilterAct(true);
                }
            });
        }
        return checkBoxTest;
    }

    /**
     * <p>[概 要] ＵＳチェックボックスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ＵＳチェックボックス
     */
    private BaseCheckBox getCheckBoxUs() {

        if (checkBoxUs == null) {
            checkBoxUs = new BaseCheckBox();
            checkBoxUs.setOpaque(false);
            checkBoxUs.setLocation(205, 30);
            checkBoxUs.setSize(100, 25);
            checkBoxUs.setText("ＵＳ");

            checkBoxUs.addActionListener(new ActionListener() {

                public void actionPerformed(ActionEvent e) {

                    setEnabledButtonFilterAct(true);
                }
            });
        }
        return checkBoxUs;
    }

    /**
     * <p>[概 要] 定間隔計測ヘッダテーブルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 定間隔計測ヘッダテーブル
     */
    private BaseTable getColumnHeaderTable(RegIntMeasDispCL newRegIntMeasDispCL) {

        if (columnHeaderTable == null) {
            //IV-V1-2-1 変更開始
            //columnHeaderTable = new BaseTable();
            BaseTableDataModel model = new BaseTableDataModel();
            columnHeaderTable = new BaseTable(model,COLUMN_WIDTH);
            //IV-V1-2-1 変更終了
            // テーブルの行の高さを設定
            //IV-V1-2-1 修正行
            //columnHeaderTable.setPixelHeight(JCTableEnum.ALL, 21);
            columnHeaderTable.setRowHeight(21);

            BaseTableRowGroup columnHeader = new BaseTableRowGroup(
                RegIntMeasDispTableRow.COLUMN_HEADER_SIZE);
            //IV-V1-2-1 削除行
            //columnHeaderTable.setSelectionPolicy(JCTableEnum.SELECT_NONE);

            BaseTableRow row1 = RegIntMeasDispTableRow.createTableRow();
            RegIntMeasDispTableRow.setBorderTop(row1);
            RegIntMeasDispTableRow.setAlignmentCenter(row1);
            //IV-V1-2-1 削除行開始
            //row1.getCellStyleAt(3).setCellBorderSides(
            //    JCTableEnum.BORDERSIDE_ALL);
            //IV-V1-2-1 削除行開始
            row1.setValueAt("フロア", 0);

            ActionListener allHideAction = new ActionListener() {

                public void actionPerformed(ActionEvent e) {
                    int selectedRow = newRegIntMeasDispCL.getVisibleTable().getSelectedRow();
                    RegIntMeasDispTableRow row = null;
                    if(selectedRow != -1) {
                        row =(RegIntMeasDispTableRow) 
                            newRegIntMeasDispCL.getVisibleTable().getSelectedTableRowGroup(selectedRow).getTableRowGroup();
                        setHideAll(true);
                        newRegIntMeasDispCL.getVisibleTable().setSelection(row);
                    } else {
                        setHideAll(true);
                    }

                }
            };
            row1.setValueAt(RegIntMeasDispTableRow.createButton(allHideAction,
                "▲"), 1);

            row1.setValueAt("設備・号器・システム番号", 2);

            row1.setValueAt("警報情報・計測情報", 3);

            
            MyBevelBorder cellBorder = null;

            for (int column = 0; column < RegIntMeasDispTableRow.COLUMN_HEADER_SIZE; column++){
                BaseCellStyle cellStyle = row1.getCellStyleAt(column);
                if(column == 0) {
                    cellBorder = new MyBevelBorder(BevelBorder.RAISED, true, 
                        true, false, false);
                    cellStyle.setBorder(cellBorder);
                } else if (column == 1) {
                    cellBorder = new MyBevelBorder(BevelBorder.RAISED, true, 
                        false, false, true);
                    cellStyle.setBorder(cellBorder);
                } else {
                    cellBorder = new MyBevelBorder(BevelBorder.RAISED, true, 
                        true, false, true);
                    cellStyle.setBorder(cellBorder);
                }
                row1.setCellStyleAt(cellStyle, column);
            }
            columnHeader.addTableRow(row1);

            BaseTableRow row2 = RegIntMeasDispTableRow.createTableRow();

            RegIntMeasDispTableRow.setBorderBottom(row2);
            RegIntMeasDispTableRow.setAlignmentCenter(row2);
            row2.setValueAt("監視収容", 0);

            ActionListener allShowAction = new ActionListener() {

                public void actionPerformed(ActionEvent e) {
                    int selectedRow = newRegIntMeasDispCL.getVisibleTable().getSelectedRow();
                    RegIntMeasDispTableRow row = null;
                    if(selectedRow != -1) {
                        row =(RegIntMeasDispTableRow) 
                            newRegIntMeasDispCL.getVisibleTable().getSelectedTableRowGroup(selectedRow).getTableRowGroup();
                        setHideAll(false);
                        newRegIntMeasDispCL.getVisibleTable().setSelection(row);
                    } else {
                        setHideAll(false);
                    }
                }
            };
            row2.setValueAt(RegIntMeasDispTableRow.createButton(allShowAction,
                "▼"), 1);

            row2.setValueAt("設備状態　　　　　　　　", 2);

            for (int column = 0; column < RegIntMeasDispTableRow.COLUMN_HEADER_SIZE; column++){
                BaseCellStyle cellStyle = row2.getCellStyleAt(column);
                if(column == 0) {
                    cellBorder = new MyBevelBorder(BevelBorder.RAISED, false, 
                        true, true, false);
                    cellStyle.setBorder(cellBorder);
                } else if (column == 1) {
                    cellBorder = new MyBevelBorder(BevelBorder.RAISED, false, 
                        false, true, true);
                    cellStyle.setBorder(cellBorder);
                } else {
                    cellBorder = new MyBevelBorder(BevelBorder.RAISED, false, 
                        true, true, true);
                    cellStyle.setBorder(cellBorder);
                }
                row2.setCellStyleAt(cellStyle, column);
            }

            columnHeader.addTableRow(row2);
            //IV-V1-2-1 修正開始
            //columnHeaderTable.setColumnHeader(columnHeader, COLUMN_WIDTH);
            columnHeaderTable.setColumnHeader(columnHeader);
            //columnHeaderTable.addSpannedRange(new JCCellRange(0, 3, 1, 3));
            //IV-V1-2-1 修正終了
            //columnHeaderTable.setBounds(5, 5, 860, 42);
            columnHeaderTable.setBounds(5, 5, 886, 42);
            RegIntMeasDispMouseAdapter mouseAdapter = new RegIntMeasDispMouseAdapter(
            newRegIntMeasDispCL);
            columnHeaderTable.addMouseListener(mouseAdapter);

            //v2_2-14 追加開始
            int borderSide = SideLoweredEtchedBorder.LEFT
                | SideLoweredEtchedBorder.TOP
                | SideLoweredEtchedBorder.RIGHT;
            columnHeaderTable.setBorder(new SideLoweredEtchedBorder(borderSide));
            //v2_2-14 追加終了
            //IV-V1-2-1 追加開始
            //背景色を指定
            columnHeaderTable.setBackground(BaseColorConstants.BACK_TABLE_COLUMN);
            //IV-V1-2-1 追加終了
        }
        return columnHeaderTable;
    }

    /**
     * <p>[概 要] 設備・号器コンボボックス（タイトル）を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 設備・号器コンボボックス（タイトル）
     */
    private BaseComboBox getComboBoxEquipGoki() {

        if (comboBoxEquipGoki == null) {
            comboBoxEquipGoki = new BaseComboBox();
            comboBoxEquipGoki.setLocation(315, 10);
            comboBoxEquipGoki.setSize(430, 25);
            comboBoxEquipGoki.addActionListener(new ActionListener() {

                public void actionPerformed(ActionEvent e) {

                    if (!comboBoxActionFlag) {
                        return;
                    }
                    setEnabledButtonFilterAct(true);

                    EquipGokiComboBoxItem selection = (EquipGokiComboBoxItem) comboBoxEquipGoki
                        .getSelectedItem();
                    if (selection != null
                        && selection.getDispEquipInfo() != null) {
                        comboBoxActionFlag = false;
                        DispEquipInfoBO dispEquipInfo = selection
                            .getDispEquipInfo();
                        setComboBoxSelection(getComboBoxFloor(), dispEquipInfo
                            .getFloorCd());
                        setComboBoxSelection(getComboBoxSisnkai(),
                            dispEquipInfo.getSisnkaiCd());
                        setComboBoxSelection(getComboBoxSotign(), dispEquipInfo
                            .getSotignCd());
                        filterComboBoxEquipGoki();
                        comboBoxActionFlag = true;
                    }
                }
            });
        }
        return comboBoxEquipGoki;
    }

    /**
     * <p>[概 要] フロアコンボボックスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return フロアコンボボックス
     */
    private BaseComboBox getComboBoxFloor() {

        if (comboBoxFloor == null) {
            comboBoxFloor = new BaseComboBox();
            comboBoxFloor.setLocation(58, 15);
            comboBoxFloor.setSize(95, 25);
            comboBoxFloor.addActionListener(new ActionListener() {

                public void actionPerformed(ActionEvent e) {

                    if (!comboBoxActionFlag) {
                        return;
                    }

                    setEnabledButtonFilterAct(true);
                    comboBoxActionFlag = false;
                    setEnabledComboBoxEquipGoki(true);
                    filterComboBoxEquipGoki();
                    if (0 < comboBoxEquipGoki.getItemCount()) {
                        comboBoxEquipGoki.setSelectedIndex(0);
                    } else {
                        comboBoxEquipGoki.setSelectedIndex(-1);
                    }
                    comboBoxActionFlag = true;
                }
            });
        }
        return comboBoxFloor;
    }

    /**
     * <p>[概 要] 設備・号器コンボボックスの活性化制御を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param enabled 活性化フラグ
     */
    private void setEnabledComboBoxEquipGoki(boolean enabled) {

        if (enabled && getRadioButtonGroupSotignEquipGoki().isSelected()) {
            RegIntMeasDispComboBoxItem selectionFloor = (RegIntMeasDispComboBoxItem) getComboBoxFloor()
                .getSelectedItem();
            RegIntMeasDispComboBoxItem selectionSisnkai = (RegIntMeasDispComboBoxItem) getComboBoxSisnkai()
                .getSelectedItem();
            RegIntMeasDispComboBoxItem selectionSotign = (RegIntMeasDispComboBoxItem) getComboBoxSotign()
                .getSelectedItem();
            if ((selectionFloor == null || selectionFloor.getIntCode() == NullValueConstants.INT_NULL)
                && (selectionSisnkai == null || selectionSisnkai.getIntCode() == NullValueConstants.INT_NULL)
                && (selectionSotign == null || selectionSotign.getIntCode() == NullValueConstants.INT_NULL)) {
                comboBoxEquipGoki.setEnabled(false);
                labelEquipGoki.setEnabled(false);
            } else {
                comboBoxEquipGoki.setEnabled(true);
                labelEquipGoki.setEnabled(true);
            }
        } else {
            comboBoxEquipGoki.setEnabled(false);
            labelEquipGoki.setEnabled(false);
        }

    }

    /**
     * <p>[概 要] 設備・号器コンボボックスフィルタ実行を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void filterComboBoxEquipGoki() {

        RegIntMeasDispComboBoxItem selectionFloor = (RegIntMeasDispComboBoxItem) getComboBoxFloor()
            .getSelectedItem();
        RegIntMeasDispComboBoxItem selectionSisnkai = (RegIntMeasDispComboBoxItem) getComboBoxSisnkai()
            .getSelectedItem();
        RegIntMeasDispComboBoxItem selectionSotign = (RegIntMeasDispComboBoxItem) getComboBoxSotign()
            .getSelectedItem();
        if ((selectionFloor == null || selectionFloor.getIntCode() == NullValueConstants.INT_NULL)
            && (selectionSisnkai == null || selectionSisnkai.getIntCode() == NullValueConstants.INT_NULL)
            && (selectionSotign == null || selectionSotign.getIntCode() == NullValueConstants.INT_NULL)) {
            MHH.debug("設備・号器コンボボックスフィルタ解除");
            comboBoxEquipGoki.filterItem(null);
        } else {
            MHH.debug("設備・号器コンボボックスフィルタ実行");
            EquipGokiComboBoxItem selection = (EquipGokiComboBoxItem) getComboBoxEquipGoki()
                .getSelectedItem();
            comboBoxEquipGoki.filterItem(createFilterObject());
            if (selection != null && selection.getDispEquipInfo() != null) {
                DispEquipInfoBO dispEquipInfo = selection.getDispEquipInfo();
                int length = comboBoxEquipGoki.getItemCount();
                for (int i = 0; i < length; i++) {

                    EquipGokiComboBoxItem itme = (EquipGokiComboBoxItem) comboBoxEquipGoki
                        .getItemAt(i);
                    if (itme != null && itme.getDispEquipInfo() != null) {
                        String divIdTmp = itme.getDispEquipInfo().getDivId();
                        if (divIdTmp != null
                            && dispEquipInfo.getDivId().equals(divIdTmp)) {
                            comboBoxEquipGoki.setSelectedIndex(i);
                        }
                    }
                }
            }
        }

    }

    /**
     * <p>[概 要] 収容装置・号器コンボボックスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 収容装置・号器コンボボックス
     */
    private BaseComboBox getComboBoxReceptEquipGoki() {

        if (comboBoxReceptEquipGoki == null) {
            comboBoxReceptEquipGoki = new BaseComboBox();
            comboBoxReceptEquipGoki.setLocation(206, 10);
            comboBoxReceptEquipGoki.setSize(540, 25);
            comboBoxReceptEquipGoki.addActionListener(new ActionListener() {

                public void actionPerformed(ActionEvent e) {


                    if (comboBoxActionFlag) {
                        setEnabledButtonFilterAct(true);
                    }
                }
            });
            comboBoxReceptEquipGoki.addItemListener(new ItemListener() {

                public void itemStateChanged(ItemEvent e) {


                    if (e.getStateChange() == ItemEvent.SELECTED) {
                        if (prevReceptEquipGokiSelectedItem != e.getItem()) {
                            EquipComboBoxItem item = (EquipComboBoxItem) e
                                .getItem();

                            if (item.getEquipGokiListInfoBO() != null
                                && item.getEquipGokiListInfoBO()
                                    .getReceptKind() == ReceptEquipGokiListInfoBO.RECEPT_KIND_OTHER_BILL) {
                                comboBoxReceptEquipGoki
                                    .setSelectedItem(prevReceptEquipGokiSelectedItem);
                            } else {
                                prevReceptEquipGokiSelectedItem = e.getItem();
                            }
                        }
                        setEnabledButtonReceptSttnDisp(true);
                    }
                }
            });
        }
        return comboBoxReceptEquipGoki;
    }

    /**
     * 収容装置・号器コンボボックスの前回の選択アイテムです。
     */
    private Object prevReceptEquipGokiSelectedItem;

    /**
     * <p>[概 要] 収容状況表示ボタンの活性化制御を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param enabled 活性化フラグ
     */
    private void setEnabledButtonReceptSttnDisp(boolean enabled) {

        if (enabled && radioButtonReceptEquip.isSelected()) {
            if (getRadioButtonBSeries().isSelected()) {
                getButtonReceptSttnDisp().setEnabled(false);
            } else if (ClientCommonInfo.getInstance().isCustomerUser()) {
                getButtonReceptSttnDisp().setEnabled(false);
            } else {
                EquipComboBoxItem item = (EquipComboBoxItem) comboBoxReceptEquipGoki
                    .getSelectedItem();
                if (item != null && item.getEquipGokiListInfoBO() != null) {
                    ReceptEquipGokiListInfoBO receptEquipGokiListInfo = item
                        .getEquipGokiListInfoBO();
                    if (receptEquipGokiListInfo.getReceptKind() == ReceptEquipGokiListInfoBO.RECEPT_KIND_ALL
                        || receptEquipGokiListInfo.getReceptKind() == ReceptEquipGokiListInfoBO.RECEPT_KIND_SNMP) {
                        getButtonReceptSttnDisp().setEnabled(false);
                    } else {
                        getButtonReceptSttnDisp().setEnabled(true);
                    }
                } else {
                    getButtonReceptSttnDisp().setEnabled(false);
                }
            }
        } else {
            getButtonReceptSttnDisp().setEnabled(false);
        }
    }

    /**
     * コンボボックスのアクションを実行するかどうかのフラグです。
     */
    private boolean comboBoxActionFlag = true;

    /**
     * <p>[概 要] 資産管理会社コンボボックスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 資産管理会社コンボボックス
     */
    private BaseComboBox getComboBoxSisnkai() {

        if (comboBoxSisnkai == null) {
            comboBoxSisnkai = new BaseComboBox();
            comboBoxSisnkai.setLocation(586, 15);
            comboBoxSisnkai.setSize(271, 25);
            comboBoxSisnkai.addActionListener(new ActionListener() {

                public void actionPerformed(ActionEvent e) {

                    if (!comboBoxActionFlag) {
                        return;
                    }
                    setEnabledButtonFilterAct(true);
                    comboBoxActionFlag = false;
                    setEnabledComboBoxEquipGoki(true);
                    filterComboBoxEquipGoki();
                    if (0 < comboBoxEquipGoki.getItemCount()) {
                        comboBoxEquipGoki.setSelectedIndex(0);
                    } else {
                        comboBoxEquipGoki.setSelectedIndex(-1);
                    }
                    comboBoxActionFlag = true;
                }
            });
        }
        return comboBoxSisnkai;
    }

    /**
     * <p>[概 要] 設備群コンボボックスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 設備群コンボボックス
     */
    private BaseComboBox getComboBoxSotign() {

        if (comboBoxSotign == null) {
            comboBoxSotign = new BaseComboBox();
            comboBoxSotign.setLocation(58, 10);
            comboBoxSotign.setSize(175, 25);
            comboBoxSotign.addActionListener(new ActionListener() {

                public void actionPerformed(ActionEvent e) {

                    if (!comboBoxActionFlag) {
                        return;
                    }
                    if (e != null) {
                        setEnabledButtonFilterAct(true);
                    }
                    comboBoxActionFlag = false;
                    setEnabledComboBoxEquipGoki(true);
                    filterComboBoxEquipGoki();
                    if (0 < comboBoxEquipGoki.getItemCount()) {
                        comboBoxEquipGoki.setSelectedIndex(0);
                    } else {
                        comboBoxEquipGoki.setSelectedIndex(-1);
                    }
                    comboBoxActionFlag = true;
                }
            });
        }
        return comboBoxSotign;
    }

    /**
     * <p>[概 要] 供給先コンボボックスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 供給先コンボボックス
     */
    private BaseComboBox getComboBoxSupply() {

        if (comboBoxSupply == null) {
            comboBoxSupply = new BaseComboBox();
            comboBoxSupply.setLocation(346, 15);
            comboBoxSupply.setSize(151, 25);
            comboBoxSupply.addActionListener(new ActionListener() {

                public void actionPerformed(ActionEvent e) {

                    if (comboBoxActionFlag) {
                        setEnabledButtonFilterAct(true);
                    }
                }
            });
        }
        return comboBoxSupply;
    }

    /**
     * <p>[概 要] システム番号コンボボックスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return システム番号コンボボックス
     */
    private BaseComboBox getComboBoxSystemNum() {

        if (comboBoxSystemNum == null) {
            comboBoxSystemNum = new BaseComboBox();
            comboBoxSystemNum.setLocation(238, 15);
            comboBoxSystemNum.setSize(55, 25);
            comboBoxSystemNum.setSort(true);
            comboBoxSystemNum.addActionListener(new ActionListener() {

                public void actionPerformed(ActionEvent e) {

                    if (comboBoxActionFlag) {
                        setEnabledButtonFilterAct(true);
                    }
                }
            });
        }
        return comboBoxSystemNum;
    }

    /**
     * <p>[概 要] コンテントペインを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return コンテントペイン
     */
    private JPanel getJContentPane() {

        if (jContentPane == null) {
            jContentPane = new BasePanel();
            jContentPane.setLayout(null);
            jContentPane.setOpaque(true);
            jContentPane.add(getButtonRearrangement(), null);

            jContentPane.add(getButtonPrintOut(), null);

            jContentPane.add(getButtonFileOutput(), null);

            jContentPane.add(getButtonMomentaryCache(), null);

            jContentPane.add(getButtonEquipmentStateComparison(), null);

            jContentPane.add(getRadioButtonBuildingSearch(), null);

            jContentPane.add(getButtonBilSrch(), null);

            jContentPane.add(getButtonInputHistory(), null);

            jContentPane.add(getRadioButtonBarcdNumSrch(), null);

            jContentPane.add(getTextFieldSpecifyWork(), null);
            jContentPane.add(getTextFieldPowerfailMask(), null);
            jContentPane.add(getButtonBarcdNumSrch(), null);

            jContentPane.add(getPanelBill(), null);

            jContentPane.add(getTabbedPane(), null);

            jContentPane.add(getTextFieldCommTrbl(), null);
            jContentPane.add(getTextFieldPowerfail(), null);
            jContentPane.add(getTextFieldEng(), null);
            jContentPane.add(getTextFieldBSeries(), null);
            jContentPane.add(getButtonExecute(), null);
            jContentPane.add(getTextFieldEntering(), null);
            jContentPane.add(getTextFieldBarcdNum(), null);

            jContentPane.add(getLabelFilterDisp(), null);
            jContentPane.add(getLabelComInfo(), null);
            jContentPane.add(getLabelBillStat(), null);
            jContentPane.add(getLabelStat(), null);
            jContentPane.add(getButtonClose(), null);

            //v2_2-14 追加行
            jContentPane.add(getPanelMainTroubleNotes(), null);

            ContentPaneComponentAdapter cpca = new ContentPaneComponentAdapter();
            cpca.setViewHeight(620);
            cpca.setHeaderHeight(155);
            cpca.setMinimumResizeHeight(106);
            cpca.setFooterHeight(45);

            cpca.addResizeComponent(getTabbedPane());
            cpca.addRelocationComponent(getLabelStat());
            cpca.addRelocationComponent(getButtonClose());

            jContentPane.addComponentListener(cpca);

        }
        return jContentPane;
    }

    /**
     * <p>[概 要] ビルラベル（データタイトル）を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビルラベル（データタイトル）
     */
    private BaseLabel getLabelBill() {

        if (labelBill == null) {
            labelBill = new BaseLabel();
            labelBill.setLocation(500, 15);
            labelBill.setSize(40, 25);
            labelBill.setText("ビル：");
        }
        return labelBill;
    }

    /**
     * <p>[概 要] ビル状態ラベル（データタイトル）を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビル状態ラベル（データタイトル）
     */
    private BaseLabel getLabelBillStat() {

        if (labelBillStat == null) {
            labelBillStat = new BaseLabel();
            labelBillStat.setLocation(325, 125);
            labelBillStat.setSize(65, 25);
            labelBillStat.setText("ビル状態：");
        }
        return labelBillStat;
    }

    /**
     * <p>[概 要] 共有警報ラベル（データタイトル）を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 共有警報ラベル（データタイトル）
     */
    private BaseLabel getLabelComInfo() {

        if (labelComInfo == null) {
            labelComInfo = new BaseLabel();
            labelComInfo.setLocation(10, 125);
            labelComInfo.setSize(65, 25);
            labelComInfo.setText("共有警報：");
        }
        return labelComInfo;
    }

    /**
     * <p>[概 要] 県域ラベル（データタイトル）を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 県域ラベル（データタイトル）
     */
    private BaseLabel getLabelEigyo() {

        if (labelEigyo == null) {
            labelEigyo = new BaseLabel();
            labelEigyo.setLocation(135, 15);
            labelEigyo.setSize(40, 25);

            labelEigyo.setText("県域：");
        }
        return labelEigyo;
    }

    /**
     * <p>[概 要] ＥＮＧ設置ラベル（データタイトル）を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ＥＮＧ設置ラベル（データタイトル）
     */
    private BaseLabel getLabelEngInst() {

        if (labelEngInst == null) {
            labelEngInst = new BaseLabel();
            labelEngInst.setLocation(720, 15);
            labelEngInst.setSize(80, 25);
            labelEngInst.setText("ＥＮＧ設置：");
        }
        return labelEngInst;
    }

    /**
     * <p>[概 要] 設備・号器ラベル（データタイトル）を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 設備・号器ラベル（データタイトル）
     */
    private BaseLabel getLabelEquipGoki() {

        if (labelEquipGoki == null) {
            labelEquipGoki = new BaseLabel();
            labelEquipGoki.setLocation(238, 10);
            labelEquipGoki.setSize(77, 25);
            labelEquipGoki.setHorizontalAlignment(SwingConstants.RIGHT);
            labelEquipGoki.setText("設備・号器：");
        }
        return labelEquipGoki;
    }

    /**
     * <p>[概 要] フィルタ表示中ラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return フィルタ表示中ラベル
     */
    //CWK2-0023SP 修正開始
    //private BaseLabel getLabelFilterDisp() {
    BaseLabel getLabelFilterDisp() {
    //CWK2-0023SP 修正終了
        if (labelFilterDisp == null) {
            labelFilterDisp = new BaseLabel();
            labelFilterDisp.setLocation(780, 10);
            labelFilterDisp.setSize(100, 25);
            labelFilterDisp.setOpaque(true);
            labelFilterDisp.setFont(FontFactory.getDefaultBoldFont());
            labelFilterDisp.setHorizontalAlignment(SwingConstants.CENTER);
            labelFilterDisp.setBorder(new BevelBorder(BevelBorder.LOWERED));
            labelFilterDisp
                .setBackground(BaseColorConstants.BACK_WIDGETS_FIELD);
            labelFilterDisp.setText("フィルタ表示中");
        }
        return labelFilterDisp;
    }

    /**
     * <p>[概 要] フロアラベル（データタイトル）を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return フロアラベル（データタイトル）
     */
    private BaseLabel getLabelFloor() {

        if (labelFloor == null) {
            labelFloor = new BaseLabel();
            labelFloor.setLocation(10, 15);
            labelFloor.setSize(48, 25);
            labelFloor.setHorizontalAlignment(SwingConstants.RIGHT);
            labelFloor.setText("フロア：");
        }
        return labelFloor;
    }

    /**
     * <p>[概 要] 収容装置・号器ラベル（データタイトル）を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 収容装置・号器ラベル（データタイトル）
     */
    private BaseLabel getLabelReceptEquipGoki() {

        if (labelReceptEquipGoki == null) {
            labelReceptEquipGoki = new BaseLabel();
            labelReceptEquipGoki.setLocation(105, 10);
            labelReceptEquipGoki.setSize(101, 25);
            labelReceptEquipGoki.setHorizontalAlignment(SwingConstants.RIGHT);
            labelReceptEquipGoki.setText("収容装置・号器：");
        }
        return labelReceptEquipGoki;
    }

    /**
     * <p>[概 要] サービスセンタラベル（データタイトル）を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return サービスセンタラベル（データタイトル）
     */
    private BaseLabel getLabelSc() {

        if (labelSc == null) {
            labelSc = new BaseLabel();
            labelSc.setLocation(250, 15);
            labelSc.setSize(100, 25);
            labelSc.setText("サービスセンタ：");
        }
        return labelSc;
    }

    /**
     * <p>[概 要] 資産管理会社ラベル（データタイトル）を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 資産管理会社ラベル（データタイトル）
     */
    private BaseLabel getLabelSisnkai() {

        if (labelSisnkai == null) {
            labelSisnkai = new BaseLabel();
            labelSisnkai.setLocation(497, 15);
            labelSisnkai.setSize(89, 25);
            labelSisnkai.setHorizontalAlignment(SwingConstants.RIGHT);
            labelSisnkai.setText("資産管理会社：");
        }
        return labelSisnkai;
    }

    /**
     * <p>[概 要] エリアラベル（データタイトル）を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return エリアラベル（データタイトル）
     */
    private BaseLabel getLabelSiten() {

        if (labelSiten == null) {
            labelSiten = new BaseLabel();
            labelSiten.setLocation(10, 15);
            labelSiten.setSize(50, 25);

            labelSiten.setText("エリア：");
        }
        return labelSiten;
    }

    /**
     * <p>[概 要] 設備群ラベル（データタイトル）を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 設備群ラベル（データタイトル）
     */
    private BaseLabel getLabelSotign() {

        if (labelSotign == null) {
            labelSotign = new BaseLabel();
            labelSotign.setLocation(10, 10);
            labelSotign.setSize(48, 25);
            labelSotign.setHorizontalAlignment(SwingConstants.RIGHT);
            labelSotign.setText("設備群：");
        }
        return labelSotign;
    }

    /**
     * <p>[概 要] ステータスラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ステータスラベル
     */
    private BaseLabel getLabelStat() {

        if (labelStat == null) {
            labelStat = new BaseLabel();
            //labelStat.setLocation(10, 585);
            labelStat.setLocation(10, 577);
            labelStat.setSize(725, 25);
            labelStat.setText("");
            labelStat.setBorder(BorderFactory
                .createBevelBorder(BevelBorder.LOWERED));
        }
        return labelStat;
    }

    /**
     * <p>[概 要] 供給先ラベル（データタイトル）を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 供給先ラベル（データタイトル）
     */
    private BaseLabel getLabelSupply() {

        if (labelSupply == null) {
            labelSupply = new BaseLabel();
            labelSupply.setLocation(293, 15);
            labelSupply.setSize(53, 25);
            labelSupply.setHorizontalAlignment(SwingConstants.RIGHT);
            labelSupply.setText("供給先：");
        }
        return labelSupply;
    }

    /**
     * <p>[概 要] システム番号ラベル（データタイトル）を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return システム番号ラベル（データタイトル）
     */
    private BaseLabel getLabelSystemNum() {

        if (labelSystemNum == null) {
            labelSystemNum = new BaseLabel();
            labelSystemNum.setLocation(149, 15);
            labelSystemNum.setSize(89, 25);
            labelSystemNum.setHorizontalAlignment(SwingConstants.RIGHT);
            labelSystemNum.setText("システム番号：");
        }
        return labelSystemNum;
    }

    /**
     * <p>[概 要] 警報種別指定パネルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報種別指定パネル
     */
    private BasePanel getPanelAlarmKind() {

        if (panelAlarmKind == null) {
            panelAlarmKind = new BasePanel();
            panelAlarmKind.setSize(520, 70);
            panelAlarmKind.setLocation(10, 245);
            panelAlarmKind.setLayout(null);
            panelAlarmKind.setOpaque(true);
            panelAlarmKind.setBorder(new BaseTitledBorder(null));
            panelAlarmKind.add(getPanelAlarmKindDetail(), null);
            panelAlarmKind.add(getCheckBoxAlarmKind(), null);
        }
        return panelAlarmKind;
    }

    /**
     * <p>[概 要] 警報種別詳細指定パネルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報種別詳細指定パネル
     */
    private BasePanel getPanelAlarmKindDetail() {

        if (panelAlarmKindDetail == null) {
            panelAlarmKindDetail = new BasePanel();
            panelAlarmKindDetail.setLayout(null);
            panelAlarmKindDetail.setOpaque(true);
            panelAlarmKindDetail.setBorder(new BaseTitledBorder(null));
            panelAlarmKindDetail.setLocation(105, 5);
            panelAlarmKindDetail.setSize(410, 60);
            panelAlarmKindDetail.add(getCheckBoxSmj(), null);
            panelAlarmKindDetail.add(getCheckBoxMj(), null);
            panelAlarmKindDetail.add(getCheckBoxCommTrbl(), null);
            panelAlarmKindDetail.add(getCheckBoxPowerfail(), null);
            panelAlarmKindDetail.add(getCheckBoxMn(), null);
            panelAlarmKindDetail.add(getCheckBoxDi(), null);
            panelAlarmKindDetail.add(getCheckBoxSt(), null);
            panelAlarmKindDetail.add(getCheckBoxUs(), null);
        }
        return panelAlarmKindDetail;
    }

    /**
     * <p>[概 要] 蓄電池・エンジン指定パネルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 蓄電池・エンジン指定パネル
     */
    private BasePanel getPanelBatEng() {

        if (panelBatEng == null) {
            panelBatEng = new BasePanel();
            panelBatEng.setLocation(30, 95);
            panelBatEng.setSize(298, 45);
            panelBatEng.setLayout(null);
            panelBatEng.setOpaque(true);
            panelBatEng.setBorder(new BaseTitledBorder(null));
            panelBatEng.add(getCheckBoxBatSupplyEquip(), null);
            panelBatEng.add(getCheckBoxEngEquip(), null);
        }
        return panelBatEng;
    }

    /**
     * <p>[概 要] ビルパネルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビルパネル
     */
    private BasePanel getPanelBill() {

        if (panelBill == null) {
            panelBill = new BasePanel();
            panelBill.setLocation(10, 70);
            panelBill.setSize(910, 50);
            panelBill.setLayout(null);
            BaseTitledBorder titleBorder = new BaseTitledBorder("ビル");
            panelBill.setBorder(titleBorder);

            panelBill.add(getTextFieldEngInst(), null);
            panelBill.add(getTextFieldSiten(), null);
            panelBill.add(getTextFieldEigyo(), null);
            panelBill.add(getTextFieldSc(), null);
            panelBill.add(getTextFieldBill(), null);
            panelBill.add(getLabelSiten(), null);
            panelBill.add(getLabelEigyo(), null);
            panelBill.add(getLabelSc(), null);
            panelBill.add(getLabelBill(), null);
            panelBill.add(getLabelEngInst(), null);
        }
        return panelBill;
    }

    /**
     * <p>[概 要] 表示情報フィルタパネルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 表示情報フィルタパネル
     */
    private BasePanel getPanelDispInfoFilter() {

        if (panelDispInfoFilter == null) {
            panelDispInfoFilter = new BasePanel();
            panelDispInfoFilter.setLocation(5, 335);
            panelDispInfoFilter.setSize(310, 50);
            panelDispInfoFilter.setLayout(null);
            panelDispInfoFilter.setOpaque(true);
            panelDispInfoFilter.setBorder(new BaseTitledBorder("表示情報フィルタ"));
            panelDispInfoFilter.add(getCheckBoxAlarm(), null);
            panelDispInfoFilter.add(getCheckBoxMeasValue(), null);
            panelDispInfoFilter.add(getCheckBoxStrgbatNm(), null);
        }
        return panelDispInfoFilter;
    }

    /**
     * <p>[概 要] 設備フィルタパネルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 設備フィルタパネル
     */
    private BasePanel getPanelEquipmentFilter() {

        if (panelEquipmentFilter == null) {
            panelEquipmentFilter = new BasePanel();
            panelEquipmentFilter.setLayout(null);
            panelEquipmentFilter.setOpaque(true);
            panelEquipmentFilter.setLocation(5, 10);
            panelEquipmentFilter.setSize(905, 320);
            panelEquipmentFilter.setBorder(new BaseTitledBorder("設備フィルタ"));

            panelEquipmentFilter.add(getLabelFloor(), null);
            panelEquipmentFilter.add(getLabelSystemNum(), null);
            panelEquipmentFilter.add(getLabelSupply(), null);
            panelEquipmentFilter.add(getLabelSisnkai(), null);
            panelEquipmentFilter.add(getPanelGroupEquipGoki(), null);
            panelEquipmentFilter.add(getPanelBatEng(), null);
            panelEquipmentFilter.add(getPanelReceptEquip(), null);
            panelEquipmentFilter.add(getPanelEquipStat(), null);
            panelEquipmentFilter.add(getPanelAlarmKind(), null);
            panelEquipmentFilter
                .add(getRadioButtonGroupSotignEquipGoki(), null);
            panelEquipmentFilter.add(getRadioButtonBatEng(), null);
            panelEquipmentFilter.add(getRadioButtonReceptEquip(), null);
            panelEquipmentFilter.add(getComboBoxFloor(), null);
            panelEquipmentFilter.add(getComboBoxSystemNum(), null);
            panelEquipmentFilter.add(getComboBoxSupply(), null);
            panelEquipmentFilter.add(getComboBoxSisnkai(), null);
        }
        return panelEquipmentFilter;
    }

    /**
     * <p>[概 要] 設備状態指定パネルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 設備状態指定パネル
     */
    private BasePanel getPanelEquipStat() {

        if (panelEquipStat == null) {
            panelEquipStat = new BasePanel();
            panelEquipStat.setSize(420, 45);
            panelEquipStat.setLocation(10, 195);
            panelEquipStat.setLayout(null);
            panelEquipStat.setOpaque(true);
            panelEquipStat.add(getPanelEquipStatDetail(), null);
            panelEquipStat.setBorder(new BaseTitledBorder(null));
            panelEquipStat.add(getCheckBoxEquipStat(), null);
        }
        return panelEquipStat;
    }

    /**
     * <p>[概 要] 設備状態詳細指定パネルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 設備状態詳細指定パネル
     */
    private BasePanel getPanelEquipStatDetail() {

        if (panelEquipStatDetail == null) {
            panelEquipStatDetail = new BasePanel();
            panelEquipStatDetail.setLocation(105, 5);
            panelEquipStatDetail.setSize(310, 35);
            panelEquipStatDetail.setLayout(null);
            panelEquipStatDetail.setOpaque(true);
            panelEquipStatDetail.setBorder(new BaseTitledBorder(null));
            panelEquipStatDetail.add(getCheckBoxTest(), null);
            panelEquipStatDetail.add(getCheckBoxNew(), null);
            panelEquipStatDetail.add(getCheckBoxAlarmMask(), null);
        }
        return panelEquipStatDetail;
    }

    /**
     * <p>[概 要] 群・設備・号器指定パネルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 群・設備・号器指定パネル
     */
    private BasePanel getPanelGroupEquipGoki() {

        if (panelGroupEquipGoki == null) {
            panelGroupEquipGoki = new BasePanel();
            panelGroupEquipGoki.setLocation(30, 45);
            panelGroupEquipGoki.setSize(755, 45);
            panelGroupEquipGoki.setLayout(null);
            panelGroupEquipGoki.setOpaque(true);
            panelGroupEquipGoki.setBorder(new BaseTitledBorder(null));
            panelGroupEquipGoki.add(getLabelEquipGoki(), null);
            panelGroupEquipGoki.add(getLabelSotign(), null);
            panelGroupEquipGoki.add(getComboBoxSotign(), null);
            panelGroupEquipGoki.add(getComboBoxEquipGoki(), null);
        }
        return panelGroupEquipGoki;
    }

    /**
     * <p>[概 要] 収容装置指定パネルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 収容装置指定パネル
     */
    private BasePanel getPanelReceptEquip() {

        if (panelReceptEquip == null) {
            panelReceptEquip = new BasePanel();
            panelReceptEquip.setLocation(30, 145);
            panelReceptEquip.setSize(865, 45);
            panelReceptEquip.setLayout(null);
            panelReceptEquip.setOpaque(true);
            panelReceptEquip.setBorder(new BaseTitledBorder(null));
            panelReceptEquip.add(getRadioButtonMSeries(), null);
            panelReceptEquip.add(getRadioButtonBSeries(), null);
            panelReceptEquip.add(getLabelReceptEquipGoki(), null);
            panelReceptEquip.add(getComboBoxReceptEquipGoki(), null);
            panelReceptEquip.add(getButtonReceptSttnDisp(), null);
        }
        return panelReceptEquip;
    }

    /**
     * <p>[概 要] バーコード番号検索ラジオボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return バーコード番号検索ラジオボタン
     */
    private BaseRadioButton getRadioButtonBarcdNumSrch() {

        if (radioButtonBarcdNumSrch == null) {
            radioButtonBarcdNumSrch = new BaseRadioButton();
            radioButtonBarcdNumSrch.setOpaque(false);
            radioButtonBarcdNumSrch.setText("バーコード番号検索");
            radioButtonBarcdNumSrch.setLocation(340, 45);
            radioButtonBarcdNumSrch.setSize(140, 25);
            radioButtonBarcdNumSrch.setBackground(null);
            radioButtonBarcdNumSrch.addActionListener(new ActionListener() {

                public void actionPerformed(ActionEvent e) {
                    //boolean selected = radioButtonBarcdNumSrch.isSelected();

                    radioButtonBarcdNumSrch.setSelected(true);
                    radioButtonBuildingSearch.setSelected(false);
                    boolean selected = radioButtonBarcdNumSrch.isSelected();

                    buttonBilSrch.setEnabled(!selected);
                    textFieldBarcdNum.setEnabled(selected);
                    buttonBarcdNumSrch.setEnabled(selected);
                    if (userInputMemory != null
                        && selected
                        && userInputMemory.getOptionDiv() == IOptionDiv.OPTION_BARCODE
                        && timerTask == null) {

                        setEnabledButtonExecute(true);
                    } else {
                        setEnabledButtonExecute(false);
                    }
                    boolean hasFile = InputHistoryFileManager
                        .checkExistFile(InputHistoryFileManager.REGINTMEASDISP_FILE);
                    if (!selected && hasFile) {
                        getButtonInputHistory().setEnabled(true);
                    } else {
                        getButtonInputHistory().setEnabled(false);
                    }
                }
            });
        }
        return radioButtonBarcdNumSrch;
    }

    /**
     * <p>[概 要] 蓄電池・エンジン指定ラジオボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 蓄電池・エンジン指定ラジオボタン
     */
    private BaseRadioButton getRadioButtonBatEng() {

        if (radioButtonBatEng == null) {
            radioButtonBatEng = new BaseRadioButton();
            radioButtonBatEng.setOpaque(false);
            radioButtonBatEng.setLocation(5, 105);
            radioButtonBatEng.setSize(25, 25);
            radioButtonBatEng.addActionListener(new ActionListener() {

                public void actionPerformed(ActionEvent e) {

                    if (e != null) {
                        setEnabledButtonFilterAct(true);
                    }
                }
            });
            radioButtonBatEng.addItemListener(new ItemListener() {

                public void itemStateChanged(ItemEvent e) {

                    boolean selected = e.getStateChange() == ItemEvent.SELECTED;

                    checkBoxBatSupplyEquip.setEnabled(selected);
                    checkBoxEngEquip.setEnabled(selected);

                }
            });
        }
        return radioButtonBatEng;
    }

    /**
     * <p>[概 要] Ｂ系ラジオボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return Ｂ系ラジオボタン
     */
    private BaseRadioButton getRadioButtonBSeries() {

        if (radioButtonBSeries == null) {
            radioButtonBSeries = new BaseRadioButton();
            radioButtonBSeries.setOpaque(false);
            radioButtonBSeries.setLocation(55, 10);
            radioButtonBSeries.setSize(50, 25);
            radioButtonBSeries.setText("Ｂ系");
            radioButtonBSeries.addActionListener(new ActionListener() {

                public void actionPerformed(ActionEvent e) {
                    if (e != null) {
                        setEnabledButtonFilterAct(true);
                    }
                    getButtonReceptSttnDisp().setEnabled(false);
                    if (getRadioButtonMSeries().isSelected()) {
                        updateComboBox(receptEquipGokiListInfoMSeriesBO);
                    } else {
                        updateComboBox(receptEquipGokiListInfoBSeriesBO);
                    }
                }
            });
        }
        return radioButtonBSeries;
    }

    /**
     * <p>[概 要] ビル検索ラジオボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビル検索ラジオボタン
     */
    private BaseRadioButton getRadioButtonBuildingSearch() {

        if (radioButtonBuildingSearch == null) {
            radioButtonBuildingSearch = new BaseRadioButton();
            radioButtonBuildingSearch.setOpaque(false);
            radioButtonBuildingSearch.setText("ビル検索");
            radioButtonBuildingSearch.setLocation(10, 45);
            radioButtonBuildingSearch.setSize(80, 25);
            radioButtonBuildingSearch.setBackground(null);
            radioButtonBuildingSearch.addActionListener(new ActionListener() {

                public void actionPerformed(ActionEvent e) {

                    //boolean selected = radioButtonBuildingSearch.isSelected();

                    radioButtonBuildingSearch.setSelected(true);
                    radioButtonBarcdNumSrch.setSelected(false);
                    boolean selected = radioButtonBuildingSearch.isSelected();

                    buttonBilSrch.setEnabled(selected);
                    textFieldBarcdNum.setEnabled(!selected);
                    buttonBarcdNumSrch.setEnabled(!selected);
                    if (selected
                        && userInputMemory != null
                        && userInputMemory.getOptionDiv() == IOptionDiv.OPTION_BILL
                        && timerTask == null) {
                        setEnabledButtonExecute(true);
                    } else {
                        setEnabledButtonExecute(false);
                    }
                    getButtonInputHistory().setEnabled(selected);
                    boolean hasFile = InputHistoryFileManager
                        .checkExistFile(InputHistoryFileManager.REGINTMEASDISP_FILE);
                    if (selected && hasFile) {
                        getButtonInputHistory().setEnabled(true);
                    } else {
                        getButtonInputHistory().setEnabled(false);
                    }
                }
            });
        }
        return radioButtonBuildingSearch;
    }

    /**
     * <p>[概 要] 群・設備・号器指定ラジオボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 群・設備・号器指定ラジオボタン
     */
    private BaseRadioButton getRadioButtonGroupSotignEquipGoki() {

        if (radioButtonGroupSotignEquipGoki == null) {
            radioButtonGroupSotignEquipGoki = new BaseRadioButton();
            radioButtonGroupSotignEquipGoki.setOpaque(false);
            radioButtonGroupSotignEquipGoki.setLocation(5, 55);
            radioButtonGroupSotignEquipGoki.setSize(25, 25);
            radioButtonGroupSotignEquipGoki
                .addActionListener(new ActionListener() {

                    public void actionPerformed(ActionEvent e) {
                        if (e != null) {
                            setEnabledButtonFilterAct(true);
                        }
                    }
                });
            radioButtonGroupSotignEquipGoki.addItemListener(new ItemListener() {

                public void itemStateChanged(ItemEvent e) {

                    boolean selected = e.getStateChange() == ItemEvent.SELECTED;

                    labelSotign.setEnabled(selected);
                    comboBoxSotign.setEnabled(selected);
                    setEnabledComboBoxEquipGoki(selected);
                }
            });

        }
        return radioButtonGroupSotignEquipGoki;
    }

    /**
     * <p>[概 要] Ｍ系ラジオボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return Ｍ系ラジオボタン
     */
    private BaseRadioButton getRadioButtonMSeries() {

        if (radioButtonMSeries == null) {
            radioButtonMSeries = new BaseRadioButton();
            radioButtonMSeries.setOpaque(false);
            radioButtonMSeries.setLocation(5, 10);
            radioButtonMSeries.setSize(50, 25);
            radioButtonMSeries.setText("Ｍ系");
            radioButtonMSeries.addActionListener(new ActionListener() {

                public void actionPerformed(ActionEvent e) {

                    if (e != null) {
                        setEnabledButtonFilterAct(true);
                    }

                    if (getRadioButtonMSeries().isSelected()) {
                        updateComboBox(receptEquipGokiListInfoMSeriesBO);
                    } else {
                        updateComboBox(receptEquipGokiListInfoBSeriesBO);
                    }
                }
            });
        }
        return radioButtonMSeries;
    }

    /**
     * <p>[概 要] 収容装置指定ラジオボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 収容装置指定ラジオボタン
     */
    private BaseRadioButton getRadioButtonReceptEquip() {

        if (radioButtonReceptEquip == null) {
            radioButtonReceptEquip = new BaseRadioButton();
            radioButtonReceptEquip.setOpaque(false);
            radioButtonReceptEquip.setLocation(5, 155);
            radioButtonReceptEquip.setSize(25, 25);
            radioButtonReceptEquip.addActionListener(new ActionListener() {

                public void actionPerformed(ActionEvent e) {

                    if (e != null) {
                        setEnabledButtonFilterAct(true);
                    }
                }
            });
            radioButtonReceptEquip.addItemListener(new ItemListener() {

                public void itemStateChanged(ItemEvent e) {

                    boolean selected = (e.getStateChange() == ItemEvent.SELECTED);
                    radioButtonMSeries.setEnabled(selected);
                    radioButtonBSeries.setEnabled(selected);
                    labelReceptEquipGoki.setEnabled(selected);
                    comboBoxReceptEquipGoki.setEnabled(selected);

                    setEnabledButtonReceptSttnDisp(selected);
                }
            });
        }
        return radioButtonReceptEquip;
    }

    /**
     * <p>[概 要] フィルタ項目スクロールペインを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return フィルタ項目スクロールペイン
     */
    private JScrollPane getScrollPaneFilterItem() {

        if (scrollPaneFilterItem == null) {
            scrollPaneFilterItem = new JScrollPane();

            scrollPaneFilterItem
                .setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED);
            scrollPaneFilterItem.setOpaque(true);
            scrollPaneFilterItem.setBorder(null);

            scrollPaneFilterItem.setViewportView(getBasePanel());

        }
        return scrollPaneFilterItem;
    }

    /**
     * <p>[概 要] 定間隔計測テーブル 1 を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 定間隔計測テーブル
     */
    private BaseTable getTable1() {

        if (table1 == null) {
            table1 = createTable(this);
            table1.setVisible(true);
        }
        return table1;
    }

    /**
     * <p>[概 要] 定間隔計測テーブル 2 を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 定間隔計測テーブル
     */
    private BaseTable getTable2() {

        if (table2 == null) {
            table2 = createTable(this);
            table2.setVisible(false);
        }
        return table2;
    }

    /**
     * <p>[概 要] 表示中の定間隔計測テーブルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 定間隔計測テーブル
     */
    BaseTable getVisibleTable() {
        if (table1.isVisible()) {
            return table1;
        } else {
            return table2;
        }
    }

    /**
     * <p>[概 要] 非表示中の定間隔計測テーブルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 定間隔計測テーブル
     */
    BaseTable getHiddenTable() {
        if (table1.isVisible()) {
            return table2;
        } else {
            return table1;
        }
    }

    /**
     * <p>[概 要] 定間隔計測テーブルを作成しそれを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newRegIntMeasDispCL 定間隔計測表示画面
     * @return 定間隔計測テーブル
     */
    private static BaseTable createTable(RegIntMeasDispCL newRegIntMeasDispCL) {

        //IV-V1-2-1 修正開始
        //テーブルの作成
        //final BaseTable table = new BaseTable();
        BaseTableDataModel model = new BaseTableDataModel();
        final BaseTable table = new BaseTable(model,COLUMN_WIDTH);
        //IV-V1-2-1 修正終了
        // セルタイプを設定
        //IV-V1-2-1 削除行
        //table.getCellAreaHandler().setTableCellInfo(new BaseTableCellInfo());
        // テーブルの行の高さを設定
        //IV-V1-2-1 修正行
        //table.setPixelHeight(JCTableEnum.ALL, 21);
        table.setRowHeight(21);

        table.setBounds(0, 0, 886, 332);
        RegIntMeasDispMouseAdapter mouseAdapter = new RegIntMeasDispMouseAdapter(
            newRegIntMeasDispCL);
        //IV-V1-2-1 削除行
        //table.setColumnHeader(null, COLUMN_WIDTH);
        table.addMouseListener(mouseAdapter);
        //IV-V1-2-1 追加行
        model = (BaseTableDataModel) table.getBaseTableDataModel();
        //IV-V1-2-1 削除行
        //table.getDataSource().addTableDataListener(
        //    mouseAdapter.createTableDataListener());
        if (MHH.isDebug()) {
            //IV-V1-2-1 削除開始
            //table.addSelectListener(new JCSelectAdapter() {

            //    public void select(JCSelectEvent event) {

            //        IBaseTableRowGroup row = ((BaseTableDataModel) table
            //            .getDataSource()).getTableRowGroup(event.getStartRow());
            //        RegIntMeasDispTableRow tableRow = (RegIntMeasDispTableRow) row;
            //        MHH.debug(String.valueOf(tableRow.getReceptEquipInfoBO()));
            //    }
            //});
            //IV-V1-2-1 削除終了
        }

        //v2_2-14 追加開始
        int borderSide = SideLoweredEtchedBorder.LEFT
            | SideLoweredEtchedBorder.BOTTOM
            | SideLoweredEtchedBorder.RIGHT;
        table.setBorder(new SideLoweredEtchedBorder(borderSide));
        //v2_2-14 追加終了

        return table;
    }

    /**
     * <p>[概 要] テーブルパネルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return テーブルパネル
     */
    private BasePanel getTablePanel() {

        if (tablePanel == null) {

            tablePanel = new BasePanel();
            tablePanel.setLayout(null);
            //IV-V1-2-1 削除開始
            //tablePanel.add(getColumnHeaderTable());
            //tablePanel.add(getTable1());
            //tablePanel.add(getTable2());
            //IV-V1-2-1 削除終了
            //IV-V1-2-1 追加開始
            //テーブル用のスクロールペインを生成
            sPane = new JScrollPane(JScrollPane.VERTICAL_SCROLLBAR_ALWAYS,JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);
            sPane.setLocation(5,48);
            //sPane.setSize(903, 350);
            sPane.setSize(903, 332);
            sPane.setViewport(new JViewport());
            sPane.getViewport().setBackground(BaseColorConstants.BACK_WIDGETS);
            sPane.setBorder(new LineBorder(Color.BLACK,0));
            sPane.setVisible(true);
            
            //ヘッダーテーブル用のスクロールペインを生成
            JScrollPane sPaneHeader = new JScrollPane(JScrollPane.VERTICAL_SCROLLBAR_NEVER,JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);
            sPaneHeader.setLocation(5,6);
            //sPaneHeader.setSize(903,42);
            sPaneHeader.setSize(886,42);
            sPaneHeader.setViewportView(getColumnHeaderTable(this));
            sPaneHeader.getViewport().setBackground(BaseColorConstants.BACK_WIDGETS);
            sPaneHeader.setBorder(new LineBorder(Color.BLACK,0));
            sPaneHeader.setVisible(true);
            tablePanel.add(sPaneHeader,null);
            getTable1();
            getTable2();
            tablePanel.add(sPane,null);
            //IV-V1-2-1 追加終了

            tablePanel.setBackground(BaseColorConstants.BACK_WIDGETS);
            tablePanel.addComponentListener(new ComponentAdapter() {

                public void componentResized(ComponentEvent e) {

                    BasePanel panel = (BasePanel) e.getSource();
                    Dimension dimension = panel.getSize();
                    Insets insets = panel.getInsets();
                    int width = (int) dimension.getWidth() - insets.left
                        - insets.right;
                    int height = (int) dimension.getHeight() - insets.top
                        - insets.bottom;

                    width = width - 5 - 5;
                    getColumnHeaderTable().setSize(width, 42);
                    height = height - 42 - 5 - 5 - 5;
                    getTable1().setSize(width, height);
                    getTable2().setSize(width, height);
                    //CW42-1283PT 追加開始
                    getTable1().revalidate();
                    getTable2().revalidate();
                    //CW42-1283PT 追加終了
                }
            });
        }
        return tablePanel;
    }

    /**
     * <p>[概 要] バーコード番号テキストフィールドを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return バーコード番号テキストフィールド
     */
    private BaseTextField getTextFieldBarcdNum() {

        if (textFieldBarcdNum == null) {
            textFieldBarcdNum = new BaseTextField();
            textFieldBarcdNum.setLocation(480, 45);
            textFieldBarcdNum.setSize(100, 25);
            textFieldBarcdNum.setAlphaNumericLimitLen(10);
        }
        return textFieldBarcdNum;
    }

    /**
     * <p>[概 要] ビルテキストフィールド（編集不可）を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビルテキストフィールド（編集不可）
     */
    private BaseTextField getTextFieldBill() {

        if (textFieldBill == null) {
            textFieldBill = new BaseTextField();
            textFieldBill.setLocation(540, 15);
            textFieldBill.setSize(170, 25);
            textFieldBill.setLimitLen(26, false);
            textFieldBill.setText("");
            textFieldBill.setEditable(false);
            textFieldBill.setFocusable(false);
        }
        return textFieldBill;
    }

    /**
     * <p>[概 要] Ｂ系ラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return Ｂ系ラベル
     */
    private BaseLabel getTextFieldBSeries() {

        if (textFieldBSeries == null) {
            textFieldBSeries = new BaseLabel();
            textFieldBSeries.setLocation(255, 125);
            textFieldBSeries.setSize(60, 25);
            textFieldBSeries.setOpaque(true);
            textFieldBSeries.setFont(FontFactory.getDefaultBoldFont());
            textFieldBSeries.setHorizontalAlignment(SwingConstants.CENTER);
            textFieldBSeries.setBorder(new BevelBorder(BevelBorder.LOWERED));
            textFieldBSeries.setText("Ｂ系");
        }
        return textFieldBSeries;
    }

    /**
     * <p>[概 要] 通信異常ラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 通信異常ラベル
     */
    private BaseLabel getTextFieldCommTrbl() {

        if (textFieldCommTrbl == null) {
            textFieldCommTrbl = new BaseLabel();
            textFieldCommTrbl.setLocation(75, 125);
            textFieldCommTrbl.setSize(60, 25);
            textFieldCommTrbl.setOpaque(true);
            textFieldCommTrbl.setFont(FontFactory.getDefaultBoldFont());
            textFieldCommTrbl.setHorizontalAlignment(SwingConstants.CENTER);
            textFieldCommTrbl.setBorder(new BevelBorder(BevelBorder.LOWERED));
            textFieldCommTrbl.setText("通信異常");
        }
        return textFieldCommTrbl;
    }

    /**
     * <p>[概 要] 県域テキストフィールド（編集不可）を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 県域テキストフィールド（編集不可）
     */
    private BaseTextField getTextFieldEigyo() {

        if (textFieldEigyo == null) {
            textFieldEigyo = new BaseTextField();
            textFieldEigyo.setLocation(175, 15);
            textFieldEigyo.setSize(67, 25);
            textFieldEigyo.setLimitLen(10, false);
            textFieldEigyo.setText("");
            textFieldEigyo.setEditable(false);
            textFieldEigyo.setFocusable(false);
        }
        return textFieldEigyo;
    }

    /**
     * <p>[概 要] ＥＮＧラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ＥＮＧラベル
     */
    private BaseLabel getTextFieldEng() {

        if (textFieldEng == null) {
            textFieldEng = new BaseLabel();
            textFieldEng.setLocation(195, 125);
            textFieldEng.setSize(60, 25);
            textFieldEng.setOpaque(true);
            textFieldEng.setFont(FontFactory.getDefaultBoldFont());
            textFieldEng.setHorizontalAlignment(SwingConstants.CENTER);
            textFieldEng.setBorder(new BevelBorder(BevelBorder.LOWERED));
            textFieldEng.setText("ＥＮＧ");
        }
        return textFieldEng;
    }

    /**
     * <p>[概 要] ＥＮＧ設置テキストフィールド（編集不可）を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ＥＮＧ設置テキストフィールド（編集不可）
     */
    private BaseTextField getTextFieldEngInst() {

        if (textFieldEngInst == null) {
            textFieldEngInst = new BaseTextField();
            textFieldEngInst.setLocation(800, 15);
            textFieldEngInst.setSize(100, 25);
            textFieldEngInst.setLimitLen(100, false);
            textFieldEngInst.setEditable(false);
            textFieldEngInst.setFocusable(false);
        }
        return textFieldEngInst;
    }

    /**
     * <p>[概 要] 入局中ラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 入局中ラベル
     */
    private BaseLabel getTextFieldEntering() {

        if (textFieldEntering == null) {

            textFieldEntering = new BaseLabel();
            textFieldEntering.setLocation(390, 125);
            textFieldEntering.setSize(90, 25);
            textFieldEntering.setOpaque(true);
            textFieldEntering.setFont(FontFactory.getDefaultBoldFont());
            textFieldEntering.setHorizontalAlignment(SwingConstants.CENTER);
            textFieldEntering.setBorder(new BevelBorder(BevelBorder.LOWERED));
            textFieldEntering.setText("入局中");
        }
        return textFieldEntering;
    }

    /**
     * <p>[概 要] 停電ラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 停電ラベル
     */
    private BaseLabel getTextFieldPowerfail() {

        if (textFieldPowerfail == null) {
            textFieldPowerfail = new BaseLabel();
            textFieldPowerfail.setLocation(135, 125);
            textFieldPowerfail.setSize(60, 25);
            textFieldPowerfail.setOpaque(true);
            textFieldPowerfail.setFont(FontFactory.getDefaultBoldFont());
            textFieldPowerfail.setHorizontalAlignment(SwingConstants.CENTER);
            textFieldPowerfail.setBorder(new BevelBorder(BevelBorder.LOWERED));
            textFieldPowerfail.setText("停電");
            textFieldPowerfail.setFocusable(false);
        }
        return textFieldPowerfail;
    }

    /**
     * <p>[概 要] 停電マスク中ラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 停電マスク中ラベル
     */
    private BaseLabel getTextFieldPowerfailMask() {

        if (textFieldPowerfailMask == null) {
            textFieldPowerfailMask = new BaseLabel();

            textFieldPowerfailMask.setLocation(572, 125);
            textFieldPowerfailMask.setSize(90, 25);
            textFieldPowerfailMask.setOpaque(true);
            textFieldPowerfailMask.setFont(FontFactory.getDefaultBoldFont());
            textFieldPowerfailMask
                .setHorizontalAlignment(SwingConstants.CENTER);
            textFieldPowerfailMask.setBorder(new BevelBorder(
                BevelBorder.LOWERED));
            textFieldPowerfailMask.setText("停電マスク中");
        }
        return textFieldPowerfailMask;
    }

    /**
     * <p>[概 要] サービスセンタテキストフィールド（編集不可）を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return サービスセンタテキストフィールド（編集不可）
     */
    private BaseTextField getTextFieldSc() {

        if (textFieldSc == null) {
            textFieldSc = new BaseTextField();
            textFieldSc.setLocation(350, 15);
            textFieldSc.setSize(140, 25);
            textFieldSc.setLimitLen(40, false);
            textFieldSc.setText("");
            textFieldSc.setEditable(false);
            textFieldSc.setFocusable(false);
        }
        return textFieldSc;
    }

    /**
     * <p>[概 要] エリアテキストフィールド（編集不可）を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return エリアテキストフィールド（編集不可）
     */
    private BaseTextField getTextFieldSiten() {

        if (textFieldSiten == null) {
            textFieldSiten = new BaseTextField();
            textFieldSiten.setLocation(60, 15);
            textFieldSiten.setSize(67, 25);
            textFieldSiten.setLimitLen(20, false);
            textFieldSiten.setText("");
            textFieldSiten.setEditable(false);
            textFieldSiten.setFocusable(false);
        }
        return textFieldSiten;
    }

    /**
     * <p>[概 要] 特定作業ラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 特定作業ラベル
     */
    private BaseLabel getTextFieldSpecifyWork() {

        if (textFieldSpecifyWork == null) {
            textFieldSpecifyWork = new BaseLabel();
            textFieldSpecifyWork.setLocation(481, 125);
            textFieldSpecifyWork.setSize(90, 25);
            textFieldSpecifyWork.setOpaque(true);
            textFieldSpecifyWork.setFont(FontFactory.getDefaultBoldFont());
            textFieldSpecifyWork.setHorizontalAlignment(SwingConstants.CENTER);
            textFieldSpecifyWork
                .setBorder(new BevelBorder(BevelBorder.LOWERED));
            textFieldSpecifyWork.setText("特定作業");
        }
        return textFieldSpecifyWork;
    }

    /**
     * <p>[概 要] Ｍ系異常設備の凡例パネルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2007/01/24 v2_2-14 追加</p>
     * @return Ｍ系異常設備の凡例パネル
     */
    private BasePanel getPanelMainTroubleNotes() {

        if (panelMainTroubleNotes == null) {
            panelMainTroubleNotes = new BasePanel();
            panelMainTroubleNotes.setLayout(null);
            panelMainTroubleNotes.setBounds(680, 160, 287, 15);

            panelMainTroubleNotes.add(getLabelMainTroubleNotes1(), null);
            panelMainTroubleNotes.add(getLabelMainTroubleNotes2(), null);
            panelMainTroubleNotes.add(getLabelMainTroubleNotes3(), null);
        }

        return panelMainTroubleNotes;

    }

    /**
     * <p>[概 要] Ｍ系異常設備の凡例ラベル１を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2007/01/24 v2_2-14 追加</p>
     * @return Ｍ系異常設備の凡例ラベル１
     */
    private BaseLabel getLabelMainTroubleNotes1() {

        if (labelMainTroubleNotes1 == null) {
            labelMainTroubleNotes1 = new BaseLabel("背景色");
            labelMainTroubleNotes1.setBounds(0, 0, 37, 15);
        }

        return labelMainTroubleNotes1;

    }

    /**
     * <p>[概 要] Ｍ系異常設備の凡例ラベル２を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2007/01/24 v2_2-14 追加</p>
     * @return Ｍ系異常設備の凡例ラベル２
     */
    private BaseLabel getLabelMainTroubleNotes2() {

        if (labelMainTroubleNotes2 == null) {
            labelMainTroubleNotes2 = new BaseLabel();
            labelMainTroubleNotes2.setBackground(ScreenColorConstants.BACK_MAIN_TRBL_LINE);
            labelMainTroubleNotes2.setOpaque(true);
            labelMainTroubleNotes2.setBorder(new LineBorder(BaseColorConstants.FORE_WIDGETS, 1, true));
            labelMainTroubleNotes2.setBounds(38, 0, 50, 15);
        }

        return labelMainTroubleNotes2;

    }

    /**
     * <p>[概 要] Ｍ系異常設備の凡例ラベル３を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2007/01/24 v2_2-14 追加</p>
     * @return Ｍ系異常設備の凡例ラベル３
     */
    private BaseLabel getLabelMainTroubleNotes3() {

        if (labelMainTroubleNotes3 == null) {
            labelMainTroubleNotes3 = new BaseLabel("の設備は情報更新できません");
            labelMainTroubleNotes3.setBounds(90, 0, 200, 15);
        }

        return labelMainTroubleNotes3;

    }

    /**
     * <p>[概 要] 初期処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void initialize() {

        //CWK2-00303PT2 修正開始
        //super.setBounds(ClientUtil.getKeepRectangle(FUNCTION_ID, 950, 657));
        //IV-V1-2-1 修正行
        //super.setBounds(ClientUtil.getKeepRectangle(FUNCTION_ID, 962, 657));
        super.setBounds(ClientUtil.getKeepRectangle(FUNCTION_ID, 962 + GraphicsUtil.WINDOW_MARGIN_LEFT
             + GraphicsUtil.WINDOW_MARGIN_RIGHT, 657 + GraphicsUtil.WINDOW_MARGIN_TOP + GraphicsUtil.WINDOW_MARGIN_BOTTOM));
        //CWK2-00303PT2 修正終了
        super.setDefaultCloseOperation(DO_NOTHING_ON_CLOSE);
        super.setFunctionId(FUNCTION_ID);
        //CWK2-00303PT2 削除開始
        //this.setSize(962, 657);
        //CWK2-00303PT2 削除終了
        this.setContentPane(getJContentPane());
        this.setTitle(FUNCTION_NAME);

        // ボタングループの設定
        ButtonGroup bg = new ButtonGroup();
        //bg.add(radioButtonBuildingSearch);
        //bg.add(radioButtonBarcdNumSrch);

        bg = new ButtonGroup();
        bg.add(radioButtonGroupSotignEquipGoki);
        bg.add(radioButtonBatEng);
        bg.add(radioButtonReceptEquip);

        bg = new ButtonGroup();
        bg.add(radioButtonMSeries);
        bg.add(radioButtonBSeries);

        // フォーカスオーダを設定
        this.setFocusOrder();

        radioButtonBuildingSearch.setSelected(true);
        labelFilterDisp.setEnabled(false);

        this.getButtonBilSrch().setEnabled(true);
        this.getButtonBarcdNumSrch().setEnabled(false);
        this.getTextFieldBarcdNum().setEnabled(false);

        //CWK2-0126PT 修正開始
        //this.updateComboBox((SystemNumInfoBO[]) null);
        this.updateComboBox((SystemNumInfoBO[]) null, NullValueConstants.LONG_NULL);
        //CWK2-0126PT 修正終了
        this.updateComboBox(null, null, null, null, null, null);
        this.updateEquipGokiComboBox(null);

        // 画面編集（表示クリア）
        clearDisplayInfo(true);

        // リセット時フィルタ条件を設定
        resetFilter = createFilterObject();
        // 画面ＩＤの発行
        this.gamenId = RegIntMeasDispCL.FUNCTION_ID + ClientUtil.getSequence();

        if (MHH.isDebug()) {
            MHH.debug("定間隔計測画面の画面IDの発行[" + gamenId + "]");
        }
        boolean checkFlg = InputHistoryFileManager
            .checkExistFile(InputHistoryFileManager.REGINTMEASDISP_FILE);
        getButtonInputHistory().setEnabled(checkFlg);
    }

    /**
     * リセット時フィルタ条件です。
     * initialize() のメソッドで設定され保持します。
     * フィルタ実行テキストフィールドの点灯、消灯をこのインスタンスで判断します。
     */
    private FilterObject resetFilter = null;

    /**
     * <p>[概 要] フィルタ項目タブを初期状態に戻します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void resetFilterItems() {

        comboBoxFloor.setSelectedIndex(-1);
        comboBoxSystemNum.setSelectedIndex(-1);
        comboBoxSupply.setSelectedIndex(-1);
        comboBoxSisnkai.setSelectedIndex(-1);

        radioButtonGroupSotignEquipGoki.setSelected(true);
        comboBoxEquipGoki.setSelectedIndex(-1);
        comboBoxSotign.setSelectedIndex(-1);

        radioButtonBatEng.setSelected(false);
        checkBoxBatSupplyEquip.setSelected(false);
        checkBoxEngEquip.setSelected(false);

        radioButtonGroupSotignEquipGoki.setSelected(false);
        radioButtonMSeries.setSelected(true);
        if (comboBoxReceptEquipGoki != null
            && 0 < comboBoxReceptEquipGoki.getItemCount()) {
            comboBoxReceptEquipGoki.setSelectedIndex(0);
        } else {
            comboBoxReceptEquipGoki.setSelectedIndex(-1);
        }
        radioButtonMSeries.getActionListeners()[0].actionPerformed(null);

        checkBoxEquipStat.setSelected(false);
        checkBoxAlarmMask.setEnabled(false);
        checkBoxTest.setEnabled(false);
        checkBoxNew.setEnabled(false);
        checkBoxAlarmMask.setSelected(false);
        checkBoxTest.setSelected(false);
        checkBoxNew.setSelected(false);

        checkBoxAlarmKind.setSelected(false);
        checkBoxSmj.setEnabled(false);
        checkBoxMj.setEnabled(false);
        checkBoxCommTrbl.setEnabled(false);
        checkBoxPowerfail.setEnabled(false);
        checkBoxMn.setEnabled(false);
        checkBoxSt.setEnabled(false);
        checkBoxUs.setEnabled(false);
        checkBoxDi.setEnabled(false);
        checkBoxSmj.setSelected(false);
        checkBoxMj.setSelected(false);
        checkBoxCommTrbl.setSelected(false);
        checkBoxPowerfail.setSelected(false);
        checkBoxMn.setSelected(false);
        checkBoxSt.setSelected(false);
        checkBoxUs.setSelected(false);
        checkBoxDi.setSelected(false);

        checkBoxAlarm.setSelected(true);
        checkBoxMeasValue.setSelected(true);
        checkBoxStrgbatNm.setSelected(true);
    }

    /**
     * <p>[概 要] フォーカスオーダを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void setFocusOrder() {

        BaseFocusTraversalPolicy order = new BaseFocusTraversalPolicy();

        order.addOrderComponent(getButtonBilSrch());
        order.addOrderComponent(getButtonInputHistory());
        order.addOrderComponent(getRadioButtonBarcdNumSrch());
        order.addOrderComponent(getTextFieldBarcdNum());
        order.addOrderComponent(getButtonBarcdNumSrch());

        order.addOrderComponent(getButtonExecute());

        order.addOrderComponent(tabbedPane);

        order.addOrderComponent(getComboBoxFloor());
        order.addOrderComponent(getComboBoxSystemNum());
        order.addOrderComponent(getComboBoxSupply());
        order.addOrderComponent(getComboBoxSisnkai());

        order.addOrderComponent(getRadioButtonGroupSotignEquipGoki());
        order.addOrderComponent(getComboBoxSotign());
        order.addOrderComponent(getComboBoxEquipGoki());

        order.addOrderComponent(getRadioButtonBatEng());
        order.addOrderComponent(getCheckBoxBatSupplyEquip());
        order.addOrderComponent(getCheckBoxEngEquip());

        order.addOrderComponent(getRadioButtonReceptEquip());
        order.addOrderComponent(getRadioButtonMSeries());
        order.addOrderComponent(getRadioButtonBSeries());
        order.addOrderComponent(getComboBoxReceptEquipGoki());
        order.addOrderComponent(getButtonReceptSttnDisp());
        order.addOrderComponent(getCheckBoxEquipStat());
        order.addOrderComponent(getCheckBoxAlarmMask());
        order.addOrderComponent(getCheckBoxTest());
        order.addOrderComponent(getCheckBoxNew());

        order.addOrderComponent(getCheckBoxAlarmKind());

        order.addOrderComponent(getCheckBoxSmj());
        order.addOrderComponent(getCheckBoxMj());
        order.addOrderComponent(getCheckBoxCommTrbl());
        order.addOrderComponent(getCheckBoxPowerfail());
        order.addOrderComponent(getCheckBoxMn());
        order.addOrderComponent(getCheckBoxSt());
        order.addOrderComponent(getCheckBoxUs());
        order.addOrderComponent(getCheckBoxDi());

        order.addOrderComponent(getCheckBoxAlarm());
        order.addOrderComponent(getCheckBoxMeasValue());
        order.addOrderComponent(getCheckBoxStrgbatNm());

        order.addOrderComponent(getButtonReset());
        order.addOrderComponent(getButtonFilterAct());

        order.addOrderComponent(getButtonClose());
        order.addOrderComponent(getButtonRearrangement());
        order.addOrderComponent(getButtonPrintOut());
        order.addOrderComponent(getButtonFileOutput());
        order.addOrderComponent(getButtonMomentaryCache());
        order.addOrderComponent(getButtonEquipmentStateComparison());
        order.addOrderComponent(getRadioButtonBuildingSearch());

        super.setFocusTraversalPolicy(order);
    }

    /**
     * <p>[概 要] システム番号コンボボックスの活性状態を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0126PT対応により追加。</p>
     * @param enabled 活性状態
     */
    void setEnabledSystemNum(boolean enabled) {

        labelSystemNum.setEnabled(enabled);
        comboBoxSystemNum.setEnabled(enabled);
    }

    /**
     * <p>[概 要] タブペインの活性状態を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param enabled 活性状態
     */
    void setEnabledTabbedPane(boolean enabled) {

        labelFloor.setEnabled(enabled);
        comboBoxFloor.setEnabled(enabled);

        //CWK2-0126PT 削除開始
        //labelSystemNum.setEnabled(enabled);
        //comboBoxSystemNum.setEnabled(enabled);
        //CWK2-0126PT 削除終了

        labelSupply.setEnabled(enabled);
        comboBoxSupply.setEnabled(enabled);

        labelSisnkai.setEnabled(enabled);
        comboBoxSisnkai.setEnabled(enabled);

        radioButtonGroupSotignEquipGoki.setEnabled(enabled);

        if (enabled && radioButtonGroupSotignEquipGoki.isSelected()) {

            labelSotign.setEnabled(enabled);
            comboBoxSotign.setEnabled(enabled);

            setEnabledComboBoxEquipGoki(true);

        } else {
            labelEquipGoki.setEnabled(false);
            comboBoxEquipGoki.setEnabled(false);
            labelSotign.setEnabled(false);
            comboBoxSotign.setEnabled(false);
        }

        radioButtonBatEng.setEnabled(enabled);
        if (enabled && radioButtonBatEng.isSelected()) {
            checkBoxBatSupplyEquip.setEnabled(enabled);
            checkBoxEngEquip.setEnabled(enabled);
        } else {
            checkBoxBatSupplyEquip.setEnabled(false);
            checkBoxEngEquip.setEnabled(false);
        }

        radioButtonReceptEquip.setEnabled(enabled);
        if (enabled && radioButtonReceptEquip.isSelected()) {
            radioButtonMSeries.setEnabled(enabled);
            radioButtonBSeries.setEnabled(enabled);
            labelReceptEquipGoki.setEnabled(enabled);
            comboBoxReceptEquipGoki.setEnabled(enabled);
            setEnabledButtonReceptSttnDisp(enabled);
        } else {
            radioButtonMSeries.setEnabled(false);
            radioButtonBSeries.setEnabled(false);
            labelReceptEquipGoki.setEnabled(false);
            comboBoxReceptEquipGoki.setEnabled(false);
            buttonReceptSttnDisp.setEnabled(false);
        }

        checkBoxEquipStat.setEnabled(enabled);

        if (enabled && checkBoxEquipStat.isSelected()) {
            checkBoxAlarmMask.setEnabled(enabled);
            checkBoxTest.setEnabled(enabled);
            checkBoxNew.setEnabled(enabled);
        } else {
            checkBoxAlarmMask.setEnabled(false);
            checkBoxTest.setEnabled(false);
            checkBoxNew.setEnabled(false);
        }

        checkBoxAlarmKind.setEnabled(enabled);
        if (enabled && checkBoxAlarmKind.isSelected()) {
            checkBoxSmj.setEnabled(enabled);
            checkBoxMj.setEnabled(enabled);
            checkBoxCommTrbl.setEnabled(enabled);
            checkBoxPowerfail.setEnabled(enabled);
            checkBoxMn.setEnabled(enabled);
            checkBoxSt.setEnabled(enabled);
            checkBoxUs.setEnabled(enabled);
            checkBoxDi.setEnabled(enabled);
        } else {
            checkBoxSmj.setEnabled(false);
            checkBoxMj.setEnabled(false);
            checkBoxCommTrbl.setEnabled(false);
            checkBoxPowerfail.setEnabled(false);
            checkBoxMn.setEnabled(false);
            checkBoxSt.setEnabled(false);
            checkBoxUs.setEnabled(false);
            checkBoxDi.setEnabled(false);
        }

        checkBoxAlarm.setEnabled(enabled);
        checkBoxMeasValue.setEnabled(enabled);
        checkBoxStrgbatNm.setEnabled(enabled);
        buttonReset.setEnabled(enabled);
        setEnabledButtonFilterAct(false);
    }

    /**
     * <p>[概 要] 実行ボタンの活性状態を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param enabled 活性状態
     */
    void setEnabledButtonExecute(boolean enabled) {

        buttonExecute.setEnabled(enabled);
    }

    /**
     * <p>[概 要] フィルタ実行ボタンの活性状態を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param enabled 活性状態
     */
    void setEnabledButtonFilterAct(final boolean enabled) {

        if (!comboBoxActionFlag) {
            return;
        }
        SwingUtilities.invokeLater(new Runnable() {

            public void run() {

                if (enabled && !buttonExecute.isEnabled()) {
                    // 現在のフィルタ条件と異なる場合
                    buttonFilterAct.setEnabled(enabled);
                } else {
                    buttonFilterAct.setEnabled(false);
                }
            }
        });

    }

    /**
     * <p>[概 要] 画面ビルパネルを更新します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newInstBilInfoBO 設置ビル情報
     */
    void updateBillInfo(InstBilInfoBO newInstBilInfoBO) {

        this.instBilInfoBO = newInstBilInfoBO;
        if (instBilInfoBO.getSitenNm() == null) {
            getTextFieldSiten().setText("？？？？？");
        } else {
            getTextFieldSiten().setText(instBilInfoBO.getSitenNm());
        }
        if (instBilInfoBO.getEigyoNm() == null) {
            getTextFieldEigyo().setText("？？？？？");
        } else {
            getTextFieldEigyo().setText(instBilInfoBO.getEigyoNm());
        }

        if (instBilInfoBO.getScNm() == null) {
            getTextFieldSc().setText("？？？？？？？？？？");
        } else {
            getTextFieldSc().setText(instBilInfoBO.getScNm());
        }

        String bill = this.textHelper.createBillText(instBilInfoBO
            .getBlrankCd(), instBilInfoBO.getBillNm());
        getTextFieldBill().setText(bill);

        String billTooltip = TextHelper.createBillToolTipText(instBilInfoBO
            .getBillKnm(), instBilInfoBO.getSisnkaiNm());
        getTextFieldBill().setToolTipText(billTooltip);

        if (instBilInfoBO.getEngineNm() == null) {
            getTextFieldEngInst().setText("？？？？？");
        } else {
            getTextFieldEngInst().setText(instBilInfoBO.getEngineNm());
        }
    }

    /**
     * <p>[概 要] 画面表示形式の文字列作成クラスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 画面表示形式の文字列作成クラス
     */
    TextHelper getTextHelper() {

        return textHelper;
    }

    /**
     * <p>[概 要] システム番号情報を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return システム番号情報
     */
    SystemNumInfoBO[] getSystemNumInfoBO() {
        return this.systemNumInfoBO;
    }

    /**
     * <p>[概 要] 共有警報、ビル状態を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 共有警報、ビル状態
     */
    ComAlarmBilStatInfo getComAlarmBilStatInfo() {

        return comAlarmBilStatInfo;
    }

    /**
     * <p>[概 要] 共有警報、ビル状態を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newComAlarmBilStatInfo 共有警報、ビル状態
     */
    void updateComAlarmBilStatInfo(ComAlarmBilStatInfo newComAlarmBilStatInfo) {

        comAlarmBilStatInfo = newComAlarmBilStatInfo;

        // 通信異常
        if (comAlarmBilStatInfo != null
            && comAlarmBilStatInfo.getComAlarmCommTrbl() == 1) {
            // ①表示対象ビルにて通信異常警報が発生中の場合
            // ②表示対象ビルの装置を収容している他ビルの装置にて通信異常警報が発生中の場合

            // 「通信異常」点灯
            getTextFieldCommTrbl().setBackground(
                ScreenColorConstants.BACK_COMM_TRBL);
            getTextFieldCommTrbl().setForeground(
                ScreenColorConstants.CHAR_COMM_TRBL);

        } else {

            // 「通信異常」消灯
            getTextFieldCommTrbl().setBackground(
                ScreenColorConstants.BACK_COMM_TRBL_OFF);
            getTextFieldCommTrbl().setForeground(
                ScreenColorConstants.CHAR_COMM_TRBL_OFF);

        }
        // 停電
        if (comAlarmBilStatInfo != null
            && (comAlarmBilStatInfo.getComAlarmPowerfailExistThisBil() == 1 || comAlarmBilStatInfo
                .getComAlarmPowerfailExistOtherBil() == 1)) {
            // ①表示対象ビルにて停電警報が発生中の場合
            // ②表示対象ビルの親ビルにて停電警報が発生中の場合

            // 「停電」点灯
            getTextFieldPowerfail().setBackground(
                ScreenColorConstants.BACK_POWERFAIL);
            getTextFieldPowerfail().setForeground(
                ScreenColorConstants.CHAR_POWERFAIL);
        } else {

            // 「停電」消灯
            getTextFieldPowerfail().setBackground(
                ScreenColorConstants.BACK_POWERFAIL_OFF);
            getTextFieldPowerfail().setForeground(
                ScreenColorConstants.CHAR_POWERFAIL_OFF);
        }
        // ＥＮＧ
        if (comAlarmBilStatInfo != null
            && comAlarmBilStatInfo.getComAlarmEng() == IComAlarmBilStatGetRsltBO.COM_ALARM_ENG_TROUBLE) {
            // ②表示対象ビルの親ビルにてＥＮＧ故障・運転中の警報が発生中の場合

            // 「ＥＮＧ」運転 点灯
            getTextFieldEng().setBackground(ScreenColorConstants.BACK_ENG_TRBL);
            getTextFieldEng().setForeground(ScreenColorConstants.CHAR_ENG_TRBL);

        } else if (comAlarmBilStatInfo != null
            && comAlarmBilStatInfo.getComAlarmEng() == IComAlarmBilStatGetRsltBO.COM_ALARM_ENG_OPERATION) {
            // ①表示対象ビルにてＥＮＧ故障・運転中の警報が発生中の場合

            // 「ＥＮＧ」故障 点灯
            getTextFieldEng().setBackground(ScreenColorConstants.BACK_ENG_OPE);
            getTextFieldEng().setForeground(ScreenColorConstants.CHAR_ENG_OPE);

        } else {

            // 「ＥＮＧ」消灯
            getTextFieldEng().setBackground(ScreenColorConstants.BACK_ENG_OFF);
            getTextFieldEng().setForeground(ScreenColorConstants.CHAR_ENG_OFF);

        }

        // Ｂ系
        if (comAlarmBilStatInfo != null
            && !ClientCommonInfo.getInstance().isCustomerUser()
            && (comAlarmBilStatInfo.getComAlarmBSeriesInfoThisBil() == 1 || comAlarmBilStatInfo
                .getComAlarmBSeriesInfoOtherBil() == 1)) {
            // お客様端末以外の場合で
            // ①表示対象ビルにて簡易ＲＥ装置の警報が発生中の場合
            // ②表示対象ビルの装置が収容されている簡易ＲＥ装置（他ビル）の警報が発生中の場合

            // 「Ｂ系」点灯
            getTextFieldBSeries().setBackground(ScreenColorConstants.BACK_BKUP);
            getTextFieldBSeries().setForeground(ScreenColorConstants.CHAR_BKUP);

        } else {
            // 「Ｂ系」消灯
            getTextFieldBSeries().setBackground(
                ScreenColorConstants.BACK_BKUP_OFF);
            getTextFieldBSeries().setForeground(
                ScreenColorConstants.CHAR_BKUP_OFF);

        }
        // 入局中
        if (comAlarmBilStatInfo != null
            && comAlarmBilStatInfo.getBilStatEnterExist() == 1) {
            // ①表示対象ビルに設置されている情報転送装置が“ＲＥ試験中”の場合

            // 「入局中」点灯
            getTextFieldEntering().setBackground(
                ScreenColorConstants.BACK_INTO_WORK);
            getTextFieldEntering().setForeground(
                ScreenColorConstants.CHAR_INTO_WORK);

        } else {
            // 「入局中」消灯
            getTextFieldEntering().setBackground(
                ScreenColorConstants.BACK_INTO_WORK_OFF);
            getTextFieldEntering().setForeground(
                ScreenColorConstants.CHAR_INTO_WORK_OFF);
        }
        // 特定作業
        if (comAlarmBilStatInfo != null
            && !ClientCommonInfo.getInstance().isCustomerUser()
            && comAlarmBilStatInfo.getBilStatSpecifyWorkExist() == 1) {
            // お客様端末以外の場合で
            // ①表示対象ビルが“特定作業あり”の場合

            // 「入局中」点灯
            getTextFieldSpecifyWork().setBackground(
                ScreenColorConstants.BACK_SPE_WORK);
            getTextFieldSpecifyWork().setForeground(
                ScreenColorConstants.CHAR_SPE_WORK);

        } else {
            // 「入局中」消灯
            getTextFieldSpecifyWork().setBackground(
                ScreenColorConstants.BACK_SPE_WORK_OFF);
            getTextFieldSpecifyWork().setForeground(
                ScreenColorConstants.CHAR_SPE_WORK_OFF);
        }
        // 停電マスク中
        if (comAlarmBilStatInfo != null
            && comAlarmBilStatInfo.getBilStatPowerfailMaskExist() == 1) {
            // ①ＥＮＧ有りビル：停電発生後５分間、および停電復旧後５分間
            // ②ＥＮＧなしビル：停電発生～停電復旧後５分間

            // 「停電マスク中」点灯
            getTextFieldPowerfailMask().setBackground(
                ScreenColorConstants.BACK_POWERFAIL_MASK);
            getTextFieldPowerfailMask().setForeground(
                ScreenColorConstants.CHAR_POWERFAIL_MASK);
        } else {
            // 「停電マスク中」消灯
            getTextFieldPowerfailMask().setBackground(
                ScreenColorConstants.BACK_POWERFAIL_MASK_OFF);
            getTextFieldPowerfailMask().setForeground(
                ScreenColorConstants.CHAR_POWERFAIL_MASK_OFF);
        }
    }

    /**
     * <p>[概 要] 画面フィルタ項目の各コンボボックスを更新します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newFloorListInfoBO フロアリスト情報
     * @param newSupplyListInfoBO 供給先リスト情報
     * @param newAsstManageCOListInfoBO 資産管理会社リスト情報
     * @param newEquipGroupListInfoBO 設備群リスト情報
     * @param newReceptEquipGokiListInfoMSeriesBO 収容装置・号器リスト情報（Ｍ系）
     * @param newReceptEquipGokiListInfoBSeriesBO 収容装置・号器リスト情報（Ｂ系）
     */
    void updateComboBox(ListInfoBO[] newFloorListInfoBO,
        ListInfoBO[] newSupplyListInfoBO,
        ListInfoBO[] newAsstManageCOListInfoBO,
        ListInfoBO[] newEquipGroupListInfoBO,
        ReceptEquipGokiListInfoBO[] newReceptEquipGokiListInfoMSeriesBO,
        ReceptEquipGokiListInfoBO[] newReceptEquipGokiListInfoBSeriesBO) {

        // フロア
        updateComboBox(this.getComboBoxFloor(), newFloorListInfoBO);
        updateComboBox(this.getComboBoxSupply(), newSupplyListInfoBO);
        updateComboBox(this.getComboBoxSisnkai(), newAsstManageCOListInfoBO);
        updateComboBox(this.getComboBoxSotign(), newEquipGroupListInfoBO);

        this.receptEquipGokiListInfoMSeriesBO = newReceptEquipGokiListInfoMSeriesBO;
        this.receptEquipGokiListInfoBSeriesBO = newReceptEquipGokiListInfoBSeriesBO;

        if (this.getRadioButtonMSeries().isSelected()) {
            updateComboBox(receptEquipGokiListInfoMSeriesBO);
        } else {
            updateComboBox(receptEquipGokiListInfoBSeriesBO);
        }
    }

    /**
     * <p>[概 要] テーブルを更新します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param tableRowList 行の配列
     */
    private void filterTableRows(List tableRowList) {

        int size = tableRowList.size();
        String centerDivId = null;
        HashSet reDivId = new HashSet();
        if (currentFilterObject.getReceptKind() == ReceptEquipGokiListInfoBO.RECEPT_KIND_INFO_RE
            || currentFilterObject.getReceptKind() == ReceptEquipGokiListInfoBO.RECEPT_KIND_INFO_VIRTUAL_RE) {
            for (int i = 0; i < size; i++) {
                RegIntMeasDispTableRow tmp = (RegIntMeasDispTableRow) tableRowList
                    .get(i);
                EquipInfoBO infoTransEquipInfo = tmp.getReceptEquipInfoBO()
                    .getInfoTransEquipInfoBO();
                if (infoTransEquipInfo != null
                    && infoTransEquipInfo.getDivId() != null
                    && infoTransEquipInfo.getDivId().equals(
                        currentFilterObject.getReceptDivId())) {
                    EquipInfoBO centerConnectEquipInfo = tmp
                        .getReceptEquipInfoBO().getCenterConnectEquipInfoBO();
                    if (centerDivId == null && centerConnectEquipInfo != null) {
                        centerDivId = centerConnectEquipInfo.getDivId();
                        break;
                    }
                }
            }
            int length = 0;
            if (this.receptEquipInfoM != null) {
                length = this.receptEquipInfoM.length;
            }
            for (int i = 0; i < length; i++) {
                EquipInfoBO infoTransEquipInfo = receptEquipInfoM[i]
                    .getInfoTransEquipInfoBO();
                if (infoTransEquipInfo != null
                    && infoTransEquipInfo.getDivId() != null
                    && currentFilterObject.getReceptDivId().equals(infoTransEquipInfo
                        .getDivId())) {
                    EquipInfoBO bkupREInfoBO = receptEquipInfoM[i]
                        .getBkupREInfoBO();
                    if (bkupREInfoBO != null && bkupREInfoBO.getDivId() != null) {
                        reDivId.add(bkupREInfoBO.getDivId());
                        break;
                    }
                }
            }
        } else if (currentFilterObject.getReceptKind() == ReceptEquipGokiListInfoBO.RECEPT_KIND_CENTER_ALL) {
            HashSet infoTransEquipInfos = new HashSet();

            for (int i = 0; i < size; i++) {
                RegIntMeasDispTableRow tmp = (RegIntMeasDispTableRow) tableRowList
                    .get(i);
                EquipInfoBO centerConnectEquipInfo = tmp.getReceptEquipInfoBO()
                    .getCenterConnectEquipInfoBO();
                if (centerConnectEquipInfo != null
                    && centerConnectEquipInfo.getDivId() != null
                    && centerConnectEquipInfo.getDivId().equals(
                        currentFilterObject.getReceptDivId())) {
                    EquipInfoBO infoTransEquipInfoBO = tmp
                        .getReceptEquipInfoBO().getInfoTransEquipInfoBO();
                    if (infoTransEquipInfoBO != null && infoTransEquipInfoBO.getDivId() != null) {
                        infoTransEquipInfos.add(infoTransEquipInfoBO.getDivId());
                    }
                }
            }
            int length = 0;
            if (this.receptEquipInfoM != null) {
                length = this.receptEquipInfoM.length;
            }
            for (int i = 0; i < length; i++) {
                EquipInfoBO infoTransEquipInfo = receptEquipInfoM[i]
                    .getInfoTransEquipInfoBO();
                if (infoTransEquipInfo != null
                    && infoTransEquipInfo.getDivId() != null
                    && infoTransEquipInfos.contains(infoTransEquipInfo
                        .getDivId())) {
                    EquipInfoBO bkupREInfoBO = receptEquipInfoM[i]
                        .getBkupREInfoBO();
                    if (bkupREInfoBO != null && bkupREInfoBO.getDivId() != null) {
                        reDivId.add(bkupREInfoBO.getDivId());
                    }
                }
            }
        }

        MHH.debug(centerDivId + ":" + reDivId);
        for (int i = 0; i < size; i++) {
            currentFilterObject.setFilterTableRow(
                (RegIntMeasDispTableRow) tableRowList.get(i), centerDivId,
                reDivId, systemNumInfoBO, supplyInfoGetRsltBO);
        }
    }

    /**
     * <p>[概 要] コンボボックスへ指定されたコードを持つアイテムを選択状態にします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param comboBox コンボボックス
     * @param code 指定されたコード
     * @return 選択状態を設定できたときは true できなかったときは false
     */
    private static boolean setSelectionBaseComboBoxItem(BaseComboBox comboBox,
        String code) {

        int length = comboBox.getItemCount();
        if (code != null) {
            for (int i = 0; i < length; i++) {

                BaseComboBoxItem itme = (BaseComboBoxItem) comboBox
                    .getItemAt(i);
                if (itme != null) {
                    if (itme.getCode() != null && code.equals(itme.getCode())) {
                        comboBox.setSelectedIndex(i);
                        return true;
                    }
                }
            }
        }

        if (0 < length) {
            comboBox.setSelectedIndex(0);
            return true;
        }
        return false;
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

            RegIntMeasDispComboBoxItem itme = (RegIntMeasDispComboBoxItem) comboBox
                .getItemAt(i);
            if (itme != null) {
                if (itme.getIntCode() == code) {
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
     * <p>[概 要] コンボボックスへ指定されたコードを持つアイテムを選択状態にします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param comboBox コンボボックス
     * @param receptKind 収容種別
     * @param receptBillId 収容ビルＩＤ
     * @param receptDivId 収容監視装置ＩＤ
     * @return 選択状態を設定できたときは true できなかったときは false
     */
    private static boolean setComboBoxSelection(BaseComboBox comboBox,
        int receptKind, String receptBillId, String receptDivId) {

        if (receptKind != NullValueConstants.INT_NULL) {
            int length = comboBox.getItemCount();
            for (int i = 0; i < length; i++) {

                EquipComboBoxItem itme = (EquipComboBoxItem) comboBox
                    .getItemAt(i);
                if (itme != null && itme.getEquipGokiListInfoBO() != null) {
                    ReceptEquipGokiListInfoBO tmp = itme
                        .getEquipGokiListInfoBO();
                    if (receptKind == tmp.getReceptKind()) {

                        if (receptKind == ReceptEquipGokiListInfoBO.RECEPT_KIND_SNMP
                            || receptKind == ReceptEquipGokiListInfoBO.RECEPT_KIND_NO_BSERIES
                            || receptKind == ReceptEquipGokiListInfoBO.RECEPT_KIND_ALL) {

                            comboBox.setSelectedIndex(i);
                            return true;
                        } else if (receptKind == ReceptEquipGokiListInfoBO.RECEPT_KIND_OTHER_BILL) {
                        } else if (receptBillId.equals(tmp.getBillId())
                            && receptDivId.equals(tmp.getDivId())) {
                            comboBox.setSelectedIndex(i);
                            return true;
                        }

                    }
                }
            }
        }
        if (0 < comboBox.getItemCount()) {
            comboBox.setSelectedIndex(0);
        }
        return false;
    }

    /**
     * <p>[概 要] コンボボックスへ指定されたコードを持つアイテムを選択状態にします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param comboBox コンボボックス
     * @param divId 選択アイテムの装置ID
     * @return 選択状態を設定できたときは true できなかったときは false
     */
    private boolean setComboBoxSelection(BaseComboBox comboBox, String divId) {

        int length = comboBox.getItemCount();
        if (divId != null) {
            for (int i = 0; i < length; i++) {
                EquipGokiComboBoxItem itme = (EquipGokiComboBoxItem) comboBox
                    .getItemAt(i);
                if (itme != null && itme.getDispEquipInfo() != null) {
                    String divIdTmp = itme.getDispEquipInfo().getDivId();
                    if (divIdTmp != null && divId.equals(divIdTmp)) {
                        comboBox.setSelectedIndex(i);
                        return true;
                    }
                }
            }
        }
        if (0 < comboBox.getItemCount()) {
            comboBox.setSelectedIndex(0);
        }
        return false;
    }

    /**
     * <p>[概 要] コンボボックスを更新します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param comboBox コンボボックス
     * @param listInfo リスト情報
     */
    private static void updateComboBox(BaseComboBox comboBox,
        ListInfoBO[] listInfo) {

        // 前回の選択状態のコンボボックスアイテムを取得
        RegIntMeasDispComboBoxItem selection = (RegIntMeasDispComboBoxItem) comboBox
            .getSelectedItem();

        // アイテムの削除
        comboBox.removeAllBaseComboBoxItem();

        int length = 0;
        if (listInfo != null) {
            length = listInfo.length;
        }

        // コンボボックスの一番上は表示無しのアイテムを設定
        RegIntMeasDispComboBoxItem item = new RegIntMeasDispComboBoxItem("",
            NullValueConstants.INT_NULL);

        comboBox.addItem(item);

        for (int i = 0; i < length; i++) {

            if (listInfo[i] != null) {

                item = new RegIntMeasDispComboBoxItem(listInfo[i].getNm(),
                    listInfo[i].getCd());
                comboBox.addItem(item);
            }
        }
        if (selection != null) {
            // 前回の選択状態を設定
            setComboBoxSelection(comboBox, selection.getIntCode());
        } else {
            // 前回の選択状態がない場合
            comboBox.setSelectedIndex(0);
        }
    }

    /**
     * <p>[概 要] コンボボックスを更新します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param equipGokiListInfo 設備・号器リスト情報
     */
    private void updateComboBox(ReceptEquipGokiListInfoBO[] equipGokiListInfo) {

        // 前回の選択状態のコンボボックスアイテムを取得
        EquipComboBoxItem selection = (EquipComboBoxItem) comboBoxReceptEquipGoki
            .getSelectedItem();

        this.comboBoxActionFlag = false;
        // アイテムの削除
        comboBoxReceptEquipGoki.removeAllBaseComboBoxItem();

        int length = 0;
        if (equipGokiListInfo != null) {
            length = equipGokiListInfo.length;
        }
        for (int i = 0; i < length; i++) {

            if (equipGokiListInfo[i] != null) {

                EquipComboBoxItem item = new EquipComboBoxItem(
                    equipGokiListInfo[i]);
                comboBoxReceptEquipGoki.addItem(item);
            }
        }
        if (selection != null && selection.getEquipGokiListInfoBO() != null) {

            ReceptEquipGokiListInfoBO tmp = selection.getEquipGokiListInfoBO();
            // 前回の選択状態を設定
            setComboBoxSelection(comboBoxReceptEquipGoki, tmp.getReceptKind(),
                tmp.getBillId(), tmp.getDivId());
        } else {
            if (0 < comboBoxReceptEquipGoki.getItemCount()) {
                // 前回の選択状態がない場合
                comboBoxReceptEquipGoki.setSelectedIndex(0);
            }
        }
        this.comboBoxActionFlag = true;
    }

        /**
     * <p>[概 要] 選択行の選択解除です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param table ビューテーブル 
     */
    protected void clearSelectionRow(BaseTable table) {
        BaseTableDataModel baseTableDataModel = (BaseTableDataModel) table.getBaseTableDataModel();
        int rowGroupCnt = baseTableDataModel.getNumRows();
        // 現在選択状態になっている行グループが存在していないかを検索する
        for(int i = 0; i < rowGroupCnt; i++) {
                
            IBaseTableRowGroup rowGroup = baseTableDataModel.getTableRowGroup(i);
                
            // 選択状態になっている行グループが存在した場合、その行グループの選択状態を解除する
            if(rowGroup.isSelected()) {
                    
                // 現在選択されている行グループの選択状態を解除
                rowGroup.setSelected(false);
                    
                for(int j = 0; j < rowGroup.getGroupRowCount(); j++) {
                        
                    for(int k = 0; k < COLUMN_WIDTH.length ;k++) {
                           
                        // 選択されていた行を元の色に戻す
                        IBaseTableRow row = rowGroup.getTableRow(j);
                        BaseCellStyle cellStyle = row.getCellStyleAt(k);
                        if(cellStyle.getBackground() != null) {

                            cellStyle.setBackground(cellStyle.getOrgBackground());
                            row.getTableCellItemAt(k).setCellStyle(cellStyle);

                        }
                    }
                }
            }
        }
    }

    /**
     * <p>[概 要] クラスです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
     * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
     * <p>$Revision: 1.1.1.1 $</p>
     * @author 福井 紀隆
     */
    private static class SystemNumItem extends BaseComboBoxItem {

        /**
         * 装置IDです。
         */
        private HashSet divId = new HashSet();

        /**
         * <p>[概 要] コンストラクタです。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @param newView 表示文字列
         */
        public SystemNumItem(String newView) {

            super(newView);
        }

        /**
         * <p>[概 要] 装置 ID を追加します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @param newDivId 装置ID
         */
        public void addDivId(String newDivId) {

            divId.add(newDivId);
        }

        /**
         * <p>[概 要] 装置 ID を返します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @return 装置ID
         */
        // IV-V1-2-1 削除開始
//        public String[] getDivId() {
//
//            return (String[]) divId.toArray(new String[divId.size()]);
//        }
        // IV-V1-2-1 削除終了
        /**
         * <p>[概 要] ソート機能で判定して結果を返します。</p>
         * <p>[詳 細] BaseComboBox の setSort(boolean sort) を true に設定する場合に、<br/>
         *            このメソッドをオーバーライドし、昇順又は降順判定を行う処理を実装する<br/>
         *            必要があります。</p>
         * <p>[備 考] ソート機能を使用する場合に、このメソッドをオーバーライドします。</p>
         * @param o アイテム
         * @return 判定結果
         */
        public int compareTo(Object o) {

            if (view == null) {
                return -1;
            }
            if (o.toString() == null) {
                return 1;
            }
            return view.compareTo(o.toString());
        }

        /**
         * <p>[概 要] フィルタリング機能で判定して結果を返します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @param obj フィルタ
         * @return フィルタ判定結果
         */
        protected boolean isAgreement(Object obj) {

            if (this.view == null) {
                return true;
            }
            if (obj == null || divId.size() == 0) {
                return false;
            }
            ReceptEquipInfoBO[] receptEquipInfoBO = (ReceptEquipInfoBO[]) obj;
            int length = receptEquipInfoBO.length;
            for (int i = 0; i < length; i++) {
                if (divId.contains(receptEquipInfoBO[i].getDispEquipInfoBO()
                    .getDivId())) {
                    return true;
                }
            }
            return false;
        }
    }

    //IV-V1-2-1 追加開始
    /**
     * <p>[概 要] スクロールペインを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return スクロールペイン
     */
    protected JScrollPane getSPane() {
        return this.sPane;
    }

    /**
     * <p>[概 要] 定間隔計測ヘッダテーブルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 定間隔計測ヘッダテーブル
     */
    private BaseTable getColumnHeaderTable() {
        return columnHeaderTable;
    }
    //IV-V1-2-1 追加終了

    /**
     * <p>[概 要] スレッド排他制御です。</p>
     * <p>[詳 細] 非同期スレッドを 1 Thread ずつ処理を行わせる為の排他制御を行います。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
     * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
     * <p>$Revision: 1.1.1.1 $</p>
     * @author 福井 紀隆
     */
    static final class SingleThreadLock {

        /**
         * 履歴情報格納変数です。
         */
        private static final String rcsid = "$Id: RegIntMeasDispCL.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

        /**
         * 排他フラグです。
         */
        private boolean locked;

        /**
         * <p>[概 要] コンストラクタです。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         */
        SingleThreadLock() {
        }

        /**
         * <p>[概 要] 排他を獲得します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @throws InterruptedException スレッドのロックを獲得中に割り込まれた場合
         */
        synchronized void acquire() throws InterruptedException {

            while (locked) {

                super.wait();
            }
            locked = true;
        }

        /**
         * <p>[概 要] 排他を開放します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         */
        synchronized void release() {
            locked = false;
            super.notifyAll();
        }
    }
}

/*
 * $Log: RegIntMeasDispCL.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */