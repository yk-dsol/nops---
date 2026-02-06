package jp.co.ntt_f.ops.client.operation.equipinfoget.checkinfodisp.checkinfodisp;

import javax.swing.SwingUtilities;
import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.client.base.exception.ClientTimeoutException;
import jp.co.ntt_f.ops.client.base.exception.ConnectException;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseDialog;
import jp.co.ntt_f.ops.client.base.net.CommunicationClient;
import jp.co.ntt_f.ops.client.common.constants.DialogConstants;
import jp.co.ntt_f.ops.message.cs.equipinfoget.checkinfodisp.checkinfodisp.AbstractCheckInfoDispRequestMsgBO;
import jp.co.ntt_f.ops.message.cs.equipinfoget.checkinfodisp.checkinfodisp.BeforeAfterCheckInfoGetReqMsgBO;
import jp.co.ntt_f.ops.message.cs.equipinfoget.checkinfodisp.checkinfodisp.CheckInfoGetRsltMsgBO;
import jp.co.ntt_f.ops.message.cs.equipinfoget.checkinfodisp.checkinfodisp.SubordntCheckInfo;
import jp.co.nttcom.parts.io.MessageHandlingHelper;


/**
 * <p>[概 要] 前診断情報取得処理イベントスレッドです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, JClass 6.3</p>
 * <p>[履 歴] 2007/01/23 v2_2-22 変更</p>
 * <p>Copyright(c) 2005,2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 福井 紀隆 初版
 * @author 2007/01/23 野崎 啓史 v2_2-22 変更
 */
public class BeforeCheckInfoGetEventThread extends
    AbstractCheckInfoDispEventThread {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: BeforeCheckInfoGetEventThread.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * デバッグログを出力するための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
        .getMessageHandlingHelper(BeforeCheckInfoGetEventThread.class);


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newframeCL 診断情報表示画面
     */
    public BeforeCheckInfoGetEventThread(CheckInfoDispCL newframeCL) {

        super(newframeCL);
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2007/02/03 v2_2-22 追加</p>
     * @param newframeCL 診断情報表示画面
     * @param message 処理前に設定されていたメッセージ
     */
    public BeforeCheckInfoGetEventThread(CheckInfoDispCL newframeCL, String message) {

        super(newframeCL, message);
    }


    /**
     * <p>[概 要] 前診断情報取得処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 正常終了時は true
     * @throws ClientTimeoutException 応答タイムアウトの場合
     * @throws ConnectException 接続例外の場合
     */
    protected boolean sendReceive() throws ClientTimeoutException,
                    ConnectException {

        // 診断情報表示画面の選択されているコンボボックスアイテムを取得
        final CheckInfoDispComboBoxItem item = frameCL
                        .getSelectedComboBoxItem();
        // 前診断情報取得要求電文を生成
        //v2_2-22 変更行
        //BeforeCheckReqMsgBO requestMessage = new BeforeCheckReqMsgBO();
        BeforeAfterCheckInfoGetReqMsgBO requestMessage = new BeforeAfterCheckInfoGetReqMsgBO();
        // メッセージＩＤを設定
        requestMessage
            .setMessageId(AbstractCheckInfoDispRequestMsgBO.MESSAGE_ID);
        // 診断情報表示画面受取パラメータ
        ICheckInfoDispCP checkInfoDispCP = frameCL.getCheckInfoDispReqCP();
        // 東西識別を設定
        requestMessage.setOpcSbtCd(checkInfoDispCP.getOpssbtCd());
        // 送信元機能ＩＤを設定
        requestMessage.setSenderFunctionId(CheckInfoDispCL.FUNCTION_ID);
        // 送信元機能名を設定
        requestMessage.setSenderFunctionName(CheckInfoDispCL.FUNCTION_NAME);
        // デシジョンポイントの分岐を設定
        requestMessage
            .setDesisionType(AbstractCheckInfoDispRequestMsgBO.DESISION_TYPE_P_2);

        if (item == null) {
            // コンボボックスの選択が無い場合

            // （初期処理で失敗したときはコンボボックスのアイテムが無いのでこの処理となる）
            // 監視装置ＩＤを設定
            requestMessage.setSotiId(checkInfoDispCP.getSotiId());
            // 子監視装置ＩＤを設定
            requestMessage.setKoSotiId(checkInfoDispCP.getKoSotiId());

            if (checkInfoDispCP.getShindanG() == null) {
                // ダミーの診断グループ識別を設定
                requestMessage.setShindanG("000000000000");
            } else {
                // 診断グループ識別を設定
                requestMessage.setShindanG(checkInfoDispCP.getShindanG());
            }
        } else {
            // コンボボックスの選択が有る場合

            // コンボボックスの選択状態のアイテムの情報を設定
            SubordntCheckInfo subordntCheckInfo = item.getSubordntCheckInfo();
            //v2_2-22 変更開始
            //// 監視装置ＩＤを設定
            //requestMessage.setSotiId(subordntCheckInfo.getSotiId());
            //// 子監視装置ＩＤを設定
            //requestMessage.setKoSotiId(subordntCheckInfo.getKoSotiId());
            //// 診断グループ識別を設定
            //requestMessage.setShindanG(subordntCheckInfo.getShindanG());

            // 監視装置IDを設定
            requestMessage.setSotiId(checkInfoDispCP.getSotiId());
            // 子監視装置ＩＤを設定
            requestMessage.setKoSotiId(checkInfoDispCP.getKoSotiId());
            // 診断グループ識別を設定
            if (subordntCheckInfo.getShindanG() == null) {
                requestMessage.setShindanG("000000000000");
            } else {
                requestMessage.setShindanG(subordntCheckInfo.getShindanG());
            }
            // 診断情報単位を設定
            requestMessage.setCheckInfoUnit(subordntCheckInfo.getKoSotiId());
            //v2_2-22 変更終了
        }

        // コンボボックスの選択状態のアイテムの情報を設定

        if (MHH.isDebug()) {
            MHH.debug("req:" + requestMessage.toString());
        }
        // 一時パスで送受信
        ICsMessage csMessage = CommunicationClient.getInstance()
            .sendReceiveByTempraryPath(requestMessage);
        if (MHH.isDebug()) {
            MHH.debug("res:" + String.valueOf(csMessage));
        }

        // メッセージIDを判定
        if (AbstractCheckInfoDispRequestMsgBO.MESSAGE_ID.equals(csMessage
            .getMessageId())) {
            // 診断情報取得応答電文を取得
            //v2_2-22 変更行
            //final BeforeCheckRsltMsgBO responseMessage = (BeforeCheckRsltMsgBO) csMessage;
            final CheckInfoGetRsltMsgBO responseMessage = (CheckInfoGetRsltMsgBO) csMessage;

            if (responseMessage.isProcessResultNormal()) {
                // 結果が正常のとき

                //v2_2-22 追加開始
                //診断情報単位を設定
                final String checkInfoUnit = requestMessage.getCheckInfoUnit();
                //v2_2-22 追加終了

                SwingUtilities.invokeLater(new Runnable() {

                    public void run() {

                        //v2_2-22 変更開始
                        //CheckInfo[] checkInfo = responseMessage.getCheckInfo();
                        //SubordntCheckInfo[] subordntCheckInfo = responseMessage
                        //    .getSubordntCheckInfo();
                        //frameCL.updateEquipInfo(checkInfo, subordntCheckInfo,
                        //    item);
                        frameCL.updateEquipInfo(responseMessage.getSubordntCheckInfo()
                                , checkInfoUnit
                                , responseMessage.getMessageNyu());
                        //v2_2-22 変更終了
                    }
                });
                return true;

            //v2_2-22 追加開始
            } else if (CheckInfoGetRsltMsgBO.NO_DATA.equals(responseMessage.getProcessResult())) {
                // 結果が該当データ無しのとき
                int messageKind = DialogConstants.MESSAGE_KIND_WARNING;
                if (CheckInfoGetRsltMsgBO.MESSAGE_ID_CC06001.equals(responseMessage.getDialogMessageId())) {
                    messageKind = DialogConstants.MESSAGE_KIND_INFORMATION;
                }
                // メッセージを設定
                super.dialogMessage = lastMessage;
                // ダイアログを作成し表示
                BaseDialog dialog = BaseDialog.createDialog(frameCL, CheckInfoDispCL.FUNCTION_NAME,
                        responseMessage.getOccurenceTimeStamp(), DialogConstants.BUTTON_KIND_OK,
                        messageKind, responseMessage.getDialogMessageId());
                dialog.showDialog();
                return false;
            //v2_2-22 追加終了
            } else {
                // 結果が正常以外のとき
                //v2_2-22 変更開始
                //// メッセージＩＤを設定
                //super.dialogMessageId = responseMessage.getDialogMessageId();

                //// メッセージを設定
                //super.dialogMessage = responseMessage.getDialogMessage();

                //// 発生時刻を設定
                //super.dialogDate = responseMessage.getOccurenceTimeStamp();

                // メッセージを設定
                super.dialogMessage = lastMessage;
                // ダイアログを作成し表示
                BaseDialog dialog = BaseDialog.createDialog(frameCL, CheckInfoDispCL.FUNCTION_NAME,
                        responseMessage.getOccurenceTimeStamp(), DialogConstants.BUTTON_KIND_OK,
                        DialogConstants.MESSAGE_KIND_ERROR, responseMessage.getDialogMessageId(),
                        responseMessage.getDialogMessage());
                dialog.showDialog();
                //v2_2-22 変更終了

                return false;
            }
        } else {
            throw new ConnectException("no such message id ["
                + csMessage.getMessageId() + "]");
        }
    }
}

/*
 * $Log: BeforeCheckInfoGetEventThread.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */