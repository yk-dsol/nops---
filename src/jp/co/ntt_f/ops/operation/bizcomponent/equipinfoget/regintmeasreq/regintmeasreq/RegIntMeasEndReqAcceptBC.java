package jp.co.ntt_f.ops.operation.bizcomponent.equipinfoget.regintmeasreq.regintmeasreq;

import java.sql.SQLException;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;
import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
import jp.co.ntt_f.ops.base.message.eis.items.common.CenterDivId;
import jp.co.ntt_f.ops.base.message.eis.items.common.OpcSbtCd;
import jp.co.ntt_f.ops.base.message.eis.items.node.BusyoNm;
import jp.co.ntt_f.ops.base.message.eis.items.node.CompanyNm;
import jp.co.ntt_f.ops.base.message.eis.items.node.EisUserId;
import jp.co.ntt_f.ops.base.message.eis.items.node.SenderFunctionId;
import jp.co.ntt_f.ops.base.message.eis.items.node.SenderFunctionName;
import jp.co.ntt_f.ops.base.message.eis.items.node.TermId;
import jp.co.ntt_f.ops.base.message.eis.items.node.UserKbnCd;
import jp.co.ntt_f.ops.base.message.eis.items.node.UserName;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.util.db.MediationServerResolver;
import jp.co.ntt_f.ops.message.eis.common.items.YoukyuId;
import jp.co.ntt_f.ops.message.eis.node.RegIntMeasCollectEndReqBO;
import jp.co.ntt_f.ops.operation.bizcomponent.base.AbstractOperationBusinessComponent;
import jp.co.ntt_f.ops.operation.mdb.equipinfoget.regintmeasreq.regintmeasreq.RegIntMeasEndReqBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.integration.systemconnection.ComwareEisConnectionException;

/**
 * <p>[概 要] 定間隔計測終了要求受付処理を実行するクラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/10/04 CWK2-0147 FC2 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 藤本 薫
 * @author 2006/10/04 野崎 啓史 CWK2-0147 FC2 故障対応
 */
public final class RegIntMeasEndReqAcceptBC extends AbstractOperationBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: RegIntMeasEndReqAcceptBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名（処理名）です。
     */
    private static final String FUNCTION_NAME = RegIntMeasReqConstants.FUNCTION_NAME_END;

    /**
     * プログラム名です。
     */
    private static final String PG_NAME = "RegIntMeasEndReqAcceptBC";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(RegIntMeasEndReqAcceptBC.class);

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param componentContext コンテキスト
     */
    public RegIntMeasEndReqAcceptBC(BusinessComponentContext componentContext) {
        super(componentContext);
    }

    /**
     * <p>[概 要] 初期処理を行います。</p>
     * <p>[詳 細] 開始ログを出力します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context コンテキスト
     * @throws BusinessComponentException 初期処理実行に失敗した場合
     * @throws EscapeBusinessComponentException 初期処理実行に失敗した場合
     */
    protected void init(BusinessComponentContext context)
        throws BusinessComponentException, EscapeBusinessComponentException {

        AbstractCsMessage req = (AbstractCsMessage) context.get(ICsMessage.REQUEST_MESSAGE_KEY);

        RegIntMeasReqLogUtil.writeStartLog(FUNCTION_NAME, req.getUserId());
    }

    /**
     * <p>[概 要] 終了処理を行います。</p>
     * <p>[詳 細] 終了ログを出力します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context コンテキスト
     * @throws BusinessComponentException 終了処理の実行に失敗した場合
     * @throws EscapeBusinessComponentException 終了処理の実行に失敗した場合
     */
    protected void fin(BusinessComponentContext context)
        throws BusinessComponentException, EscapeBusinessComponentException {

        AbstractCsMessage req = (AbstractCsMessage) context.get(ICsMessage.REQUEST_MESSAGE_KEY);

        RegIntMeasReqLogUtil.writeEndLog(FUNCTION_NAME, req.getUserId());
    }

    /**
     * <p>[概 要] 定間隔計測終了要求受付処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context コンテキスト
     * @throws BusinessComponentException 業務処理の実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務処理の実行を中途終了する場合
     */
    protected void doMain(BusinessComponentContext context)
        throws BusinessComponentException, EscapeBusinessComponentException {

        // 定間隔計測終了要求電文取得
        RegIntMeasEndReqBO recvBO = (RegIntMeasEndReqBO)context.get(ICsMessage.REQUEST_MESSAGE_KEY);

        try {

            // ＤＢコネクションの取得
            DBConnection conn = (DBConnection)context.get(DB_CONNECTION_KEY);

            // 定間隔計測収集終了要求電文送信
            sendRegIntMeasCollectEndReqBO(conn, recvBO);

        } catch (SQLException e) {
            // データベース異常
            throw new BusinessComponentException(e.getMessage(), e);

        } catch (ComwareEisConnectionException e) {
            // EIS通信異常
            // 致命的エラーログ出力
            RegIntMeasReqLogUtil.writeFatalLogComm(FUNCTION_NAME, recvBO.getUserId(), e);
            throw new EscapeBusinessComponentException();

        }

    }

    /**
     * <p>[概 要] 定間隔計測収集終了要求電文を送信します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn ＤＢコネクション
     * @param recvBO 定間隔計測終了要求電文
     * @throws SQLException SQL発行時にエラーが発生した場合
     * @throws ComwareEisConnectionException EIS間通信でエラーが発生した場合
     */
    private void sendRegIntMeasCollectEndReqBO(DBConnection conn, RegIntMeasEndReqBO recvBO)
                                        throws SQLException, ComwareEisConnectionException {

        // 定間隔計測収集終了要求電文
        RegIntMeasCollectEndReqBO sendBO = new RegIntMeasCollectEndReqBO();

        // ヘッダ部
        // ※クライアントID、送信元IPアドレス、総電文長は、基盤側で設定
        sendBO.setOpcSbtCd(new OpcSbtCd(recvBO.getOpcSbtCd()));
        sendBO.setEisUserId(new EisUserId(recvBO.getUserId()));
        sendBO.setPersonalUserId(new EisUserId(recvBO.getPersonalUserId()));
        sendBO.setPersonalUserName(new UserName(recvBO.getPersonalUserName()));
        sendBO.setCompanyNm(new CompanyNm(recvBO.getCompanyNm()));
        sendBO.setBusyoNm(new BusyoNm(recvBO.getBusyoNm()));
        sendBO.setTermId(new TermId(recvBO.getTermId()));
        sendBO.setUserKbnCd(new UserKbnCd(recvBO.getUserKbnCd()));
        sendBO.setSenderFunctionId(new SenderFunctionId(RegIntMeasReqConstants.FUNCTION_ID));
        sendBO.setSenderFunctionName(new SenderFunctionName(FUNCTION_NAME));

        // センタ接続装置ID
        sendBO.setCenterDivId(new CenterDivId(recvBO.getCenterDivId()));
        // 要求ID
        sendBO.setYoukyuId(new YoukyuId(recvBO.getYoukyuId()));

        // 通信サーバのIPアドレスを取得
        String ipAddress = MediationServerResolver.resolveByCenterDivId(conn, recvBO.getCenterDivId());

        // CWK2-0147FC2 追加開始
        if (ipAddress == null) {
            RegIntMeasReqLogUtil.writeErrorLogNoMediationServerIp(
                    FUNCTION_NAME, recvBO.getUserId(), recvBO.getCenterDivId());
            return;
        }
        // CWK2-0147FC2 追加終了

        // 電文送信
        sendMessage(ipAddress, sendBO);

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
 * $Log: RegIntMeasEndReqAcceptBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
