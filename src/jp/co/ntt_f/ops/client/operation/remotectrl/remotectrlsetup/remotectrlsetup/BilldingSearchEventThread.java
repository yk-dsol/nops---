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
import jp.co.ntt_f.ops.message.cs.remotectrl.remotectrlsetup.remotectrlsetup.EquipInfoGetReqMsgBO;
import jp.co.ntt_f.ops.message.cs.remotectrl.remotectrlsetup.remotectrlsetup.EquipInfoGetResMsgBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;


/**
 * <p>[概 要] ビル検索画面より選択されたときのイベント処理を非同期で行う為のスレッドです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, JClass 6.3</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 福井 紀隆
 */
class BilldingSearchEventThread extends AbstractRemoteCtrlSetupEventThread {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: BilldingSearchEventThread.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * デバッグログを出力するための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
                    .getMessageHandlingHelper(BilldingSearchEventThread.class);


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param remoteCtrlSetupCL 遠隔制御設定画面
     */
    public BilldingSearchEventThread(RemoteCtrlSetupCL remoteCtrlSetupCL) {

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
        EquipInfoGetReqMsgBO equipInfoGetReqMsgBO = new EquipInfoGetReqMsgBO();

        // メッセージＩＤを設定
        equipInfoGetReqMsgBO.setMessageId(EquipInfoGetReqMsgBO.MESSAGE_ID);

        // 送信元機能ＩＤを設定
        equipInfoGetReqMsgBO.setSenderFunctionId(RemoteCtrlSetupCL.FUNCTION_ID);

        // 送信元機能名を設定
        equipInfoGetReqMsgBO.setSenderFunctionName(RemoteCtrlSetupCL.FUNCTION_NAME);

        // デシジョンポイントの分岐を設定
        if (super.selectedSotiId != null) {
            equipInfoGetReqMsgBO.setDesisionType(AbstractRemoteCtrlSetupRequestMsgBO.DESISION_TYPE_P_2);
        } else {
            equipInfoGetReqMsgBO.setDesisionType(AbstractRemoteCtrlSetupRequestMsgBO.DESISION_TYPE_P_1);
        }

        BillInfoBO billInfo = remoteCtrlSetupCL.getBillInfo();

        // 東西識別を設定
        equipInfoGetReqMsgBO.setOpcSbtCd(billInfo.getOpssbtCd());

        // ビルＩＤを設定
        equipInfoGetReqMsgBO.setBillId(billInfo.getBillId());

        if (MHH.isDebug()) {
            MHH.debug(String.valueOf(equipInfoGetReqMsgBO));
        }
        // 接続
        ICsMessage csMessage = CommunicationClient.getInstance()
                        .sendReceiveByTempraryPath(equipInfoGetReqMsgBO);

        if (MHH.isDebug()) {
            MHH.debug(String.valueOf(csMessage));
        }
        // メッセージIDを判定
        if (csMessage.getMessageId().equals(EquipInfoGetReqMsgBO.MESSAGE_ID)) {

            final EquipInfoGetResMsgBO equipInfoGetResMsgBO = (EquipInfoGetResMsgBO) csMessage;

            // バッファリング用テーブルの情報を更新する
            remoteCtrlSetupCL.setEquipInfo(equipInfoGetResMsgBO.getBillInfoBO(),
                    equipInfoGetResMsgBO.getEquipInfoBO());

            if (equipInfoGetResMsgBO.isProcessResultNormal()) {
                // 結果が正常のとき

                SwingUtilities.invokeLater(new Runnable() {

                    public void run() {
                        remoteCtrlSetupCL.clearFrameData();
                        // ビル情報を画面に反映
                        BillInfoBO billInfo = equipInfoGetResMsgBO.getBillInfoBO();
                        remoteCtrlSetupCL.setBillInfo(billInfo);
                        // スプレッドシートを切替
                        remoteCtrlSetupCL.switchTable();
                        // コンボボックス項目を画面に反映
                        remoteCtrlSetupCL.setDropDownList(
                                        equipInfoGetResMsgBO.getSotignList(),
                                        equipInfoGetResMsgBO.getFloorList(),
                                        equipInfoGetResMsgBO.getSisnkaiList());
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
                                equipInfoGetResMsgBO.getOccurenceTimeStamp(),
                                DialogConstants.BUTTON_KIND_OK,
                                DialogConstants.MESSAGE_KIND_ERROR,
                                equipInfoGetResMsgBO.getDialogMessageId(),
                                equipInfoGetResMsgBO.getDialogMessage());
                return false;
            }
        } else {
            throw new ConnectException("no such message id ["
                            + csMessage.getMessageId() + "]");
        }
    }
}

/*
 * $Log: BilldingSearchEventThread.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */