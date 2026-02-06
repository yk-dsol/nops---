package jp.co.ntt_f.ops.mediation.bizcomponent.monitor.msgctrl.aircontemptsetup;

import java.sql.SQLException;
import java.util.List;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.message.eis.AbstractNodeMessage;
import jp.co.ntt_f.ops.base.message.eis.IEisMessage;
import jp.co.ntt_f.ops.base.message.eis.items.node.SenderFunctionId;
import jp.co.ntt_f.ops.base.message.eis.items.node.SenderFunctionName;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.db.HintClause;
import jp.co.ntt_f.ops.base.util.db.InsertClause;
import jp.co.ntt_f.ops.base.util.db.OracleSequenceGenerator;
import jp.co.ntt_f.ops.base.util.db.SimpleSQLExecuter;
import jp.co.ntt_f.ops.base.util.db.WhereClause;
import jp.co.ntt_f.ops.base.util.log.InformationLogHelper;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.ContlKbnCdConstants;
import jp.co.ntt_f.ops.common.constants.ErrorCdConstants;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.common.constants.SotiIfCdConstants;
import jp.co.ntt_f.ops.mediation.bizcomponent.base.AbstractMediationBusinessComponent;
import jp.co.ntt_f.ops.mediation.common.bizcomponent.util.MessageSendBO;
import jp.co.ntt_f.ops.message.eis.common.items.ErrCd;
import jp.co.ntt_f.ops.message.eis.common.items.ProcResult;
import jp.co.ntt_f.ops.message.eis.node.AirconTemptSetupValChgReplyMsgBO;
import jp.co.ntt_f.ops.message.eis.node.AirconTemptSetupValGetReplyMsgBO;
import jp.co.ntt_f.ops.message.eis.node.MureCommTrblNoticeBO;
import jp.co.ntt_f.ops.message.eis.node.SnmpCommTrblNoticeBO;
import jp.co.ntt_f.ops.message.eis.node.items.HeHuFlg;
import jp.co.ntt_f.ops.message.eis.node.items.SeigyoGid;
import jp.co.nttcom.parts.io.MessageHandlingHelper;


/**
 * <p>[概 要] 空調温度設定ＭＵＲＥ通信異常処理ビジネスコンポーネントです。</p>
 * <p>[詳 細] 空調温度設定ＭＵＲＥ通信異常処理を実行します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/06/21 CWK2-0079 PT2 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 原口 雅則
 * @author 2006/06/21 梅崎 聡 CWK2-0079 PT2 故障対応
 */
public final class AirconTemptSetupValMURECommTrblBC extends AbstractMediationBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: AirconTemptSetupValMURECommTrblBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名（処理名）：ＭＵＲＥ通信異常処理
     */
    private static final String FUNCTION_NAME = "空調温度設定ＭＵＲＥ通信異常処理";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
    .getMessageHandlingHelper(AirconTemptSetupValMURECommTrblBC.class);

    /**
     * プログラム名です。
     */
    private static final String PG_NAME = "MURECommTrblBC";

    /**
     * ヒント句 (INSERT) です。
     */
    private static final String HINT_INS = DBUtil.createInsHintComment(PG_NAME);

    /**
     * ヒント句 (DELETE) です。
     */
    private static final String HINT_DEL = DBUtil.createDelHintComment(PG_NAME);

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public AirconTemptSetupValMURECommTrblBC() {

        this(null);
    }


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param componentContext 共有オブジェクト格納オブジェクト
     */
    public AirconTemptSetupValMURECommTrblBC(BusinessComponentContext componentContext) {

        super(componentContext);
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

        AbstractNodeMessage req = (AbstractNodeMessage) context
        .get(IEisMessage.RECEIVED_MESSAGE_KEY);

        // 開始ログ
        InformationLogHelper infoLogHelper = new InformationLogHelper();
        infoLogHelper.setExecutorName(FUNCTION_NAME);
        infoLogHelper.setUserId(req.getUserId());
        infoLogHelper.setMessageId(AirconTemptSetupConstants.INFO_START);
        infoLogHelper.setMessageValues(new Object[]{FUNCTION_NAME});
        infoLogHelper.writeLog();
    }


    /**
     * <p>[概 要] 空調温度設定ＭＵＲＥ通信異常処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 空調温度設定ＭＵＲＥ通信異常処理に失敗した場合
     * @throws EscapeBusinessComponentException 空調温度設定ＭＵＲＥ通信異常処理に失敗した場合
     */
    protected void doMain(BusinessComponentContext context)
    throws BusinessComponentException, EscapeBusinessComponentException {

        if (MHH.isDebug()) {
            MHH.debug(FUNCTION_NAME + "開始");
        }

        IEisMessage eisMessage = (IEisMessage) context.get(IEisMessage.RECEIVED_MESSAGE_KEY);
        String messageId = eisMessage.getMessageId();

        // ＳＮＭＰ通信異常通知の場合は処理を終了する。
        if (messageId.equals(SnmpCommTrblNoticeBO.MESSAGE_ID.getValue())) {

            if (MHH.isDebug()) {
                MHH.debug(FUNCTION_NAME + "終了");
            }
            return;
        }

        // ＭＵＲＥ通信異常電文取得
        MureCommTrblNoticeBO recvBO = (MureCommTrblNoticeBO) context
                        .get(IEisMessage.RECEIVED_MESSAGE_KEY);
        if (MHH.isDebug()) {
            MHH.debug("ＭＵＲＥ通信異常電文：" + recvBO.toString());
        }
        // "発生・復旧フラグ" を取得する。
        HeHuFlg heHuFlg = recvBO.getHeHuFlg();
        if (heHuFlg.isRest()) {
            // 復旧のときは何もしない。
            if (MHH.isDebug()) {
                MHH.debug(FUNCTION_NAME + "終了");
            }
            return;
        }

        try {

            // ＤＢコネクションの取得
            DBConnection conn = (DBConnection)context.get(DB_CONNECTION_KEY);

            // 受信結果から更新対象情報を特定する
            List targetInfo = selectCommTrblSetupTargetInfo(conn, recvBO);

            int sotiIfCd;
            CommTrblSetupTargetInfoGetBO targetBO = null;

            // 取得した更新対象分処理をする。
            // 更新対象情報がデータなしの場合、処理を終了する。
            for (int i = 0; i < targetInfo.size(); i++) {

                targetBO = (CommTrblSetupTargetInfoGetBO)targetInfo.get(i);

                // 監視装置・設備I/F種別が "SNMP装置" の場合、処理を終了する。
                sotiIfCd = targetBO.getSotiIfCd();
                if (sotiIfCd == SotiIfCdConstants.SNMP) {
                    continue;
                }

                if (targetBO.getContlKbn() == ContlKbnCdConstants.TEMPT_CHANGE) {
                    // MACS空調温度変更処理の場合

                    // MACS空調遠隔制御結果に「通信異常」を格納する。
                    insertMACSAirconRemoteCtrlResultCommTrbl(conn, targetBO);

                } else if (targetBO.getContlKbn() == ContlKbnCdConstants.TEMPT_GET) {
                    // MACS空調温度取得処理の場合

                    // CWK2-0079 PT2 追加開始
                    // 温度情報グループレコードロック
                    int lockCnt = lockTemptInfoGroup(conn, recvBO.getUserId(), targetBO.getOndgId());

                    if (lockCnt > 0) {
                    // CWK2-0079 PT2 追加終了

                    // 温度情報の該当情報を削除する
                    deleteTemptInfoErr(conn, targetBO.getZoneNo(), targetBO.getOndgId());

                    // 温度情報へエラーを登録する
                    insertTemptInfoErr(conn, targetBO.getZoneNo(), targetBO.getOndgId(), targetBO.getSotiId());

                    // CWK2-0079 PT2 追加開始
                    }
                    // CWK2-0079 PT2 追加終了
                }

                // 取得情報を制御依頼情報から削除（完了）する
                AirconTemptSetupUtil.updateCtrlReqInfoComp(
                        conn, targetBO.getSeigyoGid(), targetBO.getSeigyoMdt(), null);
            }

            /*
             * 業務ＳＶへの応答電文編集
             */
            if (targetBO != null
                    && targetBO.getContlKbn() == ContlKbnCdConstants.TEMPT_GET
                    && targetBO.getOndgId() != NullValueConstants.LONG_NULL) {
                // 温度取得処理の場合

                AirconTemptSetupValGetReplyMsgBO msgBO = new AirconTemptSetupValGetReplyMsgBO();

                msgBO.setProcResult(ProcResult.NORMAL);
                msgBO.setErrCd(ErrCd.NORMAL);
                msgBO.setSeigyoGid(new SeigyoGid(targetBO.getSeigyoGid()));

                if (MHH.isDebug()) {
                    MHH.debug("空調温度設定値取得応答電文：" + msgBO.toString());
                }

                // 業務サーバ返信処理用電文の編集
                MessageSendBO sendBO = new MessageSendBO();
                sendBO.setUserId(recvBO.getUserId());
                sendBO.setMessage(msgBO);
                msgBO.setOpcSbtCd(recvBO.getOpcSbtCd());

                // 送信元機能 ID、送信元機能名には定数化した電文項目オブジェクトを設定します。
                msgBO.setSenderFunctionId(new SenderFunctionId(AirconTemptSetupConstants.FUNCTION_ID));
                msgBO.setSenderFunctionName(new SenderFunctionName(FUNCTION_NAME));

                // 業務サーバ返信処理用電文をコンテキストに設定する。
                context.put(MessageSendBO.PARAM_KEY, sendBO);

            } else if (targetBO != null
                    && targetBO.getContlKbn() == ContlKbnCdConstants.TEMPT_CHANGE
                    && targetBO.getOndgId() != NullValueConstants.LONG_NULL) {
                // 温度変更処理の場合

                AirconTemptSetupValChgReplyMsgBO msgBO = new AirconTemptSetupValChgReplyMsgBO();

                msgBO.setProcResult(ProcResult.NORMAL);
                msgBO.setErrCd(ErrCd.NORMAL);
                msgBO.setSeigyoGid(new SeigyoGid(targetBO.getSeigyoGid()));
                msgBO.setOpcSbtCd(recvBO.getOpcSbtCd());

                // 送信元機能 ID、送信元機能名には定数化した電文項目オブジェクトを設定します。
                msgBO.setSenderFunctionId(new SenderFunctionId(AirconTemptSetupConstants.FUNCTION_ID));
                msgBO.setSenderFunctionName(new SenderFunctionName(FUNCTION_NAME));

                if (MHH.isDebug()) {
                    MHH.debug("空調温度設定値変更応答電文：" + msgBO.toString());
                }

                // 業務サーバ返信処理用電文の編集
                MessageSendBO sendBO = new MessageSendBO();
                sendBO.setUserId(recvBO.getUserId());
                sendBO.setMessage(msgBO);

                // 業務サーバ返信処理用電文をコンテキストに設定する。
                context.put(MessageSendBO.PARAM_KEY, sendBO);
            }

        } catch (SQLException e) {
            // データベース異常
            // ※ログは基盤で出力
            throw new BusinessComponentException(e.getMessage(), e);
        }

        if (MHH.isDebug()) {
            MHH.debug(FUNCTION_NAME + "終了");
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

        AbstractNodeMessage req = (AbstractNodeMessage) context
                        .get(IEisMessage.RECEIVED_MESSAGE_KEY);

        // 終了ログ
        InformationLogHelper infoLogHelper = new InformationLogHelper();
        infoLogHelper.setExecutorName(FUNCTION_NAME);
        infoLogHelper.setUserId(req.getUserId());
        infoLogHelper.setMessageId(AirconTemptSetupConstants.INFO_END);
        infoLogHelper.setMessageValues(new Object[] {FUNCTION_NAME});
        infoLogHelper.writeLog();
    }


    /**
     * <p>[概 要] 通信異常設定対象の特定を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn ＤＢコネクション
     * @param recvBO ＭＵＲＥ通信異常通知電文
     * @return 通信異常設定対象
     * @throws SQLException 通信異常設定対象の取得に失敗した場合
     */
    private List selectCommTrblSetupTargetInfo(
            DBConnection conn,
            MureCommTrblNoticeBO recvBO)
    throws SQLException {

        // センタ接続装置ＩＤから制御依頼を検索し装置を特定する。
        CommTrblSetupTargetInfoGetBO targetInfoBO = new CommTrblSetupTargetInfoGetBO();

        String centerDivId = recvBO.getCenterDivId().getValue();    // センタ接続装置IDを取得

        targetInfoBO.setCenterDivId(centerDivId);

        CommTrblSetupTargetInfoGetDAO targetInfoDAO =
                    new CommTrblSetupTargetInfoGetDAO(recvBO.getUserId());

        return (List) targetInfoDAO.select(conn, targetInfoBO);
    }


    /**
     * <p>[概 要] MACS空調遠隔制御結果に通信異常を登録します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn ＤＢコネクション
     * @param targetBO MACS空調遠隔制御情報
     * @return 登録件数
     * @throws SQLException MACS空調遠隔制御結果の登録に失敗した場合
     */
    private int insertMACSAirconRemoteCtrlResultCommTrbl(
            DBConnection conn,
            CommTrblSetupTargetInfoGetBO targetBO)
    throws SQLException {

        // MACS空調遠隔制御結果を登録する
        InsertClause insert = new InsertClause();
        HintClause hint = new HintClause();
        hint.setComment(HINT_INS);

        // MACS空調遠隔制御結果ID
        long macsSeigyokId = OracleSequenceGenerator.nextLongValue(conn, "A_MACS_SEIGYOK_ID_SEQ");

        insert.longColumn("A_MACS_SEIGYOK_ID").setValue(macsSeigyokId);
        insert.longColumn("A_MACS_SEIGYOS_ID").setValue(targetBO.getMacsSeigyosId());
        insert.timestampColumn("A_TIME").setSysdate();
        insert.stringColumn("A_ERROR_CD").setValue(ErrorCdConstants.MURE_COMM_ERROR);
        insert.stringColumn("A_ONDO_SET").setValue(targetBO.getOndoSet());
        insert.stringColumn("A_STE_HUKA_CD").setNull();
        insert.stringColumn("A_SEIGYOFUKAINFO_CD").setNull();
        insert.timestampColumn("A_REC_TIMESTAMP").setSysdate();
        insert.stringColumn("A_REC_UPDATE_ID").setValue(AirconTemptSetupConstants.FUNCTION_ID);

        return SimpleSQLExecuter.insert(conn, "E_MACS_REMCONTL_K", insert, hint);
    }

    /**
     * <p>[概 要] 温度情報の削除を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn ＤＢコネクション
     * @param zoneNo ゾーン番号
     * @param ondgId 温度情報グループID
     * @return 削除件数
     * @throws SQLException 温度情報の削除に失敗した場合
     */
    private int deleteTemptInfoErr(
            DBConnection conn,
            String zoneNo,
            long ondgId)
    throws SQLException {

        WhereClause where = new WhereClause();
        HintClause hint = new HintClause();
        hint.setComment(HINT_DEL);

        where.longColumn("A_ONDG_ID").equal(ondgId);
        where.stringColumn("A_ZONE_NO").equal(zoneNo);

        return SimpleSQLExecuter.delete(conn, "E_ONDO", where, hint);
    }

    /**
     * <p>[概 要] 温度情報のエラー登録を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn ＤＢコネクション
     * @param zoneNo ゾーン番号
     * @param ondgId 温度情報グループID
     * @param sotiId 監視装置ID
     * @return 登録件数
     * @throws SQLException 温度情報の登録に失敗した場合
     */
    private int insertTemptInfoErr(
            DBConnection conn,
            String zoneNo,
            long ondgId,
            String sotiId)
    throws SQLException {

        // 温度情報を登録する
        InsertClause insert = new InsertClause();
        HintClause hint = new HintClause();
        hint.setComment(HINT_INS);

        // 温度情報ID
        long ondId = OracleSequenceGenerator.nextLongValue(conn, "A_OND_ID_SEQ");

        insert.longColumn("A_OND_ID").setValue(ondId);
        insert.longColumn("A_ONDG_ID").setValue(ondgId);
        insert.stringColumn("A_SOTI_ID").setValue(sotiId);
        insert.timestampColumn("A_TIME").setSysdate();
        insert.stringColumn("A_ERROR_CD").setValue(ErrorCdConstants.MURE_COMM_ERROR);
        insert.stringColumn("A_ZONE_NO").setValue(zoneNo);
        insert.stringColumn("A_UNIT_NO").setValue(AirconTemptSetupConstants.UNIT_NO);
        insert.intColumn("A_UKETUKE_CD").setValue(AirconTemptSetupConstants.INT_INIT);
        insert.stringColumn("A_ONDO").setNull();
        insert.intColumn("A_UNTN_CD").setValue(AirconTemptSetupConstants.INT_INIT);
        insert.intColumn("A_JYOTAI_CD").setValue(AirconTemptSetupConstants.INT_INIT);
        insert.stringColumn("A_ONDO_SET_S").setNull();
        insert.stringColumn("A_ONDO_SET_H").setNull();
        insert.timestampColumn("A_REC_TIMESTAMP").setSysdate();
        insert.stringColumn("A_REC_UPDATE_ID").setValue(AirconTemptSetupConstants.FUNCTION_ID);

        return SimpleSQLExecuter.insert(conn, "E_ONDO", insert, hint);
    }

    /**
     * <p>[概 要] 温度情報グループのロックを行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0079 PT2 対応により追加。</p>
     * @param conn ＤＢコネクション
     * @param userId ユーザID
     * @param ondgId 温度情報グループID
     * @return ロック件数
     * @throws SQLException 終了処理の実行に失敗した場合
     */
    private int lockTemptInfoGroup(
            DBConnection conn,
            String userId,
            long ondgId)
    throws SQLException {

        // 温度情報グループレコードロック
        TemptInfoGroupLockBO temptInfoGroupLockBO = new TemptInfoGroupLockBO();
        temptInfoGroupLockBO.setOndgId(ondgId);

        TemptInfoGroupLockDAO temptInfoGroupLockDAO = new TemptInfoGroupLockDAO(userId);
        List lockList = (List)temptInfoGroupLockDAO.select(conn, temptInfoGroupLockBO);

        return lockList.size();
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
 * $Log: AirconTemptSetupValMURECommTrblBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
