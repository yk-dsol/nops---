package jp.co.ntt_f.ops.client.monitoring.monitoring.manyalarmmasklist.manyalarmmasklist;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import javax.swing.SwingUtilities;
import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;
import jp.co.ntt_f.ops.base.util.log.FatalErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.client.base.control.AbstractEventThread;
import jp.co.ntt_f.ops.client.base.control.ClientCommonInfo;
import jp.co.ntt_f.ops.client.base.exception.ClientTimeoutException;
import jp.co.ntt_f.ops.client.base.exception.ConnectException;
import jp.co.ntt_f.ops.client.base.gui.AbstractFrame;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseDialog;
import jp.co.ntt_f.ops.client.base.net.CommunicationClient;
import jp.co.ntt_f.ops.message.cs.monitoring.manyalarmmasklist.manyalarmmasklist.ManyAlarmMaskListSelectReqMsgBO;
import jp.co.ntt_f.ops.message.cs.monitoring.manyalarmmasklist.manyalarmmasklist.ManyAlarmMaskListSelectRsltMsgBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.ntt_f.ops.client.common.constants.DialogConstants;
import jp.co.ntt_f.ops.common.constants.OpsSbtCdConstants;

/**
 * <p>[概 要] サーバへのデータ取得を非同期で行う為のスレッドです。</p>
 * <p>[詳 細] 多発警報マスク一覧表示のためのデータをＤＢサーバから取得するためにＣＳ間通信を行います。
 *            そのため、多発警報マスク一覧表示の画面とは別スレッドで動作します。</p>
 * <p>[備 考] スレッド（AbstractEventThread）クラスを継承していますので、AbstractEventThreadクラスも確認してください。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 橋本 浩一
 */
public class ManyAlarmMaskListSelectEventThread extends AbstractEventThread {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: ManyAlarmMaskListSelectEventThread.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "多発警報マスク一覧";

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
     * 呼び出し元画面です。
     */
    private AbstractFrame frame = null;

    /**
     * 結果電文です。
     */
    private ManyAlarmMaskListSelectRsltMsgBO csMessage = null;

    /**
     * 全国端末用結果電文です。
     */
    private ManyAlarmMaskListSelectRsltMsgBO csMessageAllAreas = null;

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
                    .getMessageHandlingHelper(ManyAlarmMaskListSelectEventThread.class);

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newFrame 呼び出し元フレーム
     * @param newMessageId メッセージＩＤ
     * @param newList 要求電文リスト
     */
    public ManyAlarmMaskListSelectEventThread(AbstractFrame newFrame, String newMessageId, List newList) {

        super(newFrame);
        this.frame = newFrame;
        this.messageId = newMessageId;
        this.list = newList;
    }


    /**
     * <p>[概 要] イベント処理を実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    protected void action() {

        try {
            ManyAlarmMaskListSelectReqMsgBO maMaskListSelReqMsgBO = new ManyAlarmMaskListSelectReqMsgBO();
            // 送信元機能名をセット
            maMaskListSelReqMsgBO.setSenderFunctionName(FUNCTION_NAME);

            // 電文ＩＤをセット
            maMaskListSelReqMsgBO.setMessageId(messageId);

            // 送信元機能ID
            maMaskListSelReqMsgBO.setSenderFunctionId(frame.getFunctionId());

            // 東西ＯＰＣ識別ＣＤをセット
            maMaskListSelReqMsgBO.setOpcSbtCd(((Integer) list.get(0)).intValue());

            // 全国監視端末フラグ
            boolean allAreasClientFlag = ((Boolean) list.get(1)).booleanValue();

            // デシジョンポイントの分岐を設定
            maMaskListSelReqMsgBO.setDesisionType(ManyAlarmMaskListSelectReqMsgBO.DESISION_TYPE_P_1);

            if (MHH.isDebug()) {
                MHH.debug("ManyAlarmMaskListSelectEventThread 非常駐パスの同期処理 bEInfReqMsgBO = "
                        + maMaskListSelReqMsgBO.toString());
                MHH.debug("ManyAlarmMaskListSelectEventThread 非常駐パスの同期処理 start");
            }
            // 非常駐パスの同期処理
            csMessage = (ManyAlarmMaskListSelectRsltMsgBO)(CommunicationClient.getInstance())
                            .sendReceiveByTempraryPath(maMaskListSelReqMsgBO);
            if (MHH.isDebug()) {
                MHH.debug("ManyAlarmMaskListSelectEventThread 非常駐パスの同期処理 end");
            }

            ArrayList lstmaskData = new ArrayList();
            // 正常電文の場合
            if (csMessage.isProcessResultNormal()) {
                // 全国監視端末フラグで全国の場合
                if (allAreasClientFlag) {
                    // 全国端末の場合のマスク一覧取得実行
                    lstmaskData = getAllAreasClientData(maMaskListSelReqMsgBO);
                    csMessage.setListManyAlarmMaskBO(lstmaskData);
                }
                try {
                    if (MHH.isDebug()) {
                        MHH.debug("ManyAlarmMaskListSelectEventThread 多発警報マスク一覧表示画面へ反映 start");
                    }
                    // 画面表示処理を実行
                    ((ManyAlarmMaskListCL) frame).executeInfoDisp(csMessage);
                    if (MHH.isDebug()) {
                        MHH.debug("ManyAlarmMaskListSelectEventThread 多発警報マスク一覧表示画面へ反映 end");
                    }
                } catch (Exception e) {
                    // ログ出力
                    FatalErrorLogHelper logHelper = new FatalErrorLogHelper();
                    logHelper.setExecutorName(frame.getTitle());
                    logHelper.setUserId((ClientCommonInfo.getInstance()).getUserId());
                    logHelper.setMessageId(SYSTEM_ERROR_LOG);
                    logHelper.setException(e);
                    logHelper.writeLog();

                    // ダイアログを生成
                    dialog = BaseDialog.createDialog(frame, frame.getTitle(),
                                    null,
                                    DialogConstants.BUTTON_KIND_OK,
                                    DialogConstants.MESSAGE_KIND_ERROR,
                                    SYSTEM_ERROR_DIALOG);
                }
            // エラー電文の場合
            } else {
                // ログ出力
                FatalErrorLogHelper logHelper = new FatalErrorLogHelper();
                logHelper.setExecutorName(FUNCTION_NAME);
                logHelper.setUserId((ClientCommonInfo.getInstance()).getUserId());
                logHelper.setMessageId(SYSTEM_ERROR_LOG);
                logHelper.writeLog();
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
            // ログ出力
            FatalErrorLogHelper logHelper = new FatalErrorLogHelper();
            logHelper.setExecutorName(FUNCTION_NAME);
            logHelper.setUserId((ClientCommonInfo.getInstance()).getUserId());
            logHelper.setMessageId(SYSTEM_ERROR_LOG);
            logHelper.setException(e);
            logHelper.writeLog();
            if (dialog == null) {
                // ダイアログを生成
                dialog = BaseDialog.createDialog(frame,
                        frame.getTitle(),
                        null,
                        DialogConstants.BUTTON_KIND_OK,
                        DialogConstants.MESSAGE_KIND_ERROR,
                        SYSTEM_ERROR_DIALOG);
            }
        }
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

    /**
     * <p>[概 要] 全国端末の場合のマスク一覧取得を実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param maMaskListSelReqMsgBO 多発警報マスク一覧要求電文
     * @exception Exception 例外
     * @return 全国端末の場合の取得マスク一覧
     */
    private ArrayList getAllAreasClientData(ManyAlarmMaskListSelectReqMsgBO maMaskListSelReqMsgBO)
        throws Exception {
        ArrayList lstmaskData = new ArrayList();
        // 東西ＯＰＣ識別ＣＤをセット
        if (maMaskListSelReqMsgBO.getOpcSbtCd() == OpsSbtCdConstants.EAST) {
            // 西OPC
            maMaskListSelReqMsgBO.setOpcSbtCd(OpsSbtCdConstants.WEST);
        } else {
            // 東OPC
            maMaskListSelReqMsgBO.setOpcSbtCd(OpsSbtCdConstants.EAST);
        }
        if (MHH.isDebug()) {
            MHH.debug("ManyAlarmMaskListSelectEventThread 非常駐パスの同期処理 bEInfReqMsgBO = "
                    + maMaskListSelReqMsgBO.toString());
            MHH.debug("ManyAlarmMaskListSelectEventThread 非常駐パスの同期処理 start");
        }
        // 非常駐パスの同期処理
        csMessageAllAreas = (ManyAlarmMaskListSelectRsltMsgBO)(CommunicationClient.getInstance())
                                .sendReceiveByTempraryPath(maMaskListSelReqMsgBO);
        if (MHH.isDebug()) {
            MHH.debug("ManyAlarmMaskListSelectEventThread 非常駐パスの同期処理 end");
        }
        // 正常電文の場合
        if (csMessageAllAreas.isProcessResultNormal()) {
            List lstmaskWorkData = null;
            // メッセージデータオブジェクトから値を取り出す。
            if (csMessage != null) {
                lstmaskWorkData = csMessage.getListManyAlarmMaskBO();
                for (int i = 0; i < lstmaskWorkData.size(); i++) {
                    lstmaskData.add(lstmaskWorkData.get(i));
                }
            }
            if (csMessageAllAreas != null) {
                lstmaskWorkData = csMessageAllAreas.getListManyAlarmMaskBO();
                for (int i = 0; i < lstmaskWorkData.size(); i++) {
                    lstmaskData.add(lstmaskWorkData.get(i));
                }
            }
            // 多発警報マスク一覧表示のための「全体順序付け」を行う比較関数
            ManyAlarmMaskListComparator maListComparator = new ManyAlarmMaskListComparator();
            // 設定日時(解除用)で昇順ソート
            Collections.sort(lstmaskData, maListComparator);
        // エラー電文の場合
        } else {
            // ログ出力
            FatalErrorLogHelper logHelper = new FatalErrorLogHelper();
            logHelper.setExecutorName(FUNCTION_NAME);
            logHelper.setUserId((ClientCommonInfo.getInstance()).getUserId());
            logHelper.setMessageId(SYSTEM_ERROR_LOG);
            logHelper.writeLog();
            // ダイアログを生成
            dialog = BaseDialog.createDialog(frame,
                    frame.getTitle(),
                    ((AbstractCsMessage) csMessage).getOccurenceTimeStamp(),
                    DialogConstants.BUTTON_KIND_OK,
                    DialogConstants.MESSAGE_KIND_ERROR,
                    ((AbstractCsMessage) csMessage).getDialogMessageId(),
                    ((AbstractCsMessage) csMessage).getDialogMessage());
            throw new Exception(" 全国端末の場合の多発警報マスク一覧取得エラー");
        }
        return lstmaskData;
    }

}

/*
 * $Log: ManyAlarmMaskListSelectEventThread.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */