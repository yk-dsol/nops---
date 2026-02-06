package jp.co.ntt_f.ops.client.monitoring.monitoring.confirmalarm.confirmalarmlist;

import java.awt.BorderLayout;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.Point;
import java.awt.Toolkit;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.ComponentAdapter;
import java.awt.event.ComponentEvent;
import java.awt.event.WindowEvent;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import javax.swing.ImageIcon;
import javax.swing.ListSelectionModel;

import jp.co.ntt_f.ops.base.util.log.FatalErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.client.base.control.ClientCommonInfo;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseLabel;
import jp.co.ntt_f.ops.client.base.gui.widgets.BasePanel;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseScrollPane;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseToggleButton;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseToolBar;
import jp.co.ntt_f.ops.client.base.util.ClientUtil;
import jp.co.ntt_f.ops.client.base.util.FontFactory;
import jp.co.ntt_f.ops.client.common.constants.BaseColorConstants;
import jp.co.ntt_f.ops.client.common.constants.ClientCommonPathConstants;
import jp.co.ntt_f.ops.client.common.constants.DialogConstants;
import jp.co.ntt_f.ops.client.common.constants.ScreenColorConstants;
// II-V1-4 削除行
// import jp.co.ntt_f.ops.client.common.util.misc.JniToolsUtil;
import jp.co.ntt_f.ops.client.monitoring.monitoring.base.AbstractAsyncDialog;
import jp.co.ntt_f.ops.client.monitoring.monitoring.base.AlarmConfirmedEventParameters;
import jp.co.ntt_f.ops.client.monitoring.monitoring.base.AsyncEventParameters;
import jp.co.ntt_f.ops.client.monitoring.monitoring.base.ManyAlrmMskUnLockEventParameters;
import jp.co.ntt_f.ops.client.monitoring.monitoring.base.MonitoringDialog;
import jp.co.ntt_f.ops.client.monitoring.monitoring.base.MonitoringEvent;
import jp.co.ntt_f.ops.client.monitoring.monitoring.base.StateChangeEventParameters;
import jp.co.ntt_f.ops.client.monitoring.monitoring.common.constants.ConfirmAlmUpdFlgConstants;
import jp.co.ntt_f.ops.client.monitoring.monitoring.commonitormanage.commonitormanage.AlarmCacheException;
import jp.co.ntt_f.ops.client.monitoring.monitoring.commonitormanage.commonitormanage.AlarmCacheManager;
import jp.co.ntt_f.ops.client.support.general.menuindicator.menuindicator.MenuIndicatorCL;
import jp.co.ntt_f.ops.client.support.general.sort.framelesssort.ICallBackFramelessSort;
import jp.co.ntt_f.ops.client.support.general.sort.framelesssort.FramelessSortCL;
import jp.co.ntt_f.ops.client.support.general.sort.framelesssort.FramelessSortCP;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 設備監視システム 警報確認一覧機能の画面です。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] JavaSE6, Raspberry 1.3.7</p>
 * <p>[履 歴] 2005/11/15 CWK2-0045 PT 対応。
 *            2006/08/23 CWK2-0087 FC2 対応。
 *            2006/09/06 CWK2-0050 PT3 対応。
 *            2006/12/25 v2_2-02 変更。
 *            2007/03/09 CW22-0138SI 変更。
 *            2007/03/12 CW22-0163SI 変更。
 *            2007/04/12 CW22-0315SI 変更。
 *            2007/11/03 v3_1-23 変更。
 *            2011/02/21 CW42-1273 PT 対応。
 *            2012/04/02 II-V1-4 変更。</p>
 * <p>Copyright(c) 2005,2012 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 服部 真一
 * @author 2006/08/23 鈴木 加奈 CWK2-0087 FC2 メッセージ変更
 * @author 2006/09/06 西村 正英 CWK2-0050 PT3 バグ修正
 * @author 2006/12/25 方 頴慧 v2_2-02 変更
 * @author 2007/03/09 方 頴慧 CW22-0138SI 変更
 * @author 2007/03/12 方 頴慧 CW22-0163SI 変更
 * @author 2007/04/12 方 頴慧 CW22-0315SI 変更
 * @author 2007/11/03 方 頴慧 v3_1-23 変更
 * @author 2011/02/21 宋 正訓 CW42-1273 PT 対応
 * @author 2012/04/02 水野 陽一 II-V1-4 変更
 */
public class ConfirmAlarmListCL extends AbstractAsyncDialog
    implements ICallBackFramelessSort {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: ConfirmAlarmListCL.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * 機能 ID に警報確認一覧の画面ID を設定します。
     *
     */
    public static final String FUNCTION_ID = "A010100";

    /**
     * 機能名に警報確認一覧の画面名を設定します。
     */
    private static final String FUNCTION_NAME = "警報確認一覧";

    /**
     * システムエラーの際に使用するメッセージ ID です。 ( クライアント側 )
     */
    private static final String ID_SYSTEM_ERROR = "CZ00102";

    // CWK2-0087 FC2 追加開始
    /**
     * ログ用のシステムエラーの際に使用するメッセージ ID です。
     */
    private static final String ID_SYSTEM_ERROR_LOG = "LZ00104";
    // CWK2-0087 FC2 追加終了

    /**
     * デバッグログを出力するための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
            .getMessageHandlingHelper(ConfirmAlarmListCL.class);

    /**
     * 並べ替え条件入力画面です。
     */
    private FramelessSortCL sortDialog = null;

    /**
     * 並べ替え条件入力Listです。
     */
    private ArrayList sortOrder = new ArrayList();

    /**
     * 詳細表示中ビル、未確認警報ビルリスト Listです。
     */
    public ArrayList billList = new ArrayList();

    /**
     * 優先されるキーのコードです。
     */
    //v3_1-23 変更行
    //private String[] priorityCode = new String[]{"警報状態","警報種別","ビルランク","警報日時"};
    private String[] priorityCode = new String[]{"ＳＭＪ", "警報状態", "警報種別", "ビルランク", "警報日時"};

    /**
     * 優先されるキーの昇順・降順条件です。
     */
    //v3_1-23 変更行
    //private boolean[] priorityOrder = new boolean[]{true, true, true,true};
    private boolean[] priorityOrder = new boolean[]{true, true, true, true, true};

    /**
     * ダイアログです。
     */
    private MonitoringDialog dialog;

    /**
     * このクラスの唯一のインスタンスです。
     */
    private static ConfirmAlarmListCL thisInstance = null;

    /**
     * 詳細表示中ビル ラベルオブジェクト
     */
    private BaseLabel labelCurrentBillName;

    /**
     *  未確認警報ビルリスト テーブルオブジェクト
     */
    public  ConfirmAlarmListBillTable tblBillList;

    /**
     *  未確認警報ビルリスト 表示用スクロールパネル
     */
    private BaseScrollPane BillInfoScrollPane;

    /**
     *  詳細表示中ビル、未確認警報ビルリスト表示用パネル(レイアウト調整用)
     */
    private BasePanel BillInfoPanel;

    /**
     *  ツールバー オブジェクト
     */
    private BaseToolBar ToolBar;

    /**
     * ソートボタン
     */
    private BaseToggleButton buttonSort;

    /**
     *  ビル数 ラベルオブジェクト
     */
    private BaseLabel labelBillCount;

    /**
     *  警報一覧の幅
     */
    private static final int INITWIDTH = 140;

    /**
     * 表示中詳細画面ID
     */
    private static String  currentBillinfoId = null;
    //v3_1-23 追加開始
    /**
     * 確認警報更新アイコンを表します。
     */
    private static final ImageIcon IMAGE_ICON_EXCL_SP =
        new ImageIcon(ClientCommonPathConstants.IMAGE_PATH
                                + ClientUtil.FILE_SEPARATOR
                                + "excl-sp.gif");
    /**
     * お客様端末確認警報更新アイコンを表します。
     */
    private static final ImageIcon IMAGE_ICON_EXCL =
        new ImageIcon(ClientCommonPathConstants.IMAGE_PATH
                                + ClientUtil.FILE_SEPARATOR
                                + "excl.gif");
    /**
     * 確認警報更新,対応分類付与警報アイコンを表します。
     */
    private static final ImageIcon IMAGE_ICON_EXCL_TEL_ =
        new ImageIcon(ClientCommonPathConstants.IMAGE_PATH
                                + ClientUtil.FILE_SEPARATOR
                                + "excl-tel.gif");
    /**
     * 対応分類付与警報アイコンを表します。
     */
    private static final ImageIcon IMAGE_ICON_SP_TEL =
        new ImageIcon(ClientCommonPathConstants.IMAGE_PATH
                                + ClientUtil.FILE_SEPARATOR
                                + "sp-tel.gif");
    /**
     * お客様端末確認警報更新マーク設定無アイコンを表します。
     */
    private static final ImageIcon IMAGE_ICON_SP =
        new ImageIcon(ClientCommonPathConstants.IMAGE_PATH
                                + ClientUtil.FILE_SEPARATOR
                                + "sp.gif");
    /**
     * お客様端末以外端末確認警報更新マーク,対応分類付与警報
     * マーク設定無しアイコンを表します。
     */
    private static final ImageIcon IMAGE_ICON_SP_SP =
        new ImageIcon(ClientCommonPathConstants.IMAGE_PATH
                                + ClientUtil.FILE_SEPARATOR
                                + "sp-sp.gif");
    /**
     * 端末共通情報です。
     */
    private ClientCommonInfo clientInfo = ClientCommonInfo.getInstance();
    //v3_1-23 追加終了

    /**
     * <p>[概 要] このクラスの唯一のインスタンスを返します。</p>
     * <p>[詳 細] 特に有りません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 唯一のインスタンス
     */
    public synchronized static ConfirmAlarmListCL getInstance() {
        if (thisInstance == null) {
            thisInstance = new ConfirmAlarmListCL();
        }
        return thisInstance;
    }


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private ConfirmAlarmListCL() {

        super();
        //初期処理
        initialize();
        //初期表示を実行
        displayConfirmAlarmListCL();
    }

    /**
     * <p>[概 要] 初期処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void initialize() {

        // 機能IDを設定
        this.setFunctionId(FUNCTION_ID);
        // タイトルを設定
        this.setTitle(FUNCTION_NAME);
        // 位置とサイズを設定
        Dimension dim = Toolkit.getDefaultToolkit().getScreenSize();
        int menuHeight = MenuIndicatorCL.getInstance().getHeight();
        this.setBounds(ClientUtil.getKeepRectangle(
                FUNCTION_ID, INITWIDTH,
                dim.height - 100 - menuHeight,
                dim.width - INITWIDTH, menuHeight));
        //CW22-0163SI 追加開始
        if (MHH.isDebug()) {
            String height = "" + (dim.height - 100 - menuHeight);
            String width = "" + (dim.width - INITWIDTH);
            MHH.debug("警報確認一覧初期処理");
            MHH.debug("引数画面位置とサイズ　：機能ID[" + FUNCTION_ID + "],位置[" + height + "],サイズ[" + width + "]");
            MHH.debug("取得後画面位置とサイズ：機能ID[" + FUNCTION_ID + "],位置とサイズ[" + this.getBounds() + "]");
        }
        //CW22-0163SI 追加終了
        // コンテントペインを設定
        this.getContentPane().add(getToolBar(), java.awt.BorderLayout.NORTH);
        this.getContentPane().add(getBillInfoPanel(), java.awt.BorderLayout.CENTER);
        this.getContentPane().add(getLabelBillCount(), java.awt.BorderLayout.SOUTH);
        //移動位置がメニューインジケータの下
        frameComponentListener fcl = new frameComponentListener();
        this.addComponentListener(fcl);

        this.setResizable(true);
        this.addWindowListener(new java.awt.event.WindowAdapter() {
            public void windowOpened(WindowEvent e) {
                this_windowOpened(e);
            }

            public void windowClosing(WindowEvent e) {
                //画面クローズイベント設定
                setDefaultCloseOperation(DO_NOTHING_ON_CLOSE);
            };
        });

        //ソートリストにソート順を入力
         for (int i = 0; i < priorityCode.length; i++) {
             sortOrder.add(priorityCode[i]);
         }

        //CW42-1273 PT 追加開始
        //監視イベントフックの削除をしないようにフラグを設定する。
        super.setUnregisterMonitoringEventHookFlg(false);
        //CW42-1273 PT 追加終了
    }

    /**
     * <p>[概 要] 画面最前面設定。</p>
     * <p>[詳 細] 何も行いません。</p>
     * <p>[備 考] 特にありません。</p>
     *
     */
    void this_windowOpened(WindowEvent e) {
        // II-V1-4 変更行
        // JniToolsUtil.setAlwaysOnTop(this, true);
        this.setAlwaysOnTop(true);
    }

    /**
     * <p>[概 要] ダイアログのボタン押下結果を受けます。</p>
     * <p>[詳 細] 何も行いません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param answer ボタン押下結果
     */
    public void receiveDialogAnswer(int answer) {

    }

    /**
     * <p>[概 要] ソートボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ソートボタン
     */
    private BaseToggleButton getButtonSort() {

    if (buttonSort == null) {
        buttonSort = new BaseToggleButton();
        buttonSort.setIcon(new ImageIcon(
                ClientCommonPathConstants.IMAGE_PATH
                        + ClientUtil.FILE_SEPARATOR + "sort_sort.gif"));

            buttonSort.setBorderPainted(true);
           buttonSort.setMaximumSize(new Dimension(32, 32));
           buttonSort.addActionListener(new sortIconChangeListener(this));

        }

        return buttonSort;
    }

    /**
     * <p>[概 要] ソートボタンを押下すると呼び出されます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */

    protected class sortIconChangeListener implements ActionListener {

    //ダイアログ
    AbstractAsyncDialog dialog;
    //ダイアログを設定
    sortIconChangeListener(AbstractAsyncDialog newDialog) {
        dialog = newDialog;
    }
    //ソートボタンを押下するを設定
    public void actionPerformed(ActionEvent e) {

        BaseToggleButton btn = (BaseToggleButton)e.getSource();
        //ボタン選択状態
        if (btn.isSelected()) {
                //ソート画面を生成
                if (sortDialog == null) {
                    sortDialog = new FramelessSortCL(dialog, sortOrder);
                }
                Point loc = new Point();
                Dimension dim = Toolkit.getDefaultToolkit().getScreenSize();
                loc = dialog.getLocation(loc);
                //ソート画面の位置を計算
                if (loc.x - sortDialog.getWidth() > 0) {
                    sortDialog.setLocation(loc.x - sortDialog.getSize().width,
                            loc.y + 30);
                } else if (loc.x + dialog.getWidth() + sortDialog.getWidth() <= dim.width) {
                    sortDialog.setLocation(loc.x + dialog.getWidth(),
                            loc.y + 30);

                } else {
                    sortDialog.setLocation(loc.x - sortDialog.getSize().width,
                            loc.y + 30);
                }

                sortDialog.showDialog();

        } else {
                if (sortDialog != null) {
                    sortDialog.closeDialog();
                }
                sortDialog = null;

        }
    }
    }


    /**
     * <p>[概 要] 並べ替え条件入力画面から遷移パラメータ情報を受けます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newframelessSortCP 並べ替え条件入力画面から受け取った遷移パラメータ情報
     * @param flag 並べ替え有無情報
     */
    public void callBackFramelessSort(FramelessSortCP newframelessSortCP, boolean flag) {

        if (sortDialog != null) {
            sortDialog.closeDialog();
        }
        sortDialog = null;
        buttonSort.setSelected(false);

        if (newframelessSortCP.hasChanged() && flag) {

            sortOrder = newframelessSortCP.getCurrentSortOrder();
            for (int i = 0; i < sortOrder.size(); i++) {
                priorityCode[i] = (String) sortOrder.get(i);
            }
        } else {
            return;
        }

        if (MHH.isDebug()) {
            MHH.debug("警報確認一覧ビルリストの並べ替え開始");
        }

        // 警報確認一覧テーブルの並べ替えを非同期で行う為のスレッドを生成
        ConfirmAlarmListTableUpdThread thread = new ConfirmAlarmListTableUpdThread(this,
                                                                                    priorityCode,
                                                                                    priorityOrder,
                                                                                    1);
        thread.start();
    }

    /**
     * <p>[概 要] ツールバーを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ツールバー
     */
    private BaseToolBar getToolBar() {

        if (ToolBar == null) {
            ToolBar = new BaseToolBar();
            ToolBar.add(getButtonSort());
            ToolBar.setFloatable(false);
            ToolBar.setRollover(false);
            ToolBar.setBackground(BaseColorConstants.BACK_WIDGETS);
        }
        return ToolBar;
    }
    /**
     * <p>[概 要] 警報確認一覧ビル情報を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ツールバー
     */
    private BasePanel getBillInfoPanel() {

        if (BillInfoPanel == null) {
            BillInfoPanel = new BasePanel();
            BillInfoPanel.setLayout(new BorderLayout(4, 4));
            BillInfoPanel.add(getLabelCurrentBillName(), BorderLayout.NORTH);
            BillInfoPanel.add(getjScrollPanel(), BorderLayout.CENTER);

        }
        return BillInfoPanel;
    }

    /**
     * <p>[概 要] ビル数ラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビル数ラベル
     */
    private BaseLabel getLabelBillCount() {

        if (labelBillCount == null) {
            labelBillCount = new BaseLabel();
            labelBillCount.setPreferredSize(new Dimension(123, 22));
        }
        return labelBillCount;
    }

    /**
     * <p>[概 要] ビル数設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param billListCnt ビル数
     */
    private void setBillCount(int billListCnt) {

        labelBillCount.setText("ビル数 :" + billListCnt);
    }

    /**
     * <p>[概 要] 詳細表示中ビルラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 詳細表示中ビルラベル
     */
    private BaseLabel getLabelCurrentBillName() {

        if (labelCurrentBillName == null) {

            labelCurrentBillName = new BaseLabel();
            labelCurrentBillName.setOpaque(true);
            labelCurrentBillName.setBorder(javax.swing.BorderFactory.createEtchedBorder(javax.swing.border.EtchedBorder.RAISED));
            labelCurrentBillName.setPreferredSize(new Dimension(123, 22));
        }
        return labelCurrentBillName;
    }

    /**
     * <p>[概 要] 詳細表示中ビルラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newAlarmInfo 該当ビル警報情報
     */
    public void setCurrentBill(ConfirmAlarmListAlarmInfo newAlarmInfo) {

        if (newAlarmInfo != null) {

            setCurrentBillId(newAlarmInfo.getBillId());
            //v3_1-23 変更開始
            //labelCurrentBillName.setText(newAlarmInfo.getBillRk()
            //        + newAlarmInfo.getBillNm());
            if (newAlarmInfo.getConfirmUpdFlg() == ConfirmAlmUpdFlgConstants.UPDATE_FLG) {
                if (newAlarmInfo.getTaiouKindCnt() > 0) {
                    //更新マーク、対応分類マーク設定有
                    labelCurrentBillName.setIcon(IMAGE_ICON_EXCL_TEL_);
                } else {
                    if (clientInfo.isCustomerUser()) {
                        //お客様端末更新マーク設定有
                        labelCurrentBillName.setIcon(IMAGE_ICON_EXCL);
                    } else {
                        //お客様端末以外端末更新マーク設定有
                        labelCurrentBillName.setIcon(IMAGE_ICON_EXCL_SP);
                    }
                }

            } else {
                if (newAlarmInfo.getTaiouKindCnt() > 0) {
                    //対応分類マーク設定有
                    labelCurrentBillName.setIcon(IMAGE_ICON_SP_TEL);
                } else {
                    // お客様端末
                    if (clientInfo.isCustomerUser()) {
                        // 更新マーク設定無
                        labelCurrentBillName.setIcon(IMAGE_ICON_SP);
                    } else {
                        // お客様端末以外更新マーク、対応分類マーク設定無
                        labelCurrentBillName.setIcon(IMAGE_ICON_SP_SP);
                    }
                }
            }
            labelCurrentBillName.setText(newAlarmInfo.getBillRk()
                    + newAlarmInfo.getBillNm());
            //v3_1-23 変更終了
            switch (newAlarmInfo.getColorCd())  {

            case ConfirmAlarmListConstants.SMJ_BUIL:
                labelCurrentBillName
                        .setForeground(ScreenColorConstants.CHAR_SMJ_BUIL);
                labelCurrentBillName
                        .setBackground(ScreenColorConstants.BACK_SMJ_BUIL);
                labelCurrentBillName.setFont(FontFactory.getDefaultBoldFont());
                break;
            case ConfirmAlarmListConstants.MJ_BUIL :
                labelCurrentBillName
                        .setForeground(ScreenColorConstants.CHAR_MJ_BUIL);
                labelCurrentBillName
                        .setBackground(ScreenColorConstants.BACK_MJ_BUIL);
                labelCurrentBillName.setFont(FontFactory.getDefaultPlainFont());
                break;
            case ConfirmAlarmListConstants.COMM_TRBL_BUIL :
                labelCurrentBillName
                        .setForeground(ScreenColorConstants.CHAR_COMM_TRBL_BUIL);
                labelCurrentBillName
                        .setBackground(ScreenColorConstants.BACK_COMM_TRBL_BUIL);
                labelCurrentBillName.setFont(FontFactory.getDefaultPlainFont());
                break;
            case ConfirmAlarmListConstants.MN_BUIL :
                labelCurrentBillName
                        .setForeground(ScreenColorConstants.CHAR_MN_BUIL);
                labelCurrentBillName
                        .setBackground(ScreenColorConstants.BACK_MN_BUIL);
                labelCurrentBillName.setFont(FontFactory.getDefaultPlainFont());
                break;
            case ConfirmAlarmListConstants.ST_BUIL :
                labelCurrentBillName
                        .setForeground(ScreenColorConstants.CHAR_ST_BUIL);
                labelCurrentBillName
                        .setBackground(ScreenColorConstants.BACK_ST_BUIL);
                labelCurrentBillName.setFont(FontFactory.getDefaultPlainFont());
                break;
            case ConfirmAlarmListConstants.SMJ_BUIL_REST :
                labelCurrentBillName
                        .setForeground(ScreenColorConstants.CHAR_SMJ_BUIL_REST);
                labelCurrentBillName
                        .setBackground(ScreenColorConstants.BACK_SMJ_BUIL_REST);
                labelCurrentBillName.setFont(FontFactory.getDefaultPlainFont());
                break;
            case ConfirmAlarmListConstants.MJ_BUIL_REST :
                labelCurrentBillName
                        .setForeground(ScreenColorConstants.CHAR_MJ_BUIL_REST);
                labelCurrentBillName
                        .setBackground(ScreenColorConstants.BACK_MJ_BUIL_REST);
                labelCurrentBillName.setFont(FontFactory.getDefaultPlainFont());
                break;
            case ConfirmAlarmListConstants.COMM_TRBL_BUIL_REST :
                labelCurrentBillName
                        .setForeground(ScreenColorConstants.CHAR_COMM_TRBL_BUIL_REST);
                labelCurrentBillName
                        .setBackground(ScreenColorConstants.BACK_COMM_TRBL_BUIL_REST);
                labelCurrentBillName.setFont(FontFactory.getDefaultPlainFont());
                break;
            case ConfirmAlarmListConstants.MN_BUIL_REST :
                labelCurrentBillName
                        .setForeground(ScreenColorConstants.CHAR_MN_BUIL_REST);
                labelCurrentBillName
                        .setBackground(ScreenColorConstants.BACK_MN_BUIL_REST);
                labelCurrentBillName.setFont(FontFactory.getDefaultPlainFont());
                break;
            case ConfirmAlarmListConstants.ST_BUIL_REST :
                labelCurrentBillName
                        .setForeground(ScreenColorConstants.CHAR_ST_BUIL_REST);
                labelCurrentBillName
                        .setBackground(ScreenColorConstants.BACK_ST_BUIL_REST);
                labelCurrentBillName.setFont(FontFactory.getDefaultPlainFont());
                break;
            default:
                break;

            }
            //ツールチップ文字列を設定
            labelCurrentBillName.setToolTipText(tblBillList.createBilToolTip(newAlarmInfo.getBillNm()
                    + "（" + newAlarmInfo.getBillKnm() + "）"
                    + newAlarmInfo.getKSisnkaiNm()));

        }

    }

    /**
     * <p>[概 要] 詳細表示中ビルIdを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 詳細表示中ビルラベル
     */
    public String getCurrentBillId() {

      return currentBillinfoId;
    }

    /**
     * <p>[概 要] 詳細表示中ビルIdを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBillinfoId 詳細表示中ビルId
     */
    private void setCurrentBillId(String newBillinfoId) {
    //CW22-0138SI 変更開始
    //if (newBillinfoId != null){
    //    currentBillinfoId  = newBillinfoId;
    //}
        currentBillinfoId  = newBillinfoId;
    //CW22-0138SI 変更終了
    }

    /**
     * <p>[概 要] 未確認警報ビルリストテーブルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 未確認警報ビルリストテーブル
     */
    private BaseScrollPane getjScrollPanel() {
        if (BillInfoScrollPane == null) {

            BillInfoScrollPane = new BaseScrollPane(
                    javax.swing.ScrollPaneConstants.VERTICAL_SCROLLBAR_ALWAYS,
                    javax.swing.ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER){
                    //カラム・ヘッダを消すためにメソッドをオーバライドする
                        public void setColumnHeaderView (Component view){

                        }
                    };
            BillInfoScrollPane.setViewportView(getTblBillList());
            BillInfoScrollPane.setBackground(BaseColorConstants.BACK_WIDGETS);

        }
        return BillInfoScrollPane;
    }
    /**
     * <p>[概 要] 未確認警報ビルリストテーブルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 未確認警報ビルリストテーブル
     */
    private ConfirmAlarmListBillTable getTblBillList() {
       if (tblBillList == null) {
            tblBillList = new ConfirmAlarmListBillTable();
            tblBillList.setFocusable(false);
            tblBillList.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
      }
        return tblBillList;
    }

    /**
     * <p>[概 要] 警報確認一覧テーブルを更新します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public void updSrcListTable() {

        //CW22-0138SI追加開始
        String tmpCurrentBillId = this.getCurrentBillId();

        // 詳細表示中ビルが全ビルリストへ含まれているかを示す。
        boolean flag = false;

        if (tmpCurrentBillId != null) {
            for (int i = 0; i < billList.size(); i++) {
                // 全ビルリストに詳細表示中ビルが含まれていた場合
                if (tmpCurrentBillId
                        .equals(((ConfirmAlarmListAlarmInfo) billList.get(i))
                                .getBillId())) {
                    flag = true;
                    break;
                }

            }
            if (!flag) {
                //詳細中ビル初期化
                labelCurrentBillName.setText(" ");
                labelCurrentBillName.setBackground(BaseColorConstants.BACK_WIDGETS);
                //v3_1-23 追加開始
                labelCurrentBillName.setIcon(new ImageIcon(""));
                //v3_1-23 追加終了
                currentBillinfoId = null;
            }
        }
        //CW22-0138SI追加終了

       //ビルリスト更新
       unconfirmAlarmBillList();
       //ビル数の更新
       setBillCount(billList.size());
       //警報確認一覧表示非表示設定
       setConfirmAlarmListVisible();

    }
   /**
    * <p>[概 要] 警報確認一覧 表示非表示設定。</p>
    * <p>[詳 細] 特にありません。</p>
    * <p>[備 考] 特にありません。</p>
    */
    private void setConfirmAlarmListVisible() {

        // 警報確認一覧 表示判定
        if (billList != null && billList.size() > 0) {
            //CW22-0315SI変更開始
            //this.setVisible(true);
            //既に表示中場合、何にもしない。
            if (!this.isVisible()) {

                this.setVisible(true);
            }
            //CW22-0315SI変更終了
        } else {

            //画面位置とサイズ設定
            //CW22-0163SI変更開始
            if (this.isVisible()) {
                ClientUtil.setKeepRectangle(this.getFunctionId(), this.getBounds());
                if (MHH.isDebug()) {
                    MHH.debug("警報確認一覧表示非表示設定処理");
                    MHH.debug("画面位置とサイズ設定：機能ID[" + this.getFunctionId() + "],位置とサイズ[" + this.getBounds() + "]");
                }
            }
            //CW22-0163SI変更終了
            this.setVisible(false);
            //ソート画面の設定
            if (sortDialog != null) {
                sortDialog.closeDialog();
                buttonSort.setSelected(false);
            }
            sortDialog = null;
        }
    }

    /**
     * <p>[概 要] 警報確認一覧機能の初期表示を実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public void displayConfirmAlarmListCL() {

        if (MHH.isDebug()) {
            MHH.debug("警報確認一覧画面：初期表示開始");
        }

        // 警報キャッシュへ初期読み込みを行うスレッドを生成
        ConfirmAlarmListFrameInitThread thread = new ConfirmAlarmListFrameInitThread(this);
        // 警報キャッシュへ初期読み込みを行うスレッドを開始
        thread.start();
    }


    /**
     * <p>[概 要] 発生した複数の監視イベントの通知を受けます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param event 監視イベント
     */
    protected void monitoringEventDispatched(MonitoringEvent[] event) {

        for (int i = 0; i < event.length; i++) {

            monitoringEventDispatched(event[i]);
        }
    }

    /**
     * <p>[概 要] 監視情報管理よりメッセージ受信通知を受けます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param event 監視情報管理から送られてくる非同期警報
     */
    public void monitoringEventDispatched(MonitoringEvent event) {

        try {

            if (MHH.isDebug()) {
                MHH.debug("警報確認一覧画面：監視情報管理よりメッセージ受信通知");
            }

            if (MHH.isDebug()) {

                // 負荷調査
                MHH.debug("start : " + System.currentTimeMillis());
            }

            // イベントIDを判定
            switch (event.getId()) {
            // イベントIDが初期ロード情報表示通知の場合
            case MonitoringEvent.INITIAL_LOAD_DISP:

                evtInitializeLoad();
                return;
            // イベントIDが非同期警報受信通知の場合
            case MonitoringEvent.ASYNC_ALARM:
            // イベントIDが状態変化受信通知の場合
            case MonitoringEvent.STATE_CHANGE_ALARM:
            // イベントIDが警報確認通知の場合
            case MonitoringEvent.ALARM_CONFIRMED:
            // イベントIDが多発マスク解除通知の場合
            case MonitoringEvent.MASK_OFF:

                evtHidokiAlarm(event.getEventParameters());
                break;
            //v2_2-02 変更開始
            // イベントIDが特定作業中フラグ更新通知の場合
            //case MonitoringEvent.TOKUTEI_FLG_UPDATE:
            //
            //    // 特定作業中フラグ更新通知
            //    evtUpdTokutei((TokuteiFlgEventParameters) event.getEventParameters());
            //    break;
            //v2_2-02 変更終了
            default:
                break;
            }

            // コンポーネントの再描画
            repaint();

        } catch (AlarmCacheException e) {

            // 例外が存在しない場合及びインスタンスが InterruptedException 以外の場合
            if (!(e.getCause() != null && e.getCause() instanceof InterruptedException)) {

                // システム異常ログを出力
                // CWK2-0087 FC2 修正行
                //writeFatalErroLog(ID_SYSTEM_ERROR, e);
                writeFatalErroLog(ID_SYSTEM_ERROR_LOG, e);

                // エラーダイアログを表示
                showErrorDialog(ID_SYSTEM_ERROR);
            }
        }

        if (MHH.isDebug()) {

            // 負荷調査
            MHH.debug("end : " + System.currentTimeMillis());
        }
    }



    /**
     * <p>[概 要] 初期ロードイベントが発生した場合に呼ばれます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void evtInitializeLoad() {

        if (MHH.isDebug()) {
            MHH.debug("警報確認一覧画面：初期ロードイベント開始");
        }

        //v2_2-02 変更開始
        // 初期表示処理を実行し、メモリから再度データを取得
        //ConfirmAlarmListTableUpdThread thread = new ConfirmAlarmListTableUpdThread(this,
        //                                                                           priorityCode,
        //                                                                           priorityOrder,
        //                                                                           true);
        ConfirmAlarmListTableUpdThread thread = new ConfirmAlarmListTableUpdThread(this,
                                                                                    priorityCode,
                                                                                    priorityOrder,
                                                                                    0);
        //v2_2-02 変更終了
        thread.start();
    }
    /**
     * <p>[概 要] 詳細画面からイベントが発生した場合に呼ばれます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBillId 詳細中ビルID
     */
    public  void displayConfirmAlarmListDetailNM(String newBillId) {

        if (MHH.isDebug()) {
            MHH.debug("警報確認一覧画面：詳細からイベント開始");
        }

        // 詳細ビル表示処理を実行し、メモリから再度データを取得
        ConfirmAlarmListTableUpdThread thread = new ConfirmAlarmListTableUpdThread(this,
                                                                                    newBillId,
                                                                                    priorityCode,
                                                                                    priorityOrder,
                                                                                    3);
        thread.start();
    }

    /**
     * <p>[概 要] 非同期警報・状態変化警報・警報確認通知・多発マスク解除
     *            受信イベントが発生した場合に呼ばれます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param readHelper 警報キャッシュを参照する際に使用するヘルパーオブジェクト
     * @throws AlarmCacheException 警報キャッシュの I/O に失敗したことを示す例外
     */
    private void evtHidokiAlarm(Object readHelper) throws AlarmCacheException {

        if (MHH.isDebug()) {
            MHH.debug("警報確認一覧画面：非同期警報・状態変化警報・警報確認通知・多発マスク解除受信イベント開始");
        }
        // 警報確認一覧機能で使用する警報情報リスト
        List alarmInfoList = null;

        // 警報確認一覧機能で使用する警報キャッシュの参照処理のオブジェクトを生成
        ConfirmAlarmListCacheReader reader = new ConfirmAlarmListCacheReader();
        // 警報キャッシュマネージャを取得
        AlarmCacheManager manager = AlarmCacheManager.getInstance();
        // 警報キャッシュの参照処理を実行
        alarmInfoList = (List) manager.readCache(reader, readHelper);

        // イベントパラメータ情報のビルＩＤ
        String billId = null;

        // パラメータ情報が非同期警報受信通知イベントの場合
        if (readHelper instanceof AsyncEventParameters) {

            billId = ((AsyncEventParameters)readHelper).getBillId();
        // パラメータ情報が状態変化警報受信通知イベントの場合
        } else if (readHelper instanceof StateChangeEventParameters) {

            billId = ((StateChangeEventParameters)readHelper).getBillId();
        // パラメータ情報が警報確認通知イベントの場合
        } else if (readHelper instanceof AlarmConfirmedEventParameters) {

            billId = ((AlarmConfirmedEventParameters)readHelper).getBillId();
        // パラメータ情報が多発マスク解除イベントの場合
        } else if (readHelper instanceof ManyAlrmMskUnLockEventParameters) {

            billId = ((ManyAlrmMskUnLockEventParameters)readHelper).getBillId();
        }

        if (billId != null) {

            // データが取得できない場合
            if (alarmInfoList == null || alarmInfoList.isEmpty()) {

                // 行グループを削除
                deleteBillList(billId);
            } else {

                // 行グループを追加・更新
                updateBillList(alarmInfoList, billId);
            }
        }
    }

    /**
     * <p>[概 要] イベント取得データを行グループと比較し更新・追加をします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] データの更新または追加の比較です。</p>
     * @param alarmInfoList 警報情報リスト
     * @param billId イベントパラメータのビルＩＤ
     */
    private void updateBillList(List alarmInfoList, String billId) {


        // 警報情報を検索
        for (int alarmloop = 0; alarmloop < alarmInfoList.size(); alarmloop++) {

            // 追加・更新フラグ 「true：更新」「false：追加」
            boolean addUpdFlg = false;

            // 行グループリストを検索し更新
            for (int rowloop = 0; rowloop < billList.size(); rowloop++) {

                // 行グループを取得

                ConfirmAlarmListAlarmInfo row = (ConfirmAlarmListAlarmInfo) billList.get(rowloop);


                // 非同期警報のビルＩＤがテーブル側に存在すれば「更新」なければ「追加」
                if (billId.equals(row.getBillId())) {

                    // テーブルデータの更新
                   billList.set(rowloop, alarmInfoList.get(alarmloop));


                    // 追加・更新フラグを更新に設定
                    addUpdFlg = true;
                    break;
                }
            }
            // 追加・更新フラグが追加の場合
            // テーブルのビルIDと非同期イベントで取得したビルDが一致しなかった場合
            if (!addUpdFlg) {

                if (MHH.isDebug()) {
                    MHH.debug("警報確認一覧：テーブル並べ替え追加開始");
                }

               // 警報情報より行グループを作成

                    billList.add(alarmInfoList.get(alarmloop));


                if (MHH.isDebug()) {
                    MHH.debug("警報確認一覧：テーブル並べ替え追加終了");
                }

            }
        }
        //並べ替え処理を実行
        Collections.sort(billList,
             new ConfirmAlarmListComparator(priorityCode, priorityOrder));
        //ビルテーブルデータの更新
        unconfirmAlarmBillList();
        //ビル数の更新
        setBillCount(billList.size());
        //警報確認一覧表示非表示設定
        setConfirmAlarmListVisible();

    }

    /**
     * <p>[概 要] イベント取得データを行グループと比較し削除します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] データの削除または変更なしの比較です。</p>
     * @param billId イベントパラメータのビルＩＤ
     */
     private void deleteBillList(String billId) {

         // 警報情報を検索
         for (int rowloop = 0; rowloop < billList.size(); rowloop++) {

             final ConfirmAlarmListAlarmInfo row = (ConfirmAlarmListAlarmInfo) billList.get(rowloop);

             if (billId.equals(row.getBillId())) {
                 billList.remove(rowloop);
                 //CW22-0138SI追加開始
                 if (billId.equals(this.getCurrentBillId())) {
                     labelCurrentBillName.setText(" ");
                     labelCurrentBillName.setBackground(BaseColorConstants.BACK_WIDGETS);
                     //v3_1-23 追加開始
                     labelCurrentBillName.setIcon(new ImageIcon(""));
                     //v3_1-23 追加終了
                     currentBillinfoId = null;
                 }
                 //CW22-0138SI追加終了

                 break;
             }
         }
         unconfirmAlarmBillList();
        //ビル数の更新
        setBillCount(billList.size());
        //警報確認一覧表示非表示設定
        setConfirmAlarmListVisible();
     }

     /**
      * <p>[概 要] 警報一覧画面未確認ビルList更新。</p>
      * <p>[詳 細] 特にありません。</p>
      * <p>[備 考] 特にありません。</p>
      */
     private void unconfirmAlarmBillList() {

        String tmpCurrentBillId = this.getCurrentBillId();

        List tmpList = new ArrayList(billList);

        if (tmpCurrentBillId != null) {
            for (int i = 0; i < billList.size(); i++) {
                if (tmpCurrentBillId
                        .equals(((ConfirmAlarmListAlarmInfo) billList.get(i))
                                .getBillId())) {
                    //詳細表示のビル設定
                    this.setCurrentBill((ConfirmAlarmListAlarmInfo) billList
                            .get(i));
                    //詳細表示中のビル削除
                        tmpList.remove(i);
                        //CW22-0138SI削除開始
                        //tblBillList.updateBillListTable(tmpList);
                        //CW22-0138SI削除終了
                    }
                }
         }
        //CW22-0138SI変更開始
        tblBillList.updateBillListTable(tmpList);
        //CW22-0138SI変更終了
    }
    /**
     * <p>
     * [概 要] エラーダイアログを表示します。 </p>
     * <p> [詳 細] 特にありません。 </p>
     * <p> [備 考] 特にありません。</p>
     * @param messageId メッセージ ID
     */
    private void showErrorDialog(String messageId) {

         //エラーダイアログを表示
        dialog = MonitoringDialog.createDialog(this,
                                               FUNCTION_NAME,
                                               null,
                                               DialogConstants.BUTTON_KIND_OK,
                                               DialogConstants.MESSAGE_KIND_ERROR,
                                               messageId);


        // エラーダイアログを表示
        dialog.setVisible(true);

    }

    /**
     * <p>[概 要] システム異常ログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param messageId メッセージ ID
     * @param exception 例外
     */
    private void writeFatalErroLog(String messageId, Exception exception) {

        // システム異常ログを出力
        FatalErrorLogHelper logHelper = new FatalErrorLogHelper();
        logHelper.setExecutorName(FUNCTION_NAME);
        logHelper.setUserId((ClientCommonInfo.getInstance()).getUserId());
        logHelper.setMessageId(messageId);
        logHelper.setException(exception);
        logHelper.writeLog();
    }

    /**
     * <p>[概 要] 現在の優先されるキーのコードです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 優先されるキーのコード
     */
    public String[] getPriorityCode() {
        return this.priorityCode;
    }

    /**
     * <p>[概 要] ダイアログのボタンを押下すると呼び出されます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 親フレームに押下結果を返してダイアログを破棄します。</p>
     * @param e アクションイベント
     */
    protected void buttonActionPerformed(ActionEvent e) {

    }

    /**
     * <p>[概 要] ダイアログ終了時に呼ばれます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param e ウインドウイベント
     */
    protected void closeActionPerformed(WindowEvent e) {

    }

    /**
     * <p>[概 要] 内部クラス 移動したの位置設定。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    class frameComponentListener extends ComponentAdapter {

        public void componentMoved(ComponentEvent e) {
            MenuIndicatorCL cl = MenuIndicatorCL.getInstance();
            // 移動したフレームの位置がメニューインジケータの領域に重なっている場合
            if (e.getComponent().getY() < cl.getDefaultHeight()) {
                // フレームをメニューインジケータの領域外に移動
                e.getComponent().setLocation(e.getComponent().getX(), cl.getDefaultHeight());
            }

            Dimension dim = Toolkit.getDefaultToolkit().getScreenSize();

            //移動したソート画面の位置設定

            if (sortDialog != null) {

                //ソート画面の位置を計算
                if (e.getComponent().getX() - sortDialog.getWidth() > 0 && e.getComponent().getX()-sortDialog.getX() >0) {
                    sortDialog.setLocation(e.getComponent().getX()
                            - sortDialog.getWidth(),
                            e.getComponent().getY() + 30);

                } else if (e.getComponent().getX()
                        + e.getComponent().getWidth() + sortDialog.getWidth() <= dim.width) {
                    sortDialog.setLocation(e.getComponent().getX()
                            + e.getComponent().getWidth(), e.getComponent()
                            .getY() + 30);

                } else {
                    sortDialog.setLocation(e.getComponent().getX()
                            - sortDialog.getSize().width, e.getComponent()
                            .getY() + 30);
                }
            }
        }
    }


}

/*
 * $Log: ConfirmAlarmListCL.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */