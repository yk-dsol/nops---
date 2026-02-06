package jp.co.ntt_f.ops.client.monitoring.termmanage.alarmpublishing.publishingconnect;

import java.util.LinkedList;

import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.services.control.ComwareAppInitFinException;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.util.log.ErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.FatalErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
//CWK2-0260PT 修正開始
//import jp.co.ntt_f.ops.client.base.control.StartUpErrorFrame;
import jp.co.ntt_f.ops.client.common.gui.StartUpErrorFrame;
//CWK2-0260PT 修正終了
import jp.co.ntt_f.ops.client.base.control.ClientCommonInfo;
import jp.co.ntt_f.ops.client.base.exception.ConnectException;
import jp.co.ntt_f.ops.client.base.exception.ClientTimeoutException;
import jp.co.ntt_f.ops.client.base.gui.AbstractFrame;
import jp.co.ntt_f.ops.client.base.net.BaseStationedPathReconnectEvent;
import jp.co.ntt_f.ops.client.base.net.CommunicationClient;
import jp.co.ntt_f.ops.client.base.net.IStationedPathReconnectEvent;
import jp.co.ntt_f.ops.client.base.net.IStationedPathReconnectListener;
import jp.co.ntt_f.ops.client.base.net.StationedPathInactivityMonitor;
import jp.co.ntt_f.ops.client.monitoring.termmanage.termmanage.dispmonitorsetupsttncustterm.DispMonitorSetupSttnCustTermCL;
import jp.co.ntt_f.ops.client.monitoring.termmanage.termmanage.dispmonitorsttnmonitorterm.DispMonitorSttnMonitorTermCL;
import jp.co.ntt_f.ops.client.support.general.menuindicator.menuindicator.MenuIndicatorCL;
// II-V1-5-2 追加行
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.common.constants.OpsSbtCdConstants;
import jp.co.ntt_f.ops.common.constants.ProcessResultConstants;
import jp.co.ntt_f.ops.message.cs.termmanage.alarmpublishing.publishingconnect.PublishingConnectReqBO;
import jp.co.ntt_f.ops.message.cs.termmanage.alarmpublishing.publishingconnect.PublishingConnectReplyBO;
// II-V1-5-2 追加行
import jp.co.ntt_f.ops.publishing.common.services.station.TermRequestLimitManager;

/**
 * <p>[概 要] 配信接続要求処理です。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] JavaSE8, Raspberry 1.4.1</p>
 * <p>[履 歴] 2006/2/15 CWK2-0260PT 対応。</p>
 * <p>[履 歴] 2006/7/3 CWK2-0288PT2 対応。</p>
 * <p>[履 歴] 2012/03/08 II-V1-5-2 変更。</p>
 * <p>[履 歴] 2012/09/13 故障管理ID:0001433 対応。</p>
 * <p>[履 歴] 2013/04/05 故障管理ID:0001852 対応。</p>
 * <p>[履 歴] 2017/06/06 III-V1-5-1 変更</p>
 * <p>[履 歴] 2017/09/22 CWIII-0051SI 修正</p>
 * <p>[履 歴] 2017/10/31 CWIII-0274SI 修正</p>
 * <p>Copyright(c) 2005,2017 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.7 $</p>
 * @author 戸谷 孝太郎
 * @author 2006/2/15 大藪 有理 CWK2-0260PT バグ修正
 * @author 2006/7/3 戸谷 孝太郎 CWK2-0288PT2 バグ修正
 * @author 2012/03/08 林 範そく II-V1-5-2 変更
 * @author 2012/09/13 中沢 悠人 故障管理ID:0001433 故障対応
 * @author 2013/04/05 林 範そく 故障管理ID:0001852 故障対応
 * @author 2017/06/06 田頭 翼 III-V1-5-1 変更
 * @author 2017/09/22 田頭 翼 CWIII-0051SI 修正
 * @author 2017/10/31 田頭 翼 CWIII-0274SI 変更
 */
public final class PublishingConnect implements IStationedPathReconnectListener {

    /**
     * 履歴情報格納変数。
     */
    private static final String rcsid = "$Id: PublishingConnect.java,v 1.7 2017/06/14 08:21:42 t.tagashira Exp $";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(PublishingConnect.class);

    /**
     * このクラスの唯一のインスタンスです。
     */
    private static final PublishingConnect instance = new PublishingConnect();

    /**
     * 現用サイトの配信接続有無フラグです。
     */
    private boolean publishConnectEastFlg = false;

    /**
     * 配信接続エラー有無フラグです。
     */
    private boolean publishingConnectErrorFlg = false;

    /**
     * 予備サイトの配信接続有無フラグです。
     */
    private boolean publishConnectWestFlg = false;

    /**
     * 端末共通情報です。
     */
    private ClientCommonInfo clientInfo;

    /**
     * クライアント基底機能です。
     */
    private CommunicationClient comCli;

    /**
     * 監視状況表示画面のインスタンス管理フィールドです。
     */
    private DispMonitorSttnMonitorTermCL dispMonitorSttnMonitorTermCL;

    /**
     * 監視設定状況表示画面のインスタンス管理フィールドです。
     */
    private DispMonitorSetupSttnCustTermCL dispMonitorSetupSttnCustTermCL;

    /**
     * 監視状況表示画面の配下の子画面のインスタンス管理フィールドです。
     */
    private LinkedList dispMonitorSttnMonitorTermChildCLList = new LinkedList();

    /**
     * 監視設定状況表示画面の配下の子画面のインスタンス管理フィールドです。
     */
    private LinkedList dispMonitorSetupSttnCustTermChildCLList = new LinkedList();

    /**
     * 機能名称です。
     */
    private static final String FUNCTION_NAME = "配信接続要求処理";

    /**
     * ダイアログのタイトルです。
     */
    private static final String DIALOG_TITLE = "配信サーバ接続エラー";

    /**
     * メッセージ出力の為の置換文字列です。
     */
    private static final String[] MESSAGE_VALUES = {"端末", "配信サーバ"};

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 外部からのインスタンス生成を禁止します。</p>
     */
    private PublishingConnect() {
    }

    /**
     * <p>[概 要] このクラスのインスタンスを返します。</p>
     * <p>[詳 細] このクラスのインスタンスはこのメソッドでのみ取得可能です。</p>
     * <p>[備 考] 特にありません。</p>
     * @return このクラスのインスタンス
     */
    public static PublishingConnect getInstance() {
        return instance;
    }

    /**
     * <p>[概 要] 配信接続要求処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[履 歴] 2012/03/08 II-V1-5-2 変更</p>
     * <p>[備 考] 特にありません。</p>
     * @throws ComwareAppInitFinException 初期処理に失敗した場合の例外
     */
    public void sendPublishConnect() throws ComwareAppInitFinException {

        if (MHH.isDebug()) {
            MHH.debug("Start " + this.getClass().getName());
        }

        clientInfo = ClientCommonInfo.getInstance();
        comCli = CommunicationClient.getInstance();

        // 配信接続要求電文を作成
        PublishingConnectReqBO reqMessage = new PublishingConnectReqBO();
        setMessageParameter(reqMessage);


        Exception ex = null;
        PublishingConnectReplyBO resMessage = null;

        // 東OPCに接続されている場合
        if (comCli.isConnected(OpsSbtCdConstants.EAST)) {
            try {
                // II-V1-5-2 変更開始
                // 東の激甚取得済みの場合
                if (clientInfo.getEastOpcSvreFlag() != NullValueConstants.INT_NULL) {
                    // 東OPCに配信接続要求電文を送信
                    // III-V1-5-1 修正行
                    // resMessage = sendPublishingConnect(OpsSbtCdConstants.EAST, reqMessage);
                    // CWIII-0051SI 修正開始
                    //resMessage = sendPublishingConnect(clientInfo.getOpcKbn(), reqMessage);
                    // 全国監視端末かどうかを判定
                    if (clientInfo.isCommunicationAllAreasClient()) {
                        resMessage = sendPublishingConnect(NullValueConstants.INT_NULL, reqMessage);
                    } else {
                        resMessage = sendPublishingConnect(Integer.parseInt(clientInfo.getConnOpcKbn()), reqMessage);
                    }
                    // CWIII-0051SI 修正終了
                    if (resMessage != null
                            && TermRequestLimitManager.FAILED_DIALOG_MESSAGE_ID.equals(
                                                                resMessage.getDialogMessageId())) {
                        // 故障管理ID:0001852 追加開始
                        StartUpErrorFrame.showFrame(
                                                    FUNCTION_NAME,
                                                    resMessage.getDialogMessageId());
                        // 故障管理ID:0001852 追加終了
                        throw new ComwareAppInitFinException(resMessage.getDialogMessage());
                    } else {
                        publishConnectEastFlg = true;
                    }
                }
                // II-V1-5-2 変更終了

            } catch (Exception e) {
                ex = e;
            }
        }

        // 西OPCに接続されている場合
        if (comCli.isConnected(OpsSbtCdConstants.WEST)) {
            try {
                // II-V1-5-2 変更開始
                // 西の激甚取得済みの場合
                if (clientInfo.getWestOpcSvreFlag() != NullValueConstants.INT_NULL) {
                    // 西OPCに配信接続要求電文を送信
                    // III-V1-5-1 修正行
                    // resMessage = sendPublishingConnect(OpsSbtCdConstants.WEST, reqMessage);
                    // CWIII-0051SI 修正開始
                    //resMessage = sendPublishingConnect(clientInfo.getOpcKbn(), reqMessage);
                    // 全国監視端末かどうかを判定
                    if (clientInfo.isCommunicationAllAreasClient()) {
                        resMessage = sendPublishingConnect(NullValueConstants.INT_NULL, reqMessage);
                    } else {
                        resMessage = sendPublishingConnect(Integer.parseInt(clientInfo.getConnOpcKbn()), reqMessage);
                    }
                    // CWIII-0051SI 修正終了
                    if (resMessage != null
                            && TermRequestLimitManager.FAILED_DIALOG_MESSAGE_ID.equals(
                                                                resMessage.getDialogMessageId())) {
                        // 故障管理ID:0001852 追加開始
                        StartUpErrorFrame.showFrame(
                                                    FUNCTION_NAME,
                                                    resMessage.getDialogMessageId());
                        // 故障管理ID:0001852 追加終了
                        throw new ComwareAppInitFinException(resMessage.getDialogMessage());
                    } else {
                       publishConnectWestFlg = true;
                    }
                }
                // II-V1-5-2 変更終了

            } catch (Exception e) {
                ex = e;
            }
        }

        // II-V1-5-2 追加開始
        if (resMessage != null
                && TermRequestLimitManager.FAILED_DIALOG_MESSAGE_ID.equals(
                                            resMessage.getDialogMessageId())) {
            if (!clientInfo.isCommunicationAllAreasClient()) {
                // 全国端末ではない場合はAPを停止します。
                throw new ComwareAppInitFinException(
                                                resMessage.getDialogMessage());
            }
        }
        // II-V1-5-2 追加終了

        if (!publishConnectEastFlg && !publishConnectWestFlg) {
            throw new ComwareAppInitFinException(ex, ex.getMessage());
        }

        if (MHH.isDebug()) {
            MHH.debug("インジケータの表示を更新");
        }
        // 端末共通情報を更新
        clientInfo.setTermId(resMessage.getTermId());
        clientInfo.setTermKindName(resMessage.getTermSbtNm());

        // インジケータのユーザ区分名の表示を更新
        MenuIndicatorCL indicator = MenuIndicatorCL.getInstance();
        indicator.setTermKindNameTextField();

        // 再接続通知リスナーとして通信クライアントに登録
        comCli.addStationedPathReconnectListener(this);

        if (MHH.isDebug()) {
            MHH.debug("End " + this.getClass().getName());
        }
    }

    /**
     * <p>[概 要] リトライ時の配信接続要求処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[履 歴] 2012/03/08 II-V1-5-2 変更</p>
     * <p>[備 考] 特にありません。</p>
     * @param newEvent 再接続通知イベント
     * @throws ConnectException 接続に失敗した場合
     */
    public void stationedPathReconnected(IStationedPathReconnectEvent newEvent) throws ConnectException {

        if (MHH.isDebug()) {
            MHH.debug("配信再接続要求を開始します。");
            MHH.debug("publishConnectEastFlg = " + publishConnectEastFlg);
            MHH.debug("publishConnectWestFlg = " + publishConnectWestFlg);
        }

        // 配信接続エラー有無フラグを初期化
        publishingConnectErrorFlg = false;
        // 統制権限有無フラグ
        boolean touseiHaitaFlg = false;

        if (dispMonitorSttnMonitorTermCL != null) {
            touseiHaitaFlg = true;

            // 監視状況表示画面の配下の子画面を閉じる
            int childCLListCount = dispMonitorSttnMonitorTermChildCLList.size();
            for (int i = 0; i < childCLListCount; i++) {
                AbstractFrame childCL = (AbstractFrame)dispMonitorSttnMonitorTermChildCLList.removeLast();
                childCL.dispose();
            }

            // 監視状況表示画面非活性化
            dispMonitorSttnMonitorTermCL.setBtnDisable();
            dispMonitorSttnMonitorTermCL.setAgainBtnEnabled();

            if (MHH.isDebug()) {
                MHH.debug("再接続を検知したため、監視状況表示画面を非活性化しました。");
            }
        }

        if (dispMonitorSetupSttnCustTermCL != null) {
            touseiHaitaFlg = true;

            // 監視設定状況表示画面の配下の子画面を閉じる
            int childCLListCount = dispMonitorSetupSttnCustTermChildCLList.size();
            for (int i = 0; i < childCLListCount; i++) {
                AbstractFrame childCL = (AbstractFrame)dispMonitorSetupSttnCustTermChildCLList.removeLast();
                childCL.dispose();
            }

            // 監視設定状況表示画面非活性化
            dispMonitorSetupSttnCustTermCL.setBtnDisable();

            if (MHH.isDebug()) {
                MHH.debug("再接続を検知したため、監視設定状況表示画面を非活性化しました。");
            }
        }

        BaseStationedPathReconnectEvent event = (BaseStationedPathReconnectEvent)newEvent;
        clientInfo = ClientCommonInfo.getInstance();

        // 配信接続要求電文を作成
        PublishingConnectReqBO reqMessage = new PublishingConnectReqBO();
        setMessageParameter(reqMessage);

        reqMessage.setReconnectFlg(true);

        // II-V1-5-2 追加行
        PublishingConnectReplyBO resMessage = null;

        // 切断OPCのOPC区分を取得
        int disconnectOpcKbn = event.getOpcReconnectCd();

        // 切断OPCのOPC区分が東OPCの場合
        if (disconnectOpcKbn == OpsSbtCdConstants.EAST) {
            // 東OPCに配信接続がされている場合
            // CWK2-0288PT2 修正開始
//            if (publishConnectEastFlg) {
//                try {
//                    // 東OPCに配信接続要求電文を送信
//                    sendPublishingConnect(disconnectOpcKbn, reqMessage);
//
//                } catch (Exception e) {
//                    publishConnectEastFlg = false;
//                    publishingConnectErrorFlg = true;
//                }
//            }

            try {
                // 東OPCに配信接続要求電文を送信
                // CWIII-0274SI 修正開始
                // II-V1-5-2 変更開始
                // sendPublishingConnect(disconnectOpcKbn, reqMessage);
                //resMessage = sendPublishingConnect(disconnectOpcKbn, reqMessage);
                // II-V1-5-2 変更終了
                // 全国監視端末かどうかを判定
                if (clientInfo.isCommunicationAllAreasClient()) {
                    resMessage = sendPublishingConnect(NullValueConstants.INT_NULL, reqMessage);
                } else {
                    resMessage = sendPublishingConnect(Integer.parseInt(clientInfo.getConnOpcKbn()), reqMessage);
                }
                // CWIII-0274SI 修正終了
                publishConnectEastFlg = true;

            } catch (Exception e) {
                publishConnectEastFlg = false;
                publishingConnectErrorFlg = true;
            }
            // CWK2-0288PT2 修正終了

        // 切断OPCのOPC区分が西OPCの場合
        } else {
            // 西OPCに配信接続がされている場合
            // CWK2-0288PT2 修正開始
//            if (publishConnectWestFlg) {
//                try {
//                    // 西OPCに配信接続要求電文を送信
//                    sendPublishingConnect(disconnectOpcKbn, reqMessage);
//
//                } catch (Exception e) {
//                    publishConnectWestFlg = false;
//                    publishingConnectErrorFlg = true;
//                }
//            }

            try {
                // 西OPCに配信接続要求電文を送信
                // CWIII-0274SI 修正開始
                // II-V1-5-2 変更開始
                // sendPublishingConnect(disconnectOpcKbn, reqMessage);
                //resMessage = sendPublishingConnect(disconnectOpcKbn, reqMessage);
                // II-V1-5-2 変更終了
                // 全国監視端末かどうかを判定
                if (clientInfo.isCommunicationAllAreasClient()) {
                    resMessage = sendPublishingConnect(NullValueConstants.INT_NULL, reqMessage);
                } else {
                    resMessage = sendPublishingConnect(Integer.parseInt(clientInfo.getConnOpcKbn()), reqMessage);
                }
                // CWIII-0274SI 修正終了
                publishConnectWestFlg = true;

            } catch (Exception e) {
                publishConnectWestFlg = false;
                publishingConnectErrorFlg = true;
            }
            // CWK2-0288PT2 修正終了
        }

        // 故障管理ID:0001852 削除開始
        //// II-V1-5-2 追加開始
        //if (resMessage != null
        //        && TermRequestLimitManager.FAILED_DIALOG_MESSAGE_ID.equals(
        //                                            resMessage.getDialogMessageId())) {
        //    // 配信サーバの端末要求処理同時実行数制限により、
        //    // 処理が受付けられなかった場合の処理です。
        //    publishConnectEastFlg = false;
        //    publishConnectWestFlg = false;
        //    publishingConnectErrorFlg = true;
        //}
        //// II-V1-5-2 追加終了
        // 故障管理ID:0001852 削除終了

        if (dispMonitorSttnMonitorTermCL != null) {
            // 監視状況表示画面活性化
            dispMonitorSttnMonitorTermCL.setEnabled(true);
            dispMonitorSttnMonitorTermCL = null;

            if (MHH.isDebug()) {
                MHH.debug("再接続が終了したので監視状況表示画面を活性化しました。");
            }
        }

        if (dispMonitorSetupSttnCustTermCL != null) {
            // 監視設定状況表示画面活性化
            dispMonitorSetupSttnCustTermCL.setEnabled(true);
            dispMonitorSetupSttnCustTermCL = null;

            if (MHH.isDebug()) {
                MHH.debug("再接続が終了したので監視設定状況表示画面を活性化しました。");
            }
        }

        if (touseiHaitaFlg) {
            StartUpErrorFrame.showFrame(DIALOG_TITLE, "CB22003");
        }

        // 故障管理ID:0001852 追加開始
        if (resMessage != null
                && TermRequestLimitManager.FAILED_DIALOG_MESSAGE_ID.equals(
                                                    resMessage.getDialogMessageId())) {
            // 配信サーバの端末要求処理同時実行数制限により、
            // 処理が受付けられなかった場合の処理です。
            publishConnectEastFlg = false;
            publishConnectWestFlg = false;
            publishingConnectErrorFlg = true;
            throw new ConnectException(CommunicationClient.TERM_RECONNECT_REQUEST_FAIL);
        }
        // 故障管理ID:0001852 追加終了

        // 配信接続エラーの場合
        if (publishingConnectErrorFlg) {
            throw new ConnectException("The connection to the publishing server failed at stationedPathReconnected.");
        }

        if (MHH.isDebug()) {
            MHH.debug("配信再接続要求を終了します。");
        }
    }

    /**
     * <p>[概 要] 配信接続要求電文の項目を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param reqMessage 配信接続要求電文
     */
    private void setMessageParameter(PublishingConnectReqBO reqMessage) {

        reqMessage.setSenderFunctionId("B0132");
        reqMessage.setSenderFunctionName("配信接続要求機能");

        reqMessage.setUserNm(clientInfo.getUserName());
        reqMessage.setSitenCd(clientInfo.getSitenCd());
        reqMessage.setEigyoCd(clientInfo.getEigyoCd());
        reqMessage.setScCd(clientInfo.getScCd());
        reqMessage.setFunctionNo(clientInfo.getFunctionNo());
        reqMessage.setWholeCountryFlg(clientInfo.isCommunicationAllAreasClient());

        // 故障管理ID:0001433 故障対応 追加開始
        // 常駐パス無通信監視情報のインスタンスを取得する
        StationedPathInactivityMonitor spimInstance = StationedPathInactivityMonitor.getInstance();
        if (spimInstance.isTextIndividualInactivityTimeoutJudgmentResult()) {
            // 個別最大無通信監視間隔が設定されている場合
            // 個別最大無通信監視間隔を共通部のメッセージIDに設定する
            reqMessage.setDialogMessageId(spimInstance.getTextIndividualInactivityTimeout());
        }
        // 故障管理ID:0001433 故障対応 追加終了

    }

    /**
     * <p>[概 要] 配信接続要求電文を送信します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[履 歴] 2012/03/08 II-V1-5-2 変更</p>
     * <p>[備 考] 特にありません。</p>
     * @param opcKbn 送信先OPC区分CD
     * @param reqMessage 配信接続要求電文
     * @throws ClientTimeoutException 接続タイムアウトが発生した場合
     * @throws ConnectException 接続例外が発生した場合
     * @throws BusinessComponentException サーバ側で例外が発生した場合
     * @return 応答電文
     */
    private PublishingConnectReplyBO sendPublishingConnect(int opcKbn, PublishingConnectReqBO reqMessage)
        throws ClientTimeoutException, ConnectException, BusinessComponentException {

        PublishingConnectReplyBO resMessage = null;

        try {
            reqMessage.setOpcSbtCd(opcKbn);
            resMessage = (PublishingConnectReplyBO)comCli.sendReceiveByStationedPath(reqMessage);

        } catch (ClientTimeoutException e) {
            writeFatalErrorLog(reqMessage, "CZ00104", MESSAGE_VALUES, e);
            StartUpErrorFrame.showFrame(DIALOG_TITLE, "CZ00104", MESSAGE_VALUES);
            throw e;

        } catch (ConnectException e) {
            writeFatalErrorLog(reqMessage, "CZ00103", MESSAGE_VALUES, e);
            StartUpErrorFrame.showFrame(DIALOG_TITLE, "CZ00103", MESSAGE_VALUES);
            throw e;
        }

        // II-V1-5-2 追加開始
        if (resMessage != null
                && TermRequestLimitManager.FAILED_DIALOG_MESSAGE_ID.equals(
                                                    resMessage.getDialogMessageId())) {
            // 配信サーバの端末要求処理同時実行数制限により、
            // 処理が受付けられなかった場合の処理です。
            // 故障管理ID:0001852 削除開始
            //StartUpErrorFrame.showFrame(
            //                            FUNCTION_NAME,
            //                            resMessage.getDialogMessageId());
            // 故障管理ID:0001852 削除終了
            return resMessage;
        }
        // II-V1-5-2 追加終了

        // 正常終了以外の場合
        if (!resMessage.getProcessResult().equals(ProcessResultConstants.NORMAL)) {
            writeErrorLog(
                    reqMessage,
                    resMessage.getDialogMessageId(),
                    new String[]{resMessage.getDialogMessage()},
                    null);
            StartUpErrorFrame.showFrame(
                    DIALOG_TITLE,
                    resMessage.getDialogMessageId(),
                    resMessage.getDialogMessage());
            throw new BusinessComponentException(resMessage.getDialogMessage());
        }

        return resMessage;
    }

    /**
     * <p>[概 要] 東OPCの配信接続有無フラグを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 東OPCの配信接続有無フラグ
     */
    public boolean getPublishConnectEastFlg() {
        return publishConnectEastFlg;
    }

    /**
     * <p>[概 要] 東OPCの配信接続有無フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newPublishConnectEastFlg 東OPCの配信接続有無フラグ
     */
    public void setPublishConnectEastFlg(boolean newPublishConnectEastFlg) {
        publishConnectEastFlg = newPublishConnectEastFlg;
    }

    /**
     * <p>[概 要] 西OPCの配信接続有無フラグを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 西OPCの配信接続有無フラグ
     */
    public boolean getPublishConnectWestFlg() {
        return publishConnectWestFlg;
    }

    /**
     * <p>[概 要] 西OPCの配信接続有無フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newPublishConnectWestFlg 西OPCの配信接続有無フラグ
     */
    public void setPublishConnectWestFlg(boolean newPublishConnectWestFlg) {
        publishConnectWestFlg = newPublishConnectWestFlg;
    }

    /**
     * <p>[概 要] 監視状況表示画面のインスタンスを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newDispMonitorSttnMonitorTermCL 監視状況表示画面のインスタンス
     */
    public void setDispMonitorSttnMonitorTermCL(DispMonitorSttnMonitorTermCL newDispMonitorSttnMonitorTermCL) {
        dispMonitorSttnMonitorTermCL = newDispMonitorSttnMonitorTermCL;
    }

    /**
     * <p>[概 要] 監視設定状況表示画面のインスタンスを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newDispMonitorSetupSttnCustTermCL 監視設定状況表示画面のインスタンス
     */
    public void setDispMonitorSetupSttnCustTermCL(DispMonitorSetupSttnCustTermCL newDispMonitorSetupSttnCustTermCL) {
        dispMonitorSetupSttnCustTermCL = newDispMonitorSetupSttnCustTermCL;
    }

    /**
     * <p>[概 要] 監視状況表示画面の子画面のインスタンスを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param childCL 監視状況表示画面の子画面のインスタンス
     */
    public void addDispMonitorSttnMonitorTermChildCL(AbstractFrame childCL) {
        dispMonitorSttnMonitorTermChildCLList.addLast(childCL);
    }

    /**
     * <p>[概 要] 監視設定状況表示画面の子画面のインスタンスを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param childCL 監視設定状況表示画面の子画面のインスタンス
     */
    public void addDispMonitorSetupSttnCustTermChildCL(AbstractFrame childCL) {
        dispMonitorSetupSttnCustTermChildCLList.addLast(childCL);
    }

    /**
     * <p>[概 要] 監視状況表示画面の子画面の設定を削除します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public void removeDispMonitorSttnMonitorTermChildCL() {
        dispMonitorSttnMonitorTermChildCLList.removeLast();
    }

    /**
     * <p>[概 要] 監視設定状況表示画面の子画面の設定を削除します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public void removeDispMonitorSetupSttnCustTermChildCL() {
        dispMonitorSetupSttnCustTermChildCLList.removeLast();
    }

    /**
     * <p>[概 要] システム異常ログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param reqMessage 要求電文
     * @param messageId メッセージID
     * @param messageValues 置換文字列
     * @param e 例外
     */
    private void writeFatalErrorLog(
            PublishingConnectReqBO reqMessage,
            String messageId,
            String[] messageValues,
            Exception e) {

        FatalErrorLogHelper logHelper = new FatalErrorLogHelper();
        logHelper.setException(e);
        logHelper.setExecutorName(FUNCTION_NAME);
        logHelper.setUserId(reqMessage.getUserId());
        logHelper.setMessageValues(messageValues);
        logHelper.setMessageId(messageId);
        logHelper.writeLog();
    }

    /**
     * <p>[概 要] 処理異常ログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param reqMessage 要求電文
     * @param messageId メッセージID
     * @param messageValues 置換文字列
     * @param e 例外
     */
    private void writeErrorLog(
            PublishingConnectReqBO reqMessage,
            String messageId,
            String[] messageValues,
            Exception e) {

        ErrorLogHelper logHelper = new ErrorLogHelper();
        logHelper.setException(e);
        logHelper.setExecutorName(FUNCTION_NAME);
        logHelper.setUserId(reqMessage.getUserId());
        logHelper.setMessageValues(messageValues);
        logHelper.setMessageId(messageId);
        logHelper.writeLog();
    }
}

/*
 * $Log: PublishingConnect.java,v $
 * Revision 1.7  2017/06/14 08:21:42  t.tagashira
 * コメントアウトのインデント修正完了
 *
 */
