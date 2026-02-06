package jp.co.ntt_f.ops.client.support.support.supportbasic.common;

// CWK2-0105SP,CWK2-0107SP,CWK2-0108SP 追加行
import java.lang.reflect.InvocationTargetException;
// CWK2-0105SP,CWK2-0107SP,CWK2-0108SP 削除行
//import java.text.SimpleDateFormat;
import java.util.ArrayList;
// CWK2-0105SP,CWK2-0107SP,CWK2-0108SP 削除行
//import java.util.Date;
import java.util.HashMap;
// CWK2-0105SP,CWK2-0107SP,CWK2-0108SP 追加行
import javax.swing.SwingUtilities;
// CWK2-0164SP,CWK2-0165SP 削除行
//import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;
import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
import jp.co.ntt_f.ops.base.util.log.FatalErrorLogHelper;
// CWK2-0164SP,CWK2-0165SP 削除行
//import jp.co.ntt_f.ops.base.util.log.LogUtil;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.client.base.control.AbstractEventThread;
import jp.co.ntt_f.ops.client.base.control.ClientCommonInfo;
import jp.co.ntt_f.ops.client.base.exception.ClientTimeoutException;
import jp.co.ntt_f.ops.client.base.exception.ConnectException;
import jp.co.ntt_f.ops.client.base.gui.AbstractFrame;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseDialog;
import jp.co.ntt_f.ops.client.base.net.CommunicationClient;
import jp.co.ntt_f.ops.client.common.constants.DialogConstants;
// CWK2-0105SP,CWK2-0107SP,CWK2-0108SP 追加行
import jp.co.ntt_f.ops.client.support.support.supportbasic.supportinfolist.SupportInfoListCL;
// CWK2-0105SP,CWK2-0107SP,CWK2-0108SP 追加行
import jp.co.ntt_f.ops.client.support.support.supportbasic.supportoutofareainfolist.MonitorOutAreaMainSupportInfoListCL;
import jp.co.ntt_f.ops.common.constants.GekijinFlgConstants;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.common.constants.OpsSbtCdConstants;
import jp.co.ntt_f.ops.common.constants.ProcessResultConstants;
// CWK2-0105SP,CWK2-0107SP,CWK2-0108SP 追加行
import jp.co.ntt_f.ops.message.cs.support.common.AbstractSupportRequestMsgBO;
import jp.co.ntt_f.ops.message.cs.support.supportbasic.common.SupportInfoReqBO;
import jp.co.ntt_f.ops.message.cs.support.supportbasic.common.SupportInfoResBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] サーバからのデータ取得を非同期で行う為のスレッドです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>[履 歴] 2006/05/19 CWK2-0105SP,CWK2-0107SP,CWK2-0108SP 対応。
 *            2006/06/07 CWK2-0160SI4 対応。
 *            2006/06/22 CWK2-0164SP,CWK2-0165SP 対応。
 *            2006/07/26 CWK2-0027MA 対応。
 *            2007/03/21 CW22-0211SI 対応。</p>
 * <p>Copyright(c) 2005,2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 唐 俊輝 初版
 * @author 2006/05/19 西村 正英 CWK2-0105SP,CWK2-0107SP,CWK2-0108SP 対応
 * @author 2006/06/07 西村 正英 CWK2-0160SI4 対応
 * @author 2006/06/22 西村 正英 CWK2-0164SP,CWK2-0165SP 対応
 * @author 2006/07/26 内海 淳 CWK2-0027MA 対応
 * @author 2007/03/21 松島 寿 CW22-0211SI 対応
 */
public class SupportInfoListExecThread extends AbstractEventThread {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SupportInfoListExecThread.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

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
     * 激甚の場合に出力するダイアログのメッセージ ID です。
     */
    private static final String GEKIJIN_ERROR_DIALOG = "CZ00116";

    // CWK2-0164SP,CWK2-0165SP 追加開始
    /**
     * 検索時に表示制限件数を超えた場合に出力するダイアログのメッセージ ID です。
     */
    private static final String SEARCH_DISP_COUNT_LIMIT_DIALOG = "CZ00127";

    /**
     * 帳票出力時に表示制限件数を超えた場合に出力するダイアログのメッセージ ID です。
     */
    private static final String OUTPUT_DISP_COUNT_LIMIT_DIALOG = "CF00003";
    // CWK2-0164SP,CWK2-0165SP 追加終了

    /**
     * 接続の取得に失敗した場合に出力する異常ログのメッセージ ID です。
     */
    private static final String CONNECTION_ERROR_LOG = "LZ00102";

    /**
     * 接続時タイムアウトの場合に出力する異常ログのメッセージ ID です。
     */
    private static final String TIMEOUT_ERROR_LOG = "LZ00103";

    // CWK2-0164SP,CWK2-0165SP 追加開始
    /**
     * システム異常の場合に出力する異常ログのメッセージ ID です。
     */
    private static final String SYSTEM_ERROR_LOG = "LZ00104";
    // CWK2-0164SP,CWK2-0165SP 追加終了

    /**
     * 呼び出し元画面です。
     */
    private AbstractSupportInfoListCL frame = null;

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

    // CW22-0211SI 追加開始
    /**
     * 結果電文 メッセージ種別です。
     */
    private int dialogMessageKind[] = null;
    // CW22-0211SI 追加終了

    // CWK2-0105SP,CWK2-0107SP,CWK2-0108SP 削除開始
//    /**
//     * 処理中ダイアログを表示するかどうかのフラグです。
//     */
//    boolean dialogVisibleFlag = true;
    // CWK2-0105SP,CWK2-0107SP,CWK2-0108SP 削除終了

    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
            .getMessageHandlingHelper(SupportInfoListExecThread.class);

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
    public SupportInfoListExecThread(AbstractFrame newFrame, AbstractCsMessage[] bo) {
        super(newFrame, true);
        this.frame = (AbstractSupportInfoListCL)newFrame;
        this.requestArray = bo;
        this.csMessage = new ICsMessage[bo.length];
        this.dialogMessageId = new String[bo.length];
        this.dialogMessage = new String[bo.length];
        // CWK2-0105SP,CWK2-0107SP,CWK2-0108SP 削除開始
//        this.dialogVisibleFlag = true;
        // CWK2-0105SP,CWK2-0107SP,CWK2-0108SP 削除終了
        // CW22-0211SI 追加開始
        this.dialogMessageKind = new int[bo.length];
        for (int i = 0; i < bo.length; i++) {
            dialogMessageKind[i] = NullValueConstants.INT_NULL;
        }
        // CW22-0211SI 追加終了
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newFrame 呼び出し元フレーム
     * @param bo 要求電文
     * @param reflectFlag 処理結果返却フラグ
     * @param newDialogVisibleFlag 処理中ダイアログを表示するかどうかのフラグ
     */
    public SupportInfoListExecThread(AbstractFrame newFrame,
            AbstractCsMessage[] bo,
            boolean reflectFlag,
            boolean newDialogVisibleFlag) {
        super(newFrame, newDialogVisibleFlag);
        this.frame = (AbstractSupportInfoListCL) newFrame;
        this.requestArray = bo;
        this.csMessage = new ICsMessage[bo.length];
        this.dialogMessageId = new String[bo.length];
        this.dialogMessage = new String[bo.length];
        // CWK2-0105SP,CWK2-0107SP,CWK2-0108SP 削除開始
//        this.dialogVisibleFlag = newDialogVisibleFlag;
        // CWK2-0105SP,CWK2-0107SP,CWK2-0108SP 削除終了
        this.dialogMessageKind = new int[bo.length];
        for (int i = 0; i < bo.length; i++) {
            dialogMessageKind[i] = NullValueConstants.INT_NULL;
        }
        // CW22-0211SI 追加終了
        super.setPriority(4);
    }

    /**
     * <p>[概 要] イベント処理を実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    protected void action() {
        // CWK2-0105SP,CWK2-0107SP,CWK2-0108SP 削除開始
//        MHH.debug("SupportInfoListExecThread#action is CALLED....");
        // CWK2-0105SP,CWK2-0107SP,CWK2-0108SP 削除終了
        try {

            // CWK2-0105SP,CWK2-0107SP,CWK2-0108SP 追加開始
            if (MHH.isDebug()) {
                MHH.debug("【 " + frame.getTitle() + " 】 表示件数取得処理を開始します。");
            }
            // 東西 OPC の一覧情報取得件数の格納領域
            int eastAndWestMaxCount = 0;
            // CWK2-0164SP,CWK2-0165SP 修正開始
//            // 要求種別が帳票出力かどうかを示すフラグ
//            boolean isRequestTypeOutput = false;
            // 基本情報出力かどうかを示すフラグ
            boolean isBaseInfoOutput = false;
            // CWK2-0164SP,CWK2-0165SP 修正終了

            for (int i = 0; i < requestArray.length; i++) {

                // CWK2-0164SP,CWK2-0165SP 修正開始
//                // 要求種別 CD が帳票出力「5」の場合
//                if (((SupportInfoReqBO)requestArray[i]).getReqSbtCd() == SupportInfoReqBO.REQ_SBT_OUTPUT) {
//                    isRequestTypeOutput = true;
//                    // 表示件数取得処理を行わない
//                    break;
//                }
                // 元に戻す際に使用する検索タイプを取得
                String previousSrchType = ((SupportInfoReqBO)requestArray[i]).getSrchType();
                // 要求種別 CD が帳票出力「5」の場合
                if (((SupportInfoReqBO)requestArray[i]).getReqSbtCd() == SupportInfoReqBO.REQ_SBT_OUTPUT) {

                    // 検索タイプが基本情報出力「0000001100」の場合
                    if (((SupportInfoReqBO)requestArray[i]).getSrchType().equals("0000001100")) {

                        if (MHH.isDebug()) {
                            MHH.debug("【 " + frame.getTitle() + " 】 基本情報出力の為、表示件数取得処理を中断します。");
                        }
                        // 基本情報出力に設定
                        isBaseInfoOutput = true;
                        // 表示件数取得処理を行わない
                        break;
                    // 上記以外の場合（履歴出力「0000011100」）
                    } else {
                        // 検索タイプを履歴出力の件数取得「0000010000」に設定
                        ((SupportInfoReqBO)requestArray[i]).setSrchType("0000010000");
                    }
                // 上記以外の場合（要求種別 CD が帳票出力「5」以外）
                } else {

                    // 検索タイプを検索の件数取得「"0000100000"」に設定
                    ((SupportInfoReqBO)requestArray[i]).setSrchType("0000100000");
                }
                // CWK2-0164SP,CWK2-0165SP 修正終了

                // 要求電文を送信
                send(i);

                // 応答電文を取得
                SupportInfoResBO responseMessage = (SupportInfoResBO) csMessage[i];

                // 処理結果が正常の場合
                if (csMessage[i] != null) {

                    // CWK2-0164SP,CWK2-0165SP 追加開始
                    // 元に戻す際に使用する検索タイプを設定
                    ((SupportInfoReqBO)requestArray[i]).setSrchType(previousSrchType);
                    // CWK2-0164SP,CWK2-0165SP 追加終了

                    // 機能 ID が対応情報一覧の場合
                    if (frame.getFunctionId().equals(SupportInfoListCL.FUNCTION_ID)) {

                        // 検索モードを対応情報一覧の情報取得に設定
                        ((SupportInfoReqBO)requestArray[i]).setSearchMode(SupportInfoReqBO.SEARCH_MODE_BASIC);
                        //CWK2-0027MA 追加開始
                        ((SupportInfoReqBO)requestArray[i]).setSitenCd(responseMessage.getSitenCd());
                        ((SupportInfoReqBO)requestArray[i]).setEigyoCd(responseMessage.getEigyoCd());
                        ((SupportInfoReqBO)requestArray[i]).setScCd(responseMessage.getScCd());
                        //CWK2-0027MA 追加終了
                    // 機能 ID が監視対象エリア外重要対応情報一覧の場合
                    } else if (frame.getFunctionId().equals(MonitorOutAreaMainSupportInfoListCL.FUNCTION_ID)) {

                        // 検索モードを監視対象エリア外重要対応情報一覧の情報取得に設定
                        ((SupportInfoReqBO)requestArray[i]).setSearchMode(SupportInfoReqBO.SEARCH_MODE_OUTAREA);
                    // 機能 ID が上記以外(対応情報検索一覧)の場合
                    } else {

                        // 検索モードを対応情報検索一覧の情報取得に設定
                        ((SupportInfoReqBO)requestArray[i]).setSearchMode(SupportInfoReqBO.SEARCH_MODE_SERACH);
                    }

                    // 処理区分が入力履歴ボタン押下制御処理「1」の場合
                    if (((SupportInfoReqBO)requestArray[i]).getDesisionType() == AbstractSupportRequestMsgBO.DESISION_TYPE_P_2) {

                        // 処理区分を検索ボタン押下制御処理「0」に設定
                        ((SupportInfoReqBO)requestArray[i]).setDesisionType(AbstractSupportRequestMsgBO.DESISION_TYPE_P_1);
                    }

                    // CWK2-0164SP,CWK2-0165SP 修正開始
//                    // 片側(東 または 西) OPC の一覧情報取得件数が画面表示制限件数を超えた場合
//                    if (responseMessage.getLimitCount() < responseMessage.getInfoListCount()) {
                    // 一覧情報取得件数が画面表示制限件数を取得
                    int limitCount = responseMessage.getLimitCount();
                    // 片側(東 または 西) OPC の一覧情報取得件数が画面表示制限件数を超えた場合
                    if (limitCount < responseMessage.getInfoListCount()) {
                    // CWK2-0164SP,CWK2-0165SP 修正終了

                        // CWK2-0164SP,CWK2-0165SP 修正開始
//                        // エラーダイアログを生成
//                        dialog = BaseDialog.createDialog(frame,
//                                                         frame.getTitle(),
//                                                         null,
//                                                         DialogConstants.BUTTON_KIND_OK,
//                                                         DialogConstants.MESSAGE_KIND_WARNING,
//                                                         "CZ00127",
//                                                         new String[]{String.valueOf(responseMessage.getInfoListCount())});
                        String warningMessageId = SEARCH_DISP_COUNT_LIMIT_DIALOG;
                        String[] messageValues = new String[]{String.valueOf(responseMessage.getInfoListCount())};
                        // 要求種別 CD が帳票出力「5」の場合
                        if (responseMessage.getReqSbtCd() == SupportInfoReqBO.REQ_SBT_OUTPUT) {

                            warningMessageId = OUTPUT_DISP_COUNT_LIMIT_DIALOG;
                            messageValues = new String[]{String.valueOf(responseMessage.getInfoListCount()),
                                                         String.valueOf(limitCount)};
                        }

                        // 警告ダイアログを生成
                        dialog = BaseDialog.createDialog(frame,
                                                         frame.getTitle(),
                                                         null,
                                                         DialogConstants.BUTTON_KIND_OK,
                                                         DialogConstants.MESSAGE_KIND_WARNING,
                                                         warningMessageId,
                                                         messageValues);
                        // CWK2-0164SP,CWK2-0165SP 修正終了
                        // 応答電文を親画面へ通知
                        frame.receiveMessage(responseMessage, true);

                        if (MHH.isDebug()) {
                            MHH.debug("【 " + frame.getTitle() + " 】 表示件数が制限件数を超えました。");
                        }
                        return;
                    }

                    // 東西 OPC の一覧情報取得件数に片側(東 または 西) OPC の一覧情報取得件数を加算
                    eastAndWestMaxCount += responseMessage.getInfoListCount();
                }
            }

            // CWK2-0164SP,CWK2-0165SP 追加開始
            // 基本情報出力以外の場合
            if (!isBaseInfoOutput) {
            // CWK2-0164SP,CWK2-0165SP 追加終了

                // メッセージ種別の格納領域
                int messageKind = NullValueConstants.INT_NULL;
                // メッセージ ID の格納領域
                String messageId = null;
                // メッセージの格納領域
                String message = null;

                // 片側(東 または 西) OPC 接続の場合
                if (csMessage.length == 1) {

                    if (dialogMessageId[0] != null) {

                        messageKind = DialogConstants.MESSAGE_KIND_ERROR;
                        messageId = dialogMessageId[0];
                        message = dialogMessage[0];

                        // CW22-0211SI 追加開始
                        if (dialogMessageKind[0] != NullValueConstants.INT_NULL) {
                            messageKind = dialogMessageKind[0];
                        }
                        // CW22-0211SI 追加終了
                    }
                // 東西 OPC 接続の場合
                } else if (csMessage.length == 2) {

                    if (dialogMessageId[0] != null && dialogMessageId[1] != null) {

                        messageKind = DialogConstants.MESSAGE_KIND_ERROR;
                        messageId = "CZ00125";
                        message = MessageHandlerUtil.getMessage(messageId,
                                                                new String[]{dialogMessageId[0],
                                                                dialogMessage[0],
                                                                dialogMessageId[1],
                                                                dialogMessage[1]});
                        // CW22-0211SI 追加開始
                        if (dialogMessageKind[0] != NullValueConstants.INT_NULL) {
                            messageKind = dialogMessageKind[0];
                        }
                        // CW22-0211SI 追加終了
                    } else if (dialogMessageId[1] != null) {

                        messageKind = DialogConstants.MESSAGE_KIND_WARNING;
                        messageId = "CZ00123";
                        message = MessageHandlerUtil.getMessage(messageId,
                                                                new String[]{dialogMessageId[1],
                                                                dialogMessage[1]});
                        // CW22-0211SI 追加開始
                        if (dialogMessageKind[1] != NullValueConstants.INT_NULL) {
                            messageKind = dialogMessageKind[1];
                        }
                        // CW22-0211SI 追加終了
                    } else if (dialogMessageId[0] != null) {

                        messageKind = DialogConstants.MESSAGE_KIND_WARNING;
                        messageId = "CZ00124";
                        message = MessageHandlerUtil.getMessage(messageId,
                                                                new String[]{dialogMessageId[0],
                                                                dialogMessage[0]});
                        // CW22-0211SI 追加開始
                        if (dialogMessageKind[0] != NullValueConstants.INT_NULL) {
                            messageKind = dialogMessageKind[0];
                        }
                        // CW22-0211SI 追加終了
                    }
                }

                // 処理結果が異常の場合
                if (messageId != null) {

                    dialog = BaseDialog.createDialog(frame,
                                                     frame.getTitle(),
                                                     null,
                                                     DialogConstants.BUTTON_KIND_OK,
                                                     messageKind,
                                                     messageId,
                                                     message);
                    // CWK2-0160SI4 修正開始
//                    ((SupportInfoResBO)csMessage[0]).setProcessResult(ProcessResultConstants.ERROR);
//                    ((SupportInfoResBO)csMessage[0]).setDialogMessageId(messageId);
//                    ((SupportInfoResBO)csMessage[0]).setDialogMessage(message);
//                    // 東 OPC の応答電文を親画面へ通知(後続処理を実施しない為、表示制限件数フラグを立てる)
//                    frame.receiveMessage(csMessage[0], true);
                    // 応答電文を生成
                    SupportInfoResBO responseMessage = new SupportInfoResBO();
                    responseMessage.setProcessResult(ProcessResultConstants.ERROR);
                    responseMessage.setDialogMessageId(messageId);
                    responseMessage.setDialogMessage(message);
                    // 生成した応答電文を親画面へ通知
                    frame.receiveMessage(responseMessage, true);
                    // CWK2-0160SI4 修正終了

                    if (MHH.isDebug()) {
                        MHH.debug("【 " + frame.getTitle() + " 】 表示件数取得処理中に、接続異常が発生しました。");
                    }
                    return;
                }

            // CWK2-0164SP,CWK2-0165SP 削除開始
//            // 要求種別が帳票出力以外の場合
//            if (!isRequestTypeOutput) {
            // CWK2-0164SP,CWK2-0165SP 削除終了

                // 東西 OPC の応答電文がある場合
                if (csMessage.length == 2) {

                    // CWK2-0164SP,CWK2-0165SP 修正開始
//                    // 東西 OPC の一覧情報取得件数が東 OPC の画面表示制限件数を超えた場合
//                    if (((SupportInfoResBO)csMessage[0]).getLimitCount() < eastAndWestMaxCount) {
                    // 東 OPC の画面表示制限件数を取得
                    int limitCount = ((SupportInfoResBO)csMessage[0]).getLimitCount();
                    // 東西 OPC の一覧情報取得件数が東 OPC の画面表示制限件数を超えた場合
                    if (limitCount < eastAndWestMaxCount) {
                    // CWK2-0164SP,CWK2-0165SP 修正終了

                        // CWK2-0164SP,CWK2-0165SP 修正開始
//                        // エラーダイアログを生成
//                        dialog = BaseDialog.createDialog(frame,
//                                                         frame.getTitle(),
//                                                         null,
//                                                         DialogConstants.BUTTON_KIND_OK,
//                                                         DialogConstants.MESSAGE_KIND_WARNING,
//                                                         "CZ00127",
//                                                         new String[]{String.valueOf(eastAndWestMaxCount)});
                        String warningMessageId = SEARCH_DISP_COUNT_LIMIT_DIALOG;
                        String[] messageValues = new String[]{String.valueOf(eastAndWestMaxCount)};
                        // 要求種別 CD が帳票出力「5」の場合
                        if (((SupportInfoResBO)csMessage[0]).getReqSbtCd() == SupportInfoReqBO.REQ_SBT_OUTPUT) {

                            warningMessageId = OUTPUT_DISP_COUNT_LIMIT_DIALOG;
                            messageValues = new String[]{String.valueOf(eastAndWestMaxCount),
                                                         String.valueOf(limitCount)};
                        }

                        // 警告ダイアログを生成
                        dialog = BaseDialog.createDialog(frame,
                                                         frame.getTitle(),
                                                         null,
                                                         DialogConstants.BUTTON_KIND_OK,
                                                         DialogConstants.MESSAGE_KIND_WARNING,
                                                         warningMessageId,
                                                         messageValues);
                        // CWK2-0164SP,CWK2-0165SP 修正終了
                        // 東 OPC の応答電文を親画面へ通知
                        frame.receiveMessage(csMessage[0], true);

                        if (MHH.isDebug()) {
                            MHH.debug("【 " + frame.getTitle() + " 】 表示件数が制限件数を超えました。");
                        }
                        return;
                    }
                }

                // 応答電文を初期化
                this.csMessage = new ICsMessage[requestArray.length];
                // ダイアログメッセージ ID を初期化
                this.dialogMessageId = new String[requestArray.length];
                // ダイアログメッセージを初期化
                this.dialogMessage = new String[requestArray.length];
                this.dialogMessageKind = new int[requestArray.length];
                for (int i = 0; i < requestArray.length; i++) {
                    dialogMessageKind[i] = NullValueConstants.INT_NULL;
                }
                // CW22-0211SI 追加終了
            }

            if (MHH.isDebug()) {
                MHH.debug("【 " + frame.getTitle() + " 】 表示件数取得処理を終了します。");
                MHH.debug("【 " + frame.getTitle() + " 】 一覧情報取得処理を開始します。");
            }
            // CWK2-0105SP,CWK2-0107SP,CWK2-0108SP 追加終了

            // 応答電文を生成
            SupportInfoResBO res = new SupportInfoResBO(requestArray[0]);
            res.setBasicResultList(new ArrayList());
            res.setKosyoMap(new HashMap());
            res.setMakerKoukaiMap(new HashMap());
            res.setTaiouRirekiMap(new HashMap());
            res.setKeisokuMap(new HashMap());
            res.setRunStatusMap(new HashMap());
            res.setNgList(new ArrayList());
            res.setOkList(new ArrayList());

            int count = requestArray.length;
            for (int i = 0; i < count; i++) {
                send(i);
                if (csMessage[i] != null) {
                    SupportInfoResBO bo = (SupportInfoResBO) csMessage[i];
                    if (bo.getKansiFlg() != NullValueConstants.INT_NULL) {
                        res.setKansiFlg(bo.getKansiFlg());
                    }
                    if (bo.getComboData() != null) {
                        res.setComboData(bo.getComboData());
                    }
                    if (bo.getMaxSelCount() != NullValueConstants.INT_NULL) {
                        res.setMaxSelCount(bo.getMaxSelCount());
                    }
                    if (bo.getTimerVal() != NullValueConstants.LONG_NULL) {
                        res.setTimerVal(bo.getTimerVal());
                    }
                    if (bo.getBasicResultList() != null) {
                        res.getBasicResultList().addAll(bo.getBasicResultList());
                    }
                    if (bo.getKosyoMap() != null) {
                        res.getKosyoMap().putAll(bo.getKosyoMap());
                    }
                    if (bo.getMakerKoukaiMap() != null) {
                        res.getMakerKoukaiMap().putAll(bo.getMakerKoukaiMap());
                    }
                    if (bo.getTaiouRirekiMap() != null) {
                        res.getTaiouRirekiMap().putAll(bo.getTaiouRirekiMap());
                    }
                    if (bo.getKeisokuMap() != null) {
                        res.getKeisokuMap().putAll(bo.getKeisokuMap());
                    }
                    if (bo.getRunStatusMap() != null) {
                        res.getRunStatusMap().putAll(bo.getRunStatusMap());
                    }
                    if (bo.getNgList() != null) {
                        res.getNgList().addAll(bo.getNgList());
                    }
                    if (bo.getOkList() != null) {
                        res.getOkList().addAll(bo.getOkList());
                    }
                }
            }

            int btnKind = DialogConstants.BUTTON_KIND_OK;
            int msgKind = DialogConstants.MESSAGE_KIND_ERROR;

            String msgId = null;
            String msg = null;

            if (count == 1) {
                if (dialogMessageId[0] != null) {
                    msgId = dialogMessageId[0];
                    msg = dialogMessage[0];
                }
            } else if (count == 2) {

                if (dialogMessageId[0] != null && dialogMessageId[1] != null) {
                    msgId = "CZ00125";
                    msg = MessageHandlerUtil.getMessage(
                            msgId,
                            new String[]{dialogMessageId[0],
                            dialogMessage[0],
                            dialogMessageId[1],
                            dialogMessage[1]});

                } else if (dialogMessageId[1] != null) {

                        msgKind = DialogConstants.MESSAGE_KIND_WARNING;

                        btnKind = DialogConstants.BUTTON_KIND_OK;
                        msgId = "CZ00123";
                        msg = MessageHandlerUtil.getMessage(
                                msgId,
                                new String[]{dialogMessageId[1],
                                dialogMessage[1]});

                } else if (dialogMessageId[0] != null) {

                        msgKind = DialogConstants.MESSAGE_KIND_WARNING;

                        btnKind = DialogConstants.BUTTON_KIND_OK;
                        msgId = "CZ00124";
                        msg = MessageHandlerUtil.getMessage(
                                msgId,
                                new String[]{dialogMessageId[0],
                                dialogMessage[0]});
                }
            }

            if (msgId != null) {
                // CWK2-0105SP,CWK2-0107SP,CWK2-0108SP 修正開始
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
                dialog = BaseDialog.createDialog(frame,
                                                 frame.getTitle(),
                                                 null,
                                                 btnKind,
                                                 msgKind,
                                                 msgId,
                                                 msg);
                // CWK2-0105SP,CWK2-0107SP,CWK2-0108SP 修正終了
                res.setProcessResult(ProcessResultConstants.ERROR);
                res.setDialogMessageId(msgId);
                res.setDialogMessage(msg);
            } else {
                res.setProcessResult(ProcessResultConstants.NORMAL);
            }

            // 生成した応答電文を親画面へ通知
            frame.receiveMessage(res);

        } finally {
            // CWK2-0105SP,CWK2-0107SP,CWK2-0108SP 修正開始
//            if (MHH.isDebug()) {
//                MHH.debug("SupportInfoListExecThread#action end");
//            }
            if (MHH.isDebug()) {
                MHH.debug("【 " + frame.getTitle() + " 】 一覧情報取得処理を終了します。");
            }
            // CWK2-0105SP,CWK2-0107SP,CWK2-0108SP 修正終了
        }
    }
    /**
     * <p>[概 要] イベント処理を実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param idx 項番
     */
    // CWK2-0105SP,CWK2-0107SP,CWK2-0108SP 修正開始
//    protected ICsMessage send(int idx) {
    private void send(int idx) {
    // CWK2-0105SP,CWK2-0107SP,CWK2-0108SP 修正終了

        // CWK2-0105SP,CWK2-0107SP,CWK2-0108SP 削除開始
//        // 結果レスポンス
//        ICsMessage bo = null;
        // CWK2-0105SP,CWK2-0107SP,CWK2-0108SP 削除終了
        try {
            if (requestArray[idx] != null) {
                // CWK2-0164SP,CWK2-0165SP 修正開始
//                // 激甚チェック
//                SupportInfoReqBO req = (SupportInfoReqBO)requestArray[idx];
//                if (req.getReqSbtCd() == SupportInfoReqBO.REQ_SBT_TAIOU_DEL
//                        || req.getReqSbtCd() == SupportInfoReqBO.REQ_SBT_TAIOU_END
//                        || req.getReqSbtCd() == SupportInfoReqBO.REQ_SBT_TAIOU_KIJI
//                        || req.getReqSbtCd() == SupportInfoReqBO.REQ_SBT_TAIOU_REDO) {
//                    if (isGekijin(req.getOpcSbtCd())) {
//                        // ダイアログメッセージ ID を設定
//                        dialogMessageId[idx] = GEKIJIN_ERROR_DIALOG;
//                        // ダイアログメッセージを設定
//                        dialogMessage[idx] = MessageHandlerUtil.getMessage(GEKIJIN_ERROR_DIALOG);
//                        // CWK2-0105SP,CWK2-0107SP,CWK2-0108SP 削除行
////                        return bo;
//                    }
//                }
                // 要求種別 CD を判定
                switch (((SupportInfoReqBO)requestArray[idx]).getReqSbtCd()) {

                    // 対応完了の場合
                    case SupportInfoReqBO.REQ_SBT_TAIOU_END:
                    // 再対応の場合
                    case SupportInfoReqBO.REQ_SBT_TAIOU_REDO:
                    // 対応削除の場合
                    case SupportInfoReqBO.REQ_SBT_TAIOU_DEL:
                    // 記事等一括設定の場合
                    case SupportInfoReqBO.REQ_SBT_TAIOU_KIJI:

                        // 激甚フラグが切り替え・引き渡し中「3」の場合
                        if (isSevereFlagChangeDelivery(((SupportInfoReqBO)requestArray[idx]).getOpcSbtCd())) {

                            // ダイアログメッセージ ID を設定
                            dialogMessageId[idx] = GEKIJIN_ERROR_DIALOG;
                            // ダイアログメッセージを設定
                            dialogMessage[idx] = MessageHandlerUtil.getMessage(GEKIJIN_ERROR_DIALOG);
                            return;
                        }
                        break;
                    // 上記以外の場合
                    default:

                        // 何も行ないません
                        break;
                }
                // CWK2-0164SP,CWK2-0165SP 修正終了

                // 非常中パスの同期処理
                csMessage[idx] = CommunicationClient.getInstance().sendReceiveByTempraryPath(requestArray[idx]);

                if (csMessage[idx] != null) {

                    // ダイアログメッセージ ID が存在する場合
                    if (((AbstractCsMessage) csMessage[idx]).getDialogMessageId() != null) {

                        // ダイアログメッセージ ID を取得
                        dialogMessageId[idx] = ((AbstractCsMessage) csMessage[idx]).getDialogMessageId();
                        // ダイアログメッセージを取得
                        dialogMessage[idx] = ((AbstractCsMessage) csMessage[idx]).getDialogMessage();
                        // CW22-0211SI 追加開始
                        if (csMessage[idx] instanceof SupportInfoResBO) {
                            // ダイアログメッセージ 種別を取得
                            dialogMessageKind[idx] = ((SupportInfoResBO)csMessage[idx]).getDialogMessageKind();
                        }
                    }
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

            // ダイアログメッセージ ID を取得
            dialogMessageId[idx] = CONNECTION_ERROR_DIALOG;
            // ダイアログメッセージを取得
            dialogMessage[idx] = MessageHandlerUtil.getMessage(CONNECTION_ERROR_DIALOG, new String[] {"端末", "業務サーバ"});

        } catch (ClientTimeoutException e) {

            // システム異常ログを出力
            FatalErrorLogHelper logHelper = new FatalErrorLogHelper();
            logHelper.setExecutorName(FUNCTION_NAME);
            logHelper.setUserId((ClientCommonInfo.getInstance()).getUserId());
            logHelper.setMessageId(TIMEOUT_ERROR_LOG);
            logHelper.setMessageValues(new String[] {"端末～業務・配信サーバ"});
            logHelper.writeLog();

            // ダイアログメッセージ ID を取得
            dialogMessageId[idx] = TIMEOUT_ERROR_DIALOG;
            // ダイアログメッセージを取得
            dialogMessage[idx] = MessageHandlerUtil.getMessage(TIMEOUT_ERROR_DIALOG, new String[] {"端末", "業務サーバ"});

        } catch (Exception e) {

            // CWK2-0164SP,CWK2-0165SP 修正開始
//            //エラーログ
//            FatalErrorLogHelper logHelper =
//                LogUtil.createFatalErrorLogHelper(FUNCTION_NAME,
//                    requestArray[idx].getUserId(), new BusinessComponentException(e.getMessage(), e));
//            logHelper.writeLog();
            // システム異常ログを出力
            FatalErrorLogHelper logHelper = new FatalErrorLogHelper();
            logHelper.setExecutorName(FUNCTION_NAME);
            logHelper.setUserId((ClientCommonInfo.getInstance()).getUserId());
            logHelper.setMessageId(SYSTEM_ERROR_LOG);
            logHelper.writeLog();
            // CWK2-0164SP,CWK2-0165SP 修正終了

            // ダイアログメッセージ ID を取得
            dialogMessageId[idx] = logHelper.getDialogMessageId();
            // ダイアログメッセージを取得
            dialogMessage[idx] = logHelper.getDialogMessage();
        }
        // CWK2-0105SP,CWK2-0107SP,CWK2-0108SP 削除行
//        return bo;
    }

    /**
     * <p>[概 要] 激甚フラグチェックを行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0164SP,CWK2-0165SP 対応により削除。</p>
     * @param opcSbtCd 東西OPC識別コード
     * @return チェック結果
     */
//    private boolean isGekijin(int opcSbtCd) {
//        if ((opcSbtCd == OpsSbtCdConstants.EAST
//            && ClientCommonInfo.getInstance().getEastOpcSvreFlag() == GekijinFlgConstants.CHANGE_DELIVERY)
//            || (opcSbtCd == OpsSbtCdConstants.WEST
//                && ClientCommonInfo.getInstance().getWestOpcSvreFlag() == GekijinFlgConstants.CHANGE_DELIVERY)) {
//            return true;
//        }
//        return false;
//    }

    /**
     * <p>[概 要] 激甚フラグが切り替え・引き渡し中かどうかを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0164SP,CWK2-0165SP 対応により追加。</p>
     * @param newOpsSbtCd 東西 OPC 識別 CD
     * @return 激甚フラグが切り替え・引き渡し中なら true、そうでなければ false
     */
    private boolean isSevereFlagChangeDelivery(int newOpsSbtCd) {

        // 端末共通情報を取得
        ClientCommonInfo commonInfo = ClientCommonInfo.getInstance();

        // 東西 OPC 識別 CD を判定
        switch (newOpsSbtCd) {

            // 東 OPC の場合
            case OpsSbtCdConstants.EAST:

                // 東 OPC 激甚フラグが切り替え・引き渡し中「3」の場合
                if (commonInfo.getEastOpcSvreFlag() == GekijinFlgConstants.CHANGE_DELIVERY) {
                    return true;
                }
                break;
            // 西 OPC の場合
            case OpsSbtCdConstants.WEST:

                // 西 OPC 激甚フラグが切り替え・引き渡し中「3」の場合
                if (commonInfo.getWestOpcSvreFlag() == GekijinFlgConstants.CHANGE_DELIVERY) {
                    return true;
                }
                break;
            // 上記以外の場合
            default:

                // 何も行ないません
                break;
        }
        return false;
    }

    /**
     * <p>[概 要] 終了処理を実行します。</p>
     * <p>[詳 細] ダイアログが存在する場合は、ダイアログを表示します。</p>
     * <p>[備 考] 特にありません。</p>
     */
    protected void terminate() {
        if (dialog != null) {
            // CWK2-0105SP,CWK2-0107SP,CWK2-0108SP 削除開始
//            if (dialogVisibleFlag) {
            // CWK2-0105SP,CWK2-0107SP,CWK2-0108SP 削除終了
                // CWK2-0105SP,CWK2-0107SP,CWK2-0108SP 修正開始
//                dialog.showDialog();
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
                // CWK2-0105SP,CWK2-0107SP,CWK2-0108SP 修正終了
            // CWK2-0105SP,CWK2-0107SP,CWK2-0108SP 削除開始
//            }
            // CWK2-0105SP,CWK2-0107SP,CWK2-0108SP 削除終了
        }
    }
}

/*
 * $Log: SupportInfoListExecThread.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */