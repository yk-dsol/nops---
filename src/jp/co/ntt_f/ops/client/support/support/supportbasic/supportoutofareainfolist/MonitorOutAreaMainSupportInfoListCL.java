package jp.co.ntt_f.ops.client.support.support.supportbasic.supportoutofareainfolist;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.Iterator;
import java.util.List;
import javax.swing.event.PopupMenuEvent;
import javax.swing.event.PopupMenuListener;
// CWK2-0108SP 削除行
//import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.client.base.gui.adapter.CloseButtonActionAdapter;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseButton;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseFocusTraversalPolicy;
import jp.co.ntt_f.ops.client.base.gui.widgets.BasePanel;
import jp.co.ntt_f.ops.client.base.gui.widgets.BasePopupMenu;
import jp.co.ntt_f.ops.client.base.util.ClientUtil;
import jp.co.ntt_f.ops.client.support.general.sort.sort.SortCondInputCL;
// CWK2-0160SI4 削除行
//import jp.co.ntt_f.ops.client.support.general.sort.sort.SortCondInputCP;
import jp.co.ntt_f.ops.client.support.support.supportbasic.common.AbstractSupportInfoListCL;
import jp.co.ntt_f.ops.client.support.support.supportbasic.common.BaseSupportInfoListTable;
import jp.co.ntt_f.ops.message.cs.support.supportbasic.common.SupportBasicOutputBO;
// CWK2-0108SP 削除行
//import jp.co.ntt_f.ops.message.cs.support.supportbasic.common.SupportInfoReqBO;
// CWK2-0108SP 削除行
//import jp.co.nttcom.parts.io.MessageHandlingHelper;
import com.klg.jclass.table.JCTableEnum;

/**
 * <p>[概 要] 監視対象エリア外重要対応情報一覧画面です。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>[履 歴] 2006/05/19 CWK2-0108SP 対応。
 *            2006/06/07 CWK2-0160SI4 対応。
 *            2006/06/21 CWK2-0108PT2 対応。
 *            2009/09/01 v4-3-3 削除。</p>
 * <p>Copyright(c) 2005,2009 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 馬場 宝伯
 * @author 2006/05/19 西村 正英 CWK2-0108SP 対応
 * @author 2006/06/07 西村 正英 CWK2-0160SI4 対応
 * @author 2006/06/21 西村 正英 CWK2-0108PT2 対応
 * @author 2009/09/01 阿部 雄太 v4-3-3 削除
 */
public final class MonitorOutAreaMainSupportInfoListCL extends AbstractSupportInfoListCL {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: MonitorOutAreaMainSupportInfoListCL.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    // CWK2-0108SP 削除開始
//    /**
//     * メッセージ出力変数です。
//     */
//    private static final MessageHandlingHelper MHH = MessageHandlerUtil
//                    .getMessageHandlingHelper(MonitorOutAreaMainSupportInfoListCL.class);
    // CWK2-0108SP 削除終了

    /**
     * このクラスの唯一のインスタンスです。
     */
    private static MonitorOutAreaMainSupportInfoListCL thisInstance = null;

    /**
     * 監視対象エリア外重要対応情報一覧の機能 ID です。
     */
    // CWK2-0108SP 修正開始
//    private static final String FUNCTION_ID = "F010400";
    public static final String FUNCTION_ID = "F010400";
    // CWK2-0108SP 修正終了

    /**
     * メッセージIDです。
     */
    public static final String MESSAGE_ID = "BF0300";

    /**
     * 機能名に画面名を設定します。
     */
    private static final String FUNCTION_NAME = "監視対象エリア外重要対応情報一覧";

    /**
     * フレームの横幅です。
     */
    private static final int MAX_WIDTH = 1024;

    /**
     * フレームの縦幅です。
     */
    private static final int MAX_HEIGHT = 645;

    /**
     * <p>[概 要] 対応メニューボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return BaseButton 対応メニューボタン
     */
    private BaseButton getTaiouButton() {
        if (taiouButton == null) {
            taiouButton = new BaseButton();
            taiouButton.setText("     対応     ▼");
            taiouButton.setBounds(12, 12, BUTTON_WIDTH, BUTTON_HEIGHT);
            taiouButton.addActionListener(new java.awt.event.ActionListener() {
                public void actionPerformed(java.awt.event.ActionEvent e) {
                    getTaiouPopupMenu();
                    buttonController();
                    taiouPopupMenu.show(getTaiouButton(), 0, getTaiouButton().getHeight());
                }
            });
        }
        return taiouButton;
    }

    /**
     * <p>[概 要] 対応ポップアップメニューを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return jp.co.ntt_f.ops.client.base.gui.widgets.BasePopupMenu
     */
    private BasePopupMenu getTaiouPopupMenu() {
        if (taiouPopupMenu == null) {
            taiouPopupMenu = new BasePopupMenu();
            taiouPopupMenu.add(getTaiouJoukyoMenuItem());
            // v4-3-3 削除行
            //taiouPopupMenu.add(getFdcMenuItem());
            taiouPopupMenu.add(getMakerOpenMenuItem());
            taiouPopupMenu.add(getSearchMenuItem());
            taiouPopupMenu.add(getKijiMenuItem());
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
     * <p>[概 要] 一括設定ダイアログを表示します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    protected void showTeidenDialog() {
        // デシジョンポイントを指定して、記事一括設定ダイアログの表示に必要なコンボ情報を取得します。
        showTeidenDialog();
    }


    /**
     * <p>[概 要] 情報メニューボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return BaseButton 情報メニューボタン
     */
    private BaseButton getInfoButton() {
        if (infoButton == null) {
            infoButton = new BaseButton();
            infoButton.setBounds(153, 12, BUTTON_WIDTH, BUTTON_HEIGHT);
            infoButton.setText("     情報     ▼");
            infoButton.addActionListener(new java.awt.event.ActionListener() {
                public void actionPerformed(java.awt.event.ActionEvent e) {
                    getInfoPopupMenu();
                    infoPopupMenu.show(getInfoButton(), 0, getInfoButton().getHeight());
                }
            });
        }
        return infoButton;
    }

    /**
     * <p>[概 要] 電力会社連絡ボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 電力会社連絡ボタン
     */
    private BaseButton getDenryokuButton() {
        if (denryokuButton == null) {
            denryokuButton = new BaseButton();
            denryokuButton.setText("電力会社連絡");
            denryokuButton.setBounds(294, 12, BUTTON_WIDTH, BUTTON_HEIGHT);
            denryokuButton.addActionListener(new java.awt.event.ActionListener() {
                public void actionPerformed(java.awt.event.ActionEvent e) {
                    // 表示されているテーブルです。
                    BaseSupportInfoListTable viewTable = getViewTable();
                    List checked = viewTable.getCheckBoList();
                    if (checked.size() == 0) {
                        showEPCContactListCL(null);
                    } else {
                        Iterator it = checked.iterator();
                        if (it.hasNext()) {
                            SupportBasicOutputBO supportInfoSearchResultBO = (SupportBasicOutputBO) it.next();
                            showEPCContactListCL(supportInfoSearchResultBO); // 電力会社連絡先一覧画面を起動
                        }
                    }
                }
            });
        }
        return denryokuButton;
    }

    /**
     * <p[概 要] 並べ替えボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return BaseButton 並べ替えボタン
     */
    private BaseButton getSortButton() {
        if (sortButton == null) {
            sortButton = new BaseButton();
            sortButton.setBounds(570, 12, BUTTON_WIDTH, BUTTON_HEIGHT);
            sortButton.setText("並べ替え");
            // CWK2-0108PT2 修正開始
//            final MonitorOutAreaMainSupportInfoListCL parentFrame = this;
            final MonitorOutAreaMainSupportInfoListCL frame = this;
            // CWK2-0108PT2 修正終了
            sortButton.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {
                    // CWK2-0108PT2 修正開始
//                    SortCondInputCL sort = new SortCondInputCL(parentFrame,
//                            SORT_COMBO_ITEMS);
                    SortCondInputCL sort = new SortCondInputCL(frame, SORT_COMBO_ITEMS);
                    // CWK2-0108PT2 修正終了
                    sort.displaySortCondInput();
                }
            });
        }
        return sortButton;
    }

    /**
     * <p>[概 要] 再表示ボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     *
     * @return 再表示ボタン
     */
    private BaseButton getReviewButton() {
        if (reviewButton == null) {
            reviewButton = new BaseButton();
            reviewButton.setBounds(711, 12, BUTTON_WIDTH, BUTTON_HEIGHT);
            reviewButton.setText("再表示");
            reviewButton.addActionListener(new java.awt.event.ActionListener() {
                public void actionPerformed(java.awt.event.ActionEvent e) {
                    doRefreshAction(true);
                }
            });
        }
        return reviewButton;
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
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 外部からのインスタンスの生成を禁止します。</p>
     */
    private MonitorOutAreaMainSupportInfoListCL() {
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
        order.addOrderComponent(denryokuButton);
        // 「並べ替えボタン」をフォーカスオーダーの次に設定します。
        order.addOrderComponent(sortButton);
        // 「再表示ボタン」をフォーカスオーダーの次に設定します。
        order.addOrderComponent(reviewButton);
        // 「閉じるボタン」をフォーカスオーダーの次に設定します。
        order.addOrderComponent(closeButton);

        // フォーカストラヴァーサルポリシーをフレームに設定
        this.setFocusTraversalPolicy(order);
    }

    /**
     * <p>[概 要] このクラスのインスタンスを返します。</p>
     * <p>[詳 細] インスタンスが生成されていない場合、新たにインスタンスを生成して返します。</p>
     * <p>[備 考] このクラスのインスタンスはこのメソッドでのみ取得可能です。</p>
     * @return このクラスのインスタンス
     */
    public static MonitorOutAreaMainSupportInfoListCL getInstance() {

        // インスタンスが作成されていなければ新たに作成する。
        if (thisInstance == null) {
            MonitorOutAreaMainSupportInfoListCL.thisInstance = new MonitorOutAreaMainSupportInfoListCL();
            thisInstance.receiveParameter(null);
        }
        return thisInstance;
    }

    /**
     * <p>[概 要] コンテントペインを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return BasePanel コンテントペイン
     */
    protected BasePanel getMainPanel() {
        if (mainPanel == null) {
            mainPanel = new BasePanel();
            mainPanel.setLayout(null);
            mainPanel.add(getHeaderPanel(), null);
            mainPanel.add(getInfoTable(), null);
            mainPanel.add(getBufferInfoTable(), null);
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
            headerPanel.setBounds(0, 0, MAX_WIDTH, 37);
            headerPanel.add(getTaiouButton(), null);
            headerPanel.add(getInfoButton(), null);
            headerPanel.add(getDenryokuButton(), null);
            headerPanel.add(getSortButton(), null);
            headerPanel.add(getReviewButton(), null);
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
            infoTable = new BaseSupportInfoListTable(this);
            infoTable.setBounds(12, 43, TABLE_WIDTH, TABLE_HEIGHT);
            infoTable.setSelectionPolicy(JCTableEnum.SELECT_MULTIRANGE);
            infoTable.addMouseListener(new MouseAdapter() {
                public void mouseReleased(MouseEvent mouseevent) {
                    getInfoTable().buttonController();
                }
            });
            infoTable.addKeyListener(new KeyAdapter() {
                public void keyReleased(KeyEvent e)  {
                    if (e.getKeyCode() == KeyEvent.VK_ESCAPE) {
                        getInfoTable().buttonController();
                    }
                }
            });
            infoTable.setVisible(true);
        }
        return infoTable;
    }

    /**
     * <p>[概 要] 情報一覧リストテーブルを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 情報一覧リストテーブル
     */
    protected BaseSupportInfoListTable getBufferInfoTable() {
        if (bufferInfoTable == null) {
            bufferInfoTable = new BaseSupportInfoListTable(this);
            bufferInfoTable.setBounds(12, 43, TABLE_WIDTH, TABLE_HEIGHT);
            bufferInfoTable.setSelectionPolicy(JCTableEnum.SELECT_MULTIRANGE);
            bufferInfoTable.addMouseListener(new MouseAdapter() {
                public void mouseReleased(MouseEvent mouseevent) {
                    getBufferInfoTable().buttonController();
                }
            });
            bufferInfoTable.addKeyListener(new KeyAdapter() {
                public void keyReleased(KeyEvent e)  {
                    if (e.getKeyCode() == KeyEvent.VK_ESCAPE) {
                        getBufferInfoTable().buttonController();
                    }
                }
            });
            bufferInfoTable.setVisible(false);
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
            footerPanel.setBounds(0, 560, MAX_WIDTH, 60);
            footerPanel.setLayout(null);
            footerPanel.add(getCloseButton(), null);
        }
        return footerPanel;
    }

    /**
     * <p>[概要]画面終了時に呼ばれます。</p>
     * <p>[詳細]特にありません。</p>
     * <p>[備考]特にありません。</p>
     */
    public void closeActionPerformed() {
        super.closeActionPerformed();
        thisInstance = null;
        dispose();
    }

    /**
     * <p>[概 要] コンポーネントの初期化処理を行ないます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    protected void initializeComponent() {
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
     * <p>[概 要] 初期処理を実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void initialize() {

        // 機能IDを設定
        setFunctionId(FUNCTION_ID);
        setMessageId(MESSAGE_ID);
        // CWK2-0108PT2 削除開始
//        setFunctionName(FUNCTION_NAME);
        // CWK2-0108PT2 削除終了
        setTitle(FUNCTION_NAME);

        this.setContentPane(getMainPanel());

        // 実行時及び商用環境ではコメント解除(実行時及び商用環境用)
        this.setBounds(ClientUtil.getKeepRectangle(FUNCTION_ID, MAX_WIDTH, MAX_HEIGHT));

        // コンポーネントの初期化
        initializeComponent();

        // フォーカストラヴァーサルポリシーの設定
        setFocusControl();

        // CWK2-0108SP 削除開始
//        // 検索モードをセットします。
//        setSearchMode(SupportInfoReqBO.SEARCH_MODE_OUTAREA);
        // CWK2-0108SP 削除終了
    }
}

/*
 * $Log: MonitorOutAreaMainSupportInfoListCL.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */
