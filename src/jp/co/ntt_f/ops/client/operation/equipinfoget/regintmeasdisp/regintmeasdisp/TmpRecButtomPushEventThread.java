package jp.co.ntt_f.ops.client.operation.equipinfoget.regintmeasdisp.regintmeasdisp;

import javax.swing.SwingUtilities;

import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
import jp.co.ntt_f.ops.base.util.log.ErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.FatalErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.client.base.control.AbstractEventThread;
import jp.co.ntt_f.ops.client.base.control.ClientCommonInfo;
import jp.co.ntt_f.ops.client.base.exception.ClientTimeoutException;
import jp.co.ntt_f.ops.client.base.exception.ConnectException;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseDialog;
import jp.co.ntt_f.ops.client.base.net.CommunicationClient;
import jp.co.ntt_f.ops.client.common.constants.DialogConstants;
import jp.co.ntt_f.ops.message.cs.equipinfoget.regintmeasdisp.regintmeasdisp.AbstractRegIntMeasDispReqMsgBO;
import jp.co.ntt_f.ops.message.cs.equipinfoget.regintmeasdisp.regintmeasdisp.EquipStatTmpRecReplyMsgBO;
import jp.co.ntt_f.ops.message.cs.equipinfoget.regintmeasdisp.regintmeasdisp.EquipStatTmpRecReqMsgBO;
import jp.co.ntt_f.ops.message.cs.equipinfoget.regintmeasdisp.regintmeasdisp.InstBilInfoBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;


/**
 * <p>[概 要] 一時記録ボタン押下処理です。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, JClass 6.3</p>
 * <p>[履 歴] 2006/11/17 CWK2-0016 S後 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 福井 紀隆
 * @author 2006/11/17 野崎 啓史 CWK2-0016 S後 故障対応
 */
public class TmpRecButtomPushEventThread extends
    AbstractEventThread {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: TmpRecButtomPushEventThread.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * デバッグログを出力するための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil.getMessageHandlingHelper(TmpRecButtomPushEventThread.class);

    /**
     * 通信異常（接続異常）の場合のメッセージＩＤです。
     */
    protected static final String MESSAGE_ID_CONNECT_EXCEPTION = "CZ00103";

    /**
     * 通信異常（タイムアウト）の場合のメッセージＩＤです。
     */
    protected static final String MESSAGE_ID_CONNECT_TIMEOUT = "CZ00104";

    /**
     * データベース異常の場合のメッセージＩＤです。
     */
    protected static final String MESSAGE_ID_DB_EXCEPTION = "CZ00101";

    /**
     * システム異常の場合のメッセージＩＤです。
     */
    protected static final String MESSAGE_ID_EXCEPTION = "CZ00102";

    /**
     * 不正電文受信の場合のメッセージＩＤです。
     */
    protected static final String MESSAGE_ID_TELEGRAM_EXCEPTION = "CZ00105";

    /**
     * 接続時タイムアウト、通信異常の時にメッセージに付与するパラメータです。
     */
    protected static final String[] MESSAGE_PARAM = {"端末", "業務サーバ"};

    /**
     * ダイアログです。
     * 処理中に何らかの異常でダイアログを表示するときに設定されます。
     */
    protected BaseDialog dialog;

    /**
     * 定間隔計測表示画面です。
     */
    protected final RegIntMeasDispCL regIntMeasDispCL;


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newRegIntMeasDispCL 定間隔計測表示画面
     */
    public TmpRecButtomPushEventThread(RegIntMeasDispCL newRegIntMeasDispCL) {

        super(newRegIntMeasDispCL);
        regIntMeasDispCL = newRegIntMeasDispCL;

    }

    /**
     * <p>[概 要] イベント処理を実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    protected void action() {

        try {

            this.sendReceive();

        } catch (ClientTimeoutException e) {
            // システム異常ログを出力
            ErrorLogHelper logHelper = new ErrorLogHelper();
            logHelper.setExecutorName(RegIntMeasDispCL.FUNCTION_NAME);
            logHelper.setUserId((ClientCommonInfo.getInstance()).getUserId());
            logHelper.setMessageId(MESSAGE_ID_CONNECT_TIMEOUT);
            logHelper.setMessageValues(MESSAGE_PARAM);
            logHelper.setException(e);
            logHelper.writeLog();
            // タイムアウトの発生
            this.dialog = BaseDialog.createDialog(regIntMeasDispCL,
                RegIntMeasDispCL.FUNCTION_NAME, (String) null,
                DialogConstants.BUTTON_KIND_OK,
                DialogConstants.MESSAGE_KIND_ERROR, MESSAGE_ID_CONNECT_TIMEOUT,
                MESSAGE_PARAM);

        } catch (ConnectException e) {
            // システム異常ログを出力
            ErrorLogHelper logHelper = new ErrorLogHelper();
            logHelper.setExecutorName(RegIntMeasDispCL.FUNCTION_NAME);
            logHelper.setUserId((ClientCommonInfo.getInstance()).getUserId());
            logHelper.setMessageId(MESSAGE_ID_CONNECT_EXCEPTION);
            logHelper.setMessageValues(MESSAGE_PARAM);
            logHelper.setException(e);
            logHelper.writeLog();
            // 通信異常の発生
            this.dialog = BaseDialog.createDialog(regIntMeasDispCL,
                RegIntMeasDispCL.FUNCTION_NAME, (String) null,
                DialogConstants.BUTTON_KIND_OK,
                DialogConstants.MESSAGE_KIND_ERROR,
                MESSAGE_ID_CONNECT_EXCEPTION, MESSAGE_PARAM);
        } catch (Exception e) {
            // システム異常ログを出力
            FatalErrorLogHelper logHelper = new FatalErrorLogHelper();
            logHelper.setExecutorName(RegIntMeasDispCL.FUNCTION_NAME);
            logHelper.setUserId((ClientCommonInfo.getInstance()).getUserId());
            logHelper.setMessageId(MESSAGE_ID_EXCEPTION);
            logHelper.setException(e);
            logHelper.writeLog();

            // 上記以外の異常が発生
            this.dialog = BaseDialog.createDialog(regIntMeasDispCL,
                RegIntMeasDispCL.FUNCTION_NAME, (String) null,
                DialogConstants.BUTTON_KIND_OK,
                DialogConstants.MESSAGE_KIND_ERROR, MESSAGE_ID_EXCEPTION);
        }
    }


    /**
     * <p>[概 要] 設備状態一時記録要求処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 常に false
     * @throws ClientTimeoutException 通信異常（タイムアウト）の場合
     * @throws ConnectException 通信異常（接続異常）の場合
     */
    protected boolean sendReceive() throws ClientTimeoutException,
        ConnectException {

        EquipStatTmpRecReqMsgBO equipStatTmpRecReqMsgBO = new EquipStatTmpRecReqMsgBO();
        // 電文ＩＤの設定
        equipStatTmpRecReqMsgBO.setMessageId(AbstractRegIntMeasDispReqMsgBO.MESSAGE_ID);
        // 送信元機能ＩＤの設定
        equipStatTmpRecReqMsgBO.setSenderFunctionId(RegIntMeasDispCL.FUNCTION_ID);

        // 送信元機能名の設定
        equipStatTmpRecReqMsgBO.setSenderFunctionName(RegIntMeasDispCL.FUNCTION_NAME);
        InstBilInfoBO bilInfo = regIntMeasDispCL.getInstBilInfoBO();
        // ビルIDを設定
        equipStatTmpRecReqMsgBO.setBillId(bilInfo.getBillId());

        // 組織アカウント名称を設定
        equipStatTmpRecReqMsgBO.setStrNm(ClientCommonInfo.getInstance().getUserName());

        // 分岐タイプ（一時記録ボタン押下処理）の設定
        equipStatTmpRecReqMsgBO.setDesisionType(AbstractRegIntMeasDispReqMsgBO.DESISION_TYPE_P_8);

        // 東西OPC識別CD
        equipStatTmpRecReqMsgBO.setOpcSbtCd(bilInfo.getOpssbtCd());

        //  画面ＩＤ＋枝番（６桁）の設定
        equipStatTmpRecReqMsgBO.setGamenId(regIntMeasDispCL.getGamenId());

        InstBilInfoBO instBilInfo = regIntMeasDispCL.getInstBilInfoBO();
        ClientCommonInfo clientCommonInfo = ClientCommonInfo.getInstance();
        //ユーザ区分名称に端末共通情報・端末種別名称を設定
        equipStatTmpRecReqMsgBO.setUserkbnNm(clientCommonInfo.getTermKindName());
        //ブロック支店ＣＤに画面に表示しているビルのブロック支店ＣＤを設定
        equipStatTmpRecReqMsgBO.setSitenCd(instBilInfo.getSitenCd());
        //県域支店ＣＤに画面に表示しているビルの県域支店ＣＤを設定
        equipStatTmpRecReqMsgBO.setEigyoCd(instBilInfo.getEigyoCd());
        //サービスセンタＣＤに画面に表示しているビルのサービスセンタＣＤを設定
        equipStatTmpRecReqMsgBO.setScCd(instBilInfo.getScCd());
        //ビル名称に画面に表示しているビルのビル名称を設定
        equipStatTmpRecReqMsgBO.setBillNm(instBilInfo.getBillNm());
        //資産管理会社ＣＤ（ビル）に画面に表示しているビルの資産管理会社ＣＤを設定
        equipStatTmpRecReqMsgBO.setSisnkaiBiCd(instBilInfo.getSisnkaiCd());

        if (MHH.isDebug()) {
            MHH.debug(String.valueOf(equipStatTmpRecReqMsgBO));
        }

        // 非常中パスの同期処理
        ICsMessage csMessage = CommunicationClient.getInstance().sendReceiveByTempraryPath(
            equipStatTmpRecReqMsgBO);

        if (MHH.isDebug()) {
            MHH.debug(String.valueOf(csMessage));
        }

        // メッセージIDを判定
        if (AbstractRegIntMeasDispReqMsgBO.MESSAGE_ID.equals(csMessage.getMessageId())) {

            // 応答電文を取得
            EquipStatTmpRecReplyMsgBO equipStatTmpRecReplyMsgBO = (EquipStatTmpRecReplyMsgBO) csMessage;
            // メッセージＩＤの設定
            if (equipStatTmpRecReplyMsgBO.isProcessResultNormal()) {
                // 結果が正常のとき

                // CWK2-0016S後 追加行
                this.regIntMeasDispCL.setEnabledEquipmentStateComparison(true);
                
                // ダイアログを設定
                dialog = BaseDialog.createDialog(this.regIntMeasDispCL,
                    RegIntMeasDispCL.FUNCTION_NAME,
                    equipStatTmpRecReplyMsgBO.getOccurenceTimeStamp(),
                    DialogConstants.BUTTON_KIND_OK,
                    DialogConstants.MESSAGE_KIND_INFORMATION,
                    equipStatTmpRecReplyMsgBO.getDialogMessageId(),
                    equipStatTmpRecReplyMsgBO.getDialogMessage());
                return true;
            } else {
                // 結果が正常以外のとき

                // ダイアログを設定
                dialog = BaseDialog.createDialog(this.regIntMeasDispCL,
                    RegIntMeasDispCL.FUNCTION_NAME,
                    equipStatTmpRecReplyMsgBO.getOccurenceTimeStamp(),
                    DialogConstants.BUTTON_KIND_OK,
                    DialogConstants.MESSAGE_KIND_ERROR,
                    equipStatTmpRecReplyMsgBO.getDialogMessageId(),
                    equipStatTmpRecReplyMsgBO.getDialogMessage());
            }
        } else {
            throw new ConnectException("no such message id ["
                + csMessage.getMessageId() + "]");
        }
        return false;
    }

    /**
     * <p>[概 要] 終了処理を実行します。</p>
     * <p>[詳 細] 必要な場合のみ使用します。</p>
     * <p>[備 考] 処理中ダイアログを消去後の処理です。</p>
     */
    protected void terminate() {

        if (this.dialog != null) {
            // ダイアログが存在するとき

            SwingUtilities.invokeLater(new Runnable() {

                public void run() {

                    // ダイアログを表示
                    dialog.showDialog();
                }
            });
        }
    }
}

/*
 * $Log: TmpRecButtomPushEventThread.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */