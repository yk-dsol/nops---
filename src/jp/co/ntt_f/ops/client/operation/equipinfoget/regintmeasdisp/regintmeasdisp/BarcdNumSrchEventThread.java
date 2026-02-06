package jp.co.ntt_f.ops.client.operation.equipinfoget.regintmeasdisp.regintmeasdisp;

//CWK2-0126PT 追加開始
import java.util.Calendar;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
//CWK2-0126PT 追加終了
import javax.swing.SwingUtilities;
import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.client.base.control.ClientCommonInfo;
import jp.co.ntt_f.ops.client.base.exception.ClientTimeoutException;
import jp.co.ntt_f.ops.client.base.exception.ConnectException;
import jp.co.ntt_f.ops.client.base.net.CommunicationClient;
import jp.co.ntt_f.ops.common.constants.HWebFlgConstants;
import jp.co.ntt_f.ops.common.constants.UserDivCdConstants;
import jp.co.ntt_f.ops.message.cs.common.utihonkoseisrch.UtiHonKoseiInfoReqMsgBO;
import jp.co.ntt_f.ops.message.cs.common.utihonkoseisrch.UtiHonKoseiInfoRsltMsgBO;
import jp.co.ntt_f.ops.message.cs.equipinfoget.regintmeasdisp.regintmeasdisp.AbstractRegIntMeasDispReqMsgBO;
import jp.co.ntt_f.ops.message.cs.equipinfoget.regintmeasdisp.regintmeasdisp.IOptionDiv;
import jp.co.ntt_f.ops.message.cs.equipinfoget.regintmeasdisp.regintmeasdisp.InstBilInfoBO;
import jp.co.ntt_f.ops.message.cs.equipinfoget.regintmeasdisp.regintmeasdisp.SrchButtonPushReplyMsgBO;
import jp.co.ntt_f.ops.message.cs.equipinfoget.regintmeasdisp.regintmeasdisp.SrchButtonPushReqMsgBO;
//CWK2-0126PT 削除開始
//import jp.co.ntt_f.ops.message.cs.equipinfoget.regintmeasdisp.regintmeasdisp.SystemNumInfoBO;
//CWK2-0126PT 削除終了
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 検索ボタン（バーコード番号）押下処理です。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, JClass 6.3</p>
 * <p>[履 歴] 2005/11/14 CWK2-0075 PT 対応。
 *            2006/03/23 CWK2-0126 PT 対応。
 *            2006/09/12 CWK2-0122 MA 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 福井 紀隆
 * @author 2006/03/23 伊藤 正顕 CWK2-0126 PT 故障改修
 * @author 2006/09/12 野崎 啓史 CWK2-0122 MA 故障対応
 */
public class BarcdNumSrchEventThread extends AbstractRegIntMeasDispEventThread {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: BarcdNumSrchEventThread.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * デバッグログを出力するための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
        .getMessageHandlingHelper(BarcdNumSrchEventThread.class);

    /**
     * バーコード番号です。
     */
    private String barcodeNumber = null;

    //CWK2-0126PT 追加開始
    /**
     * 検索処理実行時タイムスタンプです。
     */
    private long srchTimestamp = NullValueConstants.LONG_NULL;
    //CWK2-0126PT 追加終了

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newRegIntMeasDispCL 定間隔計測表示画面
     * @param newBarcodeNumber バーコード番号
     */
    public BarcdNumSrchEventThread(RegIntMeasDispCL newRegIntMeasDispCL,
        String newBarcodeNumber) {

        super(newRegIntMeasDispCL);
        barcodeNumber = newBarcodeNumber;
    }

    /**
     * <p>[概 要] 終了処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 正常終了時は true
     * @throws ClientTimeoutException 応答タイムアウトの場合
     * @throws ConnectException 接続例外の場合
     */
    protected boolean sendReceive() throws ClientTimeoutException,
        ConnectException {

        // 前回のユーザ入力情報を取得
        UserInputMemory prevUserInputMemory = regIntMeasDispCL
            .getUserInputMemory();

        if (prevUserInputMemory == null
            || (!regIntMeasDispCL.isTimerAlived() || (prevUserInputMemory
                .getOptionDiv() == IOptionDiv.OPTION_BARCODE && prevUserInputMemory
                .getBarcodeNum().equals(barcodeNumber)))) {

            MHH.debug("定間隔計測終了要求“無”");
            if (prevUserInputMemory != null
                && (prevUserInputMemory.getOptionDiv() == IOptionDiv.OPTION_BARCODE && prevUserInputMemory
                    .getBarcodeNum().equals(barcodeNumber))) {
                MHH.debug("判定結果が定間隔計測条件変更“無”");
                return true;
            }
        } else {
            MHH.debug("判定結果が定間隔計測条件変更“有”");

            // タイマをとめる
            //CWK2-0126PT 追加開始
            regIntMeasDispCL.setTimerCancelFlg(true);
            //CWK2-0126PT 追加終了
            super.regIntMeasDispCL.cancelTimer();
        }
        regIntMeasDispCL.setUserInputMemory(null);
        // 画面情報のクリア
        regIntMeasDispCL.clearDisplayInfo(true);
        // フィルタ項目タブへタブを切り替
        regIntMeasDispCL.showFilterTab();
        // 画面タイトルを "定間隔計測表示" に設定
        regIntMeasDispCL.setTitle(RegIntMeasDispCL.FUNCTION_NAME);
        // バーコード番号検索処理
        return sendReceive2();
    }

    /**
     * <p>[概 要] 内訳本体／構成品検索、東西ＯＰＣ識別処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 正常終了時は true
     * @throws ClientTimeoutException 応答タイムアウトの場合
     * @throws ConnectException 接続例外の場合
     */
    protected boolean sendReceive2() throws ClientTimeoutException,
        ConnectException {

        UtiHonKoseiInfoReqMsgBO utiHonKoseiInfoReqMsgBO = new UtiHonKoseiInfoReqMsgBO();

        utiHonKoseiInfoReqMsgBO
            .setMessageId(UtiHonKoseiInfoReqMsgBO.MESSAGE_ID);
        ClientCommonInfo clientCommonInfo = ClientCommonInfo.getInstance();
        try {
            int connOpcKbn = Integer.parseInt(clientCommonInfo.getConnOpcKbn());
            // 東西識別の設定
            utiHonKoseiInfoReqMsgBO.setOpcSbtCd(connOpcKbn);
        } catch (NumberFormatException e) {
            throw new ConnectException("connOpcKbn is not number ["
                + clientCommonInfo.getConnOpcKbn() + "]");
        } catch (NullPointerException e) {
            throw new ConnectException("nconnOpcKbn is null");
        }

        // 送信元機能ＩＤの設定
        utiHonKoseiInfoReqMsgBO
            .setSenderFunctionId(RegIntMeasDispCL.FUNCTION_ID);

        // 送信元機能名の設定
        utiHonKoseiInfoReqMsgBO
            .setSenderFunctionName(RegIntMeasDispCL.FUNCTION_NAME);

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
                return sendReceive3(utiHonKoseiInfoRsltMsgBO);
            } else {
                // 結果が正常以外のとき

                // メッセージを設定
                regIntMeasDispCL.setMessageText(utiHonKoseiInfoRsltMsgBO
                    .getDialogMessage());
                return false;
            }
        } else {
            throw new ConnectException("no such message id ["
                + csMessage.getMessageId() + "]");
        }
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
    protected boolean sendReceive3(
        final UtiHonKoseiInfoRsltMsgBO utiHonKoseiInfoRsltMsgBO)
        throws ClientTimeoutException, ConnectException {

        // バーコード番号検索要求電文を生成
        final SrchButtonPushReqMsgBO srchButtonPushReqMsgBO = new SrchButtonPushReqMsgBO();

        // メッセージＩＤの設定
        srchButtonPushReqMsgBO
            .setMessageId(AbstractRegIntMeasDispReqMsgBO.MESSAGE_ID);

        // デシジョンポイントの分岐の設定
        srchButtonPushReqMsgBO
            .setDesisionType(AbstractRegIntMeasDispReqMsgBO.DESISION_TYPE_P_5);
        ClientCommonInfo clientCommonInfo = ClientCommonInfo.getInstance();
        if (clientCommonInfo.isAllAreasClient()) {
            // 東西識別の設定
            srchButtonPushReqMsgBO.setOpcSbtCd(utiHonKoseiInfoRsltMsgBO
                .getOpcSbtCd());
        } else {
            try {
                int connOpcKbn = Integer.parseInt(clientCommonInfo
                    .getConnOpcKbn());
                // 東西識別の設定
                srchButtonPushReqMsgBO.setOpcSbtCd(connOpcKbn);
            } catch (NumberFormatException e) {
                throw new ConnectException("connOpcKbn is not number ["
                    + clientCommonInfo.getConnOpcKbn() + "]");
            } catch (NullPointerException e) {
                throw new ConnectException("nconnOpcKbn is null");
            }
        }

        // 送信元機能ＩＤの設定
        srchButtonPushReqMsgBO
            .setSenderFunctionId(RegIntMeasDispCL.FUNCTION_ID);

        // 送信元機能名の設定
        srchButtonPushReqMsgBO
            .setSenderFunctionName(RegIntMeasDispCL.FUNCTION_NAME);
        // 画面ＩＤ＋枝番（６桁）の設定
        srchButtonPushReqMsgBO.setGamenId(regIntMeasDispCL.getGamenId());
        // 保守ＷＥＢ識別フラグ（ＯＦＦ）の設定
        srchButtonPushReqMsgBO.setHwebFlg(HWebFlgConstants.FLAG_OFF);
        // 監視装置ＩＤを設定
        srchButtonPushReqMsgBO.setDivId(utiHonKoseiInfoRsltMsgBO.getSotiId());
        //CWK2-0126PT 追加開始
        // システム番号取得処理フラグの設定
        srchButtonPushReqMsgBO.setSystemNumGetFlg(false);
        //CWK2-0126PT 追加終了

        int userKbnCd = clientCommonInfo.getUserKbnCd();
        if (userKbnCd == UserDivCdConstants.RESCUE_TERMINAL_USER
                || userKbnCd == UserDivCdConstants.INFO_TERMINAL_USER
                || userKbnCd == UserDivCdConstants.CUSTOMER_MONITORING_TERMINAL_USER) {
            // 災害対策用端末、情報表示端末、お客様監視端末 の場合

            // ブロック支店CDの設定
            if (clientCommonInfo.getSitenCd() != null
                && 0 < clientCommonInfo.getSitenCd().length) {
                srchButtonPushReqMsgBO.setSitenCd(clientCommonInfo.getSitenCd()[0]);
            }
            // 県域支店CDの設定
            if (clientCommonInfo.getEigyoCd() != null
                && 0 < clientCommonInfo.getEigyoCd().length) {
                srchButtonPushReqMsgBO.setEigyoCd(clientCommonInfo.getEigyoCd()[0]);
            }
            // サービスセンタCDの設定
            srchButtonPushReqMsgBO.setScCd(clientCommonInfo.getScCd());
        }

        //CWK2-0126PT 追加開始
        // 検索処理実行時タイムスタンプ取得
        Calendar calendar = Calendar.getInstance();
        srchTimestamp = calendar.getTimeInMillis();
        regIntMeasDispCL.setSrchTimestamp(srchTimestamp);

        // システム番号取得処理
        SystemNumGetEventThread systemNumGetEventThread = new SystemNumGetEventThread(
                regIntMeasDispCL, AbstractRegIntMeasDispReqMsgBO.DESISION_TYPE_P_5,
                srchTimestamp, srchButtonPushReqMsgBO.getDivId(), srchButtonPushReqMsgBO.getOpcSbtCd());
        systemNumGetEventThread.start();
        //CWK2-0126PT 追加終了

        //CWK2-0126PT 追加行
        try {

            if (MHH.isDebug()) {
                MHH.debug(String.valueOf(srchButtonPushReqMsgBO));
            }
            // 接続
            ICsMessage csMessage = CommunicationClient.getInstance()
                .sendReceiveByTempraryPath(srchButtonPushReqMsgBO);

            if (MHH.isDebug()) {
                MHH.debug(String.valueOf(csMessage));
            }
            // メッセージIDを判定
            if (AbstractRegIntMeasDispReqMsgBO.MESSAGE_ID.equals(csMessage
                .getMessageId())) {
                // バーコード番号検索応答電文を取得
                final SrchButtonPushReplyMsgBO srchButtonPushReplyMsgBO = (SrchButtonPushReplyMsgBO) csMessage;

                if (srchButtonPushReplyMsgBO.isProcessResultNormal()) {
                    // 結果が正常のとき

                    SwingUtilities.invokeLater(new Runnable() {

                        public void run() {

                            //CWK2-0126PT 削除開始
                            //// システム番号情報
                            //SystemNumInfoBO[] systemNumInfoBO = srchButtonPushReplyMsgBO
                            //    .getSystemNumInfoBO();

                            //// 画面システム番号コンボボックスの更新とシステム番号情報の設定
                            //regIntMeasDispCL.updateComboBox(systemNumInfoBO);
                            //CWK2-0126PT 削除終了

                            // 画面ビルパネルを更新
                            regIntMeasDispCL
                                .updateBillInfo(srchButtonPushReplyMsgBO
                                    .getInstBilInfoBO());

                            InstBilInfoBO instBilInfo = srchButtonPushReplyMsgBO
                                .getInstBilInfoBO();
                            UserInputMemory userInputMemory = new UserInputMemory();
                            userInputMemory.setOptionDiv(IOptionDiv.OPTION_BARCODE);
                            userInputMemory.setBillId(instBilInfo.getBillId());
                            // ブロック支店CDの設定
                            userInputMemory.setSitenCd(srchButtonPushReqMsgBO
                                .getSitenCd());
                            // 県域支店CDの設定
                            userInputMemory.setEigyoCd(srchButtonPushReqMsgBO
                                .getEigyoCd());
                            // サービスセンタCDの設定
                            userInputMemory.setScCd(srchButtonPushReqMsgBO
                                .getScCd());
                            userInputMemory.setOpssbtCd(utiHonKoseiInfoRsltMsgBO
                                .getOpcSbtCd());
                            userInputMemory.setDivId(utiHonKoseiInfoRsltMsgBO
                                .getSotiId());
                            userInputMemory.setBarcodeNum(barcodeNumber);
                            regIntMeasDispCL.setUserInputMemory(userInputMemory);

                            regIntMeasDispCL.updateRegIntMeas(
                                srchButtonPushReplyMsgBO, false);

                            // ヘッダボタンの活性化制御
                            regIntMeasDispCL.setEnabledHeaderButtons(false);
                            // 設備状態比較ボタンの活性化制御
                            // CWK2-0122MA 修正開始
                            //regIntMeasDispCL
                            //    .setEnabledEquipmentStateComparison(true);
                            regIntMeasDispCL.setEnabledEquipmentStateComparison(
                                    srchButtonPushReplyMsgBO.getInstBilInfoBO().isEquipComp());
                            // CWK2-0122MA 修正終了
                            // 実行ボタンの活性化制御
                            regIntMeasDispCL.setEnabledButtonExecute(true);

                            // フィルタ条件項目の活性化制御
                            regIntMeasDispCL.setEnabledTabbedPane(true);
                        }
                    });
                    return true;
                  // CWK2-0126PT 削除開始
//                } else if ("0003".equals(srchButtonPushReplyMsgBO
//                    .getProcessResult())) {
//                    // 設備管理ＤＢ接続不可のとき
//
//                    SwingUtilities.invokeLater(new Runnable() {
//
//                        public void run() {
//
//                            // システム番号情報
//                            SystemNumInfoBO[] systemNumInfoBO = srchButtonPushReplyMsgBO
//                                .getSystemNumInfoBO();
//
//                            // 画面システム番号コンボボックスの更新とシステム番号情報の設定
//                            regIntMeasDispCL.updateComboBox(systemNumInfoBO);
//
//                            // 画面ビルパネルを更新
//                            regIntMeasDispCL
//                                .updateBillInfo(srchButtonPushReplyMsgBO
//                                    .getInstBilInfoBO());
//                            InstBilInfoBO instBilInfo = srchButtonPushReplyMsgBO
//                            .getInstBilInfoBO();
//                            UserInputMemory userInputMemory = new UserInputMemory();
//                            userInputMemory.setOptionDiv(IOptionDiv.OPTION_BARCODE);
//                            userInputMemory.setBillId(instBilInfo.getBillId());
//                            // ブロック支店CDの設定
//                            userInputMemory.setSitenCd(srchButtonPushReqMsgBO
//                                .getSitenCd());
//                            // 県域支店CDの設定
//                            userInputMemory.setEigyoCd(srchButtonPushReqMsgBO
//                                .getEigyoCd());
//                            // サービスセンタCDの設定
//                            userInputMemory.setScCd(srchButtonPushReqMsgBO
//                                .getScCd());
//                            userInputMemory.setOpssbtCd(utiHonKoseiInfoRsltMsgBO
//                                .getOpcSbtCd());
//                            userInputMemory.setDivId(utiHonKoseiInfoRsltMsgBO
//                                .getSotiId());
//                            userInputMemory.setBarcodeNum(barcodeNumber);
//                            regIntMeasDispCL.setUserInputMemory(userInputMemory);
//
//                            regIntMeasDispCL.updateRegIntMeas(
//                                srchButtonPushReplyMsgBO, false);
//
//                            // ヘッダボタンの活性化制御
//                            regIntMeasDispCL.setEnabledHeaderButtons(false);
//                            // 設備状態比較ボタンの活性化制御
//                            regIntMeasDispCL
//                                .setEnabledEquipmentStateComparison(true);
//                            // 実行ボタンの活性化制御
//                            regIntMeasDispCL.setEnabledButtonExecute(true);
//
//                            // フィルタ条件項目の活性化制御
//                            regIntMeasDispCL.setEnabledTabbedPane(true);
//
//                            regIntMeasDispCL
//                                .setMessageText(srchButtonPushReplyMsgBO
//                                    .getDialogMessage());
//                        }
//                    });
//
//                    return true;
                // CWK2-0126PT 削除終了
                } else {
                    // 結果が正常以外のとき

                    // ヘッダボタンの活性化制御
                    regIntMeasDispCL.setEnabledHeaderButtons(false);
                    // 設備状態比較ボタンの活性化制御
                    regIntMeasDispCL.setEnabledEquipmentStateComparison(false);
                    // フィルタ条件項目の活性化制御
                    regIntMeasDispCL.setEnabledTabbedPane(false);

                    // CWK2-0126PT 追加開始
                    regIntMeasDispCL.setEnabledSystemNum(false);
                    regIntMeasDispCL.setSrchErrFlg(true);
                    // CWK2-0126PT 追加終了

                    // メッセージを設定
                    regIntMeasDispCL.setMessageText(srchButtonPushReplyMsgBO
                        .getDialogMessage());
                    return false;
                }
            } else {
                throw new ConnectException("no such message id ["
                    + csMessage.getMessageId() + "]");
            }

        // CWK2-0126PT 追加開始
        } catch (ClientTimeoutException e) {
            // タイムアウトの場合

            // フィルタ条件項目の活性化制御
            regIntMeasDispCL.setEnabledSystemNum(false);
            regIntMeasDispCL.setSrchErrFlg(true);

            throw e;
        } catch (ConnectException e) {
            // 通信異常の場合

            // フィルタ条件項目の活性化制御
            regIntMeasDispCL.setEnabledSystemNum(false);
            regIntMeasDispCL.setSrchErrFlg(true);

            throw e;
        }
        // CWK2-0126PT 追加終了
    }
}

/*
 * $Log: BarcdNumSrchEventThread.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */