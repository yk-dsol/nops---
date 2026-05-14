package jp.co.ntt_f.ops.client.monitoring.termmanage.termmanage.entrymonitorterm;


// IV-V1-2-1 追加開始
import java.awt.Color;
import java.awt.Point;
// IV-V1-2-1 追加終了
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.FocusAdapter;
import java.awt.event.FocusEvent;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
//CWK2-0276SI4 追加開始
import java.lang.reflect.InvocationTargetException;
//CWK2-0276Si4 追加終了
import java.util.ArrayList;
import java.util.List;

import javax.swing.ButtonGroup;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
// IV-V1-2-1 追加行
import javax.swing.JScrollPane;
import javax.swing.SwingUtilities;
// IV-V1-2-1 追加開始
import javax.swing.border.BevelBorder;
import javax.swing.border.LineBorder;
// IV-V1-2-1 追加終了

import jp.co.ntt_f.ops.client.base.gui.adapter.CloseButtonActionAdapter;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseButton;
// IV-V1-2-1 変更行
// import jp.co.ntt_f.ops.client.base.gui.widgets.BaseCellStyle;
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.BaseCellStyle;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseDialog;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseFocusTraversalPolicy;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseLabel;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseMenuItem;
import jp.co.ntt_f.ops.client.base.gui.widgets.BasePanel;
import jp.co.ntt_f.ops.client.base.gui.widgets.BasePopupMenu;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseRadioButton;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseTextField;
// IV-V1-2-1 削除行
// import jp.co.ntt_f.ops.client.base.gui.widgets.BaseTableCellInfo;
// IV-V1-2-1 変更開始
// import jp.co.ntt_f.ops.client.base.gui.widgets.BaseTable;
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.BaseTable;
// import jp.co.ntt_f.ops.client.base.gui.widgets.BaseTableDataModel;
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.BaseTableDataModel;
// import jp.co.ntt_f.ops.client.base.gui.widgets.BaseTableRow;
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.BaseTableRow;
// import jp.co.ntt_f.ops.client.base.gui.widgets.BaseTableRowGroup;
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.BaseTableRowGroup;
// import jp.co.ntt_f.ops.client.base.gui.widgets.IBaseTableRow;
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.IBaseTableRow;
// import jp.co.ntt_f.ops.client.base.gui.widgets.IBaseTableRowGroup;
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.IBaseTableRowGroup;
// IV-V1-2-1 変更開始
// IV-V1-2-1 追加行
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.MyBevelBorder;
import jp.co.ntt_f.ops.client.base.util.ClientUtil;
import jp.co.ntt_f.ops.client.base.util.FontFactory;
import jp.co.ntt_f.ops.client.common.constants.BaseColorConstants;
import jp.co.ntt_f.ops.client.common.constants.DialogConstants;
import jp.co.ntt_f.ops.client.monitoring.base.AbstractMonitoringFrame;
import jp.co.ntt_f.ops.client.monitoring.common.termmanage.cp.TermManageCP;
import jp.co.ntt_f.ops.client.monitoring.common.termmanage.gui.widgets.TermManageDialog;
import jp.co.ntt_f.ops.client.monitoring.common.termmanage.gui.widgets.TermManageTextField;
import jp.co.ntt_f.ops.client.monitoring.termmanage.alarmpublishing.publishingconnect.PublishingConnect;
import jp.co.ntt_f.ops.client.monitoring.termmanage.termmanage.dispmonitorsttnmonitorterm.DispMonitorSttnMonitorTermCL;
import jp.co.ntt_f.ops.common.constants.KTermSbtConstants;
import jp.co.ntt_f.ops.message.cs.termmanage.termmanage.entrymonitorterm.EntryMonitorTermBO;

//IV-V1-2-1 追加行
import jp.co.ntt_f.ops.client.base.util.GraphicsUtil;

// IV-V1-2-1 削除開始
// import com.klg.jclass.table.JCCellBorder;
// import com.klg.jclass.table.JCCellPosition;
// import com.klg.jclass.table.JCTableEnum;
// IV-V1-2-1 削除終了

/**
 * <p>[概 要] 監視端末登録機能の端末管理画面クラスです。</p>
 * <p>[詳 細] 常駐パスの同期処理を行っています。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] JDK 21.0.8, Raspberry 1.4.1</p>
 * <p>[履 歴] 2006/05/15 CWK2-0128FC 対応。
 *           2006/05/22 CWK2-0276SI4 対応。
 *           2012/03/08 II-V1-5-2 変更
 *           2012/03/29 II-V1-4 変更</p>
 *           2026/04/13 IV-V1-2-1 変更。</p>
 * <p>Copyright(c) 2005,2027 NTT Anode Energy Corporation. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 服部 真一
 * @author 2006/05/15 瀧宮 善正 CWK2-0128FC 再表示ボタン活性化
 * @author 2006/05/22 瀧宮 善正 CWK2-0276SI4 ダブルバッファリング対応
 * @author 林 範そく II-V1-5-2 変更
 * @author 2012/03/29 尹 喜眞 II-V1-4 変更
 * @author 2026/04/13 閔 太盈 IV-V1-2-1 変更
 */

public final class EntryMonitorTermCL extends AbstractMonitoringFrame {

    // IV-V1-2-1 追加開始
    /**
     * テーブル行のサイズです。
     */
    private static final int TABLE_ROW_HEIGHT = 21;
    
    /**
     * テーブルの各カラムの横幅です。
     */
    private int[] columnWidth = {25, 100, 128, 104, 30, 187, 55};
    /**
     * 監視端末一覧データテーブルスクロールペインです。
     */
    private JScrollPane sPane = null;
    /**
     * 監視端末一覧データテーブルです。
     */
    private BaseTable tableData = null;
    
    /**
     * 監視端末一覧Bufferデータテーブルです。
     */
    private BaseTable bufferTableData = null;
    
    /**
     * ヘッダテーブルの背景色です。
     */
    private Color headerColor = new Color(205, 205, 205);
    
    /**
     * 監視端末一覧データテーブルの横列幅です。
     */
    private int columnWidthSize = 629;
    // IV-V1-2-1 追加終了
   /**
    * 履歴情報格納変数です。
    */
    private static final String rcsid = "$Id: EntryMonitorTermCL.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * 機能IDに画面IDを設定します。
     */
    public static final String FUNCTION_ID = "B020600";

    /**
     * 画面名称です。
     */
    public static final String FUNCTION_NAME = "監視端末登録";

    /**
     * 電文IDです。
     */
    public static final String MESSAGE_ID = "AB0006";

    /**
     * テーブルカラムヘッダのデータです。
     */
    private static final String[][] TABLE_COLUMN_HEDAER =
    {{"No.", "ＩＰアドレス", "端末名", "監視端末種別", "統制", "端末グループ", "端末状態", "", ""}};

    /**
     * 監視端末種別更新処理ダイアログのラジオボタンラベルです。
     */
    private static final String[] ARY_MONITOR_TERM = {"監視端末", "ピンポイント端末", "予備端末"};

    /**
     * テーブルカラムヘッダグループの列数です。
     */
    private static final int TABLE_COLUMN_SIZE = TABLE_COLUMN_HEDAER[0].length;

    //CWK2-0128FC 削除開始
//    /**
//     * 端末、配信サーバー間でエラーが発生した場合の埋め込みメッセージです。
//     */
//    private static final String[] ERR_MSG = {"端末", "配信サーバ"};
    //CWK2-0128FC 削除終了

    /**
     * 統制措置者端末ＣＤです。
     */
    private static final int CTRL_TERM_CD = 12;

    /**
     * 選択された行のIPアドレスです。
     */
    private String termIpAddress = null;

    /**
     * 更新、削除時にキーとなる端末状態です。
     */
    private String termStat = null;

    /**
     * 更新、削除時にキーとなる端末グループです。
     */
    private String termGroup = null;

    /**
     * 端末名変更時にキーとなる端末名です。
     */
    String termName = null;

    /**
     * 更新時にキーとなる端末管理ＩＤです。
     */
    private String termId = null;

    /**
     * 更新時にキーとなる行Ｎｏです。
     */
    private String termNo = null;

    /**
     * 削除時にキーとなるユーザー区分コードです。
     */
    private Integer userKbnCd = null;

    /**
     * 監視端末種別変更時にキーとなる監視端末種別名です。
     */
    private String termKindName = null;

    /**
     * 追加（登録）時にキーとなるフラグです。
     */
    protected String dialogProcessKind = null;

    /**
     * フォーカス移動時にキーとなるフラグです。
     */
    private boolean foucusFlag = true;

    /**
     * メインパネルです。
     */
    private BasePanel mainPanel = null;

    /**
     * IPアドレスラベルです。
     */
    private BaseLabel ipAddressLabel = null;

    /**
     * 端末名ラベルです。
     */
    private BaseLabel termLabel = null;

    /**
     * IPアドレステキストフィールド1です。
     */
    private BaseTextField ipAddressTextField1 = null;

    /**
     * IPアドレステキストフィールド2です。
     */
    private BaseTextField ipAddressTextField2 = null;

    /**
     * IPアドレステキストフィールド3です。
     */
    private BaseTextField ipAddressTextField3 = null;

    /**
     * IPアドレステキストフィールド4です。
     */
    private BaseTextField ipAddressTextField4 = null;

    /**
     * ドットラベル1です。
     */
    private BaseLabel dotLabel1 = null;

    /**
     * ドットラベル2です。
     */
    private BaseLabel dotLabel2 = null;

    /**
     * ドットラベル3です。
     */
    private BaseLabel dotLabel3 = null;

    /**
     * 端末テキストフィールドです。
     */
    TermManageTextField termTextField = null;

    /**
     * 再表示ボタンです。
     */
    private BaseButton replayButton = null;

    /**
     * 追加ボタンです。
     */
    private BaseButton addButton = null;

    /**
     * 閉じるボタンです。
     */
    private BaseButton closeButton = null;

    /**
     * ラジオボタンパネルです。
     */
    private BasePanel radioButtonPanel = null;

    /**
     * 監視端末ラジオボタンです。
     */
    private BaseRadioButton monitorRadioButton = null;

    /**
     * ピンポイント端末ラジオボタンです。
     */
    private BaseRadioButton pinPointRadioButton = null;

    /**
     * 予備端末ラジオボタンです。
     */
    private BaseRadioButton reserveRadioButton = null;

    /**
     * 監視端末一覧テーブルです。
     */
    private BaseTable termTable = null;

    /**
     * バッファテーブルです。
     */
    private BaseTable bufferTable = null;

    /**
     * 特殊ダイアログボックスです。
     */
    private TermManageDialog specialDialog = null;

    /**
     * ダイアログボックスです。
     */
    private BaseDialog dialog = null;

    /**
     * 列データ格納配列です。
     */
    private List col = null;

    //CWK2-0128FC 削除開始
//    /**
//     * 行データ格納配列です。
//     */
//    private List row = null;
    //CWK2-0128FC 削除終了

    /**
     * ポップアップメニューです。
     */
    private BasePopupMenu popupMenu = null;

    //CWK2-0128FC 削除開始
//    /**
//     * 画面間パラメータ取得です。
//     */
//    private TermManageCP param = null;
//
//    /**
//     * 行選択時にキーとなる端末グループIDです。
//     */
//    private IBaseTableRowGroup selectTableRowGroup = null;
    //CWK2-0128FC 削除終了

    /**
     * リクエスト用ビジネスオブジェクトです。
     */
    private EntryMonitorTermBO requestEntryMonitorTermBO = null;

    //CWK2-0128FC 削除開始
//    /**
//     * レスポンス用ビジネスオブジェクトです。
//     */
//    private EntryMonitorTermBO respomseEntryMonitorTermBO = null;
//
//    /**
//     * 子画面受け渡し用自画面フレームです。
//     */
//    private AbstractMonitoringFrame frame = null;
    //CWk2-0128FC 削除終了

    /**
     * 自画面の親フレームです。
     */
    private AbstractMonitoringFrame parentFrame = null;

    /**
     * 選択された端末の端末種別名称です。
     */
    private String selectName = null;

    /**
     * ダイアログ値引渡し用コレクションです。
     */
    private ArrayList aryMonitorTermValue = new ArrayList();

    // II-V1-5-2 追加開始
    /**
     * 配信サーバ同時実行数制限によるダイアログ表示フラグです。
     */
    private boolean limitDialogFlg = false;
    // II-V1-5-2 追加終了

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public EntryMonitorTermCL() {
        super(true);
        initialize();
    }

    /**
     * <p>[概 要] 初期処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private  void initialize() {
        // 機能ＩＤを設定する
        this.setFunctionId(FUNCTION_ID);
        // 画面タイトルを設定
        this.setTitle(FUNCTION_NAME);
        // IV-V1-2-1 変更行
        // this.setBounds(ClientUtil.getKeepRectangle(FUNCTION_ID, 950, 333));
        this.setBounds(ClientUtil.getKeepRectangle(FUNCTION_ID, 950 + GraphicsUtil.WINDOW_MARGIN_LEFT + GraphicsUtil.WINDOW_MARGIN_RIGHT, 333 + GraphicsUtil.WINDOW_MARGIN_TOP + GraphicsUtil.WINDOW_MARGIN_BOTTOM));
        this.setContentPane(getMainPanel());
        // フォーカスを設定する。
        this.setFocusTraversalPolicy(addFocus());
        //CWK2-0128FC 削除開始
//        // 子画面受け渡し用フレームをセットする。
//        frame = this;
        //CWK2-0128FC 削除終了
        //ポップアップメニューを設定する。
        this.getPopupMenu();
    }

    /**
     * <p>[概 要] フォーカスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return フォーカストラバーサルポリシー
     */
    private BaseFocusTraversalPolicy addFocus() {
        // フォーカストラヴァーサルポリシーを生成
        BaseFocusTraversalPolicy order = new BaseFocusTraversalPolicy();
        // 「ＩＰアドレステキストフィールド1,2,3,4」にフォーカスがない場合。
        if (foucusFlag) {
            //「ＩＰアドレステキストフィールド1」をフォーカスオーダー次に設定
            order.addOrderComponent(ipAddressTextField1);
        }
        // 「端末名テキストフィールド」をフォーカスオーダー次に設定
        order.addOrderComponent(termTextField);
        // 「監視端末ラジオボタン」をフォーカスオーダー次に設定
        order.addOrderComponent(monitorRadioButton);
        // 「ピンポイント端末ラジオボタン」をフォーカスオーダー次に設定
        order.addOrderComponent(pinPointRadioButton);
        // 「予備端末ラジオボタン」をフォーカスオーダー次に設定
        order.addOrderComponent(reserveRadioButton);
        // 「追加ボタン」をフォーカスオーダー次に設定
        order.addOrderComponent(addButton);
        // 「再表示ボタン」をフォーカスオーダー次に設定
        order.addOrderComponent(replayButton);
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
            mainPanel.add(getIpAddressLabel(), null);
            mainPanel.add(getTermLabel(), null);
            mainPanel.add(getIpAddressTextField1(), null);
            mainPanel.add(getIpAddressTextField2(), null);
            mainPanel.add(getIpAddressTextField3(), null);
            mainPanel.add(getIpAddressTextField4(), null);
            mainPanel.add(getdotLabel1(), null);
            mainPanel.add(getdotLabel2(), null);
            mainPanel.add(getdotLabel3(), null);
            mainPanel.add(getTermTextField(), null);
            mainPanel.add(getReplayButton(), null);
            mainPanel.add(getCloseButton(), null);
            mainPanel.add(getAddBaseButton(), null);
            mainPanel.add(getTable(), null);
            mainPanel.add(getBufferTable(), null);
            mainPanel.add(getRadioButtonPanel(), null);
        }
        return mainPanel;
    }

    /**
     * <p>[概 要] ラジオボタンパネルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ラジオボタンパネル
     */
    private BasePanel getRadioButtonPanel() {
        if (radioButtonPanel == null) {
            radioButtonPanel = new BasePanel();
            radioButtonPanel.setLayout(null);

            ButtonGroup buttonGroup = new ButtonGroup();
            buttonGroup.add(getMonitorRadioButton());
            buttonGroup.add(getPinPointRadioButton());
            buttonGroup.add(getReserveRadioButton());

            radioButtonPanel.add(getMonitorRadioButton(), null);
            radioButtonPanel.add(getPinPointRadioButton(), null);
            radioButtonPanel.add(getReserveRadioButton(), null);
            radioButtonPanel.setLocation(10, 87);
            radioButtonPanel.setSize(250, 83);
        }
        return radioButtonPanel;
    }

    /**
     * <p>[概 要] ＩＰアドレスラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ＩＰアドレスラベル
     */
    private BaseLabel getIpAddressLabel() {
        if (ipAddressLabel == null) {
            ipAddressLabel = new BaseLabel("ＩＰアドレス：");
            ipAddressLabel.setLocation(10, 35);
            ipAddressLabel.setSize(120, 25);
            ipAddressLabel.setFont(FontFactory.getDefaultBoldFont());
        }
        return ipAddressLabel;
    }

    /**
     * <p>[概 要] 端末ラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 端末ラベル
     */
    private BaseLabel getTermLabel() {
        if (termLabel == null) {
            termLabel = new BaseLabel("端末名　　　：");
            termLabel.setLocation(10, 65);
            termLabel.setSize(120, 25);
            termLabel.setFont(FontFactory.getDefaultBoldFont());
        }
        return termLabel;
    }

    /**
     * <p>[概 要] ＩＰアドレステキストフィールド1を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ＩＰアドレステキストフィールド1
     */
    private BaseTextField getIpAddressTextField1() {
        if (ipAddressTextField1 == null) {
            ipAddressTextField1 = new BaseTextField();
            ipAddressTextField1.setEditable(true);
            ipAddressTextField1.setLimitLen(3, true);
            ipAddressTextField1.setLocation(114, 35);
            ipAddressTextField1.setSize(30, 25);
            // Enterキー押下後ipAddressTextField2へフォーカスを移す。
            ipAddressTextField1.addKeyListener(new KeyAdapter() {
                public void keyPressed(KeyEvent e) {
                    int code = e.getKeyCode();
                    if (code == KeyEvent.VK_ENTER) {
                        ipAddressTextField2.requestFocus();
                    }
                }
            });
        }
        return ipAddressTextField1;
    }

    /**
     * <p>[概 要] ＩＰアドレステキストフィールド2を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ＩＰアドレステキストフィールド2
     */
    private BaseTextField getIpAddressTextField2() {
        if (ipAddressTextField2 == null) {
            ipAddressTextField2 = new BaseTextField();
            ipAddressTextField2.setEditable(true);
            ipAddressTextField2.setLimitLen(3, true);
            ipAddressTextField2.setLocation(154, 35);
            ipAddressTextField2.setSize(30, 25);
            // フォーカスを設定する。
            ipAddressTextField2.addFocusListener(new FocusAdapter() {
                public void focusGained(FocusEvent e) {
                    foucusFlag = false;
                    setFocusTraversalPolicy(addFocus());
                }
            });
            // Enterキー押下後ipAddressTextField3へフォーカスを移す。
            ipAddressTextField2.addKeyListener(new KeyAdapter() {
                public void keyPressed(KeyEvent e) {
                    int code = e.getKeyCode();
                    if (code == KeyEvent.VK_ENTER) {
                        ipAddressTextField3.requestFocus();
                    }
                }
            });
        }
        return ipAddressTextField2;
    }

    /**
     * <p>[概 要] ＩＰアドレステキストフィールド3を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ＩＰアドレステキストフィールド3
     */
    private BaseTextField getIpAddressTextField3() {
        if (ipAddressTextField3 == null) {
            ipAddressTextField3 = new BaseTextField();
            ipAddressTextField3.setEditable(true);
            ipAddressTextField3.setLimitLen(3, true);
            ipAddressTextField3.setLocation(194, 35);
            ipAddressTextField3.setSize(30, 25);
            // フォーカスを設定する。
            ipAddressTextField3.addFocusListener(new FocusAdapter() {
                public void focusGained(FocusEvent e) {
                    foucusFlag = false;
                    setFocusTraversalPolicy(addFocus());
                }
            });
            // Enterキー押下後ipAddressTextField4へフォーカスを移す。
            ipAddressTextField3.addKeyListener(new KeyAdapter() {
                public void keyPressed(KeyEvent e) {
                    int code = e.getKeyCode();
                    if (code == KeyEvent.VK_ENTER) {
                        ipAddressTextField4.requestFocus();
                    }
                }
            });
        }
        return ipAddressTextField3;
    }

    /**
     * <p>[概 要] ＩＰアドレステキストフィールド4を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ＩＰアドレステキストフィールド4
     */
    private BaseTextField getIpAddressTextField4() {
        if (ipAddressTextField4 == null) {
            ipAddressTextField4 = new BaseTextField();
            ipAddressTextField4.setEditable(true);
            ipAddressTextField4.setLimitLen(3, true);
            ipAddressTextField4.setLocation(234, 35);
            ipAddressTextField4.setSize(30, 25);
            // フォーカスを設定する。
            ipAddressTextField4.addFocusListener(new FocusAdapter() {
                public void focusGained(FocusEvent e) {
                    foucusFlag = false;
                    setFocusTraversalPolicy(addFocus());
                }
            });
            // Enterキー押下後ipAddressTextField1へフォーカスを移す。
            ipAddressTextField4.addKeyListener(new KeyAdapter() {
                public void keyPressed(KeyEvent e) {
                    int code = e.getKeyCode();
                    if (code == KeyEvent.VK_ENTER) {
                        ipAddressTextField1.requestFocus();
                    }
                }
            });
        }
        return ipAddressTextField4;
    }

    /**
     * <p>[概 要] ドットラベル1を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ドットラベル1
     */
    private BaseLabel getdotLabel1() {
        if (dotLabel1 == null) {
            dotLabel1 = new BaseLabel(".");
            dotLabel1.setLocation(148, 40);
            dotLabel1.setSize(5, 25);
        }
        return dotLabel1;
    }

    /**
     * <p>[概 要] ドットラベル2を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ドットラベル2
     */
    private BaseLabel getdotLabel2() {
        if (dotLabel2 == null) {
            dotLabel2 = new BaseLabel(".");
            dotLabel2.setLocation(188, 40);
            dotLabel2.setSize(5, 25);
        }
        return dotLabel2;
    }

    /**
     * <p>[概 要] ドットラベル3を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ドットラベル3
     */
    private BaseLabel getdotLabel3() {
        if (dotLabel3 == null) {
            dotLabel3 = new BaseLabel(".");
            dotLabel3.setLocation(228, 40);
            dotLabel3.setSize(5, 25);
        }
        return dotLabel3;
    }

    /**
     * <p>[概 要] 端末名テキストフィールドを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 端末名テキストフィールド
     */
    private BaseTextField getTermTextField() {
        if (termTextField == null) {
            termTextField = new TermManageTextField();
            termTextField.setEditable(true);
            termTextField.setLimitLen(20, false);
            termTextField.setLocation(114, 65);
            termTextField.setSize(130, 25);
            // フォーカスを設定する。
            termTextField.addFocusListener(new FocusAdapter() {
                public void focusGained(FocusEvent e) {
                    foucusFlag = true;
                    setFocusTraversalPolicy(addFocus());
                }
            });
        }
        return termTextField;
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
            replayButton.setLocation(821, 5);
            // フォーカスを設定する。
            replayButton.addFocusListener(new FocusAdapter() {
                public void focusGained(FocusEvent e) {
                    foucusFlag = true;
                    setFocusTraversalPolicy(addFocus());
                }
            });
            replayButton.addActionListener(new ActionListener() {
                   public void actionPerformed(ActionEvent e) {
                       replayActionPerformed(e);
                   }
                });
        }
        return replayButton;
    }

    /**
     * <p>[概 要] 追加ボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 追加ボタン
     */
    private BaseButton getAddBaseButton() {
        if (addButton == null) {
            addButton = new BaseButton("追加");
            addButton.setLocation(10, 271);
            // フォーカスを設定する。
            addButton.addFocusListener(new FocusAdapter() {
                public void focusGained(FocusEvent e) {
                    foucusFlag = true;
                    setFocusTraversalPolicy(addFocus());
                }
            });
            addButton.addActionListener(new ActionListener() {
                   public void actionPerformed(ActionEvent e) {
                       addActionPerformed(e);
                   }
                });
        }
        return addButton;
    }

    /**
     * <p>[概 要] 監視端末（統制措置者端末）ラジオボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 監視端末（統制措置者端末）ラジオボタン
     */
    private BaseRadioButton getMonitorRadioButton() {
        if (monitorRadioButton == null) {
            monitorRadioButton = new BaseRadioButton(ARY_MONITOR_TERM[0] + "（統制措置者端末）");
            monitorRadioButton.setLocation(20, 5);
            monitorRadioButton.setSize(250, 25);
            monitorRadioButton.setSelected(true);
            monitorRadioButton.setFont(FontFactory.getDefaultBoldFont());
            // フォーカスを設定する。
            monitorRadioButton.addFocusListener(new FocusAdapter() {
                public void focusGained(FocusEvent e) {
                    foucusFlag = true;
                    setFocusTraversalPolicy(addFocus());
                }
            });
        }
        return monitorRadioButton;
    }

    /**
     * <p>[概 要] ピンポイント端末ラジオボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ピンポイント端末ラジオボタン
     */
    private BaseRadioButton getPinPointRadioButton() {
        if (pinPointRadioButton == null) {
            pinPointRadioButton = new BaseRadioButton(ARY_MONITOR_TERM[1]);
            pinPointRadioButton.setLocation(20, 25);
            pinPointRadioButton.setSize(185, 25);
            pinPointRadioButton.setFont(FontFactory.getDefaultBoldFont());
            // フォーカスを設定する。
            pinPointRadioButton.addFocusListener(new FocusAdapter() {
                public void focusGained(FocusEvent e) {
                    foucusFlag = true;
                    setFocusTraversalPolicy(addFocus());
                }
            });
        }
        return pinPointRadioButton;
    }

    /**
     * <p>[概 要] 予備端末ラジオボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 予備端末ラジオボタン
     */
    private BaseRadioButton getReserveRadioButton() {
        if (reserveRadioButton == null) {
            reserveRadioButton = new BaseRadioButton(ARY_MONITOR_TERM[2]);
            reserveRadioButton.setLocation(20, 45);
            reserveRadioButton.setSize(185, 25);
            reserveRadioButton.setFont(FontFactory.getDefaultBoldFont());
            // フォーカスを設定する。
            reserveRadioButton.addFocusListener(new FocusAdapter() {
                public void focusGained(FocusEvent e) {
                    foucusFlag = true;
                    setFocusTraversalPolicy(addFocus());
                }
            });
        }
        return reserveRadioButton;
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
            closeButton.setLocation(821, 271);
            // フォーカスを設定する。
            closeButton.addFocusListener(new FocusAdapter() {
                public void focusGained(FocusEvent e) {
                    foucusFlag = true;
                    setFocusTraversalPolicy(addFocus());
                }
            });
            closeButton.addActionListener(new CloseButtonActionAdapter(this));
        }
        return closeButton;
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
     * <p>[概 要] テーブルを返します。</p>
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
     * <p>[概 要] 監視端末一覧テーブルを返します。</p>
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
      
        // テーブルの生成
        // IV-V1-2-1 削除開始
        // BaseTable table = new BaseTable();
        // セルの選択状態を暗くする。
        // table.getCellAreaHandler().setTableCellInfo(new BaseTableCellInfo());
        // 固定カラム数
        // table.setFrozenColumns(6);
        // IV-V1-2-1 削除終了
        // カラムヘッダ行グループの生成
        BaseTableRowGroup columnHeader = new BaseTableRowGroup(TABLE_COLUMN_SIZE);

        for (int grouploop = 0; grouploop < TABLE_COLUMN_HEDAER.length; grouploop++) {
            // カラムヘッダ行の生成
            BaseTableRow colRow = new BaseTableRow(TABLE_COLUMN_SIZE);
            for (int rowLoop = 0; rowLoop < TABLE_COLUMN_SIZE; rowLoop++) {
                // カラムヘッダセルの値を設定
                colRow.setValueAt(TABLE_COLUMN_HEDAER[grouploop][rowLoop], rowLoop);

                // カラムヘッダ行のセルスタイルの設定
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
            // カラムヘッダ行グループに追加する
            columnHeader.addTableRow(colRow);
        }
        // 列幅
        // IV-V1-2-1 削除行
        // int[] columnWidth = {25, 100, 128, 104, 30, 187, 55, 0, 0};
        // テーブルへヘッダ行の設定
        // IV-V1-2-1 変更行
        // table.setColumnHeader(columnHeader, columnWidth);
        table.setColumnHeader(columnHeader);
        // テーブルヘッダ行の高さ設定
        // IV-V1-2-1 削除行
        // table.setPixelHeight(JCTableEnum.ALL, 21);
        // テーブルの設定
        table.setEnabled(true);
        table.setLocation(280, 35);
        // IV-V1-2-1 変更行
        // table.setSize(655, 231);
        table.setSize(columnWidthSize, TABLE_ROW_HEIGHT);
        //垂直スクロールバーを必要なときに設定
        // IV-V1-2-1 削除行
        // table.setVertSBDisplay(JCTableEnum.SCROLLBAR_AS_NEEDED);

        // テーブルのマウスリスナークラス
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
     * @param rowValueBO 行グループ
     * @param detailloop 行数
     * @return 行グループオブジェクト
     */
    private BaseTableRowGroup makeGroup(EntryMonitorTermBO rowValueBO, int detailloop) {
        // ポップアップを生成するクラス
        PopupTableRowGroup detailRowGroup = new PopupTableRowGroup(TABLE_COLUMN_SIZE);
        // グループ行内ループ
        BaseTableRow detailRow = new BaseTableRow(TABLE_COLUMN_SIZE);
        
        // IV-V1-2-1 追加行
        detailRow.setHeight(TABLE_ROW_HEIGHT);
        // 列ループ
        for (int rowLoop = 0; rowLoop < TABLE_COLUMN_SIZE; rowLoop++) {
            // セルスタイルの設定
            BaseCellStyle cellStyle = new BaseCellStyle();
            // セル編集可否設定
            cellStyle.setEditable(false);
            // セルボーダー設定
            // IV-V1-2-1 削除行
            // cellStyle.setCellBorderSides(JCTableEnum.BORDERSIDE_ALL);
            switch (rowLoop) {
                case 0:
                    // Noを設定
                    detailRow.setValueAt(Integer.toString(detailloop + 1), rowLoop);
                    // 水平位置設定(左詰)
                    cellStyle.setHorizontalAlignment(JLabel.RIGHT);
                    break;
                case 1:
                    // IPアドレスを設定
                    detailRow.setValueAt(rowValueBO.getIpAddress(), rowLoop);
                    // 水平位置設定(左詰)
                    cellStyle.setHorizontalAlignment(JLabel.LEFT);
                    break;
                case 2:
                    // 端末名を設定
                    detailRow.setValueAt(rowValueBO.getTermName(), rowLoop);
                    // 水平位置設定(左詰)
                    cellStyle.setHorizontalAlignment(JLabel.LEFT);
                    break;
                case 3:
                    // 監視端末種別を設定
                    detailRow.setValueAt(rowValueBO.getMonitorTermKindName(), rowLoop);
                    // 水平位置設定(左詰)
                    cellStyle.setHorizontalAlignment(JLabel.LEFT);
                    break;
                case 4:
                    // 統制を設定
                    // 統制措置者端末には○
                    if (rowValueBO.getTermKindCd().intValue() == CTRL_TERM_CD) {
                        detailRow.setValueAt("○", rowLoop);
                    }
                    // 水平位置設定(中央)
                    cellStyle.setHorizontalAlignment(JLabel.CENTER);
                    break;
                case 5:
                    // 端末グループ設定
                    detailRow.setValueAt(rowValueBO.getTermGroupName(), rowLoop);
                    // 水平位置設定(左詰)
                    cellStyle.setHorizontalAlignment(JLabel.LEFT);
                    break;
                case 6:
                    // 端末状態
                    detailRow.setValueAt(rowValueBO.getTermStateName(), rowLoop);
                    // 水平位置設定(左詰)
                    cellStyle.setHorizontalAlignment(JLabel.LEFT);
                    break;
                case 7:
                    // 端末管理ＩＤ(隠し項目)
                    detailRow.setValueAt(rowValueBO.getTermManageId(), rowLoop);
                    break;
                case 8:
                    // ユーザー区分(隠し項目)
                    detailRow.setValueAt(rowValueBO.getTermKindCd(), rowLoop);
                    break;
                default:
            }
            // 垂直位置設定(中央)
            cellStyle.setVerticalAlignment(JLabel.CENTER);
            // セル文字色設定
            cellStyle.setForeground(BaseColorConstants.FORE_WIDGETS);
            // IV-V1-2-1 追加開始
            cellStyle.setBorder(new MyBevelBorder(BevelBorder.LOWERED, true, true, true, true));
            cellStyle.setBackground(BaseColorConstants.BACK_TABLE_CELL);
            // IV-V1-2-1 追加終了
            // 行にスタイルを設定
            detailRow.setCellStyleAt(cellStyle, rowLoop);
        }
        // 行グループに行を設定
        detailRowGroup.addTableRow(detailRow);

        return detailRowGroup;
    }

    /**
     * <p>[概 要] 再表示ボタン押下処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param e アクションイベント
     */
    private void replayActionPerformed(ActionEvent e) {
        //CWK2-0276SI4 削除開始
//        // テーブル情報を削除
//        termTable.removeAllData();
        //CWK2-0276SI4 削除終了
        // 初期情報取得
        getInitInfomation();
    }

    /**
     * <p>[概 要] 監視端末端末種別変更処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param e アクションイベント
     */
    private void changeMonitorActionPerformed(ActionEvent e) {
        // 端末更新確認ダイアログ表示( 監視中、非監視中、端末グループに登録時は削除不可 )
        if (termStat.equals("監視中") || termStat.equals("非監視中") || termGroup != null) {
            dialog = getDialog("CB03003",
                                DialogConstants.BUTTON_KIND_OK,
                                DialogConstants.MESSAGE_KIND_WARNING,
                                null);
            dialog.showDialog();
        } else {
            aryMonitorTermValue.clear();
            // 監視端末種別変更確認ダイアログ情報をセット
            dialogProcessKind = "updKd";
            for (int i = 0; i < ARY_MONITOR_TERM.length; i++) {
                if (ARY_MONITOR_TERM[i].equals(termKindName)) {
                    aryMonitorTermValue.add("1");
                } else {
                    aryMonitorTermValue.add("0");
                }
            }
            // ラジオボタン表示項目
            String[] value = {ARY_MONITOR_TERM[0] + "（統制措置者端末）",
                              (String)aryMonitorTermValue.get(0),
                              ARY_MONITOR_TERM[1],
                              (String)aryMonitorTermValue.get(1),
                              ARY_MONITOR_TERM[2],
                              (String)aryMonitorTermValue.get(2)};
            // 監視端末端末種別変更確認ダイアログ表示
            specialDialog = getTermManageDialog("CB03005",
                                                TermManageDialog.MESSAGE_TYPE_RADIO,
                                                value);
            SwingUtilities.invokeLater(new Runnable() {
                public void run() {
                    specialDialog.showDialog();
                }
            });
        }
    }

    /**
     * <p>[概 要] 端末名変更処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param e アクションイベント
     */
    private void changeTermActionPerformed(ActionEvent e) {
        // 端末名変更確認ダイアログ情報をセット
        dialogProcessKind = "updNm";
        // テキストフィールド表示項目
        String[] value = {"20", termName};
        // 端末名変更確認ダイアログ表示
        specialDialog = getTermManageDialog("CB03006",
                                             TermManageDialog.MESSAGE_TYPE_TEXT,
                                             value);
        SwingUtilities.invokeLater(new Runnable() {
            public void run() {
                specialDialog.showDialog();
            }
        });
    }

    /**
     * <p>[概 要] 端末情報削除処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param e アクションイベント
     */
    private void deleteActionPerformed(ActionEvent e) {
        // 端末削除確認ダイアログ表示( 監視中、非監視中、端末グループに登録時は削除不可 )
        if (termStat.equals("監視中") || termStat.equals("非監視中") || termGroup != null) {
            dialog = getDialog("CB03002",
                                DialogConstants.BUTTON_KIND_OK,
                                DialogConstants.MESSAGE_KIND_WARNING,
                                null);
        } else {
            dialogProcessKind = "del";
            dialog = getDialog("CB03004",
                                DialogConstants.BUTTON_KIND_YESNO,
                                DialogConstants.MESSAGE_KIND_QUESTION,
                                null);
        }
        dialog.showDialog();
    }

    /**
     * <p>[概 要] 追加ボタン押下処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param e アクションイベント
     */
    private void addActionPerformed(ActionEvent e) {
        boolean ret = true;

        // ＩＰアドレス入力チェック
        if (ipAddressTextField1.getText() == null || ipAddressTextField1.getText().equals("")) {
            ret = false;
        } else if (ipAddressTextField2.getText() == null || ipAddressTextField2.getText().equals("")) {
            ret = false;
        } else if (ipAddressTextField3.getText() == null || ipAddressTextField3.getText().equals("")) {
            ret = false;
        } else if (ipAddressTextField4.getText() == null || ipAddressTextField4.getText().equals("")) {
            ret = false;
        }
        if (!ret) {
            String[] strMessage = {""};
            // ＩＰアドレス未入力エラーダイアログを表示
            dialog = getDialog("CB03012"
                             , DialogConstants.BUTTON_KIND_OK
                             , DialogConstants.MESSAGE_KIND_WARNING
                             , strMessage);
            dialog.showDialog();
            return;
        }

        // ＩＰアドレスのゼロ埋めのチェックと除去
        ipAddressTextField1.setText("" + Integer.parseInt(ipAddressTextField1.getText()));
        ipAddressTextField2.setText("" + Integer.parseInt(ipAddressTextField2.getText()));
        ipAddressTextField3.setText("" + Integer.parseInt(ipAddressTextField3.getText()));
        ipAddressTextField4.setText("" + Integer.parseInt(ipAddressTextField4.getText()));

        // ＩＰアドレス妥当性チェック
        if (Integer.parseInt(ipAddressTextField1.getText()) > 223
                || Integer.parseInt(ipAddressTextField1.getText()) < 1) {
            ret = false;
        } else if (Integer.parseInt(ipAddressTextField2.getText()) > 255
                || Integer.parseInt(ipAddressTextField2.getText()) < 0) {
            ret = false;
        } else if (Integer.parseInt(ipAddressTextField3.getText()) > 255
                || Integer.parseInt(ipAddressTextField3.getText()) < 0) {
            ret = false;
        } else if (Integer.parseInt(ipAddressTextField4.getText()) > 255
                || Integer.parseInt(ipAddressTextField4.getText()) < 0) {
            ret = false;
        }
        if (!ret) {
            String[] strMessage = {""};
            // ＩＰアドレス妥当性エラーダイアログを表示
            dialog = getDialog("CB03013"
                             , DialogConstants.BUTTON_KIND_OK
                             , DialogConstants.MESSAGE_KIND_WARNING
                             , strMessage);
            dialog.showDialog();
            return;
        }
        // 端末名未入力チェック
        if (termTextField.getText() == null || termTextField.getText().equals("")) {
            String[] strMessage = {""};
            // 端末名入力エラーダイアログを表示
            dialog = getDialog("CB03012"
                             , DialogConstants.BUTTON_KIND_OK
                             , DialogConstants.MESSAGE_KIND_WARNING
                             , strMessage);
            dialog.showDialog();
            return;
        }
        // テーブルからデータソースを取得
        //CWK2-0276SI4 修正開始
//        BaseTableDataModel tableDataModel = (BaseTableDataModel) termTable.getDataSource();
//        int numRows = termTable.getNumRows();
        // IV-V1-2-1 変更開始
        // BaseTableDataModel tableDataModel = (BaseTableDataModel) getVisibleTable().getDataSource();
        BaseTableDataModel tableDataModel = (BaseTableDataModel) getVisibleTable().getBaseTableDataModel();
        // int numRows = getVisibleTable().getNumRows();
        int numRows = getVisibleTable().getRowCount();
        // IV-V1-2-1 変更終了
        //CWK2-0276SI4 修正終了

        // IV-V1-2-1 変更行
        // for (int i = 1; i < numRows; i++) {
        for (int i = 0; i < numRows; i++) {
            // テーブルの詳細テーブル行を1件取得する。
            IBaseTableRow ibTableRow = tableDataModel.getTableRow(i);
            IBaseTableRowGroup ibGroup = ibTableRow.getTableRowGroup();
            // 予備端末の重複チェック
            if (reserveRadioButton.isSelected()) {
                if (ibGroup.getTableRow(0).getValueAt(3) != null) {
                    if (ibGroup.getTableRow(0).getValueAt(3).toString().equals("予備端末")) {
                        // 予備端末のエラーダイアログを表示
                        dialog = getDialog("CB03014"
                                         , DialogConstants.BUTTON_KIND_OK
                                         , DialogConstants.MESSAGE_KIND_WARNING
                                         , null);
                        dialog.showDialog();
                        return;
                    }
                }
            }
            // ＩＰアドレスの重複チェック
            if (ibGroup.getTableRow(0).getValueAt(1) != null) {
                // ＩＰアドレスの取得
                String ipAddress = ipAddressTextField1.getText() + "."
                                 + ipAddressTextField2.getText() + "."
                                 + ipAddressTextField3.getText() + "."
                                 + ipAddressTextField4.getText();
                if (ibGroup.getTableRow(0).getValueAt(1).toString().equals(ipAddress)) {
                    // ＩＰアドレスのエラーダイアログを表示
                    dialog = getDialog("CB03012"
                                                , DialogConstants.BUTTON_KIND_OK
                                     , DialogConstants.MESSAGE_KIND_WARNING
                                     , null);
                    dialog.showDialog();
                    return;
                }
            }
            // 端末名の重複チェック
            if (ibGroup.getTableRow(0).getValueAt(2) != null) {
                if (ibGroup.getTableRow(0).getValueAt(2).toString().equals(termTextField.getText())) {
                    // 端末名の重複エラーダイアログを表示
                    dialog = getDialog("CB03012"
                                     , DialogConstants.BUTTON_KIND_OK
                                     , DialogConstants.MESSAGE_KIND_WARNING
                                     , null);
                    dialog.showDialog();
                    return;
                }
            }
        }
        // 追加確認ダイアログ情報をセット
        dialogProcessKind = "ent";
        // 追加確認ダイアログを表示
        String[] message = {""};
        dialog = BaseDialog.createDialog(
                                               this,
                                               FUNCTION_NAME,
                                               null,
                                               DialogConstants.BUTTON_KIND_YESNO,
                                               DialogConstants.MESSAGE_KIND_QUESTION,
                                               "CB03011",
                                               message
                                               );
        dialog.showDialog();
    }

    /**
     * <p>[概 要] 現在監視端末登録機能の画面に表示されているテーブルを返します。</p>
     * <p>[詳 細] ダブルバッファリングされたテーブルのうち、このメソッドが呼び出された
     *            時点で監視端末登録機能の画面に表示されているテーブルを返します。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0276SI4 対応により追加。</p>
     * @return 監視端末登録機能の画面に表示されているテーブル
     */
    private BaseTable getVisibleTable() {

        // 監視端末登録テーブルが表示されている場合
        // IV-V1-2-1 変更開始
        // if (getTable().isVisible()) {
        if (tableData.isVisible()) {
            // テーブルを返す。
            // return getTable();
            return tableData;
        } else {
            // バッファテーブルを返す。
            // return getBufferTable();
            return bufferTableData;
        }
        // IV-V1-2-1 変更終了
    }

    /**
     * <p>[概 要] 終了時に呼ばれるメソッドです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public void closeActionPerformed() {
        // 親画面を活性化する。
        parentFrame.setEnabled(true);
        // 親画面の初期処理
        ((DispMonitorSttnMonitorTermCL)parentFrame).getInitInfomation();
        PublishingConnect.getInstance().removeDispMonitorSttnMonitorTermChildCL();
        dispose();
    }

    /**
     * <p>[概 要] 初期情報取得処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public void getInitInfomation() {
        // 初期表示情報の取得
        // メッセージを生成
        requestEntryMonitorTermBO = new EntryMonitorTermBO();
        // 処理IDを設定する。
        requestEntryMonitorTermBO.setProcessId("init");
        // 初期情報取得のイベント処理を非同期で行うスレッド
        EntryMonitorTermEventThread thread = new EntryMonitorTermEventThread(this, requestEntryMonitorTermBO);
        thread.start();
    }

    /**
     * <p>[概 要] 監視端末登録処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void entMonitorTerm() {
        // ＩＰアドレスの取得
        String ipAddress = ipAddressTextField1.getText() + "."
                         + ipAddressTextField2.getText() + "."
                         + ipAddressTextField3.getText() + "."
                         + ipAddressTextField4.getText();
        // 監視端末種別ＣＤの取得
        int monitorTermKindCd = 1;
        if (pinPointRadioButton.isSelected()) {
            monitorTermKindCd = 2;
        } else if (reserveRadioButton.isSelected()) {
            monitorTermKindCd = 3;
        }
        // メッセージを生成
        requestEntryMonitorTermBO = new EntryMonitorTermBO();
        // 処理IDをセット
        requestEntryMonitorTermBO.setProcessId("ent");
        // 端末管理ＩＤをセット
        requestEntryMonitorTermBO.setTermManageId(ipAddress);
        // 端末名称をセット
        requestEntryMonitorTermBO.setTermName(termTextField.getText());
        // 監視端末種別ＣＤをセット
        requestEntryMonitorTermBO.setMonitorTermKindCd(new Integer(monitorTermKindCd));
        // ＩＰアドレスをセット
        requestEntryMonitorTermBO.setIpAddress(ipAddress);
        // 登録ボタンのイベント処理を非同期で行うスレッド
        EntryMonitorTermEventThread thread = new EntryMonitorTermEventThread(this, requestEntryMonitorTermBO);
        thread.start();
    }

    /**
     * <p>[概 要] 監視端末種別更新処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param inputAnswer 監視端末種別
     * @param mode 監視区域設定チェックの有無
     */
    public void updKdMonitorTermKindCd(String inputAnswer, int mode) {
        // メッセージを生成
        requestEntryMonitorTermBO = new EntryMonitorTermBO();
        // 処理IDをセット
        requestEntryMonitorTermBO.setProcessId("updKd");
        // 端末管理ＩＤをセット
        requestEntryMonitorTermBO.setTermManageId(termId);
        // 監視端末種別ＣＤをセット
        int monitorTermKindCd = 0;
        // ＩＰアドレスをセット
        requestEntryMonitorTermBO.setIpAddress(termIpAddress);
        // 区域設定されている場合のメッセージIDです。
        String messageId = null;

        for (int i = 0; i < ARY_MONITOR_TERM.length; i++) {
            if (i == 0) {
                if (inputAnswer.equals("監視端末（統制措置者端末）")) {
                    monitorTermKindCd = 1;
                    break;
                }
            } else {
                if (inputAnswer.equals(ARY_MONITOR_TERM[i])) {
                    monitorTermKindCd = i + 1;
                    break;
                }
            }
        }

        if ("ピンポイント端末".equals(selectName)) {
            messageId = "CB03015";
        } else {
            messageId = "CB03016";
        }

        requestEntryMonitorTermBO.setChkMessageId(messageId);
        requestEntryMonitorTermBO.setCheckAreaFlg(mode);
        requestEntryMonitorTermBO.setMonitorTermKindCd(new Integer(monitorTermKindCd));
        // ユーザー区分ＣＤをセット
        requestEntryMonitorTermBO.setTermKindCd(userKbnCd);
        // 登録ボタンのイベント処理を非同期で行うスレッド
        EntryMonitorTermEventThread thread = new EntryMonitorTermEventThread(this, requestEntryMonitorTermBO);
        thread.start();
    }

    /**
     * <p>[概 要] 対象端末が監視区域設定されているかどうかをチェックします。</p>
     * <p>[詳 細] 対象端末がピンポイント端末、予備端末の場合にチェックされます。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void chkSetTermArea() {

        // 対象端末がどの端末かを特定する。
        for (int i = 0; i < ARY_MONITOR_TERM.length; i++) {
            if ("1".equals(aryMonitorTermValue.get(0))) {
                selectName = ARY_MONITOR_TERM[0] + "（統制措置者端末）";
            } else if ("1".equals(aryMonitorTermValue.get(1))) {
                selectName = ARY_MONITOR_TERM[1];
            } else if ("1".equals(aryMonitorTermValue.get(2))) {
                selectName = ARY_MONITOR_TERM[2];
            }
        }

        // 対象端末がピンポイント端末もしくは予備端末の場合
        if ("ピンポイント端末".equals(selectName) || "予備端末".equals(selectName)) {
            // 変更先の端末が同じ端末でない場合
            if (!selectName.equals(specialDialog.getInputAnswer())) {
                // 監視区域設定されているかをチェックする
                updKdMonitorTermKindCd(specialDialog.getInputAnswer(), EntryMonitorTermBO.SET_CHECK_AERA_ON);
            }
        // 対象端末が監視端末の場合
        } else {
            // 変更先の端末が同じ端末でない場合
            if (!selectName.equals(specialDialog.getInputAnswer())) {
                // 監視端末種別更新処理を実行(ダイアログから監視端末種別ＣＤをセット)
                updKdMonitorTermKindCd(specialDialog.getInputAnswer(), EntryMonitorTermBO.SET_CHECK_AERA_OFF);
            }
        }
    }

    /**
     * <p>[概 要] 監視端末名更新処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param inputAnswer 監視端末名
     */
    public void updNmMonitorTermName(String inputAnswer) {
        // メッセージを生成
        requestEntryMonitorTermBO = new EntryMonitorTermBO();
        // 処理IDをセット
        requestEntryMonitorTermBO.setProcessId("updNm");
        // 端末管理ＩＤをセット
        requestEntryMonitorTermBO.setTermManageId(termId);
        // 端末名称をセット
        requestEntryMonitorTermBO.setTermName(inputAnswer);
        // ユーザー区分ＣＤをセット
        requestEntryMonitorTermBO.setTermKindCd(userKbnCd);
        // ＩＰアドレスをセット
        requestEntryMonitorTermBO.setIpAddress(termIpAddress);
        // 登録ボタンのイベント処理を非同期で行うスレッド
        EntryMonitorTermEventThread thread = new EntryMonitorTermEventThread(this, requestEntryMonitorTermBO);
        thread.start();
    }

    /**
     * <p>[概 要] 監視端末削除処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param mode 区域チェックフラグ
     */
    public void deleteMonitorTerm(int mode) {
        // メッセージを生成
        requestEntryMonitorTermBO = new EntryMonitorTermBO();
        // 処理IDをセット
        requestEntryMonitorTermBO.setProcessId("del");
        // 端末管理ＩＤをセット
        requestEntryMonitorTermBO.setTermManageId(termId);
        // 端末名称をセット
        requestEntryMonitorTermBO.setTermName(termName);
        // ユーザー区分ＣＤをセット
        requestEntryMonitorTermBO.setTermKindCd(userKbnCd);
        // ＩＰアドレスをセット
        requestEntryMonitorTermBO.setIpAddress(termIpAddress);

        //端末種別を取得する
        //CWK2-0276SI4 修正開始
//        IBaseTableRowGroup rg = (IBaseTableRowGroup)(termTable.getSelectedTableRowGroup().get(0));
        // IV-V1-2-1 変更行
        // IBaseTableRowGroup rg = (IBaseTableRowGroup)(getVisibleTable().getSelectedTableRowGroup().get(0));
        IBaseTableRowGroup rg = (IBaseTableRowGroup)(getVisibleTable().getSelectedTableRowGroup(0));
        //CWK2-0276SI4 修正終了
        IBaseTableRow      rr = rg.getTableRow(0);
        String termKind       = (String)rr.getValueAt(3);

        //ピンポイント端末
        if (termKind.equals(ARY_MONITOR_TERM[1])) {
            // 区域チェックフラグをセット
            requestEntryMonitorTermBO.setCheckAreaFlg(mode);
            requestEntryMonitorTermBO.setMonitorTermKindCd(new Integer(KTermSbtConstants.PINPOINT));
            if (mode == EntryMonitorTermBO.SET_CHECK_AERA_ON) {
                // ダイアログ用メッセージIDをセット
                requestEntryMonitorTermBO.setChkMessageId("CB03015");
            }
        //予備端末
        } else if (termKind.equals(ARY_MONITOR_TERM[2])) {
            // 区域チェックフラグをセット
            requestEntryMonitorTermBO.setCheckAreaFlg(mode);
            requestEntryMonitorTermBO.setMonitorTermKindCd(new Integer(KTermSbtConstants.SPARE));
            if (mode == EntryMonitorTermBO.SET_CHECK_AERA_ON) {
                // ダイアログ用メッセージIDをセット
                requestEntryMonitorTermBO.setChkMessageId("CB03016");
            }
        //監視端末
        } else {
            // 区域チェックフラグをセット
            requestEntryMonitorTermBO.setCheckAreaFlg(EntryMonitorTermBO.SET_CHECK_AERA_OFF);
            requestEntryMonitorTermBO.setMonitorTermKindCd(new Integer(KTermSbtConstants.MONITORING));
        }

        // 登録ボタンのイベント処理を非同期で行うスレッド
        EntryMonitorTermEventThread thread = new EntryMonitorTermEventThread(this, requestEntryMonitorTermBO);
        thread.start();
    }

    /**
     * <p>[概 要] 結果電文の反映処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[履 歴] 2012/03/08 II-V1-5-2 変更</p>
     * <p>[備 考] 特にありません。</p>
     * @param resMessage 結果電文
     */
    protected void executeInfoDisp(EntryMonitorTermBO resMessage) {
        // ダイアログメッセージ設定
        dialog = null;
        // 初期情報反映
        if (resMessage.getProcessId().equals("init")) {

            // II-V1-5-2 追加行
            // 画面コンポネントを活性化状態にします。
            setComponentEnabled(true);

            // 詳細行を設定
            //CWK2-0276SI4 修正開始
//            setMakeGroup(resMessage, 0);
            setMakeGroup(resMessage);
            //CWK2-0276SI4 修正終了
        } else {
            // 監視端末登録情報反映
            if (resMessage.getProcessId().equals("ent")) {
                // 詳細行を設定
                //CWK2-0276SI4 修正開始
//                setMakeGroup(resMessage, 1);
                setMakeGroup(resMessage);
                //CWK2-0276SI4 修正終了
            // 監視端末種別更新情報反映
            } else if (resMessage.getProcessId().equals("updKd")) {
                if (EntryMonitorTermBO.SET_CHECK_AERA_ON == resMessage.getCheckAreaFlg()) {
                    if (resMessage.getAreaListCount() == 0) {
                        // 監視端末種別更新処理を実行(ダイアログから監視端末種別ＣＤをセット)
                        updKdMonitorTermKindCd(specialDialog.getInputAnswer(), EntryMonitorTermBO.SET_CHECK_AERA_OFF);
                    }
                } else {
                    // 監視端末種別名を詳細テーブル行へセット
                    setTermTableValueAt(termKindName, termNo, 3);
                }
            // 監視端末名更新処理
            } else if (resMessage.getProcessId().equals("updNm")) {
                // 監視端末種別名を詳細テーブル行へセット
              System.out.println("termName = " + termName);
                setTermTableValueAt(termName, termNo, 2);
            // 監視端末削除処理
            } else if (resMessage.getProcessId().equals("del")) {
                if (EntryMonitorTermBO.SET_CHECK_AERA_OFF == resMessage.getCheckAreaFlg()
                        || resMessage.getAreaListCount() == 0) {
                    // 詳細行を設定
                    //CWK2-0276SI4 修正開始
//                    setMakeGroup(resMessage, 1);
                    setMakeGroup(resMessage);
                    //CWK2-0276SI4 修正終了
                }
            }
        }
    }

    /**
     * <p>[概 要] 画面を非活性制御します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    protected void setErrorEnabled() {
        // 追加ボタンを非活性
        addButton.setEnabled(false);
        //CWK2-0128FC 修正開始
//        // 再表示ボタンを非活性
//        replayButton.setEnabled(false);
        // 再表示ボタンを活性化
        replayButton.setEnabled(true);
        //CWK2-0128FC 修正終了
        // ＩＰアドレステキストフィールド1を非活性
        ipAddressTextField1.setEnabled(false);
        // ＩＰアドレステキストフィールド2を非活性
        ipAddressTextField2.setEnabled(false);
        // ＩＰアドレステキストフィールド3を非活性
        ipAddressTextField3.setEnabled(false);
        // ＩＰアドレステキストフィールド4を非活性
        ipAddressTextField4.setEnabled(false);
        // 端末名テキストフィールドを非活性
        termTextField.setEditable(false);
        // 監視端末ラジオボタンを非活性
        monitorRadioButton.setEnabled(false);
        // ピンポイント端末ラジオボタンを非活性
        pinPointRadioButton.setEnabled(false);
        // 予備端末ラジオボタンを非活性
        reserveRadioButton.setEnabled(false);
        // 閉じるボタンにフォーカスを移す。
        closeButton.requestFocus();
    }

    /**
     * <p>[概 要] 画面の活性/非活性制御します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[履 歴] 2012/03/08 II-V1-5-2 追加</p>
     * <p>[備 考] 特にありません。</p>
     * @param flag true 活性 false 非活性
     */
    protected void setComponentEnabled(boolean flag) {

        addButton.setEnabled(flag);
        ipAddressTextField1.setEnabled(flag);
        ipAddressTextField2.setEnabled(flag);
        ipAddressTextField3.setEnabled(flag);
        ipAddressTextField4.setEnabled(flag);
        termTextField.setEditable(flag);
        monitorRadioButton.setEnabled(flag);
        pinPointRadioButton.setEnabled(flag);
        reserveRadioButton.setEnabled(flag);
    }

    /**
     * <p>[概 要] 監視端末種別変更ダイアログを表示します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[履 歴] 2012/03/08 II-V1-5-2 追加</p>
     * <p>[備 考] 特にありません。</p>
     */
    protected void showMonitorDialog() {

        // 配信サーバ同時実行数制限によるダイアログが表示されていることを示します。
        limitDialogFlg = true;

        dialogProcessKind = "updKd";

        // 前回選択した監視端末種別を選択状態にします。
        List arySelectMonitorTerm = new ArrayList();
        for (int i = 0; i < ARY_MONITOR_TERM.length; i++) {
            if (ARY_MONITOR_TERM[i].equals(termKindName)) {
                arySelectMonitorTerm.add("1");
            } else {
                arySelectMonitorTerm.add("0");
            }
        }

        String[] value = {ARY_MONITOR_TERM[0] + "（統制措置者端末）",
                          (String) arySelectMonitorTerm.get(0),
                          ARY_MONITOR_TERM[1],
                          (String) arySelectMonitorTerm.get(1),
                          ARY_MONITOR_TERM[2],
                          (String) arySelectMonitorTerm.get(2)};

        // 監視端末種別変更ダイアログを表示します。
        specialDialog = getTermManageDialog("CB03005",
                                            TermManageDialog.MESSAGE_TYPE_RADIO,
                                            value);
        specialDialog.showDialog();
    }

    /**
     * <p>[概 要] 端末名変更ダイアログを表示します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[履 歴] 2012/03/08 II-V1-5-2 追加</p>
     * <p>[備 考] 特にありません。</p>
     */
    protected void showTermNameDialog() {

        // 配信サーバ同時実行数制限によるダイアログが表示されていることを示します。
        limitDialogFlg = true;

        // 端末名変更ダイアログを表示します。
        changeTermActionPerformed(new ActionEvent(new Object(), 0, null));
    }

    /**
     * <p>[概 要] 画面情報をクリアします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    protected void frameClear() {
        // ＩＰアドレステキストフィールド1情報を削除
        ipAddressTextField1.removeAll();
        // ＩＰアドレステキストフィールド2情報を削除
        ipAddressTextField2.removeAll();
        // ＩＰアドレステキストフィールド3情報を削除
        ipAddressTextField3.removeAll();
        // ＩＰアドレステキストフィールド4情報を削除
        ipAddressTextField4.removeAll();
        // 端末名テキストフィールド情報を削除
        termTextField.removeAll();
        // テーブル情報を削除
        //CWK2-0276SI4 修正開始
//        termTable.removeAllData();
        getVisibleTable().removeAllData();
        //CWK2-0276SI4 修正終了
    }

    /**
     * <p>[概 要] 初期情報取得、登録、削除完了後の詳細行設定処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0276SI4対応により削除。</p>
     * @param resMessage 結果電文
     * @param flg 初期情報取得、登録、削除処理判別フラグ
     */
//    private void setMakeGroup(EntryMonitorTermBO resMessage, int flg) {
//        // 登録、削除はテーブルを破棄
//        if (flg == 1) {
//            // テーブルを破棄
//            termTable.removeAllData();
//        }
//        // 初期表示情報の取得
//        // テーブル展開用配列に詳細データを格納
//        col = resMessage.getDetail();
//
//        // 詳細行を設定する
//        SwingUtilities.invokeLater(new Runnable() {
//            public void run() {
//                getBufferTable().setVisible(true);
//                getTable().setVisible(false);
//            }
//        });
//        BaseTableRowGroup[] tableRow = new BaseTableRowGroup[col.size()];
//        for (int i = 0; i < col.size(); i++) {
//            tableRow[i] = makeGroup((EntryMonitorTermBO)(col.get(i)), i);
//        }
//        // テーブルに追加。
//        getTable().addTableRowGroups(tableRow);
//        SwingUtilities.invokeLater(new Runnable() {
//            public void run() {
//                getTable().setVisible(true);
//                getBufferTable().setVisible(false);
//            }
//        });
//    }

    /**
     * <p>[概 要] 初期情報取得、登録、削除完了後の詳細行設定処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0276SI4対応により追加。</p>
     * @param resMessage 結果電文
     */
    private void setMakeGroup(EntryMonitorTermBO resMessage) {

        // 初期表示情報の取得
        // テーブル展開用配列に詳細データを格納
        col = resMessage.getDetail();
        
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

        //監視端末登録テーブルが表示されている場合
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

        BaseTableRowGroup[] tableRow = new BaseTableRowGroup[col.size()];
        for (int i = 0; i < col.size(); i++) {
            tableRow[i] = makeGroup((EntryMonitorTermBO)(col.get(i)), i);
        }

        //表示されていないテーブルに行グループをつべて追加
        notVisibleTable.addTableRowGroups(tableRow);
        
        // IV-V1-2-1 追加開始
        notVisibleTable.setSize(columnWidthSize, tableRow.length * TABLE_ROW_HEIGHT);
        if(sPane == null) {
            sPane = new JScrollPane(tableRow.length * TABLE_ROW_HEIGHT > TABLE_ROW_HEIGHT * 10 ? JScrollPane.VERTICAL_SCROLLBAR_ALWAYS : JScrollPane.VERTICAL_SCROLLBAR_NEVER, JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);
            sPane.setLocation(280, 35 + TABLE_ROW_HEIGHT);
            sPane.setSize(columnWidthSize + 18, tableRow.length * TABLE_ROW_HEIGHT > TABLE_ROW_HEIGHT * 10 ? TABLE_ROW_HEIGHT * 10 : tableRow.length * TABLE_ROW_HEIGHT);
            sPane.getViewport().setBackground(BaseColorConstants.BACK_WIDGETS);
            sPane.setBorder(new LineBorder(Color.BLACK, 0));
            sPane.setVisible(true);
        }
        // IV-V1-2-1 追加終了

        try {
            SwingUtilities.invokeAndWait(new Runnable() {
                public void run() {
                    //詳細行を設定する
                    visibleTable.setVisible(false);
                    notVisibleTable.setVisible(true);
                    
                    // IV-V1-2-1 追加行
                    sPane.setViewportView(notVisibleTable);
                }
            });
            // IV-V1-2-1 追加行
            mainPanel.add(sPane);
        } catch (InterruptedException e) {
            // 対応する必要はありません
        } catch (InvocationTargetException e) {
            // 対応する必要はありません
        }
        visibleTable.removeAllData();
    }

    /**
     * <p>[概 要] 更新処理完了後のテーブル行設定処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param value 端末名または監視端末種別名称
     * @param columnIndex カラムインデックス
     * @param num 選択されている行No
     */
    private void setTermTableValueAt(String value, String num, int columnIndex) {
        // テーブルからデータソースを取得
        //CWK2-0276SI4 修正開始
//        BaseTableDataModel tableDataModel = (BaseTableDataModel) termTable.getDataSource();
        // IV-V1-2-1 変更行
        // BaseTableDataModel tableDataModel = (BaseTableDataModel) getVisibleTable().getDataSource();
        BaseTableDataModel tableDataModel = (BaseTableDataModel) getVisibleTable().getBaseTableDataModel();
        //CWK2-0276SI4 修正終了
        // テーブルの詳細テーブル行を取得する。
        // IV-V1-2-1 変更行
        // IBaseTableRow ibTableRow = tableDataModel.getTableRow(Integer.parseInt(num));
        IBaseTableRow ibTableRow = tableDataModel.getTableRow(Integer.parseInt(num) - 1);
        IBaseTableRowGroup ibGroup = ibTableRow.getTableRowGroup();
        // 端末名を詳細テーブル行へセット
        ibGroup.getTableRow(0).setValueAt(value, columnIndex);
        //CWK2-0276SI4 修正開始
//        termTable.removeTableRowGroup(ibGroup);
//        termTable.insertTableRowGroup(ibGroup, Integer.parseInt(num) - 1);

        // IV-V1-2-1 削除行
        // getVisibleTable().removeTableRowGroup(ibGroup);
        getVisibleTable().insertTableRowGroup(ibGroup, Integer.parseInt(num) - 1);
        //CWK2-0276SI4 修正終了
    }

    /**
     * <p>[概 要] ポップアップメニューを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ポップアップメニュー
     */
    private BasePopupMenu getPopupMenu() {
        if (popupMenu == null) {
            BaseMenuItem monitorChangeMenu = new BaseMenuItem("監視端末種別変更");
            monitorChangeMenu.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {
                    changeMonitorActionPerformed(e);
                }
            });
            BaseMenuItem termChangeMenu = new BaseMenuItem("端末名変更");
            termChangeMenu.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {
                    changeTermActionPerformed(e);
                }
            });
            BaseMenuItem deleteMenu = new BaseMenuItem("削除");
            deleteMenu.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {
                    deleteActionPerformed(e);
                }
            });
            popupMenu = new BasePopupMenu();
            popupMenu.add(monitorChangeMenu);
            popupMenu.add(termChangeMenu);
            popupMenu.add(deleteMenu);
        }
        return popupMenu;
    }

    /**
     * <p>[概 要] TermManageダイアログを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param dialogMessageId       ボタン種類
     * @param dialogMessageType     メッセージタイプ
     * @param dialogMessageValue    ダイアログ表示項目
     * @return 特殊ダイアログ
     */
    private TermManageDialog getTermManageDialog(String    dialogMessageId,
                                                  int      dialogMessageType,
                                                  String[]  dialogMessageValue) {
        // 監視端末種別変更確認ダイアログの取得
        TermManageDialog commonDialog = TermManageDialog.createDialog(
                                                                 this,
                                                                 FUNCTION_NAME,
                                                                 null,
                                                                 dialogMessageId,
                                                                 dialogMessageType,
                                                                 dialogMessageValue
                                                                );
        return commonDialog;
    }

    /**
     * <p>[概 要] Baseダイアログを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param dialogMessageId   </p>
     * @param daialogButtonKind ボタン種類
     * @param dialogMessageType メッセージタイプ
     * @param dialogMessage     ダイアログ表示メッセージ
     * @return ダイアログ
     */
    private BaseDialog getDialog(String    dialogMessageId,
                                  int       daialogButtonKind,
                                  int       dialogMessageType,
                                  String[]  dialogMessage) {

        // ダイアログの取得
        BaseDialog commonDialog = BaseDialog.createDialog(
                                                     this,
                                                     FUNCTION_NAME,
                                                     null,
                                                     daialogButtonKind,
                                                     dialogMessageType,
                                                     dialogMessageId,
                                                     dialogMessage
                                                    );
        return commonDialog;
    }

    /**
     * <p>[概 要] 画面間パラメータを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newParam パラメータ
     */
    public void setParameter(TermManageCP newParam) {
        if (parentFrame == null) {
            parentFrame = newParam.getFrame();

            // 配信接続要求機能に画面オブジェクトを登録
            PublishingConnect.getInstance().addDispMonitorSttnMonitorTermChildCL(this);
        }
        //CWK2-0128FC 削除開始
//        param = newParam;
        //CWK2-0128FC 削除終了
    }

    /**
     * <p>[概 要] ダイアログボタン押下結果を返すメソッドです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[履 歴] 2012/03/08 II-V1-5-2 変更</p>
     * <p>[備 考] 特にありません。</p>
     * @param answer ボタン押下結果
     */
    public void receiveDialogAnswer(int answer) {
        if (dialogProcessKind == null) {
            return;
        } else {
            // OKボタン押下時
            if (answer == JOptionPane.OK_OPTION) {

                // II-V1-5-2 追加開始
                if (limitDialogFlg) {
                    // 配信サーバ同時実行数制限によるダイアログの場合
                    // 親フレームを非活性化にし、当該処理を終了します。
                    limitDialogFlg = false;
                    this.setEnabled(false);
                    return;
                }
                // II-V1-5-2 追加終了

                // 監視端末種別更新処理
                if (dialogProcessKind.equals("updKd")) {
                    // 予備端末が選択された場合は予備端末の重複チェック
                    if (specialDialog.getInputAnswer().equals("予備端末")) {
                        // テーブルからデータソースを取得
                        //CWK2-0276SI4 修正開始
//                        BaseTableDataModel tableDataModel = (BaseTableDataModel) termTable.getDataSource();
//                        int numRows = termTable.getNumRows();
                        // IV-V1-2-1 変更開始
                        // BaseTableDataModel tableDataModel = (BaseTableDataModel) getVisibleTable().getDataSource();
                        BaseTableDataModel tableDataModel = (BaseTableDataModel) getVisibleTable().getBaseTableDataModel();
                        // int numRows = getVisibleTable().getNumRows();
                        int numRows = getVisibleTable().getRowCount();
                        // IV-V1-2-1 変更終了
                        //CWK2-0276SI4 修正終了
                        for (int i = 1; i < numRows; i++) {
                            // テーブルの詳細テーブル行を1件取得する。
                            IBaseTableRow ibTableRow = tableDataModel.getTableRow(i);
                            IBaseTableRowGroup ibGroup = ibTableRow.getTableRowGroup();
                            // 予備端末の重複チェック
                            if (ibGroup.getTableRow(0).getValueAt(3) != null) {
                                if (ibGroup.getTableRow(0).getValueAt(3).toString().equals("予備端末")) {
                                    // 予備端末のエラーダイアログを表示
                                    dialog = getDialog("CB03014"
                                                     , DialogConstants.BUTTON_KIND_OK
                                                     , DialogConstants.MESSAGE_KIND_WARNING
                                                     , null);
                                    SwingUtilities.invokeLater(new Runnable() {
                                        public void run() {
                                            dialog.showDialog();
                                        }
                                    });
                                    dialogProcessKind = null;
                                    return;
                                }
                            }
                        }
                    }
                    if (specialDialog.getInputAnswer().equals("監視端末（統制措置者端末）")) {
                        termKindName = "監視端末";
                    } else {
                        termKindName = specialDialog.getInputAnswer();
                    }
                    // 対象端末が区域設定されているかをチェックする。
                    chkSetTermArea();
                // 監視端末名更新処理
                } else if (dialogProcessKind.equals("updNm")) {
                    // 端末名入力チェック
                    if (specialDialog.getInputAnswer().equals("")) {
                        // 端末名の未入力エラーダイアログを表示
                        dialog = getDialog("CB03012"
                                         , DialogConstants.BUTTON_KIND_OK
                                         , DialogConstants.MESSAGE_KIND_WARNING
                                         , null);
                        SwingUtilities.invokeLater(new Runnable() {
                            public void run() {
                                dialog.showDialog();
                            }
                        });
                        dialogProcessKind = null;
                        return;
                    }
                    // テーブルからデータソースを取得(端末名の重複チェック)
                    //CWK2-0276SI4 修正開始
//                    BaseTableDataModel tableDataModel = (BaseTableDataModel) termTable.getDataSource();
//                    int numRows = termTable.getNumRows();
                    // IV-V1-2-1 変更開始
                    // BaseTableDataModel tableDataModel = (BaseTableDataModel) getVisibleTable().getDataSource();
                    BaseTableDataModel tableDataModel = (BaseTableDataModel) getVisibleTable().getBaseTableDataModel();
                    // int numRows = getVisibleTable().getNumRows();
                    int numRows = getVisibleTable().getRowCount();
                    // IV-V1-2-1 変更終了
                    //CWK2-0276SI4 修正終了
                    for (int i = 1; i < numRows; i++) {
                        // テーブルの詳細テーブル行を1件取得する。
                        IBaseTableRow ibTableRow = tableDataModel.getTableRow(i);
                        IBaseTableRowGroup ibGroup = ibTableRow.getTableRowGroup();
                        // 端末名の重複チェック
                        if (ibGroup.getTableRow(0).getValueAt(2) != null) {
                            if (ibGroup.getTableRow(0).getValueAt(2).toString()
                                    .equals(specialDialog.getInputAnswer())) {
                                // 端末名の重複エラーダイアログを表示
                                dialog = getDialog("CB03012"
                                                 , DialogConstants.BUTTON_KIND_OK
                                                 , DialogConstants.MESSAGE_KIND_WARNING
                                                 , null);
                                SwingUtilities.invokeLater(new Runnable() {
                                    public void run() {
                                        dialog.showDialog();
                                    }
                                });
                                dialogProcessKind = null;
                                return;
                            }
                        }
                    }
                    termName = specialDialog.getInputAnswer();
                    // 監視端末名更新処理を実行(ダイアログから監視端末名をセット)
                    updNmMonitorTermName(specialDialog.getInputAnswer());
                }
            // 登録でダイアログ「はい」が押下された場合、登録処理を実行する。
            } else if (answer == DialogConstants.YES_OPTION) {
                if (dialogProcessKind.equals("ent")) {
                    // 監視端末登録処理を実行
                    entMonitorTerm();
                } else if (dialogProcessKind.equals("del")) {
                    // 監視端末削除処理
                    deleteMonitorTerm(EntryMonitorTermBO.SET_CHECK_AERA_ON);
                } else if (dialogProcessKind.equals("delChk")) {
                    // 監視端末削除処理
                    deleteMonitorTerm(EntryMonitorTermBO.SET_CHECK_AERA_OFF);
                } else if (dialogProcessKind.equals("updKdChk")) {
                    // 監視端末種別更新処理を実行(ダイアログから監視端末種別ＣＤをセット)
                    updKdMonitorTermKindCd(specialDialog.getInputAnswer(), EntryMonitorTermBO.SET_CHECK_AERA_OFF);
                }
            }
            dialogProcessKind = null;
        }
    }

    /**
     * <p>[概 要] ポップアップを生成するクラスです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
     *            使用するためには外部での同期が必要になります。</p>
     * <p>[環 境] J2SDK 1.4.2, Raspberry 1.3.7</p>
     * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
     * <p>$Revision: 1.1.1.1 $</p>
     * @author 服部 真一
     */
    protected final class PopupTableRowGroup extends BaseTableRowGroup {

        /**
         * <p>[概 要] コンストラクタです。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @param param テーブル項目数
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
            // 右クリックされた時
            // if (event.getButton() == MouseEvent.BUTTON3) {
            if (event.getModifiers() == MouseEvent.BUTTON3_MASK) {
                // IV-V1-2-1 追加行
                BaseTable table = (BaseTable) event.getComponent();
            // II-V1-4 変更終了
                //CWK2-0276SI4 修正開始
//                popupMenu.show(termTable, event.getX(), event.getY());
                // II-V1-4 変更行
                // popupMenu.show(getVisibleTable(), event.getX(), event.getY());
                popupMenu.show(table, event.getX(), event.getY());
                //CWK2-0276SI4 修正終了
            }
        }
    }

    /**
     * <p>[概 要] テーブルのマウスリスナークラスです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
     *            使用するためには外部での同期が必要になります。</p>
     * <p>[環 境] J2SDK 1.4.2, Raspberry 1.3.7</p>
     * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
     * <p>$Revision: 1.1.1.1 $</p>
     * @author 服部 真一
     */
    protected final class TermTableMouseListener extends MouseAdapter {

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
            //CWK2-0276SI4 修正開始
//            JCCellPosition cp = termTable.XYToCell(event.getX(), event.getY());
            // IV-V1-2-1 削除行
            // JCCellPosition cp = getVisibleTable().XYToCell(event.getX(), event.getY());
            //CWK2-0276SI4 修正終了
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
            //CWK2-0276SI4 修正開始
//            BaseTableDataModel tableDataModel = (BaseTableDataModel) termTable.getDataSource();
            // IV-V1-2-1 変更行
            // BaseTableDataModel tableDataModel = (BaseTableDataModel) getVisibleTable().getDataSource();
            BaseTableDataModel tableDataModel = (BaseTableDataModel) table.getBaseTableDataModel();
            //CWK2-0276SI4 修正終了

            // マウスで選択された行を取得
            IBaseTableRow tableRow = tableDataModel.getTableRow(cpRow);

            // 行が所属する行グループを取得
            IBaseTableRowGroup group = tableRow.getTableRowGroup();

            if (group != null && group instanceof PopupTableRowGroup) {
                if (group.getTableRow(0).getValueAt(1) != null) {
                    // カーソルのあたっているレコードの行Ｎｏを取得する
                    termNo = (String)group.getTableRow(0).getValueAt(0);
                    // カーソルのあたっているレコードのIPアドレスを取得する
                    termIpAddress = (String)group.getTableRow(0).getValueAt(1);
                    // カーソルのあたっているレコードの端末名を取得する
                    termName = (String)group.getTableRow(0).getValueAt(2);
                    // カーソルのあたっているレコードの監視端末種別名を取得する
                    termKindName = (String)group.getTableRow(0).getValueAt(3);
                    // カーソルのあたっているレコードの端末グループを取得する
                    termGroup = (String)group.getTableRow(0).getValueAt(5);
                    // カーソルのあたっているレコードの端末状態を取得する
                    termStat = (String)group.getTableRow(0).getValueAt(6);
                    // カーソルのあたっているレコードの端末管理ＩＤを取得する
                    termId = (String)group.getTableRow(0).getValueAt(7);
                    // カーソルのあたっているレコードのユーザー区分コードを取得する
                    userKbnCd = (Integer)group.getTableRow(0).getValueAt(8);
                    // 選択されているグループを取得する
                    //CWK2-0128FC 削除開始
//                    selectTableRowGroup = group;
                    //CWK2-0128FC 削除終了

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
 * $Log: EntryMonitorTermCL.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */
