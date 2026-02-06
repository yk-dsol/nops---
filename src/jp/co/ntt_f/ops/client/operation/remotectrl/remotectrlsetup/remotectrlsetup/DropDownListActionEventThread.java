package jp.co.ntt_f.ops.client.operation.remotectrl.remotectrlsetup.remotectrlsetup;

import javax.swing.SwingUtilities;
import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.client.base.exception.ClientTimeoutException;
import jp.co.ntt_f.ops.client.base.exception.ConnectException;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseDialog;
import jp.co.ntt_f.ops.client.base.net.CommunicationClient;
import jp.co.ntt_f.ops.client.common.constants.DialogConstants;
import jp.co.ntt_f.ops.message.cs.remotectrl.remotectrlsetup.remotectrlsetup.AbstractRemoteCtrlSetupRequestMsgBO;
import jp.co.ntt_f.ops.message.cs.remotectrl.remotectrlsetup.remotectrlsetup.BillInfoBO;
import jp.co.ntt_f.ops.message.cs.remotectrl.remotectrlsetup.remotectrlsetup.DropDownListItemGetReqMsgBO;
import jp.co.ntt_f.ops.message.cs.remotectrl.remotectrlsetup.remotectrlsetup.DropDownListItemGetResMsgBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;


/**
 * <p>[概 要] ドロップダウンリストが変更されたときのイベント処理を非同期で行う為のスレッドです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, JClass 6.3</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 福井 紀隆
 */
final class DropDownListActionEventThread extends
                AbstractRemoteCtrlSetupEventThread {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: DropDownListActionEventThread.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * デバッグログを出力するための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
                    .getMessageHandlingHelper(DropDownListActionEventThread.class);


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param remoteCtrlSetupCL 遠隔制御設定画面
     */
    public DropDownListActionEventThread(RemoteCtrlSetupCL remoteCtrlSetupCL) {

        super(remoteCtrlSetupCL);
    }


    /**
     * <p>[概 要] 選択状態だった設備群コンボボックスアイテムのコードを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSelectedItemSotign 選択だった設備群コンボボックスアイテムのコード
     */
    public void setSelectedItemSotign(int newSelectedItemSotign) {

        super.selectedItemSotign = newSelectedItemSotign;
    }


    /**
     * <p>[概 要] 選択状態だったフロアコンボボックスアイテムのコードを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSelectedItemFloor 選択だったフロアコンボボックスアイテムのコード
     */
    public void setSelectedItemFloor(int newSelectedItemFloor) {

        super.selectedItemFloor = newSelectedItemFloor;
    }


    /**
     * <p>[概 要] 選択状態だった資産管理会社コンボボックスアイテムのコードを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSelectedItemSisnkai 選択だった資産管理会社コンボボックスアイテムのコード
     */
    public void setSelectedItemSisnkai(int newSelectedItemSisnkai) {

        super.selectedItemSisnkai = newSelectedItemSisnkai;
    }


    /**
     * <p>[概 要] 設備情報取得処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 正常終了時は true
     * @throws ClientTimeoutException 応答タイムアウトの場合
     * @throws ConnectException 接続例外の場合
     */
    protected boolean sendReceive() throws ClientTimeoutException,
                    ConnectException {

        // 設備情報取得要求電文を生成
        DropDownListItemGetReqMsgBO dropDownListItemGetReqMsgBO = new DropDownListItemGetReqMsgBO();

        // メッセージＩＤを設定
        dropDownListItemGetReqMsgBO
                        .setMessageId(DropDownListItemGetReqMsgBO.MESSAGE_ID);

        BillInfoBO billInfo = remoteCtrlSetupCL.getBillInfo();

        // 東西識別を設定
        dropDownListItemGetReqMsgBO.setOpcSbtCd(billInfo.getOpssbtCd());

        // 送信元機能ＩＤを設定
        dropDownListItemGetReqMsgBO
                        .setSenderFunctionId(RemoteCtrlSetupCL.FUNCTION_ID);

        // 送信元機能名を設定
        dropDownListItemGetReqMsgBO
                        .setSenderFunctionName(RemoteCtrlSetupCL.FUNCTION_NAME);

        // デシジョンポイントの分岐を設定
        dropDownListItemGetReqMsgBO
                        .setDesisionType(AbstractRemoteCtrlSetupRequestMsgBO.DESISION_TYPE_P_3);

        // ビルＩＤを設定
        dropDownListItemGetReqMsgBO.setBillId(billInfo.getBillId());
        // 装置群ＣＤを設定
        dropDownListItemGetReqMsgBO.setSotignCd(selectedItemSotign);
        // 設置フロアＣＤを設定
        dropDownListItemGetReqMsgBO.setFloorCd(selectedItemFloor);
        // 資産管理会社ＣＤを設定
        dropDownListItemGetReqMsgBO.setSisnkaiCd(selectedItemSisnkai);

        if (MHH.isDebug()) {
            MHH.debug(String.valueOf(dropDownListItemGetReqMsgBO));
        }
        // 一時パスで送受信
        ICsMessage csMessage = CommunicationClient.getInstance()
                        .sendReceiveByTempraryPath(dropDownListItemGetReqMsgBO);

        if (MHH.isDebug()) {
            MHH.debug(String.valueOf(csMessage));
        }
        // メッセージIDを判定
        if (csMessage.getMessageId().equals(
                        DropDownListItemGetReqMsgBO.MESSAGE_ID)) {

            // ドロップダウンリスト項目取得応答電文を取得
            final DropDownListItemGetResMsgBO dropDownListItemGetResMsgBO = (DropDownListItemGetResMsgBO) csMessage;

            if (dropDownListItemGetResMsgBO.isProcessResultNormal()) {
                // 結果が正常の場合

                // バッファリング用テーブルの情報を更新する
                remoteCtrlSetupCL.setEquipInfo(remoteCtrlSetupCL.getBillInfo(),
                        dropDownListItemGetResMsgBO.getEquipInfoBO());

                SwingUtilities.invokeLater(new Runnable() {

                    public void run() {
                        remoteCtrlSetupCL.clearFrameData();
                        // ビル情報を画面に反映
                        remoteCtrlSetupCL.setBillInfo(remoteCtrlSetupCL.getBillInfo());
                        // スプレッドシートを切替
                        remoteCtrlSetupCL.switchTable();
                        // コンボボックス項目を画面に反映
                        remoteCtrlSetupCL.setDropDownList(
                                dropDownListItemGetResMsgBO.getSotignList(),
                                dropDownListItemGetResMsgBO.getFloorList(),
                                dropDownListItemGetResMsgBO.getSisnkaiList());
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
                this.dialog = BaseDialog.createDialog(remoteCtrlSetupCL,
                                RemoteCtrlSetupCL.FUNCTION_NAME,
                                dropDownListItemGetResMsgBO
                                                .getOccurenceTimeStamp(),
                                DialogConstants.BUTTON_KIND_OK,
                                DialogConstants.MESSAGE_KIND_ERROR,
                                dropDownListItemGetResMsgBO
                                                .getDialogMessageId(),
                                dropDownListItemGetResMsgBO.getDialogMessage());
                return false;
            }
        } else {
            throw new ConnectException("no such message id ["
                            + csMessage.getMessageId() + "]");
        }
    }
}

/*
 * $Log: DropDownListActionEventThread.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */