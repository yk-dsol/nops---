package jp.co.ntt_f.ops.client.operation.equipinfoget.regintmeasdisp.regintmeasdisp;

import javax.swing.SwingUtilities;
import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
import jp.co.ntt_f.ops.base.util.log.ErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.client.base.control.ClientCommonInfo;
import jp.co.ntt_f.ops.client.base.exception.ClientTimeoutException;
import jp.co.ntt_f.ops.client.base.exception.ConnectException;
import jp.co.ntt_f.ops.client.base.net.CommunicationClient;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.message.cs.equipinfoget.regintmeasdisp.regintmeasdisp.AbstractRegIntMeasDispReqMsgBO;
import jp.co.ntt_f.ops.message.cs.equipinfoget.regintmeasdisp.regintmeasdisp.ScrInitInfoGetOtherReplyMsgBO;
import jp.co.ntt_f.ops.message.cs.equipinfoget.regintmeasdisp.regintmeasdisp.ScrInitInfoGetOtherReqMsgBO;
import jp.co.ntt_f.ops.message.cs.equipinfoget.regintmeasdisp.regintmeasdisp.SrchButtonPushReplyMsgBO;
import jp.co.ntt_f.ops.message.cs.equipinfoget.regintmeasdisp.regintmeasdisp.SrchButtonPushReqMsgBO;
import jp.co.ntt_f.ops.message.cs.equipinfoget.regintmeasdisp.regintmeasdisp.SystemNumInfoBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] システム番号取得処理です。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, JClass 6.3</p>
 * <p>[履 歴] CWK2-0126PT 対応により追加。</p>
 * <p>Copyright(c) 2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2006/03/23 伊藤 正顕 初版
 */
public class SystemNumGetEventThread extends Thread {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SystemNumGetEventThread.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil.getMessageHandlingHelper(SystemNumGetEventThread.class);

    /**
     * 設備管理からデータ取得エラーの場合のメッセージＩＤです。
     */
    private static final String MESSAGE_ID_DATAGET_ERROR = "CC01012";

    /**
     * 接続異常の場合のメッセージＩＤです。
     */
    private static final String MESSAGE_ID_CONNECT_EXCEPTION = "CZ00103";

    /**
     * タイムアウトの場合のメッセージＩＤです。
     */
    private static final String MESSAGE_ID_CONNECT_TIMEOUT = "CZ00104";

    /**
     * タイムアウト、接続異常の時にメッセージに付与するパラメータです。
     */
    private static final String[] MESSAGE_PARAM = {"端末", "業務サーバ"};

    /**
     * 定間隔計測表示画面です。
     */
    private RegIntMeasDispCL regIntMeasDispCL = null;

    /**
     * ディシジョンタイプです。
     */
    private int desisionType = NullValueConstants.INT_NULL;

    /**
     * 検索処理実行時タイムスタンプです。
     */
    private long srchTimestamp = NullValueConstants.INT_NULL;

    /**
     * ビルIDです。
     */
    private String billId = null;

    /**
     * 監視装置IDです。
     */
    private String[] sotiId = null;

    /**
     * 東西OPC識別CDです。
     */
    private int opssbtCd = NullValueConstants.INT_NULL;


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newRegIntMeasDispCL 定間隔計測表示画面
     * @param newDesisionType ディシジョンタイプ
     * @param newSrchTimestamp 検索処理実行時タイムスタンプ
     * @param newBillId ビルID
     * @param newOpssbtCd 東西OPC識別CD
     */
    protected SystemNumGetEventThread(
            RegIntMeasDispCL newRegIntMeasDispCL, int newDesisionType,
            long newSrchTimestamp, String newBillId, int newOpssbtCd) {

        this.regIntMeasDispCL = newRegIntMeasDispCL;
        this.desisionType = newDesisionType;
        this.srchTimestamp = newSrchTimestamp;
        this.billId = newBillId;
        this.opssbtCd = newOpssbtCd;
    }


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newRegIntMeasDispCL 定間隔計測表示画面
     * @param newDesisionType ディシジョンタイプ
     * @param newSrchTimestamp 検索処理実行時タイムスタンプ
     * @param newSotiId 監視装置ID
     * @param newOpssbtCd 東西OPC識別CD
     */
    protected SystemNumGetEventThread(
            RegIntMeasDispCL newRegIntMeasDispCL, int newDesisionType,
            long newSrchTimestamp, String[] newSotiId, int newOpssbtCd) {

        this.regIntMeasDispCL = newRegIntMeasDispCL;
        this.desisionType = newDesisionType;
        this.srchTimestamp = newSrchTimestamp;
        this.sotiId = newSotiId;
        this.opssbtCd = newOpssbtCd;
    }


    /**
     * <p>[概 要] スレッド処理を実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public final void run() {

        try {

            if (desisionType == AbstractRegIntMeasDispReqMsgBO.DESISION_TYPE_P_2) {
                // 他画面起動の場合

                ScrInitInfoGetOtherReqMsgBO reqMsgBO = new ScrInitInfoGetOtherReqMsgBO();
                // 電文ＩＤの設定
                reqMsgBO.setMessageId(AbstractRegIntMeasDispReqMsgBO.MESSAGE_ID);
                // 送信元機能ＩＤの設定
                reqMsgBO.setSenderFunctionId(RegIntMeasDispCL.FUNCTION_ID);
                // 送信元機能名の設定
                reqMsgBO.setSenderFunctionName(RegIntMeasDispCL.FUNCTION_NAME);
                // 分岐タイプの設定
                reqMsgBO.setDesisionType(desisionType);
                // ビルIDの設定
                reqMsgBO.setBillId(billId);
                // 監視装置IDの設定
                reqMsgBO.setDivId(sotiId);
                // 東西識別の設定
                reqMsgBO.setOpcSbtCd(opssbtCd);
                // システム番号取得処理フラグの設定
                reqMsgBO.setSystemNumGetFlg(true);

                if (MHH.isDebug()) {
                    MHH.debug(String.valueOf(reqMsgBO));
                }
                // 非常中パスの同期処理
                ICsMessage csMessage = CommunicationClient.getInstance()
                    .sendReceiveByTempraryPath(reqMsgBO);
                if (MHH.isDebug()) {
                    MHH.debug(String.valueOf(csMessage));
                }

                // メッセージIDを判定
                if (AbstractRegIntMeasDispReqMsgBO.MESSAGE_ID.equals(csMessage.getMessageId())) {

                    // 応答電文を取得
                    final ScrInitInfoGetOtherReplyMsgBO scrInitInfoGetOtherReplyMsgBO
                        = (ScrInitInfoGetOtherReplyMsgBO) csMessage;
                    // メッセージＩＤの設定
                    if (scrInitInfoGetOtherReplyMsgBO.isProcessResultNormal()) {
                        // 結果が正常のとき

                        SwingUtilities.invokeLater(new Runnable() {

                            public void run() {

                                // システム番号情報
                                SystemNumInfoBO[] systemNumInfoBO = scrInitInfoGetOtherReplyMsgBO
                                    .getSystemNumInfoBO();

                                // 画面システム番号コンボボックスの更新とシステム番号情報の設定
                                boolean updateFlg = regIntMeasDispCL.updateComboBox(systemNumInfoBO, srchTimestamp);

                                // フィルタ条件項目の活性化制御
                                if (updateFlg) {
                                    regIntMeasDispCL.setEnabledSystemNum(true);
                                }
                            }
                        });
                    } else {
                        // 結果が正常以外のとき

                        if (srchTimestamp == regIntMeasDispCL.getSrchTimestamp()) {
                            // ビルの変更が行われていない場合
                            if (regIntMeasDispCL.getMessageText() == null) {
                                // メッセージを出力
                                regIntMeasDispCL.setMessageText(scrInitInfoGetOtherReplyMsgBO.getDialogMessage());
                            }
                        }
                    }
                } else {
                    throw new ConnectException("no such message id ["
                        + csMessage.getMessageId() + "]");
                }
            } else {
                // ビル検索ボタン押下、入力履歴ボタン押下、バーコード番号ボタン押下起動の場合

                SrchButtonPushReqMsgBO reqMsgBO = new SrchButtonPushReqMsgBO();
                // 電文ＩＤの設定
                reqMsgBO.setMessageId(AbstractRegIntMeasDispReqMsgBO.MESSAGE_ID);
                // 送信元機能ＩＤの設定
                reqMsgBO.setSenderFunctionId(RegIntMeasDispCL.FUNCTION_ID);
                // 送信元機能名の設定
                reqMsgBO.setSenderFunctionName(RegIntMeasDispCL.FUNCTION_NAME);
                // 分岐タイプの設定
                reqMsgBO.setDesisionType(desisionType);
                // ビルIDの設定
                reqMsgBO.setBillId(billId);
                // 監視装置IDの設定
                reqMsgBO.setDivId(sotiId);
                // 東西識別の設定
                reqMsgBO.setOpcSbtCd(opssbtCd);
                // システム番号取得処理フラグの設定
                reqMsgBO.setSystemNumGetFlg(true);

                if (MHH.isDebug()) {
                    MHH.debug(String.valueOf(reqMsgBO));
                }
                // 非常中パスの同期処理
                ICsMessage csMessage = CommunicationClient.getInstance()
                    .sendReceiveByTempraryPath(reqMsgBO);
                if (MHH.isDebug()) {
                    MHH.debug(String.valueOf(csMessage));
                }

                // メッセージIDを判定
                if (AbstractRegIntMeasDispReqMsgBO.MESSAGE_ID.equals(csMessage.getMessageId())) {

                    // 応答電文を取得
                    final SrchButtonPushReplyMsgBO srchButtonPushReplyMsgBO = (SrchButtonPushReplyMsgBO) csMessage;
                    // メッセージＩＤの設定
                    if (srchButtonPushReplyMsgBO.isProcessResultNormal()) {
                        // 結果が正常のとき

                        SwingUtilities.invokeLater(new Runnable() {

                            public void run() {

                                // システム番号情報
                                SystemNumInfoBO[] systemNumInfoBO = srchButtonPushReplyMsgBO
                                    .getSystemNumInfoBO();

                                // 画面システム番号コンボボックスの更新とシステム番号情報の設定
                                boolean updateFlg = regIntMeasDispCL.updateComboBox(systemNumInfoBO, srchTimestamp);

                                // フィルタ条件項目の活性化制御
                                if (updateFlg) {
                                    regIntMeasDispCL.setEnabledSystemNum(true);
                                }
                            }
                        });
                    } else {
                        // 結果が正常以外のとき

                        if (srchTimestamp == regIntMeasDispCL.getSrchTimestamp()) {
                            // ビルの変更が行われていない場合
                            if (regIntMeasDispCL.getMessageText() == null) {
                                // メッセージを出力
                                regIntMeasDispCL.setMessageText(srchButtonPushReplyMsgBO.getDialogMessage());
                            }
                        }
                    }
                } else {
                    throw new ConnectException("no such message id ["
                        + csMessage.getMessageId() + "]");
                }
            }
        } catch (ClientTimeoutException e) {
            // タイムアウトの場合

            if (srchTimestamp == regIntMeasDispCL.getSrchTimestamp()) {

                if (regIntMeasDispCL.getMessageText() == null) {
                    // メッセージを出力
                    String message = MessageHandlerUtil.getMessage(MESSAGE_ID_DATAGET_ERROR);
                    regIntMeasDispCL.setMessageText(message);
                }

                // ログを出力
                ErrorLogHelper logHelper = new ErrorLogHelper();
                logHelper.setExecutorName(RegIntMeasDispCL.FUNCTION_NAME);
                logHelper.setUserId((ClientCommonInfo.getInstance()).getUserId());
                logHelper.setMessageId(MESSAGE_ID_CONNECT_TIMEOUT);
                logHelper.setMessageValues(MESSAGE_PARAM);
                logHelper.setException(e);
                logHelper.writeLog();
            }
        } catch (ConnectException e) {
            // 通信異常の場合

            if (srchTimestamp == regIntMeasDispCL.getSrchTimestamp()) {

                if (regIntMeasDispCL.getMessageText() == null) {
                    // メッセージを出力
                    String message = MessageHandlerUtil.getMessage(MESSAGE_ID_DATAGET_ERROR);
                    regIntMeasDispCL.setMessageText(message);
                }

                // ログを出力
                ErrorLogHelper logHelper = new ErrorLogHelper();
                logHelper.setExecutorName(RegIntMeasDispCL.FUNCTION_NAME);
                logHelper.setUserId((ClientCommonInfo.getInstance()).getUserId());
                logHelper.setMessageId(MESSAGE_ID_CONNECT_EXCEPTION);
                logHelper.setMessageValues(MESSAGE_PARAM);
                logHelper.setException(e);
                logHelper.writeLog();
            }
        }
    }
}

/*
 * $Log: SystemNumGetEventThread.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */