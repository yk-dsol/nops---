package jp.co.ntt_f.ops.client.operation.remotectrl.remotectrlsetup.remotectrlsetup;

import javax.swing.SwingUtilities;
import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.client.base.control.ClientCommonInfo;
import jp.co.ntt_f.ops.client.base.exception.ClientTimeoutException;
import jp.co.ntt_f.ops.client.base.exception.ConnectException;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseDialog;
import jp.co.ntt_f.ops.client.base.net.CommunicationClient;
import jp.co.ntt_f.ops.client.common.constants.DialogConstants;
import jp.co.ntt_f.ops.message.cs.common.utihonkoseisrch.UtiHonKoseiInfoReqMsgBO;
import jp.co.ntt_f.ops.message.cs.common.utihonkoseisrch.UtiHonKoseiInfoRsltMsgBO;
import jp.co.ntt_f.ops.message.cs.remotectrl.remotectrlsetup.remotectrlsetup.AbstractRemoteCtrlSetupRequestMsgBO;
import jp.co.ntt_f.ops.message.cs.remotectrl.remotectrlsetup.remotectrlsetup.BarcdNumSrchReqMsgBO;
import jp.co.ntt_f.ops.message.cs.remotectrl.remotectrlsetup.remotectrlsetup.BarcdNumSrchResMsgBO;
import jp.co.ntt_f.ops.message.cs.remotectrl.remotectrlsetup.remotectrlsetup.BillInfoBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;


/**
 * <p>[概 要] バーコード番号検索ボタン押下のイベント処理を非同期で行う為のスレッドです。</p>
 * <p>[詳 細] バーコード番号検索ボタン押下時に呼ばれます。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, JClass 6.3</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 福井 紀隆
 */
final class BarcodeNumberSearchEventThread extends
                AbstractRemoteCtrlSetupEventThread {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: BarcodeNumberSearchEventThread.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * デバッグログを出力するための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
                    .getMessageHandlingHelper(BarcodeNumberSearchEventThread.class);


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newframeCL 遠隔制御設定画面
     */
    protected BarcodeNumberSearchEventThread(RemoteCtrlSetupCL newframeCL) {

        super(newframeCL);
    }


    /**
     * <p>[概 要] 選択状態だった監視装置IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSelectedSotiId 選択状態だった監視装置ID
     */
    public void setSelectedSotiId(String newSelectedSotiId) {

        selectedSotiId = newSelectedSotiId;
    }


    /**
     * <p>[概 要] バーコード番号検索処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param utiHonKoseiInfoRsltMsgBO 内訳本体／構成品情報応答電文
     * @return 正常終了時は true
     * @throws ClientTimeoutException 応答タイムアウトの場合
     * @throws ConnectException 接続例外の場合
     */
    protected boolean sendReceive2(
                    UtiHonKoseiInfoRsltMsgBO utiHonKoseiInfoRsltMsgBO)
                    throws ClientTimeoutException, ConnectException {

        // バーコード番号検索要求電文を生成
        BarcdNumSrchReqMsgBO barcdNumSrchReqMsgBO = new BarcdNumSrchReqMsgBO();

        // メッセージＩＤの設定
        barcdNumSrchReqMsgBO.setMessageId(BarcdNumSrchReqMsgBO.MESSAGE_ID);

        // デシジョンポイントの分岐の設定
        if (super.selectedSotiId != null) {
            barcdNumSrchReqMsgBO.setDesisionType(AbstractRemoteCtrlSetupRequestMsgBO.DESISION_TYPE_P_2);
        } else {
            barcdNumSrchReqMsgBO.setDesisionType(AbstractRemoteCtrlSetupRequestMsgBO.DESISION_TYPE_P_1);
        }

        // 端末共通情報を取得
        ClientCommonInfo commonInfo = ClientCommonInfo.getInstance();

        // 東西識別の設定
        // 端末属性が”全国監視端末”の場合、またはユーザ区分が”お客様端末”の場合
        if (commonInfo.isAllAreasClient() || commonInfo.isCustomerUser()) {

            barcdNumSrchReqMsgBO.setOpcSbtCd(utiHonKoseiInfoRsltMsgBO.getOpcSbtCd());

        } else {

            barcdNumSrchReqMsgBO.setOpcSbtCd(
                            Integer.parseInt(commonInfo.getConnOpcKbn()));
        }

        // 送信元機能ＩＤの設定
        barcdNumSrchReqMsgBO.setSenderFunctionId(RemoteCtrlSetupCL.FUNCTION_ID);

        // 送信元機能名の設定
        barcdNumSrchReqMsgBO
                        .setSenderFunctionName(RemoteCtrlSetupCL.FUNCTION_NAME);

        // 監視装置ＩＤを設定
        barcdNumSrchReqMsgBO.setSotiId(utiHonKoseiInfoRsltMsgBO.getSotiId());
        if (MHH.isDebug()) {
            MHH.debug(String.valueOf(barcdNumSrchReqMsgBO));
        }
        // 接続
        ICsMessage csMessage = CommunicationClient.getInstance()
                        .sendReceiveByTempraryPath(barcdNumSrchReqMsgBO);

        if (MHH.isDebug()) {
            MHH.debug(String.valueOf(csMessage));
        }
        // メッセージIDを判定
        if (csMessage.getMessageId().equals(BarcdNumSrchReqMsgBO.MESSAGE_ID)) {
            // バーコード番号検索応答電文を取得
            final BarcdNumSrchResMsgBO barcdNumSrchResMsgBO = (BarcdNumSrchResMsgBO) csMessage;

            // バッファリング用テーブルの情報を更新する
            remoteCtrlSetupCL.setEquipInfo(barcdNumSrchResMsgBO.getBillInfoBO(),
                    barcdNumSrchResMsgBO.getEquipInfoBO());

            if (barcdNumSrchResMsgBO.isProcessResultNormal()) {
                // 結果が正常のとき

                SwingUtilities.invokeLater(new Runnable() {

                    public void run() {
                        remoteCtrlSetupCL.clearFrameData();
                        // ビル情報を画面に反映
                        BillInfoBO billInfo = barcdNumSrchResMsgBO.getBillInfoBO();
                        remoteCtrlSetupCL.setBillInfo(billInfo);
                        // スプレッドシートを切替
                        remoteCtrlSetupCL.switchTable();
                        // コンボボックス選択状態を画面に反映
                        remoteCtrlSetupCL.setSelectedItem(selectedItemSotign,
                                selectedItemFloor, selectedItemSisnkai);
                        // 装置の選択状態を画面に反映
                        remoteCtrlSetupCL.setSelectedRow(selectedSotiId);
                    }
                });
                return true;
            } else {
                // 結果が正常以外のとき
                // テーブル情報をクリア
                remoteCtrlSetupCL.clearTableData();

                // ダイアログを設定
                this.dialog = BaseDialog.createDialog(super.remoteCtrlSetupCL,
                                RemoteCtrlSetupCL.FUNCTION_NAME,
                                barcdNumSrchResMsgBO.getOccurenceTimeStamp(),
                                DialogConstants.BUTTON_KIND_OK,
                                DialogConstants.MESSAGE_KIND_ERROR,
                                barcdNumSrchResMsgBO.getDialogMessageId(),
                                barcdNumSrchResMsgBO.getDialogMessage());

                return false;
            }
        } else {
            throw new ConnectException("no such message id ["
                            + csMessage.getMessageId() + "]");
        }
    }


    /**
     * <p>[概 要] 内訳本体／構成品検索、東西ＯＰＣ識別処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 正常終了時は true
     * @throws ClientTimeoutException 応答タイムアウトの場合
     * @throws ConnectException 接続例外の場合
     */
    protected boolean sendReceive() throws ClientTimeoutException,
                    ConnectException {

        UtiHonKoseiInfoReqMsgBO utiHonKoseiInfoReqMsgBO = new UtiHonKoseiInfoReqMsgBO();
        // テキストフィールドに入力されたバーコード番号
        String barcodeNumber = super.remoteCtrlSetupCL.getBarcodeNumber();
        utiHonKoseiInfoReqMsgBO.setMessageId(UtiHonKoseiInfoReqMsgBO.MESSAGE_ID);
        IRemoteCtrlSetupReceParamCP cp = super.remoteCtrlSetupCL.getCp();
        // 東西識別の設定
        utiHonKoseiInfoReqMsgBO.setOpcSbtCd(cp.getOpssbtCd());

        // 送信元機能ＩＤの設定
        utiHonKoseiInfoReqMsgBO
                        .setSenderFunctionId(RemoteCtrlSetupCL.FUNCTION_ID);

        // 送信元機能名の設定
        utiHonKoseiInfoReqMsgBO
                        .setSenderFunctionName(RemoteCtrlSetupCL.FUNCTION_NAME);

        // バーコード番号の設定
        utiHonKoseiInfoReqMsgBO.setBarcode(barcodeNumber);

        // 非常中パスの同期処理
        ICsMessage csMessage = CommunicationClient.getInstance()
                        .sendReceiveByTempraryPath(utiHonKoseiInfoReqMsgBO);

        // メッセージIDを判定
        if (UtiHonKoseiInfoReqMsgBO.MESSAGE_ID.equals(csMessage.getMessageId())) {

            // 応答電文を取得
            UtiHonKoseiInfoRsltMsgBO utiHonKoseiInfoRsltMsgBO = (UtiHonKoseiInfoRsltMsgBO) csMessage;
            // メッセージＩＤの設定
            if (utiHonKoseiInfoRsltMsgBO.isProcessResultNormal()) {
                // 結果が正常のとき

                // バーコード番号検索処理
                return sendReceive2(utiHonKoseiInfoRsltMsgBO);
            } else {
                // 結果が正常以外のとき
                // テーブル情報をクリア
                remoteCtrlSetupCL.clearTableData();

                // ダイアログを設定
                this.dialog = BaseDialog.createDialog(super.remoteCtrlSetupCL,
                                RemoteCtrlSetupCL.FUNCTION_NAME,
                                utiHonKoseiInfoRsltMsgBO
                                                .getOccurenceTimeStamp(),
                                DialogConstants.BUTTON_KIND_OK,
                                DialogConstants.MESSAGE_KIND_ERROR,
                                utiHonKoseiInfoRsltMsgBO.getDialogMessageId(),
                                utiHonKoseiInfoRsltMsgBO.getDialogMessage());
                return false;
            }
        } else {
            throw new ConnectException("no such message id ["
                            + csMessage.getMessageId() + "]");
        }
    }
}

/*
 * $Log: BarcodeNumberSearchEventThread.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */