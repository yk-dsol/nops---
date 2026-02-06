package jp.co.ntt_f.ops.client.support.support.supportbasic.supportinfolist;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.ItemEvent;
import java.awt.event.ItemListener;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.Iterator;
import java.util.List;
import javax.swing.BorderFactory;
import javax.swing.border.TitledBorder;
import javax.swing.event.PopupMenuEvent;
import javax.swing.event.PopupMenuListener;
// CWK2-0105SP 削除行
//import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
// v4-3-2追加開始
import jp.co.ntt_f.ops.base.util.log.FatalErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.base.util.log.WarningLogHelper;
import jp.co.ntt_f.ops.client.base.control.ClientCommonInfo;
// v4-3-2追加終了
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
import jp.co.ntt_f.ops.client.base.util.ClientUtil;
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
import jp.co.ntt_f.ops.message.cs.support.supportbasic.common.SupportBasicOutputBO;
// v4-3-2追加行
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttf.sso.common.SSOConst;
// CWK2-0105SP 削除行
//import jp.co.ntt_f.ops.message.cs.support.supportbasic.common.SupportInfoReqBO;
// CWK2-0105SP 削除行
//import jp.co.nttcom.parts.io.MessageHandlingHelper;
import com.klg.jclass.table.JCTableEnum;

/**
 * <p>[概 要] 対応情報一覧画面です。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>[履 歴] 2006/04/28 CWK2-0016 SP対応。
 *            2006/05/19 CWK2-0105SP 対応。
 *            2006/06/07 CWK2-0160SI4 対応。
 *            2006/06/21 CWK2-0108PT2 対応。
 *            2006/12/20 v 2_2-50,32 変更。
 *            2008/01/23 v3_2-35 削除。
 *            2009/08/19 v4-3-2 追加。
 *            2009/09/01 v4-3-3 削除。
 *            2009/09/30 CW4-0677SI バグ改修</p>
 * <p>Copyright(c) 2005,2009 NTT FACILITIES. All rights reserved.</p>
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
        order.addOrderComponent(denryokuButton);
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
            headerPanel.setBounds(0, 0, MAX_WIDTH, 73);
            headerPanel.add(getTaiouButton(), null);
            headerPanel.add(getInfoButton(), null);
            headerPanel.add(getDenryokuButton(), null);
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
            infoTable = new BaseSupportInfoListTable(this);
            infoTable.setBounds(12, 74, TABLE_WIDTH, TABLE_HEIGHT);
            infoTable.setSelectionPolicy(JCTableEnum.SELECT_MULTIRANGE);
            infoTable.addMouseListener(new MouseAdapter() {
                public void mouseReleased(MouseEvent mouseevent) {
                    getInfoTable().buttonController();
                }
            });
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
        }
        return infoTable;
    }

    /**
     * <p>[概 要] 情報一覧リストテーブル(バッファ)を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 情報一覧リストテーブル
     */
    protected BaseSupportInfoListTable getBufferInfoTable() {
        if (bufferInfoTable == null) {
            bufferInfoTable = new BaseSupportInfoListTable(this);
            bufferInfoTable.setBounds(12, 74, TABLE_WIDTH, TABLE_HEIGHT);
            bufferInfoTable.setSelectionPolicy(JCTableEnum.SELECT_MULTIRANGE);
            bufferInfoTable.addMouseListener(new MouseAdapter() {
                public void mouseReleased(MouseEvent mouseevent) {
                    getBufferInfoTable().buttonController();
                }
            });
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
            taiouPopupMenu.add(getMakerOpenMenuItem());
            taiouPopupMenu.add(getKansiGaiMenuItem());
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
            taiouButton.setText("     対応     ▼");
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
            infoButton.setText("     情報     ▼");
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
     * オーバーライドし、故障対応サポートメニューアイテムを追加する。</p>
     * <p>[履 歴] v4-3-2 追加。</p>
     * @return 情報ポップアップメニュー
     */
    protected BasePopupMenu getInfoPopupMenu() {
        if (infoPopupMenu == null) {
            // 故障対応サポートメニューアイテムです。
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
     * <p>[概 要] 印刷メニューボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return jp.co.ntt_f.ops.client.base.gui.widgets.BaseButton
     */
    private BaseButton getPrintButton() {
        if (printButton == null) {
            printButton = new BaseButton();
            printButton.setText("     印刷     ▼");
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
        this.setBounds(ClientUtil.getKeepRectangle(FUNCTION_ID, MAX_WIDTH, MAX_HEIGHT));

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
}

/*
 * $Log: SupportInfoListCL.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */