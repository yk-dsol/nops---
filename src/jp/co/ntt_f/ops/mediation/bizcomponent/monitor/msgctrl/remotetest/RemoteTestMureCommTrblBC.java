package jp.co.ntt_f.ops.mediation.bizcomponent.monitor.msgctrl.remotetest;

import java.sql.SQLException;
import java.util.List;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.message.eis.AbstractNodeMessage;
import jp.co.ntt_f.ops.base.message.eis.IEisMessage;
import jp.co.ntt_f.ops.base.message.eis.items.node.EisMessageId;
import jp.co.ntt_f.ops.base.message.eis.items.node.SenderFunctionId;
import jp.co.ntt_f.ops.base.message.eis.items.node.SenderFunctionName;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.log.InformationLogHelper;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.ErrorCdConstants;
import jp.co.ntt_f.ops.common.constants.GenyouFlgConstants;
import jp.co.ntt_f.ops.common.constants.YoukyuSbtConstants;
import jp.co.ntt_f.ops.mediation.bizcomponent.base.AbstractMediationBusinessComponent;
import jp.co.ntt_f.ops.message.eis.node.MureCommTrblNoticeBO;
import jp.co.ntt_f.ops.message.eis.node.RemoteTestDTRestNoticeBO;
import jp.co.ntt_f.ops.message.eis.node.items.DTHukkyuMdt;
import jp.co.ntt_f.ops.message.eis.node.items.EnsknId;
import jp.co.ntt_f.ops.message.eis.node.items.HeHuFlg;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.integration.systemconnection.ComwareEisConnectionException;

/**
 * <p>[概 要] 遠隔試験ＭＵＲＥ通信異常処理ビジネスコンポーネントです。</p>
 * <p>[詳 細] 遠隔試験ＭＵＲＥ通信異常処理を実行します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/02/23 CWK2-0089 SI3 対応。
 *            2006/09/19 CWK2-0105 FC2 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 田中 謙司
 * @author 2006/02/23 藤本 薫 CWK2-0089 SI3 JTEST改善
 * @author 2006/09/19 野崎 啓史 CWK2-0105 FC2 故障対応
 */
public final class RemoteTestMureCommTrblBC extends AbstractMediationBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: RemoteTestMureCommTrblBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名（処理名）：遠隔試験ＭＵＲＥ通信異常処理
     */
    private static final String FUNCTION_NAME = "遠隔試験ＭＵＲＥ通信異常処理";

    /**
     * 機能IDです。
     */
    private static final String FUNCTION_ID = "A1857";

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
                    .getMessageHandlingHelper(RemoteTestMureCommTrblBC.class);

    /**
     * プログラム名です。
     */
    private static final String PG_NAME = "RemoteTestMureCommTrblBC";

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public RemoteTestMureCommTrblBC() {

        this(null);
    }


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param componentContext 共有オブジェクト格納オブジェクト
     */
    public RemoteTestMureCommTrblBC(BusinessComponentContext componentContext) {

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
     * <p>[概 要] 遠隔試験ＭＵＲＥ通信異常処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 遠隔試験ＭＵＲＥ通信異常処理に失敗した場合
     * @throws EscapeBusinessComponentException 遠隔試験ＭＵＲＥ通信異常処理に失敗した場合
     */
    protected void doMain(BusinessComponentContext context)
                    throws BusinessComponentException, EscapeBusinessComponentException {

        try {

            AbstractNodeMessage req = (AbstractNodeMessage) context
            .get(IEisMessage.RECEIVED_MESSAGE_KEY);

            String mure = req.getMessageId();
            EisMessageId eismessid = MureCommTrblNoticeBO.MESSAGE_ID;
            String mureid = eismessid.getValue();

            // ＭＵＲＥ通信の場合のみ処理を実行する
            if (mure.equals(mureid)) {

                // ＭＵＲＥ通信異常通知電文取得
                MureCommTrblNoticeBO recvMureBO = (MureCommTrblNoticeBO) context
                                .get(IEisMessage.RECEIVED_MESSAGE_KEY);

                // 発生・復旧フラグが"発生の場合のみ処理を実行する。
                HeHuFlg heHuFlg = recvMureBO.getHeHuFlg();
                if (heHuFlg.isGen()) {

                    // ＤＢコネクションの取得
                    DBConnection conn = (DBConnection) context.get(DB_CONNECTION_KEY);

                    String centerDivId = recvMureBO.getCenterDivId().getValue();
                    String xferId = recvMureBO.getXferId().getValue();
                    String xferunitId = recvMureBO.getXferunitId().getValue();
                    String sotiId = recvMureBO.getSotiId().getValue();

                    // 遠隔試験管理通信異常更新
                    RemoteTestManageCommTrblBO updBO = new RemoteTestManageCommTrblBO();

                    String errorCd;
                    if (centerDivId != null) {
                        // センタ接続装置IDが設定されている場合
                        updBO.setCenterDivId(centerDivId);
                        errorCd = ErrorCdConstants.MURE_COMM_ERROR;

                    } else if (xferId != null) {
                        // 情報転送装置IDが設定されている場合
                        updBO.setXferId(xferId);
                        if (recvMureBO.getKeihoSistCd().isRglt()) {
                            // 警報識別詳細CDが「業務規制」の場合
                            errorCd = ErrorCdConstants.BIZ_RGLT;
                        } else {
                            errorCd = ErrorCdConstants.RE_COMM_ERROR;
                        }

                    } else if (xferunitId != null) {
                        // 情報転送装置ユニットIDが設定されている場合
                        updBO.setXferunitId(xferunitId);
                        errorCd = ErrorCdConstants.SOTI_COMM_ERROR;

                    } else {
                        // 監視装置IDが設定されている場合
                        updBO.setSotiId(sotiId);
                        errorCd = ErrorCdConstants.SOTI_COMM_ERROR;
                    }

                    updBO.setErrorCd(errorCd);
                    updBO.setRecUpdateId(FUNCTION_ID);
                    RemoteTestManageCommTrblDAO updDAO = new RemoteTestManageCommTrblDAO(recvMureBO.getUserId());
                    updDAO.update(conn, updBO, true);

                    // 遠隔試験管理ID取得
                    RemoteTestManageIdGet2BO paramBO = new RemoteTestManageIdGet2BO();
                    paramBO.setCenterDivId(centerDivId);
                    paramBO.setXferId(xferId);
                    paramBO.setXferunitId(xferunitId);
                    paramBO.setSotiId(sotiId);
                    paramBO.setGenyouFlg(GenyouFlgConstants.FLAG_ON);
                    paramBO.setYoukyuSbt(YoukyuSbtConstants.REMOTE_TEST);
                    long[] ensknId = getRemoteTestManageId(conn, paramBO, recvMureBO.getUserId());

                    // CWK2-0089 SI3 修正開始
                    try {

                        for (int i = 0; i < ensknId.length; i++) {

                            // 遠隔試験DT復旧通知電文
                            RemoteTestDTRestNoticeBO sendBO = new RemoteTestDTRestNoticeBO();
                            sendBO.setOpcSbtCd(recvMureBO.getOpcSbtCd());
                            sendBO.setEisUserId(recvMureBO.getEisUserId());
                            sendBO.setPersonalUserId(recvMureBO.getPersonalUserId());
                            sendBO.setPersonalUserName(recvMureBO.getPersonalUserName());
                            sendBO.setCompanyNm(recvMureBO.getCompanyNm());
                            sendBO.setBusyoNm(recvMureBO.getBusyoNm());
                            sendBO.setTermId(recvMureBO.getTermId());
                            sendBO.setUserKbnCd(recvMureBO.getUserKbnCd());
                            sendBO.setSenderFunctionId(new SenderFunctionId(FUNCTION_ID));
                            sendBO.setSenderFunctionName(new SenderFunctionName(FUNCTION_NAME));
                            sendBO.setEnsknId(new EnsknId(ensknId[i]));
                            sendBO.setDtHukkyuMdt(new DTHukkyuMdt(System.currentTimeMillis()));
                            if (MHH.isDebug()) {
                                MHH.debug("遠隔試験DT復旧通知電文：" + sendBO);
                            }

                            // 業務サーバへ電文を送信
                            sendToOperationServer(sendBO);
                        }

                    } catch (ComwareEisConnectionException connEx2) {
                        // 送信異常
                        // CWK2-0105FC2 修正行
                        //writeFatalErrorLog(recvMureBO.getUserId(), ERR_COMMUNICATION,
                        writeErrorLog(recvMureBO.getUserId(), ERR_COMMUNICATION,
                                           new String[] {"通信サーバ～業務サーバ"}, connEx2);
                        throw new EscapeBusinessComponentException();
                    }
                    // CWK2-0089 SI3 修正終了

                }
            }
        } catch (SQLException e) {
            // データベース異常
            // ※ログは基盤で出力
            throw new BusinessComponentException(e.getMessage(), e);

        }
    }

    /**
     * <p>[概 要] 遠隔試験管理IDを取得して返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBコネクション
     * @param paramBO 取得条件
     * @param userId ユーザID
     * @return 遠隔試験管理ID
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private long[] getRemoteTestManageId(DBConnection conn, RemoteTestManageIdGet2BO paramBO,
                                           String userId) throws SQLException {

        List list = (List)new RemoteTestManageIdGet2DAO(userId).select(conn, paramBO);

        long[] ensknId = new long[list.size()];
        for (int i = 0; i < list.size(); i++) {
            ensknId[i] = ((RemoteTestManageIdGet2BO)list.get(i)).getEnsknId();
        }

        return ensknId;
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
 * $Log: RemoteTestMureCommTrblBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
