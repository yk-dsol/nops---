package jp.co.ntt_f.ops.client.support.operatorfirstactionsupport.kannithrhldwiz;

import java.awt.Rectangle;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.Timestamp;
import java.util.Calendar;

import javax.swing.border.EtchedBorder;

import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;
import jp.co.ntt_f.ops.client.base.gui.AbstractFrame;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseButton;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseDialog;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseLabel;
import jp.co.ntt_f.ops.client.base.gui.widgets.BasePanel;
import jp.co.ntt_f.ops.client.base.util.ClientUtil;
import jp.co.ntt_f.ops.client.common.constants.DialogConstants;
import jp.co.ntt_f.ops.client.common.constants.ScreenColorConstants;
import jp.co.ntt_f.ops.client.support.operatorfirstactionsupport.common.AbstractWizPanel;
import jp.co.ntt_f.ops.client.support.operatorfirstactionsupport.common.AbstractWizardFrame;
import jp.co.ntt_f.ops.client.support.operatorfirstactionsupport.common.StepPanel;
import jp.co.ntt_f.ops.client.support.operatorfirstactionsupport.noticeinfo.NoticeInfoCL;
import jp.co.ntt_f.ops.client.support.operatorfirstactionsupport.opefstactsptlist.OpeFstActSptListCL;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.message.cs.support.operatorfirstactionsupport.common.OpeFstActSptComComboListGetResBO;
import jp.co.ntt_f.ops.message.cs.support.operatorfirstactionsupport.kannithrhldwiz.KanniThrhldEnBO;
import jp.co.ntt_f.ops.message.cs.support.operatorfirstactionsupport.kannithrhldwiz.KanniThrhldWizReqBO;
import jp.co.ntt_f.ops.message.cs.support.operatorfirstactionsupport.kannithrhldwiz.KanniThrhldWizResBO;

/**
 * <p>[概 要] 簡易しきい値作成ウィザード画面</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] </p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2007/12/04 v3_2-35 新規</p>
 * <p>[履 歴] 2008/03/27 CW32-0409 SI修正</p>
 * <p>[履 歴] 2008/04/15 CW32-0475 SI修正</p>
 * <p>[履 歴] 2008/04/26 CW32-0494 SI修正</p>
 * <p>Copyright(c) 2007,2008 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2007/12/04 胡 佳平 初版
 * @author 2008/03/27 胡 佳平 CW32-0409 SI修正
 * @author 2008/04/15 胡 佳平 CW32-0475 SI修正
 * @author 2008/04/26 胡 佳平 CW32-0494 SI修正
 */
public class KanniThrhldWizCL extends AbstractWizardFrame implements ActionListener {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: KanniThrhldWizCL.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";
    /**
     * 機能IDに画面IDを設定します。
     */
    static final String FUNCTION_ID = "M020201";

    /**
     * 画面名称です。
     */
    static final String FUNCTION_NAME = "簡易しきい値作成ウィザード";
    /**
     * ウィザード画面数
     */
    static final int PANELNUM = 5;
    /**
     * mainパネルです。
     */
    protected BasePanel mainPane = null;
    /**
     * headパネルです。
     */
    protected BasePanel headPanel = null;
    /**
     * headラベル1行目です。
     */
    protected BaseLabel head1Label = null;
    /**
     * headラベル2行目です。
     */
    private BaseLabel head2Label = null;
    /**
     * ステップパネルです。
     */
    protected StepPanel stepPanel = null;
    /**
     * ウィザードパネルです。
     */
    protected AbstractWizPanel[] rightPanel = new AbstractWizPanel[5];
    /**
     * ボタンのパネルです。
     */
    protected BasePanel buttonPanel = null;
    /**
     * キャンセルボタンです。
     */
    protected BaseButton cancelButton = null;
    /**
     * 戻るボタンです。
     */
    protected BaseButton previewButton = null;
    /**
     * 次へボタンです。
     */
    protected BaseButton nextButton = null;
    /**
     * 登録ボタンです。
     */
    protected BaseButton registerButton = null;
    /**
     * 画面閉じるの場合
     */
    protected static final int DIALG_GAMEN_CLOSE = 0;
    /**
     * 今表示の内容の番号です。
     */
    protected int stepIndex = NullValueConstants.INT_NULL;
    /**
     * 親(フレーム)を設定します。
     */
    protected AbstractFrame parent = null;
    /**
     * 簡易しきい値ウィザードの起動情報です
     */
    protected KanniThrhldWizCP kaniCP = null;
    /**
     * 簡易しきい値ウィザードの結果情報です
     */
    protected KanniThrhldResCP resCP = null;
    /**
     * 簡易しきい値作成ウィザード画面持ち回りデータです。
     */
    protected KanniThrhldWizCLBO kanniThrhldWizCLBO = null;
    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param parent 親(フレーム)
     * @param kaniCP 簡易しきい値ウィザードの起動情報
     */
    public KanniThrhldWizCL(AbstractFrame parent, KanniThrhldWizCP kaniCP) {
        super();
        setDefaultCloseOperation(javax.swing.WindowConstants.DO_NOTHING_ON_CLOSE);
        this.parent = parent;
        this.kaniCP = kaniCP;
        initialize();
    }
    /**
     * <p>[概 要] 初期処理を実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void initialize() {
        stepIndex = 0;
        // 機能IDを設定します。
        setFunctionId(FUNCTION_ID);
        // タイトルを設定
        this.setTitle(FUNCTION_NAME);
        // 画面の中央
        this.setBounds(ClientUtil.getKeepRectangle(FUNCTION_ID, 940 + 21 + 10, 482 + 8 - 15));

        // コンテントパネルを内容設定
        this.setContentPane(getMainPane());
        // 親フレームを判定
        if (parent != null) {
            // 親フレームを使用不可能に設定
            parent.setEnabled(false);
        }
        // 各個起動元の初期内容設定
        initStartUpSbt();
    }
    /**
     * <p>[概 要] 各個起動元の初期内容設定</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void initStartUpSbt() {
        // 起動元種別を設定します
        getKanniThrhldWizCLBO().setStartUpSbt(kaniCP.getStartUpSbt());
        // 選択ＯＰＣ
        getKanniThrhldWizCLBO().setSelectOpcSbtCd(kaniCP.getSelectOpcSbtCd());
        if (kaniCP.getStartUpSbt() == KanniThrhldWizCP.STARTUPSBT_OPERATOR_FIRSTACTION_ADD
                || kaniCP.getStartUpSbt() == KanniThrhldWizCP.STARTUPSBT_REGINTMEASDISP_ADD) {
            // 現在日付取得処理
            Calendar cal = Calendar.getInstance();
            // 終了予定日時
            // 現在日付 + 1日
            cal.add(Calendar.DATE, 1);
            cal.set(Calendar.HOUR_OF_DAY, 0);  // 時のクリア
            cal.set(Calendar.MINUTE, 0);       // 分のクリア
            cal.set(Calendar.SECOND, 0);       // 秒のクリア
            cal.set(Calendar.MILLISECOND, 0);  // ミリ秒のクリア

            Timestamp endYtiTime = new Timestamp(cal.getTimeInMillis());

            getKanniThrhldWizCLBO().getEnData().setEndYtiTime(endYtiTime);
            if (kaniCP.getStartUpSbt() == KanniThrhldWizCP.STARTUPSBT_OPERATOR_FIRSTACTION_ADD) {
                getRightPanel(0).dispPanel();
            }
        }
        // 起動元はオペレータ初動サポート一覧（変更）場合
        if (kaniCP.getStartUpSbt() == KanniThrhldWizCP.STARTUPSBT_OPERATOR_FIRSTACTION_CHANGE
                || kaniCP.getStartUpSbt() == KanniThrhldWizCP.STARTUPSBT_REGINTMEASDISP_ADD) {

            // 簡易しきい値作成ウィザード要求BOです.
            KanniThrhldWizReqBO kanniThrhldWizReqBO = new KanniThrhldWizReqBO();
            //簡易しきい値作成ウィザード画面持ち回データ
            KanniThrhldWizCLBO wizCLBO = getKanniThrhldWizCLBO();

            // 面持ち回りデータの同項目を設定
            wizCLBO.setStartUpSbt(getKanniThrhldWizCLBO().getStartUpSbt());
            kanniThrhldWizReqBO.setStartUpSbt(getKanniThrhldWizCLBO().getStartUpSbt());
            // 要求種別
            kanniThrhldWizReqBO.setReqSbt(KanniThrhldWizReqBO.REQSBT_INIT);   // １：初期表示を設定

            // チェック種別
            kanniThrhldWizReqBO.setChkSbt(0);   // ０：なし

            // 選択ＯＰＣ
            wizCLBO.setSelectOpcSbtCd(kaniCP.getSelectOpcSbtCd());
            kanniThrhldWizReqBO.setSelectOpcSbtCd(kaniCP.getSelectOpcSbtCd());
            kanniThrhldWizReqBO.setOpcSbtCd(kaniCP.getSelectOpcSbtCd());
            // オペレータ初動サポート一覧（変更）
            if (kaniCP.getStartUpSbt() == KanniThrhldWizCP.STARTUPSBT_OPERATOR_FIRSTACTION_CHANGE) {
                // 簡易しきい値管理ID
                getKanniThrhldWizCLBO().getEnData().setKanniShikiiId(kaniCP.getKanniShikiiId());
                // 簡易しきい値管理ID
                kanniThrhldWizReqBO.getKeyEnData().setKanniShikiiId(
                        getKanniThrhldWizCLBO().getEnData()
                                .getKanniShikiiId());
            // 定間隔計測（新規）
            } else if (kaniCP.getStartUpSbt() == KanniThrhldWizCP.STARTUPSBT_REGINTMEASDISP_ADD) {
                // 監視装置ID
                getKanniThrhldWizCLBO().getEnData().setSotiId(kaniCP.getSotiId());
                // 監視装置ID
                kanniThrhldWizReqBO.getKeyEnData().setSotiId(
                        getKanniThrhldWizCLBO().getEnData().getSotiId());
            }
            kanniThrhldWizReqBO.setMessageId("BM0204");
            sendMessage(kanniThrhldWizReqBO);
        // アラーム通知（再設定）
        } else if (kaniCP.getStartUpSbt() == KanniThrhldWizCP.STARTUPSBT_ALARM_NOTICE_RESETUP) {
            // 簡易しきい値管理ID
            getKanniThrhldWizCLBO().getEnData().setKanniShikiiId(kaniCP.getKanniShikiiId());
            // 簡易しきい値名称
            getKanniThrhldWizCLBO().getEnData().setKanniShikiiNm(kaniCP.getKanniShikiiNm());
            // 連絡先
            getKanniThrhldWizCLBO().getEnData().setRenrakuNm(kaniCP.getRenrakuNm());
            // 通知内容
            getKanniThrhldWizCLBO().getEnData().setTuchiNm(kaniCP.getTuchiNm());
            // 終了予定日時
            getKanniThrhldWizCLBO().getEnData().setEndYtiTime(kaniCP.getEndYtiTime());
            // 通知端末種別CD
            getKanniThrhldWizCLBO().getEnData().setTermTuchi(kaniCP.getTermTuchi());
            // ビルID
            getKanniThrhldWizCLBO().getEnData().setBillId(kaniCP.getBillId());
            // 監視装置ID
            getKanniThrhldWizCLBO().getEnData().setSotiId(kaniCP.getSotiId());
            // 計測内容CD
            getKanniThrhldWizCLBO().getEnData().setKeisokuCd(kaniCP.getKeisokuCd());
            // 簡易しきい値指定区分
            getKanniThrhldWizCLBO().getEnData().setKanniKubun(kaniCP.getKanniKubun());
            // 簡易しきい値上限値
            getKanniThrhldWizCLBO().getEnData().setKanniUpValue(kaniCP.getKanniUpValue());
            // 簡易しきい値下限値
            getKanniThrhldWizCLBO().getEnData().setKanniDownValue(kaniCP.getKanniDownValue());
            // 上限逸脱継続時間
            getKanniThrhldWizCLBO().getEnData().setKanniUpKeizoku(kaniCP.getKanninUpKeizoku());
            // 下限逸脱継続時間
            getKanniThrhldWizCLBO().getEnData().setKanninDownKeizoku(kaniCP.getKanninDownKeizoku());
            // 県域支店名称
            getKanniThrhldWizCLBO().setEigyoNm(kaniCP.getEigyoNm());
            // サービスセンタ名称
            getKanniThrhldWizCLBO().setScNm(kaniCP.getScNm());
            //ビル名称
            getKanniThrhldWizCLBO().setBillNm(kaniCP.getBillNm());
            // 変更前ビルＩＤ
            getKanniThrhldWizCLBO().setBeforeBillId(kaniCP.getBillId());
            // 設置フロア名称
            getKanniThrhldWizCLBO().setFloorNm(kaniCP.getFloorNm());
            // 変更前監視装置ＩＤ
            getKanniThrhldWizCLBO().setBeforeSotiId(kaniCP.getSotiId());
            // 監視装置名称（共有＋個別）
            getKanniThrhldWizCLBO().setSotNm(kaniCP.getSotNm());
            // 号器
            getKanniThrhldWizCLBO().setGoKi(kaniCP.getGoki());
            // 計測内容名称
            getKanniThrhldWizCLBO().setKeisokuNm(kaniCP.getKeisokuNm());
            // 極性
            getKanniThrhldWizCLBO().setKyokuseiNm(kaniCP.getKyokuseiNm());
            // 計測単位名称
            getKanniThrhldWizCLBO().setKeisokutaniNm(kaniCP.getKeisokutaniNm());
            // 画面の内容表示
            getRightPanel(0).dispPanel();
        }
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
            case 0:
                // 簡易しきい値通知情報設定画面
                rightPanel[0] = new KanniThrhldWizNoticeInfoSetupPanel(this);
                getMainPane().add(rightPanel[0] , null);
                break;
            case 1:
                // オペレータ初動サポート一覧（新規）
                if (getKanniThrhldWizCLBO().getStartUpSbt() == KanniThrhldWizCP.STARTUPSBT_OPERATOR_FIRSTACTION_ADD) {
                    // ビルの特定画面
                    rightPanel[1] = new KanniThrhldWizBillSetupPanel(this);
                } else {
                    // しきい値設定画面内容設定する。
                    rightPanel[1] = new KanniThrhldWizThrhldSetupPanel(this);
                }
                getMainPane().add(rightPanel[1] , null);
                break;
            case 2:
                // オペレータ初動サポート一覧（新規）
                if (getKanniThrhldWizCLBO().getStartUpSbt() == KanniThrhldWizCP.STARTUPSBT_OPERATOR_FIRSTACTION_ADD) {
                    // 設備・号器の特定画面
                    rightPanel[2] = new KanniThrhldWizSetubiGokiSetupPanel(this);
                } else {
                    // 設定確認画面。
                    rightPanel[2] = new KanniThrhldWizSetupConfirmPanel(this);
                }
                getMainPane().add(rightPanel[2] , null);
                break;
            case 3:
                // オペレータ初動サポート一覧（新規）
                if (getKanniThrhldWizCLBO().getStartUpSbt() == KanniThrhldWizCP.STARTUPSBT_OPERATOR_FIRSTACTION_ADD) {
                    // しきい値設定画面
                    rightPanel[3] = new KanniThrhldWizThrhldSetupPanel(this);
                }
                getMainPane().add(rightPanel[3] , null);
                break;
            case 4:
                // オペレータ初動サポート一覧（新規）
                if (getKanniThrhldWizCLBO().getStartUpSbt() == KanniThrhldWizCP.STARTUPSBT_OPERATOR_FIRSTACTION_ADD) {
                    // 設定確認画面
                    rightPanel[4] = new KanniThrhldWizSetupConfirmPanel(this);
                }
                getMainPane().add(rightPanel[4] , null);
                break;
            default:
                break;
            }
        }
        return rightPanel[index];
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
            try {
                getRightPanel(stepIndex).nextBtnActionPerfomced();
                changeStep(stepIndex + 1);
                getRightPanel(stepIndex).dispPanel();
            } catch (NumberFormatException e) {
                // チェックエラーの場合は遷移できない
            }

        }
        // 「戻る」ボタン押下の場合
        if (newE.getSource().equals(getPreviewButton())) {
            getRightPanel(stepIndex).previewActionPerfomced();
            changeStep(stepIndex - 1);
            getRightPanel(stepIndex).dispPanel();
        }
        // 「登録」ボタン押下の場合
        if (newE.getSource().equals(getRegisterButton())) {
            updateKanniThrld();
        }
    }

    /**
     * <p>[概 要] サーバから結果を受けます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newResMessage 簡易しきい値作成ウィザード画面のCS間メッセージ
     */
    public  void processAfterReceiveMessage(AbstractCsMessage newResMessage) {
        //コンボ・一覧リスト取得結果の場合
        if (newResMessage instanceof OpeFstActSptComComboListGetResBO) {
            OpeFstActSptComComboListGetResBO listGetResBO = (OpeFstActSptComComboListGetResBO) newResMessage;
            //処理結果正常の場合
            //コンボ・一覧リスト取得後、画面実装
            getRightPanel(stepIndex).recieveMessage(listGetResBO);
        }
        // 簡易しきい値作成ウィザード結果BOの場合
        if (newResMessage instanceof KanniThrhldWizResBO) {
            KanniThrhldWizResBO wizResBO = (KanniThrhldWizResBO) newResMessage;
            // 要求種別 ４：現用チェックを設定
            if (wizResBO.getReqSbt() == KanniThrhldWizReqBO.REQSBT_GENYOCHK
                    // チェック種別 １：計測を設定
                    && wizResBO.getChkSbt() == KanniThrhldWizReqBO.CHKSBT_KEISOKU
                    || wizResBO.getReqSbt() == KanniThrhldWizReqBO.REQSBT_REPEATCHK) {
                getRightPanel(stepIndex).recieveMessage(wizResBO);
            // 要求種別 ３：DB更新要求
            } else if (wizResBO.getReqSbt() == KanniThrhldWizReqBO.REQSBT_DBUPD) {
                resCP = new KanniThrhldResCP();
                KanniThrhldWizCLBO wizCLBO = getKanniThrhldWizCLBO();
                // 処理結果正常の場合
                if (KanniThrhldWizResBO.PROCRESULT_OK == wizResBO.getProcResult()) {
                    // 起動元はオペレータ初動サポート一覧画面の場合
                    if (parent instanceof OpeFstActSptListCL) {
                        // 起動元種別
                        resCP.setStartUpSbt(getKanniThrhldWizCLBO().getStartUpSbt());
                        // 処理結果
                        resCP.setProcResult(wizResBO.getProcResult());
                        // 簡易しきい値管理ＩＤ
                        resCP.setKanniShikiiId(wizResBO.getResultEnData().getKanniShikiiId());
                        // 簡易しきい値名称
                        resCP.setKanniShikiiNm(wizCLBO.getEnData().getKanniShikiiNm());
                        // 県域支店名称
                        resCP.setEigyoNm(wizCLBO.getEigyoNm());
                        // サービスセンタ名称
                        resCP.setScNm(wizCLBO.getScNm());
                        // ビルランク名称
                        resCP.setBlrankNm(wizCLBO.getBlrankNm());
                        // ビル名称
                        resCP.setBillNm(wizCLBO.getBillNm());
                        // 設置フロア名称
                        resCP.setFloorNm(wizCLBO.getFloorNm());
                        // 装置名称（共有＋個別）
                        resCP.setSotNm(wizCLBO.getSotNm());
                        // 号器
                        resCP.setGoki(wizCLBO.getGoKi());
                        // 極性
                        resCP.setKyokuseiNm(wizCLBO.getKyokuseiNm());
                        // 計測単位名称
                        resCP.setKeisokuTaniNm(wizCLBO.getKeisokutaniNm());
                        // 簡易しきい値指定区分
                        resCP.setKanniKubun(wizCLBO.getEnData().getKanniKubun());
                        // 計測内容名称
                        resCP.setKeisokuNm(wizCLBO.getKeisokuNm());
                        // 簡易しきい値上限値
                        resCP.setKanniUpValue(wizCLBO.getEnData().getKanniUpValue());
                        // 簡易しきい値下限値
                        resCP.setKanniDownValue(wizCLBO.getEnData().getKanniDownValue());
                        // 上限逸脱継続時間
                        resCP.setKanninUpKeizoku(wizCLBO.getEnData().getKanniUpKeizoku());
                        // 下限逸脱継続時間
                        resCP.setKanninDownKeizoku(wizCLBO.getEnData().getKanninDownKeizoku());
                        // 簡易しきい値ステータス
                        resCP.setKanniSts(wizResBO.getResultEnData().getKanninStsCd());
                        // 連絡先
                        resCP.setRenrakuNm(wizCLBO.getEnData().getRenrakuNm());
                        // 通知内容
                        resCP.setTuchiNm(wizCLBO.getEnData().getTuchiNm());
                        // 終了予定
                        resCP.setEndYtiTime(wizCLBO.getEnData().getEndYtiTime());
                    }
                    closeFrame();
                // 結果重複チェックエラーの場合
                } else {
                    // 確認画面中に処理する。
                    getRightPanel(stepIndex).recieveMessage(wizResBO);
                }
            // 要求種別 １：初期表示を設定
            } else if (wizResBO.getReqSbt() == KanniThrhldWizReqBO.REQSBT_INIT) {
                //処理結果正常の場合
                if (KanniThrhldWizResBO.PROCRESULT_OK == wizResBO.getProcResult()) {
                    KanniThrhldEnBO resultEnData = wizResBO.getResultEnData();

                    // 簡易しきい値作成ウィザード画面持ち回データ
                    KanniThrhldWizCLBO wizCLBO = getKanniThrhldWizCLBO();
                    if (wizCLBO.getStartUpSbt() == KanniThrhldWizCP.STARTUPSBT_OPERATOR_FIRSTACTION_CHANGE) {
                        //簡易しきい値管理ＩＤ
                        wizCLBO.getEnData().setKanniShikiiId(resultEnData.getKanniShikiiId());
                        // 簡易しきい値名称
                        wizCLBO.getEnData().setKanniShikiiNm(resultEnData.getKanniShikiiNm());
                        // 連絡先
                        wizCLBO.getEnData().setRenrakuNm(resultEnData.getRenrakuNm());
                         // 通知内容
                        wizCLBO.getEnData().setTuchiNm(resultEnData.getTuchiNm());
                        // 終了予定日時
                        wizCLBO.getEnData().setEndYtiTime(resultEnData.getEndYtiTime());
                        // 通知端末種別ＣＤ
                        wizCLBO.getEnData().setTermTuchi(resultEnData.getTermTuchi());
                        // 簡易しきい値指定区分
                        wizCLBO.getEnData().setKanniKubun(resultEnData.getKanniKubun());
                        // 簡易しきい値上限値
                        wizCLBO.getEnData().setKanniUpValue(resultEnData.getKanniUpValue());
                        // 簡易しきい値下限値
                        wizCLBO.getEnData().setKanniDownValue(resultEnData.getKanniDownValue());
                        // 上限逸脱継続時間
                        wizCLBO.getEnData().setKanniUpKeizoku(resultEnData.getKanniUpKeizoku());
                        // 下限逸脱継続時間
                        wizCLBO.getEnData().setKanninDownKeizoku(resultEnData.getKanninDownKeizoku());
                        // 計測内容名称
                        wizCLBO.setKeisokuNm(wizResBO.getKeisokuNm());
                        // 極性
                        wizCLBO.setKyokuseiNm(wizResBO.getKyokuseiNm());
                        // 計測単位名称
                        wizCLBO.setKeisokutaniNm(wizResBO.getKeisokutaniNm());
                        // CW32-0494 SI追加開始
                        // ビルランク名称
                        wizCLBO.setBlrankNm(wizResBO.getBlrankNm());
                        // CW32-0494 SI追加開始
                    }
                    // 計測内容CD
                    wizCLBO.getEnData().setKeisokuCd(resultEnData.getKeisokuCd());
                    // ビルＩＤ
                    wizCLBO.getEnData().setBillId(resultEnData.getBillId());
                    // 監視装置ＩＤ
                    wizCLBO.getEnData().setSotiId(resultEnData.getSotiId());
                    // 県域支店名称
                    wizCLBO.setEigyoNm(wizResBO.getEigyoNm());
                    // サービスセンタ名称
                    wizCLBO.setScNm(wizResBO.getScNm());
                    //ビル名称
                    wizCLBO.setBillNm(wizResBO.getBillNm());
                    // 変更前ビルＩＤ
                    wizCLBO.setBeforeBillId(resultEnData.getBillId());
                    // 設置フロア名称
                    wizCLBO.setFloorNm(wizResBO.getFloorNm());
                    // 変更前監視装置ＩＤ
                    wizCLBO.setBeforeSotiId(resultEnData.getSotiId());
                    // 監視装置名称（共有＋個別）
                    wizCLBO.setSotNm(wizResBO.getSotNm());
                    // 号器
                    wizCLBO.setGoKi(wizResBO.getGoki());
                    // 初期表示
                    getRightPanel(0).dispPanel();
                }
                // 処理結果削除済み場合
                if (KanniThrhldWizResBO.PROC_RESULT_EXISTERR == wizResBO.getProcResult()) {
                    // 画面間返却パラメータの処理結果に削除済みエラー（２）を設定する
                    resCP = new KanniThrhldResCP();
                    resCP.setProcResult(KanniThrhldResCP.PROCRESULT_EXISTERR);
                    BaseDialog dialog = null;
                    dialogType = DIALOG_PROCRESULT_EXISTERR;
                    //返却されたメッセージＩＤをもとに、ダイアログを画面中央にモーダル表示する。
                    dialog = createDialog(DialogConstants.BUTTON_KIND_OK, wizResBO);
                    dialog.showDialog();
                }
                // 処理結果異常（正常以外）の場合
                if (KanniThrhldWizResBO.PROCRESULT_ERR == wizResBO.getProcResult()) {
                    // 画面間返却パラメータの処理結果に異常（９）を設定する
                    resCP = new KanniThrhldResCP();
                    resCP.setProcResult(KanniThrhldResCP.PROCRESULT_ERR);
                    BaseDialog dialog = null;
                    dialogType = DIALOG_PROCRESULT_ERR;
                    //返却されたメッセージＩＤをもとに、ダイアログを画面中央にモーダル表示する。
                    dialog = createDialog(DialogConstants.BUTTON_KIND_OK, wizResBO);
                    dialog.showDialog();
                }
            }

        }
    }
    /**
     * <p>[概 要] 簡易しきい値更新を処理する/p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    protected void updateKanniThrld() {
        // 簡易しきい値作成ウィザード要求BOです.
        KanniThrhldWizReqBO kanniThrhldWizReqBO = new KanniThrhldWizReqBO();
        // 簡易しきい値作成ウィザード画面持ち回データ
        KanniThrhldWizCLBO wizCLBO = getKanniThrhldWizCLBO();

        // 起動元種別
        kanniThrhldWizReqBO.setStartUpSbt(wizCLBO.getStartUpSbt());
        // 要求種別 ３：DB更新要求
        kanniThrhldWizReqBO.setReqSbt(KanniThrhldWizReqBO.REQSBT_DBUPD);
        // チェック種別 NULL
        kanniThrhldWizReqBO.setChkSbt(NullValueConstants.INT_NULL);
        // 選択ＯＰＣ
        kanniThrhldWizReqBO.setSelectOpcSbtCd(wizCLBO.getSelectOpcSbtCd());
        kanniThrhldWizReqBO.setOpcSbtCd(wizCLBO.getSelectOpcSbtCd());
        // 簡易しきい値管理ＩＤ
        kanniThrhldWizReqBO.getKeyEnData().setKanniShikiiId(wizCLBO.getEnData().getKanniShikiiId());
        // 簡易しきい値名称
        kanniThrhldWizReqBO.getKeyEnData().setKanniShikiiNm(wizCLBO.getEnData().getKanniShikiiNm());
        // 連絡先
        kanniThrhldWizReqBO.getKeyEnData().setRenrakuNm(wizCLBO.getEnData().getRenrakuNm());
        // 通知内容
        kanniThrhldWizReqBO.getKeyEnData().setTuchiNm(wizCLBO.getEnData().getTuchiNm());
        // 終了予定日時
        kanniThrhldWizReqBO.getKeyEnData().setEndYtiTime(wizCLBO.getEnData().getEndYtiTime());
        // 通知端末種別CD
        kanniThrhldWizReqBO.getKeyEnData().setTermTuchi(wizCLBO.getEnData().getTermTuchi());
        // ビルＩＤ
        kanniThrhldWizReqBO.getKeyEnData().setBillId(wizCLBO.getEnData().getBillId());
        // 監視装置ＩＤ
        kanniThrhldWizReqBO.getKeyEnData().setSotiId(wizCLBO.getEnData().getSotiId());
        // 計測内容CD
        kanniThrhldWizReqBO.getKeyEnData().setKeisokuCd(wizCLBO.getEnData().getKeisokuCd());
        // 簡易しきい値指定区分
        kanniThrhldWizReqBO.getKeyEnData().setKanniKubun(wizCLBO.getEnData().getKanniKubun());
        // 簡易しきい値上限値
        kanniThrhldWizReqBO.getKeyEnData().setKanniUpValue(wizCLBO.getEnData().getKanniUpValue());
        // 簡易しきい値下限値
        kanniThrhldWizReqBO.getKeyEnData().setKanniDownValue(wizCLBO.getEnData().getKanniDownValue());
        // 上限逸脱継続時間
        kanniThrhldWizReqBO.getKeyEnData().setKanniUpKeizoku(wizCLBO.getEnData().getKanniUpKeizoku());
        // 下限逸脱継続時間
        kanniThrhldWizReqBO.getKeyEnData().setKanninDownKeizoku(wizCLBO.getEnData().getKanninDownKeizoku());

        //DB処理
        kanniThrhldWizReqBO.setMessageId("BM0205");
        sendMessage(kanniThrhldWizReqBO);
    }
    /**
     * <p>[概 要] stepの修正します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param index 番号
     */
    private void changeStep(int index) {
        // 前に画面不可見
        getRightPanel(stepIndex).setVisible(false);
        stepIndex = index;
        setSelectedStep(index);
        // 新画面表示する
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
     * <p> [概 要] buttonパネルを返します。 </p>
     * <p> [詳 細] 特にありません。 </p>
     * <p> [備 考] 特にありません。 </p>
     * @return buttonトパネル
     */
    private BasePanel getButtonPanel() {
        if (buttonPanel == null) {
            buttonPanel = new BasePanel();
            buttonPanel.setLayout(null);
            buttonPanel.setBounds(0, 580  - 180, 1017 - 56 + 10, 45);
            buttonPanel.add(getCancelButton());
            buttonPanel.add(getPreviewButton());
            buttonPanel.add(getNextButton());
            buttonPanel.add(getRegisterButton());
        }
        return buttonPanel;
    }

    /**
     * <p>[概 要] 登録のボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 登録るのボタン
     */
    public BaseButton getRegisterButton() {
        if (registerButton == null) {
            registerButton = new BaseButton();
            registerButton.setLocation(897 - 66 + 10, 10);
            registerButton.setText("登録");
            registerButton.addActionListener(this);
        }
        return registerButton;
    }

    /**
     * <p>[概 要] 次へのボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 次へるのボタン
     */
    public BaseButton getNextButton() {
        if (nextButton == null) {
            nextButton = new BaseButton();
            nextButton.setLocation(777 - 66 + 10, 10);
            nextButton.setText("次へ");
            nextButton.addActionListener(this);
        }
        return nextButton;
    }

    /**
     * <p>[概 要] 戻るのボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 戻るのボタン
     */
    public BaseButton getPreviewButton() {
        if (previewButton == null) {
            previewButton = new BaseButton();
            previewButton.setLocation(657 - 66 + 10, 10);
            previewButton.setText("戻る");
            previewButton.addActionListener(this);
        }
        return previewButton;
    }

    /**
     * <p>[概 要] キャンセルのボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return キャンセルのボタン
     */
    public BaseButton getCancelButton() {
        if (cancelButton == null) {
            cancelButton = new BaseButton();
            cancelButton.setLocation(507 - 66 + 10, 10);
            cancelButton.setText("キャンセル");
            cancelButton.addActionListener(this);
        }
        return cancelButton;
    }

    /**
     * <p>[概 要] ステップパネルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ステップパネル
     */
    private StepPanel getStepPanel() {
        if (stepPanel == null) {

            String stepPanelTitle = "簡易しきい値設定ステップ";

            // CW32-0409 SI修正開始
            // String[] stepNames = {"簡易しきい値通知情報設定", "ビルの設定", "設備･号器の設定",
            //        "しきい値の設定", "設定確認"};
            String[] stepNames = {"簡易しきい値通知情報設定", "ビルの特定", "設備･号器の特定",
                    "しきい値設定", "設定確認"};
            // CW32-0409 SI修正終了

            int[] panelTypes = {StepPanel.ICON_TYPE_BEFORE,
                    StepPanel.ICON_TYPE_BEFORE, StepPanel.ICON_TYPE_BEFORE,
                    StepPanel.ICON_TYPE_BEFORE, StepPanel.ICON_TYPE_BEFORE};

            stepPanel = new StepPanel(new Rectangle(0, 40, 200, 540 - 180),
                    stepPanelTitle, stepNames, panelTypes);
            changeStep(0);
        }
        return stepPanel;
    }
    /**
     * <p>[概 要] leftパネルの項目を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param index 番号
     */
    private void setSelectedStep(int index) {
        if (kaniCP.getStartUpSbt() == KanniThrhldWizCP.STARTUPSBT_OPERATOR_FIRSTACTION_ADD) {
            for (int i = 0; i <= index - 1; i++) {
                getStepPanel().setIconType(i, StepPanel.ICON_TYPE_AFTER);
            }
            getStepPanel().setIconType(index, StepPanel.ICON_TYPE_NOW);
            for (int i = index + 1; i < PANELNUM; i++) {
                getStepPanel().setIconType(i, StepPanel.ICON_TYPE_BEFORE);
            }
        } else {
            getStepPanel().setIconType(1, StepPanel.ICON_TYPE_UNNECESSARY);
            getStepPanel().setIconType(2, StepPanel.ICON_TYPE_UNNECESSARY);
            if (index == 0) {
                getStepPanel().setIconType(0, StepPanel.ICON_TYPE_NOW);
                getStepPanel().setIconType(3, StepPanel.ICON_TYPE_BEFORE);
                getStepPanel().setIconType(4, StepPanel.ICON_TYPE_BEFORE);
            } else if (index == 1) {
                getStepPanel().setIconType(0, StepPanel.ICON_TYPE_AFTER);
                getStepPanel().setIconType(3, StepPanel.ICON_TYPE_NOW);
                getStepPanel().setIconType(4, StepPanel.ICON_TYPE_BEFORE);
            } else {
                getStepPanel().setIconType(0, StepPanel.ICON_TYPE_AFTER);
                getStepPanel().setIconType(3, StepPanel.ICON_TYPE_AFTER);
                getStepPanel().setIconType(4, StepPanel.ICON_TYPE_NOW);
            }
        }
     }

    /**
     * <p>[概 要] ダイアログのボタン押下結果を受けます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newAnswer ボタン押下結果
     */
    public void receiveDialogAnswer(int newAnswer) {
        // 画面閉じる確認の場合
        if (dialogType == DIALOG_GAMEN_CLOSE_CONFIRM) {
            if (newAnswer == DialogConstants.YES_OPTION) {
                resCP = new KanniThrhldResCP();
                resCP.setProcResult(KanniThrhldResCP.PROCRESULT_CANCEL);
                //画面終わる
                closeFrame();
            }

        }
        // 処理結果削除済み場合
        if (dialogType == DIALOG_PROCRESULT_EXISTERR) {
            if (newAnswer == DialogConstants.BUTTON_KIND_OK) {
                resCP.setProcResult(KanniThrhldResCP.PROCRESULT_EXISTERR);
                //画面終わる
                closeFrame();
            }

        }
        // 処理結果異常（正常以外）の場合
        if (dialogType == DIALOG_PROCRESULT_ERR) {
            if (newAnswer == DialogConstants.BUTTON_KIND_OK) {
                resCP = new KanniThrhldResCP();
                resCP.setProcResult(KanniThrhldResCP.PROCRESULT_ERR);
                //画面終わる
                closeFrame();
            }
        }
        // 画面戻るの場合
        if (dialogType == DIALOG_RETURN) {
            if (newAnswer == DialogConstants.BUTTON_KIND_OK) {
                getRightPanel(stepIndex).previewActionPerfomced();
                changeStep(stepIndex - 1);
                getRightPanel(stepIndex).dispPanel();
            }
        }
        // CW32-0475 SI追加開始
        // 設定確認画面エラーの場合
        if (dialogType == DIALOG_CONFIRM_ERR) {
            if (newAnswer == DialogConstants.BUTTON_KIND_OK) {
                // 設定確認画面の場合
                if (getRightPanel(stepIndex) instanceof KanniThrhldWizSetupConfirmPanel) {
                    // 設定確認画面のエラー設定処理を呼び出す
                    ((KanniThrhldWizSetupConfirmPanel)getRightPanel(stepIndex)).setConfirmErr();
                }
            }
        }
        // CW32-0475 SI追加終了
    }

    /**
     * <p>[概 要] 画面終わる時処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public void closeFrame() {
        if (getKanniThrhldWizCLBO().getStartUpSbt() == KanniThrhldWizCP.STARTUPSBT_ALARM_NOTICE_RESETUP) {
            if (parent != null) {
                // アラーム通知画面システム異常の場合
                if (((NoticeInfoCL)parent).getSystemTrblFlg() == 1) {
                    // システム異常中は何もしない
                } else {
                    // 親フレームを活性化する
                    parent.setEnabled(true);
                }
            }
        } else {
            if (parent instanceof OpeFstActSptListCL) {
                ((OpeFstActSptListCL)parent).setKanniThrhldResCP(resCP);
            }
            if (parent != null) {
                // 親フレームを使用可能に設定
                parent.setEnabled(true);
                // 親フレームを最前面に移動
                parent.toFront();
            }
        }
        // 画面size保存
        ClientUtil.setKeepRectangle(this.getFunctionId(), this.getBounds());
        this.dispose();
    }

    /**
     * <p>[概 要] 画面終了時に呼ばれます。</p>
     * <p>[詳 細] サブクラスでは、画面生成時に登録した CS 間メッセージのリスナーを
     *            削除して下さい。その後に画面終了を実装して下さい。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public void closeActionPerformed() {
        BaseDialog dialog = null;
        dialogType = DIALOG_GAMEN_CLOSE_CONFIRM;
        dialog = BaseDialog.createDialog(this,
                                        getFunctionName(),
                                        null,
                                        DialogConstants.BUTTON_KIND_YESNO,
                                        DialogConstants.MESSAGE_KIND_QUESTION,
                                        "CM07006");
        dialog.showDialog();
    }

    /**
     * <p>[概 要]  画面名称を返しする/p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return  画面名称
     */
    public String getFunctionName() {
        return FUNCTION_NAME;
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public KanniThrhldWizCL() {
        super();
        initialize();
        this.kaniCP = new KanniThrhldWizCP();
    }
    /**
     * <p>[概 要] 簡易しきい値作成ウィザード画面持ち回りデータを返します。</p>
     * <p>[詳 細] 特にありません</p>
     * <p>[備 考] 特にありません</p>
     * @return し簡易しきい値作成ウィザード画面持ち回りデータ
     */
    public KanniThrhldWizCLBO getKanniThrhldWizCLBO() {
        if (kanniThrhldWizCLBO == null) {
            kanniThrhldWizCLBO = new KanniThrhldWizCLBO();
            KanniThrhldEnBO kanniThrhldEnBO = new KanniThrhldEnBO();
            kanniThrhldWizCLBO.setEnData(kanniThrhldEnBO);
        }
        return kanniThrhldWizCLBO;
    }
    /**
     * <p>[概 要] headパネルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return headトパネル
     */
    private BasePanel getHeadPanel() {
        if (headPanel == null) {
            headPanel = new BasePanel();
            headPanel.setBounds(0, 0, 1017, 40);
            headPanel.setBackground(ScreenColorConstants.BACK_GUIDANCE);
            headPanel.setLayout(null);
            headPanel.add(getHead1Label(), null);
            headPanel.add(getHead2Label(), null);
            headPanel.setBorder(new EtchedBorder());
        }
        return headPanel;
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
     * <p>[概 要] 簡易しきい値ウィザードの結果情報を返しする/p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 簡易しきい値ウィザードの結果情報
     */
    public KanniThrhldResCP getResCP() {
        if (resCP == null) {
            resCP = new KanniThrhldResCP();
        }
        return resCP;
    }
    /**
     * <p>[概 要] 簡易しきい値ウィザードの結果情報を設定する/p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newResCP resCP 簡易しきい値ウィザードの結果情報
     */
    public void setResCP(KanniThrhldResCP newResCP) {
        resCP = newResCP;
    }
}

/*
 * $Log: KanniThrhldWizCL.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */
