package jp.co.ntt_f.ops.client.support.support.supportcontact.telcontactcust;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.ItemEvent;
import java.awt.event.ItemListener;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Map;

import javax.swing.ButtonGroup;

import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
import jp.co.ntt_f.ops.base.util.log.ErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.base.util.misc.StringUtil;
import jp.co.ntt_f.ops.client.base.control.ClientCommonInfo;
import jp.co.ntt_f.ops.client.base.control.ICsMessageListener;
import jp.co.ntt_f.ops.client.base.gui.AbstractFrame;
import jp.co.ntt_f.ops.client.base.gui.adapter.CloseButtonActionAdapter;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseButton;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseComboBox;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseComboBoxItem;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseDialog;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseFocusTraversalPolicy;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseLabel;
import jp.co.ntt_f.ops.client.base.gui.widgets.BasePanel;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseRadioButton;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseTextArea;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseTextField;
import jp.co.ntt_f.ops.client.base.util.ClientUtil;
import jp.co.ntt_f.ops.client.common.constants.DialogConstants;
import jp.co.ntt_f.ops.client.support.base.AbstractSupportFrame;
import jp.co.ntt_f.ops.client.support.common.IMessageReceiver;
import jp.co.ntt_f.ops.client.support.common.IParameterReceiver;
import jp.co.ntt_f.ops.client.support.common.ReadComboValueManager;
import jp.co.ntt_f.ops.client.support.common.SComEventThread;
import jp.co.ntt_f.ops.client.support.control.SupportCsMessageDispatcher;
import jp.co.ntt_f.ops.client.support.support.supportcontact.telcancel.TelCallEventThread;
import jp.co.ntt_f.ops.client.support.support.supportcontact.telcancel.TelCancelCL;
import jp.co.ntt_f.ops.common.constants.GekijinFlgConstants;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.common.constants.OpsSbtCdConstants;
import jp.co.ntt_f.ops.common.constants.RenHaisnSbtConstants;
import jp.co.ntt_f.ops.common.constants.RenrakuKekaConstants;
import jp.co.ntt_f.ops.message.cs.support.common.AbstractSupportRequestMsgBO;
import jp.co.ntt_f.ops.message.cs.support.supportcontact.telcancel.TelCancelResBO;
import jp.co.ntt_f.ops.message.cs.support.supportcontact.telcontact.TelCallReqBO;
import jp.co.ntt_f.ops.message.cs.support.supportcontact.telcontact.TelCallResBO;
import jp.co.ntt_f.ops.message.cs.support.supportcontact.telcontact.TelContactEntryReqBO;
import jp.co.ntt_f.ops.message.cs.support.supportcontact.telcontact.TelContactEntryResBO;
import jp.co.ntt_f.ops.message.cs.support.supportcontact.telcontact.TelContactInitReqBO;
import jp.co.ntt_f.ops.message.cs.support.supportcontact.telcontact.TelContactInitResBO;
import jp.co.ntt_f.ops.message.cs.support.supportcontact.telcontact.TelDiscnctReqBO;
import jp.co.ntt_f.ops.message.cs.support.supportcontact.telcontact.TelDiscnctResBO;
import jp.co.nttcom.parts.io.ComwareConfigAccessException;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 電話連絡（お客様）画面です。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] JDK 21.0.8, Raspberry 1.4.1, WebLogic 14.1.2</p>
 * <p>[履 歴] 2006/07/03 CWK2-0276 PT2 ラジオボタン制御修正。
 *            2006/08/01 CWK2-0066 MA  CTI機能修正。
 *            2006/08/08 CWK2-0006 FC2 対応。
 *            2026/03/13 IV-V1-2-1 削除</p>
 * <p>Copyright(c) 2005,2027 NTT Anode Energy Corporation. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 田尻 秀信 初版
 * @author 2006/07/03 武正 貴嗣 CWK2-0276 PT2 ラジオボタン制御修正
 * @author 2006/08/01 武正 貴嗣 CWK2-0066 MA  CTI機能修正
 * @author 2006/08/08 武正 貴嗣 CWK2-0006 FC2 対応
 * @author 2026/03/13 西川 徹   IV-V1-2-1 削除
 */
public class TelContactCustCL extends AbstractSupportFrame
        implements ICsMessageListener, IParameterReceiver, IMessageReceiver {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: TelContactCustCL.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * 機能IDに電話連絡（お客様）の画面IDを設定します。
     */
    private static final String FUNCTION_ID = "F020600";

    /**
     * 機能名に電話連絡（お客様）の画面名を設定します。
     */
    private static final String FUNCTION_NAME = "電話連絡（お客様）";

    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH =
        MessageHandlerUtil.getMessageHandlingHelper(TelContactCustCL.class);

    /**
     * メッセージIDです。
     */
    public static final String MESSAGE_ID = "BF2105";

    // CWK2-0276 PT2 削除開始
//    /**
//     * 閉じるの確認のダイアログのメッセージＩＤです。
//     */
//    private static final String CLOSE_QUESTION_DIALOG = "CF26010";
    // CWK2-0276 PT2 削除終了

    /**
     * 必須入力エラーのメッセージＩＤです。
     */
    private static final String INDISP_WARNING_DIALOG = "CZ00001";

    // CWK2-0276 PT2 削除開始
//    /**
//     * 必須選択エラーのメッセージＩＤです。
//     */
//    private static final String INPUT_CHECKBOX_WARNING_DIALOG = "CZ00002";
//
//    /**
//     * 電話発信処理正常のメッセージＩＤです。
//     */
//    private static final String CALL_SUCCESS_MESSAGE = "CF26001";
    // CWK2-0276 PT2 削除終了

    /**
     * 切断処理正常のメッセージＩＤです。
     */
    private static final String DISCNCT_SUCCESS_MESSAGE = "CF26003";

    /**
     * 登録処理正常のメッセージＩＤです。
     */
    private static final String ENTRY_SUCCESS_MESSAGE = "CF26004";

    /**
     * 電話発信処理異常のメッセージＩＤです。
     */
    private static final String CALL_FAILURE_MESSAGE = "CF26024";

    /**
     * 電話切断処理異常のメッセージＩＤです。
     */
    private static final String DISCNCT_FAILURE_MESSAGE = "CF26025";

    /**
     * 電話キャンセル処理異常のメッセージＩＤです。
     */
    private static final String CANCEL_FAILURE_MESSAGE = "CF26027";

    // CWK2-0276 PT2 削除開始
//    /**
//     * 電話キャンセル処理正常のメッセージＩＤです。
//     */
//    private static final String CANCEL_SUCCESS_MESSAGE = "CF26028";
    // CWK2-0276 PT2 削除終了

    /**
     * 内線番号取得エラーのメッセージＩＤです。
     */
    private static final String EXTENSION_NUM_MESSAGE = "CF26029";

    // CWK2-0006 FC2 削除開始
//    /**
//     * 内線番号取得時のExceptionが発生した時のメッセージＩＤです。
//     */
//    // CWK2-0276 PT2 修正開始
////    private static final String EXTENSION_EXCEPTION_MESSAGE = "CY00004";
//    private static final String EXTENSION_EXCEPTION_MESSAGE = "CZ00102";
//    // CWK2-0276 PT2 修正終了
    // CWK2-0006 FC2 削除開始

    /**
     * 必須エラーのメッセージＩＤです。
     */
    private static final String PARAM_ERROR_DIALOG = "CF26041";

    /**
     * 必須エラーの埋め込みメッセージです。
     */
    private static final String[] PARAM_ERROR_MESSAGE = {"電話番号", FUNCTION_NAME};

    /**
     * 内線番号のXMLファイル名です。
     */
    private static final String XMLNAME = "extensionNum.xml";

    /**
     * 0報優先順位が設定されていない場合の値です。
     */
    private static final int ZEROHOU_NO_SET = 999;

    /**
     * パネルです。
     */
    private BasePanel jContentPane = null;

    /**
     * ラベルです。
     */

    /**
     * 連絡先です。
     */
    private BaseLabel renrakuSakiLabel = null;
    /**
     * 連絡元です。
     */
    private BaseLabel renrakuMotoLabel = null;
    /**
     * 連絡結果です。
     */
    private BaseLabel renrakuKekkaLabel = null;
    /**
     * 連絡内容です。
     */
    private BaseLabel renrakuNaiyoLabel = null;
    /**
     * 電話番号（会社昼間）です。
     */
    private BaseLabel telCompDayLabel = null;
    /**
     * 電話番号（会社夜間）です。
     */
    private BaseLabel telCompNightLabel = null;
    /**
     * 電話番号（携帯）です。
     */
    private BaseLabel telMobileLabel = null;
    /**
     * 電話番号（自宅）です。
     */
    private BaseLabel telHomeLabel = null;
    /**
     * 状況表示です。
     */
    private BaseLabel jyoukyouLabel = null;

    /**
     * ラジオボタンです。
     */
    /**
     * 電話番号（会社昼間）です。
     */
    private BaseRadioButton telCompDayRadioButton = null;
    /**
     * 電話番号（会社夜間）です。
     */
    private BaseRadioButton telCompNightRadioButton = null;
    /**
     * 電話番号（携帯）です。
     */
    private BaseRadioButton telMobileRadioButton = null;
    /**
     * 電話番号（自宅）です。
     */
    private BaseRadioButton telHomeRadioButton = null;
    /**
     * ０報連絡です。
     */
    private BaseRadioButton zeroHouRadioButton = null;
    /**
     * 情報連絡です。
     */
    private BaseRadioButton jyouHouRadioButton = null;
    /**
     * 終報連絡です。
     */
    private BaseRadioButton syuuHouRadioButton = null;

    /**
     * 連絡先電話番号グループです。
     */
    private ButtonGroup groupNumber = new ButtonGroup();
    /**
     * 連絡方法グループです。
     */
    private ButtonGroup groupKind = new ButtonGroup();

    /**
     * コンボボックスです。
     */
    private BaseComboBox contactResultCBox = null;

    /**
     * テキストフィールドです。
     */

    /**
     * 連絡先会社名称です。
     */
    private BaseTextField contactSCompany = null;
    /**
     * 連絡先部署名称です。
     */
    private BaseTextField contactSPost = null;
    /**
     * 連絡先担当者名称です。
     */
    private BaseTextField contactSName = null;
    /**
     * 連絡元会社名称です。
     */
    private BaseTextField contactMCompany = null;
    /**
     * 連絡元部署名称です。
     */
    private BaseTextField contactMPost = null;
    /**
     * 連絡元担当者名称です。
     */
    private BaseTextField contactMName = null;

    /**
     * 連絡内容テキストエリアです。
     */
    private BaseTextArea textAreaContent = null;

    /**
     * ボタンです。
     */
    /**
     * 閉じるボタンです。
     */
    private BaseButton closeBtn = null;
    /**
     * 発信ボタンです。
     */
    private BaseButton callBtn = null;
    /**
     * 切断ボタンです。
     */
    private BaseButton discnctBtn = null;
    /**
     * 登録ボタンです。
     */
    private BaseButton entryBtn = null;

    /**
     * ダイアログです。
     */
    private BaseDialog dialog = null;

    // CWK2-0006 FC2 削除開始
//    /**
//     * 前画面のインスタンスです。
//     */
//    private AbstractFrame parentFrame = null;
    // CWK2-0006 FC2 削除終了

    /**
     * 前画面からのパラメータです。
     */
    private TelContactCustCP cp = null;

    /**
     * 端末共通情報を保持しておきます。
     */
    private ClientCommonInfo clientInfo = null;

    /**
     * 発信した電話番号です。
     */
    private String callTelNumber = null;

    /**
     * NG要因です。
     */
    private String ngYouinCd = null;

    /**
     * キャンセルフレームです。
     */
    private TelCancelCL cancelFrame = null;

    /**
     * キャンセルフラグです。
     */
    private boolean cancelFlg = false;

    /**
     * 東西OPC識別CDです。
     */
    private int opcSbtCd = NullValueConstants.INT_NULL;

    /**
     * 終了フラグです。
     */
    private boolean endFlg = false;

    /**
     * 連絡結果（リスト）です。
     */
    List contactResultList = null;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public TelContactCustCL() {
        super(true);
        initialize();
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
      // IV-V1-2-1 削除開始
//        // 内線番号を取得します。
//        String extensionNum = getExtensionNum();
//        if (extensionNum == null || extensionNum.equals("")) {
//            // 画面を閉じます。
//            endFlg = true;
//            return;
//        }
//
//        // CWK2-0006 FC2 削除行
////        parentFrame = newParentFrame;
//        cp = (TelContactCustCP)newParameter;
//
//        // 必須チェックを行います。
//        if (!paramChk()) {
//            errorMultiMsgDialog(PARAM_ERROR_DIALOG, PARAM_ERROR_MESSAGE);
//            return;
//        }
//        // 東西OPC識別CDを設定します。
//        if (cp.getOpcSbtCd() != NullValueConstants.INT_NULL) {
//            opcSbtCd = cp.getOpcSbtCd();
//        }
//        // 画面に画面間パラメータの値を設定します。
//        setDisplay();
//        // コンボ情報を取得します。
//        getCombo();
      // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] 必須チェックを行います。</p>
     * <p>[詳 細] 電話番号がすべて設定されていない場合、エラーとします。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 必須チェック結果 true:チェックOK false:チェックNG
     */
    private boolean paramChk() {
      // IV-V1-2-1 削除開始
//        // 電話番号がすべてNullもしくは空文字の場合エラーとします。
//        if ((cp.getTelCompDay() == null || cp.getTelCompDay().equals(""))
//         && (cp.getTelCompNight() == null || cp.getTelCompNight().equals(""))
//         && (cp.getTelHome() == null || cp.getTelHome().equals(""))
//         && (cp.getTelMobile() == null || cp.getTelMobile().equals(""))) {
//            endFlg = true;
//            return false;
//        }
      // IV-V1-2-1 削除終了
      return true;
    }

    /**
     * <p>[概 要] 画面間パラメータを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newParameter 画面間パラメータ
     */
    public void receiveParameter(Object newParameter) {
      // IV-V1-2-1 削除行
      // receiveParameter(null, newParameter);
    }

    /**
     * <p>[概 要] ダイアログのボタン押下結果を受けます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param answer ボタン押下結果
     */
    public void receiveDialogAnswer(int answer) {
      // IV-V1-2-1 削除開始
//        if ((answer == DialogConstants.YES_OPTION || answer == DialogConstants.OK_OPTION)
//                && endFlg) {
//            //画面を閉じます。
//            closeActionPerformed();
//        }
      // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概要]画面終了時に呼ばれます。</p>
     * <p>[詳細]特にありません。</p>
     * <p>[備考]特にありません。</p>
     */
    public void closeActionPerformed() {
      // IV-V1-2-1 削除開始
//        SupportCsMessageDispatcher.getInstance().removeCsMessageListener(this);
//        dispose();
      // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概要]サーバからのメッセージ受信通知を受けます。</p>
     * <p>[詳細]特にありません。</p>
     * <p>[備考]特にありません。</p>
     * @param message メッセージ受信通知
     */
    public void csMessageArrived(ICsMessage message) {
        // 特に何もしません。
    }

    /**
     * <p>[概 要] サーバからのレスポンスメッセージを受信します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param message レスポンスメッセージ
     */
    public void receiveMessage(ICsMessage message) {
      // IV-V1-2-1 削除開始
//        // サーバからのレスポンス処理によって分岐します。
//        if (message instanceof TelCallResBO) {
//            // 発信の場合の処理です。
//            // キャンセル済みでない場合は、メッセージ出力処理をします。
//            if (!cancelFlg) {
//                contactResultCBox.setSelectedIndex(1);
//
//                // 正常の場合の処理です。
//                if (message.isProcessResultNormal()) {
//                    contactResultCBox.setSelectedIndex(1);
//                    TelCallResBO res = (TelCallResBO)message;
//                    // 連絡結果をセットします。
//                    int idx = 0;
//                    int renrakuKekka = res.getRenrakuKekka();
//                    if (contactResultList != null && contactResultList.size() > 0) {
//                        for (int i = 0; i < contactResultList.size(); i++) {
//                            Map wkMap = (Map) contactResultList.get(i);
//                            String cd = wkMap.get("CD").toString();
//                            if (renrakuKekka == Integer.parseInt(cd)) {
//                                idx = i;
//                            }
//                        }
//                        contactResultCBox.setSelectedIndex(idx);
//                    }
//
//                    // NG要因のコードです。
//                    ngYouinCd = res.getNgYouinCd();
//                    if (res.getRenrakuKekka() == RenrakuKekaConstants.SUCCESS) {
//                        // 接続先電話番号を設定します。
//                        callTelNumber = res.getSetsuzokuTel();
//                        if (MHH.isDebug()) {
//                           MHH.debug(this.getTitle() + ":接続先電話番号 = " + callTelNumber);
//                        }
//                        // ボタンの制御をします。
//                        callBtn.setEnabled(true);
//                        discnctBtn.setEnabled(true);
//                        entryBtn.setEnabled(true);
//                        closeBtn.setEnabled(true);
//
//                    } else {
//                        // ボタンの制御をします。
//                        callBtn.setEnabled(true);
//                        // CWK2-0006 FC2 修正開始
////                        discnctBtn.setEnabled(false);
//                        discnctBtn.setEnabled(true);
//                        // CWK2-0006 FC2 修正終了
//                        entryBtn.setEnabled(true);
//                        closeBtn.setEnabled(true);
//                    }
//                    // 状況メッセージを表示します。
//                    if (ngYouinCd != null && !ngYouinCd.equals("")) {
//                        jyoukyouLabel.setText(getCtiReceiveMessage(Integer.parseInt(ngYouinCd)));
//                    }
//
//                } else {
//                    // ＮＧの場合、エラーメッセージを表示します。
//                    String dispMessage = MessageHandlerUtil.getMessage(CALL_FAILURE_MESSAGE, null);
//                    jyoukyouLabel.setText(dispMessage);
//                }
//            }
//        } else if (message instanceof TelDiscnctResBO) {
//        // 切断の場合の処理です。
//
//            // 正常の場合の処理です。
//            if (message.isProcessResultNormal()) {
//                TelDiscnctResBO res = (TelDiscnctResBO)message;
//                // 切断の結果コードを取得します。
//                String kekkaCd = res.getKekkaCd();
//                // 成功の場合の処理です。
//                if (kekkaCd != null && kekkaCd.equals(String.valueOf(RenrakuKekaConstants.SUCCESS))) {
//                    // ボタンの制御をします。
//                    callBtn.setEnabled(true);
//                    discnctBtn.setEnabled(true);
//                    entryBtn.setEnabled(true);
//                    closeBtn.setEnabled(true);
//
//                    // 正常の場合、メッセージを表示します。
//                    String dispMessage = MessageHandlerUtil.getMessage(DISCNCT_SUCCESS_MESSAGE, null);
//                    jyoukyouLabel.setText(dispMessage);
//                } else {
//                    // ＮＧの場合、エラーメッセージを表示します。
//                    String dispMessage = MessageHandlerUtil.getMessage(DISCNCT_FAILURE_MESSAGE, null);
//                    jyoukyouLabel.setText(dispMessage);
//                }
//            } else {
//                // ＮＧの場合、エラーメッセージを表示します。
//                String dispMessage = MessageHandlerUtil.getMessage(DISCNCT_FAILURE_MESSAGE, null);
//                jyoukyouLabel.setText(dispMessage);
//            }
//        } else if (message instanceof TelContactEntryResBO) {
//        // 登録の場合の処理です。
//
//            // 正常の場合の処理です。
//            if (message.isProcessResultNormal()) {
//                // ボタンの制御をします。
//                callBtn.setEnabled(true);
//                discnctBtn.setEnabled(true);
//                // CWK2-0066 MA 修正開始
////                entryBtn.setEnabled(false);
//                entryBtn.setEnabled(true);
//                // CWK2-0066 MA 修正終了
//                closeBtn.setEnabled(true);
//
//                // 正常の場合、メッセージを表示します。
//                String dispMessage = MessageHandlerUtil.getMessage(ENTRY_SUCCESS_MESSAGE, null);
//                jyoukyouLabel.setText(dispMessage);
//
//                // 接続先番号をクリアします。
//                callTelNumber = null;
//            }
//
//        } else if (message instanceof TelCancelResBO) {
//            // キャンセル処理の場合です。
//            // 発呼済みでない場合は、メッセージ出力処理をします。
//            if (cancelFrame != null) {
//                // 正常の場合の処理です。
//                if (message.isProcessResultNormal()) {
//                    TelCancelResBO res = (TelCancelResBO)message;
//                    // キャンセルの結果コードを取得します。
//                    String kekkaCd = res.getKekkaCd();
//                    // 成功の場合の処理です。
//                    if (kekkaCd != null && kekkaCd.equals(String.valueOf(RenrakuKekaConstants.SUCCESS))) {
//                        // ボタンの制御をします。
//                        callBtn.setEnabled(true);
//                        // CWK2-0006 FC2 修正開始
////                        discnctBtn.setEnabled(false);
//                        discnctBtn.setEnabled(true);
//                        // CWK2-0006 FC2 修正終了
//                        // CWK2-0066 MA 修正開始
////                        entryBtn.setEnabled(false);
//                        entryBtn.setEnabled(true);
//                        // CWK2-0066 MA 修正終了
//                        closeBtn.setEnabled(true);
//
//                        // 正常の場合、メッセージを表示します。
//                        String dispMessage = MessageHandlerUtil.getMessage(TelCallResBO.CTI_CANCEL_MESSAGE, null);
//                        jyoukyouLabel.setText(dispMessage);
//
//                        // キャンセルフラグをtrueにします。
//                        cancelFlg = true;
//
//                        // 接続先番号をクリアします。
//                        callTelNumber = null;
//
//                        // キャンセルした場合は"不出"を登録します。
//                        ngYouinCd = "3";
//
//                    // 失敗の場合の処理です。
//                    } else {
//                        // ＮＧの場合、エラーメッセージを表示します。
//                        String dispMessage = MessageHandlerUtil.getMessage(CANCEL_FAILURE_MESSAGE, null);
//                        jyoukyouLabel.setText(dispMessage);
//                    }
//                } else {
//                    // ＮＧの場合、エラーメッセージを表示します。
//                    String dispMessage = MessageHandlerUtil.getMessage(CANCEL_FAILURE_MESSAGE, null);
//                    jyoukyouLabel.setText(dispMessage);
//                }
//            }
//        } else if (message instanceof TelContactInitResBO) {
//            TelContactInitResBO res = (TelContactInitResBO)message;
//            // エラーの場合画面を閉じます。
//            if (message.isProcessResultError()
//                    || res.getProcessResult().equals(TelContactInitResBO.RESULT_NO_MASTER_DATA)) {
//                endFlg = true;
//                return;
//            }
//
//            // 連絡結果（リスト）を取得します。
//            contactResultList = res.getContactresultList();
//            // コンボ情報を設定します。
//            setCombo();
//        }
//        // キャンセルフレームを消します。
//        if (cancelFrame != null) {
//            cancelFrame.closeActionPerformed();
//            cancelFrame = null;
//        }
      // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概要]CTIからの応答メッセージを設定します。</p>
     * <p>[詳細]特にありません。</p>
     * <p>[備考]特にありません。</p>
     * @param iCtiReceiveCode CTIからの応答コード
     * @return 応答コードに対応したメッセージ文字列
     */
    public String getCtiReceiveMessage(int iCtiReceiveCode) {
      // IV-V1-2-1 削除開始
//        // メッセージを格納します。
//        String strCtiReceiveMessage = "";
//
//        // 応答コードからメッセージを設定します。
//        if (iCtiReceiveCode == TelCallResBO.CTI_SUCCESS_CODE) {
//            strCtiReceiveMessage = MessageHandlerUtil.getMessage(TelCallResBO.CTI_SUCCESS_MESSAGE, null);
//        } else if (iCtiReceiveCode == TelCallResBO.CTI_TALK_CODE) {
//            strCtiReceiveMessage = MessageHandlerUtil.getMessage(TelCallResBO.CTI_TALK_MESSAGE, null);
//        } else if (iCtiReceiveCode == TelCallResBO.CTI_NOTELNUMBER_CODE) {
//            strCtiReceiveMessage = MessageHandlerUtil.getMessage(TelCallResBO.CTI_NOTELNUMBER_MESSAGE, null);
//        } else if (iCtiReceiveCode == TelCallResBO.CTI_CALLTIMEOUT_CODE) {
//            strCtiReceiveMessage = MessageHandlerUtil.getMessage(TelCallResBO.CTI_CALLTIMEOUT_MESSAGE, null);
//        } else if (iCtiReceiveCode == TelCallResBO.CTI_CALLERRER_CODE) {
//            strCtiReceiveMessage = MessageHandlerUtil.getMessage(TelCallResBO.CTI_CALLERRER_MESSAGE, null);
//        } else if (iCtiReceiveCode == TelCallResBO.CTI_ORIGINCALLBUSSY_CODE) {
//            strCtiReceiveMessage = MessageHandlerUtil.getMessage(TelCallResBO.CTI_ORIGINCALLBUSSY_MESSAGE, null);
//        } else if (iCtiReceiveCode == TelCallResBO.CTI_ORIGINCALLTIMEOUT_CODE) {
//            strCtiReceiveMessage = MessageHandlerUtil.getMessage(TelCallResBO.CTI_ORIGINCALLTIMEOUT_MESSAGE, null);
//        } else if (iCtiReceiveCode == TelCallResBO.CTI_CANCEL_CODE) {
//            strCtiReceiveMessage = MessageHandlerUtil.getMessage(TelCallResBO.CTI_CANCEL_MESSAGE, null);
//        } else if (iCtiReceiveCode == TelCallResBO.CTI_BADPARMETER_CODE) {
//            strCtiReceiveMessage = MessageHandlerUtil.getMessage(TelCallResBO.CTI_BADPARMETER_MESSAGE, null);
//        } else if (iCtiReceiveCode == TelCallResBO.CTI_DISPOSENG_CODE) {
//            strCtiReceiveMessage = MessageHandlerUtil.getMessage(TelCallResBO.CTI_DISPOSENG_MESSAGE, null);
//        }
      // IV-V1-2-1 削除終了
      
      // IV-V1-2-1 変更行
      //  return strCtiReceiveMessage;
      return null;
    }

    /**
     * <p>[概要]初期処理を実行します。</p>
     * <p>[詳細]特にありません。</p>
     * <p>[備考]特にありません。</p>
     */
    public void initialize() {
      // IV-V1-2-1 削除開始
//        // 機能IDを設定します。
//        super.setFunctionId(FUNCTION_ID);
//        // タイトルを設定します。
//        this.setTitle(FUNCTION_NAME);
//        // 実行時及び本番環境ではコメントアウト(VisualEditor編集用)
//        //this.setBounds(0, 0, 490, 630);
//        // 実行時及び本番環境ではコメント解除(実行時及び本番環境用)
//        this.setBounds(ClientUtil.getKeepRectangle(FUNCTION_ID, 490, 630));
//        // CS間メッセージのリスナーを登録します。
//        SupportCsMessageDispatcher.getInstance().addCsMessageListener(this);
//
//        // 東西OPC識別CDを設定します。
//        // デフォルトは共通端末情報から取得します。
//        opcSbtCd = Integer.parseInt(ClientCommonInfo.getInstance().getConnOpcKbn());
//
//        this.setContentPane(getJContentPane());
//        // フォーカストラヴァーサルポリシーを生成します。
//        BaseFocusTraversalPolicy order = new BaseFocusTraversalPolicy();
//        // フォーカスオーダーを設定します。
//        order.addOrderComponent(contactSCompany);
//        order.addOrderComponent(contactSPost);
//        order.addOrderComponent(contactSName);
//        order.addOrderComponent(contactMCompany);
//        order.addOrderComponent(contactMPost);
//        order.addOrderComponent(contactMName);
//        order.addOrderComponent(telCompDayRadioButton);
//        order.addOrderComponent(telCompNightRadioButton);
//        order.addOrderComponent(telMobileRadioButton);
//        order.addOrderComponent(telHomeRadioButton);
//        order.addOrderComponent(zeroHouRadioButton);
//        order.addOrderComponent(jyouHouRadioButton);
//        order.addOrderComponent(syuuHouRadioButton);
//        order.addOrderComponent(contactResultCBox);
//        order.addOrderComponent(textAreaContent.getTextArea());
//        order.addOrderComponent(callBtn);
//        order.addOrderComponent(discnctBtn);
//        order.addOrderComponent(entryBtn);
//        order.addOrderComponent(closeBtn);
//        this.setFocusTraversalPolicy(order);
//
//        // ボタンの制御をします。
//        callBtn.setEnabled(true);
//        discnctBtn.setEnabled(true);
//        // CWK2-0066 MA 修正開始
////        entryBtn.setEnabled(false);
//        entryBtn.setEnabled(true);
//        // CWK2-0066 MA 修正終了
//        closeBtn.setEnabled(true);
      // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] 画面に値を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public void setDisplay() {
      // IV-V1-2-1 削除開始
//        // 画面間パラメータを画面に設定します。
//        setParameter();
//        // 端末共通情報を取得します。
//        clientInfo = ClientCommonInfo.getInstance();
//        // 端末共通情報を画面に設定します。
//        setClientInfo();
      // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] 連絡結果のコンボボックスを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public void getCombo() {
      // IV-V1-2-1 削除開始
//        // リクエストBOを取得します。
//        TelContactInitReqBO req = new TelContactInitReqBO();
//        // 東西ＯＰＣ区分を設定します。
//        req.setOpcSbtCd(opcSbtCd);
//        // 送信元機能名をセットします。
//        req.setSenderFunctionName(FUNCTION_NAME);
//        // メッセージIDを設定します。
//        req.setMessageId(MESSAGE_ID);
//        // デシジョンポイントを設定します。
//        req.setDesisionType(AbstractSupportRequestMsgBO.DESISION_TYPE_P_4);
//        // サーバ処理実行します。
//        SComEventThread thrd = new SComEventThread(this, req);
//        thrd.start();
      // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] 連絡結果のコンボボックスを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public void setCombo() {
      // IV-V1-2-1 削除開始
//        contactResultCBox.removeAllBaseComboBoxItem();
//        if (contactResultList != null && contactResultList.size() > 0) {
//            for (int i = 0; i < contactResultList.size(); i++) {
//                Map wkMap = (Map) contactResultList.get(i);
//                String cd = wkMap.get("CD").toString();
//                String nm = wkMap.get("NM").toString();
//                contactResultCBox.addBaseComboBoxItem(new BaseComboBoxItem(nm,
//                        cd));
//            }
//            contactResultCBox.setSelectedIndex(0);
//        }
      // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概要]画面間パラメータを画面に設定します。</p>
     * <p>[詳細]特にありません。</p>
     * <p>[備考]特にありません。</p>
     */
    public void setParameter() {
      // IV-V1-2-1 削除開始
//        // 連絡先会社名称を表示します。
//        contactSCompany.setText(cp.getRenrakuCompNm());
//        // 連絡先部署名称を表示します。
//        contactSPost.setText(cp.getRenrakuBumnNm());
//        // 連絡先担当者名称を表示します。
//        contactSName.setText(cp.getRenrakuAiteNm());
//        // 電話番号（会社昼間）を表示します。
//        telCompDayLabel.setText(cp.getTelCompDay());
//        // 電話番号（会社夜間）を表示します。
//        telCompNightLabel.setText(cp.getTelCompNight());
//        // 電話番号（携帯）を表示します。
//        telMobileLabel.setText(cp.getTelMobile());
//        // 電話番号（自宅）を表示します。
//        telHomeLabel.setText(cp.getTelHome());
//
//        // チェックボックスの可／不可を設定します。
//        setCheckBox();
//        // チェックボックスの選択を設定します。
//        setDefultCheck();
//        // CWK2-0276 PT2 修正開始
//        setRedioRenrakuKbn(cp.getYusenJun());
//        // CWK2-0276 PT2 修正終了
      // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概要]チェックボックスの可／不可を設定します。</p>
     * <p>[詳細]特にありません。</p>
     * <p>[備考]特にありません。</p>
     */
    public void setCheckBox() {
      // IV-V1-2-1 削除開始
//        // 電話番号が設定されていない場合、ラジオボタンを非活性にします。
//        if (telCompDayLabel.getText() == null
//                || telCompDayLabel.getText().equals("")) {
//            telCompDayRadioButton.setEnabled(false);
//        }
//        if (telCompNightLabel.getText() == null
//                || telCompNightLabel.getText().equals("")) {
//            telCompNightRadioButton.setEnabled(false);
//        }
//        if (telMobileLabel.getText() == null
//                || telMobileLabel.getText().equals("")) {
//            telMobileRadioButton.setEnabled(false);
//        }
//        if (telHomeLabel.getText() == null
//                || telHomeLabel.getText().equals("")) {
//            telHomeRadioButton.setEnabled(false);
//        }
      // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概要]チェックボックスの選択を設定します。</p>
     * <p>[詳細]特にありません。</p>
     * <p>[備考]特にありません。</p>
     */
    public void setDefultCheck() {
      // IV-V1-2-1 削除開始
//        // 電話番号が設定されている先頭の番号をデフォルトとして設定します。
//        if (telCompDayRadioButton.isEnabled()) {
//            telCompDayRadioButton.setSelected(true);
//            return;
//        }
//        if (telCompNightRadioButton.isEnabled()) {
//            telCompNightRadioButton.setSelected(true);
//            return;
//        }
//        if (telMobileRadioButton.isEnabled()) {
//            telMobileRadioButton.setSelected(true);
//            return;
//        }
//        if (telHomeRadioButton.isEnabled()) {
//            telHomeRadioButton.setSelected(true);
//            return;
//        }
      // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概要]連絡区分ラジオボタンの活性/非活性制御を行います。</p>
     * <p>[詳細]0報優先順位が設定されている場合のみ、0報・終報連絡ラジオボタンを活性化します。</p>
     * <p>[備考]特にありません。</p>
     * @param yusenJun 0報優先順位
     */
    public void setRedioRenrakuKbn(int yusenJun) {
      // IV-V1-2-1 削除開始
//        // 0報優先順位が設定されている場合
//        if (ZEROHOU_NO_SET == yusenJun || NullValueConstants.INT_NULL == yusenJun) {
//            // ラジオボタンを非活性にします。
//            zeroHouRadioButton.setEnabled(false);   // 0報連絡
//            syuuHouRadioButton.setEnabled(false);   // 終報連絡
//            // デフォルト値を設定します。
//            jyouHouRadioButton.setSelected(true);   // 情報連絡
//        }
      // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概要]端末共通情報を画面に設定します。</p>
     * <p>[詳細]特にありません。</p>
     * <p>[備考]特にありません。</p>
     */
    public void setClientInfo() {
      // IV-V1-2-1 削除開始
//        // 連絡元会社名称を表示します。
//        contactMCompany.setText(clientInfo.getCompanyNm());
//        // 連絡元部署名称を表示します。
//        contactMPost.setText(clientInfo.getBusyoNm());
//        // 連絡元担当者名称を表示します。
//        if (clientInfo.getPersonalUserName() != null) {
//            contactMName.setText(clientInfo.getPersonalUserName());
//        } else {
//            contactMName.setText(clientInfo.getUserName());
//        }
      // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] メインパネルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return  BasePanel メインパネル
     */
    private BasePanel getJContentPane() {
      // IV-V1-2-1 削除開始
//        if (jContentPane == null) {
//            // メインパネル
//            jContentPane = new BasePanel();
//            jContentPane.setLayout(null);
//            // ラベル
//            jContentPane.add(getRenrakuSakiLabel(), null);
//            jContentPane.add(getRenrakuMotoLabel(), null);
//            jContentPane.add(getTelCompDayLabel(), null);
//            jContentPane.add(getTelCompNightLabel(), null);
//            jContentPane.add(getTelMobileLabel(), null);
//            jContentPane.add(getTelHomeLabel(), null);
//            jContentPane.add(getRenrakuKekkaLabel(), null);
//            jContentPane.add(getRenrakuNaiyoLabel(), null);
//            jContentPane.add(getJyoukyouLabel(), null);
//            // ラジオボタン
//            jContentPane.add(getTelCompDayRadioButton(), null);
//            jContentPane.add(getTelCompNightRadioButton(), null);
//            jContentPane.add(getTelMobileRadioButton(), null);
//            jContentPane.add(getTelHomeRadioButton(), null);
//            jContentPane.add(getZeroHouRadioButton(), null);
//            jContentPane.add(getJyouHouRadioButton(), null);
//            jContentPane.add(getSyuuHouRadioButton(), null);
//            // コンボボックス
//            jContentPane.add(getContactResultCBox(), null);
//            // テキストフィールド
//            jContentPane.add(getContactSName());
//            jContentPane.add(getContactSPost());
//            jContentPane.add(getContactSCompany());
//            jContentPane.add(getContactMName());
//            jContentPane.add(getContactMPost());
//            jContentPane.add(getContactMCompany());
//            // テキストエリア
//            jContentPane.add(getTextAreaContent(), null);
//            // ボタン
//            jContentPane.add(getCloseBtn(), null);
//            jContentPane.add(getCallBtn(), null);
//            jContentPane.add(getDiscnctBtn(), null);
//            jContentPane.add(getEntryBtn(), null);
//
//        }
      // IV-V1-2-1 削除終了

      // IV-V1-2-1 変更行
      // return jContentPane;
      return null;
    }

    /**
     * <p>[概 要] 連絡先ラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 連絡先ラベル
     */
    private BaseLabel getRenrakuSakiLabel() {
      // IV-V1-2-1 削除開始
//        if (renrakuSakiLabel == null) {
//            renrakuSakiLabel = new BaseLabel();
//            renrakuSakiLabel.setBounds(12, 12, 80, 25);
//            renrakuSakiLabel.setText("連絡先：");
//        }
      // IV-V1-2-1 削除終了

      // IV-V1-2-1 変更行
      // return renrakuSakiLabel;
      return null;
    }

    /**
     * <p>[概 要] 連絡元ラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 連絡元ラベル
     */
    private BaseLabel getRenrakuMotoLabel() {
      // IV-V1-2-1 削除開始
//        if (renrakuMotoLabel == null) {
//            renrakuMotoLabel = new BaseLabel();
//            renrakuMotoLabel.setBounds(12, 136, 79, 25);
//            renrakuMotoLabel.setText("連絡元：");
//        }
      // IV-V1-2-1 削除終了

      // IV-V1-2-1 変更行
      // return renrakuMotoLabel;
      return null;
    }

    /**
     * <p>[概 要] 連絡結果ラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 連絡結果ラベル
     */
    private BaseLabel getRenrakuKekkaLabel() {
      // IV-V1-2-1 削除開始
//        if (renrakuKekkaLabel == null) {
//            renrakuKekkaLabel = new BaseLabel();
//            renrakuKekkaLabel.setBounds(50, 415, 100, 25);
//            renrakuKekkaLabel.setText("連絡結果     :");
//        }
      // IV-V1-2-1 削除終了

      // IV-V1-2-1 変更行
      // return renrakuKekkaLabel;
      return null;
    }

    /**
     * <p>[概 要] 連絡内容ラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 連絡内容ラベル
     */
    private BaseLabel getRenrakuNaiyoLabel() {
      // IV-V1-2-1 削除開始
//        if (renrakuNaiyoLabel == null) {
//            renrakuNaiyoLabel = new BaseLabel();
//            renrakuNaiyoLabel.setBounds(50, 446, 100, 25);
//            renrakuNaiyoLabel.setText("連絡内容     :");
//        }
      // IV-V1-2-1 削除終了

      // IV-V1-2-1 変更行
      // return renrakuNaiyoLabel;
      return null;
    }

    /**
     * <p>[概 要] 電話番号（会社昼間）ラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 電話番号（会社昼間）ラベル
     */
    private BaseLabel getTelCompDayLabel() {
      // IV-V1-2-1 削除開始
//        if (telCompDayLabel == null) {
//            telCompDayLabel = new BaseLabel();
//            telCompDayLabel.setBounds(220, 260, 200, 25);
//            telCompDayLabel.setText("");
//        }
      // IV-V1-2-1 削除終了

      // IV-V1-2-1 変更行
      // return telCompDayLabel;
      return null;
    }

    /**
     * <p>[概 要] 電話番号（会社夜間）ラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 電話番号（会社夜間）ラベル
     */
    private BaseLabel getTelCompNightLabel() {
      // IV-V1-2-1 削除開始
//        if (telCompNightLabel == null) {
//            telCompNightLabel = new BaseLabel();
//            telCompNightLabel.setBounds(220, 291, 200, 25);
//            telCompNightLabel.setText("");
//        }
      // IV-V1-2-1 削除終了
    	
      // IV-V1-2-1 変更行
      // return telCompNightLabel;
      return null;
    }

    /**
     * <p>[概 要] 電話番号（携帯）ラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 携帯電話番号ラベル
     */
    private BaseLabel getTelMobileLabel() {
      // IV-V1-2-1 削除開始
//        if (telMobileLabel == null) {
//            telMobileLabel = new BaseLabel();
//            telMobileLabel.setBounds(220, 322, 200, 25);
//            telMobileLabel.setText("");
//        }
      // IV-V1-2-1 削除終了

      // IV-V1-2-1 変更行
      // return telMobileLabel;
      return null;
    }

    /**
     * <p>[概 要] 電話番号（自宅）ラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 自宅電話番号ラベル
     */
    private BaseLabel getTelHomeLabel() {
      // IV-V1-2-1 削除開始
//        if (telHomeLabel == null) {
//            telHomeLabel = new BaseLabel();
//            telHomeLabel.setText("");
//            telHomeLabel.setBounds(220, 353, 200, 25);
//        }
      // IV-V1-2-1 削除終了

      // IV-V1-2-1 変更行
      // return telHomeLabel;
      return null;
    }

    /**
     * <p>[概 要] 状況表示ラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 状況表示ラベル
     */
    private BaseLabel getJyoukyouLabel() {
      // IV-V1-2-1 削除開始
//        if (jyoukyouLabel == null) {
//            jyoukyouLabel = new BaseLabel();
//            jyoukyouLabel.setBounds(12, 532, 400, 25);
//            jyoukyouLabel.setText("");
//        }
      // IV-V1-2-1 削除終了

      // IV-V1-2-1 変更行
      // return jyoukyouLabel;
      return null;
    }

    /**
     * <p>[概 要] 電話番号（会社昼間）ラジオボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 電話番号（会社昼間）ラジオボタン
     */
    private BaseRadioButton getTelCompDayRadioButton() {
      // IV-V1-2-1 削除開始
//        if (telCompDayRadioButton == null) {
//            telCompDayRadioButton = new BaseRadioButton();
//            telCompDayRadioButton.setText("電話番号（会社昼間）        :");
//            telCompDayRadioButton.setBounds(12, 260, 200, 25);
//            // デフォルトの設定をします。
//            telCompDayRadioButton.setSelected(true);
//            groupNumber.add(telCompDayRadioButton);
//        }
      // IV-V1-2-1 削除終了

      // IV-V1-2-1 変更行
      // return telCompDayRadioButton;
      return null;
    }

    /**
     * <p>[概 要] 電話番号（会社夜間）ラジオボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 電話番号（会社夜間）ラジオボタン
     */
    private BaseRadioButton getTelCompNightRadioButton() {
      // IV-V1-2-1 削除開始
//        if (telCompNightRadioButton == null) {
//            telCompNightRadioButton = new BaseRadioButton();
//            telCompNightRadioButton.setText("電話番号（会社夜間）        :");
//            telCompNightRadioButton.setBounds(12, 291, 200, 25);
//            groupNumber.add(telCompNightRadioButton);
//        }
      // IV-V1-2-1 削除終了

      // IV-V1-2-1 変更行
      // return telCompNightRadioButton;
      return null;
    }

    /**
     * <p>[概 要] 電話番号（携帯）ラジオボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 電話番号（携帯）ラジオボタン
     */
    private BaseRadioButton getTelMobileRadioButton() {
      // IV-V1-2-1 削除開始
//        if (telMobileRadioButton == null) {
//            telMobileRadioButton = new BaseRadioButton();
//            telMobileRadioButton.setText("電話番号（携帯）            :");
//            telMobileRadioButton.setBounds(12, 322, 200, 25);
//            groupNumber.add(telMobileRadioButton);
//        }
      // IV-V1-2-1 削除終了

      // IV-V1-2-1 変更行
      // return telMobileRadioButton;
      return null;
    }

    /**
     * <p>[概 要] 電話番号（自宅）ラジオボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 電話番号（自宅）ラジオボタン
     */
    private BaseRadioButton getTelHomeRadioButton() {
      // IV-V1-2-1 削除開始
//        if (telHomeRadioButton == null) {
//            telHomeRadioButton = new BaseRadioButton();
//            telHomeRadioButton.setText("電話番号（自宅）            :");
//            telHomeRadioButton.setBounds(12, 353, 200, 25);
//            groupNumber.add(telHomeRadioButton);
//        }
      // IV-V1-2-1 削除終了

      // IV-V1-2-1 変更行
      // return telHomeRadioButton;
      return null;
    }

    /**
     * <p>[概 要] 0報連絡ラジオボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 0報連絡ラジオボタン
     */
    private BaseRadioButton getZeroHouRadioButton() {
      // IV-V1-2-1 削除開始
//        if (zeroHouRadioButton == null) {
//            zeroHouRadioButton = new BaseRadioButton();
//            zeroHouRadioButton.setText("0報連絡");
//            zeroHouRadioButton.setBounds(50, 384, 100, 25);
//            // デフォルトの設定をします。
//            zeroHouRadioButton.setSelected(true);
//            groupKind.add(zeroHouRadioButton);
//        }
      // IV-V1-2-1 削除終了

      // IV-V1-2-1 変更行
      // return zeroHouRadioButton;
      return null;
    }

    /**
     * <p>[概 要] 情報連絡ラジオボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 情報連絡ラジオボタン
     */
    private BaseRadioButton getJyouHouRadioButton() {
      // IV-V1-2-1 削除開始
//        if (jyouHouRadioButton == null) {
//            jyouHouRadioButton = new BaseRadioButton();
//            jyouHouRadioButton.setText("情報連絡");
//            jyouHouRadioButton.setBounds(150, 384, 100, 25);
//            groupKind.add(jyouHouRadioButton);
//        }
      // IV-V1-2-1 削除終了

      // IV-V1-2-1 変更行
      // return jyouHouRadioButton;
      return null;
    }

    /**
     * <p>[概 要] 終報連絡ラジオボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 終報連絡ラジオボタン
     */
    private BaseRadioButton getSyuuHouRadioButton() {
      // IV-V1-2-1 削除開始
//        if (syuuHouRadioButton == null) {
//            syuuHouRadioButton = new BaseRadioButton();
//            syuuHouRadioButton.setText("終報連絡");
//            syuuHouRadioButton.setBounds(250, 384, 100, 25);
//            groupKind.add(syuuHouRadioButton);
//        }
      // IV-V1-2-1 削除終了

      // IV-V1-2-1 変更行
      // return syuuHouRadioButton;
      return null;
      
    }

    /**
     * <p>[概 要] 連絡結果コンボボックスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 連絡結果コンボボックス
     */
    protected BaseComboBox getContactResultCBox() {
      // IV-V1-2-1 削除開始
//        if (contactResultCBox == null) {
//            contactResultCBox = new BaseComboBox();
//            contactResultCBox.setBounds(170, 415, 60, 25);
//            contactResultCBox.addItemListener(new ItemListener() {
//                public void itemStateChanged(ItemEvent e) {
//                    if (e.getStateChange() == ItemEvent.SELECTED) {
//                        contactResultCBoxChangeActionPerformed();
//                    }
//                }
//            });
//        }
      // IV-V1-2-1 削除終了

      // IV-V1-2-1 変更行
      // return contactResultCBox;
      return null;
    }

    /**
     * <p>[概 要] コンボボックス選択値が変更された場合、呼ばれます。</p>
     * <p>[詳 細] 発信処理後に連絡結果を変更した場合は、正常(空)を設定します。</p>
     * <p>[備 考] 特にありません。</p>
     * CWK2-0066 MAにより追加
     */
    protected void contactResultCBoxChangeActionPerformed() {
      // IV-V1-2-1 削除行
//        ngYouinCd = String.valueOf(RenrakuKekaConstants.SUCCESS);
    }

    /**
     * <p>[概 要] テキストフィールドを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 連絡元会社名称テキストフィールド
     */
    private BaseTextField getContactMCompany() {
      // IV-V1-2-1 削除開始
//        if (contactMCompany == null) {
//
//            contactMCompany = new BaseTextField();
//            // 文字数制限を設定します。
//            contactMCompany.setBounds(12, 167, 250, 25);
//            contactMCompany.setLimitLen(40, false);
//        }
      // IV-V1-2-1 削除終了

      // IV-V1-2-1 変更行
      // return contactMCompany;
      return null;
    }

    /**
     * <p>[概 要] テキストフィールドを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 連絡元部署名称テキストフィールド
     */
    private BaseTextField getContactMPost() {
      // IV-V1-2-1 削除開始
//        if (contactMPost == null) {
//
//            contactMPost = new BaseTextField();
//            // 文字数制限を設定します。
//            contactMPost.setBounds(12, 198, 370, 25);
//            contactMPost.setLimitLen(60, false);
//        }
      // IV-V1-2-1 削除終了

      // IV-V1-2-1 変更行
      // return contactMPost;
      return null;
    }

    /**
     * <p>[概 要] テキストフィールドを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 連絡者名称テキストフィールド
     */
    private BaseTextField getContactMName() {
      // IV-V1-2-1 削除開始
//        if (contactMName == null) {
//
//            contactMName = new BaseTextField();
//            // 文字数制限を設定します。
//            contactMName.setBounds(12, 229, 190, 25);
//            contactMName.setLimitLen(30, false);
//        }
      // IV-V1-2-1 削除終了

      // IV-V1-2-1 変更行
      // return contactMName;
      return null;
    }

    /**
     * <p>[概 要] テキストフィールドを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 連絡先会社名称テキストフィールド
     */
    private BaseTextField getContactSCompany() {
      // IV-V1-2-1 削除開始
//        if (contactSCompany == null) {
//
//            contactSCompany = new BaseTextField();
//            // 文字数制限を設定します。
//            contactSCompany.setBounds(12, 43, 250, 25);
//            contactSCompany.setLimitLen(40, false);
//        }
      // IV-V1-2-1 削除終了

      // IV-V1-2-1 変更行
      // return contactSCompany;
      return null;
    }

    /**
     * <p>[概 要] テキストフィールドを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 連絡先部署名称テキストフィールド
     */
    private BaseTextField getContactSPost() {
      // IV-V1-2-1 削除開始
//        if (contactSPost == null) {
//
//            contactSPost = new BaseTextField();
//            // 文字数制限を設定します。
//            contactSPost.setBounds(12, 74, 370, 25);
//            contactSPost.setLimitLen(60, false);
//        }
      // IV-V1-2-1 削除終了

      // IV-V1-2-1 変更行
      // return contactSPost;
      return null;
    }

    /**
     * <p>[概 要] テキストフィールドを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 連絡先担当者名称テキストフィールド
     */
    private BaseTextField getContactSName() {
      // IV-V1-2-1 削除開始
//        if (contactSName == null) {
//
//            contactSName = new BaseTextField();
//            // 文字数制限を設定します。
//            contactSName.setBounds(12, 105, 190, 25);
//            contactSName.setLimitLen(30, false);
//        }
      // IV-V1-2-1 削除終了

      // IV-V1-2-1 変更行
      // return contactSName;
      return null;
    }

    /**
     * <p>[概 要] 連絡内容テキストエリアを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 連絡内容テキストエリア
     */
    private BaseTextArea getTextAreaContent() {
      // IV-V1-2-1 削除開始
//        if (textAreaContent == null) {
//            textAreaContent = new BaseTextArea();
//            textAreaContent.setLimitLen(200);
//            textAreaContent.setBounds(170, 446, 285, 80);
//        }
      // IV-V1-2-1 削除終了

      // IV-V1-2-1 変更行
      // return textAreaContent;
      return null;
    }

    /**
     * <p>[概 要] 閉じるボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return BaseButton 閉じるボタン
     */
    private BaseButton getCloseBtn() {
      // IV-V1-2-1 削除開始
//        if (closeBtn == null) {
//            closeBtn = new BaseButton("閉じる");
//            closeBtn.setLocation(365, 563);
//            // アクションリスナーに規定アダプターを追加します。
//            closeBtn.addActionListener(new CloseButtonActionAdapter(this));
//        }
      // IV-V1-2-1 削除終了

      // IV-V1-2-1 変更行
      //return closeBtn;
      return null;
    }

    /**
     * <p>[概 要] 発信ボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return BaseButton 発信ボタン
     */
    private BaseButton getCallBtn() {
      // IV-V1-2-1 削除開始
//        if (callBtn == null) {
//            callBtn = new BaseButton("発 信");
//            callBtn.setEnabled(true);
//            callBtn.setLocation(10, 563);
//            callBtn.addActionListener(new ActionListener() {
//                public void actionPerformed(ActionEvent e) {
//                    callBtnActionPerformed(e);
//                }
//            });
//        }
      // IV-V1-2-1 削除終了

      // IV-V1-2-1 変更行
      // return callBtn;
      return null;
    }

    /**
     * <p>[概 要] 発信ボタン押下時の処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param e アクションイベント
     */
    protected void callBtnActionPerformed(ActionEvent e) {
      // IV-V1-2-1 削除開始
//        // 状況表示をクリアします。
//        jyoukyouLabel.setText("");
//
//        // リクエストBOを取得します。
//        TelCallReqBO req = new TelCallReqBO();
//
//        // 共通部分を設定します。
//        // 東西ＯＰＣ区分を設定します。
//        req.setOpcSbtCd(opcSbtCd);
//        // 送信元機能名をセットします。
//        req.setSenderFunctionName(FUNCTION_NAME);
//        // メッセージIDを設定します。
//        req.setMessageId(MESSAGE_ID);
//        // デシジョンポイントを設定します。
//        req.setDesisionType(AbstractSupportRequestMsgBO.DESISION_TYPE_P_1);
//
//        // 連絡先電話番号を設定します。
//        ArrayList tel = new ArrayList();
//        // 発信電話番号を設定します。
//        String telNumber = getCallTelNumber();
//        tel.add(telNumber);
//        req.setRenrakuTel(tel);
//        // 登録用電話番号を設定します。
//        callTelNumber = telNumber;
//
//        // 連絡元電話番号(内線番号)を設定します。
//        // 内線番号を取得します。
//        String extensionNum = getExtensionNum();
//        if (extensionNum == null || extensionNum.equals("")) {
//            // 電話発信処理を行いません。
//            return;
//        } else {
//            req.setJikkouTel(extensionNum);
//        }
//
//        // サーバ処理実行します。
//        // 電話用のイベントスレッドを起動します。
//        TelCallEventThread thrd = new TelCallEventThread(this, req);
//        thrd.start();
//
//        // キャンセルダイアログを表示します。
//        cancelFrame = new TelCancelCL();
//        cancelFrame.receiveParameter(this, req);
//        cancelFrame.setVisible(true);
//
//        // キャンセルフラグをfalseにします。
//        cancelFlg = false;
      // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] 内線番号を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 内線番号
     */
    private String getExtensionNum() {
      // IV-V1-2-1 削除開始
//        // 返却値格納用です。
//        String extensionNum = null;
//        // XMLファイルを管理するクラスからの戻り値です。
//        String[][] strs = null;
//
//        try {
//            strs = ReadComboValueManager.getComboValues(this, XMLNAME, "内線番号");
//        } catch (ComwareConfigAccessException e) {
//            // CWK2-0006 FC2 修正開始
////            writeErrorLog(e, EXTENSION_EXCEPTION_MESSAGE);
//            errorDialog(EXTENSION_NUM_MESSAGE);
//            // CWK2-0006 FC2 修正終了
//            return null;
//        }
//
//        if (strs != null && strs[0][1] != null && !strs[0][1].equals("")) {
//            // 内線番号は現状1件しか返しません。
//            extensionNum = strs[0][1];
//            if (MHH.isDebug()) {
//                MHH.debug("内線番号：" + extensionNum);
//            }
//        } else {
//            // 内線番号が取得できない場合、エラーメッセージを表示します。
//            errorDialog(EXTENSION_NUM_MESSAGE);
//        }
      // IV-V1-2-1 削除終了

      // IV-V1-2-1 変更行
      // return extensionNum;
      return null;
    }

    /**
     * <p>[概 要] 発信電話番号を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 発信電話番号
     */
    public String getCallTelNumber() {
      // IV-V1-2-1 削除開始
//        String result = "";
//        if (telCompDayRadioButton.isSelected()) {
//            result = telCompDayLabel.getText();
//        } else if (telCompNightRadioButton.isSelected()) {
//            result = telCompNightLabel.getText();
//        } else if (telMobileRadioButton.isSelected()) {
//            result = telMobileLabel.getText();
//        } else if (telHomeRadioButton.isSelected()) {
//            result = telHomeLabel.getText();
//        }
      // IV-V1-2-1 削除終了

      // IV-V1-2-1 変更行
      // return result;
      return null;
    }

    /**
     * <p>[概 要] 切断ボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return BaseButton 切断ボタン
     */
    private BaseButton getDiscnctBtn() {
      // IV-V1-2-1 削除開始
//        if (discnctBtn == null) {
//            discnctBtn = new BaseButton("切 断");
//            discnctBtn.setEnabled(true);
//            discnctBtn.setLocation(124, 563);
//            discnctBtn.addActionListener(new ActionListener() {
//                public void actionPerformed(ActionEvent e) {
//                    discnctBtnActionPerformed(e);
//                }
//            });
//        }
      // IV-V1-2-1 削除終了

      // IV-V1-2-1 変更行
      // return discnctBtn;
      return null;
    }

    /**
     * <p>[概 要] 切断ボタン押下時の処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param e アクションイベント
     */
    protected void discnctBtnActionPerformed(ActionEvent e) {
      // IV-V1-2-1 削除開始
//        // 発信されてない場合は処理を行いません。
//        if (ngYouinCd == null) {
//            return;
//        }
//
//        // 状況表示をクリアします。
//        jyoukyouLabel.setText("");
//
//        // リクエストBOを取得します。
//        TelDiscnctReqBO req = new TelDiscnctReqBO();
//        // 東西ＯＰＣ区分を設定します。
//        req.setOpcSbtCd(opcSbtCd);
//        // 送信元機能名をセットします。
//        req.setSenderFunctionName(FUNCTION_NAME);
//        // メッセージIDを設定します。
//        req.setMessageId(MESSAGE_ID);
//        // デシジョンポイントを設定します。
//        req.setDesisionType(AbstractSupportRequestMsgBO.DESISION_TYPE_P_2);
//
//        // 内線番号を設定します。
//        // 内線番号を取得します。
//        String extensionNum = getExtensionNum();
//        if (extensionNum == null || extensionNum.equals("")) {
//            // 電話切断処理を行いません。
//            return;
//        } else {
//            req.setExtensionNum(extensionNum);
//        }
//
//        // サーバ処理実行します。
//        SComEventThread thrd = new SComEventThread(this, req);
//        thrd.start();
      // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] 登録ボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return BaseButton 登録ボタン
     */
    private BaseButton getEntryBtn() {
      // IV-V1-2-1 削除開始
//        if (entryBtn == null) {
//            entryBtn = new BaseButton("登 録");
//            entryBtn.setEnabled(true);
//            entryBtn.setLocation(240, 563);
//            entryBtn.addActionListener(new ActionListener() {
//                public void actionPerformed(ActionEvent e) {
//                    // 激甚フラグチェック
//                    if (isGekijin(opcSbtCd)) {
//                        return;
//                    }
//                    entryBtnActionPerformed(e);
//                }
//            });
//        }
      // IV-V1-2-1 削除終了

      // IV-V1-2-1 変更行
      // return entryBtn;
      return null;
    }

    /**
     * <p>[概 要] 登録ボタン押下時の処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param e アクションイベント
     */
    protected void entryBtnActionPerformed(ActionEvent e) {
      // IV-V1-2-1 削除開始
//        // 状況表示をクリアします。
//        jyoukyouLabel.setText("");
//
//        // 入力値チェックが問題ない場合は処理を行います。
//        if (inputCheck()) {
//            // 接続先電話番号を取得します。
//            callTelNumber = getCallTelNumber();
//            // リクエストBOを取得します。
//            TelContactEntryReqBO req = getRequest();
//            // 送信元機能名をセットします。
//            req.setSenderFunctionName(FUNCTION_NAME);
//            // メッセージIDを設定します。
//            req.setMessageId(MESSAGE_ID);
//            // デシジョンポイントを設定します。
//            req.setDesisionType(AbstractSupportRequestMsgBO.DESISION_TYPE_P_3);
//
//            // サーバ処理実行します。
//            SComEventThread thrd = new SComEventThread(this, req);
//            thrd.start();
//        }
      // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] 必須入力値のチェックをします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return true/false
     */
    private boolean inputCheck() {
      // IV-V1-2-1 削除開始
//        // 返却値格納用です。
//        boolean result = true;
//        // エラーメッセージ格納用です。
//        String entryErrMsg = "";
//
//        // 入力チェックをします。
//        if ("".equals(StringUtil.rtrim(contactMName.getText()))) {
//            entryErrMsg = entryErrMsg + MessageHandlerUtil.getMessage(
//                    INDISP_WARNING_DIALOG, new String[]{"連絡者名"}) + ClientUtil.LINE_SEPARATOR;
//        }
//        if ("".equals(StringUtil.rtrim(textAreaContent.getText()))) {
//            entryErrMsg = entryErrMsg + MessageHandlerUtil.getMessage(
//                    INDISP_WARNING_DIALOG, new String[]{"連絡内容"}) + ClientUtil.LINE_SEPARATOR;
//        }
//
//        // エラーがあった場合、エラーダイアログを出力します。
//        if (entryErrMsg != null && !"".equals(StringUtil.rtrim(entryErrMsg))) {
//            // エラーダイアログを表示します。
//            errorDialog(INDISP_WARNING_DIALOG, entryErrMsg);
//            result = false;
//        }
//
//        // チェック結果を返します。
      // IV-V1-2-1 削除終了

      // IV-V1-2-1 変更行
      // return result;
      return true;
    }

    /**
     * <p>[概 要] リクエストBOに値を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return リクエストメッセージ
     */
    private TelContactEntryReqBO getRequest() {
      // IV-V1-2-1 削除開始
//        // リクエストＢＯを作成します。
//        TelContactEntryReqBO req = new TelContactEntryReqBO();
//
//        // 共通部分を設定します。
//        // 東西ＯＰＣ区分を設定します。
//        req.setOpcSbtCd(opcSbtCd);
//        // 送信元機能名をセットします。
//
//        // 画面間パラメータより取得します。
//        // 画面IDを設定します。
//        req.setGamenId(cp.getGamenId());
//        // 警報IDを設定します。
//        req.setKeihoId(cp.getKeihoId());
//        // ビルIDを設定します。
//        req.setBillId(cp.getBillId());
//        // 監視装置IDを設定します。
//        req.setSotiId(cp.getSotiId());
//        // 対応基本IDを設定します。
//        req.setTaiouId(cp.getTaiouId());
//        // 連絡先IDを設定します。
//        req.setRenrakuId(cp.getRenrakuId());
//        // 連絡先区分を設定します。
//        req.setRenrakuKbn(cp.getRenrakuKbn());
//        // 0報連絡優先順位を設定します。
//        req.setYusenJun(cp.getYusenJun());
//
//        // 画面内の情報を格納します。
//        // 連絡先会社名称を設定します。
//        req.setRenrakuCompNm(contactSCompany.getText());
//        // 連絡先部署名称を設定します。
//        req.setRenrakuBumnNm(contactSPost.getText());
//        // 連絡先担当者名称を設定します。
//        req.setRenrakuAiteNm(contactSName.getText());
//
//        // 対応元会社名称を設定します。
//        req.setTaiouCompNm(clientInfo.getCompanyNm());
//        // 対応元部署名称を設定します。
//        req.setTaiouBumnNm(clientInfo.getBusyoNm());
//        // 対応元担当者名称を設定します。
//        if (clientInfo.getPersonalUserName() != null) {
//            req.setTaioumotoNm(clientInfo.getPersonalUserName());
//        } else {
//            req.setTaioumotoNm(clientInfo.getUserName());
//        }
//
//        // 実行者会社名称を設定します。
//        req.setJikkouCompNm(contactMCompany.getText());
//        // 実行者部署名称を設定します。
//        req.setJikkouBumnNm(contactMPost.getText());
//        // 実行者名称を設定します。
//        if (contactMName.getText() != null && !contactMName.getText().equals("")) {
//            req.setJikkouNm(contactMName.getText());
//        } else {
//            if (clientInfo.getPersonalUserName() != null) {
//                req.setJikkouNm(clientInfo.getPersonalUserName());
//            } else {
//                req.setJikkouNm(clientInfo.getUserName());
//            }
//        }
//        // 連絡結果を設定します。
//        req.setRenrakuKekka(contactResultCBox.getSelectedIndex());
//        // 連絡内容を設定します。
//        req.setRenrakuText(textAreaContent.getText());
//
//        // 連絡・情報配信識別CDを設定します。
//        int renHaisnSbt = RenHaisnSbtConstants.ZEROHOU_CONTACT;
//        if (zeroHouRadioButton.isSelected()) {
//            // ０報連絡
//            renHaisnSbt = RenHaisnSbtConstants.ZEROHOU_CONTACT;
//        } else if (jyouHouRadioButton.isSelected()) {
//            // 情報連絡
//            renHaisnSbt = RenHaisnSbtConstants.INFO_CONTACT;
//        } else if (syuuHouRadioButton.isSelected()) {
//            // 終報連絡
//            renHaisnSbt = RenHaisnSbtConstants.REN_END_CONTACT;
//        }
//        req.setRenHaisnSbt(renHaisnSbt);
//
//        // 電話番号を設定します。
//        req.setTelNumber(callTelNumber);
//
//        // NG要因を設定します。
//        req.setNgYouinCd(ngYouinCd);
//
//        // ０報・終報連絡必要数を設定します。
//        req.setZerohouSu(cp.getZerohouSu());
//
//        // 端末情報からセット
//        // 端末種別名称を設定します。
//        req.setTermKindName(clientInfo.getTermKindName());
//        // 発行支店コード
//        int[] sitenhCd = clientInfo.getSitenCd();
//        if (sitenhCd != null) {
//            req.setHaSitenCd(sitenhCd[0]);
//        } else {
//            req.setHaSitenCd(NullValueConstants.INT_NULL);
//        }
//        // 発行者ユーザ区分
//        req.setHaUserKbnCd(clientInfo.getUserKbnCd());
//        // エリア
//        if (cp.getSitenCd() != NullValueConstants.INT_NULL) {
//            req.setSitenCd(cp.getSitenCd());
//        }
//        // 県域
//        if (cp.getEigyoCd() != NullValueConstants.INT_NULL) {
//            req.setEigyoCd(cp.getEigyoCd());
//        }
//        // サービスセンタ
//        if (cp.getScCd() != NullValueConstants.INT_NULL) {
//            req.setScCd(cp.getScCd());
//        }
//        // ビル名称
//        if (cp.getBillTaNm() != null) {
//            req.setBillTaNm(cp.getBillTaNm());
//        }
//        // 設置フロアＣＤ
//        if (cp.getFloorCd() != NullValueConstants.INT_NULL) {
//            req.setFloorCd(cp.getFloorCd());
//        }
//        // 設置フロア名称
//        if (cp.getFloorTaNm() != null) {
//            req.setFloorTaNm(cp.getFloorTaNm());
//        }
//        // 警報内容
//        if (cp.getKeihouNm() != null) {
//            req.setKeihouNm(cp.getKeihouNm());
//        }
//        // 警報種別
//        if (cp.getKeihousbtNm() != null) {
//            req.setKeihousbtNm(cp.getKeihousbtNm());
//        }
//        // 資産管理事業所ＣＤ
//        if (cp.getSisnjgshCd() != NullValueConstants.INT_NULL) {
//            req.setSisnjgshCd(cp.getSisnjgshCd());
//        }
//        // 資産管理会社ＣＤ（ビル）
//        if (cp.getSisnkaiCd() != NullValueConstants.INT_NULL) {
//            req.setSisnkaiCd(cp.getSisnkaiCd());
//        }
//        // 資産管理会社ＣＤ（混在）
//        if (cp.getSisnkaiSotaCd() != NullValueConstants.INT_NULL) {
//            req.setSisnkaiSotaCd(cp.getSisnkaiSotaCd());
//        }
//        // 資産管理会社名称（混在）
//        if (cp.getSisnkaiTaNm() != null) {
//            req.setSisnkaiTaNm(cp.getSisnkaiTaNm());
//        }
//        // 対応分類名称
//        if (cp.getTaioubunruiNm() != null) {
//            req.setTaioubunruiNm(cp.getTaioubunruiNm());
//        }
//        // 対応装置名称
//        if (cp.getTaiouSotNm() != null) {
//            req.setTaiouSotNm(cp.getTaiouSotNm());
//        }
      // IV-V1-2-1 削除終了

      // IV-V1-2-1 変更行
      // return req;
      return null;
    }

    /**
     * <p>[概 要] 激甚フラグチェックを行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param opcSbtKbn 東西OPC識別コード
     * @return チェック結果
     */
    private boolean isGekijin(int opcSbtKbn) {
      // IV-V1-2-1 削除開始
//        if ((opcSbtKbn == OpsSbtCdConstants.EAST
//            && ClientCommonInfo.getInstance().getEastOpcSvreFlag() == GekijinFlgConstants.CHANGE_DELIVERY)
//            || (opcSbtKbn == OpsSbtCdConstants.WEST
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
//            return true;
//        }
      // IV-V1-2-1 削除終了
      return false;
    }

    /**
     * <p>[概 要] Errorダイアログを表示します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param messageId メッセージID
     */
    public void errorDialog(String messageId) {
      // IV-V1-2-1 削除開始
//        if (!this.isVisible()) {
//            this.setVisible(true);
//        }
//        // ダイアログを生成します。
//        SimpleDateFormat sdf = new SimpleDateFormat("MM'/'dd' 'HH':'mm");
//        dialog = BaseDialog.createDialog(this, this.getTitle(),
//                sdf.format(new Date()), DialogConstants.BUTTON_KIND_OK,
//                DialogConstants.MESSAGE_KIND_WARNING, messageId);
//        // ダイアログを表示します。
//        dialog.showDialog();
      // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] Errorダイアログを表示します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param messageId メッセージID
     * @param massage メッセージに埋め込む文字列
     */
    public void errorDialog(String messageId, String massage) {
      // IV-V1-2-1 削除開始
//        if (!this.isVisible()) {
//            this.setVisible(true);
//        }
//        // ダイアログを生成します。
//        SimpleDateFormat sdf = new SimpleDateFormat("MM'/'dd' 'HH':'mm");
//        dialog = BaseDialog.createDialog(this, this.getTitle(),
//                sdf.format(new Date()), DialogConstants.BUTTON_KIND_OK,
//                DialogConstants.MESSAGE_KIND_WARNING, messageId, massage);
//        // ダイアログを表示します。
//        dialog.showDialog();
      // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] Errorダイアログを表示します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param messageId メッセージID
     * @param massage メッセージに埋め込む文字列(配列)
     */
    public void errorMultiMsgDialog(String messageId, String[] massage) {
      // IV-V1-2-1 削除開始
//        if (!this.isVisible()) {
//            this.setVisible(true);
//        }
//        // ダイアログを生成します。
//        dialog = BaseDialog.createDialog(this, this.getTitle(),
//                ClientUtil.SYSTEM_DATE_FORMAT.format(new Date()),
//                DialogConstants.BUTTON_KIND_OK,
//                DialogConstants.MESSAGE_KIND_WARNING, messageId, massage);
//
//        // ダイアログを表示します。
//        dialog.showDialog();
      // IV-V1-2-1 削除終了
    }
    /**
     * <p>[概 要] Errorログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param e エラーログの出力原因となった例外
     * @param messageId メッセージID
     */
    public void writeErrorLog(Exception e, String messageId) {
      // IV-V1-2-1 削除開始
//        ErrorLogHelper logHelper = new ErrorLogHelper();
//        logHelper.setExecutorName(this.getTitle());
//        logHelper.setMessageId(messageId);
//        logHelper.setException(e);
//        logHelper.writeLog();
      // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] Errorログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param e エラーログの出力原因となった例外
     * @param messageId メッセージID
     * @param massage メッセージに埋め込む文字列
     */
    public void writeErrorLog(Exception e, String messageId, String[] massage) {
      // IV-V1-2-1 削除開始
//        ErrorLogHelper logHelper = new ErrorLogHelper();
//        logHelper.setExecutorName(this.getTitle());
//        logHelper.setMessageId(messageId);
//        logHelper.setException(e);
//        logHelper.setMessageValues(massage);
//        logHelper.writeLog();
      // IV-V1-2-1 削除終了
    }
}


/*
 * $Log: TelContactCustCL.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */