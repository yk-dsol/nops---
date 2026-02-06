package jp.co.ntt_f.ops.operation.bizcomponent.test.test.remotetestcollect;

import java.sql.SQLException;
import java.util.Iterator;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.message.eis.AbstractNodeMessage;
import jp.co.ntt_f.ops.base.message.eis.IEisMessage;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.db.HintClause;
import jp.co.ntt_f.ops.base.util.db.SimpleSQLExecuter;
import jp.co.ntt_f.ops.base.util.db.UpdateClause;
import jp.co.ntt_f.ops.base.util.db.WhereClause;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
// CWK2-0248PT2 追加開始
import jp.co.ntt_f.ops.common.constants.ErrorCdConstants;
// CWK2-0248PT2 追加終了
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.common.constants.SindanUmFlgConstants;
import jp.co.ntt_f.ops.common.constants.SknJisCdConstants;
import jp.co.ntt_f.ops.common.constants.YoukyuSbtConstants;
import jp.co.ntt_f.ops.message.eis.node.RemoteTestCollectEndReplyBO;
import jp.co.ntt_f.ops.message.eis.node.RemoteTestCollectStartReplyBO;
import jp.co.ntt_f.ops.message.eis.node.RemoteTestDTRestNoticeBO;
import jp.co.ntt_f.ops.message.eis.node.TestCheckInfoGetCompBO;
import jp.co.ntt_f.ops.operation.bizcomponent.base.AbstractOperationBusinessComponent;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
// CWK2-0113MA 追加行
import jp.co.ntt_f.ops.common.constants.JyotaiSbtFlgConstants;

/**
 * <p>[概 要] 遠隔試験応答受付処理を実行するクラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/06/26 CWK2-0248 PT2 対応。
 *            2006/08/30 CWK2-0113 MA 対応。
 *            2006/09/19 CWK2-0134 FC2 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 藤本 薫
 * @author 2006/06/26 野崎 啓史 CWK2-0248 PT2 故障対応
 * @author 2006/08/30 野崎 啓史 CWK2-0113 MA 故障対応
 * @author 2006/09/19 野崎 啓史 CWK2-0134 FC2 故障対応
 */
public final class RemoteTestReplyAcceptBC extends AbstractOperationBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: RemoteTestReplyAcceptBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名(処理名)です。
     */
    private static final String FUNCTION_NAME = RemoteTestCollectConstants.FUNCTION_NAME_REPLY;

    /**
     * プログラム名です。
     */
    private static final String PG_NAME = "RemoteTestReplyAcceptBC";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
         = MessageHandlerUtil.getMessageHandlingHelper(RemoteTestReplyAcceptBC.class);

    /**
     * データが存在しない時のメッセージIDです。
     */
    private static final String MSG_NO_DATA = "LZ00108";

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public RemoteTestReplyAcceptBC() {
        this(null);
    }

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] コンテキストを指定してインスタンスを初期化します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context コンテキスト
     */
    public RemoteTestReplyAcceptBC(BusinessComponentContext context) {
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

        AbstractNodeMessage reqMsg
            = (AbstractNodeMessage)context.get(IEisMessage.RECEIVED_MESSAGE_KEY);

        RemoteTestCollectLogUtil.writeStartLog(FUNCTION_NAME, reqMsg.getUserId());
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

        AbstractNodeMessage reqMsg
            = (AbstractNodeMessage)context.get(IEisMessage.RECEIVED_MESSAGE_KEY);

        RemoteTestCollectLogUtil.writeEndLog(FUNCTION_NAME, reqMsg.getUserId());
    }

    /**
     * <p>[概 要] 遠隔試験応答受付処理を実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context コンテキスト
     * @throws BusinessComponentException 業務処理の実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務処理の実行を中途終了する場合
     */
    protected void doMain(BusinessComponentContext context)
        throws BusinessComponentException, EscapeBusinessComponentException {

        AbstractNodeMessage msg = (AbstractNodeMessage)context.get(IEisMessage.RECEIVED_MESSAGE_KEY);

        try {

            DBConnection conn = (DBConnection)context.get(DB_CONNECTION_KEY);

            if (msg.getMessageId().equals(RemoteTestCollectStartReplyBO.MESSAGE_ID.getValue())) {
                // 遠隔試験収集開始応答電文
                executeStartReplyAccept(conn, (RemoteTestCollectStartReplyBO)msg);

            } else if (msg.getMessageId().equals(RemoteTestCollectEndReplyBO.MESSAGE_ID.getValue())) {
                // 遠隔試験収集終了応答電文
                executeEndReplyAccept(conn, (RemoteTestCollectEndReplyBO)msg);

            } else if (msg.getMessageId().equals(TestCheckInfoGetCompBO.MESSAGE_ID.getValue())) {
                // 試験診断情報取得完了電文
                executeCheckInfoAccept(conn, (TestCheckInfoGetCompBO)msg);

            } else if (msg.getMessageId().equals(RemoteTestDTRestNoticeBO.MESSAGE_ID.getValue())) {
                // 遠隔試験DT復旧通知電文
                executeDTRestAccept(conn, (RemoteTestDTRestNoticeBO)msg);
            }

        } catch (SQLException e) {
            // データベース異常
            throw new BusinessComponentException(e.getMessage(), e);
        }
    }

    /**
     * <p>[概 要] 遠隔試験収集開始応答電文受付処理を実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBコネクション
     * @param replyBO 遠隔試験収集開始応答電文
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private void executeStartReplyAccept(DBConnection conn, RemoteTestCollectStartReplyBO replyBO) throws SQLException {

        // 遠隔試験管理情報
        RemoteTestMonitorEquipInfoGetBO remoteTestBO
              = getRemoteTestManageInfo(conn, replyBO.getEnsknId().getValue(), replyBO.getUserId());

        if (remoteTestBO == null) {
            // 対象データなし
            return;
        }

        // 遠隔試験管理更新
        UpdateClause updClause = new UpdateClause();
        if (!replyBO.getErrCd().isNormal()) {
            // エラーコードが「正常」以外の場合
            // CWK2-0113MA 修正行
            //updClause.intColumn("A_SKNJIS_CD").setValue(SknJisCdConstants.END);
            updClause.intColumn("A_SKNJIS_CD").setValue(SknJisCdConstants.TEST_ERROR);
        }
        String errorCd;
        if (replyBO.getErrCd().isValid()) {
            errorCd = replyBO.getErrCd().toDBValue();
        } else {
            errorCd = replyBO.getErrCd().toString();
        }
        updClause.stringColumn("A_ERROR_CD").setValue(errorCd);
        updClause.timestampColumn("A_REC_TIMESTAMP").setSysdate();
        updClause.stringColumn("A_REC_UPDATE_ID").setValue
           (RemoteTestCollectUtil.getRecUpdateId(replyBO.getPersonalUserId().getValue()));

        WhereClause where = new WhereClause();
        where.longColumn("A_ENSKN_ID").equal(remoteTestBO.getEnsknId());

        HintClause hint = new HintClause();
        hint.setComment(DBUtil.createUpdHintComment(PG_NAME));

        // CWK2-0248PT2 修正開始
        // SimpleSQLExecuter.update(conn, "E_REMSIKEN", updClause, where, hint, true);
        SimpleSQLExecuter.update(conn, "E_REMSIKEN", updClause, where, hint, false);
        // CWK2-0248PT2 修正終了

        // CWK2-0113MA 追加行
        updateRequestJyotaiFlg(conn, replyBO.getEnsknId().getValue(), replyBO.getPersonalUserId().getValue());

        if (!replyBO.getErrCd().isNormal()) {
            // エラーコードが「異常」の場合
            // 遠隔試験収集実行タイムアウト通知依頼
            RemoteTestCollectUtil.reqRemoteTestCollectActTimeout
                 (conn, replyBO.getOpcSbtCd().getValue(), replyBO.getUserId(), replyBO.getEnsknId().getValue());
        }

    }

    /**
     * <p>[概 要] 遠隔試験収集終了応答電文受付処理を実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBコネクション
     * @param replyBO 遠隔試験収集終了応答電文
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private void executeEndReplyAccept(DBConnection conn, RemoteTestCollectEndReplyBO replyBO) throws SQLException {

        // 遠隔試験管理情報
        RemoteTestMonitorEquipInfoGetBO remoteTestBO
              = getRemoteTestManageInfo(conn, replyBO.getEnsknId().getValue(), replyBO.getUserId());

        if (remoteTestBO == null) {
            // 対象データなし
            return;
        }

        // 遠隔試験管理更新
        UpdateClause updClause = new UpdateClause();
        // 試験状態CD
        int sknjisCd = NullValueConstants.INT_NULL;
        if (!replyBO.getErrCd().isNormal()) {
            // エラーコードが正常以外の場合
            if (remoteTestBO.getSknjisCd() == SknJisCdConstants.STOP_REQ_ON) {
                // 更新前・試験状態CDが「試験中止要求中」の場合
                // CWK2-0248PT2 修正開始
                // sknjisCd = SknJisCdConstants.STOP;
                if (ErrorCdConstants.MURE_RES_NONE.equals(replyBO.getErrCd().toString())) {
                    // エラーコード＝"9002:MURE無応答"の場合は"10:試験中止"
                    sknjisCd = SknJisCdConstants.STOP;
                } else {
                    // それ以外の場合は"15:試験異常"
                    sknjisCd = SknJisCdConstants.TEST_ERROR;
                }
                // CWK2-0248PT2 修正終了
            } else {
                // 上記以外の場合
                sknjisCd = SknJisCdConstants.TEST_ERROR;
            }
        } else {
            // エラーコードが正常の場合
            if (remoteTestBO.getDtHukkyuMdt() != null) {
                // DT復旧日時が設定されている場合
                sknjisCd = SknJisCdConstants.STOP;
            }
        }
        if (sknjisCd != NullValueConstants.INT_NULL) {
            updClause.intColumn("A_SKNJIS_CD").setValue(sknjisCd);
        }

        // エラーCD
        String errorCd;
        if (replyBO.getErrCd().isValid()) {
            errorCd = replyBO.getErrCd().toDBValue();
        } else {
            errorCd = replyBO.getErrCd().toString();
        }
        updClause.stringColumn("A_ERROR_CD").setValue(errorCd);
        updClause.timestampColumn("A_REC_TIMESTAMP").setSysdate();
        updClause.stringColumn("A_REC_UPDATE_ID").setValue
           (RemoteTestCollectUtil.getRecUpdateId(replyBO.getPersonalUserId().getValue()));

        WhereClause where = new WhereClause();
        where.longColumn("A_ENSKN_ID").equal(remoteTestBO.getEnsknId());

        HintClause hint = new HintClause();
        hint.setComment(DBUtil.createUpdHintComment(PG_NAME));

        // CWK2-0248PT2 修正開始
        // SimpleSQLExecuter.update(conn, "E_REMSIKEN", updClause, where, hint, true);
        SimpleSQLExecuter.update(conn, "E_REMSIKEN", updClause, where, hint, false);
        // CWK2-0248PT2 修正終了

        // CWK2-0113MA 追加行
        updateRequestJyotaiFlg(conn, replyBO.getEnsknId().getValue(), replyBO.getPersonalUserId().getValue());

        // 遠隔試験収集実行タイムアウト通知依頼
        RemoteTestCollectUtil.reqRemoteTestCollectActTimeout
             (conn, replyBO.getOpcSbtCd().getValue(), replyBO.getUserId(), replyBO.getEnsknId().getValue());

    }

    /**
     * <p>[概 要] 試験診断情報取得完了電文受付処理を実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBコネクション
     * @param replyBO 試験診断情報取得完了電文
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private void executeCheckInfoAccept(DBConnection conn, TestCheckInfoGetCompBO replyBO) throws SQLException {

        // 遠隔試験管理更新
        RemoteTestManageUpdBO updBO = new RemoteTestManageUpdBO();

        // 「診断中」→「試験終了」
        updBO.setWhereSknjisCd1(SknJisCdConstants.CHECK_ON);
        updBO.setUpdSknjisCd1(SknJisCdConstants.END);
        // 「試験・診断中」→「試験中」
        updBO.setWhereSknjisCd2(SknJisCdConstants.TEST_CHECK_ON);
        updBO.setUpdSknjisCd2(SknJisCdConstants.TEST_ON);

        String shindanG = replyBO.getShindanG().getValue();
        updBO.setShindanG(shindanG);
        updBO.setSindanumFlg((shindanG == null)
                           ? SindanUmFlgConstants.FLAG_OFF : SindanUmFlgConstants.FLAG_ON);
        updBO.setRecUpdateId(RemoteTestCollectUtil.getRecUpdateId(replyBO.getPersonalUserId().getValue()));
        updBO.setEnsknId(replyBO.getEnsknId().getValue());

        RemoteTestManageUpdDAO updDAO = new RemoteTestManageUpdDAO(replyBO.getUserId());
        updDAO.update(conn, updBO, true);

        // 遠隔試験収集実行タイムアウト通知依頼
        RemoteTestCollectUtil.reqRemoteTestCollectActTimeout
             (conn, replyBO.getOpcSbtCd().getValue(), replyBO.getUserId(), replyBO.getEnsknId().getValue());

    }

    /**
     * <p>[概 要] 遠隔試験DT復旧通知電文受付処理を実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBコネクション
     * @param noticeBO 遠隔試験DT復旧通知電文
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private void executeDTRestAccept(DBConnection conn, RemoteTestDTRestNoticeBO noticeBO) throws SQLException {

        // 遠隔試験収集実行タイムアウト通知依頼
        RemoteTestCollectUtil.reqRemoteTestCollectActTimeout
             (conn, noticeBO.getOpcSbtCd().getValue(), noticeBO.getUserId(), noticeBO.getEnsknId().getValue());

    }

    /**
     * <p>[概 要] 遠隔試験管理情報を取得して返します。</p>
     * <p>[詳 細] 遠隔試験管理、監視装置テーブルを検索します。</p>
     * <p>[備 考] 遠隔試験管理情報が取得できなかった場合は、エラーログを出力します。</p>
     * @param conn DBコネクション
     * @param ensknId 遠隔試験管理ID
     * @param userId ユーザID
     * @return 遠隔試験管理情報
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private RemoteTestMonitorEquipInfoGetBO getRemoteTestManageInfo
                           (DBConnection conn, long ensknId, String userId) throws SQLException {

        // 遠隔試験管理ID取得
        RemoteTestMonitorEquipInfoGetBO condBO = new RemoteTestMonitorEquipInfoGetBO();
        condBO.setYoukyuSbt(YoukyuSbtConstants.REMOTE_TEST);
        condBO.setEnsknId(ensknId);
        Iterator it = new RemoteTestManageInfoGetDAO(userId).select(conn, condBO).iterator();

        RemoteTestMonitorEquipInfoGetBO remoteTestBO;
        if (!it.hasNext()) {
            // 対象データなし
            // CWK2-0134FC2 修正行
            //RemoteTestCollectLogUtil.writeErrorLog
            RemoteTestCollectLogUtil.writeWarningLog
                            (FUNCTION_NAME, userId, MSG_NO_DATA,
                             new String[]{
                                "E_REQUEST, E_REMSIKEN",
                                "A_YOUKYU_SBT = " + condBO.getYoukyuSbt()
                                + ", A_ENSKN_ID = " + condBO.getEnsknId()
                             }
                            );

            remoteTestBO = null;

        } else {
            // 対象データあり
            remoteTestBO = (RemoteTestMonitorEquipInfoGetBO)it.next();
        }

        if (MHH.isDebug()) {
            MHH.debug("遠隔試験管理情報：" + remoteTestBO);
        }

        return remoteTestBO;

    }

    /**
     * <p>[概 要] 要求管理の状態フラグ更新します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0113 MA 対応により追加。</p>
     * @param conn DBコネクション
     * @param ensknId 遠隔試験管理ID
     * @param personalUserId 個人ユーザID
     * @return 更新件数
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private int updateRequestJyotaiFlg(DBConnection conn, long ensknId, String personalUserId) throws SQLException {

        UpdateClause updClause = new UpdateClause();
        updClause.intColumn("A_JYOTAISBT_FLG").setValue(JyotaiSbtFlgConstants.FIN);
        updClause.timestampColumn("A_REC_TIMESTAMP").setSysdate();
        updClause.stringColumn("A_REC_UPDATE_ID").setValue
           (RemoteTestCollectUtil.getRecUpdateId(personalUserId));

        HintClause hint = new HintClause();
        hint.setComment(DBUtil.createUpdHintComment(PG_NAME));

        WhereClause where = new WhereClause();
        where.intColumn("A_YOUKYU_SBT").equal(YoukyuSbtConstants.REMOTE_TEST);
        where.longColumn("A_ENSKN_ID").equal(ensknId);

        int updCnt = SimpleSQLExecuter.update(conn, "E_REQUEST", updClause, where, hint, false);

        if (MHH.isDebug()) {
            MHH.debug("要求管理更新件数 : " + updCnt);
        }

        return updCnt;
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
 * $Log: RemoteTestReplyAcceptBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
