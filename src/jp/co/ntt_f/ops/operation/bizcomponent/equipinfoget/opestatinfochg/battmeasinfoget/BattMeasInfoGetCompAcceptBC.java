package jp.co.ntt_f.ops.operation.bizcomponent.equipinfoget.opestatinfochg.battmeasinfoget;

import java.math.BigDecimal;
import java.sql.SQLException;
import java.util.Iterator;
import java.util.Map;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.db.HintClause;
import jp.co.ntt_f.ops.base.util.db.SelectClause;
import jp.co.ntt_f.ops.base.util.db.SimpleSQLExecuter;
import jp.co.ntt_f.ops.base.util.db.WhereClause;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.ErrorCdConstants;
import jp.co.ntt_f.ops.common.constants.GamenIdConstants;
import jp.co.ntt_f.ops.common.constants.HWebFlgConstants;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.common.constants.YoukyuSbtConstants;
import jp.co.ntt_f.ops.operation.bizcomponent.base.AbstractOperationBusinessComponent;
import jp.co.ntt_f.ops.operation.bizcomponent.equipinfoget.equipstatmanage.equipstatmanage.AbstractEquipStatManageBO;
import jp.co.ntt_f.ops.operation.bizcomponent.equipinfoget.equipstatmanage.equipstatmanage.EquipStatManageDistrbBC;
import jp.co.ntt_f.ops.operation.bizcomponent.equipinfoget.equipstatmanage.equipstatmanage.OpeStatGroupIdDeleteReplyBO;
import jp.co.ntt_f.ops.operation.bizcomponent.equipinfoget.equipstatmanage.equipstatmanage.OpeStatGroupIdDeleteReqBO;
import jp.co.ntt_f.ops.operation.bizcomponent.equipinfoget.equipstatmanage.equipstatmanage.OpeStatGroupIdExpenReplyBO;
import jp.co.ntt_f.ops.operation.bizcomponent.equipinfoget.equipstatmanage.equipstatmanage.OpeStatGroupIdExpenReqBO;
import jp.co.ntt_f.ops.operation.bizcomponent.equipinfoget.opestatinfochg.common.FunctionIdConstants;
import jp.co.ntt_f.ops.operation.bizcomponent.equipinfoget.opestatinfochg.common.OpeChgUtil;
import jp.co.ntt_f.ops.operation.mdb.equipinfoget.opestatinfochg.battmeasinfoget.BattMeasInfoGetCompBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 蓄電池計測情報取得完了受付処理を実行するクラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2007/11/01 v3_1-437 新規。</p>
 * <p>Copyright(c) 2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2007/11/01 野崎 啓史 初版
 */
final class BattMeasInfoGetCompAcceptBC extends
        AbstractOperationBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: BattMeasInfoGetCompAcceptBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "蓄電池計測情報取得完了受付処理";

    /**
     * プログラム名です。
     */
    private static final String PGNAME = "BattMeasInfoGetCompAcceptBC";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
                    .getMessageHandlingHelper(BattMeasInfoGetCompAcceptBC.class);

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public BattMeasInfoGetCompAcceptBC(BusinessComponentContext context) {
        super(context);
    }

    /**
     * <p>[概 要] コンポーネントのメイン処理を実行します。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     */
    protected void doMain(BusinessComponentContext context)
            throws BusinessComponentException, EscapeBusinessComponentException {

        // 運転状態情報変換機能より蓄電池計測情報取得完了を受信
        BattMeasInfoGetCompBO compBO = (BattMeasInfoGetCompBO)context.get(ICsMessage.REQUEST_MESSAGE_KEY);

        DBConnection conn = (DBConnection) context.get(DB_CONNECTION_KEY);

        try {
            // 電文から運転状態グループIDを取得
            long untengId = compBO.getUntngId();

            long youkyukId = NullValueConstants.LONG_NULL;
            String sotiId = null;

            // 運転状態グループIDから要求管理ID取得
            SelectClause select = new SelectClause();
            select.column("A_YOUKYUK_ID");
            select.column("A_SOTI_ID");
            HintClause hint = new HintClause();
            hint.setComment(DBUtil.createSelHintComment(PGNAME));
            WhereClause where = new WhereClause();
            where.longColumn("A_UNTNG_ID").equal(untengId);
            where.stringColumn("A_GAMEN_ID").equal(GamenIdConstants.BATT_GAMEN);
            where.intColumn("A_YOUKYU_SBT").equal(YoukyuSbtConstants.OPE_STATE_INFO_COLLECT);
            Iterator it = SimpleSQLExecuter.select(conn, "E_REQUEST", select, where, hint).iterator();
            if (!it.hasNext()) {
                // 要求管理IDが取得できない場合は処理終了
                OpeChgUtil.writeDebugLog(MHH, "要求管理取得無し");
                return;
            }
            while (it.hasNext()) {
                // 要求管理IDが取得できた場合
                Map map = (Map)it.next();
                youkyukId = ((BigDecimal)map.get("A_YOUKYUK_ID")).longValue();
                sotiId = (String)map.get("A_SOTI_ID");

                // 運転状態グループID削除要求
                OpeStatGroupIdDeleteReqBO opeReqBO = new OpeStatGroupIdDeleteReqBO(compBO);
                opeReqBO.setMessageId(null);
                opeReqBO.setSenderFunctionId(FunctionIdConstants.BATT_MEAS_ID);
                opeReqBO.setSenderFunctionName(FUNCTION_NAME);
                opeReqBO.setYoukyuSbt(YoukyuSbtConstants.OPE_STATE_INFO_COLLECT);
                opeReqBO.setProcSbt(AbstractEquipStatManageBO.PROCSBT_DELETE);
                opeReqBO.setGamenId(GamenIdConstants.BATT_GAMEN);
                opeReqBO.setUntngId(untengId);
                opeReqBO.setYoukyukId(youkyukId);
                OpeChgUtil.writeDebugLog(MHH, "運転状態グループID削除要求: " + opeReqBO.toString());

                // コンポーネントコンテキストに依頼電文セット
                context.put(OpeStatGroupIdDeleteReqBO.PARAM_KEY, opeReqBO);
                EquipStatManageDistrbBC equipStatManageDistrbBC = new EquipStatManageDistrbBC(context);
                equipStatManageDistrbBC.action();
                OpeStatGroupIdDeleteReplyBO opeReplyBO =
                    (OpeStatGroupIdDeleteReplyBO) context.get(OpeStatGroupIdDeleteReplyBO.PARAM_KEY);
                OpeChgUtil.writeDebugLog(MHH, "運転状態グループID削除応答: " + opeReplyBO.toString());


                if (ErrorCdConstants.NORMAL.equals(compBO.getErrorCd())) {
                    // エラーコード＝正常の場合
                    int shoriNo = Integer.parseInt(compBO.getShoriNo(), 16);
                    if (shoriNo < Integer.parseInt(OpeChgUtil.ZONE24, 16)) {
                        // 処理番号 < x'D1'(24ゾーン)
                        // 次ゾーンの運転状態グループID払出要求依頼

                        OpeStatGroupIdExpenReqBO opeExpReqBO = new OpeStatGroupIdExpenReqBO(compBO);
                        opeExpReqBO.setYoukyuSbt(YoukyuSbtConstants.OPE_STATE_INFO_COLLECT);
                        opeExpReqBO.setProcSbt(OpeStatGroupIdExpenReqBO.PROCSBT_ENTRY);
                        opeExpReqBO.setGamenId(GamenIdConstants.BATT_GAMEN);
                        opeExpReqBO.setSessionId(null);
                        opeExpReqBO.setHwebFlg(HWebFlgConstants.FLAG_OFF);
                        opeExpReqBO.setShoriNo(Integer.toString(++shoriNo, 16).toUpperCase());
                        opeExpReqBO.setSotiId(sotiId);
                        opeExpReqBO.setYokyupId(NullValueConstants.LONG_NULL);
                        opeExpReqBO.setLockFlg(true);
                        opeExpReqBO.setLimitCheckFlg(false);
                        context.put(OpeStatGroupIdExpenReqBO.PARAM_KEY, opeExpReqBO);
                        OpeChgUtil.writeDebugLog(MHH, "運転状態グループID払出要求: " + opeExpReqBO.toString());
                        equipStatManageDistrbBC.action();
                        OpeStatGroupIdExpenReplyBO opeExpReplyBO =
                            (OpeStatGroupIdExpenReplyBO) context.get(OpeStatGroupIdExpenReplyBO.PARAM_KEY);

                        OpeChgUtil.writeDebugLog(MHH, "運転状態グループID払出応答: " + opeExpReplyBO.toString());
                        if (opeExpReplyBO.getProcResult() != OpeStatGroupIdExpenReplyBO.PROCRESULT_DEMANDING
                                && opeExpReplyBO.getProcResult() != OpeStatGroupIdExpenReplyBO.PROCRESULT_NORMAL) {
                            // 払出応答・処理結果が正常、既に要求中以外の場合
                            OpeChgUtil.delCollecting(conn, sotiId, FUNCTION_NAME, compBO.getUserId(), MHH);
                        }
                    }
                } else {
                    // エラーコード＝異常（正常以外）の場合
                    OpeChgUtil.delCollecting(conn, sotiId, FUNCTION_NAME, compBO.getUserId(), MHH);
                }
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
 * $Log: BattMeasInfoGetCompAcceptBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
