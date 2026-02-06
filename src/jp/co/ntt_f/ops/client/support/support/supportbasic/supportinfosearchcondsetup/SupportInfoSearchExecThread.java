package jp.co.ntt_f.ops.client.support.support.supportbasic.supportinfosearchcondsetup;

// CWK2-0106SP 追加行
import java.lang.reflect.InvocationTargetException;
// CWK2-0106SP 削除行
//import java.text.SimpleDateFormat;
// CWK2-0106SP 削除行
//import java.util.ArrayList;
// CWK2-0106SP 削除行
//import java.util.Date;
// CWK2-0106SP 削除行
//import java.util.List;
import javax.swing.SwingUtilities;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;
import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
import jp.co.ntt_f.ops.base.util.log.FatalErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.LogUtil;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.client.base.control.AbstractEventThread;
import jp.co.ntt_f.ops.client.base.control.ClientCommonInfo;
import jp.co.ntt_f.ops.client.base.exception.ClientTimeoutException;
import jp.co.ntt_f.ops.client.base.exception.ConnectException;
import jp.co.ntt_f.ops.client.base.gui.AbstractFrame;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseDialog;
import jp.co.ntt_f.ops.client.base.net.CommunicationClient;
import jp.co.ntt_f.ops.client.common.constants.DialogConstants;
// CWK2-0106SP 追加行
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
// CWK2-0106SP 追加行
import jp.co.ntt_f.ops.common.constants.OpsSbtCdConstants;
import jp.co.ntt_f.ops.common.constants.ProcessResultConstants;
import jp.co.ntt_f.ops.message.cs.support.supportbasic.common.SupportInfoResBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] サーバからのデータ取得を非同期で行う為のスレッドです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>[履 歴] 2006/05/19 CWK2-0106SP 対応。
 *            2006/07/18 CWK2-0030PT3 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 平野 学
 * @author 2006/05/19 西村 正英 CWK2-0106SP 対応
 * @author 2006/07/18 西村 正英 CWK2-0030PT3 対応
 */
public class SupportInfoSearchExecThread extends AbstractEventThread {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SupportInfoSearchExecThread.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * 実行機能名称です。
     */
    private static final String FUNCTION_NAME = "データ取得処理実行非同期スレッド";

    /**
     * 接続の取得に失敗した場合に出力するダイアログのメッセージ ID です。
     */
    private static final String CONNECTION_ERROR_DIALOG = "CZ00103";

    /**
     * 接続時タイムアウトの場合に出力するダイアログのメッセージ ID です。
     */
    private static final String TIMEOUT_ERROR_DIALOG = "CZ00104";

    /**
     * 接続の取得に失敗した場合に出力する異常ログのメッセージ ID です。
     */
    private static final String CONNECTION_ERROR_LOG = "LZ00102";

    /**
     * 接続時タイムアウトの場合に出力する異常ログのメッセージ ID です。
     */
    private static final String TIMEOUT_ERROR_LOG = "LZ00103";

    /**
     * 呼び出し元画面です。
     */
    private AbstractFrame frame = null;

    /**
     * 要求電文です。
     */
    private AbstractCsMessage[] requestArray = null;

    /**
     * 結果電文です。
     */
    private ICsMessage[] csMessage = null;

    /**
     * 結果電文です。
     */
    private String[] dialogMessageId = null;

    /**
     * 結果電文です。
     */
    private String[] dialogMessage = null;

    // CWK2-0106SP 削除開始
//    /**
//     * 結果電文を元に画面表示を実行させるためのクラスです。
//     */
//    private ReflectFrame reflectFrame = null;
    // CWK2-0106SP 削除終了

    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
            .getMessageHandlingHelper(SupportInfoSearchExecThread.class);

    /**
     * メッセージ表示ダイアログです。
     */
    private BaseDialog dialog = null;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newFrame 呼び出し元フレーム
     * @param bo 要求電文
     */
    public SupportInfoSearchExecThread(AbstractFrame newFrame,
            AbstractCsMessage[] bo) {
        super(newFrame);
        this.frame = newFrame;
        this.requestArray = bo;
        this.csMessage = new ICsMessage[bo.length];
        this.dialogMessageId = new String[bo.length];
        this.dialogMessage = new String[bo.length];
    }

    /**
     * <p>[概 要] イベント処理を実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    protected void action() {
        // CWK2-0106SP 削除開始
//        if (MHH.isDebug()) {
//            MHH.debug("SupportInfoSearchExecThread#action is CALLED....");
//        }
        // CWK2-0106SP 削除終了
        try {

            // CWK2-0106SP 修正開始
//            // 東西両方で通信する可能性があるので新しい結果リストを生成する
//            List resultList = new ArrayList();
//            ICsMessage rslt = null;
//            int count = requestArray.length;
//            for (int i = 0; i < count; i++) {
//                List result = send(i);
//                if (result != null) {
//                    resultList.addAll(result);
//                }
//                if (csMessage[i] != null) {
//                    rslt = csMessage[i];
//                }
//            }
//
//            int btnKind = DialogConstants.BUTTON_KIND_OK;
//            int msgKind = DialogConstants.MESSAGE_KIND_ERROR;
//
//            String msgId = null;
//            String msg = null;
//
//            if (count == 1) {
//                if (dialogMessageId[0] != null) {
//                    msgId = dialogMessageId[0];
//                    msg = dialogMessage[0];
//                }
//            } else if (count == 2) {
//
//                if (dialogMessageId[0] != null && dialogMessageId[1] != null) {
//                    msgId = "CZ00125";
//                    if (requestArray[0].getOpcSbtCd() == 2) {
//                        msg = MessageHandlerUtil.getMessage(
//                            msgId,
//                            new String[]{dialogMessageId[1],
//                            dialogMessage[1],
//                            dialogMessageId[0],
//                            dialogMessage[0]});
//                    } else {
//                        msg = MessageHandlerUtil.getMessage(
//                            msgId,
//                            new String[]{dialogMessageId[0],
//                            dialogMessage[0],
//                            dialogMessageId[1],
//                            dialogMessage[1]});
//                    }
//
//                } else if (dialogMessageId[1] != null) {
//
//                    msgKind = DialogConstants.MESSAGE_KIND_WARNING;
//
//                    if (resultList.isEmpty()) {
//                        msgId = "CZ00125";
//                        if (requestArray[1].getOpcSbtCd() == 2) {
//                            msg = MessageHandlerUtil.getMessage(
//                                    msgId,
//                                    new String[]{"CZ00013",
//                                    MessageHandlerUtil.getMessage("CZ00013"),
//                                    dialogMessageId[1],
//                                    dialogMessage[1]});
//                        } else {
//                            msg = MessageHandlerUtil.getMessage(
//                                    msgId,
//                                    new String[]{dialogMessageId[1],
//                                    dialogMessage[1],
//                                    "CZ00013",
//                                    MessageHandlerUtil.getMessage("CZ00013")});
//                        }
//                    } else {
//                        btnKind = DialogConstants.BUTTON_KIND_YESNO;
//                        msgId = "CZ00124";
//                        if (requestArray[1].getOpcSbtCd() == 2) {
//                            msg = MessageHandlerUtil.getMessage(
//                                    "CF11001",
//                                    new String[]{Integer.toString(resultList.size())})
//                                    + "\n\n"
//                                    + MessageHandlerUtil.getMessage(
//                                    msgId,
//                                    new String[]{dialogMessageId[1],
//                                    dialogMessage[1]});
//                        } else {
//                            msg = MessageHandlerUtil.getMessage(
//                                    msgId,
//                                    new String[]{dialogMessageId[1],
//                                    dialogMessage[1]})
//                                    + "\n\n"
//                                    + MessageHandlerUtil.getMessage(
//                                    "CF11001",
//                                    new String[]{Integer.toString(resultList.size())});
//                        }
//                    }
//                } else if (dialogMessageId[0] != null) {
//
//                    msgKind = DialogConstants.MESSAGE_KIND_WARNING;
//
//                    if (resultList.isEmpty()) {
//                        msgId = "CZ00125";
//                        if (requestArray[0].getOpcSbtCd() == 1) {
//                            msg = MessageHandlerUtil.getMessage(
//                                    msgId,
//                                    new String[]{dialogMessageId[0],
//                                    dialogMessage[0],
//                                    "CZ00013",
//                                    MessageHandlerUtil.getMessage("CZ00013")});
//                        } else {
//                            msg = MessageHandlerUtil.getMessage(
//                                    msgId,
//                                    new String[]{"CZ00013",
//                                    MessageHandlerUtil.getMessage("CZ00013"),
//                                    dialogMessageId[0],
//                                    dialogMessage[0]});
//                        }
//                    } else {
//                        btnKind = DialogConstants.BUTTON_KIND_YESNO;
//                        msgId = "CZ00123";
//                        if (requestArray[0].getOpcSbtCd() == 1) {
//                            msg = MessageHandlerUtil.getMessage(
//                                    msgId,
//                                    new String[]{dialogMessageId[0],
//                                    dialogMessage[0]})
//                                    + "\n\n"
//                                    + MessageHandlerUtil.getMessage(
//                                    "CF11001",
//                                    new String[]{Integer.toString(resultList.size())});
//                        } else {
//                            msg = MessageHandlerUtil.getMessage(
//                                    "CF11001",
//                                    new String[]{Integer.toString(resultList.size())})
//                                    + "\n\n"
//                                    + MessageHandlerUtil.getMessage(
//                                    msgId,
//                                    new String[]{dialogMessageId[0],
//                                    dialogMessage[0]});
//                        }
//                    }
//                }
//            }
//
//            if (msgId != null) {
//                // ダイアログを生成します。
//                SimpleDateFormat sdf = new SimpleDateFormat("MM'/'dd' 'HH':'mm");
//
//                // メッセージを取得します。
//                dialog = BaseDialog.createDialog(
//                        frame,
//                        frame.getTitle(),
//                        sdf.format(new Date()),
//                        btnKind,
//                        msgKind,
//                        msgId,
//                        msg);
//
//                if (rslt != null) {
//                    ((AbstractCsMessage) rslt).setProcessResult(ProcessResultConstants.ERROR);
//                }
//            }
//
//            if (rslt != null) {
//                ((SupportInfoResBO) rslt).setBasicResultList(resultList);
//                reflectFrame = new ReflectFrame(frame, rslt);
//            }
            if (MHH.isDebug()) {
                MHH.debug("【 " + frame.getTitle() + " 】 表示件数取得処理を開始します。");
            }

            // 東西 OPC の一覧情報取得件数
            int eastAndWestMaxCount = 0;
            // 応答電文を取得
            SupportInfoResBO responseMessage = null;

            for (int i = 0; i < requestArray.length; i++) {

                // 要求電文を送信
                send(i);

                // 応答電文を取得
                responseMessage = (SupportInfoResBO) csMessage[i];

                // 処理結果が正常の場合
                if (csMessage[i] != null) {

                    // 片側(東 または 西) OPC の一覧情報取得件数が画面表示制限件数を超えた場合
                    if (responseMessage.getLimitCount() < responseMessage.getInfoListCount()) {

                        // エラーダイアログを生成
                        dialog = BaseDialog.createDialog(frame,
                                                         frame.getTitle(),
                                                         null,
                                                         DialogConstants.BUTTON_KIND_OK,
                                                         DialogConstants.MESSAGE_KIND_WARNING,
                                                         "CZ00127",
                                                         new String[]{String.valueOf(responseMessage.getInfoListCount())});

                        if (MHH.isDebug()) {
                            MHH.debug("【 " + frame.getTitle() + " 】 表示件数が制限件数を超えました。");
                        }
                        return;
                    }

                    // 東西 OPC の一覧情報取得件数に片側(東 または 西) OPC の一覧情報取得件数を加算
                    eastAndWestMaxCount += responseMessage.getInfoListCount();
                }
            }

            // ボタン種別の格納領域
            int buttonKind = NullValueConstants.INT_NULL;
            // メッセージ種別の格納領域
            int messageKind = NullValueConstants.INT_NULL;
            // メッセージ ID の格納領域
            String messageId = null;
            // メッセージの格納領域
            String message = null;

            // 片側(東 または 西) OPC 接続の場合
            if (csMessage.length == 1) {

                if (dialogMessageId[0] != null) {

                    buttonKind = DialogConstants.BUTTON_KIND_OK;
                    messageKind = DialogConstants.MESSAGE_KIND_ERROR;
                    messageId = dialogMessageId[0];
                    message = dialogMessage[0];
                }
            // 東西 OPC 接続の場合
            } else if (csMessage.length == 2) {

                if (dialogMessageId[0] != null && dialogMessageId[1] != null) {

                    buttonKind = DialogConstants.BUTTON_KIND_OK;
                    messageKind = DialogConstants.MESSAGE_KIND_ERROR;
                    messageId = "CZ00125";

                    // 東西 OPC 識別 CD が西 OPC「2」の場合
                    if (requestArray[0].getOpcSbtCd() == OpsSbtCdConstants.WEST) {

                        message = MessageHandlerUtil.getMessage(messageId,
                                                                new String[]{dialogMessageId[1],
                                                                dialogMessage[1],
                                                                dialogMessageId[0],
                                                                dialogMessage[0]});
                    // 東西 OPC 識別 CD が上記以外(東 OPC「1」)の場合
                    } else {

                        message = MessageHandlerUtil.getMessage(messageId,
                                                                new String[]{dialogMessageId[0],
                                                                dialogMessage[0],
                                                                dialogMessageId[1],
                                                                dialogMessage[1]});
                    }
                } else if (dialogMessageId[1] != null) {

                    messageKind = DialogConstants.MESSAGE_KIND_WARNING;

                    // 一覧情報が取得できなかった場合
                    if (eastAndWestMaxCount <= 0) {

                        buttonKind = DialogConstants.BUTTON_KIND_OK;
                        messageId = "CZ00125";

                        // 東西 OPC 識別 CD が西 OPC「2」の場合
                        if (requestArray[0].getOpcSbtCd() == OpsSbtCdConstants.WEST) {

                            message = MessageHandlerUtil.getMessage(messageId,
                                                                    new String[]{"CZ00013",
                                                                    MessageHandlerUtil.getMessage("CZ00013"),
                                                                    dialogMessageId[1],
                                                                    dialogMessage[1]});
                        // 東西 OPC 識別 CD が上記以外(東 OPC「1」)の場合
                        } else {

                            message = MessageHandlerUtil.getMessage(messageId,
                                                                    new String[]{dialogMessageId[1],
                                                                    dialogMessage[1],
                                                                    "CZ00013",
                                                                    MessageHandlerUtil.getMessage("CZ00013")});
                        }
                    } else {

                        buttonKind = DialogConstants.BUTTON_KIND_YESNO;
                        messageId = "CZ00124";

                        // 東西 OPC 識別 CD が西 OPC「2」の場合
                        if (requestArray[0].getOpcSbtCd() == OpsSbtCdConstants.WEST) {

                            message = MessageHandlerUtil.getMessage("CF11001",
                                                                    new String[]{Integer.toString(eastAndWestMaxCount)})
                                                                    + "\n\n"
                                                                    + MessageHandlerUtil.getMessage(messageId,
                                                                                                    new String[]{dialogMessageId[1],
                                                                                                    dialogMessage[1]});
                        // 東西 OPC 識別 CD が上記以外(東 OPC「1」)の場合
                        } else {
                            message = MessageHandlerUtil.getMessage(messageId,
                                                                    new String[]{dialogMessageId[1],
                                                                    dialogMessage[1]})
                                                                    + "\n\n"
                                                                    + MessageHandlerUtil.getMessage(
                                                                    "CF11001",
                                                                    new String[]{Integer.toString(eastAndWestMaxCount)});
                        }
                    }
                } else if (dialogMessageId[0] != null) {

                    messageKind = DialogConstants.MESSAGE_KIND_WARNING;

                    // 一覧情報が取得できなかった場合
                    if (eastAndWestMaxCount <= 0) {

                        buttonKind = DialogConstants.BUTTON_KIND_OK;
                        messageId = "CZ00125";

                        // 東西 OPC 識別 CD が東 OPC「1」の場合
                        if (requestArray[0].getOpcSbtCd() == OpsSbtCdConstants.EAST) {

                            message = MessageHandlerUtil.getMessage(messageId,
                                                                    new String[]{dialogMessageId[0],
                                                                    dialogMessage[0],
                                                                    "CZ00013",
                                                                    MessageHandlerUtil.getMessage("CZ00013")});
                        // 東西 OPC 識別 CD が上記以外(西 OPC「2」)の場合
                        } else {

                            message = MessageHandlerUtil.getMessage(messageId,
                                                                    new String[]{"CZ00013",
                                                                    MessageHandlerUtil.getMessage("CZ00013"),
                                                                    dialogMessageId[0],
                                                                    dialogMessage[0]});
                        }
                    } else {

                        buttonKind = DialogConstants.BUTTON_KIND_YESNO;
                        messageId = "CZ00123";

                        // 東西 OPC 識別 CD が東 OPC「1」の場合
                        if (requestArray[0].getOpcSbtCd() == OpsSbtCdConstants.EAST) {

                            message = MessageHandlerUtil.getMessage(messageId,
                                                                    new String[]{dialogMessageId[0],
                                                                    dialogMessage[0]})
                                                                    + "\n\n"
                                                                    + MessageHandlerUtil.getMessage("CF11001",
                                                                    new String[]{Integer.toString(eastAndWestMaxCount)});
                        // 東西 OPC 識別 CD が上記以外(西 OPC「2」)の場合
                        } else {

                            message = MessageHandlerUtil.getMessage("CF11001",
                                                                    new String[]{Integer.toString(eastAndWestMaxCount)})
                                                                    + "\n\n"
                                                                    + MessageHandlerUtil.getMessage(
                                                                    messageId,
                                                                    new String[]{dialogMessageId[0],
                                                                    dialogMessage[0]});
                        }
                    }
                }
            }

            // 処理結果が異常の場合
            if (messageId != null) {

                dialog = BaseDialog.createDialog(frame,
                                                 frame.getTitle(),
                                                 null,
                                                 buttonKind,
                                                 messageKind,
                                                 messageId,
                                                 message);
                // CWK2-0030PT3 追加開始
                // 応答電文を生成
                responseMessage = new SupportInfoResBO();
                // CWK2-0030PT3 追加終了
                responseMessage.setProcessResult(ProcessResultConstants.ERROR);

                if (MHH.isDebug()) {
                    MHH.debug("【 " + frame.getTitle() + " 】 表示件数取得処理中に、接続異常が発生しました。");
                }
            }

            // 処理結果が正常の場合
            if (responseMessage.isProcessResultNormal()) {

                if (0 < eastAndWestMaxCount) {

                    // 東西 OPC の応答電文がある場合
                    if (csMessage.length == 2) {

                        // 東西 OPC の一覧情報取得件数が東 OPC の画面表示制限件数を超えた場合
                        if (((SupportInfoResBO)csMessage[0]).getLimitCount() < eastAndWestMaxCount) {

                            // エラーダイアログを生成
                            dialog = BaseDialog.createDialog(frame,
                                                             frame.getTitle(),
                                                             null,
                                                             DialogConstants.BUTTON_KIND_OK,
                                                             DialogConstants.MESSAGE_KIND_WARNING,
                                                             "CZ00127",
                                                             new String[]{String.valueOf(eastAndWestMaxCount)});

                            if (MHH.isDebug()) {
                                MHH.debug("【 " + frame.getTitle() + " 】 表示件数が制限件数を超えました。");
                            }
                            return;
                        }
                    }

                    dialog = BaseDialog.createDialog(frame,
                                                     frame.getTitle(),
                                                     null,
                                                     DialogConstants.BUTTON_KIND_YESNO,
                                                     DialogConstants.MESSAGE_KIND_QUESTION,
                                                     "CF11001",
                                                     new String[] {Integer.toString(eastAndWestMaxCount)});
                } else {

                    dialog = BaseDialog.createDialog(frame,
                                                     frame.getTitle(),
                                                     null,
                                                     DialogConstants.BUTTON_KIND_OK,
                                                     DialogConstants.MESSAGE_KIND_WARNING,
                                                     "CZ00013");
                }
            }
            // CWK2-0106SP 修正終了
        } finally {
            // CWK2-0106SP 修正開始
//            if (MHH.isDebug()) {
//                MHH.debug("SupportInfoSearchExecThread#action end");
//            }
            if (MHH.isDebug()) {
                MHH.debug("【 " + frame.getTitle() + " 】 表示件数取得処理を終了します。");
            }
            // CWK2-0106SP 修正終了
        }
    }
    /**
     * <p>[概 要] イベント処理を実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param idx 項番
     */
    // CWK2-0106SP 修正開始
//    protected List send(int idx) {
    protected void send(int idx) {
    // CWK2-0106SP 修正終了

        // CWK2-0106SP 削除開始
//        // 結果リスト
//        List resultList = null;
        // CWK2-0106SP 削除終了

        try {

            if (requestArray[idx] != null) {

                // 非常中パスの同期処理
                csMessage[idx] = CommunicationClient.getInstance().sendReceiveByTempraryPath(requestArray[idx]);
                // 処理結果が異常の場合
                if (csMessage[idx] != null) {

                    // ダイアログメッセージIDが存在する場合
                    if (((AbstractCsMessage) csMessage[idx]).getDialogMessageId() != null) {

                        // ダイアログを生成
                        dialogMessageId[idx] = ((AbstractCsMessage) csMessage[idx]).getDialogMessageId();
                        dialogMessage[idx] = ((AbstractCsMessage) csMessage[idx]).getDialogMessage();

                        // CWK2-0106SP 削除開始
//                        // ダイアログを生成した場合、処理を終了する
//                        return null;
                        // CWK2-0106SP 削除終了
                    }
                    // CWK2-0106SP 削除開始
//                    // 結果リストにサーバからの結果を設定する
//                    SupportInfoResBO bo = (SupportInfoResBO) csMessage[idx];
//                    resultList = bo.getBasicResultList();
                    // CWK2-0106SP 削除終了
                }
            }

        } catch (ConnectException e) {
            // システム異常ログを出力
            FatalErrorLogHelper logHelper = new FatalErrorLogHelper();
            logHelper.setExecutorName(FUNCTION_NAME);
            logHelper.setUserId((ClientCommonInfo.getInstance()).getUserId());
            logHelper.setMessageId(CONNECTION_ERROR_LOG);
            logHelper.setMessageValues(new String[] {"端末～業務・配信サーバ"});
            logHelper.writeLog();

            // ダイアログを生成
            dialogMessageId[idx] = CONNECTION_ERROR_DIALOG;
            dialogMessage[idx] = MessageHandlerUtil.getMessage(CONNECTION_ERROR_DIALOG,
                                    new String[] {"端末", "業務サーバ"});

        } catch (ClientTimeoutException e) {

            // システム異常ログを出力
            FatalErrorLogHelper logHelper = new FatalErrorLogHelper();
            logHelper.setExecutorName(FUNCTION_NAME);
            logHelper.setUserId((ClientCommonInfo.getInstance()).getUserId());
            logHelper.setMessageId(TIMEOUT_ERROR_LOG);
            logHelper.setMessageValues(new String[] {"端末～業務・配信サーバ"});
            logHelper.writeLog();

            // ダイアログを生成
            dialogMessageId[idx] = TIMEOUT_ERROR_DIALOG;
            dialogMessage[idx] = MessageHandlerUtil.getMessage(TIMEOUT_ERROR_DIALOG,
                                    new String[] {"端末", "業務サーバ"});

        } catch (Exception e) {
            //エラーログ
            FatalErrorLogHelper logHelper =
                LogUtil.createFatalErrorLogHelper(FUNCTION_NAME,
                    requestArray[idx].getUserId(), new BusinessComponentException(e.getMessage(), e));
            logHelper.writeLog();
            dialogMessageId[idx] = logHelper.getDialogMessageId();
            dialogMessage[idx] = logHelper.getDialogMessage();
        }
        // CWK2-0106SP 削除開始
//        return resultList;
        // CWK2-0106SP 削除終了
    }

    /**
     * <p>[概 要] 終了処理を実行します。</p>
     * <p>[詳 細] ダイアログが存在する場合は、ダイアログを表示します。</p>
     * <p>[備 考] 特にありません。</p>
     */
    protected void terminate() {
        // CWK2-0106SP 修正開始
//        if (dialog != null) {
//            if (reflectFrame != null) {
//                // 処理結果が存在する場合
//                SwingUtilities.invokeLater(reflectFrame);
//            }
//            dialog.showDialog();
//        } else if (reflectFrame != null) {
//            // 処理結果が存在する場合
//            SwingUtilities.invokeLater(reflectFrame);
//        }
        if (dialog != null) {

            try {

                // AWTイベントディスパッチスレッドで非同期的に実行
                SwingUtilities.invokeAndWait(new Runnable() {
                    public void run() {
                        dialog.showDialog();
                    }
                });
            } catch (InterruptedException e) {

                // 対応する必要はありません
            } catch (InvocationTargetException e) {

                // 対応する必要はありません
            }
        }
        // CWK2-0106SP 修正終了
    }

    /**
     * <p>[概 要] イベントディスパッチスレッドで実行させるためのクラスです。</p>
     * <p>[詳 細] 正常処理の実行クラスです。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[環 境] J2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
     * <p>[履 歴] CWK2-0106SP 対応により削除。</p>
     * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
     * <p>$Revision: 1.1.1.1 $</p>
     * @author 平野 学
     */
//    private final class ReflectFrame implements Runnable {
//
//        /**
//         * 履歴情報格納変数です。
//         */
//        private static final String rcsid = "$Id: SupportInfoSearchExecThread.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";
//
//        /**
//         * 呼び出し元画面です。
//         */
//        private AbstractFrame frame;
//
//        /**
//         * 結果電文です。
//         */
//        private ICsMessage rslt;
//
//        /**
//         * <p>[概 要] コンストラクタです。</p>
//         * <p>[詳 細] 特にありません。</p>
//         * <p>[備 考] 特にありません。</p>
//         * @param newFrame 呼び出し元フレーム
//         * @param newRslt 結果電文
//         */
//        private ReflectFrame(AbstractFrame newFrame, ICsMessage newRslt) {
//            this.frame = newFrame;
//            this.rslt = newRslt;
//        }
//
//
//        /**
//         * <p>[概 要] 結果電文を元に画面表示を実行します。</p>
//         * <p>[詳 細] 特にありません。</p>
//         * <p>[備 考] 特にありません。</p>
//         */
//        public void run() {
//
//            // 画面表示処理を実行
//            ((SupportInfoSearchCondSetupCL) frame).confirmShowResult((SupportInfoResBO) rslt);
//        }
//    }
}

/*
 * $Log: SupportInfoSearchExecThread.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */