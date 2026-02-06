package jp.co.ntt_f.ops.operation.bizcomponent.remotectrl.remotectrlsetup.macsairconremotectrloutsdconnect;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;
import jp.co.ntt_f.ops.base.util.log.InformationLogHelper;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.YoukyuSbtConstants;
import jp.co.ntt_f.ops.operation.bizcomponent.base.AbstractOperationBusinessComponent;
import jp.co.ntt_f.ops.operation.bizcomponent.equipinfoget.equipstatmanage.equipstatmanage.EquipStatManageDistrbBC;
import jp.co.ntt_f.ops.operation.bizcomponent.equipinfoget.equipstatmanage.equipstatmanage.RemoteCtrlSetupStatGetReplyBO;
import jp.co.ntt_f.ops.operation.bizcomponent.equipinfoget.equipstatmanage.equipstatmanage.RemoteCtrlSetupStatGetReqBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;


/**
 * <p>[概 要] 設備状態取得要求処理です。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 山中 泉
 */
final class EquipStatGetReqBC extends AbstractOperationBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: EquipStatGetReqBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名（処理名）です。
     */
    private static final String FUNCTION_NAME = "設備状態取得要求処理";

    /**
     * 機能IDです。
     */
    private static final String FUNCTION_ID = "D0107";

    /**
     * プログラム名です。
     */
    private static final String PG_NAME = "EquipStatGetReqBC";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
                    .getMessageHandlingHelper(EquipStatGetReqBC.class);

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public EquipStatGetReqBC(BusinessComponentContext context) {
        super(context);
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
        AbstractCsMessage req = (AbstractCsMessage) context
                        .get(AbstractMacsAirconRemoteCtrlBO.PARAM_KEY);
        // 開始ログ
        InformationLogHelper infoLogHelper = new InformationLogHelper();
        infoLogHelper.setExecutorName(FUNCTION_NAME);
        infoLogHelper.setUserId(req.getUserId());
        infoLogHelper.setMessageId(MacsAirconLogUtil.INFO_START);
        infoLogHelper.setMessageValues(new Object[] {FUNCTION_NAME});
        infoLogHelper.writeLog();
    }

    /**
     * <p>[概 要] 設備状態取得要求処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 設備状態取得要求処理に失敗した場合
     * @throws EscapeBusinessComponentException 設備状態取得要求処理に失敗した場合
     */
    protected void doMain(BusinessComponentContext context)
                    throws BusinessComponentException, EscapeBusinessComponentException {
        AbstractMacsAirconRemoteCtrlBO req = (AbstractMacsAirconRemoteCtrlBO) context
                        .get(AbstractMacsAirconRemoteCtrlBO.PARAM_KEY);
        // 設備状態取得要求電文取得
        EquipStatGetReqBO reqBo = (EquipStatGetReqBO) req;
        // 遠隔制御設定状態取得要求電文編集
        RemoteCtrlSetupStatGetReqBO remoteReqBo = remoteReqBoEdit(reqBo);
        // 遠隔制御設定状態取得要求電文送信
        context.put(RemoteCtrlSetupStatGetReqBO.PARAM_KEY, remoteReqBo);
        EquipStatManageDistrbBC bc = new EquipStatManageDistrbBC(context);
        bc.action();
        // 設備状態管理機能から遠隔制御設定状態取得応答電文を受信
        RemoteCtrlSetupStatGetReplyBO replyBo = (RemoteCtrlSetupStatGetReplyBO) context
                        .get(RemoteCtrlSetupStatGetReplyBO.PARAM_KEY);
        if (MHH.isDebug()) {
            MHH.debug("遠隔制御設定状態取得応答電文：" + replyBo);
        }
        // 設備状態取得応答電文編集
        EquipStatGetReplyBO equipReplyBo = new EquipStatGetReplyBO(replyBo);
        equipReplyBo.setSenderFunctionId(FUNCTION_ID);
        equipReplyBo.setSenderFunctionName(FUNCTION_NAME);
        equipReplyBo.setStatKbn(replyBo.getProcResult());
        // MACS空調遠隔制御機能へ設備状態取得応答電文を送信
        context.put(EquipStatGetReplyBO.PARAM_KEY, equipReplyBo);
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
        AbstractCsMessage req = (AbstractCsMessage) context
                        .get(AbstractMacsAirconRemoteCtrlBO.PARAM_KEY);
        // 終了ログ
        InformationLogHelper infoLogHelper = new InformationLogHelper();
        infoLogHelper.setExecutorName(FUNCTION_NAME);
        infoLogHelper.setUserId(req.getUserId());
        infoLogHelper.setMessageId(MacsAirconLogUtil.INFO_END);
        infoLogHelper.setMessageValues(new Object[] {FUNCTION_NAME});
        infoLogHelper.writeLog();
    }

    /**
     * <p>[概 要] 遠隔制御設定状態取得要求電文を編集します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param reqBo 設備状態取得要求電文
     * @return 遠隔制御設定状態取得要求電文
     */
    private RemoteCtrlSetupStatGetReqBO remoteReqBoEdit(EquipStatGetReqBO reqBo) {
        RemoteCtrlSetupStatGetReqBO remoteReqBo = new RemoteCtrlSetupStatGetReqBO(reqBo);
        remoteReqBo.setSenderFunctionId(FUNCTION_ID);
        remoteReqBo.setSenderFunctionName(FUNCTION_NAME);
        remoteReqBo.setYoukyuSbt(YoukyuSbtConstants.REMOTE_CONTROL);
        remoteReqBo.setProcSbt(RemoteCtrlSetupStatGetReqBO.PROCSBT_STATGET);
        remoteReqBo.setGamenId(reqBo.getGamenId());
        remoteReqBo.setSotiId(reqBo.getSotiId());
        return remoteReqBo;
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
 * $Log: EquipStatGetReqBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
