package jp.co.ntt_f.ops.operation.bizcomponent.remotectrl.remotectrlsetup.macsairconremotectrloutsdconnect;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;
import jp.co.ntt_f.ops.base.util.log.InformationLogHelper;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.operation.bizcomponent.base.AbstractOperationBusinessComponent;
import jp.co.nttcom.parts.io.MessageHandlingHelper;


/**
 * <p>[概 要] MACS空調遠隔制御受付処理クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 山中 泉
 */
public final class MacsAirconRemoteCtrlAcceptBC extends
                AbstractOperationBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: MacsAirconRemoteCtrlAcceptBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
                    .getMessageHandlingHelper(MacsAirconRemoteCtrlAcceptBC.class);

    /**
     * 実行機能名（処理名）です。
     */
    private static final String FUNCTION_NAME = "MACS空調遠隔制御受付処理";

    /**
     * 機能IDです。
     */
    private static final String FUNCTION_ID = "D0107";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public MacsAirconRemoteCtrlAcceptBC(BusinessComponentContext context) {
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
     * <p>[概 要] MACS空調遠隔制御受付処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 定間隔計測終了要求受付処理に失敗した場合
     * @throws EscapeBusinessComponentException 定間隔計測終了要求受付処理に失敗した場合
     */
    protected void doMain(BusinessComponentContext context)
                    throws BusinessComponentException, EscapeBusinessComponentException {
        AbstractMacsAirconRemoteCtrlBO req = (AbstractMacsAirconRemoteCtrlBO) context
                        .get(AbstractMacsAirconRemoteCtrlBO.PARAM_KEY);
        if (req.getDistrbDiv() == AirconTemptSetupValGetReqBO.DISTRB_DIV) {
            // MACS空調温度設定値取得要求処理
            TemptSetupValGetStartReqBC bc = new TemptSetupValGetStartReqBC(context);
            bc.action();
        } else if (req.getDistrbDiv() == EquipStatGetReqBO.DISTRB_DIV) {
            // 設備状態取得要求処理
            EquipStatGetReqBC bc = new EquipStatGetReqBC(context);
            bc.action();
        } else if (req.getDistrbDiv() == MacsAirconSerialCtrlReqBO.DISTRB_DIV) {
            // MACS空調シリアル制御登録処理
            MacsAirconSerialCtrlEntryBC macs1Bc = new MacsAirconSerialCtrlEntryBC(
                            context);
            macs1Bc.action();
            Object res = context.get(MacsAirconSerialCtrlReplyBO.PARAM_KEY);
            if (res != null) {
                MacsAirconSerialCtrlReplyBO resBo = (MacsAirconSerialCtrlReplyBO) res;
                // MACS空調シリアル制御応答電文のステータスが"異常"の場合は処理を終了
                if (resBo.getStatus() == MacsAirconSerialCtrlReplyBO.STATUS_ERROR) {
                    return;
                }
            }
            // 空調運転状態変更要求処理
            AirconOpeStatChgReqBC airconBc = new AirconOpeStatChgReqBC(context);
            airconBc.action();
        } else if (req.getDistrbDiv() == AirconTemptSetupValChgReqBO.DISTRB_DIV) {
            // 空調温度設定値変更登録処理
            AirconTemptSetupValChgEntryBC macs2Bc = new AirconTemptSetupValChgEntryBC(
                            context);
            macs2Bc.action();
            Object res = context.get(AirconTemptSetupValChgReplyBO.PARAM_KEY);
            if (res != null) {
                AirconTemptSetupValChgReplyBO resBo = (AirconTemptSetupValChgReplyBO) res;
                // MACS空調シリアル制御応答電文のステータスが"異常"の場合は処理を終了
                if (resBo.getStatus() == AirconTemptSetupValChgReplyBO.STATUS_ERROR) {
                    return;
                }
            }
            // MACS空調温度設定値変更要求実行処理
            MacsAirconTemptSetupValChgReqActBC macsActBc = new MacsAirconTemptSetupValChgReqActBC(
                            context);
            macsActBc.action();
        } else if (req.getDistrbDiv() == MacsAirconTemptSetupValGetEndReqBO.DISTRB_DIV) {
            // MACS空調設定値取得終了要求処理
            TemptSetupValGetEndReqBC bc = new TemptSetupValGetEndReqBC(context);
            bc.action();
        }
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
 * $Log: MacsAirconRemoteCtrlAcceptBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
