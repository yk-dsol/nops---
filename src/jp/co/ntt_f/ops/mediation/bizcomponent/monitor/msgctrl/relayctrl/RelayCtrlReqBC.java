package jp.co.ntt_f.ops.mediation.bizcomponent.monitor.msgctrl.relayctrl;

import java.math.BigDecimal;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.IBusinessComponent;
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
import jp.co.ntt_f.ops.base.util.db.UpdateClause;
import jp.co.ntt_f.ops.base.util.db.WhereClause;
// CWK2-0104 FC2, CWK2-0125 FC2 削除行
//import jp.co.ntt_f.ops.base.util.log.ErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.InformationLogHelper;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
// CWK2-0104 FC2, CWK2-0125 FC2 追加行
import jp.co.ntt_f.ops.base.util.log.WarningLogHelper;
import jp.co.ntt_f.ops.common.constants.ErrorCdConstants;
import jp.co.ntt_f.ops.mediation.bizcomponent.base.AbstractMediationBusinessComponent;
import jp.co.ntt_f.ops.mediation.common.bizcomponent.replyrecv.ReplyRecvConstants;
import jp.co.ntt_f.ops.mediation.common.bizcomponent.replyrecv.ReplyRecvTimeoutNoticeBO;
import jp.co.ntt_f.ops.mediation.common.bizcomponent.replyrecv.ReplyRecvTimerReqBC;
import jp.co.ntt_f.ops.mediation.common.bizcomponent.util.MessageSendBO;
import jp.co.ntt_f.ops.message.eis.common.items.ClockInfo;
import jp.co.ntt_f.ops.message.eis.common.items.ErrCd;
import jp.co.ntt_f.ops.message.eis.common.items.ProcResult;
import jp.co.ntt_f.ops.message.eis.common.items.REUANo;
import jp.co.ntt_f.ops.message.eis.mure.RelayCtrlReqMsgBO;
import jp.co.ntt_f.ops.message.eis.node.RelayCtrlReplyInfoMsgBO;
import jp.co.ntt_f.ops.message.eis.node.RelayCtrlReqInfoMsgBO;
import jp.co.ntt_f.ops.message.eis.node.items.SeigyoGid;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.integration.systemconnection.ComwareEisConnectionException;


/**
 * <p>[概 要] リレー制御依頼処理ビジネスコンポーネントです。</p>
 * <p>[詳 細] リレー制御依頼処理を実行します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/09/13 CWK2-0104 FC2, CWK2-0125 FC2 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 原口 雅則
 * @author 2006/09/13 山口 優 CWK2-0104 FC2 ログ改善
 * @author 2006/09/13 山口 優 CWK2-0125 FC2 ログ改善
 */
final class RelayCtrlReqBC extends AbstractMediationBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: RelayCtrlReqBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 機能IDです。
     */
    private static final String FUNCTION_ID = "A1860";

    /**
     * 実行機能名（処理名）：リレー制御依頼処理
     */
    private static final String FUNCTION_NAME = "リレー制御依頼処理";

    /**
     * 各処理の開始時に出力するログのメッセージIDです。
     */
    private static final String INFO_START = "LZ00106";

    /**
     * 各処理の終了時に出力するログのメッセージIDです。
     */
    private static final String INFO_END = "LZ00107";

    /**
     * 通信異常（接続異常）のメッセージＩＤです。
     */
    private static final String ERR_COMMUNICATION = "LZ00102";

    /**
     * 該当データなしのメッセージIDです。
     */
    private static final String ERR_NOTFOUND = "LZ00108";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
    .getMessageHandlingHelper(RelayCtrlReqBC.class);

    /**
     * プログラム名です。
     */
    private static final String PG_NAME = "RelayCtrlReqBC";

    /**
     * ヒント句 (SELECT) です。
     */
    private static final String HINT_SEL = DBUtil.createSelHintComment(PG_NAME);

    /**
     * ヒント句 (INSERT) です。
     */
    private static final String HINT_INS = DBUtil.createInsHintComment(PG_NAME);

    /**
     * ヒント句 (UPDATE) です。
     */
    private static final String HINT_UPD = DBUtil.createUpdHintComment(PG_NAME);


    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public RelayCtrlReqBC() {

        this(null);
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param componentContext 共有オブジェクト格納オブジェクト
     */
    public RelayCtrlReqBC(BusinessComponentContext componentContext) {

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
        infoLogHelper.setMessageId(INFO_START);
        infoLogHelper.setMessageValues(new Object[]{FUNCTION_NAME});
        infoLogHelper.writeLog();

    }


    /**
     * <p>[概 要] リレー制御依頼処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException リレー制御依頼処理に失敗した場合
     * @throws EscapeBusinessComponentException リレー制御依頼処理に失敗した場合
     */
    protected void doMain(BusinessComponentContext context)
    throws BusinessComponentException, EscapeBusinessComponentException {

        if (MHH.isDebug()) {
            MHH.debug(FUNCTION_NAME + "開始");
        }

        // リレー制御要求情報電文
        RelayCtrlReqInfoMsgBO recvBO = (RelayCtrlReqInfoMsgBO) context
                        .get(IEisMessage.RECEIVED_MESSAGE_KEY);
        if (MHH.isDebug()) {
            MHH.debug("リレー制御要求情報電文：" + recvBO.toString());
        }

        // ＤＢコネクションの取得
        DBConnection conn = (DBConnection)context.get(DB_CONNECTION_KEY);

        // 制御対象情報
        List ctrlReqInfo = null;

        try {

            // リレー制御依頼電文作成
            RelayCtrlReqMsgBO sendMureBO = new RelayCtrlReqMsgBO();

            // RE・UA 番号
            sendMureBO.setReUaNo(new REUANo(recvBO.getXferuaNo().getValue()));

            // リレ番号
            sendMureBO.setRelayNo(recvBO.getRelayNo());
            if (MHH.isDebug()) {
                MHH.debug("リレー制御依頼電文：" + sendMureBO.toString());
            }

            // 制御対象情報を取得する。
            ctrlReqInfo = selectCtrlReqInfo(conn, recvBO);
            // 制御対象情報が該当データなしの場合
            if (ctrlReqInfo.isEmpty()) {
                // エラーログ出力
                String table = "E_SEIGYO_REQ";
                StringBuffer key = new StringBuffer();
                key.append("A_ENKSE_ID = ");
                key.append(recvBO.getEnkseId().getValue());
                key.append(", A_IRAI_STS_CD = 1");
                // CWK2-0125 FC2 修正開始
//                writeErrorLogMsg(FUNCTION_NAME, recvBO.getUserId(),
//                            ERR_NOTFOUND, new Object[] {table, key.toString()});
                writeWarningLogMsg(FUNCTION_NAME, recvBO.getUserId(),
                            ERR_NOTFOUND, new Object[] {table, key.toString()});
                // CWK2-0125 FC2 修正終了
                throw new EscapeBusinessComponentException();
            }

            // MURE/IMREへ電文送信
            sendToMureIndirectly(recvBO.getCenterDivId().getValue(), sendMureBO);

            long seigyoGid = ((BigDecimal)ctrlReqInfo.get(0)).longValue();
            String seigyoMdt = (String)ctrlReqInfo.get(1);

            // 送信正常
            // 応答受信タイムアウト通知電文作成
            ReplyRecvTimeoutNoticeBO timeoutBO = new ReplyRecvTimeoutNoticeBO();
            timeoutBO.setUserId(recvBO.getUserId());
            timeoutBO.setOpcSbtCd(recvBO.getOpcSbtCd().getValue());
            timeoutBO.setOprtCd(ReplyRecvConstants.OPRT_CD_RELAY_CTRL);
            timeoutBO.setCenterDivId(recvBO.getCenterDivId().getValue());
            timeoutBO.setXferuaNo(recvBO.getXferuaNo().getValue());
            timeoutBO.setSeigyoGid(seigyoGid);
            timeoutBO.setSeigyoMdt(seigyoMdt);
            timeoutBO.setTimerReqTime(new Timestamp(System.currentTimeMillis()));
            timeoutBO.setTimeoutBC(new RelayCtrlReplyRetryTimeoutBC());
            context.put(ReplyRecvTimeoutNoticeBO.PARAM_KEY, timeoutBO);

            // 応答受信タイマ依頼処理
            IBusinessComponent bc = new ReplyRecvTimerReqBC(context);
            bc.action();

        } catch (ComwareEisConnectionException connEx) {
            // CWK2-0104 FC2 修正開始
//            writeFatalErrorLog(recvBO.getUserId(),
//                            ERR_COMMUNICATION,
//                            new String[] {"通信サーバ～ＭＵＲＥ"},
//                            connEx);
            writeWarningLog(recvBO.getUserId(),
                            ERR_COMMUNICATION,
                            new String[] {"通信サーバ～ＭＵＲＥ"},
                            connEx);
            // CWK2-0104 FC2 修正終了

            try {

                // 一般設備遠隔制御結果の存在チェック
                List resultExist = selectGeneralEquipRemoteCtrlResult(conn, recvBO);

                // 処理結果が存在ありの場合、一般設備遠隔制御結果を更新する
                if (!resultExist.isEmpty()) {

                    // 一般設備遠隔制御結果を更新する
                    updateGeneralEquipRemoteCtrlResult(conn, recvBO, resultExist);

                // 処理結果が存在なしの場合、一般設備遠隔制御結果を登録する
                } else {

                    // 一般設備遠隔制御結果を登録する
                    insertGeneralEquipRemoteCtrlResult(conn, recvBO);
                }

                // 取得情報を制御依頼情報から削除（完了）する
                updateCtrlReqInfoComp(conn, recvBO, ctrlReqInfo);

                // 応答電文を編集する
                RelayCtrlReplyInfoMsgBO msgBO = new RelayCtrlReplyInfoMsgBO();
                long seigyoGid = ((BigDecimal)ctrlReqInfo.get(0)).longValue();

                msgBO.setXferuaNo(recvBO.getXferuaNo());
                msgBO.setClockInfo(new ClockInfo());
                msgBO.setProcResult(ProcResult.NORMAL);
                msgBO.setErrCd(ErrCd.NORMAL);
                msgBO.setRelayNo(recvBO.getRelayNo());
                msgBO.setSeigyoGid(new SeigyoGid(seigyoGid));
                msgBO.setOpcSbtCd(recvBO.getOpcSbtCd());

                // 送信元機能 ID、送信元機能名には定数化した電文項目オブジェクトを設定します。
                msgBO.setSenderFunctionId(new SenderFunctionId(FUNCTION_ID));
                msgBO.setSenderFunctionName(new SenderFunctionName(FUNCTION_NAME));

                if (MHH.isDebug()) {
                    MHH.debug("リレー制御応答情報電文：" + msgBO.toString());
                }

                // 業務サーバ返信処理用電文の編集
                MessageSendBO sendBO = new MessageSendBO();
                sendBO.setUserId(recvBO.getUserId());
                sendBO.setMessage(msgBO);

                // 業務サーバ返信処理用電文をコンテキストに設定する。
                context.put(MessageSendBO.PARAM_KEY, sendBO);

            } catch (SQLException e) {
                // データベース異常
                throw new BusinessComponentException(e.getMessage(), e);
            }

        } catch (SQLException e) {
            // データベース異常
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
        infoLogHelper.setMessageId(INFO_END);
        infoLogHelper.setMessageValues(new Object[] {FUNCTION_NAME});
        infoLogHelper.writeLog();
    }


    /**
     * <p>[概 要] 一般設備遠隔制御結果の存在チェックを行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn ＤＢコネクション
     * @param recvBO リレー制御応答電文
     * @return 一般設備制御結果
     * @throws SQLException 終了処理の実行に失敗した場合
     */
    private List selectGeneralEquipRemoteCtrlResult(
            DBConnection conn,
            RelayCtrlReqInfoMsgBO recvBO)
    throws SQLException {

        // 一般設備遠隔制御結果の存在チェック
        GeneralEquipRemoteCtrlResultExistBO resultExistBO = new GeneralEquipRemoteCtrlResultExistBO();

        long enkseId =                                              // 遠隔制御設定ＩＤを取得
            recvBO.getEnkseId().getValue();

        resultExistBO.setEnkseId(enkseId);

        GeneralEquipRemoteCtrlResultExistDAO resultExistDAO =
                    new GeneralEquipRemoteCtrlResultExistDAO(recvBO.getUserId());

        return (List) resultExistDAO.select(conn, resultExistBO);
    }


    /**
     * <p>[概 要] 一般設備遠隔制御結果の更新を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn ＤＢコネクション
     * @param recvBO リレー制御要求情報電文
     * @param resultExist 一般設備遠隔制御結果
     * @return 更新件数
     * @throws SQLException 終了処理の実行に失敗した場合
     */
    private int updateGeneralEquipRemoteCtrlResult(
            DBConnection conn,
            RelayCtrlReqInfoMsgBO recvBO,
            List resultExist)
    throws SQLException {

        // 一般設備遠隔制御結果を更新する
        UpdateClause update = new UpdateClause();
        WhereClause where = new WhereClause();
        HintClause hint = new HintClause();
        hint.setComment(HINT_UPD);

        long ipanRemcontlId =                               // 一般設備遠隔制御結果ID
            ((GeneralEquipRemoteCtrlResultExistBO)resultExist.get(0)).getIpanRemcontlId();
        long enkseId =                                      // 遠隔制御設定ＩＤ
            recvBO.getEnkseId().getValue();

        update.timestampColumn("A_TIME").setSysdate();
        update.stringColumn("A_ERROR_CD").setValue(ErrorCdConstants.MURE_COMM_ERROR);
        update.stringColumn("A_SEIGYOFUKAINFO_CD").setNull();
        update.timestampColumn("A_REC_TIMESTAMP").setSysdate();
        update.stringColumn("A_REC_UPDATE_ID").setValue(FUNCTION_ID);

        where.longColumn("A_IPAN_REMCONTL_ID").equal(ipanRemcontlId);
        where.longColumn("A_ENKSE_ID").equal(enkseId);

        return SimpleSQLExecuter.update(conn, "E_IPAN_REMCONTL_K", update, where, hint, true);
    }


    /**
     * <p>[概 要] 一般設備遠隔制御結果の登録を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn ＤＢコネクション
     * @param recvBO リレー制御要求情報電文
     * @return 登録件数
     * @throws SQLException 終了処理の実行に失敗した場合
     */
    private int insertGeneralEquipRemoteCtrlResult(
            DBConnection conn,
            RelayCtrlReqInfoMsgBO recvBO)
    throws SQLException {

        // 一般設備遠隔制御結果を登録する
        InsertClause insert = new InsertClause();
        HintClause hint = new HintClause();
        hint.setComment(HINT_INS);

        long enkseId =                              // 遠隔制御設定ＩＤ
            recvBO.getEnkseId().getValue();
        long ipanRemcontlId = OracleSequenceGenerator.nextLongValue(conn, "A_IPAN_REMCONTL_ID_SEQ");

        insert.longColumn("A_IPAN_REMCONTL_ID").setValue(ipanRemcontlId);
        insert.timestampColumn("A_TIME").setSysdate();
        insert.stringColumn("A_ERROR_CD").setValue(ErrorCdConstants.MURE_COMM_ERROR);
        insert.stringColumn("A_SEIGYOFUKAINFO_CD").setNull();
        insert.longColumn("A_ENKSE_ID").setValue(enkseId);
        insert.timestampColumn("A_REC_TIMESTAMP").setSysdate();
        insert.stringColumn("A_REC_UPDATE_ID").setValue(FUNCTION_ID);

        return SimpleSQLExecuter.insert(conn, "E_IPAN_REMCONTL_K", insert, hint);
    }


    /**
     * <p>[概 要] 制御依頼情報の取得を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn ＤＢコネクション
     * @param recvBO リレー制御要求情報電文
     * @return リレー制御結果更新対象
     * @throws SQLException 終了処理の実行に失敗した場合
     */
    private List selectCtrlReqInfo(
            DBConnection conn,
            RelayCtrlReqInfoMsgBO recvBO)
    throws SQLException {

        List ctrlReqInfo = new ArrayList();

        // 制御依頼情報を取得する
        RelayCtrlReqDAO relayCtrlReqDAO = new RelayCtrlReqDAO(recvBO.getUserId());

        Iterator it = relayCtrlReqDAO.select(conn, recvBO).iterator();

        String seigyoMdt = null;
        BigDecimal seigyoGid = null;

        // レコードは１件しかありえない
        if (it.hasNext()) {

            RelayCtrlResultUpdTargetSpecifyBO bo = (RelayCtrlResultUpdTargetSpecifyBO)it.next();
            seigyoGid = BigDecimal.valueOf(bo.getSeigyoGid());
            seigyoMdt = bo.getSeigyoMdt();

            ctrlReqInfo.add(seigyoGid);
            ctrlReqInfo.add(seigyoMdt);
        }

        return ctrlReqInfo;

    }


    /**
     * <p>[概 要] 制御依頼情報へ結果の更新を行います。</p>
     * <p>[詳 細] 制御依頼情報の状態種別フラグを完了へ更新します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn ＤＢコネクション
     * @param recvBO リレー制御要求情報電文
     * @param ctrlReqInfo 制御依頼情報
     * @return 更新件数
     * @throws SQLException 終了処理の実行に失敗した場合
     */
    private int updateCtrlReqInfoComp(
            DBConnection conn,
            RelayCtrlReqInfoMsgBO recvBO,
            List ctrlReqInfo)
    throws SQLException {

        CtrlReqInfoCompUpdBO ctrlUpdBO = new CtrlReqInfoCompUpdBO();

        long seigyoGid = ((BigDecimal)ctrlReqInfo.get(0)).longValue();
        String seigyoMdt = (String) ctrlReqInfo.get(1);

        ctrlUpdBO.setSeigyoGid(seigyoGid);
        ctrlUpdBO.setSeigyoMdt(seigyoMdt);
        ctrlUpdBO.setRecUpdateId(FUNCTION_ID);

        CtrlReqInfoCompUpdDAO ctrlUpdDAO =
                new CtrlReqInfoCompUpdDAO(recvBO.getUserId());

        return ctrlUpdDAO.update(conn, ctrlUpdBO, true);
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
     * <p>[概 要] エラーログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] CWK2-0104 FC2, CWK2-0125 FC2 対応により削除。</p>
     * @param functionName 実行機能名
     * @param userId ユーザID
     * @param msgId メッセージＩＤ
     * @param msgValue メッセージ
     */
//    private static void writeErrorLogMsg(String functionName, String userId, String msgId, Object[] msgValue) {
//
//        ErrorLogHelper logHelper = new ErrorLogHelper();
//        logHelper.setExecutorName(functionName);
//        logHelper.setUserId(userId);
//        logHelper.setMessageId(msgId);
//        logHelper.setMessageValues(msgValue);
//        logHelper.writeLog();
//    }

    /**
     * <p>[概 要] エラーログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] CWK2-0104 FC2, CWK2-0125 FC2 対応により追加。</p>
     * @param functionName 実行機能名
     * @param userId ユーザID
     * @param msgId メッセージＩＤ
     * @param msgValue メッセージ
     */
    private static void writeWarningLogMsg(String functionName, String userId, String msgId, Object[] msgValue) {

        WarningLogHelper logHelper = new WarningLogHelper();
        logHelper.setExecutorName(functionName);
        logHelper.setUserId(userId);
        logHelper.setMessageId(msgId);
        logHelper.setMessageValues(msgValue);
        logHelper.writeLog();
    }
}

/*
 * $Log: RelayCtrlReqBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
