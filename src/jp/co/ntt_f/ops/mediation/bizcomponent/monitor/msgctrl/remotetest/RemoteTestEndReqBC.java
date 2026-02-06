package jp.co.ntt_f.ops.mediation.bizcomponent.monitor.msgctrl.remotetest;

import java.sql.SQLException;
import java.sql.Timestamp;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.IBusinessComponent;
import jp.co.ntt_f.ops.base.message.eis.AbstractNodeMessage;
import jp.co.ntt_f.ops.base.message.eis.IEisMessage;
import jp.co.ntt_f.ops.base.message.eis.items.node.SenderFunctionId;
import jp.co.ntt_f.ops.base.message.eis.items.node.SenderFunctionName;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.log.InformationLogHelper;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.SknJisCdConstants;
import jp.co.ntt_f.ops.mediation.bizcomponent.base.AbstractMediationBusinessComponent;
import jp.co.ntt_f.ops.mediation.common.bizcomponent.replyrecv.ReplyRecvConstants;
import jp.co.ntt_f.ops.mediation.common.bizcomponent.replyrecv.ReplyRecvTimeoutNoticeBO;
import jp.co.ntt_f.ops.mediation.common.bizcomponent.replyrecv.ReplyRecvTimerReqBC;
import jp.co.ntt_f.ops.message.eis.common.items.REUANo;
import jp.co.ntt_f.ops.message.eis.mure.RemoteTestEndReqBO;
import jp.co.ntt_f.ops.message.eis.node.RemoteTestCollectEndReqBO;
import jp.co.ntt_f.ops.message.eis.node.RemoteTestDTRestNoticeBO;
import jp.co.ntt_f.ops.message.eis.node.items.DTHukkyuMdt;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.integration.systemconnection.ComwareEisConnectionException;


/**
 * <p>[概 要] 遠隔試験終了要求処理ビジネスコンポーネントです。</p>
 * <p>[詳 細] 遠隔試験終了要求処理を実行します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/09/19 CWK2-0105 FC2 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 田中 謙司
 * @author 2006/09/19 野崎 啓史 CWK2-0105 FC2 故障対応
 */
public final class RemoteTestEndReqBC extends AbstractMediationBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: RemoteTestEndReqBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 機能IDです。
     */
    private static final String FUNCTION_ID = "A1857";

    /**
     * 実行機能名（処理名）：遠隔試験終了要求処理
     */
    private static final String FUNCTION_NAME = "遠隔試験終了要求処理";

    /**
     * 各処理の開始時に出力するログのメッセージIDです。
     */
    private static final String INFO_START = "LZ00106";

    /**
     * 各処理の終了時に出力するログのメッセージIDです。
     */
    private static final String INFO_END = "LZ00107";

    /**
     * 通信異常（接続異常）のメッセージＩＤです。
     */
    private static final String ERR_COMMUNICATION = "LZ00102";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
                    .getMessageHandlingHelper(RemoteTestEndReqBC.class);


    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public RemoteTestEndReqBC() {

        this(null);
    }


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param componentContext 共有オブジェクト格納オブジェクト
     */
    public RemoteTestEndReqBC(BusinessComponentContext componentContext) {

        super(componentContext);
    }


    /**
     * <p>[概 要] 初期処理を行います。</p>
     * <p>[詳 細] 開始ログを出力します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 初期処理実行に失敗した場合
     * @throws EscapeBusinessComponentException 初期処理実行に失敗した場合
     */
    protected void init(BusinessComponentContext context)
                    throws BusinessComponentException, EscapeBusinessComponentException {

        AbstractNodeMessage req = (AbstractNodeMessage) context
                        .get(IEisMessage.RECEIVED_MESSAGE_KEY);

        // 開始ログ
        InformationLogHelper infoLogHelper = new InformationLogHelper();
        infoLogHelper.setExecutorName(FUNCTION_NAME);
        infoLogHelper.setUserId(req.getUserId());
        infoLogHelper.setMessageId(INFO_START);
        infoLogHelper.setMessageValues(new Object[] {FUNCTION_NAME});
        infoLogHelper.writeLog();

    }

    /**
     * <p>[概 要] 遠隔試験終了要求処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException       遠隔試験要求受付処理に失敗した場合
     * @throws EscapeBusinessComponentException 遠隔試験要求受付処理に失敗した場合
     */
    protected void doMain(BusinessComponentContext context)
                    throws BusinessComponentException, EscapeBusinessComponentException {

        if (MHH.isDebug()) {
            MHH.debug(FUNCTION_NAME + "開始");
        }

        // 遠隔試験収集終了要求電文取得
        RemoteTestCollectEndReqBO recvBO = (RemoteTestCollectEndReqBO) context
                        .get(IEisMessage.RECEIVED_MESSAGE_KEY);

        try {

            // ＤＢコネクションの取得
            DBConnection conn = (DBConnection) context.get(DB_CONNECTION_KEY);

            String centerDivId = recvBO.getCenterDivId().getValue(); // センタ接続装置IDを取得

            try {

                // 遠隔試験終了要求電文
                RemoteTestEndReqBO sendBO = new RemoteTestEndReqBO();
                // ＲＥ・ＵＡ番号へ情報転送装置ＵＡを設定
                sendBO.setReUaNo(new REUANo(recvBO.getXferuaNo().getValue()));
                // チャネル番号へチャネル番号を設定
                sendBO.setChNo(recvBO.getChNo());
                // 処理番号へ処理番号を設定
                sendBO.setShoriNo(recvBO.getShoriNo());

                if (MHH.isDebug()) {
                    MHH.debug("遠隔試験終了要求電文：" + sendBO.toString());
                }

                // 電文送信
                sendToMureIndirectly(centerDivId, sendBO);

                // 送信正常
                // 応答受信タイムアウト通知電文作成
                ReplyRecvTimeoutNoticeBO timeoutBO = new ReplyRecvTimeoutNoticeBO();
                timeoutBO.setUserId(recvBO.getUserId());
                timeoutBO.setOpcSbtCd(recvBO.getOpcSbtCd().getValue());
                timeoutBO.setOprtCd(ReplyRecvConstants.OPRT_CD_REMOTE_END_REPLY);
                timeoutBO.setCenterDivId(recvBO.getCenterDivId().getValue());
                timeoutBO.setXferId(recvBO.getXferId().getValue());
                timeoutBO.setXferuaNo(recvBO.getXferuaNo().getValue());
                timeoutBO.setSotiId(recvBO.getSotiId().getValue());
                timeoutBO.setSerialChNo(recvBO.getChNo().toDBValue());
                timeoutBO.setShoriNo(recvBO.getShoriNo().toDBValue());
                timeoutBO.setEnsknId(recvBO.getEnsknId().getValue());
                timeoutBO.setTimerReqTime(new Timestamp(System.currentTimeMillis()));
                timeoutBO.setPersonalUserId(recvBO.getPersonalUserId().getValue());
                timeoutBO.setTimeoutBC(new RemoteTestReplyTimeoutBC());
                context.put(ReplyRecvTimeoutNoticeBO.PARAM_KEY, timeoutBO);

                // 応答受信タイマ依頼処理
                IBusinessComponent bc = new ReplyRecvTimerReqBC(context);
                bc.action();

            } catch (ComwareEisConnectionException connEx) {
                // 送信異常
                // CWK2-0105FC2 修正行
                //writeFatalErrorLog(recvBO.getUserId(), ERR_COMMUNICATION,
                writeWarningLog(recvBO.getUserId(), ERR_COMMUNICATION,
                                new String[] {"通信サーバ～ＭＵＲＥ"}, connEx);

                // 遠隔試験異常更新
                RemoteTestTrblUpd.updateRemSiken(conn, recvBO.getUserId(), recvBO.getEnsknId().getValue(),
                                                SknJisCdConstants.STOP);

                // 遠隔試験DT復旧通知電文
                RemoteTestDTRestNoticeBO sendBO = new RemoteTestDTRestNoticeBO();
                sendBO.setOpcSbtCd(recvBO.getOpcSbtCd());
                sendBO.setEisUserId(recvBO.getEisUserId());
                sendBO.setPersonalUserId(recvBO.getPersonalUserId());
                sendBO.setPersonalUserName(recvBO.getPersonalUserName());
                sendBO.setCompanyNm(recvBO.getCompanyNm());
                sendBO.setBusyoNm(recvBO.getBusyoNm());
                sendBO.setTermId(recvBO.getTermId());
                sendBO.setUserKbnCd(recvBO.getUserKbnCd());
                sendBO.setSenderFunctionId(new SenderFunctionId(FUNCTION_ID));
                sendBO.setSenderFunctionName(new SenderFunctionName(FUNCTION_NAME));
                sendBO.setEnsknId(recvBO.getEnsknId());
                sendBO.setDtHukkyuMdt(new DTHukkyuMdt(System.currentTimeMillis()));
                if (MHH.isDebug()) {
                    MHH.debug("遠隔試験DT復旧通知電文：" + sendBO);
                }

                try {
                    // 業務サーバへ電文を送信
                    sendToOperationServer(sendBO);
                } catch (ComwareEisConnectionException connEx2) {
                    // 送信異常
                    // CWK2-0105FC2 修正行
                    //writeFatalErrorLog(recvBO.getUserId(), ERR_COMMUNICATION,
                    writeErrorLog(recvBO.getUserId(), ERR_COMMUNICATION,
                                       new String[] {"通信サーバ～業務サーバ"}, connEx2);
                    throw new EscapeBusinessComponentException();
                }

            }

            if (MHH.isDebug()) {
                MHH.debug("センタ接続装置ID = " + centerDivId);
                MHH.debug(FUNCTION_NAME + "終了");
            }
        } catch (SQLException e) {
            // データベース異常
            // ※ログは基盤で出力
            throw new BusinessComponentException(e.getMessage(), e);

        }
    }


    /**
     * <p>[概 要] 終了処理を行います。</p>
     * <p>[詳 細] 終了ログを出力します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 終了処理の実行に失敗した場合
     * @throws EscapeBusinessComponentException 終了処理の実行に失敗した場合
     */
    protected void fin(BusinessComponentContext context)
                    throws BusinessComponentException, EscapeBusinessComponentException {

        AbstractNodeMessage req = (AbstractNodeMessage) context
                        .get(IEisMessage.RECEIVED_MESSAGE_KEY);

        // 終了ログ
        InformationLogHelper infoLogHelper = new InformationLogHelper();
        infoLogHelper.setExecutorName(FUNCTION_NAME);
        infoLogHelper.setUserId(req.getUserId());
        infoLogHelper.setMessageId(INFO_END);
        infoLogHelper.setMessageValues(new Object[] {FUNCTION_NAME});
        infoLogHelper.writeLog();
    }


    /**
     * <p>[概 要] 実行機能名を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 実行機能名
     */
    public String getFunctionName() {

        return FUNCTION_NAME;

    }
}

/*
 * $Log: RemoteTestEndReqBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
