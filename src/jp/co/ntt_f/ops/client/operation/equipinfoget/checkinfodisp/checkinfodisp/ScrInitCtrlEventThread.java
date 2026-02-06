package jp.co.ntt_f.ops.client.operation.equipinfoget.checkinfodisp.checkinfodisp;

import javax.swing.SwingUtilities;
import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.client.base.control.ClientCommonInfo;
import jp.co.ntt_f.ops.client.base.exception.ClientTimeoutException;
import jp.co.ntt_f.ops.client.base.exception.ConnectException;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseDialog;
import jp.co.ntt_f.ops.client.base.net.CommunicationClient;
import jp.co.ntt_f.ops.client.common.constants.DialogConstants;
import jp.co.ntt_f.ops.message.cs.equipinfoget.checkinfodisp.checkinfodisp.AbstractCheckInfoDispRequestMsgBO;
import jp.co.ntt_f.ops.message.cs.equipinfoget.checkinfodisp.checkinfodisp.CheckInfoGetReqMsgBO;
import jp.co.ntt_f.ops.message.cs.equipinfoget.checkinfodisp.checkinfodisp.CheckInfoGetRsltMsgBO;
import jp.co.ntt_f.ops.message.cs.equipinfoget.checkinfodisp.checkinfodisp.EventHistoryInfoBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;


/**
 * <p>[概 要] 初期情報取得イベントスレッドです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, JClass 6.3</p>
 * <p>[履 歴] 2006/05/15 CWK2-0005 FC 対応</p>
 * <p>[履 歴] 2007/01/23 v2_2-22 変更</p>
 * <p>[履 歴] 2007/02/09 CW22-5003 SI 修正</p>
 * <p>Copyright(c) 2005,2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 福井 紀隆 初版
 * @author 2006/05/15 伊藤 正顕 CWK2-0005 FC 故障改修
 * @author 2007/01/23 野崎 啓史 v2_2-22 変更
 * @author 2007/02/09 野崎 啓史 CW22-5003 SI 設計変更
 */
public class ScrInitCtrlEventThread extends AbstractCheckInfoDispEventThread {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: ScrInitCtrlEventThread.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * デバッグログを出力するための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
                    .getMessageHandlingHelper(ScrInitCtrlEventThread.class);


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newframeCL 診断情報表示画面
     */
    public ScrInitCtrlEventThread(CheckInfoDispCL newframeCL) {

        super(newframeCL);
    }


    /**
     * <p>[概 要] 診断情報取得処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 正常終了時は true
     * @throws ClientTimeoutException 応答タイムアウトの場合
     * @throws ConnectException 接続例外の場合
     */
    protected boolean sendReceive() throws ClientTimeoutException,
                    ConnectException {

        //CW22-5003SI 追加行
        frameCL.closeFlg = true;

        // 診断情報取得要求電文を生成
        CheckInfoGetReqMsgBO requestMessage = new CheckInfoGetReqMsgBO();

        // メッセージＩＤを設定
        requestMessage
                        .setMessageId(AbstractCheckInfoDispRequestMsgBO.MESSAGE_ID);

        // 診断情報表示画面受取パラメータ
        ICheckInfoDispCP cp = frameCL.getCheckInfoDispReqCP();

        // 東西識別を設定
        requestMessage.setOpcSbtCd(cp.getOpssbtCd());

        // 送信元機能ＩＤを設定
        requestMessage.setSenderFunctionId(CheckInfoDispCL.FUNCTION_ID);

        // 送信元機能名を設定
        requestMessage.setSenderFunctionName(CheckInfoDispCL.FUNCTION_NAME);

        // ユーザ区分名称に端末共通情報・端末種別名称を設定
        requestMessage.setUserkbnNm(ClientCommonInfo.getInstance().getTermKindName());

        // 監視装置ＩＤを設定
        requestMessage.setSotiId(cp.getSotiId());

        // 子監視装置ＩＤを設定
        requestMessage.setKoSotiId(cp.getKoSotiId());

        // 診断グループ識別を設定
        requestMessage.setShindanG(cp.getShindanG());

        //v2_2-22 追加開始
        // 診断情報単位
        if (cp.getShindanG() != null) {
            requestMessage.setCheckInfoUnit(null);
        } else if (cp.getKoSotiId() != null) {
            requestMessage.setCheckInfoUnit(cp.getKoSotiId());
        } else {
            requestMessage.setCheckInfoUnit(cp.getSotiId());
        }

        // 操作履歴登録用情報
        requestMessage.setEventHistoryInfoBo(editEventHistoryInfo(cp));
        //v2_2-22 追加終了

        // デシジョンポイントの分岐を設定
        requestMessage.setDesisionType(AbstractCheckInfoDispRequestMsgBO.DESISION_TYPE_P_1);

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
                        //                .getSubordntCheckInfo();
                        //frameCL.updateEquipInfo(checkInfo, subordntCheckInfo);
                        frameCL.updateEquipInfo(responseMessage.getSubordntCheckInfo()
                                , checkInfoUnit
                                , responseMessage.getMessageNyu());
                        //v2_2-22 変更終了
                    }
                });
                //CW22-5003SI 追加行
                frameCL.closeFlg = false;
                return true;

            //v2_2-22 追加開始
            } else if (CheckInfoGetRsltMsgBO.NO_DATA.equals(responseMessage.getProcessResult())) {
                // 結果が該当データ無しのとき
                int messageKind = DialogConstants.MESSAGE_KIND_WARNING;
                if (CheckInfoGetRsltMsgBO.MESSAGE_ID_CC06001.equals(responseMessage.getDialogMessageId())) {
                    messageKind = DialogConstants.MESSAGE_KIND_INFORMATION;
                }
                //診断情報単位を設定
                final String shindanG = requestMessage.getShindanG();
                SwingUtilities.invokeLater(new Runnable() {
                    public void run() {
                        frameCL.updateEquipInfo(shindanG);
                    }
                });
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

                super.dialogMessage = null;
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


    /**
     * <p>[概 要] 終了前処理を実行します。</p>
     * <p>[詳 細] 何も行いません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    protected void terminate() {

        SwingUtilities.invokeLater(new Runnable() {

            public void run() {

                if ((frameCL.getButtonPrintOut()).isEnabled()) {
                    // 印刷ボタンが活性の場合

                    // 印刷ボタンへフォーカスを制御
                    (frameCL.getButtonPrintOut()).requestFocus();
                } else {
                    // 印刷ボタンが非活性の場合

                    // 前ボタンへフォーカスを制御
                    (frameCL.getButtonPrev()).requestFocus();
                }

                frameCL.setFocusPolicy();
            }
        });

    }

    /**
     * <p>[概 要] 操作履歴登録用情報編集です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2007/01/24 v2_2-22 追加</p>
     * @param cp 診断情報表示画面受取パラメータ
     * @return EventHistoryInfoBO
     */
    private EventHistoryInfoBO editEventHistoryInfo (ICheckInfoDispCP cp) {
        EventHistoryInfoBO bo = new EventHistoryInfoBO();

        // ブロック支店CD
        bo.setSitenCd(cp.getSitenCd());
        // 県域支店CD
        bo.setEigyoCd(cp.getEigyoCd());
        // サービスセンタCD
        bo.setScCd(cp.getScCd());
        // ビルID
        bo.setBillId(cp.getBillId());
        // ビル名称
        bo.setBillNm(cp.getBillNm());
        // 設置フロアCD
        bo.setFloorCd(cp.getFloorCd());
        // 設置フロア名称
        bo.setFloorNm(cp.getFloorNm());
        // 監視装置ID
        bo.setSotiId(cp.getKoSotiId() != null ? cp.getKoSotiId() : cp.getSotiId());
        // 資産管理会社CD（ビル）
        bo.setSisnkaiBiCd(cp.getSisnkaiCd());
        // 資産管理会社CD（装置）
        bo.setSisnkaiCd(cp.getSisnkaiCd2());
        // 資産管理会社名称（装置）
        bo.setSisnkaiNm(cp.getSisnkaiNm2());
        // 資産管理事業所CD
        bo.setSisnjgshCd(cp.getSisnjgshCd());

        return bo;
    }
}

/*
 * $Log: ScrInitCtrlEventThread.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */