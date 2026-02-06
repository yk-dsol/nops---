package jp.co.ntt_f.ops.operation.bizcomponent.equipinfoget.opestatinfochg.battmeasinfoget;

import java.sql.SQLException;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.message.timer.ITimeoutMessage;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.GamenIdConstants;
import jp.co.ntt_f.ops.common.constants.HWebFlgConstants;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.common.constants.TikiTansiSbtCdConstants;
import jp.co.ntt_f.ops.common.constants.YoukyuSbtConstants;
import jp.co.ntt_f.ops.operation.bizcomponent.base.AbstractOperationBusinessComponent;
import jp.co.ntt_f.ops.operation.bizcomponent.equipinfoget.equipstatmanage.equipstatmanage.EquipStatManageDistrbBC;
import jp.co.ntt_f.ops.operation.bizcomponent.equipinfoget.equipstatmanage.equipstatmanage.OpeStatGroupIdExpenReplyBO;
import jp.co.ntt_f.ops.operation.bizcomponent.equipinfoget.equipstatmanage.equipstatmanage.OpeStatGroupIdExpenReqBO;
import jp.co.ntt_f.ops.operation.bizcomponent.equipinfoget.opestatinfochg.common.FunctionIdConstants;
import jp.co.ntt_f.ops.operation.bizcomponent.equipinfoget.opestatinfochg.common.OpeChgUtil;
import jp.co.ntt_f.ops.operation.mdb.equipinfoget.opestatinfochg.opestatinfochg.OpeStatInfoReqBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 蓄電池計測情報取得次設備要求受付処理を実行するクラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2007/11/01 v3_1-437 新規。</p>
 * <p>Copyright(c) 2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2007/11/01 野崎 啓史 初版
 */
final class BattMeasInfoGetNextEquipReqAcceptBC extends
        AbstractOperationBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: BattMeasInfoGetNextEquipReqAcceptBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "蓄電池計測情報取得次設備要求受付処理";

    /**
     * プログラム名です。
     */
    private static final String PGNAME = "BattMeasInfoGetNextEquipReqAcceptBC";

    /**
     * デバッグログを出力するための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(BattMeasInfoGetNextEquipReqAcceptBC.class);

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public BattMeasInfoGetNextEquipReqAcceptBC(BusinessComponentContext context) {
        super(context);
    }

    /**
     * <p>[概 要] コンポーネントのメイン処理を行います。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     */
    protected void doMain(BusinessComponentContext context)
            throws BusinessComponentException, EscapeBusinessComponentException {

        // タスク実行処理 > 運転状態情報要求
        BattMeasInfoGetNextEquipReqBO reqBO =
            (BattMeasInfoGetNextEquipReqBO) context.get(ITimeoutMessage.TIMEOUT_MESSAGE_KEY);
        OpeChgUtil.writeDebugLog(MHH, "蓄電池計測情報次設備要求電文: " + reqBO.toString());

        // DBコネクションの取得
        DBConnection conn = (DBConnection) context.get(DB_CONNECTION_KEY);

        try {

            // 激甚状態が「切り替え・引渡し中」もしくは、「切り戻し・引き取り中」の場合
            if (OpeChgUtil.isChangedeliveryReturnreceipt(conn, reqBO.getOpcSbtCd())) {
                OpeChgUtil.writeDebugLog(MHH, "処理終了（激甚状態異常）");
                return;
            }

            // 蓄電池放電チェック
            if (OpeChgUtil.isKeihoGenerating(conn, reqBO.getSotiId(), TikiTansiSbtCdConstants.VOLT_STOP)) {
                OpeChgUtil.writeDebugLog(MHH, "処理終了（電圧取得中止警報発生中）");
                return;
            }

            // 運転状態グループID払出要求を行う
            OpeStatGroupIdExpenReqBO expReqBO = new OpeStatGroupIdExpenReqBO();
            expReqBO.setOpcSbtCd(reqBO.getOpcSbtCd());
            expReqBO.setSenderFunctionId(FunctionIdConstants.BATT_MEAS_ID);
            expReqBO.setSenderFunctionName(FUNCTION_NAME);
            expReqBO.setSenderIpAddress(reqBO.getIpAddress());
            expReqBO.setYoukyuSbt(YoukyuSbtConstants.OPE_STATE_INFO_COLLECT);
            expReqBO.setProcSbt(OpeStatGroupIdExpenReqBO.PROCSBT_ENTRY);
            expReqBO.setGamenId(GamenIdConstants.BATT_GAMEN);
            expReqBO.setHwebFlg(HWebFlgConstants.FLAG_OFF);
            expReqBO.setShoriNo(OpeChgUtil.ZONE1);
            expReqBO.setSotiId(reqBO.getSotiId());
            expReqBO.setYokyupId(NullValueConstants.LONG_NULL);
            expReqBO.setLockFlg(true);
            expReqBO.setLimitCheckFlg(false);
            OpeChgUtil.writeDebugLog(MHH, "運転状態グループID払出要求電文: " + expReqBO.toString());
            context.put(OpeStatGroupIdExpenReqBO.PARAM_KEY, expReqBO);
            new EquipStatManageDistrbBC(context).action();

            // 運転状態グループID払出応答受信
            OpeStatGroupIdExpenReplyBO expReplyBO =
                (OpeStatGroupIdExpenReplyBO) context.get(OpeStatGroupIdExpenReplyBO.PARAM_KEY);

            if (expReplyBO.getProcResult() == OpeStatGroupIdExpenReplyBO.PROCRESULT_NORMAL) {

                OpeStatInfoReqBO opeReqBO = new OpeStatInfoReqBO(expReplyBO);
                opeReqBO.setSenderFunctionId(FunctionIdConstants.BATT_MEAS_ID);
                opeReqBO.setSenderFunctionName(FUNCTION_NAME);
                opeReqBO.setUntngId(expReplyBO.getUntngId());
                opeReqBO.setSotiId(reqBO.getSotiId());
                // 運転状態情報送信
                context.put(OpeStatInfoReqBO.MESSAGE_ID, opeReqBO);
                OpeChgUtil.writeDebugLog(MHH, "運転状態情報要求: " + opeReqBO.toString());
            }

        } catch (SQLException e) {
            throw new BusinessComponentException(e.getMessage(), e);
        }
    }

    /**
     * <p>[概 要] 初期処理を行います。 </p>
     * <p>[詳 細] 開始ログを出力します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    protected void init(BusinessComponentContext context) {
        OpeChgUtil.writeStartLog(FUNCTION_NAME, null);
    }

    /**
     * <p>[概 要] 終了処理を行います。 </p>
     * <p>[詳 細] 終了ログを出力します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    protected void fin(BusinessComponentContext context) {
        OpeChgUtil.writeEndLog(FUNCTION_NAME, null);
    }

    /**
     * <p>[概 要] 実行機能名を返します。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 実行機能名
     */
    public String getFunctionName() {
        return FUNCTION_NAME;
    }

}
/*
 * $Log: BattMeasInfoGetNextEquipReqAcceptBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
