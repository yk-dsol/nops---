package jp.co.ntt_f.ops.client.operation.equipinfoget.regintmeasdisp.regintmeasdisp;

import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.client.base.control.ClientCommonInfo;
import jp.co.ntt_f.ops.client.base.exception.ClientTimeoutException;
import jp.co.ntt_f.ops.client.base.exception.ConnectException;
//CWK2-0023SP 追加開始
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseDialog;
import jp.co.ntt_f.ops.client.common.constants.DialogConstants;
//CWK2-0023SP 追加終了
import jp.co.ntt_f.ops.client.base.net.CommunicationClient;
import jp.co.ntt_f.ops.common.constants.HWebFlgConstants;
import jp.co.ntt_f.ops.message.cs.equipinfoget.regintmeasdisp.regintmeasdisp.AbstractRegIntMeasDispReqMsgBO;
import jp.co.ntt_f.ops.message.cs.equipinfoget.regintmeasdisp.regintmeasdisp.ActButtonPushReplyMsgBO;
import jp.co.ntt_f.ops.message.cs.equipinfoget.regintmeasdisp.regintmeasdisp.ActButtonPushReqMsgBO;
import jp.co.ntt_f.ops.message.cs.equipinfoget.regintmeasdisp.regintmeasdisp.InstBilInfoBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 実行ボタン押下処理です。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, JClass 6.3</p>
 * <p>[履 歴] 2006/04/18 伊藤正顕 CWK2-0023SP対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 福井 紀隆
 * @author 2006/04/18 伊藤正顕 CWK2-0023SP 故障改修
 */
public class ActButtonPushEventThread extends AbstractRegIntMeasDispEventThread {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: ActButtonPushEventThread.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * デバッグログを出力するための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil.getMessageHandlingHelper(ActButtonPushEventThread.class);

    //CWK2-0023SP 追加開始
    /**
     * メッセージダイアログです。
     */
    private BaseDialog dialog = null;
    //CWK2-0023SP 追加終了

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newFrameCL 定間隔計測表示画面
     */
    public ActButtonPushEventThread(RegIntMeasDispCL newFrameCL) {

        super(newFrameCL);
    }

    /**
     * <p>[概 要] 実行ボタン押下処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 処理正常終了時は true
     * @throws ClientTimeoutException 通信異常（タイムアウト）の場合
     * @throws ConnectException 通信異常（接続異常）の場合
     */
    protected boolean sendReceive() throws ClientTimeoutException,
        ConnectException {

        ActButtonPushReqMsgBO actButtonPushReqMsgBO = new ActButtonPushReqMsgBO();

        // 電文ＩＤの設定
        actButtonPushReqMsgBO.setMessageId(AbstractRegIntMeasDispReqMsgBO.MESSAGE_ID);

        // 送信元機能ＩＤの設定
        actButtonPushReqMsgBO.setSenderFunctionId(RegIntMeasDispCL.FUNCTION_ID);

        // 送信元機能名の設定
        actButtonPushReqMsgBO.setSenderFunctionName(RegIntMeasDispCL.FUNCTION_NAME);

        // 分岐タイプ（実行ボタン押下処理）の設定
        actButtonPushReqMsgBO.setDesisionType(AbstractRegIntMeasDispReqMsgBO.DESISION_TYPE_P_6);
        //  画面ＩＤ＋枝番（６桁）の設定
        actButtonPushReqMsgBO.setGamenId(super.regIntMeasDispCL.getGamenId());

        // 保守ＷＥＢ識別フラグの設定（OFF）
        actButtonPushReqMsgBO.setHwebFlg(HWebFlgConstants.FLAG_OFF);

        UserInputMemory userInputMemory = super.regIntMeasDispCL.getUserInputMemory();

        // 東西識別の設定
        actButtonPushReqMsgBO.setOpcSbtCd(userInputMemory.getOpssbtCd());

        // ビルIDの設定
        actButtonPushReqMsgBO.setBillId(userInputMemory.getBillId());

        InstBilInfoBO instBilInfo = regIntMeasDispCL.getInstBilInfoBO();
        ClientCommonInfo clientCommonInfo = ClientCommonInfo.getInstance();
        //ユーザ区分名称に端末共通情報・端末種別名称を設定
        actButtonPushReqMsgBO.setUserkbnNm(clientCommonInfo.getTermKindName());
        //ブロック支店ＣＤに画面に表示しているビルのブロック支店ＣＤを設定
        actButtonPushReqMsgBO.setSitenCd(instBilInfo.getSitenCd());
        //県域支店ＣＤに画面に表示しているビルの県域支店ＣＤを設定
        actButtonPushReqMsgBO.setEigyoCd(instBilInfo.getEigyoCd());
        //サービスセンタＣＤに画面に表示しているビルのサービスセンタＣＤを設定
        actButtonPushReqMsgBO.setScCd(instBilInfo.getScCd());
        //ビル名称に画面に表示しているビルのビル名称を設定
        actButtonPushReqMsgBO.setBillNm(instBilInfo.getBillNm());
        //資産管理会社ＣＤ（ビル）に画面に表示しているビルの資産管理会社ＣＤを設定
        actButtonPushReqMsgBO.setSisnkaiBiCd(instBilInfo.getSisnkaiCd());

        if (MHH.isDebug()) {
            MHH.debug("実行ボタン押下要求電文" + String.valueOf(actButtonPushReqMsgBO));
        }

        // 非常中パスの同期処理
        ICsMessage csMessage = CommunicationClient.getInstance().sendReceiveByTempraryPath(
            actButtonPushReqMsgBO);

        if (MHH.isDebug()) {
            MHH.debug("実行ボタン押下結果電文" + String.valueOf(csMessage));
        }

        // メッセージIDを判定
        if (AbstractRegIntMeasDispReqMsgBO.MESSAGE_ID.equals(csMessage.getMessageId())) {

            //CWK2-0023SP 追加開始
            // 計測値取得要否フラグの設定
            regIntMeasDispCL.setKeisokuValGetFlg(true);
            //CWK2-0023SP 追加終了

            // 応答電文を取得
            final ActButtonPushReplyMsgBO actButtonPushReplyMsgBO = (ActButtonPushReplyMsgBO) csMessage;
            // メッセージＩＤの設定
            if (actButtonPushReplyMsgBO.isProcessResultNormal()) {
                // 結果が正常のとき

                // メッセージを取得
                String message;
                if (actButtonPushReplyMsgBO.getDialogMessage() == null) {
                    message = MessageHandlerUtil.getMessage("CZ00019",
                        new String[] {"定間隔計測情報"});
                } else {
                    message = actButtonPushReplyMsgBO.getDialogMessage();
                }
                // 画面タイトルを ["定間隔計測表示" + "　" + ビル名称] に設定
                regIntMeasDispCL
                    .setTitle(RegIntMeasDispCL.FUNCTION_NAME + "　"
                        + instBilInfo.getBillNm());
                regIntMeasDispCL.setMessageText(message);
                super.regIntMeasDispCL.startTimer();
            } else {
                // 結果が正常以外のとき

                //CWK2-0023SP 修正開始
                //if (actButtonPushReplyMsgBO.getErrorNaiyo() == 9) {
                if (actButtonPushReplyMsgBO.getErrorNaiyo() == 9 || actButtonPushReplyMsgBO.getErrorNaiyo() == 11) {

                    if (actButtonPushReplyMsgBO.getErrorNaiyo() == 11) {
                        // 計測値取得要否フラグの設定
                        regIntMeasDispCL.setKeisokuValGetFlg(false);
                    }
                //CWK2-0023SP 修正終了

                    // メッセージを取得
                    String message;
                    if (actButtonPushReplyMsgBO.getDialogMessage() == null) {
                        message = MessageHandlerUtil.getMessage("CZ00019",
                            new String[] {"定間隔計測情報"});
                    } else {
                        message = actButtonPushReplyMsgBO.getDialogMessage();
                    }
                    // 画面タイトルを ["定間隔計測表示" + "　" + ビル名称] に設定
                    regIntMeasDispCL
                        .setTitle(RegIntMeasDispCL.FUNCTION_NAME + "　"
                            + instBilInfo.getBillNm());
                    regIntMeasDispCL.setMessageText(message);
                    super.regIntMeasDispCL.startTimer();

                } else {
                    //CWK2-0023SP 修正開始
//                    // ダイアログを設定
//                    regIntMeasDispCL.setMessageText(actButtonPushReplyMsgBO
//                        .getDialogMessage());

                    if (actButtonPushReplyMsgBO.getErrorNaiyo() == 10) {
                        // フィルタ項目タブを表示
                        regIntMeasDispCL.getTabbedPane().setSelectedIndex(0);

                        // メッセージダイアログを表示
                        this.dialog = BaseDialog.createDialog(
                                regIntMeasDispCL,
                                RegIntMeasDispCL.FUNCTION_NAME,
                                (String) null,
                                DialogConstants.BUTTON_KIND_OK,
                                DialogConstants.MESSAGE_KIND_WARNING,
                                actButtonPushReplyMsgBO.getDialogMessageId(),
                                actButtonPushReplyMsgBO.getDialogMessage());
                        this.dialog.showDialog();

                        // 実行ボタンを活性化
                        regIntMeasDispCL.setEnabledButtonExecute(true);
                        // フィルタ実行ボタンを非活性化
                        regIntMeasDispCL.setEnabledButtonFilterAct(false);
                        // フィルタ表示中ラベルの点灯状態を設定
                        regIntMeasDispCL.getLabelFilterDisp().setEnabled(false);

                        // メッセージ表示欄をクリア
                        regIntMeasDispCL.setMessageText(null);
                    } else {
                        regIntMeasDispCL.setMessageText(actButtonPushReplyMsgBO.getDialogMessage());
                    }
                    //CWK2-0023SP 修正終了
                }
            }
            return false;
        } else {
            throw new ConnectException("no such message id ["
                + csMessage.getMessageId() + "]");
        }
    }
}

/*
 * $Log: ActButtonPushEventThread.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */