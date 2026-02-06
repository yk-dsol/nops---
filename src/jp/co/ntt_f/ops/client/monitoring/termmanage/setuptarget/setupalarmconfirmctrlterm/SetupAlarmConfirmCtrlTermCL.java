package jp.co.ntt_f.ops.client.monitoring.termmanage.setuptarget.setupalarmconfirmctrlterm;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.List;

import javax.swing.JLabel;

import jp.co.ntt_f.ops.client.base.util.ClientUtil;
import jp.co.ntt_f.ops.client.monitoring.base.AbstractMonitoringFrame;
import jp.co.ntt_f.ops.client.monitoring.common.termmanage.cp.TermManageCP;
import jp.co.ntt_f.ops.client.support.general.menuindicator.menuindicator.MenuIndicatorCL;
import jp.co.ntt_f.ops.message.cs.termmanage.setuptarget.setupalarmconfirmctrlterm.SetupAlarmConfirmCtrlTermBO;
import jp.co.ntt_f.ops.client.base.gui.adapter.CloseButtonActionAdapter;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseButton;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseDialog;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseFocusTraversalPolicy;
import jp.co.ntt_f.ops.client.base.gui.widgets.BasePanel;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseTextField;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseCheckBox;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseTitledBorder;
import jp.co.ntt_f.ops.client.common.constants.DialogConstants;
import jp.co.ntt_f.ops.common.constants.KeihouSbtCdConstants;
import jp.co.ntt_f.ops.common.constants.TikiTansiSbtCdConstants;
import jp.co.ntt_f.ops.common.constants.KansiFlagConstants;


/**
 * <p>[概 要] 警報確認設定（統制）機能の端末管理画面クラスです。</p>
 * <p>[詳 細] 常駐パスの同期処理を行っています。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/05/17 CWK2-0138FC 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 服部 真一
 * @author 2006/05/17 上間 祐芳 CWK2-0138FC 初期情報取得失敗時画面を強制クローズ
 */
public final class SetupAlarmConfirmCtrlTermCL extends AbstractMonitoringFrame {

    /**
     * 履歴情報格納変数です。
     */
     private static final String rcsid = "$Id: SetupAlarmConfirmCtrlTermCL.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

     /**
      * 機能IDに画面IDを設定します。
      */
     public static final String FUNCTION_ID = "B030100";

     /**
      * 画面名称です。
      */
     public static final String FUNCTION_NAME = "警報確認設定";

     /**
      * 電文IDです。
      */
     public static final String MESSAGE_ID = "AB0019";

     /**
      * メインパネルです。
      */
     private BasePanel mainPanel = null;

     /**
      * 個別監視フラグテキストフィールドです。
      */
     private BaseTextField kansiFlagTextField = null;

     /**
      * 警報種別設定パネルです。
      */
     private BasePanel alarmKindSetupPanel = null;

     /**
      * 端子種別設定パネルです。
      */
     private BasePanel terminalKindSetupPanel = null;

     /**
      * 警報種別設定タイトルボーダーです。
      */
     private BaseTitledBorder alarmKindSetupTitleBorder = null;

     /**
      * 端子種別設定タイトルボーダーです。
      */
     private BaseTitledBorder terminalKindSetupTitleBorder = null;

     /**
      * SMJチェックボックスです。
      */
     private BaseCheckBox smjCheckBox = null;

     /**
      * MJチェックボックスです。
      */
     private BaseCheckBox mjCheckBox = null;

     /**
      * MNチェックボックスです。
      */
     private BaseCheckBox mnCheckBox = null;

     /**
      * STチェックボックスです。
      */
     private BaseCheckBox stCheckBox = null;

     /**
      * USチェックボックスです。
      */
     private BaseCheckBox usCheckBox = null;

     /**
      * DIチェックボックスです。
      */
     private BaseCheckBox diCheckBox = null;

     /**
      * DTチェックボックスです。
      */
     private BaseCheckBox dtCheckBox = null;

     /**
      * 停電チェックボックスです。
      */
     private BaseCheckBox powerfailCheckBox = null;

     /**
      * 通信異常チェックボックスです。
      */
     private BaseCheckBox commTrblCheckBox = null;

     /**
      * RE試験中チェックボックスです。
      */
     private BaseCheckBox reTestCheckBox = null;

     /**
      * 蓄電池放電チェックボックスです。
      */
     private BaseCheckBox storageDischargeCheckBox = null;

     /**
      * 蓄電池充電チェックボックスです。
      */
     private BaseCheckBox storageChargeCheckBox = null;

     /**
      * エンジン故障チェックボックスです。
      */
     private BaseCheckBox engTrblCheckBox = null;

     /**
      * エンジン運転チェックボックスです。
      */
     private BaseCheckBox engOpeCheckBox = null;

     /**
      * 登録ボタンです。
      */
     private BaseButton entryButton = null;

     /**
      * 閉じるボタンです。
      */
     private BaseButton closeButton = null;

     /**
      * 画面間パラメータ取得です。
      */
     private TermManageCP param = null;

     /**
      * リクエスト用ビジネスオブジェクトです。
      */
     private SetupAlarmConfirmCtrlTermBO requestSetupAlarmConfilmCtrleTermBO = null;

     /**
      * ダイアログボックスです。
      */
     private BaseDialog dialog = null;

     /**
      * 警報種別設定の詳細行です。
      */
     private List ararmSbtList = null;

     /**
      * 端子種別設定の詳細行です。
      */
     private List tikiSbtList = null;

     /**
      * 子画面受け渡し用自画面フレームです。
      */
     private AbstractMonitoringFrame frame = null;

     /**
      * 自画面の親フレームです。
      */
     private AbstractMonitoringFrame parentFrame = null;

     //CWK2-0138FC 修正開始
     /**
      * 初回表示時判定フラグ（executeInfoDispが最初によばれる時にfalseにする）
      */
     private boolean nowFirstOpen = true;

     /**
      * ウィンドウクローズ判定フラグ
      */
     private boolean isWindowClose = false;
     //CWK2-0138FC 修正終了

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public SetupAlarmConfirmCtrlTermCL() {
        super(true);
        initialize();
    }

    /**
     * <p>[概 要] 初期処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void initialize() {
        // 機能ＩＤを設定する
        this.setFunctionId(FUNCTION_ID);
        // 画面タイトルを設定
        this.setTitle(FUNCTION_NAME);
        this.setBounds(ClientUtil.getKeepRectangle(FUNCTION_ID, 591, 182));
        this.setContentPane(getMainPanel());
        // フォーカスを設定する。
        this.setFocusTraversalPolicy(addFocus());
        // 子画面受け渡し用フレームをセットする。
        frame = this;
    }

    /**
     * <p>[概 要] フォーカスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return   フォーカストラヴァーサルポリシー
     */
    private BaseFocusTraversalPolicy addFocus() {
        // フォーカストラヴァーサルポリシーを生成
        BaseFocusTraversalPolicy order = new BaseFocusTraversalPolicy();
        // 「個別監視フラグテキストフィールド」をフォーカスオーダー次に設定
        order.addOrderComponent(kansiFlagTextField);
        // 「SMJチェックボックス」をフォーカスオーダー次に設定
        order.addOrderComponent(smjCheckBox);
        // 「MJチェックボックス」をフォーカスオーダー次に設定
        order.addOrderComponent(mjCheckBox);
        // 「MNチェックボックス」をフォーカスオーダー次に設定
        order.addOrderComponent(mnCheckBox);
        // 「STチェックボックス」をフォーカスオーダー次に設定
        order.addOrderComponent(stCheckBox);
        // 「USチェックボックス」をフォーカスオーダー次に設定
        order.addOrderComponent(usCheckBox);
        // 「DIチェックボックス」をフォーカスオーダー次に設定
        order.addOrderComponent(diCheckBox);
        // 「DTチェックボックス」をフォーカスオーダー次に設定
        order.addOrderComponent(dtCheckBox);
        // 「停電チェックボックス」をフォーカスオーダー次に設定
        order.addOrderComponent(powerfailCheckBox);
        // 「通信異常チェックボックス」をフォーカスオーダー次に設定
        order.addOrderComponent(commTrblCheckBox);
        // 「RE試験中チェックボックス」をフォーカスオーダー次に設定
        order.addOrderComponent(reTestCheckBox);
        // 「蓄電池放電チェックボックス」をフォーカスオーダー次に設定
        order.addOrderComponent(storageDischargeCheckBox);
        // 「蓄電池充電チェックボックス」をフォーカスオーダー次に設定
        order.addOrderComponent(storageChargeCheckBox);
        // 「エンジン運転中チェックボックス」をフォーカスオーダー次に設定
        order.addOrderComponent(engOpeCheckBox);
        // 「エンジン故障チェックボックス」をフォーカスオーダー次に設定
        order.addOrderComponent(engTrblCheckBox);
        // 「登録ボタン」をフォーカスオーダー次に設定
        order.addOrderComponent(entryButton);
        // 「閉じるボタン」をフォーカスオーダー次に設定
        order.addOrderComponent(closeButton);
        return order;
    }

    /**
     * <p>[概 要] メインパネルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return   メインパネル
     */
    private BasePanel getMainPanel() {
        if (mainPanel == null) {
             mainPanel = new BasePanel();
             mainPanel.setLayout(null);
             mainPanel.add(getKansiFlagTextField(), null);
             // 警報種別設定パネルを設定します
             mainPanel.add(getAlarmKindSetupPanel(), null);
             // 端子種別設定パネルを設定します
             mainPanel.add(getTerminalKindSetupPanel(), null);
             mainPanel.add(getEntryButton(), null);
             mainPanel.add(getCloseButton(), null);
        }
        return mainPanel;
    }

    /**
     * <p>[概 要] 警報種別設定パネルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return   警報種別設定パネル
     */
    private BasePanel getAlarmKindSetupPanel() {
        if (alarmKindSetupPanel == null) {
            alarmKindSetupPanel = new BasePanel();
            alarmKindSetupPanel.setLayout(null);
            alarmKindSetupPanel.setBorder(getAlarmKindSetupTitleBorder());
            alarmKindSetupPanel.setLocation(8, 35);
            alarmKindSetupPanel.setSize(572, 41);
            alarmKindSetupPanel.add(getSmjCheckBox(), null);
            alarmKindSetupPanel.add(getMjCheckBox(), null);
            alarmKindSetupPanel.add(getMnCheckBox(), null);
            alarmKindSetupPanel.add(getStCheckBox(), null);
            alarmKindSetupPanel.add(getUsCheckBox(), null);
            alarmKindSetupPanel.add(getDiCheckBox(), null);
            alarmKindSetupPanel.add(getPowerfailCheckBox(), null);
            alarmKindSetupPanel.add(getCommtrblCheckBox(), null);
            alarmKindSetupPanel.add(getReTestCheckBox(), null);
            alarmKindSetupPanel.add(getDtCheckBox(), null);
        }
        return alarmKindSetupPanel;
    }

    /**
     * <p>[概 要] 端子種別設定パネルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return   端子種別設定パネル
     */
    private BasePanel getTerminalKindSetupPanel() {
        if (terminalKindSetupPanel == null) {
            terminalKindSetupPanel = new BasePanel();
            terminalKindSetupPanel.setLayout(null);
            terminalKindSetupPanel.setBorder(getTerminalKindSetupTitleBorder());
            terminalKindSetupPanel.setLocation(8, 76);
            terminalKindSetupPanel.setSize(386, 41);
            terminalKindSetupPanel.add(getStorageElectricDischargeCheckBox(), null);
            terminalKindSetupPanel.add(getStorageChargeCheckBox(), null);
            terminalKindSetupPanel.add(getEngOpeCheckBox(), null);
            terminalKindSetupPanel.add(getEngTrblCheckBox(), null);
        }
        return terminalKindSetupPanel;
    }

    /**
     * <p>[概 要] 個別監視フラグテキストフィールドを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return   個別監視フラグテキストフィールド
     */
    private BaseTextField getKansiFlagTextField() {
        if (kansiFlagTextField == null) {
            kansiFlagTextField = new BaseTextField();
            kansiFlagTextField.setEditable(false);
            kansiFlagTextField.setLimitLen(30, false);
            kansiFlagTextField.setLocation(10, 5);
            kansiFlagTextField.setHorizontalAlignment(JLabel.CENTER);
        }
        return kansiFlagTextField;
    }

    /**
     * <p>[概 要] 警報種別設定タイトルボーダーを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return   警報種別設定タイトルボーダー
     */
    private BaseTitledBorder getAlarmKindSetupTitleBorder() {
        if (alarmKindSetupTitleBorder == null) {
            alarmKindSetupTitleBorder = new BaseTitledBorder("警報種別設定");
        }
        return alarmKindSetupTitleBorder;
    }

    /**
     * <p>[概 要] 端子種別設定タイトルボーダーを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return   端子種別設定タイトルボーダー
     */
    private BaseTitledBorder getTerminalKindSetupTitleBorder() {
        if (terminalKindSetupTitleBorder == null) {
            terminalKindSetupTitleBorder = new BaseTitledBorder("端子種別設定");
        }
        return terminalKindSetupTitleBorder;
    }

    /**
     * <p>[概 要] SMJチェックボックスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return   SMJチェックボックス
     */
    private BaseCheckBox getSmjCheckBox() {
        if (smjCheckBox == null) {
            smjCheckBox = new BaseCheckBox("ＳＭＪ");
            smjCheckBox.setLocation(10, 15);
            smjCheckBox.setSize(63, 20);
        }
        return smjCheckBox;
    }

    /**
     * <p>[概 要] MJチェックボックスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return   MJチェックボックス
     */
    private BaseCheckBox getMjCheckBox() {
        if (mjCheckBox == null) {
            mjCheckBox = new BaseCheckBox("ＭＪ");
            mjCheckBox.setLocation(69, 15);
            mjCheckBox.setSize(50, 20);
        }
        return mjCheckBox;
    }

    /**
     * <p>[概 要] MNチェックボックスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return   MNチェックボックス
     */
    private BaseCheckBox getMnCheckBox() {
        if (mnCheckBox == null) {
            mnCheckBox = new BaseCheckBox("ＭＮ");
            mnCheckBox.setLocation(116, 15);
            mnCheckBox.setSize(50, 20);
        }
        return mnCheckBox;
    }

    /**
     * <p>[概 要] STチェックボックスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return   STチェックボックス
     */
    private BaseCheckBox getStCheckBox() {
        if (stCheckBox == null) {
            stCheckBox = new BaseCheckBox("ＳＴ");
            stCheckBox.setLocation(164, 15);
            stCheckBox.setSize(50, 20);
        }
        return stCheckBox;
    }

    /**
     * <p>[概 要] USチェックボックスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return   USチェックボックス
     */
    private BaseCheckBox getUsCheckBox() {
        if (usCheckBox == null) {
            usCheckBox = new BaseCheckBox("ＵＳ");
            usCheckBox.setLocation(212, 15);
            usCheckBox.setSize(50, 20);
        }
        return usCheckBox;
    }

    /**
     * <p>[概 要] DIチェックボックスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return   DIチェックボックス
     */
    private BaseCheckBox getDiCheckBox() {
        if (diCheckBox == null) {
            diCheckBox = new BaseCheckBox("ＤＩ");
            diCheckBox.setLocation(260, 15);
            diCheckBox.setSize(50, 20);
        }
        return diCheckBox;
    }

    /**
     * <p>[概 要] DTチェックボックスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return   DTチェックボックス
     */
    private BaseCheckBox getDtCheckBox() {
        if (dtCheckBox == null) {
            dtCheckBox = new BaseCheckBox("ＤＴ");
            dtCheckBox.setLocation(306, 15);
            dtCheckBox.setSize(50, 20);
        }
        return dtCheckBox;
    }

    /**
     * <p>[概 要] 停電チェックボックスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return   停電チェックボックス
     */
    private BaseCheckBox getPowerfailCheckBox() {
        if (powerfailCheckBox == null) {
            powerfailCheckBox = new BaseCheckBox("停電");
            powerfailCheckBox.setLocation(354, 15);
            powerfailCheckBox.setSize(50, 20);
        }
        return powerfailCheckBox;
    }

    /**
     * <p>[概 要] 通信異常チェックボックスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return   通信異常チェックボックス
     */
    private BaseCheckBox getCommtrblCheckBox() {
        if (commTrblCheckBox == null) {
            commTrblCheckBox = new BaseCheckBox("通信異常");
            commTrblCheckBox.setLocation(404, 15);
            commTrblCheckBox.setSize(79, 20);
        }
        return commTrblCheckBox;
    }

    /**
     * <p>[概 要] RE試験中チェックボックスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return   RE試験中チェックボックス
     */
    private BaseCheckBox getReTestCheckBox() {
        if (reTestCheckBox == null) {
            reTestCheckBox = new BaseCheckBox("ＲＥ試験中");
            reTestCheckBox.setLocation(478, 15);
            reTestCheckBox.setSize(85, 20);
        }
        return reTestCheckBox;
    }

    /**
     * <p>[概 要] 蓄電池放電チェックボックスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return   蓄電池放電チェックボックス
     */
    private BaseCheckBox getStorageElectricDischargeCheckBox() {
        if (storageDischargeCheckBox == null) {
            storageDischargeCheckBox = new BaseCheckBox("蓄電池放電");
            storageDischargeCheckBox.setLocation(10, 15);
            storageDischargeCheckBox.setSize(90, 20);
        }
        return storageDischargeCheckBox;
    }

    /**
     * <p>[概 要] 蓄電池充電チェックボックスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return   蓄電池充電チェックボックス
     */
    private BaseCheckBox getStorageChargeCheckBox() {
        if (storageChargeCheckBox == null) {
            storageChargeCheckBox = new BaseCheckBox("蓄電池充電");
            storageChargeCheckBox.setLocation(96, 15);
            storageChargeCheckBox.setSize(88, 20);
        }
        return storageChargeCheckBox;
    }

    /**
     * <p>[概 要] エンジン運転チェックボックスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return   エンジン運転チェックボックス
     */
    private BaseCheckBox getEngOpeCheckBox() {
        if (engOpeCheckBox == null) {
            engOpeCheckBox = new BaseCheckBox("エンジン運転");
            engOpeCheckBox.setSize(103, 20);
            engOpeCheckBox.setLocation(182, 15);
        }
        return engOpeCheckBox;
    }

    /**
     * <p>[概 要] エンジン故障チェックボックスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return   エンジン故障チェックボックス
     */
    private BaseCheckBox getEngTrblCheckBox() {
        if (engTrblCheckBox == null) {
            engTrblCheckBox = new BaseCheckBox("エンジン故障");
            engTrblCheckBox.setSize(97, 20);
            engTrblCheckBox.setLocation(280, 15);
        }
        return engTrblCheckBox;
    }

    /**
     * <p>[概 要] 登録ボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return   登録ボタン
     */
    private BaseButton getEntryButton() {
        if (entryButton == null) {
            entryButton = new BaseButton("登録");
            entryButton.setLocation(10, 120);
            entryButton.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {
                    // 登録処理
                    entActionPerformed(e);
                }
            });
        }
        return entryButton;
    }

    /**
     * <p>[概 要] 閉じるボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return   閉じるボタン
     */
    private BaseButton getCloseButton() {
        if (closeButton == null) {
            closeButton = new BaseButton("閉じる");
            closeButton.setLocation(468, 120);
            closeButton.addActionListener(new CloseButtonActionAdapter(this));
        }
        return closeButton;
    }

    /**
     * <p>[概 要] 登録ボタン押下処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param    e アクションイベント
     */
    private void entActionPerformed(ActionEvent e) {
        // 登録確認ダイアログを表示
        dialog = getDialog("CB15002"
                , DialogConstants.BUTTON_KIND_YESNO
                , DialogConstants.MESSAGE_KIND_QUESTION);
        dialog.showDialog();
    }

    /**
     * <p>[概 要] 終了時に呼ばれるメソッドです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public void closeActionPerformed() {
        //メニューインジケータの単一起動制御開放
        MenuIndicatorCL.getInstance().menuReturn(FUNCTION_ID);
        //メニューインジケータをアクティブにする
        MenuIndicatorCL.getInstance().toFront();
        //自画面を破棄
        dispose();
    }

    /**
     * <p>[概 要] 初期情報取得処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public void getInitInfomation() {
        // メッセージを生成
        requestSetupAlarmConfilmCtrleTermBO = new SetupAlarmConfirmCtrlTermBO();
        //処理Idの設定
        requestSetupAlarmConfilmCtrleTermBO.setProcessId("init");

        // 初期情報取得のイベント処理を非同期で行うスレッド
        SetupAlarmConfirmCtrlTermEventThread thread =
            new SetupAlarmConfirmCtrlTermEventThread(this, requestSetupAlarmConfilmCtrleTermBO);
        thread.start();
    }

    /**
     * <p>[概 要] 警報確認設定登録処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void entrySetupAlarmConfilmCtrlTerm() {
        // メッセージを生成
        requestSetupAlarmConfilmCtrleTermBO = new SetupAlarmConfirmCtrlTermBO();
        // 処理IDの設定
        requestSetupAlarmConfilmCtrleTermBO.setProcessId("ent");
        // 警報種別設定を登録用リストに編集します
        editAlarmSbt();
        // 端子種別設定を登録用リストに編集します
        editTikiSbt();
        // 警報種別設定をセット
        requestSetupAlarmConfilmCtrleTermBO.setKeihousbtDetail(ararmSbtList);
        // 端子種別設定をセット
        requestSetupAlarmConfilmCtrleTermBO.setTikitansisbtDetail(tikiSbtList);
        // 警報確認設定登録のイベント処理を非同期で行うスレッド
        SetupAlarmConfirmCtrlTermEventThread thread =
            new SetupAlarmConfirmCtrlTermEventThread(this, requestSetupAlarmConfilmCtrleTermBO);
        thread.start();
    }

    /**
     * <p>[概 要] 結果電文の反映処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param resMessage 結果電文
     */
    protected void executeInfoDisp(SetupAlarmConfirmCtrlTermBO resMessage) {
        //CWK2-0138FC 修正開始
        //ウィンドウが初期表示の場合のみフラグにfalseを設定する。
        if (nowFirstOpen) {
            nowFirstOpen = false;
        }
        //CWK2-0138FC 修正終了

        dialog = null;
        //初期情報反映
        if (resMessage.getProcessId().equals("init")) {

            // 警報種別設定の詳細行を設定
            setAlarmSbtInfomation(resMessage.getKeihousbtDetail());
            // 端子種別設定の詳細行を設定
            setTikiSbtInfomation(resMessage.getTikitansisbtDetail());
            // 個別監視フラグを設定
            setKansiFlagInfomation(resMessage.getKansiFlag());

        } else if (resMessage.getProcessId().equals("ent")) {
            return;
        }
    }

    /**
     * <p>[概 要] 警報種別設定の初期表示情報を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param    detail 警報種別設定詳細行
     */
    private void setAlarmSbtInfomation(List detail) {
        if (detail != null) {
            for (int i = 0; i < detail.size(); i++) {
                int alarmSbt = Integer.parseInt(detail.get(i).toString());
                switch (alarmSbt) {
                // SMJ
                case KeihouSbtCdConstants.SMJ:
                    smjCheckBox.setSelected(true);
                    break;
                // MJ
                case KeihouSbtCdConstants.MJ:
                    mjCheckBox.setSelected(true);
                    break;
                // MN
                case KeihouSbtCdConstants.MN:
                    mnCheckBox.setSelected(true);
                    break;
                // ST
                case KeihouSbtCdConstants.ST:
                    stCheckBox.setSelected(true);
                    break;
                // US
                case KeihouSbtCdConstants.US:
                    usCheckBox.setSelected(true);
                    break;
                // DI
                case KeihouSbtCdConstants.DI:
                    diCheckBox.setSelected(true);
                    break;
                // DT
                case KeihouSbtCdConstants.DT:
                    dtCheckBox.setSelected(true);
                    break;
                // 停電
                case KeihouSbtCdConstants.POWER_FAILURE:
                    powerfailCheckBox.setSelected(true);
                    break;
                // 通信異常
                case KeihouSbtCdConstants.COMM_TROUBLE:
                    commTrblCheckBox.setSelected(true);
                    break;
                // RE試験中
                case KeihouSbtCdConstants.RE_TESTING:
                    reTestCheckBox.setSelected(true);
                    break;
                default:
                }
            }
        }
    }

    /**
     * <p>[概 要] 端子種別設定の初期表示情報を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param    detail 警報種別設定詳細行
     */
    private void setTikiSbtInfomation(List detail) {
        if (detail != null) {
            for (int i = 0; i < detail.size(); i++) {
                int alarmSbt = Integer.parseInt(detail.get(i).toString());
                switch (alarmSbt) {
                // 蓄電池放電
                case TikiTansiSbtCdConstants.BATTERY_DISCHARGE:
                    storageDischargeCheckBox.setSelected(true);
                    break;
                // 蓄電池充電
                case TikiTansiSbtCdConstants.BATTERY_CHARGE:
                    storageChargeCheckBox.setSelected(true);
                    break;
                // エンジン運転
                case TikiTansiSbtCdConstants.ENGINE_OPERATION:
                    engOpeCheckBox.setSelected(true);
                    break;
                // エンジン故障
                case TikiTansiSbtCdConstants.ENGINE_TROUBLE:
                    engTrblCheckBox.setSelected(true);
                    break;
                default:
                }
            }
        }
    }

    /**
     * <p>[概 要] 警報種別設定を登録用リストに編集します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void editAlarmSbt() {
        ararmSbtList = new ArrayList();
        SetupAlarmConfirmCtrlTermBO bo = new SetupAlarmConfirmCtrlTermBO();
        // SMJ
        if (smjCheckBox.isSelected()) {
            bo.setKeihousbtCd(KeihouSbtCdConstants.SMJ);
            ararmSbtList.add(bo);
        }
        // MJ
        if (mjCheckBox.isSelected()) {
            bo = new SetupAlarmConfirmCtrlTermBO();
            bo.setKeihousbtCd(KeihouSbtCdConstants.MJ);
            ararmSbtList.add(bo);
        }
        // MN
        if (mnCheckBox.isSelected()) {
            bo = new SetupAlarmConfirmCtrlTermBO();
            bo.setKeihousbtCd(KeihouSbtCdConstants.MN);
            ararmSbtList.add(bo);
        }
        // ST
        if (stCheckBox.isSelected()) {
            bo = new SetupAlarmConfirmCtrlTermBO();
            bo.setKeihousbtCd(KeihouSbtCdConstants.ST);
            ararmSbtList.add(bo);
        }
        // US
        if (usCheckBox.isSelected()) {
            bo = new SetupAlarmConfirmCtrlTermBO();
            bo.setKeihousbtCd(KeihouSbtCdConstants.US);
            ararmSbtList.add(bo);
        }
        // DI
        if (diCheckBox.isSelected()) {
            bo = new SetupAlarmConfirmCtrlTermBO();
            bo.setKeihousbtCd(KeihouSbtCdConstants.DI);
            ararmSbtList.add(bo);
        }
        // DT
        if (dtCheckBox.isSelected()) {
            bo = new SetupAlarmConfirmCtrlTermBO();
            bo.setKeihousbtCd(KeihouSbtCdConstants.DT);
            ararmSbtList.add(bo);
        }
        // 停電
        if (powerfailCheckBox.isSelected()) {
            bo = new SetupAlarmConfirmCtrlTermBO();
            bo.setKeihousbtCd(KeihouSbtCdConstants.POWER_FAILURE);
            ararmSbtList.add(bo);
        }
        // 通信異常
        if (commTrblCheckBox.isSelected()) {
            bo = new SetupAlarmConfirmCtrlTermBO();
            bo.setKeihousbtCd(KeihouSbtCdConstants.COMM_TROUBLE);
            ararmSbtList.add(bo);
        }
        // RE試験中
        if (reTestCheckBox.isSelected()) {
            bo = new SetupAlarmConfirmCtrlTermBO();
            bo.setKeihousbtCd(KeihouSbtCdConstants.RE_TESTING);
            ararmSbtList.add(bo);
        }
    }


    /**
     * <p>[概 要] 端子種別設定を登録用リストに編集します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void editTikiSbt() {
        tikiSbtList = new ArrayList();
        SetupAlarmConfirmCtrlTermBO bo = new SetupAlarmConfirmCtrlTermBO();
        // 蓄電池放電
        if (storageDischargeCheckBox.isSelected()) {
            bo.setTikitansisbtCd(TikiTansiSbtCdConstants.BATTERY_DISCHARGE);
            tikiSbtList.add(bo);
        }
        // 蓄電池充電
        if (storageChargeCheckBox.isSelected()) {
            bo = new SetupAlarmConfirmCtrlTermBO();
            bo.setTikitansisbtCd(TikiTansiSbtCdConstants.BATTERY_CHARGE);
            tikiSbtList.add(bo);
        }
        // エンジン運転
        if (engOpeCheckBox.isSelected()) {
            bo = new SetupAlarmConfirmCtrlTermBO();
            bo.setTikitansisbtCd(TikiTansiSbtCdConstants.ENGINE_OPERATION);
            tikiSbtList.add(bo);
        }
        // エンジン故障
        if (engTrblCheckBox.isSelected()) {
            bo = new SetupAlarmConfirmCtrlTermBO();
            bo.setTikitansisbtCd(TikiTansiSbtCdConstants.ENGINE_TROUBLE);
            tikiSbtList.add(bo);
        }

    }

    /**
     * <p>[概 要] 画面を非活性制御します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    protected void setErrorEnabled() {
        //CWK2-0138FC 修正開始
        isWindowClose = true;  //ウィンドウクローズ判定フラグに閉じる設定する。
        //CWK2-0138FC 修正終了

        // 登録ボタンを非活性
        entryButton.setEnabled(false);
        // SMJチェックボックスを非活性
        smjCheckBox.setEnabled(false);
        // MJチェックボックスを非活性
        mjCheckBox.setEnabled(false);
        // MNチェックボックスを非活性
        mnCheckBox.setEnabled(false);
        // STチェックボックスを非活性
        stCheckBox.setEnabled(false);
        // USチェックボックスを非活性
        usCheckBox.setEnabled(false);
        // DIチェックボックスを非活性
        diCheckBox.setEnabled(false);
        // DTチェックボックスを非活性
        dtCheckBox.setEnabled(false);
        // 停電チェックボックスを非活性
        powerfailCheckBox.setEnabled(false);
        // 通信異常チェックボックスを非活性
        commTrblCheckBox.setEnabled(false);
        // RE試験中チェックボックスを非活性
        reTestCheckBox.setEnabled(false);
        // 蓄電池放電チェックボックスを非活性
        storageDischargeCheckBox.setEnabled(false);
        // 蓄電池充電を非活性
        storageChargeCheckBox.setEnabled(false);
        // エンジン故障を非活性
        engTrblCheckBox.setEnabled(false);
        // エンジン運転チェックボックスを非活性
        engOpeCheckBox.setEnabled(false);
        // 閉じるボタンにフォーカスを移す。
        closeButton.requestFocus();

    }

    /**
     * <p>[概 要] 画面情報をクリアします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    protected void frameClear() {
        // SMJチェックボックスをクリア
        smjCheckBox.removeAll();
        // MJチェックボックスをクリア
        mjCheckBox.removeAll();
        // MNチェックボックスをクリア
        mnCheckBox.removeAll();
        // STチェックボックスをクリア
        stCheckBox.removeAll();
        // USチェックボックスをクリア
        usCheckBox.removeAll();
        // DIチェックボックスをクリア
        diCheckBox.removeAll();
        // DTチェックボックスをクリア
        dtCheckBox.removeAll();
        // 停電チェックボックスをクリア
        powerfailCheckBox.removeAll();
        // 通信異常チェックボックスをクリア
        commTrblCheckBox.removeAll();
        // RE試験中チェックボックスをクリア
        reTestCheckBox.removeAll();
        // 蓄電池放電チェックボックスをクリア
        storageDischargeCheckBox.removeAll();
        // 蓄電池充電をクリア
        storageChargeCheckBox.removeAll();
        // エンジン故障をクリア
        engTrblCheckBox.removeAll();
        // エンジン運転をクリア
        engOpeCheckBox.removeAll();

    }

    /**
     * <p>[概 要] Baseダイアログを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param    dialogMessageId   メッセージID
     * @param    daialogButtonKind ボタン種類
     * @param    dialogMessageType メッセージタイプ
     * @return   ダイアログ
     */
    private BaseDialog getDialog(String    dialogMessageId,
                                  int       daialogButtonKind,
                                  int       dialogMessageType) {
        String[] dialogMessage = {""};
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
     * <p>[概 要] 個別監視フラグの初期表示情報を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param    flg 個別監視フラグ
     */
    private void setKansiFlagInfomation(Integer flg) {
        if (flg != null) {
            if (flg.intValue() == KansiFlagConstants.INDIVIDUAL) {
                kansiFlagTextField.setText("個別監視設定有り");
                // 画面を非活性制御
                setErrorEnabled();
            } else if (flg.intValue() == KansiFlagConstants.BASIC) {
                kansiFlagTextField.setText("個別監視設定無し");
            }
        }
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
        }
        param = newParam;
    }

    /**
     * <p>[概 要] ダイアログのボタン押下結果を返すメソッドです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param    answer 押下ボタン情報
     */
    public void receiveDialogAnswer(int answer) {
        //CWK2-0138FC 修正開始
        //ウィンドウが初期表示かつウィンドウクローズ判定フラグがtrueの場合、ウィンドウを強制クローズする。
        if (nowFirstOpen && isWindowClose) {
            closeActionPerformed();
        }
        //CWK2-0138FC 修正終了

        // 登録処理実行(「はい」ボタン押下時)
        if (answer == DialogConstants.YES_OPTION) {
            entrySetupAlarmConfilmCtrlTerm();
        } else if (answer == DialogConstants.OK_OPTION) {
            return;
        } else if (answer == DialogConstants.NO_OPTION) {
            return;
        }

    }
  }

/*
 * $Log: SetupAlarmConfirmCtrlTermCL.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */
