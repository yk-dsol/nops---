package jp.co.ntt_f.ops.client.operation.equipinfoget.opestatinfodisp.opestatinfodisp;

import javax.swing.SwingUtilities;
import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
import jp.co.ntt_f.ops.base.util.log.ErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.FatalErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.client.base.control.AbstractEventThread;
import jp.co.ntt_f.ops.client.base.control.ClientCommonInfo;
import jp.co.ntt_f.ops.client.base.exception.ClientTimeoutException;
import jp.co.ntt_f.ops.client.base.exception.ConnectException;
import jp.co.ntt_f.ops.client.base.net.CommunicationClient;
import jp.co.ntt_f.ops.client.base.util.ClientUtil;
import jp.co.ntt_f.ops.common.constants.HWebFlgConstants;
import jp.co.ntt_f.ops.message.cs.equipinfoget.opestatinfodisp.opestatinfodisp.AbstractOpeStatInfoDispRequestMsgBO;
import jp.co.ntt_f.ops.message.cs.equipinfoget.opestatinfodisp.opestatinfodisp.OpeStatGroupIdGetReqCSMsgBO;
import jp.co.ntt_f.ops.message.cs.equipinfoget.opestatinfodisp.opestatinfodisp.OpeStatGroupIdGetReplyCSMsgBO;
import jp.co.ntt_f.ops.message.cs.equipinfoget.opestatinfodisp.opestatinfodisp.OpeStatInfoGetStartReqCSMsgBO;
import jp.co.ntt_f.ops.message.cs.equipinfoget.opestatinfodisp.opestatinfodisp.OpeStatInfoGetStartReplyCSMsgBO;
import jp.co.ntt_f.ops.message.cs.equipinfoget.opestatinfodisp.opestatinfodisp.OpeStatInfoGetEndReqCSMsgBO;
import jp.co.ntt_f.ops.message.cs.equipinfoget.opestatinfodisp.opestatinfodisp.OpeStatInfoGetEndReplyCSMsgBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;


/**
 * <p>[概 要] 運転状態情報項目変更処理を非同期で行う為のスレッドです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, JClass 6.3</p>
 * <p>[履 歴] 2005/11/18 CWK2-0078PT 対応。
 *            2006/04/10 伊藤 正顕 CWK2-0009 SP 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 鎌田 佳代子
 * @author 2006/04/10 伊藤 正顕 CWK2-0009 SP 故障対応
 */
public final class OpeStatInfoItemChgCtrlEventThread extends AbstractEventThread {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: OpeStatInfoItemChgCtrlEventThread.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * デバッグログを出力するための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
                    .getMessageHandlingHelper(OpeStatInfoItemChgCtrlEventThread.class);

    /**
     * 接続の取得に失敗した場合のメッセージＩＤです。
     */
    private static final String MESSAGE_ID_CONNECT_EXCEPTION = "CZ00103";

    /**
     * 接続時タイムアウトの場合のメッセージＩＤです。
     */
    private static final String MESSAGE_ID_CONNECT_TIMEOUT = "CZ00104";

    /**
     * 処理例外の場合のメッセージＩＤです。
     */
    private static final String MESSAGE_ID_EXCEPTION = "CZ00102";

    /**
     * 処理中メッセージＩＤです。
     */
    private static final String MESSAGE_ID_PROCESS = "CZ00107";

    /**
     * メッセージに埋め込む値です。
     */
    private static final String[] MESSAGE_VALUES = {"端末", "業務サーバ"};

    /**
     * 接続の取得に失敗した場合のログ出力用メッセージＩＤです。
     */
    private static final String LOG_MESSAGE_ID_CONNECT_EXCEPTION = "LZ00102";

    /**
     * 接続時タイムアウトの場合のログ出力用メッセージＩＤです。
     */
    private static final String LOG_MESSAGE_ID_CONNECT_TIMEOUT = "LZ00103";

    /**
     * 処理例外の場合のログ出力用メッセージＩＤです。
     */
    private static final String LOG_MESSAGE_ID_EXCEPTION = "LZ00104";

    /**
     * ログ出力メッセージに埋め込む値です。
     */
    private static final String[] LOG_MESSAGE_VALUES = {"端末～業務サーバ"};

    /**
     * 運転状態情報表示画面です。
     */
    private OpeStatInfoDispCL frameCL;


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newframeCL 運転状態情報表示画面
     */
    public OpeStatInfoItemChgCtrlEventThread(OpeStatInfoDispCL newframeCL) {

        super(newframeCL);
        this.frameCL = newframeCL;
    }


    /**
     * <p>[概 要] 初期処理を実行します。</p>
     * <p>[詳 細] 処理中メッセージを表示します。</p>
     * <p>[備 考] 特にありません。</p>
     */
    protected void initialize() {

        this.frameCL.setEnabledComponent(false);

        // メッセージを取得
        String message = MessageHandlerUtil.getMessage(MESSAGE_ID_PROCESS);
        // メッセージパネルへメッセージを設定
        this.frameCL.setMessage(message);

    }


    /**
     * <p>[概 要] イベント前処理を実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    protected void preAction() {

    }


    /**
     * <p>[概 要] イベント処理を実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    protected void action() {

        try {

            this.requestOpeStatInfoGetEnd();

        } catch (ClientTimeoutException e) {
            // タイムアウトの発生

            // システム異常ログを出力
            ErrorLogHelper logHelper = new ErrorLogHelper();
            logHelper.setExecutorName(OpeStatInfoDispCL.FUNCTION_NAME);
            logHelper.setUserId((ClientCommonInfo.getInstance()).getUserId());
            logHelper.setMessageId(LOG_MESSAGE_ID_CONNECT_TIMEOUT);
            logHelper.setMessageValues(LOG_MESSAGE_VALUES);
            logHelper.setException(e);
            logHelper.writeLog();

            // メッセージを取得
            String message = MessageHandlerUtil.getMessage(
                            MESSAGE_ID_CONNECT_TIMEOUT, MESSAGE_VALUES);

            // メッセージパネルへメッセージを設定
            this.frameCL.setMessage(message);

        } catch (ConnectException e) {
            // 通信異常の発生

            // システム異常ログを出力
            ErrorLogHelper logHelper = new ErrorLogHelper();
            logHelper.setExecutorName(OpeStatInfoDispCL.FUNCTION_NAME);
            logHelper.setUserId((ClientCommonInfo.getInstance()).getUserId());
            logHelper.setMessageId(LOG_MESSAGE_ID_CONNECT_EXCEPTION);
            logHelper.setMessageValues(LOG_MESSAGE_VALUES);
            logHelper.setException(e);
            logHelper.writeLog();

            // メッセージを取得
            String message = MessageHandlerUtil.getMessage(
                            MESSAGE_ID_CONNECT_EXCEPTION, MESSAGE_VALUES);

            // メッセージパネルへメッセージを設定
            this.frameCL.setMessage(message);

        } catch (Exception e) {
            // 上記以外の異常が発生

            // システム異常ログを出力
            FatalErrorLogHelper logHelper = new FatalErrorLogHelper();
            logHelper.setExecutorName(OpeStatInfoDispCL.FUNCTION_NAME);
            logHelper.setUserId((ClientCommonInfo.getInstance()).getUserId());
            logHelper.setMessageId(LOG_MESSAGE_ID_EXCEPTION);
            logHelper.setException(e);
            logHelper.writeLog();

            // メッセージを取得
            String message = MessageHandlerUtil.getMessage(
                            MESSAGE_ID_EXCEPTION, null);

            // メッセージパネルへメッセージを設定
            this.frameCL.setMessage(message);

        }
    }


    /**
     * <p>[概 要] 終了前処理を実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    protected void preTerminate() {

    }


    /**
     * <p>[概 要] 終了処理を実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    protected void terminate() {

        this.frameCL.setEnabledComponent(true);
    }


    /**
     * <p>[概 要] 運転状態情報取得終了処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 結果
     * @throws ClientTimeoutException 応答タイムアウトの場合
     * @throws ConnectException 接続例外の場合
     */
    private boolean requestOpeStatInfoGetEnd()
                    throws ClientTimeoutException, ConnectException {

        // 運転状態情報取得終了要求CS間電文を生成
        OpeStatInfoGetEndReqCSMsgBO requestMessage = new OpeStatInfoGetEndReqCSMsgBO();

        // メッセージＩＤを設定
        requestMessage.setMessageId(OpeStatInfoGetEndReqCSMsgBO.MESSAGE_ID);

        // 運転状態情報表示画面受取パラメータ
        OpeStatInfoCP cp = frameCL.getOpeStatInfoCP();

        // 東西ＯＰＣ識別ＣＤを設定
        requestMessage.setOpcSbtCd(cp.getOpcSbtCd());

        // 送信元機能ＩＤを設定
        requestMessage.setSenderFunctionId(OpeStatInfoDispCL.FUNCTION_ID);

        // 送信元機能名を設定
        requestMessage.setSenderFunctionName(OpeStatInfoDispCL.FUNCTION_NAME);

        // デシジョンポイントの分岐を設定
        requestMessage.setDesisionType(AbstractOpeStatInfoDispRequestMsgBO.DESISION_TYPE_P_2);

        // 運転状態グループＩＤを設定
        requestMessage.setUntngId(frameCL.getUntngId());

        // 要求管理ＩＤを設定
        requestMessage.setYoukyukId(frameCL.getYoukyukId());

        if (MHH.isDebug()) {
            MHH.debug("運転状態情報取得終了要求CS間電文 [" + requestMessage.toString() + "]");
        }

        // 非常駐パスの同期処理
        ICsMessage csMessage = CommunicationClient.getInstance()
                        .sendReceiveByTempraryPath(requestMessage);

        // 運転状態情報取得終了応答CS間電文を取得
        final OpeStatInfoGetEndReplyCSMsgBO rsltMessage = (OpeStatInfoGetEndReplyCSMsgBO) csMessage;

        // メッセージIDを判定
        if (rsltMessage.getMessageId().equals(
                OpeStatInfoGetEndReqCSMsgBO.MESSAGE_ID)) {

            MHH.debug("運転状態情報取得終了処理結果 [" + rsltMessage.getProcessResult() + "]");

            // タイマーを停止
            frameCL.resetOpeStatInfoRedispCtrlTimerTask();

            // 運転状態グループＩＤ取得処理
            return requestOpeStatGroupIdGet();

        } else {
            throw new ConnectException("no such message id ["
                            + rsltMessage.getMessageId() + "]");
        }
    }


    /**
     * <p>[概 要] 運転状態グループＩＤ取得処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 結果
     * @throws ClientTimeoutException 応答タイムアウトの場合
     * @throws ConnectException 接続例外の場合
     */
    private boolean requestOpeStatGroupIdGet()
                    throws ClientTimeoutException, ConnectException {

        // 運転状態グループＩＤ取得要求CS間電文を生成
        OpeStatGroupIdGetReqCSMsgBO requestMessage = new OpeStatGroupIdGetReqCSMsgBO();

        // メッセージＩＤを設定
        requestMessage.setMessageId(OpeStatGroupIdGetReqCSMsgBO.MESSAGE_ID);

        // 運転状態情報表示画面受取パラメータ
        OpeStatInfoCP cp = frameCL.getOpeStatInfoCP();

        // 東西ＯＰＣ識別ＣＤを設定
        requestMessage.setOpcSbtCd(cp.getOpcSbtCd());

        // 送信元機能ＩＤを設定
        requestMessage.setSenderFunctionId(OpeStatInfoDispCL.FUNCTION_ID);

        // 送信元機能名を設定
        requestMessage.setSenderFunctionName(OpeStatInfoDispCL.FUNCTION_NAME);

        // デシジョンポイントの分岐を設定
        requestMessage.setDesisionType(AbstractOpeStatInfoDispRequestMsgBO.DESISION_TYPE_P_2);

        // 画面ＩＤを設定
        requestMessage.setGamenId(OpeStatInfoDispCL.FUNCTION_ID + ClientUtil.getSequence());

        // 保守Ｗｅｂ識別フラグを設定
        requestMessage.setHwebFlg(HWebFlgConstants.FLAG_OFF);

        // 処理番号を設定
        requestMessage.setShoriNo(frameCL.getSelectedComboBoxItem()
                .getOpeStatInfoItem().getShoriNo());

        // 監視装置ＩＤを設定
        requestMessage.setSotiId(cp.getSotiId());

        //CWK2-0009SP 追加開始
        // 上限値チェック要否フラグを設定
        requestMessage.setLimitCheckFlg(false);
        //CWK2-0009SP 追加終了

        if (MHH.isDebug()) {
            MHH.debug("運転状態グループＩＤ取得要求CS間電文 [" + requestMessage.toString() + "]");
        }

        // 接続
        // 常駐パスの接続(商用及びサーバ接続中は使用しない)

        // 非常駐パスの同期処理
        ICsMessage csMessage = CommunicationClient.getInstance()
                        .sendReceiveByTempraryPath(requestMessage);

        // 運転状態グループＩＤ取得応答CS間電文を取得
        final OpeStatGroupIdGetReplyCSMsgBO rsltMessage
                    = (OpeStatGroupIdGetReplyCSMsgBO) csMessage;

        // メッセージIDを判定
        if (rsltMessage.getMessageId().equals(
                OpeStatGroupIdGetReqCSMsgBO.MESSAGE_ID)) {

            if (rsltMessage.isProcessResultNormal()) {
                // 結果が正常のとき

                // 運転状態グループＩＤを設定
                frameCL.setUntngId(rsltMessage.getUntngId());

                // 要求管理ＩＤを設定
                frameCL.setYoukyukId(rsltMessage.getYoukyukId());

                // 運転状態情報取得開始処理
                return requestOpeStatInfoGetStart(rsltMessage.getUntngId());

            } else {
                // 結果が正常以外のとき
                MHH.debug("運転状態グループＩＤ取得結果が正常以外です");

                SwingUtilities.invokeLater(new Runnable() {
                    public void run() {
                        // 画面に反映
                        frameCL.updateOpeStatInfoDisp(false, 1, rsltMessage.getDialogMessage());
                    }
                });

                return false;
            }
        } else {
            throw new ConnectException("no such message id ["
                            + rsltMessage.getMessageId() + "]");
        }
    }


    /**
     * <p>[概 要] 運転状態情報取得開始処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param  newUntngId 運転状態グループＩＤ
     * @return 結果
     * @throws ClientTimeoutException 応答タイムアウトの場合
     * @throws ConnectException 接続例外の場合
     */
    private boolean requestOpeStatInfoGetStart(long newUntngId)
                    throws ClientTimeoutException, ConnectException {

        // 運転状態情報取得開始要求CS間電文を生成
        OpeStatInfoGetStartReqCSMsgBO requestMessage = new OpeStatInfoGetStartReqCSMsgBO();

        // メッセージＩＤを設定
        requestMessage.setMessageId(OpeStatInfoGetStartReqCSMsgBO.MESSAGE_ID);

        // 運転状態情報表示画面受取パラメータ
        OpeStatInfoCP cp = frameCL.getOpeStatInfoCP();

        // 東西ＯＰＣ識別ＣＤを設定
        requestMessage.setOpcSbtCd(cp.getOpcSbtCd());

        // 送信元機能ＩＤを設定
        requestMessage.setSenderFunctionId(OpeStatInfoDispCL.FUNCTION_ID);

        // 送信元機能名を設定
        requestMessage.setSenderFunctionName(OpeStatInfoDispCL.FUNCTION_NAME);

        // デシジョンポイントの分岐を設定
        requestMessage.setDesisionType(AbstractOpeStatInfoDispRequestMsgBO.DESISION_TYPE_P_2);

        // 運転状態グループＩＤを設定
        requestMessage.setUntngId(newUntngId);

        // 監視装置ＩＤを設定
        requestMessage.setSotiId(cp.getSotiId());

        if (MHH.isDebug()) {
            MHH.debug("運転状態情報取得開始要求CS間電文 [" + requestMessage.toString() + "]");
        }

        // 接続
        // 常駐パスの接続(商用及びサーバ接続中は使用しない)

        // 非常駐パスの同期処理
        ICsMessage csMessage = CommunicationClient.getInstance()
                        .sendReceiveByTempraryPath(requestMessage);

        // 運転状態情報取得開始応答CS間電文を取得
        final OpeStatInfoGetStartReplyCSMsgBO rsltMessage
                    = (OpeStatInfoGetStartReplyCSMsgBO) csMessage;

        // メッセージIDを判定
        if (rsltMessage.getMessageId().equals(
                OpeStatInfoGetStartReqCSMsgBO.MESSAGE_ID)) {

            MHH.debug("運転状態情報取得開始結果 [" + rsltMessage.getProcessResult() + "]");

            // 結果が正常でも異常でも画面に反映
            SwingUtilities.invokeLater(new Runnable() {
                public void run() {
                    // 画面に反映
                    frameCL.updateOpeStatInfoDisp(
                            rsltMessage.isProcessResultNormal(), 1, rsltMessage.getDialogMessage());
                }
            });

            return true;
        } else {
            throw new ConnectException("no such message id ["
                            + rsltMessage.getMessageId() + "]");
        }
    }

}


/*
 * $Log: OpeStatInfoItemChgCtrlEventThread.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */