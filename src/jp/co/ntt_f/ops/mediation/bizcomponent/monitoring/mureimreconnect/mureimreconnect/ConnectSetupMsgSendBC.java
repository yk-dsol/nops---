package jp.co.ntt_f.ops.mediation.bizcomponent.monitoring.mureimreconnect.mureimreconnect;

import java.text.SimpleDateFormat;
import java.util.Date;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.message.eis.AbstractMureMessage;
import jp.co.ntt_f.ops.base.message.eis.IEisMessage;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.mediation.bizcomponent.monitoring.common.AbstractMonitorMediationBC;
import jp.co.ntt_f.ops.message.eis.common.items.ClockInfo;
import jp.co.ntt_f.ops.message.eis.mure.ClockSetupNoticeBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.integration.systemconnection.ComwareEisConnectionException;

/**
 * <p>[概 要] 接続設定電文送信処理クラスです。</p>
 * <p>[詳 細] 以下の処理を行います。<br>
 *            １．接続設定処理で生成された電文を送信するため、電文送信開始処理を呼び出します。<br>
 *            ２．ＭＵＲＥ／ＩＭＲＥへ時計設定通知電文を送信します。<br>
 * </p>
 * <p>[環 境] Java2SDK 1.4.2</p>
 * <P>[履 歴] 2006/07/20 CWK2-0187 PT2 対応。
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 榎本 只広
 * @author 2006/07/20 津崎 真一 CWK2-0187 PT2 故障対応
 */
final class ConnectSetupMsgSendBC extends AbstractMonitorMediationBC {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: ConnectSetupMsgSendBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "接続設定電文送信処理";

    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH =
        MessageHandlerUtil.getMessageHandlingHelper(ConnectSetupMsgSendBC.class);

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public ConnectSetupMsgSendBC(BusinessComponentContext context) {
        super(context);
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

    /**
     * <p>[概 要] コンポーネントのメイン処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     */
    protected void doMain(BusinessComponentContext context)
        throws BusinessComponentException, EscapeBusinessComponentException {

        try {
            if (MHH.isDebug()) {
                MHH.debug(getFunctionName() + " 開始");
            }

// CWK2-0187 PT2 追加開始
            // ＭＵＲＥ接続設定電文送信可否フラグを取得
            MURESendFlg mureSendFlg = ((MURESendBO)context.get(MURESendBO.MESSAGE_KEY)).getSendFlg();
            if (mureSendFlg.isNotSend()){
                // ＭＵＲＥ接続設定電文送信可否フラグが送信しないなら処理を終了する。
                return;
            }
// CWK2-0187 PT2 追加開始

            // BOの作成
            AbstractMureMessage receivedMessage =
                    (AbstractMureMessage)context.get(IEisMessage.RECEIVED_MESSAGE_KEY);

            // 時計情報設定通知電文
            ClockSetupNoticeBO sendMessage = new ClockSetupNoticeBO();
            SimpleDateFormat formatter = new SimpleDateFormat("yyyyMMddHHmmss");
            sendMessage.setClockInfo(new ClockInfo(formatter.format(new Date())));

            // 時計情報設定通知電文の送信
            sendToMureIndirectly(receivedMessage.getCenterDivId().getValue(), sendMessage);

            if (MHH.isDebug()) {
                MHH.debug("時計情報設定通知電文 ClockSetupNoticeBO {" + sendMessage.toString() + "}");
                MHH.debug(getFunctionName() + " 終了");
            }
        } catch (ComwareEisConnectionException e) {
            throw new BusinessComponentException(e.getMessage(), e);
        }
    }
}

/*
 * $Log: ConnectSetupMsgSendBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
