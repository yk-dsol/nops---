package jp.co.ntt_f.ops.mediation.common.bizcomponent.util;


import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.message.eis.AbstractNodeMessage;
import jp.co.ntt_f.ops.base.services.control.AdhocConfigMap;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.mediation.base.services.eis.mure.MureCommonInfo;
import jp.co.ntt_f.ops.mediation.base.services.eis.mure.MureCommonInfoHolder;
import jp.co.ntt_f.ops.mediation.bizcomponent.base.AbstractMediationBusinessComponent;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.integration.systemconnection.ComwareEisConnectionException;


/**
 * <p>[概 要] センタ接続装置IDから計測情報収集サーバのIPアドレスを取得し、
 *            計測情報収集サーバに電文を送信するクラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 山中 泉
 */
public abstract class AbstractSendToMesurement extends AbstractMediationBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: AbstractSendToMesurement.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * ヘルスチェック要求電文の業務識別子です。
     */
    private static final String HEALTH_CHECK_REQUEST = "M1020102";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    protected AbstractSendToMesurement() {
        this(null);
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] コンテキストを指定してインスタンスを初期化します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context コンテキスト
     */
    protected AbstractSendToMesurement(BusinessComponentContext context) {
        super(context);
    }

    /**
     * <p>[概 要] MeasurementServer へ電文を送信します。</p>
     * <p>[詳 細] まず、MeasurementServer のセンタ接続装置 ID から MeasurementServer の IP アドレスを
     *            取得します。その後、取得した MeasurementServer の IP アドレスから MeasurementServer
     *            との着呼コネクションを取得し、その着呼コネクションを使用して電文を
     *            送信します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param centerDivId センタ接続装置 ID
     * @param message 送信する電文
     * @throws ComwareEisConnectionException 電文の送信に失敗した場合
     */
    protected final void sendToMeasurementServerIndirectly(
        String centerDivId,
        AbstractNodeMessage message
    )   throws ComwareEisConnectionException
    {

        if (AdhocConfigMap.isMureOffline()) {
            MessageHandlingHelper logger
                = MessageHandlerUtil.getMessageHandlingHelper(this.getClass());
            logger.debug(
                "invoked sendToMeasurementServerIndirectly. message = [" + message.toString() + "]");
            return;
        }

        MureCommonInfoHolder holder = MureCommonInfoHolder.getInstance();
        MureCommonInfo measurementInfo = holder.getByCenterDivId(centerDivId);
        String ipAddress = measurementInfo.getIpAddress();

        if (ipAddress != null) {
            sendToMeasurementServer(ipAddress, message);
        } else {
            throw new ComwareEisConnectionException(
                "No such MeasurementServer (CenterDivId = " + centerDivId + ")");
        }

    }
}

/*
 * $Log: AbstractSendToMesurement.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
