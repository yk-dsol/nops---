package jp.co.ntt_f.ops.snmp.common.bizcomponent.snmpsend;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.message.eis.AbstractNodeMessage;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.mediation.common.constants.SendMessageKeyConstants;
import jp.co.ntt_f.ops.snmp.base.InfoResponseBO;
import jp.co.ntt_f.ops.snmp.bizcomponent.base.AbstractSnmpBusinessComponent;
import jp.co.ntt_f.ops.snmp.bizcomponent.bline.monitoring.msgctrl.backupreinfocollect.BackupREInfoCollectMessage;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 対監視サーバ電文送信処理クラスです。</p>
 * <p>[詳 細] 簡易ＲＥの関連機能より送信依頼された電文を受け取って
 *            送信します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 兼子 英明
 */
public final class BackupREMonitoringSendBC extends AbstractSnmpBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: BackupREMonitoringSendBC.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH =
        MessageHandlerUtil.getMessageHandlingHelper(BackupREMonitoringSendBC.class);

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "電文送信依頼処理";

    /**
     * 送信依頼されている電文のキーです。
     */
    static final String MSG_REQ_KEY = "MSG_REQ_KEY";


    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public BackupREMonitoringSendBC(BusinessComponentContext context) {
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


        // 送信依頼された電文を取得します。
        AbstractNodeMessage receivedMessage = (AbstractNodeMessage)context.get(SendMessageKeyConstants.SEND_MSG_KEY);
        // 電文がない(NULL)の場合は処理をしません。
        if (receivedMessage == null) {
            MHH.debug("電文がNULLのため、送信依頼はされません。");
            return;
        }
        // 簡易ＲＥ接続応答情報から送信元IPアドレスを取得します。
        InfoResponseBO response = (InfoResponseBO)context.get(BackupREInfoCollectMessage.RESPONSE_MESSAGE_KEY);
        String ipAddress = response.getIpAddress();

        // 電文送信します。
        sendToMonitoringServer(ipAddress, receivedMessage);
    }

}

/*
 * $Log: BackupREMonitoringSendBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */
