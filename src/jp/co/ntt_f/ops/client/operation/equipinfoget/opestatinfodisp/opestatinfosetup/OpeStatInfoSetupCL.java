package jp.co.ntt_f.ops.client.operation.equipinfoget.opestatinfodisp.opestatinfosetup;

//IV-V1-2-1 追加開始
import java.awt.Point;
import java.awt.Color;
//IV-V1-2-1 追加終了
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.ItemEvent;
import java.awt.event.ItemListener;
//IV-V1-2-1 追加開始
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
//IV-V1-2-1 追加終了
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;


//import javax.swing.ButtonGroup;
import javax.swing.JLabel;
//IV-V1-2-1 追加開始
import javax.swing.JScrollPane;
import javax.swing.JViewport;
import javax.swing.ListSelectionModel;
//IV-V1-2-1 追加終了
import javax.swing.SwingUtilities;
//IV-V1-2-1 追加開始
import javax.swing.border.BevelBorder;
import javax.swing.border.LineBorder;
import javax.swing.event.ListSelectionEvent;
import javax.swing.event.ListSelectionListener;
import javax.swing.table.TableColumn;
//IV-V1-2-1 追加終了
import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
import jp.co.ntt_f.ops.base.util.log.ErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.base.util.misc.StringUtil;
import jp.co.ntt_f.ops.client.base.control.ClientCommonInfo;
import jp.co.ntt_f.ops.client.base.gui.adapter.CloseButtonActionAdapter;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseButton;
//IV-V1-2-1 修正行
//import jp.co.ntt_f.ops.client.base.gui.widgets.BaseCellStyle;
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.BaseCellStyle;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseComboBox;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseComboBoxItem;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseDialog;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseFocusTraversalPolicy;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseLabel;
import jp.co.ntt_f.ops.client.base.gui.widgets.BasePanel;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseRadioButton;
//IV-V1-2-1 削除開始
//import jp.co.ntt_f.ops.client.base.gui.widgets.BaseTable;
//import jp.co.ntt_f.ops.client.base.gui.widgets.BaseTableCellInfo;
//import jp.co.ntt_f.ops.client.base.gui.widgets.BaseTableRow;
//import jp.co.ntt_f.ops.client.base.gui.widgets.BaseTableRowGroup;
//IV-V1-2-1 削除終了
//IV-V1-2-1 追加開始
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.BaseTable;
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.BaseTableDataModel;
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.BaseTableRow;
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.BaseTableRowGroup;
//IV-V1-2-1 追加終了
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseTextField;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseTitledBorder;
//IV-V1-2-1 削除開始
//import jp.co.ntt_f.ops.client.base.gui.widgets.IBaseTableRowGroup;
//import jp.co.ntt_f.ops.client.base.gui.widgets.IBaseTableRowGroupFinder;
//IV-V1-2-1 削除終了
//IV-V1-2-1 追加開始
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.IBaseTableRow;
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.IBaseTableRowGroup;
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.IBaseTableRowGroupFinder;
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.MyBevelBorder;
//IV-V1-2-1 追加終了
import jp.co.ntt_f.ops.client.base.util.ClientUtil;
//IV-V1-2-1 追加開始
import jp.co.ntt_f.ops.client.base.util.GraphicsUtil;
import jp.co.ntt_f.ops.client.common.constants.BaseColorConstants;
//IV-V1-2-1 追加終了
import jp.co.ntt_f.ops.client.common.constants.DialogConstants;
import jp.co.ntt_f.ops.client.operation.base.AbstractOperationFrame;
import jp.co.ntt_f.ops.client.operation.common.util.misc.InputHistoryFileManager;
import jp.co.ntt_f.ops.client.operation.equipinfoget.opestatinfodisp.opestatinfodisp.OpeStatInfoCP;
import jp.co.ntt_f.ops.client.operation.equipinfoget.opestatinfodisp.opestatinfodisp.OpeStatInfoDispCL;
import jp.co.ntt_f.ops.client.support.general.bilsrch.bilsrch.BilDataCP;
import jp.co.ntt_f.ops.client.support.general.bilsrch.bilsrch.BilSrchCL;
import jp.co.ntt_f.ops.client.support.general.bilsrch.bilsrch.BilSrchCP;
import jp.co.ntt_f.ops.client.support.general.bilsrch.bilsrch.IBilSrchCallBack;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.common.constants.SotiIfCdConstants;
import jp.co.ntt_f.ops.common.constants.UserDivCdConstants;
import jp.co.ntt_f.ops.message.cs.equipinfoget.opestatinfodisp.opestatinfosetup.EquipInfoRsltMsgBO;
import jp.co.nttcom.parts.io.ComwareConfigAccessException;
import jp.co.nttcom.parts.io.ConfigInformation;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
//IV-V1-2-1 削除開始
//import com.klg.jclass.table.JCCellRange;
//import com.klg.jclass.table.JCSelectAdapter;
//import com.klg.jclass.table.JCSelectEvent;
//import com.klg.jclass.table.JCTableEnum;
//IV-V1-2-1 削除終了


/**
 * <p>[概 要] 運転状態情報設定クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] JDK 21.0.8, Raspberry 1.4.1, WebLogic 14.1.2</p>
 * <p>[履 歴] 2005/11/14 CWK2-0075PT 対応</p>
 * <p>[履 歴] 2006/07/27 CWK2-0050MA 対応</p>
 * <p>[履 歴] 2007/01/10 v2_2-49 変更</p>
 * <p>[履 歴] 2026/02/28 IV-V1-2-1 変更</p>
 * <p>Copyright(c) 2005,2027 NTT Anode Energy Corporation. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 伊藤 正顕
 * @author 2006/07/27 伊藤正顕 CWK2-0050MA 故障修正
 * @author 2007/01/10 服部 俊平 v2_2-49 変更
 * @author 2026/02/28 竹村 昇丸 IV-V1-2-1 変更
 */
public final class OpeStatInfoSetupCL extends AbstractOperationFrame implements
                IBilSrchCallBack {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: OpeStatInfoSetupCL.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil.getMessageHandlingHelper(OpeStatInfoSetupCL.class);

    /**
     * 選択中コンボボックス(設備群)です。
     */
    private static final int SELECTING_CMBBX_SETUBIGN = 1;

    /**
     * 選択中コンボボックス(フロア)です。
     */
    private static final int SELECTING_CMBBX_FLOOR = 2;

    /**
     * 選択中コンボボックス(資産管理会社)です。
     */
    private static final int SELECTING_CMBBX_SISNKAI = 3;

    /**
     * テーブルカラム数です。
     */
    private static final int TABLE_COLUMN_SIZE = 10;

    /**
     * 入力必須チェックに失敗した場合に出力するダイアログのメッセージＩＤです。
     */
    private static final String INDISP_WARNING_DIALOG = "CZ00001";

    /**
     * 入力桁数チェックに失敗した場合に出力するダイアログのメッセージＩＤです。
     */
    private static final String PLACE_WARNING_DIALOG = "CZ00004";

    /**
     * 入力履歴ファイル出力エラー時のログメッセージＩＤです。
     */
    private static final String FILEOUTPUT_ERROR_LOG = "CZ00112";

    /**
     * 実行機能名です。
     */
    static final String FUNCTION_NAME = "運転状態情報設定";

    /**
     * 機能ＩＤです。
     */
    static final String FUNCTION_ID = "C090100";

    //IV-V1-2-1 追加開始
    /**
     * テーブルヘッダ内データです。
     */
    static final String[] TABLE_HEADER_STRINGS = {"", "", "フロア", "設備・号器", "",
                        "", "資産管理会社", "", "設備群", ""};

    /**
     * テーブルカラム幅です。
     */
    static final int[] COLUMN_WIDTH = {0, 0, 76, 195, 40, 0, 274, 0, 274, 0};

    /**
     * ヘッダテーブルカラム幅です。
     */
    static final int[] HEADER_COLUMN_WIDTH = {0, 0, 76, 235, 0, 0, 274, 0, 274, 0};
    //IV-V1-2-1 追加終了

    /**
     * メインパネルです。
     */
    private BasePanel mainPanel = null;

    /**
     * サブパネル（ビル）です。
     */
    private BasePanel billSubPanel = null;

    /**
     * サブパネル（設備選択）です。
     */
    private BasePanel setubiSelectSubPanel = null;

    /**
     * エリアラベルです。
     */
    private BaseLabel sitenLbl = null;

    /**
     * 県域ラベルです。
     */
    private BaseLabel eigyoLbl = null;

    /**
     * サービスセンタラベルです。
     */
    private BaseLabel scLbl = null;

    /**
     * ビルラベルです。
     */
    private BaseLabel billLbl = null;

    /**
     * 設備群ラベルです。
     */
    private BaseLabel setubignLbl = null;

    /**
     * 設置フロアラベルです。
     */
    private BaseLabel floorLbl = null;

    /**
     * 資産管理会社ラベルです。
     */
    private BaseLabel sisnkaiLbl = null;

    /**
     * 運転状態情報項目ラベルです。
     */
    private BaseLabel sknkomokuLbl = null;

    /**
     * バーコード番号検索テキストフィールドです。
     */
    private BaseTextField barcodeNumtxtFld = null;

    /**
     * エリアテキストフィールドです。
     */
    private BaseTextField sitenNmtxtFld = null;

    /**
     * 県域テキストフィールドです。
     */
    private BaseTextField eigyoNmtxtFld = null;

    /**
     * サービスセンタテキストフィールドです。
     */
    private BaseTextField scNmtxtFld = null;

    /**
     * ビルテキストフィールドです。
     */
    private BaseTextField billNmtxtFld = null;

    /**
     * ビル検索ラジオボタンです。
     */
    private BaseRadioButton billRadBtn = null;

    /**
     * バーコード番号検索ラジオボタンです。
     */
    private BaseRadioButton barcodeNumRadBtn = null;

    /**
     * ラジオボタングループです。
     */
    //IV-V1-2-1 削除行
    //private ButtonGroup btnGroup = null;

    /**
     * 設備群コンボボックスです。
     */
    private BaseComboBox setubignCmbbx = null;

    /**
     * 設置フロアコンボボックスです。
     */
    private BaseComboBox floorCmbbx = null;

    /**
     * 資産管理会社コンボボックスです。
     */
    private BaseComboBox sisnkaiCmbbx = null;

    /**
     * 運転状態情報項目コンボボックスです。
     */
    private BaseComboBox sknkomokuCmbbx = null;

    /**
     * ビル検索ボタンです。
     */
    private BaseButton billSearchBtn = null;

    /**
     * 入力履歴ボタンです。
     */
    private BaseButton inputHistoryBtn = null;

    /**
     * バーコード番号検索ボタンです。
     */
    private BaseButton barcodeNumSearchBtn = null;

    /**
     * 実行ボタンです。
     */
    private BaseButton executeBtn = null;

    /**
     * 閉じるボタンです。
     */
    private BaseButton closeBtn = null;

    /**
     * ダイアログです。
     */
    private BaseDialog dialog = null;

    /**
     * テーブル 1 です。
     */
    private BaseTable table1 = null;

    /**
     * テーブル 2 です。
     */
    private BaseTable table2 = null;

    /**
     * 設備群コンボボックス選択項目です。
     */
    private String setubignSelectingCd = null;

    /**
     * 設置フロアコンボボックス選択項目です。
     */
    private String floorSelectingCd = null;

    /**
     * 資産管理会社コンボボックス選択項目です。
     */
    private String sisnkaiSelectingCd = null;

    /**
     * 設備情報電文です。
     */
    private EquipInfoRsltMsgBO equipInfoRsltMsgBO = null;

    /**
     * 試験項目コンボボックスのデータ保持リストです。
     */
    private ArrayList sknkomokuData = null;

    /**
     * 試験項目コンボボックスのデータマップです。
     */
    private Map sknkomokuMap = null;

    /**
     * 設備群コンボボックスのデータマップです。
     */
    private Map setubignMap = null;

    /**
     * 設置フロアコンボボックスのデータマップです。
     */
    private Map floorMap = null;

    /**
     * 資産管理会社コンボボックスのデータマップです。
     */
    private Map sisnkaiMap = null;

    /**
     * ビル検索引渡し画面パラメータです。
     */
    private BilSrchCP bilSrchCP = null;

    /**
     * 運転状態情報設定画面受取パラメータです。
     */
    private OpeStatInfoCP opeStatInfoSetupCP = null;

    /**
     * 運転状態情報表示画面引渡パラメータです。
     */
    private OpeStatInfoCP opeStatInfoDispCP = null;

    /**
     * 監視装置ＩＤ（入力履歴ファイル）です。
     */
    private String inputHisSotiId = null;

    /**
     * 設備群ＣＤ（入力履歴ファイル）です。
     */
    private String inputHisSetubignCd = null;

    /**
     * 設置フロアＣＤ（入力履歴ファイル）です。
     */
    private String inputHisFloorCd = null;

    /**
     * 資産管理会社ＣＤ（入力履歴ファイル）です。
     */
    private String inputHisSisnkaiCd = null;

    /**
     * 処理番号（入力履歴ファイル）です。
     */
    private String inputHisShoriNo = null;

    /**
     * 画面消去フラグです。
     */
    private boolean scrFlg = false;

    /**
     * 入力履歴ファイル出力エラーフラグです。
     */
    private boolean fileOutputErrorFlg = false;

    //CWK2-0050MA 追加開始
    /**
     * ビル検索画面です。
     */
    private BilSrchCL bilSrchCL = null;
    //CWK2-0050MA 追加終了

    //IV-V1-2-1 追加開始
    /**
     * 運転状態情報設定テーブル用スクロールペインです。
     */
    private JScrollPane sPane;
    
    /**
     * 運転状態情報設定ヘッダテーブルです。
     */
    private BaseTable headerTable = null;

    /**
     * スクロールバーの幅です。
     */
    private static final int WIDTH_SCROLL_BAR = 18;

    /**
     * 行列の境界値です。
     */
    private static final int ROW_COLUMN_ERROR = -999;
    //IV-V1-2-1 追加終了


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public OpeStatInfoSetupCL() {

        super(true);
        initialize();
    }


    /**
     * <p>[概 要] 運転状態情報設定画面の初期処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void initialize() {

        // タイトルを設定
        this.setTitle(FUNCTION_NAME);

        // 機能ＩＤを設定
        this.setFunctionId(FUNCTION_ID);

        // 位置とサイズを設定
        //this.setBounds(ClientUtil.getKeepRectangle(FUNCTION_ID, 1000, 632));
        //this.setBounds(ClientUtil.getKeepRectangle(FUNCTION_ID, 1000 + GraphicsUtil.WINDOW_MARGIN_LEFT
        //     + GraphicsUtil.WINDOW_MARGIN_RIGHT, 632 + GraphicsUtil.WINDOW_MARGIN_TOP + GraphicsUtil.WINDOW_MARGIN_BOTTOM));
        this.setBounds(ClientUtil.getKeepRectangle(FUNCTION_ID, 1009 + GraphicsUtil.WINDOW_MARGIN_LEFT
             + GraphicsUtil.WINDOW_MARGIN_RIGHT, 640 + GraphicsUtil.WINDOW_MARGIN_TOP + GraphicsUtil.WINDOW_MARGIN_BOTTOM));

        // ラジオボタングループを生成
        //IV-V1-2-1 削除行
        //this.btnGroup = new ButtonGroup();

        // メインパネルをコンテンツに設定
        this.setContentPane(getMainPanel());

        // ビルラジオボタンの選択（デフォルト）
        this.billRadSelection();

        // フォーカスオーダの設定
        this.setFocusOrder();

    }


    /**
     * <p>[概 要] 運転状態情報設定画面の初期処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public void displayOpeStatInfoSetup() {

        // ビル設備情報要求電文項目
        List billEquipReqList = new ArrayList();

        // 東西ＯＰＣ識別ＣＤをセット
        billEquipReqList.add(new Integer(opeStatInfoSetupCP.getOpcSbtCd()));
        // ビルＩＤをセット
        billEquipReqList.add(opeStatInfoSetupCP.getBillId());

        // 設備情報取得処理を非同期で行うスレッド
        OpeStatInfoSetupEventThread thrd = new OpeStatInfoSetupEventThread(this,
                        billEquipReqList,
                        OpeStatInfoSetupEventThread.EVENTID_OTHERSCRSTART);
        thrd.start();
    }


    /**
     * <p>[概 要] フォーカスオーダを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void setFocusOrder() {

        BaseFocusTraversalPolicy order = new BaseFocusTraversalPolicy();
        order.addOrderComponent(billSearchBtn);
        order.addOrderComponent(inputHistoryBtn);
        order.addOrderComponent(barcodeNumRadBtn);
        order.addOrderComponent(barcodeNumtxtFld);
        order.addOrderComponent(barcodeNumSearchBtn);
        order.addOrderComponent(setubignCmbbx);
        order.addOrderComponent(floorCmbbx);
        order.addOrderComponent(sisnkaiCmbbx);
        order.addOrderComponent(sknkomokuCmbbx);
        order.addOrderComponent(executeBtn);
        order.addOrderComponent(closeBtn);
        order.addOrderComponent(billRadBtn);
        super.setFocusTraversalPolicy(order);
    }


    /**
     * <p>[概 要] メインパネルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return BasePanel メインパネル
     */
    private BasePanel getMainPanel() {

        if (mainPanel == null) {
            // メインパネル
            mainPanel = new BasePanel();
            mainPanel.setLayout(null);
            // サブパネル
            mainPanel.add(getBillSubPanel(), null);
            mainPanel.add(getSetubiSelectSubPanel(), null);
            // テーブル
            //IV-V1-2-1 削除開始
            //mainPanel.add(getTable1(), null);
            //mainPanel.add(getTable2(), null);
            //IV-V1-2-1 削除終了
            //IV-V1-2-1 追加開始
            //テーブル用のスクロールペインを生成
            sPane = new JScrollPane(JScrollPane.VERTICAL_SCROLLBAR_ALWAYS, JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);
            sPane.setLocation(86,211);
            sPane.setSize(859 + WIDTH_SCROLL_BAR,338);
            sPane.setViewport(new JViewport());
            sPane.getViewport().setBackground(BaseColorConstants.BACK_WIDGETS);
            sPane.setBorder(new LineBorder(Color.BLACK,0));
            sPane.setVisible(true);

            //ヘッダーテーブル作成
            headerTable = createHeaderTable();
            headerTable.setLocation(86,169);
            
            //ヘッダーテーブル用のスクロールペインを生成
            JScrollPane sPaneHeader = new JScrollPane(JScrollPane.VERTICAL_SCROLLBAR_NEVER, JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);
            sPaneHeader.setLocation(86,169);
            sPaneHeader.setSize(859 + WIDTH_SCROLL_BAR,42);
            sPaneHeader.setViewportView(headerTable);
            sPaneHeader.getViewport().setBackground(BaseColorConstants.BACK_WIDGETS);
            sPaneHeader.setBorder(new LineBorder(Color.BLACK,0));
            sPaneHeader.setVisible(true);
            mainPanel.add(sPaneHeader,null);

            //テーブルを作成
            getTable1().setLocation(86,211);
            getTable2().setLocation(86,211);
            mainPanel.add(sPane,null);
            //IV-V1-2-1 追加終了

            // ラベル
            mainPanel.add(getSknkomokuLbl(), null);
            // テキストフィールド
            mainPanel.add(getBarcodeNumtxtFld(), null);
            // コンボボックス
            mainPanel.add(getSknkomokuCmbbx(), null);
            // ボタン
            mainPanel.add(getBillSearchBtn(), null);
            mainPanel.add(getInputHistoryBtn(), null);
            mainPanel.add(getBarcodeNumSearchBtn(), null);
            mainPanel.add(getExecuteBtn(), null);
            mainPanel.add(getCloseBtn(), null);
            // ラジオボタン
            mainPanel.add(getBillRadBtn(), null);
            mainPanel.add(getBarcodeNumRadBtn(), null);
        }
        return mainPanel;
    }


    /**
     * <p>[概 要] サブパネル（ビル）を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return BasePanel サブパネル（ビル）
     */
    private BasePanel getBillSubPanel() {

        if (billSubPanel == null) {
            // サブパネル（ビル）
            billSubPanel = new BasePanel();
            billSubPanel.setBounds(16, 45, 824, 53);
            billSubPanel.setLayout(null);
            billSubPanel.setBorder(new BaseTitledBorder("ビル"));
            // ラベル
            billSubPanel.add(getSitenLbl(), null);
            billSubPanel.add(getEigyoLbl(), null);
            billSubPanel.add(getScLbl(), null);
            billSubPanel.add(getBillLbl(), null);
            // テキストフィールド
            billSubPanel.add(getSitenNmtxtFld(), null);
            billSubPanel.add(getEigyoNmtxtFld(), null);
            billSubPanel.add(getScNmtxtFld(), null);
            billSubPanel.add(getBillNmtxtFld(), null);
        }
        return billSubPanel;
    }


    /**
     * <p>[概 要] サブパネル（設備選択）を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return BasePanel サブパネル（設備選択）
     */
    private BasePanel getSetubiSelectSubPanel() {

        if (setubiSelectSubPanel == null) {
            // サブパネル（設備選択）
            setubiSelectSubPanel = new BasePanel();
            setubiSelectSubPanel.setBounds(16, 105, 965, 53);
            setubiSelectSubPanel.setLayout(null);
            setubiSelectSubPanel.setBorder(new BaseTitledBorder("設備選択"));
            // ラベル
            setubiSelectSubPanel.add(getSetubignLbl(), null);
            setubiSelectSubPanel.add(getFloorLbl(), null);
            setubiSelectSubPanel.add(getSisnkaiLbl(), null);
            // コンボボックス
            setubiSelectSubPanel.add(getSetubignCmbbx(), null);
            setubiSelectSubPanel.add(getFloorCmbbx(), null);
            setubiSelectSubPanel.add(getSisnkaiCmbbx(), null);
        }
        return setubiSelectSubPanel;
    }


    /**
     * <p>[概 要] エリアラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return BaseLabel エリアラベル
     */
    private BaseLabel getSitenLbl() {

        if (sitenLbl == null) {
            sitenLbl = new BaseLabel();
            sitenLbl.setLocation(13, 15);
            sitenLbl.setSize(56, 25);
            sitenLbl.setText("エリア：");
        }
        return sitenLbl;
    }


    /**
     * <p>[概 要] 県域ラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return BaseLabel 県域ラベル
     */
    private BaseLabel getEigyoLbl() {

        if (eigyoLbl == null) {
            eigyoLbl = new BaseLabel();
            eigyoLbl.setLocation(180, 15);
            eigyoLbl.setSize(46, 25);
            eigyoLbl.setText("県域：");
        }
        return eigyoLbl;
    }


    /**
     * <p>[概 要] サービスセンタラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return BaseLabel サービスセンタラベル
     */
    private BaseLabel getScLbl() {

        if (scLbl == null) {
            scLbl = new BaseLabel();
            scLbl.setLocation(337, 15);
            scLbl.setSize(109, 25);
            scLbl.setText("サービスセンタ：");
        }
        return scLbl;
    }


    /**
     * <p>[概 要] ビルラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return BaseLabel ビルラベル
     */
    private BaseLabel getBillLbl() {

        if (billLbl == null) {
            billLbl = new BaseLabel();
            billLbl.setLocation(596, 15);
            billLbl.setSize(46, 25);
            billLbl.setText("ビル：");
        }
        return billLbl;
    }


    /**
     * <p>[概 要] 設備群ラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return BaseLabel 設備群ラベル
     */
    private BaseLabel getSetubignLbl() {

        if (setubignLbl == null) {
            setubignLbl = new BaseLabel();
            setubignLbl.setLocation(13, 15);
            setubignLbl.setSize(56, 25);
            setubignLbl.setText("設備群：");
        }
        return setubignLbl;
    }


    /**
     * <p>[概 要] 設置フロアラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return BaseLabel 設置フロアラベル
     */
    private BaseLabel getFloorLbl() {

        if (floorLbl == null) {
            floorLbl = new BaseLabel();
            floorLbl.setLocation(377, 15);
            floorLbl.setSize(83, 25);
            floorLbl.setText("フロア：");
        }
        return floorLbl;
    }


    /**
     * <p>[概 要] 資産管理会社ラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return BaseLabel 資産管理会社ラベル
     */
    private BaseLabel getSisnkaiLbl() {

        if (sisnkaiLbl == null) {
            sisnkaiLbl = new BaseLabel();
            sisnkaiLbl.setLocation(576, 15);
            sisnkaiLbl.setSize(96, 25);
            sisnkaiLbl.setText("資産管理会社：");
        }
        return sisnkaiLbl;
    }


    /**
     * <p>[概 要] 運転状態情報項目ラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return BaseLabel 運転状態情報項目ラベル
     */
    private BaseLabel getSknkomokuLbl() {

        if (sknkomokuLbl == null) {
            sknkomokuLbl = new BaseLabel();
            sknkomokuLbl.setLocation(28, 563);
            sknkomokuLbl.setSize(123, 25);
            sknkomokuLbl.setText("運転状態情報項目：");
        }
        return sknkomokuLbl;
    }


    /**
     * <p>[概 要] バーコード番号検索テキストフィールドを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return BaseTextInputField バーコード番号テキストフィールド
     */
    private BaseTextField getBarcodeNumtxtFld() {

        if (barcodeNumtxtFld == null) {
            barcodeNumtxtFld = new BaseTextField();
            barcodeNumtxtFld.setLocation(482, 12);
            barcodeNumtxtFld.setSize(100, 25);
            barcodeNumtxtFld.setAlphaNumericLimitLen(10);
        }
        return barcodeNumtxtFld;
    }


    /**
     * <p>[概 要] エリアテキストフィールドを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return BaseTextField エリアテキストフィールド
     */
    private BaseTextField getSitenNmtxtFld() {

        if (sitenNmtxtFld == null) {
            sitenNmtxtFld = new BaseTextField();
            sitenNmtxtFld.setLocation(70, 16);
            sitenNmtxtFld.setSize(90, 25);
            sitenNmtxtFld.setEditable(false);
            sitenNmtxtFld.setLimitLen(100, false);
        }
        return sitenNmtxtFld;
    }


    /**
     * <p>[概 要] 県域テキストフィールドを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return BaseTextField 県域テキストフィールド
     */
    private BaseTextField getEigyoNmtxtFld() {

        if (eigyoNmtxtFld == null) {
            eigyoNmtxtFld = new BaseTextField();
            eigyoNmtxtFld.setLocation(225, 16);
            eigyoNmtxtFld.setSize(90, 25);
            eigyoNmtxtFld.setEditable(false);
            eigyoNmtxtFld.setLimitLen(100, false);
        }
        return eigyoNmtxtFld;
    }


    /**
     * <p>[概 要] サービスセンタテキストフィールドを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return BaseTextField サービスセンタテキストフィールド
     */
    private BaseTextField getScNmtxtFld() {

        if (scNmtxtFld == null) {
            scNmtxtFld = new BaseTextField();
            scNmtxtFld.setLocation(441, 16);
            scNmtxtFld.setSize(137, 25);
            scNmtxtFld.setEditable(false);
            scNmtxtFld.setLimitLen(100, false);
        }
        return scNmtxtFld;
    }


    /**
     * <p>[概 要] ビルテキストフィールドを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return BaseTextField ビルテキストフィールド
     */
    private BaseTextField getBillNmtxtFld() {

        if (billNmtxtFld == null) {
            billNmtxtFld = new BaseTextField();
            billNmtxtFld.setLocation(641, 16);
            billNmtxtFld.setSize(167, 25);
            billNmtxtFld.setEditable(false);
            billNmtxtFld.setLimitLen(100, false);
        }
        return billNmtxtFld;
    }


    /**
     * <p>[概 要] ビル検索ラジオボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return BaseRadioButton ビル検索ラジオボタン
     */
    private BaseRadioButton getBillRadBtn() {

        if (billRadBtn == null) {
            billRadBtn = new BaseRadioButton("ビル検索");
            //IV-V1-2-1 削除行
            //btnGroup.add(billRadBtn);
            billRadBtn.setLocation(18, 12);
            billRadBtn.setSize(85, 25);
            billRadBtn.setOpaque(false);
            billRadBtn.addActionListener(new ActionListener() {

                public void actionPerformed(ActionEvent e) {

                    billRadSelection();
                }
            });
        }
        return billRadBtn;
    }


    /**
     * <p>[概 要] バーコード番号検索ラジオボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return BaseRadioButton バーコード番号検索ラジオボタン
     */
    private BaseRadioButton getBarcodeNumRadBtn() {

        if (barcodeNumRadBtn == null) {
            barcodeNumRadBtn = new BaseRadioButton("バーコード番号検索");
            barcodeNumRadBtn.setRequestFocusEnabled(true);
            //IV-V1-2-1 削除行
            //btnGroup.add(barcodeNumRadBtn);
            barcodeNumRadBtn.setLocation(335, 12);
            barcodeNumRadBtn.setSize(147, 25);
            barcodeNumRadBtn.setOpaque(false);
            barcodeNumRadBtn.addActionListener(new ActionListener() {

                public void actionPerformed(ActionEvent e) {

                    barcodeNumRadBtnActnPerformed(e);
                }
            });
        }
        return barcodeNumRadBtn;
    }


    /**
     * <p>[概 要] 設備群コンボボックスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return BaseComboBox 設備群コンボボックス
     */
    private BaseComboBox getSetubignCmbbx() {

        if (setubignCmbbx == null) {
            setubignCmbbx = new BaseComboBox();
            setubignMap = new HashMap();
            setubignSelectingCd = "";
            setubignCmbbx.setBounds(70, 16, 280, 25);
            setubignCmbbx.setEnabled(false);
            setubignCmbbx.addItemListener(new ItemListener() {

                public void itemStateChanged(ItemEvent e) {

                    setubiCmbbxActnPerformed(e);
                }
            });
        }
        return setubignCmbbx;
    }


    /**
     * <p>[概 要] 設置フロアコンボボックスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return BaseComboBox 設置フロアコンボボックス
     */
    private BaseComboBox getFloorCmbbx() {

        if (floorCmbbx == null) {
            floorCmbbx = new BaseComboBox();
            floorMap = new HashMap();
            floorSelectingCd = "";
            floorCmbbx.setBounds(435, 16, 114, 25);
            floorCmbbx.setEnabled(false);
            floorCmbbx.addItemListener(new ItemListener() {

                public void itemStateChanged(ItemEvent e) {

                    floorCmbbxActnPerformed(e);
                }
            });
        }
        return floorCmbbx;
    }


    /**
     * <p>[概 要] 資産管理会社コンボボックスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return BaseComboBox 資産管理会社コンボボックス
     */
    private BaseComboBox getSisnkaiCmbbx() {

        if (sisnkaiCmbbx == null) {
            sisnkaiCmbbx = new BaseComboBox();
            sisnkaiMap = new HashMap();
            sisnkaiSelectingCd = "";
            sisnkaiCmbbx.setBounds(670, 16, 280, 25);
            sisnkaiCmbbx.setEnabled(false);
            sisnkaiCmbbx.addItemListener(new ItemListener() {

                public void itemStateChanged(ItemEvent e) {

                    sisnkaiCmbbxActnPerformed(e);
                }
            });

        }
        return sisnkaiCmbbx;
    }


    /**
     * <p>[概 要] 運転状態情報項目コンボボックスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return BaseComboBox 運転状態情報項目フロアコンボボックス
     */
    private BaseComboBox getSknkomokuCmbbx() {

        if (sknkomokuCmbbx == null) {
            sknkomokuCmbbx = new BaseComboBox();
            sknkomokuData = new ArrayList();
            sknkomokuMap = new HashMap();
            sknkomokuCmbbx.setBounds(148, 565, 280, 25);
            sknkomokuCmbbx.setEnabled(false);
        }
        return sknkomokuCmbbx;
    }


    /**
     * <p>[概 要] 画面消去フラグを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newScrFlg 画面消去フラグ
     */
    void setScrFlg(boolean newScrFlg) {

        this.scrFlg = newScrFlg;
    }

    /**
     * <p>[概 要] 画面「運転状態情報設定」をダブルバッファリングで画面の更新を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param rslt 結果電文
     * @param eventId イベントＩＤ
     */
    void updateByDoubleBuffering(ICsMessage rslt, final int eventId) {

        final BaseTable visibleTable = this.getVisibleTable();
        final BaseTable hiddenTable = this.getHiddenTable();
        //IV-V1-2-1 追加行
        sPane.setViewportView(hiddenTable);
        final EquipInfoRsltMsgBO tempEquipInfoRsltMsgBO = (EquipInfoRsltMsgBO) rslt;

        // テーブル
        int equipCnt = tempEquipInfoRsltMsgBO.getEquipCnt();
        List[] equipInfo = tempEquipInfoRsltMsgBO.getEquipInfo();

        final ArrayList temp = new ArrayList(equipCnt);
        for (int i = 0; i < equipCnt; i++) {
            // テーブルの行情報を作成
            BaseTableRowGroup group = createTableRow(equipInfo[i]);
            temp.add(group);
        }
        hiddenTable.addTableRowGroups(temp);
        try {
            SwingUtilities.invokeAndWait(new Runnable() {

                public void run() {
                    visibleTable.setVisible(false);
                    hiddenTable.setVisible(true);
                    equipInfoRsltMsgBO = tempEquipInfoRsltMsgBO;
                    // エリアの設定
                    String fldSitenNm = equipInfoRsltMsgBO.getSitenNm();
                    fldSitenNm = StringUtil.toEmptyString(fldSitenNm);
                    sitenNmtxtFld.setText(fldSitenNm);

                    // 県域の設定
                    String fldEigyoNm = equipInfoRsltMsgBO.getEigyoNm();
                    fldEigyoNm = StringUtil.toEmptyString(fldEigyoNm);
                    eigyoNmtxtFld.setText(fldEigyoNm);

                    // サービスセンタの設定
                    String fldScNm = equipInfoRsltMsgBO.getScNm();
                    fldScNm = StringUtil.toEmptyString(fldScNm);
                    scNmtxtFld.setText(fldScNm);

                    // ビルテキストフィールドの設定
                    String fldBillNm = equipInfoRsltMsgBO.getBillNm();
                    fldBillNm = StringUtil.toEmptyString(fldBillNm);
                    int fldBillRankCd = equipInfoRsltMsgBO.getBillRankCd();
                    String fldBillRankNm = equipInfoRsltMsgBO.getBillRankNm();
                    setBillTextFld(fldBillRankCd, fldBillRankNm, fldBillNm);

                    // ビルツールチップテキストの設定
                    String fldBillKNm = equipInfoRsltMsgBO.getBillKNm();
                    String fldSisnkaiNm = equipInfoRsltMsgBO.getSisnkaiNm();
                    setBillToolTipText(fldBillKNm, fldSisnkaiNm);

                    if (bilSrchCP == null) {
                        // ビル検索画面引渡しパラメータを生成
                        bilSrchCP = new BilSrchCP();
                    }
                    // ビル検索画面引渡しパラメータの設定
                    bilSrchCP.setSitenCd(equipInfoRsltMsgBO.getSitenCd()); // ブロック支店ＣＤ
                    bilSrchCP.setSitenNm(equipInfoRsltMsgBO.getSitenNm()); // ブロック支店名称
                    bilSrchCP.setEigyoCd(equipInfoRsltMsgBO.getEigyoCd()); // 県域支店ＣＤ
                    bilSrchCP.setEigyoNm(equipInfoRsltMsgBO.getEigyoNm()); // 県域支店名称
                    bilSrchCP.setScCd(equipInfoRsltMsgBO.getScCd()); // サービスセンタＣＤ
                    bilSrchCP.setScNm(equipInfoRsltMsgBO.getScNm()); // サービスセンタ名称
                    //v2_2-49 削除開始
                    //bilSrchCP.setSisnkaiCd(equipInfoRsltMsgBO.getSisnkaiCd()); // 資産管理会社ＣＤ
                    //bilSrchCP.setSisnkaiNm(equipInfoRsltMsgBO.getSisnkaiNm()); // 資産管理会社名称
                    //bilSrchCP.setBillId(equipInfoRsltMsgBO.getBillId()); // ビルＩＤ
                    //bilSrchCP.setBillNm(equipInfoRsltMsgBO.getBillNm()); // ビル名称
                    //v2_2-49 削除終了

                    // 設備群コンボボックス
                    int setubiCnt = equipInfoRsltMsgBO.getEquipListCnt();
                    String setubignCd = null;
                    String setubignNm = null;
                    // コンボボックスに値をセット
                    setubignCmbbx.addBaseComboBoxItem(new BaseComboBoxItem("", ""));
                    for (int i = 0; i < setubiCnt; i++) {
                        setubignCd = ((Integer) (equipInfoRsltMsgBO.getEquipListInfo()[i]).get(0)).toString();
                        setubignNm = (String) ((equipInfoRsltMsgBO.getEquipListInfo()[i]).get(1));
                        BaseComboBoxItem cmbbxItem = new BaseComboBoxItem(setubignNm, setubignCd);
                        setubignCmbbx.addBaseComboBoxItem(cmbbxItem);
                        setubignMap.put(setubignCd, cmbbxItem);
                    }
                    setubignCmbbx.setEnabled(true);

                    // 設置フロアコンボボックス
                    int floorCnt = equipInfoRsltMsgBO.getFloorListCnt();
                    String floorCd = null;
                    String floorNm = null;
                    // コンボボックスに値をセット
                    floorCmbbx.addBaseComboBoxItem(new BaseComboBoxItem("", ""));
                    for (int i = 0; i < floorCnt; i++) {
                        floorCd = ((Integer) (equipInfoRsltMsgBO.getFloorListInfo()[i]).get(0)).toString();
                        floorNm = (String) ((equipInfoRsltMsgBO.getFloorListInfo()[i]).get(1));
                        BaseComboBoxItem cmbbxItem = new BaseComboBoxItem(floorNm, floorCd);
                        floorCmbbx.addBaseComboBoxItem(cmbbxItem);
                        floorMap.put(floorCd, cmbbxItem);
                    }
                    floorCmbbx.setEnabled(true);

                    // 資産管理会社コンボボックス
                    int sisnkaiCnt = equipInfoRsltMsgBO.getSisnkaiListCnt();
                    String sisnkaiCd = null;
                    String sisnkaiNm = null;
                    // コンボボックスに値をセット
                    sisnkaiCmbbx.addBaseComboBoxItem(new BaseComboBoxItem("", ""));
                    for (int i = 0; i < sisnkaiCnt; i++) {
                        sisnkaiCd = ((Integer) (equipInfoRsltMsgBO.getSisnkaiListInfo()[i]).get(0)).toString();
                        sisnkaiNm = (String) ((equipInfoRsltMsgBO.getSisnkaiListInfo()[i]).get(1));
                        BaseComboBoxItem cmbbxItem = new BaseComboBoxItem(sisnkaiNm, sisnkaiCd);
                        sisnkaiCmbbx.addBaseComboBoxItem(cmbbxItem);
                        sisnkaiMap.put(sisnkaiCd, cmbbxItem);
                    }
                    sisnkaiCmbbx.setEnabled(true);

                    // 運転状態情報項目コンボボックス
                    int sknkomokuCnt = equipInfoRsltMsgBO.getOpeStatCnt();
                    for (int i = 0; i < sknkomokuCnt; i++) {
                        sknkomokuData.add((equipInfoRsltMsgBO.getOpeStatInfo())[i]);
                    }



                    // 入力履歴ファイル押下イベントの場合
                    if (eventId == OpeStatInfoSetupEventThread.EVENTID_INPUTHISTORYBTNPUSH) {
                        executeEditFromFile();

                        // 他画面から起動された場合
                    } else if (eventId == OpeStatInfoSetupEventThread.EVENTID_OTHERSCRSTART) {
                        // 運転状態情報設定画面受取パラメータ・監視装置ＩＤ
                        final String sotId = opeStatInfoSetupCP.getSotiId();

                        List selection = hiddenTable.findTableRowGroup(new IBaseTableRowGroupFinder() {

                            public boolean isTargetRowGroup(IBaseTableRowGroup rowGroup) {

                                if (rowGroup != null && rowGroup instanceof OpeStatInfoSetupTableRow) {
                                    OpeStatInfoSetupTableRow row = (OpeStatInfoSetupTableRow) rowGroup;
                                    return row.getEquipInfo().get(0).equals(sotId);
                                }
                                return false;
                            }
                        });

                        if (0 < selection.size()) {
                            OpeStatInfoSetupTableRow selectedRow = (OpeStatInfoSetupTableRow) selection.get(0);
                            hiddenTable.setSelection(selectedRow);
                            List equipInfoTmp = selectedRow.getEquipInfo();

                            // 運転状態情報項目コンボボックスの初期化
                            if (sknkomokuCmbbx.getItemCount() > 0) {
                                sknkomokuCmbbx.removeAllBaseComboBoxItem();
                            }

                            String listSotiId = (String) equipInfoTmp.get(0);
                            int setubiIF = ((Integer) equipInfoTmp.get(2)).intValue();

                            // 選択装置に試験項目が存在する場合
                            if (listSotiId != null && !listSotiId.equals("")) {
                                if (setubiIF == SotiIfCdConstants.SNMP) {
                                    // 設備Ｉ／Ｆ種別が"ＳＮＭＰ装置"の場合

                                    sknkomokuCmbbx.addBaseComboBoxItem(new BaseComboBoxItem("全項目", "00"));

                                } else {
                                    // 設備Ｉ／Ｆ種別が"ＳＮＭＰ装置"以外の場合

                                    List sknkomokuList = null;
                                    String sknkomokuSotiId = null;
                                    String shoriNo = null;
                                    String sknkomokuNm = null;
                                    List shoriNoList = new ArrayList();
                                    // 選択装置に関する情報を運転状態情報項目コンボボックスに格納
                                    for (int j = 0; j < sknkomokuData.size(); j++) {
                                        sknkomokuList = (List) sknkomokuData.get(j);
                                        sknkomokuSotiId = (String) (sknkomokuList.get(0));
                                        if (listSotiId.equals(sknkomokuSotiId)) {
                                            shoriNo = ((String) (sknkomokuList.get(2))).toString();
                                            // 試験項目名称の重複を防止
                                            if (!shoriNoList.contains(shoriNo)) {
                                                shoriNoList.add(shoriNo);
                                                sknkomokuNm = (String) (sknkomokuList.get(1));
                                                BaseComboBoxItem cmbbxItem = new BaseComboBoxItem(
                                                                sknkomokuNm, shoriNo);
                                                sknkomokuCmbbx.addBaseComboBoxItem(cmbbxItem);
                                                sknkomokuMap.put(shoriNo, cmbbxItem);
                                            }
                                        }
                                    }
                                }
                                sknkomokuCmbbx.setEnabled(true);
                                executeBtn.setEnabled(true);

                            } else {
                                sknkomokuCmbbx.setEnabled(false);
                                executeBtn.setEnabled(false);
                            }
                        }
                    }
                    //IV-V1-2-1 追加開始
                    hiddenTable.setVisible(true);
                    visibleTable.setVisible(false);
                    hiddenTable.setBounds(0, 0, 859, 338);
                    //visibleTable.setBounds(0, 0, 859, 338);
                    sPane.setViewportView(hiddenTable);
                    //IV-V1-2-1 追加終了
                    visibleTable.removeAllData();
                }
            });
        } catch (InterruptedException e) {
        } catch (InvocationTargetException e) {
        }

    }
    /**
     * <p>[概 要] 設備情報テーブル 1 を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return BaseTable  設備情報テーブル 1
     */
    private BaseTable getTable1() {

        if (table1 == null) {
            // テーブル生成
            table1 = createTable(this);
            table1.setVisible(true);
        }
        return table1;
    }

    /**
     * <p>[概 要] 設備情報テーブル 2 を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return BaseTable  設備情報テーブル 2
     */
    private BaseTable getTable2() {

        if (table2 == null) {
            // テーブル生成
            table2 = createTable(this);
            table2.setVisible(false);
        }
        return table2;
    }

    /**
     * <p>[概 要] 表示中の設備情報テーブルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 設備情報テーブル
     */
    BaseTable getVisibleTable() {
        if (table1.isVisible()) {
            return table1;
        } else {
            return table2;
        }
    }

    /**
     * <p>[概 要] 非表示中の設備情報テーブルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 設備情報テーブル
     */
    BaseTable getHiddenTable() {
        if (table1.isVisible()) {
            return table2;
        } else {
            return table1;
        }
    }


    //IV-V1-2-1 追加開始
    /**
     * <p>[概 要] 設備情報ヘッダテーブルを作成しそれを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newOpeStatInfoSetupCL 運転状態情報設定画面
     * @return 設備情報ヘッダテーブル
     */
    private static BaseTable createHeaderTable() {
        // テーブル生成
        BaseTableDataModel model = new BaseTableDataModel();
        BaseTable table = new BaseTable(model, HEADER_COLUMN_WIDTH);

        // ２行のテーブルヘッダーをマージするためのテーブルグループ
        BaseTableRowGroup columnHeader = new BaseTableRowGroup(TABLE_COLUMN_SIZE, 2,
                       0);

        // テーブルヘッダー初期化
        BaseTableRow tablerow = null;
        // セルスタイル初期化
        BaseCellStyle cellStyle = null;
        // ボーダーサイド初期化
        MyBevelBorder cellBorder = null;
        // テーブルヘッダー生成
        tablerow = new BaseTableRow(TABLE_COLUMN_SIZE);
        for (int j = 0; j < TABLE_COLUMN_SIZE; j++) {
            // テーブルヘッダーに値を設定
            tablerow.setValueAt(TABLE_HEADER_STRINGS[j], j);

            // セルスタイル生成
            cellStyle = new BaseCellStyle();

            // セル編集を不可に設定
            cellStyle.setEditable(false);

            // ボーダーサイドを設定
            cellBorder = new MyBevelBorder(BevelBorder.RAISED, true,
                true, true, true);

            cellStyle.setBorder(cellBorder);

            // セルの水平位置を右側に設定
            cellStyle.setHorizontalAlignment(JLabel.CENTER);
            // セルの垂直位置を中央に設定
            cellStyle.setVerticalAlignment(JLabel.CENTER);
            // 背景色を設定
            cellStyle.setBackground((Color)BaseColorConstants.BACK_TABLE_COLUMN);
            // セルスタイルの反映
            tablerow.setCellStyleAt(cellStyle, j);
            //IV-V1-2-1 追加開始
            //セルの非表示設定
            if(j == 0 || j == 1 || j == 4 || j == 5 || j == 7 || j == 9) {
                TableColumn column = table.getColumnModel().getColumn(j);
                column.setMinWidth(0);
                column.setMaxWidth(0);
                column.setPreferredWidth(0);
            }
            //IV-V1-2-1 追加終了
        }
        columnHeader.addTableRow(tablerow);

        // カラムヘッダをテーブルへ追加
        table.addTableRowGroup(columnHeader);
        // 高さを設定
        table.setRowHeight(42);
        table.setBounds(0, 0, 859, 38);
        
        return table;
    }
    //IV-V1-2-1 追加終了

    /**
     * <p>[概 要] 設備情報テーブルを作成しそれを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newOpeStatInfoSetupCL 運転状態情報設定画面
     * @return 設備情報テーブル
     */
    private static BaseTable createTable(OpeStatInfoSetupCL newOpeStatInfoSetupCL) {
        // テーブル生成
        //IV-V1-2-1 追加行
        BaseTableDataModel model = new BaseTableDataModel();
        //IV-V1-2-1 修正行
        //BaseTable table = new BaseTable();
        BaseTable table = new BaseTable(model, COLUMN_WIDTH);

        // IV-V1-2-1 削除開始
        // セル情報を設定
        //table.getCellAreaHandler().setTableCellInfo(new BaseTableCellInfo());
        // テーブルヘッダー情報
        //String[] tableHeader = {"監視装置ＩＤ", "設置フロアＣＤ", "フロア", "設備・号器", "号器",
        //                "資産管理会社ＣＤ", "資産管理会社", "設備群ＣＤ", "設備群", "設備Ｉ／Ｆ種別"};

        // テーブルヘッダー列幅
        //int[] columnWidth = {0, 0, 76, 195, 40, 0, 274, 0, 274, 0};

        // ２行のテーブルヘッダーをマージするためのテーブルグループ
        //BaseTableRowGroup columnHeader = new BaseTableRowGroup(TABLE_COLUMN_SIZE, 2,
        //                0);

        // テーブルヘッダー初期化
        //BaseTableRow tablerow = null;
        // セルスタイル初期化
        //BaseCellStyle cellStyle = null;
        // ボーダーサイド初期化
        //int cellBorderSide = 0;
        //for (int i = 0; i < 2; i++) {
            // テーブルヘッダー生成
        //    tablerow = new BaseTableRow(TABLE_COLUMN_SIZE);
        //    for (int j = 0; j < TABLE_COLUMN_SIZE; j++) {
                // テーブルヘッダーに値を設定
        //        tablerow.setValueAt(tableHeader[j], j);

                // セルスタイル生成
        //        cellStyle = new BaseCellStyle();

                // セル編集を不可に設定
        //        cellStyle.setEditable(false);

                // ボーダーサイドを設定
        //        cellBorderSide = cellBorderSide | JCTableEnum.BORDERSIDE_LEFT
        //                        | JCTableEnum.BORDERSIDE_RIGHT;
        //        cellBorderSide = cellBorderSide | JCTableEnum.BORDERSIDE_TOP
        //                        | JCTableEnum.BORDERSIDE_BOTTOM;

        //        cellStyle.setCellBorderSides(cellBorderSide);

                // セルの水平位置を右側に設定
        //        cellStyle.setHorizontalAlignment(JLabel.CENTER);
                // セルの垂直位置を中央に設定
        //        cellStyle.setVerticalAlignment(JLabel.CENTER);
                // セルスタイルの反映
        //        tablerow.setCellStyleAt(cellStyle, j);
        //    }
        //    columnHeader.addTableRow(tablerow);
        //}
        // カラムヘッダをテーブルへ追加
        //table.setColumnHeader(columnHeader, columnWidth);
        // カラムヘッダのスパン(マージ)を設定
        //for (int i = 0; i < (TABLE_COLUMN_SIZE - 1); i++) {
        //    if (i == 3) {
        //        table.addSpannedRange(new JCCellRange(0, i, 1, i + 1));
        //    } else if (i != 3 && i != 4) {
        //        table.addSpannedRange(new JCCellRange(0, i, 1, i));
        //    }
        //}
        //IV-V1-2-1 削除終了
        //IV-V1-2-1 追加開始
        for (int j = 0; j < TABLE_COLUMN_SIZE; j++) {
            if(j == 0 || j == 1 || j == 5 || j == 7 || j == 9) {
                TableColumn column = table.getColumnModel().getColumn(j);
                column.setMinWidth(0);
                column.setMaxWidth(0);
                column.setPreferredWidth(0);
            }
        }
        // 高さを設定
        table.setRowHeight(21);
        //IV-V1-2-1 追加終了
        //IV-V1-2-1 修正開始
        //table.setBounds(82, 169, 877, 380);
        table.setBounds(0, 42, 859, 338);
        //table.addSelectListener(new SelectListener(newOpeStatInfoSetupCL));
        //IV-V1-2-1 追加開始
        table.addMouseListener(new MouseAdapter() {
            public void mouseReleased(MouseEvent event) {

                if(event.getButton() == MouseEvent.BUTTON1) {
                  newOpeStatInfoSetupCL.mouseLeftClickActnPerformed(event, newOpeStatInfoSetupCL);
                }
            }
        });

        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

        // SelectListenerを生成し、テーブルのListSelectionModelに追加
        SelectListener selectListener = new SelectListener(newOpeStatInfoSetupCL);
        table.getSelectionModel().addListSelectionListener(selectListener);
        //IV-V1-2-1 追加終了
        return table;
    }

    /**
     * <p>[概 要] 選択状態が変更されたことを通知するクラスです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[環 境] JDK 21.0.8, Raspberry 1.4.1, WebLogic 14.1.2</p>
     * <p>Copyright(c) 2005,2027 NTT Anode Energy Corporation. All rights reserved.</p>
     * <p>$Revision: 1.1.1.1 $</p>
     * @author 伊藤 正顕
     * @author 2026/02/28 竹村 昇丸 IV-V1-2-1 変更
     */
    //IV-V1-2-1 修正行
    //private static final class SelectListener extends JCSelectAdapter {
    private static final class SelectListener implements ListSelectionListener {

        /**
         * 履歴情報格納変数です。
         */
        private static final String rcsid = "$Id: OpeStatInfoSetupCL.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

        /**
         * 運転状態情報設定画面です。
         */
        private final OpeStatInfoSetupCL opeStatInfoSetupCL;

        /**
         * <p>[概 要] コンストラクタです。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @param newOpeStatInfoSetupCL 運転状態情報設定画面
         */
        private SelectListener(OpeStatInfoSetupCL newOpeStatInfoSetupCL) {
            opeStatInfoSetupCL = newOpeStatInfoSetupCL;
        }

        /**
         * <p>[概 要] 選択状態の変更処理を行います。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @param event イベント
         */
        //IV-V1-2-1 修正行
        //public void select(JCSelectEvent event) {
        public void select() {

            //IV-V1-2-1 追加開始
            BaseTable table = opeStatInfoSetupCL.getVisibleTable();
            int[] selectedRows = table.getSelectedRows();
            if(1 == selectedRows.length && !(selectedRows[0] % 2 == 0)){
                selectedRows[0] = selectedRows[0] - 1;
            }
            //IV-V1-2-1 追加終了
            boolean sknkomokuCmbbxEnabledFlg = false;
            boolean executeBtnEnabledFlg = false;
            //IV-V1-2-1 削除行
            //BaseTable table = opeStatInfoSetupCL.getVisibleTable();
            //IV-V1-2-1 修正行
            //if (1 == selection.size()) {
            if (1 == selectedRows.length) {
                // 単行選択の場合

                // 運転状態情報項目コンボボックスの初期化
                if (opeStatInfoSetupCL.sknkomokuCmbbx.getItemCount() > 0) {
                    opeStatInfoSetupCL.sknkomokuCmbbx.removeAllBaseComboBoxItem();
                }

                // 選択行の取得
                //IV-V1-2-1 修正開始
                //List list = table.getSelectedTableRowGroup();
                //BaseTableRowGroup tableRowGroup = (BaseTableRowGroup) list.get(0);
                IBaseTableRow tableRowGroup = table.getSelectedTableRowGroup(selectedRows[0]);
                BaseTableRow tableRow = (BaseTableRow) tableRowGroup.getTableRow(0);
                //IV-V1-2-1 修正終了

                // 選択装置の監視装置ＩＤ
                String listSotiId = (String) tableRow.getValueAt(0);
                int setubiIF = ((Integer) tableRow.getValueAt(9)).intValue();

                if (listSotiId != null && !listSotiId.equals("")) {

                    if (setubiIF == SotiIfCdConstants.SNMP) {
                        // 設備Ｉ／Ｆ種別が"ＳＮＭＰ装置"の場合

                        opeStatInfoSetupCL.sknkomokuCmbbx.addBaseComboBoxItem(new BaseComboBoxItem("全項目", "00"));
                        sknkomokuCmbbxEnabledFlg = true;
                        executeBtnEnabledFlg = true;
                    } else {
                        // 設備Ｉ／Ｆ種別が"ＳＮＭＰ装置"以外の場合

                        List sknkomokuList = null;
                        String sknkomokuSotiId = null;
                        String shoriNo = null;
                        String sknkomokuNm = null;

                        List shoriNoList = new ArrayList();
                        // 選択装置に関する情報を運転状態情報項目コンボボックスに格納
                        for (int i = 0; i < opeStatInfoSetupCL.sknkomokuData.size(); i++) {
                            sknkomokuList = (List) opeStatInfoSetupCL.sknkomokuData.get(i);
                            sknkomokuSotiId = (String) (sknkomokuList.get(0));
                            if (listSotiId.equals(sknkomokuSotiId)) {
                                shoriNo = (String) sknkomokuList.get(2);
                                // 試験項目名称の重複を防止
                                if (!shoriNoList.contains(shoriNo)) {
                                    shoriNoList.add(shoriNo);
                                    sknkomokuNm = (String) (sknkomokuList.get(1));
                                    BaseComboBoxItem cmbbxItem = new BaseComboBoxItem(
                                                    sknkomokuNm, shoriNo);
                                    opeStatInfoSetupCL.sknkomokuCmbbx.addBaseComboBoxItem(cmbbxItem);
                                    opeStatInfoSetupCL.sknkomokuMap.put(shoriNo, cmbbxItem);
                                }
                            }
                        }

                        if (shoriNoList.size() > 0) {
                            // 選択装置に対する運転状態情報項目が存在する場合

                            sknkomokuCmbbxEnabledFlg = true;
                            executeBtnEnabledFlg = true;
                        }
                    }
                }
            }

            // コンボボックス、実行ボタン活性制御
            opeStatInfoSetupCL.sknkomokuCmbbx.setEnabled(sknkomokuCmbbxEnabledFlg);
            opeStatInfoSetupCL.executeBtn.setEnabled(executeBtnEnabledFlg);
            if (!sknkomokuCmbbxEnabledFlg && !executeBtnEnabledFlg) {
                // 運転状態情報項目コンボボックスの初期化
                opeStatInfoSetupCL.sknkomokuCmbbx.removeAllBaseComboBoxItem();
            }
        }

        //IV-V1-2-1 追加開始
        @Override
        public void valueChanged(ListSelectionEvent e) {
          if (!e.getValueIsAdjusting()) {
            select();
          }
        }
        //IV-V1-2-1 追加終了
    }


    /**
     * <p>[概 要] ビル検索ボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return BaseButton ビル検索ボタン
     */
    private BaseButton getBillSearchBtn() {

        if (billSearchBtn == null) {
            billSearchBtn = new BaseButton("検索");
            billSearchBtn.setLocation(104, 12);
            billSearchBtn.setSize(90, 25);
            billSearchBtn.addActionListener(new ActionListener() {

                public void actionPerformed(ActionEvent e) {

                    billSearchBtnActnPerformed(e);
                }
            });
        }
        return billSearchBtn;
    }


    /**
     * <p>[概 要] 入力履歴ボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return BaseButton 入力履歴ボタン
     */
    private BaseButton getInputHistoryBtn() {

        if (inputHistoryBtn == null) {
            inputHistoryBtn = new BaseButton("入力履歴");
            inputHistoryBtn.setLocation(204, 12);
            inputHistoryBtn.setSize(100, 25);
            inputHistoryBtn.addActionListener(new ActionListener() {

                public void actionPerformed(ActionEvent e) {

                    inputHistoryBtnActnPerformed(e);
                }
            });

        }
        return inputHistoryBtn;
    }


    /**
     * <p>[概 要] バーコード番号検索ボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return BaseButton バーコード番号検索ボタン
     */
    private BaseButton getBarcodeNumSearchBtn() {

        if (barcodeNumSearchBtn == null) {
            barcodeNumSearchBtn = new BaseButton("検索");
            barcodeNumSearchBtn.setLocation(597, 12);
            barcodeNumSearchBtn.setSize(100, 25);
            barcodeNumSearchBtn.addActionListener(new ActionListener() {

                public void actionPerformed(ActionEvent e) {

                    barcodeNumSearchBtnActnPerformed(e);
                }
            });
        }
        return barcodeNumSearchBtn;
    }


    /**
     * <p>[概 要] 実行ボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return BaseButton 実行ボタン
     */
    private BaseButton getExecuteBtn() {

        if (executeBtn == null) {
            executeBtn = new BaseButton("実行");
            executeBtn.setLocation(443, 565);
            executeBtn.setSize(100, 25);
            executeBtn.setEnabled(false);
            executeBtn.addActionListener(new ActionListener() {

                public void actionPerformed(ActionEvent e) {

                    executeBtnActnPerformed(e);
                }
            });
        }
        return executeBtn;
    }


    /**
     * <p>[概 要] 閉じるボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return BaseButton 閉じるボタン
     */
    private BaseButton getCloseBtn() {

        if (closeBtn == null) {
            closeBtn = new BaseButton("閉じる");
            closeBtn.setLocation(876, 565);
            closeBtn.setSize(100, 25);
            closeBtn.addActionListener(new CloseButtonActionAdapter(this));
        }
        return closeBtn;
    }


    /**
     * <p>[概 要] ビル検索ラジオボタン選択処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void billRadSelection() {

        // ビル検索ラジオボタンの選択
        if (!billRadBtn.isSelected()) {
            billRadBtn.setSelected(true);
        }

        //IV-V1-2-1 追加開始
        // バーコード番号検索ラジオボタンの選択解除
        barcodeNumRadBtn.setSelected(false);
        //IV-V1-2-1 追加終了
        // ビル検索ボタンの活性化
        billSearchBtn.setEnabled(true);
        // バーコード番号検索ボタンの非活性化
        barcodeNumSearchBtn.setEnabled(false);
        // バーコード番号検索テキストの非活性化
        barcodeNumtxtFld.setEnabled(false);

        boolean checkFlg = InputHistoryFileManager.checkExistFile(InputHistoryFileManager.OPESTATINFOSETUP_FILE);
        inputHistoryBtn.setEnabled(checkFlg);
    }


    /**
     * <p>[概 要] バーコード番号検索ラジオボタンのアクションイベントです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param e アクションイベント
     */
    private void barcodeNumRadBtnActnPerformed(ActionEvent e) {
        //IV-V1-2-1 追加開始
        // ビル検索ラジオボタンの選択
        if (!barcodeNumRadBtn.isSelected()) {
            barcodeNumRadBtn.setSelected(true);
        }
        // ビル検索ラジオボタンの選択解除
        billRadBtn.setSelected(false);
        //IV-V1-2-1 追加終了
        // ビル検索ボタンの非活性化
        billSearchBtn.setEnabled(false);
        // バーコード番号検索ボタンの活性化
        barcodeNumSearchBtn.setEnabled(true);
        // バーコード番号検索テキストの活性化
        barcodeNumtxtFld.setEnabled(true);
        // 入力履歴ボタンの非活性化
        inputHistoryBtn.setEnabled(false);
    }


    /**
     * <p>[概 要] 設備群コンボボックスのアクションイベントです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param e アイテムイベント
     */
    private void setubiCmbbxActnPerformed(ItemEvent e) {

        // e.getStateChange()【1:SELECTED  2:DESELECTED】
        if (e.getStateChange() == ItemEvent.SELECTED) {
            executeFilter(SELECTING_CMBBX_SETUBIGN);
        }
    }


    /**
     * <p>[概 要] 設置フロアコンボボックスのアクションイベントです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param e アイテムイベント
     */
    private void floorCmbbxActnPerformed(ItemEvent e) {

        // e.getStateChange()【1:SELECTED  2:DESELECTED】
        if (e.getStateChange() == ItemEvent.SELECTED) {
            executeFilter(SELECTING_CMBBX_FLOOR);
        }
    }


    /**
     * <p>[概 要] 資産管理会社コンボボックスのアクションイベントです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param e アイテムイベント
     */
    private void sisnkaiCmbbxActnPerformed(ItemEvent e) {

        // e.getStateChange()【1:SELECTED  2:DESELECTED】
        if (e.getStateChange() == ItemEvent.SELECTED) {
            executeFilter(SELECTING_CMBBX_SISNKAI);
        }
    }


    /**
     * <p>[概 要] フィルタリング処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param selectingCmbbx (1:設備群、2:設置フロア、3:資産管理会社)
     */
    private void executeFilter(int selectingCmbbx) {

        BaseTable table = this.getVisibleTable();
        List tableData = table.getSnapShotGroupRowList();
        if (tableData.size() > 0) {
            if (selectingCmbbx == SELECTING_CMBBX_SETUBIGN) {
                setubignSelectingCd = setubignCmbbx.getSelectedCode();
            } else if (selectingCmbbx == SELECTING_CMBBX_FLOOR) {
                floorSelectingCd = floorCmbbx.getSelectedCode();
            } else if (selectingCmbbx == SELECTING_CMBBX_SISNKAI) {
                sisnkaiSelectingCd = sisnkaiCmbbx.getSelectedCode();
            } else {
                return;
            }
            String setubignCd = setubignCmbbx.getSelectedCode();
            String floorCd = floorCmbbx.getSelectedCode();
            String sisnkaiCd = sisnkaiCmbbx.getSelectedCode();
            for (int i = 0; i < tableData.size(); i++) {
                ((OpeStatInfoSetupTableRow) (tableData.get(i))).filter(
                    setubignCd, floorCd, sisnkaiCd);
            }
        }
        // テーブルの選択をクリア
        //IV-V1-2-1 修正行
        //table.clearSelection();
        clearSelectionRow(table);

        // 運転状態情報項目コンボボックスの初期化
        sknkomokuCmbbx.removeAllBaseComboBoxItem();
        sknkomokuCmbbx.setEnabled(false);
        executeBtn.setEnabled(false);
    }


    /**
     * <p>[概 要] ビル検索ボタンのアクションイベントです。</p>
     * <p>[詳 細] ビル検索画面へパラメータを渡します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param e アクションイベント
     */
    private void billSearchBtnActnPerformed(ActionEvent e) {

        //CWK2-0050MA 追加開始
        // ビル検索画面が表示可能かを判定します。
        if (bilSrchCL != null && bilSrchCL.isDisplayable()) {
            return;
        }
        //CWK2-0050MA 追加終了

        if (bilSrchCP == null) {
            // ビル検索画面引渡しパラメータを生成
            this.bilSrchCP = new BilSrchCP();
        }

        // 東西ＯＰＣ判別フラグを設定
        ClientCommonInfo cci = ClientCommonInfo.getInstance();
        if (cci.getUserKbnCd() == UserDivCdConstants.CUSTOMER_USER) {
            // お客様端末の場合…３：個別監視エリア
            bilSrchCP.setWeOpcFlg(3);
        } else {
            // お客様端末以外の場合…４：基本監視エリア
            bilSrchCP.setWeOpcFlg(4);
        }

        // 選択数判別フラグ を設定「０：単一行」
        bilSrchCP.setChoiceSelectedFlg(BilSrchCP.SELECTION_MODE_SINGLE);

        // 業拡判断フラグを設定「０」
        bilSrchCP.setGyokakuFlg(BilSrchCP.GYOKAKU_MODE_OFF);

        if (MHH.isDebug()) {
            MHH.debug("ビル検索画面引継パラメータ[" + bilSrchCP.toString() + "]");
        }

        // ビル検索画面を生成
        //CWK2-0050MA 修正開始
        //BilSrchCL bilSrchCL = new BilSrchCL(this);
        bilSrchCL = new BilSrchCL(this);
        //CWK2-0050MA 修正終了
        // ビル検索画面を表示
        bilSrchCL.setVisible(true);
        // ビル検索画面に遷移パラメータ情報を譲渡
        bilSrchCL.receiveParentParameter(bilSrchCP);
        // ビル検索画面の初期情報表示処理を実行
        bilSrchCL.displayBilSrch();

    }


    /**
     * <p>[概 要] 入力履歴ボタンのアクションイベントです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param e アクションイベント
     */
    private void inputHistoryBtnActnPerformed(ActionEvent e) {

        // ファイル出力
        jp.co.nttcom.parts.io.ConfigInformation config = null;
        try {

            // 設定情報を管理するオブジェクトを取得。
            config = InputHistoryFileManager.inputLoadConfig(this,
                            InputHistoryFileManager.OPESTATINFOSETUP_FILE);

            if (InputHistoryFileManager.isUsable(config)) {
                // 入力履歴ファイルが利用可能な場合

                inputHisSotiId = config.getParameter(InputHistoryFileManager.KEY_SOTIID); // 監視装置ＩＤ（入力履歴ファイル）
                inputHisSetubignCd = config.getParameter(InputHistoryFileManager.KEY_SOTIGNCD); // 設備群ＣＤ（入力履歴ファイル）
                inputHisFloorCd = config.getParameter(InputHistoryFileManager.KEY_FLOORCD); // 設置フロアＣＤ（入力履歴ファイル）
                inputHisSisnkaiCd = config.getParameter(InputHistoryFileManager.KEY_SISNKAICD); // 資産管理会社ＣＤ（入力履歴ファイル）
                inputHisShoriNo = config.getParameter(InputHistoryFileManager.KEY_SHORINO); // 処理番号（入力履歴ファイル）

                // 画面編集（表示クリア）
                executeDispClear();

                // 設定情報から東西ＯＰＣ識別ＣＤとビルＩＤを取得する。
                String opssbtCd = config.getParameter(InputHistoryFileManager.KEY_OPCSBTCD);
                String billId = config.getParameter(InputHistoryFileManager.KEY_BILLID);

                // 読み込んだ値（ビルＩＤ）を元にサーバ側へ電文を投げる
                // ビル設備情報要求電文項目
                List billEquipReqList = new ArrayList();

                // 東西ＯＰＣ識別ＣＤをセット
                billEquipReqList.add(new Integer(opssbtCd));
                // ビルＩＤをセット
                billEquipReqList.add(billId);

                // 設備情報取得処理を非同期で行うスレッド
                OpeStatInfoSetupEventThread thrd = new OpeStatInfoSetupEventThread(this,
                                billEquipReqList,
                                OpeStatInfoSetupEventThread.EVENTID_INPUTHISTORYBTNPUSH);
                thrd.start();
            }
        } catch (ComwareConfigAccessException e1) {
            inputHistoryBtn.setEnabled(false);
            return;
        }
    }


    /**
     * <p>[概 要] バーコード番号検索ボタンのアクションイベントです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param e アクションイベント
     */
    private void barcodeNumSearchBtnActnPerformed(ActionEvent e) {

        // 画面入力チェック
        boolean errorFlg = false;
        String barcode = barcodeNumtxtFld.getText();
        if (barcode == null || barcode.equals("")) {
            // ダイアログを生成
            dialog = BaseDialog.createDialog(this, this.getTitle(), null,
                            DialogConstants.BUTTON_KIND_OK,
                            DialogConstants.MESSAGE_KIND_WARNING, INDISP_WARNING_DIALOG,
                            new String[] {"バーコード番号"});

            // ダイアログを表示
            dialog.showDialog();

            errorFlg = true;
        } else {

            if ((barcode.trim()).length() != 10) {
                // ダイアログを生成
                dialog = BaseDialog.createDialog(this, this.getTitle(), null,
                                DialogConstants.BUTTON_KIND_OK,
                                DialogConstants.MESSAGE_KIND_WARNING,
                                PLACE_WARNING_DIALOG, new String[] {"バーコード番号", "10"});

                // ダイアログを表示
                dialog.showDialog();

                errorFlg = true;
            }
        }

        if (!errorFlg) {
            // 画面編集（表示クリア）
            executeDispClear();

            // 内訳本体／構成品情報要求電文項目
            List utiHonKoseiReqList = new ArrayList();

            // 東西ＯＰＣ識別ＣＤをセット
            ClientCommonInfo cci = ClientCommonInfo.getInstance();
            int opcKbnCd = Integer.parseInt(cci.getConnOpcKbn());
            utiHonKoseiReqList.add(new Integer(opcKbnCd));
            // バーコード番号をセット
            utiHonKoseiReqList.add(barcode);

            // 内訳本体／構成品情報取得処理 →
            // バーコード設備情報取得処理を非同期で行うスレッド
            OpeStatInfoSetupEventThread thrd = new OpeStatInfoSetupEventThread(this,
                            utiHonKoseiReqList,
                            OpeStatInfoSetupEventThread.EVENTID_BARCODENUMSRCHBTNPUSH);
            thrd.start();
        }
    }


    /**
     * <p>[概 要] 実行ボタンのアクションイベントです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param event アクションイベント
     */
    private void executeBtnActnPerformed(ActionEvent event) {

        BaseTable table = this.getVisibleTable();
        // 選択されているレコードの監視装置ＩＤを取得
        //IV-V1-2-1 修正開始
        //List list = table.getSelectedTableRowGroup();
        //BaseTableRowGroup tableRowGroup = (BaseTableRowGroup) list.get(0);
        int selection = table.getSelectedRow();
        IBaseTableRowGroup tableRowGroup = table.getTableRowGroup(selection);
        //IV-V1-2-1 修正終了
        BaseTableRow tableRow = (BaseTableRow) tableRowGroup.getTableRow(0);
        String listSotiId = (String) tableRow.getValueAt(0);

        try {
            // 設定情報を管理するオブジェクトを取得
            ConfigInformation config = InputHistoryFileManager.outputLoadConfig(this,
                            InputHistoryFileManager.OPESTATINFOSETUP_FILE);

            // 設定を編集
            // 東西ＯＰＣ識別ＣＤ
            config.setParameter(InputHistoryFileManager.KEY_OPCSBTCD,
                            Integer.toString(equipInfoRsltMsgBO.getOpcSbtCd()));
            // ビルＩＤ
            config.setParameter(InputHistoryFileManager.KEY_BILLID,
                            equipInfoRsltMsgBO.getBillId());
            // 監視装置ＩＤ
            config.setParameter(InputHistoryFileManager.KEY_SOTIID, listSotiId);
            // 設備群ＣＤ
            config.setParameter(InputHistoryFileManager.KEY_SOTIGNCD, setubignSelectingCd);
            // 設置フロアＣＤ
            config.setParameter(InputHistoryFileManager.KEY_FLOORCD, floorSelectingCd);
            // 資産管理会社ＣＤ
            config.setParameter(InputHistoryFileManager.KEY_SISNKAICD, sisnkaiSelectingCd);
            // 処理番号
            config.setParameter(InputHistoryFileManager.KEY_SHORINO,
                            sknkomokuCmbbx.getSelectedCode());

            // 設定を保存
            InputHistoryFileManager.storeConfig(this,
                            InputHistoryFileManager.OPESTATINFOSETUP_FILE, config);

        } catch (ComwareConfigAccessException err) {

            fileOutputErrorFlg = true;

            // エラーログ出力
            ErrorLogHelper logHelper = new ErrorLogHelper();
            logHelper.setExecutorName(FUNCTION_NAME);
            logHelper.setUserId((ClientCommonInfo.getInstance()).getUserId());
            logHelper.setMessageId(FILEOUTPUT_ERROR_LOG);
            logHelper.writeLog();
        }

        // 入力履歴ボタンを活性化
        inputHistoryBtn.setEnabled(true);

        // 運転状態情報表示画面へのパラメータインスタンスを生成
        opeStatInfoDispCP = new OpeStatInfoCP();

        opeStatInfoDispCP.setOpcSbtCd(equipInfoRsltMsgBO.getOpcSbtCd()); // 東西ＯＰＣ識別ＣＤ
        opeStatInfoDispCP.setSitenCd(equipInfoRsltMsgBO.getSitenCd()); // ブロック支店ＣＤ
        opeStatInfoDispCP.setEigyoCd(equipInfoRsltMsgBO.getEigyoCd()); // 県域支店ＣＤ
        opeStatInfoDispCP.setScCd(equipInfoRsltMsgBO.getScCd()); // サービスセンタＣＤ
        opeStatInfoDispCP.setBillId(equipInfoRsltMsgBO.getBillId()); // ビルＩＤ
        opeStatInfoDispCP.setSotiId(listSotiId); // 監視装置ＩＤ
        // 試験項目名称
        String shoriNo = null;
        String sknkomokuNm = null;
        for (int i = 0; i < sknkomokuData.size(); i++) {
            shoriNo = ((String) (((List) sknkomokuData.get(i)).get(2))).toString();
            if (shoriNo.equals(sknkomokuCmbbx.getSelectedCode())) {
                sknkomokuNm = (String) (((List) sknkomokuData.get(i)).get(1));
            }
        }
        if (sknkomokuNm == null) {
            sknkomokuNm = "全項目";
        }
        opeStatInfoDispCP.setSknkomokuNm(sknkomokuNm); // 試験項目名称
        opeStatInfoDispCP.setShoriNo(sknkomokuCmbbx.getSelectedCode()); // 処理番号

        if (!fileOutputErrorFlg) {
            // ファイル出力が正常に行われた場合

            // 運転状態情報表示画面を表示
            displayOpeStatInfoDisp();
        }
    }


    /**
     * <p>[概 要] 運転状態情報表示画面を表示します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void displayOpeStatInfoDisp() {

        // ログ出力
        if (MHH.isDebug()) {
            MHH.debug("運転状態情報表示画面引継パラメータ[" + opeStatInfoDispCP.toString() + "]");
        }

        // 運転状態情報表示画面を作成
        OpeStatInfoDispCL opeDispFrame = new OpeStatInfoDispCL();
        // 運転状態情報表示画面 パラメータの設定
        opeDispFrame.receiveParentParameter(opeStatInfoDispCP);
        // 運転状態情報表示画面 初期要求処理の呼出
        opeDispFrame.displayOpeStatInfoDisp();
        // 運転状態情報表示画面を表示
        opeDispFrame.setVisible(true);

        // ファイル出力エラーフラグの初期化
        fileOutputErrorFlg = false;
    }


    /**
     * <p>[概 要] 入力履歴ファイル編集処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void executeEditFromFile() {

        BaseTable table = this.getVisibleTable();
        // 入力履歴ファイルの情報を元に画面編集（テーブルと各コンボボックスの選択）
        // 設備群コンボボックス
        String setubignCd = "";
        boolean setubignExistFlg = false;
        for (int i = 0; i < setubignMap.size(); i++) {
            // 設備群ＣＤ（入力履歴ファイル）が存在する場合
            if (inputHisSetubignCd != null && !inputHisSetubignCd.equals("")) {
                // 設備群ＣＤ（結果電文）の中に設備群ＣＤ（入力履歴ファイル）が
                // 存在すれば選択すべき設備群名称を格納
                setubignCd = ((Integer) ((equipInfoRsltMsgBO.getEquipListInfo()[i]).get(0))).toString();
                if (setubignCd.equals(inputHisSetubignCd)) {
                    setubignCmbbx.setSelectedItem(setubignMap.get(setubignCd));
                    setubignExistFlg = true;
                }
            }
        }
        if (!setubignExistFlg) {
            executeFilter(SELECTING_CMBBX_SETUBIGN);
        }

        // 設置フロアコンボボックス
        String floorCd = "";
        boolean floorExistFlg = false;
        for (int i = 0; i < floorMap.size(); i++) {
            // 設置フロアＣＤ（入力履歴ファイル）が存在する場合
            if (inputHisFloorCd != null && !inputHisFloorCd.equals("")) {
                // 設置フロアＣＤ（結果電文）の中に設置フロアＣＤ（入力履歴ファイル）が
                // 存在すれば選択すべき設置フロア名称を格納
                floorCd = ((Integer) ((equipInfoRsltMsgBO.getFloorListInfo()[i]).get(0))).toString();
                if (floorCd.equals(inputHisFloorCd)) {
                    floorCmbbx.setSelectedItem(floorMap.get(floorCd));
                    floorExistFlg = true;
                }
            }
        }
        if (!floorExistFlg) {
            executeFilter(SELECTING_CMBBX_FLOOR);
        }

        // 資産管理会社コンボボックス
        String sisnkaiCd = "";
        boolean sisnkaiExistFlg = false;
        for (int i = 0; i < sisnkaiMap.size(); i++) {
            // 資産管理会社ＣＤ（入力履歴ファイル）が存在する場合
            if (inputHisSisnkaiCd != null && !inputHisSisnkaiCd.equals("")) {
                // 資産管理会社ＣＤ（結果電文）の中に資産管理会社ＣＤ（入力履歴ファイル）が
                // 存在すれば選択すべき資産管理会社名称を格納
                sisnkaiCd = ((Integer) ((equipInfoRsltMsgBO.getSisnkaiListInfo()[i]).get(0))).toString();
                if (sisnkaiCd.equals(inputHisSisnkaiCd)) {
                    sisnkaiCmbbx.setSelectedItem(sisnkaiMap.get(sisnkaiCd));
                    sisnkaiExistFlg = true;
                }
            }
        }
        if (!sisnkaiExistFlg) {
            executeFilter(SELECTING_CMBBX_SISNKAI);
        }
        List tableData = this.getVisibleTable().getSnapShotGroupRowList();
        // テーブルと運転状態情報項目コンボボックス
        String shoriNo = "";
        for (int i = 0; i < tableData.size(); i++) {
            BaseTableRowGroup group = (BaseTableRowGroup) tableData.get(i);
            // 監視装置ＩＤ（入力履歴ファイル）が
            // 画面表示されたテーブル行情報の中に存在する場合
            if ((((BaseTableRow) (group.getTableRow(0))).getValueAt(0)).equals(inputHisSotiId)) {
                // 該当行の選択
                table.setSelection(group);
                for (int j = 0; j < sknkomokuData.size(); j++) {
                    shoriNo = ((String) ((equipInfoRsltMsgBO.getOpeStatInfo()[j]).get(2))).toString();
                    // 試験項目ＣＤ（結果電文）の中に試験項目ＣＤ（入力履歴ファイル）が存在する場合
                    if (shoriNo.equals(inputHisShoriNo)) {
                        sknkomokuCmbbx.setSelectedItem(sknkomokuMap.get(shoriNo));
                    }
                }
                executeBtn.requestFocus(true);
            }
        }
    }


    /**
     * <p>[概 要] 画面表示内容のクリア処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void executeDispClear() {

        // テキストフィールドのクリア
        sitenNmtxtFld.setText("");
        eigyoNmtxtFld.setText("");
        scNmtxtFld.setText("");
        billNmtxtFld.setText("");

        // ビルツールチップテキストのクリア
        billNmtxtFld.setToolTipText(null);

        // コンボボックスを非活性化
        setubignCmbbx.setEnabled(false);
        floorCmbbx.setEnabled(false);
        sisnkaiCmbbx.setEnabled(false);
        sknkomokuCmbbx.setEnabled(false);

        // 実行ボタンを非活性化
        executeBtn.setEnabled(false);

        // コンボボックスデータをクリア
        setubignCmbbx.removeAllBaseComboBoxItem();
        floorCmbbx.removeAllBaseComboBoxItem();
        sisnkaiCmbbx.removeAllBaseComboBoxItem();
        sknkomokuCmbbx.removeAllBaseComboBoxItem();

        // テーブル行情報のクリア
        this.getVisibleTable().removeAllData();

        // 保持リストの削除
        sknkomokuData.clear();
        setubignMap.clear();
        floorMap.clear();
        sisnkaiMap.clear();
        sknkomokuMap.clear();

    }


    /**
     * <p>[概 要] テーブル行を生成し返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param equipInfo 装置情報
     * @return テーブル行
     */
    private OpeStatInfoSetupTableRow createTableRow(List equipInfo) {

        // 行グループを生成
        OpeStatInfoSetupTableRow tableRowGroup = new OpeStatInfoSetupTableRow(
                        this, TABLE_COLUMN_SIZE, equipInfo);

        // セルスタイル
        BaseCellStyle cellStyle = null;
        // 行
        BaseTableRow tableRow = null;

        // セルボーダーサイド
        //IV-V1-2-1 修正行
        //int cellBorderSide = 0;
        MyBevelBorder cellBorder = null;

        for (int row = 0; row < 2; row++) {

            // 行を生成
            tableRow = new BaseTableRow(TABLE_COLUMN_SIZE);

            for (int column = 0; column < TABLE_COLUMN_SIZE; column++) {

                // セルスタイルを作成
                cellStyle = new BaseCellStyle();

                // セルスタイルにセルの水平位置を設定
                if (column == 4) {
                    cellStyle.setHorizontalAlignment(JLabel.RIGHT);
                } else {
                    cellStyle.setHorizontalAlignment(JLabel.LEFT);
                }
                // セルスタイルにセルの垂直位置を中央に設定
                cellStyle.setVerticalAlignment(JLabel.CENTER);

                // 編集不可の設定
                cellStyle.setEditable(false);

                // 上下のセルボーダーサイドの設定
                //IV-V1-2-1 修正開始
                if (row == 0) {
                    //cellBorderSide = JCTableEnum.BORDERSIDE_TOP;
                    cellBorder = new MyBevelBorder(BevelBorder.LOWERED, true,
                        false, false, false);
                } else {
                    //cellBorderSide = JCTableEnum.BORDERSIDE_BOTTOM;
                    cellBorder = new MyBevelBorder(BevelBorder.LOWERED, false,
                        false, true, false);
                }
                // 左右のセルボーダーサイドの設定
                if (column == 3) {
                    //cellBorderSide = cellBorderSide | JCTableEnum.BORDERSIDE_LEFT;
                    cellBorder = new MyBevelBorder(BevelBorder.LOWERED,
                        cellBorder.isTopDrawFlag(), true,
                        cellBorder.isBottomDrawFlag(), false);
                } else if (column == 4) {
                    //cellBorderSide = cellBorderSide | JCTableEnum.BORDERSIDE_RIGHT;
                    cellBorder = new MyBevelBorder(BevelBorder.LOWERED,
                        cellBorder.isTopDrawFlag(), false,
                        cellBorder.isBottomDrawFlag(), true);
                } else {
                    //cellBorderSide = cellBorderSide | JCTableEnum.BORDERSIDE_LEFT
                    //                | JCTableEnum.BORDERSIDE_RIGHT;
                    cellBorder = new MyBevelBorder(BevelBorder.LOWERED,
                        cellBorder.isTopDrawFlag(), true,
                        cellBorder.isBottomDrawFlag(), true);
                }

                // セルボーダーサイドを設定
                //cellStyle.setCellBorderSides(cellBorderSide);
                cellStyle.setBorder(cellBorder);
                //IV-V1-2-1 修正終了

                // 詳細情報を挿入
                if (row == 0) {
                    if (column == 0) {
                        // 監視装置ＩＤ
                        tableRow.setValueAt(equipInfo.get(0), column);
                    } else if (column == 1) {
                        // 設置フロアＣＤ
                        tableRow.setValueAt(((Integer) equipInfo.get(8)).toString(),
                                        column);
                    } else if (column == 2) {
                        // 設置フロア名称
                        tableRow.setValueAt(equipInfo.get(9), column);
                    } else if (column == 3) {
                        // 監視装置名称（共有）
                        tableRow.setValueAt(equipInfo.get(3), column);
                    } else if (column == 4) {
                        // 号器
                        tableRow.setValueAt(equipInfo.get(5), column);
                    } else if (column == 5) {
                        // 資産管理会社ＣＤ
                        tableRow.setValueAt(((Integer) equipInfo.get(10)).toString(),
                                        column);
                    } else if (column == 6) {
                        // 資産管理会社名称
                        tableRow.setValueAt(equipInfo.get(11), column);
                    } else if (column == 7) {
                        // 設備群ＣＤ
                        tableRow.setValueAt(((Integer) equipInfo.get(6)).toString(),
                                        column);
                    } else if (column == 8) {
                        // 設備群名称
                        tableRow.setValueAt(equipInfo.get(7), column);
                    } else if (column == 9) {
                        // 設備Ｉ／Ｆ種別
                        tableRow.setValueAt(equipInfo.get(2), column);
                    }
                } else if (row == 1) {
                    if (column == 3) {
                        // 監視装置名称（個別）
                        if ((String) equipInfo.get(4) != null) {
                            tableRow.setValueAt(equipInfo.get(4), column);
                        } else {
                            tableRow.setValueAt("－", column);
                        }
                    }
                }
                //IV-V1-2-1 追加開始
            if(column == 0 || column == 1 || column == 5 || column == 7 || column == 9) {
                TableColumn tableColumn = this.getVisibleTable().getColumnModel().getColumn(column);
                tableColumn.setMinWidth(0);
                tableColumn.setMaxWidth(0);
                tableColumn.setPreferredWidth(0);
            }
                // 背景色を設定
                cellStyle.setBackground((Color)BaseColorConstants.BACK_TABLE_CELL);
                //IV-V1-2-1 追加終了
                tableRow.setCellStyleAt(cellStyle, column);
            }
            tableRowGroup.addTableRow(tableRow);
        }
        return tableRowGroup;
    }


    /**
     * <p>[概 要] ビルテキストフィールを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param billRankCd ビルランクCD
     * @param billRankNm ビルランク名称
     * @param billNm ビル名称
     */
    private void setBillTextFld(int billRankCd, String billRankNm, String billNm) {

        if (billRankCd == NullValueConstants.INT_NULL) {
            // ビルランクコードが未設定の場合、ビルランク記号は”－”とする。
            billNmtxtFld.setText("－" + billNm);

        } else if (("　").equals(billRankNm)) {
            // ビルランク記号が”　”の場合、ビルランク記号は””とする。
            billNmtxtFld.setText(billNm);

        } else if (billRankNm == null || billRankNm.equals("")) {
            // ビルランク記号が未設定の場合、ビルランク記号は”？”とする。
            billNmtxtFld.setText("？" + billNm);

        } else {
            billNmtxtFld.setText(billRankNm + billNm);
        }
    }


    /**
     * <p>[概 要] ビルツールチップテキストを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param billKmm ビル読み仮名
     * @param billSisnkaiNm 資産管理会社名称
     */
    private void setBillToolTipText(String billKmm, String billSisnkaiNm) {

        // ビルツールチップテキストを設定
        StringBuffer billTooltipText = new StringBuffer();
        billTooltipText.append(ClientUtil.TOOL_TIP_HEAD_TEXT);
        billTooltipText.append("ビル読み仮名　　：");
        if (billKmm == null) {
            billKmm = "－";
        }
        billTooltipText.append(billKmm);
        billTooltipText.append("<br>ビル資産管理会社：");
        billSisnkaiNm = StringUtil.toEmptyString(billSisnkaiNm);
        billTooltipText.append(billSisnkaiNm);
        billTooltipText.append(ClientUtil.TOOL_TIP_FOOT_TEXT);
        billNmtxtFld.setToolTipText(billTooltipText.toString());
    }


    /**
     * <p>[概 要] ダイアログのボタン押下結果を受けます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param answer ボタン押下結果
     */
    public void receiveDialogAnswer(int answer) {

        if (this.scrFlg) {
            // 画面消去
            this.dispose();
        }

        if (this.fileOutputErrorFlg) {
            // 運転状態情報表示画面を表示
            this.displayOpeStatInfoDisp();
        }
    }


    /**
     * <p>[概 要] 終了実行処理です。</p>
     * <p>[詳 細] 終了時に呼ばれるメソッドです。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public void closeActionPerformed() {

        // フレームを破棄
        this.dispose();
    }


    /**
     * <p>[概 要] 子画面から遷移パラメータを受けます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param delivList 子画面から受け取った遷移パラメータ
     */
    public void bilSrchCallBack(List delivList) {

        BilDataCP bilDataCP = (BilDataCP) delivList.get(0);

        // ログ出力
        if (MHH.isDebug()) {
            MHH.debug("ビル検索画面受取パラメータ[" + bilDataCP.toString() + "]");
        }

        // 画面編集（表示クリア）
        executeDispClear();

        int opcSbtCd = bilDataCP.getOpssbtCd();
        int sitenCd = bilDataCP.getSitenCd();
        String sitenNm = bilDataCP.getSitenNm();
        int eigyoCd = bilDataCP.getEigyoCd();
        String eigyoNm = bilDataCP.getEigyoNm();
        int scCd = bilDataCP.getScCd();
        String scNm = bilDataCP.getScNm();
        //IV-V1-2-1 削除行
        //int sisnkaiCd = bilDataCP.getSisnkaiCd();
        String billId = bilDataCP.getBillId();
        String billNm = bilDataCP.getBillNm();
        int billRank = bilDataCP.getBillRank();
        String billRankNm = bilDataCP.getBillRankName();
        String billKnm = bilDataCP.getBillKnm();
        String sisnkaiNm = bilDataCP.getSisnkaiNm();

        // エリアの設定
        if (bilDataCP.getSitenNm() != null) {
            sitenNmtxtFld.setText(bilDataCP.getSitenNm());
        }
        // 県域の設定
        if (bilDataCP.getEigyoNm() != null) {
            eigyoNmtxtFld.setText(bilDataCP.getEigyoNm());
        }
        // サービスセンタの設定
        if (bilDataCP.getScNm() != null) {
            scNmtxtFld.setText(bilDataCP.getScNm());
        }
        // ビルランクコードの設定
        setBillTextFld(billRank, billRankNm, billNm);
        // ビルツールチップテキストの設定
        setBillToolTipText(billKnm, sisnkaiNm);

        if (bilSrchCP == null) {
            // ビル検索画面引渡しパラメータを生成
            this.bilSrchCP = new BilSrchCP();
        }

        // ビル検索画面引渡しパラメータの設定
        bilSrchCP.setSitenCd(sitenCd); // ブロック支店ＣＤ
        bilSrchCP.setSitenNm(sitenNm); // ブロック支店名称
        bilSrchCP.setEigyoCd(eigyoCd); // 県域支店ＣＤ
        bilSrchCP.setEigyoNm(eigyoNm); // 県域支店名称
        bilSrchCP.setScCd(scCd); // サービスセンタＣＤ
        bilSrchCP.setScNm(scNm); // サービスセンタ名称
        //v2_2-49 削除開始
        //bilSrchCP.setSisnkaiCd(sisnkaiCd); // 資産管理会社ＣＤ
        //bilSrchCP.setSisnkaiNm(sisnkaiNm); // 資産管理会社名称
        //bilSrchCP.setBillId(billId); // ビルＩＤ
        //bilSrchCP.setBillNm(billNm); // ビル名称
        //v2_2-49 削除終了

        // ビル設備情報要求電文項目
        List billEquipReqList = new ArrayList();

        // 東西ＯＰＣ識別ＣＤをセット
        billEquipReqList.add(new Integer(opcSbtCd));
        // ビルＩＤをセット
        billEquipReqList.add(billId);

        // 設備情報取得処理を非同期で行うスレッド
        OpeStatInfoSetupEventThread thrd = new OpeStatInfoSetupEventThread(this,
                        billEquipReqList,
                        OpeStatInfoSetupEventThread.EVENTID_BILLSRCHBTNPUSH);
        thrd.start();
    }


    /**
     * <p>[概 要] 遷移パラメータを受けます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 他画面から遷移してきた場合</p>
     * @param newOpeStatInfoSetupCP 遷移パラメータ
     */
    public void receiveParentParameter(OpeStatInfoCP newOpeStatInfoSetupCP) {

        // ログ出力
        if (MHH.isDebug()) {
            MHH.debug("運転状態情報設定画面受取パラメータ[" + newOpeStatInfoSetupCP.toString() + "]");
        }

        // 他画面から受け取ったパラメータ情報を保持する。
        this.opeStatInfoSetupCP = newOpeStatInfoSetupCP;
    }

    //IV-V1-2-1 追加開始
    /**
     * <p>[概 要] 左クリックのマウスイベントです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param e マウスイベント
     */
    private void mouseLeftClickActnPerformed(MouseEvent e, OpeStatInfoSetupCL opeStatInfoSetupCL) {
        if (e.getComponent() instanceof BaseTable) {
            BaseTable table = (BaseTable) opeStatInfoSetupCL.getVisibleTable();
            // マウスのクリックされたX,Y座標からテーブルのセルの行インデックス、列インデックスを取得
            Point pt = e.getPoint();
            int cpRow = table.rowAtPoint(pt);
            int cpColumn = table.columnAtPoint(pt);
            // テーブル外を選択していた場合は処理を終了
            if (ROW_COLUMN_ERROR == cpRow || ROW_COLUMN_ERROR == cpColumn) {
                return;
            }
            // 表示テーブル行をリストに取得
            if(cpRow < table.getRowCount() && cpRow >= 0 &&
                   cpColumn < table.getColumnCount() && cpColumn >= 0) {
                List tableData = table.getSnapShotGroupRowList();
                ArrayList<IBaseTableRow> tableViewData = new ArrayList<>();
                for (int viewRowGroupCount = 0; viewRowGroupCount < tableData.size(); viewRowGroupCount++){
                    OpeStatInfoSetupTableRow viewGroup = (OpeStatInfoSetupTableRow) tableData.get(viewRowGroupCount);
                    for (int rowNum = 0; rowNum < viewGroup.DISP_ROW_BOUND; rowNum++) {
                        IBaseTableRow tableViewRow = viewGroup.getTableRow(rowNum);
                        if (!tableViewRow.isHidden()) {
                            tableViewData.add(tableViewRow);
                        }
                    }
                }
                // 選択行のカウントを行グループの１行目に合わせる
                if (!(cpRow%2 == 0)) {
                    cpRow = cpRow - 1;
                }
                // マウスでクリックされたテーブル行のインスタンスを取得
                IBaseTableRow tableRow = (IBaseTableRow) tableViewData.get(cpRow);
                // 行が所属する行グループを取得
                OpeStatInfoSetupTableRow group = (OpeStatInfoSetupTableRow) tableRow.getTableRowGroup();
                table.setSelectionFilter(group,cpRow);
                table.repaint();
                sPane.setViewportView(table);
            }
        }
    }
    /**
     * <p>[概 要] 選択行の選択解除です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param table ビューテーブル 
     */
    private void clearSelectionRow(BaseTable table) {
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
                        
                    for(int k = 0; k < TABLE_COLUMN_SIZE ;k++) {
                           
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
    //IV-V1-2-1 追加終了

}

/*
 * $Log: OpeStatInfoSetupCL.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */