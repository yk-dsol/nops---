package jp.co.ntt_f.ops.client.support.support.alarm.alarmnotice;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.text.SimpleDateFormat;
import java.util.Date;

import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
// CWK2-0058MA 追加行
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.base.util.misc.StringUtil;
import jp.co.ntt_f.ops.client.base.control.ClientCommonInfo;
import jp.co.ntt_f.ops.client.base.gui.AbstractFrame;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseButton;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseDialog;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseFocusTraversalPolicy;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseLabel;
import jp.co.ntt_f.ops.client.base.gui.widgets.BasePanel;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseTextArea;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseTextField;
import jp.co.ntt_f.ops.client.base.util.ClientUtil;
import jp.co.ntt_f.ops.client.common.constants.DialogConstants;
import jp.co.ntt_f.ops.client.support.base.AbstractSupportFrame;
import jp.co.ntt_f.ops.client.support.common.IMessageReceiver;
import jp.co.ntt_f.ops.client.support.common.IParameterReceiver;
import jp.co.ntt_f.ops.client.support.common.SComEventThread;
import jp.co.ntt_f.ops.client.support.support.alarm.alarmsetuplist.AlarmSetupListCL;
import jp.co.ntt_f.ops.client.support.support.alarm.termalarmsetup.TermAlarmParamCP;
import jp.co.ntt_f.ops.client.support.support.alarm.termalarmsetup.TermAlarmSetupCL;
import jp.co.ntt_f.ops.client.support.support.supportbasic.supportinfo.SupportInfoCL;
import jp.co.ntt_f.ops.client.support.support.supportbasic.supportinfo.SupportInfoCP;
import jp.co.ntt_f.ops.common.constants.AlmSbtCdConstants;
import jp.co.ntt_f.ops.common.constants.GekijinFlgConstants;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.common.constants.OpsSbtCdConstants;
import jp.co.ntt_f.ops.message.cs.support.alarm.alarmnotice.AlarmNoticeDelBO;
import jp.co.ntt_f.ops.message.cs.support.common.AbstractSupportRequestMsgBO;
import jp.co.ntt_f.ops.message.cs.support.alarm.alarmnotice.AlarmNoticePublishBO;
// CWK2-0058MA 追加行
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] アラーム通知画面です。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] JDK 21.0.8, Raspberry 1.4.1, WebLogic 14.1.2</p>
 * <p>[履 歴] 2006/03/14 CWK2-0054PT対応。
 *            2006/06/02 CWK2-0077FC 対応。
 *            2006/07/14 CWK2-0149FC 対応。
 *            2006/07/21 CWK2-0146SP 対応。
 *            2006/08/03 CWK2-0084MA 対応。
 *            2006/08/04 CWK2-0058MA 対応。
 *            2006/08/17 CWK2-0030MA  対応。
 *            2026/02/13 IV-V1-2-1 削除。</p>
 * <p>Copyright(c) 2005,2026 NTT Anode Energy Corporation. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 李 昭連 初版
 * @author 2006/03/14 武正 貴嗣 CWK2-0054PT 対応
 * @author 2006/06/02 山中 泉   CWK2-0077FC 対応
 * @author 2006/07/14 内海 淳   CWK2-0149FC 対応
 * @author 2006/07/21 藤本 勇人 CWK2-0146SP 対応
 * @author 2006/08/03 藤本 勇人 CWK2-0084MA 対応
 * @author 2006/08/04 山口 優   CWK2-0058MA 対応
 * @author 2006/08/17 藤本 勇人 CWK2-0030MA 対応
 * @author 2026/02/13 久保田 萌実 IV-V1-2-1 削除
 */
public class AlarmNoticeCL extends AbstractSupportFrame implements IParameterReceiver, IMessageReceiver {

    /**
     * 履歴情報格納変数です。
     */
    private static final String RCSID = "$Id: AlarmNoticeCL.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * 機能IDです。
     */
    private static final String FUNCTION_ID = "F040700";

    /**
     * 機能名称です。
     */
    private static final String FUNCTION_NAME = "アラーム通知";

    /**
     * 削除選択した場合に確認するため出力するダイアログのメッセージＩＤです。
     */
    private static final String DELETE_CONFIRM_DIALOG = "CZ00016";

    /**
     * アラーム種別（アラーム）です。
     */
    public static final String ALM_SBT_CD_ALARM  = "端末";

    /**
     * アラーム種別（システム）です。
     */
    public static final String ALM_SBT_CD_SYSTEM  = "システム";

    /**
     * ビルランクがNULLの場合の定数です<br>
     * 「？」(全角クエスチョン)or「」(空文字)。
     */
    private static final String STR_NO_DATA = "";

    // CWK2-0058MA 追加開始
    /**
     * デバッグログの出力を行うためのMessageHandlingHelperです。
     */
    private static final MessageHandlingHelper MHH
       = MessageHandlerUtil.getMessageHandlingHelper(AlarmNoticeCL.class);

    /**
     * 設定削除用のダイアログです。
     */
    private BaseDialog dialogCon = null;
    // CWK2-0058 MA 追加終了

    /**
     * ダイアログです。
     */
    private BaseDialog dialog = null;

    /**
     * パネルです。
     */
    private BasePanel baseContentPane = null;

    /**
     * 設定変更のボタンです。
     */
    private BaseButton changeButton = null;

    /**
     * 設定削除のボタンです。
     */
    private BaseButton deleteButton = null;

    /**
     * 確認ボタンです。
     */
    private BaseButton confirmButton = null;

    // CWK2-0146SP 追加開始
    /**
     * 通知履歴表示ボタンです。
     */
    private BaseButton dspFileButton = null;

    // CWK2-0146SP 追加終了
    /**
     * 対応番号のラベルです。
     */
    private BaseLabel supportNoLabel = null;

    /**
     * エリアのラベルです。
     */
    private BaseLabel areaLabel = null;

    /**
     * ビルのラベルです。
     */
    private BaseLabel billLabel = null;

    /**
     * 設備・号器のラベルです。
     */
    private BaseLabel equipLabel  = null;

    /**
     * アラーム名称のラベルです。
     */
    private BaseLabel almNmLabel = null;

    /**
     * アラーム種別のラベルです。
     */
    private BaseLabel almSyuLabel = null;

    /**
     * 通知内容のラベルです。
     */
    private BaseLabel almContLabel = null;

    /**
     * 県域のラベルです。
     */
    private BaseLabel preregiLabel = null;

    /**
     * フロアのラベルです。
     */
    private BaseLabel floorLabel = null;

    /**
     * サービスセンタのラベルです。
     */
    private BaseLabel servcntLabel = null;

    /**
     * 通知内容のテキストエリアです。
     */
    private BaseTextArea almContTextArea = null;

    /**
     * 対応番号のテキストフィールドです。
     */
    private BaseTextField supportNoTxtFld = null;

    /**
     * エリアのテキストフィールドです。
     */
    private BaseTextField areaTxtFld = null;

    /**
     * 県域のテキストフィールドです。
     */
    private BaseTextField preregiTxtFld = null;

    /**
     * サービスセンタのテキストフィールドです。
     */
    private BaseTextField servcntTxtFld = null;

    /**
     * ビルのテキストフィールドです。
     */
    private BaseTextField billTxtFld = null;

    /**
     * フロアのテキストフィールドです。
     */
    private BaseTextField floorTxtFld = null;

    /**
     *  設備・号器のテキストフィールドです。
     */
    private BaseTextField equipTxtFld = null;

    /**
     *  アラーム名称のテキストフィールドです。
     */
    private BaseTextField almNmTxtFld = null;

    /**
     *  アラーム種別のテキストフィールドです。
     */
    private BaseTextField almSyuTxtFld = null;

    /**
     *  アラーム通知の画面間パラメータです。
     */
    private AlarmNoticeCP cp = null;

    /**
     *  端末アラーム通知の画面間パラメータです。
     */
    private AlarmNoticePublishBO acp = null;

    /**
     *  削除のデータ格納BDです。
     */
    private AlarmNoticeDelBO delBO = null;

    /**
     * アラーム設定画面呼ぶ画面間パラメータです。
     */
    private TermAlarmParamCP paramCp = null;

    /**
     * ダイアログ判断フラグです。
     */
    private int dialogFlg = 0;

    /**
     * 削除ダイアログです。
     */
    private static final int DIALOG_DELETE = 0;

    /**
     * 激甚チェックです。
     */
    private static final int DIALOG_GEKIJIN = 1;

    /**
     * 対応番号です。
     */
    private long taioId = NullValueConstants.LONG_NULL;

    /**
     * 処理結果を返換です。
     */
    private boolean result;

    /**
     * アラーム設定一覧の画面です。
     */
    private AlarmSetupListCL almListCL = null;

    /**
     * アラーム設定一覧の画面です。
     */
    private TermAlarmSetupCL termAlarmSetupCL = null;

    /**
    * <p>[概 要] [アラーム通知画面]の画面間パラメータです。</p>
    * <p>[詳 細] 特にありません。</p>
    * <p>[備 考] 特にありません。</p>
    * @param bo 画面間パラメータ
    */
    public void receiveParameter(Object bo) {
      // IV-V1-2-1 削除開始 
//        receiveParameter(null, bo);
      // IV-V1-2-1 削除終了  
    }

   /**
    * <p>[概 要] [アラーム通知画面]の画面間パラメータです。</p>
    * <p>[詳 細] 特にありません。</p>
    * <p>[備 考] 特にありません。</p>
    * @param newParameter 画面間パラメータ
    * @param newParentFrame 親画面
    */
    public void receiveParameter(AbstractFrame newParentFrame, Object newParameter) {
      // IV-V1-2-1 削除開始 
//        if (newParentFrame instanceof AlarmSetupListCL) {
//            almListCL = (AlarmSetupListCL)newParentFrame;
//        } else if (newParentFrame instanceof TermAlarmSetupCL) {
//            termAlarmSetupCL = (TermAlarmSetupCL)newParentFrame;
//        }
//
//        if (newParameter instanceof AlarmNoticeCP) {
//            cp = (AlarmNoticeCP)newParameter;
//            pramChk(cp);
//
//            if (cp.getOrikaeFlg() == 0) {
//                confirmButton.requestFocus();
//                changeButton.setEnabled(false);
//                deleteButton.setEnabled(false);
//            } else {
//                changeButton.requestFocus();
//                changeButton.setEnabled(true);
//                deleteButton.setEnabled(true);
//            }
//        } else if (newParameter instanceof AlarmNoticePublishBO) {
//            cp = new AlarmNoticeCP();
//            acp = (AlarmNoticePublishBO)newParameter;
//            transferModifyStart();
//            pramChk(cp);
//
//            if (cp.getOrikaeFlg() == 0) {
//                confirmButton.requestFocus();
//                changeButton.setEnabled(false);
//                deleteButton.setEnabled(false);
//            } else {
//                changeButton.requestFocus();
//                changeButton.setEnabled(true);
//                deleteButton.setEnabled(true);
//            }
//        }
//
//        // アラーム鳴動管理側へ初期通知
//        AlarmRumblingManager.initNotice(this);
//
//        // アラーム鳴動処理
//        AlarmRumblingManager.rumblingAlarm();
      // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] アラーム設定から取得したパラメータの画面表示です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newParameter 画面間パラメータ
     */
    public void pramChk(AlarmNoticeCP newParameter) {
      // IV-V1-2-1 削除開始
//        cp = newParameter;
//        taioId = (cp.getTaiouId());
//        supportNoTxtFld.setText(cp.getTaiouNo());
//        areaTxtFld.setText(cp.getSitenNm());
//        preregiTxtFld.setText(cp.getEigyoNm());
//        // CWK2-0146SP 修正開始
//        //servcntTxtFld.setText(cp.getScNm());
//        //floorTxtFld.setText(cp.getFloorNm());
//        if (cp.getScNm() == null || cp.getScNm().length() == 0) {
//            servcntTxtFld.setText("－");
//        } else {
//            servcntTxtFld.setText(cp.getScNm());
//        }
//        if (cp.getFloorNm() == null || cp.getFloorNm().length() == 0) {
//            floorTxtFld.setText("－");
//        } else {
//            floorTxtFld.setText(cp.getFloorNm());
//        }
//        // CWK2-0146SP 修正終了
//
//        // ビル名称の編集 → 設定
//        // CWK2-0146SP 修正開始
//        //String bilRank = cp.getBilRank();
//        //if (bilRank == null) {
//        //    bilRank = STR_NO_DATA;
//        //} else if (bilRank.equals("　")) {
//        //    // 全角スペースは空文字
//        //    bilRank = "";
//        //}
//        //String billNm = cp.getBillNm();
//        //if (billNm == null) {
//        //    billNm = "";
//        //}
//        //billTxtFld.setText(bilRank + billNm);
//        String bilRank = cp.getBilRank();
//        if (bilRank == null) {
//            bilRank = STR_NO_DATA;
//        } else if (bilRank.equals("　")) {
//            // 全角スペースは空文字
//            bilRank = "";
//        }
//        String billNm = cp.getBillNm();
//        if (billNm == null || billNm.length() == 0) {
//            billTxtFld.setText("－");
//        } else {
//            billTxtFld.setText(bilRank + billNm);
//        }
//        // CWK2-0146SP 修正終了
//
//        //CWK2-0149FC 削除開始
//        //// 設備・号器の編集 → 設定
//        //String sotiId = cp.getSotiId();
//        //if (sotiId != null) {
//        //    // 装置IDが設定有り(監視対象)
//        //CWK2-0149FC 削除終了
//        int intGoki = cp.getGoki();
//        String goki;
//        if (intGoki == NullValueConstants.INT_NULL) {
//            //CWK2-0149FC 修正開始
//            //goki = "";
//            goki = "-";
//            //CWK2-0149FC 修正終了
//        } else {
//            goki = Integer.toString(cp.getGoki());
//        }
//        //CWK2-0149FC 修正開始
//        //equipTxtFld.setText(StringUtil.rightPadding(cp.getSotiNm(), " ", 62)
//        //        + StringUtil.leftPadding(goki, " ", 4));
//        equipTxtFld.setText(StringUtil.rightPadding(
//                StringUtil.rtrim(cp.getSotiNm()), " ", 80)
//                + " " + StringUtil.leftPadding(goki, " ", 4));
//        //} else {
//        //    // 装置IDが設定無し(監視対象外)
//        //
//        //    equipTxtFld.setText(cp.getSotiNm());
//        //}
//        //CWK2-0149FC 削除終了
//
//        almNmTxtFld.setText(cp.getAlmNm());
//        almContTextArea.setText(cp.getTuchiNm());
//        // アラーム種別がシステムの場合は、システムを設定します。
//        if (cp.getAlmSbt() == AlmSbtCdConstants.CD_SYSTEM) {
//            almSyuTxtFld.setText(ALM_SBT_CD_SYSTEM);
//        } else {
//            // その他の場合は、アラームを設定します。
//            almSyuTxtFld.setText(ALM_SBT_CD_ALARM);
//        }
      // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    AlarmNoticeCL() {
        super(true);
        initialize();
    }

    /**
     * <p>[概 要] ダイアログのボタンが押下されたときのアクションを行います。</p>
     * <p>[詳 細] 何もしません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param answer ボタン押下結果
     */
    public void receiveDialogAnswer(int answer) {
      // IV-V1-2-1 削除開始
//        if (dialogFlg == DIALOG_DELETE && answer == DialogConstants.YES_OPTION) {
//            // 削除確認ダイアログで「YES」ボタンが押下された場合です。
//            delProcess();
//        }
      // IV-V1-2-1 削除終了
     }

    /**
     * <p>[概 要] サーバからのメッセージ受信通知を受けます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param message サーバからのメッセージ
     */
    public void receiveMessage(ICsMessage message) {
      // IV-V1-2-1 削除開始
//        // サーバでの正常終了／異常終了／削除件数に関わらず画面を閉じます。
//        closeActionPerformed();
      // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] 画面終了時に呼ばれます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public void closeActionPerformed() {
      // IV-V1-2-1 削除開始
//        // アラーム鳴動管理側へ画面終了を通知
//        AlarmRumblingManager.closeNotice();
//
//        // CWK2-0146PT 追加開始
//        // アラーム通知画面管理へ画面終了を通知
//        AlarmNoticeHistoryManage.getInstance().closeNotice();
//        // CWK2-0146PT 追加終了
//        // フレームを破棄します。
//        this.dispose();
      // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] 初期処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void initialize() {

      // IV-V1-2-1 削除開始
//        // 機能IDを設定します。
//        this.setFunctionId(FUNCTION_ID);
//
//         //タイトルを設定します。
//        this.setTitle(FUNCTION_NAME);
//
//        // 実行時及び本番環境ではコメントアウト(VisualEditor編集用)
//        //this.setBounds(0, 0, 626, 340);
//        // 実行時及び本番環境ではコメント解除(実行時及び本番環境用)
//        // CWK2-0077 FC 修正開始
////        this.setBounds(ClientUtil.getKeepRectangle(FUNCTION_ID, 626, 334));
//        this.setBounds(ClientUtil.getKeepRectangle(FUNCTION_ID, 650, 334));
//        // CWK2-0077 FC 修正終了
//
//        this.setContentPane(getbaseContentPane());
//
//        // フォーカスオーダを設定します。
//        this.setFocusOrder();
      // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] フォーカスオーダを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
     private void setFocusOrder() {

       // IV-V1-2-1 削除開始
//        // フォーカストラヴァーサルポリシーを生成します。
//        BaseFocusTraversalPolicy order = new BaseFocusTraversalPolicy();
//        // 「設定変更」をフォーカスオーダー次に設定します。
//        order.addOrderComponent(changeButton);
//        // 「設定削除」をフォーカスオーダー次に設定します。
//        order.addOrderComponent(deleteButton);
//        // CWK2-0146SP 追加開始
//        // 「通知履歴表示」をフォーカスオーダー次に設定します。
//        order.addOrderComponent(dspFileButton);
//        // CWK2-0146SP 追加終了
//        // 「確認」をフォーカスオーダー次に設定します。
//        order.addOrderComponent(confirmButton);
//
//        //  フォーカストラヴァーサルポリシーをフレームに設定します。
//        this.setFocusTraversalPolicy(order);
       // IV-V1-2-1 削除開始
     }

    /**
     * <p>[概 要] コンテントペインを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return コンテントペイン
     */
    private BasePanel getbaseContentPane() {
      // IV-V1-2-1 削除開始 
        // if (baseContentPane == null) {
        //     baseContentPane = new BasePanel();
        //     baseContentPane.setLayout(null);
        //     baseContentPane.add(getSupportNoLabel(), null);
        //     baseContentPane.add(getAreaLabel(), null);
        //     baseContentPane.add(getBillLabel(), null);
        //     baseContentPane.add(getEquipLabel(), null);
        //     baseContentPane.add(getAlmNmLabel(), null);
        //     baseContentPane.add(getPreregLabel(), null);
        //     baseContentPane.add(getFloorLabel(), null);
        //     baseContentPane.add(getServcntLabel(), null);
        //     baseContentPane.add(getAlmContLabel(), null);
        //     baseContentPane.add(getSupportTxtFld(), null);
        //     baseContentPane.add(getAreaTxtFld(), null);
        //     baseContentPane.add(getPreregiTxtFld(), null);
        //     baseContentPane.add(getServcntTxtFld(), null);
        //     baseContentPane.add(getBillTxtFld(), null);
        //     baseContentPane.add(getFloorTxtFld(), null);
        //     baseContentPane.add(getEquipTxtFld(), null);
        //     baseContentPane.add(getAlmNmTxtFld(), null);
        //     baseContentPane.add(getAlmContTextArea(), null);
        //     baseContentPane.add(getSetChagButton(), null);
        //     baseContentPane.add(getDeleteButton(), null);
        //     // CWK2-0146SP 追加
        //     baseContentPane.add(getDspFileButton(), null);
        //     baseContentPane.add(getConfirmButton(), null);

        //     baseContentPane.add(getAlmSyuLabel(), null);
        //     baseContentPane.add(getAlmSyuTextField(), null);
        // }
        // IV-V1-2-1 削除終了
        // IV-V1-2-1 変更開始
        // return baseContentPane;
        return null;
        // IV-V1-2-1 変更終了
    }

    /**
     * <p>[概 要] 対応番号ラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 対応番号ラベル
     */
    private BaseLabel getSupportNoLabel() {
        // IV-V1-2-1 削除開始
        // if (supportNoLabel == null) {
        //     supportNoLabel = new BaseLabel();
        //     supportNoLabel.setBounds(12, 12, 96, 25);
        //     supportNoLabel.setText("対応番号：");
        // }
        // IV-V1-2-1 削除終了
        // IV-V1-2-1 変更開始
        // return supportNoLabel;
        return null;
        // IV-V1-2-1 変更終了
    }

    /**
     * <p>[概 要] エリアラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return エリアラベル
     */
    private BaseLabel getAreaLabel() {
        // IV-V1-2-1 削除開始
        // if (areaLabel == null) {
        //     areaLabel = new BaseLabel();
        //     areaLabel.setBounds(12, 43, 96, 25);
        //     areaLabel.setText("エリア：");
        // }
        // IV-V1-2-1 削除終了
        // IV-V1-2-1 変更開始
        // return areaLabel;
        return null;
        // IV-V1-2-1 変更終了
    }

    /**
     * <p>[概 要] ビルラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビルラベル
     */
    private BaseLabel getBillLabel() {
        // IV-V1-2-1 削除開始
        // if (billLabel == null) {
        //     billLabel = new BaseLabel();
        //     billLabel.setBounds(12, 74, 96, 25);
        //     billLabel.setText("ビル：");
        // }
        // IV-V1-2-1 削除終了
        // IV-V1-2-1 変更開始
        // return  billLabel;
        return null;
        // IV-V1-2-1 変更終了
    }

    /**
     * <p>[概 要] 設備・号器ラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 設備・号器ラベル
     */
    private BaseLabel getEquipLabel() {
        // IV-V1-2-1 削除開始
        // if (equipLabel == null) {
        //     equipLabel = new BaseLabel();
        //     equipLabel.setBounds(12, 136, 96, 25);
        //     equipLabel.setText("設備・号器：");
        // }
        // IV-V1-2-1 削除終了
        // IV-V1-2-1 変更開始
        // return  equipLabel;
        return null;
        // IV-V1-2-1 変更終了
    }

    /**
     * <p>[概 要] アラーム名称ラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return アラーム名称ラベル
     */
    private BaseLabel getAlmNmLabel() {
        // IV-V1-2-1 削除開始
        // if (almNmLabel == null) {
        //     almNmLabel = new BaseLabel();
        //     almNmLabel.setBounds(12, 167, 96, 25);
        //     almNmLabel.setText("アラーム名称：");
        // }
        // IV-V1-2-1 削除終了
        // IV-V1-2-1 変更開始
        // return  almNmLabel;
        return null;
        // IV-V1-2-1 変更終了
    }

    /**
     * <p>[概 要] アラーム種別ラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return アラーム種別ラベル
     */
    private BaseLabel getAlmSyuLabel() {
        // IV-V1-2-1 削除開始
        // if (almSyuLabel == null) {
        //     almSyuLabel = new BaseLabel();
        //     almSyuLabel.setBounds(310, 167, 96, 25);
        //     almSyuLabel.setText("アラーム種別：");
        // }
        // IV-V1-2-1 削除終了
        // IV-V1-2-1 変更開始
        // return  almSyuLabel;
        return null;
        // IV-V1-2-1 変更終了
    }

    /**
     * <p>[概 要] 通知内容ラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 通知内容ラベル
     */
    private BaseLabel getAlmContLabel() {
        // IV-V1-2-1 削除開始
        // if (almContLabel == null) {
        //     almContLabel = new BaseLabel();
        //     almContLabel.setEnabled(true);
        //     almContLabel.setBounds(12, 199, 96, 25);
        //     almContLabel.setText("通知内容：");
        // }
        // IV-V1-2-1 削除終了
        // IV-V1-2-1 変更開始
        // return  almContLabel;
        return null;
        // IV-V1-2-1 変更終了
    }

    /**
     * <p>[概 要] 県域ラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 県域ラベル
     */
    private BaseLabel getPreregLabel() {
        // IV-V1-2-1 削除開始
        // if (preregiLabel == null) {
        //     preregiLabel = new BaseLabel();
        //     preregiLabel.setEnabled(true);
        //     preregiLabel.setBounds(200, 43, 48, 25);
        //     preregiLabel.setText("県域：");
        // }
        // IV-V1-2-1 削除終了
        // IV-V1-2-1 変更開始
        // return  preregiLabel;
        return null;
        // IV-V1-2-1 変更終了
    }

    /**
     * <p>[概 要] フロアラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return フロアラベル
     */
    private BaseLabel getFloorLabel() {
        // IV-V1-2-1 削除開始
        // if (floorLabel == null) {
        //     floorLabel = new BaseLabel();
        //     floorLabel.setBounds(12, 105, 60, 25);
        //     floorLabel.setText("フロア：");
        // }
        // IV-V1-2-1 削除終了
        // IV-V1-2-1 変更開始
        // return  floorLabel;
        return null;
        // IV-V1-2-1 変更終了
    }

    /**
     * <p>[概 要] サービスセンタラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return サービスセンタラベル
     */
    private BaseLabel getServcntLabel() {
        // IV-V1-2-1 削除開始
        // if (servcntLabel == null) {
        //     servcntLabel = new BaseLabel();
        //     servcntLabel.setBounds(340, 43, 108, 25);
        //     servcntLabel.setText("サービスセンタ：");
        // }
        // IV-V1-2-1 削除終了
        // IV-V1-2-1 変更開始
        // return  servcntLabel;
        return null;
        // IV-V1-2-1 変更終了
    }

    /**
     * <p>[概 要] 設定変更ボタン押下後の処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    protected void setChgBtnActnPerformed() {
        // IV-V1-2-1 削除開始
//        //選択された情報変更プロセスで行います。
//        infoModifyStart();
        // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] 変更するデータの情報をCPに格納します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void infoModifyStart() {
      // IV-V1-2-1 削除開始
//        paramCp = new TermAlarmParamCP();
//
//        //対応番号を設定します。
//        paramCp.setTaiouNo(cp.getTaiouNo());
//        //対応基本ＩＤを設定します。
//        paramCp.setTaiouId(cp.getTaiouId());
//        //エリアを設定します。
//        paramCp.setSitenNm(cp.getSitenNm());
//        //県域支店ＣＤを設定します。
//        paramCp.setEigyoCd(cp.getEigyoCd());
//        //県域を設定します。
//        paramCp.setEigyoNm(cp.getEigyoNm());
//        //サービスセンタＣＤを設定します。
//        paramCp.setScCd(cp.getScCd());
//        //サービスセンタを設定します。
//        paramCp.setScNm(cp.getScNm());
//        //ビルＩＤを設定します。
//        // CWK2-0146SP 修正開始
//        //paramCp.setBillId(cp.getBillId().toString());
//        paramCp.setBillId(cp.getBillId());
//        // CWK2-0146SP 修正終了
//        //ビルを設定します。
//        paramCp.setBillNm(cp.getBillNm());
//        //ビルランクを設定します。
//        paramCp.setBilRank(cp.getBilRank());
//        //フロアＣＤを設定します。
//        paramCp.setFloorCd(cp.getFloorCd());
//        //フロア名称を設定します。
//        paramCp.setFloorNm(cp.getFloorNm());
//        //設備を設定します。
//        paramCp.setSotiId(cp.getSotiId());
//        //設備（名称）を設定します。
//        paramCp.setSotiNm(cp.getSotiNm());
//        //号器を設定します。
//        paramCp.setGoki(cp.getGoki());
//        //アラーム番号を設定します。
//        paramCp.setAlmsId(cp.getAlmsId());
//        //アラーム名称を設定します。
//        paramCp.setAlmNm(cp.getAlmNm());
//        //通知内容を設定します。
//        paramCp.setTuchiNm(cp.getTuchiNm());
//        //簡易起動時間を設定します。
//        paramCp.setKnniKidoMdt(cp.getKnniKidoMdt());
//        //通知時隔を設定します。
//        paramCp.setTuchiIntval(cp.getTuchiIntval());
//        //通知時間を設定します。
//        paramCp.setTuchiMtm(cp.getTuchiMtm());
//        //繰り返し有効を設定します。
//        paramCp.setOrikaeFlg(cp.getOrikaeFlg());
//        //アラーム起動フラグを設定します。
//        paramCp.setAlmKidoFlg(cp.getAlmKidoFlg());
//        //アラーム種別を設定します。
//        paramCp.setAlmSbt(cp.getAlmSbt());
//        //資産管理会社を設定します。
//        paramCp.setSisnkaiNm(cp.getSisnkaiNm());
//
//        paramCp.setWeOpcFlg(cp.getWeOpcFlg());
//        //アラーム設定画面呼び出します。
//        TermAlarmSetupCL frame = TermAlarmSetupCL.getInstance(paramCp.getAlmsId());
//        frame.receiveParameter(almListCL, paramCp);
//        frame.setVisible(true);
//
//        //画面閉じます。
//        closeActionPerformed();
      // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] 設定変更ボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 設定変更ボタン
     */
    private BaseButton getSetChagButton() {
        // IV-V1-2-1 削除開始
        // if (changeButton == null) {
        //     changeButton = new BaseButton();
        //     changeButton.setText("設定変更");
        //     changeButton.setBounds(12, 271, 96, 25);
        //     changeButton.addActionListener(new ActionListener() {
        //         public void actionPerformed(ActionEvent e) {
        //             // 激甚フラグチェックをします。
        //             if (isGekijin(cp.getWeOpcFlg())) {
        //                 return;
        //             }
        //             setChgBtnActnPerformed();
        //         }
        //     });
        // }
        // IV-V1-2-1 削除終了
        // IV-V1-2-1 変更開始
        // return changeButton;
        return null;
        // IV-V1-2-1 変更終了
    }

    /**
     * <p>[概 要] 設定削除ボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 設定削除ボタン
     */
    private BaseButton getDeleteButton() {
        // IV-V1-2-1 削除開始
        // if (deleteButton == null) {
        //     deleteButton = new BaseButton();
        //     deleteButton.setText("設定削除");
        //     deleteButton.setBounds(114, 271, 96, 25);
        //     deleteButton.addActionListener(new ActionListener() {
        //         public void actionPerformed(ActionEvent e) {
        //             // 激甚フラグチェックをします。
        //             if (isGekijin(cp.getWeOpcFlg())) {
        //                 return;
        //             }
        //             setDelBtnActnPerformed();
        //         }
        //     });
        // }
        // IV-V1-2-1 削除終了
        // IV-V1-2-1 変更開始
        // return deleteButton;
        return null;
        // IV-V1-2-1 変更終了
    }

    /**
     * <p>[概 要] 設定削除ボタン押下時の処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    protected void setDelBtnActnPerformed() {
      // IV-V1-2-1 削除開始
//        // CWK2-0058MA 追加開始
//        // アラーム削除ダイアログが表示可能かを判定します。
//        if (dialogCon != null && dialogCon.isDisplayable()) {
//            if (MHH.isDebug()) {
//                MHH.debug("アラーム削除確認ダイアログは起動済みです。");
//            }
//            return;
//        }
//        // CWK2-0058MA 追加終了
//        // 削除確認ログを出力します。
//        SimpleDateFormat sdf = new SimpleDateFormat("MM'/'dd' 'HH':'mm");
//        // CWK2-0058MA 修正開始
////        BaseDialog dialogCon = BaseDialog.createDialog(this,
////                                                       this.getTitle(),
////                                                       sdf.format(new Date()),
////                                                       DialogConstants.BUTTON_KIND_YESNO,
////                                                       DialogConstants.MESSAGE_KIND_QUESTION,
////                                                       DELETE_CONFIRM_DIALOG,
////                                                       new String[]{"アラームの削除"});
//        dialogCon = BaseDialog.createDialog(this,
//                this.getTitle(),
//                sdf.format(new Date()),
//                DialogConstants.BUTTON_KIND_YESNO,
//                DialogConstants.MESSAGE_KIND_QUESTION,
//                DELETE_CONFIRM_DIALOG,
//                new String[]{"アラームの削除"});
//        // CWK2-0058MA 修正終了
//        // ダイアログを表示します。
//        dialogCon.showDialog();
//        dialogFlg = DIALOG_DELETE;
      // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] 削除処理を実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void delProcess() {
      // IV-V1-2-1 削除開始
//        // リクエストBOを取得します。
//        delBO =  new AlarmNoticeDelBO();
//
//        // アラームIDをセットします。
//        delBO.setAlmId(cp.getAlmsId());
//
//        // 東西ＯＰＣ識別ＣＤをセットします。
//        delBO.setOpcSbtCd(cp.getWeOpcFlg());
//
//        // 送信元機能IDをセットします。
//        delBO.setSenderFunctionId(FUNCTION_ID);
//
//        // 送信元機能名をセットします。
//        delBO.setSenderFunctionName(FUNCTION_NAME);
//        delBO.setDesisionType(AbstractSupportRequestMsgBO.DESISION_TYPE_P_1);
//
//        // アラーム種別を設定します。
//        if (cp.getAlmSbt() == AlmSbtCdConstants.CD_SYSTEM) {
//            delBO.setAlmSbt(AlmSbtCdConstants.CD_SYSTEM);
//        } else {
//            delBO.setAlmSbt(AlmSbtCdConstants.CD_ALM);
//        }
//
//        // CWK2-0030MA 追加開始
//        // 対応基本IDをセットします
//        delBO.setTaiouId(cp.getTaiouId());
//        // アラーム名称をセットします
//        delBO.setAlmNm(cp.getAlmNm());
//        // CWK2-0030MA 追加終了
//        // サーバ側処理を非同期で行うスレッドを呼び出します。
//        SComEventThread thrd = new SComEventThread(this, delBO);
//
//        thrd.start();
//
//        if (termAlarmSetupCL != null) {
//            termAlarmSetupCL.alarmNoticeCanCel();
//        }
//
//        // アラーム設定画面を削除
//        TermAlarmSetupCL.removeInstance(delBO.getAlmId());
      // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] 確認ボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 確認ボタン
     */
    private BaseButton getConfirmButton() {
        // IV-V1-2-1 削除開始
        // if (confirmButton == null) {
        //     confirmButton = new BaseButton();
        //     confirmButton.setBounds(488, 271, 96, 25);
        //     confirmButton.setText("確　認");
        //     confirmButton.addActionListener(new ActionListener() {
        //         public void actionPerformed(ActionEvent e) {
        //             showSupportInfoCL();
        //         }
        //     });
        // }
        // IV-V1-2-1 削除終了
        // IV-V1-2-1 変更開始
        // return confirmButton;
        return null;
        // IV-V1-2-1 変更終了
    }

    /**
     * <p>[概 要] 対応情報詳細画面を起動します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void showSupportInfoCL() {
      // IV-V1-2-1 削除開始
//        // 画面間パラメータ格納CP生成します。
//        SupportInfoCP  infoCp = new SupportInfoCP();
//        // 対応情報詳細画面生成します。
//        SupportInfoCL infoCl = new SupportInfoCL();
//
//        // 対応番号をセットします。
//        infoCp.setTaiouId(taioId);
//        infoCp.setGamenId(getFunctionId());
//        // CWK2-0054PT 修正開始
////        infoCp.setOpcSbtCd(Integer.parseInt(ClientCommonInfo.getInstance().getConnOpcKbn()));
//        infoCp.setOpcSbtCd(cp.getWeOpcFlg());
//        // CWK2-0054PT 修正終了
//
//        // 対応情報詳細画面起動します。
//        try {
//            infoCl.receiveParameter(this, infoCp);
//            infoCl.setVisible(true);
//        } catch (IllegalArgumentException iae) {
//            // 既に起動中...のエラーは握りつぶします。
//        }
//
//        // 画面閉じます。
//        closeActionPerformed();
      // IV-V1-2-1 削除終了
    }

// CWK2-0146SP 追加開始
    /**
     * <p>[概 要] 通知履歴表示ボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 通知履歴表示ボタン
     */
    private BaseButton getDspFileButton() {
        // IV-V1-2-1 削除開始
        // if (dspFileButton == null) {
        //     dspFileButton = new BaseButton();
        //     dspFileButton.setBounds(216, 271, 106, 25);
        //     dspFileButton.setText("通知履歴表示");
        //     dspFileButton.addActionListener(new ActionListener() {
        //         public void actionPerformed(ActionEvent e) {
        //             // CWK2-0084MA 追加行
        //             AlarmRumblingManager.stopAlarm();
        //             dspAlarmNoticeHistory();
        //         }
        //     });
        // }
        // IV-V1-2-1 削除終了
        // IV-V1-2-1 変更開始
        // return dspFileButton;
        return null;
        // IV-V1-2-1 変更終了
    }

    /**
     * <p>[概 要] アラーム通知画面より通知履歴表示ボタン押下で呼び出されます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void dspAlarmNoticeHistory() {
      // IV-V1-2-1 削除開始
//        AlarmNoticeEventThread event = new AlarmNoticeEventThread(this, false);
//        // 通知履歴表示をイベント設定する。
//        event.setEventControl(AlarmNoticeEventThread.EVENT_CONTROL_DSP_ALARM_NOTICE_HISTORY);
//        // イベント実行
//        event.start();
      // IV-V1-2-1 削除終了
    }
//  CWK2-0146SP 追加終了

    /**
     * <p>[概 要] 対応番号のテキストフィールドを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 対応番号テキストフィールド
     */
    private BaseTextField getSupportTxtFld() {
        // IV-V1-2-1 削除開始
        // if (supportNoTxtFld == null) {
        //     supportNoTxtFld = new BaseTextField();
        //     supportNoTxtFld.setBounds(114, 12, 80, 25);
        //     supportNoTxtFld.setEditable(false);
        //     supportNoTxtFld.setLimitLen(11, false);
        // }
        // IV-V1-2-1 削除終了
        // IV-V1-2-1 変更開始
        // return supportNoTxtFld;
        return null;
        // IV-V1-2-1 変更終了
    }

    /**
     * <p>[概 要] エリアのテキストフィールドを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return エリアテキストフィールド
     */
    private BaseTextField getAreaTxtFld() {
        // IV-V1-2-1 削除開始
        // if (areaTxtFld == null) {
        //     areaTxtFld = new BaseTextField();
        //     areaTxtFld.setBounds(114, 43, 80, 25);
        //     areaTxtFld.setEditable(false);
        //     areaTxtFld.setLimitLen(10, false);
        // }
        // IV-V1-2-1 削除終了
        // IV-V1-2-1 変更開始
        // return areaTxtFld;
        return null;
        // IV-V1-2-1 変更終了
    }

    /**
     * <p>[概 要] 県域のテキストエリアを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return  県域のテキストエリア
     */
    private BaseTextField getPreregiTxtFld() {
        // IV-V1-2-1 削除開始
        // if (preregiTxtFld == null) {
        //     preregiTxtFld = new BaseTextField();
        //     preregiTxtFld.setBounds(254, 43, 80, 25);
        //     preregiTxtFld.setEditable(false);
        //     preregiTxtFld.setLimitLen(16, false);
        // }
        // IV-V1-2-1 削除終了
        // IV-V1-2-1 変更開始
        // return preregiTxtFld;
        return null;
        // IV-V1-2-1 変更終了
    }

    /**
     * <p>[概 要] サービスセンタのテキストエリアを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return サービスセンタのテキストエリア
     */
    private BaseTextField getServcntTxtFld() {
        // IV-V1-2-1 削除開始
        // if (servcntTxtFld == null) {
        //     servcntTxtFld = new BaseTextField();
        //     servcntTxtFld.setBounds(454, 43, 130, 25);
        //     servcntTxtFld.setEditable(false);
        //     servcntTxtFld.setLimitLen(20, false);
        // }
        // IV-V1-2-1 削除終了
        // IV-V1-2-1 変更開始
        // return servcntTxtFld;
        return null;
        // IV-V1-2-1 変更終了
    }

    /**
     * <p>[概 要] ビルのテキストフィールドを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビルテキストフィールド
     */
    private BaseTextField getBillTxtFld() {
        // IV-V1-2-1 削除開始
//         if (billTxtFld == null) {
//             billTxtFld = new BaseTextField();
//             // CWK2-0077FC 修正開始
// //            billTxtFld.setBounds(114, 74, 184, 25);
//             billTxtFld.setBounds(114, 74, 252, 25);
//             // CWK2-0077FC 修正終了
//             billTxtFld.setEditable(false);
//             // CWK2-0077FC 修正開始
// //            billTxtFld.setLimitLen(26, false);
//             billTxtFld.setLimitLen(40, false);
//             // CWK2-0077FC 修正終了
//         }
        // IV-V1-2-1 削除終了
        // IV-V1-2-1 変更開始
        // return billTxtFld;
        return null;
        // IV-V1-2-1 変更終了
    }

    /**
     * <p>[概 要] フロアテキストエリアを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return フロアテキストエリア
     */
    private BaseTextField getFloorTxtFld() {
        // IV-V1-2-1 削除開始
//         if (floorTxtFld == null) {
//             floorTxtFld = new BaseTextField();
//             // CWK2-0077FC 修正開始
// //            floorTxtFld.setBounds(114, 105, 260, 25);
//             floorTxtFld.setBounds(114, 105, 252, 25);
//             // CWK2-0077FC 修正終了
//             floorTxtFld.setEditable(false);
//             floorTxtFld.setLimitLen(40, false);
//         }
        // IV-V1-2-1 削除終了
        // IV-V1-2-1 変更開始
        // return floorTxtFld;
        return null;
        // IV-V1-2-1 変更終了
    }

    /**
     * <p>[概 要] 設備・号器のテキストエリアを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 設備・号器のテキストエリア
     */
    private BaseTextField getEquipTxtFld() {
        // IV-V1-2-1 削除開始
//         if (equipTxtFld == null) {
//             equipTxtFld = new BaseTextField();
//             // CWK2-0077FC 修正開始
// //            equipTxtFld.setBounds(114, 136, 500, 25);
//             equipTxtFld.setBounds(114, 136, 522, 25);
//             // CWK2-0077FC 修正終了
//             equipTxtFld.setEditable(false);
//             // CWK2-0077FC 修正開始
// //            equipTxtFld.setLimitLen(80, false);
//             equipTxtFld.setLimitLen(85, false);
//             // CWK2-0077FC 修正終了
//         }
        // IV-V1-2-1 削除終了
        // IV-V1-2-1 変更開始
        // return equipTxtFld;
        return null;
        // IV-V1-2-1 変更終了
    }

    /**
     * <p>[概 要] アラーム名称のテキストエリアを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return アラーム名称のテキストエリア
     */
    private BaseTextField getAlmNmTxtFld() {
        // IV-V1-2-1 削除開始
        // if (almNmTxtFld == null) {
        //     almNmTxtFld = new BaseTextField();
        //     almNmTxtFld.setBounds(114, 167, 190, 25);
        //     almNmTxtFld.setLimitLen(40, false);
        //     almNmTxtFld.setEditable(false);
        // }
        // IV-V1-2-1 削除終了
        // IV-V1-2-1 変更開始
        // return almNmTxtFld;
        return null;
        // IV-V1-2-1 変更終了
    }

    /**
     * <p>[概 要] アラーム種別テキストフィールドを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return アラーム種別テキストフィールド
     */
    private BaseTextField getAlmSyuTextField() {
        // IV-V1-2-1 削除開始
        // if (almSyuTxtFld == null) {
        //     almSyuTxtFld = new BaseTextField();
        //     almSyuTxtFld.setLimitLen(10, false);
        //     almSyuTxtFld.setEditable(false);
        //     almSyuTxtFld.setBounds(412, 167, 60, 25);
        // }
        // IV-V1-2-1 削除終了
        // IV-V1-2-1 変更開始
        // return almSyuTxtFld;
        return null;
        // IV-V1-2-1 変更終了
    }

    /**
     * <p>[概 要] 通知内容のテキストエリアを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 通知内容のテキストエリア
     */
    private BaseTextArea getAlmContTextArea() {
        // IV-V1-2-1 削除開始
        // if (almContTextArea == null) {
        //     almContTextArea = new BaseTextArea();
        //     almContTextArea.setBounds(114, 199, 328, 60);
        //     almContTextArea.setEditable(false);
        //     almContTextArea.setLimitLen(200);
        // }
        // IV-V1-2-1 削除終了
        // IV-V1-2-1 変更開始       
        // return almContTextArea;
        return null;
        // IV-V1-2-1 変更終了
    }

    /**
     * <p>[概 要] 激甚フラグチェックを行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param opcSbtCd 東西OPC識別コード
     * @return チェック結果
     */
    private boolean isGekijin(int opcSbtCd) {
      // IV-V1-2-1 削除開始 
//        if ((opcSbtCd == OpsSbtCdConstants.EAST
//            && ClientCommonInfo.getInstance().getEastOpcSvreFlag() == GekijinFlgConstants.CHANGE_DELIVERY)
//            || (opcSbtCd == OpsSbtCdConstants.WEST
//                && ClientCommonInfo.getInstance().getWestOpcSvreFlag() == GekijinFlgConstants.CHANGE_DELIVERY)) {
//            SimpleDateFormat sdf = new SimpleDateFormat("MM'/'dd' 'HH':'mm");
//            dialog = BaseDialog.createDialog(this,
//                    this.getTitle(),
//                    sdf.format(new Date()),
//                    DialogConstants.BUTTON_KIND_OK,
//                    DialogConstants.MESSAGE_KIND_ERROR,
//                    "CZ00116");
//
//            // ダイアログを表示します。
//            dialog.showDialog();
//            dialogFlg = DIALOG_GEKIJIN;
//            return true;
//        }
      // IV-V1-2-1 削除終了
        return false;
    }

    /**
     * <p>[概 要] データの情報をCPに格納します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void transferModifyStart() {
      // IV-V1-2-1 削除開始
//        //対応番号を設定します。
//        cp.setTaiouNo(acp.getTaiouNo());
//        //対応基本ＩＤを設定します。
//        cp.setTaiouId(Long.parseLong(acp.getTaiouId()));
//        //エリアを設定します。
//        cp.setSitenNm(acp.getSitenNm());
//        //県域支店ＣＤを設定します。
//        cp.setEigyoCd(acp.getEigyoCd());
//        //県域を設定します。
//        cp.setEigyoNm(acp.getEigyoNm());
//        //サービスセンタＣＤを設定します。
//        cp.setScCd(acp.getScCd());
//        //サービスセンタを設定します。
//        cp.setScNm(acp.getScNm());
//        //ビルＩＤを設定します。
//        // CWK2-0146SP修正開始
//        // cp.setBillId(acp.getBillId().toString());
//        cp.setBillId(acp.getBillId());
//        // CWK2-0146SP修正終了
//        //ビルを設定します。
//        cp.setBillNm(acp.getBillNm());
//        //ビルランクを設定します。
//        cp.setBilRank(acp.getBilRank());
//        //フロアＣＤを設定します。
//        cp.setFloorCd(acp.getFloorCd());
//        //フロア名称を設定します。
//        cp.setFloorNm(acp.getFloorNm());
//        //設備を設定します。
//        cp.setSotiId(acp.getSotiId());
//        //設備（名称）を設定します。
//        cp.setSotiNm(acp.getSotiNm());
//        //号器を設定します。
//        cp.setGoki(Integer.parseInt(acp.getGoki()));
//        //アラーム番号を設定します。
//        cp.setAlmsId(Long.parseLong(acp.getAlmsId()));
//        //アラーム名称を設定します。
//        cp.setAlmNm(acp.getAlmNm());
//        //通知内容を設定します。
//        cp.setTuchiNm(acp.getTuchiNm());
//        //簡易起動時間を設定します。
//        cp.setKnniKidoMdt(acp.getKnniKidoMdt());
//        //通知時隔を設定します。
//        cp.setTuchiIntval(acp.getTuchiIntval());
//        //通知時間を設定します。
//        cp.setTuchiMtm(acp.getTuchiMtm());
//        //繰り返し有効を設定します。
//        cp.setOrikaeFlg(acp.getOrikaeFlg());
//        //アラーム起動フラグを設定します。
//        cp.setAlmKidoFlg(acp.getAlmKidoFlg());
//        //アラーム種別を設定します。
//        cp.setAlmSbt(Integer.parseInt(acp.getAlmSbt()));
//        //資産管理会社を設定します。
//        cp.setSisnkaiNm(acp.getSisnkaiNm());
//        //ブロック支店CDを設定します。
//        cp.setSitenCd(acp.getSitenCd());
//        //設置フロアCDを設定します。
//        cp.setFloorCd(acp.getFloorCd());
//        //設置フロア名称を設定します。
//        cp.setFloorNm(acp.getFloorNm());
//        //資産管理会社CDを設定します。
//        cp.setSisnkaiCd(acp.getSisnkaiCd());
//        //東西OPC識別を設定します。
//        // CWK2-0054PT 修正開始
////        cp.setWeOpcFlg(Integer.parseInt(ClientCommonInfo.getInstance().getConnOpcKbn()));
//        cp.setWeOpcFlg(acp.getOpcSbtCd());
//        // CWK2-0054PT 修正終了
      // IV-V1-2-1 削除終了
    }

}

/*
 * $Log: AlarmNoticeCL.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */

