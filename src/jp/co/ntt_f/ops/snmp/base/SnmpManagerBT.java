package jp.co.ntt_f.ops.snmp.base;

import jp.co.ntt_f.ops.base.bizcomponent.AbstractBusinessTransactionComponent;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.util.log.InformationLogHelper;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.snmp.bizcomponent.mline.monitoring.msgctrl.snmpinfocollect.SNMPDisposer;
import jp.co.ntt_f.ops.snmp.bizcomponent.mline.monitoring.msgctrl.snmpinfocollect.SNMPInfoCollectMessage;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] ＳＮＭＰ送受信管理トランザクションです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] JavaSE8, Raspberry 1.4.1</p>
 * <p>[履 歴] 2017/06/30 III-V1-5-8 新規</p>
 * <p>Copyright(c) 2017 NTT FACILITIES. All rights reserved.</p>
 * @author 2017/06/30 陳 ろ 初版
 */
public class SnmpManagerBT extends AbstractBusinessTransactionComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id$";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH =
                MessageHandlerUtil.getMessageHandlingHelper(SnmpManagerBT.class);

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "ＳＮＭＰ送受信管理処理";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public SnmpManagerBT() {
        this(null);
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] コンテキストを指定してインスタンスを初期化します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context コンテキスト
     */
    public SnmpManagerBT(BusinessComponentContext context) {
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
     * <p>[概 要] 業務処理を実行します。</p>
     * <p>[詳 細] ＳＮＭＰ装置接続要求電文を送信する。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2017/06/30 III-V1-5-8 新規。</p>
     * @param context コンテキスト
     * @throws BusinessComponentException 業務処理の実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務処理の実行を中途終了する場合
     */
    protected void doMain(BusinessComponentContext context)
            throws BusinessComponentException, EscapeBusinessComponentException {

        // 開始ログを出力します。
        InformationLogHelper infoLogHelper = new InformationLogHelper();
        infoLogHelper.setExecutorName(FUNCTION_NAME);
        infoLogHelper.setMessageId("LZ00106");
        infoLogHelper.setMessageValues(new Object[]{FUNCTION_NAME});
        infoLogHelper.writeLog();

        try {
            // ＳＮＭＰ装置接続要求電文
            InfoRequestBO request =
                    (InfoRequestBO) context.get(SNMPInfoCollectMessage.REQUEST_MESSAGE_KEY);
            if (MHH.isDebug()) {
                MHH.debug(" ＳＮＭＰ装置接続要求電文 : " + "[" + request.toString() + "]");
            }

            // ＳＮＭＰ装置接続要求電文を送信
            SnmpManager manager = new SnmpManager(new SNMPDisposer(), request);
            manager.execute();
        } catch (Exception e) {
            // 業務処理の実行に失敗した場合です。
            throw new BusinessComponentException(e.getMessage(), e);
        } finally {
            // 終了ログを出力します。
            infoLogHelper.setMessageId("LZ00107");
            infoLogHelper.setMessageValues(new Object[]{FUNCTION_NAME});
            infoLogHelper.writeLog();
        }
    }
}

/*
 * $Log$
 */
