package jp.co.ntt_f.ops.client.monitoring.termmanage.termmanage.dispmonitorsttnmonitorterm;

// IV-V1-2-1 追加開始
import java.awt.Color;
import java.awt.Point;
// IV-V1-2-1 追加終了
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
//CWK2-0274SI4 追加開始
import java.lang.reflect.InvocationTargetException;
//CWK2-0274SI4 追加終了
import java.util.List;

import javax.swing.JLabel;
// IV-V1-2-1 追加行
import javax.swing.JScrollPane;
import javax.swing.SwingUtilities;
// IV-V1-2-1 追加開始
import javax.swing.border.BevelBorder;
import javax.swing.border.LineBorder;
// IV-V1-2-1 追加終了

// IV-V1-2-1 削除開始
// import com.klg.jclass.table.JCCellBorder;
// import com.klg.jclass.table.JCCellPosition;
// import com.klg.jclass.table.JCTableEnum;
// IV-V1-2-1 削除終了
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.client.monitoring.base.AbstractMonitoringFrame;
import jp.co.ntt_f.ops.client.monitoring.common.termmanage.cp.TermManageCP;
import jp.co.ntt_f.ops.client.monitoring.termmanage.termmanage.dispmonitorarea.DispMonitorAreaCL;
import jp.co.ntt_f.ops.client.monitoring.termmanage.termmanage.dispmonitorareaspareterm.DispMonitorAreaSpareTermCL;
import jp.co.ntt_f.ops.client.monitoring.termmanage.termmanage.entrymonitorterm.EntryMonitorTermCL;
import jp.co.ntt_f.ops.client.monitoring.termmanage.termmanage.savemonitorpattern.SaveMonitorPatternCL;
import jp.co.ntt_f.ops.client.monitoring.termmanage.termmanage.setupmonitorareamonitorterm.SetupMonitorAreaMonitorTermCL;
import jp.co.ntt_f.ops.client.monitoring.termmanage.termmanage.setupmonitorpattern.SetupMonitorPatternCL;
import jp.co.ntt_f.ops.client.monitoring.termmanage.termmanage.setupnewequipmonitor.SetupNewEquipMonitorCL;
import jp.co.ntt_f.ops.client.monitoring.termmanage.termmanage.setupppntterm.SetupPpntTermCL;
import jp.co.ntt_f.ops.client.monitoring.termmanage.termmanage.setuptermgroup.SetupTermGroupCL;
import jp.co.ntt_f.ops.client.support.general.menuindicator.menuindicator.MenuIndicatorCL;
import jp.co.ntt_f.ops.client.base.gui.adapter.CloseButtonActionAdapter;
//CWK2-0123FC 削除開始
//import jp.co.ntt_f.ops.client.base.gui.widgets.BaseDialog;
//CWK2-0123FC 削除終了
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseFocusTraversalPolicy;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseLabel;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseButton;
// IV-V1-2-1 変更行
// import jp.co.ntt_f.ops.client.base.gui.widgets.BaseCellStyle;
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.BaseCellStyle;
//CWK2-0123FC 削除開始
//import jp.co.ntt_f.ops.client.base.gui.widgets.BaseMenu;
//CWK2-0123FC 削除終了
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseMenuItem;
import jp.co.ntt_f.ops.client.base.gui.widgets.BasePanel;
import jp.co.ntt_f.ops.client.base.gui.widgets.BasePopupMenu;
// IV-V1-2-1 削除行
// import jp.co.ntt_f.ops.client.base.gui.widgets.BaseTableCellInfo;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseTextField;
// IV-V1-2-1 変更開始
// import jp.co.ntt_f.ops.client.base.gui.widgets.BaseTableDataModel;
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.BaseTableDataModel;
// import jp.co.ntt_f.ops.client.base.gui.widgets.BaseTableRow;
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.BaseTableRow;
// import jp.co.ntt_f.ops.client.base.gui.widgets.BaseTableRowGroup;
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.BaseTableRowGroup;
// import jp.co.ntt_f.ops.client.base.gui.widgets.BaseTable;
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.BaseTable;
// import jp.co.ntt_f.ops.client.base.gui.widgets.IBaseTableRow;
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.IBaseTableRow;
// import jp.co.ntt_f.ops.client.base.gui.widgets.IBaseTableRowGroup;
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.IBaseTableRowGroup;
// IV-V1-2-1 変更終了
// IV-V1-2-1 追加行
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.MyBevelBorder;
import jp.co.ntt_f.ops.client.base.util.ClientUtil;
import jp.co.ntt_f.ops.client.common.constants.BaseColorConstants;
import jp.co.ntt_f.ops.client.common.constants.ScreenColorConstants;
import jp.co.ntt_f.ops.common.constants.KansipCdConstants;
import jp.co.ntt_f.ops.message.cs.termmanage.termmanage.dispmonitorsttnmonitorterm.DispMonitorSttnMonitorTermBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.ntt_f.ops.client.monitoring.termmanage.alarmpublishing.publishingconnect.PublishingConnect;

//IV-V1-2-1 追加行
import jp.co.ntt_f.ops.client.base.util.GraphicsUtil;

/**
 * <p>[概 要] 監視状況表示機能の端末管理画面クラスです。</p>
 * <p>[詳 細] 常駐パスの同期処理を行っています。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] JDK 21.0.8, Raspberry 1.4.1</p>
 * <p>[履 歴] 2006/03/24 CWK2-0027SP 対応。
 *            2006/04/20 CWK2-0092FC 対応。
 *            2006/04/20 CWK2-0093FC 対応。
 *            2006/05/15 CWK2-0123FC 対応。
 *            2006/05/22 CWK2-0274SI4 対応。
 *            2006/08/23 CWK2-0127MA 対応。
 *            2012/03/29 II-V1-4 変更。</p>
 *            2026/04/06 IV-V1-2-1 変更。</p>
 * <p>Copyright(c) 2005,2027 NTT Anode Energy Corporation. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $  </p>
 * @author 八木橋 学
 * @author 2006/03/24 瀧宮 善正 CWK2-0027SP バグ修正
 * @author 2006/04/20 上間 祐芳 CWK2-0092FC 端末状態が停止中、異常時はオペレータ名を空白で表示
 * @author 2006/04/20 上間 祐芳 CWK2-0093FC 監視端末種別の幅を9桁から8桁へ修正
 * @author 2006/05/15 瀧宮 善正 CWK2-0123FC 再表示ボタン活性化
 * @author 2006/05/22 瀧宮 善正 CWK2-0274SI4 ダブルバッファリング対応
 * @author 2006/08/23 西村 正英 CWK2-0127MA 二重押下防止対応
 * @author 2012/03/29 尹 喜眞 II-V1-4 変更
 * @author 2026/04/06 閔 太盈 IV-V1-2-1 変更
 * @see AbstractMonitoringFrame
 */
public final class DispMonitorSttnMonitorTermCL extends AbstractMonitoringFrame {
    //IV-V1-2-1 追加開始
    /**
     * 監視状況表示テーブルクロールペインです。
     */
    private JScrollPane dispMonitorSttnTableDataSPane = null;
    
    /**
     * 監視状況表示データテーブルです。
     */
    private BaseTable tableData = null;
    
    /**
     * 監視状況表示Bufferデータテーブルです。
     */
    private BaseTable bufferTableData = null;
    
    /**
     * テーブル行のサイズです。
     */
    private static final int TABLE_ROW_HEIGHT = 21;
    
    /**
     * ヘッダテーブルの背景色です。
     */
    private Color headerColor = new Color(205, 205, 205);
    
    /**
     * 監視状況表示テーブルの横列幅です。
     */
    private int columnWidthSize = 874;
    
    /**
     * 監視状況表示テーブルの列幅です。
     */
    private int[] columnWidth = {25, 103, 30, 190, 127, 30, 30, 30, 60, 60, 189};
    // IV-V1-2-1 追加終了
    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: DispMonitorSttnMonitorTermCL.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(DispMonitorSttnMonitorTermCL.class);

    /**
     * 画面名称です。
     */
    public static final String FUNCTION_NAME = "監視状況表示（監視端末）";

    /**
     * 監視状況表示画面の機能IDです。
     */
    public static final String FUNCTION_ID = "B020100";

    /**
     * メッセージＩＤです。
     */
    public static final String MESSAGE_ID = "AB0001";

    /**
     * テーブルカラムヘッダのデータです。
     */
    // IV-V1-2-1 変更行
    // private static final String[][] TABLE_COLUMN_HEDAER = {{"No.", "監視端末種別", "統制", "端末グループ", "端末名", "故障", "停電",
    //                                                           "通信\n異常", "端末状態", "予備端末\n切替状況", "オペレータ", "端末管理ID"}};
    private static final String[][] TABLE_COLUMN_HEDAER = {
        {"No.", "監視端末種別", "統制", "端末グループ", "端末名", "故障", "停電", "通信", "端末状態", "予備端末", "オペレータ", "端末管理ID"},
        {"", "", "", "", "", "", "", "異常", "", "切替状況", "", ""}
        };

    /**
     * テーブルカラムヘッダグループの列数です。
     */
    private static final int TABLE_COLUMN_SIZE = TABLE_COLUMN_HEDAER[0].length;

    /**
     * 初期処理の処理IDです。
     */
    protected static final String INIT_PROCESS_ID = "init";

    /**
     * 統制排他機能開放処理の処理IDです。
     */
    protected static final String UPD_FLG = "updFlg";

    //CWK2-0123FC 削除開始
//    /**
//     * 接続に失敗した場合に出力する画面用のメッセージ ID です。
//     */
//    private static final String C_CONNECTION_ERROR = "CZ00103";
//
//    /**
//     * 接続に失敗した場合に出力する画面用のメッセージ ID です。
//     */
//    private static final String C_CONNECTION_TIMEOUT_ERROR = "CZ00104";
    //CWK2-0123FC 削除終了

    /**
     * 統制排他制御フラグです。
     */
    private boolean exFlg;

    /**
     * メインパネルです。
     */
    private BasePanel mainPanel = null;

    /**
     * 親画面オブジェクトです。
     */
    private AbstractMonitoringFrame parentFrame = null;

    /**
     * パターン保存ボタンです。
     */
    private BaseButton patternSaveButton = null;

    /**
     * パターン設定ボタンです。
     */
    private BaseButton patternSetButton = null;

    /**
     * 端末登録です。
     */
    private BaseButton entryTermButton = null;

    /**
     * パターンラベルです。
     */
    private BaseLabel patternLabel = null;

    /**
     * グループ設定ボタンです。
     */
    private BaseButton groupButton = null;

    /**
     * 監視区域設定ボタンです。
     */
    private BaseButton monitorButton = null;

    /**
     * ピンポイントボタンです。
     */
    private BaseButton pinpointButton = null;

    /**
     * 新設中ボタンです。
     */
    private BaseButton setupNewButton = null;

    /**
     * 再表示ボタンです。
     */
    private BaseButton againDisplayButton = null;

    /**
     * 監視状況表示一覧テーブルです。
     */
    private BaseTable termTable = null;

    /**
     * バッファテーブルです。
     */
    private BaseTable bufferTable = null;

    /**
     * 閉じるボタンです。
     */
    private BaseButton closeButton = null;

    /**
     * 監視パターン表示テキストフィールドです。
     */
    private BaseTextField patternTextField = null;

    //CWK2-0123FC 削除開始
//    /**
//     * コンテキストメニュー選択による監視区域表示グループです。
//     */
//    private IBaseTableRowGroup displayTableRowGroup = null;
//
//    /**
//     * ダイアログボックスです。
//     */
//    private BaseDialog dialog = null;
    //CWK2-0123FC 削除終了

    // CWK2-0127MA 追加開始
    /**
     * 監視パターン保存画面のインスタンスです。
     */
    private SaveMonitorPatternCL svmpCL;

    /**
     * 監視パターン設定画面のインスタンスです。
     */
    private SetupMonitorPatternCL stmpCL;

    /**
     * 監視端末登録画面のインスタンスです。
     */
    private EntryMonitorTermCL emtCL;

    /**
     * 端末グループ設定画面のインスタンスです。
     */
    private SetupTermGroupCL sttgCL;

    /**
     * 監視区域設定（監視端末）画面のインスタンスです。
     */
    private SetupMonitorAreaMonitorTermCL stmamtCL;

    /**
     * ピンポイント端末設定画面のインスタンスです。
     */
    private SetupPpntTermCL stpntCL;

    /**
     * 新設中設備監視設定画面のインスタンスです。
     */
    private SetupNewEquipMonitorCL stnemCL;
    // CWK2-0127MA 追加終了

    /**
     * スレッドクラスのオブジェクトです。
     */
    private DispMonitorSttnMonitorTermEventThread thread = null;

    /**
     * リクエスト用のビジネスオブジェクトです。
     */
    private DispMonitorSttnMonitorTermBO reqMessage = null;

    /**
     * レスポンス用のビジネスオブジェクトです。
     */
    private DispMonitorSttnMonitorTermBO resMessage = null;

    /**
     * 行データ取得用のオブジェクトです。
     */
    private DispMonitorSttnMonitorTermBO rowValue = null;

    /**
     * 行グループのオブジェクトです。
     */
    private PopupTableRowGroup detailRowGroup = null;

    /**
     * 行のオブジェクトです。
     */
    private BaseTableRow detailRow = null;

    //CWk2-0123FC 削除開始
//    /**
//     * 画面間パラメータオブジェクトです。
//     */
//    private TermManageCP cp = null;
    //CWK2-0123FC 削除終了

    /**
     * 監視区域表示画面へ遷移時にキーとなる端末管理IDです。
     */
    private String keyTermId = null;

    /**
     * 監視区域表示画面へ遷移時にキーとなる監視端末種別名称です。
     */
    private String monitorTmNm = null;

    /**
     * パターン名称です。
     */
    private String patternName = null;

    /**
     * 列データ格納配列です。
     */
    private List col = null;

    //CWK2-0123FC 削除開始
//    /**
//     * 行データ格納配列です。
//     */
//    private List row = null;
    //CWK2-0123FC 削除終了

    //CWK2-0027SP 修正開始
//  /**
//   * 画面間パラメータ取得です。
//   */
//  private TermManageCP parameter = null;
    //CWK2-0027SP 修正終了

    //CWK2-0123FC 削除開始
//    /**
//     * 更新時にキーとなる端末管理ＩＤです。
//     */
//    private String termId = null;
//
//    /**
//     * 配信サーバ・接続端末管理の端末管IDです。
//     */
//    private String delyTermID = null;
    //CWK2-0123FC 削除終了

    /**
     * ポップアップメニューです。
     */
    private BasePopupMenu contextPmenu = null;

    //CWK2-0123FC 削除開始
//    /**
//     * ベースメニューです。
//     */
//    private BaseMenu contextMenu = null;
    //CWK2-0123FC 削除終了

    /**
     * ベースメニューアイテム1です。
     */
    private BaseMenuItem menuItm1 = null;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public DispMonitorSttnMonitorTermCL() {
        super(true);
        initialize();
    }

    /**
     * <p>[概 要] 初期処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void initialize() {

        //処理IDを設定する
        this.setFunctionId(FUNCTION_ID);
        //画面タイトルを設定する
        this.setTitle(FUNCTION_NAME);

        //画面サイズを設定する
        // CWK2-0093FC 修正開始
        //this.setBounds(ClientUtil.getKeepRectangle(FUNCTION_ID, 930, 485));
        // IV-V1-2-1 変更開始
        // this.setBounds(ClientUtil.getKeepRectangle(FUNCTION_ID, 918, 485));
        this.setBounds(ClientUtil.getKeepRectangle(FUNCTION_ID, 918 + GraphicsUtil.WINDOW_MARGIN_LEFT + GraphicsUtil.WINDOW_MARGIN_RIGHT, 485 + GraphicsUtil.WINDOW_MARGIN_TOP + GraphicsUtil.WINDOW_MARGIN_BOTTOM));
        
        // GraphicsUtil
        // CWK2-0093FC 修正終了
        this.setContentPane(getMainPanel());
        this.setFocusTraversalPolicy(getFocus());
        this.setVisible(true);
        this.getPopupMenu();
    }

    /**
     * <p>[概 要] フォーカストラヴァーサルポリシーを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return フォーカストラヴァーサルポリシー
     */
    private BaseFocusTraversalPolicy getFocus() {
        // フォーカストラヴァーサルポリシーを生成
        BaseFocusTraversalPolicy order = new BaseFocusTraversalPolicy();
        // 「パターン保存ボタン」をフォーカスオーダー設定
        order.addOrderComponent(patternSaveButton);
        // 「パターン設定ボタン」をフォーカスオーダー設定
        order.addOrderComponent(patternSetButton);
        // 「端末登録ボタン」をフォーカスオーダー設定
        order.addOrderComponent(entryTermButton);
        // 「グループボタン」をフォーカスオーダー設定
        order.addOrderComponent(groupButton);
        // 「監視区域設定ボタン」をフォーカスオーダー設定
        order.addOrderComponent(monitorButton);
        // 「ピンポイントボタン」をフォーカスオーダー設定
        order.addOrderComponent(pinpointButton);
        // 「新設中ボタン」をフォーカスオーダー設定
        order.addOrderComponent(setupNewButton);
        // 「再表示ボタン」をフォーカスオーダー設定
        order.addOrderComponent(againDisplayButton);
        // 「閉じるボタン」をフォーカスオーダー次に設定
        order.addOrderComponent(closeButton);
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
            mainPanel.add(getPatternLabel());
            mainPanel.add(getPatternSaveButton(), null);
            mainPanel.add(getPatternSetButton(), null);
            mainPanel.add(getEntryTermButton(), null);
            mainPanel.add(patternLabel, null);
            mainPanel.add(getGroupButton(), null);
            mainPanel.add(getmonitorButton(), null);
            mainPanel.add(getPinpointButton(), null);
            mainPanel.add(getSetupNewButton(), null);
            mainPanel.add(getAgainDisplayButton(), null);
            mainPanel.add(getPatternTextField(), null);
            mainPanel.add(getCloseButton(), null);
            mainPanel.add(getTable(), null);
            mainPanel.add(getBufferTable(), null);
        }
        return mainPanel;
    }

    /**
     * <p>[概 要] パターンラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return パターンラベル
     */
    private BaseLabel getPatternLabel() {
        if (patternLabel == null) {
            patternLabel = new BaseLabel("パターン：");
            patternLabel.setLocation(30, 5);
            patternLabel.setSize(69, 25);
        }
        return patternLabel;
    }

    /**
     * <p>[概 要] 監視パターン名称テキストフィールドを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 監視パターン名称テキストフィールド
     */
    private BaseTextField getPatternTextField() {
        if (patternTextField == null) {
            patternTextField = new BaseTextField();
            patternTextField.setLimitLen(40, false);
            patternTextField.setEditable(false);
            patternTextField.setLocation(90, 5);
            patternTextField.setSize(250, 25);
        }
        return patternTextField;
    }

    /**
     * <p>[概 要] 監視パターン保存ボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 監視パターン保存ボタン
     */
    private BaseButton getPatternSaveButton() {
        if (patternSaveButton == null) {
            patternSaveButton = new BaseButton();
            patternSaveButton.setText("パターン保存");
            patternSaveButton.setLocation(370, 5);
            patternSaveButton.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {
                    //パターン保存処理
                    patternSaveBtnActionPerformed(e);
                }
            });
        }
        return patternSaveButton;
    }

    /**
     * <p>[概 要] 監視パターン設定ボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 監視パターン設定ボタン
     */
    private BaseButton getPatternSetButton() {
        if (patternSetButton == null) {
            patternSetButton = new BaseButton();
            patternSetButton.setText("パターン設定");
            patternSetButton.setLocation(490, 5);
            patternSetButton.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {
                    //パターン設定処理
                    patternSetBtnActionPerformed(e);
                }
            });
        }
        return patternSetButton;
    }

    /**
     * <p>[概 要] 端末登録ボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 監視端末登録ボタン
     */
    private BaseButton getEntryTermButton() {
        if (entryTermButton == null) {
            entryTermButton = new BaseButton();
            entryTermButton.setText("端末登録");
            entryTermButton.setLocation(10, 35);
            entryTermButton.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {
                    //端末登録画面遷移処理
                entryTermBtnActionPerformed(e);
                }
            });
        }
        return entryTermButton;
    }

    /**
     * <p>[概 要] 端末グループ設定ボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 端末グループ設定ボタン
     */
    private BaseButton getGroupButton() {
        if (groupButton == null) {
            groupButton = new BaseButton();
            groupButton.setLocation(130, 35);
            groupButton.setText("グループ設定");
            groupButton.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {
                    //グループ設定画面遷移処理
                    groupBtnActionPerformed(e);
                }
            });
        }
        return groupButton;
    }

    /**
     * <p>[概 要] 監視区域設定ボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 監視区域設定ボタン
     */
    private BaseButton getmonitorButton() {
        if (monitorButton == null) {
            monitorButton = new BaseButton();
            monitorButton.setLocation(250, 35);
            monitorButton.setText("監視区域設定");
            monitorButton.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {
                    //監視区域設定画面遷移処理
                    monitorBtnActionPerformed(e);
                }
            });
        }
        return monitorButton;
    }

    /**
     * <p>[概 要] ピンポイントボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ピンポイントボタン
     */
    private BaseButton getPinpointButton() {
        if (pinpointButton == null) {
            pinpointButton = new BaseButton();
            pinpointButton.setLocation(370, 35);
            pinpointButton.setText("ピンポイント");
            pinpointButton.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {
                    //ピンポイント画面遷移処理
                    pinpointBtnActionPerformed(e);
                }
            });
        }
        return pinpointButton;
    }

    /**
     * <p>[概 要] 新設中設備監視設定画面ボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 新設中設備監視設定画面ボタン
     */
    private BaseButton getSetupNewButton() {
        if (setupNewButton == null) {
            setupNewButton = new BaseButton();
            setupNewButton.setLocation(490, 35);
            setupNewButton.setText("新設中設定");
            setupNewButton.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {
                    //新設中設定画面遷移処理
                    setupNewBtnActionPerformed(e);
                }
            });
        }
        return setupNewButton;
    }

    /**
     * <p>[概 要] 再表示ボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 再表示ボタン
     */
    private BaseButton getAgainDisplayButton() {
        if (againDisplayButton == null) {
            againDisplayButton = new BaseButton();
            againDisplayButton.setLocation(610, 35);
            againDisplayButton.setText("再表示");
            againDisplayButton.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {
                    //再表示処理
                    againDisplayBtnActionPerformed();
                }
            });
        }
        return againDisplayButton;
    }

    /**
     * <p>[概 要] バッファテーブルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return バッファテーブル
     */
    private BaseTable getBufferTable() {

        if (bufferTable == null) {
            bufferTable = createTable();
        }
        return bufferTable;
    }


    /**
     * <p>[概 要] 監視端末一覧テーブルを返します。</p>
     * <p>[詳 細] 必ずカラムヘッダーを設定して下さい。</p>
     * <p>[備 考] 特にありません。</p>
     * @return テーブル
     */
    private BaseTable getTable() {

        if (termTable == null) {
            termTable = createTable();
            termTable.setVisible(false);
        }
        return termTable;
    }

    /**
     * <p>[概 要] 監視端末一覧テーブルを生成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 監視端末一覧テーブル
     */
    private BaseTable createTable() {
        // IV-V1-2-1 追加開始
        BaseTable table;
        BaseTableDataModel model = new BaseTableDataModel();
        table = new BaseTable(model, columnWidth);
        // IV-V1-2-1 追加終了
        //テーブルの生成
        // IV-V1-2-1 削除開始
        // BaseTable table = new BaseTable();
        //セルの選択状態を暗くする
        // table.getCellAreaHandler().setTableCellInfo(new BaseTableCellInfo());
        // IV-V1-2-1 削除終了
        //カラムヘッダ行グループの生成
        BaseTableRowGroup columnHeader = new BaseTableRowGroup(TABLE_COLUMN_SIZE);

        for (int grouploop = 0; grouploop < TABLE_COLUMN_HEDAER.length; grouploop++) {
            //カラムヘッダ行の生成
            BaseTableRow colRow = new BaseTableRow(TABLE_COLUMN_SIZE);
            for (int rowLoop = 0; rowLoop < TABLE_COLUMN_SIZE; rowLoop++) {
                //カラムヘッダセルの値を設定
                colRow.setValueAt(TABLE_COLUMN_HEDAER[grouploop][rowLoop], rowLoop);

                //カラムヘッダ行のセルスタイルの設定
                BaseCellStyle cellStyle = new BaseCellStyle();
                cellStyle.setEditable(false);
                // IV-V1-2-1 削除行
                // cellStyle.setCellBorder(new JCCellBorder(JCTableEnum.BORDER_OUT));
                cellStyle.setHorizontalAlignment(JLabel.CENTER);
                cellStyle.setVerticalAlignment(JLabel.CENTER);
                // IV-V1-2-1 追加開始
                cellStyle.setBackground(headerColor);
                if (grouploop == 0) {
                    cellStyle.setBorder(new MyBevelBorder(BevelBorder.RAISED, true, true,
                          false, true));
                } else if(grouploop == 1) {
                    cellStyle.setBorder(new MyBevelBorder(BevelBorder.RAISED, false, true,
                          true, true));
                }
                colRow.setHeight(TABLE_ROW_HEIGHT);
                // IV-V1-2-1 追加終了
                colRow.setCellStyleAt(cellStyle, rowLoop);
            }
            //カラムヘッダ行グループに追加する
            columnHeader.addTableRow(colRow);
        }
        //列幅
        // CWK2-0093FC 修正開始
        //int[] columnWidth = {25, 115, 30, 190, 127, 30, 30, 30, 60, 60, 190 };
        // IV-V1-2-1 削除行
        // int[] columnWidth = {25, 103, 30, 190, 127, 30, 30, 30, 60, 60, 190 };
        // CWK2-0093FC 修正終了
        //テーブルへヘッダ行の設定
        // IV-V1-2-1 変更行
        // table.setColumnHeader(columnHeader, columnWidth);
        table.setColumnHeader(columnHeader);

        //テーブルの設定
        table.setEnabled(true);
        table.setLocation(10, 65);
        // IV-V1-2-1 変更行
        // table.setSize(905, 353);
        table.setSize(columnWidthSize, TABLE_ROW_HEIGHT * 2);
        //スクロールバーの設定
        // IV-V1-2-1 削除行
        // table.setVertSBDisplay(JCTableEnum.SCROLLBAR_AS_NEEDED);

        //マウスリスナの登録
        // IV-V1-2-1 削除開始
        // TermTableMouseListener mouseListener = new TermTableMouseListener();
        // table.addMouseListener(mouseListener);
        // IV-V1-2-1 削除終了
        return table;
    }

    /**
     * <p>[概 要] 行グループを作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param rowData 行データ
     * @param detailloop 列
     * @return 行グループオブジェクト
     */
    private BaseTableRowGroup makeGroup(DispMonitorSttnMonitorTermBO rowData, int detailloop) {
        rowValue = rowData;

        detailRowGroup = new PopupTableRowGroup(TABLE_COLUMN_SIZE);
        detailRow = new BaseTableRow(TABLE_COLUMN_SIZE);
        
        // IV-V1-2-1 追加行
        detailRow.setHeight(TABLE_ROW_HEIGHT);
        //列ループ
        for (int rowLoop = 0; rowLoop < TABLE_COLUMN_SIZE; rowLoop++) {

            BaseCellStyle cellStyle = new BaseCellStyle();                       //セルスタイルの生成
            cellStyle.setEditable(false);                                        //セル編集可否設定

            //セルに値を設定する
            switch (rowLoop) {
                case 0: //No.を設定
                    detailRow.setValueAt(Integer.toString(detailloop + 1),      rowLoop);
                    cellStyle.setHorizontalAlignment(JLabel.RIGHT);                  //水平位置設定(右詰)
                    break;
                case 1: //監視端末種別を取得
                    detailRow.setValueAt(rowValue.getMonitorTermKind(),         rowLoop);
                    cellStyle.setHorizontalAlignment(JLabel.LEFT);                   //水平位置設定(左詰)
                    break;
                case 2: //統制を取得
                    detailRow.setValueAt(rowValue.getControl(),                 rowLoop);
                    cellStyle.setHorizontalAlignment(JLabel.CENTER);                 //水平位置設定(中央)
                    break;
                case 3: //端末グループを取得
                    detailRow.setValueAt(rowValue.getTermGroup(),               rowLoop);
                    cellStyle.setHorizontalAlignment(JLabel.LEFT);                   //水平位置設定(左詰)
                    break;
                case 4: //端末名を取得を取得
                    detailRow.setValueAt(rowValue.getTermName(),                rowLoop);
                    cellStyle.setHorizontalAlignment(JLabel.LEFT);                   //水平位置設定(左詰)
                    break;
                case 5: //故障を取得を取得
                    detailRow.setValueAt(rowValue.getTrouble(),                 rowLoop);
                    cellStyle.setHorizontalAlignment(JLabel.CENTER);                 //水平位置設定(中央)
                    break;
                case 6: //停電を取得を取得
                    detailRow.setValueAt(rowValue.getPowerFailure(),            rowLoop);
                    cellStyle.setHorizontalAlignment(JLabel.CENTER);                 //水平位置設定(中央)
                    break;
                case 7: //通信異常を取得
                    detailRow.setValueAt(rowValue.getComTrouble(),              rowLoop);
                    cellStyle.setHorizontalAlignment(JLabel.CENTER);                 //水平位置設定(中央)
                    break;
                case 8: //端末状態を取得
                    detailRow.setValueAt(rowValue.getTermStatus(),              rowLoop);
                    cellStyle.setHorizontalAlignment(JLabel.CENTER);                   //水平位置設定(左詰)
                    break;
                case 9: //予備端末切替状況を取得
                    detailRow.setValueAt(rowValue.getSpareTermChangeStatus(),   rowLoop);
                    cellStyle.setHorizontalAlignment(JLabel.CENTER);                   //水平位置設定(左詰)
                    break;
                case 10: //オペレータを取得
                    detailRow.setValueAt(rowValue.getOperater(),                rowLoop);
                    cellStyle.setHorizontalAlignment(JLabel.LEFT);                   //水平位置設定(左詰)
                    break;
                default: //端末管理IDを取得(隠し項目)
                    detailRow.setValueAt(rowValue.getTermID(),                  rowLoop);
                    cellStyle.setHorizontalAlignment(JLabel.LEFT);                   //水平位置設定(左詰)
            }

            cellStyle.setVerticalAlignment(JLabel.CENTER);                       //垂直位置設定(中央)

            // IV-V1-2-1 削除行
            // cellStyle.setCellBorderSides(JCTableEnum.BORDERSIDE_ALL);            //セルボーダー設定

            // IV-V1-2-1 追加開始
            cellStyle.setBorder(new MyBevelBorder(BevelBorder.LOWERED, true, true, true, true));
            cellStyle.setBackground(BaseColorConstants.BACK_TABLE_CELL);
            // IV-V1-2-1 追加終了
            //行にスタイルを設定
            detailRow.setCellStyleAt(cellStyle, rowLoop);

        }

        //配信SV・接続端末管理．端末管理IDが存在しない場合の文字の設定処理
        if (rowValue.getDelyTermID() == null) {
            if (rowValue.getTermStatus().equals("監視中")) {
                detailRow.setValueAt("異常", 8);
                detailRow.setValueAt("切替異常", 9);
                // CWK2-0092FC 修正開始
                detailRow.setValueAt(" ", 10);
                // CWK2-0092FC 修正終了
            } else if (rowValue.getTermStatus().equals("非監視中")) {
                detailRow.setValueAt("異常", 8);
                detailRow.setValueAt(" ", 9);
                // CWK2-0092FC 修正開始
                detailRow.setValueAt(" ", 10);
                // CWK2-0092FC 修正終了
            }
        }
        // CWK2-0092FC 修正開始
        if (rowValue.getTermStatus().equals("停止中") || rowValue.getTermStatus().equals("異常")) {
                detailRow.setValueAt(" ", 10);
        }
        // CWK2-0092FC 修正終了
        //端末状態が「異常」かつ予備端末切替状況が「切替異常」だった場合は、その行全て文字色を赤にする。
        if (detailRow.getValueAt(9) != null) {
            if ((detailRow.getValueAt(8).toString()).equals("異常")
                    && (detailRow.getValueAt(9).toString()).equals("切替異常")) {
                for (int i = 0; i < 11; i++) {
                    detailRow.getCellStyleAt(i).setForeground(ScreenColorConstants.FORE_TROUBLE);
                }
            } else {
                for (int i = 0; i < 10; i++) {
                    detailRow.getCellStyleAt(i).setForeground(BaseColorConstants.FORE_WIDGETS);
                }
            }
        }
        //行グループに行を設定
        detailRowGroup.addTableRow(detailRow);
        return detailRowGroup;
    }

    /**
     * <p>[概 要] 閉じるボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 閉じるボタン
     */
    private BaseButton getCloseButton() {
        if (closeButton == null) {
            closeButton = new BaseButton();
            // CWK2-0092FC 修正開始
            //closeButton.setLocation(804, 423);
            // IV-V1-2-1 変更行
            // closeButton.setLocation(792, 423);
            closeButton.setLocation(792, 427);
            // CWK2-0092FC 修正終了
            closeButton.setText("閉じる");
            closeButton.addActionListener(new CloseButtonActionAdapter(this));
        }
        return closeButton;
    }

    /**
     * <p>[概 要] ポップアップメニューを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ポップアップメニュー
     */
    private BasePopupMenu getPopupMenu() {
        if (contextPmenu  == null) {
            //監視区域表示のリスナーを登録
            menuItm1 = new BaseMenuItem("監視区域表示");
            menuItm1.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {
                    popupActionPerformed();
                }
            });

            //ポップアップメニューを作成
            contextPmenu = new BasePopupMenu();
            //ポップアップメニューにメニューを追加
            contextPmenu.setSize(200, 200);
            contextPmenu.add(menuItm1);
        }
        return contextPmenu;
    }

    /**
     * <p>[概 要] パターン保存画面へ遷移します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param e パターン保存ボタンクリックイベント
     */
    private void patternSaveBtnActionPerformed(ActionEvent e) {
        // CWK2-0127MA 追加開始
        // 監視パターン保存画面が表示不可能な場合
        if (!isShowChildFrame()) {
            return;
        }
        // CWK2-0127MA 追加終了
        //CWK2-0027SP 修正開始
        TermManageCP parameter = new TermManageCP();
//        parameter = new TermManageCP();
        //CWK2-0027SP 修正終了
        parameter.setMonitorPtnCd(KansipCdConstants.USINGPATTERN);
        this.setEnabled(false);
        parameter.setFrame(this);
        // CWK2-0127MA 修正開始
//        SaveMonitorPatternCL svmpCL = new SaveMonitorPatternCL();
        svmpCL = new SaveMonitorPatternCL();
        // CWK2-0127MA 修正終了
        if (MHH.isDebug()) {
            MHH.debug("監視パターンCD：" + patternName);
        }
        svmpCL.setParameter(parameter);
        svmpCL.setVisible(true);
        svmpCL.getInitInfomation();
    }

    /**
     * <p>[概 要] パターン設定処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param e パターン設定ボタンクリックイベント
     */
    private void patternSetBtnActionPerformed(ActionEvent e) {
        // CWK2-0127MA 追加開始
        // 監視パターン設定画面が表示不可能な場合
        if (!isShowChildFrame()) {
            return;
        }
        // CWK2-0127MA 追加終了
        //CWK2-0027SP 修正開始
        TermManageCP parameter = new TermManageCP();
//        parameter = new TermManageCP();
        //CWK2-0027SP 修正終了
        parameter.setMonitorPtnCd(KansipCdConstants.USINGPATTERN);
        this.setEnabled(false);
        parameter.setFrame(this);
        // CWK2-0127MA 修正開始
//        SetupMonitorPatternCL stmpCL = new SetupMonitorPatternCL();
        stmpCL = new SetupMonitorPatternCL();
        // CWK2-0127MA 修正終了
        stmpCL.setParameter(parameter);
        stmpCL.setVisible(true);
        stmpCL.getInitInfomation();
    }

    /**
     * <p>[概 要] 端末登録画面へ遷移します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param e 端末登録ボタンクリックイベント
     */
    private void entryTermBtnActionPerformed(ActionEvent e) {
        // CWK2-0127MA 追加開始
        // 監視端末登録画面が表示不可能な場合
        if (!isShowChildFrame()) {
            return;
        }
        // CWK2-0127MA 追加終了
        //CWK2-0027SP 修正開始
        TermManageCP parameter = new TermManageCP();
//        parameter = new TermManageCP();
        //CWK2-0027SP 修正終了
        parameter.setMonitorPtnCd(KansipCdConstants.USINGPATTERN);
        this.setEnabled(false);
        parameter.setFrame(this);
        // CWK2-0127MA 修正開始
//        EntryMonitorTermCL emtCL = new EntryMonitorTermCL();
        emtCL = new EntryMonitorTermCL();
        // CWK2-0127MA 修正終了
        emtCL.setParameter(parameter);
        emtCL.setVisible(true);
        emtCL.getInitInfomation();
    }

    /**
     * <p>[概 要] 端末グループ設定画面へ遷移します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param e 端末グループ設定ボタンクリックイベント
     */
    private void groupBtnActionPerformed(ActionEvent e) {
        // CWK2-0127MA 追加開始
        // 端末グループ設定画面が表示不可能な場合
        if (!isShowChildFrame()) {
            return;
        }
        // CWK2-0127MA 追加終了
        //CWK2-0027SP 修正開始
        TermManageCP parameter = new TermManageCP();
//        parameter = new TermManageCP();
        //CWK2-0027SP 修正終了
        parameter.setMonitorPtnCd(KansipCdConstants.USINGPATTERN);
        this.setEnabled(false);
        parameter.setFrame(this);
        // CWK2-0127MA 修正開始
//        SetupTermGroupCL sttgCL = new SetupTermGroupCL();
        sttgCL = new SetupTermGroupCL();
        // CWK2-0127MA 修正終了
        parameter.setMonitorPtnName(patternName);
        sttgCL.setParameter(parameter);
        sttgCL.setVisible(true);
        sttgCL.getInitInfomation();
    }

    /**
     * <p>[概 要] 監視区域設定画面へ遷移します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param e 監視区域設定ボタンクリックイベント
     */
    private void monitorBtnActionPerformed(ActionEvent e) {
        // CWK2-0127MA 追加開始
        // 監視区域設定（監視端末）画面が表示不可能な場合
        if (!isShowChildFrame()) {
            return;
        }
        // CWK2-0127MA 追加終了
        // CWK2-0027SP 修正開始
        TermManageCP parameter = new TermManageCP();
//        parameter = new TermManageCP();
        // CWK2-0027SP 修正終了
        parameter.setMonitorPtnCd(KansipCdConstants.USINGPATTERN);
        parameter.setMonitorPtnName(patternName);
        this.setEnabled(false);
        parameter.setFrame(this);
        // CWK2-0127MA 修正開始
//        SetupMonitorAreaMonitorTermCL stmamtCL = new SetupMonitorAreaMonitorTermCL();
        stmamtCL = new SetupMonitorAreaMonitorTermCL();
        // CWK2-0127MA 修正終了
        stmamtCL.setParameter(parameter);
        stmamtCL.setVisible(true);
        stmamtCL.getInitInfomation();
    }

    /**
     * <p>[概 要] ピンポイント画面へ遷移します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param e ピンポイントボタンクリックイベント
     */
    private void pinpointBtnActionPerformed(ActionEvent e) {
        // CWK2-0127MA 追加開始
        // ピンポイント端末設定画面が表示不可能な場合
        if (!isShowChildFrame()) {
            return;
        }
        // CWK2-0127MA 追加終了
        // CWK2-0027SP 修正開始
        TermManageCP parameter = new TermManageCP();
//        parameter = new TermManageCP();
        // CWK2-0027SP 修正終了
        parameter.setMonitorPtnCd(KansipCdConstants.USINGPATTERN);
        this.setEnabled(false);
        parameter.setFrame(this);
        // CWK2-0127MA 修正開始
//        SetupPpntTermCL stpntCL = new SetupPpntTermCL();
        stpntCL = new SetupPpntTermCL();
        // CWK2-0127MA 修正終了
        stpntCL.setParameter(parameter);
        stpntCL.setVisible(true);
        stpntCL.getInitInfomation();
    }

    /**
     * <p>[概 要] 新設中設備監視設定画面へ遷移します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param e 新設中設備監視設定ボタンクリックイベント
     */
    private void setupNewBtnActionPerformed(ActionEvent e) {
        // CWK2-0127MA 追加開始
        // 新設中設備監視設定画面が表示不可能な場合
        if (!isShowChildFrame()) {
            return;
        }
        // CWK2-0127MA 追加終了
        // CWK2-0027SP 修正開始
        TermManageCP parameter = new TermManageCP();
//        parameter = new TermManageCP();
        // CWK2-0027SP 修正終了
        parameter.setMonitorPtnCd(KansipCdConstants.USINGPATTERN);
        this.setEnabled(false);
        parameter.setFrame(this);
        // CWK2-0127MA 修正開始
//        SetupNewEquipMonitorCL stnemCL = new SetupNewEquipMonitorCL();
        stnemCL = new SetupNewEquipMonitorCL();
        // CWK2-0127MA 修正終了
        stnemCL.setParameter(parameter);
        stnemCL.setVisible(true);
        stnemCL.getInitInfomation();
    }

    /**
     * <p>[概 要] 再表示処理します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void againDisplayBtnActionPerformed() {
        getInitInfomation();
    }

    /**
     * <p>[概 要] 監視区域表示画面へ遷移します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void popupActionPerformed() {
        // CWK2-0027SP 修正開始
        TermManageCP parameter = new TermManageCP();
        //parameter = new TermManageCP();
        // CWK2-0027SP 修正終了
        parameter.setMonitorPtnCd("0");
        this.setEnabled(false);
        parameter.setFrame(this);
        parameter.setTermManageId(keyTermId);

        if (monitorTmNm.equals("予備端末")) {
            //予備端末が選択された場合は監視区域表示（予備端末）に遷移する
            DispMonitorAreaSpareTermCL dmasmCL = new DispMonitorAreaSpareTermCL();
            dmasmCL.setParameter(parameter);
            dmasmCL.setVisible(true);
            dmasmCL.getInitInfomation();
        } else {
            //予備端末以外が選択された場合は監視区域表示に遷移する
            DispMonitorAreaCL dmaCL = new DispMonitorAreaCL();
            dmaCL.setParameter(parameter);
            dmaCL.setVisible(true);
            dmaCL.getInitInfomation();
        }
    }

    /**
     * <p>[概 要] 現在監視状況表示（監視端末）機能の画面に表示されているテーブルを返します。</p>
     * <p>[詳 細] ダブルバッファリングされたテーブルのうち、このメソッドが呼び出された
     *            時点で監視状況表示（監視端末）機能の画面に表示されているテーブルを返します。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0274SI4 対応により追加。</p>
     * @return 現在監視状況表示（監視端末）機能の画面に表示されているテーブル
     */
    private BaseTable getVisibleTable() {

        // 監視状況表示（監視端末）テーブルが表示されている場合
        if (getTable().isVisible()) {

            return getTable();
        } else {

            return getBufferTable();
        }
    }

    /**
     * <p>[概 要] 子画面を表示できるかどうかを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0127MA 対応により追加。</p>
     * @return 子画面を表示できる場合は true、そうでなければ false
     */
    private boolean isShowChildFrame() {
        // 監視パターン保存画面が表示中又は表示処理中／終了処理中の場合
        if (svmpCL != null && svmpCL.isDisplayable()) {
            return false;
        }

        // 監視パターン設定画面が表示中又は表示処理中／終了処理中の場合
        if (stmpCL != null && stmpCL.isDisplayable()) {
            return false;
        }

        // 監視端末登録画面が表示中又は表示処理中／終了処理中の場合
        if (emtCL != null && emtCL.isDisplayable()) {
            return false;
        }

        // 端末グループ設定画面が表示中又は表示処理中／終了処理中の場合
        if (sttgCL != null && sttgCL.isDisplayable()) {
            return false;
        }

        // 監視区域設定（監視端末）画面が表示中又は表示処理中／終了処理中の場合
        if (stmamtCL != null && stmamtCL.isDisplayable()) {
            return false;
        }

        // ピンポイント端末設定画面が表示中又は表示処理中／終了処理中の場合
        if (stpntCL != null && stpntCL.isDisplayable()) {
            return false;
        }

        // 新設中設備監視設定画面が表示中又は表示処理中／終了処理中の場合
        if (stnemCL != null && stnemCL.isDisplayable()) {
            return false;
        }

        // 全ての子画面が非表示又は表示処理／終了処理が完了している場合
        return true;
    }

    /**
     * <p>[概 要] 終了時に呼ばれるメソッドです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public void closeActionPerformed() {

        if (!exFlg) {
            //配信接続要求処理よりインスタンスを破棄する。
            PublishingConnect.getInstance().setDispMonitorSttnMonitorTermCL(null);

            //メッセージを生成
            reqMessage = new DispMonitorSttnMonitorTermBO();
            //処理IDを設定する。
            reqMessage.setProcessId(UPD_FLG);

            //現在の統制権限を設定する（統制排他開放エラーダイアログ表示のための対応）
            reqMessage.setExclusiveFlg(exFlg);

            thread = new DispMonitorSttnMonitorTermEventThread(this, reqMessage);
            thread.start();
        } else {
            frameDispose();
        }
    }

    /**
     * <p>[概 要] 初期情報取得処理、及び再表示時の情報取得処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public void getInitInfomation() {
        //CWK2-0274SI4 削除開始
//        //テーブル内データをクリア
//        termTable.removeAllData();
        //CWK2-0274SI4 削除終了
        //メッセージを生成
        reqMessage = new DispMonitorSttnMonitorTermBO();
        //処理Idの設定
        reqMessage.setProcessId(INIT_PROCESS_ID);

        //現在の統制権限を設定する（統制排他開放エラーダイアログ表示のための対応）
        if (resMessage == null) {
            //初回のリクエストは統制排他権限は持っていないのでフラグをtrue（権限無し）にする
            exFlg = true;
            reqMessage.setExclusiveFlg(exFlg);
        } else {
            reqMessage.setExclusiveFlg(exFlg);
        }

        thread = new DispMonitorSttnMonitorTermEventThread(this, reqMessage);
        thread.start();
    }

    /**
     * <p>[概 要] 結果電文の反映処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param res 結果電文
     */
    public void executeInfoDisp(DispMonitorSttnMonitorTermBO res) {

        resMessage = res;
        exFlg = resMessage.isExclusiveFlg();
        //統制端末排他制御によりボタンを活性、非活性にする。
        if (exFlg) {
            setBtnDisable();
        } else {
            setBtnEnable();
            //配信接続要求処理にインスタンスを登録する。
            PublishingConnect.getInstance().setDispMonitorSttnMonitorTermCL(this);
        }


        //初期情報反映
        if (resMessage.getProcessId().equals(INIT_PROCESS_ID)) {

            col = resMessage.getDetail();

            //CWK2-0274SI4 修正開始
//            SwingUtilities.invokeLater(new Runnable() {
//                public void run() {
//                    getBufferTable().setVisible(true);
//                    getTable().setVisible(false);
//                }
//            });
            
            // IV-V1-2-1 追加開始
            BaseTableDataModel model = new BaseTableDataModel();
            BaseTableDataModel modelBuffer = new BaseTableDataModel();
            tableData = new BaseTable(model, columnWidth);
            bufferTableData = new BaseTable(modelBuffer, columnWidth);
            
            TermTableMouseListener mouseListener = new TermTableMouseListener();
            tableData.addMouseListener(mouseListener);
            bufferTableData.addMouseListener(mouseListener);
            // IV-V1-2-1 追加終了
            
            //表示されているテーブル
            final BaseTable visibleTable;
            //表示されていないテーブル
            final BaseTable notVisibleTable;

            //監視状況表示テーブルが表示されている場合
            if (getTable().isVisible()) {
                // IV-V1-2-1 変更開始
                // visibleTable = getTable();
                visibleTable = tableData;
                // notVisibleTable = getBufferTable();
                notVisibleTable = bufferTableData;
                // IV-V1-2-1 変更終了
            } else {
                // IV-V1-2-1 変更開始
                // visibleTable = getBufferTable();
                visibleTable = bufferTableData;
                // notVisibleTable = getTable();
                notVisibleTable = tableData;
                // IV-V1-2-1 変更終了
            }
            //CWK2-0274SI4 修正終了

            BaseTableRowGroup[] tableRow = new BaseTableRowGroup[col.size()];

            if (col != null) {
                for (int i = 0; i < col.size(); i++) {
                    tableRow[i] = makeGroup((DispMonitorSttnMonitorTermBO)(col.get(i)), i);
                }
            }
//            // テーブルに追加。
//            getTable().addTableRowGroups(tableRow);
//
//            patternName = res.getPattern();
//            SwingUtilities.invokeLater(new Runnable() {
//                public void run() {
//                    getTable().setVisible(true);
//                    getBufferTable().setVisible(false);
//                    patternTextField.setText(patternName);
//                }
//            });
            //表示されていないテーブルに行グループを全て追加
            notVisibleTable.addTableRowGroups(tableRow);
            
            // IV-V1-2-1 追加開始
            notVisibleTable.setSize(columnWidthSize, tableRow.length * TABLE_ROW_HEIGHT);
            if(dispMonitorSttnTableDataSPane == null) {
                dispMonitorSttnTableDataSPane = new JScrollPane(tableRow.length * TABLE_ROW_HEIGHT > TABLE_ROW_HEIGHT * 15 ? JScrollPane.VERTICAL_SCROLLBAR_ALWAYS : JScrollPane.VERTICAL_SCROLLBAR_NEVER, JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);
                dispMonitorSttnTableDataSPane.setLocation(10, 65 + TABLE_ROW_HEIGHT * 2);
                dispMonitorSttnTableDataSPane.setSize(columnWidthSize + 18, tableRow.length * TABLE_ROW_HEIGHT > TABLE_ROW_HEIGHT * 15 ? TABLE_ROW_HEIGHT * 15 : tableRow.length * TABLE_ROW_HEIGHT);
                dispMonitorSttnTableDataSPane.getViewport().setBackground(BaseColorConstants.BACK_WIDGETS);
                dispMonitorSttnTableDataSPane.setBorder(new LineBorder(Color.BLACK, 0));
                dispMonitorSttnTableDataSPane.setVisible(true);
            }
            // IV-V1-2-1 追加終了

            //パターン名称を取得
            patternName = res.getPattern();

            try {
                SwingUtilities.invokeAndWait(new Runnable() {
                    public void run() {
                        //詳細行を設定する
                        visibleTable.setVisible(false);
                        notVisibleTable.setVisible(true);
                        // IV-V1-2-1 追加行
                        dispMonitorSttnTableDataSPane.setViewportView(notVisibleTable);                        

                        patternTextField.setText(patternName);
                    }
                });
                // IV-V1-2-1 追加行
                mainPanel.add(dispMonitorSttnTableDataSPane);
            } catch (InterruptedException e) {
                // 対応する必要はありません
            } catch (InvocationTargetException e) {
                // 対応する必要はありません
            }
            visibleTable.removeAllData();
            //CWK2-0274SI4 修正終了

            if (res.getRevFlg().equals("1") && !res.isExclusiveFlg()) { // 修正フラグがたっていた場合（監視パターン変更時処理）
                //CWK2-0274SI4 修正開始
//                SwingUtilities.invokeLater(new Runnable() {
//                    public void run() {
//                        patternTextField.setBackground(ScreenColorConstants.BACK_NEW_PTN);
//                        patternTextField.setForeground(ScreenColorConstants.FORE_NEW_PTN);
//                        patternSaveButton.setEnabled(true);
//                    }
//                });
                try {
                    SwingUtilities.invokeAndWait(new Runnable() {
                        public void run() {
                            patternTextField.setBackground(ScreenColorConstants.BACK_NEW_PTN);
                            patternTextField.setForeground(ScreenColorConstants.FORE_NEW_PTN);
                            patternSaveButton.setEnabled(true);
                        }
                    });
                } catch (InterruptedException e) {
                    // 対応する必要はありません
                } catch (InvocationTargetException e) {
                    // 対応する必要はありません
                }
                //CWK2-0274SI4 修正終了
            } else {
                //CWK2-0274SI4 修正開始
//                SwingUtilities.invokeLater(new Runnable() {
//                    public void run() {
//                        patternTextField.setBackground(BaseColorConstants.BACK_WIDGETS_EDITABLEFIELD);
//                        patternTextField.setForeground(BaseColorConstants.FORE_WIDGETS);
//                        patternSaveButton.setEnabled(false);
//                        patternSetButton.requestFocus();
//                    }
//                });
                try {
                    SwingUtilities.invokeAndWait(new Runnable() {
                        public void run() {
                            patternTextField.setBackground(BaseColorConstants.BACK_WIDGETS_EDITABLEFIELD);
                            patternTextField.setForeground(BaseColorConstants.FORE_WIDGETS);
                            patternSaveButton.setEnabled(false);
                            patternSetButton.requestFocus();
                        }
                    });
                } catch (InterruptedException e) {
                    // 対応する必要はありません
                } catch (InvocationTargetException e) {
                    // 対応する必要はありません
                }
                //CWK2-0274SI4 修正終了
            }
        }
    }

    /**
     * <p>[概 要] 画面を非活性制御します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    protected void setErrorEnabled() {
        setBtnDisable();
        closeButton.requestFocus();         //閉じるボタンにフォーカスを移す
    }

    /**
     * <p>[概 要] 画面情報をクリアします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    protected void frameClear() {
        //CWK2-0274SI4 修正開始
//        termTable.removeAllData();          //テーブル情報を削除
        getVisibleTable().removeAllData();  //テーブル情報を削除
        //CWK2-0274SI4 修正終了
    }
    /**
     * <p>[概 要] 統制排他がtrueの場合ボタンを非活性制御します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public void setBtnDisable() {

        patternSaveButton.setEnabled(false);    //パターン保存ボタンを非活性
        patternSetButton.setEnabled(false);     //パターン設定ボタンを非活性
        entryTermButton.setEnabled(false);      //監視端末登録ボタンを非活性
        groupButton.setEnabled(false);          //グループ設定ボタンを非活性
        monitorButton.setEnabled(false);        //監視区域設定ボタンを非活性
        pinpointButton.setEnabled(false);       //ピンポイントボタンを非活性
        setupNewButton.setEnabled(false);       //新設中設定ボタンを非活性
        //CWK2-0123FC 修正開始
//        againDisplayButton.setEnabled(false);   //再表示ボタンを非活性
        againDisplayButton.setEnabled(true);    //再表示ボタンを活性
//        //CWK2-0123FC 修正終了
    }

    /**
     * <p>[概 要] 統制排他がfalseの場合ボタンを活性制御します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public void setBtnEnable() {

        patternSaveButton.setEnabled(true);    //パターン保存ボタンを活性
        patternSetButton.setEnabled(true);     //パターン設定ボタンを活性
        entryTermButton.setEnabled(true);      //監視端末登録ボタンを活性
        groupButton.setEnabled(true);          //グループ設定ボタンを活性
        monitorButton.setEnabled(true);        //監視区域設定ボタンを活性
        pinpointButton.setEnabled(true);       //ピンポイントボタンを活性
        setupNewButton.setEnabled(true);       //新設中設定ボタンを活性
        againDisplayButton.setEnabled(true);   //再表示ボタンを活性
    }

    /**
     * <p>[概 要] 再表示ボタンを活性化します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 統制排他権限が取得できなかった場合のダイアログ表示時に呼ばれます。</p>
     */
    public void setAgainBtnEnabled() {
        againDisplayButton.setEnabled(true);
    }

    /**
     * <p>[概 要] 自画面を破棄するメソッドです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    protected void frameDispose() {
        //メニューインジケータの単一起動制御開放
        MenuIndicatorCL.getInstance().menuReturn(FUNCTION_ID);
        //メニューインジケータをアクティブにする
        MenuIndicatorCL.getInstance().toFront();
        //終了処理
        dispose();
    }

    /**
     * <p>[概 要] 画面間パラメータを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param param 画面間パラメータオブジェクト
     */
    public void setParameter(TermManageCP param) {
        if (parentFrame == null) {
            parentFrame = param.getFrame();
        }
        //CWK2-0123FC 削除開始
//        cp = param;
        //CWK2-0123FC 削除終了
    }

    /**
     * <p>[概 要] ダイアログのボタン押下結果を返すメソッドです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param answer 押下ボタン情報
     */
    public void receiveDialogAnswer(int answer) {
        closeButton.requestFocus();
        if (!exFlg && reqMessage.getProcessId().equals(DispMonitorSttnMonitorTermCL.UPD_FLG)) {
            thread.receiveDialogExAns();
        } else if (exFlg && reqMessage.getProcessId().equals(DispMonitorSttnMonitorTermCL.UPD_FLG)) {
            frameDispose();
        }
    }

    /**
     * <p>[概 要] ポップアップを生成するクラスです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
     *            使用するためには外部での同期が必要になります。</p>
     * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
     * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
     * <p>$Revision: 1.1.1.1 $</p>
     * @author 八木橋 学
     * @see BaseTableRowGroup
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
         * @param event マウスイベント
         */
        public void mouseClicked(MouseEvent event) {

            // II-V1-4 変更開始
            // 右クリックされた場合
            // if (event.getButton() == MouseEvent.BUTTON3) {
            if (event.getModifiers() == MouseEvent.BUTTON3_MASK) {
                // IV-V1-2-1 追加行
                BaseTable table = (BaseTable) event.getComponent();
            // II-V1-4 変更終了
                //CWK2-0274SI4 修正開始
//                contextPmenu.show(termTable, event.getX(), event.getY());
                // IV-V1-2-1 修正行
                // contextPmenu.show(getVisibleTable(), event.getX(), event.getY());
                contextPmenu.show(table, event.getX(), event.getY());
                //CWK2-0274SI4 修正終了
            }
        }
    }

    /**
     * <p>[概 要] テーブルのマウスリスナーインナークラスです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
     *            使用するためには外部での同期が必要になります。</p>
     * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
     * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
     * <p>$Revision: 1.1.1.1 $</p>
     * @author 八木橋 学
     */
    private final class TermTableMouseListener extends MouseAdapter {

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
            //CWK2-0274SI4 修正開始
//            JCCellPosition cellPos = termTable.XYToCell(event.getX(), event.getY());
            // IV-V1-2-1 削除行
            // JCCellPosition cellPos = getVisibleTable().XYToCell(event.getX(), event.getY());
            //CWK2-0274SI4 修正終了

            // IV-V1-2-1 追加開始
            BaseTable table = (BaseTable) event.getComponent();
            Point pt = event.getPoint();
            // IV-V1-2-1 追加終了
            
            // IV-V1-2-1 変更開始
            // int cpRow = cellPos.row;
            int cpRow = table.rowAtPoint(pt);
            // int cpColumn = cellPos.column;
            int cpColumn = table.columnAtPoint(pt);
            // IV-V1-2-1 変更終了
            if (-999 == cpRow || cpColumn == -999) {
                // 全行、及び全列のときは何もしない
                return;
            }
            // テーブルからデータソースを取得
            //CWK2-0274SI4 修正開始
//            BaseTableDataModel tableDataModel = (BaseTableDataModel) termTable.getDataSource();
            // IV-V1-2-1 変更行
            // BaseTableDataModel tableDataModel = (BaseTableDataModel) getVisibleTable().getDataSource();
            BaseTableDataModel tableDataModel = (BaseTableDataModel) table.getBaseTableDataModel();

            // マウスで選択された行を取得
            IBaseTableRow tableRow = tableDataModel.getTableRow(cpRow);

            // 行が所属する行グループを取得
            IBaseTableRowGroup group = tableRow.getTableRowGroup();

            if (group != null && group instanceof PopupTableRowGroup) {
            //if (group != null) {
                if (group.getTableRow(0).getValueAt(1) != null) {
                    //カーソルのあたっているレコードの端末管理IDを取得する
                    keyTermId = (String)group.getTableRow(0).getValueAt(11);
                    //カーソルのあたっているレコードの監視端末種別名称を取得する
                    monitorTmNm = (String)group.getTableRow(0).getValueAt(1);

                    if (MHH.isDebug()) {
                        MHH.debug("monitorTmNm: " + monitorTmNm);
                        MHH.debug("端末管理ID: " + keyTermId);
                    }

                    //選択されているグループを取得する
                    //CWK2-0123FC 削除開始
//                    displayTableRowGroup = group;
                    //CWK2-0123FC 削除終了

                    PopupTableRowGroup group2 = (PopupTableRowGroup) group;
                    // 行グループにマウスでクリックされたことを通知
                    group2.mouseClicked(event);
                    // IV-V1-2-1 追加行
                    table.setSelection(group2);
                }
            }
        }
    }

}

/*
 * $Log: DispMonitorSttnMonitorTermCL.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */