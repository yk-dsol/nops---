package jp.co.ntt_f.ops.client.monitoring.termmanage.alarmpublishing.publishingdisconnect;

import java.util.Hashtable;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.services.control.ComwareAppInitFinException;
import jp.co.nttcom.raspberry.services.control.IRaspberryFinalizer;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.client.base.net.CommunicationClient;
import jp.co.ntt_f.ops.client.base.exception.ConnectException;
import jp.co.ntt_f.ops.client.base.exception.ClientTimeoutException;
import jp.co.ntt_f.ops.client.monitoring.termmanage.alarmpublishing.publishingconnect.PublishingConnect;
import jp.co.ntt_f.ops.common.constants.OpsSbtCdConstants;
import jp.co.ntt_f.ops.common.constants.ProcessResultConstants;
import jp.co.ntt_f.ops.message.cs.termmanage.alarmpublishing.publishingdisconnect.PublishingDisconnectBO;

/**
 * <p>[概 要] 配信切断要求機能です。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 戸谷 孝太郎
 */
public final class PublishingDisconnectFinalizer implements IRaspberryFinalizer {

    /**
     * 履歴情報格納変数。
     */
    private static final String rcsid = "$Id: PublishingDisconnectFinalizer.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(PublishingDisconnectFinalizer.class);

    /**
     * 機能ID です。
     */
    private static final String FUNCTION_ID = "B0133";

    /**
     * 機能名称です。
     */
    private static final String FUNCTION_NAME = "配信切断要求機能";

    /**
     * メッセージ出力の為の置換文字列です。
     */
    private static final String[] MESSAGE_VALUES = {"端末", "配信サーバ"};

    /**
     * <p>[概 要] コンストラクタ。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public PublishingDisconnectFinalizer() {
    }

    /**
     * <p>[概 要] 終了処理を実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param args 特になし
     * @throws ComwareAppInitFinException 終了処理に失敗した場合の例外
     */
    public void terminate(Hashtable args) throws ComwareAppInitFinException {

        if (MHH.isDebug()) {
            MHH.debug("Start " + this.getClass().getName());
        }

        // 端末切断要求電文を作成
        PublishingDisconnectBO reqMessage = new PublishingDisconnectBO();

        reqMessage.setSenderFunctionId(FUNCTION_ID);
        reqMessage.setSenderFunctionName(FUNCTION_NAME);


        PublishingConnect publishConnect = PublishingConnect.getInstance();
        ComwareAppInitFinException initFinEx = null;

        // 東OPCに配信接続がされている場合
        if (publishConnect.getPublishConnectEastFlg()) {
            try {
                // 東OPCに配信切断要求電文を送信
                sendPublishingDisconnect(OpsSbtCdConstants.EAST, reqMessage);

            } catch (ComwareAppInitFinException e) {
                initFinEx = e;

            } finally {
                publishConnect.setPublishConnectEastFlg(false);
            }
        }

        // 西OPCに配信接続がされている場合
        if (publishConnect.getPublishConnectWestFlg()) {
            try {
                // 西OPCに配信切断要求電文を送信
                sendPublishingDisconnect(OpsSbtCdConstants.WEST, reqMessage);

            } catch (ComwareAppInitFinException e) {
                initFinEx = e;

            } finally {
                publishConnect.setPublishConnectWestFlg(false);
            }
        }

        if (initFinEx != null) {
            throw initFinEx;
        }

        if (MHH.isDebug()) {
            MHH.debug("End " + this.getClass().getName());
        }
    }

    /**
     * <p>[概 要] 配信切断要求電文を送信します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param opcKbn 送信先OPC区分CD
     * @param reqMessage 配信切断要求電文
     * @throws ComwareAppInitFinException 配信切断に失敗した場合
     */
    private void sendPublishingDisconnect(int opcKbn, PublishingDisconnectBO reqMessage)
        throws ComwareAppInitFinException {

        CommunicationClient comCli = CommunicationClient.getInstance();
        PublishingDisconnectBO resMessage = null;

        try {
            reqMessage.setOpcSbtCd(opcKbn);
            resMessage = (PublishingDisconnectBO)comCli.sendReceiveByStationedPath(reqMessage);

        } catch (ClientTimeoutException toEx) {
            throw new ComwareAppInitFinException(toEx, MessageHandlerUtil.getMessage("CZ00104", MESSAGE_VALUES));

        } catch (ConnectException connEx) {
            throw new ComwareAppInitFinException(connEx, MessageHandlerUtil.getMessage("CZ00103", MESSAGE_VALUES));

        }

        // サーバ側でエラーが発生した場合、例外をthrowし、ログ出力を行う。
        if (!resMessage.getProcessResult().equals(ProcessResultConstants.NORMAL)) {
            throw new ComwareAppInitFinException(resMessage.getDialogMessage());
        }
    }
}

/*
 * $Log: PublishingDisconnectFinalizer.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */
