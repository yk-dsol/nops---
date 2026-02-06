package jp.co.ntt_f.ops.client.support.operatorfirstactionsupport.taiounoticeinfowiz.base;

import java.util.List;

import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;
import jp.co.ntt_f.ops.client.base.gui.AbstractFrame;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseButton;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseDialog;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseLabel;
import jp.co.ntt_f.ops.client.base.gui.widgets.BasePanel;
import jp.co.ntt_f.ops.client.common.constants.DialogConstants;
import jp.co.ntt_f.ops.client.support.operatorfirstactionsupport.common.AbstractWizPanel;
import jp.co.ntt_f.ops.client.support.operatorfirstactionsupport.common.AbstractWizardFrame;
import jp.co.ntt_f.ops.client.support.operatorfirstactionsupport.common.StepPanel;
import jp.co.ntt_f.ops.client.support.operatorfirstactionsupport.taiounoticeinfowiz.TaiouNoticeInfoWizCLBO;
import jp.co.ntt_f.ops.client.support.operatorfirstactionsupport.taiounoticeinfowiz.TaiouNoticeInfoWizCP;
import jp.co.ntt_f.ops.client.support.operatorfirstactionsupport.taiounoticeinfowiz.TaiouNoticeInfoWizResCP;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.common.constants.TaioBunruiNoticeInfoCondFlgConstants;
import jp.co.ntt_f.ops.message.cs.support.operatorfirstactionsupport.common.OpeFstActSptComComboListGetReqBO;
import jp.co.ntt_f.ops.message.cs.support.operatorfirstactionsupport.common.OpeFstActSptComComboListGetResBO;
import jp.co.ntt_f.ops.message.cs.support.operatorfirstactionsupport.taiounoticeinfowiz.TaiouNoticeInfoWizReqBO;
import jp.co.ntt_f.ops.message.cs.support.operatorfirstactionsupport.taiounoticeinfowiz.TaiouNoticeInfoWizResBO;

/**
 * <p>[概 要] 対応分類・アラーム作成ウィザードで使用する画面の骨格実装です。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[履 歴] 2007/11/17 v3_2-35 新規</p>
 * <p>[履 歴] 2008/04/01 CW32-0417SIバグ修正</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2007,2008 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2007/11/17 尹 星晋 初版
 * @author 2008/04/01 胡 佳平 CW32-0417SI修正
 */
public abstract class AbstractTaiouNoticeInfoWizCL extends AbstractWizardFrame {
    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: AbstractTaiouNoticeInfoWizCL.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";
    /**
     * 機能IDを設定します。
     */
    public static final String FUNCTION_ID = "M0201";
    /**
     * mainパネルです。
     */
    protected BasePanel mainPane = null;
    /**
     * headラベル1行目です。
     */
    protected BaseLabel head1Label = null;
    /**
     * headラベル2行目です。
     */
    protected BaseLabel head2Label = null;
    /**
     * headパネルです。
     */
    protected BasePanel headPanel = null;
    /**
     * ステップ部分のパネルです。
     */
    protected StepPanel stepPanel = null;
    /**
     * ボタン部分のパネルです。
     */
    protected BasePanel buttonPanel = null;
    /**
     * 「キャンセル」ボタンです。
     */
    protected BaseButton cancelButton = null;
    /**
     * 「戻る」ボタンです。
     */
    protected BaseButton backButton = null;
    /**
     * 「次へ」ボタンです。
     */
    protected BaseButton nextButton = null;
    /**
     * 「登録」ボタンです。
     */
    protected BaseButton registButton = null;
    /**
     * 対応分類・アラーム作成ウィザードの起動情報です
     */
    protected TaiouNoticeInfoWizCP taiouNoticeWizalmCP = null;
    /**
     * 対応分類・アラーム作成ウィザードの結果情報です
     */
    protected TaiouNoticeInfoWizResCP taiouNoticeWizResCP = null;
    /**
     * 対応分類・アラーム作成ウィザード要求BOです.
     */
    protected TaiouNoticeInfoWizReqBO taiouNoticeWizReqBO = null;
    /**
     * 対応分類・アラーム作成ウィザード画面持ち回データです。
     */
    protected TaiouNoticeInfoWizCLBO taiouNoticeWizCLBO = null;
    /**
     * 今表示の内容の番号です。
     */
    protected int stepIndex = NullValueConstants.INT_NULL;
    /**
     * 親(フレーム)を設定します。
     */
    protected AbstractFrame parent = null;
    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 最大化不可で、最小化を指定します。</p>
     * <p>[備 考] 対応業務専用のコンストラクタです。</p>
     * @param parent 親(フレーム)
     * @param taiouNoticeWizalmCP 対応分類作成ウィザードの起動情報
     */
    protected AbstractTaiouNoticeInfoWizCL(AbstractFrame parent, TaiouNoticeInfoWizCP taiouNoticeWizalmCP) {
        super();
        this.parent = parent;
        this.taiouNoticeWizalmCP = taiouNoticeWizalmCP;
    }
    /**
     * <p>[概 要] 登録のボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 登録るのボタン
     */
    public abstract BaseButton getRegisterButton();

    /**
     * <p>[概 要] 次へのボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 次へるのボタン
     */
    public abstract BaseButton getNextButton();

    /**
     * <p>[概 要] 戻るのボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 戻るのボタン
     */
    public abstract BaseButton getPreviewButton();

    /**
     * <p>[概 要] キャンセルのボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return キャンセルのボタン
     */
    public abstract BaseButton getCancelButton();

    /**
     * <p>[概 要] 対応分類・アラーム作成ウィザード画面持ち回データを返します。</p>
     * <p>[詳 細] 特にありません</p>
     * <p>[備 考] 特にありません</p>
     * @return 対応分類・アラーム作成ウィザード画面持ち回データ
     */
    public TaiouNoticeInfoWizCLBO getTaiouSysAlmWizCLBO() {
        if (taiouNoticeWizCLBO == null) {
            taiouNoticeWizCLBO = new TaiouNoticeInfoWizCLBO();
        }
        return taiouNoticeWizCLBO;
    }
    /**
     * <p>[概 要] 結果を受けます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newResMessage 対応分類・アラーム作成ウィザード画面のCS間メッセージ
     */
    public  void processAfterReceiveMessage(AbstractCsMessage newResMessage) {

        //コンボ・一覧リスト取得結果
        if (newResMessage instanceof OpeFstActSptComComboListGetResBO) {

            OpeFstActSptComComboListGetResBO listGetResBO = (OpeFstActSptComComboListGetResBO) newResMessage;
            //処理結果正常の場合
            if (listGetResBO.getProcResult() == OpeFstActSptComComboListGetResBO.PROCRESULT_OK) {
                //コンボ・一覧リスト取得後、画面実装
                getRightPanel(stepIndex).recieveMessage(listGetResBO);

            } else {
                //処理結果異常（正常以外）の場合

                int []comboSbtList = listGetResBO.getComboSbt();

                BaseDialog dialog = null;
                dialogType = DIALOG_DO_NOTHING;
                for (int i = 0; comboSbtList != null && i < comboSbtList.length; i++) {
                    if (comboSbtList[i] == OpeFstActSptComComboListGetReqBO.COMBOSBT_TAIOUBUNRUI
                            || comboSbtList[i] == OpeFstActSptComComboListGetReqBO.COMBOSBT_SISNKAI
                            || comboSbtList[i] == OpeFstActSptComComboListGetReqBO.COMBOSBT_SOTIGN_SOTISBT
                            || comboSbtList[i] == OpeFstActSptComComboListGetReqBO.COMBOSBT_EIGYO
                            || comboSbtList[i] == OpeFstActSptComComboListGetReqBO.COMBOSBT_FLOOR
                            || comboSbtList[i] == OpeFstActSptComComboListGetReqBO.COMBOSBT_KEIHOUSBT) {
                        setDialogType(DIALOG_RETURN);
                        break;
                    }
                }
                //返却されたメッセージＩＤをもとに、ダイアログを画面中央にモーダル表示する。
                dialog = createDialog(DialogConstants.BUTTON_KIND_OK,
                                      listGetResBO);
                dialog.showDialog();
            }

        } else if (newResMessage instanceof TaiouNoticeInfoWizResBO) {

            TaiouNoticeInfoWizResBO resBO = (TaiouNoticeInfoWizResBO) newResMessage;

            //要求種別 ４：現用チェックを設定
            if (resBO.getReqSbt() == TaiouNoticeInfoWizReqBO.REQSBT_GENYOCHK) {

                //処理結果正常の場合かつ処理結果現用チェックエラーの場合
                if (resBO.getProcResult() == TaiouNoticeInfoWizResBO.PROCRESULT_OK
                        || resBO.getProcResult() == TaiouNoticeInfoWizResBO.PROC_RESULT_GENYOCHKERR) {
                        //「次へ」ボタンを選択不可状態(disable)
                        disableNextButton();
                        getRightPanel(stepIndex).recieveMessage(resBO);

                    //処理結果異常（正常以外）
                } else {
                    BaseDialog dialog = null;
                    dialogType = DIALOG_RETURN;
                    //返却されたメッセージＩＤをもとに、ダイアログを画面中央にモーダル表示する。
                    dialog = createDialog(DialogConstants.BUTTON_KIND_OK, resBO);
                    dialog.showDialog();
                }

            //要求種別 ３：DB更新要求
            } else if (resBO.getReqSbt() == TaiouNoticeInfoWizReqBO.REQSBT_DBUPD) {

                taiouNoticeWizResCP = new TaiouNoticeInfoWizResCP();

                // 処理結果正常の場合
                if (resBO.getProcResult() == TaiouNoticeInfoWizResBO.PROCRESULT_OK) {

                    //処理結果 レスポンスパラメータの処理結果が正常の場合、正常（０）
                    taiouNoticeWizResCP.setProcResult(TaiouNoticeInfoWizResBO.PROCRESULT_OK);
                    //対応分類条件ID／アラーム設定条件ID
                    taiouNoticeWizResCP.setJokenId(resBO.getResEnData().getJokenId());
                    //対応分類条件名称／アラーム設定条件名称
                    taiouNoticeWizResCP.setJokenNm(getTaiouSysAlmWizCLBO().getTaioualmBO().getJokenNm());
                    //対応分類名/アラーム名
                    taiouNoticeWizResCP.setTaioubunruiAlmNm(getTaiouSysAlmWizCLBO().getTaioubunruiNmAlmNm());

                    // CW32-0417 SI追加開始
                    // 新規追加・変更したDBデータ（ウィザード条件設定）
                    taiouNoticeWizResCP.setTaioualmBO(resBO.getResEnData());
                    //設定警報内容一覧リスト
                    taiouNoticeWizResCP.setSetteikeihounaiyou(getTaiouSysAlmWizCLBO().getSetupKeihouList());
                    // CW32-0417 SI追加終了

                    //条件区分が共通の場合
                    if (getTaiouSysAlmWizCLBO().getTaioualmBO().getJokenKbn()
                            == TaioBunruiNoticeInfoCondFlgConstants.JOKEN_KBN_COMMON) {
                        //装置資産管理会社名称
                        taiouNoticeWizResCP.setSisnkiSotNm(getTaiouSysAlmWizCLBO().getSisnkaiSotNm());
                        //ビル資産管理会社名称
                        taiouNoticeWizResCP.setSisnkaiBillNm(getTaiouSysAlmWizCLBO().getSisnkaiBillNm());
                        //装置群名称
                        taiouNoticeWizResCP.setSotignNm(getTaiouSysAlmWizCLBO().getSotignNm());
                        //装置種別群名称
                        taiouNoticeWizResCP.setSotisbtNm(getTaiouSysAlmWizCLBO().getSotisbtNm());
                        // CW32-0417 SI削除開始
                        // 設定警報内容一覧リスト
                        // taiouNoticeWizResCP.setSetteikeihounaiyou(getTaiouSysAlmWizCLBO().getSetupKeihouList());
                        // CW32-0417 SI削除終了
                    //条件区分がビルの場合
                    } else if (getTaiouSysAlmWizCLBO().getTaioualmBO().getJokenKbn()
                            == TaioBunruiNoticeInfoCondFlgConstants.JOKEN_KBN_BILL) {
                        //装置資産管理会社名称
                        taiouNoticeWizResCP.setSisnkiSotNm(getTaiouSysAlmWizCLBO().getSisnkaiSotNm());
                        //装置群名称
                        taiouNoticeWizResCP.setSotignNm(getTaiouSysAlmWizCLBO().getSotignNm());
                        //装置種別群名称
                        taiouNoticeWizResCP.setSotisbtNm(getTaiouSysAlmWizCLBO().getSotisbtNm());
                        //県域支店名称
                        taiouNoticeWizResCP.setEigyoNm(getTaiouSysAlmWizCLBO().getEigyoNm());
                        //サービスセンタ名称
                        taiouNoticeWizResCP.setScNm(getTaiouSysAlmWizCLBO().getScNm());
                        //ビルランク名称
                        taiouNoticeWizResCP.setBlrankNm(getTaiouSysAlmWizCLBO().getBlrankNm());
                        //ビル名称
                        taiouNoticeWizResCP.setBillNm(getTaiouSysAlmWizCLBO().getBillNm());
                        // CW32-0417 SI削除開始
                        // 設定警報内容一覧リスト
                        // taiouNoticeWizResCP.setSetteikeihounaiyou(getTaiouSysAlmWizCLBO().getSetupKeihouList());
                        // CW32-0417 SI削除終了
                    //条件区分が装置の場合
                    } else if (getTaiouSysAlmWizCLBO().getTaioualmBO().getJokenKbn()
                            == TaioBunruiNoticeInfoCondFlgConstants.JOKEN_KBN_SOTI) {
                        //県域支店名称
                        taiouNoticeWizResCP.setEigyoNm(getTaiouSysAlmWizCLBO().getEigyoNm());
                        //サービスセンタ名称
                        taiouNoticeWizResCP.setScNm(getTaiouSysAlmWizCLBO().getScNm());
                        //ビルランク名称
                        taiouNoticeWizResCP.setBlrankNm(getTaiouSysAlmWizCLBO().getBlrankNm());
                        //ビル名称
                        taiouNoticeWizResCP.setBillNm(getTaiouSysAlmWizCLBO().getBillNm());
                        //設置フロア名称
                        taiouNoticeWizResCP.setFloorNm(getTaiouSysAlmWizCLBO().getFloorNm());
                        //装置名称（共有＋個別）
                        taiouNoticeWizResCP.setTaiouSotNm(getTaiouSysAlmWizCLBO().getSotNm());
                        //号器
                        taiouNoticeWizResCP.setGoki(getTaiouSysAlmWizCLBO().getGoKi());
                        // CW32-0417 SI削除開始
                        // 設定警報内容一覧リスト
                        // taiouNoticeWizResCP.setSetteikeihounaiyou(getTaiouSysAlmWizCLBO().getSetupKeihouList());
                        // CW32-0417 SI削除終了
                    //条件区分が対応分類の場合（アラーム）
                    } else if (getTaiouSysAlmWizCLBO().getTaioualmBO().getJokenKbn()
                            == TaioBunruiNoticeInfoCondFlgConstants.JOKEN_KBN_SUPPORT) {
                        //対応分類名称
                        taiouNoticeWizResCP.setTaioubunruiNmw(getTaiouSysAlmWizCLBO().getTaioubunruiNmw());
                    }
                    //ウィザード画面を終了
                    closeFrame();

                } else {
                    //確認画面中に処理する。
                    getRightPanel(stepIndex).recieveMessage(resBO);
                }
            // 要求種別 ２:重複チェック
            } else if (resBO.getReqSbt() == TaiouNoticeInfoWizReqBO.REQSBT_REPEATCHK) {

                getRightPanel(stepIndex).recieveMessage(resBO);

            // 要求種別 １:初期表示
            } else if (resBO.getReqSbt() == TaiouNoticeInfoWizReqBO.REQSBT_INIT) {

                TaiouNoticeInfoWizCLBO wizCLBO = getTaiouSysAlmWizCLBO();

                //処理結果正常の場合
                if (resBO.getProcResult() == TaiouNoticeInfoWizResBO.PROCRESULT_OK) {

                    //対応分類名称／アラーム名称
                    wizCLBO.setTaioubunruiNmAlmNm(resBO.getTaioubunruiAlmNm());

                    //起動元種別が変更（２か４）の場合
                    if (wizCLBO.getStartUpSbt() == TaiouNoticeInfoWizCP.STARTUPSBT_TAIOUBUNRUI_CHANGE
                            || wizCLBO.getStartUpSbt() == TaiouNoticeInfoWizCP.STARTUPSBT_ARAMU_CHANGE) {

                        //対応分類CD／アラームＩＤ
                        wizCLBO.getTaioualmBO().setTaioubunruiCdAlmId(resBO.getResEnData().getTaioubunruiCdAlmId());
                        //対応分類条件ID／アラーム設定条件ＩＤ
                        wizCLBO.getTaioualmBO().setJokenId(resBO.getResEnData().getJokenId());
                        //対応分類条件名称／アラーム設定条件名称
                        wizCLBO.getTaioualmBO().setJokenNm(resBO.getResEnData().getJokenNm());
                        //条件区分
                        wizCLBO.getTaioualmBO().setJokenKbn(resBO.getResEnData().getJokenKbn());
                        //ビル資産管理会社ＣＤ（ウィザード条件設定）
                        wizCLBO.getTaioualmBO().setSisnkaiBillCdw(resBO.getResEnData().getSisnkaiBillCdw());
                        //装置資産管理会社ＣＤ（ウィザード条件設定）
                        wizCLBO.getTaioualmBO().setSisnkaiSotCdw(resBO.getResEnData().getSisnkaiSotCdw());
                        //装置群ＣＤ（ウィザード条件設定）
                        wizCLBO.getTaioualmBO().setSotignCdw(resBO.getResEnData().getSotignCdw());
                        //装置種別群ＣＤ（ウィザード条件設定）
                        wizCLBO.getTaioualmBO().setSotisbtCdw(resBO.getResEnData().getSotisbtCdw());
                        //ビルＩＤ（ウィザード条件設定）
                        wizCLBO.getTaioualmBO().setBillIdw(resBO.getResEnData().getBillIdw().replaceAll(" ", ""));
                        //監視装置ＩＤ（ウィザード条件設定）
                        wizCLBO.getTaioualmBO().setSotiIdw(resBO.getResEnData().getSotiIdw().replaceAll(" ", ""));
                        //ビル資産管理会社名称
                        wizCLBO.setSisnkaiBillNm(resBO.getSisnkaiBillNm());
                        //装置資産管理会社名称
                        wizCLBO.setSisnkaiSotNm(resBO.getSisnkaiSotNm());
                        //設定警報内容一覧リスト
                        wizCLBO.setSetupKeihouList(resBO.getSetupKeihouList());
                        //対応分類ＣＤ（ウィザード条件設定）
                        wizCLBO.getTaioualmBO().setTaioubunruiCdw(resBO.getResEnData().getTaioubunruiCdw());

                        //条件変更用の比較データを設定
                        //変更前ビルＩＤ
                        wizCLBO.setBeforeBillId(resBO.getResEnData().getBillIdw().replaceAll(" ", ""));
                        //変更前監視装置ＩＤ
                        wizCLBO.setBeforeSotiId(resBO.getResEnData().getSotiIdw().replaceAll(" ", ""));
                        //変更前条件区分
                        wizCLBO.setBeforejoken(resBO.getResEnData().getJokenKbn());

                    }
                    //パネルを表示
                    getRightPanel(stepIndex).recieveMessage(resBO);

                //削除済(存在なし)エラーの場合
                } else if (resBO.getProcResult() == TaiouNoticeInfoWizResBO.PROC_RESULT_EXISTERR) {

                    BaseDialog dialog = null;
                    dialogType = DIALOG_PROCRESULT_EXISTERR;
                    //返却されたメッセージＩＤをもとに、ダイアログを画面中央にモーダル表示する。
                    dialog = createDialog(DialogConstants.BUTTON_KIND_OK, resBO);
                    dialog.showDialog();
                //条件削除済(存在なし)エラーの場合
                } else if (resBO.getProcResult() == TaiouNoticeInfoWizResBO.PROC_RESULT_EXISTERR_JOKEN) {
                    BaseDialog dialog = null;
                    dialogType = DIALOG_PROCRESULT_EXISTERR_JOKEN;
                    //返却されたメッセージＩＤをもとに、ダイアログを画面中央にモーダル表示する。
                    dialog = createDialog(DialogConstants.BUTTON_KIND_OK, resBO);
                    dialog.showDialog();
                //処理結果異常（正常以外）の場合
                } else {
                    BaseDialog dialog = null;
                    dialogType = DIALOG_PROCRESULT_ERR;
                    //返却されたメッセージＩＤをもとに、ダイアログを画面中央にモーダル表示する。
                    dialog = createDialog(DialogConstants.BUTTON_KIND_OK, resBO);
                    dialog.showDialog();
                }
            }

        }
    }
    /**
     * <p>[概 要] 対応分類・アラームの更新を処理する/p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    protected void updateTaiouSysalmThrld() {
        // 対応分類・アラーム作成ウィザード要求BOです.
        TaiouNoticeInfoWizReqBO reqBO = new TaiouNoticeInfoWizReqBO();

        // 対応分類・アラーム作成ウィザード画面持ち回データ
        TaiouNoticeInfoWizCLBO wizCLBO = getTaiouSysAlmWizCLBO();

        // 起動元種別
        reqBO.setStartUpSbt(wizCLBO.getStartUpSbt());
        // 要求種別 ３：DB更新要求
        reqBO.setReqSbt(3);
        // チェック種別 NULL
        reqBO.setChkSbt(NullValueConstants.INT_NULL);
        // 選択ＯＰＣ
        reqBO.setSelectOpcSbtCd(wizCLBO.getSelectOpcSbtCd());
        reqBO.setOpcSbtCd(wizCLBO.getSelectOpcSbtCd());

        //対応分類名称／アラーム名称
        reqBO.setTaioubunruiAlmNm(wizCLBO.getTaioubunruiNmAlmNm());
        //対応分類条件ＩＤ/アラーム設定条件ＩＤ
        reqBO.getKeyData().setJokenId(wizCLBO.getTaioualmBO().getJokenId());
        //対応分類条件名称／アラーム設定条件名称
        reqBO.getKeyData().setJokenNm(wizCLBO.getTaioualmBO().getJokenNm());
        //対応分類ＣＤ/アラームＩＤ
        reqBO.getKeyData().setTaioubunruiCdAlmId(wizCLBO.getTaioualmBO().getTaioubunruiCdAlmId());
        //条件区分
        reqBO.getKeyData().setJokenKbn(wizCLBO.getTaioualmBO().getJokenKbn());
        //ビル資産管理会社ＣＤ（ウィザード条件設定）
        reqBO.getKeyData().setSisnkaiBillCdw(wizCLBO.getTaioualmBO().getSisnkaiBillCdw());
        //装置資産管理会社ＣＤ（ウィザード条件設定）
        reqBO.getKeyData().setSisnkaiSotCdw(wizCLBO.getTaioualmBO().getSisnkaiSotCdw());
        //装置群ＣＤ（ウィザード条件設定）
        reqBO.getKeyData().setSotignCdw(wizCLBO.getTaioualmBO().getSotignCdw());
        //装置種別群ＣＤ（ウィザード条件設定）
        reqBO.getKeyData().setSotisbtCdw(wizCLBO.getTaioualmBO().getSotisbtCdw());
        //ビルＩＤ（ウィザード条件設定）
        reqBO.getKeyData().setBillIdw(wizCLBO.getTaioualmBO().getBillIdw());
        //監視装置ＩＤ（ウィザード条件設定）
        reqBO.getKeyData().setSotiIdw(wizCLBO.getTaioualmBO().getSotiIdw());
        //対応分類ＣＤ（ウィザード条件設定）
        reqBO.getKeyData().setTaioubunruiCdw(wizCLBO.getTaioualmBO().getTaioubunruiCdw());
        //設定警報内容一覧リスト
        reqBO.setSetupKeihouList(wizCLBO.getSetupKeihouList());

        //DB処理
        reqBO.setMessageId("BM0202");
        sendMessage(reqBO);
    }
    /**
     * <p>[概 要] 画面終わる時処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    protected abstract void closeFrame();
    /**
     * <p>[概 要] rightパネルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param index stepindex
     * @return rightトパネル
     */
    protected abstract AbstractWizPanel getRightPanel(int index);
    /**
     * <p>[概 要] headlabel１行目を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return headlabel
     */
    public abstract BaseLabel getHead1Label();
    /**
     * <p>[概 要] headlabel２行目を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return headlabel
     */
    public abstract BaseLabel getHead2Label();
    /**
     * <p>[概 要] 端末送信処理</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newPanel ウィザード親パネル
     * @param newResMessage CS間メッセージ
     */
    public void sendMessage(AbstractWizPanel newPanel, AbstractCsMessage newResMessage) {
        PluralRequestExecThread thread = new PluralRequestExecThread(this, newPanel, newResMessage);
        thread.start();
    }
    /**
     * <p>[概 要] サーバからの応答を受付を処理。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newFinalresMessageList　取得結果リスト
     */
    public void receiveMessage(List newFinalresMessageList) {

        for (int i = 0; i < newFinalresMessageList.size(); i++) {
            processAfterReceiveMessage((AbstractCsMessage) newFinalresMessageList.get(i));

            if (newFinalresMessageList.get(i) instanceof TaiouNoticeInfoWizResBO) {

                TaiouNoticeInfoWizResBO resBO = (TaiouNoticeInfoWizResBO) newFinalresMessageList.get(i);
                //要求結果が正常でない場合、かつ、現用チェックエラーでない場合は処理を中断する
                if (resBO.getProcResult() != TaiouNoticeInfoWizResBO.PROCRESULT_OK
                        && resBO.getProcResult() != TaiouNoticeInfoWizResBO.PROC_RESULT_GENYOCHKERR) {
                    break;
                }
            }
        }
        //画面ロック解除
        this.unLockFrame();
    }
}

/*
 * $Log: AbstractTaiouNoticeInfoWizCL.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */