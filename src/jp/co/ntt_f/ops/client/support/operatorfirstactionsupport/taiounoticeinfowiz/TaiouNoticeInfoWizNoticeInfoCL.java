package jp.co.ntt_f.ops.client.support.operatorfirstactionsupport.taiounoticeinfowiz;

import java.awt.Rectangle;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.border.EtchedBorder;

import jp.co.ntt_f.ops.client.base.gui.AbstractFrame;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseButton;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseDialog;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseLabel;
import jp.co.ntt_f.ops.client.base.gui.widgets.BasePanel;
import jp.co.ntt_f.ops.client.base.util.ClientUtil;
import jp.co.ntt_f.ops.client.common.constants.DialogConstants;
import jp.co.ntt_f.ops.client.common.constants.ScreenColorConstants;
import jp.co.ntt_f.ops.client.support.operatorfirstactionsupport.common.AbstractWizPanel;
import jp.co.ntt_f.ops.client.support.operatorfirstactionsupport.common.StepPanel;
import jp.co.ntt_f.ops.client.support.operatorfirstactionsupport.opefstactsptlist.OpeFstActSptListCL;
import jp.co.ntt_f.ops.client.support.operatorfirstactionsupport.taiounoticeinfowiz.base.AbstractTaiouNoticeInfoWizCL;
import jp.co.ntt_f.ops.common.constants.TaioBunruiNoticeInfoCondFlgConstants;
import jp.co.ntt_f.ops.message.cs.support.operatorfirstactionsupport.taiounoticeinfowiz.TaiouNoticeInfoWizReqBO;

/**
 * <p>[概 要] アラーム作成ウィザード画面です。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>[履 歴] 2007/12/03 v3_2-35 新規</p>
 * <p>[履 歴] 2008/03/27 CW32-0410 SI修正</p>
 * <p>[履 歴] 2008/04/15 CW32-0475 SI修正</p>
 * <p>[履 歴] 2008/04/18 CW32-0480 SI修正</p>
 * <p>Copyright(c) 2007,2008 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2007/12/03 尹 星晋 初版
 * @author 2008/03/27 尹 星晋 CW32-0410 SI修正
 * @author 2008/04/15 胡 佳平 CW32-0475 SI修正
 * @author 2008/04/18 胡 佳平 CW32-0480 SI修正
 */
public class TaiouNoticeInfoWizNoticeInfoCL extends AbstractTaiouNoticeInfoWizCL implements
        ActionListener {
    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: TaiouNoticeInfoWizNoticeInfoCL.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";
    /**
     * 画面名称です。
     */
    static final String FUNCTION_NAME = "アラーム作成ウィザード";

    /**
     * アラーム条件名設定の場合
     */
    protected static final int ALMJOKENNM_PANEL = 0;

    /**
     * 対応分類の特定の場合
     */
    protected static final int TAIOUSYSALMTAIOUBUNRUI_PANEL = 1;

    /**
     * 資産管理会社の特定の場合
     */
    protected static final int SISANKAI_PANEL = 2;

    /**
     * 設備群・設備種別群の設定の場合
     */
    protected static final int SOTIGNSBTGN_PANEL = 3;

    /**
     * ビルの特定画面の場合
     */
    protected static final int BILL_PANEL = 4;

    /**
     * 設備・号器の特定の場合
     */
    protected static final int SETUBIGOKI_PANEL = 5;

    /**
     * 警報設定の場合
     */
    protected static final int KEIHOU_PANEL = 6;

    /**
     * 設定確認の場合
     */
    protected static final int CONFIRM_PANEL = 7;

    /**
     * アラーム作成ウィザードのパネルです。
     */
    private AbstractWizPanel[] rightPanel = new AbstractWizPanel[8];
    /**
     * <p> [概 要] コンストラクタです。</p>
     * <p> [詳 細] 特にありません。</p>
     * <p> [備 考] 特にありません。</p>
     * @param parent 親(フレーム)
     * @param taiouSysalmCP 対応分類・アラームウィザードの起動情報
     */
    public TaiouNoticeInfoWizNoticeInfoCL(AbstractFrame parent, TaiouNoticeInfoWizCP taiouSysalmCP) {
        super(parent, taiouSysalmCP);
        setDefaultCloseOperation(javax.swing.WindowConstants.DO_NOTHING_ON_CLOSE);
        initialize();
    }

    /**
     * <p>[概 要] 初期処理を実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void initialize() {

        //親フレームを判定
        if (parent != null) {
            //親フレームを使用不可能に設定
            parent.setEnabled(false);
        }
        stepIndex = 0;
        //機能IDを設定します。
        setFunctionId(FUNCTION_ID);
        //タイトルを設定
        this.setTitle(FUNCTION_NAME);

        //画面の中央
        this.setBounds(ClientUtil.getKeepRectangle(FUNCTION_ID, 855, 485));

        //コンテントパネルを内容設定
        this.setContentPane(getMainPane());

        //各個機能の画面持ち回りデータ設定
        initialize(taiouNoticeWizalmCP.getStartUpSbt());

        //起動元種別を設定します
        getTaiouSysAlmWizCLBO().setStartUpSbt(taiouNoticeWizalmCP.getStartUpSbt());

    }

    /**
     * <p>[概 要] アラーム作成ウィザードの初期処理を実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newStartUpSbt 起動元種別
     */
    private void initialize(int newStartUpSbt) {

        //画面間パラメータを元に画面持ち回りデータの設定
        getTaiouSysAlmWizCLBO().setStartUpSbt(taiouNoticeWizalmCP.getStartUpSbt());

        //選択ＯＰＣ
        getTaiouSysAlmWizCLBO().setSelectOpcSbtCd(taiouNoticeWizalmCP.getSelectOpcSbtCd());

        //対応分類ＣＤ／アラームＩＤ
        getTaiouSysAlmWizCLBO().getTaioualmBO().setTaioubunruiCdAlmId(taiouNoticeWizalmCP.getTaioubunruiCdAlmId());

        //起動元はオペレータ初動サポート一覧（変更）場合
        if (newStartUpSbt == TaiouNoticeInfoWizCLBO.STARTUPSBT_ARAMU_CHANGE) {
            //対応分類条件ＩＤ／アラーム条件ＩＤ
            getTaiouSysAlmWizCLBO().getTaioualmBO().setJokenId(taiouNoticeWizalmCP.getJokenId());
        }

        //対応分類・アラーム作成ウィザード要求BOです.
        TaiouNoticeInfoWizReqBO taiouSysAlmWizReqBO = new TaiouNoticeInfoWizReqBO();

        //画面持ち回りデータを元にリクエストパラメータの設定
        //初期元種別
        taiouSysAlmWizReqBO.setStartUpSbt(getTaiouSysAlmWizCLBO().getStartUpSbt());

        //要求種別
        taiouSysAlmWizReqBO.setReqSbt(1); //１：初期表示を設定

        //チェック種別
        taiouSysAlmWizReqBO.setChkSbt(0); //０：なし

        //選択ＯＰＣ
        taiouSysAlmWizReqBO.setSelectOpcSbtCd(getTaiouSysAlmWizCLBO().getSelectOpcSbtCd());
        taiouSysAlmWizReqBO.setOpcSbtCd(getTaiouSysAlmWizCLBO().getSelectOpcSbtCd());

        // メッセージID
        taiouSysAlmWizReqBO.setMessageId("BM0201");

        //対応分類ＣＤ／アラームＩＤ
        long taioubunruiCdAlmId = getTaiouSysAlmWizCLBO().getTaioualmBO().getTaioubunruiCdAlmId();
        taiouSysAlmWizReqBO.getKeyData().setTaioubunruiCdAlmId(taioubunruiCdAlmId);

        if (getTaiouSysAlmWizCLBO().getStartUpSbt() == TaiouNoticeInfoWizCLBO.STARTUPSBT_ARAMU_CHANGE) {
            //対応分類条件ID／アラーム設定条件ID
            taiouSysAlmWizReqBO.getKeyData().setJokenId(getTaiouSysAlmWizCLBO().getTaioualmBO().getJokenId());
        }

        sendMessage(taiouSysAlmWizReqBO);
    }
    /**
     * <p>[概 要] rightパネルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param index stepindex
     * @return rightトパネル
     */
    protected AbstractWizPanel getRightPanel(int index) {
        if (rightPanel[index] == null) {
            switch (index) {
            case ALMJOKENNM_PANEL:
                // アラームの条件名設定画面
                rightPanel[ALMJOKENNM_PANEL] = new TaiouNoticeInfoWizNoticeInfoJokenNmSetupPanel(this);
                getMainPane().add(rightPanel[ALMJOKENNM_PANEL] , null);
                break;
            case TAIOUSYSALMTAIOUBUNRUI_PANEL:
                // 対応分類の特定画面
                rightPanel[TAIOUSYSALMTAIOUBUNRUI_PANEL] = new TaiouNoticeInfoWizTaioubunruiSetupPanel(this);
                getMainPane().add(rightPanel[TAIOUSYSALMTAIOUBUNRUI_PANEL] , null);
                break;
            case SISANKAI_PANEL:
                // 資産管理会社の特定画面
                rightPanel[SISANKAI_PANEL] = new TaiouNoticeInfoWizSisnkaiSetupPanel(this);
                getMainPane().add(rightPanel[SISANKAI_PANEL] , null);
                break;
            case SOTIGNSBTGN_PANEL:
                // 設備群・設備種別群の設定画面
                rightPanel[SOTIGNSBTGN_PANEL] = new TaiouNoticeInfoWizSotignSbtgnSetupPanel(this);
                getMainPane().add(rightPanel[SOTIGNSBTGN_PANEL] , null);
                break;
            case BILL_PANEL:
                // ビルの特定画面
                rightPanel[BILL_PANEL] = new TaiouNoticeInfoBillSetupPanel(this);
                getMainPane().add(rightPanel[BILL_PANEL] , null);
                break;
            case SETUBIGOKI_PANEL:
                // 設備・号器の特定画面
                rightPanel[SETUBIGOKI_PANEL] = new TaiouNoticeInfoWizSetubiGokiSetupPanel(this);
                getMainPane().add(rightPanel[SETUBIGOKI_PANEL] , null);
                break;
            case KEIHOU_PANEL:
                // 警報設定画面
                rightPanel[KEIHOU_PANEL] = new TaiouNoticeInfoWizKeihouSetupPanel(this);
                getMainPane().add(rightPanel[KEIHOU_PANEL] , null);
                break;
            case CONFIRM_PANEL:
                // 設定確認画面
                rightPanel[CONFIRM_PANEL] = new TaiouNoticeInfoWizSetupConfirmPanel(this);
                getMainPane().add(rightPanel[CONFIRM_PANEL] , null);
                break;
            default:
                break;
            }
        }
        return rightPanel[index];
    }
    /**
     * <p>[概 要] stepの修正します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param index 番号
     */
    private void changeStep(int index) {
        setLeftItem(index);
        getRightPanel(stepIndex).setVisible(false);
        stepIndex = index;
        getRightPanel(index).setVisible(true);
        getMainPane().repaint();
    }
    /**
     * <p>[概 要] コンテントパネルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return コンテントパネル
     */
    private BasePanel getMainPane() {
        if (mainPane == null) {
            mainPane = new BasePanel();
            mainPane.setLayout(null);
            mainPane.add(getHeadPanel(), null);
            mainPane.add(getStepPanel(), null);
            mainPane.add(getRightPanel(0), null);
            mainPane.add(getButtonPanel(), null);

        }
        return mainPane;
    }

    /**
     * <p>[概 要] ステップパネルの項目を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param index 番号
     */
    private void setLeftItem(int index) {
        for (int i = 0; i <= index - 1; i++) {
            getStepPanel().setIconType(i, StepPanel.ICON_TYPE_AFTER);
        }
        getStepPanel().setIconType(index, StepPanel.ICON_TYPE_NOW);
        for (int i = index + 1; i < 8; i++) {
            getStepPanel().setIconType(i, StepPanel.ICON_TYPE_BEFORE);
        }
        // 条件区分は対応分類の特定の場合、資産管理会社の特定、設備群・設備種別群の設定
        // ビルの特定、設備・号器の特定、警報設定のステップは「×」の表示する
        if (getTaiouSysAlmWizCLBO().getTaioualmBO().getJokenKbn() == 3 && index == TAIOUSYSALMTAIOUBUNRUI_PANEL
                || getTaiouSysAlmWizCLBO().getTaioualmBO().getJokenKbn() == 3 && index == CONFIRM_PANEL) {
            getStepPanel().setIconType(SISANKAI_PANEL,
                    StepPanel.ICON_TYPE_DISABLE);
            getStepPanel().setIconType(SOTIGNSBTGN_PANEL,
                    StepPanel.ICON_TYPE_DISABLE);
            getStepPanel().setIconType(BILL_PANEL, StepPanel.ICON_TYPE_DISABLE);
            getStepPanel().setIconType(SETUBIGOKI_PANEL,
                    StepPanel.ICON_TYPE_DISABLE);
            getStepPanel().setIconType(KEIHOU_PANEL,
                    StepPanel.ICON_TYPE_DISABLE);
        } else {
            // CW32-0480 SI修正開始
            // if (getTaiouSysAlmWizCLBO().getTaioualmBO().getJokenKbn() == 0 && index == KEIHOU_PANEL
            //         || getTaiouSysAlmWizCLBO().getTaioualmBO().getJokenKbn() == 0 && index == CONFIRM_PANEL) {
            // 条件区分は共通、設定対象は資産管理会社の特定、設備群・設備種別群の設、警報設定、設定確認の場合
            // ステップビルの特定と設備・号器の特定は「×」の表示する
            if (getTaiouSysAlmWizCLBO().getTaioualmBO().getJokenKbn() == 0
                    && (index == SISANKAI_PANEL || index == SOTIGNSBTGN_PANEL
                            || index == KEIHOU_PANEL || index == CONFIRM_PANEL)) {
            // CW32-0480 SI修正終了
            getStepPanel().setIconType(TAIOUSYSALMTAIOUBUNRUI_PANEL,
                    StepPanel.ICON_TYPE_DISABLE);
            getStepPanel().setIconType(BILL_PANEL, StepPanel.ICON_TYPE_DISABLE);
            getStepPanel().setIconType(SETUBIGOKI_PANEL,
                    StepPanel.ICON_TYPE_DISABLE);
            // ビルの特定にて、「次にビルの警報を設定する」が選ばれた状態
            } else if (getTaiouSysAlmWizCLBO().getBillstep() == 1 && index == KEIHOU_PANEL
                    || getTaiouSysAlmWizCLBO().getBillstep() == 1 && index == CONFIRM_PANEL) {
            getStepPanel().setIconType(TAIOUSYSALMTAIOUBUNRUI_PANEL,
                    StepPanel.ICON_TYPE_DISABLE);
            getStepPanel().setIconType(SETUBIGOKI_PANEL,
                    StepPanel.ICON_TYPE_DISABLE);
            // アラーム条件名設定以外のステップの場合
            } else if (index != ALMJOKENNM_PANEL) {
            getStepPanel().setIconType(TAIOUSYSALMTAIOUBUNRUI_PANEL,
                    StepPanel.ICON_TYPE_DISABLE);
            }
        }

    }
    /**
     * <p>[概 要] headlabel１行目を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return headlabel
     */
    public BaseLabel getHead1Label() {
        if (head1Label == null) {
            head1Label = new BaseLabel();
            head1Label.setBounds(5, 5, 800, 15);
        }
        return head1Label;
    }
    /**
     * <p>[概 要] headlabel２行目を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return headlabel
     */
    public BaseLabel getHead2Label() {
        if (head2Label == null) {
            head2Label = new BaseLabel();
            head2Label.setBounds(5, 20, 800, 15);
        }
        return head2Label;
    }
    /**
     * <p>[概 要] ガイダンスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return headトペイン
     */
    private BasePanel getHeadPanel() {
        if (headPanel == null) {
            headPanel = new BasePanel();
            headPanel.setBounds(0, 0, 1017, 45);
            headPanel.setBackground(ScreenColorConstants.BACK_GUIDANCE);
            headPanel.setLayout(null);
            headPanel.add(getHead1Label(), null);
            headPanel.add(getHead2Label(), null);
            headPanel.setBorder(new EtchedBorder());
        }
        return headPanel;
    }
    /**
     * <p>[概 要] ダイアログのボタン押下結果を受けます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newAnswer ボタン押下結果
     */
    public void receiveDialogAnswer(int newAnswer) {
        //画面閉じるの場合
        if (dialogType == DIALOG_GAMEN_CLOSE_CONFIRM) {
            if (newAnswer == DialogConstants.YES_OPTION) {
                taiouNoticeWizResCP = new TaiouNoticeInfoWizResCP();
                taiouNoticeWizResCP.setProcResult(TaiouNoticeInfoWizResCP.PROCRESULT_CANCEL);
                //画面終わる
                closeFrame();
            }
        }
        // 処理結果削除済み場合
        if (dialogType == DIALOG_PROCRESULT_EXISTERR) {
            if (newAnswer == DialogConstants.BUTTON_KIND_OK) {
                taiouNoticeWizResCP = new TaiouNoticeInfoWizResCP();
                taiouNoticeWizResCP.setProcResult(TaiouNoticeInfoWizResCP.PROCRESULT_EXISTERR);
                //画面終わる
                closeFrame();
            }
        }
        // 処理結果条件削除済み場合
        if (dialogType == DIALOG_PROCRESULT_EXISTERR_JOKEN) {
            if (newAnswer == DialogConstants.BUTTON_KIND_OK) {
                taiouNoticeWizResCP = new TaiouNoticeInfoWizResCP();
                taiouNoticeWizResCP.setProcResult(TaiouNoticeInfoWizResCP.PROCRESULT_EXISTERR_JOKEN);
                //画面終わる
                closeFrame();
            }
        }
        // 処理結果異常（正常以外）の場合
        if (dialogType == DIALOG_PROCRESULT_ERR) {
            if (newAnswer == DialogConstants.BUTTON_KIND_OK) {
                taiouNoticeWizResCP = new TaiouNoticeInfoWizResCP();
                taiouNoticeWizResCP.setProcResult(TaiouNoticeInfoWizResCP.PROCRESULT_ERR);
                //画面終わる
                closeFrame();
            }
        }
        // CW32-0475 SI追加開始
        // 設定確認画面エラーの場合
        if (dialogType == DIALOG_CONFIRM_ERR) {
            if (newAnswer == DialogConstants.BUTTON_KIND_OK) {
                // 設定確認画面の場合
                if (getRightPanel(stepIndex) instanceof TaiouNoticeInfoWizSetupConfirmPanel) {
                    // 設定確認画面のエラー処理を呼び出す
                    ((TaiouNoticeInfoWizSetupConfirmPanel)getRightPanel(stepIndex)).setConfirmErr();
                }
            }
        }
        // CW32-0475 SI追加終了
        //画面戻るの場合
        if (dialogType == DIALOG_RETURN) {
            if (newAnswer == DialogConstants.BUTTON_KIND_OK) {
                if (stepIndex == KEIHOU_PANEL) {
                    if (getTaiouSysAlmWizCLBO().getTaioualmBO().getJokenKbn()
                            == TaioBunruiNoticeInfoCondFlgConstants.JOKEN_KBN_COMMON) {
                        changeStep(stepIndex - 3);
                    } else if (getTaiouSysAlmWizCLBO().getTaioualmBO().getJokenKbn()
                            == TaioBunruiNoticeInfoCondFlgConstants.JOKEN_KBN_BILL) {
                        changeStep(stepIndex - 2);
                    } else {
                        changeStep(stepIndex - 1);
                    }
                } else if (stepIndex == SISANKAI_PANEL) {
                    changeStep(stepIndex - 2);
                } else {
                    changeStep(stepIndex - 1);
                }
                getRightPanel(stepIndex).dispPanel();
            }
        }
    }

    /**
     * <p>[概 要] 画面終わる時処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    protected void closeFrame() {
        if (parent != null) {
            // 親フレームを使用可能に設定
            parent.setEnabled(true);
            // 親フレームを最前面に移動
            parent.toFront();
            //親にパラメタ設定
            ((OpeFstActSptListCL)parent).setTaiouSysalmWizResCP(taiouNoticeWizResCP);
        }
        // 画面size保存
        ClientUtil.setKeepRectangle(this.getFunctionId(), this.getBounds());
        this.dispose();
    }

    /**
     * <p>[概 要] 画面終了時に呼ばれます。</p>
     * <p>[詳 細] サブクラスでは、画面生成時に登録した CS 間メッセージのリスナーを 削除して下さい。その後に画面終了を実装して下さい。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public void closeActionPerformed() {
        BaseDialog dialog = null;
        dialogType = DIALOG_GAMEN_CLOSE_CONFIRM;
        dialog = BaseDialog.createDialog(this,
                                        getFunctionName(),
                                        null,
                                        DialogConstants.BUTTON_KIND_YESNO,
                                        DialogConstants.MESSAGE_KIND_QUESTION, "CM06004");
        dialog.showDialog();
    }

    /**
     * <p>[概 要] アクションイベントの設定。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newE アクションイベント
     */
    public void actionPerformed(ActionEvent newE) {
        // 「キャンセル」ボタン押下の場合
        if (newE.getSource().equals(getCancelButton())) {
            this.closeActionPerformed();
        }
        // 「次へ」ボタン押下の場合
        if (newE.getSource().equals(getNextButton())) {
            getRightPanel(stepIndex).nextBtnActionPerfomced();
            //対応分類でアラームを設定する」が選ばれた状態
            if (getTaiouSysAlmWizCLBO().getTaioualmBO().getJokenKbn() == 3
                    && stepIndex == TAIOUSYSALMTAIOUBUNRUI_PANEL) {
                changeStep(stepIndex + 6);
            } else if (getTaiouSysAlmWizCLBO().getTaioualmBO().getJokenKbn() != 3
                    && stepIndex == ALMJOKENNM_PANEL) {
                changeStep(stepIndex + 2);
            } else {

                //全設備または特定の設備会社の設備の警報に対して一括で対応分類を設定するが選ばれた状態
                if (getTaiouSysAlmWizCLBO().getTaioualmBO().getJokenKbn() == 0
                        && stepIndex == SOTIGNSBTGN_PANEL) {
                    changeStep(stepIndex + 3);
                //ビルの特定にて、「次にビルの警報を設定する」が選ばれた状態
                } else {
                    if (getTaiouSysAlmWizCLBO().getBillstep() == 1
                        && stepIndex == BILL_PANEL) {
                        changeStep(stepIndex + 2);
                    } else {
                        changeStep(stepIndex + 1);
                    }
                }
            }
            getRightPanel(stepIndex).dispPanel();
        }
        // 「戻る」ボタン押下の場合
        if (newE.getSource().equals(getPreviewButton())) {
            getRightPanel(stepIndex).previewActionPerfomced();
            //対応分類でアラームを設定する」が選ばれた状態
            if (getTaiouSysAlmWizCLBO().getBeforejokenKbn() == 3
                    && stepIndex == CONFIRM_PANEL) {
                changeStep(stepIndex - 6);
            } else if (getTaiouSysAlmWizCLBO().getBeforejokenKbn() != 3
                    && stepIndex == SISANKAI_PANEL) {
                changeStep(stepIndex - 2);
            } else {
                //全設備または特定の設備会社の設備の警報に対して一括で対応分類を設定する」が選ばれた状態
                if (getTaiouSysAlmWizCLBO().getBeforejokenKbn() == 0
                        && stepIndex == KEIHOU_PANEL) {
                    changeStep(stepIndex - 3);
                //ビルの特定にて、「次にビルの警報を設定する」が選ばれた状態で、ビルの特定にて「次へ」ボタンをクリック
                } else {
                    if (getTaiouSysAlmWizCLBO().getBeforeBillstep() == 1
                        && stepIndex == KEIHOU_PANEL) {
                        changeStep(stepIndex - 2);
                    } else {
                        changeStep(stepIndex - 1);
                    }
                }
            }
            getRightPanel(stepIndex).dispPanel();
        }

        // 「登録」ボタン押下の場合
        if (newE.getSource().equals(getRegisterButton())) {
            updateTaiouSysalmThrld();
        }
    }

    /**
     * <p>[概 要] ステップパネルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ステップパネル
     */
    private StepPanel getStepPanel() {
        if (stepPanel == null) {

            String stepPanelTitle = "アラーム設定ステップ";
            //CW32-0410SI修正開始
            //String[] stepNames = {"アラーム条件名設定", "対応分類の特定", "資産管理会社の設定",
            //        "設備群・設備種別群の特定", "ビルの特定", "設備･号器の設定", "警報設定", "設定確認"};
            String[] stepNames = {"アラーム条件名設定", "対応分類の特定", "資産管理会社の特定",
                    "設備群・設備種別群の特定", "ビルの特定", "設備･号器の特定", "警報設定", "設定確認"};
            //CW32-0410SI修正終了
            int[] panelTypes = {StepPanel.ICON_TYPE_BEFORE,
                    StepPanel.ICON_TYPE_BEFORE, StepPanel.ICON_TYPE_BEFORE,
                    StepPanel.ICON_TYPE_BEFORE, StepPanel.ICON_TYPE_BEFORE,
                    StepPanel.ICON_TYPE_BEFORE, StepPanel.ICON_TYPE_BEFORE,
                    StepPanel.ICON_TYPE_BEFORE};

            stepPanel = new StepPanel(new Rectangle(0, 40, 200, 370),
                    stepPanelTitle, stepNames, panelTypes);
            changeStep(0);
        }
        return stepPanel;
    }

    /**
     * <p>[概 要] ボタンパネルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ボタンパネル
     */
    private BasePanel getButtonPanel() {
        if (buttonPanel == null) {
            buttonPanel = new BasePanel();
            buttonPanel.setLayout(null);
            buttonPanel.setBounds(0, 410, 1017, 50);
            buttonPanel.add(getCancelButton());
            buttonPanel.add(getPreviewButton());
            buttonPanel.add(getNextButton());
            buttonPanel.add(getRegisterButton());
        }
        return buttonPanel;
    }

    /**
     * <p>[概 要] キャンセルボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return キャンセルボタン
     */
    public BaseButton getCancelButton() {
        if (cancelButton == null) {
            cancelButton = new BaseButton();
            cancelButton.setLocation(335, 10);
            cancelButton.setText("キャンセル");
            cancelButton.addActionListener(this);
        }
        return cancelButton;
    }

    /**
     * <p>[概 要] 戻るのボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 戻るボタン
     */
    public BaseButton getPreviewButton() {
        if (backButton == null) {
            backButton = new BaseButton();
            backButton.setLocation(485, 10);
            backButton.setText("戻る");
            backButton.setEnabled(false);
            backButton.addActionListener(this);
        }
        return backButton;
    }

    /**
     * <p>[概 要] 次へのボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 次へボタン
     */
    public BaseButton getNextButton() {
        if (nextButton == null) {
            nextButton = new BaseButton();
            nextButton.setLocation(605, 10);
            nextButton.setText("次へ");
            nextButton.addActionListener(this);
        }
        return nextButton;
    }

    /**
     * <p>[概 要] 登録ボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 登録ボタン
     */
    public BaseButton getRegisterButton() {
        if (registButton == null) {
            registButton = new BaseButton();
            registButton.setLocation(725, 10);
            registButton.setText("登録");
            registButton.setEnabled(false);
            registButton.addActionListener(this);
        }
        return registButton;
    }

    /**
     * <p>[概 要] 画面名称を返しする/p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 画面名称
     */
    public String getFunctionName() {
        return FUNCTION_NAME;
    }
}

/*
 * $Log: TaiouNoticeInfoWizNoticeInfoCL.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */