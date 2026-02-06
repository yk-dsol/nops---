package jp.co.ntt_f.ops.operation.bizcomponent.remotectrl.remotectrlsetup.macsairconremotectrloutsdconnect;

import java.sql.SQLException;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.db.HintClause;
import jp.co.ntt_f.ops.base.util.db.SimpleSQLExecuter;
import jp.co.ntt_f.ops.base.util.db.UpdateClause;
import jp.co.ntt_f.ops.base.util.db.WhereClause;
import jp.co.ntt_f.ops.base.util.log.InformationLogHelper;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.ProcessResultConstants;
import jp.co.ntt_f.ops.common.constants.YoukyuSbtConstants;
import jp.co.ntt_f.ops.operation.bizcomponent.base.AbstractOperationBusinessComponent;
import jp.co.nttcom.parts.io.MessageHandlingHelper;


/**
 * <p>[概 要] 温度設定値取得終了要求処理です。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/06/21 CWK2-0079 PT2 対応</p>
 * <p>[履 歴] 2007/03/19 故障管理ID:0000165 対応</p>
 * <p>Copyright(c) 2005,2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 山中 泉
 * @author 2006/06/21 梅崎 聡 CWK2-0079 PT2 故障対応
 * @author 2007/03/19 野崎 啓史 故障管理ID:0000165 故障対応
 */
final class TemptSetupValGetEndReqBC extends AbstractOperationBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: TemptSetupValGetEndReqBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名（処理名）です。
     */
    private static final String FUNCTION_NAME = "温度設定値取得終了要求処理";

    /**
     * 機能IDです。
     */
    private static final String FUNCTION_ID = "D0107";

    /**
     * プログラム名です。
     */
    private static final String PG_NAME = "TemptSetupValGetEndReqBC";

    /**
     * ヒント句 (DELETE) です。
     */
    private static final String HINT_DEL = DBUtil.createDelHintComment(PG_NAME);

    //故障管理ID:0000165 追加開始
    /**
     * ヒント句 (UPDATE) です。
     */
    private static final String HINT_UPDATE = DBUtil.createUpdHintComment(PG_NAME);
    //故障管理ID:0000165 追加終了

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
                    .getMessageHandlingHelper(TemptSetupValGetEndReqBC.class);

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public TemptSetupValGetEndReqBC(BusinessComponentContext context) {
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
        try {
            DBConnection conn = (DBConnection) context.get(DB_CONNECTION_KEY);
            // MACS空調温度設定値取得終了要求電文受信
            MacsAirconTemptSetupValGetEndReqBO reqBo = (MacsAirconTemptSetupValGetEndReqBO) req;

            // CWK2-0079 PT2 追加開始
            // 温度情報グループレコードロック
            TemptInfoGroupLockBO temptInfoGroupLockBO = new TemptInfoGroupLockBO();
            temptInfoGroupLockBO.setOndgId(reqBo.getOndgId());
            TemptInfoGroupLockDAO temptInfoGroupLockDAO = new TemptInfoGroupLockDAO(reqBo.getUserId());
            temptInfoGroupLockDAO.select(conn, temptInfoGroupLockBO);

            // 温度情報レコードロック
            TemptInfoLockBO temptInfoLockBO = new TemptInfoLockBO();
            temptInfoLockBO.setOndgId(reqBo.getOndgId());
            TemptInfoLockDAO temptInfoLockDAO = new TemptInfoLockDAO(reqBo.getUserId());
            temptInfoLockDAO.select(conn, temptInfoLockBO);
            // CWK2-0079 PT2 追加終了

            // 温度情報の削除
            WhereClause where = new WhereClause();
            HintClause hint = new HintClause();
            hint.setComment(HINT_DEL);
            // 削除条件
            where.longColumn("A_ONDG_ID").equal(reqBo.getOndgId());
            // 処理実行
            SimpleSQLExecuter.delete(conn, "E_ONDO", where, hint);

            // 温度情報グループの削除
            where.clear();
            where.longColumn("A_ONDG_ID").equal(reqBo.getOndgId());
            SimpleSQLExecuter.delete(conn, "E_ONDOGROUP", where, hint);

            //故障管理ID:0000165 追加開始
            hint.setComment(HINT_UPDATE);
            hint.setAccessPath("INDEX(E_REQUEST E_REQUEST_N1)");

            where.clear();
            where.intColumn("A_YOUKYU_SBT").equal(YoukyuSbtConstants.REMOTE_CONTROL);
            where.longColumn("A_ONDG_ID").equal(reqBo.getOndgId());

            UpdateClause update = new UpdateClause();
            update.longColumn("A_ONDG_ID").setNull();
            update.timestampColumn("A_REC_TIMESTAMP").setSysdate();
            update.stringColumn("A_REC_UPDATE_ID").setValue(reqBo.getPersonalUserId());
            SimpleSQLExecuter.update(conn, "E_REQUEST", update, where, hint, false);
            //故障管理ID:0000165 追加終了

            // MACS空調温度設定値取得終了応答電文編集
            MacsAirconTemptSetupValGetEndReplyBO resBo = new MacsAirconTemptSetupValGetEndReplyBO(reqBo);
            resBo.setSenderFunctionId(FUNCTION_ID);
            resBo.setSenderFunctionName(FUNCTION_NAME);
            resBo.setProcessResult(ProcessResultConstants.NORMAL);
            // MACS空調遠隔制御機能へMACS空調温度設定値取得終了応答電文を送信
            context.put(MacsAirconTemptSetupValGetEndReplyBO.PARAM_KEY, resBo);
            if (MHH.isDebug()) {
                MHH.debug("MACS空調温度設定値取得終了応答電文: " + resBo.toString());
            }

        } catch (SQLException e) {
            throw new BusinessComponentException(e.getMessage(), e);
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
 * $Log: TemptSetupValGetEndReqBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
