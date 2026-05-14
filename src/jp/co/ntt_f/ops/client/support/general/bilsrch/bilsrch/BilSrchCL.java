package jp.co.ntt_f.ops.client.support.general.bilsrch.bilsrch;

// IV-V1-2-1 追加行
import java.awt.Color;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.ItemEvent;
import java.awt.event.ItemListener;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.swing.JOptionPane;
// IV-V1-2-1 追加開始
import javax.swing.JScrollPane;
import javax.swing.JViewport;
// IV-V1-2-1 追加終了
import javax.swing.SwingUtilities;
// IV-V1-2-1 追加開始
import javax.swing.border.BevelBorder;
import javax.swing.border.LineBorder;
// IV-V1-2-1 追加終了
import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.client.base.control.ClientCommonInfo;
import jp.co.ntt_f.ops.client.base.gui.AbstractFrame;
import jp.co.ntt_f.ops.client.base.gui.adapter.CloseButtonActionAdapter;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseButton;
// IV-V1-2-1 追加行
import jp.co.ntt_f.ops.client.base.util.GraphicsUtil;
// IV-V1-2-1 修正行
//import jp.co.ntt_f.ops.client.base.gui.widgets.BaseCellStyle;
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.BaseCellStyle;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseComboBox;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseComboBoxItem;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseFocusTraversalPolicy;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseLabel;
import jp.co.ntt_f.ops.client.base.gui.widgets.BasePanel;
// IV-V1-2-1 削除開始
//import jp.co.ntt_f.ops.client.base.gui.widgets.BaseTable;
//import jp.co.ntt_f.ops.client.base.gui.widgets.BaseTableCellInfo;
//import jp.co.ntt_f.ops.client.base.gui.widgets.BaseTableRow;
//import jp.co.ntt_f.ops.client.base.gui.widgets.BaseTableRowGroup;
// IV-V1-2-1 削除終了
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseTextField;
// IV-V1-2-1 追加開始
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.BaseTable;
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.BaseTableDataModel;
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.BaseTableRow;
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.BaseTableRowGroup;
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.IBaseTableRow;
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.IBaseTableRowGroup;
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.MyBevelBorder;
import jp.co.ntt_f.ops.client.common.constants.BaseColorConstants;
import javax.swing.event.ListSelectionListener;
import javax.swing.event.ListSelectionEvent;
// IV-V1-2-1 追加終了
import jp.co.ntt_f.ops.client.support.base.AbstractSupportFrame;
import jp.co.ntt_f.ops.client.support.common.IMessageReceiver;
import jp.co.ntt_f.ops.client.support.common.SComEventThread;
import jp.co.ntt_f.ops.common.constants.GekijinFlgConstants;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.common.constants.ProcessResultConstants;
import jp.co.ntt_f.ops.message.cs.general.bilsrch.bilsrch.BilDataReqBO;
import jp.co.ntt_f.ops.message.cs.general.bilsrch.bilsrch.BilDataResBO;
import jp.co.ntt_f.ops.message.cs.support.common.AbstractSupportRequestMsgBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
// IV-V1-2-1 削除開始
//import com.klg.jclass.table.JCSelectAdapter;
//import com.klg.jclass.table.JCSelectEvent;
//import com.klg.jclass.table.JCTableEnum;
// IV-V1-2-1 削除終了

/**
 * <p>[概 要] ビル検索画面です。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] JDK 21.0.8, Raspberry 1.4.1, WebLogic 14.1.2</p>
 * <p>[履 歴] 2006/07/14 CWK2-0218PT2 対応。
 *            2007/01/19 v2_2-49 変更。
 *            2007/02/09 CW22-7015SI 対応。
 *            2007/02/09 CW22-7016SI 対応。
 *            2007/03/05 v2_2-49     対応。
 *            2007/03/12 CW22-0166SI 対応。
 *            2011/02/18 CW42-1304 PT 対応。
 *            2026/03/13 IV-V1-2-1 削除。</p>
 * <p>Copyright(c) 2005,2027 NTT Anode Energy Corporation. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 唐 俊輝
 * @author 2006/07/14 伊藤正顕 CWK2-0218PT2 故障改修
 * @author 2007/01/19 田中 正晃 v2_2-49 変更
 * @author 2007/02/09 田中 正晃 CW22-7015SI 対応
 * @author 2007/02/09 田中 正晃 CW22-7016SI 対応
 * @author 2007/03/05 松島 寿   v2_2-49     対応
 * @author 2007/03/12 松島 寿   CW22-0166SI 対応
 * @author 2011/02/18 方 頴慧   CW42-1304 PT 対応
 * @author 2026/03/13 久保田 萌実 IV-V1-2-1 削除
 */
public class BilSrchCL extends AbstractSupportFrame implements IMessageReceiver {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: BilSrchCL.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(BilSrchCL.class);

    /**
     * 機能 ID にビル検索の画面 ID を設定します。
     */
    private static final String FUNCTION_ID = "I020100";

    /**
     * 機能名にビル検索の画面名を設定します。
     */
    private static final String FUNCTION_NAME = "ビル検索";

    /**
     * メッセージ ID です。
     */
    private static final String MESSAGE_ID = "BI0001";

    /**
     * テーブルカラムヘッダーの値です。
     */
    public static final String[] TABLE_COLUMN_HEDAER =
            {"エリア", "県域", "サービスセンタ", "ビル", "ビル読み仮名", "ビル資産管理会社"};

    /**
     * テーブルカラムヘッダーの列数です。
     */
    private static final int TABLE_COLUMN_SIZE = TABLE_COLUMN_HEDAER.length;

    /**
     * テーブルの１レコードに於けるサイズです。
     */
    private static final int TABLE_RECORD_SIZE = 1;
    // IV-V1-2-1 削除開始
    ///**
    // * 表示可能最大行数です。
    // */
    //private static final int MAX_TABLE_ROW = 100;
    // IV-V1-2-1 削除終了
    /**
     * データ行の高さです。
     */
    private static final int TABLE_DATA_ROW_HEIGHT = 21;
    // IV-V1-2-1 削除開始
    ///**
    // * データ追加時の改行数です。
    // */
    //private static final int INCREMENT_GAP = 1;
    // IV-V1-2-1 削除終了
    /**
     * 激甚区分が「東激甚運用中」であることを示します。
     */
    private static final String SEVERE_KBN_EAST = "1";

    /**
     * 激甚区分が「西激甚運用中」であることを示します。
     */
    private static final String SEVERE_KBN_WEST = "2";

    /**
     * 激甚区分が「通常運用中」であることを示します。
     */
    private static final String SEVERE_KBN_USUALLY = "0";

    /**
     * メインパネルです。
     */
    private BasePanel  mainPanel = null;

    /**
     * エリアラベルです。
     */
    private BaseLabel areaLbl = null;

    /**
     * エリアコンボボックスです。
     */
    private BaseComboBox areaCmbBx = null;

    /**
     * 県域ラベルです。
     */
    private BaseLabel preregiLbl = null;

    /**
     * 県域コンボボックスです。
     */
    private BaseComboBox preregiCmbBx = null;

    /**
     * サービスセンタラベルです。
     */
    private BaseLabel servcntLbl = null;

    /**
     * サービスセンタコンボボックスです。
     */
    private BaseComboBox servcntCmbBx = null;

    /**
     * ビル資産管理会社ラベルです。
     */
    // v2_2-49 削除行
    //private BaseLabel portManageCompLbl = null;

    /**
     * ビル資産管理会社コンボボックスです。
     */
    // v2_2-49 削除行
    //private BaseComboBox portManageCompCmbBx = null;

    /**
     * ビル名称ラベルです。
     */
    private BaseLabel bilNameLbl = null;

    /**
     * ビル名称テキストフィールドです。
     */
    private BaseTextField bilNameTxtFld = null;

    /**
     * 検索ボタンです。
     */
    private BaseButton srchBtn = null;

    /**
     * クリアボタンです。
     */
    private BaseButton clearBtn = null;

    /**
     * ビューテーブルです。
     */
    private BaseTable bilSrchViewTable = null;

    /**
     * バッファテーブルです。
     */
    private BaseTable bilSrchBufferTable = null;
    
    //IV-V1-2-1 追加開始
    /**
     * テーブルヘッダです。
     */
    private BaseTable headerTable = null;
    //IV-V1-2-1 追加終了

    /**
     * 確定ボタンです。
     */
    private BaseButton submitBtn = null;

    /**
     * 閉じるボタンです。
     */
    private BaseButton closeBtn = null;

    /**
     * 所有者です。
     */
    private IBilSrchCallBack callBack = null;

    /**
     * ビル検索画面受取情報です。
     */
    private BilSrchCP receParameters = new BilSrchCP();

    /**
     * ビル検索結果情報です。
     */
    private BilDataResBO resultBo = null;

    /**
     * コンボボックス変更抑制フラグです。
     */
    private boolean cmbBxItemChangeStopFlg = true;

    /**
     * 終了フラグです。
     */
    private boolean endFlg = false;
    // IV-V1-2-1 削除開始
    ///**
    // * 再検索フラグです。
    // */
    //private boolean reSearchFlg = false;
    // IV-V1-2-1 削除終了
    /**
     * 東西端末区分です。
     */
    private final int opcKbn = Integer.parseInt(ClientCommonInfo.getInstance().getConnOpcKbn());

    // v2_2-49 追加開始
    /**
     * 選択営業コードです。
     */
    private int selEigyoCd = NullValueConstants.INT_NULL;

    /**
     * 選択ＳＣコードです。
     */
    private int selScCd = NullValueConstants.INT_NULL;

    /**
     * 県域空欄選択フラグです。
     */
    private boolean selBlank = false;
    // v2_2-49 追加終了
    
    // IV-V1-2-1 追加開始
    /**
     *  中央揃えです。
     */
    private static final int CENTER = 0;
    
    /**
     *  選択範囲です。
     */
    public static final int SELECT_MULTIRANGE = 3;
    
    /**
     *  選択範囲です。
     */
    public static final int SELECT_SINGLE = 1;
    
    /**
     * ビューテーブルのスクロールペインです。
     */
    private JScrollPane sPaneview;
    
    /**
     * バッファテーブルのスクロールペインです。
     */
    private JScrollPane sPanebuf;
    // IV-V1-2-1 追加終了

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newCallBack 所有者
     */
    public BilSrchCL(IBilSrchCallBack newCallBack) {

        super(true);
        this.callBack = newCallBack;

        // 所有者を判定します。
        if (callBack != null) {
            // 所有者を使用不可能に設定します。
            ((AbstractFrame) callBack).setEnabled(false);
        }

        this.initialize();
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
        // サイズを設定
        // IV-V1-2-1 変更行        
        // this.setSize(978, 491);
        this.setSize(978 + GraphicsUtil.WINDOW_MARGIN_RIGHT + GraphicsUtil.WINDOW_MARGIN_LEFT, 491 + GraphicsUtil.WINDOW_MARGIN_TOP + GraphicsUtil.WINDOW_MARGIN_BOTTOM);
        // 所有者の中心に表示位置を設定
        this.setLocationRelativeTo((AbstractFrame) callBack);
        // コンテントペインを設定
        this.setContentPane(getMainPanel());

        // フォーカストラヴァーサルポリシーを生成
        BaseFocusTraversalPolicy order = new BaseFocusTraversalPolicy();
        // 「エリアコンボボックス」をフォーカスオーダーの最初に設定
        order.addOrderComponent(areaCmbBx);
        // 「県域コンボボックス」をフォーカスオーダーの次に設定
        order.addOrderComponent(preregiCmbBx);
        // 「サービスセンタコンボボックス」をフォーカスオーダーの次に設定
        order.addOrderComponent(servcntCmbBx);
        // 「ビル資産管理会社コンボボックス」をフォーカスオーダーの次に設定
        // v2_2-49 削除行
        //order.addOrderComponent(portManageCompCmbBx);
        // 「ビル名称テキストフィールド」をフォーカスオーダーの次に設定
        order.addOrderComponent(bilNameTxtFld);
        // 「検索ボタン」をフォーカスオーダーの次に設定
        order.addOrderComponent(srchBtn);
        // 「クリアボタン」をフォーカスオーダーの次に設定
        order.addOrderComponent(clearBtn);
        // 「確定ボタン」をフォーカスオーダーの次に設定
        order.addOrderComponent(submitBtn);
        // 「閉じるボタン」をフォーカスオーダーの最後に設定
        order.addOrderComponent(closeBtn);
        // フォーカストラヴァーサルポリシーをフレームに設定
        this.setFocusTraversalPolicy(order);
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
            mainPanel.add(getAreaLbl(), null);
            mainPanel.add(getAreaCmbBx(), null);
            mainPanel.add(getPreregiLbl(), null);
            mainPanel.add(getPreregiCmbBx(), null);
            mainPanel.add(getServcntLbl(), null);
            mainPanel.add(getServcntCmbBx(), null);
            // v2_2-49 削除開始
            //mainPanel.add(getPortManageCompLbl(), null);
            //mainPanel.add(getPortManageCompCmbBx(), null);
            // v2_2-49 削除終了
            mainPanel.add(getBilNameLbl(), null);
            mainPanel.add(getBilNameTxtFld(), null);
            mainPanel.add(getSrchBtn(), null);
            mainPanel.add(getClearBtn(), null);
            
            // IV-V1-2-1 追加開始
            BaseTableDataModel model = new BaseTableDataModel();
            int[] columnWidth = {88, 88, 148, 168, 375, 268};
            headerTable = new BaseTable(model, columnWidth);
            
            //ヘッダーテーブル用のスクロールペインを生成
            JScrollPane sPaneHeader = new JScrollPane(JScrollPane.VERTICAL_SCROLLBAR_NEVER, JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);
            sPaneHeader.setLocation(12, 80);
            sPaneHeader.setSize(933, 21);
            sPaneHeader.setViewportView(headerTable);
            sPaneHeader.getViewport().setBackground(BaseColorConstants.BACK_WIDGETS);
            sPaneHeader.setBorder(new LineBorder(Color.BLACK,0));
            sPaneHeader.setVisible(true);
            mainPanel.add(sPaneHeader,null);
            // IV-V1-2-1 追加終了
            
            // IV-V1-2-1 削除開始
            //mainPanel.add(getViewTable(), null);
            //mainPanel.add(getBufferTable(), null);
            // IV-V1-2-1 削除終了
            // IV-V1-2-1 追加開始
            // スクロールバーの表示設定を垂直は必要になったら表示、水平も必要になったら表示に設定して生成
            sPaneview = new JScrollPane(JScrollPane.VERTICAL_SCROLLBAR_ALWAYS, JScrollPane.HORIZONTAL_SCROLLBAR_ALWAYS);
            sPaneview.setLocation(12, 101);
            sPaneview.setSize(950, 308);
            sPaneview.setVisible(true);
            sPaneview.setViewport(new JViewport());
            sPaneview.getViewport().setBackground(BaseColorConstants.BACK_WIDGETS);
            sPaneview.setBorder(new LineBorder(Color.BLACK, 0));
            sPaneview.getViewport().setBackground(BaseColorConstants.BACK_WIDGETS);
            sPaneview.setViewportView(getViewTable());
            sPaneview.getHorizontalScrollBar().addAdjustmentListener(e->{
              headerTable.setLocation(-e.getValue(), headerTable.getLocation().y);
            });
            
            mainPanel.add(sPaneview, null);
            // スクロールバーの表示設定を垂直は必要になったら表示、水平も必要になったら表示に設定して生成
            sPanebuf = new JScrollPane(JScrollPane.VERTICAL_SCROLLBAR_ALWAYS, JScrollPane.HORIZONTAL_SCROLLBAR_ALWAYS);
            sPanebuf.setLocation(12, 101);
            sPanebuf.setSize(950, 308);
            sPanebuf.setVisible(true);
            sPanebuf.setViewport(new JViewport());
            sPanebuf.getViewport().setBackground(BaseColorConstants.BACK_WIDGETS);
            sPanebuf.setBorder(new LineBorder(Color.BLACK, 0));
            sPanebuf.getViewport().setBackground(BaseColorConstants.BACK_WIDGETS);
            sPanebuf.setViewportView(getBufferTable());
            sPanebuf.getHorizontalScrollBar().addAdjustmentListener(e->{
              headerTable.setLocation(-e.getValue(), headerTable.getLocation().y);
            });
            
            mainPanel.add(sPanebuf, null);           
            // IV-V1-2-1 追加終了
            mainPanel.add(getSubmitBtn(), null);
            mainPanel.add(getCloseBtn(), null);
        }
        return mainPanel;
    }

    /**
     * <p>[概 要] エリアラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return エリアラベル
     */
    private BaseLabel getAreaLbl() {

        if (areaLbl == null) {
            areaLbl = new BaseLabel("エリア：");
            areaLbl.setLocation(12, 12);
            areaLbl.setSize(50, 25);
        }
        return areaLbl;
    }

    /**
     * <p>[概 要] エリアコンボボックスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return エリアコンボボックス
     */
    private BaseComboBox getAreaCmbBx() {

        if (areaCmbBx == null) {
            areaCmbBx = new BaseComboBox();
            areaCmbBx.setLocation(62, 12);
            // CW42-1304 PT 修正行
            //areaCmbBx.setSize(88, 25);
            areaCmbBx.setSize(90, 25);
            areaCmbBx.addItemListener(new ItemListener() {
                public void itemStateChanged(ItemEvent e) {
                    if (e.getStateChange() == ItemEvent.SELECTED) {
                        cmbBxItemStateChanged(0);
                    }
                }
            });
        }
        return areaCmbBx;
    }

    /**
     * <p>[概 要] 県域ラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 県域ラベル
     */
    private BaseLabel getPreregiLbl() {

        if (preregiLbl == null) {
            preregiLbl = new BaseLabel("県域：");
            preregiLbl.setLocation(165, 12);
            preregiLbl.setSize(38, 25);
        }
        return preregiLbl;
    }

    /**
     * <p>[概 要] 県域コンボボックスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 県域コンボボックス
     */
    private BaseComboBox getPreregiCmbBx() {

        if (preregiCmbBx == null) {
            preregiCmbBx = new BaseComboBox();
            preregiCmbBx.setLocation(203, 12);
            // CW42-1304 PT 修正行
            //preregiCmbBx.setSize(88, 25);
            preregiCmbBx.setSize(90, 25);
            preregiCmbBx.addItemListener(new ItemListener() {
                public void itemStateChanged(ItemEvent e) {
                    if (e.getStateChange() == ItemEvent.SELECTED) {
                        cmbBxItemStateChanged(1);
                    }
                }
            });
       }
        return preregiCmbBx;
    }

    /**
     * <p>[概 要] サービスセンタラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return サービスセンタラベル
     */
    private BaseLabel getServcntLbl() {

        if (servcntLbl == null) {
            servcntLbl = new BaseLabel("サービスセンタ：");
            servcntLbl.setLocation(306, 12);
            servcntLbl.setSize(98, 25);
        }
        return servcntLbl;
    }

    /**
     * <p>[概 要] サービスセンタコンボボックスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return サービスセンタコンボボックス
     */
    private BaseComboBox getServcntCmbBx() {

        if (servcntCmbBx == null) {
            servcntCmbBx = new BaseComboBox();
            servcntCmbBx.setLocation(404, 12);
            // CW42-1304 PT 修正行
            //servcntCmbBx.setSize(148, 25);
            servcntCmbBx.setSize(150, 25);
            servcntCmbBx.addItemListener(new ItemListener() {
                public void itemStateChanged(ItemEvent e) {
                    if (e.getStateChange() == ItemEvent.SELECTED) {
                        cmbBxItemStateChanged(2);
                    }
                }
            });
         }
        return servcntCmbBx;
    }

    /**
     * <p>[概 要] ビル資産管理会社ラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] v2_2-49削除</p>
     * @return ビル資産管理会社ラベル
     */
    //private BaseLabel getPortManageCompLbl() {

    //    if (portManageCompLbl == null) {
    //        portManageCompLbl = new BaseLabel("ビル資産管理会社：");
    //        portManageCompLbl.setLocation(567, 12);
    //        portManageCompLbl.setSize(111, 25);
    //    }
    //    return portManageCompLbl;
    //}

    /**
     * <p>[概 要] ビル資産管理会社コンボボックスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] v2_2-49削除</p>
     * @return ビル資産管理会社コンボボックス
     */
    //private BaseComboBox getPortManageCompCmbBx() {

    //    if (portManageCompCmbBx == null) {
    //        portManageCompCmbBx = new BaseComboBox();
    //        portManageCompCmbBx.setLocation(676, 12);
    //        portManageCompCmbBx.setSize(268, 25);
    //    }
    //    return portManageCompCmbBx;
    //}

    /**
     * <p>[概 要] ビル名称ラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビル名称ラベル
     */
    private BaseLabel getBilNameLbl() {

        if (bilNameLbl == null) {
            bilNameLbl = new BaseLabel("ビル名称：");
            bilNameLbl.setLocation(12, 43);
            bilNameLbl.setSize(65, 25);
        }
        return bilNameLbl;
    }

    /**
     * <p>[概 要] ビル名称テキストフィールドを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビル名称テキストフィールド
     */
    private BaseTextField getBilNameTxtFld() {

        if (bilNameTxtFld == null) {
            bilNameTxtFld = new BaseTextField();
            bilNameTxtFld.setLocation(77, 43);
            bilNameTxtFld.setSize(375, 25);
            bilNameTxtFld.setEditable(true);
            bilNameTxtFld.setLimitLen(60, false);
            // v2_2-49 追加行
            bilNameTxtFld.setImeEnabled(true);
        }
        return bilNameTxtFld;
    }

    /**
     * <p>[概 要] 検索ボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 検索ボタン
     */
    private BaseButton getSrchBtn() {

        if (srchBtn == null) {
            srchBtn = new BaseButton("検索");
            srchBtn.setLocation(718, 43);
            srchBtn.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {
                    // 検索実行処理です。
                    srchBtnActionPerformed(e);
                }
            });
        }
        return srchBtn;
    }

    /**
     * <p>[概 要] クリアボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return クリアボタン
     */
    private BaseButton getClearBtn() {

        if (clearBtn == null) {
            clearBtn = new BaseButton("クリア");
            clearBtn.setLocation(834, 43);
            clearBtn.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {
                    // クリア実行処理です。
                    clearBtnActionPerformed(e);
                }
            });
        }
        return clearBtn;
    }

    /**
     * <p>[概 要] ビューテーブルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビューテーブル
     */
    private BaseTable getViewTable() {

      if (bilSrchViewTable == null) {
          // IV-V1-2-1 追加開始
          BaseTableDataModel model = new BaseTableDataModel();
          int[] columnWidth = {88, 88, 148, 168, 375, 268};
          bilSrchViewTable = new BaseTable(model, columnWidth);
          // IV-V1-2-1 追加終了
          // IV-V1-2-1 削除開始
          //bilSrchViewTable = new BaseTable();
          // IV-V1-2-1 削除終了
          createTableHeader(bilSrchViewTable);
          bilSrchViewTable.setEnabled(true);
          bilSrchViewTable.setLocation(12, 80);
          bilSrchViewTable.setSize(950, 329);
          // IV-V1-2-1 変更開始
          //bilSrchViewTable.addSelectListener(new JCSelectAdapter() {
              //public void select(JCSelectEvent e) {
                  //if (bilSrchViewTable.isVisible()) {
                      // 確定ボタンの活性制御をします。
                      //boolean submitBtnFlg = false;
                      //if (e.getAction() == JCSelectEvent.ADD || e.getAction() == JCSelectEvent.EXTEND) {
                          //submitBtnFlg = true;
                      //} else if (e.getAction() == JCSelectEvent.DESELECT) {
                          //List rowGroupList = bilSrchViewTable.getSelectedTableRowGroup();
                          //if (rowGroupList.isEmpty()) {
                              // テーブル選択無の場合です。
                              //int selectItemDivision = receParameters.getSelectItemDivision();
                              //if (selectItemDivision == BilSrchCP.SELECTITEMDIVISION_SC) {
                                  //int selected = servcntCmbBx.getSelectedIndex();
                                  //if (selected != 0) {
                                      // 「必須選択項目区分がＳＣ」 且つ 「ＳＣ選択有」の場合です。
                                      //submitBtnFlg = true;
                                  //}
                              //}
                          //} else {
                              // テーブル選択有の場合です。
                            //submitBtnFlg = true;
                          //}
                      //}
                      //submitBtn.setEnabled(submitBtnFlg);
                  //}
              //}
          //});
      //}

      //bilSrchViewTable.repaint();
      //bilSrchViewTable.setVisible(true);
      //return bilSrchViewTable;
          // 選択操作が確定しテーブルが表示されている
          bilSrchViewTable.getSelectionModel().addListSelectionListener(new ListSelectionListener() {
              @Override
              public void valueChanged(ListSelectionEvent e) {
                  if (!e.getValueIsAdjusting() && bilSrchViewTable.isVisible()) {              
                      boolean submitBtnFlg = false;
                      int[] selectedRows = bilSrchViewTable.getSelectedRows();
                      int rowGroupCount = bilSrchViewTable.getRowCount();
                      int colCount = bilSrchViewTable.getColumnCount();
                      // ヘッダー以外をデフォルト色に直す
                      for (int r = 1; r < rowGroupCount; r++) {
                          // データ行グループを取得
                          IBaseTableRowGroup rowGroup = bilSrchViewTable.getTableRowGroupView(r);
                          // グループ内の行を順番に処理
                          for (int i = 0; i < rowGroup.getViewGroupRowCount(); i++) {
                              IBaseTableRow row = rowGroup.getTableRow(i);
                              for (int col = 0; col < colCount; col++) {
                                  BaseCellStyle cellStyle = row.getCellStyleAt(col);
                                  cellStyle.setBackground(cellStyle.getBackground());
                                  row.getTableCellItemAt(col).setCellStyle(cellStyle);
                              }
                          }
                      }
                      // 選択した行を暗くする
                      int selectedRow = bilSrchViewTable.getSelectedRow();
                      // ヘッダー以外
                      if (selectedRow >= 1) {
                        // データ行グループを取得
                          IBaseTableRowGroup rowGroup = bilSrchViewTable.getTableRowGroupView(selectedRow);
                          // グループ内の行を順番に処理
                          for (int i = 0; i < rowGroup.getViewGroupRowCount(); i++) {
                              IBaseTableRow row = rowGroup.getTableRow(i);
                              for (int col = 0; col < colCount; col++) {
                                  // デフォルトの色から暗くする
                                  BaseCellStyle cellStyle = row.getCellStyleAt(col);
                                  cellStyle.setBackground(new Color(239, 238, 183));
                                  Color color = cellStyle.getBackground().darker();
                                  cellStyle.setBackground(color);
                                  row.getTableCellItemAt(col).setCellStyle(cellStyle);
                              }
                          }
                      }
                      bilSrchViewTable.repaint();      
                      if (selectedRows.length == 0) {
                          // テーブル選択無の場合です
                          int selectItemDivision = receParameters.getSelectItemDivision();
                          if (selectItemDivision == BilSrchCP.SELECTITEMDIVISION_SC) {
                              int selected = servcntCmbBx.getSelectedIndex();
                              if (selected != 0) {
                                  // 「必須選択項目区分がＳＣ」 且つ 「ＳＣ選択有」の場合
                                  submitBtnFlg = true;
                              }
                          }
                      } else {
                          // テーブル選択有の場合です。
                          submitBtnFlg = true;
                      }
                      submitBtn.setEnabled(submitBtnFlg); 
                  }
              }
          });
      }
      bilSrchViewTable.repaint();
      bilSrchViewTable.setVisible(true);
      return bilSrchViewTable;
      // IV-V1-2-1 変更終了
  }

    /**
     * <p>[概 要] バッファテーブルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return バッファテーブル
     */
    private BaseTable getBufferTable() {

        if (bilSrchBufferTable == null) {
            // IV-V1-2-1 追加開始
            BaseTableDataModel model = new BaseTableDataModel();
            int[] columnWidth = {88, 88, 148, 168, 375, 268};
            bilSrchBufferTable = new BaseTable(model, columnWidth);
            // IV-V1-2-1 追加終了
            // IV-V1-2-1 削除開始
            //bilSrchBufferTable = new BaseTable();
            // IV-V1-2-1 削除終了
            createTableHeader(bilSrchBufferTable);
            bilSrchBufferTable.setEnabled(true);
            bilSrchBufferTable.setLocation(12, 80);
            bilSrchBufferTable.setSize(950, 329);
            // IV-V1-2-1 変更開始
            //bilSrchBufferTable.addSelectListener(new JCSelectAdapter() {
                //public void select(JCSelectEvent e) {
                    //if (bilSrchViewTable.isVisible()) {
                        // 確定ボタンの活性制御をします。
                        //boolean submitBtnFlg = false;
                        //if (e.getAction() == JCSelectEvent.ADD || e.getAction() == JCSelectEvent.EXTEND) {
                            //submitBtnFlg = true;
                        //} else if (e.getAction() == JCSelectEvent.DESELECT) {
                            //List rowGroupList = bilSrchViewTable.getSelectedTableRowGroup();
                            //if (rowGroupList.isEmpty()) {
                                // テーブル選択無の場合です。
                                //int selectItemDivision = receParameters.getSelectItemDivision();
                                //if (selectItemDivision == BilSrchCP.SELECTITEMDIVISION_SC) {
                                    //int selected = servcntCmbBx.getSelectedIndex();
                                    //if (selected != 0) {
                                        // 「必須選択項目区分がＳＣ」 且つ 「ＳＣ選択有」の場合です。
                                      //submitBtnFlg = true;
                                    //}
                                //}
                            //} else {
                                // テーブル選択有の場合です。
                                //submitBtnFlg = true;
                            //}
                        //}
                        //submitBtn.setEnabled(submitBtnFlg);
                    //}
                //}
            //});
        //}

        //bilSrchBufferTable.repaint();
        //bilSrchBufferTable.setVisible(true);
        //return bilSrchBufferTable;
            bilSrchBufferTable.getSelectionModel().addListSelectionListener(new ListSelectionListener() {
                @Override
                public void valueChanged(ListSelectionEvent e) {
                    // 選択操作が確定しテーブルが表示されている
                    if (!e.getValueIsAdjusting() && bilSrchBufferTable.isVisible()) {              
                        boolean submitBtnFlg = false;
                        int[] selectedRows = bilSrchBufferTable.getSelectedRows();
                        int rowGroupCount = bilSrchBufferTable.getRowCount();
                        int colCount = bilSrchBufferTable.getColumnCount();
                        // ヘッダー以外をデフォルト色に直す
                        for (int r = 1; r < rowGroupCount; r++) {
                            // データ行グループを取得
                            IBaseTableRowGroup rowGroup = bilSrchBufferTable.getTableRowGroupView(r);
                            // グループ内の行を順番に処理
                            for (int i = 0; i < rowGroup.getViewGroupRowCount(); i++) {
                                IBaseTableRow row = rowGroup.getTableRow(i);
                                for (int col = 0; col < colCount; col++) {
                                    BaseCellStyle cellStyle = row.getCellStyleAt(col);
                                    cellStyle.setBackground(cellStyle.getBackground());
                                    row.getTableCellItemAt(col).setCellStyle(cellStyle);
                                }
                            }
                        }
                        // 選択行だけグレーにする
                        int selectedRow = bilSrchBufferTable.getSelectedRow();
                        // ヘッダー以外
                        if (selectedRow >= 1) {
                            // データ行グループを取得
                            IBaseTableRowGroup rowGroup = bilSrchBufferTable.getTableRowGroupView(selectedRow);
                            for (int i = 0; i < rowGroup.getViewGroupRowCount(); i++) {
                                IBaseTableRow row = rowGroup.getTableRow(i);
                                for (int col = 0; col < colCount; col++) {
                                    // デフォルトの色から暗くする
                                    BaseCellStyle cellStyle = row.getCellStyleAt(col);
                                    cellStyle.setBackground(new Color(239, 238, 183));
                                    Color color = cellStyle.getBackground().darker();
                                    cellStyle.setBackground(color);
                                    row.getTableCellItemAt(col).setCellStyle(cellStyle);
                                }
                            }
                        }
                        bilSrchBufferTable.repaint();      
                        if (selectedRows.length == 0) {
                            // テーブル選択無の場合です
                            int selectItemDivision = receParameters.getSelectItemDivision();
                            if (selectItemDivision == BilSrchCP.SELECTITEMDIVISION_SC) {
                                int selected = servcntCmbBx.getSelectedIndex();
                                if (selected != 0) {
                                  // 「必須選択項目区分がＳＣ」 且つ 「ＳＣ選択有」の場合
                                    submitBtnFlg = true;
                                }
                            }
                        } else {
                            // テーブル選択有の場合です。
                            submitBtnFlg = true;
                        }
                        submitBtn.setEnabled(submitBtnFlg); 
                    }
                }
            });
        }

        bilSrchBufferTable.repaint();
        bilSrchBufferTable.setVisible(true);
        return bilSrchBufferTable;
        // IV-V1-2-1 変更終了
    }

    /**
     * <p>[概 要] テーブルの選択モードを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void setSelectionMode() {

        int flg = 1;
        if (receParameters != null) {
            flg = receParameters.getChoiceSelectedFlg();
        }

        // IV-V1-2-1 削除開始
        //if (flg == BilSrchCP.SELECTION_MODE_MULTI) {
            //bilSrchViewTable.setSelectionPolicy(JCTableEnum.SELECT_MULTIRANGE);
            //bilSrchBufferTable.setSelectionPolicy(JCTableEnum.SELECT_MULTIRANGE);
        //} else {ectionPolicy(JCTableEnum.SELECT_SINGLE);
            //bilSrchBufferTable.setSelectionPolicy(JCTableEnum.SELECT_SINGLE);
        //}
        // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] 確定ボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 確定ボタン
     */
    private BaseButton getSubmitBtn() {

        if (submitBtn == null) {
            submitBtn = new BaseButton("確定");
            submitBtn.setLocation(12, 421);
            submitBtn.setEnabled(false);
            submitBtn.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {
                    // 確定実行処理を行います。
                    submitBtnActionPerformed(e);
                }
            });
        }
        return submitBtn;
    }

    /**
     * <p>[概 要] 閉じるボタンを返します。</p>
     * <p>[詳 細] 閉じるボタン専用のアクションリスナーを登録します。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 閉じるボタン
     */
    private BaseButton getCloseBtn() {

        if (closeBtn == null) {
            closeBtn = new BaseButton("閉じる");
            closeBtn.setLocation(834, 421);
            // 閉じるボタン専用のアクションリスナーを登録します。
            closeBtn.addActionListener(new CloseButtonActionAdapter(this));
        }
        return closeBtn;
    }

    /**
     * <p>[概 要] コンボボックスの項目が選択または選択解除されたときに呼び出されます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param idx ウインドウイベント
     */
    protected void cmbBxItemStateChanged(int idx) {

        // 画面表示中イベントを無効にします。
        if (cmbBxItemChangeStopFlg) {
            return;
        }

        // 画面検索条件を取得します。
        String sitendCd = areaCmbBx.getSelectedCode();
        String eigyoCd = preregiCmbBx.getSelectedCode();
        String scCd = servcntCmbBx.getSelectedCode();

        // コンボボックスの配列を生成します。
        // v2_2-49 変更開始
        //BaseComboBox[] cbx = new BaseComboBox[] {areaCmbBx, preregiCmbBx, servcntCmbBx, portManageCompCmbBx};
        BaseComboBox[] cbx = new BaseComboBox[] {areaCmbBx, preregiCmbBx, servcntCmbBx};
        // v2_2-49 変更終了
        int selected = cbx[idx].getSelectedIndex();

        // リクエストＢＯを作成します。
        BilDataReqBO req = new BilDataReqBO();

        // メッセージＩＤをセットします。
        req.setMessageId(MESSAGE_ID);

        // 送信元機能ＩＤをセットします。
        req.setSenderFunctionId(FUNCTION_ID);

        // 送信元機能名をセットします。
        req.setSenderFunctionName(FUNCTION_NAME);

        // 処理区分をセットします。
        req.setDesisionType(AbstractSupportRequestMsgBO.DESISION_TYPE_P_1);

        // エリアの東西区分を取得します。
        String sitendCdSel = areaCmbBx.getSelectedCode();
        List sitenList = resultBo.getAreaResultList();
        int newOpcKbn = opcKbn;

        for (int i = 0; i < sitenList.size(); i++) {
            Map wkMap = (Map)sitenList.get(i);
            Integer sitenCd = (Integer)wkMap.get(BilDataResBO.SITEN_CD);

            if (sitendCdSel != null && (sitenCd.toString()).equals(sitendCdSel)) {
                newOpcKbn = ((Integer) wkMap.get(BilDataResBO.OPSSBT_CD)).intValue();
                break;
            }
        }
        // 東西ＯＰＣ識別ＣＤをセットします。
        req.setOpcSbtCd(newOpcKbn);

        // 東西ＯＰＣ判別フラグをセットします。
        req.setWeOpcFlg(receParameters.getWeOpcFlg());

        // 業拡判断フラグをセットします。
        req.setGyokakuFlg(receParameters.getGyokakuFlg());

        // 激甚状態をセットします。
        int gekijinFlg = NullValueConstants.INT_NULL;
        // 激甚区分の取得
        String svreKbn = ClientCommonInfo.getInstance().getSvreKbn();
        if (svreKbn.equals(SEVERE_KBN_USUALLY)) {
            // 通常運用中
            gekijinFlg = GekijinFlgConstants.USUALLY_OPERATION;

        } else if (svreKbn.equals(SEVERE_KBN_EAST) || svreKbn.equals(SEVERE_KBN_WEST)) {
            // 激甚運用中
            gekijinFlg = GekijinFlgConstants.SEVERE_OPERATION;
        }
        req.setGekijinFlg(gekijinFlg);

        // ブロック支店存在フラグをセットします。
        int sitenFlg = NullValueConstants.INT_NULL;
        if (ClientCommonInfo.getInstance().getSitenCd() != null) {
            // ブロック支店存在フラグ(存在する)を設定します。
            sitenFlg = BilDataReqBO.SITEN_FLG_EXIST;
        } else {
            // ブロック支店存在フラグ(存在しない)を設定します。
            sitenFlg = BilDataReqBO.SITEN_FLG_NO;
        }
        req.setSitenFlg(sitenFlg);

        // 全国フラグをセットします。
        req.setAllOpcFlg(ClientCommonInfo.getInstance().isAllAreasClient());

        // 履歴対象フラグをセットします。
        req.setHistoryTargetFlg(receParameters.isHistoryTargetFlg());

        String srchType = "";

        // エリアを選択した場合です。
        if (idx == 0) {
            if (selected == 0) {
                // CW22-7016SI 修正開始
                //for (int i = 3; i > idx; i--) {
                for (int i = 2; i > idx; i--) {
                // CW22-7016SI 修正終了
                    cbx[i].removeAllBaseComboBoxItem();
                    cbx[i].setEnabled(false);
                }
                srchBtn.setEnabled(false);
                bilNameTxtFld.setText("");
                bilNameTxtFld.setEnabled(false);

                // 確定ボタンの活性制御をします。
                submitBtn.setEnabled(isSubmitBtnEnabled());

                return;
            } else {
                // v2_2-49 変更開始
                //srchType = "01110";
                srchType = "01100";
                // v2_2-49 変更終了
                req.setSitenCd(Integer.parseInt(sitendCd));
            }
            // v2_2-49 追加開始
            selEigyoCd = NullValueConstants.INT_NULL;
            selScCd = NullValueConstants.INT_NULL;
            // v2_2-49 追加終了
        }

        // 県域を選択した場合です。
        if (idx == 1) {
            if (selected == 0) {
                // v2_2-49 変更開始
                //srchType = "00110";
                srchType = "00100";
                // v2_2-49 変更終了
                req.setSitenCd(Integer.parseInt(sitendCd));

            } else {
                // v2_2-49 変更開始
                //srchType = "00220";
                srchType = "00200";
                // v2_2-49 変更終了
                req.setSitenCd(Integer.parseInt(sitendCd));
                req.setEigyoCd(Integer.parseInt(eigyoCd));
            }
            // v2_2-49 追加開始
            selEigyoCd = req.getEigyoCd();
            selScCd = NullValueConstants.INT_NULL;
            if ("".equals(eigyoCd)) {
                selBlank = true;
            } else {
                selBlank = false;
            }
            // v2_2-49 追加終了
        }

        // サービスセンタを選択した場合です。
        // CW22-7015SI 変更開始
        if (idx == 2 && cbx[1].getSelectedIndex() == 0) {
        //if (idx == 2) {
            List scList = resultBo.getServCntResultList();
            // サービスセンタに紐づく県域コードを取得する
            Integer parentEigyoCd = null;
            for (int i = 0; i < scList.size(); i++) {
                Map wkMap = (Map)scList.get(i);
                if (wkMap.get(BilDataResBO.SC_CD).toString().equals(scCd)) {
                    parentEigyoCd = (Integer)wkMap.get(BilDataResBO.EIGYO_CD);
                    break;
                }
            }
            // 取得した県域ＣＤの県域をコンボボックスで選択済みにする
            List eigyoList = resultBo.getPreRegResultList();
            for (int i = 0; i < eigyoList.size(); i++) {
                Map wkMap = (Map)eigyoList.get(i);
                if (wkMap.get(BilDataResBO.EIGYO_CD).equals(parentEigyoCd)) {
                    ItemListener itemListener = cbx[1].getItemListeners()[0];
                    cbx[1].removeItemListener(itemListener);
                    cbx[1].setSelectedIndex(i + 1);
                    cbx[1].addItemListener(itemListener);
                    break;
                }
            }
            // SCコンボボックスのリストが１件の場合は選択済みにする
            if (scList.size() == 1) {
                servcntCmbBx.setSelectedIndex(1);
                // CW22-0166SI 追加行
                // 確定ボタンの活性制御をします。
                submitBtn.setEnabled(isSubmitBtnEnabled());
                return;
            }
            // 県域コードでＳＣコンボボックスを絞り込む
            ItemListener itemListener = cbx[2].getItemListeners()[0];
            cbx[2].removeItemListener(itemListener);
            servcntCmbBx.removeAllBaseComboBoxItem();
            servcntCmbBx.addBaseComboBoxItem(new BaseComboBoxItem("", ""));
            for (int i = 0; i < scList.size(); i++) {
                Map wkMap = (Map)scList.get(i);
                if (wkMap.get(BilDataResBO.EIGYO_CD).equals(parentEigyoCd)) {
                    String wkname = wkMap.get(BilDataResBO.SC_NM).toString();
                    String wkcode = wkMap.get(BilDataResBO.SC_CD).toString();
                    servcntCmbBx.addBaseComboBoxItem(new BaseComboBoxItem(wkname, wkcode));
                }
            }
            // 絞り込んだＳＣコンボボックスを選択し直す
            for (int i = 0; i < servcntCmbBx.getItemCount(); i++) {
                if (((BaseComboBoxItem)(servcntCmbBx.getItemAt(i))).getCode().equals(scCd)) {
                    servcntCmbBx.setSelectedIndex(i);
                    break;
                }
            }
            cbx[2].addItemListener(itemListener);
            // CW22-0166SI 追加行
            // 確定ボタンの活性制御をします。
            submitBtn.setEnabled(isSubmitBtnEnabled());
            return;
//            if (selected == 0) {
//                srchType = "00020";
//                req.setSitenCd(Integer.parseInt(sitendCd));
//                req.setEigyoCd(Integer.parseInt(eigyoCd));
//
//            } else {
//                srchType = "00030";
//                req.setSitenCd(Integer.parseInt(sitendCd));
//            }
//            if (selected != 0) {
//                // 県域コードを取得します。
//                List servCntList = resultBo.getServCntResultList();
//                HashMap wkMap = null;
//                Integer intEigyoCd = null;
//                for (int i = 0; i < servCntList.size(); i++) {
//                    wkMap = (HashMap)servCntList.get(i);
//                    Integer intScCd = (Integer)wkMap.get(BilDataResBO.SC_CD);
//
//                    if (intScCd != null && (intScCd.toString()).equals(scCd)) {
//                        intEigyoCd = (Integer) wkMap.get(BilDataResBO.EIGYO_CD);
//                        break;
//                    }
//                }
//
//                if (intEigyoCd != null) {
//                    req.setEigyoCd(intEigyoCd.intValue());
//                }
//                req.setScCd(Integer.parseInt(scCd));
//            }
        } else if (idx == 2 && cbx[1].getSelectedIndex() != 0) {
            // CW22-0166SI 追加行
            // 確定ボタンの活性制御をします。
            submitBtn.setEnabled(isSubmitBtnEnabled());
            return;
            // CW22-7015SI 変更終了
        }

        // 検索タイプをセットします。
        req.setSrchType(srchType);

        // 画面再処理を非同期で行うスレッドを実行します。
        endFlg = true;
        SComEventThread thrd = new SComEventThread(this, req, true);
        thrd.start();
    }

    /**
     * <p>[概 要] クリアボタンを押下すると呼び出されます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param e アクションイベント
     */
    private void clearBtnActionPerformed(ActionEvent e) {

        // ビューテーブルの判断処理をします。
        BaseTable viewTable = null;
        if (bilSrchViewTable.isVisible()) {
            viewTable = bilSrchViewTable;
        } else {
            viewTable = bilSrchBufferTable;
        }

        // 画面表示一覧情報をクリアします。
        viewTable.removeAllData();

        // ビル名称テキストフィールドをクリアします。
        bilNameTxtFld.setText("");

        // エリアコンボボックスを初期状態に戻します。
        areaCmbBx.setSelectedIndex(0);
    }

    /**
     * <p>[概 要] 検索ボタンを押下すると呼び出されます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param e アクションイベント
     */
    private void srchBtnActionPerformed(ActionEvent e) {

        // ビューテーブルの判断処理をします。
        BaseTable viewTable = null;
        if (bilSrchViewTable.isVisible()) {
            viewTable = bilSrchViewTable;
        } else {
            viewTable = bilSrchBufferTable;
        }

        // 画面表示一覧情報をクリアします。
        viewTable.removeAllData();

        // 確定ボタンの活性制御をします。
        int selectItemDivision = receParameters.getSelectItemDivision();
        if (selectItemDivision == BilSrchCP.SELECTITEMDIVISION_BILL) {
            submitBtn.setEnabled(false);
        } else if (selectItemDivision == BilSrchCP.SELECTITEMDIVISION_SC) {
            int selected = servcntCmbBx.getSelectedIndex();
            if (selected <= 0) {
                // 「必須選択項目区分がＳＣ」 且つ 「ＳＣ選択無」の場合です。
                submitBtn.setEnabled(false);
            }
        }

        // リクエストＢＯを作成します。
        BilDataReqBO req = new BilDataReqBO();

        // メッセージIDをセットします。
        req.setMessageId(MESSAGE_ID);

        // 送信元機能ＩＤをセットします。
        req.setSenderFunctionId(FUNCTION_ID);

        // 送信元機能名をセットします。
        req.setSenderFunctionName(FUNCTION_NAME);

        // 処理区分をセットします。
        req.setDesisionType(AbstractSupportRequestMsgBO.DESISION_TYPE_P_2);

        // エリアの東西区分を取得します。
        String sitendCdSel = areaCmbBx.getSelectedCode();
        List sitenList = resultBo.getAreaResultList();
        int newOpcKbn = opcKbn;

        for (int i = 0; i < sitenList.size(); i++) {
            Map wkMap = (Map)sitenList.get(i);
            Integer sitenCd = (Integer)wkMap.get(BilDataResBO.SITEN_CD);

            if (sitendCdSel != null && (sitenCd.toString()).equals(sitendCdSel)) {
                newOpcKbn = ((Integer) wkMap.get(BilDataResBO.OPSSBT_CD)).intValue();
                break;
            }
        }
        // 東西ＯＰＣ識別ＣＤをセットします。
        req.setOpcSbtCd(newOpcKbn);

        // 東西ＯＰＣ判別フラグをセットします。
        req.setWeOpcFlg(receParameters.getWeOpcFlg());

        // 業拡判断フラグをセットします。
        req.setGyokakuFlg(receParameters.getGyokakuFlg());

        // 検索タイプをセットします。
        String srchType = "00001";
        req.setSrchType(srchType);

        // ブロック支店コードをセットします。
        if (sitendCdSel != null && sitendCdSel.length() > 0) {
            req.setSitenCd(Integer.parseInt(sitendCdSel));
        }

        // 県域コードをセットします。
        String eigyoCd = preregiCmbBx.getSelectedCode();
        if (eigyoCd != null && eigyoCd.length() > 0) {
            req.setEigyoCd(Integer.parseInt(eigyoCd));
        }

        // サービスセンタコードをセットします。
        String scCd = servcntCmbBx.getSelectedCode();
        if (scCd != null && scCd.length() > 0) {
            req.setScCd(Integer.parseInt(scCd));
        }

        // v2_2-49 削除開始
        // ビル資産管理会社コードをセットします。
        //String sisnkaiCd = portManageCompCmbBx.getSelectedCode();
        //if (sisnkaiCd != null && sisnkaiCd.length() > 0) {
        //    req.setSisnkaiCd(Integer.parseInt(sisnkaiCd));
        //}
        // v2_2-49 削除終了

        // ビル名称をセットします。
        String bilname = bilNameTxtFld.getText();
        if (bilname != null && bilname.length() > 0) {
            req.setBillNm(bilname);
        }

        // 検索パターンをセットします。
        req.setSrchPattern(resultBo.getSrchPattern());

        // 履歴対象フラグをセットします。
        req.setHistoryTargetFlg(receParameters.isHistoryTargetFlg());

        // ビル検索一覧表示を非同期で行うスレッドを呼び出します。
        BilSrchEventThread thrd = new BilSrchEventThread(this, req);
        thrd.start();
    }

    /**
     * <p>[概 要] 確定ボタンを押下すると呼び出されます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param e アクションイベント
     */
    private void submitBtnActionPerformed(ActionEvent e) {

        List delivArray = new ArrayList();

        // ビューテーブルの判断処理をします。
        BaseTable viewTable = null;
        if (bilSrchViewTable.isVisible()) {
            viewTable = bilSrchViewTable;
        } else {
            viewTable = bilSrchBufferTable;
        }
        // IV-V1-2-1 変更行
        //int rows = viewTable.getNumRows();
        int rows = viewTable.getBaseTableDataModel().getNumRows();
        for (int i = 1; i < rows; i++) {
            // IV-V1-2-1 変更行
            //if (viewTable.isSelected(i, 0)) {
            if (viewTable.isCellSelected(i, 0)) {
                Map wkMap = (Map) resultBo.getBilResultList().get(i - 1);
                BilDataCP bilDataCp = new BilDataCP();
                bilDataCp.setBillId((String)wkMap.get(BilDataResBO.BILL_ID));
                bilDataCp.setBillNm((String)wkMap.get(BilDataResBO.BILL_NM));
                bilDataCp.setBillKnm((String)wkMap.get(BilDataResBO.BILL_KNM));

                // ビルランクを設定します。
                bilDataCp.setBillRank(((Integer)wkMap.get(BilDataResBO.BLRANK_CD)).intValue());
                bilDataCp.setBilRankName((String)wkMap.get(BilDataResBO.BLRANK_NM));

                // 県域を設定します。
                bilDataCp.setEigyoCd(((Integer)wkMap.get(BilDataResBO.EIGYO_CD)).intValue());
                bilDataCp.setEigyoNm((String)wkMap.get(BilDataResBO.EIGYO_NM));

                // サービスセンタを設定します。
                bilDataCp.setScCd(((Integer)wkMap.get(BilDataResBO.SC_CD)).intValue());
                bilDataCp.setScNm((String)wkMap.get(BilDataResBO.SC_NM));

                // ビル資産管理会社を設定します。
                bilDataCp.setSisnkaiCd(((Integer)wkMap.get(BilDataResBO.SISNKAI_CD)).intValue());
                bilDataCp.setSisnkaiNm((String)wkMap.get(BilDataResBO.SISNKAI_NM));

                // エリアを設定します。
                bilDataCp.setSitenCd(((Integer)wkMap.get(BilDataResBO.SITEN_CD)).intValue());
                bilDataCp.setSitenNm((String)wkMap.get(BilDataResBO.SITEN_NM));

                // 東西ＯＰＣ識別ＣＤを設定します。
                bilDataCp.setOpssbtCd(((Integer)wkMap.get(BilDataResBO.OPSSBT_CD)).intValue());
                delivArray.add(bilDataCp);
            }
        }

        // 選択されなかった場合、コンボボックスで選択されているエリア情報を返します。
        if (delivArray.size() == 0) {
            BilDataCP bilDataCp = new BilDataCP();
            // エリアコードをセットします。
            String sitendCdSel = areaCmbBx.getSelectedCode();
            if (sitendCdSel != null && sitendCdSel.length() > 0) {
                bilDataCp.setSitenCd(Integer.parseInt(sitendCdSel));
                bilDataCp.setSitenNm(((BaseComboBoxItem)areaCmbBx.getSelectedItem()).toString());

                // エリアの東西区分を取得します。
                List sitenList = resultBo.getAreaResultList();
                int newOpcKbn = opcKbn;
                for (int i = 0; i < sitenList.size(); i++) {
                    Map wkMap = (Map)sitenList.get(i);
                    Integer sitenCd = (Integer)wkMap.get(BilDataResBO.SITEN_CD);
                    if (sitendCdSel.equals(sitenCd.toString())) {
                        newOpcKbn = ((Integer) wkMap.get(BilDataResBO.OPSSBT_CD)).intValue();
                        break;
                    }
                }
                // 東西ＯＰＣ識別ＣＤの設定します。
                bilDataCp.setOpssbtCd(newOpcKbn);
            }
            // 県域コードをセットします。
            String eigyoCd = preregiCmbBx.getSelectedCode();
            if (eigyoCd != null && eigyoCd.length() > 0) {
                bilDataCp.setEigyoCd(Integer.parseInt(eigyoCd));
                bilDataCp.setEigyoNm(((BaseComboBoxItem)preregiCmbBx.getSelectedItem()).toString());
            }
            // サービスセンタをセットします。
            String scCd = servcntCmbBx.getSelectedCode();
            if (scCd != null && scCd.length() > 0) {
                bilDataCp.setScCd(Integer.parseInt(scCd));
                bilDataCp.setScNm(((BaseComboBoxItem)servcntCmbBx.getSelectedItem()).toString());
            }
            // v2_2-49 削除開始
            // ビル資産管理会社コードを設定します。
            //String mngCompCd = portManageCompCmbBx.getSelectedCode();
            //if (mngCompCd != null && mngCompCd.length() > 0) {
            //    bilDataCp.setSisnkaiCd(Integer.parseInt(mngCompCd));
            //    bilDataCp.setSisnkaiNm(((BaseComboBoxItem)portManageCompCmbBx.getSelectedItem()).toString());
            //}
            // v2_2-49 削除終了
            delivArray.add(bilDataCp);
        }
        for (int i = 0; i < delivArray.size(); i++) {
            BilDataCP bilDataCp = (BilDataCP) delivArray.get(i);
            // ログ出力
            if (MHH.isDebug()) {
                MHH.debug("呼出元画面呼戻パラメータ[" + i + "] = " + bilDataCp.toString());
            }
        }

        callBack.bilSrchCallBack(delivArray);
        closeActionPerformed();
    }

    /**
     * <p>[概 要] カラムヘッダーを生成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param table テーブル
     */
    private void createTableHeader(BaseTable table) {

        // IV-V1-2-1 削除行
        //table.getCellAreaHandler().setTableCellInfo(new BaseTableCellInfo());

        // ヘッダ行(複数行のヘッダをグループ化するためにBaseTableRowGroupを用いる)です。
        BaseTableRowGroup columnHeader = new BaseTableRowGroup(TABLE_COLUMN_SIZE);

        // ボーダーサイドです。
        // IV-V1-2-1 削除行
        //int cellBorderSide;

        // セルスタイルです。
        BaseCellStyle cellStyle;

        // データ行です。
        BaseTableRow tablerow;
        
        // IV-V1-2-1 追加開始
        // ボーダー情報変数を生成
        MyBevelBorder cellBorder = null;
        // IV-V1-2-1 追加終了

        // カラム数を指定して、行のインスタンスを作成します。
        tablerow = new BaseTableRow(TABLE_COLUMN_SIZE);

        for (int j = 0; j < TABLE_COLUMN_SIZE; j++) {
            tablerow.setHeight(TABLE_DATA_ROW_HEIGHT);

            // データをセットします。
            tablerow.setValueAt(TABLE_COLUMN_HEDAER[j], j);

            // セルスタイルを作成し以下を設定します。
            cellStyle = new BaseCellStyle();

            // カラムのボーダー設定変数です。
            // IV-V1-2-1 削除行
            //cellBorderSide = 0;
            // 左右のボーダー有りを設定します。
            // IV-V1-2-1 変更開始
            //cellBorderSide = cellBorderSide | JCTableEnum.BORDERSIDE_LEFT
                            //| JCTableEnum.BORDERSIDE_RIGHT;
            cellBorder = new MyBevelBorder(BevelBorder.RAISED, false, true, false, true);
            // IV-V1-2-1 変更終了
            // IV-V1-2-1 変更開始
            // 上下のボーダー有りを設定します。
            //cellBorderSide = cellBorderSide | JCTableEnum.BORDERSIDE_TOP
                            //| JCTableEnum.BORDERSIDE_BOTTOM;
            cellBorder = new MyBevelBorder(BevelBorder.RAISED, true, cellBorder.isLeftDrawFlag(), true, cellBorder.isRightDrawFlag());
            // IV-V1-2-1 変更終了
            // カラムヘッダセルのボーダーサイドを設定します。
            // IV-V1-2-1 変更行
            //cellStyle.setCellBorderSides(cellBorderSide);
            cellStyle.setBorder(cellBorder);

            // セルの編集不可に設定します。
            cellStyle.setEditable(false);
            // IV-V1-2-1 追加行
            cellStyle.setBackground(new Color(205, 205, 205));
            // タイトルの位置を中央に設定します。
            // IV-V1-2-1 変更開始
            //cellStyle.setHorizontalAlignment(JCTableEnum.CENTER);
            cellStyle.setHorizontalAlignment(CENTER);
            //cellStyle.setVerticalAlignment(JCTableEnum.CENTER);
            cellStyle.setVerticalAlignment(CENTER);
            // IV-V1-2-1 変更終了

            // スタイルをセットします。
            tablerow.setCellStyleAt(cellStyle, j);
        }

        // 作成した行をヘッダーに設定します。
        columnHeader.addTableRow(tablerow);

        // カラムの幅を作成します。
        int[] columnWidth = {88, 88, 148, 168, 375, 268};


        // テーブルにヘッダを追加します。
        // IV-V1-2-1 削除行
        //table.setColumnHeader(columnHeader, columnWidth);
        // IV-V1-2-1 追加開始
        headerTable.setColumnHeader(columnHeader);
        for (int i = 0; i < columnWidth.length; i++) {
          headerTable.getColumnModel().getColumn(i).setPreferredWidth(columnWidth[i]);
        }
        // IV-V1-2-1 追加終了
    }

    /**
     * <p>[概 要] テーブルのデータ部を生成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void createTableData() {

        // ビューテーブルです。
        final BaseTable viewTable;
        // バッファテーブルです。
        final BaseTable bufferTable;
        // IV-V1-2-1 追加開始
        final JScrollPane viewScroll;
        final JScrollPane bufferScroll;
        // IV-V1-2-1 追加終了
        // ビューテーブル、バッファテーブルの判断処理をします。
        if (bilSrchViewTable.isVisible()) {
            viewTable = bilSrchViewTable;
            bufferTable = bilSrchBufferTable;
            // IV-V1-2-1 追加開始
            viewScroll = sPaneview;
            bufferScroll = sPanebuf;
            // IV-V1-2-1 追加終了
        } else {
            viewTable = bilSrchBufferTable;
            bufferTable = bilSrchViewTable;
            // IV-V1-2-1 追加開始
            viewScroll = sPanebuf;
            bufferScroll = sPaneview;
            // IV-V1-2-1 追加終了
        }

        List dataList = resultBo.getBilResultList();
        HashMap rowdata = null;

        // IV-V1-2-1 削除行
        //bufferTable.getCellAreaHandler().setTableCellInfo(new BaseTableCellInfo());
        // ボーダーサイドです。
        // IV-V1-2-1 削除行
        //int cellBorderSide;

        // セルスタイルです。
        BaseCellStyle cellStyle;

        // データ行です。
        BaseTableRow tablerow;
        // テーブル行グループです。
        BaseTableRowGroup tableRowGroup;

        String[] strData = {"", "", "", "", "", ""};

        if (dataList == null || dataList.size() == 0) {
            return;
        }

        // テーブル行リストです。
        ArrayList tableRowsList = new ArrayList(dataList.size());

        for (int i = 0; i < dataList.size(); i++) {
            rowdata = (HashMap)dataList.get(i);

            // テーブル行グループを生成します。
            tableRowGroup = new BaseTableRowGroup(TABLE_RECORD_SIZE);

            // カラム数を指定して、行のインスタンスを作成します。
            tablerow = new BaseTableRow(TABLE_COLUMN_SIZE);
            tablerow.setHeight(TABLE_DATA_ROW_HEIGHT);
            if (rowdata != null) {
                // ビルランクを取得します。
                String blRankNm = (String)rowdata.get(BilDataResBO.BLRANK_NM);
                if (blRankNm == null) {
                    blRankNm = "？";
                }

                strData[0] = (String)rowdata.get(BilDataResBO.SITEN_NM);
                strData[1] = (String)rowdata.get(BilDataResBO.EIGYO_NM);
                strData[2] = (String)rowdata.get(BilDataResBO.SC_NM);
                strData[3] = blRankNm + (String)rowdata.get(BilDataResBO.BILL_NM);
                strData[4] = (String)rowdata.get(BilDataResBO.BILL_KNM);
                strData[5] = (String)rowdata.get(BilDataResBO.SISNKAI_NM);
            }

            for (int j = 0; j < strData.length; j++) {
                // データをセットします。
                tablerow.setValueAt(strData[j], j);

                // セルスタイルを作成し以下を設定します。
                cellStyle = new BaseCellStyle();

                // カラムのボーダー設定変数です。
                // IV-V1-2-1 削除行
                //cellBorderSide = 0;
                
                // IV-V1-2-1 追加開始
                // ボーダー情報変数を生成
                MyBevelBorder cellBorder = null;
                // IV-V1-2-1 追加終了

                // 左右のボーダー有りを設定します。
                // IV-V1-2-1 変更開始
                //cellBorderSide = cellBorderSide | JCTableEnum.BORDERSIDE_LEFT
                                //| JCTableEnum.BORDERSIDE_RIGHT;
                cellBorder = new MyBevelBorder(BevelBorder.RAISED, false, true, false, true);
                // IV-V1-2-1 変更終了
                // 上下のボーダー有りを設定します。
                // IV-V1-2-1 変更開始
                //cellBorderSide = cellBorderSide | JCTableEnum.BORDERSIDE_TOP
                                //| JCTableEnum.BORDERSIDE_BOTTOM;
                cellBorder = new MyBevelBorder(BevelBorder.RAISED, true, cellBorder.isLeftDrawFlag(), true, cellBorder.isRightDrawFlag());
                // IV-V1-2-1 変更終了
                // カラムヘッダセルのボーダーサイドを設定します。
                // IV-V1-2-1 変更行
                //cellStyle.setCellBorderSides(cellBorderSide);
                cellStyle.setBorder(cellBorder);
                // セルの編集不可に設定します。
                cellStyle.setEditable(false);

                // タイトルの位置を中央に設定します。
                // IV-V1-2-1 変更行
                //cellStyle.setVerticalAlignment(JCTableEnum.CENTER);
                cellStyle.setVerticalAlignment(CENTER);
                // スタイルをセットします。
                tablerow.setCellStyleAt(cellStyle, j);
            }
            // 行グループに行を追加します。
            tableRowGroup.addTableRow(tablerow);
            // 行リストに行グループを追加します。
            tableRowsList.add(tableRowGroup);
        }

        bufferTable.addTableRowGroups(tableRowsList);
        // IV-V1-2-1 追加開始
        bufferTable.revalidate();
        bufferTable.repaint();
        viewTable.revalidate();
        viewTable.repaint();
        // IV-V1-2-1 追加終了
        // AWTイベントディスパッチスレッドで非同期的に実行します。
        SwingUtilities.invokeLater(new Runnable() {
            public void run() {
                // IV-V1-2-1 削除開始
                //viewTable.setVisible(false);
                //bufferTable.setVisible(true);
                // IV-V1-2-1 削除終了
                bufferTable.setVisible(true);
                // IV-V1-2-1 追加開始
                viewTable.setVisible(false);
                bufferScroll.setVisible(true);
                viewScroll.setVisible(false);
                // IV-V1-2-1 追加終了
            }
        });

        // ビューテーブルのカラムヘッダー以外の全行を削除します。
        viewTable.removeAllData();
    }

    /**
     * <p>[概 要] 所有者より遷移パラメータ情報を受け取ります。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param parameters 遷移パラメータ情報
     */
    public void receiveParentParameter(BilSrchCP parameters) {

        // ログ出力
        if (MHH.isDebug()) {
            MHH.debug("呼出元画面受取パラメータ[" + parameters.toString() + "]");
        }

        this.receParameters = parameters;
    }

    /**
     * <p>[概 要] ビル検索画面の初期情報を表示します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 所有者を使用不可能に設定します。</p>
     */
    public void displayBilSrch() {

        // リクエストＢＯを作成します。
        BilDataReqBO req = new BilDataReqBO();

        // メッセージＩＤをセットします。
        req.setMessageId(MESSAGE_ID);

        // 送信元機能ＩＤをセットします。
        req.setSenderFunctionId(FUNCTION_ID);

        // 送信元機能名をセットします。
        req.setSenderFunctionName(FUNCTION_NAME);

        // 処理区分をセットします。
        req.setDesisionType(AbstractSupportRequestMsgBO.DESISION_TYPE_P_1);

        // 東西ＯＰＣ識別ＣＤをセットします。
        req.setOpcSbtCd(opcKbn);

        // 東西ＯＰＣ判別フラグをセットします。
        req.setWeOpcFlg(receParameters.getWeOpcFlg());

        // 業拡判断フラグをセットします。
        req.setGyokakuFlg(receParameters.getGyokakuFlg());

        // 激甚状態をセットします。
        int gekijinFlg = NullValueConstants.INT_NULL;
        // 激甚区分の取得
        String svreKbn = ClientCommonInfo.getInstance().getSvreKbn();
        if (svreKbn.equals(SEVERE_KBN_USUALLY)) {
            // 通常運用中
            gekijinFlg = GekijinFlgConstants.USUALLY_OPERATION;

        } else if (svreKbn.equals(SEVERE_KBN_EAST) || svreKbn.equals(SEVERE_KBN_WEST)) {
            // 激甚運用中
            gekijinFlg = GekijinFlgConstants.SEVERE_OPERATION;
        }
        req.setGekijinFlg(gekijinFlg);

        // ブロック支店存在フラグをセットします。
        int sitenFlg = NullValueConstants.INT_NULL;
        if (ClientCommonInfo.getInstance().getSitenCd() != null) {
            // ブロック支店存在フラグ(存在する)を設定します。
            sitenFlg = BilDataReqBO.SITEN_FLG_EXIST;
        } else {
            // ブロック支店存在フラグ(存在しない)を設定します。
            sitenFlg = BilDataReqBO.SITEN_FLG_NO;
        }
        req.setSitenFlg(sitenFlg);

        //検索タイプをセットします。
        // v2_2-49 変更開始
        String srchType = "10000";
        if (receParameters.getSitenCd() != NullValueConstants.INT_NULL) {
            srchType = "11100";
            req.setSitenCd(receParameters.getSitenCd());
            // v2_2-49 変更開始
            //req.setEigyoCd(receParameters.getEigyoCd());
            //req.setScCd(receParameters.getScCd());
            selEigyoCd = receParameters.getEigyoCd();
            selScCd = receParameters.getScCd();
            // v2_2-49 変更終了
        }
        // v2_2-49 変更終了
        req.setSrchType(srchType);

        // 全国フラグをセットします。
        req.setAllOpcFlg(ClientCommonInfo.getInstance().isAllAreasClient());

        // 履歴対象フラグをセットします。
        req.setHistoryTargetFlg(receParameters.isHistoryTargetFlg());

        // テーブルのモードを設定します。
        setSelectionMode();

        // 初期表示処理を非同期で行うスレッドを呼び出します。
        endFlg = true;
        SComEventThread thrd = new SComEventThread(this, req, true);
        thrd.start();
    }

    /**
     * <p>[概要]サーバからのメッセージ受信通知を受けます。</p>
     * <p>[詳細]特にありません。</p>
     * <p>[備考]特にありません。</p>
     * @param message メッセージ。
     */
    public void receiveMessage(ICsMessage message) {
        if (message.getMessageId().equals(MESSAGE_ID)) {

            BilDataResBO bilResBo = (BilDataResBO) message;
            String srchType = bilResBo.getSrchType();

            if (MHH.isDebug()) {
                MHH.debug("bilResBo = " + bilResBo);
            }

            if (bilResBo.getProcessResult() != null) {

                if (bilResBo.getProcessResult().equals(ProcessResultConstants.ERROR)
                    || bilResBo.getProcessResult().equals(BilDataResBO.RESULT_NO_AREA_DATA)) {
                    endFlg = true;
                    return;
                }
            }

            endFlg = false;

            // 初期表示の場合、resultBoを生成します。
            if (resultBo == null) {
                resultBo = new BilDataResBO(bilResBo);
            }

            // 検索条件のCopyします。
            resultBo.setSitenCd(bilResBo.getSitenCd());
            resultBo.setEigyoCd(bilResBo.getEigyoCd());
            resultBo.setScCd(bilResBo.getScCd());
            resultBo.setSisnkaiCd(bilResBo.getSisnkaiCd());
            resultBo.setBillNm(bilResBo.getBillNm());

            // 監視区域情報取得パラメータ・検索パターンをセットします。
            resultBo.setSrchPattern(bilResBo.getSrchPattern());

            // 各リストデータはあれば、その内容を結果BOにセットします。
            List wkList = bilResBo.getAreaResultList();
            if (!"0".equals(srchType.substring(0, 1))) {
                resultBo.setAreaResultList(wkList);
            }

            // 県域リストを設定します。
            wkList = bilResBo.getPreRegResultList();
            if (!"0".equals(srchType.substring(1, 2))) {
                resultBo.setPreRegResultList(wkList);
            }

            // サービスセンタリストを設定します。
            wkList = bilResBo.getServCntResultList();
            if (!"0".equals(srchType.substring(2, 3))) {
                resultBo.setServCntResultList(wkList);
            }

            // v2_2-49 削除開始
            // ビル資産管理会社リストを設定します。
            //wkList = bilResBo.getMngCompResultList();
            //if (!"0".equals(srchType.substring(3, 4))) {
            //    resultBo.setMngCompResultList(wkList);
            //}
            // v2_2-49 削除終了

            doDisplay(srchType);

            // ビル情報リスト(ビル検索または初期表示)を設定します。
            if (!"0".equals(srchType.substring(0, 1))) {
                resultBo.setBilResultList(null);
                // テーブルデータの生成 ⇒ テーブルの表示更新をします。
                createTableData();

            } else {
                wkList = bilResBo.getBilResultList();
                if (!"0".equals(srchType.substring(4, 5)) && wkList != null && wkList.size() > 0) {
                    resultBo.setBilResultList(wkList);
                    // テーブルデータの生成 ⇒ テーブルの表示更新をします。
                    createTableData();
                }
            }
        }
    }

    /**
     * <p>[概 要] 画面表示処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param srchType 検索種別
     */
    private void doDisplay(String srchType) {

        if ("0000".equals(srchType.substring(0, 4))) {
            return;
        }

        // v2_2-49 変更開始
        //int[] idx = {0, 0, 0, 0};
        int[] idx = {0, 0, 0};
        String blockCd =  "";
        String preRegCd = "";
        String servCntCd = "";
        //String mngCompCd = "";
        // v2_2-49 変更終了

        // 画面に表示するデータを取得します。
        int iblockCd = resultBo.getSitenCd();
        if (iblockCd != NullValueConstants.INT_NULL) {
            blockCd = Integer.toString(iblockCd);
        }
        // v2_2-49 変更行
        //int ipreRegCd = resultBo.getEigyoCd();
        int ipreRegCd = selEigyoCd;
        if (ipreRegCd != NullValueConstants.INT_NULL) {
            preRegCd = Integer.toString(ipreRegCd);
        }
        // v2_2-49 変更行
        //int iservCntCd = resultBo.getScCd();
        int iservCntCd = selScCd;

        if (iservCntCd != NullValueConstants.INT_NULL) {
            servCntCd = Integer.toString(iservCntCd);
        }
        // v2_2-29 削除開始
        //int imngCompCd = resultBo.getSisnkaiCd();
        //if (imngCompCd != NullValueConstants.INT_NULL) {
        //    mngCompCd = Integer.toString(imngCompCd);
        //}
        // v2_2-49 削除終了

        // ビル名称を取得します。
        String bilName = resultBo.getBillNm();

        List blockList = resultBo.getAreaResultList();
        List preRegList = resultBo.getPreRegResultList();
        List servCntList = resultBo.getServCntResultList();
        // v2_2-49 削除行
        //List mngCompList = resultBo.getMngCompResultList();

        // 一時変数です。
        String wkname = "";
        String wkcode = "";
        Map wkMap = null;

        // コンボボックス変更イベントを無効にします。
        cmbBxItemChangeStopFlg = true;

        // 各コンボボックスをクリアします。
        // v2_2-49変更開始
        //BaseComboBox[] cbx = new BaseComboBox[]{areaCmbBx, preregiCmbBx, servcntCmbBx, portManageCompCmbBx};
        BaseComboBox[] cbx = new BaseComboBox[]{areaCmbBx, preregiCmbBx, servcntCmbBx};
        // v2_2-49変更終了
        //CWK2-0218PT2 修正開始
//        for (int i = 0; i < cbx.length; i++) {
//            cbx[i].removeAllBaseComboBoxItem();
//        }
        boolean areaFlg = false;
        boolean preregiFlg = false;
        boolean servcntFlg = false;

        // v2_2-49 変更開始
        if (srchType.equals("01100")) {
        //if (srchType.equals("01110")) {
            cbx[1].removeAllBaseComboBoxItem();
            cbx[2].removeAllBaseComboBoxItem();
            areaFlg = true;
        }
        if (srchType.equals("00100") || srchType.equals("00200")) {
        //if (srchType.equals("00110") || srchType.equals("00220")) {
            cbx[0].removeAllBaseComboBoxItem();
            cbx[2].removeAllBaseComboBoxItem();
            preregiFlg = true;
        }
        // CW22-7015SI 削除開始
        //if (srchType.equals("00020") || srchType.equals("00030")) {
            //cbx[0].removeAllBaseComboBoxItem();
            //cbx[1].removeAllBaseComboBoxItem();
            //servcntFlg = true;
        //}
        // CW22-7015SI 削除終了
        //cbx[3].removeAllBaseComboBoxItem();
        // v2_2-49 変更終了
        //CWK2-0218PT2 修正終了

        // エリアリストが存在すれば、画面に表示します。
        if (blockList != null && blockList.size() > 0) {
            //CWK2-0218PT2 修正開始
            //areaCmbBx.addBaseComboBoxItem(new BaseComboBoxItem("", ""));
            if (!areaFlg) {
                areaCmbBx.addBaseComboBoxItem(new BaseComboBoxItem("", ""));
            }
            //CWK2-0218PT2 修正終了
            for (int i = 0; i < blockList.size(); i++) {
                wkMap = (Map)blockList.get(i);
                wkname = wkMap.get(BilDataResBO.SITEN_NM).toString();
                wkcode = wkMap.get(BilDataResBO.SITEN_CD).toString();
                //CWK2-0218PT2 修正開始
                //areaCmbBx.addBaseComboBoxItem(new BaseComboBoxItem(wkname, wkcode));
                if (!areaFlg) {
                    areaCmbBx.addBaseComboBoxItem(new BaseComboBoxItem(wkname, wkcode));
                }
                //CWK2-0218PT2 修正終了
                if (blockCd != null && blockCd.length() > 0 && blockCd.equals(wkcode)) {
                    idx[0] = i + 1;
                }
            }
            areaCmbBx.setSelectedIndex(idx[0]);
        }
        // CW22-7015SI 追加開始
        if (blockList != null && blockList.size() == 1 && srchType.equals("10000")) {
            cmbBxItemChangeStopFlg = false;
            areaCmbBx.setSelectedIndex(1);
            // ビル検索バグ対応修正行
            cmbBxItemChangeStopFlg = true;
            idx[0] = 1;
        }
        // CW22-7015SI 追加終了
        // エリアの選択はあるかどうかチェックします。
        if (idx[0] == 0) {
            // 各部品を不活性にします。
            for (int j = 1; j < cbx.length; j++) {
                cbx[j].setEnabled(false);
            }
            bilNameTxtFld.setEnabled(false);
            bilNameTxtFld.setText("");
            srchBtn.setEnabled(false);

            cmbBxItemChangeStopFlg = false;

            // 確定ボタンの活性制御をします。
            submitBtn.setEnabled(isSubmitBtnEnabled());

            return;
        } else {
            // 各部品を活性化にします。
            for (int j = 1; j < cbx.length; j++) {
                cbx[j].setEnabled(true);
            }
            bilNameTxtFld.setEnabled(true);
            if (bilName != null && bilName.length() > 0) {
                bilNameTxtFld.setText(bilName);
            }
            srchBtn.setEnabled(true);
        }

        // 県域リストは存在すれば、画面に表示します。
        if (preRegList != null && preRegList.size() > 0) {
            //CWK2-0218PT2 修正開始
            //preregiCmbBx.addBaseComboBoxItem(new BaseComboBoxItem("", ""));
            if (!preregiFlg) {
                preregiCmbBx.addBaseComboBoxItem(new BaseComboBoxItem("", ""));
            }
            //CWK2-0218PT2 修正終了
            for (int i = 0; i < preRegList.size(); i++) {
                wkMap = (Map)preRegList.get(i);
                wkname = wkMap.get(BilDataResBO.EIGYO_NM).toString();
                wkcode = wkMap.get(BilDataResBO.EIGYO_CD).toString();
                //CWK2-0218PT2 修正開始
                //preregiCmbBx.addBaseComboBoxItem(new BaseComboBoxItem(wkname, wkcode));
                if (!preregiFlg) {
                    preregiCmbBx.addBaseComboBoxItem(new BaseComboBoxItem(wkname, wkcode));
                }
                //CWK2-0218PT2 修正終了
                // CW22-7015SI 変更行receParameters
                if (preRegCd != null && preRegCd.length() > 0 && preRegCd.equals(wkcode)) {
                    idx[1] = i + 1;
                }
            }
            preregiCmbBx.setSelectedIndex(idx[1]);
        }
        // v2_2-49 追加開始
        if (preRegList != null && preRegList.size() == 1 && !selBlank) {
            preregiCmbBx.setSelectedIndex(1);
        }
        // v2_2-49 追加終了
        // サービスセンタリストは存在すれば、画面に表示します。
        if (servCntList != null && servCntList.size() > 0) {
            //CWK2-0218PT2 修正開始
            //servcntCmbBx.addBaseComboBoxItem(new BaseComboBoxItem("", ""));
            if (!servcntFlg) {
                servcntCmbBx.addBaseComboBoxItem(new BaseComboBoxItem("", ""));
            }
            //CWK2-0218PT2 修正終了
            // CW22-7015Si 追加行
            int selectIndex = 0;
            for (int i = 0; i < servCntList.size(); i++) {
                wkMap = (Map)servCntList.get(i);
                // v2_2-49 変更開始
                //wkname = wkMap.get(BilDataResBO.SC_NM).toString();
                //wkcode = wkMap.get(BilDataResBO.SC_CD).toString();
                if (wkMap.get(BilDataResBO.EIGYO_CD).toString().equals(preRegCd)
                        || "".equals(preRegCd)) {
                    wkname = wkMap.get(BilDataResBO.SC_NM).toString();
                    wkcode = wkMap.get(BilDataResBO.SC_CD).toString();
                    selectIndex++;
                } else {
                    continue;
                }
                // v2_2-49 変更終了
                //CWK2-0218PT2 修正開始
                //servcntCmbBx.addBaseComboBoxItem(new BaseComboBoxItem(wkname, wkcode));
                if (!servcntFlg) {
                    servcntCmbBx.addBaseComboBoxItem(new BaseComboBoxItem(wkname, wkcode));
                }
                //CWK2-0218PT2 修正終了
                if (servCntCd != null && servCntCd.length() > 0 && servCntCd.equals(wkcode)) {
                    // v2_2-49 変更行
                    //idx[2] = i + 1;
                    idx[2] = selectIndex;
                }
            }
            servcntCmbBx.setSelectedIndex(idx[2]);
        }
        // v2_2-49 追加開始
        //if (servCntList != null
                // CW22-7015SI 削除行
                //&&(srchType.equals("00100") || srchType.equals("00200") || srchType.equals("11100")
        //        && servCntList.size() == 1 && !selBlank) {
        if (servcntCmbBx.getItemCount() == 2 && !selBlank) {
            servcntCmbBx.setSelectedIndex(1);
        }
        // v2_2-49 追加終了
        // 資産管理リストは存在すれば、画面に表示します。
        // v2_2-49 削除開始
        //if (mngCompList != null && mngCompList.size() > 0) {
        //    portManageCompCmbBx.addBaseComboBoxItem(new BaseComboBoxItem("", ""));
        //    for (int i = 0; i < mngCompList.size(); i++) {
        //        wkMap = (Map)mngCompList.get(i);
        //        wkname = wkMap.get(BilDataResBO.SISNKAI_NM).toString();
        //        wkcode = wkMap.get(BilDataResBO.SISNKAI_CD).toString();
        //        portManageCompCmbBx.addBaseComboBoxItem(new BaseComboBoxItem(wkname, wkcode));
        //        if (mngCompCd != null && mngCompCd.length() > 0 && mngCompCd.equals(wkcode)) {
        //            idx[3] = i + 1;
        //        }
        //    }
        //    portManageCompCmbBx.setSelectedIndex(idx[3]);
        //}
        // v2_2-49 削除終了
        cmbBxItemChangeStopFlg = false;

        // v2_2-49 追加行
        selBlank = false;

        // 確定ボタンの活性制御をします。
        submitBtn.setEnabled(isSubmitBtnEnabled());
    }

    /**
     * <p>[概 要] 確定ボタンの活性状態を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 確定ボタンの活性状態
     */
    private boolean isSubmitBtnEnabled() {

        // ビューテーブルの判断処理をします。
        BaseTable viewTable = null;
        if (bilSrchViewTable.isVisible()) {
            viewTable = bilSrchViewTable;
        } else {
            viewTable = bilSrchBufferTable;
        }
        // 選択行グループを取得します。
        // IV-V1-2-1 削除行
        //List rowGroupList = viewTable.getSelectedTableRowGroup();
        // IV-V1-2-1 追加行
        int selectedRowCount = viewTable.getSelectedRowCount();
        // 確定ボタンの活性を制御します。
        boolean submitBtnFlg = false;
        // IV-V1-2-1 変更行
        //if (rowGroupList.isEmpty()) {
        if (selectedRowCount == 0) {
            // テーブル選択無の場合
            int selectItemDivision = receParameters.getSelectItemDivision();
            if (selectItemDivision == BilSrchCP.SELECTITEMDIVISION_SC) {
                int selected = servcntCmbBx.getSelectedIndex();
                if (selected > 0) {
                    // 「必須選択項目区分がＳＣ」 且つ 「ＳＣ選択有」の場合です。
                    submitBtnFlg = true;
                }
            }
        } else {
            // テーブル選択有の場合
            submitBtnFlg = true;
        }

        return submitBtnFlg;
    }

    /**
     * <p>[概 要] ダイアログのボタン押下結果を受けます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param answer ボタン押下結果
     */
    public void receiveDialogAnswer(int answer) {
        if (answer == JOptionPane.YES_OPTION && endFlg) {
            closeActionPerformed();
        }
    }

    /**
     * <p>[概 要] 画面終了時に呼ばれます。</p>
     * <p>[詳 細] フレームを破棄します。</p>
     * <p>[備 考] 所有者を使用可能に設定して最前面に移動します。</p>
     */
    public void closeActionPerformed() {

        // 所有者を判定します。
        if (callBack != null) {
            // 所有者を使用可能に設定します。
            ((AbstractFrame) callBack).setEnabled(true);
            // 所有者を最前面に移動します。
            ((AbstractFrame) callBack).toFront();
        }

        // フレームを破棄します。
        dispose();
    }
}

/*
 * $Log: BilSrchCL.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */