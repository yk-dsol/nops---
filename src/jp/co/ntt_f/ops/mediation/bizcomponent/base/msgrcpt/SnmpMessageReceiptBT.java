package jp.co.ntt_f.ops.mediation.bizcomponent.base.msgrcpt;

import jp.co.ntt_f.ops.base.bizcomponent.AbstractBusinessTransactionComponent;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.util.log.FatalErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.InformationLogHelper;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.base.util.log.WarningLogHelper;
import jp.co.ntt_f.ops.snmp.base.InfoRequestBO;
import jp.co.ntt_f.ops.snmp.bizcomponent.mline.monitoring.msgctrl.snmpinfocollect.SNMPInfoCollectMessage;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] SNMP受信電文管理ビジネストランザクションです。</p>
 * <p>[詳 細] SNMP受信電文振分けを行うためのクラスです。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] JavaSE8, Raspberry 1.4.1</p>
 * <p>[履 歴] 2017/07/10 III-V1-5-8 新規。</p>
 * <p>Copyright(c) 2017 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision$</p>
 * @author 2017/07/10 陳 ろ 初版
 */
public class SnmpMessageReceiptBT extends AbstractBusinessTransactionComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id$";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH =
            MessageHandlerUtil.getMessageHandlingHelper(SnmpMessageReceiptBT.class);

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "SNMP受信電文振分け処理";

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public SnmpMessageReceiptBT() {
        this(null);
    }

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] コンテキストを指定してインスタンスを初期化します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context コンテキスト
     */
    public SnmpMessageReceiptBT(BusinessComponentContext context) {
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
     * <p>[概 要] SNMPの業務処理を実行します。</p>
     * <p>[詳 細] 受信した電文の電文ID、SNMP装置IDを基にキューを特定し、<br>
     *           電文を格納します。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2017/07/10 III-V1-5-8 新規。</p>
     * 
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
        infoLogHelper.setMessageValues(new Object[] {FUNCTION_NAME});
        infoLogHelper.writeLog();

        try {
            InfoRequestBO request = (InfoRequestBO) context
                    .get(SNMPInfoCollectMessage.REQUEST_MESSAGE_KEY);
            // 受信した電文から電文ID、ＳＮＭＰ装置IDを取得します。
            String messageId = request.getMessageId();
            String sotiId = request.getSotiId();

            if (MHH.isDebug()) {
                MHH.debug(FUNCTION_NAME + " SNMP電文ID : " + messageId);
                MHH.debug(FUNCTION_NAME + " SNMP装置ID : " + sotiId);
            }

            if (sotiId == null) {
                // SNMP装置IDが取得できなかった場合に
                // 警告ログを出力し、処理を異常終了します。
                WarningLogHelper warnLogHelper = new WarningLogHelper();
                warnLogHelper.setExecutorName(FUNCTION_NAME);
                warnLogHelper.setUserId(request.getUserId());
                warnLogHelper.setMessageId("LA02045");
                warnLogHelper.writeLog();

                throw new EscapeBusinessComponentException();
            }

            // 電文IDが属するキューグループIDを取得します。
            MessageReceiptManagerCache msgRcptManager =
                    MessageReceiptManagerCache.getInstance();
            String groupId = msgRcptManager.getGroupId(messageId);

            if (MHH.isDebug()) {
                MHH.debug(FUNCTION_NAME + " キューグループID : " + groupId);
            }

            if (groupId == null) {
                // グループIDが取得できなかった場合は情報ログを出力し、
                // 処理を異常終了します。
                infoLogHelper.setUserId(request.getUserId());
                infoLogHelper.setMessageId("LA02039");
                infoLogHelper.setMessageValues(new Object[] {messageId});
                infoLogHelper.writeLog();

                throw new EscapeBusinessComponentException();
            }

            // SNMP装置IDをキーとして実行スレッドキュー識別を特定します。
            MessageReceiptThreadGroupManager threadGroupMng =
                    MessageReceiptThreadGroupManager.getInstance();
            String queueId = threadGroupMng.getQueueId(groupId, sotiId);

            if (MHH.isDebug()) {
                MHH.debug(FUNCTION_NAME + " 実行スレッドキュー識別 : " + queueId);
            }

            // 特定したキューへ格納を行う
            boolean resultFlag = threadGroupMng.addToQueue(groupId, queueId, context);
            if (!resultFlag) {
                // 電文をキューに格納できない場合はシステム異常ログを出力します。
                FatalErrorLogHelper fatalLogHelper = new FatalErrorLogHelper();
                fatalLogHelper.setExecutorName(FUNCTION_NAME);
                fatalLogHelper.setUserId(request.getUserId());
                fatalLogHelper.setMessageId("LA02040");
                fatalLogHelper.setMessageValues(new Object[] {messageId, sotiId});
                fatalLogHelper.writeLog();
            }
        } catch (EscapeBusinessComponentException e) {
            // 業務処理の実行を中途終了する場合です。
            throw new EscapeBusinessComponentException();
        } catch (Exception e) {
            // 業務処理の実行に失敗した場合です。
            throw new BusinessComponentException(e.getMessage(), e);
        } finally {
            // 終了ログを出力します。
            infoLogHelper.setMessageId("LZ00107");
            infoLogHelper.setMessageValues(new Object[] {FUNCTION_NAME});
            infoLogHelper.writeLog();
        }
    }
}

/*
 * $Log$
 */
