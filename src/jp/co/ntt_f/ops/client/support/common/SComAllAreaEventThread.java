package jp.co.ntt_f.ops.client.support.common;

import java.text.SimpleDateFormat;
import java.util.Date;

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
import jp.co.ntt_f.ops.client.support.eventhistory.common.IEventMsgDialogCallBack;
import jp.co.ntt_f.ops.client.support.eventhistory.eventhistorysrch.eventhistorysrch.EventHistorySrchDialog;
// CW22-0211SI 追加行
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.common.constants.OpsSbtCdConstants;
// CW22-0211SI 追加行
import jp.co.ntt_f.ops.message.cs.support.supportbasic.common.SupportEntryResBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 東西OPC（全国）処理を非同期で行う為のスレッドです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して 使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>[履 歴] 2006/05/10 CWK2-0206 SI4 対応。
 *            2007/03/21 CW22-0211SI 対応。<p>
 * <p>Copyright(c) 2005,2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 千葉 哲也
 * @author 2006/05/10 武正 貴嗣 CWK2-0206 SI4 対応
 * @author 2007/03/21 松島 寿 CW22-0211SI 対応
 */
public class SComAllAreaEventThread
        extends AbstractEventThread {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SComAllAreaEventThread.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH =
        MessageHandlerUtil.getMessageHandlingHelper(SComAllAreaEventThread.class);

    /**
     * 実行機能名称です。
     */
    //CWK2-0206 SI4 修正開始
//    private static final String FUNCTION_NAME = "イベント履歴一覧表示処理実行非同期スレッド";
    private static final String FUNCTION_NAME = "全国検索表示処理実行非同期スレッド";
    //CWK2-0206 SI4 修正終了
    /**
     * システムエラーの場合に出力する異常ログのメッセージ ID です。 ( クライアント側 )
     */
    private static final String SYSTEM_ERROR_LOG = "CZ00102";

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
     * 東西アクセスの場合に東西でエラーが発生した場合に出力するメッセージ ID です。
     */
    private static final String ALLAREA_ERROR_LOG = "CZ00125";

    /**
     * 東西アクセスの場合に東でエラーが発生した場合に出力するメッセージ ID です。
     */
    private static final String EAST_ERROR_LOG = "CZ00124";

    /**
     * 東西アクセスの場合に西でエラーが発生した場合に出力するメッセージ ID です。
     */
    private static final String WEST_ERROR_LOG = "CZ00123";

    // CWK2-0206 SI4 修正開始
    /**
     * ヘッダ情報が取得できない場合に出力するメッセージ ID(連絡系のみ使用) です。
     */
    private static final String DEL_HEADER = "CZ00121";
    // CWK2-0206 SI4 修正終了

    /**
     * 処理結果返却フラグです。 true は返却、false は未返却を示すものとします。
     */
    private boolean reflect = true;

    /**
     * メッセージ表示ダイアログです。
     */
    private BaseDialog dialog = null;

    /**
     * イベント履歴用メッセージ表示ダイアログです。
     */
    private EventHistorySrchDialog evntdialog = null;

    /**
     * 要求電文です。
     */
    private AbstractCsMessage[] requestArray = null;

    /**
     * 結果電文です。
     */
    private ICsMessage[] csMessage = null;

    /**
     * 東西OPC識別CDです。
     */
    private int[] opcSbtCd = null;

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
    private int[] dialogMessageKind = null;
    // CW22-0211SI

    /**
     * 処理中ダイアログを表示するかどうかのフラグです。
     */
    boolean dialogVisibleFlag = true;

    /**
     * カウント処理の実行有無フラグです。
     */
    boolean excErrCancelFlag = false;

    /**
     * 東西カウントです。
     */
    private int ewCount = 0;

    /**
     * ダイアログのボタン種別です。
     */
    private int btnKind = 0;

    /**
     * ダイアログのメッセージ種別です。
     */
    private int msgKind = 0;

    /**
     * ダイアログのメッセージＩＤです。
     */
    private String msgId;

    /**
     * ダイアログのメッセージです。
     */
    private String msg;

    /**
     * 呼び出し元画面のフレームです。
     */
    AbstractFrame parentFrame = null;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param parentFrame 親フレーム
     */
    public SComAllAreaEventThread(AbstractFrame parentFrame) {
        this(parentFrame, null, true);
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param parentFrame 親フレーム
     * @param bo 要求電文
     */
    public SComAllAreaEventThread(AbstractFrame parentFrame, AbstractCsMessage[] bo) {
        this(parentFrame, bo, true);
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param parentFrame 親フレーム
     * @param bo 要求電文
     * @param reflectFlag 処理結果返却フラグ
     */
    public SComAllAreaEventThread(AbstractFrame parentFrame,
            AbstractCsMessage[] bo,
            boolean reflectFlag) {

        super(parentFrame);
        ewCount = bo.length;
        this.requestArray = bo;
        this.reflect = reflectFlag;
        this.parentFrame = parentFrame;

        this.csMessage = new ICsMessage[ewCount];
        this.opcSbtCd = new int[ewCount];
        this.dialogMessageId = new String[ewCount];
        this.dialogMessage = new String[ewCount];
        // CW22-0211SI 追加開始
        this.dialogMessageKind = new int[ewCount];
        for (int i = 0; i < ewCount; i++) {
            this.dialogMessageKind[i] = NullValueConstants.INT_NULL;
        }
        // CW22-0211SI 追加終了
        this.dialogVisibleFlag = true;
    }
    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param parentFrame 親フレーム
     * @param bo 要求電文
     * @param reflectFlag 処理結果返却フラグ
     * @param excErrCancelFlag 件数カウント処理フラグ
     */
    public SComAllAreaEventThread(AbstractFrame parentFrame,
            AbstractCsMessage[] bo,
            boolean reflectFlag,
            boolean excErrCancelFlag) {

        super(parentFrame);
        ewCount = bo.length;
        this.requestArray = bo;
        this.reflect = reflectFlag;
        this.parentFrame = parentFrame;
        this.excErrCancelFlag = excErrCancelFlag;

        this.csMessage = new ICsMessage[ewCount];
        this.opcSbtCd = new int[ewCount];
        this.dialogMessageId = new String[ewCount];
        this.dialogMessage = new String[ewCount];
        this.dialogMessageKind = new int[ewCount];
        // CW22-0211SI 追加開始
        this.dialogMessageKind = new int[ewCount];
        for (int i = 0; i < ewCount; i++) {
            this.dialogMessageKind[i] = NullValueConstants.INT_NULL;
        }
        // CW22-0211SI 追加終了
        this.dialogVisibleFlag = true;
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param parentFrame 親フレーム
     * @param bo 要求電文
     * @param reflectFlag 処理結果返却フラグ
     * @param excErrCancelFlag 件数カウント処理フラグ
     * @param dialogVisibleFlag 処理中ダイアログ表示フラグ
     */
    public SComAllAreaEventThread(AbstractFrame parentFrame,
            AbstractCsMessage[] bo,
            boolean reflectFlag,
            boolean excErrCancelFlag,
            boolean dialogVisibleFlag) {

        super(parentFrame, dialogVisibleFlag);
        ewCount = bo.length;
        this.requestArray = bo;
        this.reflect = reflectFlag;
        this.parentFrame = parentFrame;
        this.excErrCancelFlag = excErrCancelFlag;
        this.dialogVisibleFlag = dialogVisibleFlag;

        this.csMessage = new ICsMessage[ewCount];
        this.opcSbtCd = new int[ewCount];
        this.dialogMessageId = new String[ewCount];
        this.dialogMessage = new String[ewCount];
        // CW22-0211SI 追加開始
        this.dialogMessageKind = new int[ewCount];
        for (int i = 0; i < ewCount; i++) {
            this.dialogMessageKind[i] = NullValueConstants.INT_NULL;
        }
        // CW22-0211SI 追加終了
    }

    /**
     * <p>[概 要] イベント処理を実行します。</p>
     * <p>[詳 細] 例外の場合はシステム異常ログを出力し、ダイアログを生成します。</p>
     * <p>[備 考] 特にありません。</p>
     */
    protected void action() {

        try {

            // リクエスト情報が取得できない場合
            if (requestArray == null && this.getParentFrame() instanceof IAllAreaCsMessageExchange) {
                requestArray = ((IAllAreaCsMessageExchange) this.getParentFrame()).requestMessage();
            }

            while (requestArray != null) {
                // イベント処理を実行
                exec();

                // ダイアログ未取得、エラーダイアログ生成の場合
                if (msgId != null && !excErrCancelFlag) {
                    // ダイアログを生成します。
                    SimpleDateFormat sdf = new SimpleDateFormat("MM'/'dd' 'HH':'mm");

                    // メッセージを取得します。
                    dialog = BaseDialog.createDialog(
                            parentFrame,
                            parentFrame.getTitle(),
                            sdf.format(new Date()),
                            btnKind,
                            msgKind,
                            msgId,
                            msg);
                }

                // 結果返却フラグが返却及び親フレームがメッセージ受信用インターフェースを実装している場合
                if (reflect && this.getParentFrame() instanceof IAllAreaMessageReceiver) {
                    // 結果を親フレームへ通知
                    ((IAllAreaMessageReceiver) this.getParentFrame()).receiveMessage(csMessage);
                    requestArray = null;

                // 結果返却フラグが返却及び親フレームが送受信用インターフェースを実装している場合
                } else if (reflect && this.getParentFrame() instanceof IAllAreaCsMessageExchange) {
                    // 結果を親フレームへ通知
                    ((IAllAreaCsMessageExchange) this.getParentFrame()).receiveMessage(csMessage);
                    // リクエストBOを取得
                    requestArray = ((IAllAreaCsMessageExchange) this.getParentFrame()).requestMessage();
                }
            }

            // カスタマダイアログ表示用
            if (dialog == null && this.getParentFrame() instanceof IMsgDialogCallBack) {
                dialog = ((IMsgDialogCallBack) this.getParentFrame()).resultDialog();
            }
            // イベント履歴カスタマダイアログ表示用
            if (this.getParentFrame() instanceof IEventMsgDialogCallBack) {
                evntdialog = ((IEventMsgDialogCallBack) this.getParentFrame()).resultEventDialog();
            }

        } finally {
            if (MHH.isDebug()) {
                MHH.debug("SComAllAreaEventThread#action end");
            }
        }
    }

    /**
     * <p>[概 要] 処理実行。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    protected void exec() {

        for (int i = 0; i < ewCount; i++) {
            send(i);
        }

        // ダイアログ非表示制御
        if (excErrCancelFlag) {
            msgId = null;
        } else {
            btnKind = DialogConstants.BUTTON_KIND_OK;
            msgKind = DialogConstants.MESSAGE_KIND_ERROR;

            msgId = null;
            msg = null;

            // 片OPC処理の場合
            if (ewCount == 1) {
                if (dialogMessageId[0] != null) {
                    msgId = dialogMessageId[0];
                    msg = dialogMessage[0];
                    // CW22-0211SI 追加開始
                    if (dialogMessageKind[0] != NullValueConstants.INT_NULL) {
                        msgKind = dialogMessageKind[0];
                    }
                    // CW22-0211SI 追加終了
                }
            // 東西（全国）処理の場合
            } else if (ewCount == 2) {
                // 東西OPCでエラー時
                if (dialogMessageId[0] != null && dialogMessageId[1] != null) {
                    msgId = ALLAREA_ERROR_LOG;
                    if (opcSbtCd[0] == OpsSbtCdConstants.WEST) {
                        msg = MessageHandlerUtil.getMessage(
                                msgId,
                                new String[]{dialogMessageId[1],
                                dialogMessage[1],
                                dialogMessageId[0],
                                dialogMessage[0]});
                    } else {
                        msg = MessageHandlerUtil.getMessage(
                                msgId,
                                new String[]{dialogMessageId[0],
                                dialogMessage[0],
                                dialogMessageId[1],
                                dialogMessage[1]});
                    }
                    // CW22-0211SI 追加開始
                    if (dialogMessageKind[0] != NullValueConstants.INT_NULL) {
                        msgKind = dialogMessageKind[0];
                    }
                    // CW22-0211SI 追加終了
                // 片OPCでエラー時
                } else if (dialogMessageId[0] != null) {

                    if (opcSbtCd[0] == OpsSbtCdConstants.EAST) {
                        msgId = EAST_ERROR_LOG;
                    } else if (opcSbtCd[0] == OpsSbtCdConstants.WEST) {
                        msgId = WEST_ERROR_LOG;
                    }
                    // CWK2-0206 SI4 修正開始
                    if (!DEL_HEADER.equals(dialogMessageId[0])) {
                        msgKind = DialogConstants.MESSAGE_KIND_WARNING;
                    }
                    // CWK2-0206 SI4 修正終了
                    btnKind = DialogConstants.BUTTON_KIND_OK;
                    msg = MessageHandlerUtil.getMessage(
                            msgId,
                            new String[]{dialogMessageId[0],
                            dialogMessage[0]});
                    // CW22-0211SI 追加開始
                    if (dialogMessageKind[0] != NullValueConstants.INT_NULL) {
                        msgKind = dialogMessageKind[0];
                    }
                    // CW22-0211SI 追加終了
                // 片OPCでエラー時
                } else if (dialogMessageId[1] != null) {

                    if (opcSbtCd[1] == OpsSbtCdConstants.EAST) {
                        msgId = EAST_ERROR_LOG;
                    } else if (opcSbtCd[1] == OpsSbtCdConstants.WEST) {
                        msgId = WEST_ERROR_LOG;
                    }
                    // CWK2-0206 SI4 修正開始
                    if (!DEL_HEADER.equals(dialogMessageId[1])) {
                        msgKind = DialogConstants.MESSAGE_KIND_WARNING;
                    }
                    // CWK2-0206 SI4 修正終了
                    btnKind = DialogConstants.BUTTON_KIND_OK;
                    msg = MessageHandlerUtil.getMessage(
                            msgId,
                            new String[]{dialogMessageId[1],
                            dialogMessage[1]});
                    // CW22-0211SI 追加開始
                    if (dialogMessageKind[0] != NullValueConstants.INT_NULL) {
                        msgKind = dialogMessageKind[0];
                    }
                    // CW22-0211SI 追加終了
                }
            }
        }
    }

    /**
     * <p>[概 要] イベント処理を実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param idx 項番
     * @return 検索結果
     */
    protected ICsMessage send(int idx) {

        // 結果レスポンス
        ICsMessage bo = null;
        try {
            if (requestArray[idx] != null) {
                // 非常中パスの同期処理
                csMessage[idx] = CommunicationClient.getInstance().sendReceiveByTempraryPath(requestArray[idx]);
                // 処理結果の電文が取得した場合
                if (csMessage[idx] != null) {

                    // ダイアログメッセージIDが存在する場合
                    if (((AbstractCsMessage) csMessage[idx]).getDialogMessageId() != null) {

                        // ダイアログ作成用のメッセージを取得
                        opcSbtCd[idx] = ((AbstractCsMessage) csMessage[idx]).getOpcSbtCd();
                        dialogMessageId[idx] = ((AbstractCsMessage) csMessage[idx]).getDialogMessageId();
                        dialogMessage[idx] = ((AbstractCsMessage) csMessage[idx]).getDialogMessage();
                        // CW22-0211SI 追加開始
                        if (csMessage[idx] instanceof SupportEntryResBO) {
                            dialogMessageKind[idx] = ((SupportEntryResBO)csMessage[idx]).getDialogMessageKind();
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
            
            // CWK2-0206 SI4 修正開始
            logHelper.setException(e);
            // CWK2-0206 SI4 修正終了

            // ダイアログを生成
            opcSbtCd[idx] = requestArray[idx].getOpcSbtCd();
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

            // CWK2-0206 SI4 修正開始
            logHelper.setException(e);
            // CWK2-0206 SI4 修正終了
            // ダイアログを生成
            opcSbtCd[idx] = requestArray[idx].getOpcSbtCd();
            dialogMessageId[idx] = TIMEOUT_ERROR_DIALOG;
            dialogMessage[idx] = MessageHandlerUtil.getMessage(TIMEOUT_ERROR_DIALOG,
                                    new String[] {"端末", "業務サーバ"});

        } catch (Exception e) {
            //エラーログ
            FatalErrorLogHelper logHelper =
                LogUtil.createFatalErrorLogHelper(FUNCTION_NAME,
                    requestArray[idx].getUserId(), new BusinessComponentException(e.getMessage(), e));
            logHelper.writeLog();
            // CWK2-0206 SI4 修正開始
            logHelper.setException(e);
            // CWK2-0206 SI4 修正終了
            opcSbtCd[idx] = requestArray[idx].getOpcSbtCd();
            dialogMessageId[idx] = logHelper.getDialogMessageId();
            dialogMessage[idx] = logHelper.getDialogMessage();
        }
        return bo;
    }

    /**
     * <p>[概 要] 終了処理を実行します。</p>
     * <p>[詳 細] ダイアログが存在する場合は、ダイアログを表示します。</p>
     * <p>[備 考] 特にありません。</p>
     */
    protected void terminate() {

        // ダイアログが存在する場合
        if (dialog != null) {
            // ダイアログを表示
            dialog.showDialog();
        // イベント履歴用のダイアログが存在する場合
        } else if (evntdialog != null) {
            // イベント履歴用のダイアログを表示
            evntdialog.showDialog();
        }
    }
}

/*
 * $Log: SComAllAreaEventThread.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */