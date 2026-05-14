package jp.co.ntt_f.ops.client.monitoring.termmanage.termmanage.entrycustterm;

import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.client.monitoring.base.AbstractMonitoringFrame;
import jp.co.ntt_f.ops.client.monitoring.common.termmanage.cp.TermManageCP;
import jp.co.ntt_f.ops.client.monitoring.common.termmanage.gui.widgets.TermManageDialog;
import jp.co.ntt_f.ops.client.monitoring.common.termmanage.gui.widgets.TermManageTextField;
import jp.co.ntt_f.ops.client.monitoring.common.termmanage.util.TermManageUtil;

import java.awt.event.ActionListener;
import java.awt.event.FocusAdapter;
import java.awt.event.FocusEvent;
import java.awt.event.ActionEvent;
import java.awt.event.KeyAdapter;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
//CWK2-0283SI4 追加開始
import java.lang.reflect.InvocationTargetException;
//CWK2-0283SI4 追加終了
import java.util.List;

import java.awt.event.KeyEvent;
import javax.swing.JLabel;
import javax.swing.SwingUtilities;
// IV-V1-2-1 削除開始
// import com.klg.jclass.table.JCCellBorder;
// import com.klg.jclass.table.JCCellPosition;
// import com.klg.jclass.table.JCTableEnum;
// IV-V1-2-1 削除終了
import jp.co.ntt_f.ops.client.base.gui.adapter.CloseButtonActionAdapter;
//IV-V1-2-1 変更行
// import jp.co.ntt_f.ops.client.base.gui.widgets.BaseCellStyle;
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.BaseCellStyle;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseDialog;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseFocusTraversalPolicy;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseLabel;
//CWK2-0135FC 削除開始
//import jp.co.ntt_f.ops.client.base.gui.widgets.BaseMenu;
//CWK2-0135FC 削除終了
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseMenuItem;
import jp.co.ntt_f.ops.client.base.gui.widgets.BasePopupMenu;
// IV-V1-2-1 変更開始
// import jp.co.ntt_f.ops.client.base.gui.widgets.BaseTableCellInfo;
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.BaseTableCellInfo;
// import jp.co.ntt_f.ops.client.base.gui.widgets.BaseTableDataModel;
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.BaseTableDataModel;
// import jp.co.ntt_f.ops.client.base.gui.widgets.BaseTableRow;
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.BaseTableRow;
// import jp.co.ntt_f.ops.client.base.gui.widgets.BaseTableRowGroup;
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.BaseTableRowGroup;
// IV-V1-2-1 変更終了
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseTextField;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseButton;
// IV-V1-2-1 変更開始
// import jp.co.ntt_f.ops.client.base.gui.widgets.BaseTable;
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.BaseTable;
// import jp.co.ntt_f.ops.client.base.gui.widgets.IBaseTableRow;
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.IBaseTableRow;
// import jp.co.ntt_f.ops.client.base.gui.widgets.IBaseTableRowGroup;
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.IBaseTableRowGroup;
// IV-V1-2-1 変更終了

import jp.co.ntt_f.ops.client.base.gui.widgets.BasePanel;
import jp.co.ntt_f.ops.client.common.constants.BaseColorConstants;
import jp.co.ntt_f.ops.client.common.constants.DialogConstants;
import jp.co.ntt_f.ops.common.constants.GekijinFlgConstants;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.common.constants.UserDivCdConstants;
import jp.co.ntt_f.ops.client.base.util.ClientUtil;
import jp.co.ntt_f.ops.client.base.util.FontFactory;
import jp.co.ntt_f.ops.message.cs.termmanage.termmanage.entrycustterm.EntryCustTermBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.ntt_f.ops.client.monitoring.termmanage.alarmpublishing.publishingconnect.PublishingConnect;
import jp.co.ntt_f.ops.client.monitoring.termmanage.termmanage.dispmonitorsetupsttncustterm.DispMonitorSetupSttnCustTermCL;

/**
 * <p>[概 要] お客様端末登録機能の端末管理画面クラスです。</p>
 * <p>[詳 細] 常駐パスの同期処理を行っています。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] JDK 21.0.8, Raspberry 1.4.1</p>
 * <p>[履 歴] 2006/05/15 CWK2-0135FC 対応。
 *            2006/05/22 CWK2-0283SI4 対応。
 *            2012/03/08 II-V1-5-2 変更</p>
 *            2012/03/29 II-V1-4 変更
 *            2026/03/16 IV-V1-2-1 削除。</p>
 * <p>Copyright(c) 2005,2027 NTT Anode Energy Corporation. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 服部 真一
 * @author 2006/05/15 瀧宮 善正 CWK2-0135FC 再表示ボタン活性化
 * @author 2006/05/22 瀧宮 善正 CWK2-0283SI4 ダブルバッファリング対応
 * @author 林 範そく II-V1-5-2 変更
 * @author 2012/03/29 尹 喜眞 II-V1-4 変更
 * @author 2026/03/16 彭 淮靖 IV-V1-2-1 削除
 */
public final class EntryCustTermCL extends AbstractMonitoringFrame {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: EntryCustTermCL.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * 機能IDに画面IDを設定します。
     */
    public static final String FUNCTION_ID = "B021500";

    /**
     * 画面名称です。
     */
    public static final String FUNCTION_NAME = "お客様端末登録";

    /**
     * 電文IDです。
     */
    public static final String MESSAGE_ID = "AB0015";

    /**
     * テーブルカラムヘッダです。
     */
    private static final String[][] TABLE_COLUMN_HEDAER = {{"No.", "IPアドレス", "端末名", "端末状態", "", ""}};

    /**
     * テーブルカラムヘッダグループの列数です。
     */
    private static final int TABLE_COLUMN_SIZE = TABLE_COLUMN_HEDAER[0].length;

    //CWK2-0135FC 削除開始
//    /**
//     * 詳細行グループの行数です。
//     */
//    private static final int DETAIL_ROW_SIZE = 1;
    //CWK2-0135FC 削除終了

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(EntryCustTermCL.class);

    /**
     * メインパネルです。
     */
    private BasePanel mainPanel = null;

    /**
     * IPアドレスラベルです。
     */
    private BaseLabel ipAddressLabel = null;

    /**
     * 端末ラベルです。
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
    protected TermManageTextField termTextField = null;

    /**
     * 登録ボタンです。
     */
    private BaseButton entryButton = null;

    /**
     * 閉じるボタンです。
     */
    private BaseButton closeButton = null;

    /**
     * 再表示ボタンです。
     */
    private BaseButton reDispButton = null;

    /**
     * お客さま端末情報表示テーブルです。
     */
    private BaseTable custTermTable = null;

    /**
     * バッファテーブルです。
     */
    private BaseTable bufferTable = null;

    /**
     * ポップアップメニューです。
     */
    private BasePopupMenu popupMenu = null;

    //CWK2-0135FC 削除開始
//    /**
//     * ベースメニューです。
//     */
//    private BaseMenu contextMenu = null;
    //CWK2-0135FC 削除終了

    /**
     * フォーカス移動時にキーとなるフラグです。
     */
    private boolean foucusFlag = true;

    //CWK2-0135FC 削除開始
//    /**
//     * 行選択時にキーとなる端末グループID。
//     */
//    private IBaseTableRowGroup selectTableRowGroup = null;
    //CWK2-0135FC 削除終了

    /**
     * 追加（登録）時にキーとなるフラグです。
     */
    private String dialogProcessKind = null;

    /**
     * 端末名変更時にキーとなる端末名です。
     */
    protected String custTermName = null;

    /**
     * 更新時にキーとなる端末管理ＩＤです。
     */
    private String termId = null;

    /**
     * 選択された行のIPアドレスです。
     */
    private String termIpAddress = null;

    /**
     * 更新時にキーとなる行Ｎｏです。
     */
    private String termNo = null;

    //CWK2-0135FC 削除開始
//    /**
//     * 画面間パラメータ取得です。
//     */
//    private TermManageCP param = null;
    //CWK2-0135FC 削除終了

    /**
     * 特殊ダイアログボックスです。
     */
    private TermManageDialog specialDialog = null;

    /**
     * ダイアログボックスです。
     */
    private BaseDialog dialog = null;

    /**
     * リクエスト用ビジネスオブジェクトです。
     */
    private EntryCustTermBO requestEntryCustTermBO = null;

    //CWK2-0135FC 削除開始
//    /**
//     * レスポンス用ビジネスオブジェクトです。
//     */
//    private EntryCustTermBO respomseEntryCustTermBO = null;
//
//    /**
//     * 子画面受け渡し用自画面フレームです。
//     */
//    private AbstractMonitoringFrame frame = null;
    //CWK2-0135FC 削除終了

    /**
     * 自画面の親フレームです。
     */
    private AbstractMonitoringFrame parentFrame = null;

    /**
     * 列データ格納配列です。
     */
    private List col = null;

    //CWK2-0135FC 削除開始
//    /**
//     * 行データ格納配列です。
//     */
//    private List row = null;
    //CWK2-0135FC 削除終了

    /**
     * 削除時にキーとなる端末状態フラグです。
     */
    private int termStatFlg = 0;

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
    public EntryCustTermCL() {
        super(true);
        initialize();
    }

    /**
     * <p>[概 要] 初期化処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void initialize() {
        // IV-V1-2-1 削除開始
        // // 機能ＩＤを設定する
        // this.setFunctionId(FUNCTION_ID);
        // // 画面タイトルを設定
        // this.setTitle(FUNCTION_NAME);
        // this.setBounds(ClientUtil.getKeepRectangle(FUNCTION_ID, 609, 333));
        // this.setContentPane(getMainPanel());
        // // フォーカスを設定する。
        // this.setFocusTraversalPolicy(addFocus());
        // //CWK2-0135FC 削除開始
//        // 子画面受け渡し用フレームをセットする。
//        frame = this;
        // //CWK2-0135FC 削除終了
        // //ポップアップメニューを設定する
        // this.getContextPopupMenu();
        // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] フォーカストラヴァーサルポリシーを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return フォーカストラヴァーサルポリシー
     */
    private BaseFocusTraversalPolicy addFocus() {
        // IV-V1-2-1 削除開始
        // // フォーカストラヴァーサルポリシーを生成
        // BaseFocusTraversalPolicy order = new BaseFocusTraversalPolicy();
        // // 「ＩＰアドレステキストフィールド1,2,3,4」にフォーカスがない場合。
        // if (foucusFlag) {
        //     //「ＩＰアドレステキストフィールド1」をフォーカスオーダー次に設定
        //     order.addOrderComponent(ipAddressTextField1);
        // }
        // // 「端末名テキストフィールド」をフォーカスオーダー次に設定
        // order.addOrderComponent(termTextField);
        // // 「登録ボタン」をフォーカスオーダー次に設定
        // order.addOrderComponent(entryButton);
        // // 「再表示ボタン」をフォーカスオーダー次に設定
        // order.addOrderComponent(reDispButton);
        // // 「閉じるボタン」をフォーカスオーダー次に設定
        // order.addOrderComponent(closeButton);
        // IV-V1-2-1 削除終了
        // IV-V1-2-1 変更行
        // return order;
        return null;
    }

    /**
     * <p>[概 要] メインパネルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return   メインパネル
     */
    private BasePanel getMainPanel() {
        // IV-V1-2-1 削除開始
        // if (mainPanel == null) {
        //      mainPanel = new BasePanel();
        //      mainPanel.setLayout(null);
        //      mainPanel.add(getIpAddressLabel(), null);
        //      mainPanel.add(getTermLabel(), null);
        //      mainPanel.add(getIpAddressTextField1(), null);
        //      mainPanel.add(getIpAddressTextField2(), null);
        //      mainPanel.add(getIpAddressTextField3(), null);
        //      mainPanel.add(getIpAddressTextField4(), null);
        //      mainPanel.add(getdotLabel1(), null);
        //      mainPanel.add(getdotLabel2(), null);
        //      mainPanel.add(getdotLabel3(), null);
        //      mainPanel.add(getTermTextField(), null);
        //      mainPanel.add(getEntryButton(), null);
        //      mainPanel.add(getCloseButton(), null);
        //      mainPanel.add(getReDispButton(), null);
        //      mainPanel.add(getCustTermTable(), null);
        //      mainPanel.add(getBufferTable(), null);
        // }
        // IV-V1-2-1 削除終了
        // IV-V1-2-1 変更行
        // return mainPanel;
        return null;
    }

    /**
     * <p>[概 要] IPアドレスラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return   IPアドレスラベル
     */
    private BaseLabel getIpAddressLabel() {
        // IV-V1-2-1 削除開始
        // if (ipAddressLabel == null) {
        //     ipAddressLabel = new BaseLabel("ＩＰアドレス:");
        //     ipAddressLabel.setLocation(10, 35);
        //     ipAddressLabel.setSize(100, 25);
        //     ipAddressLabel.setFont(FontFactory.getDefaultBoldFont());
        // }
        // IV-V1-2-1 削除終了
        // IV-V1-2-1 変更行
        // return ipAddressLabel;
        return null;
    }

    /**
     * <p>[概 要] 端末ラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return   端末ラベル
     */
    private BaseLabel getTermLabel() {
        // IV-V1-2-1 削除開始
        // if (termLabel == null) {
        //     termLabel = new BaseLabel("端末　　　　:");
        //     termLabel.setLocation(10, 65);
        //     termLabel.setSize(100, 25);
        //     termLabel.setFont(FontFactory.getDefaultBoldFont());
        // }
        // IV-V1-2-1 削除終了
        // IV-V1-2-1 変更行
        // return termLabel;
        return null;
    }

    /**
     * <p>[概 要] ＩＰアドレステキストフィールド1を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return   ＩＰアドレステキストフィールド1
     */
    private BaseTextField getIpAddressTextField1() {
        // IV-V1-2-1 削除開始
        // if (ipAddressTextField1 == null) {
        //     ipAddressTextField1 = new BaseTextField();
        //     ipAddressTextField1.setEditable(true);
        //     ipAddressTextField1.setLimitLen(3, true);
        //     ipAddressTextField1.setLocation(103, 35);
        //     ipAddressTextField1.setSize(30, 25);
        //     // Enterキー押下後ipAddressTextField2へフォーカスを移す。
        //     ipAddressTextField1.addKeyListener(new KeyAdapter() {
        //         public void keyPressed(KeyEvent e) {
        //             int code = e.getKeyCode();
        //             if (code == KeyEvent.VK_ENTER) {
        //                 ipAddressTextField2.requestFocus();
        //             }
        //         }
        //     });
        // }
        // IV-V1-2-1 削除終了
        // IV-V1-2-1 変更行
        // return ipAddressTextField1;
        return null;
    }

    /**
     * <p>[概 要] ＩＰアドレステキストフィールド2を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return   ＩＰアドレステキストフィールド2
     */
    private BaseTextField getIpAddressTextField2() {
        // IV-V1-2-1 削除開始
        // if (ipAddressTextField2 == null) {
        //     ipAddressTextField2 = new BaseTextField();
        //     ipAddressTextField2.setEditable(true);
        //     ipAddressTextField2.setLimitLen(3, true);
        //     ipAddressTextField2.setLocation(143, 35);
        //     ipAddressTextField2.setSize(30, 25);
        //     // フォーカスを設定する。
        //     ipAddressTextField2.addFocusListener(new FocusAdapter() {
        //         public void focusGained(FocusEvent e) {
        //             foucusFlag = false;
        //             setFocusTraversalPolicy(addFocus());
        //         }
        //     });
        //     // Enterキー押下後ipAddressTextField3へフォーカスを移す。
        //     ipAddressTextField2.addKeyListener(new KeyAdapter() {
        //         public void keyPressed(KeyEvent e) {
        //             int code = e.getKeyCode();
        //             if (code == KeyEvent.VK_ENTER) {
        //                 ipAddressTextField3.requestFocus();
        //             }
        //         }
        //     });
        // }
        // IV-V1-2-1 削除終了
        // IV-V1-2-1 変更行
        // return ipAddressTextField2;
        return null;
    }

    /**
     * <p>[概 要] ＩＰアドレステキストフィールド3を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return   ＩＰアドレステキストフィールド3
     */
    private BaseTextField getIpAddressTextField3() {
        // IV-V1-2-1 削除開始
        // if (ipAddressTextField3 == null) {
        //     ipAddressTextField3 = new BaseTextField();
        //     ipAddressTextField3.setEditable(true);
        //     ipAddressTextField3.setLimitLen(3, true);
        //     ipAddressTextField3.setLocation(183, 35);
        //     ipAddressTextField3.setSize(30, 25);
        //     // フォーカスを設定する。
        //     ipAddressTextField3.addFocusListener(new FocusAdapter() {
        //         public void focusGained(FocusEvent e) {
        //             foucusFlag = false;
        //             setFocusTraversalPolicy(addFocus());
        //         }
        //     });
        //     // Enterキー押下後ipAddressTextField4へフォーカスを移す。
        //     ipAddressTextField3.addKeyListener(new KeyAdapter() {
        //         public void keyPressed(KeyEvent e) {
        //             int code = e.getKeyCode();
        //             if (code == KeyEvent.VK_ENTER) {
        //                 ipAddressTextField4.requestFocus();
        //             }
        //         }
        //     });
        // }
        // IV-V1-2-1 削除終了
        // IV-V1-2-1 変更行
        // return ipAddressTextField3;
        return null;
    }

    /**
     * <p>[概 要] ＩＰアドレステキストフィールド4を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return   ＩＰアドレステキストフィールド4
     */
    private BaseTextField getIpAddressTextField4() {
        // IV-V1-2-1 削除開始
        // if (ipAddressTextField4 == null) {
        //     ipAddressTextField4 = new BaseTextField();
        //     ipAddressTextField4.setEditable(true);
        //     ipAddressTextField4.setLimitLen(3, true);
        //     ipAddressTextField4.setLocation(223, 35);
        //     ipAddressTextField4.setSize(30, 25);
        //     // フォーカスを設定する。
        //     ipAddressTextField4.addFocusListener(new FocusAdapter() {
        //         public void focusGained(FocusEvent e) {
        //             foucusFlag = false;
        //             setFocusTraversalPolicy(addFocus());
        //         }
        //     });
        //     // Enterキー押下後ipAddressTextField1へフォーカスを移す。
        //     ipAddressTextField4.addKeyListener(new KeyAdapter() {
        //         public void keyPressed(KeyEvent e) {
        //             int code = e.getKeyCode();
        //             if (code == KeyEvent.VK_ENTER) {
        //                 ipAddressTextField1.requestFocus();
        //             }
        //         }
        //     });
        // }
        // IV-V1-2-1 削除終了
        // IV-V1-2-1 変更行
        // return ipAddressTextField4;
        return null;
    }

    /**
     * <p>[概 要] ドットラベル1を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return   ドットラベル1
     */
    private BaseLabel getdotLabel1() {
        // IV-V1-2-1 削除開始
        // if (dotLabel1 == null) {
        //     dotLabel1 = new BaseLabel(".");
        //     dotLabel1.setLocation(137, 40);
        //     dotLabel1.setSize(5, 25);
        // }
        // IV-V1-2-1 削除終了
        // IV-V1-2-1 変更行
        // return dotLabel1;
        return null;
    }

    /**
     * <p>[概 要] ドットラベル2を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return   ドットラベル2
     */
    private BaseLabel getdotLabel2() {
        // IV-V1-2-1 削除開始
        // if (dotLabel2 == null) {
        //     dotLabel2 = new BaseLabel(".");
        //     dotLabel2.setLocation(177, 40);
        //     dotLabel2.setSize(5, 25);
        // }
        // IV-V1-2-1 削除終了
        // IV-V1-2-1 変更行
        // return dotLabel2;
        return null;
    }

    /**
     * <p>[概 要] ドットラベル3を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return   ドットラベル3
     */
    private BaseLabel getdotLabel3() {
        // IV-V1-2-1 削除開始
        // if (dotLabel3 == null) {
        //     dotLabel3 = new BaseLabel(".");
        //     dotLabel3.setLocation(217, 40);
        //     dotLabel3.setSize(5, 25);
        // }
        // IV-V1-2-1 削除終了
        // IV-V1-2-1 変更行
        // return dotLabel3;
        return null;
    }

    /**
     * <p>[概 要] 端末名テキストフィールドを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return   端末名テキストフィールド
     */
    private BaseTextField getTermTextField() {
        // IV-V1-2-1 削除開始
        // if (termTextField == null) {
        //     termTextField = new TermManageTextField();
        //     termTextField.setEditable(true);
        //     termTextField.setLimitLen(20, false);
        //     termTextField.setLocation(103, 65);
        //     termTextField.setSize(150, 25);
        //     // フォーカスを設定する。
        //     termTextField.addFocusListener(new FocusAdapter() {
        //         public void focusGained(FocusEvent e) {
        //             foucusFlag = true;
        //             setFocusTraversalPolicy(addFocus());
        //         }
        //     });
        // }
        // IV-V1-2-1 削除終了
        // IV-V1-2-1 変更行
        // return termTextField;
        return null;
    }

    /**
     * <p>[概 要] ポップアップメニューを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return   ポップアップメニュー
     */
    private BasePopupMenu getContextPopupMenu() {
        // IV-V1-2-1 削除開始
        // if (popupMenu  == null) {
        //     BaseMenuItem termChangeMenu = new BaseMenuItem("端末名変更");
        //     termChangeMenu.addActionListener(new ActionListener() {
        //         public void actionPerformed(ActionEvent e) {
        //             // 端末名変更処理
        //             changeTermActionPerformed(e);
        //         }
        //     });
        //     BaseMenuItem deleteMenu = new BaseMenuItem("削除");
        //     deleteMenu.addActionListener(new ActionListener() {
        //         public void actionPerformed(ActionEvent e) {
        //             // 端末削除処理
        //             deleteActionPerformed(e);
        //         }
        //     });
        //     popupMenu = new BasePopupMenu();
        //     popupMenu.add(termChangeMenu);
        //     popupMenu.add(deleteMenu);
        //
        // }
        // IV-V1-2-1 削除終了
        // IV-V1-2-1 変更行
        // return popupMenu;
        return null;
    }

    /**
     * <p>[概 要] お客様端末一覧テーブルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return   お客様端末一覧テーブル
     */
    private BaseTable getCustTermTable() {
        // IV-V1-2-1 削除開始
        // if (custTermTable == null) {
        //     custTermTable = createTable();
        //     custTermTable.setVisible(false);
        // }
        // IV-V1-2-1 削除終了
        // IV-V1-2-1 変更行
        // return custTermTable;
        return null;
    }

    /**
     * <p>[概 要] バッファテーブルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return   バッファテーブル
     */
    private BaseTable getBufferTable() {
        // IV-V1-2-1 削除開始
        // if (bufferTable == null) {
        //     bufferTable = createTable();
        // }
        // IV-V1-2-1 削除終了
        // IV-V1-2-1 変更行
        // return bufferTable;
        return null;
    }

    /**
     * <p>[概 要] お客様端末テーブルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return   お客様端末一覧テーブル
     */
    private BaseTable createTable() {
        // IV-V1-2-1 削除開始
        // // テーブルの生成
        // BaseTable table = new BaseTable();
        // // セルの選択状態を暗くする。
        // table.getCellAreaHandler().setTableCellInfo(new BaseTableCellInfo());
        // // サイズ変更不可カラム数
        // table.setFrozenColumns(5);
        // // カラムヘッダ行グループの生成
        // BaseTableRowGroup columnHeader = new BaseTableRowGroup(TABLE_COLUMN_SIZE);
        // for (int grouploop = 0; grouploop < TABLE_COLUMN_HEDAER.length; grouploop++) {
        //     // カラムヘッダ行の生成
        //     BaseTableRow colRow = new BaseTableRow(TABLE_COLUMN_SIZE);
        //     for (int rowLoop = 0; rowLoop < TABLE_COLUMN_SIZE; rowLoop++) {
        //         // カラムヘッダセルの値を設定
        //        colRow.setValueAt(TABLE_COLUMN_HEDAER[grouploop][rowLoop], rowLoop);
        //
        //         // カラムヘッダ行のセルスタイルの設定
        //         BaseCellStyle cellStyle = new BaseCellStyle();
        //         cellStyle.setEditable(false);
        //         cellStyle.setCellBorder(new JCCellBorder(JCTableEnum.BORDER_OUT));
        //         cellStyle.setHorizontalAlignment(JLabel.CENTER);
        //         cellStyle.setVerticalAlignment(JLabel.CENTER);
        //         colRow.setCellStyleAt(cellStyle, rowLoop);
        //     }
        //     // カラムヘッダ行グループに追加する
        //     columnHeader.addTableRow(colRow);
        // }
        // // 列幅
        // int[] columnWidth = {25, 100, 128, 55, 0, 0 };
        // // テーブルヘッダ行の設定
        // table.setColumnHeader(columnHeader, columnWidth);
        // // テーブルの設定
        // table.setEnabled(true);
        // // テーブルの設定
        // table.setLocation(263, 35);
        // table.setSize(333, 231);
        // //垂直スクロールバーを必要なときに設定
        // table.setVertSBDisplay(JCTableEnum.SCROLLBAR_AS_NEEDED);
        //
        // // テーブルのマウスリスナークラス
        // TermTableMouseListener mouseListener = new TermTableMouseListener();
        // table.addMouseListener(mouseListener);
        // table.repaint();
        // IV-V1-2-1 削除終了
        // IV-V1-2-1 変更行
        // return table;
        return null;
    }

    /**
     * <p>[概 要] 行グループを作成します。</p>closeActionPerformed
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param    rowValueBO 行データ
     * @param    detailloop 行数
     * @return   行グループオブジェクト
     */
    private BaseTableRowGroup makeGroup(EntryCustTermBO rowValueBO, int detailloop) {
        // IV-V1-2-1 削除開始
        // // ポップアップを生成するクラス
        // PopupTableRowGroup detailRowGroup = new PopupTableRowGroup(TABLE_COLUMN_SIZE);
        // BaseTableRow detailRow = new BaseTableRow(TABLE_COLUMN_SIZE);
        // // 列ループ(この画面では行)
        // for (int rowloop = 0; rowloop < TABLE_COLUMN_SIZE; rowloop++) {
        //     // セルに値を設定する
        //     switch (rowloop) {
        //         case 0:
        //             // Noを設定
        //             detailRow.setValueAt(Integer.toString(detailloop + 1), rowloop);
        //             break;
        //         case 1:
        //             // ＩＰアドレスを設定
        //             detailRow.setValueAt(rowValueBO.getIpAddress(), rowloop);
        //             break;
        //         case 2:
        //             // 端末名を設定
        //             detailRow.setValueAt(rowValueBO.getTermName(), rowloop);
        //             break;
        //         case 3:
        //             // 端末状態を設定
        //             detailRow.setValueAt(rowValueBO.getTermStateName(), rowloop);
        //             break;
        //         case 4:
        //             // 隠し項目(端末管理ＩＤ)をセットする。
        //             detailRow.setValueAt(rowValueBO.getTermManageId(), rowloop);
        //             break;
        //         default:
        //     }
        //     // セルスタイルの設定
        //     BaseCellStyle cellStyle = new BaseCellStyle();
        //     // セル編集可否設定
        //     cellStyle.setEditable(false);
        //     // セルボーダー設定
        //     cellStyle.setCellBorderSides(JCTableEnum.BORDERSIDE_ALL);
        //     if (rowloop == 0) {
        //         // 水平位置設定(右詰)
        //         cellStyle.setHorizontalAlignment(JLabel.RIGHT);
        //     } else {
        //         // 水平位置設定(左詰)
        //         cellStyle.setHorizontalAlignment(JLabel.LEFT);
        //     }
        //     // 垂直位置設定(中央)
        //     cellStyle.setVerticalAlignment(JLabel.CENTER);
        //     // セル文字色設定
        //     cellStyle.setForeground(BaseColorConstants.FORE_WIDGETS);
        //     // 行にスタイルを設定
        //     detailRow.setCellStyleAt(cellStyle, rowloop);
        // }
        // // 行グループに行を設定
        // detailRowGroup.addTableRow(detailRow);
        // IV-V1-2-1 削除終了
        // IV-V1-2-1 変更行
        // return detailRowGroup;
        return null;
    }

    /**
     * <p>[概 要] 初期情報取得、登録、削除完了後の詳細行設定処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0283SI4対応により削除。</p>
     * @param resMessage 結果電文
     * @param flg 初期情報取得、登録、削除処理判別フラグです。
     */
//    private void setMakeGroup(EntryCustTermBO resMessage, int flg) {
//        // 登録、削除はテーブルを破棄
//        if (flg == 1) {
//            // テーブルを破棄
//            custTermTable.removeAllData();
//        }
//        // 初期表示情報の取得
//        // テーブル展開用配列に詳細データを格納
//        col = resMessage.getDetail();
//
//        SwingUtilities.invokeLater(new Runnable() {
//            public void run() {
//                //詳細行を設定する
//                getBufferTable().setVisible(true);
//                getCustTermTable().setVisible(false);
//            }
//        });
//
//        BaseTableRowGroup[] tableRow = new BaseTableRowGroup[col.size()];
//
//        if (col != null) {
//            for (int i = 0; i < col.size(); i++) {
//                tableRow[i] = makeGroup((EntryCustTermBO)(col.get(i)), i);
//            }
//        }
//        // テーブルに追加
//        getCustTermTable().addTableRowGroups(tableRow);
//
//        SwingUtilities.invokeLater(new Runnable() {
//            public void run() {
//                //詳細行を設定する
//                getCustTermTable().setVisible(true);
//                getBufferTable().setVisible(false);
//            }
//        });
//    }

    /**
     * <p>[概 要] 初期情報取得、登録、削除完了後の詳細行設定処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0283SI4対応により追加。</p>
     * @param resMessage 結果電文
     */
    private void setMakeGroup(EntryCustTermBO resMessage) {
        // IV-V1-2-1 削除開始
        // // 初期表示情報の取得
        // // テーブル展開用配列に詳細データを格納
        // col = resMessage.getDetail();
        //
        // //表示されているテーブル
        // final BaseTable visibleTable;
        // //表示されていないテーブル
        // final BaseTable notVisibleTable;
        //
        // //お客様端末登録テーブルが表示されている場合
        // if (getCustTermTable().isVisible()) {
        //     visibleTable = getCustTermTable();
        //     notVisibleTable = getBufferTable();
        // } else {
        //     visibleTable = getBufferTable();
        //     notVisibleTable = getCustTermTable();
        // }
        //
        // BaseTableRowGroup[] tableRow = new BaseTableRowGroup[col.size()];
        //
        // if (col != null) {
        //     for (int i = 0; i < col.size(); i++) {
        //         tableRow[i] = makeGroup((EntryCustTermBO)(col.get(i)), i);
        //     }
        // }
        // //表示されていないテーブルに行グループを全て追加
        // notVisibleTable.addTableRowGroups(tableRow);
        //
        // try {
        //     SwingUtilities.invokeAndWait(new Runnable() {
        //         public void run() {
        //             visibleTable.setVisible(false);
        //             notVisibleTable.setVisible(true);
        //         }
        //     });
        // } catch (InterruptedException e) {
        //     // 対応する必要はありません
        // } catch (InvocationTargetException e) {
        //     // 対応する必要はありません
        // }
        // visibleTable.removeAllData();
        // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] 登録ボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return   登録ボタン
     */
    private BaseButton getEntryButton() {
        // IV-V1-2-1 削除開始
        // if (entryButton == null) {
        //    entryButton = new BaseButton("登録");
        //     entryButton.setLocation(10, 271);
        //    // フォーカスを設定する。
        //     entryButton.addFocusListener(new FocusAdapter() {
        //         public void focusGained(FocusEvent e) {
        //             foucusFlag = true;
        //             setFocusTraversalPolicy(addFocus());
        //         }
        //     });
        //     entryButton.addActionListener(new ActionListener() {
        //         public void actionPerformed(ActionEvent e) {
        //             addActionPerformed(e);
        //         }
        //     });
        //
        // }
        // IV-V1-2-1 削除終了
        // IV-V1-2-1 変更行
        // return entryButton;
        return null;
    }

    /**
     * <p>[概 要] 閉じるボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return   閉じるボタン
     */
    private BaseButton getCloseButton() {
        // IV-V1-2-1 削除開始
        // if (closeButton == null) {
        //     closeButton = new BaseButton("閉じる");
        //     closeButton.setLocation(483, 271);
        //     // フォーカスを設定する。
        //     closeButton.addFocusListener(new FocusAdapter() {
        //         public void focusGained(FocusEvent e) {
        //             foucusFlag = true;
        //             setFocusTraversalPolicy(addFocus());
        //         }
        //     });
        //     closeButton.addActionListener(new CloseButtonActionAdapter(this));
        // }
        // IV-V1-2-1 削除終了
        // IV-V1-2-1 変更行
        // return closeButton;
        return null;
    }

    /**
     * <p>[概 要] 再表示ボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return   再表示ボタン
     */
    private BaseButton getReDispButton() {
        // IV-V1-2-1 削除開始
        // if (reDispButton == null) {
        //     reDispButton = new BaseButton("再表示");
        //     reDispButton.setLocation(483, 5);
        //     reDispButton.addActionListener(new ActionListener() {
        //         public void actionPerformed(ActionEvent e) {
        //         //再表示ボタン押下時の処理
        //             reDispActionPerformed(e);
        //         }
        //     });
        //
        // }
        // IV-V1-2-1 削除終了
        // IV-V1-2-1 変更行
        // return reDispButton;
        return null;
    }

    /**
     * <p>[概 要] 再表示ボタン押下処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param    e アクションイベント
     */
    private void reDispActionPerformed(ActionEvent e) {
        // IV-V1-2-1 削除開始
        // //CWK2-0283SI4 削除開始
//        // テーブル情報を削除
//        custTermTable.removeAllData();
        // //CWK2-0283SI4 削除終了
        // // 初期情報取得
        // getInitInfomation();
        // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] 登録ボタン押下処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param    e アクションイベント
     */
    private void addActionPerformed(ActionEvent e) {
        // IV-V1-2-1 削除開始
        // // 更新可否チェック
        // if (!updCheck()) {
        //     return;
        // }
        //
        // boolean ret = true;
        // // ＩＰアドレス入力チェック
        // if (ipAddressTextField1.getText() == null || ipAddressTextField1.getText().equals("")) {
        //     ret = false;
        // } else if (ipAddressTextField2.getText() == null || ipAddressTextField2.getText().equals("")) {
        //     ret = false;
        // } else if (ipAddressTextField3.getText() == null || ipAddressTextField3.getText().equals("")) {
        //     ret = false;
        // } else if (ipAddressTextField4.getText() == null || ipAddressTextField4.getText().equals("")) {
        //     ret = false;
        // }
        // if (!ret) {
        //     String[] strMessage = {""};
        //     // ＩＰアドレス未入力エラーダイアログを表示
        //     dialog = getDialog("CB11008"
        //                      , DialogConstants.BUTTON_KIND_OK
        //                      , DialogConstants.MESSAGE_KIND_WARNING
        //                      , strMessage);
        //     dialog.showDialog();
        //     return;
        // }
        //
        // // ＩＰアドレスのゼロ埋めのチェックと除去
        // ipAddressTextField1.setText("" + Integer.parseInt(ipAddressTextField1.getText()));
        // ipAddressTextField2.setText("" + Integer.parseInt(ipAddressTextField2.getText()));
        // ipAddressTextField3.setText("" + Integer.parseInt(ipAddressTextField3.getText()));
        // ipAddressTextField4.setText("" + Integer.parseInt(ipAddressTextField4.getText()));
        //
        // // ＩＰアドレス妥当性チェック
        // if (Integer.parseInt(ipAddressTextField1.getText()) > 223
        //         || Integer.parseInt(ipAddressTextField1.getText()) < 1) {
        //     ret = false;
        // } else if (Integer.parseInt(ipAddressTextField2.getText()) > 255
        //         || Integer.parseInt(ipAddressTextField2.getText()) < 0) {
        //     ret = false;
        // } else if (Integer.parseInt(ipAddressTextField3.getText()) > 255
        //         || Integer.parseInt(ipAddressTextField3.getText()) < 0) {
        //     ret = false;
        // } else if (Integer.parseInt(ipAddressTextField4.getText()) > 255
        //         || Integer.parseInt(ipAddressTextField4.getText()) < 0) {
        //     ret = false;
        // }
        // if (!ret) {
        //     String[] strMessage = {""};
        //     // ＩＰアドレス妥当性エラーダイアログを表示
        //     dialog = getDialog("CB11009"
        //                      , DialogConstants.BUTTON_KIND_OK
        //                      , DialogConstants.MESSAGE_KIND_WARNING
        //                      , strMessage);
        //     dialog.showDialog();
        //     return;
        // }
        // // 端末名未入力チェック
        // if (termTextField.getText() == null || termTextField.getText().equals("")) {
        //     String[] strMessage = {""};
        //     // 端末名入力エラーダイアログを表示
        //     dialog = getDialog("CB11008"
        //                      , DialogConstants.BUTTON_KIND_OK
        //                      , DialogConstants.MESSAGE_KIND_WARNING
        //                      , strMessage);
        //     dialog.showDialog();
        //     return;
        // }
        // // テーブルからデータソースを取得
        // //CWK2-0283SI4 修正開始
//        BaseTableDataModel tableDataModel = (BaseTableDataModel) custTermTable.getDataSource();
//        int numRows = custTermTable.getNumRows();
        // BaseTableDataModel tableDataModel = (BaseTableDataModel) getVisibleTable().getDataSource();
        // int numRows = getVisibleTable().getNumRows();
        // //CWK2-0283SI4 修正終了
        // for (int i = 1; i < numRows; i++) {
        //     // テーブルの詳細テーブル行を1件取得する。
        //     IBaseTableRow ibTableRow = tableDataModel.getTableRow(i);
        //     IBaseTableRowGroup ibGroup = ibTableRow.getTableRowGroup();
        //     // ＩＰアドレスの重複チェック
        //     if (ibGroup.getTableRow(0).getValueAt(1) != null) {
        //         // ＩＰアドレスの取得
        //         String ipAddress = ipAddressTextField1.getText() + "."
        //                          + ipAddressTextField2.getText() + "."
        //                          + ipAddressTextField3.getText() + "."
        //                          + ipAddressTextField4.getText();
        //         if (ibGroup.getTableRow(0).getValueAt(1).toString().equals(ipAddress)) {
        //             // ＩＰアドレスのエラーダイアログを表示
        //             dialog = getDialog("CB11008"
        //                              , DialogConstants.BUTTON_KIND_OK
        //                              , DialogConstants.MESSAGE_KIND_WARNING
        //                              , null);
        //             dialog.showDialog();
        //             return;
        //         }
        //     }
        //     // 端末名の重複チェック
        //     if (ibGroup.getTableRow(0).getValueAt(2) != null) {
        //         if (ibGroup.getTableRow(0).getValueAt(2).toString().equals(termTextField.getText())) {
        //             // 端末名の重複エラーダイアログを表示
        //             dialog = getDialog("CB11008"
        //                              , DialogConstants.BUTTON_KIND_OK
        //                              , DialogConstants.MESSAGE_KIND_WARNING
        //                              , null);
        //             dialog.showDialog();
        //             return;
        //         }
        //     }
        // }
        // // 追加確認ダイアログ情報をセット
        // dialogProcessKind = "ent";
        // // 追加確認ダイアログを表示
        // String[] message = {""};
        // dialog = BaseDialog.createDialog(
        //                                        this,
        //                                        FUNCTION_NAME,
        //                                        null,
        //                                        DialogConstants.BUTTON_KIND_YESNO,
        //                                        DialogConstants.MESSAGE_KIND_QUESTION,
        //                                        "CB11001",
        //                                        message
        //                                        );
        // dialog.showDialog();
        // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] 端末名変更処理を行う。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param    e アクションイベント
     */
    private void changeTermActionPerformed(ActionEvent e) {
        // IV-V1-2-1 削除開始
        // // 更新可否チェック
        // if (!updCheck()) {
        //     return;
        // }
        //
        // // 端末名変更確認ダイアログ情報をセット
        // dialogProcessKind = "updNm";
        // // テキストフィールド表示項目
        // String[] value = {"20", custTermName};
        // // 端末名変更確認ダイアログ表示
        // specialDialog = getTermManageDialog("CB11004",
        //                                      TermManageDialog.MESSAGE_TYPE_TEXT,
        //                                      value);
        // specialDialog.showDialog();
        // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] 端末情報削除処理を行う。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     *      * @param    e アクションイベント
     */
    private void deleteActionPerformed(ActionEvent e) {
        // IV-V1-2-1 削除開始
        // // 更新可否チェック
        // if (!updCheck()) {
        //     return;
        // }
        //
        // dialogProcessKind = "del";
        // dialog = getDialog("CB11002",
        //                     DialogConstants.BUTTON_KIND_YESNO,
        //                     DialogConstants.MESSAGE_KIND_QUESTION,
        //                     null);
        // dialog.showDialog();
        // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] 現在お客様端末登録機能の画面に表示されているテーブルを返します。</p>
     * <p>[詳 細] ダブルバッファリングされたテーブルのうち、このメソッドが呼び出された
     *            時点でお客様端末登録機能の画面に表示されているテーブルを返します。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0283SI4 対応により追加。</p>
     * @return お客様端末登録機能の画面に表示されているテーブル
     */
    private BaseTable getVisibleTable() {
        // IV-V1-2-1 削除開始
        // // お客様端末登録テーブルが表示されている場合
        // if (getCustTermTable().isVisible()) {
        //     // テーブルを返す。
        //     return getCustTermTable();
        // } else {
        //     // バッファテーブルを返す。
        //     return getBufferTable();
        // }
        // IV-V1-2-1 削除終了
        // IV-V1-2-1 追加行
        return null;
    }

    /**
     * <p>[概 要] 終了時に呼ばれるメソッドです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public void closeActionPerformed() {
        // IV-V1-2-1 削除開始
        // // 親画面を活性化する。
        // parentFrame.setEnabled(true);
        // // 親画面の初期処理
        // ((DispMonitorSetupSttnCustTermCL)parentFrame).getInitInfomation();
        //
        // // 配信接続要求機能に画面オブジェクトを削除
        // PublishingConnect.getInstance().removeDispMonitorSetupSttnCustTermChildCL();
        // dispose();
        // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] 初期情報取得処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public void getInitInfomation() {
        // IV-V1-2-1 削除開始
        // // 初期表示情報の取得
        // // メッセージを生成
        // requestEntryCustTermBO = new EntryCustTermBO();
        // // 処理IDを設定する。
        // requestEntryCustTermBO.setProcessId("init");
        // // 初期情報取得のイベント処理を非同期で行うスレッド
        // EntryCustTermEventThread thread = new EntryCustTermEventThread(this, requestEntryCustTermBO);
        // thread.start();
        // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] 結果電文の反映処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[履 歴] 2012/03/08 II-V1-5-2 変更</p>
     * <p>[備 考] 特にありません。</p>
     * @param resMessage 結果電文
     */
    protected void executeInfoDisp(EntryCustTermBO resMessage) {
        // IV-V1-2-1 削除開始
        // // ダイアログメッセージ設定
        // dialog = null;
        // // 初期情報反映
        // if (resMessage.getProcessId().equals("init")) {
        //
        //     // II-V1-5-2 追加行
        //     // 画面コンポネントを活性化状態にします。
        //     setComponentEnabled(true);
        
        //     // 詳細行を設定します。
        //     //CWK2-0283SI4 修正開始
//            setMakeGroup(resMessage, 0);
        //     setMakeGroup(resMessage);
        //     //CWK2-0283SI4 修正終了
        // } else {
        //     // お客様端末登録情報反映
        //     if (resMessage.getProcessId().equals("ent")) {
        //         // 詳細行を設定します。
        //         //CWK2-0283SI4 修正開始
//                setMakeGroup(resMessage, 1);
        //         setMakeGroup(resMessage);
        //         //CWK2-0283SI4 修正終了
        //     // お客様端末名更新情報反映
        //     } else if (resMessage.getProcessId().equals("updNm")) {
        //         // テーブルからデータソースを取得
        //         //CWK2-2083SI4 修正開始
//                BaseTableDataModel tableDataModel = (BaseTableDataModel) custTermTable.getDataSource();
        //         BaseTableDataModel tableDataModel = (BaseTableDataModel) getVisibleTable().getDataSource();
        //         //CWK2-0283SI4 修正終了
        //         // テーブルの詳細テーブル行を取得する。
        //         IBaseTableRow ibTableRow = tableDataModel.getTableRow(Integer.parseInt(termNo));
        //         IBaseTableRowGroup ibGroup = ibTableRow.getTableRowGroup();
        //         // 端末名を詳細テーブル行へセット
        //         ibGroup.getTableRow(0).setValueAt(custTermName, 2);
        //         //CWK2-0283SI4 修正開始
//                custTermTable.removeTableRowGroup(ibGroup);
//                custTermTable.insertTableRowGroup(ibGroup, Integer.parseInt(termNo) - 1);
        //         getVisibleTable().removeTableRowGroup(ibGroup);
        //         getVisibleTable().insertTableRowGroup(ibGroup, Integer.parseInt(termNo) - 1);
        //         //CWK2-0283SI4 修正終了
        //         // ダイアログメッセージ設定
        //     // お客様端末削除情報反映
        //     } else if (resMessage.getProcessId().equals("del")) {
        //         if (resMessage.getDialogMessageId().equals("CB11003")) {
        //             // 端末状態確認フラグの設定
        //             termStatFlg = 1;
        //             dialogProcessKind = "del";
        //         } else {
        //             // 詳細行を設定します。
        //             //CWK2-0283SI4 修正開始
//                    setMakeGroup(resMessage, 1);
        //             setMakeGroup(resMessage);
        //             //CWK2-0283SI4 修正終了
        //         }
        //     }
        // }
        // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] 画面を非活性制御します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    protected void setErrorEnabled() {
        // IV-V1-2-1 削除開始
        // // 登録ボタンを非活性
        // entryButton.setEnabled(false);
        // // CWK2-0135FC 修正開始
//        // 再表示ボタンを非活性
//        reDispButton.setEnabled(false);
        // // 再表示ボタンを活性
        // reDispButton.setEnabled(true);
        // // CWK2-0135FC 修正終了
        // // ＩＰアドレステキストフィールド1を非活性
        // ipAddressTextField1.setEnabled(false);
        // // ＩＰアドレステキストフィールド2を非活性
        // ipAddressTextField2.setEnabled(false);
        // // ＩＰアドレステキストフィールド3を非活性
        // ipAddressTextField3.setEnabled(false);
        // // ＩＰアドレステキストフィールド4を非活性
        // ipAddressTextField4.setEnabled(false);
        // // 端末名テキストフィールドを非活性
        // termTextField.setEditable(false);
        // // 閉じるボタンにフォーカスを移す。
        // closeButton.requestFocus();
        // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] 画面の活性/非活性制御します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[履 歴] 2012/03/08 II-V1-5-2 追加</p>
     * <p>[備 考] 特にありません。</p>
     * @param flag true 活性 false 非活性
     */
    protected void setComponentEnabled(boolean flag) {
        // IV-V1-2-1 削除開始
        // entryButton.setEnabled(flag);
        // ipAddressTextField1.setEnabled(flag);
        // ipAddressTextField2.setEnabled(flag);
        // ipAddressTextField3.setEnabled(flag);
        // ipAddressTextField4.setEnabled(flag);
        // termTextField.setEditable(flag);
        // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] 端末名変更ダイアログを表示します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[履 歴] 2012/03/08 II-V1-5-2 追加</p>
     * <p>[備 考] 特にありません。</p>
     */
    protected void showTermNameDialog() {
        // IV-V1-2-1 削除開始
        // // 配信サーバ同時実行数制限によるダイアログが表示されていることを示します。
        // limitDialogFlg = true;
        //
        // // 端末名変更ダイアログを表示します。
        // changeTermActionPerformed(new ActionEvent(new Object(), 0, null));
        // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] 画面情報をクリアします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    protected void frameClear() {
        // IV-V1-2-1 削除開始
        // // ＩＰアドレステキストフィールド1情報を削除
        // ipAddressTextField1.removeAll();
        // // ＩＰアドレステキストフィールド2情報を削除
        // ipAddressTextField2.removeAll();
        // // ＩＰアドレステキストフィールド3情報を削除
        // ipAddressTextField3.removeAll();
        // // ＩＰアドレステキストフィールド4情報を削除
        // ipAddressTextField4.removeAll();
        // // 端末名テキストフィールド情報を削除
        // termTextField.removeAll();
        // //CWK2-0283SI4 修正開始
        // // テーブル情報を削除
//      // custTermTable.removeAllData();
        // getVisibleTable().removeAllData();
        // //CWK2-0283SI4 修正終了
        // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] ダイアログを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param dialogMessageId       ボタン種類
     * @param dialogMessageType     メッセージタイプ
     * @param dialogMessageValue    ダイアログ表示項目
     * @return ダイアログ
     */
    private TermManageDialog getTermManageDialog(String    dialogMessageId,
                                                  int      dialogMessageType,
                                                  String[]  dialogMessageValue) {
        // IV-V1-2-1 削除開始
        // // 監視端末種別変更確認ダイアログの取得
        // TermManageDialog commonDialog = TermManageDialog.createDialog(
        //                                                          this,
        //                                                          FUNCTION_NAME,
        //                                                          null,
        //                                                          dialogMessageId,
        //                                                          dialogMessageType,
        //                                                          dialogMessageValue
        //                                                         );
        // IV-V1-2-1 削除終了
        // IV-V1-2-1 変更行
        // return commonDialog;
        return null;
    }

    /**
     * <p>[概 要] ダイアログを返します。</p>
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
        // IV-V1-2-1 削除開始
        // // ダイアログの取得
        // BaseDialog commonDialog = BaseDialog.createDialog(
        //                                             this,
        //                                             FUNCTION_NAME,
        //                                             null,
        //                                             daialogButtonKind,
        //                                             dialogMessageType,
        //                                             dialogMessageId,
        //                                             dialogMessage
        //                                            );
        // IV-V1-2-1 削除終了
        // IV-V1-2-1 変更行
        //return commonDialog;
        return null;
    }

    /**
     * <p>[概 要] お客様端末登録処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void entCustTerm() {
        // IV-V1-2-1 削除開始
        // // ＩＰアドレスの取得
        // String ipAddress = ipAddressTextField1.getText() + "."
        //                  + ipAddressTextField2.getText() + "."
        //                  + ipAddressTextField3.getText() + "."
        //                  + ipAddressTextField4.getText();
        // // 処理IDをセット
        // requestEntryCustTermBO.setProcessId("ent");
        // // 端末管理ＩＤをセット
        // requestEntryCustTermBO.setTermManageId(ipAddress);
        // // 端末名称をセット
        // requestEntryCustTermBO.setTermName(termTextField.getText());
        // // ＩＰアドレスをセット
        // requestEntryCustTermBO.setIpAddress(ipAddress);
        // // 登録ボタンのイベント処理を非同期で行うスレッド
        // EntryCustTermEventThread thread = new EntryCustTermEventThread(this, requestEntryCustTermBO);
        // thread.start();
        // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] お客様端末名更新処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param    inputAnswer お客様端末名
     */
    private void updNmCustTermName(String inputAnswer) {
        // IV-V1-2-1 削除開始
        // // 処理IDをセット
        // requestEntryCustTermBO.setProcessId("updNm");
        // // 端末管理ＩＤをセット
        // requestEntryCustTermBO.setTermManageId(termId);
        // // ＩＰアドレスをセット
        // requestEntryCustTermBO.setIpAddress(termIpAddress);
        // // 端末名称をセット
        // requestEntryCustTermBO.setTermName(inputAnswer);
        // // 登録ボタンのイベント処理を非同期で行うスレッド
        // EntryCustTermEventThread thread = new EntryCustTermEventThread(this, requestEntryCustTermBO);
        // thread.start();
        // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] お客様端末削除処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void deleteCustTerm() {
        // IV-V1-2-1 削除開始
        // // 処理IDをセット
        // requestEntryCustTermBO.setProcessId("del");
        // // 端末管理ＩＤをセット
        // requestEntryCustTermBO.setTermManageId(termId);
        // // ＩＰアドレスをセット
        // requestEntryCustTermBO.setIpAddress(termIpAddress);
        // // 端末管理名称をセット
        // requestEntryCustTermBO.setTermName(custTermName);
        // // 端末状態確認フラグの設定
        // if (termStatFlg == 1) {
        //     requestEntryCustTermBO.setTermStatFlg(1);
        //     termStatFlg = 0;
        // } else {
        //     requestEntryCustTermBO.setTermStatFlg(0);
        // }
        // // 登録ボタンのイベント処理を非同期で行うスレッド
        // EntryCustTermEventThread thread = new EntryCustTermEventThread(this, requestEntryCustTermBO);
        // thread.start();
        // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] 更新可否チェックフラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return   更新可否チェックフラグ
     */
    private boolean updCheck() {
        // IV-V1-2-1 削除開始
        // // メッセージを生成
        // requestEntryCustTermBO = new EntryCustTermBO();
        //
        // int operation = TermManageUtil.getUpdOperation(UserDivCdConstants.CUSTOMER_USER);
        // if (operation == NullValueConstants.INT_NULL) {
        //     // ダイアログ表示
        //     dialog = getDialog("CB11011",
        //             DialogConstants.BUTTON_KIND_OK,
        //             DialogConstants.MESSAGE_KIND_WARNING,
        //             null);
        //     dialog.showDialog();
        //     return false;
        // }
        // // 運用状態を設定
        // requestEntryCustTermBO.setOperationFlg(operation == GekijinFlgConstants.SEVERE_OPERATION
        //                                        ? true : false);
        // IV-V1-2-1 削除終了
        // IV-V1-2-1 変更行
        // return true;
        return false;
    }

    /**
     * <p>[概 要] 画面間パラメータを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newParam パラメータ
     */
    public void setParameter(TermManageCP newParam) {
        // IV-V1-2-1 削除開始
        // if (parentFrame == null) {
        //     parentFrame = newParam.getFrame();
        //
        //     // 配信接続要求機能に画面オブジェクトを登録
        //     PublishingConnect.getInstance().addDispMonitorSetupSttnCustTermChildCL(this);
        // }
        //  //CWK2-0135FC 削除開始
//      //  param = newParam;
        // //CWK2-0135FC 削除終了
        // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] ダイアログのボタン押下結果を返すメソッドです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[履 歴] 2012/03/08 II-V1-5-2 変更</p>
     * <p>[備 考] 特にありません。</p>
     * @param    answer 押下ボタン情報
     */
    public void receiveDialogAnswer(int answer) {
        // IV-V1-2-1 削除開始
        // if (dialogProcessKind == null) {
        //     return;
        // } else {
        //     //「はい」ボタン押下時
        //     if (answer == DialogConstants.YES_OPTION) {
        //         if (dialogProcessKind.equals("ent")) {
        //             // お客様登録処理を実行
        //             entCustTerm();
        //         } else if (dialogProcessKind.equals("del")) {
        //             // お客様端末削除処理
        //             deleteCustTerm();
        //         }
        //     } else if (answer == DialogConstants.OK_OPTION) {
        //
        //         // II-V1-5-2 追加開始
        //         if (limitDialogFlg) {
        //             // 配信サーバ同時実行数制限によるダイアログの場合
        //             // 親フレームを非活性化にし、当該処理を終了します。
        //             limitDialogFlg = false;
        //             this.setEnabled(false);
        //             return;
        //       }
        //         // II-V1-5-2 追加終了
        //
        //         if (dialogProcessKind.equals("updNm")) {
        //             // 端末名入力チェック
        //             if (specialDialog.getInputAnswer().equals("")) {
        //                 // 端末名の未入力エラーダイアログを表示
        //                 dialog = getDialog("CB11008"
        //                                  , DialogConstants.BUTTON_KIND_OK
        //                                  , DialogConstants.MESSAGE_KIND_WARNING
        //                                  , null);
        //                 SwingUtilities.invokeLater(new Runnable() {
        //                     public void run() {
        //                         dialog.showDialog();
        //                     }
        //                 });
        //                 dialogProcessKind = null;
        //                 return;
        //             }
        //             // テーブルからデータソースを取得(端末名の重複チェック)
        //             //CWK2-0283SI4 修正開始
//      //               BaseTableDataModel tableDataModel = (BaseTableDataModel) custTermTable.getDataSource();
//      //               int numRows = custTermTable.getNumRows();
        //             BaseTableDataModel tableDataModel = (BaseTableDataModel) getVisibleTable().getDataSource();
        //             int numRows = getVisibleTable().getNumRows();
        //             //CWK2-0283SI4 修正終了
        //             for (int i = 1; i < numRows; i++) {
        //                 // テーブルの詳細テーブル行を1件取得する。
        //                 IBaseTableRow ibTableRow = tableDataModel.getTableRow(i);
        //                 IBaseTableRowGroup ibGroup = ibTableRow.getTableRowGroup();
        //                 // 端末名の重複チェック
        //                 if (ibGroup.getTableRow(0).getValueAt(2) != null) {
        //                     if (ibGroup.getTableRow(0).getValueAt(2).toString()
        //                             .equals(specialDialog.getInputAnswer())) {
        //                         // 端末名の重複エラーダイアログを表示
        //                         dialog = getDialog("CB11008"
        //                                          , DialogConstants.BUTTON_KIND_OK
        //                                          , DialogConstants.MESSAGE_KIND_WARNING
        //                                          , null);
        //                         SwingUtilities.invokeLater(new Runnable() {
        //                             public void run() {
        //                                 dialog.showDialog();
        //                             }
        //                         });
        //                         dialogProcessKind = null;
        //                         return;
        //                     }
        //                 }
        //             }
        //             custTermName = specialDialog.getInputAnswer();
        //             // 監視端末名更新処理を実行(ダイアログから監視端末名をセット)
        //             updNmCustTermName(specialDialog.getInputAnswer());
        //         }
        //     } else if (answer == DialogConstants.NO_OPTION) {
        //         // 端末状態確認フラグの設定
        //         termStatFlg = 0;
        //     }
        // }
        // dialogProcessKind = null;
        // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] ポップアップを生成するクラスです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
     *            使用するためには外部での同期が必要になります。</p>
     * <p>[環 境] JDK 21.0.8, Raspberry 1.4.1</p>
     * <p>Copyright(c) 2005,2027 NTT Anode Energy Corporation. All rights reserved.</p>
     * <p>$Revision: 1.1.1.1 $</p>
     * @author 服部 真一
     * @author 2026/03/16 彭 淮靖 IV-V1-2-1 削除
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
            // IV-V1-2-1 削除開始
            // // II-V1-4 変更開始
            // // 右クリックされた時
            // // if (event.getButton() == MouseEvent.BUTTON3) {
            // if (event.getModifiers() == MouseEvent.BUTTON3_MASK) {
            // // II-V1-4 変更終了
            //     //CWK2-0283SI4 修正開始
//          //      popupMenu.show(custTermTable, event.getX(), event.getY());
            //      popupMenu.show(getVisibleTable(), event.getX(), event.getY());
            //      //CWK2-0283SI4 修正終了
            // }
            // IV-V1-2-1 削除終了
        }
    }

    /**
     * <p>[概 要] テーブルのマウスリスナークラスです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
     *            使用するためには外部での同期が必要になります。</p>
     * <p>[環 境] JDK 21.0.8, Raspberry 1.4.1</p>
     * <p>Copyright(c) 2005,2027 NTT Anode Energy Corporation. All rights reserved.</p>
     * <p>$Revision: 1.1.1.1 $</p>
     * @author 服部 真一
     * @author 2026/03/16 彭 淮靖 IV-V1-2-1 削除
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
            // IV-V1-2-1 削除開始
            // // マウスのクリックされたX,Y座標からテーブルのセルの行インデックス、
            // // 列インデックスを取得
            // //CWK2-0283SI4 修正開始
//          //   JCCellPosition cp = custTermTable.XYToCell(event.getX(), event.getY());
            // JCCellPosition cp = getVisibleTable().XYToCell(event.getX(), event.getY());
            // //CWK2-0283SI4 修正終了
            // int cpRow = cp.row;
            // int cpColumn = cp.column;
            // if (-999 == cpRow || cpColumn == -999) {
            //     // 全行、及び全列のときは何もしない
            //     return;
            // }
            // // テーブルからデータソースを取得
            // //CWK2-0283SI4 修正開始
//          //   BaseTableDataModel tableDataModel = (BaseTableDataModel) custTermTable.getDataSource();
            // BaseTableDataModel tableDataModel = (BaseTableDataModel) getVisibleTable().getDataSource();
            // //CWK2-0283SI4 修正終了
            //
            // // マウスで選択された行を取得
            // IBaseTableRow tableRow = tableDataModel.getTableRow(cpRow);
            //
            // // 行が所属する行グループを取得
            // IBaseTableRowGroup group = tableRow.getTableRowGroup();
            //
            // if (group != null && group instanceof PopupTableRowGroup) {
            //     if (group.getTableRow(0).getValueAt(1) != null) {
            //         // カーソルのあたっているレコードの行Ｎｏを取得する
            //         termNo = (String)group.getTableRow(0).getValueAt(0);
            //         // カーソルのあたっているレコードのIPアドレスを取得する
            //         termIpAddress = (String)group.getTableRow(0).getValueAt(1);
            //         // カーソルのあたっているレコードの端末名を取得する
            //         custTermName = (String)group.getTableRow(0).getValueAt(2);
            //         // カーソルのあたっているレコードの端末管理ＩＤを取得する
            //         termId = (String)group.getTableRow(0).getValueAt(4);
            //         // 選択されているグループを取得する
            //         //CWK2-0135FC 削除開始
//          //           selectTableRowGroup = group;
            //         //CWK2-0135FC 削除終了
            //
            //         PopupTableRowGroup group2 = (PopupTableRowGroup) group;
            //         // 行グループにマウスでクリックされたことを通知
            //         group2.mouseClicked(event);
            //     }
            // }
            // IV-V1-2-1 削除終了
         }
        
    }
}

/*
 * $Log: EntryCustTermCL.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */

