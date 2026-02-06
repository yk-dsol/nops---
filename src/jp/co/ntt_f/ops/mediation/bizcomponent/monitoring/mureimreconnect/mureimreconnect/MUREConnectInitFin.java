package jp.co.ntt_f.ops.mediation.bizcomponent.monitoring.mureimreconnect.mureimreconnect;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.IBusinessComponent;
import jp.co.ntt_f.ops.base.message.eis.IEisMessage;
import jp.co.ntt_f.ops.base.message.eis.items.common.CenterDivId;
import jp.co.ntt_f.ops.base.message.eis.items.common.OpcSbtCd;
// II-V1-5-2 追加行
import jp.co.ntt_f.ops.base.message.eis.items.mure.BusinessId;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.base.util.log.ServerExecutionLogHelper;
import jp.co.ntt_f.ops.mediation.base.services.eis.mure.AbstractMureConnectionInitFin;
import jp.co.ntt_f.ops.mediation.base.services.eis.mure.MureCommonInfo;
import jp.co.ntt_f.ops.mediation.bizcomponent.base.msgrcpt.MessageReceiptBT;
// II-V1-5-2 追加行
import jp.co.ntt_f.ops.mediation.common.constants.FunctionConstants;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.integration.systemconnection.inbound.IEisInboundConnection;

/**
 * <p>[概 要] MURE/IMRE との着呼コネクションの初期処理、および終了処理を定義します。</p>
 * <p>[詳 細] (以下を参照)</p>
 * <ol type="1">
 * <li>初期処理については、接続設定処理を実行します。</li>
 * <li>終了処理については、切断設定処理を実行します。</li>
 * </ol>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] JavaSE6, Raspberry 1.3.7</p>
 * <p>[履 歴] CWK2-0039SP 対応。</p>
 * <p>[履 歴] 2012/02/10 林 範そく II-V1-5-2 変更</p>
 * <p>Copyright(c) 2005,2012 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 榎本 只広
 * @author 2006/04/17 重井 真 CWK2-0039SP ログ改善
 * @author 2012/02/10 林 範そく II-V1-5-2 変更
 */
public final class MUREConnectInitFin extends AbstractMureConnectionInitFin {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: MUREConnectInitFin.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = FunctionConstants.MURE_CONNECT_NM;


    /**
     * デバッグログを出力するための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(MUREConnectInitFin.class);

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public MUREConnectInitFin() {
    }

    /**
     * <p>[概 要] 着呼コネクションの初期処理を実行します。</p>
     * <p>[詳 細] 接続設定処理を実行します。</p>
     * <p>[履 歴] 2012/02/10 II-V1-5-2 変更</p>
     * <p>[備 考] 特にありません。</p>
     * @param connection 着呼コネクション
     * @param mureInfo MURE/IMRE 共通情報
     * @throws BusinessComponentException 初期処理に失敗した場合
     * @throws EscapeBusinessComponentException 初期処理を中止する場合
     */
    protected void performInitialization(
        IEisInboundConnection connection,
        MureCommonInfo mureInfo
    ) throws BusinessComponentException, EscapeBusinessComponentException {
        if (MHH.isDebug()) {
            MHH.debug(FUNCTION_NAME + "  接続  開始");
        }
        mureInfo.getMonitoringClientId();
        MUREInfoBO eisMessage = new MUREInfoBO(mureInfo.getPathInfo());
        eisMessage.setCenterDivId(new CenterDivId(mureInfo.getCenterDivId()));  // センタ接続装置ＩＤ
        eisMessage.setOpcSbtCd(new OpcSbtCd(mureInfo.getOpcSbtCd()));           // 東西ＯＰＣ識別ＣＤ
        //CWK2-0039SP 追加行
        eisMessage.setLogTraceKey(createLogTraceKey(mureInfo));
        // II-V1-5-2 追加行
        eisMessage.setBusinessId(new BusinessId("Z0000000"));

        // サーバ実行ログ（開始）
        ServerExecutionLogHelper execLogHelper = new ServerExecutionLogHelper();
        execLogHelper.setRequestOrResponse(true);
        execLogHelper.setExecutorName(FUNCTION_NAME);
        execLogHelper.setMessageTrace(eisMessage.toString());
        execLogHelper.writeLog();

        BusinessComponentContext context = new BusinessComponentContext();

        context.put(IEisMessage.RECEIVED_MESSAGE_KEY, eisMessage);
        // II-V1-5-2 変更行
        // IBusinessComponent bc = new MUREConnectBT(context);
        IBusinessComponent bc = new MessageReceiptBT(context);
        try {
            // 接続設定処理の実行
            bc.action();
        } catch (EscapeBusinessComponentException escEx) {
            // 何もする必要がない
            throw escEx;
        } catch (BusinessComponentException bizEx) {
            throw bizEx;
        }

        if (MHH.isDebug()) {
            MHH.debug(FUNCTION_NAME + "  接続  終了");
        }
    }

    /**
     * <p>[概 要] 着呼コネクションの終了処理を実行します。</p>
     * <p>[詳 細] 切断設定処理を実行します。</p>
     * <p>[履 歴] 2012/02/10 II-V1-5-2 変更</p>
     * <p>[備 考] 特にありません。</p>
     * @param mureInfo MURE/IMRE 共通情報
     * @throws BusinessComponentException 終了処理に失敗した場合
     * @throws EscapeBusinessComponentException 終了処理を中止する場合
     */
    protected void performTermination(
        MureCommonInfo mureInfo
    )   throws BusinessComponentException, EscapeBusinessComponentException {
        if (MHH.isDebug()) {
            MHH.debug(FUNCTION_NAME + "  切断  開始");
        }
        MUREInfoBO eisMessage = new MUREInfoBO(mureInfo.getPathInfo());
        eisMessage.setCenterDivId(new CenterDivId(mureInfo.getCenterDivId()));  // センタ接続装置ＩＤ
        eisMessage.setOpcSbtCd(new OpcSbtCd(mureInfo.getOpcSbtCd()));           // 東西ＯＰＣ識別ＣＤ
        //CWK2-0039SP 追加行
        eisMessage.setLogTraceKey(createLogTraceKey(mureInfo));
        // II-V1-5-2 追加行
        eisMessage.setBusinessId(new BusinessId("Z9999999"));

        // サーバ実行ログ（終了）
        ServerExecutionLogHelper execLogHelper = new ServerExecutionLogHelper();
        execLogHelper.setRequestOrResponse(true);
        execLogHelper.setExecutorName(FUNCTION_NAME);
        execLogHelper.setMessageTrace(eisMessage.toString());
        execLogHelper.writeLog();

        BusinessComponentContext context = new BusinessComponentContext();
        context.put(IEisMessage.RECEIVED_MESSAGE_KEY, eisMessage);
        // II-V1-5-2 変更行
        // IBusinessComponent bc = new MUREDiscnctBT(context);
        IBusinessComponent bc = new MessageReceiptBT(context);
        try {
            // 切断設定処理の実行
            bc.action();
        } catch (EscapeBusinessComponentException escEx) {
            // 何もする必要がない
            throw escEx;
        } catch (BusinessComponentException bizEx) {
            throw bizEx;
        }

        if (MHH.isDebug()) {
            MHH.debug(FUNCTION_NAME + "  切断  終了");
        }
    }

    /**
     * <p>[概 要] ログトレースキーを生成して返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0039SP 対応により追加。</p>
     * @param mureInfo MURE/IMRE 共通情報
     * @return ログトレースキー
     */
    private String createLogTraceKey(MureCommonInfo mureInfo) {

        StringBuffer sb = new StringBuffer();

        sb.append("EQ-");
        sb.append(mureInfo.getIpAddress());
        sb.append('-');
        sb.append(System.currentTimeMillis());

        return new String(sb);

    }

}

/*
 * $Log: MUREConnectInitFin.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
