package jp.co.ntt_f.ops.client.operation.equipinfoget.opestatinfodisp.opestatinfodisp;

import java.util.TimerTask;
import javax.swing.SwingUtilities;
import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
import jp.co.ntt_f.ops.base.util.log.ErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.FatalErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.client.base.control.ClientCommonInfo;
import jp.co.ntt_f.ops.client.base.exception.ClientTimeoutException;
import jp.co.ntt_f.ops.client.base.exception.ConnectException;
import jp.co.ntt_f.ops.client.base.net.CommunicationClient;
import jp.co.ntt_f.ops.common.constants.KizokuFlgConstants;
import jp.co.ntt_f.ops.message.cs.equipinfoget.opestatinfodisp.opestatinfodisp.AbstractOpeStatInfoDispRequestMsgBO;
import jp.co.ntt_f.ops.message.cs.equipinfoget.opestatinfodisp.opestatinfodisp.OpeStatInfoGetReqMsgBO;
import jp.co.ntt_f.ops.message.cs.equipinfoget.opestatinfodisp.opestatinfodisp.OpeStatInfoGetReplyMsgBO;
import jp.co.ntt_f.ops.message.cs.equipinfoget.opestatinfodisp.opestatinfodisp.OpeStatInfoItemGetReqMsgBO;
import jp.co.ntt_f.ops.message.cs.equipinfoget.opestatinfodisp.opestatinfodisp.OpeStatInfoItemGetReplyMsgBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;


/**
 * <p>[概 要] 運転状態情報再表示処理をタイマー起動するタイマータスククラスです。</p>
 * <p>[詳 細] 運転状態取得間隔でタイマー起動します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, JClass 6.3</p>
 * <p>[履 歴] 2005/11/18 CWK2-0078PT 対応。
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 鎌田 佳代子
 */
public final class OpeStatInfoRedispCtrlTimerTask extends TimerTask {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: OpeStatInfoRedispCtrlTimerTask.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * デバッグログを出力するための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
                    .getMessageHandlingHelper(OpeStatInfoRedispCtrlTimerTask.class);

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
     * タイマー停止フラグです。
     */
    private boolean timerCancelFlag = false;

    /**
     * 処理種別です。
     */
    private int shoriSbt;


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newframeCL 運転状態情報表示画面
     */
    public OpeStatInfoRedispCtrlTimerTask(OpeStatInfoDispCL newframeCL) {

        this.frameCL = newframeCL;
    }


    /**
     * <p>[概 要] イベント処理を実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public final void run() {

        try {

            this.requestOpeStatInfoItemGet();

            if (timerCancelFlag) {
                // タイマーを停止
                frameCL.resetOpeStatInfoRedispCtrlTimerTask();
            }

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
     * <p>[概 要] 運転状態情報項目取得処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 結果
     * @throws ClientTimeoutException 応答タイムアウトの場合
     * @throws ConnectException 接続例外の場合
     */
    private boolean requestOpeStatInfoItemGet()
                    throws ClientTimeoutException, ConnectException {

        // 運転状態情報項目取得要求電文を生成
        OpeStatInfoItemGetReqMsgBO requestMessage = new OpeStatInfoItemGetReqMsgBO();

        // メッセージＩＤを設定
        requestMessage.setMessageId(OpeStatInfoItemGetReqMsgBO.MESSAGE_ID);

        // 運転状態情報表示画面受取パラメータ
        OpeStatInfoCP cp = frameCL.getOpeStatInfoCP();

        // 東西ＯＰＣ識別ＣＤを設定
        requestMessage.setOpcSbtCd(cp.getOpcSbtCd());

        // 送信元機能ＩＤを設定
        requestMessage.setSenderFunctionId(OpeStatInfoDispCL.FUNCTION_ID);

        // 送信元機能名を設定
        requestMessage.setSenderFunctionName(OpeStatInfoDispCL.FUNCTION_NAME);

        // デシジョンポイントの分岐を設定
        requestMessage.setDesisionType(AbstractOpeStatInfoDispRequestMsgBO.DESISION_TYPE_P_3);

        // 処理番号を設定
        requestMessage.setShoriNo(frameCL.getSelectedComboBoxItem()
                .getOpeStatInfoItem().getShoriNo());

        // 監視装置ＩＤを設定
        requestMessage.setSotiId(cp.getSotiId());

        if (MHH.isDebug()) {
            MHH.debug("運転状態情報項目取得要求電文 [" + requestMessage.toString() + "]");
        }

        // 接続
        // 常駐パスの接続(商用及びサーバ接続中は使用しない)

        // 非常駐パスの同期処理
        ICsMessage csMessage = CommunicationClient.getInstance()
                        .sendReceiveByTempraryPath(requestMessage);

        // 運転状態情報項目取得応答電文を取得
        final OpeStatInfoItemGetReplyMsgBO rsltMessage
                    = (OpeStatInfoItemGetReplyMsgBO) csMessage;

        // メッセージIDを判定
        if (rsltMessage.getMessageId().equals(
                OpeStatInfoItemGetReqMsgBO.MESSAGE_ID)) {

            // 運転状態情報項目を設定
            frameCL.setOpeStatInfoItem(rsltMessage.getProcessResult(),
                    rsltMessage.getBilEquipInfoSrchRsltBO(),
                    rsltMessage.getOpeStatInfoItemSrchRsltBO());

            if (rsltMessage.isProcessResultNormal()) {
                // 結果が正常のとき

                // 運転状態情報取得処理
                return requestOpeStatInfoGet();

            } else {
                // 結果が正常以外のとき
                MHH.debug("運転状態情報項目取得結果が正常以外です ["
                        + rsltMessage.getProcessResult() + "]");


                if (rsltMessage.isProcessResultError()) {
                    // 結果が異常のとき
                    shoriSbt = 2;

                } else if (rsltMessage.getProcessResult().equals(OpeStatInfoDispCL.RESULT_OUTAREA)) {
                    // 結果が監視エリア対象外のとき
                    shoriSbt = 3;

                } else {
                    // 結果が該当データなし、または運転状態情報項目該当なしのとき
                    shoriSbt = 0;
                }

                SwingUtilities.invokeLater(new Runnable() {
                    public void run() {
                        // 画面に反映
                        frameCL.updateOpeStatInfoDisp(false, shoriSbt, rsltMessage.getDialogMessage());
                    }
                });

                if (shoriSbt == 0 || shoriSbt == 3) {
                    // タイマーを停止
                    timerCancelFlag = true;
                }

                return false;
            }
        } else {
            throw new ConnectException("no such message id ["
                            + rsltMessage.getMessageId() + "]");
        }
    }


    /**
     * <p>[概 要] 運転状態情報取得処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 結果
     * @throws ClientTimeoutException 応答タイムアウトの場合
     * @throws ConnectException 接続例外の場合
     */
    private boolean requestOpeStatInfoGet()
                    throws ClientTimeoutException, ConnectException {

        // 運転状態情報取得要求電文を生成
        OpeStatInfoGetReqMsgBO requestMessage = new OpeStatInfoGetReqMsgBO();

        // メッセージＩＤを設定
        requestMessage.setMessageId(OpeStatInfoGetReqMsgBO.MESSAGE_ID);

        // 運転状態情報表示画面受取パラメータ
        OpeStatInfoCP cp = frameCL.getOpeStatInfoCP();

        // 東西ＯＰＣ識別ＣＤを設定
        requestMessage.setOpcSbtCd(cp.getOpcSbtCd());

        // 送信元機能ＩＤを設定
        requestMessage.setSenderFunctionId(OpeStatInfoDispCL.FUNCTION_ID);

        // 送信元機能名を設定
        requestMessage.setSenderFunctionName(OpeStatInfoDispCL.FUNCTION_NAME);

        // デシジョンポイントの分岐を設定
        requestMessage.setDesisionType(AbstractOpeStatInfoDispRequestMsgBO.DESISION_TYPE_P_3);

        // 運転状態グループＩＤを設定
        requestMessage.setUntngId(frameCL.getUntngId());

        // 監視装置ＩＤを設定
        requestMessage.setSotiId(cp.getSotiId());

        if (MHH.isDebug()) {
            MHH.debug("運転状態情報取得要求電文 [" + requestMessage.toString() + "]");
        }

        // 接続
        // 常駐パスの接続(商用及びサーバ接続中は使用しない)

        // 非常駐パスの同期処理
        ICsMessage csMessage = CommunicationClient.getInstance()
                        .sendReceiveByTempraryPath(requestMessage);

        // 運転状態情報取得応答電文を取得
        final OpeStatInfoGetReplyMsgBO rsltMessage
                    = (OpeStatInfoGetReplyMsgBO) csMessage;

        // メッセージIDを判定
        if (rsltMessage.getMessageId().equals(
                OpeStatInfoGetReqMsgBO.MESSAGE_ID)) {

            if (rsltMessage.isProcessResultNormal()) {
                // 結果が正常のとき

                if (rsltMessage.getKizokuFlg()
                        .equals(Integer.toString(KizokuFlgConstants.FLAG_ON))) {
                    // 継続フラグが"1"(継続あり)の場合

                    SwingUtilities.invokeLater(new Runnable() {
                        public void run() {
                            // 画面に反映
                            frameCL.updateOpeStatInfoDisp(true, 2, null);
                        }
                    });
                } else {
                    // 継続フラグが"0"(継続なし)の場合

                    frameCL.setOpeStatInfoSrchRslt(rsltMessage.getOpeStatInfoSrchRsltBO());
                    SwingUtilities.invokeLater(new Runnable() {
                        public void run() {
                            // 画面に反映
                            frameCL.updateOpeStatInfoDisp(true, 0, "");
                        }
                    });
                }

                return true;

            } else if ((OpeStatInfoDispCL.PROCESS_RESULT_PLURAL).equals(rsltMessage.getProcessResult())) {
                // 結果が運転情報複数採取中のとき
                MHH.debug("運転情報複数採取中です");

                frameCL.setOpeStatInfoSrchRslt(rsltMessage.getOpeStatInfoSrchRsltBO());
                SwingUtilities.invokeLater(new Runnable() {
                    public void run() {
                        // 画面に反映
                        frameCL.updateOpeStatInfoDisp(false, 0, rsltMessage.getDialogMessage());
                    }
                });

                return true;

            } else {
                // 結果が異常のとき
                MHH.debug("運転状態情報取得結果が異常です");

                SwingUtilities.invokeLater(new Runnable() {
                    public void run() {
                        // 画面に反映
                        frameCL.updateOpeStatInfoDisp(false, 2, rsltMessage.getDialogMessage());
                    }
                });

                return false;
            }
        } else {
            throw new ConnectException("no such message id ["
                            + rsltMessage.getMessageId() + "]");
        }
    }


}


/*
 * $Log: OpeStatInfoRedispCtrlTimerTask.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */