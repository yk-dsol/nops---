package jp.co.ntt_f.ops.mediation.bizcomponent.monitor.msgctrl.fixtimemeasinfo;

import java.math.BigDecimal;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.message.eis.items.common.OpcSbtCd;
import jp.co.ntt_f.ops.base.message.eis.items.node.SenderFunctionId;
import jp.co.ntt_f.ops.base.message.eis.items.node.SenderFunctionName;
import jp.co.ntt_f.ops.base.message.timer.ITimeoutMessage;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.db.HintClause;
import jp.co.ntt_f.ops.base.util.db.SelectClause;
import jp.co.ntt_f.ops.base.util.db.SimpleSQLExecuter;
import jp.co.ntt_f.ops.base.util.db.UpdateClause;
import jp.co.ntt_f.ops.base.util.db.WhereClause;
import jp.co.ntt_f.ops.base.util.log.InformationLogHelper;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.GenyouFlgConstants;
import jp.co.ntt_f.ops.common.constants.JyotaiSbtFlgConstants;
import jp.co.ntt_f.ops.common.constants.KeisokuErrCdConstants;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.common.constants.PathFlgConstants;
import jp.co.ntt_f.ops.common.constants.SotiIfCdConstants;
import jp.co.ntt_f.ops.mediation.common.bizcomponent.replyrecv.ReplyRecvTimeoutNoticeBO;
import jp.co.ntt_f.ops.mediation.common.bizcomponent.util.AbstractSendToMesurement;
import jp.co.ntt_f.ops.message.eis.node.FixtimeMeasExtrStartAgainReqBO;
import jp.co.ntt_f.ops.message.eis.node.items.ScheExe;
import jp.co.ntt_f.ops.message.eis.node.items.ScheStrtMdt;
import jp.co.ntt_f.ops.message.eis.node.items.TeijiScheId;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.integration.systemconnection.ComwareEisConnectionException;

/**
 * <p>[概 要] 定時計測情報応答タイムアウト処理です。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry1.3.7</p>
 * <p>[履 歴] 2005/11/11 CWK2-0117PT 対応。
 *            2006/04/26 CWK2-0247PT 対応。
 *            2006/09/13 CWK2-0101FC2 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 藤本 薫
 * @author 2006/04/26 藤本 薫 CWK2-0247PT バグ修正
 * @author 2006/09/13 山口 優 CWK2-0101FC2 ログ改善
 */
public final class FixtimeMeasInfoReplyTimeoutBC extends AbstractSendToMesurement {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: FixtimeMeasInfoReplyTimeoutBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名（処理名）です。
     */
    private static final String FUNCTION_NAME = "定時計測情報応答タイムアウト処理";

    /**
     * プログラム名です。
     */
    private static final String PG_NAME = "FixtimeMeasInfoReplyTimeoutBC";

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
     * ヒント句 (SELECT) です。
     */
    private static final String HINT_SEL = DBUtil.createSelHintComment(PG_NAME);

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(FixtimeMeasInfoReplyTimeoutBC.class);

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public FixtimeMeasInfoReplyTimeoutBC() {
        this(null);
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context コンテキスト
     */
    public FixtimeMeasInfoReplyTimeoutBC(BusinessComponentContext context) {
        super(context);
    }

    /**
     * <p>[概 要] 初期処理を行います。</p>
     * <p>[詳 細] 開始ログを出力します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context コンテキスト
     * @throws BusinessComponentException 初期処理実行に失敗した場合
     * @throws EscapeBusinessComponentException 初期処理実行に失敗した場合
     */
    protected void init(BusinessComponentContext context)
                    throws BusinessComponentException, EscapeBusinessComponentException {

        ITimeoutMessage message = (ITimeoutMessage)context.get(ITimeoutMessage.TIMEOUT_MESSAGE_KEY);

        InformationLogHelper infoLogHelper = new InformationLogHelper();
        infoLogHelper.setExecutorName(FUNCTION_NAME);
        infoLogHelper.setUserId(message.getUserId());
        infoLogHelper.setMessageId(INFO_START);
        infoLogHelper.setMessageValues(new Object[] {FUNCTION_NAME});
        infoLogHelper.writeLog();
    }

    /**
     * <p>[概 要] 終了処理を行います。</p>
     * <p>[詳 細] 終了ログを出力します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context コンテキスト
     * @throws BusinessComponentException 終了処理の実行に失敗した場合
     * @throws EscapeBusinessComponentException 終了処理の実行に失敗した場合
     */
    protected void fin(BusinessComponentContext context)
                    throws BusinessComponentException, EscapeBusinessComponentException {

        ITimeoutMessage message = (ITimeoutMessage)context.get(ITimeoutMessage.TIMEOUT_MESSAGE_KEY);

        InformationLogHelper infoLogHelper = new InformationLogHelper();
        infoLogHelper.setExecutorName(FUNCTION_NAME);
        infoLogHelper.setUserId(message.getUserId());
        infoLogHelper.setMessageId(INFO_END);
        infoLogHelper.setMessageValues(new Object[] {FUNCTION_NAME});
        infoLogHelper.writeLog();
    }

    /**
     * <p>[概 要] 定時計測情報応答タイムアウト処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context コンテキスト
     * @throws BusinessComponentException 業務処理の実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務処理の実行を中途終了する場合
     */
    protected void doMain(BusinessComponentContext context)
                    throws BusinessComponentException, EscapeBusinessComponentException {

        ReplyRecvTimeoutNoticeBO timeoutBO = (ReplyRecvTimeoutNoticeBO)
                                              context.get(ITimeoutMessage.TIMEOUT_MESSAGE_KEY);

        try {

            DBConnection conn = (DBConnection) context.get(DB_CONNECTION_KEY);

            if (!isExistReply(conn, timeoutBO)) {
                // 定時計測端子が存在しない場合
                // CWK2-0247PT 削除開始
                // // 定時計測値更新
                // FixtimeMeasTrblUpdBO trblBo = new FixtimeMeasTrblUpdBO();
                // FixtimeMeasValTrblUpd2DAO trblDao = new FixtimeMeasValTrblUpd2DAO(timeoutBO.getUserId());
                // trblBo.setTeijiScheId(timeoutBO.getTeijiScheId());
                // trblBo.setGenyouFlg(GenyouFlgConstants.FLAG_ON);
                // trblBo.setKeisokuErrCds(new int[]{KeisokuErrCdConstants.INITIAL_VALUE});
                // trblBo.setSotiIfCd(SotiIfCdConstants.SNMP);
                // trblBo.setKeisokuErrCd(KeisokuErrCdConstants.COMMUNICATION_TROUBLE);
                // trblBo.setRecUpdateId((timeoutBO.getPersonalUserId() == null)
                //           ? FixtimeMeasInfoConstants.FUNCTION_ID : timeoutBO.getPersonalUserId());
                // trblDao.update(conn, trblBo, true);
                // CWK2-0247PT 削除開始

                // CWK2-0247PT 追加開始
                // 定時計測要求管理取得
                int jyotaisbtFlg = NullValueConstants.INT_NULL;
                FixtimeMeasReqManageGetBO paramBO = new FixtimeMeasReqManageGetBO();
                paramBO.setTeijiScheId(timeoutBO.getTeijiScheId());
                paramBO.setCenterDivId(timeoutBO.getCenterDivId());
                List list = (List)new FixtimeMeasReqManageGetDAO(timeoutBO.getUserId()).select(conn, paramBO);
                if (!list.isEmpty()) {
                    jyotaisbtFlg = ((FixtimeMeasReqManageGetBO)list.get(0)).getJyotaisbtFlg();
                }
                if (MHH.isDebug()) {
                    MHH.debug("状態種別フラグ：" + jyotaisbtFlg);
                }
                // CWK2-0247PT 追加終了

                if (isConnecting(conn, timeoutBO.getCenterDivId())) {
                    // 通信サーバのパス状態フラグが「接続中」の場合
                    // CWK2-0247PT 追加開始
                    if (jyotaisbtFlg == JyotaiSbtFlgConstants.MID) {
                        // 状態種別フラグが「要求中」の場合
                        String recUpdateId = ((timeoutBO.getPersonalUserId() == null)
                          ? FixtimeMeasInfoConstants.FUNCTION_ID : timeoutBO.getPersonalUserId());
                        // 定時計測要求管理テーブル更新
                        updateFixtimeMeasReqManage(conn, timeoutBO.getTeijiScheId(),
                                timeoutBO.getCenterDivId(), recUpdateId);
                    // CWK2-0247PT 追加終了
                        // 定時計測スケジュールID取得
                        SelectClause select = new SelectClause();
                        select.column("A_SCHE_STRT_MDT");
                        select.column("A_SCHE_EXE");
                        WhereClause where = new WhereClause();
                        where.longColumn("A_TEIJI_SCHE_ID").equal(timeoutBO.getTeijiScheId());
                        HintClause hint = new HintClause();
                        hint.setComment(HINT_SEL);
                        Iterator it = SimpleSQLExecuter.select(conn, "E_TEIIJ_TIME_LINE", select, where, hint).iterator();
                        if (it.hasNext()) {
                            Map record = (Map)it.next();
                            // 定時計測採取開始再要求電文
                            FixtimeMeasExtrStartAgainReqBO sendBo = new FixtimeMeasExtrStartAgainReqBO();
                            sendBo.setTeijiScheId(new TeijiScheId(timeoutBO.getTeijiScheId()));
                            sendBo.setScheStrtMdt(new ScheStrtMdt(((Timestamp)record.get("A_SCHE_STRT_MDT")).getTime()));
                            sendBo.setScheExe(new ScheExe(((BigDecimal)record.get("A_SCHE_EXE")).longValue()));
                            sendBo.setOpcSbtCd(new OpcSbtCd(timeoutBO.getOpcSbtCd()));
                            sendBo.setSenderFunctionId(new SenderFunctionId(FixtimeMeasInfoConstants.FUNCTION_ID));
                            sendBo.setSenderFunctionName(new SenderFunctionName(FUNCTION_NAME));

                            try {

                                // 定時計測採取機能へ送信
                                sendToMeasurementServerIndirectly(timeoutBO.getCenterDivId(), sendBo);

                            } catch (ComwareEisConnectionException ex) {
                                // 送信異常
                                // CWK2-0101FC2 修正開始
//                                writeFatalErrorLog(timeoutBO.getUserId(), ERR_COMMUNICATION,
//                                                new String[] {"通信サーバ～計測情報収集サーバ"}, ex);
                                writeErrorLog(timeoutBO.getUserId(), ERR_COMMUNICATION,
                                                new String[] {"通信サーバ～計測情報収集サーバ"}, ex);
                                // CWK2-0101FC2 修正終了
                                throw new EscapeBusinessComponentException();
                            }
                        }
                    // CWK2-0247PT 追加行
                    }
                // CWK2-0247PT 修正開始
                // }
                } else {
                    // 切断中の場合
                    if (jyotaisbtFlg == JyotaiSbtFlgConstants.MID) {
                        // 状態種別フラグが「要求中」の場合
                        String recUpdateId = ((timeoutBO.getPersonalUserId() == null)
                          ? FixtimeMeasInfoConstants.FUNCTION_ID : timeoutBO.getPersonalUserId());
                        // 定時計測要求管理テーブル更新
                        updateFixtimeMeasReqManage(conn, timeoutBO.getTeijiScheId(),
                                        timeoutBO.getCenterDivId(), recUpdateId);
                        // 定時計測値更新
                        FixtimeMeasTrblUpdBO trblBo = new FixtimeMeasTrblUpdBO();
                        FixtimeMeasValTrblUpd2DAO trblDao = new FixtimeMeasValTrblUpd2DAO(timeoutBO.getUserId());
                        trblBo.setTeijiScheId(timeoutBO.getTeijiScheId());
                        trblBo.setGenyouFlg(GenyouFlgConstants.FLAG_ON);
                        trblBo.setKeisokuErrCds(new int[]{KeisokuErrCdConstants.INITIAL_VALUE});
                        trblBo.setSotiIfCd(SotiIfCdConstants.SNMP);
                        trblBo.setKeisokuErrCd(KeisokuErrCdConstants.COMMUNICATION_TROUBLE);
                        trblBo.setRecUpdateId(recUpdateId);
                        trblDao.update(conn, trblBo, true);
                    }
                }
                // CWK2-0247PT 修正終了
            }

        } catch (SQLException e) {
            throw new BusinessComponentException(e.getMessage(), e);
        }
    }

    /**
     * <p>[概 要] 通信サーバのパス状態フラグが「接続中」かどうかを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBコネクション
     * @param centerDivId センタ接続装置ID
     * @return パス状態フラグが「接続中」の場合はture、「切断中」の場合はfalse
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private boolean isConnecting(DBConnection conn, String centerDivId) throws SQLException {

        WhereClause where = new WhereClause();
        where.stringColumn("A_CENTER_DIV_ID").equal(centerDivId);
        where.intColumn("A_PATH_FLG").equal(PathFlgConstants.CONNECT);
        HintClause hint = new HintClause();
        hint.setComment(HINT_SEL);
        int count = SimpleSQLExecuter.selectCount(conn, "E_CENT_TUSIN", where, hint);
        if (MHH.isDebug()) {
            MHH.debug("パス状態フラグ「接続中」件数：" + count);
        }

        return (count > 0);
    }

    /**
     * <p>[概 要] 定時計測開始要求に対する応答が存在するかどうかをします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBコネクション
     * @param timeoutBO 応答受信タイムアウト通知電文
     * @return 応答が存在する場合はtrue、しない場合はfalse
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private boolean isExistReply(DBConnection conn, ReplyRecvTimeoutNoticeBO timeoutBO) throws SQLException {

        FixtimeMeasReplyCountBO paramBO = new FixtimeMeasReplyCountBO();
        paramBO.setTeijiScheId(timeoutBO.getTeijiScheId());
        paramBO.setTimerReqTime(timeoutBO.getTimerReqTime());
        paramBO.setGenyouFlg(GenyouFlgConstants.FLAG_ON);
        paramBO.setSotiIfCd(SotiIfCdConstants.SNMP);
        List list = (List)new FixtimeMeasReplyCountDAO(timeoutBO.getUserId()).select(conn, paramBO);
        int count = ((BigDecimal)list.get(0)).intValue();
        if (MHH.isDebug()) {
            MHH.debug("定時計測開始要求に対する応答数：" + count);
        }
        return (count > 0);
    }

    /**
     * <p>[概 要] 定時計測要求管理テーブルを更新します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0247PT対応により追加。</p>
     * @param conn DBコネクション
     * @param teijiScheId 定時計測スケジュールID
     * @param centerDivId センタ接続装置ID
     * @param recUpdateId レコード更新者
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private void updateFixtimeMeasReqManage(DBConnection conn, long teijiScheId,
                                String centerDivId, String recUpdateId) throws SQLException {

        UpdateClause updClause = new UpdateClause();
        updClause.intColumn("A_JYOTAISBT_FLG").setValue(JyotaiSbtFlgConstants.FIN);
        updClause.timestampColumn("A_REC_TIMESTAMP").setSysdate();
        updClause.stringColumn("A_REC_UPDATE_ID").setValue(recUpdateId);
        WhereClause where = new WhereClause();
        where.longColumn("A_TEIJI_SCHE_ID").equal(teijiScheId);
        where.stringColumn("A_CENTER_DIV_ID").equal(centerDivId);
        HintClause hint = new HintClause();
        hint.setComment(DBUtil.createUpdHintComment(PG_NAME));

        // ロックしない
        SimpleSQLExecuter.update(conn, "E_TEIIJ_REQ", updClause, where, hint, false);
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
 * $Log: FixtimeMeasInfoReplyTimeoutBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
