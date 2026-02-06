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
import jp.co.ntt_f.ops.message.cs.remotectrl.remotectrlsetup.remotectrlsetup.InputHistoryGetReqMsgBO;
import jp.co.ntt_f.ops.message.cs.remotectrl.remotectrlsetup.remotectrlsetup.InputHistoryGetResMsgBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;


/**
 * <p>[概 要] 入力履歴ボタンが押されたときのイベント処理を非同期で行う為のスレッドです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, JClass 6.3</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 平田 幸士
 */
final class InputHistoryEventThread extends
                AbstractRemoteCtrlSetupEventThread {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: InputHistoryEventThread.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * デバッグログを出力するための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
                    .getMessageHandlingHelper(InputHistoryEventThread.class);


    /**
     * ビル情報です。
     */
    private BillInfoBO billInfo;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param remoteCtrlSetupCL 遠隔制御設定画面
     */
    public InputHistoryEventThread(RemoteCtrlSetupCL remoteCtrlSetupCL) {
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
     * <p>[概 要] 選択状態だった監視装置IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSelectedSotiId 選択状態だった監視装置ID
     */
    public void setSelectedSotiId(String newSelectedSotiId) {

        selectedSotiId = newSelectedSotiId;
    }

    /**
     * <p>[概 要] ビル検索画面受け取りパラメータを画面のビル情報パネルに反映します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBillInfo ビル情報
     */
    void setBillInfo(BillInfoBO newBillInfo) {
        billInfo = newBillInfo;
    }

    /**
     * <p>[概 要] ビル情報を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビル情報
     */
    public BillInfoBO getBillInfo() {
        return billInfo;
    }

    /**
     * <p>[概 要] 入力履歴ボタン押下制御処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 正常終了時は true
     * @throws ClientTimeoutException 応答タイムアウトの場合
     * @throws ConnectException 接続例外の場合
     */
    protected boolean sendReceive() throws ClientTimeoutException,
                    ConnectException {

        // 要求電文を生成
        InputHistoryGetReqMsgBO inputHistoryGetReqMsgBO = new InputHistoryGetReqMsgBO();

        // メッセージＩＤを設定
        inputHistoryGetReqMsgBO.setMessageId(InputHistoryGetReqMsgBO.MESSAGE_ID);

        // 東西識別を設定
        inputHistoryGetReqMsgBO.setOpcSbtCd(billInfo.getOpssbtCd());

        // 送信元機能ＩＤを設定
        inputHistoryGetReqMsgBO.setSenderFunctionId(RemoteCtrlSetupCL.FUNCTION_ID);

        // 送信元機能名を設定
        inputHistoryGetReqMsgBO.setSenderFunctionName(RemoteCtrlSetupCL.FUNCTION_NAME);

        // デシジョンポイントの分岐を設定
        inputHistoryGetReqMsgBO.setDesisionType(AbstractRemoteCtrlSetupRequestMsgBO.DESISION_TYPE_P_2);

        // ビルＩＤを設定
        inputHistoryGetReqMsgBO.setBillId(billInfo.getBillId());
        // 装置群ＣＤを設定
        inputHistoryGetReqMsgBO.setSotignCd(selectedItemSotign);
        // 設置フロアＣＤを設定
        inputHistoryGetReqMsgBO.setFloorCd(selectedItemFloor);
        // 資産管理会社ＣＤを設定
        inputHistoryGetReqMsgBO.setSisnkaiCd(selectedItemSisnkai);

        if (MHH.isDebug()) {
            MHH.debug(String.valueOf(inputHistoryGetReqMsgBO));
        }
        // 一時パスで送受信
        ICsMessage csMessage = CommunicationClient.getInstance()
                        .sendReceiveByTempraryPath(inputHistoryGetReqMsgBO);

        if (MHH.isDebug()) {
            MHH.debug(String.valueOf(csMessage));
        }
        // メッセージIDを判定
        if (csMessage.getMessageId().equals(
                InputHistoryGetReqMsgBO.MESSAGE_ID)) {

            // 応答電文を取得
            final InputHistoryGetResMsgBO inputHistoryGetResMsgBO = (InputHistoryGetResMsgBO) csMessage;

            if (inputHistoryGetResMsgBO.isProcessResultNormal()) {
                // 結果が正常の場合

                // バッファリング用テーブルの情報を更新する
                billInfo = inputHistoryGetResMsgBO.getBillInfoBO();
                remoteCtrlSetupCL.setEquipInfo(billInfo,
                        inputHistoryGetResMsgBO.getEquipInfoBO());

                SwingUtilities.invokeLater(new Runnable() {

                    public void run() {
                        remoteCtrlSetupCL.clearFrameData();
                        // ビル情報を画面に反映
                        remoteCtrlSetupCL.setBillInfo(billInfo);
                        // スプレッドシートを切替
                        remoteCtrlSetupCL.switchTable();
                        // コンボボックス項目を画面に反映
                        remoteCtrlSetupCL.setDropDownList(
                                inputHistoryGetResMsgBO.getSotignList(),
                                inputHistoryGetResMsgBO.getFloorList(),
                                inputHistoryGetResMsgBO.getSisnkaiList());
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
                                inputHistoryGetResMsgBO.getOccurenceTimeStamp(),
                                DialogConstants.BUTTON_KIND_OK,
                                DialogConstants.MESSAGE_KIND_ERROR,
                                inputHistoryGetResMsgBO.getDialogMessageId(),
                                inputHistoryGetResMsgBO.getDialogMessage());
                return false;
            }
        } else {
            throw new ConnectException("no such message id ["
                            + csMessage.getMessageId() + "]");
        }
    }
}

/*
 * $Log: InputHistoryEventThread.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */