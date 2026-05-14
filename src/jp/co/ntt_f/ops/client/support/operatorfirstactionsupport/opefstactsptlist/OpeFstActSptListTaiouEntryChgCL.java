package jp.co.ntt_f.ops.client.support.operatorfirstactionsupport.opefstactsptlist;

import java.awt.Component;
import java.awt.Dimension;
import java.awt.Toolkit;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
//IV-V1-2-1 追加行
import jp.co.ntt_f.ops.client.base.util.GraphicsUtil;

import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;
import jp.co.ntt_f.ops.client.base.gui.AbstractFrame;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseButton;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseDialog;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseFocusTraversalPolicy;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseLabel;
import jp.co.ntt_f.ops.client.base.gui.widgets.BasePanel;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseTextField;
import jp.co.ntt_f.ops.client.common.constants.DialogConstants;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.message.cs.support.operatorfirstactionsupport.opefstactsptlist.OpeFstActSptListTaioubunruiListBO;
import jp.co.ntt_f.ops.message.cs.support.operatorfirstactionsupport.opefstactsptlist.OpeFstActSptListUpdReqBO;
import jp.co.ntt_f.ops.message.cs.support.operatorfirstactionsupport.opefstactsptlist.OpeFstActSptListUpdResBO;

/**
 * <p>[概 要] 対応分類作成・変更画面です。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>[履 歴] 2007/11/9 v2_2-35 新規
 * <p>[履 歴] 2026/04/14 IV-V1-2-1 対応</p>
 * <p>Copyright(c) 2005,2027 NTT Anode Energy Corporation. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2007/11/8　胡　佳平  初版
 * @author 2026/04/14 久保田 萌実 IV-V1-2-1 対応
 */
public class OpeFstActSptListTaiouEntryChgCL extends AbstractFrame implements ActionListener {
    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: OpeFstActSptListTaiouEntryChgCL.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";
    /**
     * 機能IDに画面IDを設定します。
     */
    public static final String FUNCTION_ID = "M010102";
    /**
     * 画面名称です。
     */
    private static final String FUNCTION_NAME = "対応分類作成・変更";
    /**
     * コンテントパネルです。
     */
     protected BasePanel mainPane = null;
    /**
     * OKボタンです。
     */
    private BaseButton buttonOk = null;

    /**
     * キャンセルボタンです。
     */
    private BaseButton buttonCancel = null;
    /**
     * 対応分類のテキストフィールドです。
     */
    private BaseTextField taioubunrai = null;
    /**
     * ラベルです。
     */
    private BaseLabel label = null;
    /**
     * 対応分類・アラーム作成ウィザード画面間パラメータ
     */
    private OpeFstActSptListTaiouNoticeInfoCP taiouSysalmCP = null;
    /**
     * 親ダイアログです。
     */
    private OpeFstActSptListCL parentFrame = null;
    /**
     * 登録要求のCS間メッセージです。
     */
    private OpeFstActSptListUpdReqBO reqBO = null;
    /**
     * 登録結果のCS間メッセージです。
     */
    private OpeFstActSptListUpdResBO resBO = null;
    /**
     * 削除済みエラーの場合
     */
    public static final int DIALOG_RES_EXISTERR = 1;
    /**
     * 何もしない
     */
    public static final int DIALOG_DO_NOTHING = 0;
    /**
     * 画面閉じる
     */
    public static final int DIALOG_GAME_CLOSE = 99;
    /**
     * dialogの種別です。
     */
    protected int dialogStat = NullValueConstants.INT_NULL;


    /**
     * <p>[概 要] コンストラクタです(対応分類作成画面)。</p>
     * <p>[詳 細] 特にありません</p>
     * <p>[備 考] 特にありません。</p>
     * @param newParentFrame 親ダイアログ
     */
    public OpeFstActSptListTaiouEntryChgCL(AbstractFrame newParentFrame) {
        super(true, false, 0);
        parentFrame = (OpeFstActSptListCL) newParentFrame;
        initialize();
        // 親フレームを判定
        if (parentFrame != null) {
            // 親フレームを使用不可能に設定
            parentFrame.setEnabled(false);
        }
    }

    /**
     * <p>[概 要] 初期処理を実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void initialize() {
        // 機能IDを設定します。
        setFunctionId(FUNCTION_ID);
        this.setTitle(FUNCTION_NAME);
        getContentPane().setLayout(null);
        getContentPane().add(getMainPane());
        // IV-V1-2-1 変更行
        // setSize(300, 150);
        setSize(300 + GraphicsUtil.WINDOW_MARGIN_RIGHT + GraphicsUtil.WINDOW_MARGIN_LEFT, 150 + GraphicsUtil.WINDOW_MARGIN_TOP + GraphicsUtil.WINDOW_MARGIN_BOTTOM);
        // スクリーンサイズを取得
        Dimension dim = Toolkit.getDefaultToolkit().getScreenSize();
        // 画面の中央
        int centerY = new Double(dim.height / 2 - getSize().getHeight() / 2).intValue();
        setLocation(new Double(dim.width / 2 - getSize().getWidth() / 2).intValue(), centerY);
        setDefaultCloseOperation(javax.swing.WindowConstants.DO_NOTHING_ON_CLOSE);

        // フォーカストラヴァーサルポリシーを生成
        BaseFocusTraversalPolicy order =
            new BaseFocusTraversalPolicy();
        order.addOrderComponent(getTaioubunrai());
        order.addOrderComponent(getButtonOk());
        order.addOrderComponent(getButtonCancel());
        // フォーカストラヴァーサルポリシーをフレームに設定
        this.setFocusTraversalPolicy(order);

    }
    /**
     * <p>[概 要] メインパネルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return BasePanel メインパネル
     */
    private BasePanel getMainPane() {
        if (mainPane == null) {
            mainPane = new BasePanel();
            mainPane.setLayout(null);
            mainPane.setBounds(0, 0, 300, 135);
            mainPane.add(getButtonOk());
            mainPane.add(getButtonCancel());
            mainPane.add(getTaioubunrai());
            mainPane.add(getLabel());
        }
        return mainPane;
    }

    /**
     * <p>[概 要] ラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ラベル
     */
    private Component getLabel() {
        if (label == null)  {
            label = new BaseLabel("対応分類：");
            label.setBounds(10, 20, 65, 20);
        }
        return label;
    }

    /**
     * <p>[概 要] 対応分類のテキストフィールドを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 対応分類のテキストフィールド
     */
    private BaseTextField getTaioubunrai() {
        if (taioubunrai == null) {
            taioubunrai = new BaseTextField();
            taioubunrai.setBounds(70, 20, 190, 20);
            taioubunrai.setLimitLen(30, false);
            taioubunrai.getDocument().addDocumentListener(new DocumentListener() {

                public void changedUpdate(DocumentEvent newE) {
                }

                public void insertUpdate(DocumentEvent newE) {
                    chkPanel();
                }

                public void removeUpdate(DocumentEvent newE) {
                    if (taioubunrai.isFocusOwner()) {
                        chkPanel();
                    }
                }
            });
        }
        return taioubunrai;
    }
    /**
     * <p>[概 要] ボタンを選択可能を設定。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    protected void chkPanel() {
        String chkString = new String(taioubunrai.getText());
        // 半角スペースを削除し
        chkString = chkString.replaceAll(" ", "");
        // 全角スペースを削除し
        chkString = chkString.replaceAll("　", "");
        if (chkString.length() == 0) {
            getButtonOk().setEnabled(false);
        } else {
            getButtonOk().setEnabled(true);
        }
    }

    /**
     * <p>[概 要] キャンセルボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return キャンセルボタン
     */
    private BaseButton getButtonCancel() {
        if (buttonCancel == null) {
            buttonCancel = new BaseButton("キャンセル");
            buttonCancel.setLocation(165, 80);
            buttonCancel.addActionListener(this);
        }
        return buttonCancel;
    }

    /**
     * <p>[概 要] OKボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return OKボタン
     */
    private BaseButton getButtonOk() {
        if (this.buttonOk == null) {
            this.buttonOk = new BaseButton("ＯＫ");
            this.buttonOk.setLocation(20, 80);
            this.buttonOk.addActionListener(this);
            buttonOk.setEnabled(false);
        }
        return this.buttonOk;
    }

    /**
     * <p>[概 要] パラメータを受けます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTaiouSysalmCP 対応分類・アラーム作成画面間パラメータ
     */
    public void recieveParament(OpeFstActSptListTaiouNoticeInfoCP newTaiouSysalmCP) {
        taiouSysalmCP = newTaiouSysalmCP;
        if (OpeFstActSptListTaiouNoticeInfoCP.PROCSBT_CHANGE == taiouSysalmCP.getProcSbt()) {
            OpeFstActSptListTaioubunruiListBO taioubunruiListBO
                = (OpeFstActSptListTaioubunruiListBO) taiouSysalmCP.getTaioubunruiList().get(0);
            //対応分類名称
            String taioubunruiNm = taioubunruiListBO.getTaioubunruiNm();
            getTaioubunrai().setText(taioubunruiNm);
        }
    }
    /**
     * <p>[概 要] 結果を受けます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newResMessage オペレータ初動サポート一覧の表示情報検索結果
     */
    public void recieveMessage(AbstractCsMessage newResMessage) {
        resBO = (OpeFstActSptListUpdResBO) newResMessage;
        // 処理結果正常の場合
        if (OpeFstActSptListUpdResBO.PROCRESULT_OK == resBO.getProcResult()) {
            // 画面入力情報をアラーム一覧リストに反映する。（新規の場合、末尾に優先順位をMAX＋１して追加）
            parentFrame.setListUpdResBO(resBO);
            closeFrame();
            // 処理結果エラーの場合
        } else {
            if (resBO.getDialogMessageId() != null && resBO.getDialogMessageId().equals("CM01006")) {
                dialogStat = DIALOG_GAME_CLOSE;
            } else if (OpeFstActSptListUpdResBO.PROC_RESULT_EXISTERR == resBO.getProcResult()) {
                dialogStat = DIALOG_RES_EXISTERR;
            } else {
                dialogStat = DIALOG_DO_NOTHING;
            }
            BaseDialog dialog = null;
            //返却されたメッセージＩＤをもとに、ダイアログを画面中央にモーダル表示する。
            dialog = parentFrame.createDialog(this, DialogConstants.BUTTON_KIND_OK, resBO);
            dialog.showDialog();
        }
    }
    /**
     * <p>[概 要] 画面終わる時処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void closeFrame() {
        if (parentFrame != null) {
            // 親フレームを使用可能に設定
            parentFrame.setEnabled(true);
            // 親フレームを最前面に移動
            parentFrame.toFront();
        }
        this.dispose();
    }

    /**
     * <p>[概 要] ダイアログのボタン押下結果を受けます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newAnswer ボタン押下結果
     */
    public void receiveDialogAnswer(int newAnswer) {
        if (dialogStat == DIALOG_GAME_CLOSE) {
            parentFrame.setListUpdResBO(resBO);
            closeFrame();
        }
        if (dialogStat == DIALOG_RES_EXISTERR) {
            parentFrame.setListUpdResBO(resBO);
            closeFrame();
        }
    }

    /**
     * <p>[概 要] 画面終了時に呼ばれます。</p>
     * <p>[詳 細] サブクラスでは、画面生成時に登録した CS 間メッセージのリスナーを
     *            削除して下さい。その後に画面終了を実装して下さい。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public void closeActionPerformed() {
        closeFrame();
    }

    /**
     * <p>[概 要] アクションイベントの設定。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newE アクションイベント
     */
    public void actionPerformed(ActionEvent newE) {
        // 「ＯＫ」ボタン押下の時
        if (newE.getSource().equals(getButtonOk())) {
            reqBO = new OpeFstActSptListUpdReqBO();
            OpeFstActSptListTaioubunruiListBO taioubunruiData = new OpeFstActSptListTaioubunruiListBO();
            reqBO.setTaioubunruiData(taioubunruiData);
            //要求種別 パラメータの同項目を設定
            reqBO.setReqSbt(taiouSysalmCP.getReqSbt());
            //処理種別
            reqBO.setProcSbt(taiouSysalmCP.getProcSbt());
            //選択OPC
            reqBO.setSelectOpcSbtCd(taiouSysalmCP.getSelectOpcSbtCd());
            reqBO.setOpcSbtCd(taiouSysalmCP.getSelectOpcSbtCd());
            // messageID
            reqBO.setMessageId("BM0102");
            // 対応分類ＣＤ
            if (OpeFstActSptListTaiouNoticeInfoCP.PROCSBT_ADD == taiouSysalmCP.getProcSbt()) {
                taioubunruiData.setTaioubunruiCd(0);
            } else {
                OpeFstActSptListTaioubunruiListBO listBO = (OpeFstActSptListTaioubunruiListBO) taiouSysalmCP
                        .getTaioubunruiList().get(0);
                taioubunruiData.setTaioubunruiCd(listBO.getTaioubunruiCd());
            }
            // 対応分類名称
            taioubunruiData.setTaioubunruiNm(getTaioubunrai().getText());

            sendMessage(reqBO);
        }
        // 「キャンセル」ボタン押すの時
        if (newE.getSource().equals(getButtonCancel())) {
            closeActionPerformed();
        }
    }
    /**
     * <p>[概 要] 端末送信処理</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newReqMessage CS間メッセージ
     */
    public void sendMessage(AbstractCsMessage newReqMessage) {
        OpeFstActSptListExecThread thread = new OpeFstActSptListExecThread(this, newReqMessage);
        thread.start();
    }

}
