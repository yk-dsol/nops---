package jp.co.ntt_f.ops.client.monitoring.monitoring.manyalarmmasklist.manyalarmmasklist;

import java.sql.Timestamp;
import java.util.List;
import javax.swing.SwingUtilities;
import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;
import jp.co.ntt_f.ops.base.util.log.FatalErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.ErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.InformationLogHelper;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.client.base.control.AbstractEventThread;
import jp.co.ntt_f.ops.client.base.control.ClientCommonInfo;
import jp.co.ntt_f.ops.client.base.exception.ClientTimeoutException;
import jp.co.ntt_f.ops.client.base.exception.ConnectException;
import jp.co.ntt_f.ops.client.base.gui.AbstractFrame;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseDialog;
import jp.co.ntt_f.ops.client.base.net.CommunicationClient;
import jp.co.ntt_f.ops.message.cs.monitoring.manyalarmmasklist.manyalarmmasklist.ManyAlarmMaskListCancelReqMsgBO;
import jp.co.ntt_f.ops.message.cs.monitoring.manyalarmmasklist.manyalarmmasklist.ManyAlarmMaskListCancelRsltMsgBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.ntt_f.ops.client.common.constants.DialogConstants;
import jp.co.ntt_f.ops.common.constants.MonitoringProcessResultConstants;

/**
 * <p>[概 要] サーバへのデータ削除を非同期で行う為のスレッドです。</p>
 * <p>[詳 細] 多発警報マスク解除のためのデータをＤＢサーバへ送るためにＣＳ間通信を行います。</p>
 *            そのため、多発警報マスク一覧表示の画面とは別スレッドで動作します。</p>
 * <p>[備 考] スレッド（AbstractEventThread）クラスを継承していますので、AbstractEventThreadクラスも確認してください。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/08/23 CWK2-0083 FC2 対応。
 *            2007/05/18 CW22-0180 バグ修正。</p>
 * <p>Copyright(c) 2005,2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 橋本 浩一
 * @author 2006/08/23 鈴木 加奈 CWK2-0083 FC2 メッセージ変更
 * @author 2007/05/18 山田 直樹 CW22-0180 バグ修正。
 */
public class ManyAlarmMaskListCancelEventThread extends AbstractEventThread {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: ManyAlarmMaskListCancelEventThread.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "多発警報マスク解除";

    /**
     * システムエラーの場合に場合に出力する異常ダイアログのメッセージＩＤです。
     */
    private static final String SYSTEM_ERROR_DIALOG = "CZ00102";

    /**
     * 接続の取得に失敗した場合に出力するダイアログのメッセージＩＤです。
     */
    private static final String CONNECTION_ERROR_DIALOG = "CZ00103";

    /**
     * 接続時タイムアウトの場合に出力するダイアログのメッセージＩＤです。
     */
    private static final String TIMEOUT_ERROR_DIALOG = "CZ00104";

    /**
     * 接続の取得に失敗した場合に出力する異常ログのメッセージＩＤです。
     */
    private static final String CONNECTION_ERROR_LOG = "LZ00102";

    /**
     * 接続時タイムアウトの場合に出力する異常ログのメッセージＩＤです。
     */
    private static final String TIMEOUT_ERROR_LOG = "LZ00103";

    /**
     * システムエラーの場合に出力する異常ログのメッセージＩＤです。
     */
    private static final String SYSTEM_ERROR_LOG = "LZ00104";

    /**
     * ログ用のエラーメッセージＩＤ（マスク解除は既にされている状態）です。
     */
    // CWK2-0083 FC2 修正行
    //private static final String MASK_NO_DATA_FOUND_LOG = "CA01006";
    private static final String MASK_NO_DATA_FOUND_LOG = "LA01006";

    /**
     * ログ用のエラーメッセージＩＤ（激甚状態）です。
     */
    // CWK2-0083 FC2 修正行
    //private static final String OPC_SVRE_FLAG_LOG = "CA01007";
    private static final String OPC_SVRE_FLAG_LOG = "LA01007";

    /**
     * 呼び出し元画面です。
     */
    private AbstractFrame frame = null;

    /**
     * 結果電文です。
     */
    private ManyAlarmMaskListCancelRsltMsgBO csMessage = null;

    /**
     * メッセージＩＤです。
     */
    private String messageId = null;

    /**
     * 要求電文リストです。
     */
    private List list = null;

    /**
     * メッセージ表示ダイアログです。
     */
    private BaseDialog dialog = null;

    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
                    .getMessageHandlingHelper(ManyAlarmMaskListCancelEventThread.class);

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param frame 呼び出し元フレーム
     * @param messageId メッセージＩＤ
     * @param list 要求電文リスト
     */
    public ManyAlarmMaskListCancelEventThread(AbstractFrame frame, String messageId, List list) {

        super(frame);
        this.frame = frame;
        this.messageId = messageId;
        this.list = list;
    }

    /**
     * <p>[概 要] イベント処理を実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    protected void action() {
        try {
            ManyAlarmMaskListCancelReqMsgBO maMaskListCancelReqMsgBO = new ManyAlarmMaskListCancelReqMsgBO();
            // 送信元機能名を設定
            maMaskListCancelReqMsgBO.setSenderFunctionName(FUNCTION_NAME);

            // 電文ＩＤを設定
            maMaskListCancelReqMsgBO.setMessageId(messageId);

            // 送信元機能ＩＤを設定
            maMaskListCancelReqMsgBO.setSenderFunctionId(frame.getFunctionId());

            // 東西ＯＰＣ識別ＣＤを設定
            maMaskListCancelReqMsgBO.setOpcSbtCd(((Integer) list.get(0)).intValue());

            // 設定日時を設定
            maMaskListCancelReqMsgBO.setChattSetMdt((String) list.get(1));

            // 警報内容ＣＤを設定
            maMaskListCancelReqMsgBO.setKeihouCd(((Integer) list.get(2)).intValue());

            // 警報種別ＣＤを設定
            maMaskListCancelReqMsgBO.setKeihousbtCd(((Integer) list.get(3)).intValue());

            // 警報識別ＣＤを設定
            maMaskListCancelReqMsgBO.setKeihoSibtCd(((Integer) list.get(4)).intValue());

            // 警報識別詳細ＣＤを設定
            maMaskListCancelReqMsgBO.setKeihoSistCd(((Integer) list.get(5)).intValue());

            // 監視装置ＩＤを設定
            maMaskListCancelReqMsgBO.setSotiId((String) list.get(6));

            // 警報内容名称を設定
            maMaskListCancelReqMsgBO.setKeihouNm((String) list.get(7));

            // 警報種別名称を設定
            maMaskListCancelReqMsgBO.setKeihousbtNm((String) list.get(8));

            // 発生警報ＩＤ(旧)
            maMaskListCancelReqMsgBO.setGenId((String) list.get(9));

            // 設定日時(Timestamp型)
            maMaskListCancelReqMsgBO.setChattSetMdtInfo((Timestamp) list.get(10));

            // 発行者ブロック支店ＣＤ
            maMaskListCancelReqMsgBO.setSitenCd(((Integer)list.get(11)).intValue());

            // 手動処理フラグ
            maMaskListCancelReqMsgBO.setManualProcFlag(true);

            // デシジョンポイントの分岐を設定
            maMaskListCancelReqMsgBO.setDesisionType(ManyAlarmMaskListCancelReqMsgBO.DESISION_TYPE_P_2);

            if (MHH.isDebug()) {
                MHH.debug("ManyAlarmMaskListCancelEventThread 非常駐パスの同期処理 bEInfReqMsgBO = "
                        + maMaskListCancelReqMsgBO.toString());
                MHH.debug("ManyAlarmMaskListCancelEventThread 非常駐パスの同期処理 start");
            }
            // 非常駐パスの同期処理
            csMessage = (ManyAlarmMaskListCancelRsltMsgBO)
                            (CommunicationClient.getInstance()).sendReceiveByTempraryPath(maMaskListCancelReqMsgBO);
            if (MHH.isDebug()) {
                MHH.debug("ManyAlarmMaskListCancelEventThread 非常駐パスの同期処理 end");
            }

            // 正常電文の場合
            if (csMessage.isProcessResultNormal()) {
                if (MHH.isDebug()) {
                    MHH.debug("ManyAlarmMaskListCancelEventThread 多発マスク一覧情報表示画面へ反映 start");
                }

                try {
                    // 画面表示処理を実行
                    ((ManyAlarmMaskListCL) frame).executeDeleteInfoDisp(csMessage);
                } catch (Exception e) {
                    if (MHH.isDebug()) {
                        MHH.debug("画面表示処理:Exception");
                        MHH.error(e);
                    }
                    // ログ出力
                    writeErrorLog(e);
                    // ダイアログを生成
                    dialog = BaseDialog.createDialog(frame, frame.getTitle(),
                                    null,
                                    DialogConstants.BUTTON_KIND_OK,
                                    DialogConstants.MESSAGE_KIND_ERROR,
                                    SYSTEM_ERROR_DIALOG);
                    return;
                }

                if (MHH.isDebug()) {
                    MHH.debug("ManyAlarmMaskListCancelEventThread 多発マスク一覧情報表示画面へ反映 end");
                }
            } else if (csMessage.getProcessResult().equals(MonitoringProcessResultConstants.MASK_NO_DATA_FOUND)) {
                // 該当マスクデータが既に削除されている場合
                // ログ出力
                writeErrorLog(maMaskListCancelReqMsgBO);
                // ダイアログを生成
                dialog = BaseDialog.createDialog(frame, frame.getTitle(),
                        csMessage.getOccurenceTimeStamp(),
                        DialogConstants.BUTTON_KIND_OK,
                        DialogConstants.MESSAGE_KIND_ERROR,
                        csMessage.getDialogMessageId(),
                        csMessage.getDialogMessage());
                // 画面表示処理を実行
                ((ManyAlarmMaskListCL) frame).executeDeleteInfoDispNoDataFoundSet(true);
            } else if (csMessage.getProcessResult().equals(MonitoringProcessResultConstants.OPC_SVRE_FLAG)) {
                // 激甚の場合
                // ログ出力
                writeInformationLogOPC();
                // ダイアログを生成
                dialog = BaseDialog.createDialog(frame,
                        frame.getTitle(),
                        ((AbstractCsMessage) csMessage).getOccurenceTimeStamp(),
                        DialogConstants.BUTTON_KIND_OK,
                        DialogConstants.MESSAGE_KIND_ERROR,
                        ((AbstractCsMessage) csMessage).getDialogMessageId(),
                        ((AbstractCsMessage) csMessage).getDialogMessage());
            // エラー電文の場合
            } else {
                if (MHH.isDebug()) {
                    MHH.debug("ManyAlarmMaskListCancelEventThread 多発マスク一覧情報表示画面へ反映 エラー電文の場合");
                }
                // ログ出力
                writeErrorLog();
                // ダイアログを生成
                dialog = BaseDialog.createDialog(frame,
                        frame.getTitle(),
                        ((AbstractCsMessage) csMessage).getOccurenceTimeStamp(),
                        DialogConstants.BUTTON_KIND_OK,
                        DialogConstants.MESSAGE_KIND_ERROR,
                        ((AbstractCsMessage) csMessage).getDialogMessageId(),
                        ((AbstractCsMessage) csMessage).getDialogMessage());
            }

        } catch (ConnectException e) {
            // 接続異常
            if (MHH.isDebug()) {
                MHH.debug("ManyAlarmMaskListCancelEventThread:ConnectException");
            }
            // ログ出力
            FatalErrorLogHelper logHelper = new FatalErrorLogHelper();
            logHelper.setExecutorName(FUNCTION_NAME);
            logHelper.setUserId((ClientCommonInfo.getInstance()).getUserId());
            logHelper.setMessageId(CONNECTION_ERROR_LOG);
            logHelper.setMessageValues(new String[] {"端末～業務サーバ"});
            logHelper.setException(e);
            logHelper.writeLog();
            // ダイアログを生成
            dialog = BaseDialog.createDialog(frame,
                    frame.getTitle(),
                    null,
                    DialogConstants.BUTTON_KIND_OK,
                    DialogConstants.MESSAGE_KIND_ERROR,
                    CONNECTION_ERROR_DIALOG,
                    new String[] {"端末", "業務サーバ"});
        } catch (ClientTimeoutException e) {
            // タイムアウト
            if (MHH.isDebug()) {
                MHH.debug("ManyAlarmMaskListCancelEventThread:ClientTimeoutException");
            }
            // ログ出力
            FatalErrorLogHelper logHelper = new FatalErrorLogHelper();
            logHelper.setExecutorName(FUNCTION_NAME);
            logHelper.setUserId((ClientCommonInfo.getInstance()).getUserId());
            logHelper.setMessageId(TIMEOUT_ERROR_LOG);
            logHelper.setMessageValues(new String[] {"端末～業務サーバ"});
            logHelper.setException(e);
            logHelper.writeLog();
            // ダイアログを生成
            dialog = BaseDialog.createDialog(frame,
                    frame.getTitle(),
                    null,
                    DialogConstants.BUTTON_KIND_OK,
                    DialogConstants.MESSAGE_KIND_ERROR,
                    TIMEOUT_ERROR_DIALOG,
                    new String[] {"端末", "業務サーバ"});
        } catch (Exception e) {
            // その他のエラー
            if (MHH.isDebug()) {
                MHH.debug("ManyAlarmMaskListCancelEventThread:Exception");
            }
            // ログ出力
            FatalErrorLogHelper logHelper = new FatalErrorLogHelper();
            logHelper.setExecutorName(FUNCTION_NAME);
            logHelper.setUserId((ClientCommonInfo.getInstance()).getUserId());
            logHelper.setMessageId(SYSTEM_ERROR_LOG);
            logHelper.setException(e);
            logHelper.writeLog();
            // ダイアログを生成
            dialog = BaseDialog.createDialog(frame,
                    frame.getTitle(),
                    null,
                    DialogConstants.BUTTON_KIND_OK,
                    DialogConstants.MESSAGE_KIND_ERROR,
                    SYSTEM_ERROR_DIALOG);
        }
    }

    /**
     * <p>[概 要] インフォメーションログ出力を実行します。</p>
     * <p>[詳 細] 激甚状態のときに呼ばれます。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void writeInformationLogOPC() {
        InformationLogHelper logHelper = new InformationLogHelper();
        logHelper.setExecutorName(FUNCTION_NAME);
        logHelper.setUserId((ClientCommonInfo.getInstance()).getUserId());
        logHelper.setMessageId(OPC_SVRE_FLAG_LOG);
        logHelper.writeLog();
    }

    /**
     * <p>[概 要] エラーログ出力を実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void writeErrorLog() {
        FatalErrorLogHelper logHelper = new FatalErrorLogHelper();
        logHelper.setExecutorName(FUNCTION_NAME);
        logHelper.setUserId((ClientCommonInfo.getInstance()).getUserId());
        logHelper.setMessageId(SYSTEM_ERROR_LOG);
        logHelper.writeLog();

    }

    /**
     * <p>[概 要] エラーログ出力を実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param e 出力原因となった例外
     */
    private void writeErrorLog(Exception e) {
        FatalErrorLogHelper logHelper = new FatalErrorLogHelper();
        logHelper.setExecutorName(frame.getTitle());
        logHelper.setUserId((ClientCommonInfo.getInstance()).getUserId());
        logHelper.setMessageId(SYSTEM_ERROR_LOG);
        logHelper.setException(e);
        logHelper.writeLog();
    }

    /**
     * <p>[概 要] エラーログ出力を実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param maMaskListCancelReqMsgBO  多発警報マスク解除要求電文
     */
    private void writeErrorLog(ManyAlarmMaskListCancelReqMsgBO maMaskListCancelReqMsgBO) {
        String [] strErrMessageValues = new String[7];
        strErrMessageValues[0] = maMaskListCancelReqMsgBO.getChattSetMdt();
        strErrMessageValues[1] = String.valueOf(maMaskListCancelReqMsgBO.getKeihouCd());
        strErrMessageValues[2] = String.valueOf(maMaskListCancelReqMsgBO.getKeihousbtCd());
        strErrMessageValues[3] = String.valueOf(maMaskListCancelReqMsgBO.getKeihoSibtCd());
        strErrMessageValues[4] = String.valueOf(maMaskListCancelReqMsgBO.getKeihoSistCd());
        strErrMessageValues[5] = maMaskListCancelReqMsgBO.getTermId();
        strErrMessageValues[6] = maMaskListCancelReqMsgBO.getSotiId();

        // CW22-0180 変更行
        //ErrorLogHelper logHelper = new ErrorLogHelper();
        InformationLogHelper logHelper = new InformationLogHelper();
        logHelper.setExecutorName(FUNCTION_NAME);
        logHelper.setUserId(maMaskListCancelReqMsgBO.getUserId());
        logHelper.setMessageId(MASK_NO_DATA_FOUND_LOG);
        logHelper.setMessageValues(strErrMessageValues);
        logHelper.writeLog();

    }

    /**
     * <p>[概 要] 終了処理を実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    protected void terminate() {
        //ダイアログが存在すれば表示
        if (dialog != null) {
            SwingUtilities.invokeLater(new Runnable() {
                public void run() {
                    dialog.showDialog();
                }
            });
        }
    }

}

/*
 * $Log: ManyAlarmMaskListCancelEventThread.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */