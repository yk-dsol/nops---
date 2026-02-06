package jp.co.ntt_f.ops.client.monitoring.monitoring.common;

import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
import jp.co.ntt_f.ops.base.util.log.FatalErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.client.base.control.ClientCommonInfo;
import jp.co.ntt_f.ops.client.base.exception.ClientTimeoutException;
import jp.co.ntt_f.ops.client.base.exception.ConnectException;
import jp.co.ntt_f.ops.client.base.net.CommunicationClient;
import jp.co.ntt_f.ops.message.cs.monitoring.gensttn.opestatinfo.OpeStatSelectReqMsgBO;
import jp.co.ntt_f.ops.message.cs.monitoring.gensttn.opestatinfo.OpeStatSelectRsltMsgBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] サーバへのデータ取得を同期で行う為のクラスです。</p>
 * <p>[詳 細] 設備運転状況項目取得のためのデータをＤＢサーバから取得するためにＣＳ間通信を行い、
 *            画面と同期で動作します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 橋本 浩一
 */
public class OpeStatInfoEvent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: OpeStatInfoEvent.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * 機能名に設備運転状況項目取得の実行機能名を設定します。
     */
    private static final String FUNCTION_NAME = "設備運転状況項目取得機能";

    /**
     * 接続の取得に失敗した場合に出力する異常ログのメッセージＩＤです。
     */
    private static final String CONNECTION_ERROR_LOG = "LZ00102";

    /**
     * 接続時タイムアウトの場合に出力する異常ログのメッセージＩＤです。
     */
    private static final String TIMEOUT_ERROR_LOG = "LZ00103";

    /**
     * システムエラーの場合に出力する異常ログのメッセージＩＤです。
     */
    private static final String SYSTEM_ERROR_LOG = "LZ00104";

    /**
     * 設備運転状況項目クラスです。
     */
    private OpeStatBO opeStatBO;

    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
                    .getMessageHandlingHelper(OpeStatInfoEvent.class);

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newOpeStatBO 要求電文リスト
     */
    public OpeStatInfoEvent(OpeStatBO newOpeStatBO) {
        opeStatBO = newOpeStatBO;
    }

    /**
     * <p>[概 要] イベント処理を実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 設備運転状況項目取得値
     * @exception Exception エラー
     */
    public OpeStatBO action() throws Exception {

        try {

            OpeStatSelectReqMsgBO opeStatReq = new OpeStatSelectReqMsgBO();

            // 電文 ID
            opeStatReq.setMessageId(OpeStatSelectReqMsgBO.OPESTATINFO_MESSAGE_ID);
            // 送信元機能 ID
            opeStatReq.setSenderFunctionId(opeStatBO.getSenderFunctionId());
            // 送信元機能名
            opeStatReq.setSenderFunctionName(opeStatBO.getSenderFunctionName());
            // 東西 OPC 識別 CD
            opeStatReq.setOpcSbtCd(opeStatBO.getEandwOpcDistingCd());
            // 監視装置 ID
            opeStatReq.setSotiId(opeStatBO.getSotiId());
            // 呼び出しＩD
            opeStatReq.setFunctionCallId(opeStatBO.getFunctionCallId());

            if (MHH.isDebug()) {
                MHH.debug("設備運転状況項目取得情報要求電文：" + opeStatReq.toString());
            }
            // 非常駐パスの同期処理
            ICsMessage csMessage =
                (CommunicationClient.getInstance()).sendReceiveByTempraryPath(opeStatReq);

            // 診断情報取得応答電文を取得
            final OpeStatSelectRsltMsgBO responseMessage = (OpeStatSelectRsltMsgBO) csMessage;

            // 正常電文の場合
            if (responseMessage.isProcessResultNormal()) {

                // 件数
                opeStatBO.setInfoRsltCnt(responseMessage.getInfoRsltCnt());
                // 試験項目名称
                opeStatBO.setSknKomokuNm(responseMessage.getSknKomokuNm());
                // 処理番号
                opeStatBO.setShoriNo(responseMessage.getShoriNo());
                // 監視装置 ID
                opeStatBO.setSotiId(responseMessage.getParentSotiId());
                // 子監視装置 ID
                opeStatBO.setChildSotiId(responseMessage.getChildSotiId());

                if (MHH.isDebug()) {
                    MHH.debug("設備運転状況項目：" + opeStatBO.toString());
                }
                return opeStatBO;

            // エラー電文の場合
            } else {

                if (MHH.isDebug()) {
                    MHH.debug(FUNCTION_NAME + ":エラー電文の場合");
                }
                // ログ出力
                FatalErrorLogHelper logHelper = new FatalErrorLogHelper();
                logHelper.setExecutorName(FUNCTION_NAME);
                logHelper.setUserId((ClientCommonInfo.getInstance()).getUserId());
                logHelper.setMessageId(SYSTEM_ERROR_LOG);
                logHelper.writeLog();
                throw new Exception();
            }

        } catch (ConnectException e) {

            // 接続異常
            if (MHH.isDebug()) {
                MHH.debug(FUNCTION_NAME + ":ConnectException");
            }
            // ログ出力
            FatalErrorLogHelper logHelper = new FatalErrorLogHelper();
            logHelper.setExecutorName(FUNCTION_NAME);
            logHelper.setUserId((ClientCommonInfo.getInstance()).getUserId());
            logHelper.setMessageId(CONNECTION_ERROR_LOG);
            logHelper.setMessageValues(new String[] {"端末～業務サーバ"});
            logHelper.setException(e);
            logHelper.writeLog();
            throw e;

        } catch (ClientTimeoutException e) {
            // タイムアウト
            if (MHH.isDebug()) {
                MHH.debug(FUNCTION_NAME + ":ClientTimeoutException");
            }
            // ログ出力
            FatalErrorLogHelper logHelper = new FatalErrorLogHelper();
            logHelper.setExecutorName(FUNCTION_NAME);
            logHelper.setUserId((ClientCommonInfo.getInstance()).getUserId());
            logHelper.setMessageId(TIMEOUT_ERROR_LOG);
            logHelper.setMessageValues(new String[] {"端末～業務サーバ"});
            logHelper.setException(e);
            logHelper.writeLog();
            throw e;

        } catch (Exception e) {

            // その他のエラー
            if (MHH.isDebug()) {
                MHH.debug(FUNCTION_NAME + ":Exception");
            }
            // ログ出力
            FatalErrorLogHelper logHelper = new FatalErrorLogHelper();
            logHelper.setExecutorName(FUNCTION_NAME);
            logHelper.setUserId((ClientCommonInfo.getInstance()).getUserId());
            logHelper.setMessageId(SYSTEM_ERROR_LOG);
            logHelper.setException(e);
            logHelper.writeLog();
            throw e;

        }
    }
}

/*
 * $Log: OpeStatInfoEvent.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */
