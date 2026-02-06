package jp.co.ntt_f.ops.mediation.bizcomponent.monitor.msgctrl.autoremotetest;

import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.Iterator;
import java.util.List;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.message.timer.ITimeoutMessage;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.db.HintClause;
import jp.co.ntt_f.ops.base.util.db.SimpleSQLExecuter;
import jp.co.ntt_f.ops.base.util.db.UpdateClause;
import jp.co.ntt_f.ops.base.util.db.WhereClause;
import jp.co.ntt_f.ops.base.util.log.InformationLogHelper;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.ErrorCdConstants;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.common.constants.SikibetuFlgConstants;
import jp.co.ntt_f.ops.common.constants.SknJisCdConstants;
import jp.co.ntt_f.ops.common.constants.YoukyuSbtConstants;
import jp.co.ntt_f.ops.common.util.db.MultipurpCodeManager;
import jp.co.ntt_f.ops.mediation.bizcomponent.base.AbstractMediationBusinessComponent;
import jp.co.ntt_f.ops.mediation.common.bizcomponent.replyrecv.ReplyRecvConstants;
import jp.co.ntt_f.ops.mediation.common.bizcomponent.replyrecv.ReplyRecvTimeoutNoticeBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
// CWK2-0113MA 追加行
import jp.co.ntt_f.ops.common.constants.JyotaiSbtFlgConstants;

/**
 * <p>[概 要] 自動遠隔試験応答タイムアウト処理です。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry1.3.7</p>
 * <p>[履 歴] 2006/04/04 CWK2-0004 SI4 対応。
 *            2006/05/17 CWK2-0042 FC 対応。
 *            2006/09/04 CWK2-0113 MA 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 藤本 薫
 * @author 2006/04/04 藤本 薫 CWK2-0004 SI4 バグ修正
 * @author 2006/05/17 野崎 啓史 CWK2-0042 FC 故障対応
 * @author 2006/09/04 野崎 啓史 CWK2-0113 MA 故障対応
 */
public final class AutoRemoteTestReplyTimeoutBC extends AbstractMediationBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: AutoRemoteTestReplyTimeoutBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名（処理名）です。
     */
    private static final String FUNCTION_NAME = "自動遠隔試験応答タイムアウト処理";

    /**
     * プログラム名です。
     */
    private static final String PG_NAME = "AutoRemoteTestReplyTimeoutBC";

    /**
     * 機能IDです。
     */
    private static final String FUNCTION_ID = "A1858";

    /**
     * 各処理の開始時に出力するログのメッセージIDです。
     */
    private static final String INFO_START = "LZ00106";

    /**
     * 各処理の終了時に出力するログのメッセージIDです。
     */
    private static final String INFO_END = "LZ00107";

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
        = MessageHandlerUtil.getMessageHandlingHelper(AutoRemoteTestReplyTimeoutBC.class);

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public AutoRemoteTestReplyTimeoutBC() {
        this(null);
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context コンテキスト
     */
    public AutoRemoteTestReplyTimeoutBC(BusinessComponentContext context) {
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
     * <p>[概 要] 自動遠隔試験応答タイムアウト処理を行います。</p>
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

            // 自動遠隔試験スケジュール取得
            AutoRemoteTestScdulBO scdulBO = getAutoRemoteTestScdul(conn, timeoutBO);

            if (MHH.isDebug()) {
                MHH.debug("自動遠隔試験スケジュール：" + scdulBO);
            }

            if (scdulBO != null) {
                // 自動遠隔試験スケジュールが存在する場合
                String oprtCd = timeoutBO.getOprtCd();
                if (oprtCd.equals(ReplyRecvConstants.OPRT_CD_AUTO_REMOTE_REPLY)) {
                    // 業務コード値が自動遠隔試験応答タイムアウトの場合
                    // CWK2-0113MA 修正開始
                    //// CWK2-0042FC 修正開始
                    //// if (SknJisCdConstants.REQ_ON == scdulBO.getSknjisCd()
                    ////   && ErrorCdConstants.NORMAL.equals(scdulBO.getErrorCd())) {
                    //if (MHH.isDebug()) {
                    //    MHH.debug("応答タイムアウト実行条件");
                    //    MHH.debug(" 試験状態(1)     ：" + scdulBO.getSknjisCd());
                    //    MHH.debug(" エラーCD(0000)  ：" + scdulBO.getErrorCd());
                    //    MHH.debug(" レコード更新日時：" + scdulBO.getRecTimestamp());
                    //    MHH.debug(" タイマ依頼時間  ：" + timeoutBO.getTimerReqTime());
                    //}
                    //if (SknJisCdConstants.REQ_ON == scdulBO.getSknjisCd()
                    //  && ErrorCdConstants.NORMAL.equals(scdulBO.getErrorCd())
                    //  && timeoutBO.getTimerReqTime().getTime()  - scdulBO.getRecTimestamp().getTime() >= 1000) {
                    //// CWK2-0042FC 修正終了
                    if (SknJisCdConstants.REQ_ON == scdulBO.getSknjisCd()
                            && ErrorCdConstants.NORMAL.equals(scdulBO.getErrorCd())
                            && JyotaiSbtFlgConstants.MID == scdulBO.getJyotaiSbt()) {
                    // CWK2-0113MA 修正終了
                        // 試験状態CDが「試験要求中」で、エラーCDが「正常」の場合
                        // 自動遠隔試験スケジュール異常更新
                        updateAutoRemoteTestScdul(conn, timeoutBO, scdulBO);
                        // 要求管理削除
                        deleteReqManage(conn, timeoutBO.getAutoRemId());
                    }

                } else if (oprtCd.equals(ReplyRecvConstants.OPRT_CD_AUTO_REMOTE_CHECK)) {
                    // 業務コード値が自動遠隔試験診断採取タイムアウトの場合
                    if (SknJisCdConstants.CHECK_ON == scdulBO.getSknjisCd()
                      && ErrorCdConstants.NORMAL.equals(scdulBO.getErrorCd())) {
                        // 試験状態CDが「診断中」で、エラーCDが「正常」の場合
                        // 診断レコード最新取得
                        CheckTableNewstGetBO checkBO = getNewCheck
                                        (conn, timeoutBO.getUserId(), scdulBO.getSotiId());
                        if (checkBO != null) {
                            String errorCd = checkBO.getErrorCd();
                            if (errorCd.equals(ErrorCdConstants.REQ_OVER)
                             || errorCd.equals(ErrorCdConstants.BIZ_RGLT)
                             || errorCd.equals(ErrorCdConstants.SERIAL_RE_RGLT)) {
                                // 前診断・エラーCDが「要求数オーバー」「業務規制中」「シリアルRE規制中」の場合
                                // 処理終了
                                return;
                            }
                        }
                        // 自動遠隔試験スケジュール異常更新
                        updateAutoRemoteTestScdul(conn, timeoutBO, scdulBO);
                        // 要求管理削除
                        deleteReqManage(conn, timeoutBO.getAutoRemId());
                    }
                }
            }

        } catch (SQLException e) {
            throw new BusinessComponentException(e.getMessage(), e);
        }
    }


    /**
     * <p>[概 要] 自動遠隔試験スケジュールを取得して返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBコネクション
     * @param timeoutBO 応答受信タイムアウト通知電文
     * @return 自動遠隔試験スケジュール
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private AutoRemoteTestScdulBO getAutoRemoteTestScdul
                (DBConnection conn, ReplyRecvTimeoutNoticeBO timeoutBO) throws SQLException {

        AutoRemoteTestScdulBO condBO = new AutoRemoteTestScdulBO();
        condBO.setAutoRemId(timeoutBO.getAutoRemId());
        condBO.setYoukyuSbt(YoukyuSbtConstants.AUTOMATIC_REMOTE_TEST);
        AutoRemoteTestScdulBO scdulBO = null;
        Iterator it = new AutoRemoteTestScdulGetDAO(timeoutBO.getUserId()).select(conn, condBO).iterator();
        if (it.hasNext()) {
            scdulBO = (AutoRemoteTestScdulBO)it.next();
        }

        return scdulBO;

    }

    /**
     * <p>[概 要] 最新の診断レコードを取得して返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBコネクション
     * @param userId ユーザID
     * @param sotiId 監視装置ID
     * @return 最新の診断レコード
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private CheckTableNewstGetBO getNewCheck(DBConnection conn, String userId, String sotiId) throws SQLException {

        CheckTableNewstGetBO checkNewstGetBO = new CheckTableNewstGetBO();

        Timestamp current = new Timestamp(System.currentTimeMillis());

        checkNewstGetBO.setSotiId(sotiId);
        // CWK2-0004 SI4 追加行
        checkNewstGetBO.setSikibetuFlg(SikibetuFlgConstants.AUTO_REMOTE_TEST_CHECK);
        checkNewstGetBO.setMaxTime(current);
        checkNewstGetBO.setMinTime(new Timestamp(current.getTime() - (getBeforeTime(conn) * 60 * 1000)));

        List list = (List)new CheckTableNewstGetDAO(userId).select(conn, checkNewstGetBO);

        CheckTableNewstGetBO checkBO = null;
        if (!list.isEmpty()) {
            checkBO = (CheckTableNewstGetBO)list.get(0);
        }

        if (MHH.isDebug()) {
            MHH.debug("前診断情報：" + checkBO);
        }

        return checkBO;
    }

    /**
     * <p>[概 要] 前診断情報対象時間(分)を取得して返します。</p>
     * <p>[詳 細] 汎用コードマスタを検索します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBコネクション
     * @return 前診断情報対象時間(分)
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private long getBeforeTime(DBConnection conn) throws SQLException {

        return MultipurpCodeManager.getTimerProperty(conn, MultipurpCodeManager.CHECK_BOUND_TIME,
                    AutoRemoteTestConstants.CODE_VALUE_BEFORE, MultipurpCodeManager.CODE_PROP1,
                    AutoRemoteTestConstants.DEFAULT_BEFORE_TIME);

    }

    /**
     * <p>[概 要] 自動遠隔試験スケジュールを更新します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBコネクション
     * @param timeoutBO 応答受信タイムアウト通知電文
     * @param scdulBO 自動遠隔試験スケジュール
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private void updateAutoRemoteTestScdul(DBConnection conn, ReplyRecvTimeoutNoticeBO timeoutBO,
                    AutoRemoteTestScdulBO scdulBO) throws SQLException {

        UpdateClause update = new UpdateClause();
        update.timestampColumn("A_END_MDT").setSysdate();
        int sknjisCd = NullValueConstants.INT_NULL;
        if (SknJisCdConstants.REQ_ON == scdulBO.getSknjisCd()) {
             sknjisCd = SknJisCdConstants.TEST_ERROR;
        } else if (SknJisCdConstants.CHECK_ON == scdulBO.getSknjisCd()) {
             sknjisCd = SknJisCdConstants.END;
        }
        update.intColumn("A_SKNJIS_CD").setValue(sknjisCd);
        update.stringColumn("A_ERROR_CD").setValue(ErrorCdConstants.MURE_RES_NONE);
        update.timestampColumn("A_REC_TIMESTAMP").setSysdate();
        update.stringColumn("A_REC_UPDATE_ID").setValue
            (timeoutBO.getPersonalUserId() != null ? timeoutBO.getPersonalUserId() : FUNCTION_ID);

        WhereClause where = new WhereClause();
        where.stringColumn("A_AUTO_REM_ID").equal(timeoutBO.getAutoRemId());

        HintClause hint = new HintClause();
        hint.setComment(HINT_UPD);

        // CWK2-0042FC 修正開始
        // SimpleSQLExecuter.update(conn, "E_AUTO_REMSIKEN", update, where, hint, true);
        SimpleSQLExecuter.updateWait(conn, "E_AUTO_REMSIKEN", update, where, hint);
        // CWK2-0042FC 修正終了
    }

    /**
     * <p>[概 要] 要求管理を削除します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBコネクション
     * @param autoRemId 自動遠隔試験スケジュールID
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private void deleteReqManage(DBConnection conn, String autoRemId) throws SQLException {

        WhereClause where = new WhereClause();
        where.intColumn("A_YOUKYU_SBT").equal(YoukyuSbtConstants.AUTOMATIC_REMOTE_TEST);
        where.stringColumn("A_AUTO_REM_ID").equal(autoRemId);

        HintClause hint = new HintClause();
        hint.setComment(HINT_DEL);

        SimpleSQLExecuter.delete(conn, "E_REQUEST", where, hint);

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
 * $Log: AutoRemoteTestReplyTimeoutBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
