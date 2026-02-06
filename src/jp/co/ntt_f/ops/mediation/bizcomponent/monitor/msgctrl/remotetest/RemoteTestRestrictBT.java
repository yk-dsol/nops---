package jp.co.ntt_f.ops.mediation.bizcomponent.monitor.msgctrl.remotetest;

import jp.co.ntt_f.ops.base.bizcomponent.AbstractBusinessTransactionComponent;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.IBusinessComponent;
import jp.co.ntt_f.ops.base.message.eis.AbstractNodeMessage;
import jp.co.ntt_f.ops.base.message.eis.IEisMessage;
import jp.co.ntt_f.ops.base.util.log.InformationLogHelper;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.mediation.bizcomponent.monitor.msgctrl.checkinfocollect.CheckInfoCollectAlarmInfoAcceptBT;
import jp.co.ntt_f.ops.message.eis.node.DiAlarmNoticeBO;
import jp.co.ntt_f.ops.message.eis.node.DtDiAlarmNoticeBO;
import jp.co.ntt_f.ops.message.eis.node.RemoteTestRestrictBO;
import jp.co.ntt_f.ops.message.eis.node.group.DiAlarmNoticeGroupList;
import jp.co.ntt_f.ops.message.eis.node.group.DtDiAlarmNoticeGroupList;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 遠隔試験更新／診断情報採取要求処理ビジネストランザクションです。</p>
 * <p>[詳 細] 遠隔試験更新／診断情報採取要求処理ビジネスコンポーネントを起動します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] JavaSE6, Raspberry 1.3.7</p>
 * <p>[履 歴] 2013/05/17 故障管理ID:0001851 新規</p>
 * <p>Copyright(c) 2013 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2013/05/17 林 範そく 初版
 */
public final class RemoteTestRestrictBT extends AbstractBusinessTransactionComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: RemoteTestRestrictBT.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "遠隔試験更新／診断情報採取要求処理";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH =
        MessageHandlerUtil.getMessageHandlingHelper(RemoteTestRestrictBT.class);

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public RemoteTestRestrictBT() {
        this(null);
    }

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] コンテキストを指定してインスタンスを初期化します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context コンテキスト
     */
    public RemoteTestRestrictBT(BusinessComponentContext context) {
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
     * <p>[詳 細] ビジネスコンポーネントを起動します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context コンテキスト
     * @throws BusinessComponentException 遠隔試験更新／診断情報採取要求処理に失敗した場合
     * @throws EscapeBusinessComponentException 遠隔試験更新／診断情報採取要求処理に失敗した場合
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
            AbstractNodeMessage reqMsg =
                (AbstractNodeMessage) context.get(IEisMessage.RECEIVED_MESSAGE_KEY);

            RemoteTestRestrictBO restrictBO = (RemoteTestRestrictBO) reqMsg;

            // 遠隔試験更新／診断情報採取要求通知電文より、
            // DT・DI警報情報を取得し、DT・DI警報情報通知電文を生成します。
            DtDiAlarmNoticeBO dtDiAlarmNoticeBO = new DtDiAlarmNoticeBO();
            DtDiAlarmNoticeGroupList dtDiGroupList = restrictBO.getDtDiGroupList();
            dtDiAlarmNoticeBO.setGroupList(dtDiGroupList);
            dtDiAlarmNoticeBO.setCommonHeader(restrictBO.getCommonHeader());
            dtDiAlarmNoticeBO.getCommonHeader().setEisMessageId(
                                                            DtDiAlarmNoticeBO.MESSAGE_ID);

            context.put(IEisMessage.RECEIVED_MESSAGE_KEY, dtDiAlarmNoticeBO);

            // 遠隔試験DT発生復旧処理を実行します。
            IBusinessComponent rmtTestBT = new RemoteTestDTGenRestBT(context);
            rmtTestBT.action();

            // 遠隔試験更新／診断情報採取要求通知電文より、
            // DI発生警報情報を取得し、DI発生警報通知電文を生成します。
            DiAlarmNoticeBO diAlarmNoticeBO = new DiAlarmNoticeBO();
            DiAlarmNoticeGroupList diGroupList = restrictBO.getDiGroupList();
            diAlarmNoticeBO.setGroupList(diGroupList);
            diAlarmNoticeBO.setCommonHeader(restrictBO.getCommonHeader());
            dtDiAlarmNoticeBO.getCommonHeader().setEisMessageId(
                                                            DiAlarmNoticeBO.MESSAGE_ID);

            context.put(IEisMessage.RECEIVED_MESSAGE_KEY, diAlarmNoticeBO);

            // 診断情報収集警報情報受付処理を実行します。
            IBusinessComponent chkInfoBT = new CheckInfoCollectAlarmInfoAcceptBT(context);
            chkInfoBT.action();

        } catch (BusinessComponentException e) {
            throw e;
        } catch (EscapeBusinessComponentException e) {
            throw e;
        } finally {
            // 終了ログを出力します。
            infoLogHelper.setMessageId("LZ00107");
            infoLogHelper.setMessageValues(new Object[]{FUNCTION_NAME});
            infoLogHelper.writeLog();
        }
    }
}

/*
 * $Log: RemoteTestRestrictBT.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
