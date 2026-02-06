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
import jp.co.ntt_f.ops.base.message.eis.items.common.OpcSbtCd;
import jp.co.ntt_f.ops.base.message.eis.items.node.SenderFunctionId;
import jp.co.ntt_f.ops.base.message.eis.items.node.SenderFunctionName;
import jp.co.ntt_f.ops.base.message.timer.ITimeoutMessage;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.db.OracleSequenceGenerator;
import jp.co.ntt_f.ops.base.util.log.ErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.InformationLogHelper;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.ErrorCdConstants;
import jp.co.ntt_f.ops.mediation.bizcomponent.base.AbstractMediationBusinessComponent;
import jp.co.ntt_f.ops.mediation.common.bizcomponent.replyrecv.ReplyRecvTimeoutNoticeBO;
import jp.co.ntt_f.ops.mediation.common.bizcomponent.seigyoreq.SeigyoReqGetBO;
import jp.co.ntt_f.ops.mediation.common.bizcomponent.seigyoreq.SeigyoReqGetDAO;
import jp.co.ntt_f.ops.mediation.common.bizcomponent.util.MessageSendBO;
import jp.co.ntt_f.ops.message.eis.common.items.ClockInfo;
import jp.co.ntt_f.ops.message.eis.common.items.ErrCd;
import jp.co.ntt_f.ops.message.eis.common.items.ProcResult;
import jp.co.ntt_f.ops.message.eis.common.items.RelayNo;
import jp.co.ntt_f.ops.message.eis.common.items.ShoriNo;
import jp.co.ntt_f.ops.message.eis.node.RelayCtrlReplyInfoMsgBO;
import jp.co.ntt_f.ops.message.eis.node.items.SeigyoGid;
import jp.co.ntt_f.ops.message.eis.node.items.XferuaNo;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] リレー制御応答リトライタイムアウト処理です。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 平田 幸士
 */
public final class RelayCtrlReplyRetryTimeoutBC extends AbstractMediationBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: RelayCtrlReplyRetryTimeoutBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名（処理名）です。
     */
    private static final String FUNCTION_NAME = "リレー制御応答リトライタイムアウト処理";

    /**
     * プログラム名です。
     */
    private static final String PG_NAME = "RelayCtrlReplyRetryTimeoutBC";

    /**
     * 機能IDです。
     */
    private static final String FUNCTION_ID = "A1860";

    /**
     * 各処理の開始時に出力するログのメッセージIDです。
     */
    private static final String INFO_START = "LZ00106";

    /**
     * 各処理の終了時に出力するログのメッセージIDです。
     */
    private static final String INFO_END = "LZ00107";

    /**
     * 通信異常(接続異常)のメッセージIDです。
     */
    private static final String ERR_COMMUNICATION = "LZ00102";

    /**
     * 該当データなしのメッセージIDです。
     */
    private static final String ERR_NOTFOUND = "LZ00108";

    /**
     * ヒント句 (UPDATE) です。
     */
    private static final String HINT_UPD = DBUtil.createUpdHintComment(PG_NAME);

    /**
     * ヒント句 (DELETE) です。
     */
    private static final String HINT_DEL = DBUtil.createDelHintComment(PG_NAME);

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(RelayCtrlReplyRetryTimeoutBC.class);

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public RelayCtrlReplyRetryTimeoutBC() {
        this(null);
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context コンテキスト
     */
    public RelayCtrlReplyRetryTimeoutBC(BusinessComponentContext context) {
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
     * <p>[概 要] リレー制御応答タイムアウト処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context コンテキスト
     * @throws BusinessComponentException 業務処理の実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務処理の実行を中途終了する場合
     */
    protected void doMain(BusinessComponentContext context)
                    throws BusinessComponentException, EscapeBusinessComponentException {

        ReplyRecvTimeoutNoticeBO timeoutBO = (ReplyRecvTimeoutNoticeBO)context.get(ITimeoutMessage.TIMEOUT_MESSAGE_KEY);

        try {

            DBConnection conn = (DBConnection) context.get(DB_CONNECTION_KEY);

            if (MHH.isDebug()) {
                MHH.debug("ＭＵＲＥ無応答電文：" + timeoutBO.toString());
            }

            // 制御対象情報の取得
            List ctrlReqInfo = selectSeigyoReqGetInfo(conn, timeoutBO);
            if (ctrlReqInfo.isEmpty()) {
                // 制御対象情報が該当データなしの場合
                // ＭＵＲＥからの応答が正常に処理されているため正常終了を返す
                return;
            }

            // 一般設備遠隔制御結果の存在チェック
            List resultExist = selectGeneralEquipRemoteCtrlResult(conn, timeoutBO, ctrlReqInfo);

            // 処理結果が存在ありの場合
            if (!resultExist.isEmpty()) {
                // 一般設備遠隔制御結果を更新する
                updateGeneralEquipRemoteCtrlResult(conn, timeoutBO, ctrlReqInfo, resultExist);
            // 処理結果が存在なしの場合
            } else {
                // 一般設備遠隔制御結果を登録する
                insertGeneralEquipRemoteCtrlResult(conn, timeoutBO, ctrlReqInfo);
            }

            // 取得情報を制御依頼情報から削除（完了）する
            updateCtrlReqInfoComp(conn, timeoutBO);

            // 応答電文を編集する
            RelayCtrlReplyInfoMsgBO msgBO = new RelayCtrlReplyInfoMsgBO();

            msgBO.setXferuaNo(new XferuaNo((short)timeoutBO.getXferuaNo()));
            msgBO.setClockInfo(new ClockInfo());
            msgBO.setProcResult(ProcResult.NORMAL);
            msgBO.setErrCd(ErrCd.NORMAL);
            msgBO.setRelayNo(new RelayNo((new ShoriNo((String)ctrlReqInfo.get(1))).getValue()));
            msgBO.setSeigyoGid(new SeigyoGid(timeoutBO.getSeigyoGid()));
            msgBO.setOpcSbtCd(new OpcSbtCd(timeoutBO.getOpcSbtCd()));

            // 送信元機能 ID、送信元機能名には定数化した電文項目オブジェクトを設定します。
            msgBO.setSenderFunctionId(new SenderFunctionId(FUNCTION_ID));
            msgBO.setSenderFunctionName(new SenderFunctionName(FUNCTION_NAME));

            if (MHH.isDebug()) {
                MHH.debug("リレー制御応答情報電文：" + msgBO.toString());
            }

            // 業務サーバ返信処理用電文の編集
            MessageSendBO sendBO = new MessageSendBO();
            sendBO.setUserId(timeoutBO.getUserId());
            sendBO.setMessage(msgBO);

            // 業務サーバ返信処理用電文をコンテキストに設定する。
            context.put(MessageSendBO.PARAM_KEY, sendBO);

        } catch (SQLException e) {
            throw new BusinessComponentException(e.getMessage(), e);
        }
    }

    /**
     * <p>[概 要] 制御依頼情報の取得を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn ＤＢコネクション
     * @param timeoutBO 応答受信タイムアウト通知電文
     * @return リレー制御対象情報
     * @throws SQLException 終了処理の実行に失敗した場合
     */
    private List selectSeigyoReqGetInfo(
            DBConnection conn,
            ReplyRecvTimeoutNoticeBO timeoutBO)
    throws SQLException {

        List ctrlReqInfo = new ArrayList();
        SeigyoReqGetBO paramBO = new SeigyoReqGetBO();
        paramBO.setSeigyoGid(timeoutBO.getSeigyoGid());
        paramBO.setSeigyoMdt(timeoutBO.getSeigyoMdt());

        // 制御依頼情報を取得する
        SeigyoReqGetDAO seigyoReqGetDAO = new SeigyoReqGetDAO(timeoutBO.getUserId());
        Iterator it = seigyoReqGetDAO.select(conn, paramBO).iterator();
        // レコードは１件しかありえない
        if (it.hasNext()) {
            SeigyoReqGetBO bo = (SeigyoReqGetBO)it.next();
            BigDecimal enkseId = BigDecimal.valueOf(bo.getEnkseId());
            String relayNo = bo.getShoriNo();
            ctrlReqInfo.add(enkseId);
            ctrlReqInfo.add(relayNo);
        }
        return ctrlReqInfo;
    }

    /**
     * <p>[概 要] 一般設備遠隔制御結果の存在チェックを行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn ＤＢコネクション
     * @param timeoutBO 応答受信タイムアウト通知電文
     * @param ctrlReqInfo 制御対象情報
     * @return 一般設備制御結果
     * @throws SQLException 終了処理の実行に失敗した場合
     */
    private List selectGeneralEquipRemoteCtrlResult(
            DBConnection conn,
            ReplyRecvTimeoutNoticeBO timeoutBO,
            List ctrlReqInfo)
    throws SQLException {

        // 一般設備遠隔制御結果の存在チェック
        GeneralEquipRemoteCtrlResultExistBO resultExistBO = new GeneralEquipRemoteCtrlResultExistBO();

        long enkseId = ((BigDecimal)ctrlReqInfo.get(0)).longValue();
        resultExistBO.setEnkseId(enkseId);

        GeneralEquipRemoteCtrlResultExistDAO resultExistDAO =
                    new GeneralEquipRemoteCtrlResultExistDAO(timeoutBO.getUserId());

        return (List)resultExistDAO.select(conn, resultExistBO);
    }

    /**
     * <p>[概 要] 一般設備遠隔制御結果の更新を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn ＤＢコネクション
     * @param timeoutBO 応答受信タイムアウト通知電文
     * @param ctrlReqInfo 制御対象情報
     * @param resultExist 一般設備遠隔制御結果
     * @return 更新件数
     * @throws SQLException 終了処理の実行に失敗した場合
     */
    private int updateGeneralEquipRemoteCtrlResult(
            DBConnection conn,
            ReplyRecvTimeoutNoticeBO timeoutBO,
            List ctrlReqInfo,
            List resultExist)
    throws SQLException {

        GeneralEquipRemoteCtrlResultUpdBO resultUpdBO = new GeneralEquipRemoteCtrlResultUpdBO();

        long enkseId = ((BigDecimal)ctrlReqInfo.get(0)).longValue();
        long ipanRemcontlId =                               // 一般設備遠隔制御結果ID
            ((GeneralEquipRemoteCtrlResultExistBO)resultExist.get(0)).getIpanRemcontlId();

        resultUpdBO.setIpanRemcontlId(ipanRemcontlId);
        resultUpdBO.setEnkseId(enkseId);
        resultUpdBO.setTime(new Timestamp(System.currentTimeMillis()));
        resultUpdBO.setErrorCd(ErrorCdConstants.MURE_RES_NONE);
        resultUpdBO.setRecUpdateId(FUNCTION_ID);

        GeneralEquipRemoteCtrlResultUpdDAO resultUpdDAO =
                new GeneralEquipRemoteCtrlResultUpdDAO(timeoutBO.getUserId());

        return resultUpdDAO.update(conn, resultUpdBO, true);
    }

    /**
     * <p>[概 要] 一般設備遠隔制御結果の登録を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn ＤＢコネクション
     * @param timeoutBO 応答受信タイムアウト通知電文
     * @param ctrlReqInfo 制御対象情報
     * @return 登録件数
     * @throws SQLException 終了処理の実行に失敗した場合
     */
    private int insertGeneralEquipRemoteCtrlResult(
            DBConnection conn,
            ReplyRecvTimeoutNoticeBO timeoutBO,
            List ctrlReqInfo)
    throws SQLException {

        // 一般設備遠隔制御結果を登録する
        GeneralEquipRemoteCtrlResultEntryBO resultEntryBO = new GeneralEquipRemoteCtrlResultEntryBO();

        long enkseId = ((BigDecimal)ctrlReqInfo.get(0)).longValue();
        long ipanRemcontlId =
            OracleSequenceGenerator.nextLongValue(conn, "A_IPAN_REMCONTL_ID_SEQ");

        resultEntryBO.setIpanRemcontlId(ipanRemcontlId);
        resultEntryBO.setEnkseId(enkseId);
        resultEntryBO.setTime(new Timestamp(System.currentTimeMillis()));
        resultEntryBO.setErrorCd(ErrorCdConstants.MURE_RES_NONE);
        resultEntryBO.setRecUpdateId(FUNCTION_ID);

        GeneralEquipRemoteCtrlResultEntryDAO resultEntryDAO =
                new GeneralEquipRemoteCtrlResultEntryDAO(timeoutBO.getUserId());

        return resultEntryDAO.insert(conn, resultEntryBO);
    }

    /**
     * <p>[概 要] 制御依頼情報へ結果の更新を行います。</p>
     * <p>[詳 細] 制御依頼情報の状態種別フラグを完了へ更新します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn ＤＢコネクション
     * @param timeoutBO 応答受信タイムアウト通知電文
     * @return 更新件数
     * @throws SQLException 終了処理の実行に失敗した場合
     */
    private int updateCtrlReqInfoComp(
            DBConnection conn,
            ReplyRecvTimeoutNoticeBO timeoutBO)
    throws SQLException {

        CtrlReqInfoCompUpdBO ctrlUpdBO = new CtrlReqInfoCompUpdBO();
        ctrlUpdBO.setSeigyoGid(timeoutBO.getSeigyoGid());
        ctrlUpdBO.setSeigyoMdt(timeoutBO.getSeigyoMdt());
        ctrlUpdBO.setRecUpdateId(FUNCTION_ID);
        CtrlReqInfoCompUpdDAO ctrlUpdDAO =
                new CtrlReqInfoCompUpdDAO(timeoutBO.getUserId());

        return ctrlUpdDAO.update(conn, ctrlUpdBO, true);
    }

    /**
     * <p>[概 要] エラーログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param functionName 実行機能名
     * @param userId ユーザID
     * @param msgId メッセージＩＤ
     * @param msgValue メッセージ
     */
    private static void writeErrorLogMsg(String functionName, String userId, String msgId, Object[] msgValue) {

        ErrorLogHelper logHelper = new ErrorLogHelper();
        logHelper.setExecutorName(functionName);
        logHelper.setUserId(userId);
        logHelper.setMessageId(msgId);
        logHelper.setMessageValues(msgValue);
        logHelper.writeLog();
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
 * $Log: RelayCtrlReplyRetryTimeoutBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
