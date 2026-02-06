package jp.co.ntt_f.ops.operation.bizcomponent.remotectrl.remotectrlsetup.macsairconremotectrloutsdconnect;

import java.sql.SQLException;
import java.util.HashMap;
import java.util.Iterator;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.db.HintClause;
import jp.co.ntt_f.ops.base.util.db.InsertClause;
import jp.co.ntt_f.ops.base.util.db.OracleSequenceGenerator;
import jp.co.ntt_f.ops.base.util.db.OrderByClause;
import jp.co.ntt_f.ops.base.util.db.SelectClause;
import jp.co.ntt_f.ops.base.util.db.SimpleSQLExecuter;
import jp.co.ntt_f.ops.base.util.db.UpdateClause;
import jp.co.ntt_f.ops.base.util.db.WhereClause;
import jp.co.ntt_f.ops.base.util.log.InformationLogHelper;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.JmsConnectionFactoryConstants;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.common.constants.YoukyuSbtConstants;
import jp.co.ntt_f.ops.common.util.db.SimpleSQLExecuterUtil;
import jp.co.ntt_f.ops.operation.bizcomponent.base.AbstractOperationBusinessComponent;
import jp.co.ntt_f.ops.operation.common.bizcomponent.util.SendJmsQueueBO;
import jp.co.ntt_f.ops.operation.mdb.remotectrl.remotectrl.remotectrl.MacsAirconTemptSetupValGetReqBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;


/**
 * <p>[概 要] 温度設定値取得開始要求処理です。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2007/03/19 故障管理ID:0000165 対応</p>
 * <p>Copyright(c) 2005,2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 山中 泉
 * @author 2007/03/19 野崎 啓史 故障管理ID:0000165 故障対応
 */
final class TemptSetupValGetStartReqBC extends AbstractOperationBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: TemptSetupValGetStartReqBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名（処理名）です。
     */
    private static final String FUNCTION_NAME = "温度設定値取得開始要求処理";

    /**
     * 機能IDです。
     */
    private static final String FUNCTION_ID = "D0107";

    /**
     * プログラム名です。
     */
    private static final String PG_NAME = "TemptSetupValGetStartReqBC";

    /**
     * ヒント句 (SELECT) です。
     */
    private static final String HINT_SEL = DBUtil.createSelHintComment(PG_NAME);

    /**
     * ヒント句 (DELETE) です。
     */
    private static final String HINT_DEL = DBUtil.createDelHintComment(PG_NAME);

    /**
     * ヒント句 (INSERT) です。
     */
    private static final String HINT_INS = DBUtil.createInsHintComment(PG_NAME);

    /**
     * ヒント句 (UPDATE) です。
     */
    private static final String HINT_UPD = DBUtil.createUpdHintComment(PG_NAME);

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
                    .getMessageHandlingHelper(TemptSetupValGetStartReqBC.class);

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public TemptSetupValGetStartReqBC(BusinessComponentContext context) {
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
     * <p>[概 要] 温度設定値取得開始要求処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 温度設定値取得開始要求処理に失敗した場合
     * @throws EscapeBusinessComponentException 温度設定値取得開始要求処理に失敗した場合
     */
    protected void doMain(BusinessComponentContext context)
                    throws BusinessComponentException, EscapeBusinessComponentException {
        AbstractMacsAirconRemoteCtrlBO req = (AbstractMacsAirconRemoteCtrlBO) context
                        .get(AbstractMacsAirconRemoteCtrlBO.PARAM_KEY);
        try {
            DBConnection conn = (DBConnection) context.get(DB_CONNECTION_KEY);
            // MACS空調温度設定値取得要求電文
            AirconTemptSetupValGetReqBO reqBo = (AirconTemptSetupValGetReqBO) req;
            // 温度情報グループID取得
            Iterator temptInfoIt = temptInfoCheck(conn, reqBo);
            HashMap data = null;
            long ondgId = NullValueConstants.LONG_NULL;
            long enkseId = NullValueConstants.LONG_NULL;
            if (temptInfoIt.hasNext()) {
                data = (HashMap) temptInfoIt.next();
                ondgId = SimpleSQLExecuterUtil.getLongNull(data.get("A_ONDG_ID"));
                enkseId = SimpleSQLExecuterUtil.getLongNull(data.get("A_ENKSE_ID"));
            } else {
                // メッセージID（LZ00108）のログ出力
                MacsAirconLogUtil.writeDBErrorLog(FUNCTION_NAME,
                                reqBo.getUserId(), "E_REQUEST",
                                "A_YOUKYUK_ID = " + reqBo.getYoukyukId()
                                                + ", A_YOUKYU_SBT = "
                                                + YoukyuSbtConstants.REMOTE_CONTROL);
                throw new EscapeBusinessComponentException();

            }
            // 温度情報の存在チェック
            if (ondgId == NullValueConstants.LONG_NULL) {
                // 温度情報グループIDの払出
                ondgId = temptInfoGroupIdExpen(conn, reqBo);
                // 要求管理情報の更新
                requestUpdt(conn, reqBo, ondgId);
            //故障管理ID:0000165 追加開始
            } else {
                throw new EscapeBusinessComponentException();
            //故障管理ID:0000165 追加終了
            }
            // 遠隔制御設定の更新
            remoteCtrlSetupUpd(conn, reqBo, enkseId);

            // 空調温度情報設定値取得応答電文編集
            AirconTemptSetupValGetReplyBO resBo = new AirconTemptSetupValGetReplyBO(reqBo);
            resBo.setSenderFunctionId(FUNCTION_ID);
            resBo.setSenderFunctionName(FUNCTION_NAME);
            resBo.setStatus(AirconTemptSetupValGetReplyBO.STATUS_NORMAL);
            resBo.setOndgId(ondgId);
            // MACS空調遠隔制御機能へ空調温度設定値取得応答電文を送信
            context.put(AirconTemptSetupValGetReplyBO.PARAM_KEY, resBo);
            // MACS空調温度設定値取得要求電文編集
            MacsAirconTemptSetupValGetReqBO macsReqBo = new MacsAirconTemptSetupValGetReqBO(reqBo);
            macsReqBo.setMessageId(MacsAirconTemptSetupValGetReqBO.MESSAGE_ID);
            macsReqBo.setSenderFunctionId(FUNCTION_ID);
            macsReqBo.setSenderFunctionName(FUNCTION_NAME);
            macsReqBo.setEnkseId(enkseId);
            if (MHH.isDebug()) {
                MHH.debug("MACS空調温度設定値取得要求電文: " + macsReqBo.toString());
            }

            // JMSキューに送信する電文の編集
            SendJmsQueueBO sendBO = new SendJmsQueueBO();
            sendBO.setUserId(reqBo.getUserId());
            sendBO.setConnectionFactory(JmsConnectionFactoryConstants.JMS_CONNECTION_FACTORY);
            sendBO.setQueueName(MacsAirconTemptSetupValGetReqBO.QUEUE);
            sendBO.setMessage(macsReqBo);

            // JMSキュー送信用電文をコンテキストに設定する。
            context.put(SendJmsQueueBO.PARAM_KEY, sendBO);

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
     * <p>[概 要] 温度情報グループIDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBコネクション
     * @param reqBo MACS空調温度設定値取得要求電文
     * @return 温度情報グループID取得結果
     * @throws SQLException SQL発行時にエラーが発生した場合
     */
    private Iterator temptInfoCheck(DBConnection conn, AirconTemptSetupValGetReqBO reqBo)
                    throws SQLException {
        // 温度情報テーブルが存在するかをチェック
        WhereClause where = new WhereClause();
        SelectClause selClause = new SelectClause();
        OrderByClause ordClause = new OrderByClause();
        HintClause hintClauseSel = new HintClause();
        hintClauseSel.setComment(HINT_SEL);
        // 項目
        selClause.column("A_ONDG_ID");
        selClause.column("A_ENKSE_ID");
        // 検索条件
        where.longColumn("A_YOUKYUK_ID").equal(reqBo.getYoukyukId());
        where.intColumn("A_YOUKYU_SBT").equal(YoukyuSbtConstants.REMOTE_CONTROL);
        // 処理実行
        Iterator it = SimpleSQLExecuter.select(conn, "E_REQUEST", selClause, where,
                        ordClause, hintClauseSel).iterator();
        return it;
    }

    /**
     * <p>[概 要] 温度情報グループID払出を実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBコネクション
     * @param reqBo MACS空調温度設定値取得要求電文
     * @return 払出された温度情報グループID
     * @throws SQLException SQL発行時にエラーが発生した場合
     */
    private long temptInfoGroupIdExpen(DBConnection conn,
                    AirconTemptSetupValGetReqBO reqBo) throws SQLException {
        HintClause hintClauseIns = new HintClause();
        InsertClause insClause = new InsertClause();
        hintClauseIns.setComment(HINT_INS);
        long autoNo = OracleSequenceGenerator.nextLongValue(conn, "A_ONDG_ID_SEQ");
        insClause.longColumn("A_ONDG_ID").setValue(autoNo);
        insClause.timestampColumn("A_REC_TIMESTAMP").setSysdate();
        insClause.stringColumn("A_REC_UPDATE_ID").setValue(reqBo.getPersonalUserId());
        SimpleSQLExecuter.insert(conn, "E_ONDOGROUP", insClause, hintClauseIns);
        return autoNo;
    }

    /**
     * <p>[概 要] 要求管理情報の更新を実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBコネクション
     * @param reqBo MACS空調温度設定値取得要求電文
     * @param ondgId 温度情報グループID
     * @throws SQLException SQL発行時にエラーが発生した場合
     */
    private void requestUpdt(DBConnection conn, AirconTemptSetupValGetReqBO reqBo,
                    long ondgId) throws SQLException {
        HintClause hintClauseUpd = new HintClause();
        UpdateClause updClause = new UpdateClause();
        WhereClause where = new WhereClause();
        hintClauseUpd.setComment(HINT_UPD);
        updClause.longColumn("A_ONDG_ID").setValue(ondgId);
        updClause.timestampColumn("A_REC_TIMESTAMP").setSysdate();
        updClause.stringColumn("A_REC_UPDATE_ID").setValue(reqBo.getPersonalUserId());
        where.longColumn("A_YOUKYUK_ID").equal(reqBo.getYoukyukId());
        where.longColumn("A_YOUKYU_SBT").equal(YoukyuSbtConstants.REMOTE_CONTROL);
        SimpleSQLExecuter.update(conn, "E_REQUEST", updClause, where, hintClauseUpd, true);
    }

    /**
     * <p>[概 要] 遠隔制御設定の更新を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBコネクション
     * @param reqBo 空調温度設定値取得要求電文
     * @param enkseId 遠隔制御設定ID
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private void remoteCtrlSetupUpd(DBConnection conn, AirconTemptSetupValGetReqBO reqBo,
                    long enkseId) throws SQLException {

        UpdateClause updClause = new UpdateClause();
        WhereClause where = new WhereClause();
        HintClause hint = new HintClause();
        hint.setComment(HINT_UPD);
        updClause.intColumn("A_CONTL_KBN").setValue(reqBo.getContlKbn());
        updClause.timestampColumn("A_JIKKOU_DT").setSysdate();
        updClause.timestampColumn("A_REC_TIMESTAMP").setSysdate();
        updClause.stringColumn("A_REC_UPDATE_ID").setValue(reqBo.getPersonalUserId());
        where.longColumn("A_ENKSE_ID").equal(enkseId);
        SimpleSQLExecuter.update(conn, "E_REMCONTL", updClause, where, hint, true);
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
 * $Log: TemptSetupValGetStartReqBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
