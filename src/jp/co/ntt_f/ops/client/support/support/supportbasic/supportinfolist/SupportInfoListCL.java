package jp.co.ntt_f.ops.client.support.support.supportbasic.supportinfolist;

// IV-V1-2-1 追加開始
import java.awt.Color;
import java.awt.Point;
// IV-V1-2-1 追加終了
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.ItemEvent;
import java.awt.event.ItemListener;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
// IV-V1-2-1 追加行
import java.awt.event.MouseListener;
//IV-V1-2-1 削除開始
//import java.util.Iterator;
//import java.util.List;
//IV-V1-2-1 削除終了
import javax.swing.BorderFactory;
// IV-V1-2-1 追加開始
import javax.swing.JScrollBar;
import javax.swing.JScrollPane;
import javax.swing.JViewport;
import javax.swing.ListSelectionModel;
import javax.swing.border.LineBorder;
// IV-V1-2-1 追加終了
import javax.swing.border.TitledBorder;
import javax.swing.event.PopupMenuEvent;
import javax.swing.event.PopupMenuListener;
//IV-V1-2-1 追加行
import javax.swing.table.TableColumn;
// CWK2-0105SP 削除行
//import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
// v4-3-2追加開始
import jp.co.ntt_f.ops.base.util.log.FatalErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.base.util.log.WarningLogHelper;
import jp.co.ntt_f.ops.client.base.control.ClientCommonInfo;
// v4-3-2追加終了
// IV-V1-2-1 追加行
import jp.co.ntt_f.ops.client.base.util.GraphicsUtil;
import jp.co.ntt_f.ops.client.base.gui.adapter.CloseButtonActionAdapter;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseButton;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseComboBox;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseComboBoxItem;
// v4-3-2追加行
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseDialog;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseFocusTraversalPolicy;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseLabel;
import jp.co.ntt_f.ops.client.base.gui.widgets.BasePanel;
import jp.co.ntt_f.ops.client.base.gui.widgets.BasePopupMenu;
// IV-V1-2-1 追加開始
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.BaseTableDataModel;
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.IBaseTableRow;
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.IBaseTableRowGroup;
// IV-V1-2-1 追加終了
import jp.co.ntt_f.ops.client.base.util.ClientUtil;
// IV-V1-2-1 追加行
import jp.co.ntt_f.ops.client.common.constants.BaseColorConstants;
// v4-3-2追加開始
import jp.co.ntt_f.ops.client.common.constants.DialogConstants;
import jp.co.ntt_f.ops.client.common.gui.menu.IExternalSystemUrlCallBack;
// v4-3-2追加終了
import jp.co.ntt_f.ops.client.support.general.menuindicator.menuindicator.MenuIndicatorCL;
import jp.co.ntt_f.ops.client.support.general.sort.sort.SortCondInputCL;
// CWK2-0160SI4 削除行
//import jp.co.ntt_f.ops.client.support.general.sort.sort.SortCondInputCP;
import jp.co.ntt_f.ops.client.support.support.supportbasic.common.AbstractSupportInfoListCL;
import jp.co.ntt_f.ops.client.support.support.supportbasic.common.BaseSupportInfoListTable;
// IV-V1-2-1 削除行
//import jp.co.ntt_f.ops.message.cs.support.supportbasic.common.SupportBasicOutputBO;
// v4-3-2追加行
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttf.sso.common.SSOConst;
// CWK2-0105SP 削除行
//import jp.co.ntt_f.ops.message.cs.support.supportbasic.common.SupportInfoReqBO;
// CWK2-0105SP 削除行
//import jp.co.nttcom.parts.io.MessageHandlingHelper;
// IV-V1-2-1 削除行
//import com.klg.jclass.table.JCTableEnum;

/**
 * <p>[概 要] 対応情報一覧画面です。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] JDK 21.0.8, Raspberry 1.4.1, WebLogic 14.1.2</p>
 * <p>[履 歴] 2006/04/28 CWK2-0016 SP対応。
 *            2006/05/19 CWK2-0105SP 対応。
 *            2006/06/07 CWK2-0160SI4 対応。
 *            2006/06/21 CWK2-0108PT2 対応。
 *            2006/12/20 v 2_2-50,32 変更。
 *            2008/01/23 v3_2-35 削除。
 *            2009/08/19 v4-3-2 追加。
 *            2009/09/01 v4-3-3 削除。
 *            2009/09/30 CW4-0677SI バグ改修
 *            2026/03/05 IV-V1-2-1 削除。</p>
 * <p>Copyright(c) 2005,2027 NTT Anode Energy Corporation. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 平野 学 初版
 * @author 2006/04/28 山中 泉   CWK2-0016 SP対応
 * @author 2006/05/19 西村 正英 CWK2-0105SP 対応
 * @author 2006/06/07 西村 正英 CWK2-0160SI4 対応
 * @author 2006/06/21 西村 正英 CWK2-0108PT2 対応
 * @author 2006/12/20 田中 正晃 v2_2-50,32 対応
 * @author 2008/01/23 阿部 雄太 v3_2-35 削除
 * @author 2009/08/19 阿部 雄太 v4-3-2 追加
 * @author 2009/09/01 阿部 雄太 v4-3-3 削除
 * @author 2009/09/30 阿部 雄太 CW4-0677SI バグ改修
 * @author 2025/03/05 久保田 萌実 IV-V1-2-1 削除
 */
public class SupportInfoListCL extends AbstractSupportInfoListCL
                                     // v4-3-2 追加行
                                     implements IExternalSystemUrlCallBack
                                     {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SupportInfoListCL.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    // CWK2-0105SP 削除開始
//    /**
//     * メッセージ出力変数です。
//     */
//    private static final MessageHandlingHelper MHH
//            = MessageHandlerUtil.getMessageHandlingHelper(SupportInfoListCL.class);
    // CWK2-0105SP 削除終了

    // v4-3-2追加開始
    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH =
        MessageHandlerUtil.getMessageHandlingHelper(SupportInfoListCL.class);
    // v4-3-2追加終了

    /**
     * 機能IDに画面IDを設定します。
     */
    // CWK2-0105SP 修正開始
//    private static final String FUNCTION_ID = "F010300";
    public static final String FUNCTION_ID = "F010300";
    // CWK2-0105SP 修正終了

    /**
     * 機能名に画面名を設定します。
     */
    private static final String FUNCTION_NAME = "対応情報一覧";

    /**
     * メッセージIDです。
     */
    public static final String MESSAGE_ID = "BF0200";

    // v4-3-2追加開始
    /**
     * ＵＲＬ起動処理で失敗した場合のメッセージＩＤです。
     */
    private static final String MESSAGE_ID_URL_ERROR_DIALOG = "CZ00113";

    /**
     * 想定外の例外発生時に出力する異常ログのメッセージＩＤです。
     */
    private static final String MESSAGE_ID_SYSTEM_ERROR_DIALOG = "CZ00102";

    /**
     * ＵＲＬ起動処理で失敗した場合の警告ログのメッセージＩＤです。
     */
    private static final String MESSAGE_ID_URL_WARN_LOG = "LZ00124";

    /**
     * システムエラーの場合に出力する異常ログのメッセージＩＤです。
     */
    private static final String MESSAGE_ID_SYSTEM_ERROR_LOG = "LZ00104";
    // v4-3-2追加終了

    /**
     * フィルター項目グループパネルです。
     */
    private BasePanel filterPanel = null;

    /**
     * 対応状態ラベルです。
     */
    private BaseLabel taiouJoutaiLabel = null;

    /**
     * ＳＣ引継ラベルです。
     */
    private BaseLabel scLabel = null;

    /**
     * フレーム横幅の最大です。
     */
    private static final int MAX_WIDTH = 1024;

    /**
     * フレーム縦幅の最大です。
     */
    private static final int MAX_HEIGHT = 675;
    
    // IV-V1-2-1 追加開始
    /**
     * MULTIRANGEの値です
     */
    public static final int SELECT_MULTIRANGE = 3;

    /**
     * 静止テーブルのカラム幅です
     */ 
    private static final int[] STAY_COLUMN_WIDTH =
      {78, 66, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0};

    /**
     * 可動テーブルのカラム幅です
     */ 
    private static final int[] MOVE_COLUMN_WIDTH =
      {0, 0, 264, 258, 186, 90, 42, 42, 42, 42, 42, 42, 42, 198, 248, 26, 126, 126, 66, 66, 90, 372, 90, 372};
    // IV-V1-2-1 追加終了

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public SupportInfoListCL() {
        super(true);
        initialize();
    }

    /**
     * <p>[概 要] フォーカス移動順序を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    protected void setFocusControl() {
        // フォーカストラヴァーサルポリシーを生成
        BaseFocusTraversalPolicy order = new BaseFocusTraversalPolicy();

        // 「対応メニューボタン」をフォーカスオーダーの次に設定します。
        order.addOrderComponent(taiouButton);
        // 「情報メニューボタン」をフォーカスオーダーの次に設定します。
        order.addOrderComponent(infoButton);
        // 「電力会社連絡ボタン」をフォーカスオーダーの次に設定します。
        // IV-V1-2-3 削除行
        //order.addOrderComponent(denryokuButton);
        // 「印刷ボタン」をフォーカスオーダーの次に設定します。
        order.addOrderComponent(printButton);
        // 「ファイル出力ボタン」をフォーカスオーダーの次に設定します。
        order.addOrderComponent(fileButton);
        // 「並べ替えボタン」をフォーカスオーダーの次に設定します。
        order.addOrderComponent(sortButton);
        // 「再表示ボタン」をフォーカスオーダーの次に設定します。
        order.addOrderComponent(reviewButton);
        // 「対応状態コンボボックス」をフォーカスオーダーの次に設定します。
        order.addOrderComponent(taiouJoutaiComboBox);
        // 「ＳＣ引継コンボボックス」をフォーカスオーダーの次に設定します。
        order.addOrderComponent(scComboBox);
        // 「閉じるボタン」をフォーカスオーダーの次に設定します。
        order.addOrderComponent(closeButton);

        // フォーカストラヴァーサルポリシーをフレームに設定
        setFocusTraversalPolicy(order);
    }

    /**
     * <p>[概 要] ベースパネルを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ベースパネルを返します
     */
    protected BasePanel getMainPanel() {
        if (mainPanel == null) {
            mainPanel = new BasePanel();
            mainPanel.setLayout(null);
            mainPanel.add(getHeaderPanel(), null);
            // IV-V1-2-1 削除開始
            //mainPanel.add(getInfoTable(), null);
            //mainPanel.add(getBufferInfoTable(), null);
            // IV-V1-2-1 削除終了
            // IV-V1-2-1 追加開始
            mainPanel.add(getStayInfoTableHeader(), null);
            //一覧表示用テーブル用のスクロールペインを生成
            // IV-V1-2-1 変更行
            //sPane = new JScrollPane(JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED, JScrollPane.HORIZONTAL_SCROLLBAR_ALWAYS);
            sPane = new JScrollPane(JScrollPane.VERTICAL_SCROLLBAR_ALWAYS, JScrollPane.HORIZONTAL_SCROLLBAR_ALWAYS);
            sPane.setLocation(156, 158);
            sPane.setSize(848, 433);
            sPane.setViewport(new JViewport());
            sPane.getViewport().setBackground(BaseColorConstants.BACK_WIDGETS);
            sPane.setBorder(new LineBorder(Color.BLACK,0));
            sPane.setVisible(true);
  
            //一覧表示用テーブル用のスクロールペインを生成
            staySPane = new JScrollPane(JScrollPane.VERTICAL_SCROLLBAR_NEVER, JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);
            staySPane.setLocation(12, 158);
            staySPane.setSize(144, 416);
            staySPane.setViewport(new JViewport());
            staySPane.getViewport().setBackground(BaseColorConstants.BACK_WIDGETS);
            staySPane.setBorder(new LineBorder(Color.BLACK,0));
            staySPane.setVisible(true);
            staySPane.setWheelScrollingEnabled(true);
  
            //ヘッダーテーブル作成
            getInfoTableHeader();
            getInfoTableHeader().setLocation(12, 74);
             
            //ヘッダーテーブル用のスクロールペインを生成
            JScrollPane sPaneHeader = new JScrollPane(JScrollPane.VERTICAL_SCROLLBAR_NEVER, JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);
            sPaneHeader.setLocation(156, 74);
            sPaneHeader.setSize(831, 84);
            sPaneHeader.setViewportView(infoTableHeader);
            sPaneHeader.getViewport().setBackground(BaseColorConstants.BACK_WIDGETS);
            sPaneHeader.setBorder(new LineBorder(Color.BLACK,0));
            sPaneHeader.setVisible(true);
            mainPanel.add(sPaneHeader,null);
  
            //テーブルを作成
            getBufferInfoTable();
            getInfoTable();
            getStayInfoTable();
             
            sPane.getHorizontalScrollBar().addAdjustmentListener(e->{
              getInfoTableHeader().setLocation(-e.getValue(), getInfoTableHeader().getLocation().y);
            });
            sPane.getVerticalScrollBar().addAdjustmentListener(e->{
              getStayInfoTable().setLocation(getStayInfoTable().getLocation().x, -e.getValue());
            });
            staySPane.addMouseWheelListener(e -> {
                JScrollBar bar = sPane.getVerticalScrollBar();
                int rotation = e.getWheelRotation();
                int incriment = bar.getUnitIncrement(e.getWheelRotation());
                int newValue = bar.getValue() + rotation * incriment * 3;
                int max = bar.getMaximum() - bar.getVisibleAmount();
                newValue = Math.max(0, Math.min(newValue, max));
                bar.setValue(newValue);
            });
            mainPanel.add(sPane,null);
            mainPanel.add(staySPane,null);
            // IV-V1-2-1 追加終了
            mainPanel.add(getFooterPanel(), null);
        }
        return mainPanel;
    }

    /**
     * <p>[概 要] ヘッダーパネルを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ヘッダーパネル
     */
    protected BasePanel getHeaderPanel() {
        if (headerPanel == null) {
            headerPanel = new BasePanel();
            headerPanel.setLayout(null);
            headerPanel.setBounds(0, 0, MAX_WIDTH, 73);
            headerPanel.add(getTaiouButton(), null);
            headerPanel.add(getInfoButton(), null);
            // IV-V1-2-1 削除行
            // headerPanel.add(getDenryokuButton(), null);
            headerPanel.add(getPrintButton(), null);
            headerPanel.add(getFileButton(), null);
            headerPanel.add(getSortButton(), null);
            headerPanel.add(getReviewButton(), null);
            headerPanel.add(getFilterPanel(), null);
        }
        return headerPanel;
    }

    /**
     * <p>[概 要] 情報一覧リストテーブルを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 情報一覧リストテーブル
     */
    protected BaseSupportInfoListTable getInfoTable() {
        if (infoTable == null) {
            // IV-V1-2-1 修正開始
            //infoTable = new BaseSupportInfoListTable(this);
            BaseTableDataModel model = new BaseTableDataModel(); 
            infoTable = new BaseSupportInfoListTable(this, model, MOVE_COLUMN_WIDTH);
            //infoTable.setBounds(12, 74, TABLE_WIDTH, TABLE_HEIGHT);
            infoTable.setBounds(156, 158, TABLE_WIDTH, TABLE_HEIGHT);
            //infoTable.setSelectionPolicy(JCTableEnum.SELECT_MULTIRANGE);
            infoTable.setSelectionMode(ListSelectionModel.MULTIPLE_INTERVAL_SELECTION);
            //infoTable.addMouseListener(new MouseAdapter() {
            //    public void mouseReleased(MouseEvent mouseevent) {
            //        getInfoTable().buttonController();
            //    }
            //});
            infoTable.addMouseListener(tableMouseListener);
            // IV-V1-2-1 修正終了
            infoTable.addKeyListener(new KeyAdapter() {
                public void keyReleased(KeyEvent e)  {
                    // CW4-0677SI 変更開始
                    //if (e.getKeyCode() == KeyEvent.VK_ESCAPE) {
                    //    getInfoTable().buttonController();
                    //}
                    getInfoTable().buttonController();
                    // CW4-0677SI 変更終了
                }
            });
            infoTable.setVisible(true);
            // IV-V1-2-1 追加開始
            //カラムの非表示
            for (int columnNum = 0; columnNum < MOVE_COLUMN_WIDTH.length; columnNum++) {
                if (columnNum <= 1) {
                    TableColumn column = infoTable.getColumnModel().getColumn(columnNum);
                    column.setMinWidth(0);
                    column.setMaxWidth(0);
                    column.setPreferredWidth(0);
                }
            }
            // IV-V1-2-1 追加終了
        }
        return infoTable;
    }

    // IV-V1-2-1 追加開始
    /**
     * <p>[概 要] 情報一覧リスト静止テーブルを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 情報一覧リスト静止テーブル
     */ 
    protected BaseSupportInfoListTable getStayInfoTable() {
        if (stayInfoTable == null) {
            BaseTableDataModel model = new BaseTableDataModel();
            stayInfoTable = new BaseSupportInfoListTable(this,model,STAY_COLUMN_WIDTH);
            stayInfoTable.setBounds(12, 158, STAY_TABLE_WIDTH, TABLE_HEIGHT);
            stayInfoTable.setSelectionMode(ListSelectionModel.MULTIPLE_INTERVAL_SELECTION);
            //stayInfoTable.setBackground(BaseColorConstants.BACK_TABLE_CELL);
             
            stayInfoTable.addMouseListener(tableMouseListener);
            stayInfoTable.addKeyListener(new KeyAdapter() {
                public void keyReleased(KeyEvent e)  {
                  getStayInfoTable().buttonController();
                }
            });
            stayInfoTable.setVisible(true);
            //カラムの非表示
            for(int columnNum = 0; columnNum < STAY_COLUMN_WIDTH.length; columnNum++) {
                if(columnNum >= 2) {
                  TableColumn column = stayInfoTable.getColumnModel().getColumn(columnNum);
                  column.setMinWidth(0);
                  column.setMaxWidth(0);
                  column.setPreferredWidth(0);
                }
            }
        }
        return stayInfoTable;
    }
  
    /**
     * <p>[概 要] 情報一覧リストテーブルヘッダを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 情報一覧リストテーブル
     */ 
    protected BaseSupportInfoListTable getInfoTableHeader() {
        if (infoTableHeader == null) {
            BaseTableDataModel model = new BaseTableDataModel();
            infoTableHeader = new BaseSupportInfoListTable(this,model,MOVE_COLUMN_WIDTH);
            infoTableHeader.createTableHeader(infoTableHeader.getCl().getFunctionId());
            infoTableHeader.setBounds(156, 74, TABLE_WIDTH, TABLE_HEADER_HEIGHT);
            infoTableHeader.setSelectionMode(ListSelectionModel.MULTIPLE_INTERVAL_SELECTION);
            infoTableHeader.setBackground(BaseColorConstants.BACK_TABLE_COLUMN);
            infoTableHeader.setVisible(true);
        }
      //カラムの非表示
        for(int columnNum = 0; columnNum < MOVE_COLUMN_WIDTH.length; columnNum++) {
            if(columnNum <= 1) {
              TableColumn column = infoTableHeader.getColumnModel().getColumn(columnNum);
              column.setMinWidth(0);
              column.setMaxWidth(0);
              column.setPreferredWidth(0);
            }
        }
        return infoTableHeader;
    }
  
    /**
     * <p>[概 要] 情報一覧リスト静止テーブルヘッダを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 情報一覧リストテーブル
     */ 
    protected BaseSupportInfoListTable getStayInfoTableHeader() {
        if (stayInfoTableHeader == null) {
            BaseTableDataModel model = new BaseTableDataModel();
            stayInfoTableHeader = new BaseSupportInfoListTable(this,model,STAY_COLUMN_WIDTH);
            stayInfoTableHeader.createTableHeader(stayInfoTableHeader.getCl().getFunctionId());
            stayInfoTableHeader.setBounds(12, 74, STAY_TABLE_WIDTH, TABLE_HEADER_HEIGHT);
            stayInfoTableHeader.setSelectionMode(ListSelectionModel.MULTIPLE_INTERVAL_SELECTION);
            stayInfoTableHeader.setBackground(BaseColorConstants.BACK_TABLE_COLUMN);
            stayInfoTableHeader.setVisible(true);
            //カラムの非表示
            for(int columnNum = 0; columnNum < STAY_COLUMN_WIDTH.length; columnNum++) {
                if(columnNum >= 2) {
                  TableColumn columnHeader = stayInfoTableHeader.getColumnModel().getColumn(columnNum);
                  columnHeader.setMinWidth(0);
                  columnHeader.setMaxWidth(0);
                  columnHeader.setPreferredWidth(0);
                }
            }
        }
        return stayInfoTableHeader;
    }
    // IV-V1-2-1 追加終了

    /**
     * <p>[概 要] 情報一覧リストテーブル(バッファ)を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 情報一覧リストテーブル
     */
    protected BaseSupportInfoListTable getBufferInfoTable() {
        if (bufferInfoTable == null) {
            // IV-V1-2-1 修正開始 
            //bufferInfoTable = new BaseSupportInfoListTable(this);
            BaseTableDataModel model = new BaseTableDataModel(); 
            bufferInfoTable = new BaseSupportInfoListTable(this, model, MOVE_COLUMN_WIDTH);
            //bufferInfoTable.setBounds(12, 74, TABLE_WIDTH, TABLE_HEIGHT);
            bufferInfoTable.setBounds(156, 158, TABLE_WIDTH, TABLE_HEIGHT);
            // infoTable.setSelectionPolicy(JCTableEnum.SELECT_MULTIRANGE);
            //infoTable.setSelectionPolicy(SELECT_MULTIRANGE);
            bufferInfoTable.setSelectionMode(ListSelectionModel.MULTIPLE_INTERVAL_SELECTION);
            //bufferInfoTable.addMouseListener(new MouseAdapter() {
            //    public void mouseReleased(MouseEvent mouseevent) {
            //        getBufferInfoTable().buttonController();
            //    }
            //});
            bufferInfoTable.addMouseListener(tableMouseListener);
            // IV-V1-2-1 修正終了
            bufferInfoTable.addKeyListener(new KeyAdapter() {
                public void keyReleased(KeyEvent e)  {
                    // CW4-0677SI 変更開始
                    //if (e.getKeyCode() == KeyEvent.VK_ESCAPE) {
                    //    getBufferInfoTable().buttonController();
                    //}
                    getBufferInfoTable().buttonController();
                    // CW4-0677SI 変更終了
                }
            });
            bufferInfoTable.setVisible(false);
            // IV-V1-2-1 追加開始
            //カラムの非表示
            for (int columnNum = 0; columnNum < MOVE_COLUMN_WIDTH.length; columnNum++) {
                if (columnNum <= 1) {
                    TableColumn column = bufferInfoTable.getColumnModel().getColumn(columnNum);
                    column.setMinWidth(0);
                    column.setMaxWidth(0);
                    column.setPreferredWidth(0);
                }
            }
            // IV-V1-2-1 追加終了
        }
        return bufferInfoTable;
    }

    /**
     * <p>[概 要] フッターパネルを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return フッターパネル
     */
    protected BasePanel getFooterPanel() {
        if (footerPanel == null) {
            footerPanel = new BasePanel();
            footerPanel.setBounds(0, 591, MAX_WIDTH, 60);
            footerPanel.setLayout(null);
            footerPanel.add(getCloseButton(), null);
        }
        return footerPanel;
    }

    /**
     * <p>[概 要] 並べ替えボタンを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 並べ替えボタン
     */
    private BaseButton getSortButton() {
        if (sortButton == null) {
            sortButton = new BaseButton("並べ替え");
            sortButton.setBounds(294, 43, BUTTON_WIDTH, BUTTON_HEIGHT);
            // CWK2-0108PT2 修正開始
//            final SupportInfoListCL parentFrame = this;
            final SupportInfoListCL frame = this;
            // CWK2-0108PT2 修正終了
            sortButton.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {
                    // CWK2-0108PT2 修正開始
//                    SortCondInputCL sortFrame = new SortCondInputCL(parentFrame,
//                            SORT_COMBO_ITEMS);
                    SortCondInputCL sortFrame = new SortCondInputCL(frame, SORT_COMBO_ITEMS);
                    // CWK2-0108PT2 修正終了
                    sortFrame.displaySortCondInput();
                }
            });
        }
        return sortButton;
    }

    /**
     * <p>[概 要] 再表示ボタンを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 再表示ボタン
     */
    private BaseButton getReviewButton() {
        if (reviewButton == null) {
            reviewButton = new BaseButton();
            reviewButton.setText("再表示");
            reviewButton.setBounds(435, 43, BUTTON_WIDTH, BUTTON_HEIGHT);
            reviewButton.addActionListener(new java.awt.event.ActionListener() {
                public void actionPerformed(java.awt.event.ActionEvent e) {
                    doRefreshAction(true);
                }
            });
        }
        return reviewButton;
    }

    /**
     * <p>[概 要] フィルター項目パネルを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return フィルターパネル
     */
    private BasePanel getFilterPanel() {
        if (filterPanel == null) {
            filterPanel = new BasePanel();
            filterPanel.setBounds(650, 12, 353, 59);
            filterPanel.setLayout(null);
            filterPanel.setBorder(
                    BorderFactory.createTitledBorder(null, "フィルタ項目",
                    TitledBorder.DEFAULT_JUSTIFICATION,
                    TitledBorder.DEFAULT_POSITION));
            taiouJoutaiLabel = new BaseLabel();
            taiouJoutaiLabel = new BaseLabel();
            scLabel = new BaseLabel();
            taiouJoutaiLabel.setBounds(10, 15, 75, 40);
            taiouJoutaiLabel.setText("対応状態：");
            scLabel.setBounds(195, 15, 80, 40);
            scLabel.setText("ＳＣ引継：");
            filterPanel.add(taiouJoutaiLabel, null);
            filterPanel.add(scLabel, null);
            filterPanel.add(getTaiouJoutaiComboBox(), null);
            filterPanel.add(getScComboBox(), null);
        }
        return filterPanel;
    }

    /**
     * <p>[概 要] 対応状態コンボボックスを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 対応状態コンボボックス
     */
    private BaseComboBox getTaiouJoutaiComboBox() {
        if (taiouJoutaiComboBox == null) {
            taiouJoutaiComboBox = new BaseComboBox();
            taiouJoutaiComboBox.setBounds(75, 22, 90, 25);
            // 空の要素を追加
            taiouJoutaiComboBox.addBaseComboBoxItem(new BaseComboBoxItem("　"));
            taiouJoutaiComboBox.addItemListener(new ItemListener() {
                public void itemStateChanged(ItemEvent e) {
                    if (e.getStateChange() == ItemEvent.SELECTED && invalFlg) {
                        // テーブルを更新
                        filter();
                    }
                }
            });
        }
        return taiouJoutaiComboBox;
    }

    /**
     * <p>[概 要] ＳＣ引継コンボボックスを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return SC引継ぎコンボボックス
     */
    private BaseComboBox getScComboBox() {
        if (scComboBox == null) {
            scComboBox = new BaseComboBox();
            scComboBox.setBounds(260, 22, 75, 25);
            // 空の要素を追加
            scComboBox.addBaseComboBoxItem(new BaseComboBoxItem("　"));
            scComboBox.addItemListener(new ItemListener() {
                public void itemStateChanged(ItemEvent e) {
                    if (e.getStateChange() == ItemEvent.SELECTED  && invalFlg) {
                        // テーブルを更新
                        filter();
                    }
                }
            });
        }
        return scComboBox;
    }

    /**
     * <p>[概要]画面終了時に呼ばれます。</p>
     * <p>[詳細]特にありません。</p>
     * <p>[備考]特にありません。</p>
     */
    public void closeActionPerformed() {
        super.closeActionPerformed();
        MenuIndicatorCL.getInstance().menuReturn(FUNCTION_ID);
        this.dispose();
    }

    /**
     * <p>[概 要] 対応ポップアップメニューを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 対応ポップアップメニュー
     */
    private BasePopupMenu getTaiouPopupMenu() {
        if (taiouPopupMenu == null) {
            taiouPopupMenu = new BasePopupMenu();
            // v2_2-50,32 変更開始
            //taiouPopupMenu.add(getTaiouHakkouMenuItem());
            //taiouPopupMenu.add(getTaiouHenkoMenuItem());
            //taiouPopupMenu.add(getTaiouSakujoMenuItem());
            //taiouPopupMenu.add(getTaiouJoukyoMenuItem());
            //taiouPopupMenu.add(getTaiouKanryouMenuItem());
            // CWK2-0016 SP 追加行
            //taiouPopupMenu.add(getSupportOpcChangeOffMenuItem());
            //taiouPopupMenu.add(getAlarmMenuItem());
            //taiouPopupMenu.add(getFdcMenuItem());
            //taiouPopupMenu.add(getKansiGaiMenuItem());
            //taiouPopupMenu.add(getMakerOpenMenuItem());
            //taiouPopupMenu.add(getSearchMenuItem());
            //taiouPopupMenu.add(getKijiMenuItem());
            taiouPopupMenu.add(getTaiouJoukyoMenuItem());
            taiouPopupMenu.add(getSearchMenuItem());
            taiouPopupMenu.add(getSupportOpcChangeOffMenuItem());
            taiouPopupMenu.add(getTaiouKanryouMenuItem());
            taiouPopupMenu.add(getTaiouHakkouMenuItem());
            taiouPopupMenu.add(getTaiouHenkoMenuItem());
            taiouPopupMenu.add(getTaiouSakujoMenuItem());
            taiouPopupMenu.add(getSCHikitsugiMenuItem());
            // v3_2-35 削除行
            //taiouPopupMenu.add(getAlarmMenuItem());
            // v4-3-3 削除行
            //taiouPopupMenu.add(getFdcMenuItem());
            // IV-V1-2-1 削除開始
            // taiouPopupMenu.add(getMakerOpenMenuItem());
            // taiouPopupMenu.add(getKansiGaiMenuItem());
            // IV-V1-2-1 削除終了
            taiouPopupMenu.add(getKijiMenuItem());
            // v2_2-50,32 変更終了
            taiouPopupMenu.addPopupMenuListener(new PopupMenuListener() {
                public void popupMenuWillBecomeVisible(PopupMenuEvent e) {
                    menuCount++;
                }
                public void popupMenuWillBecomeInvisible(PopupMenuEvent e) {
                    menuCount--;
                }
                public void popupMenuCanceled(PopupMenuEvent e) {
                }
            });
        }
        return taiouPopupMenu;
    }

    /**
     * <p>[概 要] 対応メニューボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 対応メニューボタン
     */
    private BaseButton getTaiouButton() {
        if (taiouButton == null) {
            taiouButton = new BaseButton();
            taiouButton.setText("     対応    ▼");
            taiouButton.setBounds(12, 12, BUTTON_WIDTH, BUTTON_HEIGHT);
            taiouButton.addActionListener(new java.awt.event.ActionListener() {
                public void actionPerformed(java.awt.event.ActionEvent e) {
                    getTaiouPopupMenu();
                    buttonController();
                    taiouPopupMenu.show(getTaiouButton(),
                            0,
                            getTaiouButton().getHeight());
                }
            });
        }
        return taiouButton;
    }

    /**
     * <p>[概 要] 情報メニューボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 情報メニューボタン
     */
    private BaseButton getInfoButton() {
        if (infoButton == null) {
            infoButton = new BaseButton();
            infoButton.setText("     情報    ▼");
            infoButton.setBounds(153, 12, BUTTON_WIDTH, BUTTON_HEIGHT);
            infoButton.addActionListener(new java.awt.event.ActionListener() {
                public void actionPerformed(java.awt.event.ActionEvent e) {
                    getInfoPopupMenu();
                    infoPopupMenu.show(getInfoButton(),
                            0,
                            getInfoButton().getHeight());
                }
            });
        }
        return infoButton;
    }

    /**
     * <p>[概 要] 情報ポップアップメニューを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] AbstractSupportInfoListCLのgetInfoPopupMenu()メソッドを
     * オーバーライドし、代替ユニット検索メニューアイテムを追加する。</p>
     * <p>[履 歴] v4-3-2 追加。</p>
     * @return 情報ポップアップメニュー
     */
    protected BasePopupMenu getInfoPopupMenu() {
        if (infoPopupMenu == null) {
            // 代替ユニットメニューアイテムです。(IV-V1-2-1 故障対応サポート→代替ユニット)
            super.getInfoPopupMenu();
            infoPopupMenu.add(getTrblsupportMenuItem());
        }
        return infoPopupMenu;
    }

    /**
     * <p>[概 要] 電力会社連絡ボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 電力会社連絡ボタン
     */
    // IV-V1-2-1 削除開始
//    private BaseButton getDenryokuButton() {
//        if (denryokuButton == null) {
//            denryokuButton = new BaseButton();
//            denryokuButton.setText("電力会社連絡");
//            denryokuButton.setBounds(294, 12, BUTTON_WIDTH, BUTTON_HEIGHT);
//            denryokuButton.addActionListener(new java.awt.event.ActionListener() {
//                public void actionPerformed(java.awt.event.ActionEvent e) {
//                    // 表示されているテーブルです。
//                    BaseSupportInfoListTable viewTable = getViewTable();
//                    List checked = viewTable.getCheckBoList();
//                    if (checked.size() == 0) {
//                        showEPCContactListCL(null);
//                    } else {
//                        Iterator it = checked.iterator();
//                        if (it.hasNext()) {
//                            SupportBasicOutputBO supportInfoSearchResultBO = (SupportBasicOutputBO) it.next();
//                            showEPCContactListCL(supportInfoSearchResultBO); // 電力会社連絡先一覧画面を起動
//                        }
//                    }
//                }
//            });
//        }
//        return denryokuButton;
//    }
    // IV-V1-2-1 削除終了
    /**
     * <p>[概 要] 印刷メニューボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return jp.co.ntt_f.ops.client.base.gui.widgets.BaseButton
     */
    private BaseButton getPrintButton() {
        if (printButton == null) {
            printButton = new BaseButton();
            printButton.setText("     印刷    ▼");
            printButton.setBounds(12, 43, BUTTON_WIDTH, BUTTON_HEIGHT);
            printButton.addActionListener(new java.awt.event.ActionListener() {
                public void actionPerformed(java.awt.event.ActionEvent e) {
                    getPrintPopupMenu();
                    printPopupMenu.show(getPrintButton(),
                            0,
                            getPrintButton().getHeight());
                }
            });
        }
        return printButton;
    }

    /**
     * <p>[概 要] ファイル出力メニューボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ファイル出力メニューボタン
     */
    private BaseButton getFileButton() {
        if (fileButton == null) {
            fileButton = new BaseButton();
            fileButton.setText(" ファイル出力 ▼");
            fileButton.setBounds(153, 43, BUTTON_WIDTH, BUTTON_HEIGHT);
            fileButton.addActionListener(new java.awt.event.ActionListener() {
                public void actionPerformed(java.awt.event.ActionEvent e) {
                    getFilePopupMenu();
                    filePopupMenu.show(getFileButton(),
                            0,
                            getFileButton().getHeight());
                }
            });
        }
        return fileButton;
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
            closeButton.setLocation(887, 15);
            closeButton.setText("閉じる");
            closeButton.addActionListener(new CloseButtonActionAdapter(this));
        }
        return closeButton;
    }

    /**
     * <p>[概 要] コンポーネントの初期化処理を行ないます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    protected void initializeComponent() {
        scComboBox.setSelectedIndex(0);
        taiouJoutaiComboBox.setSelectedIndex(0);
        chgCheckBoxState();
    }

    /**
     * <p>[概 要] 並べ替え条件入力画面へ譲渡する遷移パラメータ情報を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0160SI4 対応により削除。</p>
     * @return 並べ替え条件入力画面へ譲渡する遷移パラメータ情報
     */
//    public SortCondInputCP getSortCondInputCP() {
//        if (sortCondInputCP == null) {
//            SortCondInputCP defaultSortCondInputCP = new SortCondInputCP();
//
//            return defaultSortCondInputCP;
//        }
//        return sortCondInputCP;
//    }

    /**
     * <p>[概 要] 画面の初期化処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void initialize() {
        setFunctionId(FUNCTION_ID);
        setMessageId(MESSAGE_ID);
        // CWK2-0108PT2 削除開始
//        setFunctionName(FUNCTION_NAME);
        // CWK2-0108PT2 削除終了
        setTitle(FUNCTION_NAME);
        // フレームサイズ指定
        this.setContentPane(getMainPanel());

        // 実行時及び商用環境ではコメント解除(実行時及び商用環境用)
        // IV-V1-2-1 変更行
        // this.setBounds(ClientUtil.getKeepRectangle(FUNCTION_ID, MAX_WIDTH, MAX_HEIGHT));
        this.setBounds(ClientUtil.getKeepRectangle(FUNCTION_ID, MAX_WIDTH + GraphicsUtil.WINDOW_MARGIN_RIGHT + GraphicsUtil.WINDOW_MARGIN_LEFT, MAX_HEIGHT + GraphicsUtil.WINDOW_MARGIN_TOP + GraphicsUtil.WINDOW_MARGIN_BOTTOM));
        // コンポーネントの初期化
        initializeComponent();

        // フォーカストラヴァーサルポリシーの設定
        setFocusControl();

        // CWK2-0105SP 削除開始
//        // 検索モードをセットします。
//        setSearchMode(SupportInfoReqBO.SEARCH_MODE_BASIC);
        // CWK2-0105SP 削除終了

        receiveParameter(null);
    }

    /**
     * <p>[概 要] 外部システムを URL 起動処理から返却されたコードの通知を受けます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴]  2009/08/19 v4-3-2 追加</p>
     * @param code 外部システムを URL 起動処理から返却されたコード
     */
    public void callBackExternalSystemUrlCode(int code) {

        if (code != SSOConst.SSO_MSG_GENERAL_SUCCESS) {

            BaseDialog urldialog = BaseDialog.createDialog(this,
                    this.getTitle(), null,
                    DialogConstants.BUTTON_KIND_OK,
                    DialogConstants.MESSAGE_KIND_ERROR,
                    MESSAGE_ID_URL_ERROR_DIALOG,
                    new String[] {String.valueOf(code)});

            urldialog.showDialog();

            // ログ出力
            WarningLogHelper logHelper = new WarningLogHelper();
            logHelper.setExecutorName(this.getTitle());
            logHelper.setUserId((ClientCommonInfo.getInstance()).getUserId());
            logHelper.setMessageId(MESSAGE_ID_URL_WARN_LOG);
            logHelper.setMessageValues(new String[] {String.valueOf(code)});
            logHelper.writeLog();
        } else {
            if (MHH.isDebug()) {
                MHH.debug("他システム連携機能（Ｗｅｂ起動処理）からの返却値は正常です。返却値：" + code);
            }
        }
    }

    /**
     * <p>[概 要] 外部システムを URL 起動処理の例外の通知を受けます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] このときにログの出力は行っていません。</p>
     * <p>[履 歴]  2009/08/19 v4-3-2 追加</p>
     * @param e 外部システムを URL 起動処理の例外
     */
    public void callBackExternalSystemUrlException(Exception e) {

        BaseDialog urldialog = BaseDialog.createDialog(this,
                this.getTitle(), null,
                DialogConstants.BUTTON_KIND_OK,
                DialogConstants.MESSAGE_KIND_ERROR,
                MESSAGE_ID_SYSTEM_ERROR_DIALOG);
        urldialog.showDialog();
        // ログ出力
        FatalErrorLogHelper logHelper = new FatalErrorLogHelper();
        logHelper.setExecutorName(this.getTitle());
        logHelper.setUserId((ClientCommonInfo.getInstance()).getUserId());
        logHelper.setMessageId(MESSAGE_ID_SYSTEM_ERROR_LOG);
        // Exception を付与
        logHelper.setException(e);
        logHelper.writeLog();
    }

    // IV-V1-2-1 追加開始
    MouseListener tableMouseListener = new MouseAdapter() {

        /**
         * <p>[概 要] クリックのマウスイベント取得です。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @param event マウスイベント
         */ 
        @Override
        public void mouseClicked(MouseEvent event) {
            if (event.getButton() == MouseEvent.BUTTON1) {
                mouseLeftClickActnPerformed(event);
            }
        }
    };

    /**
     * <p>[概 要] 左クリックのマウスイベントです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param e マウスイベント
     */ 
    private void mouseLeftClickActnPerformed(MouseEvent e) {
        if (e.getComponent() instanceof BaseSupportInfoListTable) {
            BaseSupportInfoListTable selectTable = (BaseSupportInfoListTable) e.getSource();
            // マウスのクリックされたX,Y座標からテーブルのセルの行インデックス、列インデックスを取得
            Point pt = e.getPoint();
            int cpRow = selectTable.rowAtPoint(pt);
            int cpColumn = selectTable.columnAtPoint(pt);
            // テーブル外を選択していた場合は処理を終了
            if (ROW_COLUMN_ERROR == cpRow || ROW_COLUMN_ERROR == cpColumn) {
                return;
            }
            if(cpRow < selectTable.getRowCount() && cpRow >= 0 &&
                  cpColumn < selectTable.getColumnCount() && cpColumn >= 0) {
                Object value = selectTable.getValueAt(cpRow, cpColumn);
                if (value instanceof BaseButton) {
                    ((BaseButton) value).doClick();
                }
            }
  
            BaseSupportInfoListTable table;
            for(int i = 0; i <= 2; i++) {
               //選択処理のためのテーブルを取得
                if(i == 0) {
                    table = getInfoTable();
                }else if (i == 1) {
                    table = getBufferInfoTable();
                }else  {
                  table = getStayInfoTable();
                }
                if((!table.equals(null)) && table.getRowCount() >= 1) {
                //テーブルからデータソースを取得
                BaseTableDataModel tableDataModel = (BaseTableDataModel) table.getBaseTableDataModel();
                //マウスでクリックされたテーブル行のインスタンスを取得
                IBaseTableRow tableRow = tableDataModel.getTableRow(cpRow);
                //行が所属する行グループを取得
                IBaseTableRowGroup group = tableRow.getTableRowGroup();
                table.setSelection(group);
                table.setRowSelectionInterval(cpRow, cpRow);
                table.repaint();
                }
            }
            selectTable.buttonController();
        }
    }
    // IV-V1-2-1 追加終了
}

/*
 * $Log: SupportInfoListCL.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */