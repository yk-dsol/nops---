package jp.co.ntt_f.ops.client.support.support.supportbasic.supportinfoentrydivsel;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.text.SimpleDateFormat;
import java.util.Date;

import javax.swing.ButtonGroup;
// IV-V1-2-1 削除行
//import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.client.base.gui.AbstractFrame;
import jp.co.ntt_f.ops.client.base.gui.adapter.CloseButtonActionAdapter;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseButton;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseDialog;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseFocusTraversalPolicy;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseLabel;
import jp.co.ntt_f.ops.client.base.gui.widgets.BasePanel;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseRadioButton;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseTitledBorder;
import jp.co.ntt_f.ops.client.base.util.ClientUtil;
//IV-V1-2-1 追加行
import jp.co.ntt_f.ops.client.base.util.GraphicsUtil;
import jp.co.ntt_f.ops.client.common.constants.DialogConstants;
import jp.co.ntt_f.ops.client.support.base.AbstractSupportFrame;
import jp.co.ntt_f.ops.client.support.common.IParameterReceiver;
import jp.co.ntt_f.ops.client.support.support.supportbasic.common.SupportEntryCP;
import jp.co.ntt_f.ops.client.support.support.supportbasic.seblexbizmonitortarget.SeBlExbizMonitorTarget1CL;
import jp.co.ntt_f.ops.client.support.support.supportbasic.seblmonitorouttarget.SeBlMonitorOutTarget1CL;
import jp.co.ntt_f.ops.client.support.support.supportbasic.seexbizmonitorouttarget.SeExbizMonitorOutTarget1CL;
// IV-V1-2-1 削除行
//import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 対応情報登録(区分選択)画面です。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[履 歴] 2006/5/16 CWK2-0011 FC バグ修正。</p>
 * <p>        2006/5/16 CWK2-0013 FC バグ修正。</p>
 * <p>        2006/5/18 CWK2-0059 FC バグ修正。</p>
 * <p>        2006/6/05 CWK2-0076 PT2 バグ修正。</p>
 *            2026/04/14 IV-V1-2-1 対応。</p>
 * <p>[環 境] JDK 21.0.8, Raspberry 1.4.1, WebLogic 14.1.2</p>
 * <p>Copyright(c) 2005,2027 NTT Anode Energy Corporation. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 唐 俊輝
 * @author 2006/5/16 相原 淳二 CWK2-0011 FC バグ修正
 * @author 2006/5/16 相原 淳二 CWK2-0013 FC バグ修正
 * @author 2006/5/18 相原 淳二 CWK2-0059 FC バグ修正
 * @author 2006/6/05 相原 淳二 CWK2-0076 PT2 バグ修正
 * @author 2026/4/14 西川 徹　 IV-V1-2-1 変更
 */
public class SupportInfoEntryDivSelCL
        extends AbstractSupportFrame
        implements IParameterReceiver {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SupportInfoEntryDivSelCL.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * SupportInfoEntryDivSelCL の画面 ID です。
     */
    public static final String FUNCTION_ID = "F010600";

    /**
     * ＢＬ「監視システム監視対象設備の対応」を選択した場合の区分コードです。
     */
    public static final int JYOUHOU_BL_SETUBI_TAISYO = 1;

    /**
     * ＢＬ「監視システム監視対象ビル(停電)の対応」を選択した場合の区分コードです。
     */
    public static final int JYOUHOU_BL_TEIDEN_TAISYO = 2;

    /**
     * ＢＬ「Ｂ系(ＴＢＳＥ-Ｂ)で発生した警報の対応」を選択した場合の区分コードです。
     */
    public static final int JYOUHOU_BL_BKEI_OUT = 3;

    /**
     * ＢＬ「無線中継所等、監視対象外・ビル設備の対応」を選択した場合の区分コードです。
     */
    public static final int JYOUHOU_BL_MUSEN_OUT = 4;

    /**
     * 業拡「監視システム監視対象設備の対応」を選択した場合の区分コードです。
     */
    public static final int JYOUHOU_EX_SETUBI_TAISYO = 5;

    /**
     * 業拡「監視システム監視対象ビル(停電)の対応」を選択した場合の区分コードです。
     */
    public static final int JYOUHOU_EX_TEIDEN_TAISYO = 6;

    /**
     * 業拡「ＭＡＲＹシステム監視対象設備の対応」を選択した場合の区分コードです。
     */
    public static final int JYOUHOU_EX_MARY_OUT = 7;

    /**
     * 業拡「監視対象外ビル設備の対応」を選択した場合の区分コードです。
     */
    public static final int JYOUHOU_EX_SETUBI_OUT = 8;

    /**
     * 親画面です。
     */
    private AbstractFrame parentFrame = null;
    // IV-V1-2-1 削除開始
    ///**
    // * SupportInfoEntryDivSelCLの機能名称です。
    // */
    //private static final String FUNCTION_NAME = "対応情報登録(区分選択)画面";
    // IV-V1-2-1 削除終了
    // IV-V1-2-1 削除開始
    ///**
    // * デバッグログの出力を行うための MessageHandlingHelper です。
    // */
    //private static final MessageHandlingHelper MHH
    //    = MessageHandlerUtil.getMessageHandlingHelper(SupportInfoEntryDivSelCL.class);
    // IV-V1-2-1 削除開始
    /**
     * 画面遷移CPです。
     */
    private SupportEntryCP nextCp = null;

    /**
     * メインパネルです。
     */
    private BasePanel mainPanel = null;

    /**
     * 「情報区分を選択してください」ラベルです。
     */
    private BaseLabel baseLabel = null;

    /**
     * ＢＬパネルです。
     */
    private BasePanel jPanel = null;

    /**
     * 業拡パネルです。
     */
    private BasePanel jPanel1 = null;

    /**
     * ＢＬラベルです。
     */
    private BaseLabel baseLabel1 = null;

    /**
     * 業拡ラベルです。
     */
    private BaseLabel baseLabel2 = null;

    /**
     * 次へボタンです。
     */
    private BaseButton baseButton = null;

    /**
     * 閉じるボタンです。
     */
    private BaseButton baseButton1 = null;

    /**
     * 監視システム監視対象設備の対応ラジオボタンです。
     */
    private BaseRadioButton kbn11RadioButton = null;

    /**
     * 監視システム監視対象ビル(停電)の対応ラジオボタンです。
     */
    private BaseRadioButton kbn12RadioButton = null;

    /**
     * Ｂ系(ＴＢＳＥ-Ｂ)で発生した警報の対応ラジオボタンです。
     */
    // IV-V1-2-1 削除行
    //private BaseRadioButton kbn13RadioButton = null;

    /**
     * 無線中継所等、監視対象外・ビル設備の対応 ラジオボタンです。
     */
    private BaseRadioButton kbn14RadioButton = null;

    /**
     * 監視システム監視対象設備の対応ラジオボタンです。
     */
    private BaseRadioButton kbn15RadioButton = null;

    /**
     * 監視システム監視対象ビル(停電)の対応ラジオボタンです。
     */
    private BaseRadioButton kbn16RadioButton = null;

    /**
     * ＭＡＲＹシステム監視対象設備の対応ラジオボタンです。
     */
    // IV-V1-2-1 削除行
    // private BaseRadioButton kbn17RadioButton = null;

    /**
     * 監視対象外・ビル設備の対応ラジオボタンです。
     */
    // IV-V1-2-1 削除行
    // private BaseRadioButton kbn18RadioButton = null;

    /**
     * 業拡内にあるパネルです。
     */
    private BasePanel jPanel2 = null;

    /**
     * ＢＬ内にあるパネルです。
     */
    private BasePanel jPanel3 = null;
    // IV-V1-2-1 削除開始
    ///**
    // * ダイアログです。
    // */
    //private BaseDialog dialog;
    // IV-V1-2-1 削除終了
    // CWK2-0059 FC 追加開始
    /**
     * 複数画面が起動された時の警告メッセージＩＤです。
     */
    private static final String DIFFERENT_ERROR = "CF16016";

    /**
     * このクラスの唯一のインスタンスを格納する変数です。
     */
    private static SupportInfoEntryDivSelCL thisInstance = null;

    // CWK2-0059 FC 追加終了

    /**
     * <p>[概 要] 初期処理を実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void initialize() {

        // 機能IDを設定
        setFunctionId(FUNCTION_ID);

        // タイトル
        this.setTitle("対応情報登録(区分選択)");

        // 位置とサイズを設定(VisualEditorでは動的な処理を認識しない為、下記を規約とする)
        // 実行時及び商用環境にはコメントアウト(VisualEditor編集用)
        //this.setBounds(ClientUtil.getKeepRectangle(FUNCTION_ID, 600, 300));
        //this.setBounds(50, 40, 600, 300);
        // 実行時及び商用環境ではコメント解除(実行時及び商用環境用)
        //IV-V1-2-1 修正行
        //this.setBounds(ClientUtil.getKeepRectangle(FUNCTION_ID, 600, 300));
        this.setBounds(ClientUtil.getKeepRectangle(FUNCTION_ID, 600 + GraphicsUtil.WINDOW_MARGIN_LEFT
             + GraphicsUtil.WINDOW_MARGIN_RIGHT, 300 + GraphicsUtil.WINDOW_MARGIN_TOP + GraphicsUtil.WINDOW_MARGIN_BOTTOM));

        this.setContentPane(getMainPanel());

        //ラジオボタンをグループ化
        ButtonGroup btnTypeGrp = new ButtonGroup();
        btnTypeGrp.add(kbn11RadioButton);
        btnTypeGrp.add(kbn12RadioButton);
        // IV-V1-2-1 削除行
        //btnTypeGrp.add(kbn13RadioButton);
        btnTypeGrp.add(kbn14RadioButton);
        btnTypeGrp.add(kbn15RadioButton);
        btnTypeGrp.add(kbn16RadioButton);
        // IV-V1-2-1 削除開始
        // btnTypeGrp.add(kbn17RadioButton);
        // btnTypeGrp.add(kbn18RadioButton);
        // IV-V1-2-1 削除終了
        //デフォルトの選択位置
        kbn11RadioButton.setSelected(true);

        //**** フォーカス設定(必須) ****//
        // フォーカストラヴァーサルポリシーを生成
        BaseFocusTraversalPolicy order = new BaseFocusTraversalPolicy();
        //「監視システム監視対象設備の対応ラジオボタン」をフォーカスオーダーの最初に設定
        order.addOrderComponent(kbn11RadioButton);
        //「監視システム監視対象ビル(停電)の対応ラジオボタン」をフォーカスオーダー次に設定
        order.addOrderComponent(kbn12RadioButton);
        //「Ｂ系(ＴＢＳＥ-Ｂ)で発生した警報の対応ラジオボタン」をフォーカスオーダー次に設定
        // IV-V1-2-1 削除行
        //order.addOrderComponent(kbn13RadioButton);
        //「無線中継所等、監視対象外・ビル設備の対応ラジオボタン」をフォーカスオーダー次に設定
        order.addOrderComponent(kbn14RadioButton);
        //「監視システム監視対象設備の対応ラジオボタン」をフォーカスオーダー次に設定
        order.addOrderComponent(kbn15RadioButton);
        //「監視システム監視対象ビル(停電)の対応」をフォーカスオーダー次に設定
        order.addOrderComponent(kbn16RadioButton);
        // IV-V1-2-1 削除開始
        // //「ＭＡＲＹシステム監視対象設備の対応ラジオボタン」をフォーカスオーダー次に設定
        // order.addOrderComponent(kbn17RadioButton);
        // //「監視対象外・ビル設備の対応ラジオボタン」をフォーカスオーダー次に設定
        // order.addOrderComponent(kbn18RadioButton);
        // IV-V1-2-1 削除終了
        //「次へボタン」をフォーカスオーダー次に設定
        order.addOrderComponent(baseButton);
        //「閉じるボタン」をフォーカスオーダー次に設定
        order.addOrderComponent(baseButton1);
        // フォーカストラヴァーサルポリシーをフレームに設定
        this.setFocusTraversalPolicy(order);

        // 親フレームを設定
        parentFrame = this;
    }

    /**
     * <p>[概 要] ダイアログのボタン押下結果を受けます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param answer ボタン押下結果
     */
    public void receiveDialogAnswer(int answer) {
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
            baseLabel = new BaseLabel();
            mainPanel.setLayout(null);
            baseLabel.setText("情報区分を選択してください。");
            baseLabel.setBounds(40, 7, 178, 22);
            mainPanel.add(getBasePanel(), null);
            mainPanel.add(getBaseButton(), null);
            mainPanel.add(getBaseButton1(), null);
            mainPanel.add(baseLabel, null);
            mainPanel.add(getBasePanel1(), null);
        }
        return mainPanel;
    }

    /**
     * <p>[概 要] 画面終了時に呼ばれます。</p>
     * <p>[詳 細] 画面終了処理の前に、画面生成時に登録した CS 間メッセージのリスナー を削除します。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public void closeActionPerformed() {
        // CWK2-0011 FC 追加開始
        disposeInstance();
        // CWK2-0011 FC 追加終了
        // フレームを破棄
        dispose();
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public SupportInfoEntryDivSelCL() {
        super(true);
        initialize();
    }

    /**
     * <p>[概 要] ＢＬ表示部分のパネルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 閉じるボタン
     */
    private BasePanel getBasePanel() {
        if (jPanel == null) {
            jPanel = new BasePanel();
            baseLabel1 = new BaseLabel();
            jPanel.setLayout(null);
            baseLabel1.setBounds(5, 0, 77, 27);
            baseLabel1.setText("＜ＢＬ＞");
            jPanel.add(baseLabel1, null);
            //IV-V1-2-1 変更行
            //jPanel.setBounds(20, 40, 283, 164);
            jPanel.setBounds(20, 40, 283, 133);
            BaseTitledBorder tb = new BaseTitledBorder("");
            jPanel.setBorder(tb);
            jPanel.add(getBasePanel3(), null);
        }
        return jPanel;
    }

    /**
     * <p>[概 要] 業拡のパネルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return パネル
     */
    private BasePanel getBasePanel1() {
        if (jPanel1 == null) {
            jPanel1 = new BasePanel();
            baseLabel2 = new BaseLabel();
            jPanel1.setLayout(null);
            baseLabel2.setBounds(5, 0, 61, 25);
            baseLabel2.setText("＜業拡＞");
            jPanel1.add(baseLabel2, null);
            //IV-V1-2-1 変更行
            //jPanel1.setBounds(320, 41, 257, 164);
            jPanel1.setBounds(320, 41, 257, 133);
            BaseTitledBorder tb = new BaseTitledBorder("");
            jPanel1.setBorder(tb);
            jPanel1.add(getBasePanel2(), null);
        }
        return jPanel1;
    }

    /**
     * <p>[概 要] 次へボタンを返します。</p>
     * <p>[詳 細] 次へボタン専用のアクションリスナーを登録します。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ボタン
     */
    private BaseButton getBaseButton() {
        if (baseButton == null) {
            baseButton = new BaseButton();
            baseButton.setLocation(341, 225);
            baseButton.setText("次へ");
            baseButton.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {
                    // 画面遷移処理
                    nextBtnActionPerformed();
                }
            });

        }

        return baseButton;
    }

    /**
     * <p>[概 要] 閉じるボタンを返します。</p>
     * <p>[詳 細] 閉じるボタン専用のアクションリスナーを登録します。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 閉じるボタン
     */
    private BaseButton getBaseButton1() {
        if (baseButton1 == null) {
            baseButton1 = new BaseButton("閉じる");
            baseButton1.setLocation(467, 225);
            // CWK2-0059 FC 追加開始
            //************* 閉じるボタンのアダプター設定(必須 ) *************//
            //baseButton1.addActionListener(new CloseButtonActionAdapter(this));
            //*******************************************************************//
            baseButton1.addActionListener(new CloseButtonActionAdapter(this) {
                public void actionPerformed(ActionEvent e) {
                    disposeInstance();
                    // 画面遷移処理
                    super.actionPerformed(e);
                }
            });
            // CWK2-0059 FC 追加終了
        }
        return baseButton1;
    }

    /**
     * <p>[概 要] 監視システム監視対象設備の対応ラジオボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ラジオボタン
     */
    private BaseRadioButton getKbn11RadioButton() {
        if (kbn11RadioButton == null) {
            kbn11RadioButton = new BaseRadioButton("監視システム監視対象設備の対応");
            kbn11RadioButton.setBounds(5, 10, 272, 21);

        }
        return kbn11RadioButton;
    }

    /**
     * <p>[概 要] 監視システム監視対象ビル(停電)の対応ラジオボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ラジオボタン
     */
    private BaseRadioButton getKbn12RadioButton() {
        if (kbn12RadioButton == null) {
            kbn12RadioButton = new BaseRadioButton("監視システム監視対象ビル(停電)の対応");
            kbn12RadioButton.setBounds(5, 41, 272, 21);
        }
        return kbn12RadioButton;
    }

    /**
     * <p>[概 要] Ｂ系(ＴＢＳＥ-Ｂ)で発生した警報の対応ラジオボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ラジオボタン
     */
    // IV-V1-2-1 削除開始
    //private BaseRadioButton getKbn13RadioButton() {
        // if (kbn13RadioButton == null) {
        //     kbn13RadioButton = new BaseRadioButton("Ｂ系(ＴＢＳＥ-Ｂ)で発生した警報の対応");
        //     kbn13RadioButton.setBounds(5, 72, 272, 21);
        // }
        //return kbn13RadioButton;
    //}
    // IV-V1-2-1 削除終了

    /**
     * <p>[概 要] 無線中継所等、監視対象外ビル・設備の対応ラジオボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ラジオボタン
     */
    private BaseRadioButton getKbn14RadioButton() {
        if (kbn14RadioButton == null) {
            kbn14RadioButton = new BaseRadioButton("無線中継所等、監視対象外ビル・設備の対応");
            //IV-V1-2-1 変更行
            //kbn14RadioButton.setBounds(5, 103, 272, 21);
            kbn14RadioButton.setBounds(5, 72, 272, 21);
        }
        return kbn14RadioButton;
    }

    /**
     * <p>[概 要] 監視システム監視対象設備の対応ラジオボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ラジオボタン
     */
    private BaseRadioButton getKbn15RadioButton() {
        if (kbn15RadioButton == null) {
            kbn15RadioButton = new BaseRadioButton("監視システム監視対象設備の対応");
            kbn15RadioButton.setBounds(5, 10, 245, 21);
        }
        return kbn15RadioButton;
    }

    /**
     * <p>[概 要] 監視システム監視対象ビル(停電)の対応ラジオボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ラジオボタン
     */
    private BaseRadioButton getKbn16RadioButton() {
        if (kbn16RadioButton == null) {
            kbn16RadioButton = new BaseRadioButton("監視システム監視対象ビル(停電)の対応");
            kbn16RadioButton.setBounds(5, 41, 245, 21);
        }
        return kbn16RadioButton;
    }

    /**
     * <p>[概 要] ＭＡＲＹシステム監視対象設備の対応ラジオボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ラジオボタン
     */
    // IV-V1-2-1 削除開始
    //private BaseRadioButton getKbn17RadioButton() {
        // if (kbn17RadioButton == null) {
        //     kbn17RadioButton = new BaseRadioButton("ＭＡＲＹシステム監視対象設備の対応");
        //     kbn17RadioButton.setBounds(5, 72, 245, 21);
        // }
        //return kbn17RadioButton;
    //}
    // IV-V1-2-1 削除終了
    /**
     * <p>[概 要] 監視対象外ビル・設備の対応ラジオボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ラジオボタン
     */
    // IV-V1-2-1 削除開始
    //private BaseRadioButton getKbn18RadioButton() {
    // IV-V1-2-1 変更開始
        // if (kbn18RadioButton == null) {
        //     kbn18RadioButton = new BaseRadioButton("監視対象外ビル・設備の対応");
        //     kbn18RadioButton.setBounds(5, 103, 245, 21);
        // }
        // return kbn18RadioButton;
    //}
    // IV-V1-2-1 削除終了
    /**
     * <p>[概 要] 次へボタンを押下すると呼び出されます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void nextBtnActionPerformed() {
        int selType = 0;
        // 区分選択
        if (kbn11RadioButton.isSelected()) {
            selType = JYOUHOU_BL_SETUBI_TAISYO;
        } else if (kbn12RadioButton.isSelected()) {
            selType = JYOUHOU_BL_TEIDEN_TAISYO;
        // IV-V1-2-1 削除開始
        // } else if (kbn13RadioButton.isSelected()) {
        //     selType = JYOUHOU_BL_BKEI_OUT;
        // IV-V1-2-1 削除終了
        } else if (kbn14RadioButton.isSelected()) {
            selType = JYOUHOU_BL_MUSEN_OUT;
        } else if (kbn15RadioButton.isSelected()) {
            selType = JYOUHOU_EX_SETUBI_TAISYO;
        } else if (kbn16RadioButton.isSelected()) {
            selType = JYOUHOU_EX_TEIDEN_TAISYO;
        // IV-V1-2-1 削除開始
        // } else if (kbn17RadioButton.isSelected()) {
        //     selType = JYOUHOU_EX_MARY_OUT;
        // } else if (kbn18RadioButton.isSelected()) {
        //     selType = JYOUHOU_EX_SETUBI_OUT;
        // IV-V1-2-1 削除終了
        }

        // 対応情報登録画面への遷移パラメータ情報
        if (nextCp == null) {
            nextCp = new SupportEntryCP();
        }

        if (nextCp.getGamenId() == null) {
            nextCp.setGamenId(FUNCTION_ID);
        }

        // 区分選択
        nextCp.setDivSel(String.valueOf(selType));

        if (selType == JYOUHOU_BL_SETUBI_TAISYO
                || selType == JYOUHOU_EX_SETUBI_TAISYO
                || selType == JYOUHOU_BL_TEIDEN_TAISYO
                || selType == JYOUHOU_EX_TEIDEN_TAISYO) {

            // CWK2-0076 PT2 追加開始
            // F010601 対応情報登録(BL・業拡[監視対象])1/2 が表示中か判定する。
            String[] msgId = SeBlExbizMonitorTarget1CL.getAlarmMessageId();
            if (msgId[0].length() > 0) {
                SimpleDateFormat sdf = new SimpleDateFormat("MM'/'dd' 'HH':'mm");
                BaseDialog dialog = BaseDialog.createDialog(this,
                        this.getTitle(),
                        sdf.format(new Date()),
                        DialogConstants.BUTTON_KIND_OK,
                        DialogConstants.MESSAGE_KIND_WARNING,
                        msgId[0]);
                dialog.showDialog();
            } else {
                //対応情報登録画面
                SeBlExbizMonitorTarget1CL nextCL = SeBlExbizMonitorTarget1CL.getInstance();
                nextCL.setVisible(true);
                nextCL.receiveParameter(parentFrame, nextCp);
                //自画面を閉じる。
                closeActionPerformed();
            }
//            //対応情報登録画面
//            SeBlExbizMonitorTarget1CL nextCL = new SeBlExbizMonitorTarget1CL();
//            nextCL.setVisible(true);
//            nextCL.receiveParameter(parentFrame, nextCp);
//
//            // CWK2-0011 FC 追加開始
//            //自画面を閉じる。
//            closeActionPerformed();
//            // CWK2-0011 FC 追加終了
            // CWK2-0076 PT2 追加終了
        } else if (selType == JYOUHOU_BL_BKEI_OUT
                || selType == JYOUHOU_BL_MUSEN_OUT) {

            // CWK2-0011 FC 追加開始
            // F010603 対応情報登録(BL[監視対象外])1/2 が表示中か判定する。
            String[] msgId = SeBlMonitorOutTarget1CL.getAlarmMessageId();
            if (msgId[0].length() > 0) {
                SimpleDateFormat sdf = new SimpleDateFormat("MM'/'dd' 'HH':'mm");
                BaseDialog dialog = BaseDialog.createDialog(this,
                        this.getTitle(),
                        sdf.format(new Date()),
                        DialogConstants.BUTTON_KIND_OK,
                        DialogConstants.MESSAGE_KIND_WARNING,
                        msgId[0]);
                dialog.showDialog();
            } else {
                //対応情報登録画面
                SeBlMonitorOutTarget1CL nextCL = SeBlMonitorOutTarget1CL.getInstance();
                nextCL.setVisible(true);
                nextCL.receiveParameter(parentFrame, nextCp);
                //自画面を閉じる。
                closeActionPerformed();
            }

            //対応情報登録画面
            //SeBlMonitorOutTarget1CL nextCL = new SeBlMonitorOutTarget1CL();
            //nextCL.setVisible(true);
            //nextCL.receiveParameter(parentFrame, nextCp);
            // CWK2-0011 FC 追加終了
        } else if (selType == JYOUHOU_EX_MARY_OUT
                || selType == JYOUHOU_EX_SETUBI_OUT) {

            // CWK2-0013 FC 追加開始
            // F010605 対応情報登録(業拡[監視対象外])1/2 が表示中か判定する。
            String[] msgId = SeExbizMonitorOutTarget1CL.getAlarmMessageId();
            if (msgId[0].length() > 0) {
                SimpleDateFormat sdf = new SimpleDateFormat("MM'/'dd' 'HH':'mm");
                BaseDialog dialog = BaseDialog.createDialog(this,
                        this.getTitle(),
                        sdf.format(new Date()),
                        DialogConstants.BUTTON_KIND_OK,
                        DialogConstants.MESSAGE_KIND_WARNING,
                        msgId[0]);
                dialog.showDialog();
            } else {
                //対応情報登録画面
                SeExbizMonitorOutTarget1CL nextCL = SeExbizMonitorOutTarget1CL.getInstance();
                nextCL.receiveParameter(parentFrame, nextCp);
                nextCL.setVisible(true);
                //自画面を閉じる。
                closeActionPerformed();
            }

            //対応情報登録画面
            //SeExbizMonitorOutTarget1CL nextCL = new SeExbizMonitorOutTarget1CL();
            //nextCL.receiveParameter(parentFrame, nextCp);
            //nextCL.setVisible(true);
            // CWK2-0013 FC 追加終了
        }
        // CWK2-0011 FC 追加開始
        // 自画面を閉じる。
        // closeActionPerformed();
        // CWK2-0011 FC 追加終了
    }

    /**
     * <p>[概 要] 業拡内にあるパネルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 業拡内にあるパネル
     */
    private BasePanel getBasePanel2() {
        if (jPanel2 == null) {
            jPanel2 = new BasePanel();
            jPanel2.setLayout(null);
            //IV-V1-2-1 変更行
            //jPanel2.setBounds(2, 25, 253, 137);
            jPanel2.setBounds(2, 25, 253, 106);
            jPanel2.add(getKbn15RadioButton(), null);
            jPanel2.add(getKbn16RadioButton(), null);
            //IV-V1-2-1 削除開始
            //jPanel2.add(getKbn17RadioButton(), null);
            //jPanel2.add(getKbn18RadioButton(), null);
            //IV-V1-2-1 削除終了
        }
        return jPanel2;
    }

    /**
     * <p>[概 要] ＢＬ内にあるパネルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ＢＬ内にあるパネル
     */
    private BasePanel getBasePanel3() {
        if (jPanel3 == null) {
            jPanel3 = new BasePanel();
            jPanel3.setLayout(null);
            //IV-V1-2-1 変更行
            //jPanel3.setBounds(2, 25, 279, 137);
            jPanel3.setBounds(2, 25, 279, 106);
            jPanel3.add(getKbn11RadioButton(), null);
            jPanel3.add(getKbn12RadioButton(), null);
            //IV-V1-2-1 削除行
            //jPanel3.add(getKbn13RadioButton(), null);
            jPanel3.add(getKbn14RadioButton(), null);
        }
        return jPanel3;
    }

    /**
     * <p>[概 要] 呼び元の画面からパラメータを受け取ります。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newParameter パラメータ
     */
    public void receiveParameter(Object newParameter) {
        receiveParameter(null, newParameter);
    }

    /**
     * <p>[概 要] 画面間パラメータを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newParentFrame 親画面
     * @param newParameter 画面間パラメータ
     */
    public void receiveParameter(AbstractFrame newParentFrame,
            Object newParameter) {
        parentFrame = newParentFrame;
        String jyohoKbn = null;
        if (newParameter != null) {
            if (newParameter instanceof SupportEntryCP) {
                jyohoKbn = ((SupportEntryCP) newParameter).getDivSel();
            } else if (newParameter instanceof String) {
                jyohoKbn = (String) newParameter;
            }
        }
        doInitDisplay(jyohoKbn);
    }

    /**
     * <p>[概 要] 画面の初期表示です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param jyohoKbn ボタン押下結果
     */
    public void doInitDisplay(String jyohoKbn) {
        if (jyohoKbn != null && jyohoKbn.length() > 0) {
            int intKbn = Integer.parseInt(jyohoKbn);
            // CWK2-0076 PT2 追加開始
            if (intKbn == JYOUHOU_BL_SETUBI_TAISYO) {
                kbn11RadioButton.addNotify();
                kbn11RadioButton.requestFocusInWindow();
                kbn11RadioButton.setSelected(true);
            } else if (intKbn == JYOUHOU_BL_TEIDEN_TAISYO) {
                kbn12RadioButton.addNotify();
                kbn12RadioButton.requestFocusInWindow();
                kbn12RadioButton.setSelected(true);
            // IV-V1-2-1 削除開始
            // } else if (intKbn == JYOUHOU_BL_BKEI_OUT) {
            //     kbn13RadioButton.addNotify();
            //     kbn13RadioButton.requestFocusInWindow();
            //     kbn13RadioButton.setSelected(true);
            // IV-V1-2-1 削除終了
            } else if (intKbn == JYOUHOU_BL_MUSEN_OUT) {
                kbn14RadioButton.addNotify();
                kbn14RadioButton.requestFocusInWindow();
                kbn14RadioButton.setSelected(true);
            } else if (intKbn == JYOUHOU_EX_SETUBI_TAISYO) {
                kbn15RadioButton.addNotify();
                kbn15RadioButton.requestFocusInWindow();
                kbn15RadioButton.setSelected(true);
            } else if (intKbn == JYOUHOU_EX_TEIDEN_TAISYO) {
                kbn16RadioButton.addNotify();
                kbn16RadioButton.requestFocusInWindow();
                kbn16RadioButton.setSelected(true);
            // IV-V1-2-1 変更開始
            // } else if (intKbn == JYOUHOU_EX_MARY_OUT) {
            //     kbn17RadioButton.addNotify();
            //     kbn17RadioButton.requestFocusInWindow();
            //     kbn17RadioButton.setSelected(true);
            // } else if (intKbn == JYOUHOU_EX_SETUBI_OUT) {
            //     kbn18RadioButton.addNotify();
            //     kbn18RadioButton.requestFocusInWindow();
            //     kbn18RadioButton.setSelected(true);
            // IV-V1-2-1 変更終了
            } else {
                kbn11RadioButton.addNotify();
                kbn11RadioButton.requestFocusInWindow();
                kbn11RadioButton.setSelected(true);
            }
        } else {
            kbn11RadioButton.addNotify();
            kbn11RadioButton.requestFocusInWindow();
            kbn11RadioButton.setSelected(true);
        }
//        if (jyohoKbn != null && jyohoKbn.length() > 0) {
//            int intKbn = Integer.parseInt(jyohoKbn);
//            if (intKbn == JYOUHOU_BL_SETUBI_TAISYO) {
//                kbn11RadioButton.setSelected(true);
//            } else if (intKbn == JYOUHOU_BL_TEIDEN_TAISYO) {
//                kbn12RadioButton.setSelected(true);
//            } else if (intKbn == JYOUHOU_BL_BKEI_OUT) {
//                kbn13RadioButton.setSelected(true);
//            } else if (intKbn == JYOUHOU_BL_MUSEN_OUT) {
//                kbn14RadioButton.setSelected(true);
//            } else if (intKbn == JYOUHOU_EX_SETUBI_TAISYO) {
//                kbn15RadioButton.setSelected(true);
//            } else if (intKbn == JYOUHOU_EX_TEIDEN_TAISYO) {
//                kbn16RadioButton.setSelected(true);
//            } else if (intKbn == JYOUHOU_EX_MARY_OUT) {
//                kbn17RadioButton.setSelected(true);
//            } else if (intKbn == JYOUHOU_EX_SETUBI_OUT) {
//                kbn18RadioButton.setSelected(true);
//            } else {
//                kbn11RadioButton.setSelected(true);
//            }
//        } else {
//            kbn11RadioButton.setSelected(true);
//        }
        // CWK2-0076 PT2 追加終了
    }

    /**
     * <p> [概 要] このクラスのインスタンスを返します。</p>
     * <p> [詳 細] このクラスのインスタンスはこのメソッドでのみ取得可能です。</p>
     * <p> [備 考] CWK2-0059 FC 対応により追加。</p>
     * @return このクラスのインスタンス
     */
    public static SupportInfoEntryDivSelCL getInstance() {
        // インスタンスが作成されていなければ新たに作成する。
        if (!isExistInstance()) {
            SupportInfoEntryDivSelCL.thisInstance = new SupportInfoEntryDivSelCL();
        }

        return thisInstance;
    }

    /**
     * <p> [概 要] このクラスのインスタンスが作成されているかどうかを判定します。</p>
     * <p> [詳 細] 特にありません。</p>
     * <p> [備 考] CWK2-0059 FC 対応により追加。</p>
     * @return このクラスのインスタンスが作成されているかを表すフラグ
     */
    public static boolean isExistInstance() {
        return thisInstance == null ? false : true;
    }

    /**
     * <p> [概 要] このクラスのインスタンスが作成されている場合、警告メッセージを返します。</p>
     * <p> [詳 細] 特にありません。 </p>
     * <p> [備 考] CWK2-0059 FC 対応により追加。 </p>
     * @return 警告メッセージId
     */
    public static String[] getAlarmMessageId() {
        String[] msgId = new String[] {"", ""};
        if (isExistInstance()) {

            msgId[0] = DIFFERENT_ERROR;
        }
        return msgId;
    }

    /**
     * <p> [概 要] このクラスのインスタンスを開放します。</p>
     * <p> [詳 細] 特にありません。 </p>
     * <p> [備 考] CWK2-0059 FC 対応により追加。</p>
     */
    public static void disposeInstance() {
        thisInstance = null;
    }
}

/*
 * $Log: SupportInfoEntryDivSelCL.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */

