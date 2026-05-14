package jp.co.ntt_f.ops.client.monitoring.termmanage.termmanage.setupmonitorpattern;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
//CWK2-0254SI4 追加開始
import java.lang.reflect.InvocationTargetException;
//CWK2-0254Si4 追加終了
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.List;

import javax.swing.JLabel;
import javax.swing.SwingUtilities;
//IV-V1-2-1 追加開始
import javax.swing.JScrollPane;
import javax.swing.JViewport;
import javax.swing.SwingConstants;
import javax.swing.border.BevelBorder;
import javax.swing.border.LineBorder;
// IV-V1-2-1 追加終了

import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.client.base.gui.adapter.CloseButtonActionAdapter;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseButton;
// IV-V1-2-1 変更開始
//import jp.co.ntt_f.ops.client.base.gui.widgets.BaseCellStyle;
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.BaseCellStyle;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseDialog;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseFocusTraversalPolicy;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseMenuItem;
import jp.co.ntt_f.ops.client.base.gui.widgets.BasePanel;
import jp.co.ntt_f.ops.client.base.gui.widgets.BasePopupMenu;
//import jp.co.ntt_f.ops.client.base.gui.widgets.BaseTable;
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.BaseTable;
//import jp.co.ntt_f.ops.client.base.gui.widgets.BaseTableCellInfo;
//import jp.co.ntt_f.ops.client.base.gui.widgets.BaseTableDataModel;
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.BaseTableDataModel;
//import jp.co.ntt_f.ops.client.base.gui.widgets.BaseTableRow;
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.BaseTableRow;
//import jp.co.ntt_f.ops.client.base.gui.widgets.BaseTableRowGroup;
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.BaseTableRowGroup;
//import jp.co.ntt_f.ops.client.base.gui.widgets.IBaseTableRow;
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.IBaseTableRow;
//import jp.co.ntt_f.ops.client.base.gui.widgets.IBaseTableRowGroup;
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.IBaseTableRowGroup;
// IV-V1-2-1 変更終了
// IV-V1-2-1 追加行
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.MyBevelBorder;
import jp.co.ntt_f.ops.client.base.util.ClientUtil;
// IV-V1-2-1 追加行
import jp.co.ntt_f.ops.client.base.util.GraphicsUtil;
import jp.co.ntt_f.ops.client.common.constants.BaseColorConstants;
import jp.co.ntt_f.ops.client.common.constants.DialogConstants;
import jp.co.ntt_f.ops.client.monitoring.base.AbstractMonitoringFrame;
import jp.co.ntt_f.ops.client.monitoring.common.termmanage.cp.TermManageCP;
import jp.co.ntt_f.ops.client.monitoring.common.termmanage.gui.widgets.TermManageDialog;
import jp.co.ntt_f.ops.client.monitoring.termmanage.alarmpublishing.publishingconnect.PublishingConnect;
import jp.co.ntt_f.ops.client.monitoring.termmanage.termmanage.dispmonitorarea.DispMonitorAreaCL;
import jp.co.ntt_f.ops.client.monitoring.termmanage.termmanage.dispmonitorsttnmonitorterm.DispMonitorSttnMonitorTermCL;
import jp.co.ntt_f.ops.client.monitoring.termmanage.termmanage.savemonitorpattern.SaveMonitorPatternCL;
import jp.co.ntt_f.ops.client.monitoring.termmanage.termmanage.setupmonitorareamonitorterm.SetupMonitorAreaMonitorTermCL;
import jp.co.ntt_f.ops.client.monitoring.termmanage.termmanage.setuptermgroup.SetupTermGroupCL;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.message.cs.termmanage.termmanage.setupmonitorpattern.SetupMonitorPatternBO;
// III-V1-5-1 削除
//import jp.co.ntt_f.ops.sysutil.dr.change.DRChangeCL;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

//IV-V1-2-1 削除開始
//import com.klg.jclass.table.JCCellBorder;
//import com.klg.jclass.table.JCCellPosition;
//import com.klg.jclass.table.JCCellRange;
//import com.klg.jclass.table.JCTableEnum;
//IV-V1-2-1 削除終了

//IV-V1-2-1 追加開始
import java.awt.Point;
import java.awt.Color;
//IV-V1-2-1 追加終了

/**
 * <p>[概 要] 監視パターン設定機能の端末管理画面クラスです。</p>
 * <p>[詳 細] 常駐パスの同期処理を行っています。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] JDK 21.0.8, Raspberry 1.4.1</p>
 * <p>[履 歴] 2006/03/23 CWK2-0035SP 対応。
 *            2006/04/20 CWK2-0094FC 対応。
 *            2006/05/15 CWK2-0133FC 対応。
 *            2006/05/22 CWK2-0254SI4 対応。
 *            2006/09/11 CWK2-0156MA 対応。
 *            2012/03/08 II-V1-5-2 変更。
 *            2012/03/29 II-V1-4 変更。
 *            2017/07/25 III-V1-5-1 変更
 *            2026/02/09 IV-V1-2-1 変更。</p>
 * <p>Copyright(c) 2005,2027 NTT Anode Energy Corporation. All rights reserved.</p>
 * <p>$Revision: 1.3 $</p>
 * @author 木下 章子
 * @author 2006/03/23 瀧宮 善正 CWK2-0035SP バグ修正
 * @author 2006/04/20 上間 祐芳 CWK2-0094FC 初期表示時に運用中のパターンを選択状態にして表示。
 * @author 2006/05/15 瀧宮 善正 CWK2-0133FC 再表示ボタンを活性化
 * @author 2006/05/22 瀧宮 善正 CWK2-0254SI4 ダブルバッファリング対応
 * @author 2006/09/11 重井 真   CWK2-0156MA 故障対応
 * @author 林 範そく II-V1-5-2 変更
 * @author 2012/03/29 尹 喜眞 II-V1-4 変更
 * @author 2017/07/25 土屋 裕児 III-V1-5-1 変更
 * @author 2026/02/09 彭 淮靖 IV-V1-2-1 変更
 */
public final class SetupMonitorPatternCL extends AbstractMonitoringFrame {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SetupMonitorPatternCL.java,v 1.3 2017/07/25 07:44:58 y-tuchiya Exp $";

    /**
     * 機能IDです。
     */
    public static final String FUNCTION_ID = "B021200";

    /**
     * 電文IDです。
     */
    public static final String MESSAGE_ID = "AB0012";

    /**
     * 画面名称です。
     */
    public static final String FUNCTION_NAME = "監視パターン設定";

    /**
     * パターン一覧テーブルカラムヘッダのデータです。
     */
    private static final String[][] PT_TABLE_COLUMN_HEDAER = {{"No.", "パターン", "運用中", ""}};

    /**
     * パターン一覧テーブルカラムヘッダグループの列数です。
     */
    private static final int PT_TABLE_COLUMN_SIZE = PT_TABLE_COLUMN_HEDAER[0].length;

    /**
     * パターン詳細テーブルカラムヘッダのデータです。
     */
    // IV-V1-2-1 変更開始
    //private static final String[][] PD_TABLE_COLUMN_HEDAER =
    //                                {{"No.", "監視端末種別", "統制",  "端末グループ", "端末名", "故障", "停電", "通信\n異常", "監視\n区域", "", ""},
    //                                 {"", "", "", "", "", "", "", "", "", "", ""}};
    private static final String[][] PD_TABLE_COLUMN_HEDAER =
        {{"No.", "監視端末種別", "統制",  "端末グループ", "端末名", "故障", "停電", "通信", "監視", "", ""},
        {"", "", "", "", "", "", "", "異常", "区域", "", ""}};
    // IV-V1-2-1 変更終了
    /**
     * パターン詳細テーブルカラムヘッダグループの列数です。
     */
    private static final int PD_TABLE_COLUMN_SIZE = PD_TABLE_COLUMN_HEDAER[0].length;

    /**
     * パターン一覧テーブルを示す定数です。
     */
    private static final int PT_TABLE = 0;

    /**
     * パターン詳細テーブルを示す定数です。
     */
    private static final int PD_TABLE = 1;

    //CWK2-0133FC 削除開始
//    /**
//     * パターン修正区分の添字定数です。
//     */
//    private static final int REV_KIND_POSITION = 4;
    //CWK2-0133FC 削除終了

    /**
     * 統制措置者端末を示す定数です。
     */
    private static final int CTRL = 12;

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(SetupMonitorPatternCL.class);

    /**
     * メインパネルです。
     */
    private BasePanel mainPanel = null;

    /**
     * パターン一覧テーブルです。
     */
    private BaseTable patternTable = null;

    /**
     * パターン一覧バッファテーブルです。
     */
    private BaseTable bufferTable = null;

    /**
     * パターン詳細テーブルです。
     */
    private BaseTable patternDetailTable = null;

    /**
     * パターン詳細バッファテーブルです。
     */
    private BaseTable bufferPdTable = null;

    // IV-V1-2-1 追加開始
    /**
     * パターン一覧テーブルのヘッダーテーブルです。
     */
    private BaseTable patternHeaderTable = null;
    
    /**
     * パターン詳細テーブルのヘッダーテーブルです。
     */
    private BaseTable patternDetailHeaderTable = null;
    // IV-V1-2-1 追加終了

    /**
     * 再表示ボタンです。
     */
    private BaseButton replayButton = null;

    /**
     * 閉じるボタンです。
     */
    private BaseButton closeButton = null;

    /**
     * パターン一覧ポップアップメニューです。
     */
    private BasePopupMenu ptPopupMenu = null;

    /**
     * パターン詳細ポップアップメニューです。
     */
    private BasePopupMenu pdPopupMenu = null;

    /**
     * ダイアログボックス(通常)です。
     */
    private BaseDialog dialog = null;

    /**
     * ダイアログボックス(テキストフィールドつき)です。
     */
    private TermManageDialog termDialog = null;

    /**
     * パターン一覧列データ格納配列です。
     */
    private List ptCol;

    //CWK2-0133FC 削除開始
//    /**
//     * パターン一覧行データ格納配列です。
//     */
//    private List ptRow;
    //CWK2-0133FC 削除終了

    /**
     * パターン詳細列データ格納配列です。
     */
    private List pdCol;

    //CWK2-0133FC 削除開始
//    /**
//     * パターン詳細行データ格納配列です。
//     */
//    private List pdRow;
    //CWK2-0133FC 削除終了

    /**
     * リクエスト用ビジネスオブジェクトです。
     */
    private SetupMonitorPatternBO reqMessage = null;

    /**
     * 自画面フレームです(ポップアップインナークラスで使用)。
     */
    AbstractMonitoringFrame frame = null;

    /**
     * 画面間パラメータ取得です。
     */
    private TermManageCP param = null;

    /**
     * 端末管理IDです。
     */
    private String termIdWk = null;

    /**
     * 端末グループIDです。
     */
    private long termGidWk = NullValueConstants.LONG_NULL;

    /**
     * 端末パターンCDです。
     */
    private String kansipCdWk = null;

    /**
     * 現在選択行のテーブル行グループです。
     */
    private IBaseTableRowGroup currentGroup  = null;

    /**
     * 名称変更ダイアログです。
     */
    private TermManageDialog updatePetternNameDialog = null;

    /**
     * ポップアップメニューのメンバ(グループ設定)です。
     */
    BaseMenuItem setupGroupMenu = null;

    /**
     * ポップアップメニューのメンバ(区域設定)です。
     */
    BaseMenuItem setupAreaMenu = null;

    /**
     * ポップアップメニューのメンバ(パターン名変更)です。
     */
    BaseMenuItem petternNameMenu = null;

    /**
     * ポップアップメニューのメンバ(パターン複写)です。
     */
    BaseMenuItem copyPetternMenu = null;

    /**
     * ポップアップメニューのメンバ(パターン切替)です。
     */
    BaseMenuItem changePetternMenu = null;

    /**
     * ポップアップメニューのメンバ(パターン削除)です。
     */
    BaseMenuItem deletePetternMenu = null;

    /**
     * ダイアログのOK押下時の処理種別です。
     */
    private String dialogProcessKind = null;

    /**
     * 監視パターン変更フラグです。
     */
    private int kansipHenkoFlg = 0;

    /**
     * 自画面の親フレームです。
     */
    AbstractMonitoringFrame parentFrame = null;

    // II-V1-5-2 追加開始
    /**
     * 配信サーバ同時実行数制限によるダイアログ表示フラグです。
     */
    private boolean limitDialogFlg = false;

    /**
     * パターン名変更時にキーとなるパターン名です。
     */
    private String dialogPatternName = null;
    // II-V1-5-2 追加終了
    
    // IV-V1-2-1 追加開始
    /**
     * パターン一覧テーブルのスクロールペインです。
     */
    private JScrollPane sPanePt = null;
    
    /**
     * パターン詳細テーブルのスクロールペインです。
     */
    private JScrollPane sPanePd = null;
    
    /**
     * パターン一覧テーブルカラムヘッダーのサイズです。
     */
    private static final int[] PT_TABLE_COLUMN_WIDTH = {25, 255, 45};
    
    /**
     * パターン詳細テーブルカラムヘッダーのサイズです。
     */
    private static final int[] PD_TABLE_COLUMN_WIDTH = {25, 105, 40, 187, 128, 40, 40, 40, 40};
    
    /**
     * パターン詳細テーブルの行のサイズです。
     */
    private static final int PD_TABLE_HEADER_ROW_HEIGHT = 21;
    // IV-V1-2-1 追加終了
    
    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public SetupMonitorPatternCL() {
        super(true);
        initialize();
    }

    /**
     * <p>[概 要] 初期処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void initialize() {

        //機能IDを設定する
        this.setFunctionId(FUNCTION_ID);

        this.setTitle("監視パターン設定");
        //ポップアップインナークラス用に、自画面を保存する。
        frame = this;
        // IV-V1-2-1 変更行
        //this.setBounds(ClientUtil.getKeepRectangle(FUNCTION_ID, 689, 485));
        this.setBounds(ClientUtil.getKeepRectangle(FUNCTION_ID, 689 + GraphicsUtil.WINDOW_MARGIN_RIGHT + GraphicsUtil.WINDOW_MARGIN_LEFT, 485 + GraphicsUtil.WINDOW_MARGIN_TOP + GraphicsUtil.WINDOW_MARGIN_BOTTOM));
        this.setContentPane(getMainPanel());
        //フォーカスを設定する。
        this.setFocusTraversalPolicy(addFocus());
    }

    /**
     * <p>[概 要] フォーカスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return フォーカストラヴァーサルポリシー
     */
    private BaseFocusTraversalPolicy addFocus() {
        // フォーカストラヴァーサルポリシーを生成
        BaseFocusTraversalPolicy order = new BaseFocusTraversalPolicy();
        // 「再表示ボタン」をフォーカスオーダー次に設定
        order.addOrderComponent(replayButton);
        // 「閉じるボタン」をフォーカスオーダー次に設定
        order.addOrderComponent(closeButton);
        // フォーカストラヴァーサルポリシーをフレームに設定
        return order;
    }

    /**
     * <p>[概 要] メインパネルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return メインパネル
     */
    private BasePanel getMainPanel() {
        if (mainPanel == null) {
            mainPanel = new BasePanel();
            mainPanel.setLayout(null);
           
            // IV-V1-2-1 削除開始
            //mainPanel.add(getTable(), null);
            //mainPanel.add(getBufferTable(), null);
            //mainPanel.add(getPdTable(), null);
            //mainPanel.add(getBufferPdTable(), null);
            // IV-V1-2-1 削除終了
            
            // IV-V1-2-1 追加開始
            // パターン一覧テーブルのヘッダーテーブル作成
            patternHeaderTable = getPetternTable();
             
            // パターン一覧テーブルのヘッダーテーブル用のスクロールペインを生成
            // これをしないと警報情報表示用のテーブルとサイズがずれてしまうため
            JScrollPane sPanePtHeader = new JScrollPane(JScrollPane.VERTICAL_SCROLLBAR_NEVER, JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);
            sPanePtHeader.setLocation(10, 35);
            sPanePtHeader.setSize(330, 16);
            sPanePtHeader.setVisible(true);
            sPanePtHeader.setViewportView(patternHeaderTable);
            sPanePtHeader.setBorder(new LineBorder(Color.BLACK, 0));
            // スクロールペインのスクロールバー表示領域の背景色を設定
            sPanePtHeader.getViewport().setBackground(BaseColorConstants.BACK_WIDGETS);
            mainPanel.add(sPanePtHeader,null);
            
            // パターン詳細テーブルのヘッダーテーブル作成
            patternDetailHeaderTable = getPetternDetailTable();
            
            // パターン詳細テーブルのヘッダーテーブル用のスクロールペインを生成
            // これをしないと警報情報表示用のテーブルとサイズがずれてしまうため
            JScrollPane sPanePdHeader = new JScrollPane(JScrollPane.VERTICAL_SCROLLBAR_NEVER, JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);
            sPanePdHeader.setLocation(10, 166);
            sPanePdHeader.setSize(649, 42);
            sPanePdHeader.setVisible(true);
            sPanePdHeader.setViewportView(patternDetailHeaderTable);
            sPanePdHeader.setBorder(new LineBorder(Color.BLACK, 0));
            // スクロールペインのスクロールバー表示領域の背景色を設定
            sPanePdHeader.getViewport().setBackground(BaseColorConstants.BACK_WIDGETS);
            mainPanel.add(sPanePdHeader,null);
            // IV-V1-2-1 追加終了
            
            mainPanel.add(getReplayButton(), null);
            mainPanel.add(getCloseButton(), null);
            this.getPtPopupMenu();
            this.getPdPopupMenu();
        }
        return mainPanel;
    }
    

    /**
     * <p>[概 要] バッファテーブルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return バッファテーブル
     */
    private BaseTable getBufferTable() {

        if (bufferTable == null) {
            // IV-V1-2-1 変更開始
            //bufferTable = getPetternTable();
            BaseTableDataModel model = new BaseTableDataModel();
            bufferTable = new BaseTable(model, PT_TABLE_COLUMN_WIDTH);
            //マウスリスナの登録
            PetternTableMouseListener mouseListener = new PetternTableMouseListener();
            bufferTable.addMouseListener(mouseListener);
            // IV-V1-2-1 変更終了
        }
        return bufferTable;
    }

    /**
     * <p>[概 要] テーブルを返します。</p>
     * <p>[詳 細] 必ずカラムヘッダーを設定して下さい。</p>
     * <p>[備 考] 特にありません。</p>
     * @return テーブル
     */
    private BaseTable getTable() {

        if (patternTable == null) {
            // IV-V1-2-1 変更開始
            //patternTable = getPetternTable();
            BaseTableDataModel model = new BaseTableDataModel();
            patternTable = new BaseTable(model, PT_TABLE_COLUMN_WIDTH);
            //マウスリスナの登録
            PetternTableMouseListener mouseListener = new PetternTableMouseListener();
            patternTable.addMouseListener(mouseListener);
            // IV-V1-2-1 変更終了
            patternTable.setVisible(false);
        }
        return patternTable;
    }

    /**
     * <p>[概 要] パターン詳細バッファテーブルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return バッファテーブル
     */
    private BaseTable getBufferPdTable() {

        if (bufferPdTable == null) {
            // IV-V1-2-1 変更開始
            //bufferPdTable = getPetternDetailTable();
            BaseTableDataModel model = new BaseTableDataModel();
            bufferPdTable = new BaseTable(model, PD_TABLE_COLUMN_WIDTH);
            //マウスリスナの登録
            PetternDetailTableMouseListener mouseListener = new PetternDetailTableMouseListener();
            bufferPdTable.addMouseListener(mouseListener);
            // IV-V1-2-1 変更終了
        }
        return bufferPdTable;
    }

    /**
     * <p>[概 要] パターン詳細テーブルを返します。</p>
     * <p>[詳 細] 必ずカラムヘッダーを設定して下さい。</p>
     * <p>[備 考] 特にありません。</p>
     * @return テーブル
     */
    private BaseTable getPdTable() {

        if (patternDetailTable == null) {
            // IV-V1-2-1 変更開始
            //patternDetailTable = getPetternDetailTable();
            BaseTableDataModel model = new BaseTableDataModel();
            patternDetailTable = new BaseTable(model, PD_TABLE_COLUMN_WIDTH);
            //マウスリスナの登録
            PetternDetailTableMouseListener mouseListener = new PetternDetailTableMouseListener();
            patternDetailTable.addMouseListener(mouseListener);
            // IV-V1-2-1 変更終了
            patternDetailTable.setVisible(false);
        }
        return patternDetailTable;
    }

    /**
     * <p>[概 要] パターン一覧テーブルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return パターン一覧テーブル
     */
    private BaseTable getPetternTable() {

        // IV-V1-2-1 変更開始
        //テーブルの生成
        //BaseTable table = new BaseTable();
        // テーブルのデータモデルを生成
        BaseTableDataModel model = new BaseTableDataModel();
        BaseTable table = new BaseTable(model, PT_TABLE_COLUMN_WIDTH);
        // IV-V1-2-1 変更終了
        
        // IV-V1-2-1 削除開始
        //セルの選択状態を暗くする
        //table.getCellAreaHandler().setTableCellInfo(new BaseTableCellInfo());
        // IV-V1-2-1 削除終了
        //カラムヘッダ行グループの生成
        BaseTableRowGroup columnHeader = new BaseTableRowGroup(PT_TABLE_COLUMN_SIZE);
        
        for (int grouploop = 0; grouploop < PT_TABLE_COLUMN_HEDAER.length; grouploop++) {
            //カラムヘッダ行の生成
            BaseTableRow colRow = new BaseTableRow(PT_TABLE_COLUMN_SIZE);
            for (int rowLoop = 0; rowLoop < PT_TABLE_COLUMN_SIZE; rowLoop++) {
                //カラムヘッダセルの値を設定
                colRow.setValueAt(PT_TABLE_COLUMN_HEDAER[grouploop][rowLoop], rowLoop);

                //カラムヘッダ行のセルスタイルの設定
                BaseCellStyle cellStyle = new BaseCellStyle();
                cellStyle.setEditable(false);
                // IV-V1-2-1 変更行
                //cellStyle.setCellBorder(new JCCellBorder(JCTableEnum.BORDER_OUT));
                cellStyle.setBorder(new MyBevelBorder(BevelBorder.RAISED, true, true, true, true));
                
                // IV-V1-2-1 追加開始
                // セルスタイルに背景色を設定
                cellStyle.setBackground(new Color(205, 205, 205));
                // セルスタイルに水平表示位置を設定
                cellStyle.setHorizontalAlignment(SwingConstants.CENTER);
                // セルスタイルに垂直表示位置を設定
                cellStyle.setVerticalAlignment(SwingConstants.CENTER);
                // IV-V1-2-1 追加終了
                
                // IV-V1-2-1 削除開始
                //cellStyle.setHorizontalAlignment(JLabel.CENTER);
                //cellStyle.setVerticalAlignment(JLabel.CENTER);
                // IV-V1-2-1 削除終了
                colRow.setCellStyleAt(cellStyle, rowLoop);
            }
            //カラムヘッダ行グループに追加する
            columnHeader.addTableRow(colRow); 
        }
        
        // IV-V1-2-1 削除開始
        ////列幅
        //int[] columnWidth = {25, 255, 45, 0};
        ////テーブルへヘッダ行の設定
        //table.setColumnHeader(columnHeader, columnWidth);
        //     
        ////垂直スクロールバーを必要なときに設定
        //table.setVertSBDisplay(JCTableEnum.SCROLLBAR_AS_NEEDED);
        ////テーブルの設定
        //table.setEnabled(true);
        //table.setLocation(10, 35);
        //table.setSize(345, 126);
        // IV-V1-2-1 削除終了 
        
        // IV-V1-2-1 追加行
        table.setColumnHeader(columnHeader);
        
        // IV-V1-2-1 削除開始
        //マウスリスナの登録
        //PetternTableMouseListener mouseListener = new PetternTableMouseListener();
        //table.addMouseListener(mouseListener);
        // IV-V1-2-1 削除終了

        return table;
    }

    /**
     * <p>[概 要] パターン詳細テーブルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return パターン詳細テーブル
     */
    private BaseTable getPetternDetailTable() {

        // IV-V1-2-1 変更開始
        //テーブルの生成
        //BaseTable table = new BaseTable();
      
        BaseTableDataModel model = new BaseTableDataModel();
        BaseTable table = new BaseTable(model, PD_TABLE_COLUMN_WIDTH);
        // IV-V1-2-1 変更終了
        
        // テーブルのデータモデルを生成
        // IV-V1-2-1 削除開始
        //セルの選択状態を暗くする
        //table.getCellAreaHandler().setTableCellInfo(new BaseTableCellInfo());
        // IV-V1-2-1 削除終了
        //カラムヘッダ行グループの生成
        BaseTableRowGroup columnHeader = new BaseTableRowGroup(PD_TABLE_COLUMN_SIZE);

        for (int grouploop = 0; grouploop < PD_TABLE_COLUMN_HEDAER.length; grouploop++) {
            //カラムヘッダ行の生成
            BaseTableRow colRow = new BaseTableRow(PD_TABLE_COLUMN_SIZE);
            for (int rowLoop = 0; rowLoop < PD_TABLE_COLUMN_SIZE; rowLoop++) {
                //カラムヘッダセルの値を設定
                colRow.setValueAt(PD_TABLE_COLUMN_HEDAER[grouploop][rowLoop], rowLoop);
                
                // IV-V1-2-1 追加行
                // 行の高さを設定
                colRow.setHeight(PD_TABLE_HEADER_ROW_HEIGHT);

                //カラムヘッダ行のセルスタイルの設定
                BaseCellStyle cellStyle = new BaseCellStyle();
                cellStyle.setEditable(false);
                // IV-V1-2-1 変更開始
                //cellStyle.setCellBorder(new JCCellBorder(JCTableEnum.BORDER_OUT));
                if(grouploop == 0) {
                  cellStyle.setBorder(new MyBevelBorder(BevelBorder.RAISED, true, true, false, true));
                  
                } else {
                  cellStyle.setBorder(new MyBevelBorder(BevelBorder.RAISED, false, true, true, true));
                  
                }
                // IV-V1-2-1 変更終了
                // IV-V1-2-1 追加開始
                // セルスタイルに背景色を設定
                cellStyle.setBackground(new Color(205, 205, 205));
                // セルスタイルに水平表示位置を設定
                cellStyle.setHorizontalAlignment(SwingConstants.CENTER);
                // セルスタイルに垂直表示位置を設定
                cellStyle.setVerticalAlignment(SwingConstants.CENTER);
                // IV-V1-2-1 追加終了
                // IV-V1-2-1 削除開始
                //cellStyle.setHorizontalAlignment(JLabel.CENTER);
                //cellStyle.setVerticalAlignment(JLabel.CENTER);
                // IV-V1-2-1 削除終了
                colRow.setCellStyleAt(cellStyle, rowLoop);
            }
            //カラムヘッダ行グループに追加する
            columnHeader.addTableRow(colRow);
        }
        // IV-V1-2-1 削除開始
        ////列幅
        //int[] columnWidth = {25, 105, 40, 187, 128, 40, 40, 40, 40 };
        ////テーブルへヘッダ行の設定
        //table.setColumnHeader(columnHeader, columnWidth);
        //
        ////テーブルの設定
        //table.setEnabled(true);
        //table.setLocation(10, 166);
        //table.setSize(664, 252);
        //
        ////カラムヘッダのスパン(マージ)を設定
        //table.addSpannedRange(new JCCellRange(0, 0, 1, 0));
        //table.addSpannedRange(new JCCellRange(0, 1, 1, 1));
        //table.addSpannedRange(new JCCellRange(0, 2, 1, 2));
        //table.addSpannedRange(new JCCellRange(0, 3, 1, 3));
        //table.addSpannedRange(new JCCellRange(0, 4, 1, 4));
        //table.addSpannedRange(new JCCellRange(0, 5, 1, 5));
        //table.addSpannedRange(new JCCellRange(0, 6, 1, 6));
        //table.addSpannedRange(new JCCellRange(0, 7, 1, 7));
        //table.addSpannedRange(new JCCellRange(0, 8, 1, 8));
        //
        ////垂直スクロールバーを必要なときに設定
        //table.setVertSBDisplay(JCTableEnum.SCROLLBAR_AS_NEEDED);
        //
        ////テーブル行の高さを設定
        //table.setPixelHeight(JCTableEnum.ALL, 21);
        // IV-V1-2-1 削除終了
        // IV-V1-2-1 追加行
        table.setColumnHeader(columnHeader);
        
        // IV-V1-2-1 削除開始
        //マウスリスナの登録
        //PetternDetailTableMouseListener mouseListener = new PetternDetailTableMouseListener();
        //table.addMouseListener(mouseListener);
        // IV-V1-2-1 削除終了

        return table;
    }

    /**
     * <p>[概 要] 再表示ボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 再表示ボタン
     */
    private BaseButton getReplayButton() {
        if (replayButton == null) {
            replayButton = new BaseButton("再表示");
            replayButton.setLocation(240, 5);
            replayButton.addActionListener(new ActionListener() {
                   public void actionPerformed(ActionEvent e) {
                       replayActionPerformed();
                   }
                });
        }
        return replayButton;
    }

    /**
     * <p>[概 要] 閉じるボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 閉じるボタン
     */
    private BaseButton getCloseButton() {
        if (closeButton == null) {
            closeButton = new BaseButton("閉じる");
            closeButton.setLocation(563, 423);
            closeButton.addActionListener(new CloseButtonActionAdapter(this));
        }
        return closeButton;
    }

    /**
     * <p>[概 要] パターン一覧ポップアップメニューを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return パターン一覧ポップアップメニュー
     */
    private BasePopupMenu getPtPopupMenu() {
        if (ptPopupMenu == null) {
            setupGroupMenu = new BaseMenuItem();
            setupGroupMenu.setText("グループ設定");
            setupGroupMenu.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {
                    setupGroupActionPerformed();
                }
            });
            setupAreaMenu = new BaseMenuItem();
            setupAreaMenu.setText("区域設定");
            setupAreaMenu.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {
                    setupAreaActionPerformed();
                }
            });
            petternNameMenu = new BaseMenuItem();
            petternNameMenu.setText("パターン名変更");
            petternNameMenu.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {
                    petternNameActionPerformed();
                }
            });
            copyPetternMenu = new BaseMenuItem();
            copyPetternMenu.setText("パターン複写");
            copyPetternMenu.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {
                    copyPetternActionPerformed();
                }
            });
            changePetternMenu = new BaseMenuItem();
            changePetternMenu.setText("パターン切替");
            changePetternMenu.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {
                    changePetternActionPerformed(e);
                }
            });
            deletePetternMenu = new BaseMenuItem();
            deletePetternMenu.setText("パターン削除");
            deletePetternMenu.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {
                    deletePetternActionPerformed();
                }
            });

            //ポップアップメニューに項目を追加
            ptPopupMenu = new BasePopupMenu();
            ptPopupMenu.add(setupGroupMenu);
            ptPopupMenu.add(setupAreaMenu);
            ptPopupMenu.add(petternNameMenu);
            ptPopupMenu.add(copyPetternMenu);
            ptPopupMenu.add(changePetternMenu);
            ptPopupMenu.add(deletePetternMenu);
        }
        return ptPopupMenu;
    }

    /**
     * <p>[概 要] ダイアログを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param dialogMessageId        メッセージID
     * @param dialogMessageType      ダイアログメッセージタイプ
     * @param dialogButtonType       ダイアログボタンタイプ
     * @param dialogMessage          ダイアログメッセージ
     * @return ダイアログ
     */
    private BaseDialog getDialog(String    dialogMessageId,
                                  int      dialogMessageType,
                                  int      dialogButtonType,
                                  String[]  dialogMessage) {

        //ダイアログの取得
        BaseDialog commonDialog = BaseDialog.createDialog(this,
                                                          this.getTitle(),
                                                          null,
                                                          dialogButtonType,
                                                          dialogMessageType,
                                                          dialogMessageId,
                                                          dialogMessage
                                                          );
        return commonDialog;
    }

    /**
     * <p>[概 要] パターン名称変更ダイアログを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[履 歴] 2012/03/08 II-V1-5-2 変更</p>
     * <p>[備 考] 特にありません。</p>
     * @return ダイアログ
     */
    private TermManageDialog getUpdatePetternNameDialog() {

        // II-V1-5-2 変更開始
        // String[] values = {"40", currentGroup.getTableRow(0).getValueAt(1).toString()};
        String[] values = {"40", dialogPatternName};
        // II-V1-5-2 変更終了

        //パターン名称変更ダイアログの取得
        updatePetternNameDialog
               = TermManageDialog.createDialog(this,
                                               this.getTitle(),
                                               null,
                                               "CB09004",
                                               TermManageDialog.MESSAGE_TYPE_TEXT,
                                               values
                                               );
        return updatePetternNameDialog;
    }

    /**
     * <p>[概 要] パターン詳細ポップアップメニューを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return パターン詳細ポップアップメニュー
     */
    private BasePopupMenu getPdPopupMenu() {
        if (pdPopupMenu == null) {
            BaseMenuItem dispAreaMenu = new BaseMenuItem();
            dispAreaMenu.setText("監視区域表示");
            dispAreaMenu.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {
                    dispAreaActionPerformed(e);
                }
            });
            pdPopupMenu = new BasePopupMenu();
            pdPopupMenu.add(dispAreaMenu);
        }
        return pdPopupMenu;
    }

    /**
     * <p>[概 要] ダイアログボタン押下結果を返すメソッドです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[履 歴] 2012/03/08 II-V1-5-2 変更</p>
     * <p>[備 考] 特にありません。</p>
     * @param    answer ボタン押下結果
     */
    public void receiveDialogAnswer(int answer) {
        if (answer == DialogConstants.YES_OPTION && dialogProcessKind == "del") {
            //削除処理を実行
            deletePatten();
            dialogProcessKind = null;         //OKボタン押下時判定FLGを初期化

        } else if (answer == DialogConstants.YES_OPTION && dialogProcessKind == "cngPtn") {
            //パターン切替処理実行
            changePattern();
            dialogProcessKind = null;         //OKボタン押下時判定FLGを初期化
        } else if (answer == DialogConstants.OK_OPTION && dialogProcessKind == "updNm") {

            // II-V1-5-2 追加開始
            if (limitDialogFlg) {
                // 配信サーバ同時実行数制限によるダイアログの場合
                // 親フレームを非活性化にし、当該処理を終了します。
                limitDialogFlg = false;
                this.setEnabled(false);
                return;
            }
            // II-V1-5-2 追加終了

            //名称変更チェック処理
            String messageId = updatePatternNameCheck(updatePetternNameDialog.getInputAnswer());

            if (messageId == null) {

                // II-V1-5-2 追加行
                dialogPatternName = updatePetternNameDialog.getInputAnswer();

                //名称変更処理
                updatePatternName(updatePetternNameDialog.getInputAnswer());
                dialogProcessKind = null;         //OKボタン押下時判定FLGを初期化
            }
        //OKボタン押下処理
        } else if (answer == DialogConstants.BUTTON_KIND_OK) {
            return;
        } else {
            return;
        }
    }

    /**
     * <p>[概 要] 現在監視パターン設定機能の画面に表示されているパターン一覧テーブルを返します。</p>
     * <p>[詳 細] ダブルバッファリングされたパターン一覧テーブルのうち、このメソッドが呼び出された
     *            時点で監視パターン設定機能の画面に表示されているパターン一覧テーブルを返します。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0254SI4 対応により追加。</p>
     * @return 監視パターン設定機能の画面に表示されているテーブル
     */
    private BaseTable getVisiblePtTable() {

        // パターン一覧テーブルが表示されている場合
        if (getTable().isVisible()) {
            // テーブルを返す。
            return getTable();
        } else {
            // バッファテーブルを返す。
            return getBufferTable();
        }
    }

    /**
     * <p>[概 要] 現在監視パターン設定機能の画面に表示されているパターン詳細テーブルを返します。</p>
     * <p>[詳 細] ダブルバッファリングされたパターン詳細テーブルのうち、このメソッドが呼び出された
     *            時点で監視パターン設定機能の画面に表示されているパターン詳細テーブルを返します。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0254SI4 対応により追加。</p>
     * @return 監視パターン設定機能の画面に表示されているテーブル
     */
    private BaseTable getVisiblePdTable() {

        // パターン詳細テーブルが表示されている場合
        if (getPdTable().isVisible()) {
            // テーブルを返す。
            return getPdTable();
        } else {
            // バッファテーブルを返す。
            return getBufferPdTable();
        }
    }

    /**
     * <p>[概 要] 終了時に呼ばれるメソッドです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public void closeActionPerformed() {

        // 監視状況表示画面から遷移してきた場合
        if (parentFrame instanceof DispMonitorSttnMonitorTermCL) {
            //親画面
            DispMonitorSttnMonitorTermCL cl = (DispMonitorSttnMonitorTermCL)parentFrame;

            // テーブルからデータソースを取得
            //CWK2-0254SI4 修正開始
//            BaseTableDataModel tableDataModel = (BaseTableDataModel) patternTable.getDataSource();
            // IV-V1-2-1 変更開始
            //BaseTableDataModel tableDataModel = (BaseTableDataModel) getVisiblePtTable().getDataSource();
            //CWK2-0254SI4 修正終了
            BaseTableDataModel tableDataModel = (BaseTableDataModel) getVisiblePtTable().getBaseTableDataModel();
            // IV-V1-2-1 変更終了
            //運用中の監視パターンCDを親画面（監視状況表示）にセットする。
            int numRows = tableDataModel.getNumRows();
            // IV-V1-2-1 変更行
            //for (int i = 1; i < numRows; i++) {
            for (int i = 0; i < numRows; i++) {
                //テーブルの詳細テーブル行を1件取得する。
                IBaseTableRow tableRow = tableDataModel.getTableRow(i);
                IBaseTableRowGroup group = tableRow.getTableRowGroup();
                if (group.getTableRow(0).getValueAt(2) != null) {
                    if (group.getTableRow(0).getValueAt(2).equals("○")) {
                        //運用中の監視パターンCDをパラメータにセット
                        param.setMonitorPtnCd((String)group.getTableRow(0).getValueAt(0));
                        cl.setParameter(param);
                    }
                }
            }

            //親画面を初期化
            cl.getInitInfomation();
            parentFrame.setEnabled(true);
            PublishingConnect.getInstance().removeDispMonitorSttnMonitorTermChildCL();

            //CWK2-0035SP 修正開始
            param.setFrame(null);
            //CWK2-0035SP 修正終了
            dispose();

        // 激甚切替画面から遷移してきた場合
        // III-V1-5-1 削除開始
        //} else if (parentFrame instanceof DRChangeCL) {
        //    //親画面
        //    DRChangeCL cl = (DRChangeCL)parentFrame;
        //    cl.getKanshiPattern();
        //   cl.gekijinKirikaeConfirm();
        //    cl.setEnabled(true);
        //    //CWK2-0035SP 修正開始
        //    param.setFrame(null);
        //    //CWK2-0035SP 修正終了
        //    dispose();
        // III-V1-5-1 削除終了
        }
    }

    /**
     * <p>[概 要] 再表示ボタン押下処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void replayActionPerformed() {
        //初期表示情報取得
        getInitInfomation();
    }

    /**
     * <p>[概 要] グループ設定コンテキスト押下処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void setupGroupActionPerformed() {
        //パラメータをセット
        param.setMonitorPtnCd((String)currentGroup.getTableRow(0).getValueAt(0));    //監視パターンCDをセット
        param.setMonitorPtnName((String)currentGroup.getTableRow(0).getValueAt(1));  //監視パターン名称をセット

        //自画面フレームをセット
        param.setFrame(this);
        setEnabled(false);
        //端末グループ設定を呼び出す
        SetupTermGroupCL cl = new SetupTermGroupCL();
        cl.setVisible(true);
        cl.setParameter(param);
        cl.getInitInfomation();
    }

    /**
     * <p>[概 要] 区域設定コンテキスト押下処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void setupAreaActionPerformed() {
        //パラメータをセット
        param.setMonitorPtnCd((String)currentGroup.getTableRow(0).getValueAt(0));    //監視パターンCDをセット
        //CWK2-0156MA 追加行
        param.setMonitorPtnName((String)currentGroup.getTableRow(0).getValueAt(1));  //監視パターン名称をセット
        //自画面フレームをセット
        param.setFrame(this);
        setEnabled(false);
        //監視区域設定を呼び出す
        SetupMonitorAreaMonitorTermCL cl = new SetupMonitorAreaMonitorTermCL();
        cl.setParameter(param);
        cl.setVisible(true);
        cl.getInitInfomation();
    }

    /**
     * <p>[概 要] パターン名変更コンテキスト押下処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void petternNameActionPerformed() {
        dialogProcessKind = "updNm";
        termDialog = getUpdatePetternNameDialog();

        SwingUtilities.invokeLater(new Runnable() {
            public void run() {
                termDialog.showDialog();
            }
        });
    }

    /**
     * <p>[概 要] パターン複写コンテキスト押下処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void copyPetternActionPerformed() {

        //監視パターンCDをセット
        param.setMonitorPtnCd((String)currentGroup.getTableRow(0).getValueAt(0));
        if (MHH.isDebug()) {
            MHH.debug("パターン複写：" + "\n" + "パターンCD:" + param.getMonitorPtnCd());
        }
        //自画面をパラメータにセット
        param.setFrame(this);
        //自画面を非活性化
        setEnabled(false);
        //パターン保存画面
        SaveMonitorPatternCL cl = new SaveMonitorPatternCL();
        cl.setParameter(param);
        cl.setVisible(true);
        cl.getInitInfomation();
    }

    /**
     * <p>[概 要] パターン切替コンテキスト押下処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param    e アクションイベント
     */
    private void changePetternActionPerformed(ActionEvent e) {
        //パターン切替処理フラグをセット
        dialogProcessKind = "cngPtn";
        String[] message = {(String)currentGroup.getTableRow(0).getValueAt(1)};

        //保存されていない監視パターンに切り替える場合
        if (kansipHenkoFlg == 0) {
            dialog = getDialog("CB09001"
                             , DialogConstants.MESSAGE_KIND_QUESTION
                             , DialogConstants.BUTTON_KIND_YESNO
                             , message);
            dialog.showDialog();
        } else {
            dialog = getDialog("CB09002"
                             , DialogConstants.MESSAGE_KIND_QUESTION
                             , DialogConstants.BUTTON_KIND_YESNO
                             , message);
            dialog.showDialog();
        }
    }

    /**
     * <p>[概 要] パターン削除コンテキスト押下処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void deletePetternActionPerformed() {
        //削除処理フラグをセット
        dialogProcessKind = "del";

        String[] message = {""};
        dialog = getDialog("CB09003"
                         , DialogConstants.MESSAGE_KIND_QUESTION
                         , DialogConstants.BUTTON_KIND_YESNO
                         , message);
        dialog.showDialog();
    }

    /**
     * <p>[概 要] 監視区域表示コンテキスト押下処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param    e アクションイベント
     */
    private void dispAreaActionPerformed(ActionEvent e) {

        //端末管理IDをセット
        param.setTermManageId(termIdWk);
        //端末グループIDをセット
        param.setTermGroupId(termGidWk);
        //監視パターンCDをセット
        param.setMonitorPtnCd(kansipCdWk);
        //自画面をパラメータにセット
        param.setFrame(this);
        //自画面を非活性化
        setEnabled(false);
        //監視区域表示画面
        DispMonitorAreaCL cl = new DispMonitorAreaCL();
        cl.setParameter(param);
        cl.setVisible(true);
        cl.getInitInfomation();
    }

    /**
     * <p>[概 要] 行グループ(テーブル一覧)を作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param    rowValue             テーブルに入れる値
     * @param    detailloop           行数
     * @return 行グループオブジェクト
     */
    private BaseTableRowGroup makeGroupPt(SetupMonitorPatternBO rowValue, int detailloop) {
        PopupTableRowGroup detailRowGroup = new PopupTableRowGroup(PT_TABLE_COLUMN_SIZE);
        //グループ行内ループ

        BaseTableRow detailRow = new BaseTableRow(PT_TABLE_COLUMN_SIZE);
        
        // IV-V1-2-1 追加行
        // ボーダー情報変数を生成
        MyBevelBorder cellBorder = null;

        //CWK2-0133FC 修正開始
//        // CWK2-0094FC 修正開始
//        //行グループに行データを設定
//        detailRowGroup.addTableRow(detailRow);
//        // テーブルにデータをセットした1行分の行グループを追加。
//        getTable().addTableRowGroup(detailRowGroup);
//        // CWK2-0094FC 修正終了
        //CWK2-0133FC 修正終了

        //列ループ
        for (int rowLoop = 0; rowLoop < PT_TABLE_COLUMN_SIZE; rowLoop++) {

            //セルに値を設定する
            switch (rowLoop) {
            case 0:        //No.(監視パターンCD)を設定
                detailRow.setValueAt(rowValue.getKansipCd(), rowLoop);
                break;
            case 1:        //パターン名を設定
                detailRow.setValueAt(rowValue.getKansipNm(), rowLoop);
                break;
            case 2:        //運用中を設定
                if (rowValue.getKansipUnyoFlg() == 1) {
                    detailRow.setValueAt("○", rowLoop);
                    //運用中のレコードをを選択行にする
                    //CWK2-0133FC 修正開始
//                    // CWK2-0094FC 修正開始
//                    //patternTable.setSelection(detailRowGroup);
//                    getTable().setSelection(detailRowGroup);
//                    // CWK2-0094FC 修正終了
                    detailRowGroup.setSelected(true);
                    //CWK2-0133FC 修正終了
                }
                break;
            case 3:        //更新年月日を設定
                if (rowValue.getKansipNm() != null) {
                    detailRow.setValueAt(rowValue.getRecTimestamp(), rowLoop);
                }
                break;
            default:
                break;
            }

            //セルスタイルの設定
            BaseCellStyle cellStyle = new BaseCellStyle();                       //セルスタイルの生成()
            cellStyle.setEditable(false);                                        //セル編集可否設定()
            // IV-V1-2-1 変更行
            //cellStyle.setCellBorderSides(JCTableEnum.BORDERSIDE_ALL);            //セルボーダー設定
            cellBorder = new MyBevelBorder(BevelBorder.LOWERED, true, true, true, true);
            if (rowLoop == 0) {
                //No.のカラムを右詰に設定する
                cellStyle.setHorizontalAlignment(JLabel.RIGHT);                  //水平位置設定(左詰)
            } else if (rowLoop == 2) {
                cellStyle.setHorizontalAlignment(JLabel.CENTER);                 //水平位置設定(中央)
            }

            cellStyle.setVerticalAlignment(JLabel.CENTER);                       //垂直位置設定(中央)
            cellStyle.setForeground(BaseColorConstants.FORE_WIDGETS);                                //セル文字色設定(黒)
            // IV-V1-2-1 追加開始
            cellStyle.setBackground(BaseColorConstants.BACK_TABLE_CELL);
            if (rowValue.getKansipUnyoFlg() == 1) {
                cellStyle.setOrgBackground(cellStyle.getBackground());
                cellStyle.setBackground(cellStyle.getBackground().darker());
            }
            cellStyle.setBorder(cellBorder);
            // IV-V1-2-1 追加終了
            
            //行にスタイルを設定
            detailRow.setCellStyleAt(cellStyle, rowLoop);
        }
        //CWK2-0133FC 修正開始
//        // CWK2-0094FC 修正開始
//        //行グループに行を設定
//        //detailRowGroup.addTableRow(detailRow);
//        // CWK2-0094FC 修正終了

        detailRowGroup.addTableRow(detailRow);
        //CWK2-0133FC 修正終了
        // IV-V1-2-1 追加行
        // 行の高さを設定
        detailRow.setHeight(PD_TABLE_HEADER_ROW_HEIGHT);

        return detailRowGroup;
    }

    /**
     * <p>[概 要] 行グループ(テーブル詳細)を作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param    rowValue             テーブルに入れる値
     * @param    detailloop           行数
     * @return 行グループオブジェクト
     */
    private BaseTableRowGroup makeGroupPd(SetupMonitorPatternBO rowValue, int detailloop) {

        // IV-V1-2-1 追加行
        // ボーダー情報変数を生成
        MyBevelBorder cellBorder = null;

        PopupTableRowGroup detailRowGroup = new PopupTableRowGroup(PD_TABLE_COLUMN_SIZE);
        //グループ行内ループ

            BaseTableRow detailRow = new BaseTableRow(PD_TABLE_COLUMN_SIZE);
            //列ループ
            for (int rowLoop = 0; rowLoop < PD_TABLE_COLUMN_SIZE; rowLoop++) {

                //セルに値を設定する
                switch (rowLoop) {
                    case 0:        //No.を設定
                        detailRow.setValueAt(Integer.toString(detailloop + 1), rowLoop);
                        break;
                    case 1:        //監視端末種別
                      detailRow.setValueAt(rowValue.getKtermSbtNm(), rowLoop);
                        break;
                    case 2:        //統制
                        if (rowValue.getUserKbnCd() == CTRL) {
                            detailRow.setValueAt("○", rowLoop);
                        }
                        break;
                    case 3:        //端末グループ名称
                        detailRow.setValueAt(rowValue.getTermGnm(), rowLoop);
                        break;
                    case 4:        //端末名
                        detailRow.setValueAt(rowValue.getTermName(), rowLoop);
                        break;
                    case 5:        //故障
                        if (rowValue.getKeihoKakuninFlg1() == 1) {
                            detailRow.setValueAt("○", rowLoop);
                        }
                        break;
                    case 6:        //停電
                        if (rowValue.getKeihoKakuninFlg2() == 1) {
                            detailRow.setValueAt("○", rowLoop);
                        }
                        break;
                    case 7:        //通信異常
                        if (rowValue.getKeihoKakuninFlg3() == 1) {
                            detailRow.setValueAt("○", rowLoop);
                        }
                        break;
                    case 8:        //監視エリア
                        if (rowValue.getMonitorAreaFlag() != 0) {
                            detailRow.setValueAt("○", rowLoop);
                        }
                        break;
                    case 9:        //端末管理ID(隠し項目)
                        detailRow.setValueAt(rowValue.getTermId(), rowLoop);
                        break;
                    case 10:        //端末グループID(隠し項目)
                        detailRow.setValueAt(new Long(rowValue.getTermGid()), rowLoop);
                        break;
                    default:
                        break;
                }

                //セルスタイルの設定
                BaseCellStyle cellStyle = new BaseCellStyle();                       //セルスタイルの生成()
                cellStyle.setEditable(false);                                        //セル編集可否設定()
                // IV-V1-2-1 変更行
                //cellStyle.setCellBorderSides(JCTableEnum.BORDERSIDE_ALL);            //セルボーダー設定
                cellBorder = new MyBevelBorder(BevelBorder.LOWERED, true, true, true, true);
                if (rowLoop == 0) {
                    //No.のカラムを右詰に設定する
                    cellStyle.setHorizontalAlignment(JLabel.RIGHT);                  //水平位置設定(左詰)
                } else if (rowLoop == 2
                            || rowLoop == 5
                            || rowLoop == 6
                            || rowLoop == 7
                            || rowLoop == 8) {
                    cellStyle.setHorizontalAlignment(JLabel.CENTER);                 //水平位置設定(中央)
                }

                cellStyle.setVerticalAlignment(JLabel.CENTER);                       //垂直位置設定(中央)
                cellStyle.setForeground(BaseColorConstants.FORE_WIDGETS);                                //セル文字色設定(黒)
                
                // IV-V1-2-1 追加開始
                cellStyle.setBackground(BaseColorConstants.BACK_TABLE_CELL);
                cellStyle.setBorder(cellBorder);
                // IV-V1-2-1 追加終了
                
                //行にスタイルを設定
                detailRow.setCellStyleAt(cellStyle, rowLoop);
            }
            //行グループに行を設定
            detailRowGroup.addTableRow(detailRow);
            // IV-V1-2-1 追加行
            // 行の高さを設定
            detailRow.setHeight(PD_TABLE_HEADER_ROW_HEIGHT);

        return detailRowGroup;
    }

    /**
     * <p>[概 要] 初期情報取得処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public void getInitInfomation() {

        //メッセージを生成
        reqMessage = new SetupMonitorPatternBO();
        //処理Idの設定
        reqMessage.setProcessId("init");

        if (MHH.isDebug()) {
            MHH.debug("再表示情報取得処理要求電文" + reqMessage.toString());
        }

        //CWK2-0254SI4 削除開始
//        //テーブルのクリア
//        patternTable.removeAllData();
//        patternDetailTable.removeAllData();
        //CWK2-0254SI4 削除終了

        // 初期表示のイベント処理を非同期で行うスレッド
        SetupMonitorPatternEventThread thread = new SetupMonitorPatternEventThread(this, reqMessage);
        thread.start();
    }

    /**
     * <p>[概 要] 設定状況取得処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param    kansipCd 監視パターンCD
     */
    private void getPdInfomation(String kansipCd) {

        //メッセージを生成
        reqMessage = new SetupMonitorPatternBO();
        //処理Idの設定
        reqMessage.setProcessId("tke");

        //監視パターンCDの設定
        reqMessage.setKansipCd(kansipCd);

        // 初期表示のイベント処理を非同期で行うスレッド
        // CWK2-0094FC 修正開始
//        SetupMonitorPatternEventThread thread = new SetupMonitorPatternEventThread(this, reqMessage);
        SetupMonitorPatternEventThread thread = new SetupMonitorPatternEventThread(this, reqMessage, false);
        // CWK2-0094FC 修正終了
        thread.start();
    }

    /**
     * <p>[概 要] パターン削除処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void deletePatten() {

        //メッセージを生成
        reqMessage = new SetupMonitorPatternBO();
        //処理Idの設定
        reqMessage.setProcessId("del");
        //CSパラメータを設定
        reqMessage.setKansipCd((String)currentGroup.getTableRow(0).getValueAt(0)); //監視パターンCDの設定
        reqMessage.setKansipNm((String)currentGroup.getTableRow(0).getValueAt(1)); //監視パターン名称の設定

        if (MHH.isDebug()) {
            MHH.debug("パターン削除：" + reqMessage.toString());
        }

        // 初期表示のイベント処理を非同期で行うスレッド
        SetupMonitorPatternEventThread thread = new SetupMonitorPatternEventThread(this, reqMessage);
        thread.start();
    }

    /**
     * <p>[概 要] パターン名称の変更チェック処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param  patternName パターン名称
     * @return メッセージＩＤ
     */
    private String updatePatternNameCheck(String patternName) {

        String[] strMessage = {""};
        String retMessageId = null;

        //パターン名が入力されていない場合
        if (patternName == null || patternName.equals("")) {

            retMessageId = "CB02004";
            //パターン名入力エラーダイアログを表示
            dialog = getDialog(retMessageId
                             , DialogConstants.MESSAGE_KIND_WARNING
                             , DialogConstants.BUTTON_KIND_OK
                             , strMessage);

            dialogProcessKind = null;

            SwingUtilities.invokeLater(new Runnable() {
                public void run() {
                    dialog.showDialog();
                }
            });
            return retMessageId;
        }

        // テーブルからデータソースを取得
        //CWK2-0254SI4 修正開始
//        BaseTableDataModel tableDataModel = (BaseTableDataModel) patternTable.getDataSource();
        // IV-V1-2-1 変更開始
        //BaseTableDataModel tableDataModel = (BaseTableDataModel) getVisiblePtTable().getDataSource();
        BaseTableDataModel tableDataModel = getVisiblePtTable().getBaseTableDataModel();
        // IV-V1-2-1 変更終了
        //CWK2-0254SI4 修正終了

        //パターン名が重複していないかどうかチェックする。
        int numRows = tableDataModel.getNumRows();
        // IV-V1-2-1 変更行
        //for (int i = 1; i < numRows; i++) {
        for (int i = 0; i < numRows; i++) {

            //テーブルの詳細テーブル行を1件取得する。
            IBaseTableRow tableRow2 = tableDataModel.getTableRow(i);
            IBaseTableRowGroup group2 = tableRow2.getTableRowGroup();
            //名称が重複している場合、かつ、重複しているレコードがこれから登録しようとしているレコードでない
            //場合、エラーメッセージを表示
            if (group2.getTableRow(0).getValueAt(1) != null) {
                if (group2.getTableRow(0).getValueAt(1).toString().equals(patternName)) {

                    retMessageId = "CB02004";
                    //パターン名入力エラーダイアログを表示
                    dialog = getDialog(retMessageId
                                     , DialogConstants.MESSAGE_KIND_WARNING
                                     , DialogConstants.BUTTON_KIND_OK
                                     , strMessage);

                    dialogProcessKind = null;

                    SwingUtilities.invokeLater(new Runnable() {
                        public void run() {
                            dialog.showDialog();
                        }
                    });
                    return retMessageId;
                }
            }
        }
        return retMessageId;
    }

    /**
     * <p>[概 要] パターン名称の変更処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param    patternName パターン名称
     */
    private void updatePatternName(String patternName) {

        //メッセージを生成
        reqMessage = new SetupMonitorPatternBO();
        //処理Idの設定
        reqMessage.setProcessId("updNm");
        //CSパラメータを設定
        reqMessage.setKansipCd((String)currentGroup.getTableRow(0).getValueAt(0)); //監視パターンCDの設定
        reqMessage.setKansipNm(patternName);                                       //監視パターン名称の設定

        if (MHH.isDebug()) {
            MHH.debug("パターン名変更：" + reqMessage.toString());
        }

        // パターン名称変更のイベント処理を非同期で行うスレッド
        SetupMonitorPatternEventThread thread = new SetupMonitorPatternEventThread(this, reqMessage);
        thread.start();
    }

    /**
     * <p>[概 要] パターン切替処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void changePattern() {

        //メッセージを生成
        reqMessage = new SetupMonitorPatternBO();
        //処理Idの設定
        reqMessage.setProcessId("cngPtn");
        //CSパラメータを設定
        reqMessage.setKansipCd((String)currentGroup.getTableRow(0).getValueAt(0)); //監視パターンCDの設定
        reqMessage.setKansipNm((String)currentGroup.getTableRow(0).getValueAt(1)); //監視パターン名称の設定
        if (MHH.isDebug()) {
            MHH.debug("パターン切替：" + reqMessage.toString());
        }

        // パターン切替のイベント処理を非同期で行うスレッド
        SetupMonitorPatternEventThread thread = new SetupMonitorPatternEventThread(this, reqMessage);
        thread.start();
    }

    /**
     * <p>[概 要] 結果電文の反映処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param resMessage 結果電文
     */
    public void executeInfoDisp(SetupMonitorPatternBO resMessage) {
      // IV-V1-2-1 追加開始
      if(sPanePt == null) {
          // スクロールバーの表示設定を垂直は必要になったら表示、水平も必要になったら表示に設定して生成
          sPanePt = new JScrollPane(JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED, JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);
          sPanePt.setLocation(10, 50);
          sPanePt.setSize(345, 110);
          sPanePt.setViewport(new JViewport());
          sPanePt.getViewport().setBackground(BaseColorConstants.BACK_WIDGETS);
          sPanePt.setBorder(new LineBorder(Color.BLACK, 0));
          sPanePt.setVisible(true);
          mainPanel.add(sPanePt,null);
      }      
      // IV-V1-2-1 追加終了
      
        //初期情報反映
        if (resMessage.getProcessId().equals("init")) {
            ptCol = resMessage.getDetailPt();    //パターンテーブル一覧をセット
            //CWK2-0254SI4 修正開始
            
//            pdCol = resMessage.getDetailPd();    //パターンテーブル詳細をセット
//
//            SwingUtilities.invokeLater(new Runnable() {
//                public void run() {
//                    //パターン一覧非表示
//                    getBufferTable().setVisible(true);
//                    getTable().setVisible(false);
//                    //パターン詳細非表示
//                    getBufferPdTable().setVisible(true);
//                    getPdTable().setVisible(false);
//                }
//            });
            //表示されているテーブル
            final BaseTable visibleTable;
            //表示されていないテーブル
            final BaseTable notVisibleTable;

            //パターン一覧テーブルが表示されている場合
            if (getTable().isVisible()) {
                visibleTable = getTable();
                notVisibleTable = getBufferTable();
            } else {
                visibleTable = getBufferTable();
                notVisibleTable = getTable();
            }
            //CWK2-0274SI4 修正終了

            //パターン一覧行を設定する
            BaseTableRowGroup[] tableRow = new BaseTableRowGroup[ptCol.size()];
            for (int i = 0; i < ptCol.size(); i++) {

                SetupMonitorPatternBO bo = (SetupMonitorPatternBO)(ptCol.get(i));
                if (bo.getKansipCd().equals("0")) {
                    //パターン修正区分を取得
                    kansipHenkoFlg = bo.getKansipHenkoFlg();
                } else {
                    tableRow[i] = makeGroupPt(bo, i);
                    
                }
            }
            

//            //CWK2-0133FC 修正開始
////            // CWK2-0094FC 修正開始
////            // テーブルに追加。
////            //getTable().addTableRowGroups(tableRow);
////            // CWK2-0094FC 修正終了
//            getTable().addTableRowGroups(tableRow);
//            //CWK2-0133FC 修正終了
//
//            //パターン詳細行を設定する
//            BaseTableRowGroup[] tablePdRow = new BaseTableRowGroup[pdCol.size()];
//            for (int i = 0; i < pdCol.size(); i++) {
//                tablePdRow[i] = makeGroupPd((SetupMonitorPatternBO)(pdCol.get(i)), i);
//            }
//            // テーブルに追加。
//            getPdTable().addTableRowGroups(tablePdRow);
//            SwingUtilities.invokeLater(new Runnable() {
//                public void run() {
//                    //パターン一覧表示
//                    getTable().setVisible(true);
//                    getBufferTable().setVisible(false);
//                    //パターン表示
//                    getPdTable().setVisible(true);
//                    getBufferPdTable().setVisible(false);
//                }
//            });
            //CWK2-0254SI4 修正開始
            //表示されていないテーブルに行グループを全て追加する
            notVisibleTable.addTableRowGroups(tableRow);

            try {
                SwingUtilities.invokeAndWait(new Runnable() {
                    public void run() {
                        visibleTable.setVisible(false);
                        notVisibleTable.setVisible(true);
                        // IV-V1-2-1 追加開始
                        sPanePt.setViewportView(notVisibleTable);
                        // スクロールバーのスクロール位置を初期位置に設定
                        sPanePt.getVerticalScrollBar().setValue(0);
                        // IV-V1-2-1 追加終了
    
                    }
                });
            } catch (InterruptedException e) {
                // 対応する必要はありません
            } catch (InvocationTargetException e) {
                // 対応する必要はありません
            }
            visibleTable.removeAllData();

            //パターン詳細テーブルの表示
            displayTermTable(resMessage);
            //CWK2-0254SI4 修正終了

            kansipCdWk = resMessage.getKansipCd();
            if (MHH.isDebug()) {
                MHH.debug("表示対象の監視パターンＣＤ＝[" + kansipCdWk + "]");
            }

        //設定状況情報反映
        } else if (resMessage.getProcessId().equals("tke")) {
            //CWK2-0254SI4 修正開始
//            patternDetailTable.removeAllData();    //テーブルデータ削除
//            pdCol = resMessage.getDetailPd();      //パターンテーブル詳細をセット
//            //パターン詳細行を設定する
//            getBufferPdTable().setVisible(true);
//            getPdTable().setVisible(false);
//            BaseTableRowGroup[] tablePdRow = new BaseTableRowGroup[pdCol.size()];
//            for (int i = 0; i < pdCol.size(); i++) {
//                tablePdRow[i] = makeGroupPd((SetupMonitorPatternBO)(pdCol.get(i)), i);
//            }
//            // テーブルに追加。
//            getPdTable().addTableRowGroups(tablePdRow);
//            getPdTable().setVisible(true);
//            getBufferPdTable().setVisible(false);

            //パターン詳細テーブルの表示
            displayTermTable(resMessage);
            //CWK2-0254SI4 修正終了

        //削除後処理
        } else if (resMessage.getProcessId().equals("del")) {
            //削除情報をテーブルに反映
            currentGroup.getTableRow(0).setValueAt(null, 1);
            currentGroup.getTableRow(0).setValueAt(null, 3);
            //CWK2-0254SI4 修正開始
//            patternTable.repaint();
            getVisiblePtTable().repaint();
            //CWK2-0254SI4 修正終了

        //パターン名変更後処理
        } else if (resMessage.getProcessId().equals("updNm")) {
            //更新したパターン名称を画面に反映
            currentGroup.getTableRow(0).setValueAt(updatePetternNameDialog.getInputAnswer(), 1);
            SimpleDateFormat formatter = new SimpleDateFormat("yyyy/MM/dd");
            Calendar sysCal = Calendar.getInstance();
            currentGroup.getTableRow(0).setValueAt(formatter.format(sysCal.getTime()), 3);
            //CWK2-0254SI4 修正開始
//            patternTable.repaint();
            getVisiblePtTable().repaint();
            //CWK2-0254SI4 修正終了

        } else if (resMessage.getProcessId().equals("cngPtn")) {
            // テーブルからデータソースを取得
            //CWK2-0254SI4 修正開始
//            BaseTableDataModel tableDataModel = (BaseTableDataModel) patternTable.getDataSource();
             // IV-V1-2-1 変更開始
             //BaseTableDataModel tableDataModel = (BaseTableDataModel) getVisiblePtTable().getDataSource();
             BaseTableDataModel tableDataModel =  getVisiblePtTable().getBaseTableDataModel();
             // IV-V1-2-1 変更終了
            //CWK2-0254SI4 修正終了

            //切替前の運用中レコードの運用中フラグをOFFにする。
            int numRows = tableDataModel.getNumRows();
            // IV-V1-2-1 変更行 
            //for (int i = 1; i < numRows; i++) {
            for (int i = 0; i < numRows; i++) {
                //テーブルの詳細テーブル行を1件取得する。
                IBaseTableRow tableRow = tableDataModel.getTableRow(i);
                IBaseTableRowGroup group = tableRow.getTableRowGroup();
                if (group.getTableRow(0).getValueAt(2) != null) {
                    if (group.getTableRow(0).getValueAt(2).equals("○")) {
                        group.getTableRow(0).setValueAt(null, 2);
                    }
                }
            }

            //一覧テーブルの運用中フラグを切り替えたレコードにセット
            currentGroup.getTableRow(0).setValueAt("○", 2);
            //CWK2-0254SI4 修正開始
//            patternTable.repaint();
            getVisiblePtTable().repaint();
            //CWK2-0254SI4 修正終了

        }
    }
    
    /**
     * <p>[概 要] パターン詳細テーブルの表示を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0254SI4 対応により追加。</p>
     * @param resMessage 結果電文
     */
    private void displayTermTable(SetupMonitorPatternBO resMessage) {
        // IV-V1-2-1 追加開始
        if(sPanePd == null) {
            // スクロールバーの表示設定を垂直は必要になったら表示、水平も必要になったら表示に設定して生成
            sPanePd = new JScrollPane(JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED, JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);
            sPanePd.setLocation(10, 208);
            sPanePd.setSize(664, 208);            
            sPanePd.getViewport().setBackground(BaseColorConstants.BACK_WIDGETS);
            sPanePd.setBorder(new LineBorder(Color.BLACK, 0));
            sPanePd.setVisible(true);
            mainPanel.add(sPanePd,null);
        }
        // IV-V1-2-1 追加終了

        pdCol = resMessage.getDetailPd();    //パターンテーブル詳細をセット

        //表示されているテーブル
        final BaseTable visibleTable;
        //表示されているテーブル
        final BaseTable notVisibleTable;

        //パターン詳細テーブルが表示されている場合
        if (getPdTable().isVisible()) {
            visibleTable = getPdTable();
            notVisibleTable = getBufferPdTable();
        } else {
            visibleTable = getBufferPdTable();
            notVisibleTable = getPdTable();
        }

        //パターン詳細行を設定する
        BaseTableRowGroup[] tablePdRow = new BaseTableRowGroup[pdCol.size()];
        for (int i = 0; i < pdCol.size(); i++) {
            tablePdRow[i] = makeGroupPd((SetupMonitorPatternBO)(pdCol.get(i)), i);
        }
        //表示されていないテーブルに行グループを全て追加
        notVisibleTable.addTableRowGroups(tablePdRow);

        try {
            SwingUtilities.invokeAndWait(new Runnable() {
                public void run() {
                    visibleTable.setVisible(false);
                    notVisibleTable.setVisible(true);
                    // IV-V1-2-1 追加開始
                    sPanePd.setViewportView(notVisibleTable);
                    // スクロールバーのスクロール位置を初期位置に設定
                    sPanePd.getVerticalScrollBar().setValue(0);
                    // IV-V1-2-1 追加終了
                }
            });
        } catch (InterruptedException e) {
            // 対応する必要はありません
        } catch (InvocationTargetException e) {
            // 対応する必要はありません
        }        

        visibleTable.removeAllData();
    }

    /**
     * <p>[概 要] 画面を非活性制御します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    protected void setErrorEnabled() {

        //CWK2-0133FC 修正開始
//        replayButton.setEnabled(false);    //再表示ボタンを非活性にセット
        replayButton.setEnabled(true);     //再表示ボタンを活性にセット
        //CWK2-0133FC 修正終了

        //選択できない状態にする
        //CWK2-0254SI4 修正開始
//        patternTable.setSelectionPolicy(JCTableEnum.SELECT_NONE);
//        patternDetailTable.setSelectionPolicy(JCTableEnum.SELECT_NONE);
        // IV-V1-2-1 削除開始
        //getVisiblePtTable().setSelectionPolicy(JCTableEnum.SELECT_NONE);
        //getVisiblePdTable().setSelectionPolicy(JCTableEnum.SELECT_NONE);
        // IV-V1-2-1 削除終了
        //CWK2-0254SI4 修正終了

        // テーブルに登録されているMouseListenerを破棄する。
        //CWK2-0254SI4 修正開始
//        MouseListener[] lisner = patternTable.getMouseListeners();
        MouseListener[] lisner = getVisiblePtTable().getMouseListeners();
        //CWK2-0254SI4 修正終了
        int len = lisner.length;
        for (int i = 0; i < len; i++) {
            //CWK2-0254SI4 修正開始
//            patternTable.removeMouseListener(lisner[i]);
            getVisiblePtTable().removeMouseListener(lisner[i]);
            //CWK2-0254SI4 修正終了
        }

        // テーブルに登録されているMouseListenerを破棄する。
        //CWK2-0254SI4 修正開始
//        lisner = patternDetailTable.getMouseListeners();
        lisner = getVisiblePdTable().getMouseListeners();
        //CWK2-0254SI4 修正終了
        len = lisner.length;
        for (int i = 0; i < len; i++) {
            //CWK2-0254SI4 修正開始
//            patternDetailTable.removeMouseListener(lisner[i]);
            getVisiblePdTable().removeMouseListener(lisner[i]);
            //CWK2-0254SI4 修正終了
        }

        closeButton.requestFocus();         //閉じるボタンにフォーカスを移す
    }

    /**
     * <p>[概 要] パターン名変更ダイアログを表示します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[履 歴] 2012/03/08 II-V1-5-2 追加</p>
     * <p>[備 考] 特にありません。</p>
     */
    protected void showPatternNameDialog() {

        // 配信サーバ同時実行数制限によるダイアログが表示されていることを示します。
        limitDialogFlg = true;

        // パターン名変更ダイアログを表示します。
        petternNameActionPerformed();
    }

    /**
     * <p>[概 要] 画面情報をクリアします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[履 歴] 2012/03/08 II-V1-5-2 変更</p>
     * <p>[備 考] 特にありません。</p>
     */
    protected void frameClear() {

        // II-V1-5-2 追加開始
        getVisiblePtTable().removeAllData();
        getVisiblePdTable().removeAllData();
        // II-V1-5-2 追加終了
    }

    /**
     * <p>[概 要] 運用中の場合のポップアップメニューの制御を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void controlUnyoPopupMenu() {
        setupGroupMenu.setEnabled(false);        // グループ設定
        setupAreaMenu.setEnabled(false);         // 区域設定
        petternNameMenu.setEnabled(false);       // パターン名変更
        copyPetternMenu.setEnabled(true);        // パターン複写
        changePetternMenu.setEnabled(true);      // パターン切替
        deletePetternMenu.setEnabled(false);     // パターン削除
    }


    /**
     * <p>[概 要] 通常の場合ポップアップメニューの制御を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void controlNomalPopupMenu() {
        setupGroupMenu.setEnabled(true);        // グループ設定
        setupAreaMenu.setEnabled(true);         // 区域設定
        petternNameMenu.setEnabled(true);       // パターン名変更
        copyPetternMenu.setEnabled(true);       // パターン複写
        changePetternMenu.setEnabled(true);     // パターン切替
        deletePetternMenu.setEnabled(true);     // パターン削除
    }

    /**
     * <p>[概 要] 激甚切替画面から遷移時の
     *            ポップアップメニューの制御を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    // IV-V1-2-1 削除開始
//    private void controlSvrePopupMenu() {
//        setupGroupMenu.setEnabled(false);        // グループ設定
//        setupAreaMenu.setEnabled(false);         // 区域設定
//        petternNameMenu.setEnabled(false);       // パターン名変更
//        copyPetternMenu.setEnabled(false);       // パターン複写
//        changePetternMenu.setEnabled(true);     // パターン切替
//        deletePetternMenu.setEnabled(false);     // パターン削除
//    }
    // IV-V1-2-1 削除終了

    /**
     * <p>[概 要] 画面間パラメータを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newParam パラメータ
     */
    public void setParameter(TermManageCP newParam) {
        if (parentFrame == null) {
            parentFrame = newParam.getFrame();

            if (parentFrame instanceof DispMonitorSttnMonitorTermCL) {
                // 配信接続要求機能に画面オブジェクトを登録
                PublishingConnect.getInstance().addDispMonitorSttnMonitorTermChildCL(this);
            }
        }
        param = newParam;
    }

    /**
     * <p>[概 要] ポップアップを生成するクラスです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
     *            使用するためには外部での同期が必要になります。</p>
     * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
     * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
     * <p>$Revision: 1.3 $</p>
     * @author 木下 章子
     */
    private final class PopupTableRowGroup extends BaseTableRowGroup {

        /**
         * <p>[概 要] コンストラクタです。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @param param パラメータ
         */
        public PopupTableRowGroup(int param) {
            super(param);
        }

        /**
         * <p>[概 要] 行グループにマウスでクリックされたことを通知されます。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @param event      マウスイベント
         * @param tableType  テーブルタイプ
         * @param group      テーブルグループ
         */
        public void mouseClicked(MouseEvent event, int tableType, PopupTableRowGroup group) {

            // II-V1-4 変更行
            // if (event.getButton() == MouseEvent.BUTTON3) {
            if (event.getModifiers() == MouseEvent.BUTTON3_MASK) {
                // 右クリックされたとき

                if (tableType == PT_TABLE) {
                    SetupMonitorPatternCL cl = (SetupMonitorPatternCL)frame;
                    // パターンが運用中の場合パターン複写のみ活性
                    // III-V1-5-1 変更開始
                    //if (parentFrame instanceof DRChangeCL) {
                    //    // 激甚切替画面から遷移
                    //    cl.controlSvrePopupMenu();
                    //} else if (group.getTableRow(0).getValueAt(2) != null) {
                    if (group.getTableRow(0).getValueAt(2) != null) {
                    // III-V1-5-1 変更終了
                        if (group.getTableRow(0).getValueAt(2).equals("○")) {
                            cl.controlUnyoPopupMenu();
                        } else {
                            cl.controlNomalPopupMenu();
                        }
                    } else {
                        cl.controlNomalPopupMenu();
                    }
                    // 詳細行再取得処理実行
                    //CWK2-0254SI4 修正開始
//                    if (patternDetailTable != null) {
                    if (getVisiblePdTable() != null) {
                    //CWK2-0254SI4 修正終了
                        getPdInfomation((String)group.getTableRow(0).getValueAt(0));
                    }
                    // ポップアップメニューをテーブル上(パターン一覧)に表示
                    //CWK2-0254SI4 修正開始
//                    ptPopupMenu.show(patternTable, event.getX(), event.getY());
                    ptPopupMenu.show(getVisiblePtTable(), event.getX(), event.getY());
                    //CWK2-0254SI4 修正終了
                } else if (tableType == PD_TABLE) {
                    // ポップアップメニューをテーブル上(パターン詳細)に表示
                    //CWK2-0254SI4 修正開始
//                    pdPopupMenu.show(patternDetailTable, event.getX(), event.getY());
                    pdPopupMenu.show(getVisiblePdTable(), event.getX(), event.getY());
                    //CWK2-0254SI4 修正終了
                }
            } else if (event.getButton() == MouseEvent.BUTTON1) {
                //左クリックされたとき
                //CWK2-0254SI4 修正開始
//                if (tableType == PT_TABLE && patternDetailTable != null) {
                if (tableType == PT_TABLE && getVisiblePdTable() != null) {
                //CWK2-0254SI4 修正終了
                    getPdInfomation((String)group.getTableRow(0).getValueAt(0));
                }
            }
        }
    }

    /**
     * <p>[概 要] パターン一覧テーブルのマウスリスナークラスです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
     *            使用するためには外部での同期が必要になります。</p>
     * <p>[環 境] JDK 21.0.8, Raspberry 1.4.1</p>
     * <p>[履 歴] 2026/02/09 IV-V1-2-1 変更</p>
     * <p>Copyright(c) 2005,2027 NTT Anode Energy Corporation. All rights reserved.</p>
     * <p>$Revision: 1.3 $</p>
     * @author 木下 章子
     * @autohr 2026/02/09 彭 淮靖 IV-V1-2-1 変更
     */
    private final class PetternTableMouseListener extends MouseAdapter {

        /**
         * <p>[概 要] コンポーネント上でマウスがクリックされると呼び出されます。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[履 歴] 2012/03/08 II-V1-5-2 変更</p>
         * <p>[備 考] 特にありません。</p>
         * @param event
         * @see java.awt.event.MouseListener#mouseClicked(java.awt.event.MouseEvent)
         */
        public void mouseClicked(MouseEvent event) {
            // マウスのクリックされたX,Y座標からテーブルのセルの行インデックス、
            // 列インデックスを取得
            //CWK2-0254SI4 修正開始
//            JCCellPosition cp = patternTable.XYToCell(event.getX(), event.getY());
            // IV-V1-2-1 削除行
            // JCCellPosition cp = getVisiblePtTable().XYToCell(event.getX(), event.getY());
            //CWK2-0254SI4 修正終了
            // IV-V1-2-1 変更開始
            //int cpRow = cp.row;
            //int cpColumn = cp.column;
          
            Point pt = event.getPoint();
            int cpRow = getVisiblePtTable().rowAtPoint(pt);
            int cpColumn = getVisiblePtTable().columnAtPoint(pt);
            // IV-V1-2-1 変更終了
            if (-999 == cpRow || cpColumn == -999) {
                // 全行、及び全列のときは何もしない
                return;
            }
            // テーブルからデータソースを取得
            //CWK2-0254SI4 修正開始
//            BaseTableDataModel tableDataModel = (BaseTableDataModel) patternTable.getDataSource();
            // IV-V1-2-1 変更開始
            //BaseTableDataModel tableDataModel = (BaseTableDataModel) getVisiblePtTable().getDataSource();
            BaseTableDataModel tableDataModel = getVisiblePtTable().getBaseTableDataModel();
            // IV-V1-2-1 変更終了
            //CWK2-0254SI4 修正終了
            
            // IV-V1-2-1 変更行
            // マウスで選択された行を取得
            //IBaseTableRow tableRow = tableDataModel.getTableRow(cpRow);
            IBaseTableRow tableRow = tableDataModel.getTableRowView(cpRow);

            // 行が所属する行グループを取得
            IBaseTableRowGroup group = tableRow.getTableRowGroup();
            
            // IV-V1-2-1 追加行
            getVisiblePtTable().setSelection(group);
            // IV-V1-2-1 追加行
            getVisiblePtTable().repaint();

            if (group != null && group instanceof PopupTableRowGroup) {
                if (group.getTableRow(0).getValueAt(1) != null) {

                    //現在選択行のグループををワークにセット
                    currentGroup = group;

                    // II-V1-5-2 追加行
                    dialogPatternName = (String) group.getTableRow(0).getValueAt(1);

                    PopupTableRowGroup group2 = (PopupTableRowGroup) group;
                    // 行グループにマウスでクリックされたことを通知
                    group2.mouseClicked(event, PT_TABLE, group2);
                } else {
                    //CWK2-0254SI4 修正開始
//                    patternDetailTable.removeAllData(); //詳細テーブルのクリア
                    getVisiblePdTable().removeAllData(); //詳細テーブルのクリア
                    //CWK2-0254SI4 修正終了
                }
            }
        }
    }

    /**
     * <p>[概 要] パターン詳細テーブルのマウスリスナークラスです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
     *            使用するためには外部での同期が必要になります。</p>
     * <p>[環 境] JDK 21.0.8, Raspberry 1.4.1</p>
     * <p>[履 歴] 2026/02/09 IV-V1-2-1 変更</p>
     * <p>Copyright(c) 2005,2027 NTT Anode Energy Corporation. All rights reserved.</p>
     * <p>$Revision: 1.3 $</p>
     * @author 木下 章子
     * @autohr 2026/02/09 彭 淮靖 IV-V1-2-1 変更
     */
    private final class PetternDetailTableMouseListener extends MouseAdapter {

        /**
         * <p>[概 要] コンポーネント上でマウスがクリックされると呼び出されます。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @param event
         * @see java.awt.event.MouseListener#mouseClicked(java.awt.event.MouseEvent)
         */
        public void mouseClicked(MouseEvent event) {

            // マウスのクリックされたX,Y座標からテーブルのセルの行インデックス、
            // 列インデックスを取得
            //CWK2-0254SI4 修正開始
//            JCCellPosition cp = patternDetailTable.XYToCell(event.getX(), event.getY());
            // IV-V1-2-1 変更開始
            //JCCellPosition cp = getVisiblePdTable().XYToCell(event.getX(), event.getY());
            //CWK2-0254SI4 修正終了
            //int cpRow = cp.row;
            //int cpColumn = cp.column;
            Point pt = event.getPoint();
            int cpRow = getVisiblePdTable().rowAtPoint(pt);
            int cpColumn = getVisiblePdTable().columnAtPoint(pt);
            // IV-V1-2-1 変更終了
            if (-999 == cpRow || cpColumn == -999) {
                // 全行、及び全列のときは何もしない
                return;
            }

            // テーブルからデータソースを取得
            //CWK2-0254SI4 修正開始
//            BaseTableDataModel tableDataModel = (BaseTableDataModel) patternDetailTable.getDataSource();
            // IV-V1-2-1 変更行
            //BaseTableDataModel tableDataModel = (BaseTableDataModel) getVisiblePdTable().getDataSource();
            BaseTableDataModel tableDataModel = getVisiblePdTable().getBaseTableDataModel();            
            //CWK2-0254SI4 修正終了
            
            // IV-V1-2-1 変更行
            // マウスで選択された行を取得
            //IBaseTableRow tableRow = tableDataModel.getTableRow(cpRow);
            IBaseTableRow tableRow = tableDataModel.getTableRowView(cpRow);

            // 行が所属する行グループを取得
            IBaseTableRowGroup group = tableRow.getTableRowGroup();
            
            // IV-V1-2-1 追加行
            getVisiblePdTable().setSelection(group);
            // IV-V1-2-1 追加行
            getVisiblePdTable().repaint();

            if (group != null && group instanceof PopupTableRowGroup) {
                if (group.getTableRow(0).getValueAt(1) != null) {
                    //カーソルのあたっているレコードの端末管理IDをワークに保存する
                    termIdWk = (String)group.getTableRow(0).getValueAt(9);
                    //カーソルのあたっているレコードの端末グループIDをワークに保存する
                    termGidWk = ((Long)(group.getTableRow(0).getValueAt(10))).longValue();

                    if (currentGroup != null) {

                        //監視パターンCDの設定
                        kansipCdWk = (String)currentGroup.getTableRow(0).getValueAt(0);
                    }

                    PopupTableRowGroup group2 = (PopupTableRowGroup) group;
                    // 行グループにマウスでクリックされたことを通知
                    group2.mouseClicked(event, PD_TABLE, group2);
                }
            }
        }
    }
}

/*
 * $Log: SetupMonitorPatternCL.java,v $
 * Revision 1.3  2017/07/25 07:44:58  y-tuchiya
 * 激甚機能の削除対応
 *
 */
