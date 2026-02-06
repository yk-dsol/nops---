package jp.co.ntt_f.ops.client.support.eventhistory.eventhistorysrch.eventhistorysrch;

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
// CWK2-0038S後 追加行
import jp.co.ntt_f.ops.client.base.util.ClientUtil;
import jp.co.ntt_f.ops.client.common.constants.DialogConstants;
import jp.co.ntt_f.ops.client.support.common.IAllAreaMessageReceiver;
import jp.co.ntt_f.ops.client.support.common.IMsgDialogCallBack;
// CWK2-0059MA 削除行
//import jp.co.ntt_f.ops.client.support.eventhistory.eventhistorysrch.eventhistorysrch.EventHistorySrchDialog;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.common.constants.OpsSbtCdConstants;
import jp.co.ntt_f.ops.common.constants.ProcessResultConstants;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.ntt_f.ops.message.cs.eventhistory.eventhistorysrch.eventhistorysrch.EventHistorySrchReqBO;
import jp.co.ntt_f.ops.message.cs.eventhistory.eventhistorysrch.eventhistorysrch.EventHistorySrchResBO;

/**
 * <p>[概 要] 東西OPC（全国）処理を非同期で行う為のスレッドです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して 使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>[履 歴] 2006/02/09 CWK2-0069PT  対応。
 *            2006/04/17 CWK2-0067SI4 対応。
 *            2006/05/22 CWK2-0109SP  対応。
 *            2006/07/31 CWK2-0059MA  対応。
 *            2006/12/13 CWK2-0038S後 対応。
 * 　  　　　 2012/02/16 故障管理ID:0001405 対応。</p>
 * <p>Copyright(c) 2005,2012 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2005/09/06 千葉 哲也 初版
 * @author 2006/02/09 千葉 哲也 CWK2-0069PT  バグ修正
 * @author 2006/04/17 千葉 哲也 CWK2-0067SI4 検索実行時の画面非活性化のバグ修正
 * @author 2006/05/22 山口 優   CWK2-0109SP  画面表示件数閾値対応
 * @author 2006/07/31 山口 優   CWK2-0059MA  5000件随時読込み対応
 * @author 2006/12/13 山口 優   CWK2-0038S後 件数超過チェック対応
 * @author 2012/02/16 方 頴慧 故障管理ID:0001405 対応
 */
public class EventHistorySrchExecThread
        extends AbstractEventThread {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: EventHistorySrchExecThread.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH =
        MessageHandlerUtil.getMessageHandlingHelper(EventHistorySrchExecThread.class);

    /**
     * 実行機能名称です。
     */
    private static final String FUNCTION_NAME = "イベント履歴一覧表示処理実行非同期スレッド";

    // CWK2-0038S後 修正開始
    // CWK2-0059MA 削除開始
    /**
     * システムエラーの場合に出力する異常ログのメッセージ ID です。 ( クライアント側 )
     */
    private static final String SYSTEM_ERROR_LOG = "CZ00102";
    // CWK2-0059MA 削除終了
    // CWK2-0038S後 修正終了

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

    // 故障管理ID:0001405 削除開始
    ///**
    // * 詳細データ件数が指定件を超えた場合のメッセージIDです。
    // */
    //private static final String OVER_MAXCOUNT_INFO_MSG = "CH00007";
    // 故障管理ID:0001405 削除終了

    /**
     * 検索結果データ０件の場合のメッセージIDです。
     */
    private static final String DATA_ZERO_ERROR = "CZ00013";

    // CWK2-0109SP 追加開始
    /**
     * 画面表示件数が指定件を超えた場合のメッセージIDです。
     */
    private static final String OVER_DISPLIMITCOUNT_INFO_MSG = "CZ00127";
    // CWK2-0109SP 追加終了

    /**
     * 処理結果返却フラグです。 true は返却、false は未返却を示すものとします。
     */
    private boolean reflect = true;

    /**
     * メッセージ表示ダイアログです。
     */
    private BaseDialog dialog = null;
    // 故障管理ID:0001405 削除開始
    ///**
    // * イベント履歴用メッセージ表示ダイアログです。
    // */
    //private EventHistorySrchDialog evntdialog = null;
    // 故障管理ID:0001405 削除終了
    /**
     * 要求電文です。
     */
    private AbstractCsMessage[] requestArray = null;

    /**
     * 結果電文です。
     */
    private ICsMessage[] csMessage = null;

    /**
     * 要求電文です。
     */
    private EventHistorySrchResBO[] resBO = null;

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

    /**
     * 処理中ダイアログを表示するかどうかのフラグです。
     */
    boolean dialogVisibleFlag = true;

    /**
     * 業務エラーキャンセルフラグです。
     */
    boolean excErrCancelFlag = false;

    /**
     * カウント処理フラグです。
     */
    boolean excRecCountFlag = false;

    /**
     * 東西接続数のカウントです。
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
    // 故障管理ID:0001405 削除開始
    ///**
    // * 件数超過フラグです。
    // */
    //private boolean cntOverFlg = false;
    // 故障管理ID:0001405 削除終了
    /**
     * 東西件数カウント用です。
     */
    private int recAllCnt = 0;

    // CWK2-0059MA 追加開始
    // 故障管理ID:0001405 修正開始
    ///**
    // * 最大検索データ件数です。
    // */
    //private int recMax = NullValueConstants.INT_NULL;

    /**
     * 画面表示必要データ総件数です。
     */
    private int[] recMax = {NullValueConstants.INT_NULL, NullValueConstants.INT_NULL};
    // 故障管理ID:0001405 修正終了

    /**
     * 画面表示制限件数です。
     */
    private int dispLimit = NullValueConstants.INT_NULL;
    // CWK2-0059MA 追加終了

    /**
     * 東西の個別件数カウント用です。
     */
    private int[] recEWCnt = {0, 0};

    /**
     * エラー有無フラグです。
     */
    private boolean blnReturn = false;

    /**
     * エラーダイアログ有無フラグです。
     */
    private boolean blnMsgFlg = false;

    /**
     * 呼び出し元画面のフレームです。
     */
    AbstractFrame parentFrame = null;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param parentFrame 親フレーム
     * @param bo 要求電文
     */
    public EventHistorySrchExecThread(AbstractFrame parentFrame, AbstractCsMessage[] bo) {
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
    public EventHistorySrchExecThread(AbstractFrame parentFrame,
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
        this.dialogVisibleFlag = true;
    }
    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param parentFrame 親フレーム
     * @param bo 要求電文
     * @param reflectFlag 処理結果返却フラグ
     * @param excErrCancelFlag 業務エラーキャンセルフラグ
     * @param excRecCountFlag 件数カウント処理フラグ
     */
    public EventHistorySrchExecThread(AbstractFrame parentFrame,
            AbstractCsMessage[] bo,
            boolean reflectFlag,
            boolean excErrCancelFlag,
            boolean excRecCountFlag) {

        super(parentFrame);
        ewCount = bo.length;
        this.requestArray = bo;
        this.reflect = reflectFlag;
        this.parentFrame = parentFrame;
        this.excErrCancelFlag = excErrCancelFlag;
        this.excRecCountFlag = excRecCountFlag;

        this.csMessage = new ICsMessage[ewCount];
        this.opcSbtCd = new int[ewCount];
        this.dialogMessageId = new String[ewCount];
        this.dialogMessage = new String[ewCount];
        this.dialogVisibleFlag = true;
        this.resBO = new EventHistorySrchResBO[ewCount];
    }

    /**
     * <p>[概 要] イベント処理を実行します。</p>
     * <p>[詳 細] 例外の場合はシステム異常ログを出力し、ダイアログを生成します。</p>
     * <p>[備 考] 特にありません。</p>
     */
    protected void action() {

        try {

            // イベント処理を実行
            exec();

            // ダイアログ未取得、エラーダイアログ生成の場合
            if (msgId == null) {
                blnMsgFlg = false;
            } else {
                blnMsgFlg = true;
                // ダイアログを生成します。
                SimpleDateFormat sdf = new SimpleDateFormat("MM'/'dd' 'HH':'mm");
                // 故障管理ID:0001405 削除開始
                //if (cntOverFlg) {
                //    evntdialog = EventHistorySrchDialog.createDialog(
                //            parentFrame,
                //            parentFrame.getTitle(),
                //            sdf.format(new Date()),
                //            btnKind,
                //            msgKind,
                //            msgId,
                //            msg);
                //} else {
                // 故障管理ID:0001405 削除終了
                    // メッセージを取得します。
                    dialog = BaseDialog.createDialog(
                            parentFrame,
                            parentFrame.getTitle(),
                            sdf.format(new Date()),
                            btnKind,
                            msgKind,
                            msgId,
                            msg);
                // 故障管理ID:0001405 削除開始
                //}
                // 故障管理ID:0001405 削除終了
            }

            // イベント履歴検索画面の場合です。
            if (this.getParentFrame() instanceof EventHistorySrchCL) {
                // エラー情報の引渡し
                // CWK2-0059MA 修正開始
//                ((EventHistorySrchCL) this.getParentFrame()).receiveParamSet(
//                        ewCount, recAllCnt, dialogMessageId, dialogMessage, blnMsgFlg);
                ((EventHistorySrchCL) this.getParentFrame()).receiveParamSet(
                        ewCount, recMax, dispLimit, recAllCnt, dialogMessageId, dialogMessage, blnMsgFlg);
                // CWK2-0059MA 修正終了
            }

            // 結果を親フレームへ通知
            ((IAllAreaMessageReceiver) this.getParentFrame()).receiveMessage(csMessage);

            // カスタマダイアログ表示用
            if (dialog == null && this.getParentFrame() instanceof IMsgDialogCallBack) {
                dialog = ((IMsgDialogCallBack) this.getParentFrame()).resultDialog();
            }
        // CWK2-0038S後 追加開始
        } catch (Exception e) {
            // メッセージを取得します。
            dialog = BaseDialog.createDialog(
                    parentFrame,
                    parentFrame.getTitle(),
                    ClientUtil.getSystemDate(),
                    DialogConstants.BUTTON_KIND_OK,
                    DialogConstants.MESSAGE_KIND_ERROR,
                    SYSTEM_ERROR_LOG);
        // CWK2-0038S後 追加終了
        } finally {
            if (MHH.isDebug()) {
                MHH.debug("EventHistorySrchExecThread#action end");
            }
        }
    }

    /**
     * <p>[概 要] 処理実行。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    protected void exec() {

        // 件数取得時
        if (excRecCountFlag) {
            for (int i = 0; i < ewCount; i++) {
                send(i);
            }
            // 継続不能エラー以外の場合
            if (!errchk()) {
                unAccessErrorOpc(requestArray);
                serchParamSet(requestArray);
                // CWK2-0067SI4 修正行
                // 電文インターフェースの初期化
                csMessage = new ICsMessage[ewCount];
                // 実検索を行います
                for (int i = 0; i < ewCount; i++) {
                    send(i);
                }
                // CWK2-0067SI4 修正行
                // 検索後のエラーチェック
                errchk();
            }
        // 検索実行処理
        } else {
            for (int i = 0; i < ewCount; i++) {
                send(i);
            }
            errchk();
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
            opcSbtCd[idx] = requestArray[idx].getOpcSbtCd();
            dialogMessageId[idx] = logHelper.getDialogMessageId();
            dialogMessage[idx] = logHelper.getDialogMessage();
        }
        return bo;
    }

    /**
     * <p>[概 要] イベント処理を実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return エラー有無
     */
    protected boolean errchk() {

        blnReturn = false;
        // CWK2-0059MA 削除行
//        int recMax = 0;
        int srhKbn = 0;
        // CWK2-0109SP 追加開始
        // CWK2-0059MA 削除行
//        int dispLimit = 0;
        //故障管理ID:0001405 削除行
        //int buttonSyoriKbn = ((EventHistorySrchCL) this.getParentFrame()).getSyoriButtonKbn();
        // CWK2-0109SP 追加終了
        btnKind = DialogConstants.BUTTON_KIND_OK;
        msgKind = DialogConstants.MESSAGE_KIND_ERROR;

        msgId = null;
        msg = null;
        // 故障管理ID:0001405 削除行
        //cntOverFlg = false;

        // カウントの初期化
        recAllCnt = 0;
        recEWCnt[0] = 0;
        recEWCnt[1] = 0;

        if (ewCount >= 1 && csMessage[0] != null) {
            srhKbn = ((EventHistorySrchReqBO) requestArray[0]).getSrchKbn();
            // CWK2-0038S後 修正開始
//            // CWK2-0059MA 修正開始
////            recMax = ((EventHistorySrchReqBO) requestArray[0]).getCountDataMax();
////            // CWK2-0109SP 追加行
////            dispLimit = ((EventHistorySrchReqBO) requestArray[0]).getCountDispLimit();
//            recMax = ((EventHistorySrchResBO) csMessage[0]).getCountDataMax();
//            dispLimit = ((EventHistorySrchResBO) csMessage[0]).getCountDispLimit();
//            // CWK2-0059MA 修正終了
//            if (((EventHistorySrchResBO) csMessage[0]).getCount() != NullValueConstants.INT_NULL) {
//                // 東OPCのカウントを取得
//                recEWCnt[0] = ((EventHistorySrchResBO) csMessage[0]).getCount();
//                recAllCnt += ((EventHistorySrchResBO) csMessage[0]).getCount();
            // 故障管理ID:0001405 修正開始
            //if (((EventHistorySrchResBO) csMessage[0]).getCount() != NullValueConstants.INT_NULL) {
            if (((EventHistorySrchResBO) csMessage[0]).getCount() != 0) {
            //故障管理ID:0001405 修正終了
                // 東OPCのカウントを取得
                recEWCnt[0] = ((EventHistorySrchResBO) csMessage[0]).getCount();
                recAllCnt += ((EventHistorySrchResBO) csMessage[0]).getCount();

                if (srhKbn == EventHistorySrchReqBO.SEARCH_KBN_COUNT) {
                    //故障管理ID:0001405 修正開始
                    //recMax = ((EventHistorySrchResBO) csMessage[0]).getCountDataMax();
                    recMax[0] = ((EventHistorySrchResBO) csMessage[0]).getCountDataMax();
                    //故障管理ID:0001405 修正終了
                    dispLimit = ((EventHistorySrchResBO) csMessage[0]).getCountDispLimit();
            // CWK2-0038S後 修正終了

                // CWK2-0038S後 修正開始（インデントのみの修正）
//                // CWK2-0109SP 追加開始
//                // 画面表示件数オーバー判断
//                if (dialogMessageId[0] == null && recEWCnt[0] > dispLimit
//                        && !excErrCancelFlag && srhKbn == EventHistorySrchReqBO.SEARCH_KBN_COUNT) {
//                    opcSbtCd[0] = ((EventHistorySrchResBO) csMessage[0]).getCount();
//                    dialogMessageId[0] = OVER_DISPLIMITCOUNT_INFO_MSG;
//                    dialogMessage[0]   = MessageHandlerUtil.getMessage(
//                                         OVER_DISPLIMITCOUNT_INFO_MSG, new String[] {String.valueOf(recEWCnt[0])});
//                    ((EventHistorySrchResBO) csMessage[0]).setProcessResult(ProcessResultConstants.ERROR);
//                    cntOverFlg = false;
//                }
//                // CWK2-0109SP 追加終了
//
//                // 件数オーバー判断
//                // CWK2-0109SP 修正行
////                if (dialogMessageId[0] == null && recEWCnt[0] > recMax
//                if (dialogMessageId[0] == null && recEWCnt[0] >= recMax
//                        && !excErrCancelFlag && srhKbn == EventHistorySrchReqBO.SEARCH_KBN_COUNT) {
//                    // CWK2-0109SP 修正開始
////                    opcSbtCd[0] = ((EventHistorySrchResBO) csMessage[0]).getCount();
////                    dialogMessageId[0] = OVER_MAXCOUNT_INFO_MSG;
////                    dialogMessage[0] =  MessageHandlerUtil.getMessage(
////                                        OVER_MAXCOUNT_INFO_MSG, new String[] {String.valueOf(recEWCnt[0])});
////                    ((EventHistorySrchResBO) csMessage[0]).setProcessResult(ProcessResultConstants.ERROR);
////                    cntOverFlg = true;
//                    if (buttonSyoriKbn == EventHistorySrchCL.SYORI_KBN_SEARCH) {
//                        opcSbtCd[0] = ((EventHistorySrchResBO) csMessage[0]).getCount();
//                        dialogMessageId[0] = OVER_MAXCOUNT_INFO_MSG;
//                        dialogMessage[0] =  MessageHandlerUtil.getMessage(
//                                            OVER_MAXCOUNT_INFO_MSG, new String[] {String.valueOf(recEWCnt[0])});
//                        ((EventHistorySrchResBO) csMessage[0]).setProcessResult(ProcessResultConstants.ERROR);
//                        cntOverFlg = true;
//                    }
//                    // CWK2-0109SP 修正終了
//                }
                    // 画面表示件数オーバー判断
                    if (dialogMessageId[0] == null && recEWCnt[0] > dispLimit
                            && !excErrCancelFlag && srhKbn == EventHistorySrchReqBO.SEARCH_KBN_COUNT) {
                        opcSbtCd[0] = ((EventHistorySrchResBO) csMessage[0]).getCount();
                        dialogMessageId[0] = OVER_DISPLIMITCOUNT_INFO_MSG;
                        dialogMessage[0]   = MessageHandlerUtil.getMessage(
                                             OVER_DISPLIMITCOUNT_INFO_MSG, new String[] {String.valueOf(recEWCnt[0])});
                        ((EventHistorySrchResBO) csMessage[0]).setProcessResult(ProcessResultConstants.ERROR);
                        // 故障管理ID:0001405 削除行
                        //cntOverFlg = false;
                    }
                    //故障管理ID:0001405 削除開始
                    // 件数オーバー判断
                    //if (dialogMessageId[0] == null && recEWCnt[0] >= recMax
                    //        && !excErrCancelFlag && srhKbn == EventHistorySrchReqBO.SEARCH_KBN_COUNT) {
                    //    // CWK2-0109SP 修正開始
                    //    if (buttonSyoriKbn == EventHistorySrchCL.SYORI_KBN_SEARCH) {
                    //        opcSbtCd[0] = ((EventHistorySrchResBO) csMessage[0]).getCount();
                    //        dialogMessageId[0] = OVER_MAXCOUNT_INFO_MSG;
                    //        dialogMessage[0] =  MessageHandlerUtil.getMessage(
                    //                            OVER_MAXCOUNT_INFO_MSG, new String[] {String.valueOf(recEWCnt[0])});
                    //        ((EventHistorySrchResBO) csMessage[0]).setProcessResult(ProcessResultConstants.ERROR);
                    //        cntOverFlg = true;
                    //    }
                    //}
                    //故障管理ID:0001405 削除終了
                // CWK2-0038S後 修正終了
                // CWK2-0038S後 追加行
                }
            }
        }
        if (ewCount == 2 && csMessage[1] != null) {
            srhKbn = ((EventHistorySrchReqBO) requestArray[1]).getSrchKbn();
            // CWK2-0038S後 修正開始
//            // CWK2-0059MA 修正開始
////            recMax = ((EventHistorySrchReqBO) requestArray[1]).getCountDataMax();
////            // CWK2-0109SP 追加行
////            dispLimit = ((EventHistorySrchReqBO) requestArray[1]).getCountDispLimit();
//            recMax = ((EventHistorySrchResBO) csMessage[0]).getCountDataMax();
//            dispLimit = ((EventHistorySrchResBO) csMessage[0]).getCountDispLimit();
//            // CWK2-0059MA 修正終了
//            if (((EventHistorySrchResBO) csMessage[1]).getCount() != NullValueConstants.INT_NULL) {
//                // 西OPCのカウントを取得
//                recEWCnt[1] = ((EventHistorySrchResBO) csMessage[1]).getCount();
//                recAllCnt += ((EventHistorySrchResBO) csMessage[1]).getCount();
            // 故障管理ID:0001405 修正開始
            //if (((EventHistorySrchResBO) csMessage[1]).getCount() != NullValueConstants.INT_NULL) {
            if (((EventHistorySrchResBO) csMessage[1]).getCount() != 0) {
            //故障管理ID:0001405 修正終了
                // 西OPCのカウントを取得
                recEWCnt[1] = ((EventHistorySrchResBO) csMessage[1]).getCount();
                recAllCnt += ((EventHistorySrchResBO) csMessage[1]).getCount();
                if (srhKbn == EventHistorySrchReqBO.SEARCH_KBN_COUNT) {
                    //故障管理ID:0001405 修正開始
                    //recMax = ((EventHistorySrchResBO) csMessage[0]).getCountDataMax();
                    //dispLimit = ((EventHistorySrchResBO) csMessage[0]).getCountDispLimit();
                    recMax[1] = ((EventHistorySrchResBO) csMessage[1]).getCountDataMax();
                    dispLimit = ((EventHistorySrchResBO) csMessage[1]).getCountDispLimit();
                    //故障管理ID:0001405 修正終了
            // CWK2-0038S後 修正終了

                // CWK2-0038S後 修正開始（インデントのみの修正）
//                // CWK2-0109SP 追加開始
//                // 画面表示件数オーバー判断
//                if (dialogMessageId[1] == null && recEWCnt[1] > dispLimit
//                        && !excErrCancelFlag && srhKbn == EventHistorySrchReqBO.SEARCH_KBN_COUNT) {
//                    opcSbtCd[1] = ((EventHistorySrchResBO) csMessage[1]).getCount();
//                    dialogMessageId[1] = OVER_DISPLIMITCOUNT_INFO_MSG;
//                    dialogMessage[1]   = MessageHandlerUtil.getMessage(
//                                         OVER_DISPLIMITCOUNT_INFO_MSG, new String[] {String.valueOf(recEWCnt[1])});
//                    ((EventHistorySrchResBO) csMessage[1]).setProcessResult(ProcessResultConstants.ERROR);
//                    cntOverFlg = false;
//                }
//                // CWK2-0109SP 追加終了
//
//                // 件数オーバー判断
//                // CWK2-0109SP 修正行
////                  if (dialogMessageId[1] == null && recEWCnt[1] > recMax
//                if (dialogMessageId[1] == null && recEWCnt[1] >= recMax
//                        && !excErrCancelFlag && srhKbn == EventHistorySrchReqBO.SEARCH_KBN_COUNT) {
//                    // CWK2-0109SP 修正開始
////                    opcSbtCd[1] = ((EventHistorySrchResBO) csMessage[1]).getCount();
////                    dialogMessageId[1] = OVER_MAXCOUNT_INFO_MSG;
////                    dialogMessage[1] =  MessageHandlerUtil.getMessage(
////                                        OVER_MAXCOUNT_INFO_MSG, new String[] {String.valueOf(recEWCnt[1])});
////                    ((EventHistorySrchResBO) csMessage[1]).setProcessResult(ProcessResultConstants.ERROR);
////                    cntOverFlg = true;
//                    if (recAllCnt > dispLimit) {
//                        opcSbtCd[1] = ((EventHistorySrchResBO) csMessage[1]).getCount();
//                        dialogMessageId[1] = OVER_DISPLIMITCOUNT_INFO_MSG;
//                        dialogMessage[1]   = MessageHandlerUtil.getMessage(
//                                             OVER_DISPLIMITCOUNT_INFO_MSG, new String[] {String.valueOf(recAllCnt)});
//                        ((EventHistorySrchResBO) csMessage[1]).setProcessResult(ProcessResultConstants.ERROR);
//                        cntOverFlg = false;
//                    } else if (buttonSyoriKbn == EventHistorySrchCL.SYORI_KBN_SEARCH) {
//                        opcSbtCd[1] = ((EventHistorySrchResBO) csMessage[1]).getCount();
//                        dialogMessageId[1] = OVER_MAXCOUNT_INFO_MSG;
//                        dialogMessage[1]   = MessageHandlerUtil.getMessage(
//                                             OVER_MAXCOUNT_INFO_MSG, new String[] {String.valueOf(recEWCnt[1])});
//                        ((EventHistorySrchResBO) csMessage[1]).setProcessResult(ProcessResultConstants.ERROR);
//                        cntOverFlg = true;
//                    }
//                    // CWK2-0109SP 修正終了
//                }
//
//                // CWK2-0109SP 追加開始
//                // 検索件数、画面表示件数オーバー判断
//                if (dialogMessageId[1] == null && recAllCnt > dispLimit
//                    && !excErrCancelFlag && srhKbn == EventHistorySrchReqBO.SEARCH_KBN_COUNT) {
//                    opcSbtCd[1] = ((EventHistorySrchResBO) csMessage[1]).getCount();
//                    dialogMessageId[1] = OVER_DISPLIMITCOUNT_INFO_MSG;
//                    dialogMessage[1]   = MessageHandlerUtil.getMessage(
//                                         OVER_DISPLIMITCOUNT_INFO_MSG, new String[] {String.valueOf(recAllCnt)});
//                    ((EventHistorySrchResBO) csMessage[1]).setProcessResult(ProcessResultConstants.ERROR);
//                    cntOverFlg = false;
//                } else if (dialogMessageId[1] == null && recAllCnt >= recMax
//                    && !excErrCancelFlag && srhKbn == EventHistorySrchReqBO.SEARCH_KBN_COUNT
//                    && buttonSyoriKbn == EventHistorySrchCL.SYORI_KBN_SEARCH) {
//                    opcSbtCd[1] = ((EventHistorySrchResBO) csMessage[1]).getCount();
//                    dialogMessageId[1] = OVER_MAXCOUNT_INFO_MSG;
//                    dialogMessage[1]   = MessageHandlerUtil.getMessage(
//                                         OVER_MAXCOUNT_INFO_MSG, new String[] {String.valueOf(recAllCnt)});
//                    ((EventHistorySrchResBO) csMessage[1]).setProcessResult(ProcessResultConstants.ERROR);
//                    cntOverFlg = true;
//                }
//                // CWK2-0109SP 追加終了
                    // 画面表示件数オーバー判断
                    if (dialogMessageId[1] == null && recEWCnt[1] > dispLimit
                            && !excErrCancelFlag && srhKbn == EventHistorySrchReqBO.SEARCH_KBN_COUNT) {
                        opcSbtCd[1] = ((EventHistorySrchResBO) csMessage[1]).getCount();
                        dialogMessageId[1] = OVER_DISPLIMITCOUNT_INFO_MSG;
                        dialogMessage[1]   = MessageHandlerUtil.getMessage(
                                             OVER_DISPLIMITCOUNT_INFO_MSG, new String[] {String.valueOf(recEWCnt[1])});
                        ((EventHistorySrchResBO) csMessage[1]).setProcessResult(ProcessResultConstants.ERROR);
                        // 故障管理ID:0001405 削除行
                        //cntOverFlg = false;
                    }
                    //故障管理ID:0001405 削除開始
                    // 件数オーバー判断
                    //if (dialogMessageId[1] == null && recEWCnt[1] >= recMax
                    //        && !excErrCancelFlag && srhKbn == EventHistorySrchReqBO.SEARCH_KBN_COUNT) {
                    //    if (recAllCnt > dispLimit) {
                    //        opcSbtCd[1] = ((EventHistorySrchResBO) csMessage[1]).getCount();
                    //        dialogMessageId[1] = OVER_DISPLIMITCOUNT_INFO_MSG;
                    //        dialogMessage[1]   = MessageHandlerUtil.getMessage(
                    //                             OVER_DISPLIMITCOUNT_INFO_MSG, new String[] {String.valueOf(recAllCnt)});
                    //        ((EventHistorySrchResBO) csMessage[1]).setProcessResult(ProcessResultConstants.ERROR);
                    //        cntOverFlg = false;
                    //    } else if (buttonSyoriKbn == EventHistorySrchCL.SYORI_KBN_SEARCH) {
                    //        opcSbtCd[1] = ((EventHistorySrchResBO) csMessage[1]).getCount();
                    //        dialogMessageId[1] = OVER_MAXCOUNT_INFO_MSG;
                    //        dialogMessage[1]   = MessageHandlerUtil.getMessage(
                    //                             OVER_MAXCOUNT_INFO_MSG, new String[] {String.valueOf(recEWCnt[1])});
                    //        ((EventHistorySrchResBO) csMessage[1]).setProcessResult(ProcessResultConstants.ERROR);
                    //        cntOverFlg = true;
                    //    }
                    //}
                    //故障管理ID:0001405 削除終了
                    // 検索件数、画面表示件数オーバー判断
                    if (dialogMessageId[1] == null && recAllCnt > dispLimit
                        && !excErrCancelFlag && srhKbn == EventHistorySrchReqBO.SEARCH_KBN_COUNT) {
                        opcSbtCd[1] = ((EventHistorySrchResBO) csMessage[1]).getCount();
                        dialogMessageId[1] = OVER_DISPLIMITCOUNT_INFO_MSG;
                        dialogMessage[1]   = MessageHandlerUtil.getMessage(
                                             OVER_DISPLIMITCOUNT_INFO_MSG, new String[] {String.valueOf(recAllCnt)});
                        ((EventHistorySrchResBO) csMessage[1]).setProcessResult(ProcessResultConstants.ERROR);
                    //故障管理ID:0001405 削除開始
                    //     cntOverFlg = false;
                    //} else if (dialogMessageId[1] == null && recAllCnt >= recMax
                    //    && !excErrCancelFlag && srhKbn == EventHistorySrchReqBO.SEARCH_KBN_COUNT
                    //    && buttonSyoriKbn == EventHistorySrchCL.SYORI_KBN_SEARCH) {
                    //    opcSbtCd[1] = ((EventHistorySrchResBO) csMessage[1]).getCount();
                    //    dialogMessageId[1] = OVER_MAXCOUNT_INFO_MSG;
                    //    dialogMessage[1]   = MessageHandlerUtil.getMessage(
                    //                         OVER_MAXCOUNT_INFO_MSG, new String[] {String.valueOf(recAllCnt)});
                    //    ((EventHistorySrchResBO) csMessage[1]).setProcessResult(ProcessResultConstants.ERROR);
                    //    cntOverFlg = true;
                    //故障管理ID:0001405 削除終了
                     }
                // CWK2-0038S後 修正終了
                // CWK2-0038S後 追加行
                }
            }
        }

        // 片OPC処理の場合
        if (ewCount == 1) {
            if (dialogMessageId[0] != null) {
                msgId = dialogMessageId[0];
                msg = dialogMessage[0];

                // 件数０件エラーの場合
                if (dialogMessageId[0].equals(DATA_ZERO_ERROR)) {
                    msgKind = DialogConstants.MESSAGE_KIND_WARNING;
                //故障管理ID:0001405 削除開始
                // 閾値超過の場合
                //} else if (dialogMessageId[0].equals(OVER_MAXCOUNT_INFO_MSG)) {
                //    msgKind = DialogConstants.MESSAGE_KIND_QUESTION;
                //故障管理ID:0001405 削除終了
                // CWK2-0109SP 追加開始
                // 画面閾値超過の場合
                } else if (dialogMessageId[0].equals(OVER_DISPLIMITCOUNT_INFO_MSG)) {
                    msgKind = DialogConstants.MESSAGE_KIND_WARNING;
                // CWK2-0109SP 追加終了
                }
                // 検索継続不可エラー
                blnReturn = true;
            }
        // 東西（全国）処理の場合
        } else if (ewCount == 2) {
            // 全国検索時で片側のみの検索の場合（片OPCがエラー時の検索）
            if (requestArray[1] == null) {
                if (dialogMessageId[0] != null) {
                    msgId = dialogMessageId[0];
                    msg = dialogMessage[0];
                    // 件数０件エラーの場合
                    if (dialogMessageId[0].equals(DATA_ZERO_ERROR)) {
                        msgKind = DialogConstants.MESSAGE_KIND_WARNING;
                    //故障管理ID:0001405 削除開始
                    // 閾値超過の場合
                    //} else if (dialogMessageId[0].equals(OVER_MAXCOUNT_INFO_MSG)) {
                    //    msgKind = DialogConstants.MESSAGE_KIND_QUESTION;
                    //故障管理ID:0001405 削除終了
                    // CWK2-0109SP 追加開始
                    // 画面閾値超過の場合
                    } else if (dialogMessageId[0].equals(OVER_DISPLIMITCOUNT_INFO_MSG)) {
                        msgKind = DialogConstants.MESSAGE_KIND_WARNING;
                    // CWK2-0109SP 追加終了
                    }
                    // 検索継続不可エラー
                    blnReturn = true;
                }
            // 全国検索時で片側のみの検索の場合（片OPCがエラー時の検索）
            } else if (requestArray[0] == null) {
                if (dialogMessageId[1] != null) {
                    msgId = dialogMessageId[1];
                    msg = dialogMessage[1];

                    // 件数０件エラーの場合
                    if (dialogMessageId[1].equals(DATA_ZERO_ERROR)) {
                        msgKind = DialogConstants.MESSAGE_KIND_WARNING;
                    //故障管理ID:0001405 削除開始
                    // 閾値超過の場合
                    // CWK2-0067SI4 修正行
//                    } else if (dialogMessageId[0].equals(OVER_MAXCOUNT_INFO_MSG)) {
                    //} else if (dialogMessageId[1].equals(OVER_MAXCOUNT_INFO_MSG)) {
                    //    msgKind = DialogConstants.MESSAGE_KIND_QUESTION;
                    //故障管理ID:0001405 削除終了
                    // CWK2-0109SP 追加開始
                    // 画面閾値超過の場合
                    } else if (dialogMessageId[1].equals(OVER_DISPLIMITCOUNT_INFO_MSG)) {
                        msgKind = DialogConstants.MESSAGE_KIND_WARNING;
                    // CWK2-0109SP 追加終了
                    }
                    // 検索継続不可エラー
                    blnReturn = true;
                }
            // 東西OPCでエラー時
            } else if (dialogMessageId[0] != null && dialogMessageId[1] != null) {
                msgId = ALLAREA_ERROR_LOG;
                msg = MessageHandlerUtil.getMessage(
                        msgId,
                        new String[]{dialogMessageId[0],
                        dialogMessage[0],
                        dialogMessageId[1],
                        dialogMessage[1]});

                // 東西いずれか０件エラー時
                if (dialogMessageId[0].equals(DATA_ZERO_ERROR)
                        || dialogMessageId[1].equals(DATA_ZERO_ERROR)) {

                    msgKind = DialogConstants.MESSAGE_KIND_WARNING;
                    // 東西両方とも０件エラー時
                    if (dialogMessageId[0].equals(DATA_ZERO_ERROR)
                            && dialogMessageId[1].equals(DATA_ZERO_ERROR)) {
                        msgId = dialogMessageId[0];
                        msg = MessageHandlerUtil.getMessage(dialogMessageId[0]);
                    //故障管理ID:0001405 削除開始
                    // 東西いずれかが件数超過時
                    //} else if (dialogMessageId[0].equals(OVER_MAXCOUNT_INFO_MSG)
                    //            || dialogMessageId[1].equals(OVER_MAXCOUNT_INFO_MSG)) {
                    //    msgKind = DialogConstants.MESSAGE_KIND_QUESTION;
                    //    msgId = dialogMessageId[0];
                    //    msg = MessageHandlerUtil.getMessage(
                    //            OVER_MAXCOUNT_INFO_MSG, new String[] {String.valueOf(recAllCnt)});
                    //故障管理ID:0001405 削除終了
                    // CWK2-0109SP 追加開始
                    // 東西いずれかが画面件数超過時
                    } else if (dialogMessageId[0].equals(OVER_DISPLIMITCOUNT_INFO_MSG)
                                || dialogMessageId[1].equals(OVER_DISPLIMITCOUNT_INFO_MSG)) {
                        msgKind = DialogConstants.MESSAGE_KIND_WARNING;
                        msgId   = OVER_DISPLIMITCOUNT_INFO_MSG;
                        msg     = MessageHandlerUtil.getMessage(
                                OVER_DISPLIMITCOUNT_INFO_MSG, new String[] {String.valueOf(recAllCnt)});
                    // CWK2-0109SP 追加終了
                    }
                //故障管理ID:0001405 削除開始
                // 東西が件数超過の場合
                //} else if (dialogMessageId[0].equals(OVER_MAXCOUNT_INFO_MSG)
                //        || dialogMessageId[1].equals(OVER_MAXCOUNT_INFO_MSG)) {

                //    // 通常の件数ダイアログを表示
                //    msgKind = DialogConstants.MESSAGE_KIND_WARNING;

                //    // 東西両方とも件数超過時
                //    if (dialogMessageId[0].equals(OVER_MAXCOUNT_INFO_MSG)
                //            && dialogMessageId[1].equals(OVER_MAXCOUNT_INFO_MSG)) {
                //        msgKind = DialogConstants.MESSAGE_KIND_QUESTION;
                //        msgId = dialogMessageId[0];
                //        msg = MessageHandlerUtil.getMessage(
                //                OVER_MAXCOUNT_INFO_MSG, new String[] {String.valueOf(recAllCnt)});
                //    // 東西いずれかが画面件数超過時
                //    } else if (dialogMessageId[0].equals(OVER_DISPLIMITCOUNT_INFO_MSG)
                //            || dialogMessageId[1].equals(OVER_DISPLIMITCOUNT_INFO_MSG)) {
                //        msgKind = DialogConstants.MESSAGE_KIND_WARNING;
                //        msgId   = OVER_DISPLIMITCOUNT_INFO_MSG;
                //        msg     = MessageHandlerUtil.getMessage(
                //                OVER_DISPLIMITCOUNT_INFO_MSG, new String[] {String.valueOf(recAllCnt)});
                //    }
                //故障管理ID:0001405 削除終了
                // CWK2-0109SP 追加開始
                // 東西が画面表示件数超過時
                } else if (dialogMessageId[0].equals(OVER_DISPLIMITCOUNT_INFO_MSG)
                        || dialogMessageId[1].equals(OVER_DISPLIMITCOUNT_INFO_MSG)) {

                    // 通常の件数ダイアログを表示
                    msgKind = DialogConstants.MESSAGE_KIND_WARNING;

                    // 東西両方とも件数超過時
                    if (dialogMessageId[0].equals(OVER_DISPLIMITCOUNT_INFO_MSG)
                            && dialogMessageId[1].equals(OVER_DISPLIMITCOUNT_INFO_MSG)) {
                        msgKind = DialogConstants.MESSAGE_KIND_WARNING;
                        msgId   = OVER_DISPLIMITCOUNT_INFO_MSG;
                        msg     = MessageHandlerUtil.getMessage(
                                OVER_DISPLIMITCOUNT_INFO_MSG, new String[] {String.valueOf(recAllCnt)});
                    }
                // CWK2-0109SP 追加終了
                }

                // 検索継続不可エラー
                blnReturn = true;

            // 片OPCでエラー時
            } else if (dialogMessageId[0] != null) {

                if (opcSbtCd[0] == OpsSbtCdConstants.EAST) {
                    msgId = EAST_ERROR_LOG;
                } else if (opcSbtCd[0] == OpsSbtCdConstants.WEST) {
                    msgId = WEST_ERROR_LOG;
                }
                msgKind = DialogConstants.MESSAGE_KIND_WARNING;
                btnKind = DialogConstants.BUTTON_KIND_OK;
                msg = MessageHandlerUtil.getMessage(
                        msgId,
                        new String[]{dialogMessageId[0],
                        dialogMessage[0]});

                // ０件エラー時
                if (dialogMessageId[0].equals(DATA_ZERO_ERROR)) {
                    msgId = null;
                    msg = null;
                    // 検索継続不可エラー
                    blnReturn = false;
                //故障管理ID:0001405 削除開始
                // 件数超過時
                //} else if (dialogMessageId[0].equals(OVER_MAXCOUNT_INFO_MSG)) {
                //    msgKind = DialogConstants.MESSAGE_KIND_QUESTION;
                //    msgId = dialogMessageId[0];
                //    msg = MessageHandlerUtil.getMessage(
                //            OVER_MAXCOUNT_INFO_MSG, new String[] {String.valueOf(recAllCnt)});
                //    // 検索継続不可エラー
                //    blnReturn = true;
                //故障管理ID:0001405 削除終了
                // CWK2-0109SP 追加開始
                // 画面表示件数超過時
                } else if (dialogMessageId[0].equals(OVER_DISPLIMITCOUNT_INFO_MSG)) {
                    msgKind = DialogConstants.MESSAGE_KIND_WARNING;
                    msgId   = OVER_DISPLIMITCOUNT_INFO_MSG;
                    msg     = MessageHandlerUtil.getMessage(
                                OVER_DISPLIMITCOUNT_INFO_MSG, new String[] {String.valueOf(recAllCnt)});
                    blnReturn = true;
                // CWK2-0109SP 追加終了
                } else {
                    // 検索継続不可エラー
                    blnReturn = true;
                }

            // 片OPCでエラー時
            } else if (dialogMessageId[1] != null) {

                if (opcSbtCd[1] == OpsSbtCdConstants.EAST) {
                    msgId = EAST_ERROR_LOG;
                } else if (opcSbtCd[1] == OpsSbtCdConstants.WEST) {
                    msgId = WEST_ERROR_LOG;
                }

                msgKind = DialogConstants.MESSAGE_KIND_WARNING;
                btnKind = DialogConstants.BUTTON_KIND_OK;
                msg = MessageHandlerUtil.getMessage(
                        msgId,
                        new String[]{dialogMessageId[1],
                        dialogMessage[1]});

                // ０件エラー時
                if (dialogMessageId[1].equals(DATA_ZERO_ERROR)) {
                    msgId = null;
                    msg = null;
                    // 検索継続不可エラー
                    blnReturn = false;
                //故障管理ID:0001405 削除開始
                // 件数超過時
                //} else if (dialogMessageId[1].equals(OVER_MAXCOUNT_INFO_MSG)) {
                //    msgKind = DialogConstants.MESSAGE_KIND_QUESTION;
                //    msgId = dialogMessageId[1];
                //    msg = MessageHandlerUtil.getMessage(
                //            OVER_MAXCOUNT_INFO_MSG, new String[] {String.valueOf(recAllCnt)});
                //    // 検索継続不可エラー
                //    blnReturn = true;
                //故障管理ID:0001405 削除終了
                // CWK2-0109SP 追加開始
                // 画面表示件数超過時
                } else if (dialogMessageId[1].equals(OVER_DISPLIMITCOUNT_INFO_MSG)) {
                    msgKind = DialogConstants.MESSAGE_KIND_WARNING;
                    msgId   = OVER_DISPLIMITCOUNT_INFO_MSG;
                    msg     = MessageHandlerUtil.getMessage(
                                OVER_DISPLIMITCOUNT_INFO_MSG, new String[] {String.valueOf(recAllCnt)});
                    blnReturn = true;
                // CWK2-0109SP 追加終了
                } else {
                    // 検索継続不可エラー
                    blnReturn = true;
                }
            }
        }
        return blnReturn;
    }

    /**
     * <p>[概 要] 接続できないOPCへの接続をしない制御を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param reqBO リクエスト情報
     */
    private void unAccessErrorOpc(AbstractCsMessage[] reqBO) {

        // 通常の検索時の場合
        if (ewCount >= 1) {
            if (dialogMessageId[0] != null) {
                if (((EventHistorySrchReqBO)reqBO[0]).getSrchKbn() == EventHistorySrchReqBO.SEARCH_KBN_COUNT) {
                    reqBO[0] = null;
                }
            }
        }
        if (ewCount == 2) {
            if (dialogMessageId[1] != null) {
                if (((EventHistorySrchReqBO)reqBO[1]).getSrchKbn() == EventHistorySrchReqBO.SEARCH_KBN_COUNT) {
                    reqBO[1] = null;
                }
            }
        }
    }

    /**
     * <p>[概 要] 処理区分に検索実行の設定を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param reqBO リクエスト情報
     */
    private void serchParamSet(AbstractCsMessage[] reqBO) {

        if (ewCount >= 1) {
            if (reqBO[0] != null) {
                ((EventHistorySrchReqBO)reqBO[0]).setSrchKbn(EventHistorySrchReqBO.SEARCH_KBN_DETAIL);
                //故障管理ID:0001405 追加開始
                ((EventHistorySrchReqBO)reqBO[0]).setCountDataMax(recMax[0]);
                //故障管理ID:0001405 追加終了
            }
        }
        if (ewCount == 2) {
            if (reqBO[1] != null) {
                ((EventHistorySrchReqBO)reqBO[1]).setSrchKbn(EventHistorySrchReqBO.SEARCH_KBN_DETAIL);
                //故障管理ID:0001405 追加開始
                ((EventHistorySrchReqBO)reqBO[1]).setCountDataMax(recMax[1]);
                //故障管理ID:0001405 追加終了
            }
        }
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
        // 故障管理ID:0001405 削除開始 
        // イベント履歴用のダイアログが存在する場合
        //} else if (evntdialog != null) {
        //    // イベント履歴用のダイアログを表示
        //    evntdialog.showDialog();
        // 故障管理ID:0001405 削除終了
        } else {
            // CWK2-0067SI4 修正開始
//          int ikbn = 0;
//          if (requestArray[0] != null) {
//              ikbn = ((EventHistorySrchReqBO) requestArray[0]).getSyoriKbn();
//          } else if (requestArray[1] != null) {
//              ikbn = ((EventHistorySrchReqBO) requestArray[1]).getSyoriKbn();
//          }
//          if (!blnReturn && ikbn == EventHistorySrchReqBO.SYORI_JIKKO) {
//              // 親画面を使用不可にします。
//              this.getParentFrame().toBack();
//              this.getParentFrame().setEnabled(false);
//          }

            // 一覧画面に遷移可能な場合
            if (((EventHistorySrchCL) this.getParentFrame()).getTransListFlg()) {
                // 親画面を使用不可にします。
                this.getParentFrame().setEnabled(false);
            }
            // CWK2-0067SI4 修正終了
        }
    }
}

/*
 * $Log: EventHistorySrchExecThread.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */