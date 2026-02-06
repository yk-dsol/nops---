package jp.co.ntt_f.ops.client.support.operatorfirstactionsupport.noticeinfo;

import java.awt.BorderLayout;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.WindowEvent;
import java.text.DecimalFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.ImageIcon;
import javax.swing.JMenuBar;
import javax.swing.SwingUtilities;

import jp.co.ntt_f.ops.base.util.log.FatalErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.client.base.control.ClientCommonInfo;
import jp.co.ntt_f.ops.client.base.gui.AbstractFrame;
import jp.co.ntt_f.ops.client.base.gui.adapter.HorizResizableFrameComponentAdapter;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseButton;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseDialog;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseFocusTraversalPolicy;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseIconButton;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseMenu;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseMenuItem;
import jp.co.ntt_f.ops.client.base.gui.widgets.BasePanel;
import jp.co.ntt_f.ops.client.base.gui.widgets.basejtable.BaseJTable;
import jp.co.ntt_f.ops.client.base.util.ClientUtil;
import jp.co.ntt_f.ops.client.common.constants.BaseColorConstants;
import jp.co.ntt_f.ops.client.common.constants.ClientCommonPathConstants;
import jp.co.ntt_f.ops.client.common.constants.DialogConstants;
import jp.co.ntt_f.ops.client.common.gui.menu.BilInfoCP;
import jp.co.ntt_f.ops.client.common.gui.menu.EquipInfoCP;
import jp.co.ntt_f.ops.client.common.gui.menu.IBilInfoCP;
import jp.co.ntt_f.ops.client.common.gui.menu.IEquipInfoCP;
import jp.co.ntt_f.ops.client.common.gui.menu.IExternalSystemUrlCallBack;
import jp.co.ntt_f.ops.client.common.util.misc.SsoBrowserLauncher;
import jp.co.ntt_f.ops.client.operation.equipinfoget.regintmeasdisp.regintmeasdisp.IRegIntMeasDispCP;
import jp.co.ntt_f.ops.client.operation.equipinfoget.regintmeasdisp.regintmeasdisp.RegIntMeasDispCL;
import jp.co.ntt_f.ops.client.operation.equipinfoget.regintmeasdisp.regintmeasdisp.RegIntMeasDispCP;
import jp.co.ntt_f.ops.client.support.operatorfirstactionsupport.kannithrhldwiz.KanniThrhldWizCL;
import jp.co.ntt_f.ops.client.support.operatorfirstactionsupport.kannithrhldwiz.KanniThrhldWizCP;
// CW32-0419SI 追加開始
import jp.co.ntt_f.ops.common.constants.KyokuseiConstants;
// CW32-0419SI 追加終了
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
// III-V1-5-11 追加行
import jp.co.ntt_f.ops.message.cs.common.SsoBrowserGetOpcSbtCdReplyMsgBO;
import jp.co.ntt_f.ops.message.cs.support.operatorfirstactionsupport.KanniThrhldDelReqBO;
import jp.co.ntt_f.ops.message.cs.support.operatorfirstactionsupport.NoticeInfoCancelReqBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttf.sso.common.SSOConst;

/**
 * <p>[概 要] アラーム通知画面クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[履 歴] 2007/12/20 v3_2-35 新規<br>
 *            2008/03/29 CW32-0413SI 修正<br>
 *            2008/04/03 CW32-0419SI 修正<br>
 *            2008/04/07 CW32-0425SI 修正<br>
 *            2008/04/10 CW32-0441SI 修正<br>
 *            2008/04/12 CW32-0462SI 修正<br>
 *            2012/08/27 CWII-1531 SIバグ修正<br>
 *            2017/12/06 III-V1-5-11 変更。</p>
 * <p>[環 境] JavaSE8, Raspberry 1.4.1</p>
 * <p>Copyright(c) 2007,2017 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2007/12/20 方 頴慧   初版
 * @author 2008/03/29 方 頴慧   CW32-0413SI 修正
 * @author 2008/04/03 方 頴慧   CW32-0419SI 修正
 * @author 2008/04/07 方 頴慧   CW32-0425SI 修正
 * @author 2008/04/10 米谷 幸城 CW32-0441SI 修正
 * @author 2008/04/12 米谷 幸城 CW32-0462SI 修正
 * @author 2012/08/27 林 範そく CWII-1531 SIバグ修正
 * @author 2017/12/06 陳 ろ III-V1-5-11 変更
 */
public final class NoticeInfoCL extends AbstractFrame implements IExternalSystemUrlCallBack {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: NoticeInfoCL.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * 機能IDにアラーム通知の画面IDを設定します。
     */
    public static final String FUNCTION_ID = "M080100";

    /**
     * アラーム通知画面表示の機能名を設定します。
     */
    private static final String FUNCTION_NAME = "アラーム通知画面機能";
    // CW32-0413SI 追加開始
    /**
     * アラーム通知画面表示の画面名を設定します。
     */
    private static final String TITLE_NAME = "アラーム通知";
    // CW32-0413SI 追加終了
    /**
     * 接続時タイムアウトの場合に出力する異常ログのメッセージＩＤです。
     */
    private static final String SYSTEM_ERROR_DIALOG = "CZ00102";

    /**
     * システムエラーの場合に出力する異常ログのメッセージＩＤです。
     */
    private static final String SYSTEM_ERROR_LOG = "LZ00104";

    /**
     * ＵＲＬ起動処理で失敗した場合のメッセージＩＤです。
     */
    private static final String MESSAGE_ID_URL_ERROR = "CZ00113";

    // III-V1-5-11 追加開始
    /**
     * 通信異常の場合のメッセージＩＤです。
     */
    private static final String MESSAGE_ID_CONNECT_EXCEPTION = "CZ00103";

    /**
     * 東西OPC識別CDの取得が異常の場合に出力する異常ログのメッセージＩＤです。
     */
    private static final String GET_OPC_ERROR = "CZ00132";

    /**
     * 接続時タイムアウト、通信異常の時にメッセージに付与するパラメータです。
     */
    private static final String[] MESSAGE_PARAM = {"端末", "業務サーバ"};
    // III-V1-5-11 追加終了

    /**
     * デバッグログを出力するための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
            .getMessageHandlingHelper(NoticeInfoCL.class);

    /**
     * 端末管理ＩＤを設定します。
     */
    private static final String TERMKANRI_ID = "300.300.300.300";

    /**
     * 簡易しき値作成ウィザード画面ＩＤを設定します。
     */
    private static final String WIZFUNCTION_ID = "K020200";

    /**
     * 解除選択した場合に確認するため出力するダイアログのメッセージＩＤです。
     */
    private static final String UNLOCK_CONFIRM_DIALOG = "CZ00016";

    /**
     * メインパネルです。
     */
    private BasePanel panelMain = null;

    /**
     * メニューバーです。
     */

    private JMenuBar menuBar = null;

    /**
     * 再設定ボタンです。
     */
    private BaseIconButton setButton = null;

    /**
     * 解除ボタンです。
     */
    private BaseIconButton cancelButton = null;

    /**
     * 確認ボタンです。
     */
    private BaseButton buttonConfirm = null;

    /**
     * ファイルメニューです。
     */
    private BaseMenu fileMenu = null;

    /**
     * 編集メニューです。
     */
    private BaseMenu editMenu = null;

    /**
     * 表示メニューです。
     */
    private BaseMenu dispMenu = null;

    /**
     * 編集メニューのメニュー（再設定）です。
     */
    private  BaseMenuItem itemSet = null;

    /**
     * 編集メニューのメニュー（解除）です。
     */
    private  BaseMenuItem itemCancel = null;

    /**
     * 表示メニューのメニュー（定間隔計測）です。
     */
    private  BaseMenu itemKeisoku = null;

    /**
     * 表示メニューのメニュー（ビル情報）です。
     */
    private  BaseMenuItem itemBill = null;

    /**
     * 表示メニューのメニュー（設備情報）です。
     */
    private  BaseMenuItem itemEquip = null;

    /**
     * メッセージ表示ダイアログです。
     */
    private BaseDialog errDialog = null;

    /**
     * メインパネルです。
     */
    private BasePanel mainPanel = null;

    /**
     * センターパネルです。
     */
    private BasePanel centerPanel = null;

    /**
     * センターパネルです。
     */
    private KnniThrhldPanel knniThrhldPanel = null;

    /**
     * 警報パネルです。
     */
    private KeihoPanel keihoPanel = null;

    /**
     * アラーム通知リストパネルです。
     */
    private NoticeListPanel alarmListPanel = null;

    /**
     * アラーム通知リストパネルです。
     */
    private MessagePanel messagePanel = null;

    /**
     * このクラスの唯一のインスタンスです。
     */
    private static NoticeInfoCL instance = null;

    /**
     * アラーム通知画面表示為保持リストです。
     */

    private List  dispNoticeInfoList = null;

    /**
     * アラーム対象警報管理ＩＤ格納リストです。
     */

    private ArrayList  keihoTaisyoIdList = null;

    /**
     * アラーム通知画面の警報ペイン表示領域情報保持リストです。
     */

    private List  dispkeihoInfoList = null;

    /**
     * 表示中アラーム通知／簡易しきい値判定フラグです。
     */
    private int keihoInfoFlg = NullValueConstants.INT_NULL;

    /**
     * 表示中アラーム通知電文の東西ＯＰＣ識別ＣＤです。
     */
    private int recOpcCd = NullValueConstants.INT_NULL;

    /**
     * 表示中アラームＩＤ／簡易しきい値ＩＤです。
     */
    private long dispNoticeInfoId = NullValueConstants.LONG_NULL;

    /**
     * 表示中アラーム名称です。
     */
    private String dispNoticeInfoNM = null;

    /**
     * アラーム警報テーブルのマウスアダプターです。
     */
    private NoticeInfoMouseAdapter mouseAdapter = new NoticeInfoMouseAdapter(this);

    /**
     * 画面表示システム異常中フラグです。
     */
    private int systemTrblFlg = 0;

    /**
     *  簡易しきい値削除のデータ格納BOです。
     */
    private KanniThrhldDelReqBO delReqBO = null;

    /**
     * 解除用のダイアログです。
     */
    private BaseDialog dialogUnlock = null;

    /**
     *  アラーム通知解除のデータ格納BOです。
     */
    private NoticeInfoCancelReqBO cancelReqBO = null;

    /**
     *  アラーム通知選択した警報です。
     */
    private KeihoOfAlarm alarmOfSelect = null;

    /**
     *  アラーム通知選択した警報です。
     */
    private KnniThrhldOfAlarm alarmOfKnniThrhld = null;

    /**
     *  メニューパラメータビルＩＤです。
     */
    private String paraBillId = null;

    /**
     *  メニューパラメータ装置ＩＤです。
     */
    private String paraSotiId = null;

    /**
     *  メニューパラメータ県域支店ＣＤです。
     */
    private int paraEigyoCd = NullValueConstants.INT_NULL;

    /**
     *  再設定(可用)画像です。
     */
    private static final ImageIcon CREATE_ENABLE = new ImageIcon(
            ClientCommonPathConstants.IMAGE_PATH + ClientUtil.FILE_SEPARATOR
                    + "create_enable.gif");
    /**
     *  再設定（不可用）画像です。
     */
    private static final ImageIcon CREATE_DISABLE = new ImageIcon(
            ClientCommonPathConstants.IMAGE_PATH + ClientUtil.FILE_SEPARATOR
                    + "create_disable.gif");
    /**
     *  解除(可用)画像です。
     */
    private static final ImageIcon UNLOCK_ENABLE = new ImageIcon(
            ClientCommonPathConstants.IMAGE_PATH + ClientUtil.FILE_SEPARATOR
                    + "unlock_enable.gif");
    /**
     *  解除(不可用)画像です。
     */
    private static final ImageIcon UNLOCK_DISABLE = new ImageIcon(
            ClientCommonPathConstants.IMAGE_PATH + ClientUtil.FILE_SEPARATOR
                    + "unlock_disable.gif");
    /**
     * 簡易しきい値管理ＩＤの0パディングフォーマット(16桁)です。
     */
    private static final String KANNI_SHIKII_ID_PADDING_FORMAT = "0000000000000000";

    /**
     * 表示中簡易しきい情報ＭＡＰキーです。
     */
    private String dispInfoMapKey = null;

    /**
     * 画面再表示呼び出し元（受信表示）です。
     */
    private static final int RECIVE_DISP = 1;

    // CW32-0419SI 追加開始
    /**
     * 半角スペースです。
     */
    private static final String  PART_SPACE = " ";

    /**
     * 極性が「-」です。
     */
    private static final String  KYOKUSEI_MINUS = "-";
    // CW32-0419SI 追加終了

    /**
     * <p>[概 要] 唯一のインスタンスを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return AlarmNoticeCL
     */
    public static synchronized NoticeInfoCL getInstance() {

        if (instance == null) {
             instance = new NoticeInfoCL();
        }
        return instance;
    }


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private NoticeInfoCL() {
        // 継承元コンストラクタ呼び出し
        // CWII-1531 SI 修正行
        //super(true, true, 1074);
        super(true, true, 1089);
        // 初期化
        initialize();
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
        // CW32-0413SI 修正開始
        //this.setTitle(FUNCTION_NAME);
        this.setTitle(TITLE_NAME);
        // CW32-0413SI 修正終了
        // 位置、サイズ設定
        // CWII-1531 SI 修正行
        //this.setBounds(ClientUtil.getKeepRectangle(FUNCTION_ID, 1074, 500));
        this.setBounds(ClientUtil.getKeepRectangle(FUNCTION_ID, 1089, 500));
        // メニューバー設定
        this.setJMenuBar(getMainMenuBar());
        // コンテントペインを設定
        this.setContentPane(getContPanel());
        // クローズイベント無効に設定
        this.addWindowListener(new java.awt.event.WindowAdapter() {

            public void windowClosing(WindowEvent e) {
                //画面クローズイベント設定
                setDefaultCloseOperation(DO_NOTHING_ON_CLOSE);
            };
        });
        // リサイズ設定
        // CWII-1531 SI 修正開始
        //HorizResizableFrameComponentAdapter resize
        //           = new HorizResizableFrameComponentAdapter(1074, 240, 1074);
        HorizResizableFrameComponentAdapter resize
                    = new HorizResizableFrameComponentAdapter(1089, 240, 1089);
        // CWII-1531 SI 修正終了
        this.addComponentListener(resize);

    }


    /**
     * <p>[概 要] コンテントパネルを返します。</p>
     * <p>[詳 細] 画面のレイアウトを実施します。</p>
     * <p>[備 考] 特になし</p>
     * @return BasePanel メインパネル
     */
    private BasePanel getContPanel() {
        if (panelMain == null) {

            // パネルクラス メイン
            panelMain = new BasePanel();
            panelMain.setLayout(new BorderLayout());

            // アイコンパネルの設定
            BasePanel iconPanel = new BasePanel();
            iconPanel.setLayout(null);
            iconPanel.setPreferredSize(new Dimension(2000, 60));
            iconPanel.add(getSetButton());
            iconPanel.add(getCancelButton());

            // メインパネルへのオブジェクトの配置
            panelMain.add(iconPanel, BorderLayout.NORTH);
            panelMain.add(getMainPanel(), BorderLayout.CENTER);

        }
        return panelMain;
    }

    /**
     * <p>[概 要] メインパネルを返します。</p>
     * <p>[詳 細] 画面のレイアウトを実施します。</p>
     * <p>[備 考] 特になし</p>
     * @return BasePanel メインパネル
     */
    private BasePanel getMainPanel() {
        if (mainPanel == null) {
            mainPanel = new BasePanel();
            mainPanel.setLayout(new BorderLayout());

            alarmListPanel = new NoticeListPanel();
            // CWII-1531 SI 修正開始
            //alarmListPanel.setPreferredSize(new Dimension(202, 2000));
            //alarmListPanel.setMaximumSize(new Dimension(202, 2000));
            alarmListPanel.setPreferredSize(new Dimension(209, 2000));
            alarmListPanel.setMaximumSize(new Dimension(209, 2000));
            // CWII-1531 SI 修正終了

            mainPanel.add(alarmListPanel, BorderLayout.WEST);
            mainPanel.add(getCenterPanel(), BorderLayout.CENTER);
        }
        return mainPanel;
    }

    /**
     * <p>[概 要] センターパネルを返します。</p>
     * <p>[詳 細] 画面のレイアウトを実施します。</p>
     * <p>[備 考] 特になし</p>
     * @return BasePanel メインパネル
     */
    private BasePanel getCenterPanel() {
        if (centerPanel == null) {
            centerPanel = new BasePanel();
            centerPanel.setLayout(new BorderLayout());
            // 上のパネル
            BasePanel upperPanel = new BasePanel();

            messagePanel = new MessagePanel();
            messagePanel.setBounds(0, 0, 625, 128);

            upperPanel.setLayout(null);
            upperPanel.setBounds(0, 0, 802, 128);
            upperPanel.setPreferredSize(new Dimension(800, 128));
            upperPanel.add(messagePanel);
            upperPanel.add(getButtonConfirm());
            centerPanel.add(upperPanel, java.awt.BorderLayout.NORTH);
            // 下のパネル
            BasePanel downPanel = new BasePanel();
            downPanel.setLayout(new BoxLayout(downPanel, BoxLayout.X_AXIS));
            // アラーム通知警報テーブル
            keihoPanel = new KeihoPanel(mouseAdapter, this);
            // 簡易しきい値通知パネル
            knniThrhldPanel = new  KnniThrhldPanel(mouseAdapter);
            downPanel.add(keihoPanel);
            downPanel.add(knniThrhldPanel);
            keihoPanel.setVisible(false);
            knniThrhldPanel.setVisible(false);
            centerPanel.add(downPanel, BorderLayout.CENTER);

        }
        return centerPanel;
    }

    /**
     * <p>[概 要] 警報テーブルを返します。</p>
     * <p>[詳 細] 特になし</p>
     * <p>[備 考] 特になし</p>
     * @return BasePanel メインパネル
     */
    private BaseJTable getKeihouTable() {
        return keihoPanel.getKeihoTable();
    }

    /**
     * <p>[概 要] メニューバーを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return メニューバー
     */
    private JMenuBar getMainMenuBar() {
        if (menuBar == null) {
            menuBar = new JMenuBar();

            menuBar.add(getFileMenu());
            menuBar.add(Box.createRigidArea(new Dimension(10, 1)));
            menuBar.add(getEditMenu());
            menuBar.add(Box.createRigidArea(new Dimension(10, 1)));
            menuBar.add(getDispMenu());
            menuBar.setBackground(BaseColorConstants.BACK_WIDGETS);
            menuBar.setForeground(BaseColorConstants.FORE_WIDGETS);
        }
        return menuBar;
    }

    /**
     * <p>[概 要] ファイルメニューを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ファイルメニュー
     */
    private BaseMenu getFileMenu() {

        if (fileMenu == null) {
            fileMenu = new BaseMenu("ファイル");
            BaseMenuItem item = new BaseMenuItem("確認する");
            item.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {
                    // ボタン押下時に実行します。
                    buttonConfirmActionPerformed(e);
                }
            });
            fileMenu.add(item);
        }
        return fileMenu;
    }

    /**
     * <p>[概 要] 編集メニューを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 編集メニュー
     */
    private BaseMenu getEditMenu() {

        if (editMenu == null) {
            // CW32-0413SI 修正開始
            //editMenu = new BaseMenu("編 集");
            editMenu = new BaseMenu("編集");
            // CW32-0413SI 修正終了
            itemSet = new BaseMenuItem("再設定");
            itemSet.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {
                    // 再設定押下時に実行します。
                    setActionPerformed(e);
                }
            });
            itemCancel = new BaseMenuItem("解除");
            itemCancel.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {
                    // 解除押下時に実行します。
                    cancelActionPerformed();
                }
            });
            editMenu.add(itemSet);
            editMenu.add(itemCancel);
        }
        return editMenu;
    }

    /**
     * <p>[概 要] 表示メニューを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 表示メニュー
     */
    private BaseMenu getDispMenu() {

        if (dispMenu == null) {
            // CW32-0413SI 修正開始
            //dispMenu = new BaseMenu("表 示");
            dispMenu = new BaseMenu("表示");
            // CW32-0413SI 修正終了
            itemKeisoku = new BaseMenu("定間隔計測");
            BaseMenuItem billItem = new BaseMenuItem("ビル");
            billItem.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {
                    //押下時に実行します。
                    SwingUtilities.invokeLater(new Runnable() {

                        public void run() {

                            RegIntMeasDispCL frame = new RegIntMeasDispCL();
                            frame.receiveParentParameter(getRegIntMeasDispCP(IRegIntMeasDispCP.TYPE_BILL));

                            frame.show();
                            frame.displayRegIntMeasDisp();
                        }
                    });
                }
            });
            BaseMenuItem equipItem = new BaseMenuItem("設備");
            equipItem.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {
                    //押下時に実行します。
                    SwingUtilities.invokeLater(new Runnable() {

                        public void run() {

                            RegIntMeasDispCL frame = new RegIntMeasDispCL();
                            frame.receiveParentParameter(getRegIntMeasDispCP(IRegIntMeasDispCP.TYPE_EQUIP));

                            frame.show();
                            frame.displayRegIntMeasDisp();
                        }
                    });
                }
            });
            itemKeisoku.add(billItem);
            itemKeisoku.add(equipItem);
            itemBill = new BaseMenuItem("ビル情報");
            itemBill.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {
                    //押下時に実行します。
                    SwingUtilities.invokeLater(new Runnable() {

                        public void run() {

                            IBilInfoCP bilInfoCP = getBilInfoCP();
                            IExternalSystemUrlCallBack callBack = bilInfoCP
                                            .getExternalSystemUrlCallBack();
                            try {
                                int code = SsoBrowserLauncher.launchBilInfo(
                                     bilInfoCP.getBillId(),
                                     bilInfoCP.getEigyoCd());
                                if (callBack != null) {
                                    // 返却されたコードを通知
                                    callBack
                                        .callBackExternalSystemUrlCode(code);
                                }
                            } catch (Exception e) {
                                if (callBack != null) {
                                    // 例外を通知
                                    callBack
                                        .callBackExternalSystemUrlException(e);
                                }
                            }

                        }
                    });
                }
            });
            itemEquip = new BaseMenuItem("設備情報");
            itemEquip.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {
                    //押下時に実行します。
                    SwingUtilities.invokeLater(new Runnable() {

                        public void run() {

                            IEquipInfoCP bilInfoCP = getEquipInfoCP();
                            IExternalSystemUrlCallBack callBack = bilInfoCP
                                            .getExternalSystemUrlCallBack();
                            try {
                                int code = SsoBrowserLauncher
                                    .launchEquipInfo(
                                        bilInfoCP.getBillId(),
                                        bilInfoCP.getEigyoCd(),
                                        bilInfoCP.getSotiId());
                                if (callBack != null) {
                                    // 返却されたコードを通知
                                    callBack.callBackExternalSystemUrlCode(code);
                                }
                            } catch (Exception e) {
                                if (callBack != null) {
                                    // 例外を通知
                                    callBack.callBackExternalSystemUrlException(e);
                                }
                            }
                        }
                    });
                }
            });
            dispMenu.add(itemKeisoku);
            dispMenu.add(itemBill);
            dispMenu.add(itemEquip);
        }

        return dispMenu;
    }


    /**
     * <p>[概 要] 再設定ボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 再設定ボタン
     */
    private BaseIconButton getSetButton() {
        if (setButton == null) {
            setButton = new BaseIconButton();
            setButton.setLocation(0, 0);
            // 可用アイコンを設定
            setButton.setEnableIcon(CREATE_ENABLE);
            // 不可用アイコンを設定
            setButton.setDisableIcon(CREATE_DISABLE);
            setButton.setText("再設定");
            setButton.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {
                    // 再設定押下時に実行します。
                    setActionPerformed(e);
                }
            });
        }
        return setButton;
    }

    /**
     * <p>[概 要] 解除ボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 解除ボタン
     */
    private BaseIconButton getCancelButton() {
        if (cancelButton == null) {
            cancelButton = new BaseIconButton();
            cancelButton.setLocation(60, 0);
            cancelButton.setBorderPainted(true);
            // 可用アイコンを設定
            cancelButton.setEnableIcon(UNLOCK_ENABLE);
            // 不可用アイコンを設定
            cancelButton.setDisableIcon(UNLOCK_DISABLE);
            // CW32-0413SI 修正開始
            //cancelButton.setText("解  除");
            cancelButton.setText("解除");
            // CW32-0413SI 修正終了
            cancelButton.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {
                    // 解除押下時に実行します。
                    cancelActionPerformed();
                }
            });
        }
        return cancelButton;
    }

    /**
     * <p>[概 要] 確認ボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 確認ボタン
     */
    private BaseButton getButtonConfirm() {
        if (buttonConfirm == null) {
            buttonConfirm = new BaseButton();
            buttonConfirm.setLocation(632, 2);
            buttonConfirm.setSize(110, 25);
            buttonConfirm.setText("確認");

            buttonConfirm.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {
                    // ボタン押下時に実行します。
                    buttonConfirmActionPerformed(e);
                }
            });

        }
        return buttonConfirm;
    }

    /**
     * <p>[概 要] 確認ボタンを押下すると呼び出されます。</p>
     * <p>[詳 細] </p>
     * <p>[備 考] 特にありません。</p>
     * @param ae アクションイベント
     */
    private void buttonConfirmActionPerformed(ActionEvent ae) {

        // マウスポインタを砂時計に変更し画面操作を無効化する。
        this.lockFrame();

        if (keihoInfoFlg == 1) {
            // アラーム通知場合
            String paraNoticeInfoId = "A" + String.valueOf(dispNoticeInfoId);
            // アラーム通知情報格納ＭＡＰから表示中情報を削除処理
            NoticeInfoManage.getInstance().delConfirmNoticeInfo(paraNoticeInfoId);
            // アラーム通知画面を再描画する
            NoticeInfoManage.getInstance().putConfirmRequest();
        } else {
            // 簡易しきい値／簡易しきい値終了通知場合
            // リクエストBOを取得します。
            delReqBO =  new KanniThrhldDelReqBO();

            // 東西ＯＰＣ識別ＣＤをセットします。
            delReqBO.setOpcSbtCd(recOpcCd);

            // 送信元機能IDをセットします。
            delReqBO.setSenderFunctionId(FUNCTION_ID);

            // 送信元機能名をセットします。
            delReqBO.setSenderFunctionName(FUNCTION_NAME);

            // 端末管理ＩＤを設定します。
            delReqBO.setTermId(TERMKANRI_ID);

            // アラーム通知のアラームIDをセットします
            delReqBO.setKanniShikiiId(dispNoticeInfoId);
            // 簡易しきい値管理ＩＤ編集をセットします
            DecimalFormat format = new DecimalFormat(KANNI_SHIKII_ID_PADDING_FORMAT);
            String kanriId = format.format(dispNoticeInfoId);
            String tempId = kanriId.substring(kanriId.length() - 6);
            // 画面ＩＤをセットします(簡易しきい値作成ウィザード画面ＩＤ＋簡易しきい値管理ＩＤの下６桁を設定)
            delReqBO.setScrId(WIZFUNCTION_ID + tempId);

            // サーバ側処理を非同期で行うスレッドを呼び出します。
            NoticeInfoEventThread thrd = new NoticeInfoEventThread(this, delReqBO);

            thrd.start();
        }

        // マウスポインタをデフォルトに戻し画面操作を有効化する。
        this.unLockFrame();

    }

    /**
     * <p>[概 要] 再設定を押下すると呼び出されます。</p>
     * <p>[詳 細] 簡易しきい値作成ウィザード画面を呼出処理</p>
     * <p>[備 考] 特にありません。</p>
     * @param ae アクションイベント
     */
    private void setActionPerformed(ActionEvent ae) {

            // 簡易しきい値作成ウィザード画面呼びパラメータを設定
            KanniThrhldWizCP kanniCp = new KanniThrhldWizCP();
            // 起動元種別を設定します
            kanniCp.setStartUpSbt(KanniThrhldWizCP.STARTUPSBT_ALARM_NOTICE_RESETUP);
            // 選択ＯＰＣ
            kanniCp.setSelectOpcSbtCd(recOpcCd);
            // 簡易しきい値管理ID
            kanniCp.setKanniShikiiID(((NoticeKnniCommonInfo)dispNoticeInfoList.get(0)).getNoticeInfoId());
            // 簡易しきい値名称
            kanniCp.setKanniShikiiNm(((NoticeKnniCommonInfo)dispNoticeInfoList.get(0)).getNoticeInfoNm());
            // 連絡先
            kanniCp.setRenrakuNm(((NoticeKnniCommonInfo)dispNoticeInfoList.get(0)).getContactTo());
            // 通知内容
            kanniCp.setTuchiNm(((NoticeKnniCommonInfo)dispNoticeInfoList.get(0)).getInfoContent());
            // 終了予定日時
            kanniCp.setEndYtiTime(((KnniThrhldOfAlarm)dispkeihoInfoList.get(0)).getEndYoteiTime());
            // 通知端末種別CD
            kanniCp.setTermTuchi(((KnniThrhldOfAlarm)dispkeihoInfoList.get(0)).getTermTuchiCd());
            // ビルID
            kanniCp.setBillId(((KnniThrhldOfAlarm)dispkeihoInfoList.get(0)).getBillId());
            // 監視装置ID
            kanniCp.setSotiId(((KnniThrhldOfAlarm)dispkeihoInfoList.get(0)).getSotID());
            // 計測内容CD
            kanniCp.setKeisokuCd(((KnniThrhldOfAlarm)dispkeihoInfoList.get(0)).getKeisokuCD());
            // 簡易しきい値指定区分
            kanniCp.setKanniKubun(((KnniThrhldOfAlarm)dispkeihoInfoList.get(0)).getKanniKubun());
            // 簡易しきい値上限値
            kanniCp.setKanniUpValue(((KnniThrhldOfAlarm)dispkeihoInfoList.get(0)).getKanniUpValue());
            // 簡易しきい値下限値
            kanniCp.setKanniDownValue(((KnniThrhldOfAlarm)dispkeihoInfoList.get(0)).getKanniDownValue());
            // 上限逸脱継続時間
            kanniCp.setKanninUpKeizoku(((KnniThrhldOfAlarm)dispkeihoInfoList.get(0)).getUpKeizokuValue());
            // 下限逸脱継続時間
            kanniCp.setKanninDownKeizoku(((KnniThrhldOfAlarm)dispkeihoInfoList.get(0)).getDownKeizokuValue());
            // 県域支店名称
            kanniCp.setEigyoNm(((KnniThrhldOfAlarm)dispkeihoInfoList.get(0)).getEigyoNm());
            // サービスセンタ名称
            kanniCp.setScNm(((KnniThrhldOfAlarm)dispkeihoInfoList.get(0)).getScNm());
            //ビル名称
            kanniCp.setBillNm(((KnniThrhldOfAlarm)dispkeihoInfoList.get(0)).getBillNm());
            // 設置フロア名称
            kanniCp.setFloorNm(((KnniThrhldOfAlarm)dispkeihoInfoList.get(0)).getFloorNm());
            // 監視装置名称（共有＋個別）
            kanniCp.setSotNm(((KnniThrhldOfAlarm)dispkeihoInfoList.get(0)).getSotNm1() + " "
                    + ((KnniThrhldOfAlarm)dispkeihoInfoList.get(0)).getSotNm2());
            // 号器
            if (((KnniThrhldOfAlarm)dispkeihoInfoList.get(0)).getGoki().equals("????")) {
                kanniCp.setGoki(0);
            } else {
                kanniCp.setGoki(Integer.parseInt(((KnniThrhldOfAlarm)dispkeihoInfoList.get(0)).getGoki()));
            }
            // 計測内容名称
            kanniCp.setKeisokuNm(((KnniThrhldOfAlarm)dispkeihoInfoList.get(0)).getKeisokuNm());
            // 極性
            // CW32-0419SI 修正開始
            //kanniCp.setKyokuseiNm(((KnniThrhldOfAlarm)dispkeihoInfoList.get(0)).getKyokuseiNm());
            if (KyokuseiConstants.MINUS.equals(((KnniThrhldOfAlarm)dispkeihoInfoList.get(0)).getKyokuseiNm())) {
                kanniCp.setKyokuseiNm(KYOKUSEI_MINUS);
            } else {
                kanniCp.setKyokuseiNm(PART_SPACE);
            }
            // CW32-0419SI 修正終了
            // 計測単位名称
            kanniCp.setKeisokutaniNm(((KnniThrhldOfAlarm)dispkeihoInfoList.get(0)).getKeisokutaniNm());
            // 簡易しきい値作成ウィザード画面呼び
            KanniThrhldWizCL cl = new KanniThrhldWizCL(this, kanniCp);
            cl.show();

    }

    /**
     * <p>[概 要] 解除を押下時の処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void cancelActionPerformed() {

        // アラーム削除ダイアログが表示可能かを判定します。
        if (dialogUnlock != null && dialogUnlock.isDisplayable()) {
            if (MHH.isDebug()) {
                MHH.debug("アラーム解除ダイアログは起動済みです。");
            }
            return;
        }
        // リクエストBOを取得します。
        cancelReqBO =  new NoticeInfoCancelReqBO();

        // 東西ＯＰＣ識別ＣＤをセットします。
        cancelReqBO.setOpcSbtCd(recOpcCd);

        // アラームＩＤを設定
        cancelReqBO.setAlarmId(dispNoticeInfoId);
        // アラーム名称を設定
        cancelReqBO.setAlarmNm(dispNoticeInfoNM);

        // アラーム対象警報管理ＩＤ格納リスト
        cancelReqBO.setAlarmManageIdList(keihoTaisyoIdList);

        // 送信元機能IDをセットします。
        cancelReqBO.setSenderFunctionId(FUNCTION_ID);

        // 送信元機能名をセットします。
        cancelReqBO.setSenderFunctionName(FUNCTION_NAME);
        // 解除ダイアログを出力します。
        SimpleDateFormat sdf = new SimpleDateFormat("MM'/'dd' 'HH':'mm");
        dialogUnlock = BaseDialog.createDialog(this,
                this.getTitle(),
                sdf.format(new Date()),
                DialogConstants.BUTTON_KIND_YESNO,
                DialogConstants.MESSAGE_KIND_QUESTION,
                UNLOCK_CONFIRM_DIALOG,
                new String[]{"アラームの解除"});
        // ダイアログを表示します。
        dialogUnlock.showDialog();

    }

    /**
     * <p>[概 要] 解除処理を実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void cancelProcess() {
        // サーバ側処理を非同期で行うスレッドを呼び出します。
        NoticeInfoEventThread thrd = new NoticeInfoEventThread(this, cancelReqBO);

        thrd.start();
    }

    /**
     * <p>[概 要] アラーム通知画面表示処理。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param typeFlg 表示タイプフラグ
     */
    private void executeInfoDisp(int typeFlg) {

       if (dispNoticeInfoList != null && dispNoticeInfoList.size() > 0) {
           // アラーム通知／簡易しきい値判定フラグを設定
            keihoInfoFlg = ((NoticeKnniCommonInfo)dispNoticeInfoList.get(0)).getNoticeInfoFlg();
            // 東西ＯＰＣ識別ＣＤを設定
            recOpcCd = ((NoticeKnniCommonInfo)dispNoticeInfoList.get(0)).getOpcCd();
            // アラームＩＤ／簡易しきい値ＩＤ
            dispNoticeInfoId = ((NoticeKnniCommonInfo)dispNoticeInfoList.get(0)).getNoticeInfoId();
            // アラーム名称
            dispNoticeInfoNM = ((NoticeKnniCommonInfo)dispNoticeInfoList.get(0)).getNoticeInfoNm();
            // アラーム通知情報リスト
            alarmListPanel.updateNoticeListTable(dispNoticeInfoList);
            // 通知内容情報
            messagePanel.updateMessagetTable(dispNoticeInfoList);
            // マップキーを設定
            dispInfoMapKey = ((NoticeKnniCommonInfo)dispNoticeInfoList.get(0)).getMapKey();

            if (keihoInfoFlg == 1) {
                // アラーム通知場合
                // メニューの「再設定」非活性に設定
                itemSet.setEnabled(false);
                //  メニューの「定間隔計測」「ビル情報」「設備情報」非活性に設定
                itemKeisoku.setEnabled(false);
                itemBill.setEnabled(false);
                itemEquip.setEnabled(false);
                // メニューの「解除」活性に設定
                itemCancel.setEnabled(true);
                // 再設定ツールアイコン非活性に設定
                setButton.setEnabled(false);
                // 解除ツールアイコン活性に設定
                cancelButton.setEnabled(true);
                // アラーム対象警報管理ＩＤ格納リスト
                keihoTaisyoIdList = new ArrayList();
                // 警報ペインに警報を表示場合
                if (dispkeihoInfoList != null && dispkeihoInfoList.size() > 0) {
                    for (int j = 0; j < dispkeihoInfoList.size(); j++) {
                        // アラーム警報リストアラーム対象警報管理ＩＤを取得
                        long tempTaisyoID = ((KeihoOfAlarm)dispkeihoInfoList.get(j)).getTaisyoID();
                        // アラーム対象警報管理ＩＤを設定
                        keihoTaisyoIdList.add(new Long(tempTaisyoID));
                    }
                    // 先頭アラーム通知の警報内容を更新
                    keihoPanel.updateKeihoListTable(dispkeihoInfoList, typeFlg);
                }

                // 簡易しきい値を不可視に設定
                knniThrhldPanel.setVisible(false);
                // アラーム通知警報を可視に設定
                keihoPanel.setVisible(true);

            } else if (keihoInfoFlg == 2 || keihoInfoFlg == 3) {
                // 簡易しきい値場合
                // メニューの「再設定」活性に設定
                itemSet.setEnabled(true);
                // メニューの「解除」非活性に設定
                itemCancel.setEnabled(false);
                // メニューの「表示」活性に設定
                itemKeisoku.setEnabled(true);
                itemBill.setEnabled(true);
                itemEquip.setEnabled(true);
                // 再設定ツールアイコン活性に設定
                setButton.setEnabled(true);
                // 解除ツールアイコン非活性に設定
                cancelButton.setEnabled(false);
                // 警報ペインに簡易しきい値情報を表示場合
                if (dispkeihoInfoList != null && dispkeihoInfoList.size() > 0) {
                    // 簡易しきい値の内容を更新
                    knniThrhldPanel.updateKnniDispPanel(dispkeihoInfoList, keihoInfoFlg, recOpcCd);
                    // 簡易しきい値を設定
                    setKnniThrhldInfo((KnniThrhldOfAlarm)dispkeihoInfoList.get(0));
                }

                // アラーム通知警報を可視に設定
                keihoPanel.setVisible(false);
                // 簡易しきい値を可視に設定
                knniThrhldPanel.setVisible(true);
            }
            // フォーカス移動順設定
            setFocusOrder();
        }

        // CW32-0462SI 追加開始
        // アラーム通知画面を表示/非表示設定
        setNoticeinfoVisible();

        // コンポーネントの再描画
        repaint();
        // CW32-0462SI 追加終了
    }

    /**
     * <p>[概 要] アラーム通知画面フォーカス移動設定。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
     private void setFocusOrder() {

         // フォーカストラヴァーサルポリシーを生成
         BaseFocusTraversalPolicy order = new BaseFocusTraversalPolicy();
         if (getSetButton().isEnabled()) {
             // 「再設定ボタン」をフォーカスオーダーの最初に設定
             order.addOrderComponent(getSetButton());
         }
         // 「解除ボタン」をフォーカスオーダー次に設定
         order.addOrderComponent(getCancelButton());
         // 「確認ボタン」をフォーカスオーダー次に設定
         order.addOrderComponent(getButtonConfirm());
         // 「警報ペイン」をフォーカスオーダー次に設定
         order.addOrderComponent(getKeihouTable());
         // フォーカストラヴァーサルポリシーをフレームに設定
         this.setFocusTraversalPolicy(order);
     }

    /**
     * <p>[概 要] アラーム通知画面 表示/非表示設定。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
     private void setNoticeinfoVisible() {

         // アラーム通知画面表示判定
         if (dispNoticeInfoList != null && dispNoticeInfoList.size() > 0) {

             //既に表示中場合、何にもしない。
             if (!this.isVisible()) {
                 // CW32-0425SI 追加開始
                 // 位置、サイズチェック、設定
                 this.setBounds(ClientUtil.getKeepRectangle(FUNCTION_ID, 1074, 500));
                 // CW32-0425SI 追加終了

                 this.setVisible(true);
             }
         } else {

             //画面位置とサイズ設定
             if (this.isVisible()) {
                 ClientUtil.setKeepRectangle(this.getFunctionId(), this.getBounds());
                 if (MHH.isDebug()) {
                     MHH.debug("アラーム通知画面表示/非表示設定処理");
                     MHH.debug("画面位置とサイズ設定：機能ID[" + this.getFunctionId() + "],位置とサイズ[" + this.getBounds() + "]");
                 }
             }
             this.setVisible(false);
         }

     }

    /**
     * <p>[概 要] イベントディスパッチされた時に実行されます。</p>
     * <p>[詳 細] アラーム画面表示用パラメータ受け取ります。</p>
     * <p>[備 考] 特にありません。</p>
     * @param type 呼びだし先区別
     */
    public void eventDispatched(final int type) {
        try {

            if (MHH.isDebug()) {
                MHH.debug("アラーム通知画面：アラーム通知情報管理よりメッセージ受信通知");
            }

            // アラーム通知画面表示データを取得
            getDispNoticeInfo();

            if (SwingUtilities.isEventDispatchThread()) {
                // 画面表示更新処理
                executeInfoDisp(type);
            } else {
                // AWTイベントディスパッチスレッドで非同期的に実行
                // CW32-0441SI 修正開始
                //try {
                //    SwingUtilities.invokeAndWait(new Runnable() {
                //        public void run() {
                //            // 画面表示更新処理
                //            executeInfoDisp(type);
                //        }
                //    });
                //} catch (InterruptedException e) {
                //    // 対応する必要はありません
                //} catch (InvocationTargetException e) {
                //    // 対応する必要はありません
                //}
                SwingUtilities.invokeLater(new Runnable() {
                    public void run() {
                        // 画面表示更新処理
                        executeInfoDisp(type);
                    }
                });
                // CW32-0441SI 修正終了
            }

            // CW32-0462SI 削除開始
            // アラーム通知画面を表示/非表示設定
            //setNoticeinfoVisible();

            // コンポーネントの再描画
            //repaint();
            // CW32-0462SI 削除終了

            if (type == RECIVE_DISP) {
                // アラーム鳴動管理側へ初期通知
                NoticeInfoRumblingManager.initNotice(this);

                // アラーム鳴動処理
                NoticeInfoRumblingManager.rumblingAlarm();

            }

        } catch (Exception e) {

            // システム異常中フラグを設定
            systemTrblFlg = 1;

            // システム異常ログを出力
            writeFatalErroLog(SYSTEM_ERROR_LOG, e);

            // エラーダイアログを表示
            showErrorDialog(SYSTEM_ERROR_DIALOG);
        }
    }

    /**
     * <p>[概 要] アラーム通知画面 表示データコピー処理。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
     private void getDispNoticeInfo() {

         // アラーム通知情報取得処理
         dispNoticeInfoList = NoticeInfoManage.getInstance().getNoticeInfoList();
         if (dispNoticeInfoList.size() > 0) {
             dispkeihoInfoList = ((NoticeKnniCommonInfo)dispNoticeInfoList.get(0)).getKeihouList();
         } else {
             // 警報リスト初期化
             dispkeihoInfoList = new ArrayList();
         }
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
        // CW32-0413SI 修正開始
        //errDialog = BaseDialog.createDialog(this,
        //                                       FUNCTION_NAME,
        //                                       null,
        //                                       DialogConstants.BUTTON_KIND_OK,
        //                                       DialogConstants.MESSAGE_KIND_ERROR,
        //                                       messageId);
        errDialog = BaseDialog.createDialog(this,
                                                TITLE_NAME,
                                                null,
                                                DialogConstants.BUTTON_KIND_OK,
                                                DialogConstants.MESSAGE_KIND_ERROR,
                                                messageId);
        // CW32-0413SI 修正終了
        // エラーダイアログを表示
        errDialog.setVisible(true);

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
     * <p>[概 要] ダイアログのボタン押下結果を受けます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param answer ボタン押下結果
     */
    public void receiveDialogAnswer(int answer) {

        if (answer == DialogConstants.YES_OPTION) {

            // マウスポインタを砂時計に変更する
            dialogUnlock.setCursor(new Cursor(Cursor.WAIT_CURSOR));

            // 解除確認ダイアログで「YES」ボタンが押下された場合です。
            cancelProcess();
            // マウスポインタを砂時計に変更する
            dialogUnlock.setCursor(new Cursor(Cursor.DEFAULT_CURSOR));

        } else if (answer == DialogConstants.OK_OPTION) {
            if (getSystemTrblFlg() == 1) {
                //画面のリソースを開放
                this.dispose();
                // システムエラーフラグ初期化
                systemTrblFlg = 0;
                //アラーム通知情報マップクリア
                NoticeInfoManage.getInstance().clearNoticeInfo();
            }
        }
    }

    /**
     * <p>[概 要] 閉じるボタン押下結果を受けます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public void closeActionPerformed() {

    }

    /**
     * <p>[概 要] アラーム通知画面表示中情報の東西ＯＰＣ識別ＣＤを返す。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return recOpcCd 東西ＯＰＣ識別ＣＤ
     */
    public int getRecOpcCd() {
        return this.recOpcCd;
    }

    /**
     * <p>[概 要] アラーム通知画面表示中アラームＩＤ／簡易しきい値管理ＩＤを返す。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return dispNoticeInfoId アラームＩＤ／簡易しきい値管理ＩＤ
     */
    public long getDispNoticeInfoId() {
        return this.dispNoticeInfoId;
    }

    /**
     * <p>[概 要] アラーム通知画面の表示メニューのメニュー（定間隔計測）を返す。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return itemKeisoku 表示メニューのメニュー（定間隔計測）
     */
    public BaseMenu getItemKeisoku() {
        return this.itemKeisoku;
    }

    /**
     * <p>[概 要] アラーム通知画面の表示メニューのメニュー（ビル情報）を返す。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return itemKeisoku 表示メニューのメニュー（ビル情報）
     */
    public BaseMenuItem getItemBill() {
        return this.itemBill;
    }

    /**
     * <p>[概 要] アラーム通知画面の表示メニューのメニュー（設備情報）を返す。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return itemEquip 表示メニューのメニュー（設備情報）
     */
    public BaseMenuItem getItemEquip() {
        return this.itemEquip;
    }


    /**
     * <p>[概 要] アラーム通知画面表示異常中フラグを返す。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return recOpcCd システム異常フラグ
     */
    public int getSystemTrblFlg() {
        return this.systemTrblFlg;
    }

    /**
     * <p>[概 要] アラーム通知画面表示中簡易しきい値マップキーを返す。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return dispInfoMapKey 簡易しきい値マップキー
     */
    public String getDispInfoMapKey() {
        return this.dispInfoMapKey;
    }

    /**
     * <p>[概 要] アラーム通知画面の警報ペインの選択された警報を設定。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newAlarm 選択された警報
     */
    public void setKeihoOfSelect(KeihoOfAlarm newAlarm) {
        alarmOfSelect = newAlarm;
        paraBillId = alarmOfSelect.getBillId();
        paraSotiId = alarmOfSelect.getSotiId();
        paraEigyoCd = alarmOfSelect.getEigyoCd();
    }

    /**
     * <p>[概 要] アラーム通知画面の警報ペインの簡易しきい値情報を設定。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newAlarm 簡易しきい値情報
     */
    private void setKnniThrhldInfo(KnniThrhldOfAlarm newAlarm) {
        alarmOfKnniThrhld = newAlarm;
        paraBillId = alarmOfKnniThrhld.getBillId();
        paraSotiId = alarmOfKnniThrhld.getSotID();
        paraEigyoCd = alarmOfKnniThrhld.getEigyoCD();
    }

    /**
     * <p>[概 要] 定間隔計測表示画面機能の画面間遷移パラメータを作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param type 表示区分
     * @return 定間隔計測表示画面機能の画面間遷移パラメータ
     */
    private RegIntMeasDispCP getRegIntMeasDispCP(int type) {

        // 定間隔計測表示画面の画面間遷移パラメータ
        RegIntMeasDispCP regIntMeasDispCP = new RegIntMeasDispCP();

        // 東西ＯＰＣ識別ＣＤ
        regIntMeasDispCP.setOpssbtCd(this.getRecOpcCd());
        // ビルＩＤ
        regIntMeasDispCP.setBillId(paraBillId);
        if (type == IRegIntMeasDispCP.TYPE_EQUIP) {
            // 監視装置ＩＤ
            regIntMeasDispCP.setSotiId(paraSotiId);
        }
        regIntMeasDispCP.setType(type);
        return regIntMeasDispCP;
    }

    /**
     * <p>[概 要] 保守支援WebB・ビル情報受取パラメータを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 保守支援WebB・ビル情報受取パラメータ
     */
    private IBilInfoCP getBilInfoCP() {

        BilInfoCP bilInfoCP = new BilInfoCP();

        // 結果の呼び戻しを設定
        bilInfoCP.setExternalSystemUrlCallBack(this);
        // 県域支店ＣＤ
        bilInfoCP.setEigyoCd(paraEigyoCd);
        // ビルＩＤ
        bilInfoCP.setBillId(paraBillId);

        return bilInfoCP;
    }

    /**
     * <p>[概 要] 保守支援WebB・設備情報受取パラメータを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 保守支援WebB・設備情報受取パラメータ
     */
    private IEquipInfoCP getEquipInfoCP() {

        EquipInfoCP equipInfoCP = new EquipInfoCP();

        // 結果の呼び戻しを設定
        equipInfoCP.setExternalSystemUrlCallBack(this);

        // 県域支店ＣＤ
        equipInfoCP.setEigyoCd(paraEigyoCd);
        // ビルＩＤ
        equipInfoCP.setBillId(paraBillId);
        // 監視装置ＩＤ
        equipInfoCP.setSotiId(paraSotiId);

        return equipInfoCP;
    }

    /**
     * <p>[概 要] 外部システムを URL 起動処理から返却されたコードの通知を受けます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2017/12/06 III-V1-5-11 変更</p>
     * @param code 外部システムを URL 起動処理から返却されたコード
     */
    public void callBackExternalSystemUrlCode(int code) {

        if (code != SSOConst.SSO_MSG_GENERAL_SUCCESS) {
            // III-V1-5-11 追加開始
            if (code == SsoBrowserGetOpcSbtCdReplyMsgBO.SERVER_ERROR_CD) {
                BaseDialog dialog = BaseDialog.createDialog(this, this.getTitle(), null,
                        DialogConstants.BUTTON_KIND_OK,
                        DialogConstants.MESSAGE_KIND_ERROR, MESSAGE_ID_CONNECT_EXCEPTION,
                        MESSAGE_PARAM);

                dialog.showDialog();
            } else if (code == SsoBrowserGetOpcSbtCdReplyMsgBO.OPC_ERROR_CD) {
                BaseDialog dialog = BaseDialog.createDialog(this, this.getTitle(), null,
                        DialogConstants.BUTTON_KIND_OK,
                        DialogConstants.MESSAGE_KIND_ERROR, GET_OPC_ERROR);

                dialog.showDialog();
            } else if (code == SsoBrowserGetOpcSbtCdReplyMsgBO.SYS_ERROR_CD) {
                BaseDialog dialog = BaseDialog.createDialog(this, this.getTitle(), null,
                        DialogConstants.BUTTON_KIND_OK,
                        DialogConstants.MESSAGE_KIND_ERROR, SYSTEM_ERROR_DIALOG);

                dialog.showDialog();
            } else {
                // III-V1-5-11 追加終了
                BaseDialog dialog = BaseDialog.createDialog(this,
                        this.getTitle(), null,
                        DialogConstants.BUTTON_KIND_OK,
                        DialogConstants.MESSAGE_KIND_ERROR,
                        MESSAGE_ID_URL_ERROR,
                        new String[] {String.valueOf(code)});

                dialog.showDialog();
            // III-V1-5-11 追加行
            }
        }
    }

    /**
     * <p>[概 要] 外部システムを URL 起動処理の例外の通知を受けます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] このときにログの出力は行っていません。</p>
     * @param e 外部システムを URL 起動処理の例外
     */
    public void callBackExternalSystemUrlException(Exception e) {

        BaseDialog dialog = BaseDialog.createDialog(this,
                this.getTitle(), null,
                DialogConstants.BUTTON_KIND_OK,
                DialogConstants.MESSAGE_KIND_ERROR,
                SYSTEM_ERROR_DIALOG);
        dialog.showDialog();
        // ログ出力
        FatalErrorLogHelper logHelper = new FatalErrorLogHelper();
        logHelper.setExecutorName(this.getTitle());
        logHelper.setUserId((ClientCommonInfo.getInstance()).getUserId());
        logHelper.setMessageId(SYSTEM_ERROR_LOG);
        // Exception を付与
        logHelper.setException(e);
        logHelper.writeLog();
    }

}

/*
 * $Log: NoticeInfoCL.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */
